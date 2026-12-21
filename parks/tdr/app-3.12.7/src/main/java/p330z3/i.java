package p330z3;

import Q3.k;
import android.util.Log;
import java.util.HashMap;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;

/* JADX INFO: compiled from: LruArrayPool.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class i implements p330z3.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g<a, Object> f61279a = new g<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f61280b = new b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<Class<?>, NavigableMap<Integer, Integer>> f61281c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map<Class<?>, p330z3.a<?>> f61282d = new HashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f61283e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f61284f;

    /* JADX INFO: compiled from: LruArrayPool.java */
    private static final class a implements l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final b f61285a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f61286b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Class<?> f61287c;

        a(b bVar) {
            this.f61285a = bVar;
        }

        @Override // p330z3.l
        public void a() {
            this.f61285a.c(this);
        }

        void b(int i10, Class<?> cls) {
            this.f61286b = i10;
            this.f61287c = cls;
        }

        public boolean equals(Object obj) {
            if (obj instanceof a) {
                a aVar = (a) obj;
                if (this.f61286b == aVar.f61286b && this.f61287c == aVar.f61287c) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            int i10 = this.f61286b * 31;
            Class<?> cls = this.f61287c;
            return i10 + (cls != null ? cls.hashCode() : 0);
        }

        public String toString() {
            return "Key{size=" + this.f61286b + "array=" + this.f61287c + '}';
        }
    }

    /* JADX INFO: compiled from: LruArrayPool.java */
    private static final class b extends c<a> {
        b() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p330z3.c
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public a a() {
            return new a(this);
        }

        a e(int i10, Class<?> cls) {
            a aVarB = b();
            aVarB.b(i10, cls);
            return aVarB;
        }
    }

    public i(int i10) {
        this.f61283e = i10;
    }

    private void f(int i10, Class<?> cls) {
        NavigableMap<Integer, Integer> navigableMapM = m(cls);
        Integer num = navigableMapM.get(Integer.valueOf(i10));
        if (num != null) {
            if (num.intValue() == 1) {
                navigableMapM.remove(Integer.valueOf(i10));
                return;
            } else {
                navigableMapM.put(Integer.valueOf(i10), Integer.valueOf(num.intValue() - 1));
                return;
            }
        }
        throw new NullPointerException("Tried to decrement empty size, size: " + i10 + ", this: " + this);
    }

    private void g() {
        h(this.f61283e);
    }

    private void h(int i10) {
        while (this.f61284f > i10) {
            Object objF = this.f61279a.f();
            k.d(objF);
            p330z3.a aVarI = i(objF);
            this.f61284f -= aVarI.b(objF) * aVarI.a();
            f(aVarI.b(objF), objF.getClass());
            if (Log.isLoggable(aVarI.s(), 2)) {
                Log.v(aVarI.s(), "evicted: " + aVarI.b(objF));
            }
        }
    }

    private <T> p330z3.a<T> i(T t10) {
        return j(t10.getClass());
    }

    private <T> p330z3.a<T> j(Class<T> cls) {
        p330z3.a<T> fVar;
        p330z3.a<T> aVar = (p330z3.a) this.f61282d.get(cls);
        if (aVar != null) {
            return aVar;
        }
        if (cls.equals(int[].class)) {
            fVar = new h();
        } else {
            if (!cls.equals(byte[].class)) {
                throw new IllegalArgumentException("No array pool found for: " + cls.getSimpleName());
            }
            fVar = new f();
        }
        this.f61282d.put(cls, fVar);
        return fVar;
    }

    private <T> T k(a aVar) {
        return (T) this.f61279a.a(aVar);
    }

    private <T> T l(a aVar, Class<T> cls) {
        p330z3.a<T> aVarJ = j(cls);
        T t10 = (T) k(aVar);
        if (t10 != null) {
            this.f61284f -= aVarJ.b(t10) * aVarJ.a();
            f(aVarJ.b(t10), cls);
        }
        if (t10 != null) {
            return t10;
        }
        if (Log.isLoggable(aVarJ.s(), 2)) {
            Log.v(aVarJ.s(), "Allocated " + aVar.f61286b + " bytes");
        }
        return aVarJ.newArray(aVar.f61286b);
    }

    private NavigableMap<Integer, Integer> m(Class<?> cls) {
        NavigableMap<Integer, Integer> navigableMap = this.f61281c.get(cls);
        if (navigableMap != null) {
            return navigableMap;
        }
        TreeMap treeMap = new TreeMap();
        this.f61281c.put(cls, treeMap);
        return treeMap;
    }

    private boolean n() {
        int i10 = this.f61284f;
        return i10 == 0 || this.f61283e / i10 >= 2;
    }

    private boolean o(int i10) {
        return i10 <= this.f61283e / 2;
    }

    private boolean p(int i10, Integer num) {
        if (num != null) {
            return n() || num.intValue() <= i10 * 8;
        }
        return false;
    }

    @Override // p330z3.b
    public synchronized void a(int i10) {
        try {
            if (i10 >= 40) {
                b();
            } else if (i10 >= 20 || i10 == 15) {
                h(this.f61283e / 2);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // p330z3.b
    public synchronized void b() {
        h(0);
    }

    @Override // p330z3.b
    public synchronized <T> T c(int i10, Class<T> cls) {
        Integer numCeilingKey;
        try {
            numCeilingKey = m(cls).ceilingKey(Integer.valueOf(i10));
        } catch (Throwable th) {
            throw th;
        }
        return (T) l(p(i10, numCeilingKey) ? this.f61280b.e(numCeilingKey.intValue(), cls) : this.f61280b.e(i10, cls), cls);
    }

    @Override // p330z3.b
    public synchronized <T> T d(int i10, Class<T> cls) {
        return (T) l(this.f61280b.e(i10, cls), cls);
    }

    @Override // p330z3.b
    public synchronized <T> void e(T t10) {
        Class<?> cls = t10.getClass();
        p330z3.a<T> aVarJ = j(cls);
        int iB = aVarJ.b(t10);
        int iA = aVarJ.a() * iB;
        if (o(iA)) {
            a aVarE = this.f61280b.e(iB, cls);
            this.f61279a.d(aVarE, t10);
            NavigableMap<Integer, Integer> navigableMapM = m(cls);
            Integer num = navigableMapM.get(Integer.valueOf(aVarE.f61286b));
            Integer numValueOf = Integer.valueOf(aVarE.f61286b);
            int iIntValue = 1;
            if (num != null) {
                iIntValue = 1 + num.intValue();
            }
            navigableMapM.put(numValueOf, Integer.valueOf(iIntValue));
            this.f61284f += iA;
            g();
        }
    }
}
