package com.google.android.gms.common.api.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class D implements ComponentCallbacks2C2573c.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ C2575e f26389a;

    D(C2575e c2575e) {
        this.f26389a = c2575e;
    }

    @Override // com.google.android.gms.common.api.internal.ComponentCallbacks2C2573c.a
    public final void a(boolean z10) {
        C2575e c2575e = this.f26389a;
        c2575e.f26471n.sendMessage(c2575e.f26471n.obtainMessage(1, Boolean.valueOf(z10)));
    }
}
