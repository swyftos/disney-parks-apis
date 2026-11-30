package com.google.protobuf;

import com.google.protobuf.u.b;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
final class u<T extends b<T>> {
    private static final u d = new u(true);
    private final i1<T, Object> a;
    private boolean b;
    private boolean c;

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;
        static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[s1.b.values().length];
            b = iArr;
            try {
                iArr[s1.b.DOUBLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                b[s1.b.FLOAT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                b[s1.b.INT64.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                b[s1.b.UINT64.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                b[s1.b.INT32.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                b[s1.b.FIXED64.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                b[s1.b.FIXED32.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                b[s1.b.BOOL.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                b[s1.b.GROUP.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                b[s1.b.MESSAGE.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                b[s1.b.STRING.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                b[s1.b.BYTES.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                b[s1.b.UINT32.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                b[s1.b.SFIXED32.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                b[s1.b.SFIXED64.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                b[s1.b.SINT32.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                b[s1.b.SINT64.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                b[s1.b.ENUM.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            int[] iArr2 = new int[s1.c.values().length];
            a = iArr2;
            try {
                iArr2[s1.c.INT.ordinal()] = 1;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                a[s1.c.LONG.ordinal()] = 2;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                a[s1.c.FLOAT.ordinal()] = 3;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                a[s1.c.DOUBLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                a[s1.c.BOOLEAN.ordinal()] = 5;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                a[s1.c.STRING.ordinal()] = 6;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                a[s1.c.BYTE_STRING.ordinal()] = 7;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                a[s1.c.ENUM.ordinal()] = 8;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                a[s1.c.MESSAGE.ordinal()] = 9;
            } catch (NoSuchFieldError unused27) {
            }
        }
    }

    public interface b<T extends b<T>> extends Comparable<T> {
        q0.a a(q0.a aVar, q0 q0Var);

        s1.c getLiteJavaType();

        s1.b getLiteType();

        int getNumber();

        boolean isPacked();

        boolean isRepeated();
    }

    private u() {
        this.a = i1.t(16);
    }

    static void A(k kVar, s1.b bVar, int i, Object obj) throws IOException {
        if (bVar == s1.b.GROUP) {
            kVar.w0(i, (q0) obj);
        } else {
            kVar.S0(i, m(bVar, false));
            B(kVar, bVar, obj);
        }
    }

    static void B(k kVar, s1.b bVar, Object obj) throws IOException {
        switch (a.b[bVar.ordinal()]) {
            case 1:
                kVar.n0(((Double) obj).doubleValue());
                break;
            case 2:
                kVar.v0(((Float) obj).floatValue());
                break;
            case 3:
                kVar.D0(((Long) obj).longValue());
                break;
            case 4:
                kVar.W0(((Long) obj).longValue());
                break;
            case 5:
                kVar.B0(((Integer) obj).intValue());
                break;
            case 6:
                kVar.t0(((Long) obj).longValue());
                break;
            case 7:
                kVar.r0(((Integer) obj).intValue());
                break;
            case Field.PACKED_FIELD_NUMBER /* 8 */:
                kVar.h0(((Boolean) obj).booleanValue());
                break;
            case Field.OPTIONS_FIELD_NUMBER /* 9 */:
                kVar.y0((q0) obj);
                break;
            case Field.JSON_NAME_FIELD_NUMBER /* 10 */:
                kVar.F0((q0) obj);
                break;
            case Field.DEFAULT_VALUE_FIELD_NUMBER /* 11 */:
                if (!(obj instanceof h)) {
                    kVar.R0((String) obj);
                } else {
                    kVar.l0((h) obj);
                }
                break;
            case 12:
                if (!(obj instanceof h)) {
                    kVar.i0((byte[]) obj);
                } else {
                    kVar.l0((h) obj);
                }
                break;
            case 13:
                kVar.U0(((Integer) obj).intValue());
                break;
            case 14:
                kVar.J0(((Integer) obj).intValue());
                break;
            case 15:
                kVar.L0(((Long) obj).longValue());
                break;
            case 16:
                kVar.N0(((Integer) obj).intValue());
                break;
            case 17:
                kVar.P0(((Long) obj).longValue());
                break;
            case 18:
                if (!(obj instanceof z.c)) {
                    kVar.p0(((Integer) obj).intValue());
                } else {
                    kVar.p0(((z.c) obj).getNumber());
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

    static int d(s1.b bVar, int i, Object obj) {
        int iT = k.T(i);
        if (bVar == s1.b.GROUP) {
            iT *= 2;
        }
        return iT + e(bVar, obj);
    }

    static int e(s1.b bVar, Object obj) {
        switch (a.b[bVar.ordinal()]) {
            case 1:
                return k.j(((Double) obj).doubleValue());
            case 2:
                return k.r(((Float) obj).floatValue());
            case 3:
                return k.y(((Long) obj).longValue());
            case 4:
                return k.X(((Long) obj).longValue());
            case 5:
                return k.w(((Integer) obj).intValue());
            case 6:
                return k.p(((Long) obj).longValue());
            case 7:
                return k.n(((Integer) obj).intValue());
            case Field.PACKED_FIELD_NUMBER /* 8 */:
                return k.e(((Boolean) obj).booleanValue());
            case Field.OPTIONS_FIELD_NUMBER /* 9 */:
                return k.t((q0) obj);
            case Field.JSON_NAME_FIELD_NUMBER /* 10 */:
                return obj instanceof c0 ? k.B((c0) obj) : k.G((q0) obj);
            case Field.DEFAULT_VALUE_FIELD_NUMBER /* 11 */:
                return obj instanceof h ? k.h((h) obj) : k.S((String) obj);
            case 12:
                return obj instanceof h ? k.h((h) obj) : k.f((byte[]) obj);
            case 13:
                return k.V(((Integer) obj).intValue());
            case 14:
                return k.K(((Integer) obj).intValue());
            case 15:
                return k.M(((Long) obj).longValue());
            case 16:
                return k.O(((Integer) obj).intValue());
            case 17:
                return k.Q(((Long) obj).longValue());
            case 18:
                return obj instanceof z.c ? k.l(((z.c) obj).getNumber()) : k.l(((Integer) obj).intValue());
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
        int iD = 0;
        if (!bVar.isPacked()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                iD += d(liteType, number, it.next());
            }
            return iD;
        }
        if (list.isEmpty()) {
            return 0;
        }
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            iD += e(liteType, it2.next());
        }
        return k.T(number) + iD + k.V(iD);
    }

    public static <T extends b<T>> u<T> h() {
        return d;
    }

    private int k(Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        Object value = entry.getValue();
        if (key.getLiteJavaType() != s1.c.MESSAGE || key.isRepeated() || key.isPacked()) {
            return f(key, value);
        }
        return value instanceof c0 ? k.z(entry.getKey().getNumber(), (c0) value) : k.D(entry.getKey().getNumber(), (q0) value);
    }

    static int m(s1.b bVar, boolean z) {
        if (z) {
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
        Iterator it = ((List) entry.getValue()).iterator();
        while (it.hasNext()) {
            if (!r(it.next())) {
                return false;
            }
        }
        return true;
    }

    private static boolean r(Object obj) {
        if (obj instanceof r0) {
            return ((r0) obj).isInitialized();
        }
        if (obj instanceof c0) {
            return true;
        }
        throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
    }

    private static boolean s(s1.b bVar, Object obj) {
        z.a(obj);
        switch (a.a[bVar.getJavaType().ordinal()]) {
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
                return (obj instanceof h) || (obj instanceof byte[]);
            case Field.PACKED_FIELD_NUMBER /* 8 */:
                return (obj instanceof Integer) || (obj instanceof z.c);
            case Field.OPTIONS_FIELD_NUMBER /* 9 */:
                return (obj instanceof q0) || (obj instanceof c0);
            default:
                return false;
        }
    }

    private void w(Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        Object value = entry.getValue();
        if (value instanceof c0) {
            value = ((c0) value).f();
        }
        if (key.isRepeated()) {
            Object objI = i(key);
            if (objI == null) {
                objI = new ArrayList();
            }
            Iterator it = ((List) value).iterator();
            while (it.hasNext()) {
                ((List) objI).add(c(it.next()));
            }
            this.a.put(key, objI);
            return;
        }
        if (key.getLiteJavaType() != s1.c.MESSAGE) {
            this.a.put(key, c(value));
            return;
        }
        Object objI2 = i(key);
        if (objI2 == null) {
            this.a.put(key, c(value));
        } else {
            this.a.put(key, key.a(((q0) objI2).toBuilder(), (q0) value).build());
        }
    }

    public static <T extends b<T>> u<T> x() {
        return new u<>();
    }

    private void z(T t, Object obj) {
        if (!s(t.getLiteType(), obj)) {
            throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(t.getNumber()), t.getLiteType().getJavaType(), obj.getClass().getName()));
        }
    }

    public void a(T t, Object obj) {
        List arrayList;
        if (!t.isRepeated()) {
            throw new IllegalArgumentException("addRepeatedField() can only be called on repeated fields.");
        }
        z(t, obj);
        Object objI = i(t);
        if (objI == null) {
            arrayList = new ArrayList();
            this.a.put(t, arrayList);
        } else {
            arrayList = (List) objI;
        }
        arrayList.add(obj);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public u<T> clone() {
        u<T> uVarX = x();
        for (int i = 0; i < this.a.n(); i++) {
            Map.Entry<K, Object> entryM = this.a.m(i);
            uVarX.y((b) entryM.getKey(), entryM.getValue());
        }
        Iterator it = this.a.p().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            uVarX.y((b) entry.getKey(), entry.getValue());
        }
        uVarX.c = this.c;
        return uVarX;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof u) {
            return this.a.equals(((u) obj).a);
        }
        return false;
    }

    Iterator<Map.Entry<T, Object>> g() {
        return this.c ? new c0.c(this.a.k().iterator()) : this.a.k().iterator();
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public Object i(T t) {
        Object obj = this.a.get(t);
        return obj instanceof c0 ? ((c0) obj).f() : obj;
    }

    public int j() {
        int iK = 0;
        for (int i = 0; i < this.a.n(); i++) {
            iK += k(this.a.m(i));
        }
        Iterator it = this.a.p().iterator();
        while (it.hasNext()) {
            iK += k((Map.Entry) it.next());
        }
        return iK;
    }

    public int l() {
        int iF = 0;
        for (int i = 0; i < this.a.n(); i++) {
            Map.Entry<K, Object> entryM = this.a.m(i);
            iF += f((b) entryM.getKey(), entryM.getValue());
        }
        Iterator it = this.a.p().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            iF += f((b) entry.getKey(), entry.getValue());
        }
        return iF;
    }

    boolean n() {
        return this.a.isEmpty();
    }

    public boolean o() {
        return this.b;
    }

    public boolean p() {
        for (int i = 0; i < this.a.n(); i++) {
            if (!q(this.a.m(i))) {
                return false;
            }
        }
        Iterator it = this.a.p().iterator();
        while (it.hasNext()) {
            if (!q((Map.Entry) it.next())) {
                return false;
            }
        }
        return true;
    }

    public Iterator<Map.Entry<T, Object>> t() {
        return this.c ? new c0.c(this.a.entrySet().iterator()) : this.a.entrySet().iterator();
    }

    public void u() {
        if (this.b) {
            return;
        }
        for (int i = 0; i < this.a.n(); i++) {
            Map.Entry<K, Object> entryM = this.a.m(i);
            if (entryM.getValue() instanceof GeneratedMessageLite) {
                ((GeneratedMessageLite) entryM.getValue()).makeImmutable();
            }
        }
        this.a.s();
        this.b = true;
    }

    public void v(u<T> uVar) {
        for (int i = 0; i < uVar.a.n(); i++) {
            w(uVar.a.m(i));
        }
        Iterator it = uVar.a.p().iterator();
        while (it.hasNext()) {
            w((Map.Entry) it.next());
        }
    }

    public void y(T t, Object obj) {
        if (!t.isRepeated()) {
            z(t, obj);
        } else {
            if (!(obj instanceof List)) {
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            }
            ArrayList arrayList = new ArrayList();
            arrayList.addAll((List) obj);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                z(t, it.next());
            }
            obj = arrayList;
        }
        if (obj instanceof c0) {
            this.c = true;
        }
        this.a.put(t, obj);
    }

    private u(boolean z) {
        this(i1.t(0));
        u();
    }

    private u(i1<T, Object> i1Var) {
        this.a = i1Var;
        u();
    }
}
