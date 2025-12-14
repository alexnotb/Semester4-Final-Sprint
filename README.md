# Binary Search Tree Application

A Spring Boot application that allows users to create binary search trees from a series of numbers, visualize the resulting tree structure, and view previous tree results stored in a database.

## Project Information

- **Course**: Data Structures and Algorithms - Semester 4 Final Sprint
- **Java Version**: 21 LTS (upgraded from Java 17)
- **Framework**: Spring Boot 3.2.0
- **Build Tool**: Maven
- **Database**: H2 (in-memory)

## Features

### 1. User Input Interface (`/enter-numbers`)
- HTML page for entering a series of numbers
- Numbers are separated by commas
- Input validation with helpful error messages
- Modern, user-friendly interface

### 2. Processing Route (`/process-numbers`)
- Accepts the list of numbers from user input
- Constructs a binary search tree by inserting numbers sequentially
- Returns the tree structure in JSON format
- Stores both input numbers and resulting tree in the database

### 3. Previous Trees Display (`/previous-trees`)
- Retrieves and displays all previously created trees from the database
- Shows input numbers and corresponding tree structures
- Displays creation timestamp for each tree
- Sorted by most recent first

### 4. Database Storage
- All input numbers and tree structures are persisted in H2 database
- Automatic timestamps for tracking tree creation
- Support for querying previous results

### 5. Testing
- **20 comprehensive unit tests** covering:
  - Controller routes (7 tests)
  - Service business logic (5 tests)
  - Binary search tree implementation (8 tests)
- All tests passing ✅

## Requirements Met

✅ User Input Interface - Route `/enter-numbers` displays HTML page  
✅ Submit button to send numbers for processing  
✅ "Show Previous" button to view earlier trees  
✅ Processing Route - `/process-numbers` accepts and processes numbers  
✅ Constructs binary search tree sequentially  
✅ Returns JSON representation  
✅ Stores in database  
✅ Display Previous Trees - `/previous-trees` retrieves and displays from database  
✅ Testing - Includes at least 3 unit tests (20 tests implemented)  
✅ Database - Stores all input numbers and tree structures  

**Bonus**: Balanced BST creation feature implemented in `BinarySearchTree.createBalanced()`

## Technology Stack

- **Backend**: Spring Boot 3.2.0
- **Template Engine**: Thymeleaf
- **Database**: H2 (in-memory)
- **ORM**: Spring Data JPA
- **JSON Processing**: Jackson
- **Testing**: JUnit 5, Mockito
- **Build Tool**: Maven 3.9.6
- **Java**: OpenJDK 21 LTS

## Project Structure

```
src/
├── main/
│   ├── java/com/keyin/binarytree/
│   │   ├── BinaryTreeApplication.java          # Main Spring Boot application
│   │   ├── controller/
│   │   │   └── TreeController.java             # REST endpoints
│   │   ├── entity/
│   │   │   └── TreeData.java                   # JPA entity
│   │   ├── model/
│   │   │   ├── BinarySearchTree.java           # BST implementation
│   │   │   └── Node.java                       # Tree node
│   │   ├── repository/
│   │   │   └── TreeDataRepository.java         # Database access
│   │   └── service/
│   │       └── TreeService.java                # Business logic
│   └── resources/
│       ├── application.properties              # Configuration
│       └── templates/
│           ├── enter-numbers.html              # Input page
│           ├── tree-result.html                # Result display
│           └── previous-trees.html             # History page
└── test/
    └── java/com/keyin/binarytree/
        ├── controller/
        │   └── TreeControllerTest.java         # Controller tests (7 tests)
        ├── model/
        │   └── BinarySearchTreeTest.java       # BST tests (8 tests)
        └── service/
            └── TreeServiceTest.java            # Service tests (5 tests)
```

## How to Run

### Prerequisites
- Java 21 JDK installed
- Maven 3.9.6 or higher

### Build the Project
```bash
mvn clean package
```

### Run the Application
```bash
mvn spring-boot:run
```

Or run the JAR directly:
```bash
java -jar target/binarytree-app-1.0.0.jar
```

### Access the Application
Open your browser and navigate to:
- **Enter Numbers**: http://localhost:3000/enter-numbers
- **Previous Trees**: http://localhost:3000/previous-trees

## Running Tests

Run all unit tests:
```bash
mvn test
```

Test results:
- **Total Tests**: 20
- **Passed**: 20 ✅
- **Failed**: 0
- **Skipped**: 0

## Application Screenshots

### 1. Enter Numbers Page
The main interface where users can input numbers to create a binary search tree.

![Enter Numbers Page](screenshots/enter-numbers.png)

**Features:**
- Clean, modern interface with instructions
- Input field for comma-separated numbers
- Form validation with helpful error messages
- "Create Tree" button to process input
- "View Previous Trees" button to access history

### 2. Tree Result Page
Displays the created binary search tree structure in JSON format.

![Tree Result Page](screenshots/tree-result.png)

**Shows:**
- Confirmation message with tree ID
- Input numbers used to create the tree
- Complete tree structure in formatted JSON
- Navigation options to create another tree or view all trees

### 3. Previous Trees Page
View all previously created trees stored in the database.

![Previous Trees Page](screenshots/previous-trees.png)

**Features:**
- List of all stored trees with timestamps
- Each tree shows input numbers and JSON structure
- Sorted by most recent first
- Total count of trees in database
- "Create New Tree" button for quick access

## Usage Example

1. Navigate to http://localhost:3000/enter-numbers
2. Enter numbers separated by commas (e.g., `5, 3, 7, 1, 9, 4, 6`)
3. Click "Create Tree"
4. View the resulting BST in JSON format
5. Click "View All Trees" to see previous results
6. Click "Create Another Tree" to create more trees

## Example JSON Output

Input: `5, 3, 7, 1, 9`

Output:
```json
{
  "value": 5,
  "left": {
    "value": 3,
    "left": {
      "value": 1,
      "left": null,
      "right": null
    },
    "right": null
  },
  "right": {
    "value": 7,
    "left": null,
    "right": {
      "value": 9,
      "left": null,
      "right": null
    }
  }
}
```

## API Endpoints

### Web Routes
- `GET /enter-numbers` - Display input form
- `POST /process-numbers` - Process numbers and create BST
- `GET /previous-trees` - Display all previous trees

### API Routes
- `GET /api/tree/{id}` - Get specific tree by ID (JSON response)

## Database Schema

### TreeData Table
- `id` (Long) - Primary key, auto-generated
- `inputNumbers` (String) - Original input numbers as string
- `treeStructure` (Text) - JSON representation of the BST
- `createdAt` (LocalDateTime) - Timestamp of creation

## Features Implemented

### Binary Search Tree
- Sequential insertion maintaining BST property
- JSON serialization of tree structure
- Duplicate value handling (ignored)
- Balanced tree creation (bonus feature)

### User Interface
- Modern, responsive design
- Clear visual feedback
- Error handling and validation
- Easy navigation between pages

### Testing
- Comprehensive unit test coverage
- Tests for all three main routes
- Business logic validation
- BST algorithm correctness

## Java 21 Upgrade

This project was successfully upgraded from Java 17 to Java 21 LTS using the automated upgrade process:
- ✅ Code migrated using OpenRewrite
- ✅ All dependencies compatible
- ✅ No CVE vulnerabilities detected
- ✅ Code behavior validated (no changes)
- ✅ All tests passing

## Author

Semester 4 Final Sprint Project  
Data Structures and Algorithms Course
