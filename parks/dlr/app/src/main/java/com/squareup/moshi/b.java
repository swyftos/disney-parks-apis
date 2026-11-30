package com.squareup.moshi;

import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.Array;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Set;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
final class b extends h<Object> {
    public static final h.e c = new a();
    private final Class<?> a;
    private final h<Object> b;

    class a implements h.e {
        a() {
        }

        @Override // com.squareup.moshi.h.e
        public h<?> a(Type type, Set<? extends Annotation> set, v vVar) {
            Type typeA = z.a(type);
            if (typeA != null && set.isEmpty()) {
                return new b(z.g(typeA), vVar.d(typeA)).nullSafe();
            }
            return null;
        }
    }

    b(Class<?> cls, h<Object> hVar) {
        this.a = cls;
        this.b = hVar;
    }

    @Override // com.squareup.moshi.h
    public Object fromJson(m mVar) throws IOException {
        ArrayList arrayList = new ArrayList();
        mVar.b();
        while (mVar.D()) {
            arrayList.add(this.b.fromJson(mVar));
        }
        mVar.q();
        Object objNewInstance = Array.newInstance(this.a, arrayList.size());
        for (int i = 0; i < arrayList.size(); i++) {
            Array.set(objNewInstance, i, arrayList.get(i));
        }
        return objNewInstance;
    }

    @Override // com.squareup.moshi.h
    public void toJson(s sVar, Object obj) throws IOException {
        sVar.b();
        int length = Array.getLength(obj);
        for (int i = 0; i < length; i++) {
            this.b.toJson(sVar, Array.get(obj, i));
        }
        sVar.w();
    }

    public String toString() {
        return this.b + ".array()";
    }
}
