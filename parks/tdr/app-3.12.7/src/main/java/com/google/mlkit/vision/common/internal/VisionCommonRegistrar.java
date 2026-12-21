package com.google.mlkit.vision.common.internal;

import C5.g;
import C5.q;
import M4.N5;
import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class VisionCommonRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        return N5.n(C5.c.e(a.class).b(q.n(a.C0311a.class)).f(new g() { // from class: com.google.mlkit.vision.common.internal.d
            @Override // C5.g
            public final Object a(C5.d dVar) {
                return new a(dVar.c(a.C0311a.class));
            }
        }).d());
    }
}
