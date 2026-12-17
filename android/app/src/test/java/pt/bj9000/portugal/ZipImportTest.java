package pt.bj9000.portugal;
import org.junit.Test;
import static org.junit.Assert.*;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.zip.*;

public class ZipImportTest {
 private static final String HEADER = "Location,Name,Frequency,Duplex\n";
 private static final String CSV = HEADER + "1,TEST,145.500000,off\n";
 private byte[] zip(String... pairs) throws IOException {
  ByteArrayOutputStream out = new ByteArrayOutputStream();
  try (ZipOutputStream z = new ZipOutputStream(out)) {
   for(int i=0;i<pairs.length;i+=2){z.putNextEntry(new ZipEntry(pairs[i]));z.write(pairs[i+1].getBytes(StandardCharsets.UTF_8));z.closeEntry();}
  } return out.toByteArray();
 }
 private String inspect(byte[] b) throws IOException {return MainActivity.inspect(new ByteArrayInputStream(b));}
 private void reject(byte[] b,String expected) throws IOException {
  try {inspect(b); fail("Expected rejection");} catch(IOException e){assertTrue(e.getMessage(),e.getMessage().contains(expected));}
 }
 @Test public void validNested() throws IOException {String r=inspect(zip("folder/Zone01_Test.csv",CSV,"Zone02_Other.csv",CSV));assertTrue(r.contains("2 zonas"));assertTrue(r.contains("1 linhas"));}
 @Test public void invalidZip() throws IOException {reject(new byte[]{1,2,3},"Nenhum ficheiro");}
 @Test public void duplicateZone() throws IOException {reject(zip("Zone01_A.csv",CSV,"Zone01_B.csv",CSV),"duplicada");}
 @Test public void zoneLimit() throws IOException {reject(zip("Zone16_A.csv",CSV),"inválida");}
 @Test public void invalidHeader() throws IOException {reject(zip("Zone01_A.csv","bad\n"),"Cabeçalho");}
 @Test public void channelLimit() throws IOException {reject(zip("Zone01_A.csv",HEADER+"1,TEST,145.5,off\n".repeat(100)),"99 canais");}
 @Test public void sizeLimit() throws IOException {reject(zip("other.txt","x".repeat(4*1024*1024+1)),"demasiado grande");}
 @Test public void entryLimit() throws IOException {String[] p=new String[258];for(int i=0;i<129;i++){p[2*i]="file"+i;p[2*i+1]="x";}reject(zip(p),"Demasiados ficheiros");}
 @Test public void windowsPath() throws IOException {assertTrue(inspect(zip("folder\\Zone01_Test.csv",CSV)).contains("1 zonas"));}
 @Test public void directoryBytesCount() throws IOException {reject(zip("folder/","x".repeat(4*1024*1024+1),"Zone01_A.csv",CSV),"demasiado grande");}
 @Test public void bomAndCrlf() throws IOException {assertTrue(inspect(zip("Zone01_A.csv","\uFEFF"+CSV.replace("\n","\r\n"))).contains("1 linhas"));}
}
