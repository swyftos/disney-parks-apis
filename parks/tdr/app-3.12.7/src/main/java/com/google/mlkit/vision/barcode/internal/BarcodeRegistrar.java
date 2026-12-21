package com.google.mlkit.vision.barcode.internal;

import C5.d;
import C5.q;
import D6.C0764d;
import D6.C0769i;
import L4.AbstractC1161d0;
import com.google.firebase.components.ComponentRegistrar;
import com.google.mlkit.vision.barcode.internal.f;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class BarcodeRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        return AbstractC1161d0.n(C5.c.e(f.class).b(q.l(C0769i.class)).f(new C5.g() { // from class: I6.a
            @Override // C5.g
            public final Object a(d dVar) {
                return new f((C0769i) dVar.a(C0769i.class));
            }
        }).d(), C5.c.e(e.class).b(q.l(f.class)).b(q.l(C0764d.class)).b(q.l(C0769i.class)).f(new C5.g() { // from class: com.google.mlkit.vision.barcode.internal.c
            @Override // C5.g
            public final Object a(C5.d dVar) {
                return new e((f) dVar.a(f.class), (C0764d) dVar.a(C0764d.class), (C0769i) dVar.a(C0769i.class));
            }
        }).d());
    }
}
