# The Last of Us - Legacy

## Overview
The Last of Us: Legacy is a single-player, turn-based survival game set in a zombie-apocalyptic world.
The game was developed using Java and JavaFX for 2D graphics as part of a Computer Programming Lab course,
with a strong focus on Object-Oriented Programming (OOP) principles.

## Gameplay Summary
- Turn-based gameplay on a 15x15 grid map
- Player starts with 1 hero and 10 zombies
- Heroes have limited action points per turn
- Possible actions include movement, attacking zombies, curing zombies, and using special abilities

## Win & Lose Conditions
Win Condition:
- All vaccines must be collected and used
- At least 5 heroes must remain alive

Lose Condition:
- All heroes are defeated

## Characters
### Heroes
Heroes are controlled by the player and have health, actions, and unique abilities.

Hero Types:
- Explorer: Reveals the entire map for one turn when a supply is used
- Medic: Can heal themselves or other heroes using supplies
- Fighter: Can attack without consuming action points for one turn when a supply is used

### Zombies
- AI-controlled enemies
- Killing a zombie causes another zombie to spawn
- Ending a turn spawns additional zombies
- Curing a zombie converts it into a hero

## Collectibles
- Vaccines: Required to cure zombies and win the game
- Supplies: Enable heroes to use special abilities (single-use)

## Technologies Used
- Java
- JavaFX (2D graphics and UI)
- Object-Oriented Design

## OOP Concepts Applied
- Encapsulation: Game entities manage their own state and behavior
- Inheritance: Shared behavior between characters (Heroes & Zombies)
- Polymorphism: Different hero types implementing distinct abilities
- Abstraction: High-level game logic separated from concrete implementations

## How to Run
1. Install Java JDK 8 or later
2. Configure JavaFX if required
3. Run the main application class from your IDE

## Academic Context
Developed for Computer Programming Lab – Spring 2023
German University in Cairo
Faculty of Media Engineering and Technology

