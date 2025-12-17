package com.wearebeebay.producersimulator.utils;

import com.wearebeebay.producersimulator.dtos.RandomValue;

import java.time.LocalDateTime;
import java.util.Random;
import java.util.UUID;

public class RandomValues {

    private static final Random RANDOM = new Random();


    public static RandomValue rand() {
        return new RandomValue(
                UUID.randomUUID().toString(),
                LocalDateTime.now(),
                RANDOM.nextFloat()
        );
    }
}
