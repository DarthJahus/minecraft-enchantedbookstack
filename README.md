# Enchanted Book Stack

Enchanted books stack to **16**.

## Installation
- Required on the server;
- Optional on the client:
  without it, players:
    - can see and take stacks
    - cannot keep the books stacked
    - cannot create stacks.

## Behavior
- Only books with identical enchantments stack together.
- Anvil, book in the right slot: only one book of the stack is consumed.
- Anvil, stack of books in the left slot with an item in the right slot: no result (split the stack first).

## License
Apache-2.0
