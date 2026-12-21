package p267u5;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import p254t5.b;
import p254t5.e;
import p254t5.i;
import p254t5.m;

/* JADX INFO: compiled from: MapMaker.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    boolean f55033a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f55034b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f55035c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    B.n f55036d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    B.n f55037e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    e<Object> f55038f;

    int a() {
        int i10 = this.f55035c;
        if (i10 == -1) {
            return 4;
        }
        return i10;
    }

    int b() {
        int i10 = this.f55034b;
        if (i10 == -1) {
            return 16;
        }
        return i10;
    }

    e<Object> c() {
        return (e) i.a(this.f55038f, d().b());
    }

    B.n d() {
        return (B.n) i.a(this.f55036d, B.n.f55072a);
    }

    B.n e() {
        return (B.n) i.a(this.f55037e, B.n.f55072a);
    }

    public <K, V> ConcurrentMap<K, V> f() {
        return !this.f55033a ? new ConcurrentHashMap(b(), 0.75f, a()) : B.b(this);
    }

    A g(B.n nVar) {
        B.n nVar2 = this.f55036d;
        m.q(nVar2 == null, "Key strength was already set to %s", nVar2);
        this.f55036d = (B.n) m.j(nVar);
        if (nVar != B.n.f55072a) {
            this.f55033a = true;
        }
        return this;
    }

    public A h() {
        return g(B.n.f55073b);
    }

    public String toString() {
        i.b bVarB = i.b(this);
        int i10 = this.f55034b;
        if (i10 != -1) {
            bVarB.a("initialCapacity", i10);
        }
        int i11 = this.f55035c;
        if (i11 != -1) {
            bVarB.a("concurrencyLevel", i11);
        }
        B.n nVar = this.f55036d;
        if (nVar != null) {
            bVarB.b("keyStrength", b.e(nVar.toString()));
        }
        B.n nVar2 = this.f55037e;
        if (nVar2 != null) {
            bVarB.b("valueStrength", b.e(nVar2.toString()));
        }
        if (this.f55038f != null) {
            bVarB.h("keyEquivalence");
        }
        return bVarB.toString();
    }
}
