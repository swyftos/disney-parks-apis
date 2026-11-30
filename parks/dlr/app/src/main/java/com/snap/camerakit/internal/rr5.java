package com.snap.camerakit.internal;

import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class rr5 implements b31 {
    public static final rr5 a = new rr5();

    @Override // com.snap.camerakit.internal.b31
    public final boolean b(Object obj) {
        Throwable th = (Throwable) obj;
        vc0.j(th, "error");
        if (!(th instanceof TimeoutException)) {
            return false;
        }
        fu0.a.f("EventAggregator", "Timed out while waiting for events to publish", new Object[0]);
        return true;
    }
}
