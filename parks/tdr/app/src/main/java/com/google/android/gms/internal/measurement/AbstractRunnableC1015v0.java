package com.google.android.gms.internal.measurement;

import android.os.RemoteException;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.v0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-sdk-api@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
abstract class AbstractRunnableC1015v0 implements Runnable {
    final long a;
    final long b;
    final boolean c;
    final /* synthetic */ F0 d;

    AbstractRunnableC1015v0(F0 f0, boolean z) {
        this.d = f0;
        this.a = f0.b.a();
        this.b = f0.b.c();
        this.c = z;
    }

    abstract void a() throws RemoteException;

    @Override // java.lang.Runnable
    public final void run() {
        if (this.d.g) {
            b();
            return;
        }
        try {
            a();
        } catch (Exception e) {
            this.d.k(e, false, this.c);
            b();
        }
    }

    protected void b() {
    }
}
