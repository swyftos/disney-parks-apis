package xg;

import android.util.Log;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.HashMap;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Instrumented
public final class i implements xg.b {
    private final g<a, Object> a = new g<>();
    private final b b = new b();
    private final Map<Class<?>, NavigableMap<Integer, Integer>> c = new HashMap();
    private final Map<Class<?>, xg.a<?>> d = new HashMap();
    private final int e;
    private int f;

    private static final class a implements l {
        private final b a;
        int b;
        private Class<?> c;

        a(b bVar) {
            this.a = bVar;
        }

        @Override // xg.l
        public void a() {
            this.a.c(this);
        }

        void b(int i, Class<?> cls) {
            this.b = i;
            this.c = cls;
        }

        public boolean equals(Object obj) {
            if (obj instanceof a) {
                a aVar = (a) obj;
                if (this.b == aVar.b && this.c == aVar.c) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            int i = this.b * 31;
            Class<?> cls = this.c;
            return i + (cls != null ? cls.hashCode() : 0);
        }

        public String toString() {
            return "Key{size=" + this.b + "array=" + this.c + '}';
        }
    }

    private static final class b extends c<a> {
        b() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // xg.c
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public a a() {
            return new a(this);
        }

        a e(int i, Class<?> cls) {
            a aVarB = b();
            aVarB.b(i, cls);
            return aVarB;
        }
    }

    public i(int i) {
        this.e = i;
    }

    private void e(int i, Class<?> cls) {
        NavigableMap<Integer, Integer> navigableMapL = l(cls);
        Integer num = navigableMapL.get(Integer.valueOf(i));
        if (num != null) {
            if (num.intValue() == 1) {
                navigableMapL.remove(Integer.valueOf(i));
                return;
            } else {
                navigableMapL.put(Integer.valueOf(i), Integer.valueOf(num.intValue() - 1));
                return;
            }
        }
        throw new NullPointerException("Tried to decrement empty size, size: " + i + ", this: " + this);
    }

    private void f() {
        g(this.e);
    }

    private void g(int i) {
        while (this.f > i) {
            Object objF = this.a.f();
            ph.k.e(objF);
            xg.a aVarH = h(objF);
            this.f -= aVarH.a(objF) * aVarH.b();
            e(aVarH.a(objF), objF.getClass());
            if (Log.isLoggable(aVarH.getTag(), 2)) {
                LogInstrumentation.v(aVarH.getTag(), "evicted: " + aVarH.a(objF));
            }
        }
    }

    private <T> xg.a<T> h(T t) {
        return i(t.getClass());
    }

    private <T> xg.a<T> i(Class<T> cls) {
        xg.a<T> fVar;
        xg.a<T> aVar = (xg.a) this.d.get(cls);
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
        this.d.put(cls, fVar);
        return fVar;
    }

    private <T> T j(a aVar) {
        return (T) this.a.a(aVar);
    }

    private <T> T k(a aVar, Class<T> cls) {
        xg.a<T> aVarI = i(cls);
        T t = (T) j(aVar);
        if (t != null) {
            this.f -= aVarI.a(t) * aVarI.b();
            e(aVarI.a(t), cls);
        }
        if (t != null) {
            return t;
        }
        if (Log.isLoggable(aVarI.getTag(), 2)) {
            LogInstrumentation.v(aVarI.getTag(), "Allocated " + aVar.b + " bytes");
        }
        return aVarI.newArray(aVar.b);
    }

    private NavigableMap<Integer, Integer> l(Class<?> cls) {
        NavigableMap<Integer, Integer> navigableMap = this.c.get(cls);
        if (navigableMap != null) {
            return navigableMap;
        }
        TreeMap treeMap = new TreeMap();
        this.c.put(cls, treeMap);
        return treeMap;
    }

    private boolean m() {
        int i = this.f;
        return i == 0 || this.e / i >= 2;
    }

    private boolean n(int i) {
        return i <= this.e / 2;
    }

    private boolean o(int i, Integer num) {
        if (num != null) {
            return m() || num.intValue() <= i * 8;
        }
        return false;
    }

    @Override // xg.b
    public synchronized void a(int i) {
        try {
            if (i >= 40) {
                b();
            } else if (i >= 20 || i == 15) {
                g(this.e / 2);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // xg.b
    public synchronized void b() {
        g(0);
    }

    @Override // xg.b
    public synchronized <T> T c(int i, Class<T> cls) {
        Integer numCeilingKey;
        try {
            numCeilingKey = l(cls).ceilingKey(Integer.valueOf(i));
        } catch (Throwable th2) {
            throw th2;
        }
        return (T) k(o(i, numCeilingKey) ? this.b.e(numCeilingKey.intValue(), cls) : this.b.e(i, cls), cls);
    }

    @Override // xg.b
    public synchronized <T> T d(int i, Class<T> cls) {
        return (T) k(this.b.e(i, cls), cls);
    }

    @Override // xg.b
    public synchronized <T> void put(T t) {
        Class<?> cls = t.getClass();
        xg.a<T> aVarI = i(cls);
        int iA = aVarI.a(t);
        int iB = aVarI.b() * iA;
        if (n(iB)) {
            a aVarE = this.b.e(iA, cls);
            this.a.d(aVarE, t);
            NavigableMap<Integer, Integer> navigableMapL = l(cls);
            Integer num = navigableMapL.get(Integer.valueOf(aVarE.b));
            Integer numValueOf = Integer.valueOf(aVarE.b);
            int iIntValue = 1;
            if (num != null) {
                iIntValue = 1 + num.intValue();
            }
            navigableMapL.put(numValueOf, Integer.valueOf(iIntValue));
            this.f += iB;
            f();
        }
    }
}
