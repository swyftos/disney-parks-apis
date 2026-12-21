package com.google.android.gms.internal.measurement;

import android.os.RemoteException;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.v0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-sdk-api@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
abstract class AbstractRunnableC2804v0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final long f27678a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final long f27679b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final boolean f27680c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ F0 f27681d;

    AbstractRunnableC2804v0(F0 f10, boolean z10) {
        this.f27681d = f10;
        this.f27678a = f10.f27093b.a();
        this.f27679b = f10.f27093b.c();
        this.f27680c = z10;
    }

    abstract void a() throws RemoteException;

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f27681d.f27098g) {
            b();
            return;
        }
        try {
            a();
        } catch (Exception e10) {
            this.f27681d.k(e10, false, this.f27680c);
            b();
        }
    }

    protected void b() {
    }
}
