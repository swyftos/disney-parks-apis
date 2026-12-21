package com.google.mlkit.vision.barcode.internal;

import D6.C0764d;
import D6.C0769i;
import L4.T9;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f32299a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C0764d f32300b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final C0769i f32301c;

    e(f fVar, C0764d c0764d, C0769i c0769i) {
        this.f32299a = fVar;
        this.f32300b = c0764d;
        this.f32301c = c0769i;
    }

    public final zzh a(F6.b bVar) {
        return new zzh(bVar, (i) this.f32299a.b(bVar), this.f32300b.a(bVar.c()), T9.b(b.d()), this.f32301c);
    }
}
