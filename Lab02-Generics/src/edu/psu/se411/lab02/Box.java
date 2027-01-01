package edu.psu.se411.lab02;

/** Holds one item of any type, written the way Java code looked before generics. */
public class Box {

    private final Object item;

    public Box(Object item) {
        this.item = item;
    }

    public Object get() {
        return item;
    }
}
