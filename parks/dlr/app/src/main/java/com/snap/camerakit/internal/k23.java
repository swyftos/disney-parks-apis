package com.snap.camerakit.internal;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class k23 implements tk0 {
    public final ge2 a;
    public final boolean b;

    public k23(ge2 ge2Var, boolean z) {
        this.a = ge2Var;
        this.b = z;
    }

    @Override // com.snap.camerakit.internal.tk0
    public final va0 a(rk4 rk4Var, np5 np5Var) {
        Type[] actualTypeArguments;
        Type type = np5Var.b;
        if (!Map.class.isAssignableFrom(np5Var.a)) {
            return null;
        }
        Class clsE = jw.e(type);
        if (type == Properties.class) {
            actualTypeArguments = new Type[]{String.class, String.class};
        } else {
            if (type instanceof WildcardType) {
                type = ((WildcardType) type).getUpperBounds()[0];
            }
            if (!Map.class.isAssignableFrom(clsE)) {
                throw new IllegalArgumentException();
            }
            Type typeC = jw.c(type, clsE, jw.b(type, clsE, Map.class), new HashMap());
            actualTypeArguments = typeC instanceof ParameterizedType ? ((ParameterizedType) typeC).getActualTypeArguments() : new Type[]{Object.class, Object.class};
        }
        Type type2 = actualTypeArguments[0];
        return new ns2(this, rk4Var, actualTypeArguments[0], (type2 == Boolean.TYPE || type2 == Boolean.class) ? yy3.c : rk4Var.a(new np5(type2)), actualTypeArguments[1], rk4Var.a(new np5(actualTypeArguments[1])), this.a.a(np5Var));
    }
}
