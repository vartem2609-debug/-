package com.undoo.tsbjjs.client;

public final class ClientFighterState {
    private static String selectedId = "tsb_strongest_hero";

    private ClientFighterState() {}

    public static String selectedId() {
        return selectedId;
    }

    public static void select(String id) {
        selectedId = id;
    }
}
