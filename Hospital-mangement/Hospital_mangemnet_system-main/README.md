# Hospital Management System

A console-based hospital administration system written in **Java**, built to demonstrate object-oriented design across a realistic multi-role domain: patients, doctors, appointments, prescriptions, and in-patient bed allocation.

Roughly 1,000 lines of Java organised into six packages.

---

## The Problem

A hospital front desk juggles several overlapping workflows at once — registering patients, authenticating doctors, issuing appointment tokens in the right order, tracking which beds are free, and recording prescriptions against the correct patient. Modelling this properly is a natural fit for object-oriented design: distinct entities with their own state and behaviour, shared interfaces where the behaviour is genuinely common, and composition where one thing owns another.

This project implements that model end to end.

---

## Features

**Patient portal** — register a new patient, log in, book an appointment, receive a queue token, view prescriptions issued by doctors.

**Doctor portal** — register and log in, view the patient queue for the day, issue prescriptions to patients, manage their own schedule.

**Admin functions** — view registered doctors and patients, admit a patient to a bed, discharge a patient, and check ward occupancy.

**Appointment system** — each patient receives a uniquely numbered token (`P1`, `P2`, …) generated from a static counter. Tokens are held in a per-doctor queue so patients are seen in arrival order.

**Bed management** — a 100-bed ward, numbered 101–200. Admission finds the first available bed and assigns it; discharge locates the patient's bed and releases it. Handles the full-ward case explicitly.

---

## Architecture

```
main_system/            Entry point and menu navigation
├── HospitalManagement.java    Home menu, patient/doctor/admin sub-menus

authentication/         Identity and access
├── LoginProcessor.java        Interface — shared login contract
├── PatientManagement.java     implements LoginProcessor
├── DoctorManagement.java      implements LoginProcessor
├── AuthenticationSystem.java  Coordinates both login paths
├── Patient.java               Patient entity + inner Prescription class
└── Doctor.java                Doctor entity

appointments/           Scheduling
├── AppointmentHandling.java   Inner classes: DoctorSchedule, PatientQueue
└── PatientToken.java          Token generation via static counter

in_patient_management/  Ward operations
└── BedManagement.java         Inner Bed class, admit/discharge/availability

patient_account/        Patient-side session actions
doctor_account/         Doctor-side session actions
```

---

## OOP Concepts Demonstrated

| Concept | Where it appears |
|---|---|
| **Interfaces & polymorphism** | `LoginProcessor` is implemented by both `PatientManagement` and `DoctorManagement`, so the authentication system handles either login type through the same reference |
| **Encapsulation** | Entity fields are private with controlled accessors — a `Bed`'s occupancy can only change through `assignPatient()` and `release()` |
| **Composition** | `BedManagement` owns a `List<Bed>`; `Patient` owns its `Prescription` records; the system is built from has-a relationships rather than deep inheritance |
| **Inner classes** | `Bed`, `Prescription`, `DoctorSchedule`, and `PatientQueue` are scoped inside the classes that own them, keeping the public API small |
| **Static members** | `PatientToken` uses a static counter so token numbers stay unique across every instance |
| **Package organisation** | Six packages split by responsibility, each with a `package-info.java` |

---

## Running It

**Prerequisites:** JDK 8 or newer.

```bash
git clone https://github.com/Pranava-M/Hospital_mangment_system.git
cd Hospital_mangment_system/Hospital-mangement/Hospital_mangemnet_system-main

javac */*.java
java main_system.HospitalManagement
```

You'll land on the home menu:

```
Hospital Management System
--------------------------
1. Patient Login/Registration
2. Doctor Login/Registration
3. Admin Functions
4. Exit
```

---

## Scope & Limitations

Built as an OOP design exercise, so it is deliberately narrow in some directions:

- **In-memory only.** All state lives in collections and is lost when the program exits — there is no database or file persistence.
- **Console interface.** No GUI or web front end.
- **Plaintext credentials.** Passwords are compared directly, not hashed. Fine for a teaching exercise, not for anything real.

---

## Possible Next Steps

- Persist patients, doctors, and bed state to a database via JDBC
- Hash passwords with BCrypt
- Replace the linear bed scan with an indexed lookup for O(1) admission
- Add a JavaFX or Spring Boot front end over the same domain classes
