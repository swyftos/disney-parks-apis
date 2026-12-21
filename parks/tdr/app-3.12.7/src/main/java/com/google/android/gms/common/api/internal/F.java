package com.google.android.gms.common.api.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class F implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ int f26391a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ I f26392b;

    F(I i10, int i11) {
        this.f26392b = i10;
        this.f26391a = i11;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f26392b.i(this.f26391a);
    }
}
