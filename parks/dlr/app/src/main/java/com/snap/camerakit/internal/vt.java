package com.snap.camerakit.internal;

import java.security.AccessController;
import java.security.PrivilegedActionException;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class vt extends vy4 {
    public static final Unsafe a;
    public static final long b;
    public static final long c;
    public static final long d;
    public static final long e;
    public static final long f;

    static {
        Unsafe unsafe;
        try {
            try {
                unsafe = Unsafe.getUnsafe();
            } catch (PrivilegedActionException e2) {
                throw new RuntimeException("Could not initialize intrinsics", e2.getCause());
            }
        } catch (SecurityException unused) {
            unsafe = (Unsafe) AccessController.doPrivileged(new ij());
        }
        try {
            c = unsafe.objectFieldOffset(je0.class.getDeclaredField("c"));
            b = unsafe.objectFieldOffset(je0.class.getDeclaredField("b"));
            d = unsafe.objectFieldOffset(je0.class.getDeclaredField("a"));
            e = unsafe.objectFieldOffset(m40.class.getDeclaredField("a"));
            f = unsafe.objectFieldOffset(m40.class.getDeclaredField("b"));
            a = unsafe;
        } catch (Exception e3) {
            yo.b(e3);
            throw new RuntimeException(e3);
        }
    }

    @Override // com.snap.camerakit.internal.vy4
    public final void a(m40 m40Var, m40 m40Var2) {
        a.putObject(m40Var, f, m40Var2);
    }

    @Override // com.snap.camerakit.internal.vy4
    public final void b(m40 m40Var, Thread thread) {
        a.putObject(m40Var, e, thread);
    }

    @Override // com.snap.camerakit.internal.vy4
    public final boolean c(je0 je0Var, m40 m40Var, m40 m40Var2) {
        return com.google.android.gms.internal.mlkit_vision_barcode.a.a(a, je0Var, c, m40Var, m40Var2);
    }

    @Override // com.snap.camerakit.internal.vy4
    public final boolean d(je0 je0Var, s26 s26Var) {
        return com.google.android.gms.internal.mlkit_vision_barcode.a.a(a, je0Var, b, s26Var, s26.b);
    }

    @Override // com.snap.camerakit.internal.vy4
    public final boolean e(je0 je0Var, Object obj, Object obj2) {
        return com.google.android.gms.internal.mlkit_vision_barcode.a.a(a, je0Var, d, obj, obj2);
    }
}
