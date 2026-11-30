package j4;

import android.annotation.SuppressLint;
import android.util.Property;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class t implements Cloneable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final Class<?>[] f16525k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final Class<?>[] f16526l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final Class<?>[] f16527m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    static final HashMap<Class<?>, HashMap<String, Method>> f16528n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final HashMap<Class<?>, HashMap<String, Method>> f16529o;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    String f16530a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Property f16531b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    Method f16532c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Method f16533d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    Class<?> f16534e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    p f16535f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final Object[] f16536g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private v f16537h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Object f16538i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private u f16539j;

    static {
        Class cls = Float.TYPE;
        Class cls2 = Double.TYPE;
        Class cls3 = Integer.TYPE;
        f16525k = new Class[]{cls, Float.class, cls2, cls3, Double.class, Integer.class};
        f16526l = new Class[]{cls3, Integer.class, cls, cls2, Float.class, Double.class};
        f16527m = new Class[]{cls2, Double.class, cls, cls3, Float.class, Integer.class};
        f16528n = new HashMap<>();
        f16529o = new HashMap<>();
    }

    t(String str) {
        this.f16532c = null;
        this.f16533d = null;
        this.f16535f = null;
        this.f16536g = new Object[1];
        this.f16530a = str;
    }

    private Object c(Object obj) {
        u uVar = this.f16539j;
        if (uVar == null) {
            return obj;
        }
        if (uVar instanceof h) {
            return ((h) uVar).c(obj);
        }
        throw new IllegalArgumentException("Converter " + this.f16539j.getClass().getName() + " must be a BidirectionalTypeConverter");
    }

    static String e(String str, String str2) {
        if (str2 == null || str2.length() == 0) {
            return str;
        }
        return str + Character.toUpperCase(str2.charAt(0)) + str2.substring(1);
    }

    private Method f(Class<?> cls, String str, Class<?> cls2) {
        Class<?>[] clsArr;
        String strE = e(str, this.f16530a);
        Method method = null;
        if (cls2 == null) {
            try {
                method = cls.getMethod(strE, null);
            } catch (NoSuchMethodException unused) {
            }
        } else {
            if (cls2.equals(Float.class)) {
                clsArr = f16525k;
            } else if (cls2.equals(Integer.class)) {
                clsArr = f16526l;
            } else {
                clsArr = cls2.equals(Double.class) ? f16527m : new Class[]{cls2};
            }
            for (Class<?> cls3 : clsArr) {
                Class<?>[] clsArr2 = {cls3};
                try {
                    try {
                        Method method2 = cls.getMethod(strE, clsArr2);
                        if (this.f16539j == null) {
                            this.f16534e = cls3;
                        }
                        return method2;
                    } catch (NoSuchMethodException unused2) {
                        method = cls.getDeclaredMethod(strE, clsArr2);
                        method.setAccessible(true);
                        if (this.f16539j == null) {
                            this.f16534e = cls3;
                        }
                        return method;
                    }
                } catch (NoSuchMethodException unused3) {
                }
            }
        }
        if (method == null) {
            e(str, this.f16530a);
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
        this.f16533d = t(cls, f16529o, "get", null);
    }

    private Method t(Class<?> cls, HashMap<Class<?>, HashMap<String, Method>> map, String str, Class<?> cls2) {
        Method methodF;
        boolean zContainsKey;
        synchronized (map) {
            try {
                HashMap<String, Method> map2 = map.get(cls);
                methodF = null;
                if (map2 != null) {
                    zContainsKey = map2.containsKey(this.f16530a);
                    if (zContainsKey) {
                        methodF = map2.get(this.f16530a);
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
                    map2.put(this.f16530a, methodF);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return methodF;
    }

    void a(float f6) {
        Object objK = this.f16535f.K(f6);
        u uVar = this.f16539j;
        if (uVar != null) {
            objK = uVar.a(objK);
        }
        this.f16538i = objK;
    }

    @Override // 
    @SuppressLint({"NoClone"})
    /* JADX INFO: renamed from: b */
    public t clone() {
        try {
            t tVar = (t) super.clone();
            tVar.f16530a = this.f16530a;
            tVar.f16531b = this.f16531b;
            tVar.f16535f = this.f16535f.m67clone();
            tVar.f16537h = this.f16537h;
            return tVar;
        } catch (CloneNotSupportedException unused) {
            return null;
        }
    }

    Object d() {
        return this.f16538i;
    }

    public String g() {
        return this.f16530a;
    }

    void h() {
        v vVarB;
        if (this.f16537h == null) {
            Class<?> cls = this.f16534e;
            if (cls == Integer.class) {
                vVarB = l.b();
            } else {
                vVarB = cls == Float.class ? i.b() : null;
            }
            this.f16537h = vVarB;
        }
        v vVar = this.f16537h;
        if (vVar != null) {
            this.f16535f.U1(vVar);
        }
    }

    void k(Object obj) {
        Property property = this.f16531b;
        if (property != null) {
            property.set(obj, d());
        }
        if (this.f16532c != null) {
            try {
                this.f16536g[0] = d();
                this.f16532c.invoke(obj, this.f16536g);
            } catch (IllegalAccessException e6) {
                e6.toString();
            } catch (InvocationTargetException e7) {
                e7.toString();
            }
        }
    }

    public void m(float... fArr) {
        this.f16534e = Float.TYPE;
        this.f16535f = o.a(fArr);
    }

    public void n(Property property) {
        this.f16531b = property;
    }

    public void o(String str) {
        this.f16530a = str;
    }

    void r(Class<?> cls) {
        u uVar = this.f16539j;
        this.f16532c = t(cls, f16528n, "set", uVar == null ? this.f16534e : uVar.b());
    }

    void s(Object obj) {
        if (this.f16531b != null) {
            try {
                List listQ = this.f16535f.q();
                int size = listQ == null ? 0 : listQ.size();
                Object objC = null;
                for (int i6 = 0; i6 < size; i6++) {
                    n nVar = (n) listQ.get(i6);
                    if (!nVar.e() || nVar.k()) {
                        if (objC == null) {
                            objC = c(this.f16531b.get(obj));
                        }
                        nVar.i(objC);
                        nVar.j(true);
                    }
                }
                return;
            } catch (ClassCastException unused) {
                this.f16531b.getName();
                Objects.toString(obj);
                this.f16531b = null;
            }
        }
        if (this.f16531b == null) {
            Class<?> cls = obj.getClass();
            if (this.f16532c == null) {
                r(cls);
            }
            List listQ2 = this.f16535f.q();
            int size2 = listQ2 == null ? 0 : listQ2.size();
            for (int i7 = 0; i7 < size2; i7++) {
                n nVar2 = (n) listQ2.get(i7);
                if (!nVar2.e() || nVar2.k()) {
                    if (this.f16533d == null) {
                        p(cls);
                        if (this.f16533d == null) {
                            return;
                        }
                    }
                    try {
                        nVar2.i(c(this.f16533d.invoke(obj, null)));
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
        return this.f16530a + ": " + this.f16535f.toString();
    }

    static class a extends t {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private k f16540p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        p.a f16541q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        float f16542r;

        a(String str, float... fArr) {
            super(str);
            m(fArr);
        }

        @Override // j4.t
        void a(float f6) {
            this.f16542r = this.f16541q.H(f6);
        }

        @Override // j4.t
        Object d() {
            return Float.valueOf(this.f16542r);
        }

        @Override // j4.t
        void k(Object obj) {
            k kVar = this.f16540p;
            if (kVar != null) {
                kVar.b(obj, this.f16542r);
                return;
            }
            Property property = this.f16531b;
            if (property != null) {
                property.set(obj, Float.valueOf(this.f16542r));
                return;
            }
            if (this.f16532c != null) {
                try {
                    this.f16536g[0] = Float.valueOf(this.f16542r);
                    this.f16532c.invoke(obj, this.f16536g);
                } catch (IllegalAccessException e6) {
                    e6.toString();
                } catch (InvocationTargetException e7) {
                    e7.toString();
                }
            }
        }

        @Override // j4.t
        public void m(float... fArr) {
            super.m(fArr);
            this.f16541q = (p.a) this.f16535f;
        }

        @Override // j4.t
        public void n(Property property) {
            if (property instanceof k) {
                this.f16540p = (k) property;
            } else {
                super.n(property);
            }
        }

        @Override // j4.t
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public a clone() {
            a aVar = (a) super.clone();
            aVar.f16541q = (p.a) aVar.f16535f;
            return aVar;
        }

        a(Property property, float... fArr) {
            super(property);
            m(fArr);
            if (property instanceof k) {
                this.f16540p = (k) this.f16531b;
            }
        }
    }

    t(Property property) {
        this.f16532c = null;
        this.f16533d = null;
        this.f16535f = null;
        this.f16536g = new Object[1];
        this.f16531b = property;
        if (property != null) {
            this.f16530a = property.getName();
        }
    }
}
