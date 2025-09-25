#!/bin/sh
MVNW_HOME="$(cd "`dirname "$0"`"; pwd)"
JAVA_EXEC="`which java`"
exec "$JAVA_EXEC" -cp "$MVNW_HOME/.mvn/wrapper/maven-wrapper.jar" org.apache.maven.wrapper.MavenWrapperMain "$@"
