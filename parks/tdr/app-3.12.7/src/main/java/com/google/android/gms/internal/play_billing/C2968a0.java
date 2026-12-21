package com.google.android.gms.internal.play_billing;

import java.lang.reflect.Field;
import java.security.AccessController;
import java.security.PrivilegedActionException;
import java.security.PrivilegedExceptionAction;
import sun.misc.Unsafe;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.a0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class C2968a0 extends X {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final Unsafe f29066a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final long f29067b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final long f29068c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final long f29069d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final long f29070e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final long f29071f;

    static {
        Unsafe unsafe;
        try {
            try {
                unsafe = Unsafe.getUnsafe();
            } catch (PrivilegedActionException e10) {
                throw new RuntimeException("Could not initialize intrinsics", e10.getCause());
            }
        } catch (SecurityException unused) {
            unsafe = (Unsafe) AccessController.doPrivileged(new PrivilegedExceptionAction() { // from class: com.google.android.gms.internal.play_billing.g0
                @Override // java.security.PrivilegedExceptionAction
                public final Object run() throws IllegalAccessException {
                    Unsafe unsafe2 = C2968a0.f29066a;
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
            f29068c = unsafe.objectFieldOffset(AbstractC2978c0.class.getDeclaredField("c"));
            f29067b = unsafe.objectFieldOffset(AbstractC2978c0.class.getDeclaredField("b"));
            f29069d = unsafe.objectFieldOffset(AbstractC2978c0.class.getDeclaredField("a"));
            f29070e = unsafe.objectFieldOffset(C2973b0.class.getDeclaredField("a"));
            f29071f = unsafe.objectFieldOffset(C2973b0.class.getDeclaredField("b"));
            f29066a = unsafe;
        } catch (NoSuchFieldException e11) {
            throw new RuntimeException(e11);
        }
    }

    /* synthetic */ C2968a0(C3003h0 c3003h0) {
        super(null);
    }

    @Override // com.google.android.gms.internal.play_billing.X
    final U a(AbstractC2978c0 abstractC2978c0, U u10) {
        U u11;
        do {
            u11 = abstractC2978c0.f29086b;
            if (u10 == u11) {
                break;
            }
        } while (!e(abstractC2978c0, u11, u10));
        return u11;
    }

    @Override // com.google.android.gms.internal.play_billing.X
    final C2973b0 b(AbstractC2978c0 abstractC2978c0, C2973b0 c2973b0) {
        C2973b0 c2973b1;
        do {
            c2973b1 = abstractC2978c0.f29087c;
            if (c2973b0 == c2973b1) {
                break;
            }
        } while (!g(abstractC2978c0, c2973b1, c2973b0));
        return c2973b1;
    }

    @Override // com.google.android.gms.internal.play_billing.X
    final void c(C2973b0 c2973b0, C2973b0 c2973b1) {
        f29066a.putObject(c2973b0, f29071f, c2973b1);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.play_billing.X
    public final void d(C2973b0 c2973b0, Thread thread) {
        f29066a.putObject(c2973b0, f29070e, thread);
    }

    @Override // com.google.android.gms.internal.play_billing.X
    final boolean e(AbstractC2978c0 abstractC2978c0, U u10, U u11) {
        return C2993f0.a(f29066a, abstractC2978c0, f29067b, u10, u11);
    }

    @Override // com.google.android.gms.internal.play_billing.X
    final boolean f(AbstractC2978c0 abstractC2978c0, Object obj, Object obj2) {
        return C2993f0.a(f29066a, abstractC2978c0, f29069d, obj, obj2);
    }

    @Override // com.google.android.gms.internal.play_billing.X
    final boolean g(AbstractC2978c0 abstractC2978c0, C2973b0 c2973b0, C2973b0 c2973b1) {
        return C2993f0.a(f29066a, abstractC2978c0, f29068c, c2973b0, c2973b1);
    }
}
