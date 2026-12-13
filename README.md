# Petri Lab: Grow Your First Colony

## 1. What the program does
This program simulates the lifecycle of a microbe colony inside a Petri dish. Microbes consume food, spend energy based on their size, divide when they have enough energy, and die if their energy drops to zero. The Petri dish manages the microbes using a fixed-size array and advances the simulation step by step (tick by tick).

## 2. How to compile and run
Compile:
`javac -d out src/*.java`

Run simulation:
`java -cp out Main`

Run tests:
`java -cp out PetriTests`

## 3. Screenshots
### Main output
![Main output](docs/screenshots/main.jpg)

### Tests output
![Tests output](docs/screenshots/tests.jpg)

## 4. Reflection questions
- **Why there are no setters for species, energy, and generation:** A microbe's species cannot change after creation, generation only increases during division, and energy must change strictly through biological actions (`eat`, `live`, `divide`) to protect object invariants.
- **Why `tick()` saves `before`:** Saving `before = count` ensures newly created daughter microbes are not processed for energy loss (`live()`) or division in the same tick they are born.
- **One bug and how I fixed it:** Adding a huge `food` value directly to `energy` caused integer overflow into negative numbers; I fixed it by checking `food > 100 - energy` before adding.

## 5. AI use
Used AI assistant to understand assignment specifications and debug edge cases in `Microbe` and `PetriDish`.
