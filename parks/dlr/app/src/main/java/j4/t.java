package j4;

import android.annotation.SuppressLint;
import android.util.Property;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public class t implements Cloneable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final Class<?>[] f17170k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final Class<?>[] f17171l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final Class<?>[] f17172m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    static final HashMap<Class<?>, HashMap<String, Method>> f17173n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final HashMap<Class<?>, HashMap<String, Method>> f17174o;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    String f17175a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Property f17176b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    Method f17177c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Method f17178d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    Class<?> f17179e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    p f17180f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final Object[] f17181g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private v f17182h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Object f17183i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private u f17184j;

    static {
        Class cls = Float.TYPE;
        Class cls2 = Double.TYPE;
        Class cls3 = Integer.TYPE;
        f17170k = new Class[]{cls, Float.class, cls2, cls3, Double.class, Integer.class};
        f17171l = new Class[]{cls3, Integer.class, cls, cls2, Float.class, Double.class};
        f17172m = new Class[]{cls2, Double.class, cls, cls3, Float.class, Integer.class};
        f17173n = new HashMap<>();
        f17174o = new HashMap<>();
    }

    t(String str) {
        this.f17177c = null;
        this.f17178d = null;
        this.f17180f = null;
        this.f17181g = new Object[1];
        this.f17175a = str;
    }

    private Object c(Object obj) {
        u uVar = this.f17184j;
        if (uVar == null) {
            return obj;
        }
        if (uVar instanceof h) {
            return ((h) uVar).c(obj);
        }
        throw new IllegalArgumentException("Converter " + this.f17184j.getClass().getName() + " must be a BidirectionalTypeConverter");
    }

    static String e(String str, String str2) {
        if (str2 == null || str2.length() == 0) {
            return str;
        }
        return str + Character.toUpperCase(str2.charAt(0)) + str2.substring(1);
    }

    private Method f(Class<?> cls, String str, Class<?> cls2) {
        Class<?>[] clsArr;
        String strE = e(str, this.f17175a);
        Method method = null;
        if (cls2 == null) {
            try {
                method = cls.getMethod(strE, null);
            } catch (NoSuchMethodException unused) {
            }
        } else {
            if (cls2.equals(Float.class)) {
                clsArr = f17170k;
            } else if (cls2.equals(Integer.class)) {
                clsArr = f17171l;
            } else {
                clsArr = cls2.equals(Double.class) ? f17172m : new Class[]{cls2};
            }
            for (Class<?> cls3 : clsArr) {
                Class<?>[] clsArr2 = {cls3};
                try {
                    try {
                        Method method2 = cls.getMethod(strE, clsArr2);
                        if (this.f17184j == null) {
                            this.f17179e = cls3;
                        }
                        return method2;
                    } catch (NoSuchMethodException unused2) {
                        method = cls.getDeclaredMethod(strE, clsArr2);
                        method.setAccessible(true);
                        if (this.f17184j == null) {
                            this.f17179e = cls3;
                        }
                        return method;
                    }
                } catch (NoSuchMethodException unused3) {
                }
            }
        }
        if (method == null) {
            e(str, this.f17175a);
            Objects.toString(cls2);
            Objects.toString(cls);
        }
        return method;
    }

    public static t i(Property<?, Float> property, float... fArr) {
        return new a(property, fArr);
    }

    public static t j(String str, float... fArr) {
        return new a(str, fArr);
    }

    private void p(Class<?> cls) {
        this.f17178d = t(cls, f17174o, "get", null);
    }

    private Method t(Class<?> cls, HashMap<Class<?>, HashMap<String, Method>> map, String str, Class<?> cls2) {
        Method methodF;
        boolean zContainsKey;
        synchronized (map) {
            try {
                HashMap<String, Method> map2 = map.get(cls);
                methodF = null;
                if (map2 != null) {
                    zContainsKey = map2.containsKey(this.f17175a);
                    if (zContainsKey) {
                        methodF = map2.get(this.f17175a);
                    }
                } else {
                    zContainsKey = false;
                }
                if (!zContainsKey) {
                    methodF = f(cls, str, cls2);
                    if (map2 == null) {
                        map2 = new HashMap<>();
                        map.put(cls, map2);
                    }
                    map2.put(this.f17175a, methodF);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return methodF;
    }

    void a(float f6) {
        Object objH = this.f17180f.H(f6);
        u uVar = this.f17184j;
        if (uVar != null) {
            objH = uVar.a(objH);
        }
        this.f17183i = objH;
    }

    @Override // 
    @SuppressLint({"NoClone"})
    /* JADX INFO: renamed from: b */
    public t clone() {
        try {
            t tVar = (t) super.clone();
            tVar.f17175a = this.f17175a;
            tVar.f17176b = this.f17176b;
            tVar.f17180f = this.f17180f.m67clone();
            tVar.f17182h = this.f17182h;
            return tVar;
        } catch (CloneNotSupportedException unused) {
            return null;
        }
    }

    Object d() {
        return this.f17183i;
    }

    public String g() {
        return this.f17175a;
    }

    void h() {
        v vVarB;
        if (this.f17182h == null) {
            Class<?> cls = this.f17179e;
            if (cls == Integer.class) {
                vVarB = l.b();
            } else {
                vVarB = cls == Float.class ? i.b() : null;
            }
            this.f17182h = vVarB;
        }
        v vVar = this.f17182h;
        if (vVar != null) {
            this.f17180f.o0(vVar);
        }
    }

    void k(Object obj) {
        Property property = this.f17176b;
        if (property != null) {
            property.set(obj, d());
        }
        if (this.f17177c != null) {
            try {
                this.f17181g[0] = d();
                this.f17177c.invoke(obj, this.f17181g);
            } catch (IllegalAccessException e6) {
                e6.toString();
            } catch (InvocationTargetException e7) {
                e7.toString();
            }
        }
    }

    public void l(float... fArr) {
        this.f17179e = Float.TYPE;
        this.f17180f = o.a(fArr);
    }

    public void n(Property property) {
        this.f17176b = property;
    }

    public void o(String str) {
        this.f17175a = str;
    }

    void r(Class<?> cls) {
        u uVar = this.f17184j;
        this.f17177c = t(cls, f17173n, "set", uVar == null ? this.f17179e : uVar.b());
    }

    void s(Object obj) {
        if (this.f17176b != null) {
            try {
                List listQ = this.f17180f.q();
                int size = listQ == null ? 0 : listQ.size();
                Object objC = null;
                for (int i6 = 0; i6 < size; i6++) {
                    n nVar = (n) listQ.get(i6);
                    if (!nVar.e() || nVar.k()) {
                        if (objC == null) {
                            objC = c(this.f17176b.get(obj));
                        }
                        nVar.i(objC);
                        nVar.j(true);
                    }
                }
                return;
            } catch (ClassCastException unused) {
                this.f17176b.getName();
                Objects.toString(obj);
                this.f17176b = null;
            }
        }
        if (this.f17176b == null) {
            Class<?> cls = obj.getClass();
            if (this.f17177c == null) {
                r(cls);
            }
            List listQ2 = this.f17180f.q();
            int size2 = listQ2 == null ? 0 : listQ2.size();
            for (int i7 = 0; i7 < size2; i7++) {
                n nVar2 = (n) listQ2.get(i7);
                if (!nVar2.e() || nVar2.k()) {
                    if (this.f17178d == null) {
                        p(cls);
                        if (this.f17178d == null) {
                            return;
                        }
                    }
                    try {
                        nVar2.i(c(this.f17178d.invoke(obj, null)));
                        nVar2.j(true);
                    } catch (IllegalAccessException e6) {
                        e6.toString();
                    } catch (InvocationTargetException e7) {
                        e7.toString();
                    }
                }
            }
        }
    }

    public String toString() {
        return this.f17175a + ": " + this.f17180f.toString();
    }

    static class a extends t {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private k f17185p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        p.a f17186q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        float f17187r;

        a(String str, float... fArr) {
            super(str);
            l(fArr);
        }

        @Override // j4.t
        void a(float f6) {
            this.f17187r = this.f17186q.D(f6);
        }

        @Override // j4.t
        Object d() {
            return Float.valueOf(this.f17187r);
        }

        @Override // j4.t
        void k(Object obj) {
            k kVar = this.f17185p;
            if (kVar != null) {
                kVar.b(obj, this.f17187r);
                return;
            }
            Property property = this.f17176b;
            if (property != null) {
                property.set(obj, Float.valueOf(this.f17187r));
                return;
            }
            if (this.f17177c != null) {
                try {
                    this.f17181g[0] = Float.valueOf(this.f17187r);
                    this.f17177c.invoke(obj, this.f17181g);
                } catch (IllegalAccessException e6) {
                    e6.toString();
                } catch (InvocationTargetException e7) {
                    e7.toString();
                }
            }
        }

        @Override // j4.t
        public void l(float... fArr) {
            super.l(fArr);
            this.f17186q = (p.a) this.f17180f;
        }

        @Override // j4.t
        public void n(Property property) {
            if (property instanceof k) {
                this.f17185p = (k) property;
            } else {
                super.n(property);
            }
        }

        @Override // j4.t
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public a clone() {
            a aVar = (a) super.clone();
            aVar.f17186q = (p.a) aVar.f17180f;
            return aVar;
        }

        a(Property property, float... fArr) {
            super(property);
            l(fArr);
            if (property instanceof k) {
                this.f17185p = (k) this.f17176b;
            }
        }
    }

    t(Property property) {
        this.f17177c = null;
        this.f17178d = null;
        this.f17180f = null;
        this.f17181g = new Object[1];
        this.f17176b = property;
        if (property != null) {
            this.f17175a = property.getName();
        }
    }
}
