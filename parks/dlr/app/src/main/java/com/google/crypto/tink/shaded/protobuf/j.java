package com.google.crypto.tink.shaded.protobuf;

import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
final class j implements f1 {
    private final i a;
    private int b;
    private int c;
    private int d = 0;

    private j(i iVar) {
        i iVar2 = (i) a0.b(iVar, "input");
        this.a = iVar2;
        iVar2.d = this;
    }

    public static j P(i iVar) {
        j jVar = iVar.d;
        return jVar != null ? jVar : new j(iVar);
    }

    private <T> void Q(T t, g1<T> g1Var, p pVar) throws IOException {
        int i = this.c;
        this.c = s1.c(s1.a(this.b), 4);
        try {
            g1Var.f(t, this, pVar);
            if (this.b != this.c) {
                throw b0.h();
            }
            this.c = i;
        } catch (Throwable th) {
            this.c = i;
            throw th;
        }
    }

    private <T> void R(T t, g1<T> g1Var, p pVar) throws IOException {
        int iD = this.a.D();
        i iVar = this.a;
        if (iVar.a >= iVar.b) {
            throw b0.i();
        }
        int iM = iVar.m(iD);
        this.a.a++;
        g1Var.f(t, this, pVar);
        this.a.a(0);
        i iVar2 = this.a;
        iVar2.a--;
        iVar2.l(iM);
    }

    private <T> T S(g1<T> g1Var, p pVar) throws IOException {
        T tNewInstance = g1Var.newInstance();
        Q(tNewInstance, g1Var, pVar);
        g1Var.c(tNewInstance);
        return tNewInstance;
    }

    private <T> T T(g1<T> g1Var, p pVar) throws IOException {
        T tNewInstance = g1Var.newInstance();
        R(tNewInstance, g1Var, pVar);
        g1Var.c(tNewInstance);
        return tNewInstance;
    }

    private void V(int i) throws IOException {
        if (this.a.e() != i) {
            throw b0.m();
        }
    }

    private void W(int i) throws IOException {
        if (s1.b(this.b) != i) {
            throw b0.e();
        }
    }

    private void X(int i) throws IOException {
        if ((i & 3) != 0) {
            throw b0.h();
        }
    }

    private void Y(int i) throws IOException {
        if ((i & 7) != 0) {
            throw b0.h();
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.f1
    public int A() throws IOException {
        W(0);
        return this.a.u();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.f1
    public void B(List<Long> list) throws IOException {
        int iC;
        int iC2;
        if (!(list instanceof j0)) {
            int iB = s1.b(this.b);
            if (iB == 1) {
                do {
                    list.add(Long.valueOf(this.a.s()));
                    if (this.a.f()) {
                        return;
                    } else {
                        iC = this.a.C();
                    }
                } while (iC == this.b);
                this.d = iC;
                return;
            }
            if (iB != 2) {
                throw b0.e();
            }
            int iD = this.a.D();
            Y(iD);
            int iE = this.a.e() + iD;
            do {
                list.add(Long.valueOf(this.a.s()));
            } while (this.a.e() < iE);
            return;
        }
        j0 j0Var = (j0) list;
        int iB2 = s1.b(this.b);
        if (iB2 == 1) {
            do {
                j0Var.g(this.a.s());
                if (this.a.f()) {
                    return;
                } else {
                    iC2 = this.a.C();
                }
            } while (iC2 == this.b);
            this.d = iC2;
            return;
        }
        if (iB2 != 2) {
            throw b0.e();
        }
        int iD2 = this.a.D();
        Y(iD2);
        int iE2 = this.a.e() + iD2;
        do {
            j0Var.g(this.a.s());
        } while (this.a.e() < iE2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.f1
    public void C(List<Integer> list) throws IOException {
        int iC;
        int iC2;
        if (!(list instanceof z)) {
            int iB = s1.b(this.b);
            if (iB == 0) {
                do {
                    list.add(Integer.valueOf(this.a.D()));
                    if (this.a.f()) {
                        return;
                    } else {
                        iC = this.a.C();
                    }
                } while (iC == this.b);
                this.d = iC;
                return;
            }
            if (iB != 2) {
                throw b0.e();
            }
            int iE = this.a.e() + this.a.D();
            do {
                list.add(Integer.valueOf(this.a.D()));
            } while (this.a.e() < iE);
            V(iE);
            return;
        }
        z zVar = (z) list;
        int iB2 = s1.b(this.b);
        if (iB2 == 0) {
            do {
                zVar.addInt(this.a.D());
                if (this.a.f()) {
                    return;
                } else {
                    iC2 = this.a.C();
                }
            } while (iC2 == this.b);
            this.d = iC2;
            return;
        }
        if (iB2 != 2) {
            throw b0.e();
        }
        int iE2 = this.a.e() + this.a.D();
        do {
            zVar.addInt(this.a.D());
        } while (this.a.e() < iE2);
        V(iE2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.f1
    public int D() throws IOException {
        W(5);
        return this.a.r();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.f1
    public long E() throws IOException {
        W(0);
        return this.a.z();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.f1
    public String F() throws IOException {
        W(2);
        return this.a.A();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.f1
    public int G() throws IOException {
        W(5);
        return this.a.w();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.f1
    public String H() throws IOException {
        W(2);
        return this.a.B();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.f1
    public <T> void I(T t, g1<T> g1Var, p pVar) throws IOException {
        W(3);
        Q(t, g1Var, pVar);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.f1
    @Deprecated
    public <T> T J(Class<T> cls, p pVar) throws IOException {
        W(3);
        return (T) S(c1.a().c(cls), pVar);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.f1
    public <K, V> void K(Map<K, V> map, l0.a<K, V> aVar, p pVar) throws IOException {
        W(2);
        this.a.m(this.a.D());
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.crypto.tink.shaded.protobuf.f1
    public <T> void L(List<T> list, g1<T> g1Var, p pVar) throws IOException {
        int iC;
        if (s1.b(this.b) != 2) {
            throw b0.e();
        }
        int i = this.b;
        do {
            list.add(T(g1Var, pVar));
            if (this.a.f() || this.d != 0) {
                return;
            } else {
                iC = this.a.C();
            }
        } while (iC == i);
        this.d = iC;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.f1
    public <T> void M(T t, g1<T> g1Var, p pVar) throws IOException {
        W(2);
        R(t, g1Var, pVar);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.f1
    public <T> T N(Class<T> cls, p pVar) throws IOException {
        W(2);
        return (T) T(c1.a().c(cls), pVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.crypto.tink.shaded.protobuf.f1
    @Deprecated
    public <T> void O(List<T> list, g1<T> g1Var, p pVar) throws IOException {
        int iC;
        if (s1.b(this.b) != 3) {
            throw b0.e();
        }
        int i = this.b;
        do {
            list.add(S(g1Var, pVar));
            if (this.a.f() || this.d != 0) {
                return;
            } else {
                iC = this.a.C();
            }
        } while (iC == i);
        this.d = iC;
    }

    public void U(List<String> list, boolean z) throws IOException {
        int iC;
        int iC2;
        if (s1.b(this.b) != 2) {
            throw b0.e();
        }
        if (!(list instanceof f0) || z) {
            do {
                list.add(z ? H() : F());
                if (this.a.f()) {
                    return;
                } else {
                    iC = this.a.C();
                }
            } while (iC == this.b);
            this.d = iC;
            return;
        }
        f0 f0Var = (f0) list;
        do {
            f0Var.p0(g());
            if (this.a.f()) {
                return;
            } else {
                iC2 = this.a.C();
            }
        } while (iC2 == this.b);
        this.d = iC2;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.f1
    public void a(List<Long> list) throws IOException {
        int iC;
        int iC2;
        if (!(list instanceof j0)) {
            int iB = s1.b(this.b);
            if (iB == 0) {
                do {
                    list.add(Long.valueOf(this.a.z()));
                    if (this.a.f()) {
                        return;
                    } else {
                        iC = this.a.C();
                    }
                } while (iC == this.b);
                this.d = iC;
                return;
            }
            if (iB != 2) {
                throw b0.e();
            }
            int iE = this.a.e() + this.a.D();
            do {
                list.add(Long.valueOf(this.a.z()));
            } while (this.a.e() < iE);
            V(iE);
            return;
        }
        j0 j0Var = (j0) list;
        int iB2 = s1.b(this.b);
        if (iB2 == 0) {
            do {
                j0Var.g(this.a.z());
                if (this.a.f()) {
                    return;
                } else {
                    iC2 = this.a.C();
                }
            } while (iC2 == this.b);
            this.d = iC2;
            return;
        }
        if (iB2 != 2) {
            throw b0.e();
        }
        int iE2 = this.a.e() + this.a.D();
        do {
            j0Var.g(this.a.z());
        } while (this.a.e() < iE2);
        V(iE2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.f1
    public long b() throws IOException {
        W(1);
        return this.a.x();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.f1
    public int c() throws IOException {
        W(0);
        return this.a.D();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.f1
    public int d() throws IOException {
        W(0);
        return this.a.q();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.f1
    public int e() throws IOException {
        W(0);
        return this.a.y();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.f1
    public void f(List<Boolean> list) throws IOException {
        int iC;
        int iC2;
        if (!(list instanceof f)) {
            int iB = s1.b(this.b);
            if (iB == 0) {
                do {
                    list.add(Boolean.valueOf(this.a.n()));
                    if (this.a.f()) {
                        return;
                    } else {
                        iC = this.a.C();
                    }
                } while (iC == this.b);
                this.d = iC;
                return;
            }
            if (iB != 2) {
                throw b0.e();
            }
            int iE = this.a.e() + this.a.D();
            do {
                list.add(Boolean.valueOf(this.a.n()));
            } while (this.a.e() < iE);
            V(iE);
            return;
        }
        f fVar = (f) list;
        int iB2 = s1.b(this.b);
        if (iB2 == 0) {
            do {
                fVar.g(this.a.n());
                if (this.a.f()) {
                    return;
                } else {
                    iC2 = this.a.C();
                }
            } while (iC2 == this.b);
            this.d = iC2;
            return;
        }
        if (iB2 != 2) {
            throw b0.e();
        }
        int iE2 = this.a.e() + this.a.D();
        do {
            fVar.g(this.a.n());
        } while (this.a.e() < iE2);
        V(iE2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.f1
    public h g() throws IOException {
        W(2);
        return this.a.o();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.f1
    public int getTag() {
        return this.b;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.f1
    public void h(List<Integer> list) throws IOException {
        int iC;
        int iC2;
        if (!(list instanceof z)) {
            int iB = s1.b(this.b);
            if (iB == 0) {
                do {
                    list.add(Integer.valueOf(this.a.y()));
                    if (this.a.f()) {
                        return;
                    } else {
                        iC = this.a.C();
                    }
                } while (iC == this.b);
                this.d = iC;
                return;
            }
            if (iB != 2) {
                throw b0.e();
            }
            int iE = this.a.e() + this.a.D();
            do {
                list.add(Integer.valueOf(this.a.y()));
            } while (this.a.e() < iE);
            V(iE);
            return;
        }
        z zVar = (z) list;
        int iB2 = s1.b(this.b);
        if (iB2 == 0) {
            do {
                zVar.addInt(this.a.y());
                if (this.a.f()) {
                    return;
                } else {
                    iC2 = this.a.C();
                }
            } while (iC2 == this.b);
            this.d = iC2;
            return;
        }
        if (iB2 != 2) {
            throw b0.e();
        }
        int iE2 = this.a.e() + this.a.D();
        do {
            zVar.addInt(this.a.y());
        } while (this.a.e() < iE2);
        V(iE2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.f1
    public long i() throws IOException {
        W(0);
        return this.a.E();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.f1
    public void j(List<Long> list) throws IOException {
        int iC;
        int iC2;
        if (!(list instanceof j0)) {
            int iB = s1.b(this.b);
            if (iB == 1) {
                do {
                    list.add(Long.valueOf(this.a.x()));
                    if (this.a.f()) {
                        return;
                    } else {
                        iC = this.a.C();
                    }
                } while (iC == this.b);
                this.d = iC;
                return;
            }
            if (iB != 2) {
                throw b0.e();
            }
            int iD = this.a.D();
            Y(iD);
            int iE = this.a.e() + iD;
            do {
                list.add(Long.valueOf(this.a.x()));
            } while (this.a.e() < iE);
            return;
        }
        j0 j0Var = (j0) list;
        int iB2 = s1.b(this.b);
        if (iB2 == 1) {
            do {
                j0Var.g(this.a.x());
                if (this.a.f()) {
                    return;
                } else {
                    iC2 = this.a.C();
                }
            } while (iC2 == this.b);
            this.d = iC2;
            return;
        }
        if (iB2 != 2) {
            throw b0.e();
        }
        int iD2 = this.a.D();
        Y(iD2);
        int iE2 = this.a.e() + iD2;
        do {
            j0Var.g(this.a.x());
        } while (this.a.e() < iE2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.f1
    public void k(List<Integer> list) throws IOException {
        int iC;
        int iC2;
        if (!(list instanceof z)) {
            int iB = s1.b(this.b);
            if (iB == 0) {
                do {
                    list.add(Integer.valueOf(this.a.u()));
                    if (this.a.f()) {
                        return;
                    } else {
                        iC = this.a.C();
                    }
                } while (iC == this.b);
                this.d = iC;
                return;
            }
            if (iB != 2) {
                throw b0.e();
            }
            int iE = this.a.e() + this.a.D();
            do {
                list.add(Integer.valueOf(this.a.u()));
            } while (this.a.e() < iE);
            V(iE);
            return;
        }
        z zVar = (z) list;
        int iB2 = s1.b(this.b);
        if (iB2 == 0) {
            do {
                zVar.addInt(this.a.u());
                if (this.a.f()) {
                    return;
                } else {
                    iC2 = this.a.C();
                }
            } while (iC2 == this.b);
            this.d = iC2;
            return;
        }
        if (iB2 != 2) {
            throw b0.e();
        }
        int iE2 = this.a.e() + this.a.D();
        do {
            zVar.addInt(this.a.u());
        } while (this.a.e() < iE2);
        V(iE2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.f1
    public void l(List<Integer> list) throws IOException {
        int iC;
        int iC2;
        if (!(list instanceof z)) {
            int iB = s1.b(this.b);
            if (iB == 2) {
                int iD = this.a.D();
                X(iD);
                int iE = this.a.e() + iD;
                do {
                    list.add(Integer.valueOf(this.a.r()));
                } while (this.a.e() < iE);
                return;
            }
            if (iB != 5) {
                throw b0.e();
            }
            do {
                list.add(Integer.valueOf(this.a.r()));
                if (this.a.f()) {
                    return;
                } else {
                    iC = this.a.C();
                }
            } while (iC == this.b);
            this.d = iC;
            return;
        }
        z zVar = (z) list;
        int iB2 = s1.b(this.b);
        if (iB2 == 2) {
            int iD2 = this.a.D();
            X(iD2);
            int iE2 = this.a.e() + iD2;
            do {
                zVar.addInt(this.a.r());
            } while (this.a.e() < iE2);
            return;
        }
        if (iB2 != 5) {
            throw b0.e();
        }
        do {
            zVar.addInt(this.a.r());
            if (this.a.f()) {
                return;
            } else {
                iC2 = this.a.C();
            }
        } while (iC2 == this.b);
        this.d = iC2;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.f1
    public int m() throws IOException {
        int i = this.d;
        if (i != 0) {
            this.b = i;
            this.d = 0;
        } else {
            this.b = this.a.C();
        }
        int i2 = this.b;
        if (i2 == 0 || i2 == this.c) {
            return Integer.MAX_VALUE;
        }
        return s1.a(i2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.f1
    public void n(List<String> list) throws IOException {
        U(list, false);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.f1
    public void o(List<Float> list) throws IOException {
        int iC;
        int iC2;
        if (!(list instanceof w)) {
            int iB = s1.b(this.b);
            if (iB == 2) {
                int iD = this.a.D();
                X(iD);
                int iE = this.a.e() + iD;
                do {
                    list.add(Float.valueOf(this.a.t()));
                } while (this.a.e() < iE);
                return;
            }
            if (iB != 5) {
                throw b0.e();
            }
            do {
                list.add(Float.valueOf(this.a.t()));
                if (this.a.f()) {
                    return;
                } else {
                    iC = this.a.C();
                }
            } while (iC == this.b);
            this.d = iC;
            return;
        }
        w wVar = (w) list;
        int iB2 = s1.b(this.b);
        if (iB2 == 2) {
            int iD2 = this.a.D();
            X(iD2);
            int iE2 = this.a.e() + iD2;
            do {
                wVar.f(this.a.t());
            } while (this.a.e() < iE2);
            return;
        }
        if (iB2 != 5) {
            throw b0.e();
        }
        do {
            wVar.f(this.a.t());
            if (this.a.f()) {
                return;
            } else {
                iC2 = this.a.C();
            }
        } while (iC2 == this.b);
        this.d = iC2;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.f1
    public boolean p() throws IOException {
        int i;
        if (this.a.f() || (i = this.b) == this.c) {
            return false;
        }
        return this.a.F(i);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.f1
    public void q(List<h> list) throws IOException {
        int iC;
        if (s1.b(this.b) != 2) {
            throw b0.e();
        }
        do {
            list.add(g());
            if (this.a.f()) {
                return;
            } else {
                iC = this.a.C();
            }
        } while (iC == this.b);
        this.d = iC;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.f1
    public void r(List<Double> list) throws IOException {
        int iC;
        int iC2;
        if (!(list instanceof m)) {
            int iB = s1.b(this.b);
            if (iB == 1) {
                do {
                    list.add(Double.valueOf(this.a.p()));
                    if (this.a.f()) {
                        return;
                    } else {
                        iC = this.a.C();
                    }
                } while (iC == this.b);
                this.d = iC;
                return;
            }
            if (iB != 2) {
                throw b0.e();
            }
            int iD = this.a.D();
            Y(iD);
            int iE = this.a.e() + iD;
            do {
                list.add(Double.valueOf(this.a.p()));
            } while (this.a.e() < iE);
            return;
        }
        m mVar = (m) list;
        int iB2 = s1.b(this.b);
        if (iB2 == 1) {
            do {
                mVar.f(this.a.p());
                if (this.a.f()) {
                    return;
                } else {
                    iC2 = this.a.C();
                }
            } while (iC2 == this.b);
            this.d = iC2;
            return;
        }
        if (iB2 != 2) {
            throw b0.e();
        }
        int iD2 = this.a.D();
        Y(iD2);
        int iE2 = this.a.e() + iD2;
        do {
            mVar.f(this.a.p());
        } while (this.a.e() < iE2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.f1
    public double readDouble() throws IOException {
        W(1);
        return this.a.p();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.f1
    public float readFloat() throws IOException {
        W(5);
        return this.a.t();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.f1
    public long s() throws IOException {
        W(0);
        return this.a.v();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.f1
    public long t() throws IOException {
        W(1);
        return this.a.s();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.f1
    public void u(List<Integer> list) throws IOException {
        int iC;
        int iC2;
        if (!(list instanceof z)) {
            int iB = s1.b(this.b);
            if (iB == 2) {
                int iD = this.a.D();
                X(iD);
                int iE = this.a.e() + iD;
                do {
                    list.add(Integer.valueOf(this.a.w()));
                } while (this.a.e() < iE);
                return;
            }
            if (iB != 5) {
                throw b0.e();
            }
            do {
                list.add(Integer.valueOf(this.a.w()));
                if (this.a.f()) {
                    return;
                } else {
                    iC = this.a.C();
                }
            } while (iC == this.b);
            this.d = iC;
            return;
        }
        z zVar = (z) list;
        int iB2 = s1.b(this.b);
        if (iB2 == 2) {
            int iD2 = this.a.D();
            X(iD2);
            int iE2 = this.a.e() + iD2;
            do {
                zVar.addInt(this.a.w());
            } while (this.a.e() < iE2);
            return;
        }
        if (iB2 != 5) {
            throw b0.e();
        }
        do {
            zVar.addInt(this.a.w());
            if (this.a.f()) {
                return;
            } else {
                iC2 = this.a.C();
            }
        } while (iC2 == this.b);
        this.d = iC2;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.f1
    public boolean v() throws IOException {
        W(0);
        return this.a.n();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.f1
    public void w(List<Long> list) throws IOException {
        int iC;
        int iC2;
        if (!(list instanceof j0)) {
            int iB = s1.b(this.b);
            if (iB == 0) {
                do {
                    list.add(Long.valueOf(this.a.E()));
                    if (this.a.f()) {
                        return;
                    } else {
                        iC = this.a.C();
                    }
                } while (iC == this.b);
                this.d = iC;
                return;
            }
            if (iB != 2) {
                throw b0.e();
            }
            int iE = this.a.e() + this.a.D();
            do {
                list.add(Long.valueOf(this.a.E()));
            } while (this.a.e() < iE);
            V(iE);
            return;
        }
        j0 j0Var = (j0) list;
        int iB2 = s1.b(this.b);
        if (iB2 == 0) {
            do {
                j0Var.g(this.a.E());
                if (this.a.f()) {
                    return;
                } else {
                    iC2 = this.a.C();
                }
            } while (iC2 == this.b);
            this.d = iC2;
            return;
        }
        if (iB2 != 2) {
            throw b0.e();
        }
        int iE2 = this.a.e() + this.a.D();
        do {
            j0Var.g(this.a.E());
        } while (this.a.e() < iE2);
        V(iE2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.f1
    public void x(List<Long> list) throws IOException {
        int iC;
        int iC2;
        if (!(list instanceof j0)) {
            int iB = s1.b(this.b);
            if (iB == 0) {
                do {
                    list.add(Long.valueOf(this.a.v()));
                    if (this.a.f()) {
                        return;
                    } else {
                        iC = this.a.C();
                    }
                } while (iC == this.b);
                this.d = iC;
                return;
            }
            if (iB != 2) {
                throw b0.e();
            }
            int iE = this.a.e() + this.a.D();
            do {
                list.add(Long.valueOf(this.a.v()));
            } while (this.a.e() < iE);
            V(iE);
            return;
        }
        j0 j0Var = (j0) list;
        int iB2 = s1.b(this.b);
        if (iB2 == 0) {
            do {
                j0Var.g(this.a.v());
                if (this.a.f()) {
                    return;
                } else {
                    iC2 = this.a.C();
                }
            } while (iC2 == this.b);
            this.d = iC2;
            return;
        }
        if (iB2 != 2) {
            throw b0.e();
        }
        int iE2 = this.a.e() + this.a.D();
        do {
            j0Var.g(this.a.v());
        } while (this.a.e() < iE2);
        V(iE2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.f1
    public void y(List<Integer> list) throws IOException {
        int iC;
        int iC2;
        if (!(list instanceof z)) {
            int iB = s1.b(this.b);
            if (iB == 0) {
                do {
                    list.add(Integer.valueOf(this.a.q()));
                    if (this.a.f()) {
                        return;
                    } else {
                        iC = this.a.C();
                    }
                } while (iC == this.b);
                this.d = iC;
                return;
            }
            if (iB != 2) {
                throw b0.e();
            }
            int iE = this.a.e() + this.a.D();
            do {
                list.add(Integer.valueOf(this.a.q()));
            } while (this.a.e() < iE);
            V(iE);
            return;
        }
        z zVar = (z) list;
        int iB2 = s1.b(this.b);
        if (iB2 == 0) {
            do {
                zVar.addInt(this.a.q());
                if (this.a.f()) {
                    return;
                } else {
                    iC2 = this.a.C();
                }
            } while (iC2 == this.b);
            this.d = iC2;
            return;
        }
        if (iB2 != 2) {
            throw b0.e();
        }
        int iE2 = this.a.e() + this.a.D();
        do {
            zVar.addInt(this.a.q());
        } while (this.a.e() < iE2);
        V(iE2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.f1
    public void z(List<String> list) throws IOException {
        U(list, true);
    }
}
