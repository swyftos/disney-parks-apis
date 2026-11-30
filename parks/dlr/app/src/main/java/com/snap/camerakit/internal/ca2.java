package com.snap.camerakit.internal;

import java.io.Serializable;
import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class ca2 {
    public static final Unsafe a;
    public static final Class b;
    public static final zz1 c;
    public static final boolean d;
    public static final boolean e;
    public static final long f;
    public static final boolean g;

    /* JADX WARN: Code duplicated, block: B:11:0x0030  */
    /* JADX WARN: Code duplicated, block: B:28:0x0099 A[PHI: r3
  0x0099: PHI (r3v19 java.lang.reflect.Field) = (r3v17 java.lang.reflect.Field), (r3v22 java.lang.reflect.Field) binds: [B:35:0x00a9, B:27:0x0097] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:29:0x009b  */
    static {
        zz1 aq1Var;
        Field declaredField;
        Unsafe unsafeD = d();
        a = unsafeD;
        b = o36.a;
        Class<?> cls = Long.TYPE;
        boolean zR = r(cls);
        boolean zR2 = r(Integer.TYPE);
        Field field = null;
        if (unsafeD == null) {
            aq1Var = null;
        } else if (!o36.a()) {
            aq1Var = new aq1(unsafeD);
        } else if (zR) {
            aq1Var = new xf1(unsafeD);
        } else if (zR2) {
            aq1Var = new x51(unsafeD);
        } else {
            aq1Var = null;
        }
        c = aq1Var;
        d = aq1Var == null ? false : aq1Var.n();
        e = aq1Var == null ? false : aq1Var.j();
        f = m(byte[].class);
        m(boolean[].class);
        q(boolean[].class);
        m(int[].class);
        q(int[].class);
        m(long[].class);
        q(long[].class);
        m(float[].class);
        q(float[].class);
        m(double[].class);
        q(double[].class);
        m(Object[].class);
        q(Object[].class);
        if (o36.a()) {
            try {
                declaredField = Buffer.class.getDeclaredField("effectiveDirectAddress");
            } catch (Throwable unused) {
                declaredField = null;
            }
            if (declaredField != null) {
                field = declaredField;
            } else {
                try {
                    declaredField = Buffer.class.getDeclaredField("address");
                } catch (Throwable unused2) {
                    declaredField = null;
                }
                if (declaredField != null && declaredField.getType() == cls) {
                    field = declaredField;
                }
            }
        } else {
            declaredField = Buffer.class.getDeclaredField("address");
            if (declaredField != null) {
                field = declaredField;
            }
        }
        if (field != null && aq1Var != null) {
            aq1Var.b(field);
        }
        g = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
    }

    public static byte a(Object obj, long j) {
        return (byte) ((c.q(obj, (-4) & j) >>> ((int) (((~j) & 3) << 3))) & 255);
    }

    public static int b(sm1 sm1Var, long j) {
        return c.q(sm1Var, j);
    }

    public static Object c(Class cls) {
        try {
            return a.allocateInstance(cls);
        } catch (InstantiationException e2) {
            throw new IllegalStateException(e2);
        }
    }

    public static Unsafe d() {
        try {
            return (Unsafe) AccessController.doPrivileged(new gw0());
        } catch (Throwable unused) {
            return null;
        }
    }

    public static void e(Object obj, long j, byte b2) {
        long j2 = (-4) & j;
        zz1 zz1Var = c;
        int iQ = zz1Var.q(obj, j2);
        int i = ((~((int) j)) & 3) << 3;
        zz1Var.g(obj, j2, ((255 & b2) << i) | (iQ & (~(255 << i))));
    }

    public static void f(Object obj, long j, double d2) {
        c.e(obj, j, d2);
    }

    public static void g(Object obj, long j, float f2) {
        c.f(obj, j, f2);
    }

    public static void h(Object obj, long j, int i) {
        c.g(obj, j, i);
    }

    public static void i(Object obj, long j, Serializable serializable) {
        c.c(j, obj, serializable);
    }

    public static void j(Object obj, long j, boolean z) {
        c.i(obj, j, z);
    }

    public static void k(Throwable th) {
        Logger.getLogger(ca2.class.getName()).log(Level.WARNING, "platform method missing - proto runtime falling back to safer methods: " + th);
    }

    public static byte l(Object obj, long j) {
        return (byte) ((c.q(obj, (-4) & j) >>> ((int) ((j & 3) << 3))) & 255);
    }

    public static int m(Class cls) {
        if (e) {
            return c.a(cls);
        }
        return -1;
    }

    public static long n(sm1 sm1Var, long j) {
        return c.r(sm1Var, j);
    }

    public static void o(Object obj, long j, byte b2) {
        long j2 = (-4) & j;
        zz1 zz1Var = c;
        int i = (((int) j) & 3) << 3;
        zz1Var.g(obj, j2, ((255 & b2) << i) | (zz1Var.q(obj, j2) & (~(255 << i))));
    }

    public static Object p(sm1 sm1Var, long j) {
        return c.s(sm1Var, j);
    }

    public static void q(Class cls) {
        if (e) {
            c.m(cls);
        }
    }

    public static boolean r(Class cls) {
        if (!o36.a()) {
            return false;
        }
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
}
