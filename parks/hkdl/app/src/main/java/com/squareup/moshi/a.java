package com.squareup.moshi;

import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
final class a implements JsonAdapter.e {
    private final List<f> a;
    private final List<f> b;

    /* JADX INFO: renamed from: com.squareup.moshi.a$a, reason: collision with other inner class name */
    class C0008a extends JsonAdapter<Object> {
        final /* synthetic */ f a;
        final /* synthetic */ JsonAdapter b;
        final /* synthetic */ q c;
        final /* synthetic */ f d;
        final /* synthetic */ Set e;
        final /* synthetic */ Type f;

        C0008a(f fVar, JsonAdapter jsonAdapter, q qVar, f fVar2, Set set, Type type) {
            this.a = fVar;
            this.b = jsonAdapter;
            this.c = qVar;
            this.d = fVar2;
            this.e = set;
            this.f = type;
        }

        @Override // com.squareup.moshi.JsonAdapter
        public Object fromJson(i iVar) throws IOException {
            f fVar = this.d;
            if (fVar == null) {
                return this.b.fromJson(iVar);
            }
            if (!fVar.g && iVar.S() == i.b.NULL) {
                iVar.F();
                return null;
            }
            try {
                return this.d.b(this.c, iVar);
            } catch (InvocationTargetException e) {
                Throwable cause = e.getCause();
                if (cause instanceof IOException) {
                    throw ((IOException) cause);
                }
                throw new com.squareup.moshi.f(cause + " at " + iVar.getPath(), cause);
            }
        }

        @Override // com.squareup.moshi.JsonAdapter
        public void toJson(o oVar, Object obj) throws IOException {
            f fVar = this.a;
            if (fVar == null) {
                this.b.toJson(oVar, obj);
                return;
            }
            if (!fVar.g && obj == null) {
                oVar.F();
                return;
            }
            try {
                fVar.e(this.c, oVar, obj);
            } catch (InvocationTargetException e) {
                Throwable cause = e.getCause();
                if (cause instanceof IOException) {
                    throw ((IOException) cause);
                }
                throw new com.squareup.moshi.f(cause + " at " + oVar.getPath(), cause);
            }
        }

        public String toString() {
            return "JsonAdapter" + this.e + "(" + this.f + ")";
        }
    }

    class b extends f {
        b(Type type, Set set, Object obj, Method method, int i, int i2, boolean z) {
            super(type, set, obj, method, i, i2, z);
        }

        @Override // com.squareup.moshi.a.f
        public void e(q qVar, o oVar, Object obj) throws IOException, InvocationTargetException {
            d(oVar, obj);
        }
    }

    class c extends f {
        private JsonAdapter<Object> h;
        final /* synthetic */ Type[] i;
        final /* synthetic */ Type j;
        final /* synthetic */ Set k;
        final /* synthetic */ Set l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(Type type, Set set, Object obj, Method method, int i, int i2, boolean z, Type[] typeArr, Type type2, Set set2, Set set3) {
            super(type, set, obj, method, i, i2, z);
            this.i = typeArr;
            this.j = type2;
            this.k = set2;
            this.l = set3;
        }

        @Override // com.squareup.moshi.a.f
        public void a(q qVar, JsonAdapter.e eVar) {
            super.a(qVar, eVar);
            this.h = (s.d(this.i[0], this.j) && this.k.equals(this.l)) ? qVar.j(eVar, this.j, this.l) : qVar.e(this.j, this.l);
        }

        @Override // com.squareup.moshi.a.f
        public void e(q qVar, o oVar, Object obj) throws IOException, InvocationTargetException {
            this.h.toJson(oVar, c(obj));
        }
    }

    class d extends f {
        d(Type type, Set set, Object obj, Method method, int i, int i2, boolean z) {
            super(type, set, obj, method, i, i2, z);
        }

        @Override // com.squareup.moshi.a.f
        public Object b(q qVar, i iVar) throws IOException, InvocationTargetException {
            return c(iVar);
        }
    }

    class e extends f {
        JsonAdapter<Object> h;
        final /* synthetic */ Type[] i;
        final /* synthetic */ Type j;
        final /* synthetic */ Set k;
        final /* synthetic */ Set l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(Type type, Set set, Object obj, Method method, int i, int i2, boolean z, Type[] typeArr, Type type2, Set set2, Set set3) {
            super(type, set, obj, method, i, i2, z);
            this.i = typeArr;
            this.j = type2;
            this.k = set2;
            this.l = set3;
        }

        @Override // com.squareup.moshi.a.f
        public void a(q qVar, JsonAdapter.e eVar) {
            super.a(qVar, eVar);
            this.h = (s.d(this.i[0], this.j) && this.k.equals(this.l)) ? qVar.j(eVar, this.i[0], this.k) : qVar.e(this.i[0], this.k);
        }

        @Override // com.squareup.moshi.a.f
        public Object b(q qVar, i iVar) throws IOException, InvocationTargetException {
            return c(this.h.fromJson(iVar));
        }
    }

    static abstract class f {
        final Type a;
        final Set<? extends Annotation> b;
        final Object c;
        final Method d;
        final int e;
        final JsonAdapter<?>[] f;
        final boolean g;

        f(Type type, Set<? extends Annotation> set, Object obj, Method method, int i, int i2, boolean z) {
            this.a = tk0.a.a(type);
            this.b = set;
            this.c = obj;
            this.d = method;
            this.e = i2;
            this.f = new JsonAdapter[i - i2];
            this.g = z;
        }

        public void a(q qVar, JsonAdapter.e eVar) {
            if (this.f.length > 0) {
                Type[] genericParameterTypes = this.d.getGenericParameterTypes();
                Annotation[][] parameterAnnotations = this.d.getParameterAnnotations();
                int length = genericParameterTypes.length;
                for (int i = this.e; i < length; i++) {
                    Type type = ((ParameterizedType) genericParameterTypes[i]).getActualTypeArguments()[0];
                    Set<? extends Annotation> setL = tk0.a.l(parameterAnnotations[i]);
                    this.f[i - this.e] = (s.d(this.a, type) && this.b.equals(setL)) ? qVar.j(eVar, type, setL) : qVar.e(type, setL);
                }
            }
        }

        public Object b(q qVar, i iVar) throws IOException, InvocationTargetException {
            throw new AssertionError();
        }

        protected Object c(Object obj) throws InvocationTargetException {
            JsonAdapter<?>[] jsonAdapterArr = this.f;
            Object[] objArr = new Object[jsonAdapterArr.length + 1];
            objArr[0] = obj;
            System.arraycopy(jsonAdapterArr, 0, objArr, 1, jsonAdapterArr.length);
            try {
                return this.d.invoke(this.c, objArr);
            } catch (IllegalAccessException unused) {
                throw new AssertionError();
            }
        }

        protected Object d(Object obj, Object obj2) throws InvocationTargetException {
            JsonAdapter<?>[] jsonAdapterArr = this.f;
            Object[] objArr = new Object[jsonAdapterArr.length + 2];
            objArr[0] = obj;
            objArr[1] = obj2;
            System.arraycopy(jsonAdapterArr, 0, objArr, 2, jsonAdapterArr.length);
            try {
                return this.d.invoke(this.c, objArr);
            } catch (IllegalAccessException unused) {
                throw new AssertionError();
            }
        }

        public void e(q qVar, o oVar, Object obj) throws IOException, InvocationTargetException {
            throw new AssertionError();
        }
    }

    a(List<f> list, List<f> list2) {
        this.a = list;
        this.b = list2;
    }

    static f a(Object obj, Method method) {
        method.setAccessible(true);
        Type genericReturnType = method.getGenericReturnType();
        Set<? extends Annotation> setK = tk0.a.k(method);
        Type[] genericParameterTypes = method.getGenericParameterTypes();
        Annotation[][] parameterAnnotations = method.getParameterAnnotations();
        int length = genericParameterTypes.length;
        Class cls = Void.TYPE;
        if (length >= 1 && genericParameterTypes[0] == i.class && genericReturnType != cls && d(1, genericParameterTypes)) {
            return new d(genericReturnType, setK, obj, method, genericParameterTypes.length, 1, true);
        }
        if (genericParameterTypes.length == 1 && genericReturnType != cls) {
            return new e(genericReturnType, setK, obj, method, genericParameterTypes.length, 1, tk0.a.f(parameterAnnotations[0]), genericParameterTypes, genericReturnType, tk0.a.l(parameterAnnotations[0]), setK);
        }
        throw new IllegalArgumentException("Unexpected signature for " + method + ".\n@FromJson method signatures may have one of the following structures:\n    <any access modifier> R fromJson(JsonReader jsonReader) throws <any>;\n    <any access modifier> R fromJson(JsonReader jsonReader, JsonAdapter<any> delegate, <any more delegates>) throws <any>;\n    <any access modifier> R fromJson(T value) throws <any>;\n");
    }

    private static f b(List<f> list, Type type, Set<? extends Annotation> set) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            f fVar = list.get(i);
            if (s.d(fVar.a, type) && fVar.b.equals(set)) {
                return fVar;
            }
        }
        return null;
    }

    public static a c(Object obj) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (Class<?> superclass = obj.getClass(); superclass != Object.class; superclass = superclass.getSuperclass()) {
            for (Method method : superclass.getDeclaredMethods()) {
                if (method.isAnnotationPresent(r.class)) {
                    f fVarE = e(obj, method);
                    f fVarB = b(arrayList, fVarE.a, fVarE.b);
                    if (fVarB != null) {
                        throw new IllegalArgumentException("Conflicting @ToJson methods:\n    " + fVarB.d + "\n    " + fVarE.d);
                    }
                    arrayList.add(fVarE);
                }
                if (method.isAnnotationPresent(com.squareup.moshi.c.class)) {
                    f fVarA = a(obj, method);
                    f fVarB2 = b(arrayList2, fVarA.a, fVarA.b);
                    if (fVarB2 != null) {
                        throw new IllegalArgumentException("Conflicting @FromJson methods:\n    " + fVarB2.d + "\n    " + fVarA.d);
                    }
                    arrayList2.add(fVarA);
                }
            }
        }
        if (!arrayList.isEmpty() || !arrayList2.isEmpty()) {
            return new a(arrayList, arrayList2);
        }
        throw new IllegalArgumentException("Expected at least one @ToJson or @FromJson method on " + obj.getClass().getName());
    }

    private static boolean d(int i, Type[] typeArr) {
        int length = typeArr.length;
        while (i < length) {
            Type type = typeArr[i];
            if (!(type instanceof ParameterizedType) || ((ParameterizedType) type).getRawType() != JsonAdapter.class) {
                return false;
            }
            i++;
        }
        return true;
    }

    static f e(Object obj, Method method) {
        method.setAccessible(true);
        Type genericReturnType = method.getGenericReturnType();
        Type[] genericParameterTypes = method.getGenericParameterTypes();
        Annotation[][] parameterAnnotations = method.getParameterAnnotations();
        int length = genericParameterTypes.length;
        Class cls = Void.TYPE;
        if (length >= 2 && genericParameterTypes[0] == o.class && genericReturnType == cls && d(2, genericParameterTypes)) {
            return new b(genericParameterTypes[1], tk0.a.l(parameterAnnotations[1]), obj, method, genericParameterTypes.length, 2, true);
        }
        if (genericParameterTypes.length == 1 && genericReturnType != cls) {
            Set<? extends Annotation> setK = tk0.a.k(method);
            Set<? extends Annotation> setL = tk0.a.l(parameterAnnotations[0]);
            return new c(genericParameterTypes[0], setL, obj, method, genericParameterTypes.length, 1, tk0.a.f(parameterAnnotations[0]), genericParameterTypes, genericReturnType, setL, setK);
        }
        throw new IllegalArgumentException("Unexpected signature for " + method + ".\n@ToJson method signatures may have one of the following structures:\n    <any access modifier> void toJson(JsonWriter writer, T value) throws <any>;\n    <any access modifier> void toJson(JsonWriter writer, T value, JsonAdapter<any> delegate, <any more delegates>) throws <any>;\n    <any access modifier> R toJson(T value) throws <any>;\n");
    }

    @Override // com.squareup.moshi.JsonAdapter.e
    public JsonAdapter<?> create(Type type, Set<? extends Annotation> set, q qVar) {
        f fVarB = b(this.a, type, set);
        f fVarB2 = b(this.b, type, set);
        JsonAdapter jsonAdapterJ = null;
        if (fVarB == null && fVarB2 == null) {
            return null;
        }
        if (fVarB == null || fVarB2 == null) {
            try {
                jsonAdapterJ = qVar.j(this, type, set);
            } catch (IllegalArgumentException e2) {
                throw new IllegalArgumentException("No " + (fVarB == null ? "@ToJson" : "@FromJson") + " adapter for " + tk0.a.u(type, set), e2);
            }
        }
        JsonAdapter jsonAdapter = jsonAdapterJ;
        if (fVarB != null) {
            fVarB.a(qVar, this);
        }
        if (fVarB2 != null) {
            fVarB2.a(qVar, this);
        }
        return new C0008a(fVarB, jsonAdapter, qVar, fVarB2, set, type);
    }
}
