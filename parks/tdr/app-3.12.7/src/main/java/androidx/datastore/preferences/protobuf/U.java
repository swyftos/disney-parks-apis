package androidx.datastore.preferences.protobuf;

import java.io.IOException;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: MessageSetSchema.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class U<T> implements f0<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final P f18080a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final l0<?, ?> f18081b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f18082c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final AbstractC2291o<?> f18083d;

    private U(l0<?, ?> l0Var, AbstractC2291o<?> abstractC2291o, P p10) {
        this.f18081b = l0Var;
        this.f18082c = abstractC2291o.e(p10);
        this.f18083d = abstractC2291o;
        this.f18080a = p10;
    }

    private <UT, UB> int j(l0<UT, UB> l0Var, T t10) {
        return l0Var.i(l0Var.g(t10));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private <UT, UB, ET extends C2294s.b<ET>> void k(l0<UT, UB> l0Var, AbstractC2291o<ET> abstractC2291o, T t10, e0 e0Var, C2290n c2290n) throws Throwable {
        l0<UT, UB> l0Var2;
        UB ubF = l0Var.f(t10);
        Object objD = abstractC2291o.d(t10);
        while (e0Var.G() != Integer.MAX_VALUE) {
            try {
                U u10 = this;
                l0Var2 = l0Var;
                AbstractC2291o<ET> abstractC2291o2 = abstractC2291o;
                e0 e0Var2 = e0Var;
                C2290n c2290n2 = c2290n;
                try {
                    if (!u10.m(e0Var2, c2290n2, abstractC2291o2, objD, l0Var2, ubF)) {
                        l0Var2.o(t10, ubF);
                        return;
                    }
                    this = (U<T>) u10;
                    e0Var = e0Var2;
                    c2290n = c2290n2;
                    abstractC2291o = abstractC2291o2;
                    l0Var = l0Var2;
                } catch (Throwable th) {
                    th = th;
                    Throwable th2 = th;
                    l0Var2.o(t10, ubF);
                    throw th2;
                }
            } catch (Throwable th3) {
                th = th3;
                l0Var2 = l0Var;
            }
        }
        l0Var.o(t10, ubF);
    }

    static <T> U<T> l(l0<?, ?> l0Var, AbstractC2291o<?> abstractC2291o, P p10) {
        return new U<>(l0Var, abstractC2291o, p10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private <UT, UB, ET extends C2294s.b<ET>> boolean m(e0 e0Var, C2290n c2290n, AbstractC2291o<ET> abstractC2291o, C2294s<ET> c2294s, l0<UT, UB> l0Var, UB ub2) throws IOException {
        int iS = e0Var.s();
        int iG = 0;
        if (iS != q0.f18223a) {
            if (q0.b(iS) != 2) {
                return e0Var.K();
            }
            Object objB = abstractC2291o.b(c2290n, this.f18080a, q0.a(iS));
            if (objB == null) {
                return l0Var.m(ub2, e0Var, 0);
            }
            abstractC2291o.h(e0Var, objB, c2290n, c2294s);
            return true;
        }
        Object objB2 = null;
        AbstractC2283g abstractC2283gO = null;
        while (e0Var.G() != Integer.MAX_VALUE) {
            int iS2 = e0Var.s();
            if (iS2 == q0.f18225c) {
                iG = e0Var.g();
                objB2 = abstractC2291o.b(c2290n, this.f18080a, iG);
            } else if (iS2 == q0.f18226d) {
                if (objB2 != null) {
                    abstractC2291o.h(e0Var, objB2, c2290n, c2294s);
                } else {
                    abstractC2283gO = e0Var.o();
                }
            } else if (!e0Var.K()) {
                break;
            }
        }
        if (e0Var.s() != q0.f18224b) {
            throw InvalidProtocolBufferException.b();
        }
        if (abstractC2283gO != null) {
            if (objB2 != null) {
                abstractC2291o.i(abstractC2283gO, objB2, c2290n, c2294s);
            } else {
                l0Var.d(ub2, iG, abstractC2283gO);
            }
        }
        return true;
    }

    private <UT, UB> void n(l0<UT, UB> l0Var, T t10, r0 r0Var) throws IOException {
        l0Var.s(l0Var.g(t10), r0Var);
    }

    @Override // androidx.datastore.preferences.protobuf.f0
    public void a(T t10, T t11) {
        h0.G(this.f18081b, t10, t11);
        if (this.f18082c) {
            h0.E(this.f18083d, t10, t11);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.f0
    public void b(T t10, e0 e0Var, C2290n c2290n) throws Throwable {
        k(this.f18081b, this.f18083d, t10, e0Var, c2290n);
    }

    @Override // androidx.datastore.preferences.protobuf.f0
    public void c(T t10) {
        this.f18081b.j(t10);
        this.f18083d.f(t10);
    }

    @Override // androidx.datastore.preferences.protobuf.f0
    public final boolean d(T t10) {
        return this.f18083d.c(t10).p();
    }

    @Override // androidx.datastore.preferences.protobuf.f0
    public int e(T t10) {
        int iJ = j(this.f18081b, t10);
        return this.f18082c ? iJ + this.f18083d.c(t10).j() : iJ;
    }

    @Override // androidx.datastore.preferences.protobuf.f0
    public T f() {
        P p10 = this.f18080a;
        return p10 instanceof AbstractC2298w ? (T) ((AbstractC2298w) p10).J() : (T) p10.newBuilderForType().H();
    }

    @Override // androidx.datastore.preferences.protobuf.f0
    public int g(T t10) {
        int iHashCode = this.f18081b.g(t10).hashCode();
        return this.f18082c ? (iHashCode * 53) + this.f18083d.c(t10).hashCode() : iHashCode;
    }

    @Override // androidx.datastore.preferences.protobuf.f0
    public void h(T t10, r0 r0Var) throws IOException {
        Iterator itT = this.f18083d.c(t10).t();
        while (itT.hasNext()) {
            Map.Entry entry = (Map.Entry) itT.next();
            C2294s.b bVar = (C2294s.b) entry.getKey();
            if (bVar.getLiteJavaType() != q0.c.MESSAGE || bVar.isRepeated() || bVar.isPacked()) {
                throw new IllegalStateException("Found invalid MessageSet item.");
            }
            if (entry instanceof A.b) {
                r0Var.b(bVar.getNumber(), ((A.b) entry).a().e());
            } else {
                r0Var.b(bVar.getNumber(), entry.getValue());
            }
        }
        n(this.f18081b, t10, r0Var);
    }

    @Override // androidx.datastore.preferences.protobuf.f0
    public boolean i(T t10, T t11) {
        if (!this.f18081b.g(t10).equals(this.f18081b.g(t11))) {
            return false;
        }
        if (this.f18082c) {
            return this.f18083d.c(t10).equals(this.f18083d.c(t11));
        }
        return true;
    }
}
