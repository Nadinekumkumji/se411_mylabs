# Lab 02 - Answers

## In the lab

**Part 1.** Which line fails, and is it at compile time or at run time?

- My prediction: The program will compile, but it will throw a ClassCastException at runtime because the Integer value 87 cannot be cast to a String.
- What happened:The program printed "Name: Sara" and then threw a ClassCastException when attempting to cast the Integer to a String.

**Part 3.** What does the compiler say when `max` has no bound, and why?
The compiler reports that compareTo(T) is undefined for the type T. Without a bound, Java cannot guarantee that T implements Comparable, so it cannot safely compare the elements.

**Part 4.** Why does Java refuse to pass a `List<Integer>` to `sum(List<Number>)`?

- My prediction:Java will not allow a List
- After the experiment:The compiler rejected List

## At home

**Q1.** Compiler message for the wrongly ordered pipeline, and what it means:
The compiler reports that the method trim() is undefined for the type Integer. This happens because the length step returns an Integer, while the trim step requires a String. Generics prevent incompatible steps from being connected.

**Q2.** Why does `then` need its own type parameter `S`? Why is `R` not enough?
R represents the current output type of the pipeline, while S represents the output type of the new step. Without S, every new step would have to return the same type as the current output.

**Q3.** What would go wrong if `then` changed the current pipeline and returned `this`?
Changing the current pipeline would affect all references to it. For example, if two pipelines were created from the same base, adding a multiplication step to one could also affect the other. Returning a new pipeline preserves immutability and allows independent branches.

**Q4.** The `List<Transformer<?, ?>>` design: where is a cast needed, and what is lost?
A cast would be needed when passing the output of one transformer as the input of the next transformer. The wildcards hide the specific input and output types, so the compiler can no longer verify that consecutive steps are compatible. This loses compile-time type safety and could cause runtime errors.
