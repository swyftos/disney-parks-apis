package com.disney.wdpro.midichlorian;

import android.os.Looper;
import com.disney.wdpro.dlog.DLog;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
public class UIThreadEnforcer implements ProxyFactory.ExecutionThreadEnforcer {
    @Override // com.disney.wdpro.midichlorian.ProxyFactory.ExecutionThreadEnforcer
    public void enforceUI(String str) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return;
        }
        IllegalStateException illegalStateException = new IllegalStateException("UIEvent " + str + " accessed from non-main thread " + Looper.myLooper());
        DLog.e(illegalStateException, "Main Thread enforcer", new Object[0]);
        throw illegalStateException;
    }
}
