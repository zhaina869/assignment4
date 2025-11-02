# Data Summary
#### Datasets:
All test graphs are stored in /data/ folder as JSON files:
small1.json, small2.json, small3.json, medium1.json, medium2.json, medium3.json, large1.json, large2.json, large3.json

### Details:
Small: 6–10 nodes, cycles/DAG

Medium: 12–20 nodes, mixed, several SCCs

Large: 30–40 nodes, performance tests

## RESULT:
| Dataset      | SCCs | DFS ops | DAG-SP relax. | Graph type    |
|--------------|------|---------|---------------|--------------|
| small1.json  | 4    | 6       | 0             | Cycle+DAG     |
| small2.json  | 7    | 7       | 6             | Pure DAG      |
| small3.json  | 4    | 8       | 0             | Cycles        |
| medium1.json | 9    | 12      | 0             | Mixed         |
| medium2.json | 10   | 16      | 0             | Dense cycles  |
| medium3.json | 20   | 20      | 3             | DAG/branches  |
| large1.json  | 30   | 30      | 1             | Sparse DAG    |
| large2.json  | 30   | 35      | 0             | Dense cycles  |
| large3.json  | 36   | 40      | 0             | Mixed         |
### Analysis
###### SCC
Bottlenecks: Many cycles or one big SCC require more DFS and slow down analysis.

Structural effect: Dense parts slow down SCC; sparse graphs are quicker.

###### Topological Sort
Bottlenecks: More edges mean more queue operations.

Structural effect: Pure DAG graphs with many nodes are faster to process.

###### DAG Shortest/Longest Path
Bottlenecks: More relaxations with dense graphs; most impact is from edges in condensation.

## Conclusions
##### SCC decomposition is critical to remove cycles and uncover tightly linked tasks.

##### Toposort is only valid after SCC/DAG conversion—lets you safely schedule task order.

##### Shortest/longest path algorithms (DAG-SP) must run on the condensed DAG only.

##### Smart City applications:

Find bottlenecks (cycles/groups) before scheduling.

Work with DAG to optimize order and reduce waiting/time.

Always test edge cases and collect metrics for performance review.