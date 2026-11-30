package com.disney.wdpro.support.views;

import androidx.lifecycle.GeneratedAdapter;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MethodCallsLogger;

/* JADX INFO: loaded from: classes3.dex */
public class DebouncedTextWatcher_LifecycleAdapter implements GeneratedAdapter {
    final DebouncedTextWatcher mReceiver;

    DebouncedTextWatcher_LifecycleAdapter(DebouncedTextWatcher receiver) {
        this.mReceiver = receiver;
    }

    @Override // androidx.lifecycle.GeneratedAdapter
    public void callMethods(LifecycleOwner owner, Lifecycle.Event event, boolean onAny, MethodCallsLogger logger) {
        boolean z = logger != null;
        if (!onAny && event == Lifecycle.Event.ON_PAUSE) {
            if (!z || logger.approveCall("removeMessages", 1)) {
                this.mReceiver.removeMessages();
            }
        }
    }
}
