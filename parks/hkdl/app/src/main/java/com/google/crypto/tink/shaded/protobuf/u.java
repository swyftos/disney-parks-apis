package com.google.crypto.tink.shaded.protobuf;

import com.google.crypto.tink.shaded.protobuf.u.b;
import com.google.protobuf.Field;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
final class u<T extends b<T>> {
    private static final u<?> d = new u<>(true);
    private final j1<T, Object> a;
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
        s1.c getLiteJavaType();

        s1.b getLiteType();

        int getNumber();

        s0.a i(s0.a aVar, s0 s0Var);

        boolean isPacked();

        boolean isRepeated();
    }

    private u() {
        this.a = j1.t();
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
                return k.t((s0) obj);
            case Field.JSON_NAME_FIELD_NUMBER /* 10 */:
                return obj instanceof d0 ? k.B((d0) obj) : k.G((s0) obj);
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
                return obj instanceof a0.c ? k.l(((a0.c) obj).getNumber()) : k.l(((Integer) obj).intValue());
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
        int i = 0;
        if (!bVar.isPacked()) {
            int iD = 0;
            while (i < size) {
                iD += d(liteType, number, list.get(i));
                i++;
            }
            return iD;
        }
        if (list.isEmpty()) {
            return 0;
        }
        int iE = 0;
        while (i < size) {
            iE += e(liteType, list.get(i));
            i++;
        }
        return k.T(number) + iE + k.V(iE);
    }

    public static <T extends b<T>> u<T> h() {
        return (u<T>) d;
    }

    private int k(Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        Object value = entry.getValue();
        if (key.getLiteJavaType() != s1.c.MESSAGE || key.isRepeated() || key.isPacked()) {
            return f(key, value);
        }
        return value instanceof d0 ? k.z(entry.getKey().getNumber(), (d0) value) : k.D(entry.getKey().getNumber(), (s0) value);
    }

    private static <T extends b<T>> boolean p(Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        if (key.getLiteJavaType() != s1.c.MESSAGE) {
            return true;
        }
        if (!key.isRepeated()) {
            return q(entry.getValue());
        }
        List list = (List) entry.getValue();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (!q(list.get(i))) {
                return false;
            }
        }
        return true;
    }

    private static boolean q(Object obj) {
        if (obj instanceof t0) {
            return ((t0) obj).isInitialized();
        }
        if (obj instanceof d0) {
            return true;
        }
        throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
    }

    private static boolean r(s1.b bVar, Object obj) {
        a0.a(obj);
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
                return (obj instanceof Integer) || (obj instanceof a0.c);
            case Field.OPTIONS_FIELD_NUMBER /* 9 */:
                return (obj instanceof s0) || (obj instanceof d0);
            default:
                return false;
        }
    }

    private void v(Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        Object value = entry.getValue();
        boolean z = value instanceof d0;
        if (key.isRepeated()) {
            if (z) {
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
            this.a.u(key, objI);
            return;
        }
        if (key.getLiteJavaType() != s1.c.MESSAGE) {
            if (z) {
                throw new IllegalStateException("Lazy fields must be message-valued");
            }
            this.a.u(key, c(value));
            return;
        }
        Object objI2 = i(key);
        if (objI2 == null) {
            this.a.u(key, c(value));
            if (z) {
                this.c = true;
                return;
            }
            return;
        }
        if (z) {
            value = ((d0) value).f();
        }
        this.a.u(key, key.i(((s0) objI2).toBuilder(), (s0) value).build());
    }

    public static <T extends b<T>> u<T> w() {
        return new u<>();
    }

    private void y(T t, Object obj) {
        if (!r(t.getLiteType(), obj)) {
            throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(t.getNumber()), t.getLiteType().getJavaType(), obj.getClass().getName()));
        }
    }

    public void a(T t, Object obj) {
        List arrayList;
        if (!t.isRepeated()) {
            throw new IllegalArgumentException("addRepeatedField() can only be called on repeated fields.");
        }
        y(t, obj);
        Object objI = i(t);
        if (objI == null) {
            arrayList = new ArrayList();
            this.a.u(t, arrayList);
        } else {
            arrayList = (List) objI;
        }
        arrayList.add(obj);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public u<T> clone() {
        u<T> uVarW = w();
        int iN = this.a.n();
        for (int i = 0; i < iN; i++) {
            Map.Entry<K, Object> entryM = this.a.m(i);
            uVarW.x((b) entryM.getKey(), entryM.getValue());
        }
        Iterator it = this.a.p().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            uVarW.x((b) entry.getKey(), entry.getValue());
        }
        uVarW.c = this.c;
        return uVarW;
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
        if (m()) {
            return Collections.emptyIterator();
        }
        return this.c ? new d0.c(this.a.k().iterator()) : this.a.k().iterator();
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public Object i(T t) {
        Object obj = this.a.get(t);
        return obj instanceof d0 ? ((d0) obj).f() : obj;
    }

    public int j() {
        int iN = this.a.n();
        int iK = 0;
        for (int i = 0; i < iN; i++) {
            iK += k(this.a.m(i));
        }
        Iterator it = this.a.p().iterator();
        while (it.hasNext()) {
            iK += k((Map.Entry) it.next());
        }
        return iK;
    }

    public int l() {
        int iN = this.a.n();
        int iF = 0;
        for (int i = 0; i < iN; i++) {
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

    boolean m() {
        return this.a.isEmpty();
    }

    public boolean n() {
        return this.b;
    }

    public boolean o() {
        int iN = this.a.n();
        for (int i = 0; i < iN; i++) {
            if (!p(this.a.m(i))) {
                return false;
            }
        }
        Iterator it = this.a.p().iterator();
        while (it.hasNext()) {
            if (!p((Map.Entry) it.next())) {
                return false;
            }
        }
        return true;
    }

    public Iterator<Map.Entry<T, Object>> s() {
        if (m()) {
            return Collections.emptyIterator();
        }
        return this.c ? new d0.c(this.a.entrySet().iterator()) : this.a.entrySet().iterator();
    }

    public void t() {
        if (this.b) {
            return;
        }
        int iN = this.a.n();
        for (int i = 0; i < iN; i++) {
            Map.Entry<K, Object> entryM = this.a.m(i);
            if (entryM.getValue() instanceof y) {
                ((y) entryM.getValue()).B();
            }
        }
        this.a.s();
        this.b = true;
    }

    public void u(u<T> uVar) {
        int iN = uVar.a.n();
        for (int i = 0; i < iN; i++) {
            v(uVar.a.m(i));
        }
        Iterator it = uVar.a.p().iterator();
        while (it.hasNext()) {
            v((Map.Entry) it.next());
        }
    }

    public void x(T t, Object obj) {
        if (!t.isRepeated()) {
            y(t, obj);
        } else {
            if (!(obj instanceof List)) {
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            }
            ArrayList arrayList = new ArrayList();
            arrayList.addAll((List) obj);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                y(t, it.next());
            }
            obj = arrayList;
        }
        if (obj instanceof d0) {
            this.c = true;
        }
        this.a.u(t, obj);
    }

    private u(boolean z) {
        this(j1.t());
        t();
    }

    private u(j1<T, Object> j1Var) {
        this.a = j1Var;
        t();
    }
}
