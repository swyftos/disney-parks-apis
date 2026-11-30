package com.google.protobuf;

import java.io.IOException;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
final class q1<T> implements i2<T> {
    private final k1 a;
    private final w2<?, ?> b;
    private final boolean c;
    private final a0<?> d;

    private q1(w2<?, ?> w2Var, a0<?> a0Var, k1 k1Var) {
        this.b = w2Var;
        this.c = a0Var.e(k1Var);
        this.d = a0Var;
        this.a = k1Var;
    }

    private <UT, UB> int h(w2<UT, UB> w2Var, T t) {
        return w2Var.i(w2Var.g(t));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private <UT, UB, ET extends f0.c<ET>> void i(w2<UT, UB> w2Var, a0<ET> a0Var, T t, f2 f2Var, z zVar) throws Throwable {
        w2<UT, UB> w2Var2;
        UB ubF = w2Var.f(t);
        Object objD = a0Var.d(t);
        while (f2Var.m() != Integer.MAX_VALUE) {
            try {
                q1 q1Var = this;
                w2Var2 = w2Var;
                a0<ET> a0Var2 = a0Var;
                f2 f2Var2 = f2Var;
                z zVar2 = zVar;
                try {
                    if (!q1Var.k(f2Var2, zVar2, a0Var2, objD, w2Var2, ubF)) {
                        w2Var2.o(t, ubF);
                        return;
                    }
                    this = (q1<T>) q1Var;
                    f2Var = f2Var2;
                    zVar = zVar2;
                    a0Var = a0Var2;
                    w2Var = w2Var2;
                } catch (Throwable th) {
                    th = th;
                    Throwable th2 = th;
                    w2Var2.o(t, ubF);
                    throw th2;
                }
            } catch (Throwable th3) {
                th = th3;
                w2Var2 = w2Var;
            }
        }
        w2Var.o(t, ubF);
    }

    static <T> q1<T> j(w2<?, ?> w2Var, a0<?> a0Var, k1 k1Var) {
        return new q1<>(w2Var, a0Var, k1Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private <UT, UB, ET extends f0.c<ET>> boolean k(f2 f2Var, z zVar, a0<ET> a0Var, f0<ET> f0Var, w2<UT, UB> w2Var, UB ub) throws IOException {
        int tag = f2Var.getTag();
        int iC = 0;
        if (tag != e3.a) {
            if (e3.b(tag) != 2) {
                return f2Var.p();
            }
            Object objB = a0Var.b(zVar, this.a, e3.a(tag));
            if (objB == null) {
                return w2Var.m(ub, f2Var, 0);
            }
            a0Var.h(f2Var, objB, zVar, f0Var);
            return true;
        }
        Object objB2 = null;
        j jVarG = null;
        while (f2Var.m() != Integer.MAX_VALUE) {
            int tag2 = f2Var.getTag();
            if (tag2 == e3.c) {
                iC = f2Var.c();
                objB2 = a0Var.b(zVar, this.a, iC);
            } else if (tag2 == e3.d) {
                if (objB2 != null) {
                    a0Var.h(f2Var, objB2, zVar, f0Var);
                } else {
                    jVarG = f2Var.g();
                }
            } else if (!f2Var.p()) {
                break;
            }
        }
        if (f2Var.getTag() != e3.b) {
            throw n0.b();
        }
        if (jVarG != null) {
            if (objB2 != null) {
                a0Var.i(jVarG, objB2, zVar, f0Var);
            } else {
                w2Var.d(ub, iC, jVarG);
            }
        }
        return true;
    }

    private <UT, UB> void l(w2<UT, UB> w2Var, T t, f3 f3Var) throws IOException {
        w2Var.s(w2Var.g(t), f3Var);
    }

    @Override // com.google.protobuf.i2
    public void a(T t, T t2) {
        k2.H(this.b, t, t2);
        if (this.c) {
            k2.F(this.d, t, t2);
        }
    }

    @Override // com.google.protobuf.i2
    public final boolean b(T t) {
        return this.d.c(t).B();
    }

    @Override // com.google.protobuf.i2
    public void c(T t) {
        this.b.j(t);
        this.d.f(t);
    }

    @Override // com.google.protobuf.i2
    public int d(T t) {
        int iH = h(this.b, t);
        return this.c ? iH + this.d.c(t).s() : iH;
    }

    @Override // com.google.protobuf.i2
    public void e(T t, f3 f3Var) throws IOException {
        Iterator itF = this.d.c(t).F();
        while (itF.hasNext()) {
            Map.Entry entry = (Map.Entry) itF.next();
            f0.c cVar = (f0.c) entry.getKey();
            if (cVar.getLiteJavaType() != e3.c.MESSAGE || cVar.isRepeated() || cVar.isPacked()) {
                throw new IllegalStateException("Found invalid MessageSet item.");
            }
            if (entry instanceof r0.b) {
                f3Var.b(cVar.getNumber(), ((r0.b) entry).a().f());
            } else {
                f3Var.b(cVar.getNumber(), entry.getValue());
            }
        }
        l(this.b, t, f3Var);
    }

    @Override // com.google.protobuf.i2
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
    @Override // com.google.protobuf.i2
    public void f(T t, byte[] bArr, int i, int i2, f.b bVar) throws IOException {
        int iJ;
        GeneratedMessageLite generatedMessageLite = (GeneratedMessageLite) t;
        y2 y2VarK = generatedMessageLite.unknownFields;
        if (y2VarK == y2.c()) {
            y2VarK = y2.k();
            generatedMessageLite.unknownFields = y2VarK;
        }
        y2 y2Var = y2VarK;
        f0<GeneratedMessageLite.c> f0VarA = ((GeneratedMessageLite.ExtendableMessage) t).a();
        GeneratedMessageLite.d dVar = null;
        while (i < i2) {
            int iJ2 = f.J(bArr, i, bVar);
            int i3 = bVar.a;
            if (i3 == e3.a) {
                int i4 = i2;
                f.b bVar2 = bVar;
                int i5 = 0;
                j jVar = null;
                while (true) {
                    if (iJ2 >= i4) {
                        iJ = iJ2;
                        break;
                    }
                    iJ = f.J(bArr, iJ2, bVar2);
                    int i6 = bVar2.a;
                    int iA = e3.a(i6);
                    int iB = e3.b(i6);
                    if (iA != 2) {
                        if (iA == 3) {
                            if (dVar != null) {
                                iJ2 = f.q(b2.a().d(dVar.b().getClass()), bArr, iJ, i4, bVar2);
                                f0VarA.M(dVar.b, bVar2.c);
                            } else if (iB == 2) {
                                iJ2 = f.c(bArr, iJ, bVar2);
                                jVar = (j) bVar2.c;
                            }
                        }
                        if (i6 == e3.b) {
                            break;
                        } else {
                            iJ2 = f.Q(i6, bArr, iJ, i4, bVar2);
                        }
                    } else if (iB == 0) {
                        iJ2 = f.J(bArr, iJ, bVar2);
                        i5 = bVar2.a;
                        dVar = (GeneratedMessageLite.d) this.d.b(bVar2.d, this.a, i5);
                    } else {
                        if (i6 == e3.b) {
                            break;
                            break;
                        }
                        iJ2 = f.Q(i6, bArr, iJ, i4, bVar2);
                    }
                }
                if (jVar != null) {
                    y2Var.n(e3.c(i5, 2), jVar);
                }
                i = iJ;
                i2 = i4;
                bVar = bVar2;
            } else if (e3.b(i3) == 2) {
                dVar = (GeneratedMessageLite.d) this.d.b(bVar.d, this.a, e3.a(i3));
                if (dVar != null) {
                    i = f.q(b2.a().d(dVar.b().getClass()), bArr, iJ2, i2, bVar);
                    f0VarA.M(dVar.b, bVar.c);
                } else {
                    i = f.H(i3, bArr, iJ2, i2, y2Var, bVar);
                }
            } else {
                i = f.Q(i3, bArr, iJ2, i2, bVar);
            }
        }
        if (i != i2) {
            throw n0.h();
        }
    }

    @Override // com.google.protobuf.i2
    public void g(T t, f2 f2Var, z zVar) throws Throwable {
        i(this.b, this.d, t, f2Var, zVar);
    }

    @Override // com.google.protobuf.i2
    public int hashCode(T t) {
        int iHashCode = this.b.g(t).hashCode();
        return this.c ? (iHashCode * 53) + this.d.c(t).hashCode() : iHashCode;
    }

    @Override // com.google.protobuf.i2
    public T newInstance() {
        k1 k1Var = this.a;
        return k1Var instanceof GeneratedMessageLite ? (T) ((GeneratedMessageLite) k1Var).newMutableInstance() : (T) k1Var.newBuilderForType().buildPartial();
    }
}
