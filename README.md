# 📒 Phonebook (Java Console App)

A simple command-line phonebook built in Java using a `HashMap`. Add, search, delete and sort contacts, and export them to a text file.

**Made by Pranav Arun**

## Features

- Add a contact (with name and phone number validation)
- Replace the number of an existing contact (with confirmation)
- View all contacts
- Search for a contact by name
- Delete a contact
- View contacts sorted alphabetically (case-insensitive, via `TreeMap`)
- Export all contacts to `phonebook.txt`

## Concepts Used

- `HashMap` and `TreeMap` (Java Collections)
- Regular expressions for input validation
- File I/O with `FileWriter` and `PrintWriter`
- try-with-resources
- Modular, method-based design

## Requirements

- Java JDK 8 or higher

## How to Run

```bash
# Clone the repository
git clone https://github.com/<your-username>/<your-repo-name>.git
cd <your-repo-name>

# Compile
javac PhoneBookHashMap.java

# Run
java PhoneBookHashMap
```

## Menu

```
===== PHONEBOOK =====
1 - Add an entry
2 - View all entries
3 - Search for an entry by name
4 - Delete an entry
5 - View entries sorted by name
6 - Write entries to a file (phonebook.txt)
7 - Exit
```

## Example

```
Your choice: 1
Enter a name: Pranav Arun
Enter the phone number: +971 50 123 4567
Entry saved.
```

## Validation Rules

- **Name:** letters, spaces, hyphens and apostrophes only
- **Phone number:** optional leading `+`, digits, spaces, dots, dashes and brackets, with 7 to 15 digits in total

## Notes

- Data is stored in memory only; it is lost when the program exits unless you export it with option 6.
- Names are case-sensitive for search and delete (`Ali` and `ali` are different entries).

## Future Improvements

- Load contacts back from `phonebook.txt` on startup
- Case-insensitive search
- Partial-name search
- GUI version

## Author

**Pranav Arun**
