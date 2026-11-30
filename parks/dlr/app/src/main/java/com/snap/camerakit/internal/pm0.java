package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class pm0 implements yd1 {
    public static final pm0 b = new pm0(null);
    public final Object a;

    public pm0(Object obj) {
        this.a = obj;
    }

    public static pm0 a(Object obj) {
        if (obj != null) {
            return new pm0(obj);
        }
        throw new NullPointerException("instance cannot be null");
    }

    public static pm0 b(Object obj) {
        return obj == null ? b : new pm0(obj);
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        return this.a;
    }
}
