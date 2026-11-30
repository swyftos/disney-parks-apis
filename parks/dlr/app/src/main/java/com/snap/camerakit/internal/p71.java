package com.snap.camerakit.internal;

import java.util.concurrent.ScheduledFuture;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class p71 {
    public final Object a;
    public ScheduledFuture b;
    public boolean c;

    public p71(Object obj) {
        this.a = obj;
    }

    public final void a(ScheduledFuture scheduledFuture) {
        boolean z;
        synchronized (this.a) {
            try {
                z = this.c;
                if (!z) {
                    this.b = scheduledFuture;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z) {
            scheduledFuture.cancel(false);
        }
    }
}
