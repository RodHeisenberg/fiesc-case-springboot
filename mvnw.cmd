@ECHO OFF
set DIR=%~dp0
SET JAVA_EXE=java
"%JAVA_EXE%" -cp "%DIR%\.mvn\wrapper\maven-wrapper.jar" org.apache.maven.wrapper.MavenWrapperMain %*
