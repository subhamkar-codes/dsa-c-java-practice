
## Folder structure

```text


├── c/
│   └── README.md
│
└── java/
    └── README.md
```

# DSA Practice in C and Java

My Data Structures and Algorithms practice programs, written first in C and then translated into Java. I wrote the C versions to understand how each structure works at a low level, and I'm using the Java translations to learn Java while practising the same concepts.

## Folders

| Folder | Language | What's inside |
| --- | --- | --- |
| [`c/`](c/) | C | The original DSA programs |
| [`java/`](java/) | Java | The same programs translated to Java, with some extra checks and methods |

Each folder has its own README with a file-by-file table and compile instructions.

## Topics covered

- Arrays: insertion, deletion, array ADT
- Searching: linear search and binary search
- Time complexity basics
- Singly linked lists: traversal, insertion, deletion
- Circular linked lists
- Doubly linked lists
- Stacks in an array: `push`, `pop`, `peek`, top and bottom

## How the two versions differ

The Java files follow the C files closely, but some of them fix problems in the C code or add safety checks. For example, the Java stack checks for an empty stack before reading the top, and the Java array deletion performs an actual deletion. Each Java file notes its changes in the source, and the Java README lists the main ones.

## Running a program

Each file is a standalone program. See the README inside each folder for the exact commands:

- C: compile with GCC, e.g. `gcc file.c -o file`
- Java: compile with the JDK, e.g. `javac File.java` then `java File`

## Notes

- These programs are for learning and practice, not production code.
- New topics are added to both folders as I work through them.
