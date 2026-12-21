package androidx.datastore.preferences.protobuf;

import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CodedInputStreamReader.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class C2285i implements e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AbstractC2284h f18148a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f18149b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f18150c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f18151d = 0;

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.i$a */
    /* JADX INFO: compiled from: CodedInputStreamReader.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f18152a;

        static {
            int[] iArr = new int[q0.b.values().length];
            f18152a = iArr;
            try {
                iArr[q0.b.f18234j.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f18152a[q0.b.f18238n.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f18152a[q0.b.f18227c.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f18152a[q0.b.f18240p.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f18152a[q0.b.f18233i.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f18152a[q0.b.f18232h.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f18152a[q0.b.f18228d.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f18152a[q0.b.f18231g.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f18152a[q0.b.f18229e.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f18152a[q0.b.f18237m.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f18152a[q0.b.f18241q.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f18152a[q0.b.f18242r.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f18152a[q0.b.f18243s.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f18152a[q0.b.f18244t.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f18152a[q0.b.f18235k.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f18152a[q0.b.f18239o.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f18152a[q0.b.f18230f.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
        }
    }

    private C2285i(AbstractC2284h abstractC2284h) {
        AbstractC2284h abstractC2284h2 = (AbstractC2284h) C2300y.b(abstractC2284h, "input");
        this.f18148a = abstractC2284h2;
        abstractC2284h2.f18126d = this;
    }

    public static C2285i Q(AbstractC2284h abstractC2284h) {
        C2285i c2285i = abstractC2284h.f18126d;
        return c2285i != null ? c2285i : new C2285i(abstractC2284h);
    }

    private <T> void R(T t10, f0<T> f0Var, C2290n c2290n) throws IOException {
        int i10 = this.f18150c;
        this.f18150c = q0.c(q0.a(this.f18149b), 4);
        try {
            f0Var.b(t10, this, c2290n);
            if (this.f18149b != this.f18150c) {
                throw InvalidProtocolBufferException.h();
            }
            this.f18150c = i10;
        } catch (Throwable th) {
            this.f18150c = i10;
            throw th;
        }
    }

    private <T> void S(T t10, f0<T> f0Var, C2290n c2290n) throws IOException {
        int iD = this.f18148a.D();
        AbstractC2284h abstractC2284h = this.f18148a;
        if (abstractC2284h.f18123a >= abstractC2284h.f18124b) {
            throw InvalidProtocolBufferException.i();
        }
        int iM = abstractC2284h.m(iD);
        this.f18148a.f18123a++;
        f0Var.b(t10, this, c2290n);
        this.f18148a.a(0);
        AbstractC2284h abstractC2284h2 = this.f18148a;
        abstractC2284h2.f18123a--;
        abstractC2284h2.l(iM);
    }

    private Object T(q0.b bVar, Class<?> cls, C2290n c2290n) throws IOException {
        switch (a.f18152a[bVar.ordinal()]) {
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
            case p314y0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                return Long.valueOf(a());
            case p314y0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                return Float.valueOf(readFloat());
            case p314y0.e.BYTES_FIELD_NUMBER /* 8 */:
                return Integer.valueOf(p());
            case 9:
                return Long.valueOf(O());
            case 10:
                return v(cls, c2290n);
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

    private <T> T U(f0<T> f0Var, C2290n c2290n) throws IOException {
        T tF = f0Var.f();
        R(tF, f0Var, c2290n);
        f0Var.c(tF);
        return tF;
    }

    private <T> T V(f0<T> f0Var, C2290n c2290n) throws IOException {
        T tF = f0Var.f();
        S(tF, f0Var, c2290n);
        f0Var.c(tF);
        return tF;
    }

    private void X(int i10) throws IOException {
        if (this.f18148a.e() != i10) {
            throw InvalidProtocolBufferException.m();
        }
    }

    private void Y(int i10) throws IOException {
        if (q0.b(this.f18149b) != i10) {
            throw InvalidProtocolBufferException.e();
        }
    }

    private void Z(int i10) throws IOException {
        if ((i10 & 3) != 0) {
            throw InvalidProtocolBufferException.h();
        }
    }

    private void a0(int i10) throws IOException {
        if ((i10 & 7) != 0) {
            throw InvalidProtocolBufferException.h();
        }
    }

    @Override // androidx.datastore.preferences.protobuf.e0
    public void A(List<Integer> list) throws IOException {
        int iC;
        int iC2;
        if (!(list instanceof C2299x)) {
            int iB = q0.b(this.f18149b);
            if (iB == 0) {
                do {
                    list.add(Integer.valueOf(this.f18148a.u()));
                    if (this.f18148a.f()) {
                        return;
                    } else {
                        iC = this.f18148a.C();
                    }
                } while (iC == this.f18149b);
                this.f18151d = iC;
                return;
            }
            if (iB != 2) {
                throw InvalidProtocolBufferException.e();
            }
            int iE = this.f18148a.e() + this.f18148a.D();
            do {
                list.add(Integer.valueOf(this.f18148a.u()));
            } while (this.f18148a.e() < iE);
            X(iE);
            return;
        }
        C2299x c2299x = (C2299x) list;
        int iB2 = q0.b(this.f18149b);
        if (iB2 == 0) {
            do {
                c2299x.h(this.f18148a.u());
                if (this.f18148a.f()) {
                    return;
                } else {
                    iC2 = this.f18148a.C();
                }
            } while (iC2 == this.f18149b);
            this.f18151d = iC2;
            return;
        }
        if (iB2 != 2) {
            throw InvalidProtocolBufferException.e();
        }
        int iE2 = this.f18148a.e() + this.f18148a.D();
        do {
            c2299x.h(this.f18148a.u());
        } while (this.f18148a.e() < iE2);
        X(iE2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.datastore.preferences.protobuf.e0
    public <K, V> void B(Map<K, V> map, I.a<K, V> aVar, C2290n c2290n) throws IOException {
        Y(2);
        int iM = this.f18148a.m(this.f18148a.D());
        Object objT = aVar.f18051b;
        Object objT2 = aVar.f18053d;
        while (true) {
            try {
                int iG = G();
                if (iG == Integer.MAX_VALUE || this.f18148a.f()) {
                    break;
                }
                if (iG == 1) {
                    objT = T(aVar.f18050a, null, null);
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
                    objT2 = T(aVar.f18052c, aVar.f18053d.getClass(), c2290n);
                }
            } catch (Throwable th) {
                this.f18148a.l(iM);
                throw th;
            }
        }
        map.put(objT, objT2);
        this.f18148a.l(iM);
    }

    @Override // androidx.datastore.preferences.protobuf.e0
    public <T> void C(T t10, f0<T> f0Var, C2290n c2290n) throws IOException {
        Y(3);
        R(t10, f0Var, c2290n);
    }

    @Override // androidx.datastore.preferences.protobuf.e0
    public void D(List<Integer> list) throws IOException {
        int iC;
        int iC2;
        if (!(list instanceof C2299x)) {
            int iB = q0.b(this.f18149b);
            if (iB == 2) {
                int iD = this.f18148a.D();
                Z(iD);
                int iE = this.f18148a.e() + iD;
                do {
                    list.add(Integer.valueOf(this.f18148a.r()));
                } while (this.f18148a.e() < iE);
                return;
            }
            if (iB != 5) {
                throw InvalidProtocolBufferException.e();
            }
            do {
                list.add(Integer.valueOf(this.f18148a.r()));
                if (this.f18148a.f()) {
                    return;
                } else {
                    iC = this.f18148a.C();
                }
            } while (iC == this.f18149b);
            this.f18151d = iC;
            return;
        }
        C2299x c2299x = (C2299x) list;
        int iB2 = q0.b(this.f18149b);
        if (iB2 == 2) {
            int iD2 = this.f18148a.D();
            Z(iD2);
            int iE2 = this.f18148a.e() + iD2;
            do {
                c2299x.h(this.f18148a.r());
            } while (this.f18148a.e() < iE2);
            return;
        }
        if (iB2 != 5) {
            throw InvalidProtocolBufferException.e();
        }
        do {
            c2299x.h(this.f18148a.r());
            if (this.f18148a.f()) {
                return;
            } else {
                iC2 = this.f18148a.C();
            }
        } while (iC2 == this.f18149b);
        this.f18151d = iC2;
    }

    @Override // androidx.datastore.preferences.protobuf.e0
    public long E() throws IOException {
        Y(0);
        return this.f18148a.z();
    }

    @Override // androidx.datastore.preferences.protobuf.e0
    public String F() throws IOException {
        Y(2);
        return this.f18148a.A();
    }

    @Override // androidx.datastore.preferences.protobuf.e0
    public int G() throws IOException {
        int i10 = this.f18151d;
        if (i10 != 0) {
            this.f18149b = i10;
            this.f18151d = 0;
        } else {
            this.f18149b = this.f18148a.C();
        }
        int i11 = this.f18149b;
        if (i11 == 0 || i11 == this.f18150c) {
            return Integer.MAX_VALUE;
        }
        return q0.a(i11);
    }

    @Override // androidx.datastore.preferences.protobuf.e0
    public void H(List<String> list) throws IOException {
        W(list, false);
    }

    @Override // androidx.datastore.preferences.protobuf.e0
    public void I(List<Float> list) throws IOException {
        int iC;
        int iC2;
        if (!(list instanceof C2296u)) {
            int iB = q0.b(this.f18149b);
            if (iB == 2) {
                int iD = this.f18148a.D();
                Z(iD);
                int iE = this.f18148a.e() + iD;
                do {
                    list.add(Float.valueOf(this.f18148a.t()));
                } while (this.f18148a.e() < iE);
                return;
            }
            if (iB != 5) {
                throw InvalidProtocolBufferException.e();
            }
            do {
                list.add(Float.valueOf(this.f18148a.t()));
                if (this.f18148a.f()) {
                    return;
                } else {
                    iC = this.f18148a.C();
                }
            } while (iC == this.f18149b);
            this.f18151d = iC;
            return;
        }
        C2296u c2296u = (C2296u) list;
        int iB2 = q0.b(this.f18149b);
        if (iB2 == 2) {
            int iD2 = this.f18148a.D();
            Z(iD2);
            int iE2 = this.f18148a.e() + iD2;
            do {
                c2296u.h(this.f18148a.t());
            } while (this.f18148a.e() < iE2);
            return;
        }
        if (iB2 != 5) {
            throw InvalidProtocolBufferException.e();
        }
        do {
            c2296u.h(this.f18148a.t());
            if (this.f18148a.f()) {
                return;
            } else {
                iC2 = this.f18148a.C();
            }
        } while (iC2 == this.f18149b);
        this.f18151d = iC2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.datastore.preferences.protobuf.e0
    @Deprecated
    public <T> void J(List<T> list, f0<T> f0Var, C2290n c2290n) throws IOException {
        int iC;
        if (q0.b(this.f18149b) != 3) {
            throw InvalidProtocolBufferException.e();
        }
        int i10 = this.f18149b;
        do {
            list.add(U(f0Var, c2290n));
            if (this.f18148a.f() || this.f18151d != 0) {
                return;
            } else {
                iC = this.f18148a.C();
            }
        } while (iC == i10);
        this.f18151d = iC;
    }

    @Override // androidx.datastore.preferences.protobuf.e0
    public boolean K() throws IOException {
        int i10;
        if (this.f18148a.f() || (i10 = this.f18149b) == this.f18150c) {
            return false;
        }
        return this.f18148a.F(i10);
    }

    @Override // androidx.datastore.preferences.protobuf.e0
    public int L() throws IOException {
        Y(5);
        return this.f18148a.w();
    }

    @Override // androidx.datastore.preferences.protobuf.e0
    public void M(List<AbstractC2283g> list) throws IOException {
        int iC;
        if (q0.b(this.f18149b) != 2) {
            throw InvalidProtocolBufferException.e();
        }
        do {
            list.add(o());
            if (this.f18148a.f()) {
                return;
            } else {
                iC = this.f18148a.C();
            }
        } while (iC == this.f18149b);
        this.f18151d = iC;
    }

    @Override // androidx.datastore.preferences.protobuf.e0
    public void N(List<Double> list) throws IOException {
        int iC;
        int iC2;
        if (!(list instanceof C2287k)) {
            int iB = q0.b(this.f18149b);
            if (iB == 1) {
                do {
                    list.add(Double.valueOf(this.f18148a.p()));
                    if (this.f18148a.f()) {
                        return;
                    } else {
                        iC = this.f18148a.C();
                    }
                } while (iC == this.f18149b);
                this.f18151d = iC;
                return;
            }
            if (iB != 2) {
                throw InvalidProtocolBufferException.e();
            }
            int iD = this.f18148a.D();
            a0(iD);
            int iE = this.f18148a.e() + iD;
            do {
                list.add(Double.valueOf(this.f18148a.p()));
            } while (this.f18148a.e() < iE);
            return;
        }
        C2287k c2287k = (C2287k) list;
        int iB2 = q0.b(this.f18149b);
        if (iB2 == 1) {
            do {
                c2287k.h(this.f18148a.p());
                if (this.f18148a.f()) {
                    return;
                } else {
                    iC2 = this.f18148a.C();
                }
            } while (iC2 == this.f18149b);
            this.f18151d = iC2;
            return;
        }
        if (iB2 != 2) {
            throw InvalidProtocolBufferException.e();
        }
        int iD2 = this.f18148a.D();
        a0(iD2);
        int iE2 = this.f18148a.e() + iD2;
        do {
            c2287k.h(this.f18148a.p());
        } while (this.f18148a.e() < iE2);
    }

    @Override // androidx.datastore.preferences.protobuf.e0
    public long O() throws IOException {
        Y(0);
        return this.f18148a.v();
    }

    @Override // androidx.datastore.preferences.protobuf.e0
    public String P() throws IOException {
        Y(2);
        return this.f18148a.B();
    }

    public void W(List<String> list, boolean z10) throws IOException {
        int iC;
        int iC2;
        if (q0.b(this.f18149b) != 2) {
            throw InvalidProtocolBufferException.e();
        }
        if (!(list instanceof C) || z10) {
            do {
                list.add(z10 ? P() : F());
                if (this.f18148a.f()) {
                    return;
                } else {
                    iC = this.f18148a.C();
                }
            } while (iC == this.f18149b);
            this.f18151d = iC;
            return;
        }
        C c10 = (C) list;
        do {
            c10.G(o());
            if (this.f18148a.f()) {
                return;
            } else {
                iC2 = this.f18148a.C();
            }
        } while (iC2 == this.f18149b);
        this.f18151d = iC2;
    }

    @Override // androidx.datastore.preferences.protobuf.e0
    public long a() throws IOException {
        Y(1);
        return this.f18148a.s();
    }

    @Override // androidx.datastore.preferences.protobuf.e0
    public void b(List<Integer> list) throws IOException {
        int iC;
        int iC2;
        if (!(list instanceof C2299x)) {
            int iB = q0.b(this.f18149b);
            if (iB == 2) {
                int iD = this.f18148a.D();
                Z(iD);
                int iE = this.f18148a.e() + iD;
                do {
                    list.add(Integer.valueOf(this.f18148a.w()));
                } while (this.f18148a.e() < iE);
                return;
            }
            if (iB != 5) {
                throw InvalidProtocolBufferException.e();
            }
            do {
                list.add(Integer.valueOf(this.f18148a.w()));
                if (this.f18148a.f()) {
                    return;
                } else {
                    iC = this.f18148a.C();
                }
            } while (iC == this.f18149b);
            this.f18151d = iC;
            return;
        }
        C2299x c2299x = (C2299x) list;
        int iB2 = q0.b(this.f18149b);
        if (iB2 == 2) {
            int iD2 = this.f18148a.D();
            Z(iD2);
            int iE2 = this.f18148a.e() + iD2;
            do {
                c2299x.h(this.f18148a.w());
            } while (this.f18148a.e() < iE2);
            return;
        }
        if (iB2 != 5) {
            throw InvalidProtocolBufferException.e();
        }
        do {
            c2299x.h(this.f18148a.w());
            if (this.f18148a.f()) {
                return;
            } else {
                iC2 = this.f18148a.C();
            }
        } while (iC2 == this.f18149b);
        this.f18151d = iC2;
    }

    @Override // androidx.datastore.preferences.protobuf.e0
    public void c(List<Long> list) throws IOException {
        int iC;
        int iC2;
        if (!(list instanceof G)) {
            int iB = q0.b(this.f18149b);
            if (iB == 0) {
                do {
                    list.add(Long.valueOf(this.f18148a.z()));
                    if (this.f18148a.f()) {
                        return;
                    } else {
                        iC = this.f18148a.C();
                    }
                } while (iC == this.f18149b);
                this.f18151d = iC;
                return;
            }
            if (iB != 2) {
                throw InvalidProtocolBufferException.e();
            }
            int iE = this.f18148a.e() + this.f18148a.D();
            do {
                list.add(Long.valueOf(this.f18148a.z()));
            } while (this.f18148a.e() < iE);
            X(iE);
            return;
        }
        G g10 = (G) list;
        int iB2 = q0.b(this.f18149b);
        if (iB2 == 0) {
            do {
                g10.i(this.f18148a.z());
                if (this.f18148a.f()) {
                    return;
                } else {
                    iC2 = this.f18148a.C();
                }
            } while (iC2 == this.f18149b);
            this.f18151d = iC2;
            return;
        }
        if (iB2 != 2) {
            throw InvalidProtocolBufferException.e();
        }
        int iE2 = this.f18148a.e() + this.f18148a.D();
        do {
            g10.i(this.f18148a.z());
        } while (this.f18148a.e() < iE2);
        X(iE2);
    }

    @Override // androidx.datastore.preferences.protobuf.e0
    public boolean d() throws IOException {
        Y(0);
        return this.f18148a.n();
    }

    @Override // androidx.datastore.preferences.protobuf.e0
    public long e() throws IOException {
        Y(1);
        return this.f18148a.x();
    }

    @Override // androidx.datastore.preferences.protobuf.e0
    public void f(List<Long> list) throws IOException {
        int iC;
        int iC2;
        if (!(list instanceof G)) {
            int iB = q0.b(this.f18149b);
            if (iB == 0) {
                do {
                    list.add(Long.valueOf(this.f18148a.E()));
                    if (this.f18148a.f()) {
                        return;
                    } else {
                        iC = this.f18148a.C();
                    }
                } while (iC == this.f18149b);
                this.f18151d = iC;
                return;
            }
            if (iB != 2) {
                throw InvalidProtocolBufferException.e();
            }
            int iE = this.f18148a.e() + this.f18148a.D();
            do {
                list.add(Long.valueOf(this.f18148a.E()));
            } while (this.f18148a.e() < iE);
            X(iE);
            return;
        }
        G g10 = (G) list;
        int iB2 = q0.b(this.f18149b);
        if (iB2 == 0) {
            do {
                g10.i(this.f18148a.E());
                if (this.f18148a.f()) {
                    return;
                } else {
                    iC2 = this.f18148a.C();
                }
            } while (iC2 == this.f18149b);
            this.f18151d = iC2;
            return;
        }
        if (iB2 != 2) {
            throw InvalidProtocolBufferException.e();
        }
        int iE2 = this.f18148a.e() + this.f18148a.D();
        do {
            g10.i(this.f18148a.E());
        } while (this.f18148a.e() < iE2);
        X(iE2);
    }

    @Override // androidx.datastore.preferences.protobuf.e0
    public int g() throws IOException {
        Y(0);
        return this.f18148a.D();
    }

    @Override // androidx.datastore.preferences.protobuf.e0
    public void h(List<Long> list) throws IOException {
        int iC;
        int iC2;
        if (!(list instanceof G)) {
            int iB = q0.b(this.f18149b);
            if (iB == 0) {
                do {
                    list.add(Long.valueOf(this.f18148a.v()));
                    if (this.f18148a.f()) {
                        return;
                    } else {
                        iC = this.f18148a.C();
                    }
                } while (iC == this.f18149b);
                this.f18151d = iC;
                return;
            }
            if (iB != 2) {
                throw InvalidProtocolBufferException.e();
            }
            int iE = this.f18148a.e() + this.f18148a.D();
            do {
                list.add(Long.valueOf(this.f18148a.v()));
            } while (this.f18148a.e() < iE);
            X(iE);
            return;
        }
        G g10 = (G) list;
        int iB2 = q0.b(this.f18149b);
        if (iB2 == 0) {
            do {
                g10.i(this.f18148a.v());
                if (this.f18148a.f()) {
                    return;
                } else {
                    iC2 = this.f18148a.C();
                }
            } while (iC2 == this.f18149b);
            this.f18151d = iC2;
            return;
        }
        if (iB2 != 2) {
            throw InvalidProtocolBufferException.e();
        }
        int iE2 = this.f18148a.e() + this.f18148a.D();
        do {
            g10.i(this.f18148a.v());
        } while (this.f18148a.e() < iE2);
        X(iE2);
    }

    @Override // androidx.datastore.preferences.protobuf.e0
    public <T> void i(T t10, f0<T> f0Var, C2290n c2290n) throws IOException {
        Y(2);
        S(t10, f0Var, c2290n);
    }

    @Override // androidx.datastore.preferences.protobuf.e0
    public void j(List<Integer> list) throws IOException {
        int iC;
        int iC2;
        if (!(list instanceof C2299x)) {
            int iB = q0.b(this.f18149b);
            if (iB == 0) {
                do {
                    list.add(Integer.valueOf(this.f18148a.q()));
                    if (this.f18148a.f()) {
                        return;
                    } else {
                        iC = this.f18148a.C();
                    }
                } while (iC == this.f18149b);
                this.f18151d = iC;
                return;
            }
            if (iB != 2) {
                throw InvalidProtocolBufferException.e();
            }
            int iE = this.f18148a.e() + this.f18148a.D();
            do {
                list.add(Integer.valueOf(this.f18148a.q()));
            } while (this.f18148a.e() < iE);
            X(iE);
            return;
        }
        C2299x c2299x = (C2299x) list;
        int iB2 = q0.b(this.f18149b);
        if (iB2 == 0) {
            do {
                c2299x.h(this.f18148a.q());
                if (this.f18148a.f()) {
                    return;
                } else {
                    iC2 = this.f18148a.C();
                }
            } while (iC2 == this.f18149b);
            this.f18151d = iC2;
            return;
        }
        if (iB2 != 2) {
            throw InvalidProtocolBufferException.e();
        }
        int iE2 = this.f18148a.e() + this.f18148a.D();
        do {
            c2299x.h(this.f18148a.q());
        } while (this.f18148a.e() < iE2);
        X(iE2);
    }

    @Override // androidx.datastore.preferences.protobuf.e0
    public int k() throws IOException {
        Y(0);
        return this.f18148a.q();
    }

    @Override // androidx.datastore.preferences.protobuf.e0
    public int l() throws IOException {
        Y(0);
        return this.f18148a.y();
    }

    @Override // androidx.datastore.preferences.protobuf.e0
    public void m(List<Boolean> list) throws IOException {
        int iC;
        int iC2;
        if (!(list instanceof C2281e)) {
            int iB = q0.b(this.f18149b);
            if (iB == 0) {
                do {
                    list.add(Boolean.valueOf(this.f18148a.n()));
                    if (this.f18148a.f()) {
                        return;
                    } else {
                        iC = this.f18148a.C();
                    }
                } while (iC == this.f18149b);
                this.f18151d = iC;
                return;
            }
            if (iB != 2) {
                throw InvalidProtocolBufferException.e();
            }
            int iE = this.f18148a.e() + this.f18148a.D();
            do {
                list.add(Boolean.valueOf(this.f18148a.n()));
            } while (this.f18148a.e() < iE);
            X(iE);
            return;
        }
        C2281e c2281e = (C2281e) list;
        int iB2 = q0.b(this.f18149b);
        if (iB2 == 0) {
            do {
                c2281e.i(this.f18148a.n());
                if (this.f18148a.f()) {
                    return;
                } else {
                    iC2 = this.f18148a.C();
                }
            } while (iC2 == this.f18149b);
            this.f18151d = iC2;
            return;
        }
        if (iB2 != 2) {
            throw InvalidProtocolBufferException.e();
        }
        int iE2 = this.f18148a.e() + this.f18148a.D();
        do {
            c2281e.i(this.f18148a.n());
        } while (this.f18148a.e() < iE2);
        X(iE2);
    }

    @Override // androidx.datastore.preferences.protobuf.e0
    public void n(List<String> list) throws IOException {
        W(list, true);
    }

    @Override // androidx.datastore.preferences.protobuf.e0
    public AbstractC2283g o() throws IOException {
        Y(2);
        return this.f18148a.o();
    }

    @Override // androidx.datastore.preferences.protobuf.e0
    public int p() throws IOException {
        Y(0);
        return this.f18148a.u();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.datastore.preferences.protobuf.e0
    public <T> void q(List<T> list, f0<T> f0Var, C2290n c2290n) throws IOException {
        int iC;
        if (q0.b(this.f18149b) != 2) {
            throw InvalidProtocolBufferException.e();
        }
        int i10 = this.f18149b;
        do {
            list.add(V(f0Var, c2290n));
            if (this.f18148a.f() || this.f18151d != 0) {
                return;
            } else {
                iC = this.f18148a.C();
            }
        } while (iC == i10);
        this.f18151d = iC;
    }

    @Override // androidx.datastore.preferences.protobuf.e0
    public void r(List<Long> list) throws IOException {
        int iC;
        int iC2;
        if (!(list instanceof G)) {
            int iB = q0.b(this.f18149b);
            if (iB == 1) {
                do {
                    list.add(Long.valueOf(this.f18148a.s()));
                    if (this.f18148a.f()) {
                        return;
                    } else {
                        iC = this.f18148a.C();
                    }
                } while (iC == this.f18149b);
                this.f18151d = iC;
                return;
            }
            if (iB != 2) {
                throw InvalidProtocolBufferException.e();
            }
            int iD = this.f18148a.D();
            a0(iD);
            int iE = this.f18148a.e() + iD;
            do {
                list.add(Long.valueOf(this.f18148a.s()));
            } while (this.f18148a.e() < iE);
            return;
        }
        G g10 = (G) list;
        int iB2 = q0.b(this.f18149b);
        if (iB2 == 1) {
            do {
                g10.i(this.f18148a.s());
                if (this.f18148a.f()) {
                    return;
                } else {
                    iC2 = this.f18148a.C();
                }
            } while (iC2 == this.f18149b);
            this.f18151d = iC2;
            return;
        }
        if (iB2 != 2) {
            throw InvalidProtocolBufferException.e();
        }
        int iD2 = this.f18148a.D();
        a0(iD2);
        int iE2 = this.f18148a.e() + iD2;
        do {
            g10.i(this.f18148a.s());
        } while (this.f18148a.e() < iE2);
    }

    @Override // androidx.datastore.preferences.protobuf.e0
    public double readDouble() throws IOException {
        Y(1);
        return this.f18148a.p();
    }

    @Override // androidx.datastore.preferences.protobuf.e0
    public float readFloat() throws IOException {
        Y(5);
        return this.f18148a.t();
    }

    @Override // androidx.datastore.preferences.protobuf.e0
    public int s() {
        return this.f18149b;
    }

    @Override // androidx.datastore.preferences.protobuf.e0
    public void t(List<Integer> list) throws IOException {
        int iC;
        int iC2;
        if (!(list instanceof C2299x)) {
            int iB = q0.b(this.f18149b);
            if (iB == 0) {
                do {
                    list.add(Integer.valueOf(this.f18148a.y()));
                    if (this.f18148a.f()) {
                        return;
                    } else {
                        iC = this.f18148a.C();
                    }
                } while (iC == this.f18149b);
                this.f18151d = iC;
                return;
            }
            if (iB != 2) {
                throw InvalidProtocolBufferException.e();
            }
            int iE = this.f18148a.e() + this.f18148a.D();
            do {
                list.add(Integer.valueOf(this.f18148a.y()));
            } while (this.f18148a.e() < iE);
            X(iE);
            return;
        }
        C2299x c2299x = (C2299x) list;
        int iB2 = q0.b(this.f18149b);
        if (iB2 == 0) {
            do {
                c2299x.h(this.f18148a.y());
                if (this.f18148a.f()) {
                    return;
                } else {
                    iC2 = this.f18148a.C();
                }
            } while (iC2 == this.f18149b);
            this.f18151d = iC2;
            return;
        }
        if (iB2 != 2) {
            throw InvalidProtocolBufferException.e();
        }
        int iE2 = this.f18148a.e() + this.f18148a.D();
        do {
            c2299x.h(this.f18148a.y());
        } while (this.f18148a.e() < iE2);
        X(iE2);
    }

    @Override // androidx.datastore.preferences.protobuf.e0
    public long u() throws IOException {
        Y(0);
        return this.f18148a.E();
    }

    @Override // androidx.datastore.preferences.protobuf.e0
    public <T> T v(Class<T> cls, C2290n c2290n) throws IOException {
        Y(2);
        return (T) V(b0.a().c(cls), c2290n);
    }

    @Override // androidx.datastore.preferences.protobuf.e0
    public void w(List<Integer> list) throws IOException {
        int iC;
        int iC2;
        if (!(list instanceof C2299x)) {
            int iB = q0.b(this.f18149b);
            if (iB == 0) {
                do {
                    list.add(Integer.valueOf(this.f18148a.D()));
                    if (this.f18148a.f()) {
                        return;
                    } else {
                        iC = this.f18148a.C();
                    }
                } while (iC == this.f18149b);
                this.f18151d = iC;
                return;
            }
            if (iB != 2) {
                throw InvalidProtocolBufferException.e();
            }
            int iE = this.f18148a.e() + this.f18148a.D();
            do {
                list.add(Integer.valueOf(this.f18148a.D()));
            } while (this.f18148a.e() < iE);
            X(iE);
            return;
        }
        C2299x c2299x = (C2299x) list;
        int iB2 = q0.b(this.f18149b);
        if (iB2 == 0) {
            do {
                c2299x.h(this.f18148a.D());
                if (this.f18148a.f()) {
                    return;
                } else {
                    iC2 = this.f18148a.C();
                }
            } while (iC2 == this.f18149b);
            this.f18151d = iC2;
            return;
        }
        if (iB2 != 2) {
            throw InvalidProtocolBufferException.e();
        }
        int iE2 = this.f18148a.e() + this.f18148a.D();
        do {
            c2299x.h(this.f18148a.D());
        } while (this.f18148a.e() < iE2);
        X(iE2);
    }

    @Override // androidx.datastore.preferences.protobuf.e0
    public int x() throws IOException {
        Y(5);
        return this.f18148a.r();
    }

    @Override // androidx.datastore.preferences.protobuf.e0
    @Deprecated
    public <T> T y(Class<T> cls, C2290n c2290n) throws IOException {
        Y(3);
        return (T) U(b0.a().c(cls), c2290n);
    }

    @Override // androidx.datastore.preferences.protobuf.e0
    public void z(List<Long> list) throws IOException {
        int iC;
        int iC2;
        if (!(list instanceof G)) {
            int iB = q0.b(this.f18149b);
            if (iB == 1) {
                do {
                    list.add(Long.valueOf(this.f18148a.x()));
                    if (this.f18148a.f()) {
                        return;
                    } else {
                        iC = this.f18148a.C();
                    }
                } while (iC == this.f18149b);
                this.f18151d = iC;
                return;
            }
            if (iB != 2) {
                throw InvalidProtocolBufferException.e();
            }
            int iD = this.f18148a.D();
            a0(iD);
            int iE = this.f18148a.e() + iD;
            do {
                list.add(Long.valueOf(this.f18148a.x()));
            } while (this.f18148a.e() < iE);
            return;
        }
        G g10 = (G) list;
        int iB2 = q0.b(this.f18149b);
        if (iB2 == 1) {
            do {
                g10.i(this.f18148a.x());
                if (this.f18148a.f()) {
                    return;
                } else {
                    iC2 = this.f18148a.C();
                }
            } while (iC2 == this.f18149b);
            this.f18151d = iC2;
            return;
        }
        if (iB2 != 2) {
            throw InvalidProtocolBufferException.e();
        }
        int iD2 = this.f18148a.D();
        a0(iD2);
        int iE2 = this.f18148a.e() + iD2;
        do {
            g10.i(this.f18148a.x());
        } while (this.f18148a.e() < iE2);
    }
}
