package androidx.datastore.preferences.protobuf;

import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.security.PrivilegedExceptionAction;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
final class q1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Unsafe f7745a = A();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Class<?> f7746b = androidx.datastore.preferences.protobuf.d.b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final boolean f7747c = m(Long.TYPE);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final boolean f7748d = m(Integer.TYPE);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final e f7749e = y();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final boolean f7750f = Q();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final boolean f7751g = P();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static final long f7752h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final long f7753i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final long f7754j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final long f7755k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final long f7756l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final long f7757m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final long f7758n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final long f7759o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final long f7760p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final long f7761q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final long f7762r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final long f7763s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final long f7764t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final long f7765u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final int f7766v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    static final boolean f7767w;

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

        @Override // androidx.datastore.preferences.protobuf.q1.e
        public boolean c(Object obj, long j6) {
            return q1.f7767w ? q1.q(obj, j6) : q1.r(obj, j6);
        }

        @Override // androidx.datastore.preferences.protobuf.q1.e
        public double d(Object obj, long j6) {
            return Double.longBitsToDouble(g(obj, j6));
        }

        @Override // androidx.datastore.preferences.protobuf.q1.e
        public float e(Object obj, long j6) {
            return Float.intBitsToFloat(f(obj, j6));
        }

        @Override // androidx.datastore.preferences.protobuf.q1.e
        public void j(Object obj, long j6, boolean z5) {
            if (q1.f7767w) {
                q1.F(obj, j6, z5);
            } else {
                q1.G(obj, j6, z5);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.q1.e
        public void k(Object obj, long j6, byte b6) {
            if (q1.f7767w) {
                q1.I(obj, j6, b6);
            } else {
                q1.J(obj, j6, b6);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.q1.e
        public void l(Object obj, long j6, double d6) {
            o(obj, j6, Double.doubleToLongBits(d6));
        }

        @Override // androidx.datastore.preferences.protobuf.q1.e
        public void m(Object obj, long j6, float f6) {
            n(obj, j6, Float.floatToIntBits(f6));
        }

        @Override // androidx.datastore.preferences.protobuf.q1.e
        public boolean r() {
            return false;
        }
    }

    private static final class c extends e {
        c(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // androidx.datastore.preferences.protobuf.q1.e
        public boolean c(Object obj, long j6) {
            return q1.f7767w ? q1.q(obj, j6) : q1.r(obj, j6);
        }

        @Override // androidx.datastore.preferences.protobuf.q1.e
        public double d(Object obj, long j6) {
            return Double.longBitsToDouble(g(obj, j6));
        }

        @Override // androidx.datastore.preferences.protobuf.q1.e
        public float e(Object obj, long j6) {
            return Float.intBitsToFloat(f(obj, j6));
        }

        @Override // androidx.datastore.preferences.protobuf.q1.e
        public void j(Object obj, long j6, boolean z5) {
            if (q1.f7767w) {
                q1.F(obj, j6, z5);
            } else {
                q1.G(obj, j6, z5);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.q1.e
        public void k(Object obj, long j6, byte b6) {
            if (q1.f7767w) {
                q1.I(obj, j6, b6);
            } else {
                q1.J(obj, j6, b6);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.q1.e
        public void l(Object obj, long j6, double d6) {
            o(obj, j6, Double.doubleToLongBits(d6));
        }

        @Override // androidx.datastore.preferences.protobuf.q1.e
        public void m(Object obj, long j6, float f6) {
            n(obj, j6, Float.floatToIntBits(f6));
        }

        @Override // androidx.datastore.preferences.protobuf.q1.e
        public boolean r() {
            return false;
        }
    }

    private static final class d extends e {
        d(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // androidx.datastore.preferences.protobuf.q1.e
        public boolean c(Object obj, long j6) {
            return this.f7768a.getBoolean(obj, j6);
        }

        @Override // androidx.datastore.preferences.protobuf.q1.e
        public double d(Object obj, long j6) {
            return this.f7768a.getDouble(obj, j6);
        }

        @Override // androidx.datastore.preferences.protobuf.q1.e
        public float e(Object obj, long j6) {
            return this.f7768a.getFloat(obj, j6);
        }

        @Override // androidx.datastore.preferences.protobuf.q1.e
        public void j(Object obj, long j6, boolean z5) {
            this.f7768a.putBoolean(obj, j6, z5);
        }

        @Override // androidx.datastore.preferences.protobuf.q1.e
        public void k(Object obj, long j6, byte b6) {
            this.f7768a.putByte(obj, j6, b6);
        }

        @Override // androidx.datastore.preferences.protobuf.q1.e
        public void l(Object obj, long j6, double d6) {
            this.f7768a.putDouble(obj, j6, d6);
        }

        @Override // androidx.datastore.preferences.protobuf.q1.e
        public void m(Object obj, long j6, float f6) {
            this.f7768a.putFloat(obj, j6, f6);
        }

        @Override // androidx.datastore.preferences.protobuf.q1.e
        public boolean q() {
            if (!super.q()) {
                return false;
            }
            try {
                Class<?> cls = this.f7768a.getClass();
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
                q1.D(th);
                return false;
            }
        }

        @Override // androidx.datastore.preferences.protobuf.q1.e
        public boolean r() {
            if (!super.r()) {
                return false;
            }
            try {
                Class<?> cls = this.f7768a.getClass();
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
                q1.D(th);
                return false;
            }
        }
    }

    private static abstract class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Unsafe f7768a;

        e(Unsafe unsafe) {
            this.f7768a = unsafe;
        }

        public final int a(Class<?> cls) {
            return this.f7768a.arrayBaseOffset(cls);
        }

        public final int b(Class<?> cls) {
            return this.f7768a.arrayIndexScale(cls);
        }

        public abstract boolean c(Object obj, long j6);

        public abstract double d(Object obj, long j6);

        public abstract float e(Object obj, long j6);

        public final int f(Object obj, long j6) {
            return this.f7768a.getInt(obj, j6);
        }

        public final long g(Object obj, long j6) {
            return this.f7768a.getLong(obj, j6);
        }

        public final Object h(Object obj, long j6) {
            return this.f7768a.getObject(obj, j6);
        }

        public final long i(Field field) {
            return this.f7768a.objectFieldOffset(field);
        }

        public abstract void j(Object obj, long j6, boolean z5);

        public abstract void k(Object obj, long j6, byte b6);

        public abstract void l(Object obj, long j6, double d6);

        public abstract void m(Object obj, long j6, float f6);

        public final void n(Object obj, long j6, int i6) {
            this.f7768a.putInt(obj, j6, i6);
        }

        public final void o(Object obj, long j6, long j7) {
            this.f7768a.putLong(obj, j6, j7);
        }

        public final void p(Object obj, long j6, Object obj2) {
            this.f7768a.putObject(obj, j6, obj2);
        }

        public boolean q() {
            Unsafe unsafe = this.f7768a;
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
                q1.D(th);
                return false;
            }
        }

        public boolean r() {
            Unsafe unsafe = this.f7768a;
            if (unsafe == null) {
                return false;
            }
            try {
                Class<?> cls = unsafe.getClass();
                cls.getMethod("objectFieldOffset", Field.class);
                cls.getMethod("getLong", Object.class, Long.TYPE);
                return q1.l() != null;
            } catch (Throwable th) {
                q1.D(th);
                return false;
            }
        }
    }

    static {
        long j6 = j(byte[].class);
        f7752h = j6;
        f7753i = j(boolean[].class);
        f7754j = k(boolean[].class);
        f7755k = j(int[].class);
        f7756l = k(int[].class);
        f7757m = j(long[].class);
        f7758n = k(long[].class);
        f7759o = j(float[].class);
        f7760p = k(float[].class);
        f7761q = j(double[].class);
        f7762r = k(double[].class);
        f7763s = j(Object[].class);
        f7764t = k(Object[].class);
        f7765u = o(l());
        f7766v = (int) (j6 & 7);
        f7767w = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
    }

    private q1() {
    }

    static Unsafe A() {
        try {
            return (Unsafe) AccessController.doPrivileged(new a());
        } catch (Throwable unused) {
            return null;
        }
    }

    static boolean B() {
        return f7751g;
    }

    static boolean C() {
        return f7750f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void D(Throwable th) {
        Logger.getLogger(q1.class.getName()).log(Level.WARNING, "platform method missing - proto runtime falling back to safer methods: " + th);
    }

    static void E(Object obj, long j6, boolean z5) {
        f7749e.j(obj, j6, z5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void F(Object obj, long j6, boolean z5) {
        I(obj, j6, z5 ? (byte) 1 : (byte) 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void G(Object obj, long j6, boolean z5) {
        J(obj, j6, z5 ? (byte) 1 : (byte) 0);
    }

    static void H(byte[] bArr, long j6, byte b6) {
        f7749e.k(bArr, f7752h + j6, b6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void I(Object obj, long j6, byte b6) {
        long j7 = (-4) & j6;
        int iW = w(obj, j7);
        int i6 = ((~((int) j6)) & 3) << 3;
        M(obj, j7, ((255 & b6) << i6) | (iW & (~(255 << i6))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void J(Object obj, long j6, byte b6) {
        long j7 = (-4) & j6;
        int i6 = (((int) j6) & 3) << 3;
        M(obj, j7, ((255 & b6) << i6) | (w(obj, j7) & (~(255 << i6))));
    }

    static void K(Object obj, long j6, double d6) {
        f7749e.l(obj, j6, d6);
    }

    static void L(Object obj, long j6, float f6) {
        f7749e.m(obj, j6, f6);
    }

    static void M(Object obj, long j6, int i6) {
        f7749e.n(obj, j6, i6);
    }

    static void N(Object obj, long j6, long j7) {
        f7749e.o(obj, j6, j7);
    }

    static void O(Object obj, long j6, Object obj2) {
        f7749e.p(obj, j6, obj2);
    }

    private static boolean P() {
        e eVar = f7749e;
        if (eVar == null) {
            return false;
        }
        return eVar.q();
    }

    private static boolean Q() {
        e eVar = f7749e;
        if (eVar == null) {
            return false;
        }
        return eVar.r();
    }

    static <T> T i(Class<T> cls) {
        try {
            return (T) f7745a.allocateInstance(cls);
        } catch (InstantiationException e6) {
            throw new IllegalStateException(e6);
        }
    }

    private static int j(Class<?> cls) {
        if (f7751g) {
            return f7749e.a(cls);
        }
        return -1;
    }

    private static int k(Class<?> cls) {
        if (f7751g) {
            return f7749e.b(cls);
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Field l() {
        Field fieldN;
        if (androidx.datastore.preferences.protobuf.d.c() && (fieldN = n(Buffer.class, "effectiveDirectAddress")) != null) {
            return fieldN;
        }
        Field fieldN2 = n(Buffer.class, "address");
        if (fieldN2 == null || fieldN2.getType() != Long.TYPE) {
            return null;
        }
        return fieldN2;
    }

    static boolean m(Class<?> cls) {
        if (!androidx.datastore.preferences.protobuf.d.c()) {
            return false;
        }
        try {
            Class<?> cls2 = f7746b;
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
        if (field == null || (eVar = f7749e) == null) {
            return -1L;
        }
        return eVar.i(field);
    }

    static boolean p(Object obj, long j6) {
        return f7749e.c(obj, j6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean q(Object obj, long j6) {
        return s(obj, j6) != 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean r(Object obj, long j6) {
        return t(obj, j6) != 0;
    }

    private static byte s(Object obj, long j6) {
        return (byte) ((w(obj, (-4) & j6) >>> ((int) (((~j6) & 3) << 3))) & 255);
    }

    private static byte t(Object obj, long j6) {
        return (byte) ((w(obj, (-4) & j6) >>> ((int) ((j6 & 3) << 3))) & 255);
    }

    static double u(Object obj, long j6) {
        return f7749e.d(obj, j6);
    }

    static float v(Object obj, long j6) {
        return f7749e.e(obj, j6);
    }

    static int w(Object obj, long j6) {
        return f7749e.f(obj, j6);
    }

    static long x(Object obj, long j6) {
        return f7749e.g(obj, j6);
    }

    private static e y() {
        Unsafe unsafe = f7745a;
        if (unsafe == null) {
            return null;
        }
        if (!androidx.datastore.preferences.protobuf.d.c()) {
            return new d(unsafe);
        }
        if (f7747c) {
            return new c(unsafe);
        }
        if (f7748d) {
            return new b(unsafe);
        }
        return null;
    }

    static Object z(Object obj, long j6) {
        return f7749e.h(obj, j6);
    }
}
