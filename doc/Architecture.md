# Architecture

```mermaid
flowchart TD
    D[StockData: sample input] --> M[Main: controller]
    M --> A[DuplicateTrades]
    M --> B[BudgetPlanner]
    M --> C[BestTrade]
    M --> E[MergeExchanges]
    M --> F[PriceLookup]
    M --> G[StockSpan]
    A & B & C & E & F & G --> O[Console output]
```

Flow: Main reads input from StockData, passes it to one module at a time, receives the result and prints it.
The modules do not call each other, so each can be written and tested separately.
