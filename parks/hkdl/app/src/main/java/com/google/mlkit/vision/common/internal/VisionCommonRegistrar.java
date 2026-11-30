package com.google.mlkit.vision.common.internal;

import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.internal.mlkit_vision_common.zzp;
import com.google.firebase.components.ComponentRegistrar;
import hc0.c;
import hc0.d;
import hc0.g;
import hc0.q;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
@KeepForSdk
public class VisionCommonRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        return zzp.zzi(c.e(a.class).b(q.m(a.C0035a.class)).e(new g() { // from class: com.google.mlkit.vision.common.internal.b
            @Override // hc0.g
            public final Object a(d dVar) {
                return new a(dVar.a(a.C0035a.class));
            }
        }).d());
    }
}
