# TickerTrail: Stock Watchlist Analytics

## Folder structure
- `src/` Java source files
- `bin/` compiled class files
- `doc/` abstract and architecture

## Run
    javac -d bin src/*.java
    java -cp bin Main

## Modules
| Module | Technique | Time |
|---|---|---|
| DuplicateTrades | count array | O(n + range) |
| BudgetPlanner | memoisation | O(n * budget) |
| BestTrade | running minimum | O(n) |
| MergeExchanges | two pointers | O(n + m) |
| PriceLookup | binary search | O(log n) |
| StockSpan | monotonic stack | O(n) |
