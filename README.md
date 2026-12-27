# Java Programming

Java practice programs: patterns, loops, recursion, arrays and a MySQL example.

## Run a program

```bash
javac prac6.java
java prac6
```

## Programs

| File | What it does |
|---|---|
| `first.java`, `prac2.java`, `prac3.java`, `prac6.java` | Star patterns |
| `prac.java` | Triangle of 1s and 0s |
| `prac4.java`, `prac5.java` | Number pyramids |
| `prac7.java` | Factorial with a loop |
| `prac8.java` | Factorial with recursion |
| `Uno.java` | Raises one number to the power of another |
| `Dos.java` | Finds a number in a 2D array |
| `Tres.java` | Reads and prints a name |
| `Quad.java` | Builds a string with `StringBuilder` |
| `MySQLDatabaseOperations.java` | Adds a farmer and a product to MySQL, then lists the farmers |

`1.py` is an empty file.

## The MySQL example

You need a local MySQL database called `agriproduct` with `Farmer` and `Product` tables, and the [MySQL Connector/J](https://dev.mysql.com/downloads/connector/j/) jar file. The table setup isn't in this repo.

The program reads the password from an environment variable, so it never goes in the code:

```bash
export MYSQL_PASSWORD="your-password"        # PowerShell: $env:MYSQL_PASSWORD = "your-password"
javac MySQLDatabaseOperations.java
java -cp ".:mysql-connector-j.jar" MySQLDatabaseOperations     # Windows: use ; instead of :
```

Change `mysql-connector-j.jar` to the name of the file you downloaded.

---

Made by Arya Borhade. More projects on [my portfolio](https://arya-borhade.vercel.app/).
