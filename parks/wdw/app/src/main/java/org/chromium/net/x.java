package org.chromium.net;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import org.chromium.base.TraceEvent;

/* JADX INFO: loaded from: classes10.dex */
final class x extends BroadcastReceiver {
    private final ProxyChangeListener a;

    x(ProxyChangeListener proxyChangeListener) {
        this.a = proxyChangeListener;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        TraceEvent traceEventB0 = TraceEvent.b0("ProxyBroadcastReceiver#onReceive");
        try {
            if ("android.intent.action.PROXY_CHANGE".equals(intent.getAction())) {
                this.a.n(intent);
            }
            if (traceEventB0 != null) {
                traceEventB0.close();
            }
        } catch (Throwable th) {
            if (traceEventB0 != null) {
                try {
                    traceEventB0.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }
}
