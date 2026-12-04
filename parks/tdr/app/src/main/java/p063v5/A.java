package p063v5;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import p059u5.b;
import p059u5.e;
import p059u5.i;
import p059u5.m;

/* JADX INFO: compiled from: MapMaker.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class A {
    boolean a;
    int b = -1;
    int c = -1;
    B.n d;
    B.n e;
    e<Object> f;

    int a() {
        int i = this.c;
        if (i == -1) {
            return 4;
        }
        return i;
    }

    int b() {
        int i = this.b;
        if (i == -1) {
            return 16;
        }
        return i;
    }

    e<Object> c() {
        return (e) i.a(this.f, d().b());
    }

    B.n d() {
        return (B.n) i.a(this.d, B.n.a);
    }

    B.n e() {
        return (B.n) i.a(this.e, B.n.a);
    }

    public <K, V> ConcurrentMap<K, V> f() {
        return !this.a ? new ConcurrentHashMap(b(), 0.75f, a()) : B.b(this);
    }

    A g(B.n nVar) {
        B.n nVar2 = this.d;
        m.q(nVar2 == null, "Key strength was already set to %s", nVar2);
        this.d = (B.n) m.j(nVar);
        if (nVar != B.n.a) {
            this.a = true;
        }
        return this;
    }

    public A h() {
        return g(B.n.b);
    }

    public String toString() {
        i.b bVarB = i.b(this);
        int i = this.b;
        if (i != -1) {
            bVarB.a("initialCapacity", i);
        }
        int i2 = this.c;
        if (i2 != -1) {
            bVarB.a("concurrencyLevel", i2);
        }
        B.n nVar = this.d;
        if (nVar != null) {
            bVarB.b("keyStrength", b.e(nVar.toString()));
        }
        B.n nVar2 = this.e;
        if (nVar2 != null) {
            bVarB.b("valueStrength", b.e(nVar2.toString()));
        }
        if (this.f != null) {
            bVarB.h("keyEquivalence");
        }
        return bVarB.toString();
    }
}
