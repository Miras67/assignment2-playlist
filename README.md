# Assignment 2: Playlist

## 1. What the Program Does

This Java program models the core of a music app using encapsulation and object relationships. `Artist` is an immutable class representing a musician with validated `name`, `genre`, and `debutYear` fields and an `isActiveIn(int year)` check. `Song` belongs to one `Artist`, validates its duration in seconds, and tracks `plays` and `likes` so that a song cannot receive more than one like per play. `Playlist` stores `Song` objects in a fixed-size array in order without gaps, supports duplicate rejection using `==`, shifting on `remove`, `moveUp`, `mostPlayed`, and returns a defensive copy from `getSongs()`. Invalid inputs never throw exceptions and are replaced with safe unknown values.

![UML Class Diagram](docs/classes.png)

## 2. How to Compile and Run

From the repository root (Java 17 or newer, no package declaration):

```bash
javac -d out src/*.java
java -cp out Main
java -cp out LabTests
```

### Main Output

![Main output](docs/screenshots/main.png)

### LabTests Output

![LabTests output](docs/screenshots/tests.png)

## 3. Design Questions and Bug Fix

**Why may `getArtist()` return the object itself, while `getSongs()` must return a new array?**
`Artist` is immutable: all of its fields are `private final` and it has no setters, so returning the direct reference does not allow external code to change the artist's state. A Java array is mutable, so returning the internal `songs` array directly would let callers overwrite cells (for example, `arr[0] = null`), breaking `count` and leaving gaps inside the playlist.

**Why is the link between `Playlist` and `Song` an aggregation?**
A `Song` object is created outside `Playlist`, keeps its own `plays` and `likes` state, and can belong to several playlists at the same time. Removing a song from a playlist or discarding the playlist does not destroy the `Song` object itself.

**One bug I met and how I fixed it:**
When creating the Java classes in IntelliJ IDEA, the destination directory dialog defaulted to the project root folder instead of `src/`, which would have prevented `javac -d out src/*.java` from finding the source files; I fixed it by explicitly selecting `src/` and confirming all five `.java` files sit inside `src/`.

## 4. AI Use

Used Gemini to draft the initial implementations of `Artist.java`, `Song.java`, `Playlist.java`, `Main.java`, and `LabTests.java`, step-by-step guidance for the UML diagram, and the `README.md` structure. Local AI inline code completion in IntelliJ IDEA was turned off in Settings (`Editor > General > Code Completion > Inline`). All code was compiled, tested, and pushed manually.   
Author: Miras67
