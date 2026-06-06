# Resume Analyzer

[![Live App](https://img.shields.io/badge/Live-App-brightgreen)](https://resume-analyser-kp0f.onrender.com/)

Built and maintained by the project owner.

## Description

Resume Analyzer is a full-stack web application that analyzes resumes using AI and provides actionable insights such as skill extraction, resume evaluation, and improvement suggestions.

The backend uses Google Gemini (GenAI) for analysis, includes authentication flows (email verification and reset via Brevo), and can fetch job suggestions through Adzuna.

## Tech Stack
- Frontend: React (Vite)
- Backend: Spring Boot (Java 21)
- Database: MySQL (production) / H2 (development)

## Preview

<p align="center">
  <img width="30%" src="docs/images/WelcomePage.png" alt="Welcome page" />
  <img width="30%" src="docs/images/Login.png" alt="Login screen" />
  <img width="30%" src="docs/images/FileUpload.png" alt="Upload resume screen" />
</p>

<p align="center">
  <img width="30%" src="docs/images/Score.png" alt="Analysis score screen" />
  <img width="30%" src="docs/images/SignupPage.png" alt="Signup screen" />
  <img width="30%" src="docs/images/Loader.png" alt="Loading screen" />
</p>

## Frontend & Backend Integration Notes

- The frontend UI is developed in `frontend src` with React + Vite.
- For production, build the frontend and serve the static files from the Spring Boot backend (`src/main/resources/static`).
- Email templates live under `src/main/resources/templates` (used for verification and password reset emails).

## How to Run the Project Locally

1. Clone the repository:

```bash
git clone https://github.com/singh-harsh-03/ResumeAnalyser.git
```

2. Open the project in your IDE (IntelliJ / Eclipse) and let Maven download dependencies.

3. Set up local credentials using `.env` file:

Copy `.env.example` to `.env`:

```bash
cp .env.example .env
```

Edit `.env` and add your API keys (only add the ones you need):

```bash
JWT_SECRET=local_jwt
GENAI_KEY=your_gemini_api_key
BREVO_API_KEY=your_brevo_api_key
ADZUNA_ID=your_adzuna_app_id
ADZUNA_API_KEY=your_adzuna_api_key
GCP_ID=your_gcp_client_id
GCP_SECRET=your_gcp_client_secret
```

The `.env` file will NOT be committed to git (it's in `.gitignore`). For production, use environment variables or secrets management.

**Minimum local startup** — You do not need all credentials. The backend can start with just the defaults using H2 database:

```bash
./mvnw -DskipTests=true spring-boot:run
```

**Alternatively**, pass credentials as JVM environment variables:

```bash
export GENAI_KEY=your_key
export BREVO_API_KEY=your_key
./mvnw -DskipTests=true spring-boot:run
```

Or database overrides:

```bash
./mvnw -DskipTests=true spring-boot:run \
  -Durl=jdbc:mysql://localhost:3306/resume_db \
  -Duname=root \
  -Dupass=password
```

4. Run backend (development with H2 in-memory DB):

```bash
./mvnw -DskipTests=true spring-boot:run
```

This starts the backend on `http://localhost:8080/` by default. 
5. Run frontend (development with hot reload):

```bash
cd "frontend src"
npm install
npm run dev
```

Open the frontend at `http://localhost:5173/` after the dev server starts.

## Cleanup runner (sanitization & DB cleanup)

This repo includes a cleanup runner that can find and (optionally) delete persisted entries that match blocked phrases (for example: final year project, fyp). It is controlled by the property `cleanup.enabled=true` and a `cleanup.dryRun` flag.

- To list matches (dry run): enable `cleanup.enabled=true` and set `cleanup.dryRun=true`.
- To perform deletions: set `cleanup.dryRun=false` (use only after backups).

See `src/main/java/com/ai/Resume/analyser/service/cleanup` for implementation details.

## Build Frontend for Production

Do NOT edit files inside `src/main/resources/static` directly — those are build artifacts.

To build the frontend for production:

```bash
cd "frontend src"
npm run build
```

Copy the generated `dist` files into `src/main/resources/static` (or automate this in your CI/CD pipeline).

## Configuration Notes

- The project is configured to use Google Gemini AI for resume analysis; to swap providers, update `appService.java` and dependency in `pom.xml`.
- Email sending uses Brevo API; to use another provider, update `mailService.java`.
- Tests were removed from the default run configuration. To enable testing, restore dependencies in `pom.xml` and see `src/test/` directory.
- OAuth2 and optional integrations can run without credentials for local development using `.env` defaults.

## Disclaimer

- This project is for learning and demonstration. AI outputs are not professional advice.
