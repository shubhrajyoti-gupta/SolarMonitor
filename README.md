# 🌞 SolarMonitor – Android IoT Monitoring App

An Android application built as part of an IoT-based Solar Energy Monitoring System.  
This app connects to ThingSpeak Cloud to fetch real-time sensor data from an Arduino-based hardware setup and displays solar, battery, and load parameters in a clean, user-friendly mobile interface.

The system enables real-time monitoring, analytics, and alerts for a solar power ecosystem.

---

## 📱 App Overview

The SolarMonitor app is responsible for:

- Fetching sensor data from ThingSpeak (Cloud Storage)
- Processing and visualizing energy parameters
- Monitoring multiple connected electrical loads
- Generating alerts for abnormal conditions
- Displaying real-time analytics and graphs

Hardware measurements are performed using Arduino (sensor layer), while this Android app acts as the monitoring and visualization layer.

---

## ⚡ Parameters Monitored

### 🔋 Battery System
- Battery voltage
- Battery current
- Battery power status
- Low battery detection

### ☀️ Solar Panel System
- Solar panel voltage
- Solar panel current
- Energy generation
- Low generation detection

### 🔌 Load System
- Multiple connected loads
- Individual load current
- Individual load voltage
- Total load consumption

---

## 🚨 Alert System

The app includes an automated alert generation system:

- ⚠️ Low Battery Alert – Triggered when battery power drops below threshold
- ⚠️ Low Generation Alert – Triggered when solar generation is insufficient
- ⚠️ Abnormal Parameter Alert – Triggered on unusual voltage/current values

Alerts are displayed inside the app using the alert module.

---

## 🧠 System Architecture

```text
Arduino Sensors → ThingSpeak Cloud → Android App → User Dashboard
```

- Arduino: Collects voltage/current data using sensors
- ThingSpeak: Cloud storage and API layer
- Android App: Fetches, processes, and visualizes data

---

## 🛠️ Tech Stack

### 📱 Mobile App
- Language: Java (Android)
- UI: XML Layouts
- Architecture: Fragment-based navigation
- Networking: ThingSpeak REST APIs

### ☁️ Cloud
- Platform: ThingSpeak
- Role: Data storage + API access

### 🔌 Hardware Layer (External)
- Microcontroller: Arduino
- Sensors: Voltage sensors, Current sensors

> ⚠️ Arduino firmware code is not included in this repository.

---

## 📂 Project Structure

```text
app/
├── manifests/
│   └── AndroidManifest.xml
│
├── java/com/example/solarmonitor/
│   ├── Alert.java
│   ├── AlertAdapter.java
│   ├── AlertsFragment.java
│   ├── AnalyticsFragment.java
│   ├── ControlFragment.java
│   ├── GraphsFragment.java
│   ├── MainActivity.java
│   ├── ScheduleFragment.java
│   └── SplashActivity.java
│
├── res/                 # UI layouts, drawables, values
│
└── Gradle Scripts/
    ├── build.gradle
    ├── proguard-rules.pro
    └── settings.gradle
```

---

## 📊 Features

- 📈 Real-time data visualization
- 📉 Graph-based analytics dashboard
- 🔔 Smart alert system
- 📊 Multi-parameter monitoring
- 🔌 Multi-load support
- ☁️ Cloud-based data fetching
- 📱 Clean Android UI

---

## 🔄 Data Flow

1. Sensors measure voltage/current  
2. Arduino processes sensor data  
3. Data uploaded to ThingSpeak  
4. Android app fetches data using APIs  
5. Data parsed and displayed in UI  
6. Alerts generated based on thresholds  

---

## 🚀 How to Run the App

1. Clone the repository  
2. Open project in Android Studio  
3. Configure ThingSpeak API keys  
4. Sync Gradle  
5. Run on emulator or physical device  

---

## 🔐 Configuration

- ThingSpeak Channel ID  
- ThingSpeak API Key  
- Threshold values for alerts  

(Configure inside code/constants)

---

## 📌 Use Cases

- Smart solar energy monitoring
- IoT-based power systems
- Smart grid applications
- Renewable energy analytics
- Academic IoT projects
- Smart energy management systems

---

## 📚 Academic Context

This project was developed as part of an IoT academic project combining:

- Embedded systems (Arduino)
- Cloud computing (ThingSpeak)
- Mobile application development (Android)
- Renewable energy systems

---

---

## 🎨 App UI (Screenshots)

### 🏠 Splash Screen
![Splash Screen](UI/splash.png)

### 📊 Dashboard
![Dashboard](UI/dashboard.png)

### 🚨 Alerts Screen
![Alerts](UI/Alerts.png)

### 🎛️ Control Panel
![Control Panel](UI/control.png)

---



## 🧩 Future Enhancements

- Push notifications for alerts
- AI-based power prediction
- Offline data caching
- Admin dashboard
- Multi-user access
- Device management panel
- Real-time WebSocket streaming

---

## ⚠️ Disclaimer

This repository contains only the Android mobile application.  
The Arduino firmware and hardware control logic are not included.

---

## 🧑‍💻 Author

Developed as part of an IoT-based Solar Energy Monitoring System project.
