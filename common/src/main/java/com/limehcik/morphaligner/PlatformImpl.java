package com.limehcik.morphaligner;

public class PlatformImpl {
    private static NetworkBridge bridge;

    public static void registerBridge(NetworkBridge impl) {
        bridge = impl;
    }

    public static NetworkBridge getBridge() {
        return bridge;
    }
}