package com.google.android.gms.common.api.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class G implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ H f26393a;

    G(H h10) {
        this.f26393a = h10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        I i10 = this.f26393a.f26394a;
        i10.f26396g.c(i10.f26396g.getClass().getName().concat(" disconnecting because it was signed out."));
    }
}
