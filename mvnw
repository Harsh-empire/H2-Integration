#!/bin/sh
# ----------------------------------------------------------------------------
# Licensed to the Apache Software Foundation (ASF) under one
# or more contributor license agreements.  See the NOTICE file
# distributed with this work for additional information
# regarding copyright ownership.  The ASF licenses this file
# to you under the Apache License, Version 2.0 (the
# "License"); you may not use this file except in compliance
# with the License.  You may obtain a copy of the License at
#
#    http://www.apache.org/licenses/LICENSE-2.0
#
# Unless required by applicable law or agreed to in writing,
# software distributed under the License is distributed on an
# "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY
# KIND, either express or implied.  See the License for the
# specific language governing permissions and limitations
# under the License.
# ----------------------------------------------------------------------------

# ----------------------------------------------------------------------------
# Apache Maven Wrapper startup script, version 3.2.0
# ----------------------------------------------------------------------------

set -e

MVNW_VERBOSE="${MVNW_VERBOSE:-false}"

if [ -n "$JAVA_HOME" ] ; then
  if [ -x "$JAVA_HOME/bin/java" ] ; then
    JAVA_EXE="$JAVA_HOME/bin/java"
  else
    echo "Error: JAVA_HOME is set to an invalid directory: $JAVA_HOME" >&2
    exit 1
  fi
else
  JAVA_EXE="java"
fi

if [ "$MVNW_VERBOSE" = "true" ] ; then
  echo "JAVA_EXE=$JAVA_EXE"
fi

MAVEN_PROJECTBASEDIR=${MAVEN_BASEDIR:-"$(cd "$(dirname "$0")"; pwd -P)"}
if [ "$MVNW_VERBOSE" = "true" ] ; then
  echo "MAVEN_PROJECTBASEDIR=$MAVEN_PROJECTBASEDIR"
fi

WRAPPER_JAR="$MAVEN_PROJECTBASEDIR/.mvn/wrapper/maven-wrapper.jar"
if [ ! -r "$WRAPPER_JAR" ]; then
  if [ "$MVNW_VERBOSE" = "true" ]; then
    echo "Downloading Maven Wrapper..."
  fi
  WRAPPER_URL="https://repo.maven.apache.org/maven2/org/apache/maven/wrapper/maven-wrapper/3.2.0/maven-wrapper-3.2.0.jar"
  mkdir -p "$MAVEN_PROJECTBASEDIR/.mvn/wrapper"
  if command -v wget >/dev/null 2>&1; then
    wget "$WRAPPER_URL" -O "$WRAPPER_JAR"
  elif command -v curl >/dev/null 2>&1; then
    curl -o "$WRAPPER_JAR" "$WRAPPER_URL"
  else
    echo "Error: Please install wget or curl" >&2
    exit 1
  fi
fi

exec "$JAVA_EXE" ${JVM_CONFIG_MAVEN_PROPS:-} ${MAVEN_OPTS:-} ${MAVEN_DEBUG_OPTS:-} -classpath "$WRAPPER_JAR" org.apache.maven.wrapper.MavenWrapperMain "$@"
