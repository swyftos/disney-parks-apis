package com.google.mlkit.vision.barcode.internal;

import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.internal.mlkit_vision_barcode.zzcs;
import com.google.firebase.components.ComponentRegistrar;
import com.google.mlkit.common.sdkinternal.d;
import hc0.c;
import hc0.g;
import hc0.q;
import java.util.List;
import nd0.i;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
@KeepForSdk
public class BarcodeRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        return zzcs.zzh(c.e(i.class).b(q.k(com.google.mlkit.common.sdkinternal.i.class)).e(new g() { // from class: nd0.c
            @Override // hc0.g
            public final Object a(hc0.d dVar) {
                return new i((com.google.mlkit.common.sdkinternal.i) dVar.get(com.google.mlkit.common.sdkinternal.i.class));
            }
        }).d(), c.e(nd0.g.class).b(q.k(i.class)).b(q.k(d.class)).b(q.k(com.google.mlkit.common.sdkinternal.i.class)).e(new g() { // from class: nd0.d
            @Override // hc0.g
            public final Object a(hc0.d dVar) {
                return new g((i) dVar.get(i.class), (com.google.mlkit.common.sdkinternal.d) dVar.get(com.google.mlkit.common.sdkinternal.d.class), (com.google.mlkit.common.sdkinternal.i) dVar.get(com.google.mlkit.common.sdkinternal.i.class));
            }
        }).d());
    }
}
