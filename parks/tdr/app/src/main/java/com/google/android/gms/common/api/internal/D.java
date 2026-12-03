package com.google.android.gms.common.api.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class D implements ComponentCallbacks2C0784c.a {
    final /* synthetic */ C0786e a;

    D(C0786e c0786e) {
        this.a = c0786e;
    }

    @Override // com.google.android.gms.common.api.internal.ComponentCallbacks2C0784c.a
    public final void a(boolean z) {
        C0786e c0786e = this.a;
        c0786e.n.sendMessage(c0786e.n.obtainMessage(1, Boolean.valueOf(z)));
    }
}
