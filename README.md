# Language Inheritance Demo

This is a small Java project that demonstrates inheritance and method overriding using a set of language classes.

## What It Does

The program models several language families and prints basic information about each one, including:

- language name
- number of speakers
- region where it is mainly spoken
- word order
- a custom fact for Mayan languages

## Files

- `Language.java` - base class and `main` method
- `Mayan.java` - subclass with an overridden `getInfo()` method
- `SinoTibetan.java` - subclass for Sino-Tibetan languages
- `Afroasiatic.java` - subclass for Afroasiatic languages
- `.vscode/tasks.json` - VS Code build and run tasks

## How To Run

Open the `Documents` folder in VS Code or use Terminal from that folder.

### Compile

```bash
cd /Users/davidtran/Documents
javac Language.java
```

### Run

```bash
java Language
```

## VS Code Tasks

If you open `Documents` as the workspace folder, you can use the included tasks:

- `Build Java Language` compiles the project
- `Run Java Language` compiles and runs it

## Notes

- The Java files need to stay in the same folder so the compiler can find the related classes.
- If you run `javac` from your home directory, it will fail unless you give the full path to the file.
