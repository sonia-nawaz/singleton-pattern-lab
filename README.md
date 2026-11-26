# Lab 09 - Singleton Design Pattern

**Course:** Software Construction | **Class:** 5th Semester, Software Engineering
**University:** UET Abbottabad Campus | **Instructor:** Engr. Rizwan Shah

## Tasks

| Task | Package | Description |
|---|---|---|
| 1 | `task1` | `DatabaseConnectionManager`: lazy singleton, one shared DB connection for three modules |
| 2 | `task2` | `PrintSpooler`: shared FIFO print queue used by two labs |
| 3 | `task3` | `AuditLogger`: race condition in a naive singleton, fixed with double-checked locking |

## How to Run

1. Clone the repo and open it in NetBeans (Maven project)
2. Run each main class using right-click -> Run File:
   - `software.creational.singleton.task1.Task1Main`
   - `software.creational.singleton.task2.Task2Main`
   - `software.creational.singleton.task3.Task3Main`

Or from the terminal:

    mvn compile exec:java -Dexec.mainClass="software.creational.singleton.task1.Task1Main"

## Notes

- Task 3 first showed 5 different hash codes (race condition), then a single hash code after adding `volatile` + `synchronized`.
