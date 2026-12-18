#!/usr/bin/env bash
# End-to-end test: compiles the system and drives every portal through the console menus,
# then checks the output for each step. Run from the repository root: bash tests/scenario.sh
set -euo pipefail

SRC="Hospital-mangement/Hospital_mangemnet_system-main"
OUT="$(mktemp -d)"
javac -d "$OUT" "$SRC"/*/*.java

# Menu input, one answer per line
INPUT=$(cat <<'STEPS'
2
2
D1
Rao
docpass
1
D1
docpass
1
2026-12-18
9
3
1
2
P1
Ann
patpass
1
P1
patpass
1
2026-12-18
Rao
5
3
2
1
D1
docpass
2
3
5
P1
2026-12-18
Paracetamol
n
6
P1
7
P1
9
3
3
1
4
7
oops
4
STEPS
)

LOG="$OUT/run.log"
echo "$INPUT" | timeout 30 java -cp "$OUT" main_system.HospitalManagement > "$LOG" 2>&1 || {
  echo "Program did not exit cleanly:"; tail -30 "$LOG"; exit 1; }

expect() {
  if grep -qF -- "$1" "$LOG"; then echo "  ok  $2"; else echo "FAIL  $2 (expected: $1)"; FAILED=1; fi
}
reject() {
  if grep -qF -- "$1" "$LOG"; then echo "FAIL  $2 (unexpected: $1)"; FAILED=1; else echo "  ok  $2"; fi
}

FAILED=0
expect "Registered Doctor D1 successfully" "doctor registration creates a doctor"
reject "Registered Patient D1"            "a doctor is not registered as a patient"
expect "Doctor D1 logged in"             "doctor can log in"
expect "Doctor Menu"                     "doctor login opens the doctor portal"
expect "Checked-in Successfully"         "doctor checks in"
expect "Registered Patient P1 successfully" "patient registration"
expect "Patient Menu"                    "patient login opens the patient portal"
expect "Appointment set successfully"    "patient books the checked-in doctor"
expect "Consulting Patient Ann"          "doctor consults the queued patient"
expect "Prescription added successfully" "doctor writes a prescription"
expect "Patient P1 assigned to Bed"      "doctor admits the patient to a bed"
expect "Patient P1 discharged from Bed"  "doctor discharges the patient"
expect "List of All Doctors"             "admin lists doctors"
expect "Please enter a number"           "non-numeric menu input is handled"
expect "Exiting system..."               "exit"
[ "$(grep -c 'Exiting system...' "$LOG")" = "1" ] && echo "  ok  exit happens once and ends the program" \
  || { echo "FAIL  exit returned to another menu"; FAILED=1; }

if [ "$FAILED" = 1 ]; then echo; echo "--- program output ---"; cat "$LOG"; exit 1; fi
echo "All checks passed."
