package com.google.protobuf;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Stack;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
final class o implements j1 {
    private static final o a = new o();
    private static final Set<String> b = new HashSet(Arrays.asList("Class", "DefaultInstanceForType", "ParserForType", "SerializedSize", "AllFields", "DescriptorForType", "InitializationErrorString", "UnknownFields", "CachedSize"));
    private static d c = new d();
    public static final /* synthetic */ int d = 0;

    class a implements m0.e {
        final /* synthetic */ q.g a;

        a(q.g gVar) {
            this.a = gVar;
        }

        @Override // com.google.protobuf.m0.e
        public boolean a(int i) {
            return this.a.p().findValueByNumber(i) != null;
        }
    }

    class b implements m0.e {
        final /* synthetic */ q.g a;

        b(q.g gVar) {
            this.a = gVar;
        }

        @Override // com.google.protobuf.m0.e
        public boolean a(int i) {
            return this.a.p().findValueByNumber(i) != null;
        }
    }

    static /* synthetic */ class c {
        static final /* synthetic */ int[] a;
        static final /* synthetic */ int[] b;
        static final /* synthetic */ int[] c;

        static {
            int[] iArr = new int[q.g.c.values().length];
            c = iArr;
            try {
                iArr[q.g.c.BOOL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                c[q.g.c.BYTES.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                c[q.g.c.DOUBLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                c[q.g.c.ENUM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                c[q.g.c.FIXED32.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                c[q.g.c.FIXED64.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                c[q.g.c.FLOAT.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                c[q.g.c.GROUP.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                c[q.g.c.INT32.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                c[q.g.c.INT64.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                c[q.g.c.MESSAGE.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                c[q.g.c.SFIXED32.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                c[q.g.c.SFIXED64.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                c[q.g.c.SINT32.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                c[q.g.c.SINT64.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                c[q.g.c.STRING.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                c[q.g.c.UINT32.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                c[q.g.c.UINT64.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            int[] iArr2 = new int[q0.values().length];
            b = iArr2;
            try {
                iArr2[q0.BOOLEAN.ordinal()] = 1;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                b[q0.BYTE_STRING.ordinal()] = 2;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                b[q0.DOUBLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                b[q0.FLOAT.ordinal()] = 4;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                b[q0.ENUM.ordinal()] = 5;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                b[q0.INT.ordinal()] = 6;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                b[q0.LONG.ordinal()] = 7;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                b[q0.STRING.ordinal()] = 8;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                b[q0.MESSAGE.ordinal()] = 9;
            } catch (NoSuchFieldError unused27) {
            }
            int[] iArr3 = new int[q.h.a.values().length];
            a = iArr3;
            try {
                iArr3[q.h.a.PROTO2.ordinal()] = 1;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                a[q.h.a.PROTO3.ordinal()] = 2;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                a[q.h.a.EDITIONS.ordinal()] = 3;
            } catch (NoSuchFieldError unused30) {
            }
        }
    }

    private o() {
    }

    private static Field e(Class<?> cls, int i) {
        return l(cls, "bitField" + i + ComposeSessionReplayConstants.CacheKeys.SEPARATOR);
    }

    private static e0 f(Class<?> cls, q.g gVar, e eVar, boolean z, m0.e eVar2) {
        x1 x1VarA = eVar.a(cls, gVar.k());
        g0 g0VarP = p(gVar);
        return e0.i(gVar.getNumber(), g0VarP, x1VarA, q(cls, gVar, g0VarP), z, eVar2);
    }

    private static Field g(Class<?> cls, q.g gVar) {
        return l(cls, m(gVar));
    }

    private static i1 h(Class<?> cls, q.b bVar) {
        Field field;
        e0 e0VarD;
        e0 e0VarF;
        List<q.g> listK = bVar.k();
        n2.a aVarF = n2.f(listK.size());
        aVarF.c(n(cls));
        aVarF.f(i(bVar.a().p()));
        aVarF.e(bVar.p().k0());
        a aVar = null;
        e eVar = new e(aVar);
        Field fieldE = null;
        int i = 0;
        int i2 = 0;
        int i3 = 1;
        while (i < listK.size()) {
            q.g gVar = listK.get(i);
            boolean zF = gVar.F();
            q.g.b bVarS = gVar.s();
            q.g.b bVar2 = q.g.b.ENUM;
            m0.e aVar2 = (bVarS == bVar2 && gVar.E()) ? new a(gVar) : aVar;
            if (gVar.v() != null) {
                aVarF.d(f(cls, gVar, eVar, zF, aVar2));
            } else {
                Field fieldK = k(cls, gVar);
                int number = gVar.getNumber();
                g0 g0VarP = p(gVar);
                if (gVar.y()) {
                    if (fieldE == null) {
                        fieldE = e(cls, i2);
                    }
                    if (gVar.D()) {
                        field = fieldE;
                        e0VarD = e0.g(fieldK, number, g0VarP, field, i3, zF, aVar2);
                    } else {
                        field = fieldE;
                        e0VarD = e0.d(fieldK, number, g0VarP, field, i3, zF, aVar2);
                    }
                    aVarF.d(e0VarD);
                    i3 <<= 1;
                    if (i3 == 0) {
                        i2++;
                        fieldE = null;
                        i3 = 1;
                    } else {
                        fieldE = field;
                    }
                } else {
                    if (gVar.A()) {
                        q.g gVarI = gVar.t().i(2);
                        if (gVarI.s() == bVar2 && gVarI.E()) {
                            aVar2 = new b(gVarI);
                        }
                        e0VarF = e0.h(fieldK, number, k2.C(cls, gVar.d()), aVar2);
                    } else if (gVar.isRepeated() && gVar.s() == q.g.b.MESSAGE) {
                        e0VarF = e0.l(fieldK, number, g0VarP, s(cls, gVar));
                    } else if (gVar.isPacked()) {
                        e0VarF = aVar2 != null ? e0.k(fieldK, number, g0VarP, aVar2, g(cls, gVar)) : e0.j(fieldK, number, g0VarP, g(cls, gVar));
                    } else {
                        e0VarF = aVar2 != null ? e0.f(fieldK, number, g0VarP, aVar2) : e0.e(fieldK, number, g0VarP, zF);
                    }
                    aVarF.d(e0VarF);
                }
            }
            i++;
            aVar = null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i4 = 0; i4 < listK.size(); i4++) {
            q.g gVar2 = listK.get(i4);
            if (gVar2.D() || (gVar2.s() == q.g.b.MESSAGE && u(gVar2.t()))) {
                arrayList.add(Integer.valueOf(gVar2.getNumber()));
            }
        }
        int size = arrayList.size();
        int[] iArr = new int[size];
        for (int i5 = 0; i5 < arrayList.size(); i5++) {
            iArr[i5] = ((Integer) arrayList.get(i5)).intValue();
        }
        if (size > 0) {
            aVarF.b(iArr);
        }
        return aVarF.a();
    }

    private static a2 i(q.h.a aVar) {
        int i = c.a[aVar.ordinal()];
        if (i == 1) {
            return a2.PROTO2;
        }
        if (i == 2) {
            return a2.PROTO3;
        }
        if (i == 3) {
            return a2.EDITIONS;
        }
        throw new IllegalArgumentException("Unsupported syntax: " + aVar);
    }

    private static q.b j(Class<?> cls) {
        return n(cls).getDescriptorForType();
    }

    private static Field k(Class<?> cls, q.g gVar) {
        return l(cls, o(gVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Field l(Class<?> cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (Exception unused) {
            throw new IllegalArgumentException("Unable to find field " + str + " in message class " + cls.getName());
        }
    }

    private static String m(q.g gVar) {
        return w(gVar.d()) + "MemoizedSerializedSize";
    }

    private static h1 n(Class<?> cls) {
        try {
            return (h1) cls.getDeclaredMethod("getDefaultInstance", null).invoke(null, null);
        } catch (Exception e2) {
            throw new IllegalArgumentException("Unable to get default instance for message class " + cls.getName(), e2);
        }
    }

    static String o(q.g gVar) {
        String strD = gVar.w() == q.g.c.GROUP ? gVar.t().d() : gVar.d();
        return w(strD) + (b.contains(x(strD)) ? "__" : ComposeSessionReplayConstants.CacheKeys.SEPARATOR);
    }

    private static g0 p(q.g gVar) {
        switch (c.c[gVar.w().ordinal()]) {
            case 1:
                if (gVar.isRepeated()) {
                    return gVar.isPacked() ? g0.BOOL_LIST_PACKED : g0.BOOL_LIST;
                }
                return g0.BOOL;
            case 2:
                return gVar.isRepeated() ? g0.BYTES_LIST : g0.BYTES;
            case 3:
                if (gVar.isRepeated()) {
                    return gVar.isPacked() ? g0.DOUBLE_LIST_PACKED : g0.DOUBLE_LIST;
                }
                return g0.DOUBLE;
            case 4:
                if (gVar.isRepeated()) {
                    return gVar.isPacked() ? g0.ENUM_LIST_PACKED : g0.ENUM_LIST;
                }
                return g0.ENUM;
            case 5:
                if (gVar.isRepeated()) {
                    return gVar.isPacked() ? g0.FIXED32_LIST_PACKED : g0.FIXED32_LIST;
                }
                return g0.FIXED32;
            case 6:
                if (gVar.isRepeated()) {
                    return gVar.isPacked() ? g0.FIXED64_LIST_PACKED : g0.FIXED64_LIST;
                }
                return g0.FIXED64;
            case 7:
                if (gVar.isRepeated()) {
                    return gVar.isPacked() ? g0.FLOAT_LIST_PACKED : g0.FLOAT_LIST;
                }
                return g0.FLOAT;
            case 8:
                return gVar.isRepeated() ? g0.GROUP_LIST : g0.GROUP;
            case 9:
                if (gVar.isRepeated()) {
                    return gVar.isPacked() ? g0.INT32_LIST_PACKED : g0.INT32_LIST;
                }
                return g0.INT32;
            case 10:
                if (gVar.isRepeated()) {
                    return gVar.isPacked() ? g0.INT64_LIST_PACKED : g0.INT64_LIST;
                }
                return g0.INT64;
            case TYPE_MESSAGE_VALUE:
                if (gVar.A()) {
                    return g0.MAP;
                }
                return gVar.isRepeated() ? g0.MESSAGE_LIST : g0.MESSAGE;
            case TYPE_BYTES_VALUE:
                if (gVar.isRepeated()) {
                    return gVar.isPacked() ? g0.SFIXED32_LIST_PACKED : g0.SFIXED32_LIST;
                }
                return g0.SFIXED32;
            case TYPE_UINT32_VALUE:
                if (gVar.isRepeated()) {
                    return gVar.isPacked() ? g0.SFIXED64_LIST_PACKED : g0.SFIXED64_LIST;
                }
                return g0.SFIXED64;
            case 14:
                if (gVar.isRepeated()) {
                    return gVar.isPacked() ? g0.SINT32_LIST_PACKED : g0.SINT32_LIST;
                }
                return g0.SINT32;
            case TYPE_SFIXED32_VALUE:
                if (gVar.isRepeated()) {
                    return gVar.isPacked() ? g0.SINT64_LIST_PACKED : g0.SINT64_LIST;
                }
                return g0.SINT64;
            case 16:
                return gVar.isRepeated() ? g0.STRING_LIST : g0.STRING;
            case TYPE_SINT32_VALUE:
                if (gVar.isRepeated()) {
                    return gVar.isPacked() ? g0.UINT32_LIST_PACKED : g0.UINT32_LIST;
                }
                return g0.UINT32;
            case TYPE_SINT64_VALUE:
                if (gVar.isRepeated()) {
                    return gVar.isPacked() ? g0.UINT64_LIST_PACKED : g0.UINT64_LIST;
                }
                return g0.UINT64;
            default:
                throw new IllegalArgumentException("Unsupported field type: " + gVar.w());
        }
    }

    private static Class<?> q(Class<?> cls, q.g gVar, g0 g0Var) {
        switch (c.b[g0Var.getJavaType().ordinal()]) {
            case 1:
                return Boolean.class;
            case 2:
                return j.class;
            case 3:
                return Double.class;
            case 4:
                return Float.class;
            case 5:
            case 6:
                return Integer.class;
            case 7:
                return Long.class;
            case 8:
                return String.class;
            case 9:
                return r(cls, gVar);
            default:
                throw new IllegalArgumentException("Invalid type for oneof: " + g0Var);
        }
    }

    private static Class<?> r(Class<?> cls, q.g gVar) {
        try {
            return cls.getDeclaredMethod(t(gVar.w() == q.g.c.GROUP ? gVar.t().d() : gVar.d()), null).getReturnType();
        } catch (Exception e2) {
            throw new RuntimeException(e2);
        }
    }

    private static Class<?> s(Class<?> cls, q.g gVar) {
        try {
            return cls.getDeclaredMethod(t(gVar.w() == q.g.c.GROUP ? gVar.t().d() : gVar.d()), Integer.TYPE).getReturnType();
        } catch (Exception e2) {
            throw new RuntimeException(e2);
        }
    }

    private static String t(String str) {
        String strW = w(str);
        return "get" + Character.toUpperCase(strW.charAt(0)) + strW.substring(1, strW.length());
    }

    private static boolean u(q.b bVar) {
        return c.c(bVar);
    }

    private static String v(String str, boolean z) {
        StringBuilder sb = new StringBuilder(str.length() + 1);
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt == '_') {
                z = true;
            } else if (Character.isDigit(cCharAt)) {
                sb.append(cCharAt);
                z = true;
            } else if (z) {
                sb.append(Character.toUpperCase(cCharAt));
                z = false;
            } else if (i == 0) {
                sb.append(Character.toLowerCase(cCharAt));
            } else {
                sb.append(cCharAt);
            }
        }
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String w(String str) {
        return v(str, false);
    }

    private static String x(String str) {
        return v(str, true);
    }

    @Override // com.google.protobuf.j1
    public i1 a(Class<?> cls) {
        if (k0.class.isAssignableFrom(cls)) {
            return h(cls, j(cls));
        }
        throw new IllegalArgumentException("Unsupported message type: " + cls.getName());
    }

    @Override // com.google.protobuf.j1
    public boolean b(Class<?> cls) {
        return k0.class.isAssignableFrom(cls);
    }

    static class d {
        private final Map<q.b, Boolean> a = new ConcurrentHashMap();
        private int b = 0;
        private final Stack<a> c = new Stack<>();
        private final Map<q.b, a> d = new HashMap();

        private static class a {
            final q.b a;
            final int b;
            int c;
            b d = null;

            a(q.b bVar, int i) {
                this.a = bVar;
                this.b = i;
                this.c = i;
            }
        }

        d() {
        }

        private void a(b bVar) {
            boolean z;
            b bVar2;
            Iterator<q.b> it = bVar.a.iterator();
            loop0: while (true) {
                if (!it.hasNext()) {
                    z = false;
                    break;
                }
                q.b next = it.next();
                z = true;
                if (next.r()) {
                    break;
                }
                for (q.g gVar : next.k()) {
                    if (gVar.D() || (gVar.s() == q.g.b.MESSAGE && (bVar2 = this.d.get(gVar.t()).d) != bVar && bVar2.b)) {
                        break loop0;
                    }
                }
            }
            bVar.b = z;
            Iterator<q.b> it2 = bVar.a.iterator();
            while (it2.hasNext()) {
                this.a.put(it2.next(), Boolean.valueOf(bVar.b));
            }
        }

        private a b(q.b bVar) {
            a aVarPop;
            int i = this.b;
            this.b = i + 1;
            a aVar = new a(bVar, i);
            this.c.push(aVar);
            this.d.put(bVar, aVar);
            for (q.g gVar : bVar.k()) {
                if (gVar.s() == q.g.b.MESSAGE) {
                    a aVar2 = this.d.get(gVar.t());
                    if (aVar2 == null) {
                        aVar.c = Math.min(aVar.c, b(gVar.t()).c);
                    } else if (aVar2.d == null) {
                        aVar.c = Math.min(aVar.c, aVar2.c);
                    }
                }
            }
            if (aVar.b == aVar.c) {
                b bVar2 = new b(null);
                do {
                    aVarPop = this.c.pop();
                    aVarPop.d = bVar2;
                    bVar2.a.add(aVarPop.a);
                } while (aVarPop != aVar);
                a(bVar2);
            }
            return aVar;
        }

        public boolean c(q.b bVar) {
            Boolean bool = this.a.get(bVar);
            if (bool != null) {
                return bool.booleanValue();
            }
            synchronized (this) {
                try {
                    Boolean bool2 = this.a.get(bVar);
                    if (bool2 != null) {
                        return bool2.booleanValue();
                    }
                    return b(bVar).d.b;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        private static class b {
            final List<q.b> a;
            boolean b;

            private b() {
                this.a = new ArrayList();
                this.b = false;
            }

            /* synthetic */ b(a aVar) {
                this();
            }
        }
    }

    private static final class e {
        private x1[] a;

        private e() {
            this.a = new x1[2];
        }

        private static x1 b(Class<?> cls, q.l lVar) {
            String strW = o.w(lVar.d());
            return new x1(lVar.o(), o.l(cls, strW + "Case_"), o.l(cls, strW + ComposeSessionReplayConstants.CacheKeys.SEPARATOR));
        }

        x1 a(Class<?> cls, q.l lVar) {
            int iO = lVar.o();
            x1[] x1VarArr = this.a;
            if (iO >= x1VarArr.length) {
                this.a = (x1[]) Arrays.copyOf(x1VarArr, iO * 2);
            }
            x1 x1Var = this.a[iO];
            if (x1Var != null) {
                return x1Var;
            }
            x1 x1VarB = b(cls, lVar);
            this.a[iO] = x1VarB;
            return x1VarB;
        }

        /* synthetic */ e(a aVar) {
            this();
        }
    }
}
