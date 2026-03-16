![Java](https://img.shields.io/badge/Java-17-orange)
![AI](https://img.shields.io/badge/AI-Generative-blue)
![API](https://img.shields.io/badge/API-HTTP-green)

# AI Tic-Tac-Toe – Java Console Game with Generative AI
A console-based Tic-Tac-Toe game written in Java where the player competes against an AI powered by a Generative AI API.

The application demonstrates clean architecture, API integration, prompt engineering, and JSON processing.

## Table of Contents

- [AI Tic-Tac-Toe – Java Console Game with Generative AI](#ai-tic-tac-toe--java-console-game-with-generative-ai)
  - [Table of Contents](#table-of-contents)
  - [Demo](#demo)
  - [Features](#features)
  - [Prerequisites](#prerequisites)
  - [Running the Project](#running-the-project)
  - [Tech Stack](#tech-stack)
  - [Architecture Overview](#architecture-overview)
    - [Board](#board)
    - [IAServiceInterface](#iaserviceinterface)
    - [AiService](#aiservice)
    - [GameEngine](#gameengine)
    - [Main](#main)
  - [Concepts Demonstrated](#concepts-demonstrated)
  - [Future Improvements](#future-improvements)
---

## Demo

Example gameplay in the console:
The user plays **X** and the AI plays **O**.

<div style="text-align:center;"><img src="./docs/img/morpion.gif" width="800" /></div>

---

## Features

- Play Tic-Tac-Toe in the terminal
- AI opponent powered by a Generative AI API
- Prompt generation describing the board state
- JSON extraction from AI responses
- Clean object-oriented architecture

--- 

## Prerequisites

- Java 17+
- Groq API key
  
---

## Running the Project

**Clone the repository**
```bash
git clone https://github.com/Luiria/Morpion-IA.git
```

**Set up the environment**

The project uses a generative AI API (Groq).
You need to provide your API key in a .env file or directly in AiService.java (not recommended).

Example .env file:
```bash
API_KEY=YOUR_API_KEY_HERE
```

**Compile**

*Windows*
```bash
javac -cp "lib/*" -d bin -sourcepath src src/App.java
```

**Run**

*Windows*
```bash
windows
java -cp "bin;lib/*" App
```

*Mac / Linux*
```bash
java -cp "bin:lib/*" App
```


## Tech Stack

- Java
- Java HTTP Client
- REST API
- JSON parsing
- Generative AI integration
- Object-Oriented Programming

--- 

## Architecture Overview

The project is designed using separation of responsibilities.

<div style="text-align:center;"><img src="./docs/img/class_diagram.svg" /></div>

---

### Board

Manages the game grid and rules.

Responsibilities:

- store the board in a 3x3 char[][]
- display the board
- validate moves

Symbols used

- `X` → Player  
- `O` → AI  
- `' '` → Empty cell  

---

### IAServiceInterface

Defines the contract used to communicate with an AI system.

This abstraction makes it easy to switch AI providers without modifying the game logic.

---

### AiService

Handles the communication with the generative AI API.

Responsibilities:

- create the JSON request
- send HTTP requests using HttpClient

### GameEngine

Controls the game loop.

Responsibilities:

- handle player input
- manage turn logic
- call the AI for moves
- validate game rules
- detect winners & draw conditions

---  

### Main

Entry point of the program.

Responsibilities

- initialize services
- start the game engine

--- 

## Concepts Demonstrated

This project highlights several key software engineering concepts:

**Object-Oriented Design**
Clear separation between game logic, AI services, and persistence.

**API Integration**
Communication with an external AI system using HTTP.

**Prompt Engineering**
Transforming a board state into a prompt understandable by a generative AI model.

**JSON Processing**
Extracting structured data from AI responses.

---

## Future Improvements

Possible extensions:

- graphical interface (JavaFX or web version)
- improved AI validation
- improved JSON parsing
- database storage for game history
- multiplayer mode
