package com.onrender.pjmugilan.singleton.with;


/**
 * The singleton design pattern ensures that only one instance of a class
 * exists throughout the application and provides a global access point to that instance
 *
 * Database d1 = Database.getInstance();
 * Database d2 = Database.getInstance();
 * Database d3 = Database.getInstance();
 *
 * All three references point to the same object
 *
 *
 * Advantages
 *  Only one object
 *  Saves memory
 *  Global access point
 *  Useful for shared resources
 *
 * Real-Time Uses
 *  Logger
 *  Configuration Manager
 *  Cache Manager
 */
public class Database {

    private static Database instance;

    private Database(){

    }

    public static Database getInstance() {
        if (instance == null) {
            instance = new Database();
        }

        return instance;
    }

}


