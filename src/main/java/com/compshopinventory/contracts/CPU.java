package com.compshopinventory.contracts;

import com.compshopinventory.constants.ShopConstants;
import com.compshopinventory.exceptions.InvalidDataException;

import java.util.Objects;

public record CPU(String socket, int cores, double baseClock, boolean isUnlocked) implements Category {
    public CPU {
        Objects.requireNonNull(socket, "Socket cannot be null.");
        socket = socket.trim().toUpperCase();

        if (socket.isBlank()) {
            throw new InvalidDataException("Your CPU socket is required.");
        }

        if (!ShopConstants.VALID_SOCKETS.contains(socket)) {
            throw new InvalidDataException("Invalid socket type: " + socket);
        }

        if (cores <= 0) {
            throw new InvalidDataException("CPU cores cannot be zero and below.");
        }

        if (baseClock <= 0.0) {
            throw new InvalidDataException("Base clock cannot be zero and below.");
        }
    }

}
