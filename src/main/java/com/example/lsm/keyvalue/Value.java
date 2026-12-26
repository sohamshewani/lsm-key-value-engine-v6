package com.example.lsm.keyvalue;

public class Value {
    private byte[] data;

    public Value(byte[] data) {
        this.data = data;
    }

    @Override
    public String toString() {
        return new String(data);
    }
}
