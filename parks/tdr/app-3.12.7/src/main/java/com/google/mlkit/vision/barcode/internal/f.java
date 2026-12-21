package com.google.mlkit.vision.barcode.internal;

import D6.AbstractC0765e;
import D6.C0769i;
import L4.H9;
import L4.T9;
import android.content.Context;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class f extends AbstractC0765e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C0769i f32302b;

    public f(C0769i c0769i) {
        this.f32302b = c0769i;
    }

    @Override // D6.AbstractC0765e
    protected final /* bridge */ /* synthetic */ Object a(Object obj) {
        F6.b bVar = (F6.b) obj;
        Context contextB = this.f32302b.b();
        H9 h9B = T9.b(b.d());
        return new i(this.f32302b, bVar, (k.b(contextB) || com.google.android.gms.common.e.f().a(contextB) >= 204500000) ? new k(contextB, bVar, h9B) : new l(contextB, bVar, h9B), h9B);
    }
}
