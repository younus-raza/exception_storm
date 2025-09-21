## ⚡ Exception Storm Demo
Illustrating the Impact of an Exception Storm on a Java Application. The repository includes the code demonstrated in the article titled "How an Exception Storm Can Cripple a Java Application."

[Exception Storms and Memory Leaks](https://younusraza.tech/posts/exception-storms-and-memory-leaks)

## 📝 Background
In Java applications with high user engagement, an influx of exceptions, including seemingly innocuous ones such as InvalidParameterException, can result in latent memory issues. This specific scenario, known as an Exception Storm, transpires when exceptions travel through the program stack, generating resource-intensive stack traces. Subsequently, logging mechanisms store and maintain connections to these stack traces. Consequently, the logging framework's storage capacity expands, preserving links to application entities. As a result, the memory management system struggles to free up memory, eventually leading to a depletion of available heap space. Ultimately, this sequence of events culminates in the application crashing due to an OutOfMemoryError.
This repository encompasses code that replicates and dissects this sequence of cascading malfunctions.

## Prerequizites
Verify Java and Gradle are setup.
I am using [SDKMAN](https://sdkman.io/) to manage jdk
    ```sh
    sdk version
    gradle -v
    ```
## Quick Start
```sh
git clone https://github.com/younus-raza/exception_storm.git
cd exception_storm
./gradlew build
```
### Run gigantic input without causing exception storm
```sh
 ./gradlew run  
```
#### Output
```
Calculating task graph as configuration cache cannot be reused because file 'app/build.gradle.kts' has changed.

> Task :app:run
[01:28:50] [INFO ] App - Application started!
[01:28:50] [INFO ] App - Application completed

BUILD SUCCESSFUL in 735ms
3 actionable tasks: 3 executed
Configuration cache entry stored.
```
### Run gigantic input causing exception storm
```sh
./gradlew runAppWithExceptionStorm 
```
#### Output
```
Calculating task graph as no cached configuration is available for tasks: runAppWithExceptionStorm
<=========----> 75% EXECUTING [1s]
> :app:runAppWithExceptionStorm

Exception: java.lang.OutOfMemoryError thrown from the UncaughtExceptionHandler in thread "main"
```