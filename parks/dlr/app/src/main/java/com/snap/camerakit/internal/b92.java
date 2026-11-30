package com.snap.camerakit.internal;

import java.io.Serializable;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class b92 implements wh1, Serializable {
    public transient wh1 a;
    public final Object b;
    public final Class c;
    public final String d;
    public final String e;
    public final boolean f;

    public b92(Object obj, Class cls, String str, String str2, boolean z) {
        this.b = obj;
        this.c = cls;
        this.d = str;
        this.e = str2;
        this.f = z;
    }

    public abstract wh1 c();

    public final b85 d() {
        Class cls = this.c;
        if (!this.f) {
            return ez1.b(cls);
        }
        ez1.a.getClass();
        return new fw5(cls);
    }
}
