package com.google.mlkit.vision.common.internal;

import F5.g;
import F5.q;
import N4.N5;
import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class VisionCommonRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        return N5.n(F5.c.e(a.class).b(q.n(a.C0077a.class)).f(new g() { // from class: com.google.mlkit.vision.common.internal.d
            @Override // F5.g
            public final Object a(F5.d dVar) {
                return new a(dVar.b(a.C0077a.class));
            }
        }).d());
    }
}
