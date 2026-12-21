# S1.03 - Java Collections

## Level 1 - Exercici 1 - Duplicats

A small Java application that demonstrates the differences between `ArrayList` and `HashSet`.

### What it does

- Creates an `ArrayList` containing objects of the `Month` class.
- Demonstrates that `ArrayList` maintains insertion order and allows inserting elements at specific indexes, shifting subsequent elements to the right.
- Converts the `ArrayList` into a `HashSet`.
- Demonstrates that `HashSet` does not guarantee element order and does not allow duplicates.
- Overrides `equals()` and `hashCode()` in the `Month` class to identify duplicates based on the `name` attribute.
- Iterates through the collections using an enhanced `for` loop and an `Iterator`.

### Key concepts

- **ArrayList:** Maintains insertion order, allows duplicates, and supports indexed access.
- **HashSet:** Stores unique elements without guaranteeing their order.
- **Iterator** Adds LinkedList functionalities to an existing List.
- **equals():** Defines when two `Month` objects are considered equal.
- **hashCode():** Generates a hash code consistent with `equals()`, allowing hash-based collections to identify equal objects correctly.

## Level 1 - Exercici 2 - ListIterator

A small Java application to test functionalities for ListIterator

### What it does

- Creates an ArrayList with defined objects.
- Creates a second ArrayList to add the elements of the first in inverted order.
- Uses ListIterator to read the element of the first ArrayList and insert them in the second.

### Key concept

- **ListIterator** Adds bi-directional LinkedLists functionalities to an existing List.

**Note** In Java all LinkedLists are bi-directional.
