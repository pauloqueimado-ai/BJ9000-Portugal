# BJ9000 Portugal — Android

Estado: desenvolvimento inicial; não existe APK validada.

Base técnica a avaliar: https://github.com/facenot/bj9000-programmer (MIT). Preservar licenças e atribuição quando integrar código.

## Importação
Usar Android Storage Access Framework (ACTION_OPEN_DOCUMENT), ZIP/CSV local, sem upload. Aceitar ZoneNN_NAME.csv, inclusive em subpastas. Validar nomes, duplicados, tamanho descomprimido, capacidade por firmware e colunas CHIRP. Mostrar pré-visualização e alertar que cada zona importada substitui a zona inteira; preservar as restantes. Canais sem autorização de transmissão devem ter Duplex=off. Não assumir que o equipamento está homologado para PMR446 ou CB.

## Bluetooth
Implementar BLE GATT nativo, permissões Android 12+ BLUETOOTH_SCAN e BLUETOOTH_CONNECT. Confirmar modelo e firmware antes de qualquer escrita. Referência upstream descreve FFE1, FF31 e fragmentos de 20 bytes; confirmar no código e no hardware antes de implementar. Não escrever com protocolo ou layout desconhecido. Ler e exportar backup, calcular alterações, confirmar pelo utilizador, escrever apenas blocos alterados, reler e comparar. Em falha interromper e oferecer recuperação a partir do backup.

## Critérios de aceitação
1. APK compilada e instalada em Android.
2. ZIP real de Portugal importado e contagens conferidas.
3. Testes de ZIP inválido, duplicados, excesso de tamanho e zonas fora do limite.
4. Testes BLE simulados e leitura física do BJ9000/RT950.
5. Escrita física controlada e leitura de confirmação; sem transmissão durante o teste.
6. Restauro do backup verificado.

A disponibilidade da PWA e a validação física Bluetooth são independentes.
