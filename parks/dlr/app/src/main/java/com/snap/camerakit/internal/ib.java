package com.snap.camerakit.internal;

import java.io.Serializable;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Arrays;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ib implements ParameterizedType, Serializable {
    public final Type a;
    public final Type b;
    public final Type[] c;

    public ib(Type type, Type type2, Type... typeArr) {
        if (type2 instanceof Class) {
            Class cls = (Class) type2;
            boolean z = Modifier.isStatic(cls.getModifiers()) || cls.getEnclosingClass() == null;
            if (type == null && !z) {
                throw new IllegalArgumentException();
            }
        }
        this.a = type == null ? null : jw.a(type);
        this.b = jw.a(type2);
        Type[] typeArr2 = (Type[]) typeArr.clone();
        this.c = typeArr2;
        int length = typeArr2.length;
        for (int i = 0; i < length; i++) {
            this.c[i].getClass();
            Type type3 = this.c[i];
            if ((type3 instanceof Class) && ((Class) type3).isPrimitive()) {
                throw new IllegalArgumentException();
            }
            Type[] typeArr3 = this.c;
            typeArr3[i] = jw.a(typeArr3[i]);
        }
    }

    public final boolean equals(Object obj) {
        return (obj instanceof ParameterizedType) && jw.f(this, (ParameterizedType) obj);
    }

    @Override // java.lang.reflect.ParameterizedType
    public final Type[] getActualTypeArguments() {
        return (Type[]) this.c.clone();
    }

    @Override // java.lang.reflect.ParameterizedType
    public final Type getOwnerType() {
        return this.a;
    }

    @Override // java.lang.reflect.ParameterizedType
    public final Type getRawType() {
        return this.b;
    }

    public final int hashCode() {
        int iHashCode = Arrays.hashCode(this.c) ^ this.b.hashCode();
        Type type = this.a;
        return (type != null ? type.hashCode() : 0) ^ iHashCode;
    }

    public final String toString() {
        int length = this.c.length;
        if (length == 0) {
            return jw.g(this.b);
        }
        StringBuilder sb = new StringBuilder((length + 1) * 30);
        sb.append(jw.g(this.b));
        sb.append("<");
        sb.append(jw.g(this.c[0]));
        for (int i = 1; i < length; i++) {
            sb.append(", ");
            sb.append(jw.g(this.c[i]));
        }
        sb.append(">");
        return sb.toString();
    }
}
