package p165m6;

import com.google.gson.JsonIOException;
import com.google.gson.JsonSyntaxException;
import com.google.gson.internal.Excluder;
import com.google.gson.internal.bind.ArrayTypeAdapter;
import com.google.gson.internal.bind.CollectionTypeAdapterFactory;
import com.google.gson.internal.bind.DateTypeAdapter;
import com.google.gson.internal.bind.JsonAdapterAnnotationTypeAdapterFactory;
import com.google.gson.internal.bind.MapTypeAdapterFactory;
import com.google.gson.internal.bind.NumberTypeAdapter;
import com.google.gson.internal.bind.ObjectTypeAdapter;
import com.google.gson.internal.bind.ReflectiveTypeAdapterFactory;
import com.google.gson.internal.bind.TypeAdapters;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.MalformedJsonException;
import java.io.EOFException;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.io.StringWriter;
import java.io.Writer;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicLongArray;
import p190o6.j;
import p190o6.l;

/* JADX INFO: compiled from: Gson.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class e {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    static final p165m6.d f47824A = p165m6.c.f47816a;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    static final u f47825B = t.f47891a;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    static final u f47826C = t.f47892b;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private static final TypeToken<?> f47827D = TypeToken.get(Object.class);

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    static final String f47828z = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ThreadLocal<Map<TypeToken<?>, f<?>>> f47829a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<TypeToken<?>, v<?>> f47830b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p190o6.c f47831c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final JsonAdapterAnnotationTypeAdapterFactory f47832d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final List<w> f47833e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final Excluder f47834f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final p165m6.d f47835g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final Map<Type, g<?>> f47836h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final boolean f47837i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final boolean f47838j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final boolean f47839k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    final boolean f47840l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    final boolean f47841m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    final boolean f47842n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    final boolean f47843o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    final boolean f47844p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final String f47845q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    final int f47846r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    final int f47847s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    final r f47848t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    final List<w> f47849u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    final List<w> f47850v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    final u f47851w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    final u f47852x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    final List<s> f47853y;

    /* JADX INFO: compiled from: Gson.java */
    class a extends v<Number> {
        a() {
        }

        @Override // p165m6.v
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Double b(p229r6.a aVar) throws IOException {
            if (aVar.N0() != p229r6.b.NULL) {
                return Double.valueOf(aVar.b0());
            }
            aVar.G0();
            return null;
        }

        @Override // p165m6.v
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(p229r6.c cVar, Number number) throws IOException {
            if (number == null) {
                cVar.W();
            } else {
                e.d(number.doubleValue());
                cVar.V0(number);
            }
        }
    }

    /* JADX INFO: compiled from: Gson.java */
    class b extends v<Number> {
        b() {
        }

        @Override // p165m6.v
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Float b(p229r6.a aVar) throws IOException {
            if (aVar.N0() != p229r6.b.NULL) {
                return Float.valueOf((float) aVar.b0());
            }
            aVar.G0();
            return null;
        }

        @Override // p165m6.v
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(p229r6.c cVar, Number number) throws IOException {
            if (number == null) {
                cVar.W();
            } else {
                e.d(number.floatValue());
                cVar.V0(number);
            }
        }
    }

    /* JADX INFO: compiled from: Gson.java */
    class c extends v<Number> {
        c() {
        }

        @Override // p165m6.v
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Number b(p229r6.a aVar) throws IOException {
            if (aVar.N0() != p229r6.b.NULL) {
                return Long.valueOf(aVar.m0());
            }
            aVar.G0();
            return null;
        }

        @Override // p165m6.v
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(p229r6.c cVar, Number number) throws IOException {
            if (number == null) {
                cVar.W();
            } else {
                cVar.W0(number.toString());
            }
        }
    }

    /* JADX INFO: compiled from: Gson.java */
    class d extends v<AtomicLong> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ v f47856a;

        d(v vVar) {
            this.f47856a = vVar;
        }

        @Override // p165m6.v
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public AtomicLong b(p229r6.a aVar) throws IOException {
            return new AtomicLong(((Number) this.f47856a.b(aVar)).longValue());
        }

        @Override // p165m6.v
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(p229r6.c cVar, AtomicLong atomicLong) throws IOException {
            this.f47856a.d(cVar, Long.valueOf(atomicLong.get()));
        }
    }

    /* JADX INFO: renamed from: m6.e$e, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Gson.java */
    class C0451e extends v<AtomicLongArray> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ v f47857a;

        C0451e(v vVar) {
            this.f47857a = vVar;
        }

        @Override // p165m6.v
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public AtomicLongArray b(p229r6.a aVar) throws IOException {
            ArrayList arrayList = new ArrayList();
            aVar.a();
            while (aVar.S()) {
                arrayList.add(Long.valueOf(((Number) this.f47857a.b(aVar)).longValue()));
            }
            aVar.D();
            int size = arrayList.size();
            AtomicLongArray atomicLongArray = new AtomicLongArray(size);
            for (int i10 = 0; i10 < size; i10++) {
                atomicLongArray.set(i10, ((Long) arrayList.get(i10)).longValue());
            }
            return atomicLongArray;
        }

        @Override // p165m6.v
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(p229r6.c cVar, AtomicLongArray atomicLongArray) throws IOException {
            cVar.h();
            int length = atomicLongArray.length();
            for (int i10 = 0; i10 < length; i10++) {
                this.f47857a.d(cVar, Long.valueOf(atomicLongArray.get(i10)));
            }
            cVar.D();
        }
    }

    /* JADX INFO: compiled from: Gson.java */
    static class f<T> extends v<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private v<T> f47858a;

        f() {
        }

        @Override // p165m6.v
        public T b(p229r6.a aVar) throws IOException {
            v<T> vVar = this.f47858a;
            if (vVar != null) {
                return vVar.b(aVar);
            }
            throw new IllegalStateException();
        }

        @Override // p165m6.v
        public void d(p229r6.c cVar, T t10) throws IOException {
            v<T> vVar = this.f47858a;
            if (vVar == null) {
                throw new IllegalStateException();
            }
            vVar.d(cVar, t10);
        }

        public void e(v<T> vVar) {
            if (this.f47858a != null) {
                throw new AssertionError();
            }
            this.f47858a = vVar;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public e() {
        Excluder excluder = Excluder.f32116g;
        p165m6.d dVar = f47824A;
        Map map = Collections.EMPTY_MAP;
        r rVar = r.f47883a;
        String str = f47828z;
        List list = Collections.EMPTY_LIST;
        this(excluder, dVar, map, false, false, false, true, false, false, false, true, rVar, str, 2, 2, list, list, list, f47825B, f47826C, list);
    }

    private static void a(Object obj, p229r6.a aVar) {
        if (obj != null) {
            try {
                if (aVar.N0() == p229r6.b.END_DOCUMENT) {
                } else {
                    throw new JsonSyntaxException("JSON document was not fully consumed.");
                }
            } catch (MalformedJsonException e10) {
                throw new JsonSyntaxException(e10);
            } catch (IOException e11) {
                throw new JsonIOException(e11);
            }
        }
    }

    private static v<AtomicLong> b(v<Number> vVar) {
        return new d(vVar).a();
    }

    private static v<AtomicLongArray> c(v<Number> vVar) {
        return new C0451e(vVar).a();
    }

    static void d(double d10) {
        if (Double.isNaN(d10) || Double.isInfinite(d10)) {
            throw new IllegalArgumentException(d10 + " is not a valid double value as per JSON specification. To override this behavior, use GsonBuilder.serializeSpecialFloatingPointValues() method.");
        }
    }

    private v<Number> e(boolean z10) {
        return z10 ? TypeAdapters.f32229v : new a();
    }

    private v<Number> f(boolean z10) {
        return z10 ? TypeAdapters.f32228u : new b();
    }

    private static v<Number> o(r rVar) {
        return rVar == r.f47883a ? TypeAdapters.f32227t : new c();
    }

    public <T> T g(Reader reader, Class<T> cls) throws JsonSyntaxException, JsonIOException {
        p229r6.a aVarP = p(reader);
        Object objK = k(aVarP, cls);
        a(objK, aVarP);
        return (T) j.b(cls).cast(objK);
    }

    public <T> T h(Reader reader, Type type) throws JsonSyntaxException, JsonIOException {
        p229r6.a aVarP = p(reader);
        T t10 = (T) k(aVarP, type);
        a(t10, aVarP);
        return t10;
    }

    public <T> T i(String str, Class<T> cls) throws JsonSyntaxException {
        return (T) j.b(cls).cast(j(str, cls));
    }

    public <T> T j(String str, Type type) throws JsonSyntaxException {
        if (str == null) {
            return null;
        }
        return (T) h(new StringReader(str), type);
    }

    public <T> T k(p229r6.a aVar, Type type) throws JsonSyntaxException, JsonIOException {
        boolean zT = aVar.T();
        boolean z10 = true;
        aVar.Z0(true);
        try {
            try {
                try {
                    aVar.N0();
                    z10 = false;
                    T tB = l(TypeToken.get(type)).b(aVar);
                    aVar.Z0(zT);
                    return tB;
                } catch (EOFException e10) {
                    if (!z10) {
                        throw new JsonSyntaxException(e10);
                    }
                    aVar.Z0(zT);
                    return null;
                } catch (IllegalStateException e11) {
                    throw new JsonSyntaxException(e11);
                }
            } catch (IOException e12) {
                throw new JsonSyntaxException(e12);
            } catch (AssertionError e13) {
                AssertionError assertionError = new AssertionError("AssertionError (GSON 2.9.1): " + e13.getMessage());
                assertionError.initCause(e13);
                throw assertionError;
            }
        } catch (Throwable th) {
            aVar.Z0(zT);
            throw th;
        }
    }

    public <T> v<T> l(TypeToken<T> typeToken) {
        boolean z10;
        v<T> vVar = (v) this.f47830b.get(typeToken == null ? f47827D : typeToken);
        if (vVar != null) {
            return vVar;
        }
        Map<TypeToken<?>, f<?>> map = this.f47829a.get();
        if (map == null) {
            map = new HashMap<>();
            this.f47829a.set(map);
            z10 = true;
        } else {
            z10 = false;
        }
        f<?> fVar = map.get(typeToken);
        if (fVar != null) {
            return fVar;
        }
        try {
            f<?> fVar2 = new f<>();
            map.put(typeToken, fVar2);
            Iterator<w> it = this.f47833e.iterator();
            while (it.hasNext()) {
                v<T> vVarB = it.next().b(this, typeToken);
                if (vVarB != null) {
                    fVar2.e(vVarB);
                    this.f47830b.put(typeToken, vVarB);
                    map.remove(typeToken);
                    if (z10) {
                        this.f47829a.remove();
                    }
                    return vVarB;
                }
            }
            throw new IllegalArgumentException("GSON (2.9.1) cannot handle " + typeToken);
        } catch (Throwable th) {
            map.remove(typeToken);
            if (z10) {
                this.f47829a.remove();
            }
            throw th;
        }
    }

    public <T> v<T> m(Class<T> cls) {
        return l(TypeToken.get((Class) cls));
    }

    public <T> v<T> n(w wVar, TypeToken<T> typeToken) {
        if (!this.f47833e.contains(wVar)) {
            wVar = this.f47832d;
        }
        boolean z10 = false;
        for (w wVar2 : this.f47833e) {
            if (z10) {
                v<T> vVarB = wVar2.b(this, typeToken);
                if (vVarB != null) {
                    return vVarB;
                }
            } else if (wVar2 == wVar) {
                z10 = true;
            }
        }
        throw new IllegalArgumentException("GSON cannot serialize " + typeToken);
    }

    public p229r6.a p(Reader reader) {
        p229r6.a aVar = new p229r6.a(reader);
        aVar.Z0(this.f47842n);
        return aVar;
    }

    public p229r6.c q(Writer writer) throws IOException {
        if (this.f47839k) {
            writer.write(")]}'\n");
        }
        p229r6.c cVar = new p229r6.c(writer);
        if (this.f47841m) {
            cVar.y0("  ");
        }
        cVar.t0(this.f47840l);
        cVar.G0(this.f47842n);
        cVar.H0(this.f47837i);
        return cVar;
    }

    public String r(Object obj) {
        return obj == null ? t(l.f47880a) : s(obj, obj.getClass());
    }

    public String s(Object obj, Type type) {
        StringWriter stringWriter = new StringWriter();
        u(obj, type, stringWriter);
        return stringWriter.toString();
    }

    public String t(k kVar) {
        StringWriter stringWriter = new StringWriter();
        w(kVar, stringWriter);
        return stringWriter.toString();
    }

    public String toString() {
        return "{serializeNulls:" + this.f47837i + ",factories:" + this.f47833e + ",instanceCreators:" + this.f47831c + "}";
    }

    public void u(Object obj, Type type, Appendable appendable) throws JsonIOException {
        try {
            v(obj, type, q(l.c(appendable)));
        } catch (IOException e10) {
            throw new JsonIOException(e10);
        }
    }

    public void v(Object obj, Type type, p229r6.c cVar) throws JsonIOException {
        v vVarL = l(TypeToken.get(type));
        boolean zR = cVar.R();
        cVar.G0(true);
        boolean zK = cVar.K();
        cVar.t0(this.f47840l);
        boolean zI = cVar.I();
        cVar.H0(this.f47837i);
        try {
            try {
                vVarL.d(cVar, obj);
                cVar.G0(zR);
                cVar.t0(zK);
                cVar.H0(zI);
            } catch (IOException e10) {
                throw new JsonIOException(e10);
            } catch (AssertionError e11) {
                AssertionError assertionError = new AssertionError("AssertionError (GSON 2.9.1): " + e11.getMessage());
                assertionError.initCause(e11);
                throw assertionError;
            }
        } catch (Throwable th) {
            cVar.G0(zR);
            cVar.t0(zK);
            cVar.H0(zI);
            throw th;
        }
    }

    public void w(k kVar, Appendable appendable) throws JsonIOException {
        try {
            x(kVar, q(l.c(appendable)));
        } catch (IOException e10) {
            throw new JsonIOException(e10);
        }
    }

    public void x(k kVar, p229r6.c cVar) throws JsonIOException {
        boolean zR = cVar.R();
        cVar.G0(true);
        boolean zK = cVar.K();
        cVar.t0(this.f47840l);
        boolean zI = cVar.I();
        cVar.H0(this.f47837i);
        try {
            try {
                l.b(kVar, cVar);
                cVar.G0(zR);
                cVar.t0(zK);
                cVar.H0(zI);
            } catch (IOException e10) {
                throw new JsonIOException(e10);
            } catch (AssertionError e11) {
                AssertionError assertionError = new AssertionError("AssertionError (GSON 2.9.1): " + e11.getMessage());
                assertionError.initCause(e11);
                throw assertionError;
            }
        } catch (Throwable th) {
            cVar.G0(zR);
            cVar.t0(zK);
            cVar.H0(zI);
            throw th;
        }
    }

    public k y(Object obj) {
        return obj == null ? l.f47880a : z(obj, obj.getClass());
    }

    public k z(Object obj, Type type) {
        com.google.gson.internal.bind.c cVar = new com.google.gson.internal.bind.c();
        v(obj, type, cVar);
        return cVar.Z0();
    }

    e(Excluder excluder, p165m6.d dVar, Map<Type, g<?>> map, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, boolean z17, r rVar, String str, int i10, int i11, List<w> list, List<w> list2, List<w> list3, u uVar, u uVar2, List<s> list4) {
        this.f47829a = new ThreadLocal<>();
        this.f47830b = new ConcurrentHashMap();
        this.f47834f = excluder;
        this.f47835g = dVar;
        this.f47836h = map;
        p190o6.c cVar = new p190o6.c(map, z17, list4);
        this.f47831c = cVar;
        this.f47837i = z10;
        this.f47838j = z11;
        this.f47839k = z12;
        this.f47840l = z13;
        this.f47841m = z14;
        this.f47842n = z15;
        this.f47843o = z16;
        this.f47844p = z17;
        this.f47848t = rVar;
        this.f47845q = str;
        this.f47846r = i10;
        this.f47847s = i11;
        this.f47849u = list;
        this.f47850v = list2;
        this.f47851w = uVar;
        this.f47852x = uVar2;
        this.f47853y = list4;
        ArrayList arrayList = new ArrayList();
        arrayList.add(TypeAdapters.f32206W);
        arrayList.add(ObjectTypeAdapter.e(uVar));
        arrayList.add(excluder);
        arrayList.addAll(list3);
        arrayList.add(TypeAdapters.f32186C);
        arrayList.add(TypeAdapters.f32220m);
        arrayList.add(TypeAdapters.f32214g);
        arrayList.add(TypeAdapters.f32216i);
        arrayList.add(TypeAdapters.f32218k);
        v<Number> vVarO = o(rVar);
        arrayList.add(TypeAdapters.b(Long.TYPE, Long.class, vVarO));
        arrayList.add(TypeAdapters.b(Double.TYPE, Double.class, e(z16)));
        arrayList.add(TypeAdapters.b(Float.TYPE, Float.class, f(z16)));
        arrayList.add(NumberTypeAdapter.e(uVar2));
        arrayList.add(TypeAdapters.f32222o);
        arrayList.add(TypeAdapters.f32224q);
        arrayList.add(TypeAdapters.c(AtomicLong.class, b(vVarO)));
        arrayList.add(TypeAdapters.c(AtomicLongArray.class, c(vVarO)));
        arrayList.add(TypeAdapters.f32226s);
        arrayList.add(TypeAdapters.f32231x);
        arrayList.add(TypeAdapters.f32188E);
        arrayList.add(TypeAdapters.f32190G);
        arrayList.add(TypeAdapters.c(BigDecimal.class, TypeAdapters.f32233z));
        arrayList.add(TypeAdapters.c(BigInteger.class, TypeAdapters.f32184A));
        arrayList.add(TypeAdapters.c(p190o6.f.class, TypeAdapters.f32185B));
        arrayList.add(TypeAdapters.f32192I);
        arrayList.add(TypeAdapters.f32194K);
        arrayList.add(TypeAdapters.f32198O);
        arrayList.add(TypeAdapters.f32200Q);
        arrayList.add(TypeAdapters.f32204U);
        arrayList.add(TypeAdapters.f32196M);
        arrayList.add(TypeAdapters.f32211d);
        arrayList.add(DateTypeAdapter.f32135b);
        arrayList.add(TypeAdapters.f32202S);
        if (com.google.gson.internal.sql.a.f32278a) {
            arrayList.add(com.google.gson.internal.sql.a.f32282e);
            arrayList.add(com.google.gson.internal.sql.a.f32281d);
            arrayList.add(com.google.gson.internal.sql.a.f32283f);
        }
        arrayList.add(ArrayTypeAdapter.f32129c);
        arrayList.add(TypeAdapters.f32209b);
        arrayList.add(new CollectionTypeAdapterFactory(cVar));
        arrayList.add(new MapTypeAdapterFactory(cVar, z11));
        JsonAdapterAnnotationTypeAdapterFactory jsonAdapterAnnotationTypeAdapterFactory = new JsonAdapterAnnotationTypeAdapterFactory(cVar);
        this.f47832d = jsonAdapterAnnotationTypeAdapterFactory;
        arrayList.add(jsonAdapterAnnotationTypeAdapterFactory);
        arrayList.add(TypeAdapters.f32207X);
        arrayList.add(new ReflectiveTypeAdapterFactory(cVar, dVar, excluder, jsonAdapterAnnotationTypeAdapterFactory, list4));
        this.f47833e = Collections.unmodifiableList(arrayList);
    }
}
