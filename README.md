# AndroidHub — Native Android App

[![Android CI](https://github.com/emanueleborges/android-hub/actions/workflows/android.yml/badge.svg)](https://github.com/emanueleborges/android-hub/actions/workflows/android.yml)

App Android nativo que consome a API pública do GitHub e lista usuários, com cache offline e monetização via AdMob.
Projeto desenvolvido para consolidar conhecimentos em Android moderno.

<p>
  <img src="docs/screenshot.png" alt="Lista de usuários do GitHub" width="280"/>
  &nbsp;&nbsp;
  <img src="docs/admob-banner.png" alt="Banner adaptativo do AdMob no fim da lista" width="280"/>
</p>

## 🛠️ Tecnologias

| Área | Stack |
|---|---|
| Linguagem | Kotlin 2.0 |
| UI | Jetpack Compose + Material 3 (dynamic color, pull-to-refresh) |
| Arquitetura | Multi-módulo + Clean Architecture + MVVM, estado de UI unidirecional |
| Build | Gradle Kotlin DSL, Version Catalog, convention plugins (`build-logic`) |
| Injeção de dependência | Hilt (Dagger) com KSP |
| Rede | Retrofit + Gson + OkHttp Logging Interceptor |
| Persistência | Room (cache offline como fonte única da verdade) |
| Assincronismo | Kotlin Coroutines + Flow / StateFlow |
| Imagens | Coil |
| Monetização | Google Mobile Ads SDK (AdMob) — banner adaptativo em Compose |
| Testes | JUnit 4 + MockK + kotlinx-coroutines-test |
| CI | GitHub Actions (testes + build a cada push) |

## 🏗️ Arquitetura modular

```
AndroidHub
├── app                  → Application, MainActivity; monta o grafo do Hilt
├── feature
│   └── users            → UsersScreen (Compose) + UserViewModel + UserUiState
├── core
│   ├── domain           → Kotlin puro (JVM): User + contrato UserRepository
│   ├── data             → Retrofit, Room, UserRepositoryImpl, mappers, módulos Hilt
│   ├── designsystem     → Tema Material 3
│   └── ads              → AdBanner (Compose) + inicialização do AdMob
└── build-logic          → Convention plugins (configuração de build compartilhada)
```

```mermaid
graph TD
    app --> feature_users[":feature:users"]
    app --> core_data[":core:data"]
    app --> core_designsystem[":core:designsystem"]
    app --> core_ads[":core:ads"]
    feature_users --> core_domain[":core:domain"]
    feature_users --> core_designsystem
    feature_users --> core_ads
    core_data --> core_domain
```

**Regras de dependência**

- `:feature:users` **não depende de `:core:data`**: a tela só conhece o contrato `UserRepository` do domínio.
  A implementação é injetada pelo Hilt, e quem liga as duas pontas é o `:app`.
- `:core:domain` é um módulo **Kotlin/JVM puro**, sem Android SDK, Room ou Retrofit. Compila mais rápido
  e garante, pelo compilador, que regras de negócio não dependem de framework.
- Módulos pequenos e independentes permitem **build incremental e paralelo**: mudar a UI não recompila a camada de dados.

**Convention plugins (`build-logic`)**

Em vez de repetir `compileSdk`, `minSdk`, versão do Java, Compose e Hilt em cada `build.gradle.kts`,
a configuração fica em plugins reutilizáveis:

| Plugin | O que aplica |
|---|---|
| `androidhub.android.application` | AGP application + Kotlin, SDKs, Java 17 |
| `androidhub.android.library` | AGP library + Kotlin, SDKs, Java 17 |
| `androidhub.android.compose` | Compose compiler + BOM, UI, Material 3, tooling |
| `androidhub.android.hilt` | KSP + Hilt + dependências |
| `androidhub.android.feature` | library + compose + hilt + domain/designsystem + lifecycle + testes |
| `androidhub.jvm.library` | Kotlin/JVM puro |

Com isso, um módulo de feature novo se declara em poucas linhas:

```kotlin
plugins {
    id("androidhub.android.feature")
}

android {
    namespace = "com.emanueleborges.androidhub.feature.users"
}
```

**Fluxo de dados (offline-first):**

```
API GitHub ──refreshUsers()──▶ Room ──Flow──▶ Repository ──▶ ViewModel (StateFlow) ──▶ Compose
```

- A UI observa **apenas o banco local**; a rede só atualiza o cache. Sem internet, o app mostra os últimos dados salvos.
- O `ViewModel` depende da **interface** `UserRepository` (ligada via `@Binds`), não da implementação — o que permite testar com mocks.
- O DTO da API (`avatar_url`, `html_url`) é separado do modelo de domínio, então mudanças na API não vazam para a UI.
- Estados de carregamento, erro (tela de erro sem cache / snackbar com cache) e pull-to-refresh são tratados explicitamente.

## 💰 AdMob

- Banner **adaptativo ancorado** no fim da lista, integrado ao Compose via `AndroidView`.
- A largura do banner é medida com `BoxWithConstraints` (respeita as margens do layout, não a largura da tela).
- O `AdView` é destruído em `DisposableEffect` quando sai da composição, evitando vazamento de memória.
- `MobileAds.initialize()` roda fora da main thread, no `Application`, para não atrasar a abertura do app.
- A altura do banner é reservada antes de o anúncio carregar, evitando que o layout "pule".
- Por padrão o projeto usa os **IDs de teste oficiais do Google** (em `gradle.properties`). Para usar IDs reais
  sem commitá-los, sobrescreva em `~/.gradle/gradle.properties`, que tem precedência:

```properties
admobAppId=ca-app-pub-XXXXXXXXXXXXXXXX~YYYYYYYYYY
admobBannerId=ca-app-pub-XXXXXXXXXXXXXXXX/ZZZZZZZZZZ
```

## ✅ Testes

```bash
./gradlew testDebugUnitTest
```

- `:feature:users` → `UserViewModelTest` — sucesso, erro de rede, manutenção do cache em caso de falha, retry.
- `:core:data` → `UserRepositoryImplTest` — mapeamento DTO → Entity → Domain e gravação no Room.

## 🚀 Como rodar

1. Clone o repositório: `git clone https://github.com/emanueleborges/android-hub.git`
2. Abra no Android Studio (Ladybug ou mais recente).
3. Rode em um emulador ou dispositivo com Android 7.0+ (API 24).

Ou pela linha de comando:

```bash
./gradlew installDebug
```
