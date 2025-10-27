# 🎭 Facade Pattern Implementation

A practical implementation of the **Facade Design Pattern** in Java, demonstrating how to provide a simplified interface to a complex subsystem.

## 📋 Overview

This project showcases the Facade Pattern, a structural design pattern that provides a unified and simplified interface to a set of interfaces in a subsystem. It makes the subsystem easier to use by hiding its complexity.

## 🏗️ Project Structure

```
facade-pattern/
├── .idea/                          # IDE configuration files
├── src/
│   ├── Context.java                # Facade class providing simplified interface
│   ├── MachineOne.java             # Complex subsystem component
│   ├── MachineTwo.java             # Complex subsystem component
│   └── Main.java                   # Entry point of the application
├── .gitignore
└── facade-pattern.iml
```

## 🎨 Pattern Components

### 1️⃣ **Facade (Context)**
`Context` provides a simple, unified interface that coordinates the complex subsystem classes.

### 2️⃣ **Subsystem Classes**
- `MachineOne` - Handles specific complex operations
- `MachineTwo` - Handles specific complex operations

### 3️⃣ **Client (Main)**
Uses the Facade to interact with the subsystem without knowing its internal complexity.

## 🚀 Getting Started

### Prerequisites
- ☕ Java Development Kit (JDK) 8 or higher
- 💻 Any Java IDE (IntelliJ IDEA recommended)

### Running the Project

1. **Clone the repository**
   ```bash
   git clone https://github.com/yasith-1/facade-design-pattern.git
   cd facade-pattern
   ```

2. **Open in your IDE**
   - Open the project in IntelliJ IDEA or your preferred IDE

3. **Run the application**
   ```bash
   javac src/Main.java
   java src/Main
   ```

## 💡 Key Benefits

✅ **Simplified Interface** - Hides complexity behind a clean, easy-to-use API  
✅ **Loose Coupling** - Reduces dependencies between client code and subsystems  
✅ **Better Organization** - Structures complex systems into manageable layers  
✅ **Easier Maintenance** - Changes to subsystems don't affect client code  
✅ **Improved Readability** - Makes code more intuitive and self-documenting

## 🎓 When to Use

- When you want to provide a simple interface to a complex subsystem
- When there are many dependencies between clients and implementation classes
- When you want to layer your subsystems
- When you need to decouple subsystems from clients and other subsystems

## 📝 Example Use Cases

🏠 **Smart Home System** - Single interface to control lights, temperature, security  
🎬 **Media Player** - Simplified controls for codec, audio, video processing  
💾 **Database Access** - Simple API hiding complex query and connection logic  
🍕 **Restaurant Ordering** - Unified interface coordinating kitchen, billing, delivery  
🏦 **Banking Operations** - Single interface for account, transaction, notification services

## 🔄 How It Works

The Facade Pattern wraps complex subsystem operations into a simple interface:

```
Client → Facade (Context) → Subsystems (MachineOne, MachineTwo)
```

Instead of the client managing multiple subsystem objects, the Facade handles all coordination internally.

## 🤝 Contributing

Feel free to fork this project and submit pull requests for any improvements!

## 📄 License

This project is open source and available for educational purposes.

---

**Happy Coding!** 🎉
