package com.google.common.base;

import java.io.Serializable;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
public abstract class p<T> implements Serializable {
    private static final long serialVersionUID = 0;

    p() {
    }

    public static <T> p<T> a() {
        return a.i();
    }

    public static <T> p<T> b(T t) {
        return t == null ? a() : new v(t);
    }

    public static <T> p<T> e(T t) {
        return new v(s.s(t));
    }

    public abstract T c();

    public abstract boolean d();

    public abstract boolean equals(Object obj);

    public abstract p<T> f(p<? extends T> pVar);

    public abstract T g(T t);

    public abstract T h();

    public abstract int hashCode();
}
