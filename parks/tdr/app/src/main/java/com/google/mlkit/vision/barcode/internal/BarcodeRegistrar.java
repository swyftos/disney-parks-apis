package com.google.mlkit.vision.barcode.internal;

import F5.d;
import F5.q;
import H6.C0184d;
import H6.C0189i;
import M4.AbstractC0263d0;
import com.google.firebase.components.ComponentRegistrar;
import com.google.mlkit.vision.barcode.internal.f;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class BarcodeRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        return AbstractC0263d0.n(F5.c.e(f.class).b(q.l(C0189i.class)).f(new F5.g() { // from class: M6.a
            @Override // F5.g
            public final Object a(d dVar) {
                return new f((C0189i) dVar.a(C0189i.class));
            }
        }).d(), F5.c.e(e.class).b(q.l(f.class)).b(q.l(C0184d.class)).b(q.l(C0189i.class)).f(new F5.g() { // from class: com.google.mlkit.vision.barcode.internal.c
            @Override // F5.g
            public final Object a(F5.d dVar) {
                return new e((f) dVar.a(f.class), (C0184d) dVar.a(C0184d.class), (C0189i) dVar.a(C0189i.class));
            }
        }).d());
    }
}
