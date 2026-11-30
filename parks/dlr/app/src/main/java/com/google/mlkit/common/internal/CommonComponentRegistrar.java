package com.google.mlkit.common.internal;

import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.internal.mlkit_common.zzaf;
import com.google.firebase.components.ComponentRegistrar;
import com.google.mlkit.common.sdkinternal.a;
import com.google.mlkit.common.sdkinternal.d;
import com.google.mlkit.common.sdkinternal.i;
import com.google.mlkit.common.sdkinternal.j;
import com.google.mlkit.common.sdkinternal.n;
import gb0.c;
import gb0.g;
import gb0.q;
import java.util.List;
import oc0.b;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@KeepForSdk
public class CommonComponentRegistrar implements ComponentRegistrar {
    public final List getComponents() {
        return zzaf.zzi(n.b, c.e(b.class).b(q.k(i.class)).e(new g() { // from class: lc0.a
            public final Object a(gb0.d dVar) {
                return new oc0.b((i) dVar.get(i.class));
            }
        }).d(), c.e(j.class).e(new g() { // from class: lc0.b
            public final Object a(gb0.d dVar) {
                return new j();
            }
        }).d(), c.e(nc0.c.class).b(q.m(nc0.c.a.class)).e(new g() { // from class: lc0.c
            public final Object a(gb0.d dVar) {
                return new nc0.c(dVar.b(nc0.c.a.class));
            }
        }).d(), c.e(d.class).b(q.l(j.class)).e(new g() { // from class: lc0.d
            public final Object a(gb0.d dVar) {
                return new com.google.mlkit.common.sdkinternal.d(dVar.c(j.class));
            }
        }).d(), c.e(a.class).e(new g() { // from class: lc0.e
            public final Object a(gb0.d dVar) {
                return com.google.mlkit.common.sdkinternal.a.a();
            }
        }).d(), c.e(com.google.mlkit.common.sdkinternal.b.class).b(q.k(a.class)).e(new g() { // from class: lc0.f
            public final Object a(gb0.d dVar) {
                return new com.google.mlkit.common.sdkinternal.b((com.google.mlkit.common.sdkinternal.a) dVar.get(com.google.mlkit.common.sdkinternal.a.class));
            }
        }).d(), c.e(mc0.a.class).b(q.k(i.class)).e(new g() { // from class: lc0.g
            public final Object a(gb0.d dVar) {
                return new mc0.a((i) dVar.get(i.class));
            }
        }).d(), c.m(nc0.c.a.class).b(q.l(mc0.a.class)).e(new g() { // from class: lc0.h
            public final Object a(gb0.d dVar) {
                return new nc0.c.a(nc0.a.class, dVar.c(mc0.a.class));
            }
        }).d());
    }
}
