# Hospital Management System

A console-based hospital administration system in **Java**, built to practise object-oriented design across a
realistic multi-role domain: patients, doctors, appointments, prescriptions and in-patient beds.
About 1,000 lines of Java organised into six packages.

## Features

- **Patient portal** — register, log in, book an appointment, receive a queue token and view prescriptions.
- **Doctor portal** — register, log in, see the day's patient queue and issue prescriptions.
- **Administration** — view registered doctors and patients, admit and discharge in-patients, and check ward occupancy.
- **Token queue** — appointments are served strictly in the order tokens were issued.

## Design

| Package | Responsibility |
| --- | --- |
| `main_system` | Entry point and top-level menus |
| `authentication` | Patient and doctor records, registration and login |
| `appointments` | Appointment booking and the patient token queue |
| `doctor_account` | Doctor-side actions: queue, prescriptions |
| `patient_account` | Patient-side actions: bookings, prescriptions |
| `in_patient_management` | Bed allocation, admission and discharge |

Each package has a single responsibility and talks to the others through small public methods, which keeps the
roles independent and makes new workflows easy to add.

## Running it

Requires JDK 8 or newer.

```bash
git clone https://github.com/Pranava-M/Hospital_mangment_system.git
cd Hospital_mangment_system/Hospital-mangement/Hospital_mangemnet_system-main
javac */*.java
java main_system.HospitalManagement
```

A detailed walkthrough of every menu is in the [project README](Hospital-mangement/Hospital_mangemnet_system-main/README.md).

## Limitations

Data is held in memory for the length of a session, so records reset when the program exits. A file or database
layer would be the next step.

---

### Author

**Pranav Machireddy** — B.Tech Computer Science and Engineering, Amrita Vishwa Vidyapeetham  
[Portfolio](https://pranav-machireddy.netlify.app) · [LinkedIn](https://www.linkedin.com/in/pranav-machireddy-554163311) · [GitHub](https://github.com/Pranava-M)
