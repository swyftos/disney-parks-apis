package com.microblink.blinkcard.secured;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public abstract class lIIIlIlIlI {
    public static boolean llIIlIlIIl(Type type) {
        if (type == null) {
            return false;
        }
        if (type instanceof TypeVariable) {
            return true;
        }
        if (type instanceof Class) {
            Class cls = (Class) type;
            if (cls.getTypeParameters().length != 0) {
                return true;
            }
            return llIIlIlIIl(cls.getDeclaringClass());
        }
        if (type instanceof ParameterizedType) {
            for (Type type2 : ((ParameterizedType) type).getActualTypeArguments()) {
                if (llIIlIlIIl(type2)) {
                    return true;
                }
            }
            return false;
        }
        if (type instanceof WildcardType) {
            WildcardType wildcardType = (WildcardType) type;
            Type[] lowerBounds = wildcardType.getLowerBounds();
            if (lowerBounds != null) {
                for (Type type3 : lowerBounds) {
                    if (llIIlIlIIl(type3)) {
                        return true;
                    }
                }
            }
            Type[] upperBounds = wildcardType.getUpperBounds();
            if (upperBounds != null) {
                for (Type type4 : upperBounds) {
                    if (llIIlIlIIl(type4)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
