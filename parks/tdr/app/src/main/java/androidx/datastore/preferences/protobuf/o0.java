package androidx.datastore.preferences.protobuf;

import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.security.PrivilegedExceptionAction;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: UnsafeUtil.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Unsafe f8843a = A();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Class<?> f8844b = C0807d.b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final boolean f8845c = m(Long.TYPE);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final boolean f8846d = m(Integer.TYPE);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final e f8847e = y();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final boolean f8848f = Q();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final boolean f8849g = P();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static final long f8850h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final long f8851i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final long f8852j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final long f8853k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final long f8854l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final long f8855m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final long f8856n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final long f8857o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final long f8858p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final long f8859q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final long f8860r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final long f8861s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final long f8862t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final long f8863u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final int f8864v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    static final boolean f8865w;

    /* JADX INFO: compiled from: UnsafeUtil.java */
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

    /* JADX INFO: compiled from: UnsafeUtil.java */
    private static final class b extends e {
        b(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // androidx.datastore.preferences.protobuf.o0.e
        public boolean c(Object obj, long j5) {
            return o0.f8865w ? o0.q(obj, j5) : o0.r(obj, j5);
        }

        @Override // androidx.datastore.preferences.protobuf.o0.e
        public double d(Object obj, long j5) {
            return Double.longBitsToDouble(g(obj, j5));
        }

        @Override // androidx.datastore.preferences.protobuf.o0.e
        public float e(Object obj, long j5) {
            return Float.intBitsToFloat(f(obj, j5));
        }

        @Override // androidx.datastore.preferences.protobuf.o0.e
        public void j(Object obj, long j5, boolean z4) {
            if (o0.f8865w) {
                o0.F(obj, j5, z4);
            } else {
                o0.G(obj, j5, z4);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.o0.e
        public void k(Object obj, long j5, byte b5) {
            if (o0.f8865w) {
                o0.I(obj, j5, b5);
            } else {
                o0.J(obj, j5, b5);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.o0.e
        public void l(Object obj, long j5, double d5) {
            o(obj, j5, Double.doubleToLongBits(d5));
        }

        @Override // androidx.datastore.preferences.protobuf.o0.e
        public void m(Object obj, long j5, float f5) {
            n(obj, j5, Float.floatToIntBits(f5));
        }

        @Override // androidx.datastore.preferences.protobuf.o0.e
        public boolean r() {
            return false;
        }
    }

    /* JADX INFO: compiled from: UnsafeUtil.java */
    private static final class c extends e {
        c(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // androidx.datastore.preferences.protobuf.o0.e
        public boolean c(Object obj, long j5) {
            return o0.f8865w ? o0.q(obj, j5) : o0.r(obj, j5);
        }

        @Override // androidx.datastore.preferences.protobuf.o0.e
        public double d(Object obj, long j5) {
            return Double.longBitsToDouble(g(obj, j5));
        }

        @Override // androidx.datastore.preferences.protobuf.o0.e
        public float e(Object obj, long j5) {
            return Float.intBitsToFloat(f(obj, j5));
        }

        @Override // androidx.datastore.preferences.protobuf.o0.e
        public void j(Object obj, long j5, boolean z4) {
            if (o0.f8865w) {
                o0.F(obj, j5, z4);
            } else {
                o0.G(obj, j5, z4);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.o0.e
        public void k(Object obj, long j5, byte b5) {
            if (o0.f8865w) {
                o0.I(obj, j5, b5);
            } else {
                o0.J(obj, j5, b5);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.o0.e
        public void l(Object obj, long j5, double d5) {
            o(obj, j5, Double.doubleToLongBits(d5));
        }

        @Override // androidx.datastore.preferences.protobuf.o0.e
        public void m(Object obj, long j5, float f5) {
            n(obj, j5, Float.floatToIntBits(f5));
        }

        @Override // androidx.datastore.preferences.protobuf.o0.e
        public boolean r() {
            return false;
        }
    }

    /* JADX INFO: compiled from: UnsafeUtil.java */
    private static final class d extends e {
        d(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // androidx.datastore.preferences.protobuf.o0.e
        public boolean c(Object obj, long j5) {
            return this.f8866a.getBoolean(obj, j5);
        }

        @Override // androidx.datastore.preferences.protobuf.o0.e
        public double d(Object obj, long j5) {
            return this.f8866a.getDouble(obj, j5);
        }

        @Override // androidx.datastore.preferences.protobuf.o0.e
        public float e(Object obj, long j5) {
            return this.f8866a.getFloat(obj, j5);
        }

        @Override // androidx.datastore.preferences.protobuf.o0.e
        public void j(Object obj, long j5, boolean z4) {
            this.f8866a.putBoolean(obj, j5, z4);
        }

        @Override // androidx.datastore.preferences.protobuf.o0.e
        public void k(Object obj, long j5, byte b5) {
            this.f8866a.putByte(obj, j5, b5);
        }

        @Override // androidx.datastore.preferences.protobuf.o0.e
        public void l(Object obj, long j5, double d5) {
            this.f8866a.putDouble(obj, j5, d5);
        }

        @Override // androidx.datastore.preferences.protobuf.o0.e
        public void m(Object obj, long j5, float f5) {
            this.f8866a.putFloat(obj, j5, f5);
        }

        @Override // androidx.datastore.preferences.protobuf.o0.e
        public boolean q() {
            if (!super.q()) {
                return false;
            }
            try {
                Class<?> cls = this.f8866a.getClass();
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
                o0.D(th);
                return false;
            }
        }

        @Override // androidx.datastore.preferences.protobuf.o0.e
        public boolean r() {
            if (!super.r()) {
                return false;
            }
            try {
                Class<?> cls = this.f8866a.getClass();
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
                o0.D(th);
                return false;
            }
        }
    }

    /* JADX INFO: compiled from: UnsafeUtil.java */
    private static abstract class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Unsafe f8866a;

        e(Unsafe unsafe) {
            this.f8866a = unsafe;
        }

        public final int a(Class<?> cls) {
            return this.f8866a.arrayBaseOffset(cls);
        }

        public final int b(Class<?> cls) {
            return this.f8866a.arrayIndexScale(cls);
        }

        public abstract boolean c(Object obj, long j5);

        public abstract double d(Object obj, long j5);

        public abstract float e(Object obj, long j5);

        public final int f(Object obj, long j5) {
            return this.f8866a.getInt(obj, j5);
        }

        public final long g(Object obj, long j5) {
            return this.f8866a.getLong(obj, j5);
        }

        public final Object h(Object obj, long j5) {
            return this.f8866a.getObject(obj, j5);
        }

        public final long i(Field field) {
            return this.f8866a.objectFieldOffset(field);
        }

        public abstract void j(Object obj, long j5, boolean z4);

        public abstract void k(Object obj, long j5, byte b5);

        public abstract void l(Object obj, long j5, double d5);

        public abstract void m(Object obj, long j5, float f5);

        public final void n(Object obj, long j5, int i5) {
            this.f8866a.putInt(obj, j5, i5);
        }

        public final void o(Object obj, long j5, long j6) {
            this.f8866a.putLong(obj, j5, j6);
        }

        public final void p(Object obj, long j5, Object obj2) {
            this.f8866a.putObject(obj, j5, obj2);
        }

        public boolean q() {
            Unsafe unsafe = this.f8866a;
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
                o0.D(th);
                return false;
            }
        }

        public boolean r() {
            Unsafe unsafe = this.f8866a;
            if (unsafe == null) {
                return false;
            }
            try {
                Class<?> cls = unsafe.getClass();
                cls.getMethod("objectFieldOffset", Field.class);
                cls.getMethod("getLong", Object.class, Long.TYPE);
                return o0.l() != null;
            } catch (Throwable th) {
                o0.D(th);
                return false;
            }
        }
    }

    static {
        long j5 = j(byte[].class);
        f8850h = j5;
        f8851i = j(boolean[].class);
        f8852j = k(boolean[].class);
        f8853k = j(int[].class);
        f8854l = k(int[].class);
        f8855m = j(long[].class);
        f8856n = k(long[].class);
        f8857o = j(float[].class);
        f8858p = k(float[].class);
        f8859q = j(double[].class);
        f8860r = k(double[].class);
        f8861s = j(Object[].class);
        f8862t = k(Object[].class);
        f8863u = o(l());
        f8864v = (int) (j5 & 7);
        f8865w = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
    }

    private o0() {
    }

    static Unsafe A() {
        try {
            return (Unsafe) AccessController.doPrivileged(new a());
        } catch (Throwable unused) {
            return null;
        }
    }

    static boolean B() {
        return f8849g;
    }

    static boolean C() {
        return f8848f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void D(Throwable th) {
        Logger.getLogger(o0.class.getName()).log(Level.WARNING, "platform method missing - proto runtime falling back to safer methods: " + th);
    }

    static void E(Object obj, long j5, boolean z4) {
        f8847e.j(obj, j5, z4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void F(Object obj, long j5, boolean z4) {
        I(obj, j5, z4 ? (byte) 1 : (byte) 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void G(Object obj, long j5, boolean z4) {
        J(obj, j5, z4 ? (byte) 1 : (byte) 0);
    }

    static void H(byte[] bArr, long j5, byte b5) {
        f8847e.k(bArr, f8850h + j5, b5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void I(Object obj, long j5, byte b5) {
        long j6 = (-4) & j5;
        int iW = w(obj, j6);
        int i5 = ((~((int) j5)) & 3) << 3;
        M(obj, j6, ((255 & b5) << i5) | (iW & (~(255 << i5))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void J(Object obj, long j5, byte b5) {
        long j6 = (-4) & j5;
        int i5 = (((int) j5) & 3) << 3;
        M(obj, j6, ((255 & b5) << i5) | (w(obj, j6) & (~(255 << i5))));
    }

    static void K(Object obj, long j5, double d5) {
        f8847e.l(obj, j5, d5);
    }

    static void L(Object obj, long j5, float f5) {
        f8847e.m(obj, j5, f5);
    }

    static void M(Object obj, long j5, int i5) {
        f8847e.n(obj, j5, i5);
    }

    static void N(Object obj, long j5, long j6) {
        f8847e.o(obj, j5, j6);
    }

    static void O(Object obj, long j5, Object obj2) {
        f8847e.p(obj, j5, obj2);
    }

    private static boolean P() {
        e eVar = f8847e;
        if (eVar == null) {
            return false;
        }
        return eVar.q();
    }

    private static boolean Q() {
        e eVar = f8847e;
        if (eVar == null) {
            return false;
        }
        return eVar.r();
    }

    static <T> T i(Class<T> cls) {
        try {
            return (T) f8843a.allocateInstance(cls);
        } catch (InstantiationException e5) {
            throw new IllegalStateException(e5);
        }
    }

    private static int j(Class<?> cls) {
        if (f8849g) {
            return f8847e.a(cls);
        }
        return -1;
    }

    private static int k(Class<?> cls) {
        if (f8849g) {
            return f8847e.b(cls);
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Field l() {
        Field fieldN;
        if (C0807d.c() && (fieldN = n(Buffer.class, "effectiveDirectAddress")) != null) {
            return fieldN;
        }
        Field fieldN2 = n(Buffer.class, "address");
        if (fieldN2 == null || fieldN2.getType() != Long.TYPE) {
            return null;
        }
        return fieldN2;
    }

    static boolean m(Class<?> cls) {
        if (!C0807d.c()) {
            return false;
        }
        try {
            Class<?> cls2 = f8844b;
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

    private static Field n(Class<?> cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    private static long o(Field field) {
        e eVar;
        if (field == null || (eVar = f8847e) == null) {
            return -1L;
        }
        return eVar.i(field);
    }

    static boolean p(Object obj, long j5) {
        return f8847e.c(obj, j5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean q(Object obj, long j5) {
        return s(obj, j5) != 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean r(Object obj, long j5) {
        return t(obj, j5) != 0;
    }

    private static byte s(Object obj, long j5) {
        return (byte) ((w(obj, (-4) & j5) >>> ((int) (((~j5) & 3) << 3))) & 255);
    }

    private static byte t(Object obj, long j5) {
        return (byte) ((w(obj, (-4) & j5) >>> ((int) ((j5 & 3) << 3))) & 255);
    }

    static double u(Object obj, long j5) {
        return f8847e.d(obj, j5);
    }

    static float v(Object obj, long j5) {
        return f8847e.e(obj, j5);
    }

    static int w(Object obj, long j5) {
        return f8847e.f(obj, j5);
    }

    static long x(Object obj, long j5) {
        return f8847e.g(obj, j5);
    }

    private static e y() {
        Unsafe unsafe = f8843a;
        if (unsafe == null) {
            return null;
        }
        if (!C0807d.c()) {
            return new d(unsafe);
        }
        if (f8845c) {
            return new c(unsafe);
        }
        if (f8846d) {
            return new b(unsafe);
        }
        return null;
    }

    static Object z(Object obj, long j5) {
        return f8847e.h(obj, j5);
    }
}
