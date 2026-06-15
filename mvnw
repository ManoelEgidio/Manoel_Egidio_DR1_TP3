#!/bin/sh
set -e
basedir=$(CDPATH= cd -- "$(dirname -- "$0")" && pwd)
jar="$basedir/.mvn/wrapper/maven-wrapper.jar"
url="https://repo.maven.apache.org/maven2/org/apache/maven/wrapper/maven-wrapper/3.3.2/maven-wrapper-3.3.2.jar"
[ -f "$jar" ] || curl -fsSL "$url" -o "$jar"
exec "${JAVA_HOME:+$JAVA_HOME/bin/}java" -classpath "$jar" -Dmaven.multiModuleProjectDirectory="$basedir" org.apache.maven.wrapper.MavenWrapperMain "$@"
