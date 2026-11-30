package com.google.protobuf;

import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.security.PrivilegedExceptionAction;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
final class c3 {
    private static final Unsafe a = I();
    private static final Class<?> b = com.google.protobuf.e.b();
    private static final boolean c = q(Long.TYPE);
    private static final boolean d = q(Integer.TYPE);
    private static final e e = F();
    private static final boolean f = Z();
    private static final boolean g = Y();
    static final long h;
    private static final long i;
    private static final long j;
    private static final long k;
    private static final long l;
    private static final long m;
    private static final long n;
    private static final long o;
    private static final long p;
    private static final long q;
    private static final long r;
    private static final long s;
    private static final long t;
    private static final long u;
    private static final int v;
    static final boolean w;

    class a implements PrivilegedExceptionAction<Unsafe> {
        a() {
        }

        @Override // java.security.PrivilegedExceptionAction
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unsafe run() throws Exception {
            for (Field field : Unsafe.class.getDeclaredFields()) {
                field.setAccessible(true);
                Object obj = field.get(null);
                if (Unsafe.class.isInstance(obj)) {
                    return (Unsafe) Unsafe.class.cast(obj);
                }
            }
            return null;
        }
    }

    private static final class b extends e {
        b(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // com.google.protobuf.c3.e
        public void c(long j, byte[] bArr, long j2, long j3) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.protobuf.c3.e
        public boolean d(Object obj, long j) {
            return c3.w ? c3.u(obj, j) : c3.v(obj, j);
        }

        @Override // com.google.protobuf.c3.e
        public byte e(long j) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.protobuf.c3.e
        public byte f(Object obj, long j) {
            return c3.w ? c3.y(obj, j) : c3.z(obj, j);
        }

        @Override // com.google.protobuf.c3.e
        public double g(Object obj, long j) {
            return Double.longBitsToDouble(k(obj, j));
        }

        @Override // com.google.protobuf.c3.e
        public float h(Object obj, long j) {
            return Float.intBitsToFloat(i(obj, j));
        }

        @Override // com.google.protobuf.c3.e
        public long j(long j) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.protobuf.c3.e
        public Object m(Field field) {
            try {
                return field.get(null);
            } catch (IllegalAccessException unused) {
                return null;
            }
        }

        @Override // com.google.protobuf.c3.e
        public void o(Object obj, long j, boolean z) {
            if (c3.w) {
                c3.O(obj, j, z);
            } else {
                c3.P(obj, j, z);
            }
        }

        @Override // com.google.protobuf.c3.e
        public void p(Object obj, long j, byte b) {
            if (c3.w) {
                c3.R(obj, j, b);
            } else {
                c3.S(obj, j, b);
            }
        }

        @Override // com.google.protobuf.c3.e
        public void q(Object obj, long j, double d) {
            t(obj, j, Double.doubleToLongBits(d));
        }

        @Override // com.google.protobuf.c3.e
        public void r(Object obj, long j, float f) {
            s(obj, j, Float.floatToIntBits(f));
        }

        @Override // com.google.protobuf.c3.e
        public boolean w() {
            return false;
        }
    }

    private static final class c extends e {
        c(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // com.google.protobuf.c3.e
        public void c(long j, byte[] bArr, long j2, long j3) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.protobuf.c3.e
        public boolean d(Object obj, long j) {
            return c3.w ? c3.u(obj, j) : c3.v(obj, j);
        }

        @Override // com.google.protobuf.c3.e
        public byte e(long j) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.protobuf.c3.e
        public byte f(Object obj, long j) {
            return c3.w ? c3.y(obj, j) : c3.z(obj, j);
        }

        @Override // com.google.protobuf.c3.e
        public double g(Object obj, long j) {
            return Double.longBitsToDouble(k(obj, j));
        }

        @Override // com.google.protobuf.c3.e
        public float h(Object obj, long j) {
            return Float.intBitsToFloat(i(obj, j));
        }

        @Override // com.google.protobuf.c3.e
        public long j(long j) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.protobuf.c3.e
        public Object m(Field field) {
            try {
                return field.get(null);
            } catch (IllegalAccessException unused) {
                return null;
            }
        }

        @Override // com.google.protobuf.c3.e
        public void o(Object obj, long j, boolean z) {
            if (c3.w) {
                c3.O(obj, j, z);
            } else {
                c3.P(obj, j, z);
            }
        }

        @Override // com.google.protobuf.c3.e
        public void p(Object obj, long j, byte b) {
            if (c3.w) {
                c3.R(obj, j, b);
            } else {
                c3.S(obj, j, b);
            }
        }

        @Override // com.google.protobuf.c3.e
        public void q(Object obj, long j, double d) {
            t(obj, j, Double.doubleToLongBits(d));
        }

        @Override // com.google.protobuf.c3.e
        public void r(Object obj, long j, float f) {
            s(obj, j, Float.floatToIntBits(f));
        }

        @Override // com.google.protobuf.c3.e
        public boolean w() {
            return false;
        }
    }

    private static final class d extends e {
        d(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // com.google.protobuf.c3.e
        public void c(long j, byte[] bArr, long j2, long j3) {
            this.a.copyMemory((Object) null, j, bArr, c3.h + j2, j3);
        }

        @Override // com.google.protobuf.c3.e
        public boolean d(Object obj, long j) {
            return this.a.getBoolean(obj, j);
        }

        @Override // com.google.protobuf.c3.e
        public byte e(long j) {
            return this.a.getByte(j);
        }

        @Override // com.google.protobuf.c3.e
        public byte f(Object obj, long j) {
            return this.a.getByte(obj, j);
        }

        @Override // com.google.protobuf.c3.e
        public double g(Object obj, long j) {
            return this.a.getDouble(obj, j);
        }

        @Override // com.google.protobuf.c3.e
        public float h(Object obj, long j) {
            return this.a.getFloat(obj, j);
        }

        @Override // com.google.protobuf.c3.e
        public long j(long j) {
            return this.a.getLong(j);
        }

        @Override // com.google.protobuf.c3.e
        public Object m(Field field) {
            return l(this.a.staticFieldBase(field), this.a.staticFieldOffset(field));
        }

        @Override // com.google.protobuf.c3.e
        public void o(Object obj, long j, boolean z) {
            this.a.putBoolean(obj, j, z);
        }

        @Override // com.google.protobuf.c3.e
        public void p(Object obj, long j, byte b) {
            this.a.putByte(obj, j, b);
        }

        @Override // com.google.protobuf.c3.e
        public void q(Object obj, long j, double d) {
            this.a.putDouble(obj, j, d);
        }

        @Override // com.google.protobuf.c3.e
        public void r(Object obj, long j, float f) {
            this.a.putFloat(obj, j, f);
        }

        @Override // com.google.protobuf.c3.e
        public boolean v() {
            if (!super.v()) {
                return false;
            }
            try {
                Class<?> cls = this.a.getClass();
                Class cls2 = Long.TYPE;
                cls.getMethod("getByte", Object.class, cls2);
                cls.getMethod("putByte", Object.class, cls2, Byte.TYPE);
                cls.getMethod("getBoolean", Object.class, cls2);
                cls.getMethod("putBoolean", Object.class, cls2, Boolean.TYPE);
                cls.getMethod("getFloat", Object.class, cls2);
                cls.getMethod("putFloat", Object.class, cls2, Float.TYPE);
                cls.getMethod("getDouble", Object.class, cls2);
                cls.getMethod("putDouble", Object.class, cls2, Double.TYPE);
                return true;
            } catch (Throwable th) {
                c3.L(th);
                return false;
            }
        }

        @Override // com.google.protobuf.c3.e
        public boolean w() {
            if (!super.w()) {
                return false;
            }
            try {
                Class<?> cls = this.a.getClass();
                Class cls2 = Long.TYPE;
                cls.getMethod("getByte", cls2);
                cls.getMethod("putByte", cls2, Byte.TYPE);
                cls.getMethod("getInt", cls2);
                cls.getMethod("putInt", cls2, Integer.TYPE);
                cls.getMethod("getLong", cls2);
                cls.getMethod("putLong", cls2, cls2);
                cls.getMethod("copyMemory", cls2, cls2, cls2);
                cls.getMethod("copyMemory", Object.class, cls2, Object.class, cls2, cls2);
                return true;
            } catch (Throwable th) {
                c3.L(th);
                return false;
            }
        }
    }

    private static abstract class e {
        Unsafe a;

        e(Unsafe unsafe) {
            this.a = unsafe;
        }

        public final int a(Class<?> cls) {
            return this.a.arrayBaseOffset(cls);
        }

        public final int b(Class<?> cls) {
            return this.a.arrayIndexScale(cls);
        }

        public abstract void c(long j, byte[] bArr, long j2, long j3);

        public abstract boolean d(Object obj, long j);

        public abstract byte e(long j);

        public abstract byte f(Object obj, long j);

        public abstract double g(Object obj, long j);

        public abstract float h(Object obj, long j);

        public final int i(Object obj, long j) {
            return this.a.getInt(obj, j);
        }

        public abstract long j(long j);

        public final long k(Object obj, long j) {
            return this.a.getLong(obj, j);
        }

        public final Object l(Object obj, long j) {
            return this.a.getObject(obj, j);
        }

        public abstract Object m(Field field);

        public final long n(Field field) {
            return this.a.objectFieldOffset(field);
        }

        public abstract void o(Object obj, long j, boolean z);

        public abstract void p(Object obj, long j, byte b);

        public abstract void q(Object obj, long j, double d);

        public abstract void r(Object obj, long j, float f);

        public final void s(Object obj, long j, int i) {
            this.a.putInt(obj, j, i);
        }

        public final void t(Object obj, long j, long j2) {
            this.a.putLong(obj, j, j2);
        }

        public final void u(Object obj, long j, Object obj2) {
            this.a.putObject(obj, j, obj2);
        }

        public boolean v() {
            Unsafe unsafe = this.a;
            if (unsafe == null) {
                return false;
            }
            try {
                Class<?> cls = unsafe.getClass();
                cls.getMethod("objectFieldOffset", Field.class);
                cls.getMethod("arrayBaseOffset", Class.class);
                cls.getMethod("arrayIndexScale", Class.class);
                Class cls2 = Long.TYPE;
                cls.getMethod("getInt", Object.class, cls2);
                cls.getMethod("putInt", Object.class, cls2, Integer.TYPE);
                cls.getMethod("getLong", Object.class, cls2);
                cls.getMethod("putLong", Object.class, cls2, cls2);
                cls.getMethod("getObject", Object.class, cls2);
                cls.getMethod("putObject", Object.class, cls2, Object.class);
                return true;
            } catch (Throwable th) {
                c3.L(th);
                return false;
            }
        }

        public boolean w() {
            Unsafe unsafe = this.a;
            if (unsafe == null) {
                return false;
            }
            try {
                Class<?> cls = unsafe.getClass();
                cls.getMethod("objectFieldOffset", Field.class);
                cls.getMethod("getLong", Object.class, Long.TYPE);
                return c3.o() != null;
            } catch (Throwable th) {
                c3.L(th);
                return false;
            }
        }
    }

    static {
        long jM = m(byte[].class);
        h = jM;
        i = m(boolean[].class);
        j = n(boolean[].class);
        k = m(int[].class);
        l = n(int[].class);
        m = m(long[].class);
        n = n(long[].class);
        o = m(float[].class);
        p = n(float[].class);
        q = m(double[].class);
        r = n(double[].class);
        s = m(Object[].class);
        t = n(Object[].class);
        u = s(o());
        v = (int) (jM & 7);
        w = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
    }

    private c3() {
    }

    static double A(Object obj, long j2) {
        return e.g(obj, j2);
    }

    static float B(Object obj, long j2) {
        return e.h(obj, j2);
    }

    static int C(Object obj, long j2) {
        return e.i(obj, j2);
    }

    static long D(long j2) {
        return e.j(j2);
    }

    static long E(Object obj, long j2) {
        return e.k(obj, j2);
    }

    private static e F() {
        Unsafe unsafe = a;
        if (unsafe == null) {
            return null;
        }
        if (!com.google.protobuf.e.c()) {
            return new d(unsafe);
        }
        if (c) {
            return new c(unsafe);
        }
        if (d) {
            return new b(unsafe);
        }
        return null;
    }

    static Object G(Object obj, long j2) {
        return e.l(obj, j2);
    }

    static Object H(Field field) {
        return e.m(field);
    }

    static Unsafe I() {
        try {
            return (Unsafe) AccessController.doPrivileged(new a());
        } catch (Throwable unused) {
            return null;
        }
    }

    static boolean J() {
        return g;
    }

    static boolean K() {
        return f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void L(Throwable th) {
        Logger.getLogger(c3.class.getName()).log(Level.WARNING, "platform method missing - proto runtime falling back to safer methods: " + th);
    }

    static long M(Field field) {
        return e.n(field);
    }

    static void N(Object obj, long j2, boolean z) {
        e.o(obj, j2, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void O(Object obj, long j2, boolean z) {
        R(obj, j2, z ? (byte) 1 : (byte) 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void P(Object obj, long j2, boolean z) {
        S(obj, j2, z ? (byte) 1 : (byte) 0);
    }

    static void Q(byte[] bArr, long j2, byte b2) {
        e.p(bArr, h + j2, b2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void R(Object obj, long j2, byte b2) {
        long j3 = (-4) & j2;
        int iC = C(obj, j3);
        int i2 = ((~((int) j2)) & 3) << 3;
        V(obj, j3, ((255 & b2) << i2) | (iC & (~(255 << i2))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void S(Object obj, long j2, byte b2) {
        long j3 = (-4) & j2;
        int i2 = (((int) j2) & 3) << 3;
        V(obj, j3, ((255 & b2) << i2) | (C(obj, j3) & (~(255 << i2))));
    }

    static void T(Object obj, long j2, double d2) {
        e.q(obj, j2, d2);
    }

    static void U(Object obj, long j2, float f2) {
        e.r(obj, j2, f2);
    }

    static void V(Object obj, long j2, int i2) {
        e.s(obj, j2, i2);
    }

    static void W(Object obj, long j2, long j3) {
        e.t(obj, j2, j3);
    }

    static void X(Object obj, long j2, Object obj2) {
        e.u(obj, j2, obj2);
    }

    private static boolean Y() {
        e eVar = e;
        if (eVar == null) {
            return false;
        }
        return eVar.v();
    }

    private static boolean Z() {
        e eVar = e;
        if (eVar == null) {
            return false;
        }
        return eVar.w();
    }

    static long k(ByteBuffer byteBuffer) {
        return e.k(byteBuffer, u);
    }

    static <T> T l(Class<T> cls) {
        try {
            return (T) a.allocateInstance(cls);
        } catch (InstantiationException e2) {
            throw new IllegalStateException(e2);
        }
    }

    private static int m(Class<?> cls) {
        if (g) {
            return e.a(cls);
        }
        return -1;
    }

    private static int n(Class<?> cls) {
        if (g) {
            return e.b(cls);
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Field o() {
        Field fieldR;
        if (com.google.protobuf.e.c() && (fieldR = r(Buffer.class, "effectiveDirectAddress")) != null) {
            return fieldR;
        }
        Field fieldR2 = r(Buffer.class, "address");
        if (fieldR2 == null || fieldR2.getType() != Long.TYPE) {
            return null;
        }
        return fieldR2;
    }

    static void p(long j2, byte[] bArr, long j3, long j4) {
        e.c(j2, bArr, j3, j4);
    }

    static boolean q(Class<?> cls) {
        if (!com.google.protobuf.e.c()) {
            return false;
        }
        try {
            Class<?> cls2 = b;
            Class cls3 = Boolean.TYPE;
            cls2.getMethod("peekLong", cls, cls3);
            cls2.getMethod("pokeLong", cls, Long.TYPE, cls3);
            Class cls4 = Integer.TYPE;
            cls2.getMethod("pokeInt", cls, cls4, cls3);
            cls2.getMethod("peekInt", cls, cls3);
            cls2.getMethod("pokeByte", cls, Byte.TYPE);
            cls2.getMethod("peekByte", cls);
            cls2.getMethod("pokeByteArray", cls, byte[].class, cls4, cls4);
            cls2.getMethod("peekByteArray", cls, byte[].class, cls4, cls4);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    private static Field r(Class<?> cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    private static long s(Field field) {
        e eVar;
        if (field == null || (eVar = e) == null) {
            return -1L;
        }
        return eVar.n(field);
    }

    static boolean t(Object obj, long j2) {
        return e.d(obj, j2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean u(Object obj, long j2) {
        return y(obj, j2) != 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean v(Object obj, long j2) {
        return z(obj, j2) != 0;
    }

    static byte w(long j2) {
        return e.e(j2);
    }

    static byte x(byte[] bArr, long j2) {
        return e.f(bArr, h + j2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static byte y(Object obj, long j2) {
        return (byte) ((C(obj, (-4) & j2) >>> ((int) (((~j2) & 3) << 3))) & 255);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static byte z(Object obj, long j2) {
        return (byte) ((C(obj, (-4) & j2) >>> ((int) ((j2 & 3) << 3))) & 255);
    }
}
