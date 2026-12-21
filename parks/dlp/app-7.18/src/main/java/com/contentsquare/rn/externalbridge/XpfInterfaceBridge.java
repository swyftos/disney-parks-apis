package com.contentsquare.rn.externalbridge;

import com.contentsquare.android.api.bridge.xpf.ExternalBridgeInterface;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes3.dex */
public interface XpfInterfaceBridge {
    void registerExternalBridge(ExternalBridgeInterface externalBridgeInterface);

    void unregisterExternalBridge(ExternalBridgeInterface externalBridgeInterface);

    public static class Factory {
        public static XpfInterfaceBridge defaultInstance() {
            return new XpfInterfaceBridgeImpl();
        }
    }
}
