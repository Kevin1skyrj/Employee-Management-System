@ECHO OFF
SETLOCAL ENABLEDELAYEDEXPANSION

REM Determine script directory
SET SCRIPT_DIR=%~dp0
IF "%SCRIPT_DIR%"=="" SET SCRIPT_DIR=.

PUSHD "%SCRIPT_DIR%" >NUL

SET WRAPPER_JAR=.mvn\wrapper\maven-wrapper.jar
SET WRAPPER_PROPERTIES=.mvn\wrapper\maven-wrapper.properties

IF NOT EXIST "%WRAPPER_JAR%" (
  IF NOT EXIST ".mvn\wrapper" MKDIR ".mvn\wrapper"
  powershell -Command "Invoke-WebRequest -UseBasicParsing -Uri https://repo.maven.apache.org/maven2/org/apache/maven/wrapper/maven-wrapper/3.3.1/maven-wrapper-3.3.1.jar -OutFile '.\%WRAPPER_JAR%'"
)

SET MAVEN_PROJECTBASEDIR=%CD%
java -Dmaven.multiModuleProjectDirectory="%MAVEN_PROJECTBASEDIR%" -cp "%WRAPPER_JAR%" org.apache.maven.wrapper.MavenWrapperMain %*

POPD >NUL
