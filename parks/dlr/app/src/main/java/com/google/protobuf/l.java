package com.google.protobuf;

import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
final class l implements f2 {
    private final k a;
    private int b;
    private int c;
    private int d = 0;

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[e3.b.values().length];
            a = iArr;
            try {
                iArr[e3.b.BOOL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[e3.b.BYTES.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[e3.b.DOUBLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[e3.b.ENUM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[e3.b.FIXED32.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[e3.b.FIXED64.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[e3.b.FLOAT.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[e3.b.INT32.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[e3.b.INT64.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                a[e3.b.MESSAGE.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                a[e3.b.SFIXED32.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                a[e3.b.SFIXED64.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                a[e3.b.SINT32.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                a[e3.b.SINT64.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                a[e3.b.STRING.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                a[e3.b.UINT32.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                a[e3.b.UINT64.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
        }
    }

    private l(k kVar) {
        k kVar2 = (k) m0.b(kVar, "input");
        this.a = kVar2;
        kVar2.d = this;
    }

    public static l Q(k kVar) {
        l lVar = kVar.d;
        return lVar != null ? lVar : new l(kVar);
    }

    private <T> void R(T t, i2<T> i2Var, z zVar) throws IOException {
        int i = this.c;
        this.c = e3.c(e3.a(this.b), 4);
        try {
            i2Var.g(t, this, zVar);
            if (this.b != this.c) {
                throw n0.h();
            }
            this.c = i;
        } catch (Throwable th) {
            this.c = i;
            throw th;
        }
    }

    private <T> void S(T t, i2<T> i2Var, z zVar) throws IOException {
        int iM = this.a.M();
        k kVar = this.a;
        if (kVar.a >= kVar.b) {
            throw n0.i();
        }
        int iQ = kVar.q(iM);
        this.a.a++;
        i2Var.g(t, this, zVar);
        this.a.a(0);
        k kVar2 = this.a;
        kVar2.a--;
        kVar2.p(iQ);
    }

    private Object T(e3.b bVar, Class<?> cls, z zVar) throws IOException {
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
            case 8:
                return Integer.valueOf(A());
            case 9:
                return Long.valueOf(s());
            case 10:
                return P(cls, zVar);
            case TYPE_MESSAGE_VALUE:
                return Integer.valueOf(G());
            case TYPE_BYTES_VALUE:
                return Long.valueOf(b());
            case TYPE_UINT32_VALUE:
                return Integer.valueOf(e());
            case 14:
                return Long.valueOf(E());
            case TYPE_SFIXED32_VALUE:
                return H();
            case 16:
                return Integer.valueOf(c());
            case TYPE_SINT32_VALUE:
                return Long.valueOf(i());
            default:
                throw new IllegalArgumentException("unsupported field type.");
        }
    }

    private <T> T U(i2<T> i2Var, z zVar) throws IOException {
        T tNewInstance = i2Var.newInstance();
        R(tNewInstance, i2Var, zVar);
        i2Var.c(tNewInstance);
        return tNewInstance;
    }

    private <T> T V(i2<T> i2Var, z zVar) throws IOException {
        T tNewInstance = i2Var.newInstance();
        S(tNewInstance, i2Var, zVar);
        i2Var.c(tNewInstance);
        return tNewInstance;
    }

    private void X(int i) throws IOException {
        if (this.a.f() != i) {
            throw n0.m();
        }
    }

    private void Y(int i) throws IOException {
        if (e3.b(this.b) != i) {
            throw n0.e();
        }
    }

    private void Z(int i) throws IOException {
        if ((i & 3) != 0) {
            throw n0.h();
        }
    }

    private void a0(int i) throws IOException {
        if ((i & 7) != 0) {
            throw n0.h();
        }
    }

    @Override // com.google.protobuf.f2
    public int A() throws IOException {
        Y(0);
        return this.a.z();
    }

    @Override // com.google.protobuf.f2
    public void B(List<Long> list) throws IOException {
        int iL;
        int iL2;
        if (!(list instanceof w0)) {
            int iB = e3.b(this.b);
            if (iB == 1) {
                do {
                    list.add(Long.valueOf(this.a.w()));
                    if (this.a.g()) {
                        return;
                    } else {
                        iL = this.a.L();
                    }
                } while (iL == this.b);
                this.d = iL;
                return;
            }
            if (iB != 2) {
                throw n0.e();
            }
            int iM = this.a.M();
            a0(iM);
            int iF = this.a.f() + iM;
            do {
                list.add(Long.valueOf(this.a.w()));
            } while (this.a.f() < iF);
            return;
        }
        w0 w0Var = (w0) list;
        int iB2 = e3.b(this.b);
        if (iB2 == 1) {
            do {
                w0Var.g(this.a.w());
                if (this.a.g()) {
                    return;
                } else {
                    iL2 = this.a.L();
                }
            } while (iL2 == this.b);
            this.d = iL2;
            return;
        }
        if (iB2 != 2) {
            throw n0.e();
        }
        int iM2 = this.a.M();
        a0(iM2);
        int iF2 = this.a.f() + iM2;
        do {
            w0Var.g(this.a.w());
        } while (this.a.f() < iF2);
    }

    @Override // com.google.protobuf.f2
    public void C(List<Integer> list) throws IOException {
        int iL;
        int iL2;
        if (!(list instanceof l0)) {
            int iB = e3.b(this.b);
            if (iB == 0) {
                do {
                    list.add(Integer.valueOf(this.a.M()));
                    if (this.a.g()) {
                        return;
                    } else {
                        iL = this.a.L();
                    }
                } while (iL == this.b);
                this.d = iL;
                return;
            }
            if (iB != 2) {
                throw n0.e();
            }
            int iF = this.a.f() + this.a.M();
            do {
                list.add(Integer.valueOf(this.a.M()));
            } while (this.a.f() < iF);
            X(iF);
            return;
        }
        l0 l0Var = (l0) list;
        int iB2 = e3.b(this.b);
        if (iB2 == 0) {
            do {
                l0Var.addInt(this.a.M());
                if (this.a.g()) {
                    return;
                } else {
                    iL2 = this.a.L();
                }
            } while (iL2 == this.b);
            this.d = iL2;
            return;
        }
        if (iB2 != 2) {
            throw n0.e();
        }
        int iF2 = this.a.f() + this.a.M();
        do {
            l0Var.addInt(this.a.M());
        } while (this.a.f() < iF2);
        X(iF2);
    }

    @Override // com.google.protobuf.f2
    public int D() throws IOException {
        Y(5);
        return this.a.v();
    }

    @Override // com.google.protobuf.f2
    public long E() throws IOException {
        Y(0);
        return this.a.I();
    }

    @Override // com.google.protobuf.f2
    public String F() throws IOException {
        Y(2);
        return this.a.J();
    }

    @Override // com.google.protobuf.f2
    public int G() throws IOException {
        Y(5);
        return this.a.F();
    }

    @Override // com.google.protobuf.f2
    public String H() throws IOException {
        Y(2);
        return this.a.K();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.protobuf.f2
    public <K, V> void I(Map<K, V> map, z0.b<K, V> bVar, z zVar) throws IOException {
        Y(2);
        int iQ = this.a.q(this.a.M());
        Object objT = bVar.b;
        Object objT2 = bVar.d;
        while (true) {
            try {
                int iM = m();
                if (iM == Integer.MAX_VALUE || this.a.g()) {
                    break;
                }
                if (iM == 1) {
                    objT = T(bVar.a, null, null);
                } else if (iM != 2) {
                    try {
                        if (!p()) {
                            throw new n0("Unable to parse map entry.");
                        }
                    } catch (n0.a unused) {
                        if (!p()) {
                            throw new n0("Unable to parse map entry.");
                        }
                    }
                } else {
                    objT2 = T(bVar.c, bVar.d.getClass(), zVar);
                }
            } catch (Throwable th) {
                this.a.p(iQ);
                throw th;
            }
        }
        map.put(objT, objT2);
        this.a.p(iQ);
    }

    @Override // com.google.protobuf.f2
    public <T> void J(T t, i2<T> i2Var, z zVar) throws IOException {
        Y(3);
        R(t, i2Var, zVar);
    }

    @Override // com.google.protobuf.f2
    public <T> void K(T t, i2<T> i2Var, z zVar) throws IOException {
        Y(2);
        S(t, i2Var, zVar);
    }

    @Override // com.google.protobuf.f2
    public boolean L() {
        return this.a.O();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.protobuf.f2
    @Deprecated
    public <T> void M(List<T> list, i2<T> i2Var, z zVar) throws IOException {
        int iL;
        if (e3.b(this.b) != 3) {
            throw n0.e();
        }
        int i = this.b;
        do {
            list.add(U(i2Var, zVar));
            if (this.a.g() || this.d != 0) {
                return;
            } else {
                iL = this.a.L();
            }
        } while (iL == i);
        this.d = iL;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.protobuf.f2
    public <T> void N(List<T> list, i2<T> i2Var, z zVar) throws IOException {
        int iL;
        if (e3.b(this.b) != 2) {
            throw n0.e();
        }
        int i = this.b;
        do {
            list.add(V(i2Var, zVar));
            if (this.a.g() || this.d != 0) {
                return;
            } else {
                iL = this.a.L();
            }
        } while (iL == i);
        this.d = iL;
    }

    @Override // com.google.protobuf.f2
    @Deprecated
    public <T> T O(Class<T> cls, z zVar) throws IOException {
        Y(3);
        return (T) U(b2.a().d(cls), zVar);
    }

    @Override // com.google.protobuf.f2
    public <T> T P(Class<T> cls, z zVar) throws IOException {
        Y(2);
        return (T) V(b2.a().d(cls), zVar);
    }

    public void W(List<String> list, boolean z) throws IOException {
        int iL;
        int iL2;
        if (e3.b(this.b) != 2) {
            throw n0.e();
        }
        if (!(list instanceof u0) || z) {
            do {
                list.add(z ? H() : F());
                if (this.a.g()) {
                    return;
                } else {
                    iL = this.a.L();
                }
            } while (iL == this.b);
            this.d = iL;
            return;
        }
        u0 u0Var = (u0) list;
        do {
            u0Var.w(g());
            if (this.a.g()) {
                return;
            } else {
                iL2 = this.a.L();
            }
        } while (iL2 == this.b);
        this.d = iL2;
    }

    @Override // com.google.protobuf.f2
    public void a(List<Long> list) throws IOException {
        int iL;
        int iL2;
        if (!(list instanceof w0)) {
            int iB = e3.b(this.b);
            if (iB == 0) {
                do {
                    list.add(Long.valueOf(this.a.I()));
                    if (this.a.g()) {
                        return;
                    } else {
                        iL = this.a.L();
                    }
                } while (iL == this.b);
                this.d = iL;
                return;
            }
            if (iB != 2) {
                throw n0.e();
            }
            int iF = this.a.f() + this.a.M();
            do {
                list.add(Long.valueOf(this.a.I()));
            } while (this.a.f() < iF);
            X(iF);
            return;
        }
        w0 w0Var = (w0) list;
        int iB2 = e3.b(this.b);
        if (iB2 == 0) {
            do {
                w0Var.g(this.a.I());
                if (this.a.g()) {
                    return;
                } else {
                    iL2 = this.a.L();
                }
            } while (iL2 == this.b);
            this.d = iL2;
            return;
        }
        if (iB2 != 2) {
            throw n0.e();
        }
        int iF2 = this.a.f() + this.a.M();
        do {
            w0Var.g(this.a.I());
        } while (this.a.f() < iF2);
        X(iF2);
    }

    @Override // com.google.protobuf.f2
    public long b() throws IOException {
        Y(1);
        return this.a.G();
    }

    @Override // com.google.protobuf.f2
    public int c() throws IOException {
        Y(0);
        return this.a.M();
    }

    @Override // com.google.protobuf.f2
    public int d() throws IOException {
        Y(0);
        return this.a.u();
    }

    @Override // com.google.protobuf.f2
    public int e() throws IOException {
        Y(0);
        return this.a.H();
    }

    @Override // com.google.protobuf.f2
    public void f(List<Boolean> list) throws IOException {
        int iL;
        int iL2;
        if (!(list instanceof h)) {
            int iB = e3.b(this.b);
            if (iB == 0) {
                do {
                    list.add(Boolean.valueOf(this.a.r()));
                    if (this.a.g()) {
                        return;
                    } else {
                        iL = this.a.L();
                    }
                } while (iL == this.b);
                this.d = iL;
                return;
            }
            if (iB != 2) {
                throw n0.e();
            }
            int iF = this.a.f() + this.a.M();
            do {
                list.add(Boolean.valueOf(this.a.r()));
            } while (this.a.f() < iF);
            X(iF);
            return;
        }
        h hVar = (h) list;
        int iB2 = e3.b(this.b);
        if (iB2 == 0) {
            do {
                hVar.g(this.a.r());
                if (this.a.g()) {
                    return;
                } else {
                    iL2 = this.a.L();
                }
            } while (iL2 == this.b);
            this.d = iL2;
            return;
        }
        if (iB2 != 2) {
            throw n0.e();
        }
        int iF2 = this.a.f() + this.a.M();
        do {
            hVar.g(this.a.r());
        } while (this.a.f() < iF2);
        X(iF2);
    }

    @Override // com.google.protobuf.f2
    public j g() throws IOException {
        Y(2);
        return this.a.s();
    }

    @Override // com.google.protobuf.f2
    public int getTag() {
        return this.b;
    }

    @Override // com.google.protobuf.f2
    public void h(List<Integer> list) throws IOException {
        int iL;
        int iL2;
        if (!(list instanceof l0)) {
            int iB = e3.b(this.b);
            if (iB == 0) {
                do {
                    list.add(Integer.valueOf(this.a.H()));
                    if (this.a.g()) {
                        return;
                    } else {
                        iL = this.a.L();
                    }
                } while (iL == this.b);
                this.d = iL;
                return;
            }
            if (iB != 2) {
                throw n0.e();
            }
            int iF = this.a.f() + this.a.M();
            do {
                list.add(Integer.valueOf(this.a.H()));
            } while (this.a.f() < iF);
            X(iF);
            return;
        }
        l0 l0Var = (l0) list;
        int iB2 = e3.b(this.b);
        if (iB2 == 0) {
            do {
                l0Var.addInt(this.a.H());
                if (this.a.g()) {
                    return;
                } else {
                    iL2 = this.a.L();
                }
            } while (iL2 == this.b);
            this.d = iL2;
            return;
        }
        if (iB2 != 2) {
            throw n0.e();
        }
        int iF2 = this.a.f() + this.a.M();
        do {
            l0Var.addInt(this.a.H());
        } while (this.a.f() < iF2);
        X(iF2);
    }

    @Override // com.google.protobuf.f2
    public long i() throws IOException {
        Y(0);
        return this.a.N();
    }

    @Override // com.google.protobuf.f2
    public void j(List<Long> list) throws IOException {
        int iL;
        int iL2;
        if (!(list instanceof w0)) {
            int iB = e3.b(this.b);
            if (iB == 1) {
                do {
                    list.add(Long.valueOf(this.a.G()));
                    if (this.a.g()) {
                        return;
                    } else {
                        iL = this.a.L();
                    }
                } while (iL == this.b);
                this.d = iL;
                return;
            }
            if (iB != 2) {
                throw n0.e();
            }
            int iM = this.a.M();
            a0(iM);
            int iF = this.a.f() + iM;
            do {
                list.add(Long.valueOf(this.a.G()));
            } while (this.a.f() < iF);
            return;
        }
        w0 w0Var = (w0) list;
        int iB2 = e3.b(this.b);
        if (iB2 == 1) {
            do {
                w0Var.g(this.a.G());
                if (this.a.g()) {
                    return;
                } else {
                    iL2 = this.a.L();
                }
            } while (iL2 == this.b);
            this.d = iL2;
            return;
        }
        if (iB2 != 2) {
            throw n0.e();
        }
        int iM2 = this.a.M();
        a0(iM2);
        int iF2 = this.a.f() + iM2;
        do {
            w0Var.g(this.a.G());
        } while (this.a.f() < iF2);
    }

    @Override // com.google.protobuf.f2
    public void k(List<Integer> list) throws IOException {
        int iL;
        int iL2;
        if (!(list instanceof l0)) {
            int iB = e3.b(this.b);
            if (iB == 0) {
                do {
                    list.add(Integer.valueOf(this.a.z()));
                    if (this.a.g()) {
                        return;
                    } else {
                        iL = this.a.L();
                    }
                } while (iL == this.b);
                this.d = iL;
                return;
            }
            if (iB != 2) {
                throw n0.e();
            }
            int iF = this.a.f() + this.a.M();
            do {
                list.add(Integer.valueOf(this.a.z()));
            } while (this.a.f() < iF);
            X(iF);
            return;
        }
        l0 l0Var = (l0) list;
        int iB2 = e3.b(this.b);
        if (iB2 == 0) {
            do {
                l0Var.addInt(this.a.z());
                if (this.a.g()) {
                    return;
                } else {
                    iL2 = this.a.L();
                }
            } while (iL2 == this.b);
            this.d = iL2;
            return;
        }
        if (iB2 != 2) {
            throw n0.e();
        }
        int iF2 = this.a.f() + this.a.M();
        do {
            l0Var.addInt(this.a.z());
        } while (this.a.f() < iF2);
        X(iF2);
    }

    @Override // com.google.protobuf.f2
    public void l(List<Integer> list) throws IOException {
        int iL;
        int iL2;
        if (!(list instanceof l0)) {
            int iB = e3.b(this.b);
            if (iB == 2) {
                int iM = this.a.M();
                Z(iM);
                int iF = this.a.f() + iM;
                do {
                    list.add(Integer.valueOf(this.a.v()));
                } while (this.a.f() < iF);
                return;
            }
            if (iB != 5) {
                throw n0.e();
            }
            do {
                list.add(Integer.valueOf(this.a.v()));
                if (this.a.g()) {
                    return;
                } else {
                    iL = this.a.L();
                }
            } while (iL == this.b);
            this.d = iL;
            return;
        }
        l0 l0Var = (l0) list;
        int iB2 = e3.b(this.b);
        if (iB2 == 2) {
            int iM2 = this.a.M();
            Z(iM2);
            int iF2 = this.a.f() + iM2;
            do {
                l0Var.addInt(this.a.v());
            } while (this.a.f() < iF2);
            return;
        }
        if (iB2 != 5) {
            throw n0.e();
        }
        do {
            l0Var.addInt(this.a.v());
            if (this.a.g()) {
                return;
            } else {
                iL2 = this.a.L();
            }
        } while (iL2 == this.b);
        this.d = iL2;
    }

    @Override // com.google.protobuf.f2
    public int m() throws IOException {
        int i = this.d;
        if (i != 0) {
            this.b = i;
            this.d = 0;
        } else {
            this.b = this.a.L();
        }
        int i2 = this.b;
        if (i2 == 0 || i2 == this.c) {
            return Integer.MAX_VALUE;
        }
        return e3.a(i2);
    }

    @Override // com.google.protobuf.f2
    public void n(List<String> list) throws IOException {
        W(list, false);
    }

    @Override // com.google.protobuf.f2
    public void o(List<Float> list) throws IOException {
        int iL;
        int iL2;
        if (!(list instanceof h0)) {
            int iB = e3.b(this.b);
            if (iB == 2) {
                int iM = this.a.M();
                Z(iM);
                int iF = this.a.f() + iM;
                do {
                    list.add(Float.valueOf(this.a.x()));
                } while (this.a.f() < iF);
                return;
            }
            if (iB != 5) {
                throw n0.e();
            }
            do {
                list.add(Float.valueOf(this.a.x()));
                if (this.a.g()) {
                    return;
                } else {
                    iL = this.a.L();
                }
            } while (iL == this.b);
            this.d = iL;
            return;
        }
        h0 h0Var = (h0) list;
        int iB2 = e3.b(this.b);
        if (iB2 == 2) {
            int iM2 = this.a.M();
            Z(iM2);
            int iF2 = this.a.f() + iM2;
            do {
                h0Var.f(this.a.x());
            } while (this.a.f() < iF2);
            return;
        }
        if (iB2 != 5) {
            throw n0.e();
        }
        do {
            h0Var.f(this.a.x());
            if (this.a.g()) {
                return;
            } else {
                iL2 = this.a.L();
            }
        } while (iL2 == this.b);
        this.d = iL2;
    }

    @Override // com.google.protobuf.f2
    public boolean p() throws IOException {
        int i;
        if (this.a.g() || (i = this.b) == this.c) {
            return false;
        }
        return this.a.P(i);
    }

    @Override // com.google.protobuf.f2
    public void q(List<j> list) throws IOException {
        int iL;
        if (e3.b(this.b) != 2) {
            throw n0.e();
        }
        do {
            list.add(g());
            if (this.a.g()) {
                return;
            } else {
                iL = this.a.L();
            }
        } while (iL == this.b);
        this.d = iL;
    }

    @Override // com.google.protobuf.f2
    public void r(List<Double> list) throws IOException {
        int iL;
        int iL2;
        if (!(list instanceof r)) {
            int iB = e3.b(this.b);
            if (iB == 1) {
                do {
                    list.add(Double.valueOf(this.a.t()));
                    if (this.a.g()) {
                        return;
                    } else {
                        iL = this.a.L();
                    }
                } while (iL == this.b);
                this.d = iL;
                return;
            }
            if (iB != 2) {
                throw n0.e();
            }
            int iM = this.a.M();
            a0(iM);
            int iF = this.a.f() + iM;
            do {
                list.add(Double.valueOf(this.a.t()));
            } while (this.a.f() < iF);
            return;
        }
        r rVar = (r) list;
        int iB2 = e3.b(this.b);
        if (iB2 == 1) {
            do {
                rVar.f(this.a.t());
                if (this.a.g()) {
                    return;
                } else {
                    iL2 = this.a.L();
                }
            } while (iL2 == this.b);
            this.d = iL2;
            return;
        }
        if (iB2 != 2) {
            throw n0.e();
        }
        int iM2 = this.a.M();
        a0(iM2);
        int iF2 = this.a.f() + iM2;
        do {
            rVar.f(this.a.t());
        } while (this.a.f() < iF2);
    }

    @Override // com.google.protobuf.f2
    public double readDouble() throws IOException {
        Y(1);
        return this.a.t();
    }

    @Override // com.google.protobuf.f2
    public float readFloat() throws IOException {
        Y(5);
        return this.a.x();
    }

    @Override // com.google.protobuf.f2
    public long s() throws IOException {
        Y(0);
        return this.a.A();
    }

    @Override // com.google.protobuf.f2
    public long t() throws IOException {
        Y(1);
        return this.a.w();
    }

    @Override // com.google.protobuf.f2
    public void u(List<Integer> list) throws IOException {
        int iL;
        int iL2;
        if (!(list instanceof l0)) {
            int iB = e3.b(this.b);
            if (iB == 2) {
                int iM = this.a.M();
                Z(iM);
                int iF = this.a.f() + iM;
                do {
                    list.add(Integer.valueOf(this.a.F()));
                } while (this.a.f() < iF);
                return;
            }
            if (iB != 5) {
                throw n0.e();
            }
            do {
                list.add(Integer.valueOf(this.a.F()));
                if (this.a.g()) {
                    return;
                } else {
                    iL = this.a.L();
                }
            } while (iL == this.b);
            this.d = iL;
            return;
        }
        l0 l0Var = (l0) list;
        int iB2 = e3.b(this.b);
        if (iB2 == 2) {
            int iM2 = this.a.M();
            Z(iM2);
            int iF2 = this.a.f() + iM2;
            do {
                l0Var.addInt(this.a.F());
            } while (this.a.f() < iF2);
            return;
        }
        if (iB2 != 5) {
            throw n0.e();
        }
        do {
            l0Var.addInt(this.a.F());
            if (this.a.g()) {
                return;
            } else {
                iL2 = this.a.L();
            }
        } while (iL2 == this.b);
        this.d = iL2;
    }

    @Override // com.google.protobuf.f2
    public boolean v() throws IOException {
        Y(0);
        return this.a.r();
    }

    @Override // com.google.protobuf.f2
    public void w(List<Long> list) throws IOException {
        int iL;
        int iL2;
        if (!(list instanceof w0)) {
            int iB = e3.b(this.b);
            if (iB == 0) {
                do {
                    list.add(Long.valueOf(this.a.N()));
                    if (this.a.g()) {
                        return;
                    } else {
                        iL = this.a.L();
                    }
                } while (iL == this.b);
                this.d = iL;
                return;
            }
            if (iB != 2) {
                throw n0.e();
            }
            int iF = this.a.f() + this.a.M();
            do {
                list.add(Long.valueOf(this.a.N()));
            } while (this.a.f() < iF);
            X(iF);
            return;
        }
        w0 w0Var = (w0) list;
        int iB2 = e3.b(this.b);
        if (iB2 == 0) {
            do {
                w0Var.g(this.a.N());
                if (this.a.g()) {
                    return;
                } else {
                    iL2 = this.a.L();
                }
            } while (iL2 == this.b);
            this.d = iL2;
            return;
        }
        if (iB2 != 2) {
            throw n0.e();
        }
        int iF2 = this.a.f() + this.a.M();
        do {
            w0Var.g(this.a.N());
        } while (this.a.f() < iF2);
        X(iF2);
    }

    @Override // com.google.protobuf.f2
    public void x(List<Long> list) throws IOException {
        int iL;
        int iL2;
        if (!(list instanceof w0)) {
            int iB = e3.b(this.b);
            if (iB == 0) {
                do {
                    list.add(Long.valueOf(this.a.A()));
                    if (this.a.g()) {
                        return;
                    } else {
                        iL = this.a.L();
                    }
                } while (iL == this.b);
                this.d = iL;
                return;
            }
            if (iB != 2) {
                throw n0.e();
            }
            int iF = this.a.f() + this.a.M();
            do {
                list.add(Long.valueOf(this.a.A()));
            } while (this.a.f() < iF);
            X(iF);
            return;
        }
        w0 w0Var = (w0) list;
        int iB2 = e3.b(this.b);
        if (iB2 == 0) {
            do {
                w0Var.g(this.a.A());
                if (this.a.g()) {
                    return;
                } else {
                    iL2 = this.a.L();
                }
            } while (iL2 == this.b);
            this.d = iL2;
            return;
        }
        if (iB2 != 2) {
            throw n0.e();
        }
        int iF2 = this.a.f() + this.a.M();
        do {
            w0Var.g(this.a.A());
        } while (this.a.f() < iF2);
        X(iF2);
    }

    @Override // com.google.protobuf.f2
    public void y(List<Integer> list) throws IOException {
        int iL;
        int iL2;
        if (!(list instanceof l0)) {
            int iB = e3.b(this.b);
            if (iB == 0) {
                do {
                    list.add(Integer.valueOf(this.a.u()));
                    if (this.a.g()) {
                        return;
                    } else {
                        iL = this.a.L();
                    }
                } while (iL == this.b);
                this.d = iL;
                return;
            }
            if (iB != 2) {
                throw n0.e();
            }
            int iF = this.a.f() + this.a.M();
            do {
                list.add(Integer.valueOf(this.a.u()));
            } while (this.a.f() < iF);
            X(iF);
            return;
        }
        l0 l0Var = (l0) list;
        int iB2 = e3.b(this.b);
        if (iB2 == 0) {
            do {
                l0Var.addInt(this.a.u());
                if (this.a.g()) {
                    return;
                } else {
                    iL2 = this.a.L();
                }
            } while (iL2 == this.b);
            this.d = iL2;
            return;
        }
        if (iB2 != 2) {
            throw n0.e();
        }
        int iF2 = this.a.f() + this.a.M();
        do {
            l0Var.addInt(this.a.u());
        } while (this.a.f() < iF2);
        X(iF2);
    }

    @Override // com.google.protobuf.f2
    public void z(List<String> list) throws IOException {
        W(list, true);
    }
}
