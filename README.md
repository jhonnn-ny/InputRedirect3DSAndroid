
# InputRedirect3DS Android 🎮

Aplicativo Android para usar seu smartphone como controle do Nintendo 3DS através do InputRedirect.

## 📋 Pré-requisitos

Antes de começar, você precisará ter instalado:

- **[Android Studio](https://developer.android.com/studio)** (versão mais recente recomendada)
- **JDK 17** ou superior
- **Git** (para clonar o repositório)
- Mínimo **4GB de RAM** disponível
- **Espaço em disco**: aproximadamente 10GB livres

## 🚀 Como Buildar o Projeto

### 1. Clone o Repositório

```bash
git clone https://github.com/jhonnn-ny/InputRedirect3DSAndroid.git
cd InputRedirect3DSAndroid
```

### 2. Abra o Projeto no Android Studio

- Abra o **Android Studio**
- Selecione **"Open an Existing Project"**
- Navegue até a pasta do projeto e selecione-a
- Aguarde o Android Studio sincronizar as dependências do Gradle

### 3. Configuração do SDK

Certifique-se de que o Android SDK está configurado corretamente:

- Vá em **File → Project Structure → SDK Location**
- Verifique se o caminho do SDK está correto
- O projeto requer **Android SDK 34** ou superior

### 4. Build do Projeto

#### Opção A: Via Android Studio (Interface Gráfica)

1. No menu superior, clique em **Build → Make Project** (ou pressione `Ctrl + F9`)
2. Aguarde o build completar
3. Para gerar o APK: **Build → Build Bundle(s) / APK(s) → Build APK(s)**
4. O APK será gerado em: `app/build/outputs/apk/debug/app-debug.apk`

#### Opção B: Via Linha de Comando

No terminal, dentro da pasta do projeto:

**Windows:**
```bash
.\gradlew assembleDebug
```

**Linux/Mac:**
```bash
./gradlew assembleDebug
```

O APK será gerado em: `app/build/outputs/apk/debug/app-debug.apk`

### 5. Instalar no Dispositivo

#### Via Android Studio:
- Conecte seu dispositivo Android via USB (com depuração USB ativada)
- Clique no botão **Run** (▶️) ou pressione `Shift + F10`

#### Via ADB:
```bash
adb install app/build/outputs/apk/debug/app-debug.apk
```

## 🔧 Build de Release (APK Final)

Para gerar um APK otimizado para distribuição:

```bash
# Windows
.\gradlew assembleRelease

# Linux/Mac
./gradlew assembleRelease
```

O APK será gerado em: `app/build/outputs/apk/release/app-release.apk`

## 📱 Requisitos do Dispositivo

- **Android 5.0** (API 21) ou superior
- Conexão WiFi (para comunicação com o 3DS)

## 🛠️ Solução de Problemas

### Erro: "SDK location not found"
1. Crie o arquivo `local.properties` na raiz do projeto
2. Adicione a linha: `sdk.dir=C\:\\Users\\SeuUsuario\\AppData\\Local\\Android\\Sdk` (Windows)
   - Ou no Mac/Linux: `sdk.dir=/Users/SeuUsuario/Library/Android/sdk`

### Erro de Gradle Sync
1. No Android Studio, vá em **File → Invalidate Caches / Restart**
2. Aguarde o reinício e sincronização

### Build falha por falta de memória
Aumente a memória do Gradle editando `gradle.properties`:
```properties
org.gradle.jvmargs=-Xmx4096m -XX:MaxMetaspaceSize=512m
```

## 📦 Estrutura do Projeto

```
InputRedirect3DSAndroid/
├── app/                      # Código-fonte do aplicativo
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/        # Código Java/Kotlin
│   │   │   ├── cpp/         # Código nativo C++
│   │   │   └── res/         # Recursos (layouts, imagens, etc)
│   │   └── test/            # Testes unitários
│   └── build.gradle.kts     # Configurações do módulo
├── gradle/                   # Wrapper do Gradle
├── build.gradle.kts         # Configurações do projeto
└── settings.gradle.kts      # Configurações de módulos
```

## 🤝 Como Usar

1. Instale o aplicativo no seu dispositivo Android
2. No seu Nintendo 3DS, acesse o menu Rosalina (ou equivalente) e ative o Input Redirection em Miscellaneous Options.
3. Conecte ambos os dispositivos na mesma rede WiFi
4. Abra o aplicativo e insira o IP do 3DS
5. Conecte e divirta-se! 🎮

## 📄 Licença

Este projeto está sob a licença MIT. Veja o arquivo [LICENSE](LICENSE) para mais detalhes.

## 🌟 Contribuindo

Contribuições são bem-vindas! Sinta-se à vontade para:

1. Fazer um Fork do projeto
2. Criar uma Branch para sua feature (`git checkout -b feature/NovaFeature`)
3. Commit suas mudanças (`git commit -m 'Adiciona nova feature'`)
4. Push para a Branch (`git push origin feature/NovaFeature`)
5. Abrir um Pull Request

## 📧 Contato
jhonnyxalves@hotmail.com

Para dúvidas ou sugestões, abra uma [issue](https://github.com/jhonnn-ny/InputRedirect3DSAndroid/issues) no GitHub.

---

Desenvolvido com ❤️ para a comunidade 3DS


