# AndroidHub — Native Android App

[![Android CI](https://github.com/emanueleborges/android-hub/actions/workflows/android.yml/badge.svg)](https://github.com/emanueleborges/android-hub/actions/workflows/android.yml)

App Android nativo que consome a API pública do GitHub e lista usuários, com cache offline.
Projeto desenvolvido para consolidar conhecimentos em Android moderno.

<img src="docs/screenshot.png" alt="Tela inicial do AndroidHub" width="300"/>

## 🛠️ Tecnologias

| Área | Stack |
|---|---|
| Linguagem | Kotlin 2.0 |
| UI | Jetpack Compose + Material 3 (dynamic color, pull-to-refresh) |
| Arquitetura | Clean Architecture + MVVM, estado de UI unidirecional |
| Injeção de dependência | Hilt (Dagger) com KSP |
| Rede | Retrofit + Gson + OkHttp Logging Interceptor |
| Persistência | Room (cache offline como fonte única da verdade) |
| Assincronismo | Kotlin Coroutines + Flow / StateFlow |
| Imagens | Coil |
| Testes | JUnit 4 + MockK + kotlinx-coroutines-test |
| CI | GitHub Actions (testes + build a cada push) |

## 🏗️ Arquitetura

```
com.emanueleborges.androidhub
├── data
│   ├── local        → Room: AppDatabase, UserDao, UserEntity
│   ├── remote       → Retrofit: ApiService, UserDto
│   └── repository   → UserRepositoryImpl + mappers (DTO → Entity → Domain)
├── domain
│   ├── model        → User (modelo de negócio, sem dependência de framework)
│   └── repository   → UserRepository (contrato)
├── presentation
│   ├── viewmodel    → UserViewModel + UserUiState
│   └── ui           → HomeScreen (Compose) + tema
└── di               → NetworkModule, DatabaseModule, RepositoryModule
```

**Fluxo de dados (offline-first):**

```
API GitHub ──refreshUsers()──▶ Room ──Flow──▶ Repository ──▶ ViewModel (StateFlow) ──▶ Compose
```

- A UI observa **apenas o banco local**; a rede só atualiza o cache. Sem internet, o app mostra os últimos dados salvos.
- O `ViewModel` depende da **interface** `UserRepository` (ligada via `@Binds`), não da implementação — o que permite testar com mocks.
- O DTO da API (`avatar_url`, `html_url`) é separado do modelo de domínio, então mudanças na API não vazam para a UI.
- Estados de carregamento, erro (tela de erro sem cache / snackbar com cache) e pull-to-refresh são tratados explicitamente.

## ✅ Testes

```bash
./gradlew testDebugUnitTest
```

- `UserViewModelTest` — sucesso, erro de rede, manutenção do cache em caso de falha, retry.
- `UserRepositoryImplTest` — mapeamento DTO → Entity → Domain e gravação no Room.

## 🚀 Como rodar

1. Clone o repositório: `git clone https://github.com/emanueleborges/android-hub.git`
2. Abra no Android Studio (Ladybug ou mais recente).
3. Rode em um emulador ou dispositivo com Android 7.0+ (API 24).

Ou pela linha de comando:

```bash
./gradlew installDebug
```
