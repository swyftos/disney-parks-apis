package com.google.mlkit.vision.barcode.internal;

import H6.AbstractC0185e;
import H6.C0189i;
import M4.H9;
import M4.T9;
import android.content.Context;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class f extends AbstractC0185e {
    private final C0189i b;

    public f(C0189i c0189i) {
        this.b = c0189i;
    }

    @Override // H6.AbstractC0185e
    protected final /* bridge */ /* synthetic */ Object a(Object obj) {
        J6.b bVar = (J6.b) obj;
        Context contextB = this.b.b();
        H9 h9B = T9.b(b.d());
        return new i(this.b, bVar, (k.b(contextB) || com.google.android.gms.common.e.f().a(contextB) >= 204500000) ? new k(contextB, bVar, h9B) : new l(contextB, bVar, h9B), h9B);
    }
}
