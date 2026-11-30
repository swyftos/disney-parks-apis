package com.snap.camerakit.internal;

import java.util.HashSet;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class qd1 {
    public final Object a = new Object();
    public HashSet b = new HashSet();
    public lg2 c;
    public final /* synthetic */ wn1 d;

    public qd1(wn1 wn1Var) {
        this.d = wn1Var;
    }

    public final void a(lg2 lg2Var) {
        synchronized (this.a) {
            try {
                if (this.c != null) {
                    return;
                }
                this.c = lg2Var;
                boolean zIsEmpty = this.b.isEmpty();
                if (zIsEmpty) {
                    this.d.G.d(lg2Var);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
