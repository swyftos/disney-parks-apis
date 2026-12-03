package p047q6;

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
import p053s6.j;
import p053s6.l;

/* JADX INFO: compiled from: Gson.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class e {
    static final p047q6.d A = p047q6.c.a;
    static final u B = t.a;
    static final u C = t.b;
    private static final TypeToken<?> D = TypeToken.get(Object.class);
    static final String z = null;
    private final ThreadLocal<Map<TypeToken<?>, f<?>>> a;
    private final Map<TypeToken<?>, v<?>> b;
    private final p053s6.c c;
    private final JsonAdapterAnnotationTypeAdapterFactory d;
    final List<w> e;
    final Excluder f;
    final p047q6.d g;
    final Map<Type, g<?>> h;
    final boolean i;
    final boolean j;
    final boolean k;
    final boolean l;
    final boolean m;
    final boolean n;
    final boolean o;
    final boolean p;
    final String q;
    final int r;
    final int s;
    final r t;
    final List<w> u;
    final List<w> v;
    final u w;
    final u x;
    final List<s> y;

    /* JADX INFO: compiled from: Gson.java */
    class a extends v<Number> {
        a() {
        }

        @Override // p047q6.v
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Double b(p064v6.a aVar) throws IOException {
            if (aVar.U0() != p064v6.b.NULL) {
                return Double.valueOf(aVar.b0());
            }
            aVar.F0();
            return null;
        }

        @Override // p047q6.v
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(p064v6.c cVar, Number number) throws IOException {
            if (number == null) {
                cVar.Y();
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

        @Override // p047q6.v
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Float b(p064v6.a aVar) throws IOException {
            if (aVar.U0() != p064v6.b.NULL) {
                return Float.valueOf((float) aVar.b0());
            }
            aVar.F0();
            return null;
        }

        @Override // p047q6.v
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(p064v6.c cVar, Number number) throws IOException {
            if (number == null) {
                cVar.Y();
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

        @Override // p047q6.v
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Number b(p064v6.a aVar) throws IOException {
            if (aVar.U0() != p064v6.b.NULL) {
                return Long.valueOf(aVar.q0());
            }
            aVar.F0();
            return null;
        }

        @Override // p047q6.v
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(p064v6.c cVar, Number number) throws IOException {
            if (number == null) {
                cVar.Y();
            } else {
                cVar.W0(number.toString());
            }
        }
    }

    /* JADX INFO: compiled from: Gson.java */
    class d extends v<AtomicLong> {
        final /* synthetic */ v a;

        d(v vVar) {
            this.a = vVar;
        }

        @Override // p047q6.v
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public AtomicLong b(p064v6.a aVar) throws IOException {
            return new AtomicLong(((Number) this.a.b(aVar)).longValue());
        }

        @Override // p047q6.v
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(p064v6.c cVar, AtomicLong atomicLong) throws IOException {
            this.a.d(cVar, Long.valueOf(atomicLong.get()));
        }
    }

    /* JADX INFO: renamed from: q6.e$e, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Gson.java */
    class C0098e extends v<AtomicLongArray> {
        final /* synthetic */ v a;

        C0098e(v vVar) {
            this.a = vVar;
        }

        @Override // p047q6.v
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public AtomicLongArray b(p064v6.a aVar) throws IOException {
            ArrayList arrayList = new ArrayList();
            aVar.a();
            while (aVar.R()) {
                arrayList.add(Long.valueOf(((Number) this.a.b(aVar)).longValue()));
            }
            aVar.E();
            int size = arrayList.size();
            AtomicLongArray atomicLongArray = new AtomicLongArray(size);
            for (int i = 0; i < size; i++) {
                atomicLongArray.set(i, ((Long) arrayList.get(i)).longValue());
            }
            return atomicLongArray;
        }

        @Override // p047q6.v
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(p064v6.c cVar, AtomicLongArray atomicLongArray) throws IOException {
            cVar.h();
            int length = atomicLongArray.length();
            for (int i = 0; i < length; i++) {
                this.a.d(cVar, Long.valueOf(atomicLongArray.get(i)));
            }
            cVar.E();
        }
    }

    /* JADX INFO: compiled from: Gson.java */
    static class f<T> extends v<T> {
        private v<T> a;

        f() {
        }

        @Override // p047q6.v
        public T b(p064v6.a aVar) throws IOException {
            v<T> vVar = this.a;
            if (vVar != null) {
                return vVar.b(aVar);
            }
            throw new IllegalStateException();
        }

        @Override // p047q6.v
        public void d(p064v6.c cVar, T t) throws IOException {
            v<T> vVar = this.a;
            if (vVar == null) {
                throw new IllegalStateException();
            }
            vVar.d(cVar, t);
        }

        public void e(v<T> vVar) {
            if (this.a != null) {
                throw new AssertionError();
            }
            this.a = vVar;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public e() {
        Excluder excluder = Excluder.g;
        p047q6.d dVar = A;
        Map map = Collections.EMPTY_MAP;
        r rVar = r.a;
        String str = z;
        List list = Collections.EMPTY_LIST;
        this(excluder, dVar, map, false, false, false, true, false, false, false, true, rVar, str, 2, 2, list, list, list, B, C, list);
    }

    private static void a(Object obj, p064v6.a aVar) {
        if (obj != null) {
            try {
                if (aVar.U0() == p064v6.b.END_DOCUMENT) {
                } else {
                    throw new JsonSyntaxException("JSON document was not fully consumed.");
                }
            } catch (MalformedJsonException e) {
                throw new JsonSyntaxException(e);
            } catch (IOException e2) {
                throw new JsonIOException(e2);
            }
        }
    }

    private static v<AtomicLong> b(v<Number> vVar) {
        return new d(vVar).a();
    }

    private static v<AtomicLongArray> c(v<Number> vVar) {
        return new C0098e(vVar).a();
    }

    static void d(double d2) {
        if (Double.isNaN(d2) || Double.isInfinite(d2)) {
            throw new IllegalArgumentException(d2 + " is not a valid double value as per JSON specification. To override this behavior, use GsonBuilder.serializeSpecialFloatingPointValues() method.");
        }
    }

    private v<Number> e(boolean z2) {
        return z2 ? TypeAdapters.v : new a();
    }

    private v<Number> f(boolean z2) {
        return z2 ? TypeAdapters.u : new b();
    }

    private static v<Number> n(r rVar) {
        return rVar == r.a ? TypeAdapters.t : new c();
    }

    public <T> T g(Reader reader, Type type) throws JsonSyntaxException, JsonIOException {
        p064v6.a aVarO = o(reader);
        T t = (T) j(aVarO, type);
        a(t, aVarO);
        return t;
    }

    public <T> T h(String str, Class<T> cls) throws JsonSyntaxException {
        return (T) j.b(cls).cast(i(str, cls));
    }

    public <T> T i(String str, Type type) throws JsonSyntaxException {
        if (str == null) {
            return null;
        }
        return (T) g(new StringReader(str), type);
    }

    public <T> T j(p064v6.a aVar, Type type) throws JsonSyntaxException, JsonIOException {
        boolean zT = aVar.T();
        boolean z2 = true;
        aVar.Z0(true);
        try {
            try {
                try {
                    aVar.U0();
                    z2 = false;
                    T tB = k(TypeToken.get(type)).b(aVar);
                    aVar.Z0(zT);
                    return tB;
                } catch (EOFException e) {
                    if (!z2) {
                        throw new JsonSyntaxException(e);
                    }
                    aVar.Z0(zT);
                    return null;
                } catch (IllegalStateException e2) {
                    throw new JsonSyntaxException(e2);
                }
            } catch (IOException e3) {
                throw new JsonSyntaxException(e3);
            } catch (AssertionError e4) {
                AssertionError assertionError = new AssertionError("AssertionError (GSON 2.9.1): " + e4.getMessage());
                assertionError.initCause(e4);
                throw assertionError;
            }
        } catch (Throwable th) {
            aVar.Z0(zT);
            throw th;
        }
    }

    public <T> v<T> k(TypeToken<T> typeToken) {
        boolean z2;
        v<T> vVar = (v) this.b.get(typeToken == null ? D : typeToken);
        if (vVar != null) {
            return vVar;
        }
        Map<TypeToken<?>, f<?>> map = this.a.get();
        if (map == null) {
            map = new HashMap<>();
            this.a.set(map);
            z2 = true;
        } else {
            z2 = false;
        }
        f<?> fVar = map.get(typeToken);
        if (fVar != null) {
            return fVar;
        }
        try {
            f<?> fVar2 = new f<>();
            map.put(typeToken, fVar2);
            Iterator<w> it = this.e.iterator();
            while (it.hasNext()) {
                v<T> vVarB = it.next().b(this, typeToken);
                if (vVarB != null) {
                    fVar2.e(vVarB);
                    this.b.put(typeToken, vVarB);
                    map.remove(typeToken);
                    if (z2) {
                        this.a.remove();
                    }
                    return vVarB;
                }
            }
            throw new IllegalArgumentException("GSON (2.9.1) cannot handle " + typeToken);
        } catch (Throwable th) {
            map.remove(typeToken);
            if (z2) {
                this.a.remove();
            }
            throw th;
        }
    }

    public <T> v<T> l(Class<T> cls) {
        return k(TypeToken.get((Class) cls));
    }

    public <T> v<T> m(w wVar, TypeToken<T> typeToken) {
        if (!this.e.contains(wVar)) {
            wVar = this.d;
        }
        boolean z2 = false;
        for (w wVar2 : this.e) {
            if (z2) {
                v<T> vVarB = wVar2.b(this, typeToken);
                if (vVarB != null) {
                    return vVarB;
                }
            } else if (wVar2 == wVar) {
                z2 = true;
            }
        }
        throw new IllegalArgumentException("GSON cannot serialize " + typeToken);
    }

    public p064v6.a o(Reader reader) {
        p064v6.a aVar = new p064v6.a(reader);
        aVar.Z0(this.n);
        return aVar;
    }

    public p064v6.c p(Writer writer) throws IOException {
        if (this.k) {
            writer.write(")]}'\n");
        }
        p064v6.c cVar = new p064v6.c(writer);
        if (this.m) {
            cVar.E0("  ");
        }
        cVar.w0(this.l);
        cVar.F0(this.n);
        cVar.K0(this.i);
        return cVar;
    }

    public String q(Object obj) {
        return obj == null ? s(l.a) : r(obj, obj.getClass());
    }

    public String r(Object obj, Type type) {
        StringWriter stringWriter = new StringWriter();
        t(obj, type, stringWriter);
        return stringWriter.toString();
    }

    public String s(k kVar) {
        StringWriter stringWriter = new StringWriter();
        v(kVar, stringWriter);
        return stringWriter.toString();
    }

    public void t(Object obj, Type type, Appendable appendable) throws JsonIOException {
        try {
            u(obj, type, p(l.c(appendable)));
        } catch (IOException e) {
            throw new JsonIOException(e);
        }
    }

    public String toString() {
        return "{serializeNulls:" + this.i + ",factories:" + this.e + ",instanceCreators:" + this.c + "}";
    }

    public void u(Object obj, Type type, p064v6.c cVar) throws JsonIOException {
        v vVarK = k(TypeToken.get(type));
        boolean zQ = cVar.Q();
        cVar.F0(true);
        boolean zP = cVar.P();
        cVar.w0(this.l);
        boolean zO = cVar.O();
        cVar.K0(this.i);
        try {
            try {
                vVarK.d(cVar, obj);
                cVar.F0(zQ);
                cVar.w0(zP);
                cVar.K0(zO);
            } catch (IOException e) {
                throw new JsonIOException(e);
            } catch (AssertionError e2) {
                AssertionError assertionError = new AssertionError("AssertionError (GSON 2.9.1): " + e2.getMessage());
                assertionError.initCause(e2);
                throw assertionError;
            }
        } catch (Throwable th) {
            cVar.F0(zQ);
            cVar.w0(zP);
            cVar.K0(zO);
            throw th;
        }
    }

    public void v(k kVar, Appendable appendable) throws JsonIOException {
        try {
            w(kVar, p(l.c(appendable)));
        } catch (IOException e) {
            throw new JsonIOException(e);
        }
    }

    public void w(k kVar, p064v6.c cVar) throws JsonIOException {
        boolean zQ = cVar.Q();
        cVar.F0(true);
        boolean zP = cVar.P();
        cVar.w0(this.l);
        boolean zO = cVar.O();
        cVar.K0(this.i);
        try {
            try {
                l.b(kVar, cVar);
                cVar.F0(zQ);
                cVar.w0(zP);
                cVar.K0(zO);
            } catch (IOException e) {
                throw new JsonIOException(e);
            } catch (AssertionError e2) {
                AssertionError assertionError = new AssertionError("AssertionError (GSON 2.9.1): " + e2.getMessage());
                assertionError.initCause(e2);
                throw assertionError;
            }
        } catch (Throwable th) {
            cVar.F0(zQ);
            cVar.w0(zP);
            cVar.K0(zO);
            throw th;
        }
    }

    public k x(Object obj) {
        return obj == null ? l.a : y(obj, obj.getClass());
    }

    public k y(Object obj, Type type) {
        com.google.gson.internal.bind.c cVar = new com.google.gson.internal.bind.c();
        u(obj, type, cVar);
        return cVar.Z0();
    }

    e(Excluder excluder, p047q6.d dVar, Map<Type, g<?>> map, boolean z2, boolean z3, boolean z8, boolean z9, boolean z10, boolean z11, boolean z12, boolean z13, r rVar, String str, int i, int i2, List<w> list, List<w> list2, List<w> list3, u uVar, u uVar2, List<s> list4) {
        this.a = new ThreadLocal<>();
        this.b = new ConcurrentHashMap();
        this.f = excluder;
        this.g = dVar;
        this.h = map;
        p053s6.c cVar = new p053s6.c(map, z13, list4);
        this.c = cVar;
        this.i = z2;
        this.j = z3;
        this.k = z8;
        this.l = z9;
        this.m = z10;
        this.n = z11;
        this.o = z12;
        this.p = z13;
        this.t = rVar;
        this.q = str;
        this.r = i;
        this.s = i2;
        this.u = list;
        this.v = list2;
        this.w = uVar;
        this.x = uVar2;
        this.y = list4;
        ArrayList arrayList = new ArrayList();
        arrayList.add(TypeAdapters.W);
        arrayList.add(ObjectTypeAdapter.e(uVar));
        arrayList.add(excluder);
        arrayList.addAll(list3);
        arrayList.add(TypeAdapters.C);
        arrayList.add(TypeAdapters.m);
        arrayList.add(TypeAdapters.g);
        arrayList.add(TypeAdapters.i);
        arrayList.add(TypeAdapters.k);
        v<Number> vVarN = n(rVar);
        arrayList.add(TypeAdapters.b(Long.TYPE, Long.class, vVarN));
        arrayList.add(TypeAdapters.b(Double.TYPE, Double.class, e(z12)));
        arrayList.add(TypeAdapters.b(Float.TYPE, Float.class, f(z12)));
        arrayList.add(NumberTypeAdapter.e(uVar2));
        arrayList.add(TypeAdapters.o);
        arrayList.add(TypeAdapters.q);
        arrayList.add(TypeAdapters.c(AtomicLong.class, b(vVarN)));
        arrayList.add(TypeAdapters.c(AtomicLongArray.class, c(vVarN)));
        arrayList.add(TypeAdapters.s);
        arrayList.add(TypeAdapters.x);
        arrayList.add(TypeAdapters.E);
        arrayList.add(TypeAdapters.G);
        arrayList.add(TypeAdapters.c(BigDecimal.class, TypeAdapters.z));
        arrayList.add(TypeAdapters.c(BigInteger.class, TypeAdapters.A));
        arrayList.add(TypeAdapters.c(p053s6.f.class, TypeAdapters.B));
        arrayList.add(TypeAdapters.I);
        arrayList.add(TypeAdapters.K);
        arrayList.add(TypeAdapters.O);
        arrayList.add(TypeAdapters.Q);
        arrayList.add(TypeAdapters.U);
        arrayList.add(TypeAdapters.M);
        arrayList.add(TypeAdapters.d);
        arrayList.add(DateTypeAdapter.b);
        arrayList.add(TypeAdapters.S);
        if (com.google.gson.internal.sql.a.a) {
            arrayList.add(com.google.gson.internal.sql.a.e);
            arrayList.add(com.google.gson.internal.sql.a.d);
            arrayList.add(com.google.gson.internal.sql.a.f);
        }
        arrayList.add(ArrayTypeAdapter.c);
        arrayList.add(TypeAdapters.b);
        arrayList.add(new CollectionTypeAdapterFactory(cVar));
        arrayList.add(new MapTypeAdapterFactory(cVar, z3));
        JsonAdapterAnnotationTypeAdapterFactory jsonAdapterAnnotationTypeAdapterFactory = new JsonAdapterAnnotationTypeAdapterFactory(cVar);
        this.d = jsonAdapterAnnotationTypeAdapterFactory;
        arrayList.add(jsonAdapterAnnotationTypeAdapterFactory);
        arrayList.add(TypeAdapters.X);
        arrayList.add(new ReflectiveTypeAdapterFactory(cVar, dVar, excluder, jsonAdapterAnnotationTypeAdapterFactory, list4));
        this.e = Collections.unmodifiableList(arrayList);
    }
}
