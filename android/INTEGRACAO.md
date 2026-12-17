# Integração Android — pré-visualização ZIP
Branch independente android/zip-preview-ci. A versão web em main não é alterada.
- Gradle 8.9, Java 17, SDK 35. APK de debug, não distribuição de produção.
- Workflow Android APK executa os testes JUnit e assembleDebug; verifica a assinatura debug e publica APK e SHA256SUMS.txt. Resultados JUnit publicados separadamente.
- Testes sintéticos sobre MainActivity.inspect: duas zonas/subpastas, ZIP inválido, duplicados, zona fora do limite, cabeçalho, linhas, tamanho descomprimido, número de entradas, separador Windows, dados de diretório e BOM/CRLF.
- Limites 15 zonas/99 linhas são pressupostos herdados do protótipo, não validação do firmware. Não valida CSV integral nem autorização de transmissão.
- Consultar a execução em Actions para os resultados efetivos. Instalação, seleção SAF, importação ZIP real, contagens, teste BLE, backup, leitura e restauro físico continuam por validar.
- Sem escrita ou ligação ao rádio. Não ativar escrita até validar protocolo/modelo/firmware, backup, comparação e confirmação explícita.
