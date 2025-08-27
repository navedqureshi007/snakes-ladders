package org.example;

import java.util.HashMap;
import java.util.Map;

public class Board {
    private final Map<Integer, Integer> ladders = new HashMap<>();
    private final Map<Integer, Integer> snakes = new HashMap<>();

    public Board() {
        // Define ladders
        ladders.put(7, 33);
        ladders.put(37, 85);
        ladders.put(51, 72);
        ladders.put(63, 99);

        // Define snakes
        snakes.put(36, 19);
        snakes.put(65, 35);
        snakes.put(87, 32);
        snakes.put(97, 21);
    }

    public Integer getNewPosition(Integer position) {
        if (ladders.containsKey(position)) {
            return ladders.get(position);
        }
        if (snakes.containsKey(position)) {
            return snakes.get(position);
        }
        return position;
    }
}
