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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class C1156v2 {
    private static final Unsafe a;
    private static final Class b;
    private static final boolean c;
    private static final AbstractC1151u2 d;
    private static final boolean e;
    private static final boolean f;
    static final long g;
    static final boolean h;

    /* JADX WARN: Code duplicated, block: B:11:0x003d  */
    static {
        boolean z;
        boolean z2;
        AbstractC1151u2 abstractC1151u2;
        Unsafe unsafeL = l();
        a = unsafeL;
        int i = C1130q0.a;
        b = Memory.class;
        Class cls = Long.TYPE;
        boolean zA = A(cls);
        c = zA;
        Class cls2 = Integer.TYPE;
        boolean zA2 = A(cls2);
        AbstractC1151u2 c1141s2 = null;
        if (unsafeL != null) {
            if (zA) {
                c1141s2 = new C1146t2(unsafeL);
            } else if (zA2) {
                c1141s2 = new C1141s2(unsafeL);
            }
        }
        d = c1141s2;
        if (c1141s2 == null) {
            z = false;
        } else {
            try {
                Class<?> cls3 = c1141s2.a.getClass();
                cls3.getMethod("objectFieldOffset", Field.class);
                cls3.getMethod("getLong", Object.class, cls);
                if (b() == null) {
                    z = false;
                } else {
                    z = true;
                }
            } catch (Throwable th) {
                m(th);
            }
        }
        e = z;
        AbstractC1151u2 abstractC1151u3 = d;
        if (abstractC1151u3 == null) {
            z2 = false;
        } else {
            try {
                Class<?> cls4 = abstractC1151u3.a.getClass();
                cls4.getMethod("objectFieldOffset", Field.class);
                cls4.getMethod("arrayBaseOffset", Class.class);
                cls4.getMethod("arrayIndexScale", Class.class);
                cls4.getMethod("getInt", Object.class, cls);
                cls4.getMethod("putInt", Object.class, cls, cls2);
                cls4.getMethod("getLong", Object.class, cls);
                cls4.getMethod("putLong", Object.class, cls, cls);
                cls4.getMethod("getObject", Object.class, cls);
                cls4.getMethod("putObject", Object.class, cls, Object.class);
                z2 = true;
            } catch (Throwable th2) {
                m(th2);
                z2 = false;
            }
        }
        f = z2;
        g = E(byte[].class);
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
        if (fieldB != null && (abstractC1151u2 = d) != null) {
            abstractC1151u2.a.objectFieldOffset(fieldB);
        }
        h = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
    }

    private C1156v2() {
    }

    static boolean A(Class cls) {
        int i = C1130q0.a;
        try {
            Class cls2 = b;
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

    static boolean B(Object obj, long j) {
        return d.g(obj, j);
    }

    static boolean C() {
        return f;
    }

    static boolean D() {
        return e;
    }

    private static int E(Class cls) {
        if (f) {
            return d.a.arrayBaseOffset(cls);
        }
        return -1;
    }

    private static int a(Class cls) {
        if (f) {
            return d.a.arrayIndexScale(cls);
        }
        return -1;
    }

    private static Field b() {
        int i = C1130q0.a;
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
    public static void d(Object obj, long j, byte b2) {
        AbstractC1151u2 abstractC1151u2 = d;
        long j2 = (-4) & j;
        int i = abstractC1151u2.a.getInt(obj, j2);
        int i2 = ((~((int) j)) & 3) << 3;
        abstractC1151u2.a.putInt(obj, j2, ((255 & b2) << i2) | (i & (~(255 << i2))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void e(Object obj, long j, byte b2) {
        AbstractC1151u2 abstractC1151u2 = d;
        long j2 = (-4) & j;
        int i = (((int) j) & 3) << 3;
        abstractC1151u2.a.putInt(obj, j2, ((255 & b2) << i) | (abstractC1151u2.a.getInt(obj, j2) & (~(255 << i))));
    }

    static double f(Object obj, long j) {
        return d.a(obj, j);
    }

    static float g(Object obj, long j) {
        return d.b(obj, j);
    }

    static int h(Object obj, long j) {
        return d.a.getInt(obj, j);
    }

    static long i(Object obj, long j) {
        return d.a.getLong(obj, j);
    }

    static Object j(Class cls) {
        try {
            return a.allocateInstance(cls);
        } catch (InstantiationException e2) {
            throw new IllegalStateException(e2);
        }
    }

    static Object k(Object obj, long j) {
        return d.a.getObject(obj, j);
    }

    static Unsafe l() {
        try {
            return (Unsafe) AccessController.doPrivileged(new C1136r2());
        } catch (Throwable unused) {
            return null;
        }
    }

    static /* bridge */ /* synthetic */ void m(Throwable th) {
        Logger.getLogger(C1156v2.class.getName()).logp(Level.WARNING, "com.google.protobuf.UnsafeUtil", "logMissingMethod", "platform method missing - proto runtime falling back to safer methods: ".concat(th.toString()));
    }

    static void r(Object obj, long j, boolean z) {
        d.c(obj, j, z);
    }

    static void s(byte[] bArr, long j, byte b2) {
        d.d(bArr, g + j, b2);
    }

    static void t(Object obj, long j, double d2) {
        d.e(obj, j, d2);
    }

    static void u(Object obj, long j, float f2) {
        d.f(obj, j, f2);
    }

    static void v(Object obj, long j, int i) {
        d.a.putInt(obj, j, i);
    }

    static void w(Object obj, long j, long j2) {
        d.a.putLong(obj, j, j2);
    }

    static void x(Object obj, long j, Object obj2) {
        d.a.putObject(obj, j, obj2);
    }

    static /* bridge */ /* synthetic */ boolean y(Object obj, long j) {
        return ((byte) ((d.a.getInt(obj, (-4) & j) >>> ((int) (((~j) & 3) << 3))) & 255)) != 0;
    }

    static /* bridge */ /* synthetic */ boolean z(Object obj, long j) {
        return ((byte) ((d.a.getInt(obj, (-4) & j) >>> ((int) ((j & 3) << 3))) & 255)) != 0;
    }
}
