package com.snap.camerakit.internal;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public class np5<T> {
    public final Class a;
    public final Type b;
    public final int c;

    public np5() {
        Type genericSuperclass = getClass().getGenericSuperclass();
        if (genericSuperclass instanceof Class) {
            throw new RuntimeException("Missing type parameter.");
        }
        Type typeA = jw.a(((ParameterizedType) genericSuperclass).getActualTypeArguments()[0]);
        this.b = typeA;
        this.a = jw.e(typeA);
        this.c = typeA.hashCode();
    }

    public final boolean equals(Object obj) {
        return (obj instanceof np5) && jw.f(this.b, ((np5) obj).b);
    }

    public final int hashCode() {
        return this.c;
    }

    public final String toString() {
        return jw.g(this.b);
    }

    public np5(Type type) {
        type.getClass();
        Type typeA = jw.a(type);
        this.b = typeA;
        this.a = jw.e(typeA);
        this.c = typeA.hashCode();
    }
}
