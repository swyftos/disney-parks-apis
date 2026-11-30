package com.snap.camerakit.internal;

import java.lang.reflect.Field;
import java.nio.Buffer;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class aq1 extends zz1 {
    public aq1(Unsafe unsafe) {
        super(unsafe);
    }

    @Override // com.snap.camerakit.internal.zz1
    public final void d(Object obj, long j, byte b) {
        this.a.putByte(obj, j, b);
    }

    @Override // com.snap.camerakit.internal.zz1
    public final void e(Object obj, long j, double d) {
        this.a.putDouble(obj, j, d);
    }

    @Override // com.snap.camerakit.internal.zz1
    public final void f(Object obj, long j, float f) {
        this.a.putFloat(obj, j, f);
    }

    @Override // com.snap.camerakit.internal.zz1
    public final void i(Object obj, long j, boolean z) {
        this.a.putBoolean(obj, j, z);
    }

    @Override // com.snap.camerakit.internal.zz1
    public final boolean j() {
        if (!super.j()) {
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
            ca2.k(th);
            return false;
        }
    }

    @Override // com.snap.camerakit.internal.zz1
    public final boolean k(Object obj, long j) {
        return this.a.getBoolean(obj, j);
    }

    @Override // com.snap.camerakit.internal.zz1
    public final byte l(Object obj, long j) {
        return this.a.getByte(obj, j);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0038 A[PHI: r4
  0x0038: PHI (r4v13 java.lang.reflect.Field) = (r4v5 java.lang.reflect.Field), (r4v16 java.lang.reflect.Field) binds: [B:22:0x004a, B:12:0x0036] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:16:0x003c  */
    @Override // com.snap.camerakit.internal.zz1
    public final boolean n() {
        Field declaredField;
        Class<?> cls = Long.TYPE;
        Unsafe unsafe = this.a;
        if (unsafe != null) {
            try {
                Class<?> cls2 = unsafe.getClass();
                cls2.getMethod("objectFieldOffset", Field.class);
                cls2.getMethod("getLong", Object.class, cls);
                Field field = null;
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
                if (field != null) {
                    try {
                        Class<?> cls3 = this.a.getClass();
                        cls3.getMethod("getByte", cls);
                        cls3.getMethod("putByte", cls, Byte.TYPE);
                        cls3.getMethod("getInt", cls);
                        cls3.getMethod("putInt", cls, Integer.TYPE);
                        cls3.getMethod("getLong", cls);
                        cls3.getMethod("putLong", cls, cls);
                        cls3.getMethod("copyMemory", cls, cls, cls);
                        cls3.getMethod("copyMemory", Object.class, cls, Object.class, cls, cls);
                        return true;
                    } catch (Throwable th) {
                        ca2.k(th);
                        return false;
                    }
                }
            } catch (Throwable th2) {
                ca2.k(th2);
            }
        }
        return false;
    }

    @Override // com.snap.camerakit.internal.zz1
    public final double o(Object obj, long j) {
        return this.a.getDouble(obj, j);
    }

    @Override // com.snap.camerakit.internal.zz1
    public final float p(Object obj, long j) {
        return this.a.getFloat(obj, j);
    }
}
