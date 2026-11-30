package com.google.crypto.tink.shaded.protobuf;

import java.io.IOException;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
final class w0<T> implements g1<T> {
    private final s0 a;
    private final n1<?, ?> b;
    private final boolean c;
    private final q<?> d;

    private w0(n1<?, ?> n1Var, q<?> qVar, s0 s0Var) {
        this.b = n1Var;
        this.c = qVar.e(s0Var);
        this.d = qVar;
        this.a = s0Var;
    }

    private <UT, UB> int h(n1<UT, UB> n1Var, T t) {
        return n1Var.i(n1Var.g(t));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private <UT, UB, ET extends u.b<ET>> void i(n1<UT, UB> n1Var, q<ET> qVar, T t, f1 f1Var, p pVar) throws Throwable {
        n1<UT, UB> n1Var2;
        UB ubF = n1Var.f(t);
        Object objD = qVar.d(t);
        while (f1Var.m() != Integer.MAX_VALUE) {
            try {
                w0 w0Var = this;
                n1Var2 = n1Var;
                q<ET> qVar2 = qVar;
                f1 f1Var2 = f1Var;
                p pVar2 = pVar;
                try {
                    if (!w0Var.k(f1Var2, pVar2, qVar2, objD, n1Var2, ubF)) {
                        n1Var2.o(t, ubF);
                        return;
                    }
                    this = (w0<T>) w0Var;
                    f1Var = f1Var2;
                    pVar = pVar2;
                    qVar = qVar2;
                    n1Var = n1Var2;
                } catch (Throwable th) {
                    th = th;
                    Throwable th2 = th;
                    n1Var2.o(t, ubF);
                    throw th2;
                }
            } catch (Throwable th3) {
                th = th3;
                n1Var2 = n1Var;
            }
        }
        n1Var.o(t, ubF);
    }

    static <T> w0<T> j(n1<?, ?> n1Var, q<?> qVar, s0 s0Var) {
        return new w0<>(n1Var, qVar, s0Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private <UT, UB, ET extends u.b<ET>> boolean k(f1 f1Var, p pVar, q<ET> qVar, u<ET> uVar, n1<UT, UB> n1Var, UB ub) throws IOException {
        int tag = f1Var.getTag();
        int iC = 0;
        if (tag != s1.a) {
            if (s1.b(tag) != 2) {
                return f1Var.p();
            }
            Object objB = qVar.b(pVar, this.a, s1.a(tag));
            if (objB == null) {
                return n1Var.m(ub, f1Var, 0);
            }
            qVar.h(f1Var, objB, pVar, uVar);
            return true;
        }
        Object objB2 = null;
        h hVarG = null;
        while (f1Var.m() != Integer.MAX_VALUE) {
            int tag2 = f1Var.getTag();
            if (tag2 == s1.c) {
                iC = f1Var.c();
                objB2 = qVar.b(pVar, this.a, iC);
            } else if (tag2 == s1.d) {
                if (objB2 != null) {
                    qVar.h(f1Var, objB2, pVar, uVar);
                } else {
                    hVarG = f1Var.g();
                }
            } else if (!f1Var.p()) {
                break;
            }
        }
        if (f1Var.getTag() != s1.b) {
            throw b0.b();
        }
        if (hVarG != null) {
            if (objB2 != null) {
                qVar.i(hVarG, objB2, pVar, uVar);
            } else {
                n1Var.d(ub, iC, hVarG);
            }
        }
        return true;
    }

    private <UT, UB> void l(n1<UT, UB> n1Var, T t, t1 t1Var) throws IOException {
        n1Var.s(n1Var.g(t), t1Var);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.g1
    public void a(T t, T t2) {
        i1.G(this.b, t, t2);
        if (this.c) {
            i1.E(this.d, t, t2);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.g1
    public final boolean b(T t) {
        return this.d.c(t).o();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.g1
    public void c(T t) {
        this.b.j(t);
        this.d.f(t);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.g1
    public int d(T t) {
        int iH = h(this.b, t);
        return this.c ? iH + this.d.c(t).j() : iH;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:62:0x00cf A[EDGE_INSN: B:62:0x00cf->B:34:0x00cf BREAK  A[LOOP:1: B:17:0x006f->B:65:0x006f], SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.crypto.tink.shaded.protobuf.g1
    public void e(T t, byte[] bArr, int i, int i2, e.b bVar) throws IOException {
        int iJ;
        y yVar = (y) t;
        o1 o1VarK = yVar.unknownFields;
        if (o1VarK == o1.c()) {
            o1VarK = o1.k();
            yVar.unknownFields = o1VarK;
        }
        o1 o1Var = o1VarK;
        u<y.d> uVarP = ((y.c) t).P();
        y.e eVar = null;
        while (i < i2) {
            int iJ2 = e.J(bArr, i, bVar);
            int i3 = bVar.a;
            if (i3 == s1.a) {
                int i4 = i2;
                e.b bVar2 = bVar;
                int i5 = 0;
                h hVar = null;
                while (true) {
                    if (iJ2 >= i4) {
                        iJ = iJ2;
                        break;
                    }
                    iJ = e.J(bArr, iJ2, bVar2);
                    int i6 = bVar2.a;
                    int iA = s1.a(i6);
                    int iB = s1.b(i6);
                    if (iA != 2) {
                        if (iA == 3) {
                            if (eVar != null) {
                                iJ2 = e.q(c1.a().c(eVar.b().getClass()), bArr, iJ, i4, bVar2);
                                uVarP.x(eVar.b, bVar2.c);
                            } else if (iB == 2) {
                                iJ2 = e.c(bArr, iJ, bVar2);
                                hVar = (h) bVar2.c;
                            }
                        }
                        if (i6 == s1.b) {
                            break;
                        } else {
                            iJ2 = e.Q(i6, bArr, iJ, i4, bVar2);
                        }
                    } else if (iB == 0) {
                        iJ2 = e.J(bArr, iJ, bVar2);
                        i5 = bVar2.a;
                        eVar = (y.e) this.d.b(bVar2.d, this.a, i5);
                    } else {
                        if (i6 == s1.b) {
                            break;
                            break;
                        }
                        iJ2 = e.Q(i6, bArr, iJ, i4, bVar2);
                    }
                }
                if (hVar != null) {
                    o1Var.n(s1.c(i5, 2), hVar);
                }
                i = iJ;
                i2 = i4;
                bVar = bVar2;
            } else if (s1.b(i3) == 2) {
                eVar = (y.e) this.d.b(bVar.d, this.a, s1.a(i3));
                if (eVar != null) {
                    i = e.q(c1.a().c(eVar.b().getClass()), bArr, iJ2, i2, bVar);
                    uVarP.x(eVar.b, bVar.c);
                } else {
                    i = e.H(i3, bArr, iJ2, i2, o1Var, bVar);
                }
            } else {
                i = e.Q(i3, bArr, iJ2, i2, bVar);
            }
        }
        if (i != i2) {
            throw b0.h();
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.g1
    public boolean equals(T t, T t2) {
        if (!this.b.g(t).equals(this.b.g(t2))) {
            return false;
        }
        if (this.c) {
            return this.d.c(t).equals(this.d.c(t2));
        }
        return true;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.g1
    public void f(T t, f1 f1Var, p pVar) throws Throwable {
        i(this.b, this.d, t, f1Var, pVar);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.g1
    public void g(T t, t1 t1Var) throws IOException {
        Iterator itS = this.d.c(t).s();
        while (itS.hasNext()) {
            Map.Entry entry = (Map.Entry) itS.next();
            u.b bVar = (u.b) entry.getKey();
            if (bVar.getLiteJavaType() != s1.c.MESSAGE || bVar.isRepeated() || bVar.isPacked()) {
                throw new IllegalStateException("Found invalid MessageSet item.");
            }
            if (entry instanceof d0.b) {
                t1Var.b(bVar.getNumber(), ((d0.b) entry).a().e());
            } else {
                t1Var.b(bVar.getNumber(), entry.getValue());
            }
        }
        l(this.b, t, t1Var);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.g1
    public int hashCode(T t) {
        int iHashCode = this.b.g(t).hashCode();
        return this.c ? (iHashCode * 53) + this.d.c(t).hashCode() : iHashCode;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.g1
    public T newInstance() {
        s0 s0Var = this.a;
        return s0Var instanceof y ? (T) ((y) s0Var).F() : (T) s0Var.newBuilderForType().buildPartial();
    }
}
