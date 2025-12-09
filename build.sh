#!/bin/bash
# Simple build script for the current flat src layout

set -e

echo "Compiling Learning Progress Tracker..."
mkdir -p out

# Compile every Java source in src/ into out/
javac -d out src/*.java

echo "Build successful!"
echo "Run with: ./run.sh"
