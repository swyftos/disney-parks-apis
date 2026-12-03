package com.google.gson.internal.bind;

import com.google.gson.JsonIOException;
import com.google.gson.JsonSyntaxException;
import com.google.gson.internal.Excluder;
import com.google.gson.reflect.TypeToken;
import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p047q6.e;
import p047q6.s;
import p047q6.v;
import p047q6.w;
import p053s6.h;
import p053s6.j;
import p053s6.k;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class ReflectiveTypeAdapterFactory implements w {
    private final p053s6.c a;
    private final p047q6.d b;
    private final Excluder c;
    private final JsonAdapterAnnotationTypeAdapterFactory d;
    private final List<s> e;

    class a extends c {
        final /* synthetic */ boolean d;
        final /* synthetic */ Field e;
        final /* synthetic */ boolean f;
        final /* synthetic */ v g;
        final /* synthetic */ e h;
        final /* synthetic */ TypeToken i;
        final /* synthetic */ boolean j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(String str, boolean z, boolean z2, boolean z3, Field field, boolean z8, v vVar, e eVar, TypeToken typeToken, boolean z9) {
            super(str, z, z2);
            this.d = z3;
            this.e = field;
            this.f = z8;
            this.g = vVar;
            this.h = eVar;
            this.i = typeToken;
            this.j = z9;
        }

        @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.c
        void a(p064v6.a aVar, Object obj) throws IllegalAccessException, IOException {
            Object objB = this.g.b(aVar);
            if (objB == null && this.j) {
                return;
            }
            if (this.d) {
                ReflectiveTypeAdapterFactory.c(obj, this.e);
            }
            this.e.set(obj, objB);
        }

        @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.c
        void b(p064v6.c cVar, Object obj) throws IllegalAccessException, IOException {
            if (this.b) {
                if (this.d) {
                    ReflectiveTypeAdapterFactory.c(obj, this.e);
                }
                Object obj2 = this.e.get(obj);
                if (obj2 == obj) {
                    return;
                }
                cVar.T(this.a);
                (this.f ? this.g : new d(this.h, this.g, this.i.getType())).d(cVar, obj2);
            }
        }
    }

    public static final class b<T> extends v<T> {
        private final h<T> a;
        private final Map<String, c> b;

        b(h<T> hVar, Map<String, c> map) {
            this.a = hVar;
            this.b = map;
        }

        @Override // p047q6.v
        public T b(p064v6.a aVar) throws IOException {
            if (aVar.U0() == p064v6.b.NULL) {
                aVar.F0();
                return null;
            }
            T tA = this.a.a();
            try {
                aVar.c();
                while (aVar.R()) {
                    c cVar = this.b.get(aVar.w0());
                    if (cVar == null || !cVar.c) {
                        aVar.e1();
                    } else {
                        cVar.a(aVar, tA);
                    }
                }
                aVar.G();
                return tA;
            } catch (IllegalAccessException e) {
                throw p060u6.a.b(e);
            } catch (IllegalStateException e2) {
                throw new JsonSyntaxException(e2);
            }
        }

        @Override // p047q6.v
        public void d(p064v6.c cVar, T t) throws IOException {
            if (t == null) {
                cVar.Y();
                return;
            }
            cVar.i();
            try {
                Iterator<c> it = this.b.values().iterator();
                while (it.hasNext()) {
                    it.next().b(cVar, t);
                }
                cVar.G();
            } catch (IllegalAccessException e) {
                throw p060u6.a.b(e);
            }
        }
    }

    static abstract class c {
        final String a;
        final boolean b;
        final boolean c;

        protected c(String str, boolean z, boolean z2) {
            this.a = str;
            this.b = z;
            this.c = z2;
        }

        abstract void a(p064v6.a aVar, Object obj) throws IllegalAccessException, IOException;

        abstract void b(p064v6.c cVar, Object obj) throws IllegalAccessException, IOException;
    }

    public ReflectiveTypeAdapterFactory(p053s6.c cVar, p047q6.d dVar, Excluder excluder, JsonAdapterAnnotationTypeAdapterFactory jsonAdapterAnnotationTypeAdapterFactory, List<s> list) {
        this.a = cVar;
        this.b = dVar;
        this.c = excluder;
        this.d = jsonAdapterAnnotationTypeAdapterFactory;
        this.e = list;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void c(Object obj, Field field) {
        if (Modifier.isStatic(field.getModifiers())) {
            obj = null;
        }
        if (k.a(field, obj)) {
            return;
        }
        throw new JsonIOException("Field '" + field.getDeclaringClass().getName() + "#" + field.getName() + "' is not accessible and ReflectionAccessFilter does not permit making it accessible. Register a TypeAdapter for the declaring type or adjust the access filter.");
    }

    private c d(e eVar, Field field, String str, TypeToken<?> typeToken, boolean z, boolean z2, boolean z3) {
        boolean zA = j.a(typeToken.getRawType());
        p050r6.b bVar = (p050r6.b) field.getAnnotation(p050r6.b.class);
        v<?> vVarA = bVar != null ? this.d.a(this.a, eVar, typeToken, bVar) : null;
        boolean z8 = vVarA != null;
        if (vVarA == null) {
            vVarA = eVar.k(typeToken);
        }
        return new a(str, z, z2, z3, field, z8, vVarA, eVar, typeToken, zA);
    }

    private Map<String, c> e(e eVar, TypeToken<?> typeToken, Class<?> cls, boolean z) {
        int i;
        int i2;
        Class<?> cls2 = cls;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (!cls2.isInterface()) {
            Type type = typeToken.getType();
            TypeToken<?> typeToken2 = typeToken;
            boolean z2 = z;
            Class<?> rawType = cls2;
            while (rawType != Object.class) {
                Field[] declaredFields = rawType.getDeclaredFields();
                boolean z3 = true;
                boolean z8 = false;
                if (rawType != cls2 && declaredFields.length > 0) {
                    s.a aVarB = k.b(this.e, rawType);
                    if (aVarB == s.a.BLOCK_ALL) {
                        throw new JsonIOException("ReflectionAccessFilter does not permit using reflection for " + rawType + " (supertype of " + cls2 + "). Register a TypeAdapter for this type or adjust the access filter.");
                    }
                    z2 = aVarB == s.a.BLOCK_INACCESSIBLE;
                }
                boolean z9 = z2;
                int length = declaredFields.length;
                int i3 = 0;
                while (i3 < length) {
                    int i4 = i3;
                    Field field = declaredFields[i4];
                    boolean zG = this.g(field, z3);
                    boolean zG2 = this.g(field, z8);
                    if (zG || zG2) {
                        if (!z9) {
                            p060u6.a.c(field);
                        }
                        Type typeO = p053s6.b.o(typeToken2.getType(), rawType, field.getGenericType());
                        List<String> listF = this.f(field);
                        int size = listF.size();
                        c cVar = null;
                        int i9 = 0;
                        while (i9 < size) {
                            String str = listF.get(i9);
                            if (i9 != 0) {
                                zG = false;
                            }
                            List<String> list = listF;
                            boolean z10 = zG;
                            int i10 = i4;
                            int i11 = length;
                            c cVar2 = (c) linkedHashMap.put(str, this.d(eVar, field, str, TypeToken.get(typeO), z10, zG2, z9));
                            if (cVar == null) {
                                cVar = cVar2;
                            }
                            i9++;
                            this = this;
                            zG = z10;
                            length = i11;
                            i4 = i10;
                            listF = list;
                        }
                        i = length;
                        i2 = i4;
                        if (cVar != null) {
                            throw new IllegalArgumentException(type + " declares multiple JSON fields named " + cVar.a);
                        }
                    } else {
                        i = length;
                        i2 = i4;
                    }
                    i3 = i2 + 1;
                    this = this;
                    typeToken2 = typeToken2;
                    length = i;
                    z3 = true;
                    z8 = false;
                }
                typeToken2 = TypeToken.get(p053s6.b.o(typeToken2.getType(), rawType, rawType.getGenericSuperclass()));
                rawType = typeToken2.getRawType();
                cls2 = cls;
                z2 = z9;
            }
        }
        return linkedHashMap;
    }

    private List<String> f(Field field) {
        p050r6.c cVar = (p050r6.c) field.getAnnotation(p050r6.c.class);
        if (cVar == null) {
            return Collections.singletonList(this.b.a(field));
        }
        String strValue = cVar.value();
        String[] strArrAlternate = cVar.alternate();
        if (strArrAlternate.length == 0) {
            return Collections.singletonList(strValue);
        }
        ArrayList arrayList = new ArrayList(strArrAlternate.length + 1);
        arrayList.add(strValue);
        for (String str : strArrAlternate) {
            arrayList.add(str);
        }
        return arrayList;
    }

    private boolean g(Field field, boolean z) {
        return (this.c.e(field.getType(), z) || this.c.j(field, z)) ? false : true;
    }

    @Override // p047q6.w
    public <T> v<T> b(e eVar, TypeToken<T> typeToken) {
        Class<? super T> rawType = typeToken.getRawType();
        if (!Object.class.isAssignableFrom(rawType)) {
            return null;
        }
        s.a aVarB = k.b(this.e, rawType);
        if (aVarB != s.a.BLOCK_ALL) {
            return new b(this.a.a(typeToken), e(eVar, typeToken, rawType, aVarB == s.a.BLOCK_INACCESSIBLE));
        }
        throw new JsonIOException("ReflectionAccessFilter does not permit using reflection for " + rawType + ". Register a TypeAdapter for this type or adjust the access filter.");
    }
}
