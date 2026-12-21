package com.google.mlkit.common.internal;

import B6.a;
import C5.c;
import C5.g;
import C5.q;
import D6.C0761a;
import D6.C0762b;
import D6.C0764d;
import D6.C0769i;
import D6.C0770j;
import D6.n;
import E6.b;
import K4.AbstractC0947f;
import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class CommonComponentRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        return AbstractC0947f.n(n.f1594b, c.e(b.class).b(q.l(C0769i.class)).f(new g() { // from class: A6.a
            @Override // C5.g
            public final Object a(C5.d dVar) {
                return new E6.b((C0769i) dVar.a(C0769i.class));
            }
        }).d(), c.e(C0770j.class).f(new g() { // from class: A6.b
            @Override // C5.g
            public final Object a(C5.d dVar) {
                return new C0770j();
            }
        }).d(), c.e(C6.c.class).b(q.n(C6.c.a.class)).f(new g() { // from class: A6.c
            @Override // C5.g
            public final Object a(C5.d dVar) {
                return new C6.c(dVar.c(C6.c.a.class));
            }
        }).d(), c.e(C0764d.class).b(q.m(C0770j.class)).f(new g() { // from class: A6.d
            @Override // C5.g
            public final Object a(C5.d dVar) {
                return new C0764d(dVar.h(C0770j.class));
            }
        }).d(), c.e(C0761a.class).f(new g() { // from class: A6.e
            @Override // C5.g
            public final Object a(C5.d dVar) {
                return C0761a.a();
            }
        }).d(), c.e(C0762b.class).b(q.l(C0761a.class)).f(new g() { // from class: A6.f
            @Override // C5.g
            public final Object a(C5.d dVar) {
                return new C0762b((C0761a) dVar.a(C0761a.class));
            }
        }).d(), c.e(a.class).b(q.l(C0769i.class)).f(new g() { // from class: A6.g
            @Override // C5.g
            public final Object a(C5.d dVar) {
                return new B6.a((C0769i) dVar.a(C0769i.class));
            }
        }).d(), c.m(C6.c.a.class).b(q.m(a.class)).f(new g() { // from class: A6.h
            @Override // C5.g
            public final Object a(C5.d dVar) {
                return new C6.c.a(C6.a.class, dVar.h(B6.a.class));
            }
        }).d());
    }
}
