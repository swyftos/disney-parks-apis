package com.google.gson.internal.bind;

import com.google.gson.reflect.TypeToken;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import p165m6.e;
import p165m6.v;
import p165m6.w;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class ArrayTypeAdapter<E> extends v<Object> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final w f32129c = new w() { // from class: com.google.gson.internal.bind.ArrayTypeAdapter.1
        @Override // p165m6.w
        public <T> v<T> b(e eVar, TypeToken<T> typeToken) {
            Type type = typeToken.getType();
            if (!(type instanceof GenericArrayType) && (!(type instanceof Class) || !((Class) type).isArray())) {
                return null;
            }
            Type typeG = p190o6.b.g(type);
            return new ArrayTypeAdapter(eVar, eVar.l(TypeToken.get(typeG)), p190o6.b.k(typeG));
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class<E> f32130a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final v<E> f32131b;

    public ArrayTypeAdapter(e eVar, v<E> vVar, Class<E> cls) {
        this.f32131b = new d(eVar, vVar, cls);
        this.f32130a = cls;
    }

    @Override // p165m6.v
    public Object b(p229r6.a aVar) throws IOException {
        if (aVar.N0() == p229r6.b.NULL) {
            aVar.G0();
            return null;
        }
        ArrayList arrayList = new ArrayList();
        aVar.a();
        while (aVar.S()) {
            arrayList.add(this.f32131b.b(aVar));
        }
        aVar.D();
        int size = arrayList.size();
        Object objNewInstance = Array.newInstance((Class<?>) this.f32130a, size);
        for (int i10 = 0; i10 < size; i10++) {
            Array.set(objNewInstance, i10, arrayList.get(i10));
        }
        return objNewInstance;
    }

    @Override // p165m6.v
    public void d(p229r6.c cVar, Object obj) throws IOException {
        if (obj == null) {
            cVar.W();
            return;
        }
        cVar.h();
        int length = Array.getLength(obj);
        for (int i10 = 0; i10 < length; i10++) {
            this.f32131b.d(cVar, (E) Array.get(obj, i10));
        }
        cVar.D();
    }
}
