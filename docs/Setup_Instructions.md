# Setup Instructions

## JDK used

```
java version "19.0.2" 2023-01-17
Java(TM) SE Runtime Environment (build 19.0.2+7-44)
Java HotSpot(TM) 64-Bit Server VM (build 19.0.2+7-44, mixed mode, sharing)
```

So I used JDK 19.

I checked with:

```bash
java -version
javac -version
```

Both commands need to work. If `javac` is not found, you only have the JRE installed, not the JDK.

## Hello World check

Before starting the project I ran a normal Hello World to make sure the setup was fine.

```java
public class HelloWorld {
    public static void main(String[] args) {
        System.out.println("Hello, LearnTrack!");
    }
}
```

```bash
javac HelloWorld.java
java HelloWorld
```

It printed `Hello, LearnTrack!`.

![img.png](img.png)

## Running LearnTrack

Terminal:

```bash
cd learntrack
mkdir out
javac -d out $(find src -name "*.java")
java -cp out com.airtribe.learntrack.Main
```

IDE: open the folder, make sure a JDK is selected in the project settings and run `Main.java`.
