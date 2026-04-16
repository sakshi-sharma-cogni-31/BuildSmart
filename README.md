# 🏗️ BuildSmart - Project Manager Module

## Construction Project Planning & Site Operations Management System

A comprehensive full-stack application for managing construction projects with role-based access control, approval workflows, and department isolation.

---

## 📋 Table of Contents

1. [Overview](#overview)
2. [Architecture](#architecture)
3. [Features](#features)
4. [Tech Stack](#tech-stack)
5. [Project Structure](#project-structure)
6. [Getting Started](#getting-started)
7. [API Documentation](#api-documentation)
8. [Sample Users](#sample-users)
9. [ID Formats](#id-formats)
10. [RBAC & Security](#rbac--security)

---

## 🎯 Overview

The Project Manager module handles:
- **Project Templates** (Master Data) - 4 predefined templates
- **Creating Projects** from templates
- **Milestones** tracking (5-8 per project)
- **Tasks** with department assignments
- **Approval Workflows** (PM approval required)
- **Notifications** with privacy rules
- **Strict RBAC** & department isolation

---

## 🏛️ Architecture

```
┌─────────────────────────────────────────────────────────────┐
│                    React Frontend                           │
│  ┌─────────┐ ┌─────────┐ ┌─────────┐ ┌─────────────────┐   │
│  │Templates│ │Projects │ │ Tasks   │ │ Approvals       │   │
│  └────┬────┘ └────┬────┘ └────┬────┘ └────────┬────────┘   │
│       └───────────┴───────────┴───────────────┘            │
│                         │                                   │
│              ┌──────────┴──────────┐                       │
│              │   Service Layer     │                       │
│              └──────────┬──────────┘                       │
└─────────────────────────┼───────────────────────────────────┘
                          │ REST API
┌─────────────────────────┼───────────────────────────────────┐
│              Spring Boot Backend (Java 21)                  │
│  ┌──────────────────────┴──────────────────────────┐       │
│  │              Controllers (REST)                  │       │
│  └──────────────────────┬──────────────────────────┘       │
│  ┌──────────────────────┴──────────────────────────┐       │
│  │              Services (Business Logic)           │       │
│  └──────────────────────┬──────────────────────────┘       │
│  ┌──────────────────────┴──────────────────────────┐       │
│  │              Repositories (JPA)                  │       │
│  └──────────────────────┬──────────────────────────┘       │
│                         │                                   │
│              ┌──────────┴──────────┐                       │
│              │   H2 / PostgreSQL   │                       │
│              └─────────────────────┘                       │
└─────────────────────────────────────────────────────────────┘
```

---

## ✨ Features

### 1. Project Templates (Master Data)
| Template ID | Template Name |
|-------------|---------------|
| TEMPBS01 | Commercial Project Template |
| TEMPBS02 | Industrial Project Template |
| TEMPBS03 | Residential Project Template |
| TEMPBS04 | Rural Project Template |

### 2. Project Creation
- Select template → Auto-generate project with milestones & tasks
- Unique Project ID: `CHEBS26001`, `CHEBS26002`, etc.

### 3. Milestones
- 5-8 milestones per project
- Status: `Not Started` | `In Progress` | `Completed`
- System-generated IDs

### 4. Task Management
| Department | Code |
|------------|------|
| Finance Officer | FIN |
| Vendor | VEN |
| Site Engineer | SE |
| Safety Officer | SO |

Task ID Format: `FINBS01`, `VENBS01`, `SEBS01`, `SOBS01`

### 5. Approval Workflow
- Finance, Vendor, Site Engineer can **request** approvals
- **Only Project Manager** can approve/reject
- **Rejection reason is MANDATORY**
- States: `Pending` | `Accepted` | `Rejected`

### 6. Notifications (Privacy Rules)
- Task assigned → Only assigned department user
- Approval status → Only requesting user
- Milestone update → PM only
- **No user can see other departments' notifications**

---

## 🛠️ Tech Stack

### Frontend
- **React 18** with Hooks
- **TypeScript**
- **Context API** for state management
- **React Router** for navigation

### Backend
- **Java 21**
- **Spring Boot 3.2.4**
- **Spring Security** with JWT
- **Spring Data JPA**
- **H2** (dev) / **PostgreSQL** (prod)
- **Lombok** for boilerplate reduction
- **OpenAPI/Swagger** for documentation

---

## 📁 Project Structure

```
Project Manager/
├── src/                          # React Frontend
│   ├── components/
│   │   ├── templates/
│   │   │   └── TemplateList.tsx
│   │   ├── projects/
│   │   │   ├── CreateProjectFromTemplate.tsx
│   │   │   └── ProjectDashboard.tsx
│   │   ├── milestones/
│   │   │   └── MilestoneTracker.tsx
│   │   ├── tasks/
│   │   │   └── TaskBoard.tsx
│   │   ├── approvals/
│   │   │   └── ApprovalQueue.tsx
│   │   ├── notifications/
│   │   │   └── NotificationsPanel.tsx
│   │   └── auth/
│   │       └── Login.tsx
│   ├── context/
│   │   └── AuthContext.tsx
│   ├── services/
│   │   ├── templateService.ts
│   │   ├── projectService.ts
│   │   ├── approvalService.ts
│   │   └── notificationService.ts
│   ├── types/
│   │   └── index.ts
│   ├── utils/
│   │   ├── exceptions.ts
│   │   └── idGenerator.ts
│   └── data/
│       ├── templates.ts
│       ├── projects.ts
│       └── approvals.ts
│
└── backend/                      # Spring Boot Backend
    ├── pom.xml
    └── src/main/java/com/buildsmart/projectmanager/
        ├── ProjectManagerApplication.java
        ├── config/
        │   ├── SecurityConfig.java
        │   └── DataInitializer.java
        ├── controller/
        │   ├── AuthController.java
        │   ├── TemplateController.java
        │   ├── ProjectController.java
        │   ├── ApprovalController.java
        │   └── NotificationController.java
        ├── service/
        │   ├── TemplateService.java
        │   ├── ProjectService.java
        │   ├── ApprovalService.java
        │   ├── NotificationService.java
        │   └── IdGeneratorService.java
        ├── repository/
        │   ├── UserRepository.java
        │   ├── ProjectTemplateRepository.java
        │   ├── ProjectRepository.java
        │   ├── ProjectMilestoneRepository.java
        │   ├── ProjectTaskRepository.java
        │   ├── ApprovalRequestRepository.java
        │   └── NotificationRepository.java
        ├── entity/
        │   ├── User.java
        │   ├── ProjectTemplate.java
        │   ├── Project.java
        │   ├── ProjectMilestone.java
        │   ├── ProjectTask.java
        │   ├── ApprovalRequest.java
        │   ├── Notification.java
        │   └── [Enums...]
        ├── dto/
        │   ├── CreateProjectRequest.java
        │   ├── ProjectResponse.java
        │   ├── TemplateResponse.java
        │   └── [Other DTOs...]
        ├── exception/
        │   ├── BuildSmartException.java
        │   ├── DuplicateProjectIdException.java
        │   ├── InvalidTemplateException.java
        │   ├── UnauthorizedAccessException.java
        │   ├── MissingRejectionReasonException.java
        │   └── GlobalExceptionHandler.java
        └── security/
            ├── JwtService.java
            ├── JwtAuthenticationFilter.java
            └── CustomUserDetailsService.java
```

---

## 🚀 Getting Started

### Prerequisites
- **Java 21** (JDK)
- **Maven 3.8+**
- **Node.js 18+** (for frontend)

### Backend Setup

```bash
# Navigate to backend directory
cd "Project Manager/backend"

# Build the project
mvn clean install

# Run the application
mvn spring-boot:run
```

The backend will start at `http://localhost:8080/api`

### Frontend Setup

```bash
# Navigate to frontend directory
cd "Project Manager"

# Install dependencies
npm install

# Start development server
npm run dev
```

The frontend will start at `http://localhost:3000`

### Access Points
- **API**: http://localhost:8080/api
- **Swagger UI**: http://localhost:8080/api/swagger-ui.html
- **H2 Console**: http://localhost:8080/api/h2-console

---

## 📚 API Documentation

### Authentication
```
POST /api/auth/login
{
  "email": "j.anderson@buildsmart.com",
  "password": "password123"
}
```

### Templates
```
GET  /api/v1/templates           # Get all templates
GET  /api/v1/templates/{id}      # Get template by ID
```

### Projects
```
POST /api/v1/projects            # Create project (PM only)
GET  /api/v1/projects            # Get all projects
GET  /api/v1/projects/{id}       # Get project by ID
GET  /api/v1/projects/{id}/milestones  # Get milestones
GET  /api/v1/projects/{id}/tasks       # Get tasks (filtered by dept)
```

### Approvals
```
POST /api/v1/approvals                    # Create approval request
GET  /api/v1/approvals/pending            # Get pending (PM only)
POST /api/v1/approvals/{id}/approve       # Approve (PM only)
POST /api/v1/approvals/{id}/reject        # Reject (PM only, reason required)
```

### Notifications
```
GET   /api/v1/notifications              # Get my notifications
GET   /api/v1/notifications/unread-count # Get unread count
PATCH /api/v1/notifications/{id}/read    # Mark as read
```

---

## 👥 Sample Users

| User ID | Name | Email | Role | Password |
|---------|------|-------|------|----------|
| PM001 | John Anderson | j.anderson@buildsmart.com | Project Manager | password123 |
| FIN001 | Sarah Mitchell | s.mitchell@buildsmart.com | Finance Officer | password123 |
| VEN001 | Michael Chen | m.chen@buildsmart.com | Vendor | password123 |
| SE001 | David Kumar | d.kumar@buildsmart.com | Site Engineer | password123 |
| SO001 | Emily Roberts | e.roberts@buildsmart.com | Safety Officer | password123 |

---

## 🔢 ID Formats

### Project IDs
- **Format**: `CHEBS26001`, `CHEBS26002`, `CHEBS26003`...
  - `CHE` = Chennai
  - `BS` = BuildSmart
  - `26` = Year (2026)
  - `001` = Auto-increment (3 digits)

### Task IDs
- Format: `{DeptCode}BS{Number}`
- Examples: `FINBS01`, `VENBS01`, `SEBS01`, `SOBS01`

### Milestone IDs
- Format: `{ProjectID}-MS{Number}`
- Example: `CHEBS26001-MS01`, `CHEBS26001-MS02`

---

## 🔐 RBAC & Security

### Role Permissions

| Permission | PM | FIN | VEN | SE | SO |
|------------|:--:|:---:|:---:|:--:|:--:|
| View Templates | ✅ | ✅ | ✅ | ✅ | ✅ |
| Create Project | ✅ | ❌ | ❌ | ❌ | ❌ |
| View All Tasks | ✅ | ❌ | ❌ | ❌ | ❌ |
| View Own Tasks | ✅ | ✅ | ✅ | ✅ | ✅ |
| Request Approval | ❌ | ✅ | ✅ | ✅ | ✅ |
| Approve/Reject | ✅ | ❌ | ❌ | ❌ | ❌ |
| Update Milestones | ✅ | ❌ | ❌ | ❌ | ❌ |

### Department Isolation
- **Non-PM users can ONLY see their own department's tasks**
- **Notifications are private to each user**
- **No cross-department data visibility**

---

## ⚠️ Exception Handling

| Exception | Code | Description |
|-----------|------|-------------|
| Duplicate Project ID | ERR_DUP_PROJECT | Project ID already exists |
| Duplicate Task ID | ERR_DUP_TASK | Task ID already exists |
| Invalid Template | ERR_INVALID_TEMPLATE | Template not found |
| Unauthorized Access | ERR_UNAUTHORIZED | No permission |
| Invalid Date Range | ERR_INVALID_DATES | End date before start |
| Approval Not Permitted | ERR_APPROVAL_DENIED | Non-PM trying to approve |
| Missing Rejection Reason | ERR_REJECTION_REASON_REQUIRED | Rejection without reason |

---

## 📄 License

This project is proprietary software for BuildSmart Construction Management System.

---

## 🤝 Support

For questions or issues, contact the BuildSmart development team.
