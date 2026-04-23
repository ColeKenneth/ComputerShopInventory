package com.compshopinventory.contracts;

public sealed interface Category permits CPU, GPU, RAM, Storage {
}
