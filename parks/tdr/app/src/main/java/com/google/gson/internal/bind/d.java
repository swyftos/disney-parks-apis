package com.google.gson.internal.bind;

import com.google.gson.reflect.TypeToken;
import java.io.IOException;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import p047q6.e;
import p047q6.v;

/* JADX INFO: compiled from: TypeAdapterRuntimeTypeWrapper.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class d<T> extends v<T> {
    private final e a;
    private final v<T> b;
    private final Type c;

    d(e eVar, v<T> vVar, Type type) {
        this.a = eVar;
        this.b = vVar;
        this.c = type;
    }

    private Type e(Type type, Object obj) {
        return (obj == null || !(type == Object.class || (type instanceof TypeVariable) || (type instanceof Class))) ? type : obj.getClass();
    }

    @Override // p047q6.v
    public T b(p064v6.a aVar) throws IOException {
        return this.b.b(aVar);
    }

    @Override // p047q6.v
    public void d(p064v6.c cVar, T t) throws IOException {
        v<T> vVarK = this.b;
        Type typeE = e(this.c, t);
        if (typeE != this.c) {
            vVarK = this.a.k(TypeToken.get(typeE));
            if (vVarK instanceof ReflectiveTypeAdapterFactory.b) {
                v<T> vVar = this.b;
                if (!(vVar instanceof ReflectiveTypeAdapterFactory.b)) {
                    vVarK = vVar;
                }
            }
        }
        vVarK.d(cVar, t);
    }
}
