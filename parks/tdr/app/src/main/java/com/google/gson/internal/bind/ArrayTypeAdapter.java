package com.google.gson.internal.bind;

import com.google.gson.reflect.TypeToken;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import p047q6.e;
import p047q6.v;
import p047q6.w;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class ArrayTypeAdapter<E> extends v<Object> {
    public static final w c = new w() { // from class: com.google.gson.internal.bind.ArrayTypeAdapter.1
        @Override // p047q6.w
        public <T> v<T> b(e eVar, TypeToken<T> typeToken) {
            Type type = typeToken.getType();
            if (!(type instanceof GenericArrayType) && (!(type instanceof Class) || !((Class) type).isArray())) {
                return null;
            }
            Type typeG = p053s6.b.g(type);
            return new ArrayTypeAdapter(eVar, eVar.k(TypeToken.get(typeG)), p053s6.b.k(typeG));
        }
    };
    private final Class<E> a;
    private final v<E> b;

    public ArrayTypeAdapter(e eVar, v<E> vVar, Class<E> cls) {
        this.b = new d(eVar, vVar, cls);
        this.a = cls;
    }

    @Override // p047q6.v
    public Object b(p064v6.a aVar) throws IOException {
        if (aVar.U0() == p064v6.b.NULL) {
            aVar.F0();
            return null;
        }
        ArrayList arrayList = new ArrayList();
        aVar.a();
        while (aVar.R()) {
            arrayList.add(this.b.b(aVar));
        }
        aVar.E();
        int size = arrayList.size();
        Object objNewInstance = Array.newInstance((Class<?>) this.a, size);
        for (int i = 0; i < size; i++) {
            Array.set(objNewInstance, i, arrayList.get(i));
        }
        return objNewInstance;
    }

    @Override // p047q6.v
    public void d(p064v6.c cVar, Object obj) throws IOException {
        if (obj == null) {
            cVar.Y();
            return;
        }
        cVar.h();
        int length = Array.getLength(obj);
        for (int i = 0; i < length; i++) {
            this.b.d(cVar, (E) Array.get(obj, i));
        }
        cVar.E();
    }
}
