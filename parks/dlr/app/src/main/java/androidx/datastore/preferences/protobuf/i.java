package androidx.datastore.preferences.protobuf;

import androidx.core.app.NotificationCompat;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
final class i implements f1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final h f7665a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f7666b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f7667c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f7668d = 0;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f7669a;

        static {
            int[] iArr = new int[s1.b.values().length];
            f7669a = iArr;
            try {
                iArr[s1.b.BOOL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f7669a[s1.b.BYTES.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f7669a[s1.b.DOUBLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f7669a[s1.b.ENUM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f7669a[s1.b.FIXED32.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f7669a[s1.b.FIXED64.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f7669a[s1.b.FLOAT.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f7669a[s1.b.INT32.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f7669a[s1.b.INT64.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f7669a[s1.b.MESSAGE.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f7669a[s1.b.SFIXED32.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f7669a[s1.b.SFIXED64.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f7669a[s1.b.SINT32.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f7669a[s1.b.SINT64.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f7669a[s1.b.STRING.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f7669a[s1.b.UINT32.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f7669a[s1.b.UINT64.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
        }
    }

    private i(h hVar) {
        h hVar2 = (h) z.b(hVar, "input");
        this.f7665a = hVar2;
        hVar2.f7644d = this;
    }

    public static i P(h hVar) {
        i iVar = hVar.f7644d;
        return iVar != null ? iVar : new i(hVar);
    }

    private <T> void Q(T t5, g1<T> g1Var, o oVar) throws IOException {
        int i6 = this.f7667c;
        this.f7667c = s1.c(s1.a(this.f7666b), 4);
        try {
            g1Var.f(t5, this, oVar);
            if (this.f7666b != this.f7667c) {
                throw a0.h();
            }
            this.f7667c = i6;
        } catch (Throwable th) {
            this.f7667c = i6;
            throw th;
        }
    }

    private <T> void R(T t5, g1<T> g1Var, o oVar) throws IOException {
        int iD = this.f7665a.D();
        h hVar = this.f7665a;
        if (hVar.f7641a >= hVar.f7642b) {
            throw a0.i();
        }
        int iM = hVar.m(iD);
        this.f7665a.f7641a++;
        g1Var.f(t5, this, oVar);
        this.f7665a.a(0);
        h hVar2 = this.f7665a;
        hVar2.f7641a--;
        hVar2.l(iM);
    }

    private Object S(s1.b bVar, Class<?> cls, o oVar) throws IOException {
        switch (a.f7669a[bVar.ordinal()]) {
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
            case NotificationCompat.Action.SEMANTIC_ACTION_THUMBS_DOWN /* 9 */:
                return Long.valueOf(s());
            case 10:
                return I(cls, oVar);
            case 11:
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

    private <T> T T(g1<T> g1Var, o oVar) throws IOException {
        T tNewInstance = g1Var.newInstance();
        Q(tNewInstance, g1Var, oVar);
        g1Var.c(tNewInstance);
        return tNewInstance;
    }

    private <T> T U(g1<T> g1Var, o oVar) throws IOException {
        T tNewInstance = g1Var.newInstance();
        R(tNewInstance, g1Var, oVar);
        g1Var.c(tNewInstance);
        return tNewInstance;
    }

    private void W(int i6) throws IOException {
        if (this.f7665a.e() != i6) {
            throw a0.m();
        }
    }

    private void X(int i6) throws IOException {
        if (s1.b(this.f7666b) != i6) {
            throw a0.e();
        }
    }

    private void Y(int i6) throws IOException {
        if ((i6 & 3) != 0) {
            throw a0.h();
        }
    }

    private void Z(int i6) throws IOException {
        if ((i6 & 7) != 0) {
            throw a0.h();
        }
    }

    @Override // androidx.datastore.preferences.protobuf.f1
    public int A() throws IOException {
        X(0);
        return this.f7665a.u();
    }

    @Override // androidx.datastore.preferences.protobuf.f1
    public void B(List<Long> list) throws IOException {
        int iC;
        int iC2;
        if (!(list instanceof i0)) {
            int iB = s1.b(this.f7666b);
            if (iB == 1) {
                do {
                    list.add(Long.valueOf(this.f7665a.s()));
                    if (this.f7665a.f()) {
                        return;
                    } else {
                        iC = this.f7665a.C();
                    }
                } while (iC == this.f7666b);
                this.f7668d = iC;
                return;
            }
            if (iB != 2) {
                throw a0.e();
            }
            int iD = this.f7665a.D();
            Z(iD);
            int iE = this.f7665a.e() + iD;
            do {
                list.add(Long.valueOf(this.f7665a.s()));
            } while (this.f7665a.e() < iE);
            return;
        }
        i0 i0Var = (i0) list;
        int iB2 = s1.b(this.f7666b);
        if (iB2 == 1) {
            do {
                i0Var.g(this.f7665a.s());
                if (this.f7665a.f()) {
                    return;
                } else {
                    iC2 = this.f7665a.C();
                }
            } while (iC2 == this.f7666b);
            this.f7668d = iC2;
            return;
        }
        if (iB2 != 2) {
            throw a0.e();
        }
        int iD2 = this.f7665a.D();
        Z(iD2);
        int iE2 = this.f7665a.e() + iD2;
        do {
            i0Var.g(this.f7665a.s());
        } while (this.f7665a.e() < iE2);
    }

    @Override // androidx.datastore.preferences.protobuf.f1
    public void C(List<Integer> list) throws IOException {
        int iC;
        int iC2;
        if (!(list instanceof y)) {
            int iB = s1.b(this.f7666b);
            if (iB == 0) {
                do {
                    list.add(Integer.valueOf(this.f7665a.D()));
                    if (this.f7665a.f()) {
                        return;
                    } else {
                        iC = this.f7665a.C();
                    }
                } while (iC == this.f7666b);
                this.f7668d = iC;
                return;
            }
            if (iB != 2) {
                throw a0.e();
            }
            int iE = this.f7665a.e() + this.f7665a.D();
            do {
                list.add(Integer.valueOf(this.f7665a.D()));
            } while (this.f7665a.e() < iE);
            W(iE);
            return;
        }
        y yVar = (y) list;
        int iB2 = s1.b(this.f7666b);
        if (iB2 == 0) {
            do {
                yVar.addInt(this.f7665a.D());
                if (this.f7665a.f()) {
                    return;
                } else {
                    iC2 = this.f7665a.C();
                }
            } while (iC2 == this.f7666b);
            this.f7668d = iC2;
            return;
        }
        if (iB2 != 2) {
            throw a0.e();
        }
        int iE2 = this.f7665a.e() + this.f7665a.D();
        do {
            yVar.addInt(this.f7665a.D());
        } while (this.f7665a.e() < iE2);
        W(iE2);
    }

    @Override // androidx.datastore.preferences.protobuf.f1
    public int D() throws IOException {
        X(5);
        return this.f7665a.r();
    }

    @Override // androidx.datastore.preferences.protobuf.f1
    public long E() throws IOException {
        X(0);
        return this.f7665a.z();
    }

    @Override // androidx.datastore.preferences.protobuf.f1
    public String F() throws IOException {
        X(2);
        return this.f7665a.A();
    }

    @Override // androidx.datastore.preferences.protobuf.f1
    public int G() throws IOException {
        X(5);
        return this.f7665a.w();
    }

    @Override // androidx.datastore.preferences.protobuf.f1
    public String H() throws IOException {
        X(2);
        return this.f7665a.B();
    }

    @Override // androidx.datastore.preferences.protobuf.f1
    public <T> T I(Class<T> cls, o oVar) throws IOException {
        X(2);
        return (T) U(c1.a().c(cls), oVar);
    }

    @Override // androidx.datastore.preferences.protobuf.f1
    public <T> void J(T t5, g1<T> g1Var, o oVar) throws IOException {
        X(2);
        R(t5, g1Var, oVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.datastore.preferences.protobuf.f1
    public <T> void K(List<T> list, g1<T> g1Var, o oVar) throws IOException {
        int iC;
        if (s1.b(this.f7666b) != 2) {
            throw a0.e();
        }
        int i6 = this.f7666b;
        do {
            list.add(U(g1Var, oVar));
            if (this.f7665a.f() || this.f7668d != 0) {
                return;
            } else {
                iC = this.f7665a.C();
            }
        } while (iC == i6);
        this.f7668d = iC;
    }

    @Override // androidx.datastore.preferences.protobuf.f1
    @Deprecated
    public <T> T L(Class<T> cls, o oVar) throws IOException {
        X(3);
        return (T) T(c1.a().c(cls), oVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.datastore.preferences.protobuf.f1
    public <K, V> void M(Map<K, V> map, k0.a<K, V> aVar, o oVar) throws IOException {
        X(2);
        int iM = this.f7665a.m(this.f7665a.D());
        Object objS = aVar.f7717b;
        Object objS2 = aVar.f7719d;
        while (true) {
            try {
                int iM2 = m();
                if (iM2 == Integer.MAX_VALUE || this.f7665a.f()) {
                    break;
                }
                if (iM2 == 1) {
                    objS = S(aVar.f7716a, null, null);
                } else if (iM2 != 2) {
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
                    objS2 = S(aVar.f7718c, aVar.f7719d.getClass(), oVar);
                }
            } catch (Throwable th) {
                this.f7665a.l(iM);
                throw th;
            }
        }
        map.put(objS, objS2);
        this.f7665a.l(iM);
    }

    @Override // androidx.datastore.preferences.protobuf.f1
    public <T> void N(T t5, g1<T> g1Var, o oVar) throws IOException {
        X(3);
        Q(t5, g1Var, oVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.datastore.preferences.protobuf.f1
    @Deprecated
    public <T> void O(List<T> list, g1<T> g1Var, o oVar) throws IOException {
        int iC;
        if (s1.b(this.f7666b) != 3) {
            throw a0.e();
        }
        int i6 = this.f7666b;
        do {
            list.add(T(g1Var, oVar));
            if (this.f7665a.f() || this.f7668d != 0) {
                return;
            } else {
                iC = this.f7665a.C();
            }
        } while (iC == i6);
        this.f7668d = iC;
    }

    public void V(List<String> list, boolean z5) throws IOException {
        int iC;
        int iC2;
        if (s1.b(this.f7666b) != 2) {
            throw a0.e();
        }
        if (!(list instanceof e0) || z5) {
            do {
                list.add(z5 ? H() : F());
                if (this.f7665a.f()) {
                    return;
                } else {
                    iC = this.f7665a.C();
                }
            } while (iC == this.f7666b);
            this.f7668d = iC;
            return;
        }
        e0 e0Var = (e0) list;
        do {
            e0Var.V(g());
            if (this.f7665a.f()) {
                return;
            } else {
                iC2 = this.f7665a.C();
            }
        } while (iC2 == this.f7666b);
        this.f7668d = iC2;
    }

    @Override // androidx.datastore.preferences.protobuf.f1
    public void a(List<Long> list) throws IOException {
        int iC;
        int iC2;
        if (!(list instanceof i0)) {
            int iB = s1.b(this.f7666b);
            if (iB == 0) {
                do {
                    list.add(Long.valueOf(this.f7665a.z()));
                    if (this.f7665a.f()) {
                        return;
                    } else {
                        iC = this.f7665a.C();
                    }
                } while (iC == this.f7666b);
                this.f7668d = iC;
                return;
            }
            if (iB != 2) {
                throw a0.e();
            }
            int iE = this.f7665a.e() + this.f7665a.D();
            do {
                list.add(Long.valueOf(this.f7665a.z()));
            } while (this.f7665a.e() < iE);
            W(iE);
            return;
        }
        i0 i0Var = (i0) list;
        int iB2 = s1.b(this.f7666b);
        if (iB2 == 0) {
            do {
                i0Var.g(this.f7665a.z());
                if (this.f7665a.f()) {
                    return;
                } else {
                    iC2 = this.f7665a.C();
                }
            } while (iC2 == this.f7666b);
            this.f7668d = iC2;
            return;
        }
        if (iB2 != 2) {
            throw a0.e();
        }
        int iE2 = this.f7665a.e() + this.f7665a.D();
        do {
            i0Var.g(this.f7665a.z());
        } while (this.f7665a.e() < iE2);
        W(iE2);
    }

    @Override // androidx.datastore.preferences.protobuf.f1
    public long b() throws IOException {
        X(1);
        return this.f7665a.x();
    }

    @Override // androidx.datastore.preferences.protobuf.f1
    public int c() throws IOException {
        X(0);
        return this.f7665a.D();
    }

    @Override // androidx.datastore.preferences.protobuf.f1
    public int d() throws IOException {
        X(0);
        return this.f7665a.q();
    }

    @Override // androidx.datastore.preferences.protobuf.f1
    public int e() throws IOException {
        X(0);
        return this.f7665a.y();
    }

    @Override // androidx.datastore.preferences.protobuf.f1
    public void f(List<Boolean> list) throws IOException {
        int iC;
        int iC2;
        if (!(list instanceof e)) {
            int iB = s1.b(this.f7666b);
            if (iB == 0) {
                do {
                    list.add(Boolean.valueOf(this.f7665a.n()));
                    if (this.f7665a.f()) {
                        return;
                    } else {
                        iC = this.f7665a.C();
                    }
                } while (iC == this.f7666b);
                this.f7668d = iC;
                return;
            }
            if (iB != 2) {
                throw a0.e();
            }
            int iE = this.f7665a.e() + this.f7665a.D();
            do {
                list.add(Boolean.valueOf(this.f7665a.n()));
            } while (this.f7665a.e() < iE);
            W(iE);
            return;
        }
        e eVar = (e) list;
        int iB2 = s1.b(this.f7666b);
        if (iB2 == 0) {
            do {
                eVar.d(this.f7665a.n());
                if (this.f7665a.f()) {
                    return;
                } else {
                    iC2 = this.f7665a.C();
                }
            } while (iC2 == this.f7666b);
            this.f7668d = iC2;
            return;
        }
        if (iB2 != 2) {
            throw a0.e();
        }
        int iE2 = this.f7665a.e() + this.f7665a.D();
        do {
            eVar.d(this.f7665a.n());
        } while (this.f7665a.e() < iE2);
        W(iE2);
    }

    @Override // androidx.datastore.preferences.protobuf.f1
    public g g() throws IOException {
        X(2);
        return this.f7665a.o();
    }

    @Override // androidx.datastore.preferences.protobuf.f1
    public int getTag() {
        return this.f7666b;
    }

    @Override // androidx.datastore.preferences.protobuf.f1
    public void h(List<Integer> list) throws IOException {
        int iC;
        int iC2;
        if (!(list instanceof y)) {
            int iB = s1.b(this.f7666b);
            if (iB == 0) {
                do {
                    list.add(Integer.valueOf(this.f7665a.y()));
                    if (this.f7665a.f()) {
                        return;
                    } else {
                        iC = this.f7665a.C();
                    }
                } while (iC == this.f7666b);
                this.f7668d = iC;
                return;
            }
            if (iB != 2) {
                throw a0.e();
            }
            int iE = this.f7665a.e() + this.f7665a.D();
            do {
                list.add(Integer.valueOf(this.f7665a.y()));
            } while (this.f7665a.e() < iE);
            W(iE);
            return;
        }
        y yVar = (y) list;
        int iB2 = s1.b(this.f7666b);
        if (iB2 == 0) {
            do {
                yVar.addInt(this.f7665a.y());
                if (this.f7665a.f()) {
                    return;
                } else {
                    iC2 = this.f7665a.C();
                }
            } while (iC2 == this.f7666b);
            this.f7668d = iC2;
            return;
        }
        if (iB2 != 2) {
            throw a0.e();
        }
        int iE2 = this.f7665a.e() + this.f7665a.D();
        do {
            yVar.addInt(this.f7665a.y());
        } while (this.f7665a.e() < iE2);
        W(iE2);
    }

    @Override // androidx.datastore.preferences.protobuf.f1
    public long i() throws IOException {
        X(0);
        return this.f7665a.E();
    }

    @Override // androidx.datastore.preferences.protobuf.f1
    public void j(List<Long> list) throws IOException {
        int iC;
        int iC2;
        if (!(list instanceof i0)) {
            int iB = s1.b(this.f7666b);
            if (iB == 1) {
                do {
                    list.add(Long.valueOf(this.f7665a.x()));
                    if (this.f7665a.f()) {
                        return;
                    } else {
                        iC = this.f7665a.C();
                    }
                } while (iC == this.f7666b);
                this.f7668d = iC;
                return;
            }
            if (iB != 2) {
                throw a0.e();
            }
            int iD = this.f7665a.D();
            Z(iD);
            int iE = this.f7665a.e() + iD;
            do {
                list.add(Long.valueOf(this.f7665a.x()));
            } while (this.f7665a.e() < iE);
            return;
        }
        i0 i0Var = (i0) list;
        int iB2 = s1.b(this.f7666b);
        if (iB2 == 1) {
            do {
                i0Var.g(this.f7665a.x());
                if (this.f7665a.f()) {
                    return;
                } else {
                    iC2 = this.f7665a.C();
                }
            } while (iC2 == this.f7666b);
            this.f7668d = iC2;
            return;
        }
        if (iB2 != 2) {
            throw a0.e();
        }
        int iD2 = this.f7665a.D();
        Z(iD2);
        int iE2 = this.f7665a.e() + iD2;
        do {
            i0Var.g(this.f7665a.x());
        } while (this.f7665a.e() < iE2);
    }

    @Override // androidx.datastore.preferences.protobuf.f1
    public void k(List<Integer> list) throws IOException {
        int iC;
        int iC2;
        if (!(list instanceof y)) {
            int iB = s1.b(this.f7666b);
            if (iB == 0) {
                do {
                    list.add(Integer.valueOf(this.f7665a.u()));
                    if (this.f7665a.f()) {
                        return;
                    } else {
                        iC = this.f7665a.C();
                    }
                } while (iC == this.f7666b);
                this.f7668d = iC;
                return;
            }
            if (iB != 2) {
                throw a0.e();
            }
            int iE = this.f7665a.e() + this.f7665a.D();
            do {
                list.add(Integer.valueOf(this.f7665a.u()));
            } while (this.f7665a.e() < iE);
            W(iE);
            return;
        }
        y yVar = (y) list;
        int iB2 = s1.b(this.f7666b);
        if (iB2 == 0) {
            do {
                yVar.addInt(this.f7665a.u());
                if (this.f7665a.f()) {
                    return;
                } else {
                    iC2 = this.f7665a.C();
                }
            } while (iC2 == this.f7666b);
            this.f7668d = iC2;
            return;
        }
        if (iB2 != 2) {
            throw a0.e();
        }
        int iE2 = this.f7665a.e() + this.f7665a.D();
        do {
            yVar.addInt(this.f7665a.u());
        } while (this.f7665a.e() < iE2);
        W(iE2);
    }

    @Override // androidx.datastore.preferences.protobuf.f1
    public void l(List<Integer> list) throws IOException {
        int iC;
        int iC2;
        if (!(list instanceof y)) {
            int iB = s1.b(this.f7666b);
            if (iB == 2) {
                int iD = this.f7665a.D();
                Y(iD);
                int iE = this.f7665a.e() + iD;
                do {
                    list.add(Integer.valueOf(this.f7665a.r()));
                } while (this.f7665a.e() < iE);
                return;
            }
            if (iB != 5) {
                throw a0.e();
            }
            do {
                list.add(Integer.valueOf(this.f7665a.r()));
                if (this.f7665a.f()) {
                    return;
                } else {
                    iC = this.f7665a.C();
                }
            } while (iC == this.f7666b);
            this.f7668d = iC;
            return;
        }
        y yVar = (y) list;
        int iB2 = s1.b(this.f7666b);
        if (iB2 == 2) {
            int iD2 = this.f7665a.D();
            Y(iD2);
            int iE2 = this.f7665a.e() + iD2;
            do {
                yVar.addInt(this.f7665a.r());
            } while (this.f7665a.e() < iE2);
            return;
        }
        if (iB2 != 5) {
            throw a0.e();
        }
        do {
            yVar.addInt(this.f7665a.r());
            if (this.f7665a.f()) {
                return;
            } else {
                iC2 = this.f7665a.C();
            }
        } while (iC2 == this.f7666b);
        this.f7668d = iC2;
    }

    @Override // androidx.datastore.preferences.protobuf.f1
    public int m() throws IOException {
        int i6 = this.f7668d;
        if (i6 != 0) {
            this.f7666b = i6;
            this.f7668d = 0;
        } else {
            this.f7666b = this.f7665a.C();
        }
        int i7 = this.f7666b;
        if (i7 == 0 || i7 == this.f7667c) {
            return Integer.MAX_VALUE;
        }
        return s1.a(i7);
    }

    @Override // androidx.datastore.preferences.protobuf.f1
    public void n(List<String> list) throws IOException {
        V(list, false);
    }

    @Override // androidx.datastore.preferences.protobuf.f1
    public void o(List<Float> list) throws IOException {
        int iC;
        int iC2;
        if (!(list instanceof v)) {
            int iB = s1.b(this.f7666b);
            if (iB == 2) {
                int iD = this.f7665a.D();
                Y(iD);
                int iE = this.f7665a.e() + iD;
                do {
                    list.add(Float.valueOf(this.f7665a.t()));
                } while (this.f7665a.e() < iE);
                return;
            }
            if (iB != 5) {
                throw a0.e();
            }
            do {
                list.add(Float.valueOf(this.f7665a.t()));
                if (this.f7665a.f()) {
                    return;
                } else {
                    iC = this.f7665a.C();
                }
            } while (iC == this.f7666b);
            this.f7668d = iC;
            return;
        }
        v vVar = (v) list;
        int iB2 = s1.b(this.f7666b);
        if (iB2 == 2) {
            int iD2 = this.f7665a.D();
            Y(iD2);
            int iE2 = this.f7665a.e() + iD2;
            do {
                vVar.d(this.f7665a.t());
            } while (this.f7665a.e() < iE2);
            return;
        }
        if (iB2 != 5) {
            throw a0.e();
        }
        do {
            vVar.d(this.f7665a.t());
            if (this.f7665a.f()) {
                return;
            } else {
                iC2 = this.f7665a.C();
            }
        } while (iC2 == this.f7666b);
        this.f7668d = iC2;
    }

    @Override // androidx.datastore.preferences.protobuf.f1
    public boolean p() throws IOException {
        int i6;
        if (this.f7665a.f() || (i6 = this.f7666b) == this.f7667c) {
            return false;
        }
        return this.f7665a.F(i6);
    }

    @Override // androidx.datastore.preferences.protobuf.f1
    public void q(List<g> list) throws IOException {
        int iC;
        if (s1.b(this.f7666b) != 2) {
            throw a0.e();
        }
        do {
            list.add(g());
            if (this.f7665a.f()) {
                return;
            } else {
                iC = this.f7665a.C();
            }
        } while (iC == this.f7666b);
        this.f7668d = iC;
    }

    @Override // androidx.datastore.preferences.protobuf.f1
    public void r(List<Double> list) throws IOException {
        int iC;
        int iC2;
        if (!(list instanceof l)) {
            int iB = s1.b(this.f7666b);
            if (iB == 1) {
                do {
                    list.add(Double.valueOf(this.f7665a.p()));
                    if (this.f7665a.f()) {
                        return;
                    } else {
                        iC = this.f7665a.C();
                    }
                } while (iC == this.f7666b);
                this.f7668d = iC;
                return;
            }
            if (iB != 2) {
                throw a0.e();
            }
            int iD = this.f7665a.D();
            Z(iD);
            int iE = this.f7665a.e() + iD;
            do {
                list.add(Double.valueOf(this.f7665a.p()));
            } while (this.f7665a.e() < iE);
            return;
        }
        l lVar = (l) list;
        int iB2 = s1.b(this.f7666b);
        if (iB2 == 1) {
            do {
                lVar.d(this.f7665a.p());
                if (this.f7665a.f()) {
                    return;
                } else {
                    iC2 = this.f7665a.C();
                }
            } while (iC2 == this.f7666b);
            this.f7668d = iC2;
            return;
        }
        if (iB2 != 2) {
            throw a0.e();
        }
        int iD2 = this.f7665a.D();
        Z(iD2);
        int iE2 = this.f7665a.e() + iD2;
        do {
            lVar.d(this.f7665a.p());
        } while (this.f7665a.e() < iE2);
    }

    @Override // androidx.datastore.preferences.protobuf.f1
    public double readDouble() throws IOException {
        X(1);
        return this.f7665a.p();
    }

    @Override // androidx.datastore.preferences.protobuf.f1
    public float readFloat() throws IOException {
        X(5);
        return this.f7665a.t();
    }

    @Override // androidx.datastore.preferences.protobuf.f1
    public long s() throws IOException {
        X(0);
        return this.f7665a.v();
    }

    @Override // androidx.datastore.preferences.protobuf.f1
    public long t() throws IOException {
        X(1);
        return this.f7665a.s();
    }

    @Override // androidx.datastore.preferences.protobuf.f1
    public void u(List<Integer> list) throws IOException {
        int iC;
        int iC2;
        if (!(list instanceof y)) {
            int iB = s1.b(this.f7666b);
            if (iB == 2) {
                int iD = this.f7665a.D();
                Y(iD);
                int iE = this.f7665a.e() + iD;
                do {
                    list.add(Integer.valueOf(this.f7665a.w()));
                } while (this.f7665a.e() < iE);
                return;
            }
            if (iB != 5) {
                throw a0.e();
            }
            do {
                list.add(Integer.valueOf(this.f7665a.w()));
                if (this.f7665a.f()) {
                    return;
                } else {
                    iC = this.f7665a.C();
                }
            } while (iC == this.f7666b);
            this.f7668d = iC;
            return;
        }
        y yVar = (y) list;
        int iB2 = s1.b(this.f7666b);
        if (iB2 == 2) {
            int iD2 = this.f7665a.D();
            Y(iD2);
            int iE2 = this.f7665a.e() + iD2;
            do {
                yVar.addInt(this.f7665a.w());
            } while (this.f7665a.e() < iE2);
            return;
        }
        if (iB2 != 5) {
            throw a0.e();
        }
        do {
            yVar.addInt(this.f7665a.w());
            if (this.f7665a.f()) {
                return;
            } else {
                iC2 = this.f7665a.C();
            }
        } while (iC2 == this.f7666b);
        this.f7668d = iC2;
    }

    @Override // androidx.datastore.preferences.protobuf.f1
    public boolean v() throws IOException {
        X(0);
        return this.f7665a.n();
    }

    @Override // androidx.datastore.preferences.protobuf.f1
    public void w(List<Long> list) throws IOException {
        int iC;
        int iC2;
        if (!(list instanceof i0)) {
            int iB = s1.b(this.f7666b);
            if (iB == 0) {
                do {
                    list.add(Long.valueOf(this.f7665a.E()));
                    if (this.f7665a.f()) {
                        return;
                    } else {
                        iC = this.f7665a.C();
                    }
                } while (iC == this.f7666b);
                this.f7668d = iC;
                return;
            }
            if (iB != 2) {
                throw a0.e();
            }
            int iE = this.f7665a.e() + this.f7665a.D();
            do {
                list.add(Long.valueOf(this.f7665a.E()));
            } while (this.f7665a.e() < iE);
            W(iE);
            return;
        }
        i0 i0Var = (i0) list;
        int iB2 = s1.b(this.f7666b);
        if (iB2 == 0) {
            do {
                i0Var.g(this.f7665a.E());
                if (this.f7665a.f()) {
                    return;
                } else {
                    iC2 = this.f7665a.C();
                }
            } while (iC2 == this.f7666b);
            this.f7668d = iC2;
            return;
        }
        if (iB2 != 2) {
            throw a0.e();
        }
        int iE2 = this.f7665a.e() + this.f7665a.D();
        do {
            i0Var.g(this.f7665a.E());
        } while (this.f7665a.e() < iE2);
        W(iE2);
    }

    @Override // androidx.datastore.preferences.protobuf.f1
    public void x(List<Long> list) throws IOException {
        int iC;
        int iC2;
        if (!(list instanceof i0)) {
            int iB = s1.b(this.f7666b);
            if (iB == 0) {
                do {
                    list.add(Long.valueOf(this.f7665a.v()));
                    if (this.f7665a.f()) {
                        return;
                    } else {
                        iC = this.f7665a.C();
                    }
                } while (iC == this.f7666b);
                this.f7668d = iC;
                return;
            }
            if (iB != 2) {
                throw a0.e();
            }
            int iE = this.f7665a.e() + this.f7665a.D();
            do {
                list.add(Long.valueOf(this.f7665a.v()));
            } while (this.f7665a.e() < iE);
            W(iE);
            return;
        }
        i0 i0Var = (i0) list;
        int iB2 = s1.b(this.f7666b);
        if (iB2 == 0) {
            do {
                i0Var.g(this.f7665a.v());
                if (this.f7665a.f()) {
                    return;
                } else {
                    iC2 = this.f7665a.C();
                }
            } while (iC2 == this.f7666b);
            this.f7668d = iC2;
            return;
        }
        if (iB2 != 2) {
            throw a0.e();
        }
        int iE2 = this.f7665a.e() + this.f7665a.D();
        do {
            i0Var.g(this.f7665a.v());
        } while (this.f7665a.e() < iE2);
        W(iE2);
    }

    @Override // androidx.datastore.preferences.protobuf.f1
    public void y(List<Integer> list) throws IOException {
        int iC;
        int iC2;
        if (!(list instanceof y)) {
            int iB = s1.b(this.f7666b);
            if (iB == 0) {
                do {
                    list.add(Integer.valueOf(this.f7665a.q()));
                    if (this.f7665a.f()) {
                        return;
                    } else {
                        iC = this.f7665a.C();
                    }
                } while (iC == this.f7666b);
                this.f7668d = iC;
                return;
            }
            if (iB != 2) {
                throw a0.e();
            }
            int iE = this.f7665a.e() + this.f7665a.D();
            do {
                list.add(Integer.valueOf(this.f7665a.q()));
            } while (this.f7665a.e() < iE);
            W(iE);
            return;
        }
        y yVar = (y) list;
        int iB2 = s1.b(this.f7666b);
        if (iB2 == 0) {
            do {
                yVar.addInt(this.f7665a.q());
                if (this.f7665a.f()) {
                    return;
                } else {
                    iC2 = this.f7665a.C();
                }
            } while (iC2 == this.f7666b);
            this.f7668d = iC2;
            return;
        }
        if (iB2 != 2) {
            throw a0.e();
        }
        int iE2 = this.f7665a.e() + this.f7665a.D();
        do {
            yVar.addInt(this.f7665a.q());
        } while (this.f7665a.e() < iE2);
        W(iE2);
    }

    @Override // androidx.datastore.preferences.protobuf.f1
    public void z(List<String> list) throws IOException {
        V(list, true);
    }
}
