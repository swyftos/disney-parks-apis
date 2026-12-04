package com.google.mlkit.common.internal;

import F5.c;
import F5.g;
import F5.q;
import F6.a;
import H6.C0181a;
import H6.C0182b;
import H6.C0184d;
import H6.C0189i;
import H6.C0190j;
import H6.n;
import I6.b;
import L4.AbstractC0197f;
import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class CommonComponentRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        return AbstractC0197f.n(n.b, c.e(b.class).b(q.l(C0189i.class)).f(new g() { // from class: E6.a
            @Override // F5.g
            public final Object a(F5.d dVar) {
                return new I6.b((C0189i) dVar.a(C0189i.class));
            }
        }).d(), c.e(C0190j.class).f(new g() { // from class: E6.b
            @Override // F5.g
            public final Object a(F5.d dVar) {
                return new C0190j();
            }
        }).d(), c.e(G6.c.class).b(q.n(G6.c.a.class)).f(new g() { // from class: E6.c
            @Override // F5.g
            public final Object a(F5.d dVar) {
                return new G6.c(dVar.b(G6.c.a.class));
            }
        }).d(), c.e(C0184d.class).b(q.m(C0190j.class)).f(new g() { // from class: E6.d
            @Override // F5.g
            public final Object a(F5.d dVar) {
                return new C0184d(dVar.g(C0190j.class));
            }
        }).d(), c.e(C0181a.class).f(new g() { // from class: E6.e
            @Override // F5.g
            public final Object a(F5.d dVar) {
                return C0181a.a();
            }
        }).d(), c.e(C0182b.class).b(q.l(C0181a.class)).f(new g() { // from class: E6.f
            @Override // F5.g
            public final Object a(F5.d dVar) {
                return new C0182b((C0181a) dVar.a(C0181a.class));
            }
        }).d(), c.e(a.class).b(q.l(C0189i.class)).f(new g() { // from class: E6.g
            @Override // F5.g
            public final Object a(F5.d dVar) {
                return new F6.a((C0189i) dVar.a(C0189i.class));
            }
        }).d(), c.m(G6.c.a.class).b(q.m(a.class)).f(new g() { // from class: E6.h
            @Override // F5.g
            public final Object a(F5.d dVar) {
                return new G6.c.a(G6.a.class, dVar.g(F6.a.class));
            }
        }).d());
    }
}
