package com.google.mlkit.vision.common.internal;

import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.internal.mlkit_vision_common.zzp;
import com.google.firebase.components.ComponentRegistrar;
import gb0.c;
import gb0.d;
import gb0.g;
import gb0.q;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@KeepForSdk
public class VisionCommonRegistrar implements ComponentRegistrar {
    public final List getComponents() {
        return zzp.zzi(c.e(a.class).b(q.m(a.C0005a.class)).e(new g() { // from class: com.google.mlkit.vision.common.internal.b
            public final Object a(d dVar) {
                return new a(dVar.b(a.C0005a.class));
            }
        }).d());
    }
}
