package com.google.protobuf;

import java.io.IOException;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
final class u0<T> implements f1<T> {
    private final q0 a;
    private final m1<?, ?> b;
    private final boolean c;
    private final q<?> d;

    private u0(m1<?, ?> m1Var, q<?> qVar, q0 q0Var) {
        this.b = m1Var;
        this.c = qVar.e(q0Var);
        this.d = qVar;
        this.a = q0Var;
    }

    private <UT, UB> int h(m1<UT, UB> m1Var, T t) {
        return m1Var.i(m1Var.g(t));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private <UT, UB, ET extends u.b<ET>> void i(m1<UT, UB> m1Var, q<ET> qVar, T t, e1 e1Var, p pVar) throws Throwable {
        m1<UT, UB> m1Var2;
        UB ubF = m1Var.f(t);
        Object objD = qVar.d(t);
        while (e1Var.m() != Integer.MAX_VALUE) {
            try {
                u0 u0Var = this;
                m1Var2 = m1Var;
                q<ET> qVar2 = qVar;
                e1 e1Var2 = e1Var;
                p pVar2 = pVar;
                try {
                    if (!u0Var.k(e1Var2, pVar2, qVar2, objD, m1Var2, ubF)) {
                        m1Var2.o(t, ubF);
                        return;
                    }
                    this = (u0<T>) u0Var;
                    e1Var = e1Var2;
                    pVar = pVar2;
                    qVar = qVar2;
                    m1Var = m1Var2;
                } catch (Throwable th) {
                    th = th;
                    Throwable th2 = th;
                    m1Var2.o(t, ubF);
                    throw th2;
                }
            } catch (Throwable th3) {
                th = th3;
                m1Var2 = m1Var;
            }
        }
        m1Var.o(t, ubF);
    }

    static <T> u0<T> j(m1<?, ?> m1Var, q<?> qVar, q0 q0Var) {
        return new u0<>(m1Var, qVar, q0Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private <UT, UB, ET extends u.b<ET>> boolean k(e1 e1Var, p pVar, q<ET> qVar, u<ET> uVar, m1<UT, UB> m1Var, UB ub) throws IOException {
        int tag = e1Var.getTag();
        if (tag != s1.a) {
            if (s1.b(tag) != 2) {
                return e1Var.p();
            }
            Object objB = qVar.b(pVar, this.a, s1.a(tag));
            if (objB == null) {
                return m1Var.m(ub, e1Var);
            }
            qVar.h(e1Var, objB, pVar, uVar);
            return true;
        }
        Object objB2 = null;
        int iC = 0;
        h hVarG = null;
        while (e1Var.m() != Integer.MAX_VALUE) {
            int tag2 = e1Var.getTag();
            if (tag2 == s1.c) {
                iC = e1Var.c();
                objB2 = qVar.b(pVar, this.a, iC);
            } else if (tag2 == s1.d) {
                if (objB2 != null) {
                    qVar.h(e1Var, objB2, pVar, uVar);
                } else {
                    hVarG = e1Var.g();
                }
            } else if (!e1Var.p()) {
                break;
            }
        }
        if (e1Var.getTag() != s1.b) {
            throw a0.b();
        }
        if (hVarG != null) {
            if (objB2 != null) {
                qVar.i(hVarG, objB2, pVar, uVar);
            } else {
                m1Var.d(ub, iC, hVarG);
            }
        }
        return true;
    }

    private <UT, UB> void l(m1<UT, UB> m1Var, T t, t1 t1Var) throws IOException {
        m1Var.s(m1Var.g(t), t1Var);
    }

    @Override // com.google.protobuf.f1
    public void a(T t, T t2) {
        h1.G(this.b, t, t2);
        if (this.c) {
            h1.E(this.d, t, t2);
        }
    }

    @Override // com.google.protobuf.f1
    public final boolean b(T t) {
        return this.d.c(t).p();
    }

    @Override // com.google.protobuf.f1
    public void c(T t) {
        this.b.j(t);
        this.d.f(t);
    }

    @Override // com.google.protobuf.f1
    public int d(T t) {
        int iH = h(this.b, t);
        return this.c ? iH + this.d.c(t).j() : iH;
    }

    @Override // com.google.protobuf.f1
    public void e(T t, t1 t1Var) throws IOException {
        Iterator itT = this.d.c(t).t();
        while (itT.hasNext()) {
            Map.Entry entry = (Map.Entry) itT.next();
            u.b bVar = (u.b) entry.getKey();
            if (bVar.getLiteJavaType() != s1.c.MESSAGE || bVar.isRepeated() || bVar.isPacked()) {
                throw new IllegalStateException("Found invalid MessageSet item.");
            }
            if (entry instanceof c0.b) {
                t1Var.b(bVar.getNumber(), ((c0.b) entry).a().e());
            } else {
                t1Var.b(bVar.getNumber(), entry.getValue());
            }
        }
        l(this.b, t, t1Var);
    }

    @Override // com.google.protobuf.f1
    public boolean equals(T t, T t2) {
        if (!this.b.g(t).equals(this.b.g(t2))) {
            return false;
        }
        if (this.c) {
            return this.d.c(t).equals(this.d.c(t2));
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:62:0x00cf A[EDGE_INSN: B:62:0x00cf->B:34:0x00cf BREAK  A[LOOP:1: B:17:0x006f->B:65:0x006f], SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.protobuf.f1
    public void f(T t, byte[] bArr, int i, int i2, e.b bVar) throws IOException {
        int I;
        GeneratedMessageLite generatedMessageLite = (GeneratedMessageLite) t;
        n1 n1VarK = generatedMessageLite.unknownFields;
        if (n1VarK == n1.c()) {
            n1VarK = n1.k();
            generatedMessageLite.unknownFields = n1VarK;
        }
        n1 n1Var = n1VarK;
        u<GeneratedMessageLite.c> uVarA = ((GeneratedMessageLite.ExtendableMessage) t).a();
        GeneratedMessageLite.d dVar = null;
        while (i < i2) {
            int I2 = e.I(bArr, i, bVar);
            int i3 = bVar.a;
            if (i3 == s1.a) {
                int i4 = i2;
                e.b bVar2 = bVar;
                int i5 = 0;
                h hVar = null;
                while (true) {
                    if (I2 >= i4) {
                        I = I2;
                        break;
                    }
                    I = e.I(bArr, I2, bVar2);
                    int i6 = bVar2.a;
                    int iA = s1.a(i6);
                    int iB = s1.b(i6);
                    if (iA != 2) {
                        if (iA == 3) {
                            if (dVar != null) {
                                I2 = e.p(b1.a().c(dVar.b().getClass()), bArr, I, i4, bVar2);
                                uVarA.y(dVar.b, bVar2.c);
                            } else if (iB == 2) {
                                I2 = e.b(bArr, I, bVar2);
                                hVar = (h) bVar2.c;
                            }
                        }
                        if (i6 == s1.b) {
                            break;
                        } else {
                            I2 = e.P(i6, bArr, I, i4, bVar2);
                        }
                    } else if (iB == 0) {
                        I2 = e.I(bArr, I, bVar2);
                        i5 = bVar2.a;
                        dVar = (GeneratedMessageLite.d) this.d.b(bVar2.d, this.a, i5);
                    } else {
                        if (i6 == s1.b) {
                            break;
                            break;
                        }
                        I2 = e.P(i6, bArr, I, i4, bVar2);
                    }
                }
                if (hVar != null) {
                    n1Var.n(s1.c(i5, 2), hVar);
                }
                i = I;
                i2 = i4;
                bVar = bVar2;
            } else if (s1.b(i3) == 2) {
                dVar = (GeneratedMessageLite.d) this.d.b(bVar.d, this.a, s1.a(i3));
                if (dVar != null) {
                    i = e.p(b1.a().c(dVar.b().getClass()), bArr, I2, i2, bVar);
                    uVarA.y(dVar.b, bVar.c);
                } else {
                    i = e.G(i3, bArr, I2, i2, n1Var, bVar);
                }
            } else {
                i = e.P(i3, bArr, I2, i2, bVar);
            }
        }
        if (i != i2) {
            throw a0.h();
        }
    }

    @Override // com.google.protobuf.f1
    public void g(T t, e1 e1Var, p pVar) throws Throwable {
        i(this.b, this.d, t, e1Var, pVar);
    }

    @Override // com.google.protobuf.f1
    public int hashCode(T t) {
        int iHashCode = this.b.g(t).hashCode();
        return this.c ? (iHashCode * 53) + this.d.c(t).hashCode() : iHashCode;
    }

    @Override // com.google.protobuf.f1
    public T newInstance() {
        q0 q0Var = this.a;
        return q0Var instanceof GeneratedMessageLite ? (T) ((GeneratedMessageLite) q0Var).newMutableInstance() : (T) q0Var.newBuilderForType().f();
    }
}
