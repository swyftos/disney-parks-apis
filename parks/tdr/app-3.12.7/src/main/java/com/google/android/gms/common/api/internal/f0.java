package com.google.android.gms.common.api.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class f0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ com.google.android.gms.signin.internal.d f26475a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ zact f26476b;

    f0(zact zactVar, com.google.android.gms.signin.internal.d dVar) {
        this.f26476b = zactVar;
        this.f26475a = dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zact.t4(this.f26476b, this.f26475a);
    }
}
