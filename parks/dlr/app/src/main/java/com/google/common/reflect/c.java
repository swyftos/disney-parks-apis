package com.google.common.reflect;

import com.google.common.base.s;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
abstract class c<T> {
    c() {
    }

    final Type capture() {
        Type genericSuperclass = getClass().getGenericSuperclass();
        s.l(genericSuperclass instanceof ParameterizedType, "%s isn't parameterized", genericSuperclass);
        return ((ParameterizedType) genericSuperclass).getActualTypeArguments()[0];
    }
}
