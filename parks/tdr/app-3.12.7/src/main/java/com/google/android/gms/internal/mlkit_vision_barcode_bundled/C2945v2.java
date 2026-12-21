package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.util.logging.Level;
import java.util.logging.Logger;
import libcore.io.Memory;
import sun.misc.Unsafe;

/* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_vision_barcode_bundled.v2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class C2945v2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Unsafe f28726a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Class f28727b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final boolean f28728c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final AbstractC2940u2 f28729d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final boolean f28730e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final boolean f28731f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static final long f28732g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static final boolean f28733h;

    /* JADX WARN: Code duplicated, block: B:11:0x003d  */
    static {
        boolean z10;
        boolean z11;
        AbstractC2940u2 abstractC2940u2;
        Unsafe unsafeL = l();
        f28726a = unsafeL;
        int i10 = C2919q0.f28689a;
        f28727b = Memory.class;
        Class cls = Long.TYPE;
        boolean zA = A(cls);
        f28728c = zA;
        Class cls2 = Integer.TYPE;
        boolean zA2 = A(cls2);
        AbstractC2940u2 c2930s2 = null;
        if (unsafeL != null) {
            if (zA) {
                c2930s2 = new C2935t2(unsafeL);
            } else if (zA2) {
                c2930s2 = new C2930s2(unsafeL);
            }
        }
        f28729d = c2930s2;
        if (c2930s2 == null) {
            z10 = false;
        } else {
            try {
                Class<?> cls3 = c2930s2.f28720a.getClass();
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
        f28730e = z10;
        AbstractC2940u2 abstractC2940u3 = f28729d;
        if (abstractC2940u3 == null) {
            z11 = false;
        } else {
            try {
                Class<?> cls4 = abstractC2940u3.f28720a.getClass();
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
        f28731f = z11;
        f28732g = E(byte[].class);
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
        if (fieldB != null && (abstractC2940u2 = f28729d) != null) {
            abstractC2940u2.f28720a.objectFieldOffset(fieldB);
        }
        f28733h = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
    }

    private C2945v2() {
    }

    static boolean A(Class cls) {
        int i10 = C2919q0.f28689a;
        try {
            Class cls2 = f28727b;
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
        return f28729d.g(obj, j10);
    }

    static boolean C() {
        return f28731f;
    }

    static boolean D() {
        return f28730e;
    }

    private static int E(Class cls) {
        if (f28731f) {
            return f28729d.f28720a.arrayBaseOffset(cls);
        }
        return -1;
    }

    private static int a(Class cls) {
        if (f28731f) {
            return f28729d.f28720a.arrayIndexScale(cls);
        }
        return -1;
    }

    private static Field b() {
        int i10 = C2919q0.f28689a;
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
        AbstractC2940u2 abstractC2940u2 = f28729d;
        long j11 = (-4) & j10;
        int i10 = abstractC2940u2.f28720a.getInt(obj, j11);
        int i11 = ((~((int) j10)) & 3) << 3;
        abstractC2940u2.f28720a.putInt(obj, j11, ((255 & b10) << i11) | (i10 & (~(255 << i11))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void e(Object obj, long j10, byte b10) {
        AbstractC2940u2 abstractC2940u2 = f28729d;
        long j11 = (-4) & j10;
        int i10 = (((int) j10) & 3) << 3;
        abstractC2940u2.f28720a.putInt(obj, j11, ((255 & b10) << i10) | (abstractC2940u2.f28720a.getInt(obj, j11) & (~(255 << i10))));
    }

    static double f(Object obj, long j10) {
        return f28729d.a(obj, j10);
    }

    static float g(Object obj, long j10) {
        return f28729d.b(obj, j10);
    }

    static int h(Object obj, long j10) {
        return f28729d.f28720a.getInt(obj, j10);
    }

    static long i(Object obj, long j10) {
        return f28729d.f28720a.getLong(obj, j10);
    }

    static Object j(Class cls) {
        try {
            return f28726a.allocateInstance(cls);
        } catch (InstantiationException e10) {
            throw new IllegalStateException(e10);
        }
    }

    static Object k(Object obj, long j10) {
        return f28729d.f28720a.getObject(obj, j10);
    }

    static Unsafe l() {
        try {
            return (Unsafe) AccessController.doPrivileged(new C2925r2());
        } catch (Throwable unused) {
            return null;
        }
    }

    static /* bridge */ /* synthetic */ void m(Throwable th) {
        Logger.getLogger(C2945v2.class.getName()).logp(Level.WARNING, "com.google.protobuf.UnsafeUtil", "logMissingMethod", "platform method missing - proto runtime falling back to safer methods: ".concat(th.toString()));
    }

    static void r(Object obj, long j10, boolean z10) {
        f28729d.c(obj, j10, z10);
    }

    static void s(byte[] bArr, long j10, byte b10) {
        f28729d.d(bArr, f28732g + j10, b10);
    }

    static void t(Object obj, long j10, double d10) {
        f28729d.e(obj, j10, d10);
    }

    static void u(Object obj, long j10, float f10) {
        f28729d.f(obj, j10, f10);
    }

    static void v(Object obj, long j10, int i10) {
        f28729d.f28720a.putInt(obj, j10, i10);
    }

    static void w(Object obj, long j10, long j11) {
        f28729d.f28720a.putLong(obj, j10, j11);
    }

    static void x(Object obj, long j10, Object obj2) {
        f28729d.f28720a.putObject(obj, j10, obj2);
    }

    static /* bridge */ /* synthetic */ boolean y(Object obj, long j10) {
        return ((byte) ((f28729d.f28720a.getInt(obj, (-4) & j10) >>> ((int) (((~j10) & 3) << 3))) & 255)) != 0;
    }

    static /* bridge */ /* synthetic */ boolean z(Object obj, long j10) {
        return ((byte) ((f28729d.f28720a.getInt(obj, (-4) & j10) >>> ((int) ((j10 & 3) << 3))) & 255)) != 0;
    }
}
