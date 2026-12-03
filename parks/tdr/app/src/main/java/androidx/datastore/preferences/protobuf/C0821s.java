package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.C0821s.b;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FieldSet.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class C0821s<T extends b<T>> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final C0821s<?> f8910d = new C0821s<>(true);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final i0<T, Object> f8911a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f8912b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f8913c;

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.s$a */
    /* JADX INFO: compiled from: FieldSet.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f8914a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f8915b;

        static {
            int[] iArr = new int[q0.b.values().length];
            f8915b = iArr;
            try {
                iArr[q0.b.f8875c.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f8915b[q0.b.f8876d.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f8915b[q0.b.f8877e.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f8915b[q0.b.f8878f.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f8915b[q0.b.f8879g.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f8915b[q0.b.f8880h.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f8915b[q0.b.f8881i.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f8915b[q0.b.f8882j.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f8915b[q0.b.f8884l.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f8915b[q0.b.f8885m.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f8915b[q0.b.f8883k.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f8915b[q0.b.f8886n.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f8915b[q0.b.f8887o.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f8915b[q0.b.f8889q.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f8915b[q0.b.f8890r.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f8915b[q0.b.f8891s.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f8915b[q0.b.f8892t.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f8915b[q0.b.f8888p.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            int[] iArr2 = new int[q0.c.values().length];
            f8914a = iArr2;
            try {
                iArr2[q0.c.INT.ordinal()] = 1;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                f8914a[q0.c.LONG.ordinal()] = 2;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                f8914a[q0.c.FLOAT.ordinal()] = 3;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                f8914a[q0.c.DOUBLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                f8914a[q0.c.BOOLEAN.ordinal()] = 5;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                f8914a[q0.c.STRING.ordinal()] = 6;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                f8914a[q0.c.BYTE_STRING.ordinal()] = 7;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                f8914a[q0.c.ENUM.ordinal()] = 8;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                f8914a[q0.c.MESSAGE.ordinal()] = 9;
            } catch (NoSuchFieldError unused27) {
            }
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.s$b */
    /* JADX INFO: compiled from: FieldSet.java */
    public interface b<T extends b<T>> extends Comparable<T> {
        P.a B(P.a aVar, P p5);

        q0.c getLiteJavaType();

        q0.b getLiteType();

        int getNumber();

        boolean isPacked();

        boolean isRepeated();
    }

    private C0821s() {
        this.f8911a = i0.r();
    }

    static void A(CodedOutputStream codedOutputStream, q0.b bVar, int i5, Object obj) throws IOException {
        if (bVar == q0.b.f8884l) {
            codedOutputStream.z0(i5, (P) obj);
        } else {
            codedOutputStream.V0(i5, m(bVar, false));
            B(codedOutputStream, bVar, obj);
        }
    }

    static void B(CodedOutputStream codedOutputStream, q0.b bVar, Object obj) throws IOException {
        switch (a.f8915b[bVar.ordinal()]) {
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
            case p123z0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                codedOutputStream.w0(((Long) obj).longValue());
                break;
            case p123z0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                codedOutputStream.u0(((Integer) obj).intValue());
                break;
            case p123z0.e.BYTES_FIELD_NUMBER /* 8 */:
                codedOutputStream.k0(((Boolean) obj).booleanValue());
                break;
            case 9:
                codedOutputStream.B0((P) obj);
                break;
            case 10:
                codedOutputStream.I0((P) obj);
                break;
            case 11:
                if (!(obj instanceof AbstractC0810g)) {
                    codedOutputStream.U0((String) obj);
                } else {
                    codedOutputStream.o0((AbstractC0810g) obj);
                }
                break;
            case 12:
                if (!(obj instanceof AbstractC0810g)) {
                    codedOutputStream.l0((byte[]) obj);
                } else {
                    codedOutputStream.o0((AbstractC0810g) obj);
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
                if (!(obj instanceof C0827y.c)) {
                    codedOutputStream.s0(((Integer) obj).intValue());
                } else {
                    codedOutputStream.s0(((C0827y.c) obj).getNumber());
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

    static int d(q0.b bVar, int i5, Object obj) {
        int iU = CodedOutputStream.U(i5);
        if (bVar == q0.b.f8884l) {
            iU *= 2;
        }
        return iU + e(bVar, obj);
    }

    static int e(q0.b bVar, Object obj) {
        switch (a.f8915b[bVar.ordinal()]) {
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
            case p123z0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                return CodedOutputStream.p(((Long) obj).longValue());
            case p123z0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                return CodedOutputStream.n(((Integer) obj).intValue());
            case p123z0.e.BYTES_FIELD_NUMBER /* 8 */:
                return CodedOutputStream.e(((Boolean) obj).booleanValue());
            case 9:
                return CodedOutputStream.t((P) obj);
            case 10:
                return obj instanceof A ? CodedOutputStream.B((A) obj) : CodedOutputStream.G((P) obj);
            case 11:
                return obj instanceof AbstractC0810g ? CodedOutputStream.h((AbstractC0810g) obj) : CodedOutputStream.T((String) obj);
            case 12:
                return obj instanceof AbstractC0810g ? CodedOutputStream.h((AbstractC0810g) obj) : CodedOutputStream.f((byte[]) obj);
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
                return obj instanceof C0827y.c ? CodedOutputStream.l(((C0827y.c) obj).getNumber()) : CodedOutputStream.l(((Integer) obj).intValue());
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
        int i5 = 0;
        if (!bVar.isPacked()) {
            int iD = 0;
            while (i5 < size) {
                iD += d(liteType, number, list.get(i5));
                i5++;
            }
            return iD;
        }
        if (list.isEmpty()) {
            return 0;
        }
        int iE = 0;
        while (i5 < size) {
            iE += e(liteType, list.get(i5));
            i5++;
        }
        return CodedOutputStream.U(number) + iE + CodedOutputStream.W(iE);
    }

    public static <T extends b<T>> C0821s<T> h() {
        return (C0821s<T>) f8910d;
    }

    private int k(Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        Object value = entry.getValue();
        if (key.getLiteJavaType() != q0.c.MESSAGE || key.isRepeated() || key.isPacked()) {
            return f(key, value);
        }
        return value instanceof A ? CodedOutputStream.z(entry.getKey().getNumber(), (A) value) : CodedOutputStream.D(entry.getKey().getNumber(), (P) value);
    }

    static int m(q0.b bVar, boolean z4) {
        if (z4) {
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
        for (int i5 = 0; i5 < size; i5++) {
            if (!r(list.get(i5))) {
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
        C0827y.a(obj);
        switch (a.f8914a[bVar.a().ordinal()]) {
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
            case p123z0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                return obj instanceof String;
            case p123z0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                return (obj instanceof AbstractC0810g) || (obj instanceof byte[]);
            case p123z0.e.BYTES_FIELD_NUMBER /* 8 */:
                return (obj instanceof Integer) || (obj instanceof C0827y.c);
            case 9:
                return (obj instanceof P) || (obj instanceof A);
            default:
                return false;
        }
    }

    private void w(Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        Object value = entry.getValue();
        boolean z4 = value instanceof A;
        if (key.isRepeated()) {
            if (z4) {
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
            this.f8911a.put(key, objI);
            return;
        }
        if (key.getLiteJavaType() != q0.c.MESSAGE) {
            if (z4) {
                throw new IllegalStateException("Lazy fields must be message-valued");
            }
            this.f8911a.put(key, c(value));
            return;
        }
        Object objI2 = i(key);
        if (objI2 == null) {
            this.f8911a.put(key, c(value));
            if (z4) {
                this.f8913c = true;
                return;
            }
            return;
        }
        if (z4) {
            value = ((A) value).f();
        }
        this.f8911a.put(key, key.B(((P) objI2).toBuilder(), (P) value).build());
    }

    public static <T extends b<T>> C0821s<T> x() {
        return new C0821s<>();
    }

    private void z(T t5, Object obj) {
        if (!s(t5.getLiteType(), obj)) {
            throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(t5.getNumber()), t5.getLiteType().a(), obj.getClass().getName()));
        }
    }

    public void a(T t5, Object obj) {
        List arrayList;
        if (!t5.isRepeated()) {
            throw new IllegalArgumentException("addRepeatedField() can only be called on repeated fields.");
        }
        z(t5, obj);
        Object objI = i(t5);
        if (objI == null) {
            arrayList = new ArrayList();
            this.f8911a.put(t5, arrayList);
        } else {
            arrayList = (List) objI;
        }
        arrayList.add(obj);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C0821s<T> clone() {
        C0821s<T> c0821sX = x();
        int iL = this.f8911a.l();
        for (int i5 = 0; i5 < iL; i5++) {
            Map.Entry<K, Object> entryK = this.f8911a.k(i5);
            c0821sX.y((b) entryK.getKey(), entryK.getValue());
        }
        Iterator it = this.f8911a.n().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            c0821sX.y((b) entry.getKey(), entry.getValue());
        }
        c0821sX.f8913c = this.f8913c;
        return c0821sX;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0821s) {
            return this.f8911a.equals(((C0821s) obj).f8911a);
        }
        return false;
    }

    Iterator<Map.Entry<T, Object>> g() {
        if (n()) {
            return Collections.emptyIterator();
        }
        return this.f8913c ? new A.c(this.f8911a.h().iterator()) : this.f8911a.h().iterator();
    }

    public int hashCode() {
        return this.f8911a.hashCode();
    }

    public Object i(T t5) {
        Object obj = this.f8911a.get(t5);
        return obj instanceof A ? ((A) obj).f() : obj;
    }

    public int j() {
        int iL = this.f8911a.l();
        int iK = 0;
        for (int i5 = 0; i5 < iL; i5++) {
            iK += k(this.f8911a.k(i5));
        }
        Iterator it = this.f8911a.n().iterator();
        while (it.hasNext()) {
            iK += k((Map.Entry) it.next());
        }
        return iK;
    }

    public int l() {
        int iL = this.f8911a.l();
        int iF = 0;
        for (int i5 = 0; i5 < iL; i5++) {
            Map.Entry<K, Object> entryK = this.f8911a.k(i5);
            iF += f((b) entryK.getKey(), entryK.getValue());
        }
        Iterator it = this.f8911a.n().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            iF += f((b) entry.getKey(), entry.getValue());
        }
        return iF;
    }

    boolean n() {
        return this.f8911a.isEmpty();
    }

    public boolean o() {
        return this.f8912b;
    }

    public boolean p() {
        int iL = this.f8911a.l();
        for (int i5 = 0; i5 < iL; i5++) {
            if (!q(this.f8911a.k(i5))) {
                return false;
            }
        }
        Iterator it = this.f8911a.n().iterator();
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
        return this.f8913c ? new A.c(this.f8911a.entrySet().iterator()) : this.f8911a.entrySet().iterator();
    }

    public void u() {
        if (this.f8912b) {
            return;
        }
        int iL = this.f8911a.l();
        for (int i5 = 0; i5 < iL; i5++) {
            Map.Entry<K, Object> entryK = this.f8911a.k(i5);
            if (entryK.getValue() instanceof AbstractC0825w) {
                ((AbstractC0825w) entryK.getValue()).C();
            }
        }
        this.f8911a.q();
        this.f8912b = true;
    }

    public void v(C0821s<T> c0821s) {
        int iL = c0821s.f8911a.l();
        for (int i5 = 0; i5 < iL; i5++) {
            w(c0821s.f8911a.k(i5));
        }
        Iterator it = c0821s.f8911a.n().iterator();
        while (it.hasNext()) {
            w((Map.Entry) it.next());
        }
    }

    public void y(T t5, Object obj) {
        if (!t5.isRepeated()) {
            z(t5, obj);
        } else {
            if (!(obj instanceof List)) {
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            }
            ArrayList arrayList = new ArrayList();
            arrayList.addAll((List) obj);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                z(t5, it.next());
            }
            obj = arrayList;
        }
        if (obj instanceof A) {
            this.f8913c = true;
        }
        this.f8911a.put(t5, obj);
    }

    private C0821s(boolean z4) {
        this(i0.r());
        u();
    }

    private C0821s(i0<T, Object> i0Var) {
        this.f8911a = i0Var;
        u();
    }
}
