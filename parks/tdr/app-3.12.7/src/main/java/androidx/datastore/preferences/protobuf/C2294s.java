package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.C2294s.b;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FieldSet.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class C2294s<T extends b<T>> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final C2294s<?> f18262d = new C2294s<>(true);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final i0<T, Object> f18263a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f18264b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f18265c;

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.s$a */
    /* JADX INFO: compiled from: FieldSet.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f18266a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f18267b;

        static {
            int[] iArr = new int[q0.b.values().length];
            f18267b = iArr;
            try {
                iArr[q0.b.f18227c.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f18267b[q0.b.f18228d.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f18267b[q0.b.f18229e.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f18267b[q0.b.f18230f.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f18267b[q0.b.f18231g.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f18267b[q0.b.f18232h.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f18267b[q0.b.f18233i.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f18267b[q0.b.f18234j.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f18267b[q0.b.f18236l.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f18267b[q0.b.f18237m.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f18267b[q0.b.f18235k.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f18267b[q0.b.f18238n.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f18267b[q0.b.f18239o.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f18267b[q0.b.f18241q.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f18267b[q0.b.f18242r.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f18267b[q0.b.f18243s.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f18267b[q0.b.f18244t.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f18267b[q0.b.f18240p.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            int[] iArr2 = new int[q0.c.values().length];
            f18266a = iArr2;
            try {
                iArr2[q0.c.INT.ordinal()] = 1;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                f18266a[q0.c.LONG.ordinal()] = 2;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                f18266a[q0.c.FLOAT.ordinal()] = 3;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                f18266a[q0.c.DOUBLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                f18266a[q0.c.BOOLEAN.ordinal()] = 5;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                f18266a[q0.c.STRING.ordinal()] = 6;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                f18266a[q0.c.BYTE_STRING.ordinal()] = 7;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                f18266a[q0.c.ENUM.ordinal()] = 8;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                f18266a[q0.c.MESSAGE.ordinal()] = 9;
            } catch (NoSuchFieldError unused27) {
            }
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.s$b */
    /* JADX INFO: compiled from: FieldSet.java */
    public interface b<T extends b<T>> extends Comparable<T> {
        P.a A(P.a aVar, P p10);

        q0.c getLiteJavaType();

        q0.b getLiteType();

        int getNumber();

        boolean isPacked();

        boolean isRepeated();
    }

    private C2294s() {
        this.f18263a = i0.r();
    }

    static void A(CodedOutputStream codedOutputStream, q0.b bVar, int i10, Object obj) throws IOException {
        if (bVar == q0.b.f18236l) {
            codedOutputStream.z0(i10, (P) obj);
        } else {
            codedOutputStream.V0(i10, m(bVar, false));
            B(codedOutputStream, bVar, obj);
        }
    }

    static void B(CodedOutputStream codedOutputStream, q0.b bVar, Object obj) throws IOException {
        switch (a.f18267b[bVar.ordinal()]) {
            case 1:
                codedOutputStream.q0(((Double) obj).doubleValue());
                break;
            case 2:
                codedOutputStream.y0(((Float) obj).floatValue());
                break;
            case 3:
                codedOutputStream.G0(((Long) obj).longValue());
                break;
            case 4:
                codedOutputStream.Z0(((Long) obj).longValue());
                break;
            case 5:
                codedOutputStream.E0(((Integer) obj).intValue());
                break;
            case p314y0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                codedOutputStream.w0(((Long) obj).longValue());
                break;
            case p314y0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                codedOutputStream.u0(((Integer) obj).intValue());
                break;
            case p314y0.e.BYTES_FIELD_NUMBER /* 8 */:
                codedOutputStream.k0(((Boolean) obj).booleanValue());
                break;
            case 9:
                codedOutputStream.B0((P) obj);
                break;
            case 10:
                codedOutputStream.I0((P) obj);
                break;
            case 11:
                if (!(obj instanceof AbstractC2283g)) {
                    codedOutputStream.U0((String) obj);
                } else {
                    codedOutputStream.o0((AbstractC2283g) obj);
                }
                break;
            case 12:
                if (!(obj instanceof AbstractC2283g)) {
                    codedOutputStream.l0((byte[]) obj);
                } else {
                    codedOutputStream.o0((AbstractC2283g) obj);
                }
                break;
            case 13:
                codedOutputStream.X0(((Integer) obj).intValue());
                break;
            case 14:
                codedOutputStream.M0(((Integer) obj).intValue());
                break;
            case 15:
                codedOutputStream.O0(((Long) obj).longValue());
                break;
            case 16:
                codedOutputStream.Q0(((Integer) obj).intValue());
                break;
            case 17:
                codedOutputStream.S0(((Long) obj).longValue());
                break;
            case 18:
                if (!(obj instanceof C2300y.c)) {
                    codedOutputStream.s0(((Integer) obj).intValue());
                } else {
                    codedOutputStream.s0(((C2300y.c) obj).getNumber());
                }
                break;
        }
    }

    private static Object c(Object obj) {
        if (!(obj instanceof byte[])) {
            return obj;
        }
        byte[] bArr = (byte[]) obj;
        byte[] bArr2 = new byte[bArr.length];
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        return bArr2;
    }

    static int d(q0.b bVar, int i10, Object obj) {
        int iU = CodedOutputStream.U(i10);
        if (bVar == q0.b.f18236l) {
            iU *= 2;
        }
        return iU + e(bVar, obj);
    }

    static int e(q0.b bVar, Object obj) {
        switch (a.f18267b[bVar.ordinal()]) {
            case 1:
                return CodedOutputStream.j(((Double) obj).doubleValue());
            case 2:
                return CodedOutputStream.r(((Float) obj).floatValue());
            case 3:
                return CodedOutputStream.y(((Long) obj).longValue());
            case 4:
                return CodedOutputStream.Y(((Long) obj).longValue());
            case 5:
                return CodedOutputStream.w(((Integer) obj).intValue());
            case p314y0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                return CodedOutputStream.p(((Long) obj).longValue());
            case p314y0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                return CodedOutputStream.n(((Integer) obj).intValue());
            case p314y0.e.BYTES_FIELD_NUMBER /* 8 */:
                return CodedOutputStream.e(((Boolean) obj).booleanValue());
            case 9:
                return CodedOutputStream.t((P) obj);
            case 10:
                return obj instanceof A ? CodedOutputStream.B((A) obj) : CodedOutputStream.G((P) obj);
            case 11:
                return obj instanceof AbstractC2283g ? CodedOutputStream.h((AbstractC2283g) obj) : CodedOutputStream.T((String) obj);
            case 12:
                return obj instanceof AbstractC2283g ? CodedOutputStream.h((AbstractC2283g) obj) : CodedOutputStream.f((byte[]) obj);
            case 13:
                return CodedOutputStream.W(((Integer) obj).intValue());
            case 14:
                return CodedOutputStream.L(((Integer) obj).intValue());
            case 15:
                return CodedOutputStream.N(((Long) obj).longValue());
            case 16:
                return CodedOutputStream.P(((Integer) obj).intValue());
            case 17:
                return CodedOutputStream.R(((Long) obj).longValue());
            case 18:
                return obj instanceof C2300y.c ? CodedOutputStream.l(((C2300y.c) obj).getNumber()) : CodedOutputStream.l(((Integer) obj).intValue());
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    public static int f(b<?> bVar, Object obj) {
        q0.b liteType = bVar.getLiteType();
        int number = bVar.getNumber();
        if (!bVar.isRepeated()) {
            return d(liteType, number, obj);
        }
        List list = (List) obj;
        int size = list.size();
        int i10 = 0;
        if (!bVar.isPacked()) {
            int iD = 0;
            while (i10 < size) {
                iD += d(liteType, number, list.get(i10));
                i10++;
            }
            return iD;
        }
        if (list.isEmpty()) {
            return 0;
        }
        int iE = 0;
        while (i10 < size) {
            iE += e(liteType, list.get(i10));
            i10++;
        }
        return CodedOutputStream.U(number) + iE + CodedOutputStream.W(iE);
    }

    public static <T extends b<T>> C2294s<T> h() {
        return (C2294s<T>) f18262d;
    }

    private int k(Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        Object value = entry.getValue();
        if (key.getLiteJavaType() != q0.c.MESSAGE || key.isRepeated() || key.isPacked()) {
            return f(key, value);
        }
        return value instanceof A ? CodedOutputStream.z(entry.getKey().getNumber(), (A) value) : CodedOutputStream.D(entry.getKey().getNumber(), (P) value);
    }

    static int m(q0.b bVar, boolean z10) {
        if (z10) {
            return 2;
        }
        return bVar.b();
    }

    private static <T extends b<T>> boolean q(Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        if (key.getLiteJavaType() != q0.c.MESSAGE) {
            return true;
        }
        if (!key.isRepeated()) {
            return r(entry.getValue());
        }
        List list = (List) entry.getValue();
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (!r(list.get(i10))) {
                return false;
            }
        }
        return true;
    }

    private static boolean r(Object obj) {
        if (obj instanceof Q) {
            return ((Q) obj).isInitialized();
        }
        if (obj instanceof A) {
            return true;
        }
        throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
    }

    private static boolean s(q0.b bVar, Object obj) {
        C2300y.a(obj);
        switch (a.f18266a[bVar.a().ordinal()]) {
            case 1:
                return obj instanceof Integer;
            case 2:
                return obj instanceof Long;
            case 3:
                return obj instanceof Float;
            case 4:
                return obj instanceof Double;
            case 5:
                return obj instanceof Boolean;
            case p314y0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                return obj instanceof String;
            case p314y0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                return (obj instanceof AbstractC2283g) || (obj instanceof byte[]);
            case p314y0.e.BYTES_FIELD_NUMBER /* 8 */:
                return (obj instanceof Integer) || (obj instanceof C2300y.c);
            case 9:
                return (obj instanceof P) || (obj instanceof A);
            default:
                return false;
        }
    }

    private void w(Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        Object value = entry.getValue();
        boolean z10 = value instanceof A;
        if (key.isRepeated()) {
            if (z10) {
                throw new IllegalStateException("Lazy fields can not be repeated");
            }
            Object objI = i(key);
            if (objI == null) {
                objI = new ArrayList();
            }
            Iterator it = ((List) value).iterator();
            while (it.hasNext()) {
                ((List) objI).add(c(it.next()));
            }
            this.f18263a.put(key, objI);
            return;
        }
        if (key.getLiteJavaType() != q0.c.MESSAGE) {
            if (z10) {
                throw new IllegalStateException("Lazy fields must be message-valued");
            }
            this.f18263a.put(key, c(value));
            return;
        }
        Object objI2 = i(key);
        if (objI2 == null) {
            this.f18263a.put(key, c(value));
            if (z10) {
                this.f18265c = true;
                return;
            }
            return;
        }
        if (z10) {
            value = ((A) value).f();
        }
        this.f18263a.put(key, key.A(((P) objI2).toBuilder(), (P) value).build());
    }

    public static <T extends b<T>> C2294s<T> x() {
        return new C2294s<>();
    }

    private void z(T t10, Object obj) {
        if (!s(t10.getLiteType(), obj)) {
            throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(t10.getNumber()), t10.getLiteType().a(), obj.getClass().getName()));
        }
    }

    public void a(T t10, Object obj) {
        List arrayList;
        if (!t10.isRepeated()) {
            throw new IllegalArgumentException("addRepeatedField() can only be called on repeated fields.");
        }
        z(t10, obj);
        Object objI = i(t10);
        if (objI == null) {
            arrayList = new ArrayList();
            this.f18263a.put(t10, arrayList);
        } else {
            arrayList = (List) objI;
        }
        arrayList.add(obj);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C2294s<T> clone() {
        C2294s<T> c2294sX = x();
        int iK = this.f18263a.k();
        for (int i10 = 0; i10 < iK; i10++) {
            Map.Entry<K, Object> entryJ = this.f18263a.j(i10);
            c2294sX.y((b) entryJ.getKey(), entryJ.getValue());
        }
        Iterator it = this.f18263a.m().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            c2294sX.y((b) entry.getKey(), entry.getValue());
        }
        c2294sX.f18265c = this.f18265c;
        return c2294sX;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2294s) {
            return this.f18263a.equals(((C2294s) obj).f18263a);
        }
        return false;
    }

    Iterator<Map.Entry<T, Object>> g() {
        if (n()) {
            return Collections.emptyIterator();
        }
        return this.f18265c ? new A.c(this.f18263a.h().iterator()) : this.f18263a.h().iterator();
    }

    public int hashCode() {
        return this.f18263a.hashCode();
    }

    public Object i(T t10) {
        Object obj = this.f18263a.get(t10);
        return obj instanceof A ? ((A) obj).f() : obj;
    }

    public int j() {
        int iK = this.f18263a.k();
        int iK2 = 0;
        for (int i10 = 0; i10 < iK; i10++) {
            iK2 += k(this.f18263a.j(i10));
        }
        Iterator it = this.f18263a.m().iterator();
        while (it.hasNext()) {
            iK2 += k((Map.Entry) it.next());
        }
        return iK2;
    }

    public int l() {
        int iK = this.f18263a.k();
        int iF = 0;
        for (int i10 = 0; i10 < iK; i10++) {
            Map.Entry<K, Object> entryJ = this.f18263a.j(i10);
            iF += f((b) entryJ.getKey(), entryJ.getValue());
        }
        Iterator it = this.f18263a.m().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            iF += f((b) entry.getKey(), entry.getValue());
        }
        return iF;
    }

    boolean n() {
        return this.f18263a.isEmpty();
    }

    public boolean o() {
        return this.f18264b;
    }

    public boolean p() {
        int iK = this.f18263a.k();
        for (int i10 = 0; i10 < iK; i10++) {
            if (!q(this.f18263a.j(i10))) {
                return false;
            }
        }
        Iterator it = this.f18263a.m().iterator();
        while (it.hasNext()) {
            if (!q((Map.Entry) it.next())) {
                return false;
            }
        }
        return true;
    }

    public Iterator<Map.Entry<T, Object>> t() {
        if (n()) {
            return Collections.emptyIterator();
        }
        return this.f18265c ? new A.c(this.f18263a.entrySet().iterator()) : this.f18263a.entrySet().iterator();
    }

    public void u() {
        if (this.f18264b) {
            return;
        }
        int iK = this.f18263a.k();
        for (int i10 = 0; i10 < iK; i10++) {
            Map.Entry<K, Object> entryJ = this.f18263a.j(i10);
            if (entryJ.getValue() instanceof AbstractC2298w) {
                ((AbstractC2298w) entryJ.getValue()).C();
            }
        }
        this.f18263a.q();
        this.f18264b = true;
    }

    public void v(C2294s<T> c2294s) {
        int iK = c2294s.f18263a.k();
        for (int i10 = 0; i10 < iK; i10++) {
            w(c2294s.f18263a.j(i10));
        }
        Iterator it = c2294s.f18263a.m().iterator();
        while (it.hasNext()) {
            w((Map.Entry) it.next());
        }
    }

    public void y(T t10, Object obj) {
        if (!t10.isRepeated()) {
            z(t10, obj);
        } else {
            if (!(obj instanceof List)) {
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            }
            ArrayList arrayList = new ArrayList();
            arrayList.addAll((List) obj);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                z(t10, it.next());
            }
            obj = arrayList;
        }
        if (obj instanceof A) {
            this.f18265c = true;
        }
        this.f18263a.put(t10, obj);
    }

    private C2294s(boolean z10) {
        this(i0.r());
        u();
    }

    private C2294s(i0<T, Object> i0Var) {
        this.f18263a = i0Var;
        u();
    }
}
