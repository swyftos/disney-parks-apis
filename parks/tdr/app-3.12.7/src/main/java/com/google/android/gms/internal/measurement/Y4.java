package com.google.android.gms.internal.measurement;

import java.lang.reflect.Field;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
abstract class Y4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Unsafe f27330a;

    Y4(Unsafe unsafe) {
        this.f27330a = unsafe;
    }

    public abstract double a(Object obj, long j10);

    public abstract float b(Object obj, long j10);

    public abstract void c(Object obj, long j10, boolean z10);

    public abstract void d(Object obj, long j10, byte b10);

    public abstract void e(Object obj, long j10, double d10);

    public abstract void f(Object obj, long j10, float f10);

    public abstract boolean g(Object obj, long j10);

    public final int h(Class cls) {
        return this.f27330a.arrayBaseOffset(cls);
    }

    public final int i(Class cls) {
        return this.f27330a.arrayIndexScale(cls);
    }

    public final int j(Object obj, long j10) {
        return this.f27330a.getInt(obj, j10);
    }

    public final long k(Object obj, long j10) {
        return this.f27330a.getLong(obj, j10);
    }

    public final long l(Field field) {
        return this.f27330a.objectFieldOffset(field);
    }

    public final Object m(Object obj, long j10) {
        return this.f27330a.getObject(obj, j10);
    }

    public final void n(Object obj, long j10, int i10) {
        this.f27330a.putInt(obj, j10, i10);
    }

    public final void o(Object obj, long j10, long j11) {
        this.f27330a.putLong(obj, j10, j11);
    }

    public final void p(Object obj, long j10, Object obj2) {
        this.f27330a.putObject(obj, j10, obj2);
    }
}
