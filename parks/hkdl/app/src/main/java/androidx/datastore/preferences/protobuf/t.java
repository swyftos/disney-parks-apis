package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.t.b;
import com.baidu.location.LocationClient;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
final class t<T extends b<T>> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final t<?> f7858d = new t<>(true);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final j1<T, Object> f7859a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f7860b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f7861c;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f7862a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f7863b;

        static {
            int[] iArr = new int[s1.b.values().length];
            f7863b = iArr;
            try {
                iArr[s1.b.DOUBLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f7863b[s1.b.FLOAT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f7863b[s1.b.INT64.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f7863b[s1.b.UINT64.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f7863b[s1.b.INT32.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f7863b[s1.b.FIXED64.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f7863b[s1.b.FIXED32.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f7863b[s1.b.BOOL.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f7863b[s1.b.GROUP.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f7863b[s1.b.MESSAGE.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f7863b[s1.b.STRING.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f7863b[s1.b.BYTES.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f7863b[s1.b.UINT32.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f7863b[s1.b.SFIXED32.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f7863b[s1.b.SFIXED64.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f7863b[s1.b.SINT32.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f7863b[s1.b.SINT64.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f7863b[s1.b.ENUM.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            int[] iArr2 = new int[s1.c.values().length];
            f7862a = iArr2;
            try {
                iArr2[s1.c.INT.ordinal()] = 1;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                f7862a[s1.c.LONG.ordinal()] = 2;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                f7862a[s1.c.FLOAT.ordinal()] = 3;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                f7862a[s1.c.DOUBLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                f7862a[s1.c.BOOLEAN.ordinal()] = 5;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                f7862a[s1.c.STRING.ordinal()] = 6;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                f7862a[s1.c.BYTE_STRING.ordinal()] = 7;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                f7862a[s1.c.ENUM.ordinal()] = 8;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                f7862a[s1.c.MESSAGE.ordinal()] = 9;
            } catch (NoSuchFieldError unused27) {
            }
        }
    }

    public interface b<T extends b<T>> extends Comparable<T> {
        s1.c getLiteJavaType();

        s1.b getLiteType();

        int getNumber();

        boolean isPacked();

        boolean isRepeated();

        r0.a k(r0.a aVar, r0 r0Var);
    }

    private t() {
        this.f7859a = j1.t();
    }

    static void A(j jVar, s1.b bVar, int i6, Object obj) throws IOException {
        if (bVar == s1.b.GROUP) {
            jVar.z0(i6, (r0) obj);
        } else {
            jVar.V0(i6, m(bVar, false));
            B(jVar, bVar, obj);
        }
    }

    static void B(j jVar, s1.b bVar, Object obj) throws IOException {
        switch (a.f7863b[bVar.ordinal()]) {
            case 1:
                jVar.q0(((Double) obj).doubleValue());
                break;
            case 2:
                jVar.y0(((Float) obj).floatValue());
                break;
            case 3:
                jVar.G0(((Long) obj).longValue());
                break;
            case 4:
                jVar.Z0(((Long) obj).longValue());
                break;
            case 5:
                jVar.E0(((Integer) obj).intValue());
                break;
            case 6:
                jVar.w0(((Long) obj).longValue());
                break;
            case 7:
                jVar.u0(((Integer) obj).intValue());
                break;
            case 8:
                jVar.k0(((Boolean) obj).booleanValue());
                break;
            case LocationClient.LOC_DIAGNOSTIC_TYPE_FAIL_UNKNOWN /* 9 */:
                jVar.B0((r0) obj);
                break;
            case LocationClient.LOC_DIAGNOSTIC_TYPE_BETTER_OPEN_FINE_PERMISSION /* 10 */:
                jVar.I0((r0) obj);
                break;
            case LocationClient.LOC_DIAGNOSTIC_TYPE_COARSE_FAIL /* 11 */:
                if (!(obj instanceof g)) {
                    jVar.U0((String) obj);
                } else {
                    jVar.o0((g) obj);
                }
                break;
            case 12:
                if (!(obj instanceof g)) {
                    jVar.l0((byte[]) obj);
                } else {
                    jVar.o0((g) obj);
                }
                break;
            case 13:
                jVar.X0(((Integer) obj).intValue());
                break;
            case 14:
                jVar.M0(((Integer) obj).intValue());
                break;
            case 15:
                jVar.O0(((Long) obj).longValue());
                break;
            case 16:
                jVar.Q0(((Integer) obj).intValue());
                break;
            case 17:
                jVar.S0(((Long) obj).longValue());
                break;
            case 18:
                if (!(obj instanceof z.a)) {
                    jVar.s0(((Integer) obj).intValue());
                } else {
                    jVar.s0(((z.a) obj).getNumber());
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

    static int d(s1.b bVar, int i6, Object obj) {
        int iU = j.U(i6);
        if (bVar == s1.b.GROUP) {
            iU *= 2;
        }
        return iU + e(bVar, obj);
    }

    static int e(s1.b bVar, Object obj) {
        switch (a.f7863b[bVar.ordinal()]) {
            case 1:
                return j.j(((Double) obj).doubleValue());
            case 2:
                return j.r(((Float) obj).floatValue());
            case 3:
                return j.y(((Long) obj).longValue());
            case 4:
                return j.Y(((Long) obj).longValue());
            case 5:
                return j.w(((Integer) obj).intValue());
            case 6:
                return j.p(((Long) obj).longValue());
            case 7:
                return j.n(((Integer) obj).intValue());
            case 8:
                return j.e(((Boolean) obj).booleanValue());
            case LocationClient.LOC_DIAGNOSTIC_TYPE_FAIL_UNKNOWN /* 9 */:
                return j.t((r0) obj);
            case LocationClient.LOC_DIAGNOSTIC_TYPE_BETTER_OPEN_FINE_PERMISSION /* 10 */:
                return obj instanceof c0 ? j.B((c0) obj) : j.G((r0) obj);
            case LocationClient.LOC_DIAGNOSTIC_TYPE_COARSE_FAIL /* 11 */:
                return obj instanceof g ? j.h((g) obj) : j.T((String) obj);
            case 12:
                return obj instanceof g ? j.h((g) obj) : j.f((byte[]) obj);
            case 13:
                return j.W(((Integer) obj).intValue());
            case 14:
                return j.L(((Integer) obj).intValue());
            case 15:
                return j.N(((Long) obj).longValue());
            case 16:
                return j.P(((Integer) obj).intValue());
            case 17:
                return j.R(((Long) obj).longValue());
            case 18:
                return obj instanceof z.a ? j.l(((z.a) obj).getNumber()) : j.l(((Integer) obj).intValue());
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    public static int f(b<?> bVar, Object obj) {
        s1.b liteType = bVar.getLiteType();
        int number = bVar.getNumber();
        if (!bVar.isRepeated()) {
            return d(liteType, number, obj);
        }
        List list = (List) obj;
        int size = list.size();
        int i6 = 0;
        if (!bVar.isPacked()) {
            int iD = 0;
            while (i6 < size) {
                iD += d(liteType, number, list.get(i6));
                i6++;
            }
            return iD;
        }
        if (list.isEmpty()) {
            return 0;
        }
        int iE = 0;
        while (i6 < size) {
            iE += e(liteType, list.get(i6));
            i6++;
        }
        return j.U(number) + iE + j.W(iE);
    }

    public static <T extends b<T>> t<T> h() {
        return (t<T>) f7858d;
    }

    private int k(Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        Object value = entry.getValue();
        if (key.getLiteJavaType() != s1.c.MESSAGE || key.isRepeated() || key.isPacked()) {
            return f(key, value);
        }
        return value instanceof c0 ? j.z(entry.getKey().getNumber(), (c0) value) : j.D(entry.getKey().getNumber(), (r0) value);
    }

    static int m(s1.b bVar, boolean z6) {
        if (z6) {
            return 2;
        }
        return bVar.getWireType();
    }

    private static <T extends b<T>> boolean q(Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        if (key.getLiteJavaType() != s1.c.MESSAGE) {
            return true;
        }
        if (!key.isRepeated()) {
            return r(entry.getValue());
        }
        List list = (List) entry.getValue();
        int size = list.size();
        for (int i6 = 0; i6 < size; i6++) {
            if (!r(list.get(i6))) {
                return false;
            }
        }
        return true;
    }

    private static boolean r(Object obj) {
        if (obj instanceof s0) {
            return ((s0) obj).isInitialized();
        }
        if (obj instanceof c0) {
            return true;
        }
        throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
    }

    private static boolean s(s1.b bVar, Object obj) {
        z.a(obj);
        switch (a.f7862a[bVar.getJavaType().ordinal()]) {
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
            case 6:
                return obj instanceof String;
            case 7:
                return (obj instanceof g) || (obj instanceof byte[]);
            case 8:
                return (obj instanceof Integer) || (obj instanceof z.a);
            case LocationClient.LOC_DIAGNOSTIC_TYPE_FAIL_UNKNOWN /* 9 */:
                return (obj instanceof r0) || (obj instanceof c0);
            default:
                return false;
        }
    }

    private void w(Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        Object value = entry.getValue();
        boolean z6 = value instanceof c0;
        if (key.isRepeated()) {
            if (z6) {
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
            this.f7859a.u(key, objI);
            return;
        }
        if (key.getLiteJavaType() != s1.c.MESSAGE) {
            if (z6) {
                throw new IllegalStateException("Lazy fields must be message-valued");
            }
            this.f7859a.u(key, c(value));
            return;
        }
        Object objI2 = i(key);
        if (objI2 == null) {
            this.f7859a.u(key, c(value));
            if (z6) {
                this.f7861c = true;
                return;
            }
            return;
        }
        if (z6) {
            value = ((c0) value).f();
        }
        this.f7859a.u(key, key.k(((r0) objI2).toBuilder(), (r0) value).build());
    }

    public static <T extends b<T>> t<T> x() {
        return new t<>();
    }

    private void z(T t6, Object obj) {
        if (!s(t6.getLiteType(), obj)) {
            throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(t6.getNumber()), t6.getLiteType().getJavaType(), obj.getClass().getName()));
        }
    }

    public void a(T t6, Object obj) {
        List arrayList;
        if (!t6.isRepeated()) {
            throw new IllegalArgumentException("addRepeatedField() can only be called on repeated fields.");
        }
        z(t6, obj);
        Object objI = i(t6);
        if (objI == null) {
            arrayList = new ArrayList();
            this.f7859a.u(t6, arrayList);
        } else {
            arrayList = (List) objI;
        }
        arrayList.add(obj);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public t<T> clone() {
        t<T> tVarX = x();
        int iN = this.f7859a.n();
        for (int i6 = 0; i6 < iN; i6++) {
            Map.Entry<K, Object> entryM = this.f7859a.m(i6);
            tVarX.y((b) entryM.getKey(), entryM.getValue());
        }
        Iterator it = this.f7859a.p().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            tVarX.y((b) entry.getKey(), entry.getValue());
        }
        tVarX.f7861c = this.f7861c;
        return tVarX;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof t) {
            return this.f7859a.equals(((t) obj).f7859a);
        }
        return false;
    }

    Iterator<Map.Entry<T, Object>> g() {
        if (n()) {
            return Collections.emptyIterator();
        }
        return this.f7861c ? new c0.c(this.f7859a.k().iterator()) : this.f7859a.k().iterator();
    }

    public int hashCode() {
        return this.f7859a.hashCode();
    }

    public Object i(T t6) {
        Object obj = this.f7859a.get(t6);
        return obj instanceof c0 ? ((c0) obj).f() : obj;
    }

    public int j() {
        int iN = this.f7859a.n();
        int iK = 0;
        for (int i6 = 0; i6 < iN; i6++) {
            iK += k(this.f7859a.m(i6));
        }
        Iterator it = this.f7859a.p().iterator();
        while (it.hasNext()) {
            iK += k((Map.Entry) it.next());
        }
        return iK;
    }

    public int l() {
        int iN = this.f7859a.n();
        int iF = 0;
        for (int i6 = 0; i6 < iN; i6++) {
            Map.Entry<K, Object> entryM = this.f7859a.m(i6);
            iF += f((b) entryM.getKey(), entryM.getValue());
        }
        Iterator it = this.f7859a.p().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            iF += f((b) entry.getKey(), entry.getValue());
        }
        return iF;
    }

    boolean n() {
        return this.f7859a.isEmpty();
    }

    public boolean o() {
        return this.f7860b;
    }

    public boolean p() {
        int iN = this.f7859a.n();
        for (int i6 = 0; i6 < iN; i6++) {
            if (!q(this.f7859a.m(i6))) {
                return false;
            }
        }
        Iterator it = this.f7859a.p().iterator();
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
        return this.f7861c ? new c0.c(this.f7859a.entrySet().iterator()) : this.f7859a.entrySet().iterator();
    }

    public void u() {
        if (this.f7860b) {
            return;
        }
        int iN = this.f7859a.n();
        for (int i6 = 0; i6 < iN; i6++) {
            Map.Entry<K, Object> entryM = this.f7859a.m(i6);
            if (entryM.getValue() instanceof x) {
                ((x) entryM.getValue()).C();
            }
        }
        this.f7859a.s();
        this.f7860b = true;
    }

    public void v(t<T> tVar) {
        int iN = tVar.f7859a.n();
        for (int i6 = 0; i6 < iN; i6++) {
            w(tVar.f7859a.m(i6));
        }
        Iterator it = tVar.f7859a.p().iterator();
        while (it.hasNext()) {
            w((Map.Entry) it.next());
        }
    }

    public void y(T t6, Object obj) {
        if (!t6.isRepeated()) {
            z(t6, obj);
        } else {
            if (!(obj instanceof List)) {
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            }
            ArrayList arrayList = new ArrayList();
            arrayList.addAll((List) obj);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                z(t6, it.next());
            }
            obj = arrayList;
        }
        if (obj instanceof c0) {
            this.f7861c = true;
        }
        this.f7859a.u(t6, obj);
    }

    private t(boolean z6) {
        this(j1.t());
        u();
    }

    private t(j1<T, Object> j1Var) {
        this.f7859a = j1Var;
        u();
    }
}
