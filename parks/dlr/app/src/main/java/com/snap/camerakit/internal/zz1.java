package com.snap.camerakit.internal;

import java.lang.reflect.Field;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class zz1 {
    public final Unsafe a;

    public zz1(Unsafe unsafe) {
        this.a = unsafe;
    }

    public final int a(Class cls) {
        return this.a.arrayBaseOffset(cls);
    }

    public final long b(Field field) {
        return this.a.objectFieldOffset(field);
    }

    public final void c(long j, Object obj, Object obj2) {
        this.a.putObject(obj, j, obj2);
    }

    public abstract void d(Object obj, long j, byte b);

    public abstract void e(Object obj, long j, double d);

    public abstract void f(Object obj, long j, float f);

    public final void g(Object obj, long j, int i) {
        this.a.putInt(obj, j, i);
    }

    public final void h(Object obj, long j, long j2) {
        this.a.putLong(obj, j, j2);
    }

    public abstract void i(Object obj, long j, boolean z);

    public boolean j() {
        Unsafe unsafe = this.a;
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
            ca2.k(th);
            return false;
        }
    }

    public abstract boolean k(Object obj, long j);

    public abstract byte l(Object obj, long j);

    public final int m(Class cls) {
        return this.a.arrayIndexScale(cls);
    }

    public abstract boolean n();

    public abstract double o(Object obj, long j);

    public abstract float p(Object obj, long j);

    public final int q(Object obj, long j) {
        return this.a.getInt(obj, j);
    }

    public final long r(Object obj, long j) {
        return this.a.getLong(obj, j);
    }

    public final Object s(Object obj, long j) {
        return this.a.getObject(obj, j);
    }
}
