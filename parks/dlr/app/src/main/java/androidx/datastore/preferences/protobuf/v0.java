package androidx.datastore.preferences.protobuf;

import java.io.IOException;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
final class v0<T> implements g1<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final r0 f7804a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final n1<?, ?> f7805b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f7806c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final p<?> f7807d;

    private v0(n1<?, ?> n1Var, p<?> pVar, r0 r0Var) {
        this.f7805b = n1Var;
        this.f7806c = pVar.e(r0Var);
        this.f7807d = pVar;
        this.f7804a = r0Var;
    }

    private <UT, UB> int g(n1<UT, UB> n1Var, T t5) {
        return n1Var.i(n1Var.g(t5));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private <UT, UB, ET extends t.b<ET>> void h(n1<UT, UB> n1Var, p<ET> pVar, T t5, f1 f1Var, o oVar) throws Throwable {
        n1<UT, UB> n1Var2;
        UB ubF = n1Var.f(t5);
        Object objD = pVar.d(t5);
        while (f1Var.m() != Integer.MAX_VALUE) {
            try {
                v0 v0Var = this;
                n1Var2 = n1Var;
                p<ET> pVar2 = pVar;
                f1 f1Var2 = f1Var;
                o oVar2 = oVar;
                try {
                    if (!v0Var.j(f1Var2, oVar2, pVar2, objD, n1Var2, ubF)) {
                        n1Var2.o(t5, ubF);
                        return;
                    }
                    this = (v0<T>) v0Var;
                    f1Var = f1Var2;
                    oVar = oVar2;
                    pVar = pVar2;
                    n1Var = n1Var2;
                } catch (Throwable th) {
                    th = th;
                    Throwable th2 = th;
                    n1Var2.o(t5, ubF);
                    throw th2;
                }
            } catch (Throwable th3) {
                th = th3;
                n1Var2 = n1Var;
            }
        }
        n1Var.o(t5, ubF);
    }

    static <T> v0<T> i(n1<?, ?> n1Var, p<?> pVar, r0 r0Var) {
        return new v0<>(n1Var, pVar, r0Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private <UT, UB, ET extends t.b<ET>> boolean j(f1 f1Var, o oVar, p<ET> pVar, t<ET> tVar, n1<UT, UB> n1Var, UB ub) throws IOException {
        int tag = f1Var.getTag();
        int iC = 0;
        if (tag != s1.f7772a) {
            if (s1.b(tag) != 2) {
                return f1Var.p();
            }
            Object objB = pVar.b(oVar, this.f7804a, s1.a(tag));
            if (objB == null) {
                return n1Var.m(ub, f1Var, 0);
            }
            pVar.h(f1Var, objB, oVar, tVar);
            return true;
        }
        Object objB2 = null;
        g gVarG = null;
        while (f1Var.m() != Integer.MAX_VALUE) {
            int tag2 = f1Var.getTag();
            if (tag2 == s1.f7774c) {
                iC = f1Var.c();
                objB2 = pVar.b(oVar, this.f7804a, iC);
            } else if (tag2 == s1.f7775d) {
                if (objB2 != null) {
                    pVar.h(f1Var, objB2, oVar, tVar);
                } else {
                    gVarG = f1Var.g();
                }
            } else if (!f1Var.p()) {
                break;
            }
        }
        if (f1Var.getTag() != s1.f7773b) {
            throw a0.b();
        }
        if (gVarG != null) {
            if (objB2 != null) {
                pVar.i(gVarG, objB2, oVar, tVar);
            } else {
                n1Var.d(ub, iC, gVarG);
            }
        }
        return true;
    }

    private <UT, UB> void k(n1<UT, UB> n1Var, T t5, t1 t1Var) throws IOException {
        n1Var.s(n1Var.g(t5), t1Var);
    }

    @Override // androidx.datastore.preferences.protobuf.g1
    public void a(T t5, T t6) {
        i1.G(this.f7805b, t5, t6);
        if (this.f7806c) {
            i1.E(this.f7807d, t5, t6);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.g1
    public final boolean b(T t5) {
        return this.f7807d.c(t5).p();
    }

    @Override // androidx.datastore.preferences.protobuf.g1
    public void c(T t5) {
        this.f7805b.j(t5);
        this.f7807d.f(t5);
    }

    @Override // androidx.datastore.preferences.protobuf.g1
    public int d(T t5) {
        int iG = g(this.f7805b, t5);
        return this.f7806c ? iG + this.f7807d.c(t5).j() : iG;
    }

    @Override // androidx.datastore.preferences.protobuf.g1
    public void e(T t5, t1 t1Var) throws IOException {
        Iterator itT = this.f7807d.c(t5).t();
        while (itT.hasNext()) {
            Map.Entry entry = (Map.Entry) itT.next();
            t.b bVar = (t.b) entry.getKey();
            if (bVar.getLiteJavaType() != s1.c.MESSAGE || bVar.isRepeated() || bVar.isPacked()) {
                throw new IllegalStateException("Found invalid MessageSet item.");
            }
            if (entry instanceof c0.b) {
                t1Var.b(bVar.getNumber(), ((c0.b) entry).a().e());
            } else {
                t1Var.b(bVar.getNumber(), entry.getValue());
            }
        }
        k(this.f7805b, t5, t1Var);
    }

    @Override // androidx.datastore.preferences.protobuf.g1
    public boolean equals(T t5, T t6) {
        if (!this.f7805b.g(t5).equals(this.f7805b.g(t6))) {
            return false;
        }
        if (this.f7806c) {
            return this.f7807d.c(t5).equals(this.f7807d.c(t6));
        }
        return true;
    }

    @Override // androidx.datastore.preferences.protobuf.g1
    public void f(T t5, f1 f1Var, o oVar) throws Throwable {
        h(this.f7805b, this.f7807d, t5, f1Var, oVar);
    }

    @Override // androidx.datastore.preferences.protobuf.g1
    public int hashCode(T t5) {
        int iHashCode = this.f7805b.g(t5).hashCode();
        return this.f7806c ? (iHashCode * 53) + this.f7807d.c(t5).hashCode() : iHashCode;
    }

    @Override // androidx.datastore.preferences.protobuf.g1
    public T newInstance() {
        r0 r0Var = this.f7804a;
        return r0Var instanceof x ? (T) ((x) r0Var).G() : (T) r0Var.newBuilderForType().buildPartial();
    }
}
