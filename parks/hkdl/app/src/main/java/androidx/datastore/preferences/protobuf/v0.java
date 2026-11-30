package androidx.datastore.preferences.protobuf;

import java.io.IOException;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
final class v0<T> implements g1<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final r0 f7886a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final n1<?, ?> f7887b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f7888c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final p<?> f7889d;

    private v0(n1<?, ?> n1Var, p<?> pVar, r0 r0Var) {
        this.f7887b = n1Var;
        this.f7888c = pVar.e(r0Var);
        this.f7889d = pVar;
        this.f7886a = r0Var;
    }

    private <UT, UB> int g(n1<UT, UB> n1Var, T t6) {
        return n1Var.i(n1Var.g(t6));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private <UT, UB, ET extends t.b<ET>> void h(n1<UT, UB> n1Var, p<ET> pVar, T t6, f1 f1Var, o oVar) throws Throwable {
        n1<UT, UB> n1Var2;
        UB ubF = n1Var.f(t6);
        Object objD = pVar.d(t6);
        while (f1Var.m() != Integer.MAX_VALUE) {
            try {
                v0 v0Var = this;
                n1Var2 = n1Var;
                p<ET> pVar2 = pVar;
                f1 f1Var2 = f1Var;
                o oVar2 = oVar;
                try {
                    if (!v0Var.j(f1Var2, oVar2, pVar2, objD, n1Var2, ubF)) {
                        n1Var2.o(t6, ubF);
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
                    n1Var2.o(t6, ubF);
                    throw th2;
                }
            } catch (Throwable th3) {
                th = th3;
                n1Var2 = n1Var;
            }
        }
        n1Var.o(t6, ubF);
    }

    static <T> v0<T> i(n1<?, ?> n1Var, p<?> pVar, r0 r0Var) {
        return new v0<>(n1Var, pVar, r0Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private <UT, UB, ET extends t.b<ET>> boolean j(f1 f1Var, o oVar, p<ET> pVar, t<ET> tVar, n1<UT, UB> n1Var, UB ub) throws IOException {
        int tag = f1Var.getTag();
        int iC = 0;
        if (tag != s1.f7854a) {
            if (s1.b(tag) != 2) {
                return f1Var.p();
            }
            Object objB = pVar.b(oVar, this.f7886a, s1.a(tag));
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
            if (tag2 == s1.f7856c) {
                iC = f1Var.c();
                objB2 = pVar.b(oVar, this.f7886a, iC);
            } else if (tag2 == s1.f7857d) {
                if (objB2 != null) {
                    pVar.h(f1Var, objB2, oVar, tVar);
                } else {
                    gVarG = f1Var.g();
                }
            } else if (!f1Var.p()) {
                break;
            }
        }
        if (f1Var.getTag() != s1.f7855b) {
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

    private <UT, UB> void k(n1<UT, UB> n1Var, T t6, t1 t1Var) throws IOException {
        n1Var.s(n1Var.g(t6), t1Var);
    }

    @Override // androidx.datastore.preferences.protobuf.g1
    public void a(T t6, T t7) {
        i1.G(this.f7887b, t6, t7);
        if (this.f7888c) {
            i1.E(this.f7889d, t6, t7);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.g1
    public final boolean b(T t6) {
        return this.f7889d.c(t6).p();
    }

    @Override // androidx.datastore.preferences.protobuf.g1
    public void c(T t6) {
        this.f7887b.j(t6);
        this.f7889d.f(t6);
    }

    @Override // androidx.datastore.preferences.protobuf.g1
    public int d(T t6) {
        int iG = g(this.f7887b, t6);
        return this.f7888c ? iG + this.f7889d.c(t6).j() : iG;
    }

    @Override // androidx.datastore.preferences.protobuf.g1
    public void e(T t6, t1 t1Var) throws IOException {
        Iterator itT = this.f7889d.c(t6).t();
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
        k(this.f7887b, t6, t1Var);
    }

    @Override // androidx.datastore.preferences.protobuf.g1
    public boolean equals(T t6, T t7) {
        if (!this.f7887b.g(t6).equals(this.f7887b.g(t7))) {
            return false;
        }
        if (this.f7888c) {
            return this.f7889d.c(t6).equals(this.f7889d.c(t7));
        }
        return true;
    }

    @Override // androidx.datastore.preferences.protobuf.g1
    public void f(T t6, f1 f1Var, o oVar) throws Throwable {
        h(this.f7887b, this.f7889d, t6, f1Var, oVar);
    }

    @Override // androidx.datastore.preferences.protobuf.g1
    public int hashCode(T t6) {
        int iHashCode = this.f7887b.g(t6).hashCode();
        return this.f7888c ? (iHashCode * 53) + this.f7889d.c(t6).hashCode() : iHashCode;
    }

    @Override // androidx.datastore.preferences.protobuf.g1
    public T newInstance() {
        r0 r0Var = this.f7886a;
        return r0Var instanceof x ? (T) ((x) r0Var).H() : (T) r0Var.newBuilderForType().f();
    }
}
