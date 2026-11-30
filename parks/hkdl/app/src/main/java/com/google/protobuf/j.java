package com.google.protobuf;

import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
final class j implements e1 {
    private final i a;
    private int b;
    private int c;
    private int d = 0;

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[s1.b.values().length];
            a = iArr;
            try {
                iArr[s1.b.BOOL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[s1.b.BYTES.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[s1.b.DOUBLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[s1.b.ENUM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[s1.b.FIXED32.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[s1.b.FIXED64.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[s1.b.FLOAT.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[s1.b.INT32.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[s1.b.INT64.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                a[s1.b.MESSAGE.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                a[s1.b.SFIXED32.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                a[s1.b.SFIXED64.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                a[s1.b.SINT32.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                a[s1.b.SINT64.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                a[s1.b.STRING.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                a[s1.b.UINT32.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                a[s1.b.UINT64.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
        }
    }

    private j(i iVar) {
        i iVar2 = (i) z.b(iVar, "input");
        this.a = iVar2;
        iVar2.d = this;
    }

    public static j P(i iVar) {
        j jVar = iVar.d;
        return jVar != null ? jVar : new j(iVar);
    }

    private <T> void Q(T t, f1<T> f1Var, p pVar) throws IOException {
        int i = this.c;
        this.c = s1.c(s1.a(this.b), 4);
        try {
            f1Var.g(t, this, pVar);
            if (this.b != this.c) {
                throw a0.h();
            }
            this.c = i;
        } catch (Throwable th) {
            this.c = i;
            throw th;
        }
    }

    private <T> void R(T t, f1<T> f1Var, p pVar) throws IOException {
        int iD = this.a.D();
        i iVar = this.a;
        if (iVar.a >= iVar.b) {
            throw a0.i();
        }
        int iL = iVar.l(iD);
        this.a.a++;
        f1Var.g(t, this, pVar);
        this.a.a(0);
        i iVar2 = this.a;
        iVar2.a--;
        iVar2.k(iL);
    }

    private Object S(s1.b bVar, Class<?> cls, p pVar) throws IOException {
        switch (a.a[bVar.ordinal()]) {
            case 1:
                return Boolean.valueOf(v());
            case 2:
                return g();
            case 3:
                return Double.valueOf(readDouble());
            case 4:
                return Integer.valueOf(d());
            case 5:
                return Integer.valueOf(D());
            case 6:
                return Long.valueOf(t());
            case 7:
                return Float.valueOf(readFloat());
            case Field.PACKED_FIELD_NUMBER /* 8 */:
                return Integer.valueOf(A());
            case Field.OPTIONS_FIELD_NUMBER /* 9 */:
                return Long.valueOf(s());
            case Field.JSON_NAME_FIELD_NUMBER /* 10 */:
                return O(cls, pVar);
            case Field.DEFAULT_VALUE_FIELD_NUMBER /* 11 */:
                return Integer.valueOf(G());
            case 12:
                return Long.valueOf(b());
            case 13:
                return Integer.valueOf(e());
            case 14:
                return Long.valueOf(E());
            case 15:
                return H();
            case 16:
                return Integer.valueOf(c());
            case 17:
                return Long.valueOf(i());
            default:
                throw new IllegalArgumentException("unsupported field type.");
        }
    }

    private <T> T T(f1<T> f1Var, p pVar) throws IOException {
        T tNewInstance = f1Var.newInstance();
        Q(tNewInstance, f1Var, pVar);
        f1Var.c(tNewInstance);
        return tNewInstance;
    }

    private <T> T U(f1<T> f1Var, p pVar) throws IOException {
        T tNewInstance = f1Var.newInstance();
        R(tNewInstance, f1Var, pVar);
        f1Var.c(tNewInstance);
        return tNewInstance;
    }

    private void W(int i) throws IOException {
        if (this.a.d() != i) {
            throw a0.m();
        }
    }

    private void X(int i) throws IOException {
        if (s1.b(this.b) != i) {
            throw a0.e();
        }
    }

    private void Y(int i) throws IOException {
        if ((i & 3) != 0) {
            throw a0.h();
        }
    }

    private void Z(int i) throws IOException {
        if ((i & 7) != 0) {
            throw a0.h();
        }
    }

    @Override // com.google.protobuf.e1
    public int A() throws IOException {
        X(0);
        return this.a.t();
    }

    @Override // com.google.protobuf.e1
    public void B(List<Long> list) throws IOException {
        int iC;
        int iC2;
        if (!(list instanceof h0)) {
            int iB = s1.b(this.b);
            if (iB == 1) {
                do {
                    list.add(Long.valueOf(this.a.r()));
                    if (this.a.e()) {
                        return;
                    } else {
                        iC = this.a.C();
                    }
                } while (iC == this.b);
                this.d = iC;
                return;
            }
            if (iB != 2) {
                throw a0.e();
            }
            int iD = this.a.D();
            Z(iD);
            int iD2 = this.a.d() + iD;
            do {
                list.add(Long.valueOf(this.a.r()));
            } while (this.a.d() < iD2);
            return;
        }
        h0 h0Var = (h0) list;
        int iB2 = s1.b(this.b);
        if (iB2 == 1) {
            do {
                h0Var.f(this.a.r());
                if (this.a.e()) {
                    return;
                } else {
                    iC2 = this.a.C();
                }
            } while (iC2 == this.b);
            this.d = iC2;
            return;
        }
        if (iB2 != 2) {
            throw a0.e();
        }
        int iD3 = this.a.D();
        Z(iD3);
        int iD4 = this.a.d() + iD3;
        do {
            h0Var.f(this.a.r());
        } while (this.a.d() < iD4);
    }

    @Override // com.google.protobuf.e1
    public void C(List<Integer> list) throws IOException {
        int iC;
        int iC2;
        if (!(list instanceof y)) {
            int iB = s1.b(this.b);
            if (iB == 0) {
                do {
                    list.add(Integer.valueOf(this.a.D()));
                    if (this.a.e()) {
                        return;
                    } else {
                        iC = this.a.C();
                    }
                } while (iC == this.b);
                this.d = iC;
                return;
            }
            if (iB != 2) {
                throw a0.e();
            }
            int iD = this.a.d() + this.a.D();
            do {
                list.add(Integer.valueOf(this.a.D()));
            } while (this.a.d() < iD);
            W(iD);
            return;
        }
        y yVar = (y) list;
        int iB2 = s1.b(this.b);
        if (iB2 == 0) {
            do {
                yVar.e(this.a.D());
                if (this.a.e()) {
                    return;
                } else {
                    iC2 = this.a.C();
                }
            } while (iC2 == this.b);
            this.d = iC2;
            return;
        }
        if (iB2 != 2) {
            throw a0.e();
        }
        int iD2 = this.a.d() + this.a.D();
        do {
            yVar.e(this.a.D());
        } while (this.a.d() < iD2);
        W(iD2);
    }

    @Override // com.google.protobuf.e1
    public int D() throws IOException {
        X(5);
        return this.a.q();
    }

    @Override // com.google.protobuf.e1
    public long E() throws IOException {
        X(0);
        return this.a.z();
    }

    @Override // com.google.protobuf.e1
    public String F() throws IOException {
        X(2);
        return this.a.A();
    }

    @Override // com.google.protobuf.e1
    public int G() throws IOException {
        X(5);
        return this.a.w();
    }

    @Override // com.google.protobuf.e1
    public String H() throws IOException {
        X(2);
        return this.a.B();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.protobuf.e1
    public <K, V> void I(Map<K, V> map, j0.a<K, V> aVar, p pVar) throws IOException {
        X(2);
        int iL = this.a.l(this.a.D());
        Object objS = aVar.b;
        Object objS2 = aVar.d;
        while (true) {
            try {
                int iM = m();
                if (iM == Integer.MAX_VALUE || this.a.e()) {
                    break;
                }
                if (iM == 1) {
                    objS = S(aVar.a, null, null);
                } else if (iM != 2) {
                    try {
                        if (!p()) {
                            throw new a0("Unable to parse map entry.");
                        }
                    } catch (a0.a unused) {
                        if (!p()) {
                            throw new a0("Unable to parse map entry.");
                        }
                    }
                } else {
                    objS2 = S(aVar.c, aVar.d.getClass(), pVar);
                }
            } catch (Throwable th) {
                this.a.k(iL);
                throw th;
            }
        }
        map.put(objS, objS2);
        this.a.k(iL);
    }

    @Override // com.google.protobuf.e1
    public <T> void J(T t, f1<T> f1Var, p pVar) throws IOException {
        X(3);
        Q(t, f1Var, pVar);
    }

    @Override // com.google.protobuf.e1
    public <T> void K(T t, f1<T> f1Var, p pVar) throws IOException {
        X(2);
        R(t, f1Var, pVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.protobuf.e1
    @Deprecated
    public <T> void L(List<T> list, f1<T> f1Var, p pVar) throws IOException {
        int iC;
        if (s1.b(this.b) != 3) {
            throw a0.e();
        }
        int i = this.b;
        do {
            list.add(T(f1Var, pVar));
            if (this.a.e() || this.d != 0) {
                return;
            } else {
                iC = this.a.C();
            }
        } while (iC == i);
        this.d = iC;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.protobuf.e1
    public <T> void M(List<T> list, f1<T> f1Var, p pVar) throws IOException {
        int iC;
        if (s1.b(this.b) != 2) {
            throw a0.e();
        }
        int i = this.b;
        do {
            list.add(U(f1Var, pVar));
            if (this.a.e() || this.d != 0) {
                return;
            } else {
                iC = this.a.C();
            }
        } while (iC == i);
        this.d = iC;
    }

    @Override // com.google.protobuf.e1
    @Deprecated
    public <T> T N(Class<T> cls, p pVar) throws IOException {
        X(3);
        return (T) T(b1.a().c(cls), pVar);
    }

    @Override // com.google.protobuf.e1
    public <T> T O(Class<T> cls, p pVar) throws IOException {
        X(2);
        return (T) U(b1.a().c(cls), pVar);
    }

    public void V(List<String> list, boolean z) throws IOException {
        int iC;
        int iC2;
        if (s1.b(this.b) != 2) {
            throw a0.e();
        }
        if (!(list instanceof f0) || z) {
            do {
                list.add(z ? H() : F());
                if (this.a.e()) {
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
            f0Var.s(g());
            if (this.a.e()) {
                return;
            } else {
                iC2 = this.a.C();
            }
        } while (iC2 == this.b);
        this.d = iC2;
    }

    @Override // com.google.protobuf.e1
    public void a(List<Long> list) throws IOException {
        int iC;
        int iC2;
        if (!(list instanceof h0)) {
            int iB = s1.b(this.b);
            if (iB == 0) {
                do {
                    list.add(Long.valueOf(this.a.z()));
                    if (this.a.e()) {
                        return;
                    } else {
                        iC = this.a.C();
                    }
                } while (iC == this.b);
                this.d = iC;
                return;
            }
            if (iB != 2) {
                throw a0.e();
            }
            int iD = this.a.d() + this.a.D();
            do {
                list.add(Long.valueOf(this.a.z()));
            } while (this.a.d() < iD);
            W(iD);
            return;
        }
        h0 h0Var = (h0) list;
        int iB2 = s1.b(this.b);
        if (iB2 == 0) {
            do {
                h0Var.f(this.a.z());
                if (this.a.e()) {
                    return;
                } else {
                    iC2 = this.a.C();
                }
            } while (iC2 == this.b);
            this.d = iC2;
            return;
        }
        if (iB2 != 2) {
            throw a0.e();
        }
        int iD2 = this.a.d() + this.a.D();
        do {
            h0Var.f(this.a.z());
        } while (this.a.d() < iD2);
        W(iD2);
    }

    @Override // com.google.protobuf.e1
    public long b() throws IOException {
        X(1);
        return this.a.x();
    }

    @Override // com.google.protobuf.e1
    public int c() throws IOException {
        X(0);
        return this.a.D();
    }

    @Override // com.google.protobuf.e1
    public int d() throws IOException {
        X(0);
        return this.a.p();
    }

    @Override // com.google.protobuf.e1
    public int e() throws IOException {
        X(0);
        return this.a.y();
    }

    @Override // com.google.protobuf.e1
    public void f(List<Boolean> list) throws IOException {
        int iC;
        int iC2;
        if (!(list instanceof f)) {
            int iB = s1.b(this.b);
            if (iB == 0) {
                do {
                    list.add(Boolean.valueOf(this.a.m()));
                    if (this.a.e()) {
                        return;
                    } else {
                        iC = this.a.C();
                    }
                } while (iC == this.b);
                this.d = iC;
                return;
            }
            if (iB != 2) {
                throw a0.e();
            }
            int iD = this.a.d() + this.a.D();
            do {
                list.add(Boolean.valueOf(this.a.m()));
            } while (this.a.d() < iD);
            W(iD);
            return;
        }
        f fVar = (f) list;
        int iB2 = s1.b(this.b);
        if (iB2 == 0) {
            do {
                fVar.f(this.a.m());
                if (this.a.e()) {
                    return;
                } else {
                    iC2 = this.a.C();
                }
            } while (iC2 == this.b);
            this.d = iC2;
            return;
        }
        if (iB2 != 2) {
            throw a0.e();
        }
        int iD2 = this.a.d() + this.a.D();
        do {
            fVar.f(this.a.m());
        } while (this.a.d() < iD2);
        W(iD2);
    }

    @Override // com.google.protobuf.e1
    public h g() throws IOException {
        X(2);
        return this.a.n();
    }

    @Override // com.google.protobuf.e1
    public int getTag() {
        return this.b;
    }

    @Override // com.google.protobuf.e1
    public void h(List<Integer> list) throws IOException {
        int iC;
        int iC2;
        if (!(list instanceof y)) {
            int iB = s1.b(this.b);
            if (iB == 0) {
                do {
                    list.add(Integer.valueOf(this.a.y()));
                    if (this.a.e()) {
                        return;
                    } else {
                        iC = this.a.C();
                    }
                } while (iC == this.b);
                this.d = iC;
                return;
            }
            if (iB != 2) {
                throw a0.e();
            }
            int iD = this.a.d() + this.a.D();
            do {
                list.add(Integer.valueOf(this.a.y()));
            } while (this.a.d() < iD);
            W(iD);
            return;
        }
        y yVar = (y) list;
        int iB2 = s1.b(this.b);
        if (iB2 == 0) {
            do {
                yVar.e(this.a.y());
                if (this.a.e()) {
                    return;
                } else {
                    iC2 = this.a.C();
                }
            } while (iC2 == this.b);
            this.d = iC2;
            return;
        }
        if (iB2 != 2) {
            throw a0.e();
        }
        int iD2 = this.a.d() + this.a.D();
        do {
            yVar.e(this.a.y());
        } while (this.a.d() < iD2);
        W(iD2);
    }

    @Override // com.google.protobuf.e1
    public long i() throws IOException {
        X(0);
        return this.a.E();
    }

    @Override // com.google.protobuf.e1
    public void j(List<Long> list) throws IOException {
        int iC;
        int iC2;
        if (!(list instanceof h0)) {
            int iB = s1.b(this.b);
            if (iB == 1) {
                do {
                    list.add(Long.valueOf(this.a.x()));
                    if (this.a.e()) {
                        return;
                    } else {
                        iC = this.a.C();
                    }
                } while (iC == this.b);
                this.d = iC;
                return;
            }
            if (iB != 2) {
                throw a0.e();
            }
            int iD = this.a.D();
            Z(iD);
            int iD2 = this.a.d() + iD;
            do {
                list.add(Long.valueOf(this.a.x()));
            } while (this.a.d() < iD2);
            return;
        }
        h0 h0Var = (h0) list;
        int iB2 = s1.b(this.b);
        if (iB2 == 1) {
            do {
                h0Var.f(this.a.x());
                if (this.a.e()) {
                    return;
                } else {
                    iC2 = this.a.C();
                }
            } while (iC2 == this.b);
            this.d = iC2;
            return;
        }
        if (iB2 != 2) {
            throw a0.e();
        }
        int iD3 = this.a.D();
        Z(iD3);
        int iD4 = this.a.d() + iD3;
        do {
            h0Var.f(this.a.x());
        } while (this.a.d() < iD4);
    }

    @Override // com.google.protobuf.e1
    public void k(List<Integer> list) throws IOException {
        int iC;
        int iC2;
        if (!(list instanceof y)) {
            int iB = s1.b(this.b);
            if (iB == 0) {
                do {
                    list.add(Integer.valueOf(this.a.t()));
                    if (this.a.e()) {
                        return;
                    } else {
                        iC = this.a.C();
                    }
                } while (iC == this.b);
                this.d = iC;
                return;
            }
            if (iB != 2) {
                throw a0.e();
            }
            int iD = this.a.d() + this.a.D();
            do {
                list.add(Integer.valueOf(this.a.t()));
            } while (this.a.d() < iD);
            W(iD);
            return;
        }
        y yVar = (y) list;
        int iB2 = s1.b(this.b);
        if (iB2 == 0) {
            do {
                yVar.e(this.a.t());
                if (this.a.e()) {
                    return;
                } else {
                    iC2 = this.a.C();
                }
            } while (iC2 == this.b);
            this.d = iC2;
            return;
        }
        if (iB2 != 2) {
            throw a0.e();
        }
        int iD2 = this.a.d() + this.a.D();
        do {
            yVar.e(this.a.t());
        } while (this.a.d() < iD2);
        W(iD2);
    }

    @Override // com.google.protobuf.e1
    public void l(List<Integer> list) throws IOException {
        int iC;
        int iC2;
        if (!(list instanceof y)) {
            int iB = s1.b(this.b);
            if (iB == 2) {
                int iD = this.a.D();
                Y(iD);
                int iD2 = this.a.d() + iD;
                do {
                    list.add(Integer.valueOf(this.a.q()));
                } while (this.a.d() < iD2);
                return;
            }
            if (iB != 5) {
                throw a0.e();
            }
            do {
                list.add(Integer.valueOf(this.a.q()));
                if (this.a.e()) {
                    return;
                } else {
                    iC = this.a.C();
                }
            } while (iC == this.b);
            this.d = iC;
            return;
        }
        y yVar = (y) list;
        int iB2 = s1.b(this.b);
        if (iB2 == 2) {
            int iD3 = this.a.D();
            Y(iD3);
            int iD4 = this.a.d() + iD3;
            do {
                yVar.e(this.a.q());
            } while (this.a.d() < iD4);
            return;
        }
        if (iB2 != 5) {
            throw a0.e();
        }
        do {
            yVar.e(this.a.q());
            if (this.a.e()) {
                return;
            } else {
                iC2 = this.a.C();
            }
        } while (iC2 == this.b);
        this.d = iC2;
    }

    @Override // com.google.protobuf.e1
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

    @Override // com.google.protobuf.e1
    public void n(List<String> list) throws IOException {
        V(list, false);
    }

    @Override // com.google.protobuf.e1
    public void o(List<Float> list) throws IOException {
        int iC;
        int iC2;
        if (!(list instanceof w)) {
            int iB = s1.b(this.b);
            if (iB == 2) {
                int iD = this.a.D();
                Y(iD);
                int iD2 = this.a.d() + iD;
                do {
                    list.add(Float.valueOf(this.a.s()));
                } while (this.a.d() < iD2);
                return;
            }
            if (iB != 5) {
                throw a0.e();
            }
            do {
                list.add(Float.valueOf(this.a.s()));
                if (this.a.e()) {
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
            int iD3 = this.a.D();
            Y(iD3);
            int iD4 = this.a.d() + iD3;
            do {
                wVar.e(this.a.s());
            } while (this.a.d() < iD4);
            return;
        }
        if (iB2 != 5) {
            throw a0.e();
        }
        do {
            wVar.e(this.a.s());
            if (this.a.e()) {
                return;
            } else {
                iC2 = this.a.C();
            }
        } while (iC2 == this.b);
        this.d = iC2;
    }

    @Override // com.google.protobuf.e1
    public boolean p() throws IOException {
        int i;
        if (this.a.e() || (i = this.b) == this.c) {
            return false;
        }
        return this.a.F(i);
    }

    @Override // com.google.protobuf.e1
    public void q(List<h> list) throws IOException {
        int iC;
        if (s1.b(this.b) != 2) {
            throw a0.e();
        }
        do {
            list.add(g());
            if (this.a.e()) {
                return;
            } else {
                iC = this.a.C();
            }
        } while (iC == this.b);
        this.d = iC;
    }

    @Override // com.google.protobuf.e1
    public void r(List<Double> list) throws IOException {
        int iC;
        int iC2;
        if (!(list instanceof m)) {
            int iB = s1.b(this.b);
            if (iB == 1) {
                do {
                    list.add(Double.valueOf(this.a.o()));
                    if (this.a.e()) {
                        return;
                    } else {
                        iC = this.a.C();
                    }
                } while (iC == this.b);
                this.d = iC;
                return;
            }
            if (iB != 2) {
                throw a0.e();
            }
            int iD = this.a.D();
            Z(iD);
            int iD2 = this.a.d() + iD;
            do {
                list.add(Double.valueOf(this.a.o()));
            } while (this.a.d() < iD2);
            return;
        }
        m mVar = (m) list;
        int iB2 = s1.b(this.b);
        if (iB2 == 1) {
            do {
                mVar.e(this.a.o());
                if (this.a.e()) {
                    return;
                } else {
                    iC2 = this.a.C();
                }
            } while (iC2 == this.b);
            this.d = iC2;
            return;
        }
        if (iB2 != 2) {
            throw a0.e();
        }
        int iD3 = this.a.D();
        Z(iD3);
        int iD4 = this.a.d() + iD3;
        do {
            mVar.e(this.a.o());
        } while (this.a.d() < iD4);
    }

    @Override // com.google.protobuf.e1
    public double readDouble() throws IOException {
        X(1);
        return this.a.o();
    }

    @Override // com.google.protobuf.e1
    public float readFloat() throws IOException {
        X(5);
        return this.a.s();
    }

    @Override // com.google.protobuf.e1
    public long s() throws IOException {
        X(0);
        return this.a.u();
    }

    @Override // com.google.protobuf.e1
    public long t() throws IOException {
        X(1);
        return this.a.r();
    }

    @Override // com.google.protobuf.e1
    public void u(List<Integer> list) throws IOException {
        int iC;
        int iC2;
        if (!(list instanceof y)) {
            int iB = s1.b(this.b);
            if (iB == 2) {
                int iD = this.a.D();
                Y(iD);
                int iD2 = this.a.d() + iD;
                do {
                    list.add(Integer.valueOf(this.a.w()));
                } while (this.a.d() < iD2);
                return;
            }
            if (iB != 5) {
                throw a0.e();
            }
            do {
                list.add(Integer.valueOf(this.a.w()));
                if (this.a.e()) {
                    return;
                } else {
                    iC = this.a.C();
                }
            } while (iC == this.b);
            this.d = iC;
            return;
        }
        y yVar = (y) list;
        int iB2 = s1.b(this.b);
        if (iB2 == 2) {
            int iD3 = this.a.D();
            Y(iD3);
            int iD4 = this.a.d() + iD3;
            do {
                yVar.e(this.a.w());
            } while (this.a.d() < iD4);
            return;
        }
        if (iB2 != 5) {
            throw a0.e();
        }
        do {
            yVar.e(this.a.w());
            if (this.a.e()) {
                return;
            } else {
                iC2 = this.a.C();
            }
        } while (iC2 == this.b);
        this.d = iC2;
    }

    @Override // com.google.protobuf.e1
    public boolean v() throws IOException {
        X(0);
        return this.a.m();
    }

    @Override // com.google.protobuf.e1
    public void w(List<Long> list) throws IOException {
        int iC;
        int iC2;
        if (!(list instanceof h0)) {
            int iB = s1.b(this.b);
            if (iB == 0) {
                do {
                    list.add(Long.valueOf(this.a.E()));
                    if (this.a.e()) {
                        return;
                    } else {
                        iC = this.a.C();
                    }
                } while (iC == this.b);
                this.d = iC;
                return;
            }
            if (iB != 2) {
                throw a0.e();
            }
            int iD = this.a.d() + this.a.D();
            do {
                list.add(Long.valueOf(this.a.E()));
            } while (this.a.d() < iD);
            W(iD);
            return;
        }
        h0 h0Var = (h0) list;
        int iB2 = s1.b(this.b);
        if (iB2 == 0) {
            do {
                h0Var.f(this.a.E());
                if (this.a.e()) {
                    return;
                } else {
                    iC2 = this.a.C();
                }
            } while (iC2 == this.b);
            this.d = iC2;
            return;
        }
        if (iB2 != 2) {
            throw a0.e();
        }
        int iD2 = this.a.d() + this.a.D();
        do {
            h0Var.f(this.a.E());
        } while (this.a.d() < iD2);
        W(iD2);
    }

    @Override // com.google.protobuf.e1
    public void x(List<Long> list) throws IOException {
        int iC;
        int iC2;
        if (!(list instanceof h0)) {
            int iB = s1.b(this.b);
            if (iB == 0) {
                do {
                    list.add(Long.valueOf(this.a.u()));
                    if (this.a.e()) {
                        return;
                    } else {
                        iC = this.a.C();
                    }
                } while (iC == this.b);
                this.d = iC;
                return;
            }
            if (iB != 2) {
                throw a0.e();
            }
            int iD = this.a.d() + this.a.D();
            do {
                list.add(Long.valueOf(this.a.u()));
            } while (this.a.d() < iD);
            W(iD);
            return;
        }
        h0 h0Var = (h0) list;
        int iB2 = s1.b(this.b);
        if (iB2 == 0) {
            do {
                h0Var.f(this.a.u());
                if (this.a.e()) {
                    return;
                } else {
                    iC2 = this.a.C();
                }
            } while (iC2 == this.b);
            this.d = iC2;
            return;
        }
        if (iB2 != 2) {
            throw a0.e();
        }
        int iD2 = this.a.d() + this.a.D();
        do {
            h0Var.f(this.a.u());
        } while (this.a.d() < iD2);
        W(iD2);
    }

    @Override // com.google.protobuf.e1
    public void y(List<Integer> list) throws IOException {
        int iC;
        int iC2;
        if (!(list instanceof y)) {
            int iB = s1.b(this.b);
            if (iB == 0) {
                do {
                    list.add(Integer.valueOf(this.a.p()));
                    if (this.a.e()) {
                        return;
                    } else {
                        iC = this.a.C();
                    }
                } while (iC == this.b);
                this.d = iC;
                return;
            }
            if (iB != 2) {
                throw a0.e();
            }
            int iD = this.a.d() + this.a.D();
            do {
                list.add(Integer.valueOf(this.a.p()));
            } while (this.a.d() < iD);
            W(iD);
            return;
        }
        y yVar = (y) list;
        int iB2 = s1.b(this.b);
        if (iB2 == 0) {
            do {
                yVar.e(this.a.p());
                if (this.a.e()) {
                    return;
                } else {
                    iC2 = this.a.C();
                }
            } while (iC2 == this.b);
            this.d = iC2;
            return;
        }
        if (iB2 != 2) {
            throw a0.e();
        }
        int iD2 = this.a.d() + this.a.D();
        do {
            yVar.e(this.a.p());
        } while (this.a.d() < iD2);
        W(iD2);
    }

    @Override // com.google.protobuf.e1
    public void z(List<String> list) throws IOException {
        V(list, true);
    }
}
