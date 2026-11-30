package com.snap.camerakit.internal;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.Collection;
import java.util.HashMap;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class xo4 implements tk0 {
    public final ge2 a;

    public xo4(ge2 ge2Var) {
        this.a = ge2Var;
    }

    @Override // com.snap.camerakit.internal.tk0
    public final va0 a(rk4 rk4Var, np5 np5Var) {
        Type type = np5Var.b;
        Class cls = np5Var.a;
        if (!Collection.class.isAssignableFrom(cls)) {
            return null;
        }
        if (type instanceof WildcardType) {
            type = ((WildcardType) type).getUpperBounds()[0];
        }
        if (!Collection.class.isAssignableFrom(cls)) {
            throw new IllegalArgumentException();
        }
        Type typeC = jw.c(type, cls, jw.b(type, cls, Collection.class), new HashMap());
        if (typeC instanceof WildcardType) {
            typeC = ((WildcardType) typeC).getUpperBounds()[0];
        }
        Type type2 = typeC instanceof ParameterizedType ? ((ParameterizedType) typeC).getActualTypeArguments()[0] : Object.class;
        return new xc4(rk4Var, type2, rk4Var.a(new np5(type2)), this.a.a(np5Var));
    }
}
