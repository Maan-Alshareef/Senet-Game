# Senet · Java console game

Play White against a computer opponent, or watch two AI players race to take all seven of their pieces off the board. Four throwing sticks introduce chance into the game. The computer uses **Expectiminimax** to compare moves across the possible throws.

## Play a game

Install a JDK with `javac` and `java` on your path. JDK 17 is a good starting point. Run these commands from the repository root in PowerShell or Bash.

```sh
javac -encoding UTF-8 -d out game/*.java
java -cp out SenetMain
```

The Java files live in `game/` and use the default package. No external libraries are required.

| Prompt | What to enter |
| --- | --- |
| Game mode | `1` for Human vs AI or `2` for AI vs AI |
| Algorithm tracing | `n` for normal play or `y` to inspect the search |
| Square number | Choose a **starting square** from the list of legal moves |

For example, if the throw is 2 and the game lists square 13, enter `13`. The game calculates the destination. A turn with no legal move is skipped.

## Read the board

The board follows a winding path. White starts on odd squares 1–13 and Black on even squares 2–14.

```text
 1 →  2 →  3 →  4 →  5 →  6 →  7 →  8 →  9 → 10
                                              ↓
20 ← 19 ← 18 ← 17 ← 16 ← 15 ← 14 ← 13 ← 12 ← 11
 ↓
21 → 22 → 23 → 24 → 25 → 26 → 27 → 28 → 29 → 30
```

Landing on an opponent exchanges the two pieces. Your own pieces block a landing. These rules describe this implementation.

| Square | Effect |
| --- | --- |
| 15 · Rebirth | Return point after a penalty. If occupied, the game searches backwards for a free square. |
| 26 · Happiness | A piece must land here before passing it. |
| 27 · Water | Sends the arriving piece back to Rebirth. |
| 28 / 29 / 30 | Exit with a 3, a 2, or any throw respectively. A piece left there after its next turn returns to Rebirth. |

## How the AI chooses

The search weighs each throw by its probability, maximizes the computer's score and minimizes the opponent's score. A leaf is scored by subtracting the opposing pieces’ position sum from the maximizing player's sum. The search depth is 4 in human play and 5 in AI vs AI. Tracing reduces it to 3.

| Throw | 1 | 2 | 3 | 4 | 5 |
| --- | ---: | ---: | ---: | ---: | ---: |
| Probability | 4/16 | 6/16 | 4/16 | 1/16 | 1/16 |

Follow a turn through [SenetMain](game/SenetMain.java), [StickThrow](game/StickThrow.java), [Board](game/Board.java) and [Expectiminimax](game/Expectiminimax.java).

## Check the rules

From the repository root, run the board checks without starting an interactive game.

```sh
javac -encoding UTF-8 -d out game/*.java tests/BoardSmokeTest.java
java -cp out BoardSmokeTest
```

The [test](tests/BoardSmokeTest.java) checks exchanges, board copies, the stop on 26, Water, a winning exit and the throw probabilities. A successful run prints `All Senet board checks passed.`
