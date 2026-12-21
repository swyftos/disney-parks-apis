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
import p165m6.e;
import p165m6.s;
import p165m6.v;
import p165m6.w;
import p190o6.h;
import p190o6.j;
import p190o6.k;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class ReflectiveTypeAdapterFactory implements w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p190o6.c f32153a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p165m6.d f32154b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Excluder f32155c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final JsonAdapterAnnotationTypeAdapterFactory f32156d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List<s> f32157e;

    class a extends c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ boolean f32158d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Field f32159e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ boolean f32160f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ v f32161g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ e f32162h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ TypeToken f32163i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ boolean f32164j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(String str, boolean z10, boolean z11, boolean z12, Field field, boolean z13, v vVar, e eVar, TypeToken typeToken, boolean z14) {
            super(str, z10, z11);
            this.f32158d = z12;
            this.f32159e = field;
            this.f32160f = z13;
            this.f32161g = vVar;
            this.f32162h = eVar;
            this.f32163i = typeToken;
            this.f32164j = z14;
        }

        @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.c
        void a(p229r6.a aVar, Object obj) throws IllegalAccessException, IOException {
            Object objB = this.f32161g.b(aVar);
            if (objB == null && this.f32164j) {
                return;
            }
            if (this.f32158d) {
                ReflectiveTypeAdapterFactory.c(obj, this.f32159e);
            }
            this.f32159e.set(obj, objB);
        }

        @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.c
        void b(p229r6.c cVar, Object obj) throws IllegalAccessException, IOException {
            if (this.f32169b) {
                if (this.f32158d) {
                    ReflectiveTypeAdapterFactory.c(obj, this.f32159e);
                }
                Object obj2 = this.f32159e.get(obj);
                if (obj2 == obj) {
                    return;
                }
                cVar.T(this.f32168a);
                (this.f32160f ? this.f32161g : new d(this.f32162h, this.f32161g, this.f32163i.getType())).d(cVar, obj2);
            }
        }
    }

    public static final class b<T> extends v<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final h<T> f32166a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Map<String, c> f32167b;

        b(h<T> hVar, Map<String, c> map) {
            this.f32166a = hVar;
            this.f32167b = map;
        }

        @Override // p165m6.v
        public T b(p229r6.a aVar) throws IOException {
            if (aVar.N0() == p229r6.b.NULL) {
                aVar.G0();
                return null;
            }
            T tA = this.f32166a.a();
            try {
                aVar.c();
                while (aVar.S()) {
                    c cVar = this.f32167b.get(aVar.t0());
                    if (cVar == null || !cVar.f32170c) {
                        aVar.e1();
                    } else {
                        cVar.a(aVar, tA);
                    }
                }
                aVar.H();
                return tA;
            } catch (IllegalAccessException e10) {
                throw p216q6.a.b(e10);
            } catch (IllegalStateException e11) {
                throw new JsonSyntaxException(e11);
            }
        }

        @Override // p165m6.v
        public void d(p229r6.c cVar, T t10) throws IOException {
            if (t10 == null) {
                cVar.W();
                return;
            }
            cVar.i();
            try {
                Iterator<c> it = this.f32167b.values().iterator();
                while (it.hasNext()) {
                    it.next().b(cVar, t10);
                }
                cVar.H();
            } catch (IllegalAccessException e10) {
                throw p216q6.a.b(e10);
            }
        }
    }

    static abstract class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final String f32168a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final boolean f32169b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final boolean f32170c;

        protected c(String str, boolean z10, boolean z11) {
            this.f32168a = str;
            this.f32169b = z10;
            this.f32170c = z11;
        }

        abstract void a(p229r6.a aVar, Object obj) throws IllegalAccessException, IOException;

        abstract void b(p229r6.c cVar, Object obj) throws IllegalAccessException, IOException;
    }

    public ReflectiveTypeAdapterFactory(p190o6.c cVar, p165m6.d dVar, Excluder excluder, JsonAdapterAnnotationTypeAdapterFactory jsonAdapterAnnotationTypeAdapterFactory, List<s> list) {
        this.f32153a = cVar;
        this.f32154b = dVar;
        this.f32155c = excluder;
        this.f32156d = jsonAdapterAnnotationTypeAdapterFactory;
        this.f32157e = list;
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

    private c d(e eVar, Field field, String str, TypeToken<?> typeToken, boolean z10, boolean z11, boolean z12) {
        boolean zA = j.a(typeToken.getRawType());
        p177n6.b bVar = (p177n6.b) field.getAnnotation(p177n6.b.class);
        v<?> vVarA = bVar != null ? this.f32156d.a(this.f32153a, eVar, typeToken, bVar) : null;
        boolean z13 = vVarA != null;
        if (vVarA == null) {
            vVarA = eVar.l(typeToken);
        }
        return new a(str, z10, z11, z12, field, z13, vVarA, eVar, typeToken, zA);
    }

    private Map<String, c> e(e eVar, TypeToken<?> typeToken, Class<?> cls, boolean z10) {
        int i10;
        int i11;
        Class<?> cls2 = cls;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (!cls2.isInterface()) {
            Type type = typeToken.getType();
            TypeToken<?> typeToken2 = typeToken;
            boolean z11 = z10;
            Class<?> rawType = cls2;
            while (rawType != Object.class) {
                Field[] declaredFields = rawType.getDeclaredFields();
                boolean z12 = true;
                boolean z13 = false;
                if (rawType != cls2 && declaredFields.length > 0) {
                    s.a aVarB = k.b(this.f32157e, rawType);
                    if (aVarB == s.a.BLOCK_ALL) {
                        throw new JsonIOException("ReflectionAccessFilter does not permit using reflection for " + rawType + " (supertype of " + cls2 + "). Register a TypeAdapter for this type or adjust the access filter.");
                    }
                    z11 = aVarB == s.a.BLOCK_INACCESSIBLE;
                }
                boolean z14 = z11;
                int length = declaredFields.length;
                int i12 = 0;
                while (i12 < length) {
                    int i13 = i12;
                    Field field = declaredFields[i13];
                    boolean zG = this.g(field, z12);
                    boolean zG2 = this.g(field, z13);
                    if (zG || zG2) {
                        if (!z14) {
                            p216q6.a.c(field);
                        }
                        Type typeO = p190o6.b.o(typeToken2.getType(), rawType, field.getGenericType());
                        List<String> listF = this.f(field);
                        int size = listF.size();
                        c cVar = null;
                        int i14 = 0;
                        while (i14 < size) {
                            String str = listF.get(i14);
                            if (i14 != 0) {
                                zG = false;
                            }
                            List<String> list = listF;
                            boolean z15 = zG;
                            int i15 = i13;
                            int i16 = length;
                            c cVar2 = (c) linkedHashMap.put(str, this.d(eVar, field, str, TypeToken.get(typeO), z15, zG2, z14));
                            if (cVar == null) {
                                cVar = cVar2;
                            }
                            i14++;
                            this = this;
                            zG = z15;
                            length = i16;
                            i13 = i15;
                            listF = list;
                        }
                        i10 = length;
                        i11 = i13;
                        if (cVar != null) {
                            throw new IllegalArgumentException(type + " declares multiple JSON fields named " + cVar.f32168a);
                        }
                    } else {
                        i10 = length;
                        i11 = i13;
                    }
                    i12 = i11 + 1;
                    this = this;
                    typeToken2 = typeToken2;
                    length = i10;
                    z12 = true;
                    z13 = false;
                }
                typeToken2 = TypeToken.get(p190o6.b.o(typeToken2.getType(), rawType, rawType.getGenericSuperclass()));
                rawType = typeToken2.getRawType();
                cls2 = cls;
                z11 = z14;
            }
        }
        return linkedHashMap;
    }

    private List<String> f(Field field) {
        p177n6.c cVar = (p177n6.c) field.getAnnotation(p177n6.c.class);
        if (cVar == null) {
            return Collections.singletonList(this.f32154b.a(field));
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

    private boolean g(Field field, boolean z10) {
        return (this.f32155c.e(field.getType(), z10) || this.f32155c.j(field, z10)) ? false : true;
    }

    @Override // p165m6.w
    public <T> v<T> b(e eVar, TypeToken<T> typeToken) {
        Class<? super T> rawType = typeToken.getRawType();
        if (!Object.class.isAssignableFrom(rawType)) {
            return null;
        }
        s.a aVarB = k.b(this.f32157e, rawType);
        if (aVarB != s.a.BLOCK_ALL) {
            return new b(this.f32153a.a(typeToken), e(eVar, typeToken, rawType, aVarB == s.a.BLOCK_INACCESSIBLE));
        }
        throw new JsonIOException("ReflectionAccessFilter does not permit using reflection for " + rawType + ". Register a TypeAdapter for this type or adjust the access filter.");
    }
}
