package com.google.mlkit.common.internal;

import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.internal.mlkit_common.zzaf;
import com.google.firebase.components.ComponentRegistrar;
import com.google.mlkit.common.sdkinternal.a;
import com.google.mlkit.common.sdkinternal.d;
import com.google.mlkit.common.sdkinternal.i;
import com.google.mlkit.common.sdkinternal.j;
import com.google.mlkit.common.sdkinternal.n;
import hc0.c;
import hc0.g;
import hc0.q;
import java.util.List;
import jd0.b;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
@KeepForSdk
public class CommonComponentRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        return zzaf.zzi(n.b, c.e(b.class).b(q.k(i.class)).e(new g() { // from class: gd0.a
            @Override // hc0.g
            public final Object a(hc0.d dVar) {
                return new jd0.b((i) dVar.get(i.class));
            }
        }).d(), c.e(j.class).e(new g() { // from class: gd0.b
            @Override // hc0.g
            public final Object a(hc0.d dVar) {
                return new j();
            }
        }).d(), c.e(id0.c.class).b(q.m(id0.c.a.class)).e(new g() { // from class: gd0.c
            @Override // hc0.g
            public final Object a(hc0.d dVar) {
                return new id0.c(dVar.a(id0.c.a.class));
            }
        }).d(), c.e(d.class).b(q.l(j.class)).e(new g() { // from class: gd0.d
            @Override // hc0.g
            public final Object a(hc0.d dVar) {
                return new com.google.mlkit.common.sdkinternal.d(dVar.b(j.class));
            }
        }).d(), c.e(a.class).e(new g() { // from class: gd0.e
            @Override // hc0.g
            public final Object a(hc0.d dVar) {
                return com.google.mlkit.common.sdkinternal.a.a();
            }
        }).d(), c.e(com.google.mlkit.common.sdkinternal.b.class).b(q.k(a.class)).e(new g() { // from class: gd0.f
            @Override // hc0.g
            public final Object a(hc0.d dVar) {
                return new com.google.mlkit.common.sdkinternal.b((com.google.mlkit.common.sdkinternal.a) dVar.get(com.google.mlkit.common.sdkinternal.a.class));
            }
        }).d(), c.e(hd0.a.class).b(q.k(i.class)).e(new g() { // from class: gd0.g
            @Override // hc0.g
            public final Object a(hc0.d dVar) {
                return new hd0.a((i) dVar.get(i.class));
            }
        }).d(), c.m(id0.c.a.class).b(q.l(hd0.a.class)).e(new g() { // from class: gd0.h
            @Override // hc0.g
            public final Object a(hc0.d dVar) {
                return new id0.c.a(id0.a.class, dVar.b(hd0.a.class));
            }
        }).d());
    }
}
