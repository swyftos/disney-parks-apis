package com.squareup.moshi;

import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
final class ClassJsonAdapter<T> extends JsonAdapter<T> {
    public static final JsonAdapter.e FACTORY = new a();
    private final com.squareup.moshi.b<T> classFactory;
    private final b<?>[] fieldsArray;
    private final i.a options;

    class a implements JsonAdapter.e {
        a() {
        }

        private void a(q qVar, Type type, Map<String, b<?>> map) {
            d dVar;
            Class<?> clsG = s.g(type);
            boolean zJ = tk0.a.j(clsG);
            for (Field field : clsG.getDeclaredFields()) {
                if (b(zJ, field.getModifiers()) && ((dVar = (d) field.getAnnotation(d.class)) == null || !dVar.ignore())) {
                    Type typeQ = tk0.a.q(type, clsG, field.getGenericType());
                    Set<? extends Annotation> setK = tk0.a.k(field);
                    String name = field.getName();
                    JsonAdapter<T> jsonAdapterF = qVar.f(typeQ, setK, name);
                    field.setAccessible(true);
                    String strM = tk0.a.m(name, dVar);
                    b<?> bVar = new b<>(strM, field, jsonAdapterF);
                    b<?> bVarPut = map.put(strM, bVar);
                    if (bVarPut != null) {
                        throw new IllegalArgumentException("Conflicting fields:\n    " + bVarPut.b + "\n    " + bVar.b);
                    }
                }
            }
        }

        private boolean b(boolean z, int i) {
            if (Modifier.isStatic(i) || Modifier.isTransient(i)) {
                return false;
            }
            return Modifier.isPublic(i) || Modifier.isProtected(i) || !z;
        }

        private void c(Type type, Class<?> cls) {
            Class<?> clsG = s.g(type);
            if (cls.isAssignableFrom(clsG)) {
                throw new IllegalArgumentException("No JsonAdapter for " + type + ", you should probably use " + cls.getSimpleName() + " instead of " + clsG.getSimpleName() + " (Moshi only supports the collection interfaces by default) or else register a custom JsonAdapter.");
            }
        }

        @Override // com.squareup.moshi.JsonAdapter.e
        public JsonAdapter<?> create(Type type, Set<? extends Annotation> set, q qVar) {
            if (!(type instanceof Class) && !(type instanceof ParameterizedType)) {
                return null;
            }
            Class<?> clsG = s.g(type);
            if (clsG.isInterface() || clsG.isEnum() || !set.isEmpty()) {
                return null;
            }
            if (tk0.a.j(clsG)) {
                c(type, List.class);
                c(type, Set.class);
                c(type, Map.class);
                c(type, Collection.class);
                String str = "Platform " + clsG;
                if (type instanceof ParameterizedType) {
                    str = str + " in " + type;
                }
                throw new IllegalArgumentException(str + " requires explicit JsonAdapter to be registered");
            }
            if (clsG.isAnonymousClass()) {
                throw new IllegalArgumentException("Cannot serialize anonymous class " + clsG.getName());
            }
            if (clsG.isLocalClass()) {
                throw new IllegalArgumentException("Cannot serialize local class " + clsG.getName());
            }
            if (clsG.getEnclosingClass() != null && !Modifier.isStatic(clsG.getModifiers())) {
                throw new IllegalArgumentException("Cannot serialize non-static nested class " + clsG.getName());
            }
            if (Modifier.isAbstract(clsG.getModifiers())) {
                throw new IllegalArgumentException("Cannot serialize abstract class " + clsG.getName());
            }
            if (tk0.a.i(clsG)) {
                throw new IllegalArgumentException("Cannot serialize Kotlin type " + clsG.getName() + ". Reflective serialization of Kotlin classes without using kotlin-reflect has undefined and unexpected behavior. Please use KotlinJsonAdapterFactory from the moshi-kotlin artifact or use code gen from the moshi-kotlin-codegen artifact.");
            }
            com.squareup.moshi.b bVarA = com.squareup.moshi.b.a(clsG);
            TreeMap treeMap = new TreeMap();
            while (type != Object.class) {
                a(qVar, type, treeMap);
                type = s.f(type);
            }
            return new ClassJsonAdapter(bVarA, treeMap).nullSafe();
        }
    }

    static class b<T> {
        final String a;
        final Field b;
        final JsonAdapter<T> c;

        b(String str, Field field, JsonAdapter<T> jsonAdapter) {
            this.a = str;
            this.b = field;
            this.c = jsonAdapter;
        }

        void a(i iVar, Object obj) throws IllegalAccessException, IOException {
            this.b.set(obj, this.c.fromJson(iVar));
        }

        void b(o oVar, Object obj) throws IllegalAccessException, IOException {
            this.c.toJson(oVar, (T) this.b.get(obj));
        }
    }

    ClassJsonAdapter(com.squareup.moshi.b<T> bVar, Map<String, b<?>> map) {
        this.classFactory = bVar;
        this.fieldsArray = (b[]) map.values().toArray(new b[map.size()]);
        this.options = i.a.a((String[]) map.keySet().toArray(new String[map.size()]));
    }

    @Override // com.squareup.moshi.JsonAdapter
    public T fromJson(i iVar) throws IOException {
        try {
            T tB = this.classFactory.b();
            try {
                iVar.b();
                while (iVar.l()) {
                    int iX = iVar.X(this.options);
                    if (iX == -1) {
                        iVar.i0();
                        iVar.j0();
                    } else {
                        this.fieldsArray[iX].a(iVar, tB);
                    }
                }
                iVar.i();
                return tB;
            } catch (IllegalAccessException unused) {
                throw new AssertionError();
            }
        } catch (IllegalAccessException unused2) {
            throw new AssertionError();
        } catch (InstantiationException e) {
            throw new RuntimeException(e);
        } catch (InvocationTargetException e2) {
            throw tk0.a.t(e2);
        }
    }

    @Override // com.squareup.moshi.JsonAdapter
    public void toJson(o oVar, T t) throws IOException {
        try {
            oVar.f();
            for (b<?> bVar : this.fieldsArray) {
                oVar.B(bVar.a);
                bVar.b(oVar, t);
            }
            oVar.q();
        } catch (IllegalAccessException unused) {
            throw new AssertionError();
        }
    }

    public String toString() {
        return "JsonAdapter(" + this.classFactory + ")";
    }
}
