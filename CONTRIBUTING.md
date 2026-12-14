
# Contributing to Employee Management System

First of all, thank you for your interest in contributing!

We welcome developers who want to improve this project by adding features,
fixing bugs, improving documentation, writing tests, or suggesting enhancements.

## 1. Before You Start

- Read the project README.md.
- Check existing GitHub issues before creating a new one.
- For major changes, open an issue and discuss your proposed implementation first.
- Make sure your changes do not introduce breaking changes without discussion.

## 2. Technology Stack

Backend:
- Java 21
- Spring Boot 3.5.x
- Spring Data JPA
- Spring Security
- MySQL

Frontend:
- React
- TypeScript
- Vite

## 3. Getting Started

Fork this repository to your GitHub account.

Clone your fork:

git clone https://github.com/YOUR_USERNAME/employee-management-system.git

Navigate into the project:

cd employee-management-system

Add the original repository as upstream:

git remote add upstream https://github.com/ORIGINAL_OWNER/employee-management-system.git

## 4. Create a Feature Branch

Always create a new branch for your changes.

Example:

git checkout -b feature/attendance-management

Branch naming conventions:

- feature/feature-name
- fix/bug-description
- docs/documentation-update
- test/test-description
- refactor/refactoring-description

## 5. Development Guidelines

Backend:
- Follow existing package and naming conventions.
- Keep controller, service and repository responsibilities separate.
- Use DTOs for API request and response models where appropriate.
- Handle exceptions properly.
- Avoid hardcoded credentials and configuration.
- Write unit tests for business logic.

Frontend:
- Use TypeScript wherever possible.
- Follow existing component structure.
- Keep components reusable.
- Handle API errors and loading states.

## 6. Commit Message Guidelines

Use meaningful commit messages.

Examples:

feat: add employee attendance module
fix: resolve employee update validation issue
docs: update API documentation
test: add employee service unit tests
refactor: improve employee service implementation

## 7. Testing

Before submitting your changes:

- Run backend tests.
- Run frontend tests when applicable.
- Verify the affected API endpoints.
- Ensure the application builds successfully.

## 8. Submit a Pull Request

Push your branch:

git push origin feature/attendance-management

Open a Pull Request against the main branch of this repository.

Include:
- What you changed.
- Why the change is required.
- Screenshots for UI changes.
- Tests performed.
- Related issue number.

## 9. Code Review

Maintainers will review your contribution.

Changes may be requested before merging.

Please be respectful and responsive during code reviews.

Thank you for helping improve this project!
