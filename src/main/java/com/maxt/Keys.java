package com.maxt;

import java.util.stream.IntStream;

/**
 * Hardcoded constants.
 */
public final class Keys {

    static final int STEP = 128;
    static final int BASE_KEY = 1735689613;
    static final int MAX_KEYS = 128;

    static final Integer[] KEYS = IntStream.range(0, MAX_KEYS)
        .mapToObj(i -> Integer.valueOf(BASE_KEY + i * STEP))
        .toArray(Integer[]::new);

    private Keys() {}
}
