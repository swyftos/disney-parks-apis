package com.google.common.base;

import java.io.Serializable;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public abstract class m<T> implements Serializable {
    private static final long serialVersionUID = 0;

    m() {
    }

    public static <T> m<T> a() {
        return a.h();
    }

    public static <T> m<T> b(T t) {
        return t == null ? a() : new s(t);
    }

    public static <T> m<T> e(T t) {
        return new s(p.s(t));
    }

    public abstract T c();

    public abstract boolean d();

    public abstract T f(T t);

    public abstract T g();
}
