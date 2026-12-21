package com.contentsquare.rn.externalbridge;

import android.util.Log;
import com.contentsquare.android.api.bridge.xpf.ExternalBridgeInterface;
import com.contentsquare.android.api.bridge.xpf.XpfInterface;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes3.dex */
class XpfInterfaceBridgeImpl implements XpfInterfaceBridge {
    private final String objectInstanceName = "INSTANCE";

    XpfInterfaceBridgeImpl() {
    }

    @Override // com.contentsquare.rn.externalbridge.XpfInterfaceBridge
    public void registerExternalBridge(ExternalBridgeInterface externalBridgeInterface) {
        try {
            Object obj = XpfInterface.class.getDeclaredField("INSTANCE").get(null);
            Method declaredMethod = XpfInterface.class.getDeclaredMethod(XpfInterfaceChannel.REGISTER_EXTERNAL_BRIDGE.getValue(), ExternalBridgeInterface.class);
            declaredMethod.setAccessible(true);
            declaredMethod.invoke(obj, externalBridgeInterface);
        } catch (Exception e) {
            Log.e("CSLIB", "Error invoking method", e);
        }
    }

    @Override // com.contentsquare.rn.externalbridge.XpfInterfaceBridge
    public void unregisterExternalBridge(ExternalBridgeInterface externalBridgeInterface) {
        try {
            XpfInterface.class.getDeclaredMethod(XpfInterfaceChannel.UNREGISTER_EXTERNAL_BRIDGE.getValue(), ExternalBridgeInterface.class).invoke(XpfInterface.class.getDeclaredField("INSTANCE").get(null), externalBridgeInterface);
        } catch (Exception e) {
            Log.e("CSLIB", "Error invoking method", e);
        }
    }
}
