package com.google.mlkit.common.internal;

import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.internal.mlkit_common.zzaf;
import com.google.firebase.components.ComponentRegistrar;
import com.google.mlkit.common.sdkinternal.a;
import com.google.mlkit.common.sdkinternal.d;
import com.google.mlkit.common.sdkinternal.i;
import com.google.mlkit.common.sdkinternal.j;
import com.google.mlkit.common.sdkinternal.n;
import java.util.List;
import oc0.c;
import oc0.g;
import oc0.q;
import wd0.b;

/* JADX INFO: loaded from: classes36.dex */
@KeepForSdk
public class CommonComponentRegistrar implements ComponentRegistrar {
    public final List getComponents() {
        return zzaf.zzi(n.b, c.c(b.class).b(q.j(i.class)).e(new g() { // from class: td0.a
            public final Object a(oc0.d dVar) {
                return new wd0.b((i) dVar.get(i.class));
            }
        }).d(), c.c(j.class).e(new g() { // from class: td0.b
            public final Object a(oc0.d dVar) {
                return new j();
            }
        }).d(), c.c(vd0.c.class).b(q.m(vd0.c.a.class)).e(new g() { // from class: td0.c
            public final Object a(oc0.d dVar) {
                return new vd0.c(dVar.a(vd0.c.a.class));
            }
        }).d(), c.c(d.class).b(q.l(j.class)).e(new g() { // from class: td0.d
            public final Object a(oc0.d dVar) {
                return new com.google.mlkit.common.sdkinternal.d(dVar.c(j.class));
            }
        }).d(), c.c(a.class).e(new g() { // from class: td0.e
            public final Object a(oc0.d dVar) {
                return com.google.mlkit.common.sdkinternal.a.a();
            }
        }).d(), c.c(com.google.mlkit.common.sdkinternal.b.class).b(q.j(a.class)).e(new g() { // from class: td0.f
            public final Object a(oc0.d dVar) {
                return new com.google.mlkit.common.sdkinternal.b((com.google.mlkit.common.sdkinternal.a) dVar.get(com.google.mlkit.common.sdkinternal.a.class));
            }
        }).d(), c.c(ud0.a.class).b(q.j(i.class)).e(new g() { // from class: td0.g
            public final Object a(oc0.d dVar) {
                return new ud0.a((i) dVar.get(i.class));
            }
        }).d(), c.m(vd0.c.a.class).b(q.l(ud0.a.class)).e(new g() { // from class: td0.h
            public final Object a(oc0.d dVar) {
                return new vd0.c.a(vd0.a.class, dVar.c(ud0.a.class));
            }
        }).d());
    }
}
