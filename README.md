# Java Custom Data Structure Implementations

Two from-scratch, systems-level Java data structure implementations built without relying on standard library collection or string helpers, complete with JUnit 5 test suites.

## Implemented Data Structures

### 1. Chunked Linked-List String (`MyStr`, `Elm`, `IString`)
An unrolled linked-list string representation that stores characters in fixed-capacity 4-character nodes (`Elm`) linked sequentially, implemented without using Java's `String` or `StringBuilder` internally:
- **Core Operations:** `length`, `charAt`, `subString` (single-index & range), `concat`, `append` (char & sequence), `clear`, and `toCharArray`.
- **Search & Transformation:** `contains`, `indexOf` (with offset), `replace` (char & substring), `split` (delimiter & limit), `remove`, `trim`, `toUpperCase`, and `toLowerCase`.

### 2. Dynamic Open-Addressing Hash Table (`_hashedDictionary`, `Entry`, `IHashTable`, `MODE`)
A generic key-value dictionary backed by an open-addressed hash table:
- **Collision Resolution:** Configurable between **Linear Probing** (`MODE.LINEAR`) and **Quadratic Probing** (`MODE.QUADRATIC`).
- **Tombstone Deletion:** Uses sentinel `DELETED` entries to preserve probe chains across `remove` operations.
- **Prime-Number Dynamic Resizing:** Automatically expands to the next prime capacity when load factor exceeds `0.5` and shrinks to the previous prime capacity when load factor drops below `0.5`.

## Project Structure

```text
java-custom-ds-implementations/
├── .gitignore
├── build.gradle
├── settings.gradle
├── README.md
└── src/
    ├── main/java/
    │   ├── Elm.java                 # 4-character node block for unrolled string storage
    │   ├── Entry.java               # Generic key-value pair for hash table slots
    │   ├── IHashTable.java          # Hash dictionary interface
    │   ├── IString.java             # Custom string interface
    │   ├── MODE.java                # Collision probing mode enum (LINEAR, QUADRATIC)
    │   ├── MyStr.java               # Unrolled linked-list string implementation
    │   └── _hashedDictionary.java   # Open-addressing hash table with prime resizing
    └── test/java/
        ├── MyStrTest.java           # JUnit 5 tests for MyStr
        └── _hashedDictionaryTest.java # JUnit 5 tests for linear & quadratic probing
```

## Running Tests

### Prerequisites
- Java Development Kit (JDK) 11 or higher
- Gradle 7+ (or JUnit 5 Console Launcher)

```bash
gradle test
```
