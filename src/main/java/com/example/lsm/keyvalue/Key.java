package com.example.lsm.keyvalue;

public class Key {
    private String value;

    public Key(String value) {
        this.value = value;
    }

    @Override
    public int hashCode() {
        return value.hashCode();
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Key)) {
            return false;
        }
        Key other = (Key) obj;
        return value.equals(other.value);
    }

    @Override
    public String toString() {
        return value;
    }
}
