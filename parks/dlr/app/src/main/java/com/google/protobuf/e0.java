package com.google.protobuf;

import java.lang.reflect.Field;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
final class e0 implements Comparable<e0> {
    private final Field a;
    private final g0 b;
    private final Class<?> c;
    private final int d;
    private final Field e;
    private final int f;
    private final boolean g;
    private final boolean h;
    private final x1 i;
    private final Field j;
    private final Class<?> k;
    private final Object l;
    private final m0.e m;

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[g0.values().length];
            a = iArr;
            try {
                iArr[g0.MESSAGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[g0.GROUP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[g0.MESSAGE_LIST.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[g0.GROUP_LIST.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    private e0(Field field, int i, g0 g0Var, Class<?> cls, Field field2, int i2, boolean z, boolean z2, x1 x1Var, Class<?> cls2, Object obj, m0.e eVar, Field field3) {
        this.a = field;
        this.b = g0Var;
        this.c = cls;
        this.d = i;
        this.e = field2;
        this.f = i2;
        this.g = z;
        this.h = z2;
        this.i = x1Var;
        this.k = cls2;
        this.l = obj;
        this.m = eVar;
        this.j = field3;
    }

    private static void a(int i) {
        if (i > 0) {
            return;
        }
        throw new IllegalArgumentException("fieldNumber must be positive: " + i);
    }

    public static e0 d(Field field, int i, g0 g0Var, Field field2, int i2, boolean z, m0.e eVar) {
        a(i);
        m0.b(field, "field");
        m0.b(g0Var, "fieldType");
        m0.b(field2, "presenceField");
        if (field2 == null || z(i2)) {
            return new e0(field, i, g0Var, null, field2, i2, false, z, null, null, null, eVar, null);
        }
        throw new IllegalArgumentException("presenceMask must have exactly one bit set: " + i2);
    }

    public static e0 e(Field field, int i, g0 g0Var, boolean z) {
        a(i);
        m0.b(field, "field");
        m0.b(g0Var, "fieldType");
        if (g0Var == g0.MESSAGE_LIST || g0Var == g0.GROUP_LIST) {
            throw new IllegalStateException("Shouldn't be called for repeated message fields.");
        }
        return new e0(field, i, g0Var, null, null, 0, false, z, null, null, null, null, null);
    }

    public static e0 f(Field field, int i, g0 g0Var, m0.e eVar) {
        a(i);
        m0.b(field, "field");
        return new e0(field, i, g0Var, null, null, 0, false, false, null, null, null, eVar, null);
    }

    public static e0 g(Field field, int i, g0 g0Var, Field field2, int i2, boolean z, m0.e eVar) {
        a(i);
        m0.b(field, "field");
        m0.b(g0Var, "fieldType");
        m0.b(field2, "presenceField");
        if (field2 == null || z(i2)) {
            return new e0(field, i, g0Var, null, field2, i2, true, z, null, null, null, eVar, null);
        }
        throw new IllegalArgumentException("presenceMask must have exactly one bit set: " + i2);
    }

    public static e0 h(Field field, int i, Object obj, m0.e eVar) {
        m0.b(obj, "mapDefaultEntry");
        a(i);
        m0.b(field, "field");
        return new e0(field, i, g0.MAP, null, null, 0, false, true, null, null, obj, eVar, null);
    }

    public static e0 i(int i, g0 g0Var, x1 x1Var, Class<?> cls, boolean z, m0.e eVar) {
        a(i);
        m0.b(g0Var, "fieldType");
        m0.b(x1Var, "oneof");
        m0.b(cls, "oneofStoredType");
        if (g0Var.isScalar()) {
            return new e0(null, i, g0Var, null, null, 0, false, z, x1Var, cls, null, eVar, null);
        }
        throw new IllegalArgumentException("Oneof is only supported for scalar fields. Field " + i + " is of type " + g0Var);
    }

    public static e0 j(Field field, int i, g0 g0Var, Field field2) {
        a(i);
        m0.b(field, "field");
        m0.b(g0Var, "fieldType");
        if (g0Var == g0.MESSAGE_LIST || g0Var == g0.GROUP_LIST) {
            throw new IllegalStateException("Shouldn't be called for repeated message fields.");
        }
        return new e0(field, i, g0Var, null, null, 0, false, false, null, null, null, null, field2);
    }

    public static e0 k(Field field, int i, g0 g0Var, m0.e eVar, Field field2) {
        a(i);
        m0.b(field, "field");
        return new e0(field, i, g0Var, null, null, 0, false, false, null, null, null, eVar, field2);
    }

    public static e0 l(Field field, int i, g0 g0Var, Class<?> cls) {
        a(i);
        m0.b(field, "field");
        m0.b(g0Var, "fieldType");
        m0.b(cls, "messageClass");
        return new e0(field, i, g0Var, cls, null, 0, false, false, null, null, null, null, null);
    }

    private static boolean z(int i) {
        return i != 0 && (i & (i + (-1))) == 0;
    }

    public boolean A() {
        return this.g;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public int compareTo(e0 e0Var) {
        return this.d - e0Var.d;
    }

    public Field o() {
        return this.j;
    }

    public m0.e p() {
        return this.m;
    }

    public Field q() {
        return this.a;
    }

    public int r() {
        return this.d;
    }

    public Object s() {
        return this.l;
    }

    public Class<?> t() {
        int i = a.a[this.b.ordinal()];
        if (i == 1 || i == 2) {
            Field field = this.a;
            return field != null ? field.getType() : this.k;
        }
        if (i == 3 || i == 4) {
            return this.c;
        }
        return null;
    }

    public x1 u() {
        return this.i;
    }

    public Field v() {
        return this.e;
    }

    public int w() {
        return this.f;
    }

    public g0 x() {
        return this.b;
    }

    public boolean y() {
        return this.h;
    }
}
