package com.snap.camerakit.internal;

/* JADX INFO: loaded from: classes31.dex */
public abstract class yl2 implements l45 {
    public Object a;

    public final Object b() {
        Object obj = this.a;
        if (obj != null) {
            return obj;
        }
        throw new IllegalStateException("parentComponent() should be called before");
    }
}
