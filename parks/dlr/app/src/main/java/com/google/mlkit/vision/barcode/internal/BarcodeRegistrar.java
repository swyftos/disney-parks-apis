package com.google.mlkit.vision.barcode.internal;

import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.internal.mlkit_vision_barcode.zzcs;
import com.google.firebase.components.ComponentRegistrar;
import com.google.mlkit.common.sdkinternal.d;
import gb0.c;
import gb0.g;
import gb0.q;
import java.util.List;
import sc0.i;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@KeepForSdk
public class BarcodeRegistrar implements ComponentRegistrar {
    public final List getComponents() {
        return zzcs.zzh(c.e(i.class).b(q.k(com.google.mlkit.common.sdkinternal.i.class)).e(new g() { // from class: sc0.c
            public final Object a(gb0.d dVar) {
                return new i((com.google.mlkit.common.sdkinternal.i) dVar.get(com.google.mlkit.common.sdkinternal.i.class));
            }
        }).d(), c.e(sc0.g.class).b(q.k(i.class)).b(q.k(d.class)).b(q.k(com.google.mlkit.common.sdkinternal.i.class)).e(new g() { // from class: sc0.d
            public final Object a(gb0.d dVar) {
                return new g((i) dVar.get(i.class), (com.google.mlkit.common.sdkinternal.d) dVar.get(com.google.mlkit.common.sdkinternal.d.class), (com.google.mlkit.common.sdkinternal.i) dVar.get(com.google.mlkit.common.sdkinternal.i.class));
            }
        }).d());
    }
}
