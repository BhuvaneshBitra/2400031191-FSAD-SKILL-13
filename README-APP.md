# Student Management Application

A full-stack web application for managing student records with a React frontend and Spring Boot backend.

## Features

- ✅ Add new students
- ✅ View all students
- ✅ Real-time updates
- ✅ Error handling and validation
- ✅ Connection testing

## How to Use

### Prerequisites
- Java 17+ installed
- Node.js and npm installed

### Running the Application

1. **Start the Backend:**
   ```bash
   cd backend
   # The backend should already be running on port 8080
   ```

2. **Start the Frontend:**
   ```bash
   cd frontend
   npm start
   # Opens on http://localhost:3000
   ```

3. **Access the Application:**
   - Open your browser to `http://localhost:3000`
   - Enter a student name in the input field
   - Click "Add Student" or press Enter
   - View the student list below

### API Endpoints

- `GET /students` - Get all students
- `POST /students` - Add a new student
- `GET /students/test` - Test backend connection

### Testing

Use the test page at `file:///d:/Downloads/FSAD%20Experiments/skill-13/test-api.html` to verify API functionality.

## Architecture

- **Frontend:** React with hooks, fetch API
- **Backend:** Spring Boot with JPA, H2 database
- **Database:** H2 in-memory database
- **CORS:** Configured for localhost:3000</content>
<parameter name="filePath">d:\Downloads\FSAD Experiments\skill-13\README-APP.md