# NeetCode 150 repository guide

Denis's Java solutions to the NeetCode 150, in the official list order.

## Language

- Talk to Denis in Spanish.
- Write READMEs, notes and commit messages in simple English.

## Rules

- Only add problems that Denis has already solved. Never write, complete or change a solution. If you see a mistake, tell Denis.
- Do not create empty folders for pending problems.
- Never ask for passwords or tokens in the chat.
- Never force push or delete anything without asking first.
- Do not commit `.class` files.

## Structure

```
neetcode-150/
├── README.md
├── CLAUDE.md
├── .gitignore
└── 01-arrays-and-hashing/
    └── 001-contains-duplicate/
        ├── Solution.java
        └── README.md
```

- Topic folders: `NN-topic-name`. Problem folders: `NNN-problem-name`.
- `NNN` is the position in the NeetCode 150 list, not the LeetCode number.
- The order of Arrays & Hashing (001 to 009) is in the main README.
- For any other topic, confirm the order with Denis before numbering.

## Adding a problem

1. Ask Denis for the code and wait for it. Save it unchanged as `Solution.java`.
2. Check that it compiles, keeping the output outside the repository: `javac -d "$(mktemp -d)" path/to/Solution.java`
3. Write the problem `README.md`: a summary in our own words (do not copy the statement), then Approach, Complexity, Alternatives and What I learned.
4. Update the main `README.md`: the solved count and the table row (solution link, time, space). For a new topic, add its table, with unsolved problems marked as Pending.
5. Make one commit per problem, in list order. Example: `Add 001 Contains Duplicate solution`.
6. Before pushing, show Denis the files, the commits and whether the repository is public or private. Wait for confirmation, then push `main`.
