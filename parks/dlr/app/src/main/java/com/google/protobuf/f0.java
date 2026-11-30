package com.google.protobuf;

import com.google.protobuf.f0.c;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
final class f0<T extends c<T>> {
    private static final f0 d = new f0(true);
    private final m2<T, Object> a;
    private boolean b;
    private boolean c;

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;
        static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[e3.b.values().length];
            b = iArr;
            try {
                iArr[e3.b.DOUBLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                b[e3.b.FLOAT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                b[e3.b.INT64.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                b[e3.b.UINT64.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                b[e3.b.INT32.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                b[e3.b.FIXED64.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                b[e3.b.FIXED32.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                b[e3.b.BOOL.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                b[e3.b.GROUP.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                b[e3.b.MESSAGE.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                b[e3.b.STRING.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                b[e3.b.BYTES.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                b[e3.b.UINT32.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                b[e3.b.SFIXED32.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                b[e3.b.SFIXED64.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                b[e3.b.SINT32.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                b[e3.b.SINT64.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                b[e3.b.ENUM.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            int[] iArr2 = new int[e3.c.values().length];
            a = iArr2;
            try {
                iArr2[e3.c.INT.ordinal()] = 1;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                a[e3.c.LONG.ordinal()] = 2;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                a[e3.c.FLOAT.ordinal()] = 3;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                a[e3.c.DOUBLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                a[e3.c.BOOLEAN.ordinal()] = 5;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                a[e3.c.STRING.ordinal()] = 6;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                a[e3.c.BYTE_STRING.ordinal()] = 7;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                a[e3.c.ENUM.ordinal()] = 8;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                a[e3.c.MESSAGE.ordinal()] = 9;
            } catch (NoSuchFieldError unused27) {
            }
        }
    }

    static final class b<T extends c<T>> {
        private m2<T, Object> a;
        private boolean b;
        private boolean c;
        private boolean d;

        /* synthetic */ b(a aVar) {
            this();
        }

        private f0<T> c(boolean z) {
            if (this.a.isEmpty()) {
                return f0.p();
            }
            this.c = false;
            m2<T, Object> m2VarI = this.a;
            if (this.d) {
                m2VarI = f0.i(m2VarI, false);
                s(m2VarI, z);
            }
            f0<T> f0Var = new f0<>(m2VarI, null);
            ((f0) f0Var).c = this.b;
            return f0Var;
        }

        private void f() {
            if (this.c) {
                return;
            }
            this.a = f0.i(this.a, true);
            this.c = true;
        }

        private void p(Map.Entry<T, Object> entry) {
            T key = entry.getKey();
            Object value = entry.getValue();
            if (value instanceof r0) {
                value = ((r0) value).g();
            }
            if (key.isRepeated()) {
                List arrayList = (List) i(key);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    this.a.u(key, arrayList);
                }
                Iterator it = ((List) value).iterator();
                while (it.hasNext()) {
                    arrayList.add(f0.k(it.next()));
                }
                return;
            }
            if (key.getLiteJavaType() != e3.c.MESSAGE) {
                this.a.u(key, f0.k(value));
                return;
            }
            Object objI = i(key);
            if (objI == null) {
                this.a.u(key, f0.k(value));
            } else if (objI instanceof k1.a) {
                key.b((k1.a) objI, (k1) value);
            } else {
                this.a.u(key, key.b(((k1) objI).toBuilder(), (k1) value).build());
            }
        }

        private static Object q(Object obj, boolean z) {
            if (!(obj instanceof k1.a)) {
                return obj;
            }
            k1.a aVar = (k1.a) obj;
            return z ? aVar.buildPartial() : aVar.build();
        }

        private static <T extends c<T>> Object r(T t, Object obj, boolean z) {
            if (obj == null || t.getLiteJavaType() != e3.c.MESSAGE) {
                return obj;
            }
            if (!t.isRepeated()) {
                return q(obj, z);
            }
            if (!(obj instanceof List)) {
                throw new IllegalStateException("Repeated field should contains a List but actually contains type: " + obj.getClass());
            }
            List arrayList = (List) obj;
            for (int i = 0; i < arrayList.size(); i++) {
                Object obj2 = arrayList.get(i);
                Object objQ = q(obj2, z);
                if (objQ != obj2) {
                    if (arrayList == obj) {
                        arrayList = new ArrayList(arrayList);
                    }
                    arrayList.set(i, objQ);
                }
            }
            return arrayList;
        }

        private static <T extends c<T>> void s(m2<T, Object> m2Var, boolean z) {
            for (int i = 0; i < m2Var.n(); i++) {
                t(m2Var.m(i), z);
            }
            Iterator it = m2Var.p().iterator();
            while (it.hasNext()) {
                t((Map.Entry) it.next(), z);
            }
        }

        private static <T extends c<T>> void t(Map.Entry<T, Object> entry, boolean z) {
            entry.setValue(r(entry.getKey(), entry.getValue(), z));
        }

        private void w(T t, Object obj) {
            if (f0.E(t.getLiteType(), obj)) {
                return;
            }
            if (t.getLiteType().getJavaType() != e3.c.MESSAGE || !(obj instanceof k1.a)) {
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(t.getNumber()), t.getLiteType().getJavaType(), obj.getClass().getName()));
            }
        }

        public void a(T t, Object obj) {
            List arrayList;
            f();
            if (!t.isRepeated()) {
                throw new IllegalArgumentException("addRepeatedField() can only be called on repeated fields.");
            }
            this.d = this.d || (obj instanceof k1.a);
            w(t, obj);
            Object objI = i(t);
            if (objI == null) {
                arrayList = new ArrayList();
                this.a.u(t, arrayList);
            } else {
                arrayList = (List) objI;
            }
            arrayList.add(obj);
        }

        public f0<T> b() {
            return c(false);
        }

        public f0<T> d() {
            return c(true);
        }

        public void e(T t) {
            f();
            this.a.remove(t);
            if (this.a.isEmpty()) {
                this.b = false;
            }
        }

        public Map<T, Object> g() {
            if (!this.b) {
                boolean zR = this.a.r();
                m2<T, Object> m2Var = this.a;
                return zR ? m2Var : Collections.unmodifiableMap(m2Var);
            }
            m2 m2VarI = f0.i(this.a, false);
            if (this.a.r()) {
                m2VarI.s();
                return m2VarI;
            }
            s(m2VarI, true);
            return m2VarI;
        }

        public Object h(T t) {
            return r(t, i(t), true);
        }

        Object i(T t) {
            Object obj = this.a.get(t);
            return obj instanceof r0 ? ((r0) obj).g() : obj;
        }

        public Object j(T t, int i) {
            if (this.d) {
                f();
            }
            return q(k(t, i), true);
        }

        Object k(T t, int i) {
            if (!t.isRepeated()) {
                throw new IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
            }
            Object objI = i(t);
            if (objI != null) {
                return ((List) objI).get(i);
            }
            throw new IndexOutOfBoundsException();
        }

        public int l(T t) {
            if (!t.isRepeated()) {
                throw new IllegalArgumentException("getRepeatedFieldCount() can only be called on repeated fields.");
            }
            Object objI = i(t);
            if (objI == null) {
                return 0;
            }
            return ((List) objI).size();
        }

        public boolean m(T t) {
            if (t.isRepeated()) {
                throw new IllegalArgumentException("hasField() can only be called on non-repeated fields.");
            }
            return this.a.get(t) != null;
        }

        public boolean n() {
            for (int i = 0; i < this.a.n(); i++) {
                if (!f0.C(this.a.m(i))) {
                    return false;
                }
            }
            Iterator it = this.a.p().iterator();
            while (it.hasNext()) {
                if (!f0.C((Map.Entry) it.next())) {
                    return false;
                }
            }
            return true;
        }

        public void o(f0<T> f0Var) {
            f();
            for (int i = 0; i < ((f0) f0Var).a.n(); i++) {
                p(((f0) f0Var).a.m(i));
            }
            Iterator it = ((f0) f0Var).a.p().iterator();
            while (it.hasNext()) {
                p((Map.Entry) it.next());
            }
        }

        public void u(T t, Object obj) {
            f();
            if (!t.isRepeated()) {
                w(t, obj);
            } else {
                if (!(obj instanceof List)) {
                    throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
                }
                ArrayList arrayList = new ArrayList((List) obj);
                for (Object obj2 : arrayList) {
                    w(t, obj2);
                    this.d = this.d || (obj2 instanceof k1.a);
                }
                obj = arrayList;
            }
            if (obj instanceof r0) {
                this.b = true;
            }
            this.d = this.d || (obj instanceof k1.a);
            this.a.u(t, obj);
        }

        public void v(T t, int i, Object obj) {
            f();
            if (!t.isRepeated()) {
                throw new IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
            }
            this.d = this.d || (obj instanceof k1.a);
            Object objI = i(t);
            if (objI == null) {
                throw new IndexOutOfBoundsException();
            }
            w(t, obj);
            ((List) objI).set(i, obj);
        }

        private b() {
            this(m2.t(16));
        }

        private b(m2<T, Object> m2Var) {
            this.a = m2Var;
            this.c = true;
        }
    }

    public interface c<T extends c<T>> extends Comparable<T> {
        k1.a b(k1.a aVar, k1 k1Var);

        e3.c getLiteJavaType();

        e3.b getLiteType();

        int getNumber();

        boolean isPacked();

        boolean isRepeated();
    }

    /* synthetic */ f0(m2 m2Var, a aVar) {
        this(m2Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <T extends c<T>> boolean C(Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        if (key.getLiteJavaType() != e3.c.MESSAGE) {
            return true;
        }
        if (!key.isRepeated()) {
            return D(entry.getValue());
        }
        Iterator it = ((List) entry.getValue()).iterator();
        while (it.hasNext()) {
            if (!D(it.next())) {
                return false;
            }
        }
        return true;
    }

    private static boolean D(Object obj) {
        if (obj instanceof l1) {
            return ((l1) obj).isInitialized();
        }
        if (obj instanceof r0) {
            return true;
        }
        throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean E(e3.b bVar, Object obj) {
        m0.a(obj);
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
                return (obj instanceof j) || (obj instanceof byte[]);
            case 8:
                return (obj instanceof Integer) || (obj instanceof m0.c);
            case 9:
                return (obj instanceof k1) || (obj instanceof r0);
            default:
                return false;
        }
    }

    private void I(Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        Object value = entry.getValue();
        if (value instanceof r0) {
            value = ((r0) value).g();
        }
        if (key.isRepeated()) {
            Object objR = r(key);
            if (objR == null) {
                objR = new ArrayList();
            }
            Iterator it = ((List) value).iterator();
            while (it.hasNext()) {
                ((List) objR).add(k(it.next()));
            }
            this.a.u(key, objR);
            return;
        }
        if (key.getLiteJavaType() != e3.c.MESSAGE) {
            this.a.u(key, k(value));
            return;
        }
        Object objR2 = r(key);
        if (objR2 == null) {
            this.a.u(key, k(value));
        } else {
            this.a.u(key, key.b(((k1) objR2).toBuilder(), (k1) value).build());
        }
    }

    public static <T extends c<T>> b<T> J() {
        return new b<>((a) null);
    }

    public static <T extends c<T>> f0<T> K() {
        return new f0<>();
    }

    public static Object L(k kVar, e3.b bVar, boolean z) throws IOException {
        return z ? e3.d(kVar, bVar, e3.d.STRICT) : e3.d(kVar, bVar, e3.d.LOOSE);
    }

    private void N(T t, Object obj) {
        if (!E(t.getLiteType(), obj)) {
            throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(t.getNumber()), t.getLiteType().getJavaType(), obj.getClass().getName()));
        }
    }

    static void O(m mVar, e3.b bVar, int i, Object obj) throws IOException {
        if (bVar == e3.b.GROUP) {
            mVar.B0(i, (k1) obj);
        } else {
            mVar.Y0(i, x(bVar, false));
            P(mVar, bVar, obj);
        }
    }

    static void P(m mVar, e3.b bVar, Object obj) throws IOException {
        switch (a.b[bVar.ordinal()]) {
            case 1:
                mVar.s0(((Double) obj).doubleValue());
                break;
            case 2:
                mVar.A0(((Float) obj).floatValue());
                break;
            case 3:
                mVar.I0(((Long) obj).longValue());
                break;
            case 4:
                mVar.c1(((Long) obj).longValue());
                break;
            case 5:
                mVar.G0(((Integer) obj).intValue());
                break;
            case 6:
                mVar.y0(((Long) obj).longValue());
                break;
            case 7:
                mVar.w0(((Integer) obj).intValue());
                break;
            case 8:
                mVar.m0(((Boolean) obj).booleanValue());
                break;
            case 9:
                mVar.D0((k1) obj);
                break;
            case 10:
                mVar.L0((k1) obj);
                break;
            case TYPE_MESSAGE_VALUE:
                if (!(obj instanceof j)) {
                    mVar.X0((String) obj);
                } else {
                    mVar.q0((j) obj);
                }
                break;
            case TYPE_BYTES_VALUE:
                if (!(obj instanceof j)) {
                    mVar.n0((byte[]) obj);
                } else {
                    mVar.q0((j) obj);
                }
                break;
            case TYPE_UINT32_VALUE:
                mVar.a1(((Integer) obj).intValue());
                break;
            case 14:
                mVar.P0(((Integer) obj).intValue());
                break;
            case TYPE_SFIXED32_VALUE:
                mVar.R0(((Long) obj).longValue());
                break;
            case 16:
                mVar.T0(((Integer) obj).intValue());
                break;
            case TYPE_SINT32_VALUE:
                mVar.V0(((Long) obj).longValue());
                break;
            case TYPE_SINT64_VALUE:
                if (!(obj instanceof m0.c)) {
                    mVar.u0(((Integer) obj).intValue());
                } else {
                    mVar.u0(((m0.c) obj).getNumber());
                }
                break;
        }
    }

    public static void Q(c<?> cVar, Object obj, m mVar) throws IOException {
        e3.b liteType = cVar.getLiteType();
        int number = cVar.getNumber();
        if (!cVar.isRepeated()) {
            if (obj instanceof r0) {
                O(mVar, liteType, number, ((r0) obj).g());
                return;
            } else {
                O(mVar, liteType, number, obj);
                return;
            }
        }
        List list = (List) obj;
        if (!cVar.isPacked()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                O(mVar, liteType, number, it.next());
            }
        } else {
            if (list.isEmpty()) {
                return;
            }
            mVar.Y0(number, 2);
            Iterator it2 = list.iterator();
            int iM = 0;
            while (it2.hasNext()) {
                iM += m(liteType, it2.next());
            }
            mVar.a1(iM);
            Iterator it3 = list.iterator();
            while (it3.hasNext()) {
                P(mVar, liteType, it3.next());
            }
        }
    }

    private void S(Map.Entry<T, Object> entry, m mVar) throws IOException {
        T key = entry.getKey();
        if (key.getLiteJavaType() != e3.c.MESSAGE || key.isRepeated() || key.isPacked()) {
            Q(key, entry.getValue(), mVar);
            return;
        }
        Object value = entry.getValue();
        if (!(value instanceof r0)) {
            mVar.M0(entry.getKey().getNumber(), (k1) value);
        } else {
            mVar.N0(entry.getKey().getNumber(), ((r0) value).f());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <T extends c<T>> m2<T, Object> i(m2<T, Object> m2Var, boolean z) {
        m2<T, Object> m2VarT = m2.t(16);
        for (int i = 0; i < m2Var.n(); i++) {
            j(m2VarT, m2Var.m(i), z);
        }
        Iterator it = m2Var.p().iterator();
        while (it.hasNext()) {
            j(m2VarT, (Map.Entry) it.next(), z);
        }
        return m2VarT;
    }

    private static <T extends c<T>> void j(Map<T, Object> map, Map.Entry<T, Object> entry, boolean z) {
        T key = entry.getKey();
        Object value = entry.getValue();
        if (value instanceof r0) {
            map.put(key, ((r0) value).g());
        } else if (z && (value instanceof List)) {
            map.put(key, new ArrayList((List) value));
        } else {
            map.put(key, value);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Object k(Object obj) {
        if (!(obj instanceof byte[])) {
            return obj;
        }
        byte[] bArr = (byte[]) obj;
        byte[] bArr2 = new byte[bArr.length];
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        return bArr2;
    }

    static int l(e3.b bVar, int i, Object obj) {
        int iW = m.W(i);
        if (bVar == e3.b.GROUP) {
            iW *= 2;
        }
        return iW + m(bVar, obj);
    }

    static int m(e3.b bVar, Object obj) {
        switch (a.b[bVar.ordinal()]) {
            case 1:
                return m.k(((Double) obj).doubleValue());
            case 2:
                return m.s(((Float) obj).floatValue());
            case 3:
                return m.A(((Long) obj).longValue());
            case 4:
                return m.a0(((Long) obj).longValue());
            case 5:
                return m.y(((Integer) obj).intValue());
            case 6:
                return m.q(((Long) obj).longValue());
            case 7:
                return m.o(((Integer) obj).intValue());
            case 8:
                return m.f(((Boolean) obj).booleanValue());
            case 9:
                return m.v((k1) obj);
            case 10:
                return obj instanceof r0 ? m.D((r0) obj) : m.I((k1) obj);
            case TYPE_MESSAGE_VALUE:
                return obj instanceof j ? m.i((j) obj) : m.V((String) obj);
            case TYPE_BYTES_VALUE:
                return obj instanceof j ? m.i((j) obj) : m.g((byte[]) obj);
            case TYPE_UINT32_VALUE:
                return m.Y(((Integer) obj).intValue());
            case 14:
                return m.N(((Integer) obj).intValue());
            case TYPE_SFIXED32_VALUE:
                return m.P(((Long) obj).longValue());
            case 16:
                return m.R(((Integer) obj).intValue());
            case TYPE_SINT32_VALUE:
                return m.T(((Long) obj).longValue());
            case TYPE_SINT64_VALUE:
                return obj instanceof m0.c ? m.m(((m0.c) obj).getNumber()) : m.m(((Integer) obj).intValue());
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    public static int n(c<?> cVar, Object obj) {
        e3.b liteType = cVar.getLiteType();
        int number = cVar.getNumber();
        if (!cVar.isRepeated()) {
            return l(liteType, number, obj);
        }
        List list = (List) obj;
        int iL = 0;
        if (!cVar.isPacked()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                iL += l(liteType, number, it.next());
            }
            return iL;
        }
        if (list.isEmpty()) {
            return 0;
        }
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            iL += m(liteType, it2.next());
        }
        return m.W(number) + iL + m.Y(iL);
    }

    public static <T extends c<T>> f0<T> p() {
        return d;
    }

    private int t(Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        Object value = entry.getValue();
        if (key.getLiteJavaType() != e3.c.MESSAGE || key.isRepeated() || key.isPacked()) {
            return n(key, value);
        }
        return value instanceof r0 ? m.B(entry.getKey().getNumber(), (r0) value) : m.F(entry.getKey().getNumber(), (k1) value);
    }

    static int x(e3.b bVar, boolean z) {
        if (z) {
            return 2;
        }
        return bVar.getWireType();
    }

    public boolean A() {
        return this.b;
    }

    public boolean B() {
        for (int i = 0; i < this.a.n(); i++) {
            if (!C(this.a.m(i))) {
                return false;
            }
        }
        Iterator it = this.a.p().iterator();
        while (it.hasNext()) {
            if (!C((Map.Entry) it.next())) {
                return false;
            }
        }
        return true;
    }

    public Iterator<Map.Entry<T, Object>> F() {
        return this.c ? new r0.c(this.a.entrySet().iterator()) : this.a.entrySet().iterator();
    }

    public void G() {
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

    public void H(f0<T> f0Var) {
        for (int i = 0; i < f0Var.a.n(); i++) {
            I(f0Var.a.m(i));
        }
        Iterator it = f0Var.a.p().iterator();
        while (it.hasNext()) {
            I((Map.Entry) it.next());
        }
    }

    public void M(T t, Object obj) {
        if (!t.isRepeated()) {
            N(t, obj);
        } else {
            if (!(obj instanceof List)) {
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            }
            ArrayList arrayList = new ArrayList();
            arrayList.addAll((List) obj);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                N(t, it.next());
            }
            obj = arrayList;
        }
        if (obj instanceof r0) {
            this.c = true;
        }
        this.a.u(t, obj);
    }

    public void R(m mVar) throws IOException {
        for (int i = 0; i < this.a.n(); i++) {
            S(this.a.m(i), mVar);
        }
        Iterator it = this.a.p().iterator();
        while (it.hasNext()) {
            S((Map.Entry) it.next(), mVar);
        }
    }

    public void T(m mVar) throws IOException {
        for (int i = 0; i < this.a.n(); i++) {
            Map.Entry<K, Object> entryM = this.a.m(i);
            Q((c) entryM.getKey(), entryM.getValue(), mVar);
        }
        Iterator it = this.a.p().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Q((c) entry.getKey(), entry.getValue(), mVar);
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof f0) {
            return this.a.equals(((f0) obj).a);
        }
        return false;
    }

    public void g(T t, Object obj) {
        List arrayList;
        if (!t.isRepeated()) {
            throw new IllegalArgumentException("addRepeatedField() can only be called on repeated fields.");
        }
        N(t, obj);
        Object objR = r(t);
        if (objR == null) {
            arrayList = new ArrayList();
            this.a.u(t, arrayList);
        } else {
            arrayList = (List) objR;
        }
        arrayList.add(obj);
    }

    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public f0<T> clone() {
        f0<T> f0VarK = K();
        for (int i = 0; i < this.a.n(); i++) {
            Map.Entry<K, Object> entryM = this.a.m(i);
            f0VarK.M((c) entryM.getKey(), entryM.getValue());
        }
        Iterator it = this.a.p().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            f0VarK.M((c) entry.getKey(), entry.getValue());
        }
        f0VarK.c = this.c;
        return f0VarK;
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    Iterator<Map.Entry<T, Object>> o() {
        return this.c ? new r0.c(this.a.k().iterator()) : this.a.k().iterator();
    }

    public Map<T, Object> q() {
        if (!this.c) {
            boolean zR = this.a.r();
            m2<T, Object> m2Var = this.a;
            return zR ? m2Var : Collections.unmodifiableMap(m2Var);
        }
        m2 m2VarI = i(this.a, false);
        if (this.a.r()) {
            m2VarI.s();
        }
        return m2VarI;
    }

    public Object r(T t) {
        Object obj = this.a.get(t);
        return obj instanceof r0 ? ((r0) obj).g() : obj;
    }

    public int s() {
        int iT = 0;
        for (int i = 0; i < this.a.n(); i++) {
            iT += t(this.a.m(i));
        }
        Iterator it = this.a.p().iterator();
        while (it.hasNext()) {
            iT += t((Map.Entry) it.next());
        }
        return iT;
    }

    public Object u(T t, int i) {
        if (!t.isRepeated()) {
            throw new IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
        }
        Object objR = r(t);
        if (objR != null) {
            return ((List) objR).get(i);
        }
        throw new IndexOutOfBoundsException();
    }

    public int v(T t) {
        if (!t.isRepeated()) {
            throw new IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
        }
        Object objR = r(t);
        if (objR == null) {
            return 0;
        }
        return ((List) objR).size();
    }

    public int w() {
        int iN = 0;
        for (int i = 0; i < this.a.n(); i++) {
            Map.Entry<K, Object> entryM = this.a.m(i);
            iN += n((c) entryM.getKey(), entryM.getValue());
        }
        Iterator it = this.a.p().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            iN += n((c) entry.getKey(), entry.getValue());
        }
        return iN;
    }

    public boolean y(T t) {
        if (t.isRepeated()) {
            throw new IllegalArgumentException("hasField() can only be called on non-repeated fields.");
        }
        return this.a.get(t) != null;
    }

    boolean z() {
        return this.a.isEmpty();
    }

    private f0() {
        this.a = m2.t(16);
    }

    private f0(boolean z) {
        this(m2.t(0));
        G();
    }

    private f0(m2<T, Object> m2Var) {
        this.a = m2Var;
        G();
    }
}
