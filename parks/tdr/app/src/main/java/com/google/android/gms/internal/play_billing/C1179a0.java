package com.google.android.gms.internal.play_billing;

import java.lang.reflect.Field;
import java.security.AccessController;
import java.security.PrivilegedActionException;
import java.security.PrivilegedExceptionAction;
import sun.misc.Unsafe;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.a0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class C1179a0 extends X {
    static final Unsafe a;
    static final long b;
    static final long c;
    static final long d;
    static final long e;
    static final long f;

    static {
        Unsafe unsafe;
        try {
            try {
                unsafe = Unsafe.getUnsafe();
            } catch (PrivilegedActionException e2) {
                throw new RuntimeException("Could not initialize intrinsics", e2.getCause());
            }
        } catch (SecurityException unused) {
            unsafe = (Unsafe) AccessController.doPrivileged(new PrivilegedExceptionAction() { // from class: com.google.android.gms.internal.play_billing.g0
                @Override // java.security.PrivilegedExceptionAction
                public final Object run() throws IllegalAccessException {
                    Unsafe unsafe2 = C1179a0.a;
                    for (Field field : Unsafe.class.getDeclaredFields()) {
                        field.setAccessible(true);
                        Object obj = field.get(null);
                        if (Unsafe.class.isInstance(obj)) {
                            return (Unsafe) Unsafe.class.cast(obj);
                        }
                    }
                    throw new NoSuchFieldError("the Unsafe");
                }
            });
        }
        try {
            c = unsafe.objectFieldOffset(AbstractC1189c0.class.getDeclaredField("c"));
            b = unsafe.objectFieldOffset(AbstractC1189c0.class.getDeclaredField("b"));
            d = unsafe.objectFieldOffset(AbstractC1189c0.class.getDeclaredField("a"));
            e = unsafe.objectFieldOffset(C1184b0.class.getDeclaredField("a"));
            f = unsafe.objectFieldOffset(C1184b0.class.getDeclaredField("b"));
            a = unsafe;
        } catch (NoSuchFieldException e3) {
            throw new RuntimeException(e3);
        }
    }

    /* synthetic */ C1179a0(C1214h0 c1214h0) {
        super(null);
    }

    @Override // com.google.android.gms.internal.play_billing.X
    final U a(AbstractC1189c0 abstractC1189c0, U u) {
        U u2;
        do {
            u2 = abstractC1189c0.b;
            if (u == u2) {
                break;
            }
        } while (!e(abstractC1189c0, u2, u));
        return u2;
    }

    @Override // com.google.android.gms.internal.play_billing.X
    final C1184b0 b(AbstractC1189c0 abstractC1189c0, C1184b0 c1184b0) {
        C1184b0 c1184b1;
        do {
            c1184b1 = abstractC1189c0.c;
            if (c1184b0 == c1184b1) {
                break;
            }
        } while (!g(abstractC1189c0, c1184b1, c1184b0));
        return c1184b1;
    }

    @Override // com.google.android.gms.internal.play_billing.X
    final void c(C1184b0 c1184b0, C1184b0 c1184b1) {
        a.putObject(c1184b0, f, c1184b1);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.play_billing.X
    public final void d(C1184b0 c1184b0, Thread thread) {
        a.putObject(c1184b0, e, thread);
    }

    @Override // com.google.android.gms.internal.play_billing.X
    final boolean e(AbstractC1189c0 abstractC1189c0, U u, U u2) {
        return C1204f0.a(a, abstractC1189c0, b, u, u2);
    }

    @Override // com.google.android.gms.internal.play_billing.X
    final boolean f(AbstractC1189c0 abstractC1189c0, Object obj, Object obj2) {
        return C1204f0.a(a, abstractC1189c0, d, obj, obj2);
    }

    @Override // com.google.android.gms.internal.play_billing.X
    final boolean g(AbstractC1189c0 abstractC1189c0, C1184b0 c1184b0, C1184b0 c1184b1) {
        return C1204f0.a(a, abstractC1189c0, c, c1184b0, c1184b1);
    }
}
