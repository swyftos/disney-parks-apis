package A3;

import android.util.Log;
import java.util.HashMap;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;

/* JADX INFO: compiled from: LruArrayPool.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class i implements A3.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g<a, Object> f99a = new g<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f100b = new b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<Class<?>, NavigableMap<Integer, Integer>> f101c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map<Class<?>, A3.a<?>> f102d = new HashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f103e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f104f;

    /* JADX INFO: compiled from: LruArrayPool.java */
    private static final class a implements l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final b f105a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f106b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Class<?> f107c;

        a(b bVar) {
            this.f105a = bVar;
        }

        @Override // A3.l
        public void a() {
            this.f105a.c(this);
        }

        void b(int i5, Class<?> cls) {
            this.f106b = i5;
            this.f107c = cls;
        }

        public boolean equals(Object obj) {
            if (obj instanceof a) {
                a aVar = (a) obj;
                if (this.f106b == aVar.f106b && this.f107c == aVar.f107c) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            int i5 = this.f106b * 31;
            Class<?> cls = this.f107c;
            return i5 + (cls != null ? cls.hashCode() : 0);
        }

        public String toString() {
            return "Key{size=" + this.f106b + "array=" + this.f107c + '}';
        }
    }

    /* JADX INFO: compiled from: LruArrayPool.java */
    private static final class b extends c<a> {
        b() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // A3.c
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public a a() {
            return new a(this);
        }

        a e(int i5, Class<?> cls) {
            a aVarB = b();
            aVarB.b(i5, cls);
            return aVarB;
        }
    }

    public i(int i5) {
        this.f103e = i5;
    }

    private void f(int i5, Class<?> cls) {
        NavigableMap<Integer, Integer> navigableMapM = m(cls);
        Integer num = navigableMapM.get(Integer.valueOf(i5));
        if (num != null) {
            if (num.intValue() == 1) {
                navigableMapM.remove(Integer.valueOf(i5));
                return;
            } else {
                navigableMapM.put(Integer.valueOf(i5), Integer.valueOf(num.intValue() - 1));
                return;
            }
        }
        throw new NullPointerException("Tried to decrement empty size, size: " + i5 + ", this: " + this);
    }

    private void g() {
        h(this.f103e);
    }

    private void h(int i5) {
        while (this.f104f > i5) {
            Object objF = this.f99a.f();
            R3.k.d(objF);
            A3.a aVarI = i(objF);
            this.f104f -= aVarI.u(objF) * aVarI.t();
            f(aVarI.u(objF), objF.getClass());
            if (Log.isLoggable(aVarI.s(), 2)) {
                Log.v(aVarI.s(), "evicted: " + aVarI.u(objF));
            }
        }
    }

    private <T> A3.a<T> i(T t5) {
        return j(t5.getClass());
    }

    private <T> A3.a<T> j(Class<T> cls) {
        A3.a<T> fVar;
        A3.a<T> aVar = (A3.a) this.f102d.get(cls);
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
        this.f102d.put(cls, fVar);
        return fVar;
    }

    private <T> T k(a aVar) {
        return (T) this.f99a.a(aVar);
    }

    private <T> T l(a aVar, Class<T> cls) {
        A3.a<T> aVarJ = j(cls);
        T t5 = (T) k(aVar);
        if (t5 != null) {
            this.f104f -= aVarJ.u(t5) * aVarJ.t();
            f(aVarJ.u(t5), cls);
        }
        if (t5 != null) {
            return t5;
        }
        if (Log.isLoggable(aVarJ.s(), 2)) {
            Log.v(aVarJ.s(), "Allocated " + aVar.f106b + " bytes");
        }
        return aVarJ.newArray(aVar.f106b);
    }

    private NavigableMap<Integer, Integer> m(Class<?> cls) {
        NavigableMap<Integer, Integer> navigableMap = this.f101c.get(cls);
        if (navigableMap != null) {
            return navigableMap;
        }
        TreeMap treeMap = new TreeMap();
        this.f101c.put(cls, treeMap);
        return treeMap;
    }

    private boolean n() {
        int i5 = this.f104f;
        return i5 == 0 || this.f103e / i5 >= 2;
    }

    private boolean o(int i5) {
        return i5 <= this.f103e / 2;
    }

    private boolean p(int i5, Integer num) {
        if (num != null) {
            return n() || num.intValue() <= i5 * 8;
        }
        return false;
    }

    @Override // A3.b
    public synchronized void a(int i5) {
        try {
            if (i5 >= 40) {
                b();
            } else if (i5 >= 20 || i5 == 15) {
                h(this.f103e / 2);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // A3.b
    public synchronized void b() {
        h(0);
    }

    @Override // A3.b
    public synchronized <T> T c(int i5, Class<T> cls) {
        Integer numCeilingKey;
        try {
            numCeilingKey = m(cls).ceilingKey(Integer.valueOf(i5));
        } catch (Throwable th) {
            throw th;
        }
        return (T) l(p(i5, numCeilingKey) ? this.f100b.e(numCeilingKey.intValue(), cls) : this.f100b.e(i5, cls), cls);
    }

    @Override // A3.b
    public synchronized <T> T d(int i5, Class<T> cls) {
        return (T) l(this.f100b.e(i5, cls), cls);
    }

    @Override // A3.b
    public synchronized <T> void e(T t5) {
        Class<?> cls = t5.getClass();
        A3.a<T> aVarJ = j(cls);
        int iU = aVarJ.u(t5);
        int iT = aVarJ.t() * iU;
        if (o(iT)) {
            a aVarE = this.f100b.e(iU, cls);
            this.f99a.d(aVarE, t5);
            NavigableMap<Integer, Integer> navigableMapM = m(cls);
            Integer num = navigableMapM.get(Integer.valueOf(aVarE.f106b));
            Integer numValueOf = Integer.valueOf(aVarE.f106b);
            int iIntValue = 1;
            if (num != null) {
                iIntValue = 1 + num.intValue();
            }
            navigableMapM.put(numValueOf, Integer.valueOf(iIntValue));
            this.f104f += iT;
            g();
        }
    }
}
