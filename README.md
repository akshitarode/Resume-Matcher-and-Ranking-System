# Resume Matcher & Ranking System

A full-stack web application that helps recruiters match candidate resumes with job requirements and rank candidates based on their matching scores.

## About the Project

The Resume Matcher & Ranking System is developed to simplify the initial resume screening process.

Recruiters can select a job, upload candidate resumes in PDF format, and automatically calculate matching scores based on the required skills.

Candidates are displayed in descending order of their matching scores, helping recruiters identify suitable candidates more easily.

## Technologies Used

**Backend**
- Java
- Spring Boot
- Spring Data JPA
- Hibernate
- Maven

**Frontend**
- React.js
- JavaScript
- HTML
- CSS
- Vite

**Database**
- MySQL

**Other Tools**
- IntelliJ IDEA
- Git
- GitHub
- Apache PDFBox

## Features

- Job Management: Fetch and display available job details and required skills.
- PDF Resume Upload: Upload candidate resumes in PDF format.
- Resume Text Extraction: Extract text from PDF resumes using Apache PDFBox.
- Keyword-Based Matching: Compare job-required skills with extracted resume text.
- Match Score Calculation: Calculate candidate matching percentage.
- Candidate Ranking: Display candidates in descending order of matching scores.
- Search Functionality: Search candidates using their name or email.
- Score Filtering: Filter candidates based on minimum matching scores.
- Form Validation: Validate candidate details, PDF file type, and file size.
- Database Integration: Store job and candidate information in MySQL.

## How It Works

1. Recruiter selects an available job.
2. Recruiter enters candidate details and uploads a PDF resume.
3. Backend extracts text from the uploaded PDF.
4. Matching service compares required skills with the extracted resume text.
5. A matching percentage is calculated.
6. Candidate information and matching score are saved in MySQL.
7. Frontend displays candidates ranked by their matching scores.

## Matching Algorithm

The application uses a rule-based keyword matching approach.

- Required skills are separated using commas.
- Resume text and required skills are converted to lowercase.
- Each required skill is checked against the extracted resume text.
- The matching percentage is calculated using:

**Match Score = (Matched Skills / Total Required Skills) × 100**

## Project Structure

```text
resume-matcher/
│
├── frontend/
│   ├── src/
│   │   ├── App.jsx
│   │   ├── App.css
│   │   └── main.jsx
│   ├── package.json
│   └── index.html
│
├── src/
│   ├── main/
│   │   ├── java/com/resumematcher/
│   │   │   ├── controller/
│   │   │   ├── dto/
│   │   │   ├── entity/
│   │   │   ├── repository/
│   │   │   └── service/
│   │   │
│   │   └── resources/
│   │       └── application.properties
│   │
│   └── test/
│
├── pom.xml
└── README.md
```

## Database Configuration

The application uses MySQL.

Create the database:

```sql
CREATE DATABASE res_matcher;
```

Configure the following environment variables before running the backend:

```text
DB_USERNAME=root
DB_PASSWORD=your_mysql_password
```

The application uses Spring Data JPA and Hibernate for database operations.

## How to Run the Project

### 1. Clone the Repository

```bash
git clone https://github.com/akshitarode/Resume-Matcher-and-Ranking-System.git
```

### 2. Run the Backend

Open the project in IntelliJ IDEA.

- Configure the MySQL environment variables.
- Run `ResumeMatcherApplication.java`.
- Backend runs at:

```text
http://localhost:8080
```

### 3. Run the Frontend

Open a terminal inside the frontend folder.

Install dependencies:

```bash
npm install
```

Start the React development server:

```bash
npm run dev
```

Frontend runs at:

```text
http://localhost:5173
```

## API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/jobs` | Get all jobs |
| POST | `/api/jobs` | Create a job |
| POST | `/api/candidates/upload` | Upload candidate resume |
| GET | `/api/candidates/job/{jobId}` | Get ranked candidates |
| POST | `/api/resumes/extract-text` | Extract text from a PDF |

## Future Enhancements

- Improve keyword matching accuracy.
- Add candidate profile management.
- Add more advanced resume analysis.
- Improve the user interface and reporting features.

## Author

**Akshita Rode**

GitHub: [akshitarode](https://github.com/akshitarode)

## GitHub Repository

[Resume Matcher & Ranking System](https://github.com/akshitarode/Resume-Matcher-and-Ranking-System)


## 📸 Project Screenshots

### 1. Dashboard
![Dashboard](screenshots/dashboard.png)

### 2. Available Jobs
![Available Jobs](screenshots/available-jobs.png)

### 3. Upload Resume
![Upload Resume](screenshots/upload-resume.png)

### 4. Ranked Candidates
![Ranked Candidates](screenshots/ranked-candidates.png)

### 5. Search and Filter
![Search and Filter](screenshots/search-filter.png)
