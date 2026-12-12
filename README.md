# AniStat
**AniStat is a Java-based anime watchlist platform which allows users to track, organize, rate & review  their anime.**

*In its current phase, Anistat is a local console-driven application which features basic data persistence. Current development strives to integrate important aspects such as an interactive frontend interface, relational database, and newer more appealing application features.*


## Current Features

**Watchlist Management**
- Add and remove anime
- Edit anime watch statuses
    - Plan to Watch, Watching, Completed
- Search for an Anime using case-insensitve title matching
- Prevent Duplicate Entries 

**Sorting and Filtering**
- Sort listed anime top down:
    - Newest First
    - Oldest First
    - Alphabetically
- Filter visible anime by their watch statuses
- Combine sorting & filtering for ideal viewing

**Ratings and Rankings**
- Assign anime ratings on a scale of 0.0 - 10.0
- Add/edit personal review descriptions of anime
- Automatically rank from highest rating to lowest rating score
- Easily distinguish between rated & unrated anime

**Data Persistence**
- Automatically save watchlist modifications to local storage.
- Restore previously saved data when restarting the application.
- Automatically create required storage files and directories.
- Handle malformed data entries during loading.


## Current Technology Stack
| Technology | Purpose |
|------------|---------|
| Java | Application development |
| JUnit Jupiter | Automated unit and integration testing |
| GitHub Actions | Continuous integration |
| Git & GitHub | Version control |
| Local text files | Persistent data storage |


## Current Program Architecture
| Class | Responsibility |
|------------|---------|
| Anime.java | Anime Data Model |
| DataManager.java | File handling & Data persistence |
| Watchlist.java | Watchlist management/application logic |
| SysNav.java | Console level navigation |
| Screen.java | Prototype .txt display logic |
| AniStat.java| Application driver/entry point |


## Setup

**Requirements**
- Java Development Kit (JDK 26 recommended)
- Git
- A desktop environment capable of opening local text files

**Installation**  

Clone the repo and open project directory.

>git clone https://github.com/JmacFSCode/AniStat.git  
cd AniStat

Compile and Run.
>javac -d bin src/*.java  
java -cp bin AniStat

Required local data files are automatically created when the application is initialized.

**Testing**  

Anistat currently includes 55 automated tests covering core application logic and data persistence.

| Test Class | Coverage |
|----------- | ---------|
|AnimeTest.java | Constructors, setters, default values, and object independence
|DataManagerTest.java | File creation, data loading, data saving, and malformed entries |
|WatchListTest.java | CRUD operations, searching, sorting, filtering, rankings, and persistence |

Latest Local Test Results: 55/55 Passing

GitHub Actions automatically compiles the application and executes the test suite on pushes and pull requests.

## Roadmap

### Phase 1 - Core Application Development

### Phase 2 - Backend Refactoring and Testing

### Phase 3 - Maven Integration

### Phase 4 - Backend & REST API Development

### Phase 5 - Database Integration

### Phase 6 - Web Development

### Phase 7 - Deployment

---

### Outcomes
AniStat serves as both a personal anime management application and a software engineering project focused on applying backend development principles, modular architecture, automated testing, API development, and database management.

Upon completion, Anistats capabilities will be expanded, offering services applicable to that of a unique creative real world application.

---
