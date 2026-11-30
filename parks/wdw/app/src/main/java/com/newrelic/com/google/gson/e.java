package com.newrelic.com.google.gson;

import com.newrelic.com.google.gson.reflect.TypeToken;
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

/* JADX INFO: loaded from: classes4.dex */
public final class e {
    private static final TypeToken<?> x = TypeToken.get(Object.class);
    private final ThreadLocal<Map<TypeToken<?>, f<?>>> a;
    private final Map<TypeToken<?>, x<?>> b;
    private final di0.c c;
    private final ei0.e d;
    final List<y> e;
    final di0.d f;
    final com.newrelic.com.google.gson.d g;
    final Map<Type, g<?>> h;
    final boolean i;
    final boolean j;
    final boolean k;
    final boolean l;
    final boolean m;
    final boolean n;
    final boolean o;
    final String p;
    final int q;
    final int r;
    final u s;
    final List<y> t;
    final List<y> u;
    final w v;
    final w w;

    class a extends x<Number> {
        a() {
        }

        @Override // com.newrelic.com.google.gson.x
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Double b(ii0.a aVar) throws IOException {
            if (aVar.z0() != ii0.b.NULL) {
                return Double.valueOf(aVar.d0());
            }
            aVar.o0();
            return null;
        }

        @Override // com.newrelic.com.google.gson.x
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(ii0.c cVar, Number number) throws IOException {
            if (number == null) {
                cVar.b0();
            } else {
                e.d(number.doubleValue());
                cVar.I0(number);
            }
        }
    }

    class b extends x<Number> {
        b() {
        }

        @Override // com.newrelic.com.google.gson.x
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Float b(ii0.a aVar) throws IOException {
            if (aVar.z0() != ii0.b.NULL) {
                return Float.valueOf((float) aVar.d0());
            }
            aVar.o0();
            return null;
        }

        @Override // com.newrelic.com.google.gson.x
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(ii0.c cVar, Number number) throws IOException {
            if (number == null) {
                cVar.b0();
            } else {
                e.d(number.floatValue());
                cVar.I0(number);
            }
        }
    }

    class c extends x<Number> {
        c() {
        }

        @Override // com.newrelic.com.google.gson.x
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Number b(ii0.a aVar) throws IOException {
            if (aVar.z0() != ii0.b.NULL) {
                return Long.valueOf(aVar.j0());
            }
            aVar.o0();
            return null;
        }

        @Override // com.newrelic.com.google.gson.x
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(ii0.c cVar, Number number) throws IOException {
            if (number == null) {
                cVar.b0();
            } else {
                cVar.L0(number.toString());
            }
        }
    }

    class d extends x<AtomicLong> {
        final /* synthetic */ x a;

        d(x xVar) {
            this.a = xVar;
        }

        @Override // com.newrelic.com.google.gson.x
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public AtomicLong b(ii0.a aVar) throws IOException {
            return new AtomicLong(((Number) this.a.b(aVar)).longValue());
        }

        @Override // com.newrelic.com.google.gson.x
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(ii0.c cVar, AtomicLong atomicLong) throws IOException {
            this.a.d(cVar, Long.valueOf(atomicLong.get()));
        }
    }

    /* JADX INFO: renamed from: com.newrelic.com.google.gson.e$e, reason: collision with other inner class name */
    class C0012e extends x<AtomicLongArray> {
        final /* synthetic */ x a;

        C0012e(x xVar) {
            this.a = xVar;
        }

        @Override // com.newrelic.com.google.gson.x
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public AtomicLongArray b(ii0.a aVar) throws IOException {
            ArrayList arrayList = new ArrayList();
            aVar.b();
            while (aVar.Q()) {
                arrayList.add(Long.valueOf(((Number) this.a.b(aVar)).longValue()));
            }
            aVar.H();
            int size = arrayList.size();
            AtomicLongArray atomicLongArray = new AtomicLongArray(size);
            for (int i = 0; i < size; i++) {
                atomicLongArray.set(i, ((Long) arrayList.get(i)).longValue());
            }
            return atomicLongArray;
        }

        @Override // com.newrelic.com.google.gson.x
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(ii0.c cVar, AtomicLongArray atomicLongArray) throws IOException {
            cVar.q();
            int length = atomicLongArray.length();
            for (int i = 0; i < length; i++) {
                this.a.d(cVar, Long.valueOf(atomicLongArray.get(i)));
            }
            cVar.H();
        }
    }

    static class f<T> extends x<T> {
        private x<T> a;

        f() {
        }

        @Override // com.newrelic.com.google.gson.x
        public T b(ii0.a aVar) throws IOException {
            x<T> xVar = this.a;
            if (xVar != null) {
                return xVar.b(aVar);
            }
            throw new IllegalStateException();
        }

        @Override // com.newrelic.com.google.gson.x
        public void d(ii0.c cVar, T t) throws IOException {
            x<T> xVar = this.a;
            if (xVar == null) {
                throw new IllegalStateException();
            }
            xVar.d(cVar, t);
        }

        public void e(x<T> xVar) {
            if (this.a != null) {
                throw new AssertionError();
            }
            this.a = xVar;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public e() {
        di0.d dVar = di0.d.g;
        com.newrelic.com.google.gson.c cVar = com.newrelic.com.google.gson.c.IDENTITY;
        Map map = Collections.EMPTY_MAP;
        u uVar = u.DEFAULT;
        List list = Collections.EMPTY_LIST;
        this(dVar, cVar, map, false, false, false, true, false, false, false, uVar, null, 2, 2, list, list, list, v.DOUBLE, v.LAZILY_PARSED_NUMBER);
    }

    private static void a(Object obj, ii0.a aVar) {
        if (obj != null) {
            try {
                if (aVar.z0() == ii0.b.END_DOCUMENT) {
                } else {
                    throw new l("JSON document was not fully consumed.");
                }
            } catch (ii0.d e) {
                throw new t(e);
            } catch (IOException e2) {
                throw new l(e2);
            }
        }
    }

    private static x<AtomicLong> b(x<Number> xVar) {
        return new d(xVar).a();
    }

    private static x<AtomicLongArray> c(x<Number> xVar) {
        return new C0012e(xVar).a();
    }

    static void d(double d2) {
        if (Double.isNaN(d2) || Double.isInfinite(d2)) {
            throw new IllegalArgumentException(d2 + " is not a valid double value as per JSON specification. To override this behavior, use GsonBuilder.serializeSpecialFloatingPointValues() method.");
        }
    }

    private x<Number> e(boolean z) {
        return z ? ei0.n.v : new a();
    }

    private x<Number> f(boolean z) {
        return z ? ei0.n.u : new b();
    }

    private static x<Number> o(u uVar) {
        return uVar == u.DEFAULT ? ei0.n.t : new c();
    }

    public <T> T g(k kVar, Type type) throws t {
        if (kVar == null) {
            return null;
        }
        return (T) h(new ei0.f(kVar), type);
    }

    public <T> T h(ii0.a aVar, Type type) throws t, l {
        boolean zU = aVar.U();
        boolean z = true;
        aVar.S0(true);
        try {
            try {
                try {
                    aVar.z0();
                    z = false;
                    T tB = l(TypeToken.get(type)).b(aVar);
                    aVar.S0(zU);
                    return tB;
                } catch (EOFException e) {
                    if (!z) {
                        throw new t(e);
                    }
                    aVar.S0(zU);
                    return null;
                } catch (IllegalStateException e2) {
                    throw new t(e2);
                }
            } catch (IOException e3) {
                throw new t(e3);
            } catch (AssertionError e4) {
                AssertionError assertionError = new AssertionError("AssertionError (GSON 2.8.9): " + e4.getMessage());
                assertionError.initCause(e4);
                throw assertionError;
            }
        } catch (Throwable th) {
            aVar.S0(zU);
            throw th;
        }
    }

    public <T> T i(Reader reader, Type type) throws t, l {
        ii0.a aVarP = p(reader);
        T t = (T) h(aVarP, type);
        a(t, aVarP);
        return t;
    }

    public <T> T j(String str, Class<T> cls) throws t {
        return (T) di0.k.b(cls).cast(k(str, cls));
    }

    public <T> T k(String str, Type type) throws t {
        if (str == null) {
            return null;
        }
        return (T) i(new StringReader(str), type);
    }

    public <T> x<T> l(TypeToken<T> typeToken) {
        boolean z;
        x<T> xVar = (x) this.b.get(typeToken == null ? x : typeToken);
        if (xVar != null) {
            return xVar;
        }
        Map<TypeToken<?>, f<?>> map = this.a.get();
        if (map == null) {
            map = new HashMap<>();
            this.a.set(map);
            z = true;
        } else {
            z = false;
        }
        f<?> fVar = map.get(typeToken);
        if (fVar != null) {
            return fVar;
        }
        try {
            f<?> fVar2 = new f<>();
            map.put(typeToken, fVar2);
            Iterator<y> it = this.e.iterator();
            while (it.hasNext()) {
                x<T> xVarA = it.next().a(this, typeToken);
                if (xVarA != null) {
                    fVar2.e(xVarA);
                    this.b.put(typeToken, xVarA);
                    map.remove(typeToken);
                    if (z) {
                        this.a.remove();
                    }
                    return xVarA;
                }
            }
            throw new IllegalArgumentException("GSON (2.8.9) cannot handle " + typeToken);
        } catch (Throwable th) {
            map.remove(typeToken);
            if (z) {
                this.a.remove();
            }
            throw th;
        }
    }

    public <T> x<T> m(Class<T> cls) {
        return l(TypeToken.get((Class) cls));
    }

    public <T> x<T> n(y yVar, TypeToken<T> typeToken) {
        if (!this.e.contains(yVar)) {
            yVar = this.d;
        }
        boolean z = false;
        for (y yVar2 : this.e) {
            if (z) {
                x<T> xVarA = yVar2.a(this, typeToken);
                if (xVarA != null) {
                    return xVarA;
                }
            } else if (yVar2 == yVar) {
                z = true;
            }
        }
        throw new IllegalArgumentException("GSON cannot serialize " + typeToken);
    }

    public ii0.a p(Reader reader) {
        ii0.a aVar = new ii0.a(reader);
        aVar.S0(this.n);
        return aVar;
    }

    public ii0.c q(Writer writer) throws IOException {
        if (this.k) {
            writer.write(")]}'\n");
        }
        ii0.c cVar = new ii0.c(writer);
        if (this.m) {
            cVar.o0("  ");
        }
        cVar.u0(this.i);
        return cVar;
    }

    public String r(k kVar) {
        StringWriter stringWriter = new StringWriter();
        v(kVar, stringWriter);
        return stringWriter.toString();
    }

    public String s(Object obj) {
        return obj == null ? r(m.a) : t(obj, obj.getClass());
    }

    public String t(Object obj, Type type) {
        StringWriter stringWriter = new StringWriter();
        x(obj, type, stringWriter);
        return stringWriter.toString();
    }

    public String toString() {
        return "{serializeNulls:" + this.i + ",factories:" + this.e + ",instanceCreators:" + this.c + "}";
    }

    public void u(k kVar, ii0.c cVar) throws l {
        boolean zU = cVar.U();
        cVar.q0(true);
        boolean zQ = cVar.Q();
        cVar.n0(this.l);
        boolean zM = cVar.M();
        cVar.u0(this.i);
        try {
            try {
                di0.l.b(kVar, cVar);
                cVar.q0(zU);
                cVar.n0(zQ);
                cVar.u0(zM);
            } catch (IOException e) {
                throw new l(e);
            } catch (AssertionError e2) {
                AssertionError assertionError = new AssertionError("AssertionError (GSON 2.8.9): " + e2.getMessage());
                assertionError.initCause(e2);
                throw assertionError;
            }
        } catch (Throwable th) {
            cVar.q0(zU);
            cVar.n0(zQ);
            cVar.u0(zM);
            throw th;
        }
    }

    public void v(k kVar, Appendable appendable) throws l {
        try {
            u(kVar, q(di0.l.c(appendable)));
        } catch (IOException e) {
            throw new l(e);
        }
    }

    public void w(Object obj, Type type, ii0.c cVar) throws l {
        x xVarL = l(TypeToken.get(type));
        boolean zU = cVar.U();
        cVar.q0(true);
        boolean zQ = cVar.Q();
        cVar.n0(this.l);
        boolean zM = cVar.M();
        cVar.u0(this.i);
        try {
            try {
                xVarL.d(cVar, obj);
                cVar.q0(zU);
                cVar.n0(zQ);
                cVar.u0(zM);
            } catch (IOException e) {
                throw new l(e);
            } catch (AssertionError e2) {
                AssertionError assertionError = new AssertionError("AssertionError (GSON 2.8.9): " + e2.getMessage());
                assertionError.initCause(e2);
                throw assertionError;
            }
        } catch (Throwable th) {
            cVar.q0(zU);
            cVar.n0(zQ);
            cVar.u0(zM);
            throw th;
        }
    }

    public void x(Object obj, Type type, Appendable appendable) throws l {
        try {
            w(obj, type, q(di0.l.c(appendable)));
        } catch (IOException e) {
            throw new l(e);
        }
    }

    public k y(Object obj) {
        return obj == null ? m.a : z(obj, obj.getClass());
    }

    public k z(Object obj, Type type) {
        ei0.g gVar = new ei0.g();
        w(obj, type, gVar);
        return gVar.g1();
    }

    e(di0.d dVar, com.newrelic.com.google.gson.d dVar2, Map<Type, g<?>> map, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, u uVar, String str, int i, int i2, List<y> list, List<y> list2, List<y> list3, w wVar, w wVar2) {
        this.a = new ThreadLocal<>();
        this.b = new ConcurrentHashMap();
        this.f = dVar;
        this.g = dVar2;
        this.h = map;
        di0.c cVar = new di0.c(map);
        this.c = cVar;
        this.i = z;
        this.j = z2;
        this.k = z3;
        this.l = z4;
        this.m = z5;
        this.n = z6;
        this.o = z7;
        this.s = uVar;
        this.p = str;
        this.q = i;
        this.r = i2;
        this.t = list;
        this.u = list2;
        this.v = wVar;
        this.w = wVar2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(ei0.n.V);
        arrayList.add(ei0.j.e(wVar));
        arrayList.add(dVar);
        arrayList.addAll(list3);
        arrayList.add(ei0.n.B);
        arrayList.add(ei0.n.m);
        arrayList.add(ei0.n.g);
        arrayList.add(ei0.n.i);
        arrayList.add(ei0.n.k);
        x<Number> xVarO = o(uVar);
        arrayList.add(ei0.n.c(Long.TYPE, Long.class, xVarO));
        arrayList.add(ei0.n.c(Double.TYPE, Double.class, e(z7)));
        arrayList.add(ei0.n.c(Float.TYPE, Float.class, f(z7)));
        arrayList.add(ei0.i.e(wVar2));
        arrayList.add(ei0.n.o);
        arrayList.add(ei0.n.q);
        arrayList.add(ei0.n.b(AtomicLong.class, b(xVarO)));
        arrayList.add(ei0.n.b(AtomicLongArray.class, c(xVarO)));
        arrayList.add(ei0.n.s);
        arrayList.add(ei0.n.x);
        arrayList.add(ei0.n.D);
        arrayList.add(ei0.n.F);
        arrayList.add(ei0.n.b(BigDecimal.class, ei0.n.z));
        arrayList.add(ei0.n.b(BigInteger.class, ei0.n.A));
        arrayList.add(ei0.n.H);
        arrayList.add(ei0.n.J);
        arrayList.add(ei0.n.N);
        arrayList.add(ei0.n.P);
        arrayList.add(ei0.n.T);
        arrayList.add(ei0.n.L);
        arrayList.add(ei0.n.d);
        arrayList.add(ei0.c.b);
        arrayList.add(ei0.n.R);
        if (hi0.d.a) {
            arrayList.add(hi0.d.e);
            arrayList.add(hi0.d.d);
            arrayList.add(hi0.d.f);
        }
        arrayList.add(ei0.a.c);
        arrayList.add(ei0.n.b);
        arrayList.add(new ei0.b(cVar));
        arrayList.add(new ei0.h(cVar, z2));
        ei0.e eVar = new ei0.e(cVar);
        this.d = eVar;
        arrayList.add(eVar);
        arrayList.add(ei0.n.W);
        arrayList.add(new ei0.k(cVar, dVar2, dVar, eVar));
        this.e = Collections.unmodifiableList(arrayList);
    }
}
