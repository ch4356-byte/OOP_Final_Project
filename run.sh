#!/bin/bash
# Run script for Learning Progress Tracker

if [ ! -d "out" ]; then
    echo "Please build first: ./build.sh"
    exit 1
fi

java -cp out MainGUI
