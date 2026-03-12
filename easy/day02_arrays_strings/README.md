# Day 02 - Arrays + Strings

## Ziel (DE)
Heute uebst du drei Klassiker, die in AP1-Aufgaben sehr haeufig vorkommen:
- Zahlenliste einlesen und Statistiken berechnen
- Strings normalisieren (Gross/Klein, Sonderzeichen) und Palindrom pruefen
- Zeichenhaeufigkeiten zaehlen

## Run
```bash
cd easy/day02_arrays_strings
javac ArrayStats.java PalindromeNormalized.java CharFrequency.java
java ArrayStats
java PalindromeNormalized
java CharFrequency
```

## Aufgaben

### 1) ArrayStats
Input:
- Erst `n`
- Dann `n` ganze Zahlen

Output:
- `min`, `max`, `sum`, `avg` (avg mit 2 Nachkommastellen)

Beispiel:
```
Input:
5
3 7 2 10 8

Output:
min=2
max=10
sum=30
avg=6.00
```

### 2) PalindromeNormalized
Input:
- Eine Zeile Text

Regeln:
- Ignoriere Leerzeichen und Sonderzeichen
- Ignoriere Gross/Kleinschreibung
- Nur Buchstaben und Ziffern zaehlen

Output:
- `true` oder `false`

Beispiel:
- `Ein Neger mit Gazelle zagt im Regen nie` -> `true`

### 3) CharFrequency
Input:
- Eine Zeile Text

Regeln:
- Zaehle Haeufigkeit fuer `a-z` (case-insensitive)

Output:
- Nur Buchstaben ausgeben, die vorkommen, sortiert nach Buchstabe

Beispiel:
Input: `aabC!`  
Output:
```
a=2
b=1
c=1
```
