package com.example.usermgmt.model;

/**
 * Action performed by a user with description and timestamp.
 */
public class Accion {
    private final  String description;
    private final  long timestamp;

    public Accion(String description, long timestamp) {
        if (description == null || description.isBlank())
         throw new IllegalArgumentException("description vacío");
        this.description = description;
        this.timestamp = timestamp;
    }

    public String getDescription() 
    { return description; }

    public long getTimestamp()
     { return timestamp; }

    @Override
    public String toString() {
        return timestamp + " - " + description;
    }
}
