package com.google.mlkit.vision.barcode.internal;

import ae0.i;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.internal.mlkit_vision_barcode.zzcs;
import com.google.firebase.components.ComponentRegistrar;
import com.google.mlkit.common.sdkinternal.d;
import java.util.List;
import oc0.c;
import oc0.g;
import oc0.q;

/* JADX INFO: loaded from: classes36.dex */
@KeepForSdk
public class BarcodeRegistrar implements ComponentRegistrar {
    public final List getComponents() {
        return zzcs.zzh(c.c(i.class).b(q.j(com.google.mlkit.common.sdkinternal.i.class)).e(new g() { // from class: ae0.c
            public final Object a(oc0.d dVar) {
                return new i((com.google.mlkit.common.sdkinternal.i) dVar.get(com.google.mlkit.common.sdkinternal.i.class));
            }
        }).d(), c.c(ae0.g.class).b(q.j(i.class)).b(q.j(d.class)).b(q.j(com.google.mlkit.common.sdkinternal.i.class)).e(new g() { // from class: ae0.d
            public final Object a(oc0.d dVar) {
                return new g((i) dVar.get(i.class), (com.google.mlkit.common.sdkinternal.d) dVar.get(com.google.mlkit.common.sdkinternal.d.class), (com.google.mlkit.common.sdkinternal.i) dVar.get(com.google.mlkit.common.sdkinternal.i.class));
            }
        }).d());
    }
}
