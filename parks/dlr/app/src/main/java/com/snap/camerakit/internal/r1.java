package com.snap.camerakit.internal;

import java.io.Serializable;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class r1 implements GenericArrayType, Serializable {
    public final Type a;

    public r1(Type type) {
        this.a = jw.a(type);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof GenericArrayType) && jw.f(this, (GenericArrayType) obj);
    }

    @Override // java.lang.reflect.GenericArrayType
    public final Type getGenericComponentType() {
        return this.a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return jw.g(this.a) + "[]";
    }
}
