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

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
final class d<T> extends h<T> {
    public static final h.e d = new a();
    private final c<T> a;
    private final b<?>[] b;
    private final m.a c;

    class a implements h.e {
        a() {
        }

        private void b(v vVar, Type type, Map<String, b<?>> map) {
            g gVar;
            Class<?> clsG = z.g(type);
            boolean zJ = mk0.c.j(clsG);
            for (Field field : clsG.getDeclaredFields()) {
                if (c(zJ, field.getModifiers()) && ((gVar = (g) field.getAnnotation(g.class)) == null || !gVar.ignore())) {
                    Type typeQ = mk0.c.q(type, clsG, field.getGenericType());
                    Set<? extends Annotation> setK = mk0.c.k(field);
                    String name = field.getName();
                    h<T> hVarF = vVar.f(typeQ, setK, name);
                    field.setAccessible(true);
                    String strM = mk0.c.m(name, gVar);
                    b<?> bVar = new b<>(strM, field, hVarF);
                    b<?> bVarPut = map.put(strM, bVar);
                    if (bVarPut != null) {
                        throw new IllegalArgumentException("Conflicting fields:\n    " + bVarPut.b + "\n    " + bVar.b);
                    }
                }
            }
        }

        private boolean c(boolean z, int i) {
            if (Modifier.isStatic(i) || Modifier.isTransient(i)) {
                return false;
            }
            return Modifier.isPublic(i) || Modifier.isProtected(i) || !z;
        }

        private void d(Type type, Class<?> cls) {
            Class<?> clsG = z.g(type);
            if (cls.isAssignableFrom(clsG)) {
                throw new IllegalArgumentException("No JsonAdapter for " + type + ", you should probably use " + cls.getSimpleName() + " instead of " + clsG.getSimpleName() + " (Moshi only supports the collection interfaces by default) or else register a custom JsonAdapter.");
            }
        }

        @Override // com.squareup.moshi.h.e
        public h<?> a(Type type, Set<? extends Annotation> set, v vVar) {
            if (!(type instanceof Class) && !(type instanceof ParameterizedType)) {
                return null;
            }
            Class<?> clsG = z.g(type);
            if (clsG.isInterface() || clsG.isEnum() || !set.isEmpty()) {
                return null;
            }
            if (mk0.c.j(clsG)) {
                d(type, List.class);
                d(type, Set.class);
                d(type, Map.class);
                d(type, Collection.class);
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
            if (mk0.c.i(clsG)) {
                throw new IllegalArgumentException("Cannot serialize Kotlin type " + clsG.getName() + ". Reflective serialization of Kotlin classes without using kotlin-reflect has undefined and unexpected behavior. Please use KotlinJsonAdapterFactory from the moshi-kotlin artifact or use code gen from the moshi-kotlin-codegen artifact.");
            }
            c cVarA = c.a(clsG);
            TreeMap treeMap = new TreeMap();
            while (type != Object.class) {
                b(vVar, type, treeMap);
                type = z.f(type);
            }
            return new d(cVarA, treeMap).nullSafe();
        }
    }

    static class b<T> {
        final String a;
        final Field b;
        final h<T> c;

        b(String str, Field field, h<T> hVar) {
            this.a = str;
            this.b = field;
            this.c = hVar;
        }

        void a(m mVar, Object obj) throws IllegalAccessException, IOException {
            this.b.set(obj, this.c.fromJson(mVar));
        }

        void b(s sVar, Object obj) throws IllegalAccessException, IOException {
            this.c.toJson(sVar, (T) this.b.get(obj));
        }
    }

    d(c<T> cVar, Map<String, b<?>> map) {
        this.a = cVar;
        this.b = (b[]) map.values().toArray(new b[map.size()]);
        this.c = m.a.a((String[]) map.keySet().toArray(new String[map.size()]));
    }

    @Override // com.squareup.moshi.h
    public T fromJson(m mVar) throws IOException {
        try {
            T tB = this.a.b();
            try {
                mVar.n();
                while (mVar.D()) {
                    int iK0 = mVar.k0(this.c);
                    if (iK0 == -1) {
                        mVar.r0();
                        mVar.v0();
                    } else {
                        this.b[iK0].a(mVar, tB);
                    }
                }
                mVar.u();
                return tB;
            } catch (IllegalAccessException unused) {
                throw new AssertionError();
            }
        } catch (IllegalAccessException unused2) {
            throw new AssertionError();
        } catch (InstantiationException e) {
            throw new RuntimeException(e);
        } catch (InvocationTargetException e2) {
            throw mk0.c.t(e2);
        }
    }

    @Override // com.squareup.moshi.h
    public void toJson(s sVar, T t) throws IOException {
        try {
            sVar.q();
            for (b<?> bVar : this.b) {
                sVar.Q(bVar.a);
                bVar.b(sVar, t);
            }
            sVar.H();
        } catch (IllegalAccessException unused) {
            throw new AssertionError();
        }
    }

    public String toString() {
        return "JsonAdapter(" + this.a + ")";
    }
}
