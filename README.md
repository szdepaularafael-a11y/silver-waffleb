# Projeto Android Base para Compilação de APK no GitHub

Este pacote contém uma estrutura completa de aplicativo Android em Kotlin/Gradle já configurada com **GitHub Actions** para gerar um arquivo `.apk` automaticamente na nuvem.

## Como compilar o APK no GitHub

1. Crie um novo repositório no seu GitHub (público ou privado).
2. Extraia este `.zip` e envie todos os arquivos para a raiz do repositório (incluindo a pasta oculta `.github/`).
3. Acesse a aba **Actions** no seu repositório do GitHub.
4. Selecione o workflow **Build Android APK** e clique em **Run workflow** (ou faça um novo commit na branch `main`).
5. Ao finalizar, baixe o arquivo **`app-debug-apk`** na seção **Artifacts** da execução.

## Estrutura do Projeto

- `.github/workflows/build-apk.yml`: Pipeline automatizado que instala o JDK 17, configura o Android SDK e executa `./gradlew assembleDebug`.
- `app/src/main/java/com/example/customapp/MainActivity.kt`: Tela principal do aplicativo.
- `app/src/main/res/layout/activity_main.xml`: Layout visual da tela inicial.
- `app/src/main/AndroidManifest.xml`: Configurações e permissões do aplicativo.
- `app/build.gradle.kts` e `build.gradle.kts`: Configuração de dependências e compilação Android.
