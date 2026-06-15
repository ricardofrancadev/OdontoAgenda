# 🦷 OdontoAgenda

Aplicativo Android de agendamento de consultas odontológicas, desenvolvido em Kotlin com backend Spring Boot.

---

## 📱 Descrição da Proposta

O **OdontoAgenda** permite que pacientes agendem, visualizem e gerenciem suas consultas odontológicas diretamente pelo celular. O app se comunica com uma API REST para persistir todos os dados em banco de dados relacional.

---

## 🛠️ Tecnologias Utilizadas

### Android
- Kotlin
- Retrofit 2 + Gson (consumo da API REST)
- ViewBinding
- RecyclerView + CardView
- Fragment + BottomNavigationView
- SharedPreferences (SessionManager)
- Coroutines (chamadas assíncronas)
- Material Design Components

### Backend
- Java 17
- Spring Boot 3.2
- Spring Data JPA
- H2 Database (banco relacional em memória)
- Springdoc OpenAPI / Swagger UI
- Lombok
- Maven

---

## 🗂️ Estrutura de Telas (Activities / Fragments)

| Tela | Tipo | Descrição |
|------|------|-----------|
| SplashActivity | Activity | Tela inicial com logo e redirecionamento |
| LoginActivity | Activity | Login com e-mail e senha |
| CadastroActivity | Activity | Cadastro de novo paciente |
| HomeActivity | Activity | Container com BottomNavigation |
| InicioFragment | Fragment ✅ | Dashboard com próxima consulta |
| ConsultasFragment | Fragment | Lista de consultas com filtros |
| PerfilFragment | Fragment | Dados do usuário e contatos |
| AgendarConsultaActivity | Activity | Formulário de agendamento |
| DetalhesConsultaActivity | Activity | Detalhes + cancelar + compartilhar |
| PerfilActivity | Activity | Edição de dados do perfil |

**Total: 10 telas (Activities + Fragments)**

---

## 📦 Componentes Gráficos Utilizados

- `TextView` — exibição de textos e labels
- `EditText` / `TextInputEditText` — campos de formulário
- `Button` / `MaterialButton` — ações principais
- `ImageView` — ícone de dente e avatar
- `RadioButton` / `RadioGroup` — filtros de consulta
- `Spinner` — seleção de especialidade, dentista e horário
- `Switch` — toggle de notificação
- `RecyclerView` — lista de consultas
- `ProgressBar` — feedback de carregamento
- `CardView` — cards de consulta e dashboard
- `BottomNavigationView` — navegação principal
- `FloatingActionButton` — ação de agendar

---

## 🌐 Intents Implícitas

- `ACTION_VIEW` com `geo:` → abre Google Maps com localização da clínica
- `ACTION_SEND` → compartilha dados da consulta via apps do celular
- `ACTION_SENDTO` com `mailto:` → abre app de e-mail para contato com a clínica
- `ACTION_DIAL` → disca para o número da clínica
- `ACTION_VIEW` com URL → abre site da clínica no navegador

---

## ▶️ Instruções de Execução

### 1. Backend (Spring Boot)

**Pré-requisitos:** Java 17+, Maven

```bash
cd backend
./mvnw spring-boot:run
```

O servidor sobe em `http://localhost:8080`

- **Swagger UI:** http://localhost:8080/swagger-ui.html
- **H2 Console:** http://localhost:8080/h2-console  
  - JDBC URL: `jdbc:h2:mem:odontoagendadb`
  - User: `sa` | Senha: (vazia)

**Usuário de teste:**
- Email: `joao@email.com` | Senha: `123456`

---

### 2. Android (Kotlin)

**Pré-requisitos:** Android Studio Hedgehog+, SDK 24+

1. Abra a pasta `android/` no Android Studio
2. Aguarde o Gradle sincronizar
3. Se for usar **dispositivo físico**: edite `RetrofitClient.kt` e troque `10.0.2.2` pelo IP local da sua máquina
4. Se for usar **emulador**: mantenha `10.0.2.2` (aponta para o localhost da máquina host)
5. Rode o app

---

## 📡 Descrição da API

### Endpoints de Pacientes

| Método | Endpoint | Descrição |
|--------|----------|-----------|
| GET | `/api/pacientes` | Lista todos os pacientes |
| GET | `/api/pacientes/{id}` | Busca paciente por ID |
| POST | `/api/pacientes/cadastro` | Cadastra novo paciente |
| POST | `/api/pacientes/login` | Autentica paciente |
| PUT | `/api/pacientes/{id}` | Atualiza dados do paciente |
| DELETE | `/api/pacientes/{id}` | Remove paciente |

### Endpoints de Consultas

| Método | Endpoint | Descrição |
|--------|----------|-----------|
| GET | `/api/consultas` | Lista todas as consultas |
| GET | `/api/consultas/{id}` | Busca consulta por ID |
| GET | `/api/consultas/paciente/{id}` | Lista consultas de um paciente |
| POST | `/api/consultas` | Agenda nova consulta |
| PUT | `/api/consultas/{id}` | Atualiza consulta |
| PATCH | `/api/consultas/{id}/cancelar` | Cancela consulta |
| PATCH | `/api/consultas/{id}/status` | Atualiza status |
| DELETE | `/api/consultas/{id}` | Remove consulta |

### Status possíveis de uma consulta
`AGENDADA` | `CONFIRMADA` | `CANCELADA` | `REALIZADA`

---

## 🔗 Swagger

Acesse: **http://localhost:8080/swagger-ui.html**

---

## 📸 Screenshots

> Adicione aqui os prints do aplicativo após rodar no emulador/dispositivo.

---

## 👤 Autor

Desenvolvido para a disciplina de Desenvolvimento Mobile — AP2
