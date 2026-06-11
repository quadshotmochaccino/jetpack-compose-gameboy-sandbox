# Jetpack Compose GameBoy Sandbox

An interactive hardware-style screen and controller simulator built completely from scratch using Jetpack Compose. 

This project was built entirely by feel and logic to deeply internalize the core mechanics of Compose layout modifiers, state management, and custom UI shape iteration without relying on boilerplate templates or step-by-step tutorials.

## 🚀 Core Features & Functionality
* **Fully Interactive D-Pad:** Functional directional buttons that handle touch interactions.
* **Dynamic A/B Action Mechanics:** Responsive A and B buttons that dynamically move, shift, and fluidly resize the target screen element (the red box) in real-time.
* **Hardware Form-Factor Simulation:** A structurally structured retro controller layout engineered using nested layouts, precise padding, and strict design constraints.

## 🧠 Development Philosophy & Feedback Loops
This repository acts as an intentional engineering sandbox. Instead of writing static, predefined layouts, the entire interface was engineered using a rapid-iteration feedback loop:
1. **Hypothesize Layout Constraints:** Writing declarative modifiers to manage element boundaries.
2. **Real-time Preview Testing:** Leveraging Android Studio’s Live Preview and active runtime to inspect mechanical rendering.
3. **Refine & Adjust:** Tweaking state properties and layout shapes systematically to achieve a highly responsive, natural feel.

By building this from a blank canvas, I focused heavily on understanding the exact mechanics of state changes—ensuring that when a button updates state variables, the UI recomposes smoothly and efficiently.

---

> 💡 **Note on Provenance:** You will notice the package structure retains its scratchpad name (`modifier08`). This project intentionally began as a raw, isolated layout modifier playground where I was stress-testing structural mechanics, before expanding into a fully functional, state-hoisted architectural engine.

## 🛠️ Tech Stack & Architecture
* **Language:** 100% Kotlin
* **UI Framework:** Jetpack Compose (Declarative UI)
* **State Management:** Compose Runtime State (`mutableStateOf`)
* **Layout Paradigms:** Box, Column, Row, and Custom Modifier chains

---
*Developed as an independent architectural study. Feel free to explore the codebase to see the underlying event-handling implementation.*
