package com.snap.camerakit.internal;

import java.io.IOException;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class a54 implements Runnable {
    public final /* synthetic */ ah4 a;

    public a54(ah4 ah4Var) {
        this.a = ah4Var;
    }

    public abstract void a();

    @Override // java.lang.Runnable
    public final void run() {
        try {
            if (this.a.i == null) {
                throw new IOException("Unable to perform write due to unavailable sink.");
            }
            a();
        } catch (Exception e) {
            ((qk3) this.a.d).m(e);
        }
    }
}
