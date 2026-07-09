package com.limehcik.morphaligner;

public interface NetworkBridge {
    NetworkBridge INSTANCE = PlatformImpl.getBridge();

    void sendAlignRequest();
}