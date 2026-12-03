package androidx.datastore.preferences.protobuf;

import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CodedInputStreamReader.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class C0812i implements e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AbstractC0811h f8796a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f8797b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f8798c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f8799d = 0;

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.i$a */
    /* JADX INFO: compiled from: CodedInputStreamReader.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f8800a;

        static {
            int[] iArr = new int[q0.b.values().length];
            f8800a = iArr;
            try {
                iArr[q0.b.f8882j.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f8800a[q0.b.f8886n.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f8800a[q0.b.f8875c.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f8800a[q0.b.f8888p.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f8800a[q0.b.f8881i.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f8800a[q0.b.f8880h.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f8800a[q0.b.f8876d.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f8800a[q0.b.f8879g.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f8800a[q0.b.f8877e.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f8800a[q0.b.f8885m.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f8800a[q0.b.f8889q.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f8800a[q0.b.f8890r.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f8800a[q0.b.f8891s.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f8800a[q0.b.f8892t.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f8800a[q0.b.f8883k.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f8800a[q0.b.f8887o.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f8800a[q0.b.f8878f.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
        }
    }

    private C0812i(AbstractC0811h abstractC0811h) {
        AbstractC0811h abstractC0811h2 = (AbstractC0811h) C0827y.b(abstractC0811h, "input");
        this.f8796a = abstractC0811h2;
        abstractC0811h2.f8774d = this;
    }

    public static C0812i Q(AbstractC0811h abstractC0811h) {
        C0812i c0812i = abstractC0811h.f8774d;
        return c0812i != null ? c0812i : new C0812i(abstractC0811h);
    }

    private <T> void R(T t5, f0<T> f0Var, C0817n c0817n) throws IOException {
        int i5 = this.f8798c;
        this.f8798c = q0.c(q0.a(this.f8797b), 4);
        try {
            f0Var.b(t5, this, c0817n);
            if (this.f8797b != this.f8798c) {
                throw InvalidProtocolBufferException.h();
            }
            this.f8798c = i5;
        } catch (Throwable th) {
            this.f8798c = i5;
            throw th;
        }
    }

    private <T> void S(T t5, f0<T> f0Var, C0817n c0817n) throws IOException {
        int iD = this.f8796a.D();
        AbstractC0811h abstractC0811h = this.f8796a;
        if (abstractC0811h.f8771a >= abstractC0811h.f8772b) {
            throw InvalidProtocolBufferException.i();
        }
        int iM = abstractC0811h.m(iD);
        this.f8796a.f8771a++;
        f0Var.b(t5, this, c0817n);
        this.f8796a.a(0);
        AbstractC0811h abstractC0811h2 = this.f8796a;
        abstractC0811h2.f8771a--;
        abstractC0811h2.l(iM);
    }

    private Object T(q0.b bVar, Class<?> cls, C0817n c0817n) throws IOException {
        switch (a.f8800a[bVar.ordinal()]) {
            case 1:
                return Boolean.valueOf(d());
            case 2:
                return o();
            case 3:
                return Double.valueOf(readDouble());
            case 4:
                return Integer.valueOf(k());
            case 5:
                return Integer.valueOf(x());
            case p123z0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                return Long.valueOf(a());
            case p123z0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                return Float.valueOf(readFloat());
            case p123z0.e.BYTES_FIELD_NUMBER /* 8 */:
                return Integer.valueOf(p());
            case 9:
                return Long.valueOf(O());
            case 10:
                return v(cls, c0817n);
            case 11:
                return Integer.valueOf(L());
            case 12:
                return Long.valueOf(e());
            case 13:
                return Integer.valueOf(l());
            case 14:
                return Long.valueOf(E());
            case 15:
                return P();
            case 16:
                return Integer.valueOf(g());
            case 17:
                return Long.valueOf(u());
            default:
                throw new IllegalArgumentException("unsupported field type.");
        }
    }

    private <T> T U(f0<T> f0Var, C0817n c0817n) throws IOException {
        T tF = f0Var.f();
        R(tF, f0Var, c0817n);
        f0Var.c(tF);
        return tF;
    }

    private <T> T V(f0<T> f0Var, C0817n c0817n) throws IOException {
        T tF = f0Var.f();
        S(tF, f0Var, c0817n);
        f0Var.c(tF);
        return tF;
    }

    private void X(int i5) throws IOException {
        if (this.f8796a.e() != i5) {
            throw InvalidProtocolBufferException.m();
        }
    }

    private void Y(int i5) throws IOException {
        if (q0.b(this.f8797b) != i5) {
            throw InvalidProtocolBufferException.e();
        }
    }

    private void Z(int i5) throws IOException {
        if ((i5 & 3) != 0) {
            throw InvalidProtocolBufferException.h();
        }
    }

    private void a0(int i5) throws IOException {
        if ((i5 & 7) != 0) {
            throw InvalidProtocolBufferException.h();
        }
    }

    @Override // androidx.datastore.preferences.protobuf.e0
    public void A(List<Integer> list) throws IOException {
        int iC;
        int iC2;
        if (!(list instanceof C0826x)) {
            int iB = q0.b(this.f8797b);
            if (iB == 0) {
                do {
                    list.add(Integer.valueOf(this.f8796a.u()));
                    if (this.f8796a.f()) {
                        return;
                    } else {
                        iC = this.f8796a.C();
                    }
                } while (iC == this.f8797b);
                this.f8799d = iC;
                return;
            }
            if (iB != 2) {
                throw InvalidProtocolBufferException.e();
            }
            int iE = this.f8796a.e() + this.f8796a.D();
            do {
                list.add(Integer.valueOf(this.f8796a.u()));
            } while (this.f8796a.e() < iE);
            X(iE);
            return;
        }
        C0826x c0826x = (C0826x) list;
        int iB2 = q0.b(this.f8797b);
        if (iB2 == 0) {
            do {
                c0826x.h(this.f8796a.u());
                if (this.f8796a.f()) {
                    return;
                } else {
                    iC2 = this.f8796a.C();
                }
            } while (iC2 == this.f8797b);
            this.f8799d = iC2;
            return;
        }
        if (iB2 != 2) {
            throw InvalidProtocolBufferException.e();
        }
        int iE2 = this.f8796a.e() + this.f8796a.D();
        do {
            c0826x.h(this.f8796a.u());
        } while (this.f8796a.e() < iE2);
        X(iE2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.datastore.preferences.protobuf.e0
    public <K, V> void B(Map<K, V> map, I.a<K, V> aVar, C0817n c0817n) throws IOException {
        Y(2);
        int iM = this.f8796a.m(this.f8796a.D());
        Object objT = aVar.f8699b;
        Object objT2 = aVar.f8701d;
        while (true) {
            try {
                int iG = G();
                if (iG == Integer.MAX_VALUE || this.f8796a.f()) {
                    break;
                }
                if (iG == 1) {
                    objT = T(aVar.f8698a, null, null);
                } else if (iG != 2) {
                    try {
                        if (!K()) {
                            throw new InvalidProtocolBufferException("Unable to parse map entry.");
                        }
                    } catch (InvalidProtocolBufferException.InvalidWireTypeException unused) {
                        if (!K()) {
                            throw new InvalidProtocolBufferException("Unable to parse map entry.");
                        }
                    }
                } else {
                    objT2 = T(aVar.f8700c, aVar.f8701d.getClass(), c0817n);
                }
            } catch (Throwable th) {
                this.f8796a.l(iM);
                throw th;
            }
        }
        map.put(objT, objT2);
        this.f8796a.l(iM);
    }

    @Override // androidx.datastore.preferences.protobuf.e0
    public <T> void C(T t5, f0<T> f0Var, C0817n c0817n) throws IOException {
        Y(3);
        R(t5, f0Var, c0817n);
    }

    @Override // androidx.datastore.preferences.protobuf.e0
    public void D(List<Integer> list) throws IOException {
        int iC;
        int iC2;
        if (!(list instanceof C0826x)) {
            int iB = q0.b(this.f8797b);
            if (iB == 2) {
                int iD = this.f8796a.D();
                Z(iD);
                int iE = this.f8796a.e() + iD;
                do {
                    list.add(Integer.valueOf(this.f8796a.r()));
                } while (this.f8796a.e() < iE);
                return;
            }
            if (iB != 5) {
                throw InvalidProtocolBufferException.e();
            }
            do {
                list.add(Integer.valueOf(this.f8796a.r()));
                if (this.f8796a.f()) {
                    return;
                } else {
                    iC = this.f8796a.C();
                }
            } while (iC == this.f8797b);
            this.f8799d = iC;
            return;
        }
        C0826x c0826x = (C0826x) list;
        int iB2 = q0.b(this.f8797b);
        if (iB2 == 2) {
            int iD2 = this.f8796a.D();
            Z(iD2);
            int iE2 = this.f8796a.e() + iD2;
            do {
                c0826x.h(this.f8796a.r());
            } while (this.f8796a.e() < iE2);
            return;
        }
        if (iB2 != 5) {
            throw InvalidProtocolBufferException.e();
        }
        do {
            c0826x.h(this.f8796a.r());
            if (this.f8796a.f()) {
                return;
            } else {
                iC2 = this.f8796a.C();
            }
        } while (iC2 == this.f8797b);
        this.f8799d = iC2;
    }

    @Override // androidx.datastore.preferences.protobuf.e0
    public long E() throws IOException {
        Y(0);
        return this.f8796a.z();
    }

    @Override // androidx.datastore.preferences.protobuf.e0
    public String F() throws IOException {
        Y(2);
        return this.f8796a.A();
    }

    @Override // androidx.datastore.preferences.protobuf.e0
    public int G() throws IOException {
        int i5 = this.f8799d;
        if (i5 != 0) {
            this.f8797b = i5;
            this.f8799d = 0;
        } else {
            this.f8797b = this.f8796a.C();
        }
        int i6 = this.f8797b;
        if (i6 == 0 || i6 == this.f8798c) {
            return Integer.MAX_VALUE;
        }
        return q0.a(i6);
    }

    @Override // androidx.datastore.preferences.protobuf.e0
    public void H(List<String> list) throws IOException {
        W(list, false);
    }

    @Override // androidx.datastore.preferences.protobuf.e0
    public void I(List<Float> list) throws IOException {
        int iC;
        int iC2;
        if (!(list instanceof C0823u)) {
            int iB = q0.b(this.f8797b);
            if (iB == 2) {
                int iD = this.f8796a.D();
                Z(iD);
                int iE = this.f8796a.e() + iD;
                do {
                    list.add(Float.valueOf(this.f8796a.t()));
                } while (this.f8796a.e() < iE);
                return;
            }
            if (iB != 5) {
                throw InvalidProtocolBufferException.e();
            }
            do {
                list.add(Float.valueOf(this.f8796a.t()));
                if (this.f8796a.f()) {
                    return;
                } else {
                    iC = this.f8796a.C();
                }
            } while (iC == this.f8797b);
            this.f8799d = iC;
            return;
        }
        C0823u c0823u = (C0823u) list;
        int iB2 = q0.b(this.f8797b);
        if (iB2 == 2) {
            int iD2 = this.f8796a.D();
            Z(iD2);
            int iE2 = this.f8796a.e() + iD2;
            do {
                c0823u.h(this.f8796a.t());
            } while (this.f8796a.e() < iE2);
            return;
        }
        if (iB2 != 5) {
            throw InvalidProtocolBufferException.e();
        }
        do {
            c0823u.h(this.f8796a.t());
            if (this.f8796a.f()) {
                return;
            } else {
                iC2 = this.f8796a.C();
            }
        } while (iC2 == this.f8797b);
        this.f8799d = iC2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.datastore.preferences.protobuf.e0
    @Deprecated
    public <T> void J(List<T> list, f0<T> f0Var, C0817n c0817n) throws IOException {
        int iC;
        if (q0.b(this.f8797b) != 3) {
            throw InvalidProtocolBufferException.e();
        }
        int i5 = this.f8797b;
        do {
            list.add(U(f0Var, c0817n));
            if (this.f8796a.f() || this.f8799d != 0) {
                return;
            } else {
                iC = this.f8796a.C();
            }
        } while (iC == i5);
        this.f8799d = iC;
    }

    @Override // androidx.datastore.preferences.protobuf.e0
    public boolean K() throws IOException {
        int i5;
        if (this.f8796a.f() || (i5 = this.f8797b) == this.f8798c) {
            return false;
        }
        return this.f8796a.F(i5);
    }

    @Override // androidx.datastore.preferences.protobuf.e0
    public int L() throws IOException {
        Y(5);
        return this.f8796a.w();
    }

    @Override // androidx.datastore.preferences.protobuf.e0
    public void M(List<AbstractC0810g> list) throws IOException {
        int iC;
        if (q0.b(this.f8797b) != 2) {
            throw InvalidProtocolBufferException.e();
        }
        do {
            list.add(o());
            if (this.f8796a.f()) {
                return;
            } else {
                iC = this.f8796a.C();
            }
        } while (iC == this.f8797b);
        this.f8799d = iC;
    }

    @Override // androidx.datastore.preferences.protobuf.e0
    public void N(List<Double> list) throws IOException {
        int iC;
        int iC2;
        if (!(list instanceof C0814k)) {
            int iB = q0.b(this.f8797b);
            if (iB == 1) {
                do {
                    list.add(Double.valueOf(this.f8796a.p()));
                    if (this.f8796a.f()) {
                        return;
                    } else {
                        iC = this.f8796a.C();
                    }
                } while (iC == this.f8797b);
                this.f8799d = iC;
                return;
            }
            if (iB != 2) {
                throw InvalidProtocolBufferException.e();
            }
            int iD = this.f8796a.D();
            a0(iD);
            int iE = this.f8796a.e() + iD;
            do {
                list.add(Double.valueOf(this.f8796a.p()));
            } while (this.f8796a.e() < iE);
            return;
        }
        C0814k c0814k = (C0814k) list;
        int iB2 = q0.b(this.f8797b);
        if (iB2 == 1) {
            do {
                c0814k.h(this.f8796a.p());
                if (this.f8796a.f()) {
                    return;
                } else {
                    iC2 = this.f8796a.C();
                }
            } while (iC2 == this.f8797b);
            this.f8799d = iC2;
            return;
        }
        if (iB2 != 2) {
            throw InvalidProtocolBufferException.e();
        }
        int iD2 = this.f8796a.D();
        a0(iD2);
        int iE2 = this.f8796a.e() + iD2;
        do {
            c0814k.h(this.f8796a.p());
        } while (this.f8796a.e() < iE2);
    }

    @Override // androidx.datastore.preferences.protobuf.e0
    public long O() throws IOException {
        Y(0);
        return this.f8796a.v();
    }

    @Override // androidx.datastore.preferences.protobuf.e0
    public String P() throws IOException {
        Y(2);
        return this.f8796a.B();
    }

    public void W(List<String> list, boolean z4) throws IOException {
        int iC;
        int iC2;
        if (q0.b(this.f8797b) != 2) {
            throw InvalidProtocolBufferException.e();
        }
        if (!(list instanceof C) || z4) {
            do {
                list.add(z4 ? P() : F());
                if (this.f8796a.f()) {
                    return;
                } else {
                    iC = this.f8796a.C();
                }
            } while (iC == this.f8797b);
            this.f8799d = iC;
            return;
        }
        C c5 = (C) list;
        do {
            c5.I(o());
            if (this.f8796a.f()) {
                return;
            } else {
                iC2 = this.f8796a.C();
            }
        } while (iC2 == this.f8797b);
        this.f8799d = iC2;
    }

    @Override // androidx.datastore.preferences.protobuf.e0
    public long a() throws IOException {
        Y(1);
        return this.f8796a.s();
    }

    @Override // androidx.datastore.preferences.protobuf.e0
    public void b(List<Integer> list) throws IOException {
        int iC;
        int iC2;
        if (!(list instanceof C0826x)) {
            int iB = q0.b(this.f8797b);
            if (iB == 2) {
                int iD = this.f8796a.D();
                Z(iD);
                int iE = this.f8796a.e() + iD;
                do {
                    list.add(Integer.valueOf(this.f8796a.w()));
                } while (this.f8796a.e() < iE);
                return;
            }
            if (iB != 5) {
                throw InvalidProtocolBufferException.e();
            }
            do {
                list.add(Integer.valueOf(this.f8796a.w()));
                if (this.f8796a.f()) {
                    return;
                } else {
                    iC = this.f8796a.C();
                }
            } while (iC == this.f8797b);
            this.f8799d = iC;
            return;
        }
        C0826x c0826x = (C0826x) list;
        int iB2 = q0.b(this.f8797b);
        if (iB2 == 2) {
            int iD2 = this.f8796a.D();
            Z(iD2);
            int iE2 = this.f8796a.e() + iD2;
            do {
                c0826x.h(this.f8796a.w());
            } while (this.f8796a.e() < iE2);
            return;
        }
        if (iB2 != 5) {
            throw InvalidProtocolBufferException.e();
        }
        do {
            c0826x.h(this.f8796a.w());
            if (this.f8796a.f()) {
                return;
            } else {
                iC2 = this.f8796a.C();
            }
        } while (iC2 == this.f8797b);
        this.f8799d = iC2;
    }

    @Override // androidx.datastore.preferences.protobuf.e0
    public void c(List<Long> list) throws IOException {
        int iC;
        int iC2;
        if (!(list instanceof G)) {
            int iB = q0.b(this.f8797b);
            if (iB == 0) {
                do {
                    list.add(Long.valueOf(this.f8796a.z()));
                    if (this.f8796a.f()) {
                        return;
                    } else {
                        iC = this.f8796a.C();
                    }
                } while (iC == this.f8797b);
                this.f8799d = iC;
                return;
            }
            if (iB != 2) {
                throw InvalidProtocolBufferException.e();
            }
            int iE = this.f8796a.e() + this.f8796a.D();
            do {
                list.add(Long.valueOf(this.f8796a.z()));
            } while (this.f8796a.e() < iE);
            X(iE);
            return;
        }
        G g5 = (G) list;
        int iB2 = q0.b(this.f8797b);
        if (iB2 == 0) {
            do {
                g5.i(this.f8796a.z());
                if (this.f8796a.f()) {
                    return;
                } else {
                    iC2 = this.f8796a.C();
                }
            } while (iC2 == this.f8797b);
            this.f8799d = iC2;
            return;
        }
        if (iB2 != 2) {
            throw InvalidProtocolBufferException.e();
        }
        int iE2 = this.f8796a.e() + this.f8796a.D();
        do {
            g5.i(this.f8796a.z());
        } while (this.f8796a.e() < iE2);
        X(iE2);
    }

    @Override // androidx.datastore.preferences.protobuf.e0
    public boolean d() throws IOException {
        Y(0);
        return this.f8796a.n();
    }

    @Override // androidx.datastore.preferences.protobuf.e0
    public long e() throws IOException {
        Y(1);
        return this.f8796a.x();
    }

    @Override // androidx.datastore.preferences.protobuf.e0
    public void f(List<Long> list) throws IOException {
        int iC;
        int iC2;
        if (!(list instanceof G)) {
            int iB = q0.b(this.f8797b);
            if (iB == 0) {
                do {
                    list.add(Long.valueOf(this.f8796a.E()));
                    if (this.f8796a.f()) {
                        return;
                    } else {
                        iC = this.f8796a.C();
                    }
                } while (iC == this.f8797b);
                this.f8799d = iC;
                return;
            }
            if (iB != 2) {
                throw InvalidProtocolBufferException.e();
            }
            int iE = this.f8796a.e() + this.f8796a.D();
            do {
                list.add(Long.valueOf(this.f8796a.E()));
            } while (this.f8796a.e() < iE);
            X(iE);
            return;
        }
        G g5 = (G) list;
        int iB2 = q0.b(this.f8797b);
        if (iB2 == 0) {
            do {
                g5.i(this.f8796a.E());
                if (this.f8796a.f()) {
                    return;
                } else {
                    iC2 = this.f8796a.C();
                }
            } while (iC2 == this.f8797b);
            this.f8799d = iC2;
            return;
        }
        if (iB2 != 2) {
            throw InvalidProtocolBufferException.e();
        }
        int iE2 = this.f8796a.e() + this.f8796a.D();
        do {
            g5.i(this.f8796a.E());
        } while (this.f8796a.e() < iE2);
        X(iE2);
    }

    @Override // androidx.datastore.preferences.protobuf.e0
    public int g() throws IOException {
        Y(0);
        return this.f8796a.D();
    }

    @Override // androidx.datastore.preferences.protobuf.e0
    public void h(List<Long> list) throws IOException {
        int iC;
        int iC2;
        if (!(list instanceof G)) {
            int iB = q0.b(this.f8797b);
            if (iB == 0) {
                do {
                    list.add(Long.valueOf(this.f8796a.v()));
                    if (this.f8796a.f()) {
                        return;
                    } else {
                        iC = this.f8796a.C();
                    }
                } while (iC == this.f8797b);
                this.f8799d = iC;
                return;
            }
            if (iB != 2) {
                throw InvalidProtocolBufferException.e();
            }
            int iE = this.f8796a.e() + this.f8796a.D();
            do {
                list.add(Long.valueOf(this.f8796a.v()));
            } while (this.f8796a.e() < iE);
            X(iE);
            return;
        }
        G g5 = (G) list;
        int iB2 = q0.b(this.f8797b);
        if (iB2 == 0) {
            do {
                g5.i(this.f8796a.v());
                if (this.f8796a.f()) {
                    return;
                } else {
                    iC2 = this.f8796a.C();
                }
            } while (iC2 == this.f8797b);
            this.f8799d = iC2;
            return;
        }
        if (iB2 != 2) {
            throw InvalidProtocolBufferException.e();
        }
        int iE2 = this.f8796a.e() + this.f8796a.D();
        do {
            g5.i(this.f8796a.v());
        } while (this.f8796a.e() < iE2);
        X(iE2);
    }

    @Override // androidx.datastore.preferences.protobuf.e0
    public <T> void i(T t5, f0<T> f0Var, C0817n c0817n) throws IOException {
        Y(2);
        S(t5, f0Var, c0817n);
    }

    @Override // androidx.datastore.preferences.protobuf.e0
    public void j(List<Integer> list) throws IOException {
        int iC;
        int iC2;
        if (!(list instanceof C0826x)) {
            int iB = q0.b(this.f8797b);
            if (iB == 0) {
                do {
                    list.add(Integer.valueOf(this.f8796a.q()));
                    if (this.f8796a.f()) {
                        return;
                    } else {
                        iC = this.f8796a.C();
                    }
                } while (iC == this.f8797b);
                this.f8799d = iC;
                return;
            }
            if (iB != 2) {
                throw InvalidProtocolBufferException.e();
            }
            int iE = this.f8796a.e() + this.f8796a.D();
            do {
                list.add(Integer.valueOf(this.f8796a.q()));
            } while (this.f8796a.e() < iE);
            X(iE);
            return;
        }
        C0826x c0826x = (C0826x) list;
        int iB2 = q0.b(this.f8797b);
        if (iB2 == 0) {
            do {
                c0826x.h(this.f8796a.q());
                if (this.f8796a.f()) {
                    return;
                } else {
                    iC2 = this.f8796a.C();
                }
            } while (iC2 == this.f8797b);
            this.f8799d = iC2;
            return;
        }
        if (iB2 != 2) {
            throw InvalidProtocolBufferException.e();
        }
        int iE2 = this.f8796a.e() + this.f8796a.D();
        do {
            c0826x.h(this.f8796a.q());
        } while (this.f8796a.e() < iE2);
        X(iE2);
    }

    @Override // androidx.datastore.preferences.protobuf.e0
    public int k() throws IOException {
        Y(0);
        return this.f8796a.q();
    }

    @Override // androidx.datastore.preferences.protobuf.e0
    public int l() throws IOException {
        Y(0);
        return this.f8796a.y();
    }

    @Override // androidx.datastore.preferences.protobuf.e0
    public void m(List<Boolean> list) throws IOException {
        int iC;
        int iC2;
        if (!(list instanceof C0808e)) {
            int iB = q0.b(this.f8797b);
            if (iB == 0) {
                do {
                    list.add(Boolean.valueOf(this.f8796a.n()));
                    if (this.f8796a.f()) {
                        return;
                    } else {
                        iC = this.f8796a.C();
                    }
                } while (iC == this.f8797b);
                this.f8799d = iC;
                return;
            }
            if (iB != 2) {
                throw InvalidProtocolBufferException.e();
            }
            int iE = this.f8796a.e() + this.f8796a.D();
            do {
                list.add(Boolean.valueOf(this.f8796a.n()));
            } while (this.f8796a.e() < iE);
            X(iE);
            return;
        }
        C0808e c0808e = (C0808e) list;
        int iB2 = q0.b(this.f8797b);
        if (iB2 == 0) {
            do {
                c0808e.i(this.f8796a.n());
                if (this.f8796a.f()) {
                    return;
                } else {
                    iC2 = this.f8796a.C();
                }
            } while (iC2 == this.f8797b);
            this.f8799d = iC2;
            return;
        }
        if (iB2 != 2) {
            throw InvalidProtocolBufferException.e();
        }
        int iE2 = this.f8796a.e() + this.f8796a.D();
        do {
            c0808e.i(this.f8796a.n());
        } while (this.f8796a.e() < iE2);
        X(iE2);
    }

    @Override // androidx.datastore.preferences.protobuf.e0
    public void n(List<String> list) throws IOException {
        W(list, true);
    }

    @Override // androidx.datastore.preferences.protobuf.e0
    public AbstractC0810g o() throws IOException {
        Y(2);
        return this.f8796a.o();
    }

    @Override // androidx.datastore.preferences.protobuf.e0
    public int p() throws IOException {
        Y(0);
        return this.f8796a.u();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.datastore.preferences.protobuf.e0
    public <T> void q(List<T> list, f0<T> f0Var, C0817n c0817n) throws IOException {
        int iC;
        if (q0.b(this.f8797b) != 2) {
            throw InvalidProtocolBufferException.e();
        }
        int i5 = this.f8797b;
        do {
            list.add(V(f0Var, c0817n));
            if (this.f8796a.f() || this.f8799d != 0) {
                return;
            } else {
                iC = this.f8796a.C();
            }
        } while (iC == i5);
        this.f8799d = iC;
    }

    @Override // androidx.datastore.preferences.protobuf.e0
    public void r(List<Long> list) throws IOException {
        int iC;
        int iC2;
        if (!(list instanceof G)) {
            int iB = q0.b(this.f8797b);
            if (iB == 1) {
                do {
                    list.add(Long.valueOf(this.f8796a.s()));
                    if (this.f8796a.f()) {
                        return;
                    } else {
                        iC = this.f8796a.C();
                    }
                } while (iC == this.f8797b);
                this.f8799d = iC;
                return;
            }
            if (iB != 2) {
                throw InvalidProtocolBufferException.e();
            }
            int iD = this.f8796a.D();
            a0(iD);
            int iE = this.f8796a.e() + iD;
            do {
                list.add(Long.valueOf(this.f8796a.s()));
            } while (this.f8796a.e() < iE);
            return;
        }
        G g5 = (G) list;
        int iB2 = q0.b(this.f8797b);
        if (iB2 == 1) {
            do {
                g5.i(this.f8796a.s());
                if (this.f8796a.f()) {
                    return;
                } else {
                    iC2 = this.f8796a.C();
                }
            } while (iC2 == this.f8797b);
            this.f8799d = iC2;
            return;
        }
        if (iB2 != 2) {
            throw InvalidProtocolBufferException.e();
        }
        int iD2 = this.f8796a.D();
        a0(iD2);
        int iE2 = this.f8796a.e() + iD2;
        do {
            g5.i(this.f8796a.s());
        } while (this.f8796a.e() < iE2);
    }

    @Override // androidx.datastore.preferences.protobuf.e0
    public double readDouble() throws IOException {
        Y(1);
        return this.f8796a.p();
    }

    @Override // androidx.datastore.preferences.protobuf.e0
    public float readFloat() throws IOException {
        Y(5);
        return this.f8796a.t();
    }

    @Override // androidx.datastore.preferences.protobuf.e0
    public int s() {
        return this.f8797b;
    }

    @Override // androidx.datastore.preferences.protobuf.e0
    public void t(List<Integer> list) throws IOException {
        int iC;
        int iC2;
        if (!(list instanceof C0826x)) {
            int iB = q0.b(this.f8797b);
            if (iB == 0) {
                do {
                    list.add(Integer.valueOf(this.f8796a.y()));
                    if (this.f8796a.f()) {
                        return;
                    } else {
                        iC = this.f8796a.C();
                    }
                } while (iC == this.f8797b);
                this.f8799d = iC;
                return;
            }
            if (iB != 2) {
                throw InvalidProtocolBufferException.e();
            }
            int iE = this.f8796a.e() + this.f8796a.D();
            do {
                list.add(Integer.valueOf(this.f8796a.y()));
            } while (this.f8796a.e() < iE);
            X(iE);
            return;
        }
        C0826x c0826x = (C0826x) list;
        int iB2 = q0.b(this.f8797b);
        if (iB2 == 0) {
            do {
                c0826x.h(this.f8796a.y());
                if (this.f8796a.f()) {
                    return;
                } else {
                    iC2 = this.f8796a.C();
                }
            } while (iC2 == this.f8797b);
            this.f8799d = iC2;
            return;
        }
        if (iB2 != 2) {
            throw InvalidProtocolBufferException.e();
        }
        int iE2 = this.f8796a.e() + this.f8796a.D();
        do {
            c0826x.h(this.f8796a.y());
        } while (this.f8796a.e() < iE2);
        X(iE2);
    }

    @Override // androidx.datastore.preferences.protobuf.e0
    public long u() throws IOException {
        Y(0);
        return this.f8796a.E();
    }

    @Override // androidx.datastore.preferences.protobuf.e0
    public <T> T v(Class<T> cls, C0817n c0817n) throws IOException {
        Y(2);
        return (T) V(b0.a().c(cls), c0817n);
    }

    @Override // androidx.datastore.preferences.protobuf.e0
    public void w(List<Integer> list) throws IOException {
        int iC;
        int iC2;
        if (!(list instanceof C0826x)) {
            int iB = q0.b(this.f8797b);
            if (iB == 0) {
                do {
                    list.add(Integer.valueOf(this.f8796a.D()));
                    if (this.f8796a.f()) {
                        return;
                    } else {
                        iC = this.f8796a.C();
                    }
                } while (iC == this.f8797b);
                this.f8799d = iC;
                return;
            }
            if (iB != 2) {
                throw InvalidProtocolBufferException.e();
            }
            int iE = this.f8796a.e() + this.f8796a.D();
            do {
                list.add(Integer.valueOf(this.f8796a.D()));
            } while (this.f8796a.e() < iE);
            X(iE);
            return;
        }
        C0826x c0826x = (C0826x) list;
        int iB2 = q0.b(this.f8797b);
        if (iB2 == 0) {
            do {
                c0826x.h(this.f8796a.D());
                if (this.f8796a.f()) {
                    return;
                } else {
                    iC2 = this.f8796a.C();
                }
            } while (iC2 == this.f8797b);
            this.f8799d = iC2;
            return;
        }
        if (iB2 != 2) {
            throw InvalidProtocolBufferException.e();
        }
        int iE2 = this.f8796a.e() + this.f8796a.D();
        do {
            c0826x.h(this.f8796a.D());
        } while (this.f8796a.e() < iE2);
        X(iE2);
    }

    @Override // androidx.datastore.preferences.protobuf.e0
    public int x() throws IOException {
        Y(5);
        return this.f8796a.r();
    }

    @Override // androidx.datastore.preferences.protobuf.e0
    @Deprecated
    public <T> T y(Class<T> cls, C0817n c0817n) throws IOException {
        Y(3);
        return (T) U(b0.a().c(cls), c0817n);
    }

    @Override // androidx.datastore.preferences.protobuf.e0
    public void z(List<Long> list) throws IOException {
        int iC;
        int iC2;
        if (!(list instanceof G)) {
            int iB = q0.b(this.f8797b);
            if (iB == 1) {
                do {
                    list.add(Long.valueOf(this.f8796a.x()));
                    if (this.f8796a.f()) {
                        return;
                    } else {
                        iC = this.f8796a.C();
                    }
                } while (iC == this.f8797b);
                this.f8799d = iC;
                return;
            }
            if (iB != 2) {
                throw InvalidProtocolBufferException.e();
            }
            int iD = this.f8796a.D();
            a0(iD);
            int iE = this.f8796a.e() + iD;
            do {
                list.add(Long.valueOf(this.f8796a.x()));
            } while (this.f8796a.e() < iE);
            return;
        }
        G g5 = (G) list;
        int iB2 = q0.b(this.f8797b);
        if (iB2 == 1) {
            do {
                g5.i(this.f8796a.x());
                if (this.f8796a.f()) {
                    return;
                } else {
                    iC2 = this.f8796a.C();
                }
            } while (iC2 == this.f8797b);
            this.f8799d = iC2;
            return;
        }
        if (iB2 != 2) {
            throw InvalidProtocolBufferException.e();
        }
        int iD2 = this.f8796a.D();
        a0(iD2);
        int iE2 = this.f8796a.e() + iD2;
        do {
            g5.i(this.f8796a.x());
        } while (this.f8796a.e() < iE2);
    }
}
