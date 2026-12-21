package com.disney.wdpro.support.views;

import androidx.lifecycle.GeneratedAdapter;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MethodCallsLogger;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class DebouncedTextWatcher_LifecycleAdapter implements GeneratedAdapter {
    final DebouncedTextWatcher mReceiver;

    DebouncedTextWatcher_LifecycleAdapter(DebouncedTextWatcher receiver) {
        this.mReceiver = receiver;
    }

    public void callMethods(LifecycleOwner owner, Lifecycle.Event event, boolean onAny, MethodCallsLogger logger) {
        boolean z = logger != null;
        if (!onAny && event == Lifecycle.Event.ON_PAUSE) {
            if (!z || logger.approveCall("removeMessages", 1)) {
                this.mReceiver.removeMessages();
            }
        }
    }
}
