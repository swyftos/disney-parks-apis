package com.snap.camerakit.internal;

import java.io.Serializable;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ul implements WildcardType, Serializable {
    public final Type a;
    public final Type b;

    public ul(Type[] typeArr, Type[] typeArr2) {
        if (typeArr2.length > 1) {
            throw new IllegalArgumentException();
        }
        if (typeArr.length != 1) {
            throw new IllegalArgumentException();
        }
        if (typeArr2.length != 1) {
            typeArr[0].getClass();
            Type type = typeArr[0];
            if ((type instanceof Class) && ((Class) type).isPrimitive()) {
                throw new IllegalArgumentException();
            }
            this.b = null;
            this.a = jw.a(typeArr[0]);
            return;
        }
        typeArr2[0].getClass();
        Type type2 = typeArr2[0];
        if ((type2 instanceof Class) && ((Class) type2).isPrimitive()) {
            throw new IllegalArgumentException();
        }
        if (typeArr[0] != Object.class) {
            throw new IllegalArgumentException();
        }
        this.b = jw.a(typeArr2[0]);
        this.a = Object.class;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof WildcardType) && jw.f(this, (WildcardType) obj);
    }

    @Override // java.lang.reflect.WildcardType
    public final Type[] getLowerBounds() {
        Type type = this.b;
        return type != null ? new Type[]{type} : jw.a;
    }

    @Override // java.lang.reflect.WildcardType
    public final Type[] getUpperBounds() {
        return new Type[]{this.a};
    }

    public final int hashCode() {
        Type type = this.b;
        return (this.a.hashCode() + 31) ^ (type != null ? type.hashCode() + 31 : 1);
    }

    public final String toString() {
        if (this.b != null) {
            return "? super " + jw.g(this.b);
        }
        if (this.a == Object.class) {
            return "?";
        }
        return "? extends " + jw.g(this.a);
    }
}
