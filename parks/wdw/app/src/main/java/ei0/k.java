package ei0;

import com.newrelic.com.google.gson.reflect.TypeToken;
import com.newrelic.com.google.gson.t;
import com.newrelic.com.google.gson.x;
import com.newrelic.com.google.gson.y;
import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class k implements y {
    private final di0.c a;
    private final com.newrelic.com.google.gson.d b;
    private final di0.d c;
    private final e d;
    private final gi0.b e = gi0.b.a();

    class a extends c {
        final /* synthetic */ Field d;
        final /* synthetic */ boolean e;
        final /* synthetic */ x f;
        final /* synthetic */ com.newrelic.com.google.gson.e g;
        final /* synthetic */ TypeToken h;
        final /* synthetic */ boolean i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(String str, boolean z, boolean z2, Field field, boolean z3, x xVar, com.newrelic.com.google.gson.e eVar, TypeToken typeToken, boolean z4) {
            super(str, z, z2);
            this.d = field;
            this.e = z3;
            this.f = xVar;
            this.g = eVar;
            this.h = typeToken;
            this.i = z4;
        }

        @Override // ei0.k.c
        void a(ii0.a aVar, Object obj) throws IllegalAccessException, IOException {
            Object objB = this.f.b(aVar);
            if (objB == null && this.i) {
                return;
            }
            this.d.set(obj, objB);
        }

        @Override // ei0.k.c
        void b(ii0.c cVar, Object obj) throws IllegalAccessException, IOException {
            (this.e ? this.f : new m(this.g, this.f, this.h.getType())).d(cVar, this.d.get(obj));
        }

        @Override // ei0.k.c
        public boolean c(Object obj) throws IllegalAccessException, IOException {
            return this.b && this.d.get(obj) != obj;
        }
    }

    public static final class b<T> extends x<T> {
        private final di0.i<T> a;
        private final Map<String, c> b;

        b(di0.i<T> iVar, Map<String, c> map) {
            this.a = iVar;
            this.b = map;
        }

        @Override // com.newrelic.com.google.gson.x
        public T b(ii0.a aVar) throws IOException {
            if (aVar.z0() == ii0.b.NULL) {
                aVar.o0();
                return null;
            }
            T tConstruct = this.a.construct();
            try {
                aVar.n();
                while (aVar.Q()) {
                    c cVar = this.b.get(aVar.m0());
                    if (cVar == null || !cVar.c) {
                        aVar.l1();
                    } else {
                        cVar.a(aVar, tConstruct);
                    }
                }
                aVar.K();
                return tConstruct;
            } catch (IllegalAccessException e) {
                throw new AssertionError(e);
            } catch (IllegalStateException e2) {
                throw new t(e2);
            }
        }

        @Override // com.newrelic.com.google.gson.x
        public void d(ii0.c cVar, T t) throws IOException {
            if (t == null) {
                cVar.b0();
                return;
            }
            cVar.E();
            try {
                for (c cVar2 : this.b.values()) {
                    if (cVar2.c(t)) {
                        cVar.V(cVar2.a);
                        cVar2.b(cVar, t);
                    }
                }
                cVar.K();
            } catch (IllegalAccessException e) {
                throw new AssertionError(e);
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

        abstract void a(ii0.a aVar, Object obj) throws IllegalAccessException, IOException;

        abstract void b(ii0.c cVar, Object obj) throws IllegalAccessException, IOException;

        abstract boolean c(Object obj) throws IllegalAccessException, IOException;
    }

    public k(di0.c cVar, com.newrelic.com.google.gson.d dVar, di0.d dVar2, e eVar) {
        this.a = cVar;
        this.b = dVar;
        this.c = dVar2;
        this.d = eVar;
    }

    private c b(com.newrelic.com.google.gson.e eVar, Field field, String str, TypeToken<?> typeToken, boolean z, boolean z2) {
        boolean zA = di0.k.a(typeToken.getRawType());
        ci0.b bVar = (ci0.b) field.getAnnotation(ci0.b.class);
        x<?> xVarB = bVar != null ? this.d.b(this.a, eVar, typeToken, bVar) : null;
        boolean z3 = xVarB != null;
        if (xVarB == null) {
            xVarB = eVar.l(typeToken);
        }
        return new a(str, z, z2, field, z3, xVarB, eVar, typeToken, zA);
    }

    static boolean d(Field field, boolean z, di0.d dVar) {
        return (dVar.c(field.getType(), z) || dVar.f(field, z)) ? false : true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v2, types: [int] */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v6 */
    private Map<String, c> e(com.newrelic.com.google.gson.e eVar, TypeToken<?> typeToken, Class<?> cls) {
        k kVar;
        TypeToken<?> typeToken2;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (!cls.isInterface()) {
            Type type = typeToken.getType();
            TypeToken<?> typeToken3 = typeToken;
            Class<?> rawType = cls;
            while (rawType != Object.class) {
                Field[] declaredFields = rawType.getDeclaredFields();
                int length = declaredFields.length;
                boolean z = false;
                int i = 0;
                while (i < length) {
                    Field field = declaredFields[i];
                    boolean zC = kVar.c(field, true);
                    boolean zC2 = kVar.c(field, z);
                    if (zC || zC2) {
                        this = this;
                        kVar.e.b(field);
                        Type typeP = di0.b.p(typeToken3.getType(), rawType, field.getGenericType());
                        List<String> listF = kVar.f(field);
                        int size = listF.size();
                        c cVar = null;
                        k kVar2 = kVar;
                        for (?? r13 = z; r13 < size; r13++) {
                            String str = listF.get(r13);
                            if (r13 != 0) {
                                zC = false;
                            }
                            int i2 = size;
                            List<String> list = listF;
                            TypeToken<?> typeToken4 = typeToken3;
                            c cVar2 = cVar;
                            boolean z2 = zC;
                            c cVar3 = (c) linkedHashMap.put(str, kVar2.b(eVar, field, str, TypeToken.get(typeP), z2, zC2));
                            if (cVar2 != null) {
                                cVar3 = cVar2;
                            }
                            typeToken3 = typeToken4;
                            zC = z2;
                            listF = list;
                            size = i2;
                            cVar = cVar3;
                            kVar2 = this;
                        }
                        typeToken2 = typeToken3;
                        c cVar4 = cVar;
                        if (cVar4 != null) {
                            throw new IllegalArgumentException(type + " declares multiple JSON fields named " + cVar4.a);
                        }
                    } else {
                        typeToken2 = typeToken3;
                    }
                    i++;
                    z = false;
                    kVar = this;
                    typeToken3 = typeToken2;
                }
                this = this;
                typeToken3 = TypeToken.get(di0.b.p(typeToken3.getType(), rawType, rawType.getGenericSuperclass()));
                rawType = typeToken3.getRawType();
            }
        }
        return linkedHashMap;
    }

    private List<String> f(Field field) {
        ci0.c cVar = (ci0.c) field.getAnnotation(ci0.c.class);
        if (cVar == null) {
            return Collections.singletonList(this.b.translateName(field));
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

    @Override // com.newrelic.com.google.gson.y
    public <T> x<T> a(com.newrelic.com.google.gson.e eVar, TypeToken<T> typeToken) {
        Class<? super T> rawType = typeToken.getRawType();
        if (Object.class.isAssignableFrom(rawType)) {
            return new b(this.a.a(typeToken), e(eVar, typeToken, rawType));
        }
        return null;
    }

    public boolean c(Field field, boolean z) {
        return d(field, z, this.c);
    }
}
