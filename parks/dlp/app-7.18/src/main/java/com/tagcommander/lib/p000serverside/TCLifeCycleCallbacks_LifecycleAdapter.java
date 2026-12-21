package com.tagcommander.lib.p000serverside;

import androidx.lifecycle.GeneratedAdapter;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MethodCallsLogger;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes4.dex */
public class TCLifeCycleCallbacks_LifecycleAdapter implements GeneratedAdapter {
    final TCLifeCycleCallbacks mReceiver;

    TCLifeCycleCallbacks_LifecycleAdapter(TCLifeCycleCallbacks tCLifeCycleCallbacks) {
        this.mReceiver = tCLifeCycleCallbacks;
    }

    public void callMethods(LifecycleOwner lifecycleOwner, Lifecycle.Event event, boolean z, MethodCallsLogger methodCallsLogger) {
        boolean z2 = methodCallsLogger != null;
        if (z) {
            return;
        }
        if (event == Lifecycle.Event.ON_START) {
            if (!z2 || methodCallsLogger.approveCall("onForeground", 1)) {
                this.mReceiver.onForeground();
                return;
            }
            return;
        }
        if (event == Lifecycle.Event.ON_STOP) {
            if (!z2 || methodCallsLogger.approveCall("onBackground", 1)) {
                this.mReceiver.onBackground();
            }
        }
    }
}
