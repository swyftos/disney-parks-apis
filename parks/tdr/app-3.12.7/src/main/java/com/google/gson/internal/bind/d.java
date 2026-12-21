package com.google.gson.internal.bind;

import com.google.gson.reflect.TypeToken;
import java.io.IOException;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import p165m6.e;
import p165m6.v;

/* JADX INFO: compiled from: TypeAdapterRuntimeTypeWrapper.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class d<T> extends v<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e f32269a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final v<T> f32270b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Type f32271c;

    d(e eVar, v<T> vVar, Type type) {
        this.f32269a = eVar;
        this.f32270b = vVar;
        this.f32271c = type;
    }

    private Type e(Type type, Object obj) {
        return (obj == null || !(type == Object.class || (type instanceof TypeVariable) || (type instanceof Class))) ? type : obj.getClass();
    }

    @Override // p165m6.v
    public T b(p229r6.a aVar) throws IOException {
        return this.f32270b.b(aVar);
    }

    @Override // p165m6.v
    public void d(p229r6.c cVar, T t10) throws IOException {
        v<T> vVarL = this.f32270b;
        Type typeE = e(this.f32271c, t10);
        if (typeE != this.f32271c) {
            vVarL = this.f32269a.l(TypeToken.get(typeE));
            if (vVarL instanceof ReflectiveTypeAdapterFactory.b) {
                v<T> vVar = this.f32270b;
                if (!(vVar instanceof ReflectiveTypeAdapterFactory.b)) {
                    vVarL = vVar;
                }
            }
        }
        vVarL.d(cVar, t10);
    }
}
