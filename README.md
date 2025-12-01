# Multi-Module Maven Project Sample

This is a sample multi-module Maven project designed to help you understand how Maven multi-module projects work, how modules depend on each other, and how to structure a project with multiple modules.

## 📁 Project Structure

```
multi-module-sample/
├── pom.xml                 # Parent POM (packaging: pom)
├── child-1/                # Module 1: Service/Domain Layer
│   ├── pom.xml
│   └── src/main/java/com/example/
│       ├── model/
│       │   └── User.java           # User domain model
│       └── service/
│           └── UserService.java   # Business logic service
├── child-2/                # Module 2: Controller/API Layer
│   ├── pom.xml
│   └── src/main/java/com/example/
│       ├── controller/
│       │   └── UserController.java # Controller using child-1 services
│       ├── util/
│       │   └── UserPrinter.java    # Utility class
│       └── MultiModuleDemo.java    # Main application
└── README.md
```

## 🎯 Module Overview

### **child-1 Module** (Service/Domain Layer)
This module contains the core business logic and domain models:
- **`User.java`**: A simple domain model representing a user with id, name, and email
- **`UserService.java`**: A service class that manages user operations (create, read, delete)

**Purpose**: This module represents the foundational layer that other modules can depend on. It has no dependencies on other modules in this project.

### **child-2 Module** (Controller/API Layer)
This module depends on `child-1` and provides higher-level functionality:
- **`UserController.java`**: A controller that uses `UserService` from `child-1`
- **`UserPrinter.java`**: A utility class for formatting user output
- **`MultiModuleDemo.java`**: The main application demonstrating module interactions

**Purpose**: This module demonstrates how one module can depend on and use classes from another module.

## 🔗 Module Dependencies

```
child-2 ──depends on──> child-1
```

- `child-1` has **no dependencies** on other modules (it's independent)
- `child-2` **depends on** `child-1` (see `child-2/pom.xml`)

This dependency is declared in `child-2/pom.xml`:
```xml
<dependency>
    <groupId>ir.bpmellat</groupId>
    <artifactId>child-1</artifactId>
    <version>1.0-SNAPSHOT</version>
</dependency>
```

## 🛠️ Building the Project

### Prerequisites
- Java 24 (as specified in the POM files)
- Maven 3.6+ installed

### Build Commands

**Build all modules from the root:**
```bash
mvn clean install
```

This command will:
1. Build `child-1` first (since it has no dependencies)
2. Build `child-2` second (after `child-1` is built, since `child-2` depends on it)
3. Install both modules to your local Maven repository

**Build a specific module:**
```bash
# Build only child-1
cd child-1
mvn clean install

# Build only child-2 (will also build child-1 if needed)
cd child-2
mvn clean install
```

## 🚀 Running the Application

### Option 1: Using Maven Exec Plugin (Recommended)

From the root directory:
```bash
cd child-2
mvn exec:java -Dexec.mainClass="com.example.MultiModuleDemo"
```

### Option 2: Using Java Command

First, build the project:
```bash
mvn clean install
```

Then run:
```bash
java -cp "child-2/target/classes:child-1/target/classes" com.example.MultiModuleDemo
```

### Option 3: Using Maven from Root

You can also run it from the root with:
```bash
mvn -pl child-2 exec:java -Dexec.mainClass="com.example.MultiModuleDemo"
```

## 📚 Key Concepts Explained

### 1. **Parent POM**
The root `pom.xml` has `packaging` set to `pom`, which means it's a container for modules:
```xml
<packaging>pom</packaging>
<modules>
    <module>child-1</module>
    <module>child-2</module>
</modules>
```

### 2. **Module Inheritance**
Each child module inherits from the parent POM:
```xml
<parent>
    <groupId>ir.bpmellat</groupId>
    <artifactId>multi-module-sample</artifactId>
    <version>1.0-SNAPSHOT</version>
</parent>
```

This means:
- Properties (like Java version) are inherited
- Dependencies can be managed centrally
- Build configurations can be shared

### 3. **Inter-Module Dependencies**
When `child-2` needs to use classes from `child-1`, it declares a dependency:
- Maven automatically resolves this dependency
- The build order is determined by dependencies
- Classes from `child-1` are available in `child-2`'s classpath

### 4. **Build Order**
Maven automatically determines the correct build order:
1. Modules with no dependencies are built first
2. Dependent modules are built after their dependencies

In this project:
- `child-1` builds first (no dependencies)
- `child-2` builds second (depends on `child-1`)

## 🎓 Learning Points

1. **Separation of Concerns**: Each module has a specific responsibility
   - `child-1`: Domain models and business logic
   - `child-2`: Controllers and presentation logic

2. **Dependency Management**: Modules can depend on each other, but circular dependencies should be avoided

3. **Reusability**: `child-1` can be used by multiple modules if needed

4. **Independent Development**: Each module can be developed and tested independently

5. **Build Efficiency**: Maven only rebuilds modules that have changed or depend on changed modules

## 🔍 Exploring the Code

### Example: How child-2 Uses child-1

In `UserController.java` (child-2):
```java
import com.example.model.User;        // From child-1
import com.example.service.UserService; // From child-1

public class UserController {
    private final UserService userService; // Using service from child-1
    
    public UserController() {
        this.userService = new UserService(); // Instantiating from child-1
    }
}
```

This demonstrates that:
- `child-2` can import classes from `child-1`
- `child-2` can instantiate and use classes from `child-1`
- The dependency is resolved at compile time and runtime

## 📝 Common Maven Multi-Module Commands

```bash
# Build all modules
mvn clean install

# Build specific module and its dependencies
mvn -pl child-2 clean install

# Skip tests during build
mvn clean install -DskipTests

# Build only changed modules (requires reactor)
mvn clean install -amd -pl child-2

# See dependency tree
mvn dependency:tree

# See effective POM
mvn help:effective-pom
```

## 🐛 Troubleshooting

**Issue**: Compilation errors about missing classes from `child-1` in `child-2`
- **Solution**: Make sure `child-1` is built first: `mvn clean install` from root

**Issue**: "Could not find artifact" error
- **Solution**: Build the parent project first: `mvn clean install` from root

**Issue**: ClassNotFoundException at runtime
- **Solution**: Make sure both modules are in the classpath when running

## 🎯 Next Steps

To extend this project, you could:
1. Add more modules (e.g., `child-3` for database access)
2. Add shared dependencies in the parent POM
3. Add unit tests in each module
4. Create a web application module
5. Add Spring Framework for dependency injection
6. Add a REST API module

## 📖 Additional Resources

- [Maven Multi-Module Projects](https://maven.apache.org/guides/mini/guide-multi-module-projects.html)
- [Maven POM Reference](https://maven.apache.org/pom.html)
- [Maven Dependency Mechanism](https://maven.apache.org/guides/introduction/introduction-to-dependency-mechanism.html)

---

**Happy Learning! 🚀**

