#!/bin/bash
set -e

# Ensure we're in the project directory
cd "$(dirname "$0")"

# Build with Maven (quietly, skip tests for speed)
echo "Building with Maven..."
mvn -q clean package -DskipTests

echo "Build complete. Running application..."
java -jar target/liedetection-1.0-SNAPSHOT.jar