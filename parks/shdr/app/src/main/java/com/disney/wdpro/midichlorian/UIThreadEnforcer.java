package com.disney.wdpro.midichlorian;

import android.os.Looper;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class UIThreadEnforcer implements ProxyFactory.ExecutionThreadEnforcer {
    @Override // com.disney.wdpro.midichlorian.ProxyFactory.ExecutionThreadEnforcer
    public void enforceNonUI(String str) {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            return;
        }
        throw new IllegalStateException(str + " accessed from the main thread, only @UIEvent methods can be executed from the main thread");
    }

    @Override // com.disney.wdpro.midichlorian.ProxyFactory.ExecutionThreadEnforcer
    public void enforceUI(String str) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return;
        }
        throw new IllegalStateException("UIEvent " + str + " accessed from non-main thread " + Looper.myLooper());
    }
}
