package org.chromium.net;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import org.chromium.base.TraceEvent;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
final class x extends BroadcastReceiver {
    private final ProxyChangeListener a;

    x(ProxyChangeListener proxyChangeListener) {
        this.a = proxyChangeListener;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        TraceEvent traceEventW = TraceEvent.W("ProxyBroadcastReceiver#onReceive");
        try {
            if ("android.intent.action.PROXY_CHANGE".equals(intent.getAction())) {
                this.a.n(intent);
            }
            if (traceEventW != null) {
                traceEventW.close();
            }
        } catch (Throwable th) {
            if (traceEventW != null) {
                try {
                    traceEventW.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }
}
