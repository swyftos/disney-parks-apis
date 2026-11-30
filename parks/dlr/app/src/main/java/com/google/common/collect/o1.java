package com.google.common.collect;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
public final class o1 {
    boolean a;
    int b = -1;
    int c = -1;
    p1.o d;
    p1.o e;
    com.google.common.base.i<Object> f;

    public o1 a(int i) {
        int i2 = this.c;
        com.google.common.base.s.B(i2 == -1, "concurrency level was already set to %s", i2);
        com.google.common.base.s.d(i > 0);
        this.c = i;
        return this;
    }

    int b() {
        int i = this.c;
        if (i == -1) {
            return 4;
        }
        return i;
    }

    int c() {
        int i = this.b;
        if (i == -1) {
            return 16;
        }
        return i;
    }

    com.google.common.base.i<Object> d() {
        return (com.google.common.base.i) com.google.common.base.m.a(this.f, e().defaultEquivalence());
    }

    p1.o e() {
        return (p1.o) com.google.common.base.m.a(this.d, p1.o.STRONG);
    }

    p1.o f() {
        return (p1.o) com.google.common.base.m.a(this.e, p1.o.STRONG);
    }

    public o1 g(int i) {
        int i2 = this.b;
        com.google.common.base.s.B(i2 == -1, "initial capacity was already set to %s", i2);
        com.google.common.base.s.d(i >= 0);
        this.b = i;
        return this;
    }

    o1 h(com.google.common.base.i<Object> iVar) {
        com.google.common.base.i<Object> iVar2 = this.f;
        com.google.common.base.s.D(iVar2 == null, "key equivalence was already set to %s", iVar2);
        this.f = (com.google.common.base.i) com.google.common.base.s.s(iVar);
        this.a = true;
        return this;
    }

    public <K, V> ConcurrentMap<K, V> i() {
        return !this.a ? new ConcurrentHashMap(c(), 0.75f, b()) : p1.b(this);
    }

    o1 j(p1.o oVar) {
        p1.o oVar2 = this.d;
        com.google.common.base.s.D(oVar2 == null, "Key strength was already set to %s", oVar2);
        this.d = (p1.o) com.google.common.base.s.s(oVar);
        if (oVar != p1.o.STRONG) {
            this.a = true;
        }
        return this;
    }

    o1 k(p1.o oVar) {
        p1.o oVar2 = this.e;
        com.google.common.base.s.D(oVar2 == null, "Value strength was already set to %s", oVar2);
        this.e = (p1.o) com.google.common.base.s.s(oVar);
        if (oVar != p1.o.STRONG) {
            this.a = true;
        }
        return this;
    }

    public o1 l() {
        return j(p1.o.WEAK);
    }

    public String toString() {
        com.google.common.base.m.b bVarC = com.google.common.base.m.c(this);
        int i = this.b;
        if (i != -1) {
            bVarC.b("initialCapacity", i);
        }
        int i2 = this.c;
        if (i2 != -1) {
            bVarC.b("concurrencyLevel", i2);
        }
        p1.o oVar = this.d;
        if (oVar != null) {
            bVarC.d("keyStrength", com.google.common.base.c.f(oVar.toString()));
        }
        p1.o oVar2 = this.e;
        if (oVar2 != null) {
            bVarC.d("valueStrength", com.google.common.base.c.f(oVar2.toString()));
        }
        if (this.f != null) {
            bVarC.k("keyEquivalence");
        }
        return bVarC.toString();
    }
}
