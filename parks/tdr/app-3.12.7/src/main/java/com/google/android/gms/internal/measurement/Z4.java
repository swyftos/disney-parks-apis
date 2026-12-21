package com.google.android.gms.internal.measurement;

import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class Z4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Unsafe f27335a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Class f27336b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final boolean f27337c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Y4 f27338d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final boolean f27339e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final boolean f27340f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static final long f27341g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static final boolean f27342h;

    /* JADX WARN: Code duplicated, block: B:11:0x003d  */
    static {
        boolean z10;
        boolean z11;
        Y4 y10;
        Unsafe unsafeL = l();
        f27335a = unsafeL;
        f27336b = U2.a();
        Class cls = Long.TYPE;
        boolean zA = A(cls);
        f27337c = zA;
        Class cls2 = Integer.TYPE;
        boolean zA2 = A(cls2);
        Y4 w10 = null;
        if (unsafeL != null) {
            if (zA) {
                w10 = new X4(unsafeL);
            } else if (zA2) {
                w10 = new W4(unsafeL);
            }
        }
        f27338d = w10;
        if (w10 == null) {
            z10 = false;
        } else {
            try {
                Class<?> cls3 = w10.f27330a.getClass();
                cls3.getMethod("objectFieldOffset", Field.class);
                cls3.getMethod("getLong", Object.class, cls);
                if (b() == null) {
                    z10 = false;
                } else {
                    z10 = true;
                }
            } catch (Throwable th) {
                m(th);
            }
        }
        f27339e = z10;
        Y4 y11 = f27338d;
        if (y11 == null) {
            z11 = false;
        } else {
            try {
                Class<?> cls4 = y11.f27330a.getClass();
                cls4.getMethod("objectFieldOffset", Field.class);
                cls4.getMethod("arrayBaseOffset", Class.class);
                cls4.getMethod("arrayIndexScale", Class.class);
                cls4.getMethod("getInt", Object.class, cls);
                cls4.getMethod("putInt", Object.class, cls, cls2);
                cls4.getMethod("getLong", Object.class, cls);
                cls4.getMethod("putLong", Object.class, cls, cls);
                cls4.getMethod("getObject", Object.class, cls);
                cls4.getMethod("putObject", Object.class, cls, Object.class);
                z11 = true;
            } catch (Throwable th2) {
                m(th2);
                z11 = false;
            }
        }
        f27340f = z11;
        f27341g = E(byte[].class);
        E(boolean[].class);
        a(boolean[].class);
        E(int[].class);
        a(int[].class);
        E(long[].class);
        a(long[].class);
        E(float[].class);
        a(float[].class);
        E(double[].class);
        a(double[].class);
        E(Object[].class);
        a(Object[].class);
        Field fieldB = b();
        if (fieldB != null && (y10 = f27338d) != null) {
            y10.l(fieldB);
        }
        f27342h = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
    }

    private Z4() {
    }

    static boolean A(Class cls) {
        int i10 = U2.f27295a;
        try {
            Class cls2 = f27336b;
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

    static boolean B(Object obj, long j10) {
        return f27338d.g(obj, j10);
    }

    static boolean C() {
        return f27340f;
    }

    static boolean D() {
        return f27339e;
    }

    private static int E(Class cls) {
        if (f27340f) {
            return f27338d.h(cls);
        }
        return -1;
    }

    private static int a(Class cls) {
        if (f27340f) {
            return f27338d.i(cls);
        }
        return -1;
    }

    private static Field b() {
        int i10 = U2.f27295a;
        Field fieldC = c(Buffer.class, "effectiveDirectAddress");
        if (fieldC != null) {
            return fieldC;
        }
        Field fieldC2 = c(Buffer.class, "address");
        if (fieldC2 == null || fieldC2.getType() != Long.TYPE) {
            return null;
        }
        return fieldC2;
    }

    private static Field c(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void d(Object obj, long j10, byte b10) {
        long j11 = (-4) & j10;
        Y4 y10 = f27338d;
        int iJ = y10.j(obj, j11);
        int i10 = ((~((int) j10)) & 3) << 3;
        y10.n(obj, j11, ((255 & b10) << i10) | (iJ & (~(255 << i10))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void e(Object obj, long j10, byte b10) {
        long j11 = (-4) & j10;
        Y4 y10 = f27338d;
        int i10 = (((int) j10) & 3) << 3;
        y10.n(obj, j11, ((255 & b10) << i10) | (y10.j(obj, j11) & (~(255 << i10))));
    }

    static double f(Object obj, long j10) {
        return f27338d.a(obj, j10);
    }

    static float g(Object obj, long j10) {
        return f27338d.b(obj, j10);
    }

    static int h(Object obj, long j10) {
        return f27338d.j(obj, j10);
    }

    static long i(Object obj, long j10) {
        return f27338d.k(obj, j10);
    }

    static Object j(Class cls) {
        try {
            return f27335a.allocateInstance(cls);
        } catch (InstantiationException e10) {
            throw new IllegalStateException(e10);
        }
    }

    static Object k(Object obj, long j10) {
        return f27338d.m(obj, j10);
    }

    static Unsafe l() {
        try {
            return (Unsafe) AccessController.doPrivileged(new V4());
        } catch (Throwable unused) {
            return null;
        }
    }

    static /* bridge */ /* synthetic */ void m(Throwable th) {
        Logger.getLogger(Z4.class.getName()).logp(Level.WARNING, "com.google.protobuf.UnsafeUtil", "logMissingMethod", "platform method missing - proto runtime falling back to safer methods: ".concat(th.toString()));
    }

    static void r(Object obj, long j10, boolean z10) {
        f27338d.c(obj, j10, z10);
    }

    static void s(byte[] bArr, long j10, byte b10) {
        f27338d.d(bArr, f27341g + j10, b10);
    }

    static void t(Object obj, long j10, double d10) {
        f27338d.e(obj, j10, d10);
    }

    static void u(Object obj, long j10, float f10) {
        f27338d.f(obj, j10, f10);
    }

    static void v(Object obj, long j10, int i10) {
        f27338d.n(obj, j10, i10);
    }

    static void w(Object obj, long j10, long j11) {
        f27338d.o(obj, j10, j11);
    }

    static void x(Object obj, long j10, Object obj2) {
        f27338d.p(obj, j10, obj2);
    }

    static /* bridge */ /* synthetic */ boolean y(Object obj, long j10) {
        return ((byte) ((f27338d.j(obj, (-4) & j10) >>> ((int) (((~j10) & 3) << 3))) & 255)) != 0;
    }

    static /* bridge */ /* synthetic */ boolean z(Object obj, long j10) {
        return ((byte) ((f27338d.j(obj, (-4) & j10) >>> ((int) ((j10 & 3) << 3))) & 255)) != 0;
    }
}
