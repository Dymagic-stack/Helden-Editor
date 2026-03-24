#!/bin/bash
echo "--- Suche nach Updates auf GitHub... ---"
git pull origin main

echo "--- Kompiliere den Client neu... ---"
javac CharakterClient.java

if [ $? -eq 0 ]; then
    echo "--- Erfolg! Starte den Helden-Editor... ---"
    java CharakterClient
else
    echo "--- FEHLER: Kompilierung fehlgeschlagen! ---"
fi
