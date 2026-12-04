package androidx.datastore.preferences.protobuf;

import java.io.IOException;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: MessageSetSchema.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class U<T> implements f0<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final P f8728a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final l0<?, ?> f8729b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f8730c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final AbstractC0818o<?> f8731d;

    private U(l0<?, ?> l0Var, AbstractC0818o<?> abstractC0818o, P p5) {
        this.f8729b = l0Var;
        this.f8730c = abstractC0818o.e(p5);
        this.f8731d = abstractC0818o;
        this.f8728a = p5;
    }

    private <UT, UB> int j(l0<UT, UB> l0Var, T t5) {
        return l0Var.i(l0Var.g(t5));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private <UT, UB, ET extends C0821s.b<ET>> void k(l0<UT, UB> l0Var, AbstractC0818o<ET> abstractC0818o, T t5, e0 e0Var, C0817n c0817n) throws Throwable {
        l0<UT, UB> l0Var2;
        UB ubF = l0Var.f(t5);
        Object objD = abstractC0818o.d(t5);
        while (e0Var.G() != Integer.MAX_VALUE) {
            try {
                U u4 = this;
                l0Var2 = l0Var;
                AbstractC0818o<ET> abstractC0818o2 = abstractC0818o;
                e0 e0Var2 = e0Var;
                C0817n c0817n2 = c0817n;
                try {
                    if (!u4.m(e0Var2, c0817n2, abstractC0818o2, objD, l0Var2, ubF)) {
                        l0Var2.o(t5, ubF);
                        return;
                    }
                    this = (U<T>) u4;
                    e0Var = e0Var2;
                    c0817n = c0817n2;
                    abstractC0818o = abstractC0818o2;
                    l0Var = l0Var2;
                } catch (Throwable th) {
                    th = th;
                    Throwable th2 = th;
                    l0Var2.o(t5, ubF);
                    throw th2;
                }
            } catch (Throwable th3) {
                th = th3;
                l0Var2 = l0Var;
            }
        }
        l0Var.o(t5, ubF);
    }

    static <T> U<T> l(l0<?, ?> l0Var, AbstractC0818o<?> abstractC0818o, P p5) {
        return new U<>(l0Var, abstractC0818o, p5);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private <UT, UB, ET extends C0821s.b<ET>> boolean m(e0 e0Var, C0817n c0817n, AbstractC0818o<ET> abstractC0818o, C0821s<ET> c0821s, l0<UT, UB> l0Var, UB ub) throws IOException {
        int iS = e0Var.s();
        int iG = 0;
        if (iS != q0.f8871a) {
            if (q0.b(iS) != 2) {
                return e0Var.K();
            }
            Object objB = abstractC0818o.b(c0817n, this.f8728a, q0.a(iS));
            if (objB == null) {
                return l0Var.m(ub, e0Var, 0);
            }
            abstractC0818o.h(e0Var, objB, c0817n, c0821s);
            return true;
        }
        Object objB2 = null;
        AbstractC0810g abstractC0810gO = null;
        while (e0Var.G() != Integer.MAX_VALUE) {
            int iS2 = e0Var.s();
            if (iS2 == q0.f8873c) {
                iG = e0Var.g();
                objB2 = abstractC0818o.b(c0817n, this.f8728a, iG);
            } else if (iS2 == q0.f8874d) {
                if (objB2 != null) {
                    abstractC0818o.h(e0Var, objB2, c0817n, c0821s);
                } else {
                    abstractC0810gO = e0Var.o();
                }
            } else if (!e0Var.K()) {
                break;
            }
        }
        if (e0Var.s() != q0.f8872b) {
            throw InvalidProtocolBufferException.b();
        }
        if (abstractC0810gO != null) {
            if (objB2 != null) {
                abstractC0818o.i(abstractC0810gO, objB2, c0817n, c0821s);
            } else {
                l0Var.d(ub, iG, abstractC0810gO);
            }
        }
        return true;
    }

    private <UT, UB> void n(l0<UT, UB> l0Var, T t5, r0 r0Var) throws IOException {
        l0Var.s(l0Var.g(t5), r0Var);
    }

    @Override // androidx.datastore.preferences.protobuf.f0
    public void a(T t5, T t6) {
        h0.G(this.f8729b, t5, t6);
        if (this.f8730c) {
            h0.E(this.f8731d, t5, t6);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.f0
    public void b(T t5, e0 e0Var, C0817n c0817n) throws Throwable {
        k(this.f8729b, this.f8731d, t5, e0Var, c0817n);
    }

    @Override // androidx.datastore.preferences.protobuf.f0
    public void c(T t5) {
        this.f8729b.j(t5);
        this.f8731d.f(t5);
    }

    @Override // androidx.datastore.preferences.protobuf.f0
    public final boolean d(T t5) {
        return this.f8731d.c(t5).p();
    }

    @Override // androidx.datastore.preferences.protobuf.f0
    public int e(T t5) {
        int iJ = j(this.f8729b, t5);
        return this.f8730c ? iJ + this.f8731d.c(t5).j() : iJ;
    }

    @Override // androidx.datastore.preferences.protobuf.f0
    public T f() {
        P p5 = this.f8728a;
        return p5 instanceof AbstractC0825w ? (T) ((AbstractC0825w) p5).I() : (T) p5.newBuilderForType().G();
    }

    @Override // androidx.datastore.preferences.protobuf.f0
    public int g(T t5) {
        int iHashCode = this.f8729b.g(t5).hashCode();
        return this.f8730c ? (iHashCode * 53) + this.f8731d.c(t5).hashCode() : iHashCode;
    }

    @Override // androidx.datastore.preferences.protobuf.f0
    public void h(T t5, r0 r0Var) throws IOException {
        Iterator itT = this.f8731d.c(t5).t();
        while (itT.hasNext()) {
            Map.Entry entry = (Map.Entry) itT.next();
            C0821s.b bVar = (C0821s.b) entry.getKey();
            if (bVar.getLiteJavaType() != q0.c.MESSAGE || bVar.isRepeated() || bVar.isPacked()) {
                throw new IllegalStateException("Found invalid MessageSet item.");
            }
            if (entry instanceof A.b) {
                r0Var.b(bVar.getNumber(), ((A.b) entry).a().e());
            } else {
                r0Var.b(bVar.getNumber(), entry.getValue());
            }
        }
        n(this.f8729b, t5, r0Var);
    }

    @Override // androidx.datastore.preferences.protobuf.f0
    public boolean i(T t5, T t6) {
        if (!this.f8729b.g(t5).equals(this.f8729b.g(t6))) {
            return false;
        }
        if (this.f8730c) {
            return this.f8731d.c(t5).equals(this.f8731d.c(t6));
        }
        return true;
    }
}
