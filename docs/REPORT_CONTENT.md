# Learning Progress Tracker - Final Project Report

---

## Cover Page

**Project Title:** Learning Progress Tracker

**Github URL:** [Your GitHub Repository URL]

**Group#:** [Your Group Number]

| Name | Student ID |
|------|-----------|
| Student 1 | (ID) |
| Student 2 | (ID) |
| Student 3 | (ID) |

**Date of Submission:** December 12, 2025

---

## Table of Work

| Task | Student-1 | Student-2 | Student-3 |
|------|-----------|-----------|-----------|
| Project Description | X | | |
| Use Cases Diagram(s) and description | X | X | |
| Sequence Diagrams | | X | X |
| Class diagram(s) | X | | X |
| Implementation | X | X | X |
| Conclusion | | | X |

---

## Table of Contents

1. System Analysis
   - Project Description
   - Use Case Diagram and Descriptions
2. System Design
   - Class Diagram
   - Sequence Diagrams
3. SOLID Principles Compliance
4. Conclusion
5. Appendix

---

# 1. System Analysis

## 1.1 Project Description

### General Description

The **Learning Progress Tracker** is a desktop application designed to help students and lifelong learners monitor their study activities and track daily learning progress. The application provides a simple yet effective way to organize study topics, log study sessions, and visualize progress toward learning goals.

### Goals

1. **Organization**: Enable users to create and manage study topics with names, categories, and target hours
2. **Progress Tracking**: Allow users to log daily study time for each topic with optional notes
3. **Completion Management**: Provide functionality to mark topics as completed when goals are achieved
4. **Visualization**: Display a comprehensive dashboard with progress statistics and summaries
5. **Persistence**: Save and load data locally to maintain progress across sessions

### Benefits

- **Improved Study Habits**: Visual tracking motivates consistent study behavior
- **Goal Achievement**: Clear targets help users stay focused on learning objectives
- **Time Management**: Understanding time spent helps optimize study schedules
- **Progress Awareness**: Dashboard provides instant insight into overall learning progress
- **Data Persistence**: No data loss between application sessions

### Special Requirements

**Performance:**
- Application should load within 2 seconds
- Data operations should complete within 500ms
- Support for up to 100 topics and 1000 progress entries

**Interfaces:**
- Console-based user interface for simplicity and portability
- Menu-driven navigation for ease of use

**Constraints:**
- Java 8 or higher runtime environment required
- Local file system access for data persistence
- Single-user application (no network requirements)

**Reliability:**
- Auto-save after each data modification
- Graceful handling of corrupted data files
- Input validation for all user entries

---

## 1.2 Use Case Diagram

[Insert Use Case Diagram Image Here - generated from `diagrams/use_case_diagram.puml`]

### Use Case Descriptions

---

#### UC01: Add Study Topic

| Field | Description |
|-------|-------------|
| **UC Reference** | UC01 |
| **Name** | Add Study Topic |
| **Overview** | User creates a new study topic by providing a name, selecting a category, and setting a target number of hours to study. The system generates a unique ID and saves the topic. |
| **Related Use Cases** | UC05 (Save Data) - included after topic creation |
| **Actors** | User |
| **Preconditions** | Application is running |
| **Postconditions** | New topic is created and saved to persistent storage |
| **Main Flow** | 1. User selects "Add Study Topic" from menu<br>2. User enters topic name<br>3. User selects category from list<br>4. User enters goal hours<br>5. System creates topic with unique ID<br>6. System saves topics to file<br>7. System confirms success to user |
| **Alternative Flows** | 4a. Invalid hours entered - system shows error, returns to step 4 |

---

#### UC02: Log Study Progress

| Field | Description |
|-------|-------------|
| **UC Reference** | UC02 |
| **Name** | Log Study Progress |
| **Overview** | User records study time spent on a specific topic. The system creates a progress entry with the current date, hours studied, and optional notes. |
| **Related Use Cases** | UC05 (Save Data) - included after logging progress |
| **Actors** | User |
| **Preconditions** | At least one topic exists |
| **Postconditions** | New progress entry is created and saved |
| **Main Flow** | 1. User selects "Log Study Progress" from menu<br>2. System displays list of topics<br>3. User selects a topic<br>4. User enters hours studied<br>5. User optionally enters notes<br>6. System creates progress entry<br>7. System saves progress to file<br>8. System shows updated progress percentage |
| **Alternative Flows** | 2a. No topics exist - system shows message, returns to menu |

---

#### UC03: Mark Topic as Completed

| Field | Description |
|-------|-------------|
| **UC Reference** | UC03 |
| **Name** | Mark Topic as Completed |
| **Overview** | User marks an active study topic as completed, indicating they have finished studying that subject regardless of the actual hours spent versus the goal. |
| **Related Use Cases** | UC05 (Save Data) - included after marking complete |
| **Actors** | User |
| **Preconditions** | At least one active (non-completed) topic exists |
| **Postconditions** | Selected topic is marked as completed |
| **Main Flow** | 1. User selects "Mark Topic as Completed" from menu<br>2. System displays list of active topics with progress<br>3. User selects a topic<br>4. System marks topic as completed<br>5. System saves topics to file<br>6. System confirms completion to user |
| **Alternative Flows** | 2a. No active topics - system shows message, returns to menu |

---

#### UC04: View Dashboard Summary

| Field | Description |
|-------|-------------|
| **UC Reference** | UC04 |
| **Name** | View Dashboard Summary |
| **Overview** | User views a comprehensive summary of their learning progress including total topics, completion counts, total hours studied, and average progress percentage. |
| **Related Use Cases** | UC06 (Load Data) - extends to refresh data |
| **Actors** | User |
| **Preconditions** | Application is running |
| **Postconditions** | Dashboard information is displayed |
| **Main Flow** | 1. User selects "View Dashboard" from menu<br>2. System retrieves all topics<br>3. System retrieves all progress entries<br>4. System calculates statistics<br>5. System displays dashboard with:<br>   - Total topics count<br>   - Completed topics count<br>   - Active topics count<br>   - Total hours studied<br>   - Average progress percentage<br>   - Today's study summary |

---

#### UC05: Save Data

| Field | Description |
|-------|-------------|
| **UC Reference** | UC05 |
| **Name** | Save Data |
| **Overview** | System persists all topics and progress entries to JSON files in the user's home directory. This is typically triggered automatically after data modifications. |
| **Related Use Cases** | Included by UC01, UC02, UC03 |
| **Actors** | System (automatic) |
| **Preconditions** | Data exists in memory |
| **Postconditions** | Data is written to JSON files |
| **Main Flow** | 1. System converts topics to JSON format<br>2. System writes topics to topics.json<br>3. System converts progress entries to JSON format<br>4. System writes entries to progress.json<br>5. System confirms save success |
| **Alternative Flows** | 2a. Write fails - system logs error, notifies user |

---

#### UC06: Load Data

| Field | Description |
|-------|-------------|
| **UC Reference** | UC06 |
| **Name** | Load Data |
| **Overview** | System loads previously saved topics and progress entries from JSON files when the application starts. |
| **Related Use Cases** | Extends UC04 (View Dashboard) |
| **Actors** | System (automatic at startup) |
| **Preconditions** | Application is starting |
| **Postconditions** | Data is loaded into memory (or empty collections if no saved data) |
| **Main Flow** | 1. System checks for topics.json file<br>2. If exists, system reads and parses topics<br>3. System checks for progress.json file<br>4. If exists, system reads and parses progress entries<br>5. System populates internal data structures<br>6. System displays welcome message |
| **Alternative Flows** | 2a. File not found - system starts with empty data |

---

# 2. System Design

## 2.1 Class Diagram

[Insert Class Diagram Image Here - generated from `diagrams/class_diagram.puml`]

### Class Descriptions

#### Model Layer

| Class | Description |
|-------|-------------|
| **Category** | Enumeration defining study topic categories (PROGRAMMING, MATHEMATICS, LANGUAGE, SCIENCE, OTHER) |
| **StudyTopic** | Represents a study topic with id, name, category, goal hours, completion status, and creation date |
| **ProgressEntry** | Represents a study session log with id, topic reference, date, hours studied, and notes |
| **DashboardData** | Data transfer object containing dashboard statistics |

#### Service Layer (Interfaces)

| Interface | Description |
|-----------|-------------|
| **ITopicService** | Defines operations for managing study topics |
| **IProgressService** | Defines operations for logging and retrieving progress |
| **IDashboardService** | Defines operations for generating statistics |

#### Service Layer (Implementations)

| Class | Description |
|-------|-------------|
| **TopicService** | Implements topic management with persistence integration |
| **ProgressService** | Implements progress tracking with persistence integration |
| **DashboardService** | Implements statistics calculation using topic and progress services |

#### Persistence Layer

| Interface/Class | Description |
|-----------------|-------------|
| **IDataPersistence** | Defines contract for data save/load operations |
| **JsonDataPersistence** | Implements file-based JSON persistence |

#### UI Layer

| Class | Description |
|-------|-------------|
| **ConsoleUI** | Handles all user interaction through console menu |

#### Main Application

| Class | Description |
|-------|-------------|
| **LearningTrackerApp** | Entry point that initializes and wires all components |

---

## 2.2 Sequence Diagrams

### UC01: Add Study Topic
[Insert Sequence Diagram Image - from `diagrams/sequence_UC01_add_topic.puml`]

### UC02: Log Study Progress
[Insert Sequence Diagram Image - from `diagrams/sequence_UC02_log_progress.puml`]

### UC03: Mark Topic as Completed
[Insert Sequence Diagram Image - from `diagrams/sequence_UC03_mark_completed.puml`]

### UC04: View Dashboard Summary
[Insert Sequence Diagram Image - from `diagrams/sequence_UC04_view_dashboard.puml`]

### UC05: Save Data
[Insert Sequence Diagram Image - from `diagrams/sequence_UC05_save_data.puml`]

### UC06: Load Data
[Insert Sequence Diagram Image - from `diagrams/sequence_UC06_load_data.puml`]

---

# 3. SOLID Principles Compliance

Our design strictly adheres to all five SOLID principles:

## Single Responsibility Principle (SRP)
Each class has exactly one reason to change:
- **StudyTopic**: Only manages topic data
- **ProgressEntry**: Only manages progress entry data
- **TopicService**: Only handles topic CRUD operations
- **ProgressService**: Only handles progress logging
- **DashboardService**: Only calculates statistics
- **JsonDataPersistence**: Only handles file I/O
- **ConsoleUI**: Only handles user interaction

## Open/Closed Principle (OCP)
The system is open for extension but closed for modification:
- New persistence mechanisms can be added by implementing `IDataPersistence`
- New service implementations can be added without modifying existing code
- The interface-based design allows easy extension

## Liskov Substitution Principle (LSP)
All implementations can substitute their interfaces:
- `TopicService` properly implements all `ITopicService` methods
- `ProgressService` properly implements all `IProgressService` methods
- `JsonDataPersistence` properly implements all `IDataPersistence` methods

## Interface Segregation Principle (ISP)
Interfaces are focused and cohesive:
- `ITopicService`: Only topic-related operations
- `IProgressService`: Only progress-related operations
- `IDashboardService`: Only statistics operations
- `IDataPersistence`: Only persistence operations

## Dependency Inversion Principle (DIP)
High-level modules depend on abstractions:
- `TopicService` depends on `IDataPersistence`, not `JsonDataPersistence`
- `DashboardService` depends on `ITopicService` and `IProgressService`
- `ConsoleUI` depends on service interfaces, not implementations
- All dependencies are injected through constructors

---

# 4. Conclusion

## Work Summary

The Learning Progress Tracker project successfully implements a functional desktop application for tracking study progress. Key accomplishments include:

1. **Complete UML Design**: Created comprehensive use case, class, and sequence diagrams using standard UML notation
2. **SOLID-Compliant Architecture**: Designed a clean, maintainable architecture following all five SOLID principles
3. **Full Implementation**: Developed all planned features including topic management, progress logging, and dashboard statistics
4. **Data Persistence**: Implemented JSON-based file storage for data persistence across sessions

## Difficulties Encountered

1. **Interface Design**: Balancing interface granularity to satisfy ISP while maintaining practical usability
2. **JSON Parsing**: Implementing JSON parsing without external libraries required careful string manipulation
3. **Statistics Calculation**: Ensuring accurate progress percentage calculations across all scenarios

## Recommendations

1. **GUI Enhancement**: Consider adding a graphical user interface using JavaFX or Swing for improved user experience
2. **Database Integration**: Replace JSON file storage with SQLite for better scalability
3. **Export Features**: Add ability to export progress reports to PDF or CSV
4. **Reminder System**: Implement study reminders and notifications
5. **Multi-User Support**: Extend to support multiple user profiles

---

# 5. Appendix

## A. Project Structure

```
src/main/java/tracker/
├── LearningTrackerApp.java          # Main entry point
├── model/
│   ├── Category.java                # Category enumeration
│   ├── DashboardData.java           # Dashboard DTO
│   ├── ProgressEntry.java           # Progress entry model
│   └── StudyTopic.java              # Study topic model
├── service/
│   ├── IDashboardService.java       # Dashboard interface
│   ├── IProgressService.java        # Progress interface
│   ├── ITopicService.java           # Topic interface
│   ├── DashboardService.java        # Dashboard implementation
│   ├── ProgressService.java         # Progress implementation
│   └── TopicService.java            # Topic implementation
├── persistence/
│   ├── IDataPersistence.java        # Persistence interface
│   └── JsonDataPersistence.java     # JSON persistence implementation
└── ui/
    └── ConsoleUI.java               # Console user interface
```

## B. How to Run

1. Compile all Java files:
   ```
   javac -d out src/main/java/tracker/**/*.java src/main/java/tracker/*.java
   ```

2. Run the application:
   ```
   java -cp out tracker.LearningTrackerApp
   ```

## C. Data Storage Location

Data is stored in JSON format at:
- Topics: `~/.learning-tracker/topics.json`
- Progress: `~/.learning-tracker/progress.json`
