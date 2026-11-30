package com.disney.wdpro.midichlorian;

import android.os.Looper;
import com.disney.wdpro.dlog.DLog;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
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

    @Override // com.disney.wdpro.midichlorian.ProxyFactory.ExecutionThreadEnforcer
    public void enforceNonUI(String str) {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            return;
        }
        IllegalStateException illegalStateException = new IllegalStateException(str + " accessed from the main thread, only @UIEvent methods can be executed from the main thread");
        DLog.e(illegalStateException, "Main Thread enforcer", new Object[0]);
        throw illegalStateException;
    }
}
