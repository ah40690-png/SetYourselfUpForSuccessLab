package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.ArrayList;

public class SuccessTest {

    @Test
    public void testEmptyList() {
        ArrayList<Integer> list = new ArrayList<>();
        ArrayList<Integer> result = Success.removeDuplicates(list);
        assertTrue(result.isEmpty());
    }

    @Test
    public void testNoDuplicates() {
        ArrayList<Integer> list = new ArrayList<>();
        list.add(1);
        list.add(2);
        list.add(3);
        ArrayList<Integer> result = Success.removeDuplicates(list);
        assertEquals(list, result);
    }

    @Test
    public void testWithDuplicates() {
        ArrayList<Integer> list = new ArrayList<>();
        list.add(1);
        list.add(1);
        list.add(3);
        list.add(3);
        list.add(5);
        ArrayList<Integer> result = Success.removeDuplicates(list);
        assertTrue(result.contains(1));
        assertTrue(result.contains(3));
        assertTrue(result.contains(5));
        assertEquals(3, result.size());
    }

    @Test
    public void testStringDuplicates() {
        ArrayList<String> list = new ArrayList<>();
        list.add("A");
        list.add("A");
        list.add("B");
        ArrayList<String> result = Success.removeDuplicates(list);
        assertTrue(result.contains("A"));
        assertTrue(result.contains("B"));
        assertEquals(2, result.size());
    }
}