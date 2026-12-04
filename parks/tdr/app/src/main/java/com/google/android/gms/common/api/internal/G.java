package com.google.android.gms.common.api.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class G implements Runnable {
    final /* synthetic */ H a;

    G(H h) {
        this.a = h;
    }

    @Override // java.lang.Runnable
    public final void run() {
        I i = this.a.a;
        i.g.c(i.g.getClass().getName().concat(" disconnecting because it was signed out."));
    }
}
