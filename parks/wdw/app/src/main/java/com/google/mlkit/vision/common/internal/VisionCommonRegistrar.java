package com.google.mlkit.vision.common.internal;

import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.internal.mlkit_vision_common.zzp;
import com.google.firebase.components.ComponentRegistrar;
import java.util.List;
import oc0.c;
import oc0.d;
import oc0.g;
import oc0.q;

/* JADX INFO: loaded from: classes36.dex */
@KeepForSdk
public class VisionCommonRegistrar implements ComponentRegistrar {
    public final List getComponents() {
        return zzp.zzi(c.c(a.class).b(q.m(a.C0003a.class)).e(new g() { // from class: com.google.mlkit.vision.common.internal.b
            public final Object a(d dVar) {
                return new a(dVar.a(a.C0003a.class));
            }
        }).d());
    }
}
