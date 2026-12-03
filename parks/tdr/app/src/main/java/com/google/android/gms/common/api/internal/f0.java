package com.google.android.gms.common.api.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class f0 implements Runnable {
    final /* synthetic */ com.google.android.gms.signin.internal.d a;
    final /* synthetic */ zact b;

    f0(zact zactVar, com.google.android.gms.signin.internal.d dVar) {
        this.b = zactVar;
        this.a = dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zact.t4(this.b, this.a);
    }
}
