package f4;

import android.annotation.SuppressLint;
import android.util.Property;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class t implements Cloneable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final Class<?>[] f12482k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final Class<?>[] f12483l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final Class<?>[] f12484m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    static final HashMap<Class<?>, HashMap<String, Method>> f12485n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final HashMap<Class<?>, HashMap<String, Method>> f12486o;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    String f12487a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Property f12488b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    Method f12489c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Method f12490d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    Class<?> f12491e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    p f12492f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final Object[] f12493g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private v f12494h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Object f12495i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private u f12496j;

    static {
        Class cls = Float.TYPE;
        Class cls2 = Double.TYPE;
        Class cls3 = Integer.TYPE;
        f12482k = new Class[]{cls, Float.class, cls2, cls3, Double.class, Integer.class};
        f12483l = new Class[]{cls3, Integer.class, cls, cls2, Float.class, Double.class};
        f12484m = new Class[]{cls2, Double.class, cls, cls3, Float.class, Integer.class};
        f12485n = new HashMap<>();
        f12486o = new HashMap<>();
    }

    t(String str) {
        this.f12489c = null;
        this.f12490d = null;
        this.f12492f = null;
        this.f12493g = new Object[1];
        this.f12487a = str;
    }

    private Object c(Object obj) {
        u uVar = this.f12496j;
        if (uVar == null) {
            return obj;
        }
        if (uVar instanceof h) {
            return ((h) uVar).c(obj);
        }
        throw new IllegalArgumentException("Converter " + this.f12496j.getClass().getName() + " must be a BidirectionalTypeConverter");
    }

    static String e(String str, String str2) {
        if (str2 == null || str2.length() == 0) {
            return str;
        }
        return str + Character.toUpperCase(str2.charAt(0)) + str2.substring(1);
    }

    private Method g(Class<?> cls, String str, Class<?> cls2) {
        Class<?>[] clsArr;
        String strE = e(str, this.f12487a);
        Method method = null;
        if (cls2 == null) {
            try {
                method = cls.getMethod(strE, null);
            } catch (NoSuchMethodException unused) {
            }
        } else {
            if (cls2.equals(Float.class)) {
                clsArr = f12482k;
            } else if (cls2.equals(Integer.class)) {
                clsArr = f12483l;
            } else {
                clsArr = cls2.equals(Double.class) ? f12484m : new Class[]{cls2};
            }
            for (Class<?> cls3 : clsArr) {
                Class<?>[] clsArr2 = {cls3};
                try {
                    try {
                        Method method2 = cls.getMethod(strE, clsArr2);
                        if (this.f12496j == null) {
                            this.f12491e = cls3;
                        }
                        return method2;
                    } catch (NoSuchMethodException unused2) {
                        method = cls.getDeclaredMethod(strE, clsArr2);
                        method.setAccessible(true);
                        if (this.f12496j == null) {
                            this.f12491e = cls3;
                        }
                        return method;
                    }
                } catch (NoSuchMethodException unused3) {
                }
            }
        }
        if (method == null) {
            e(str, this.f12487a);
            Objects.toString(cls2);
            Objects.toString(cls);
        }
        return method;
    }

    public static t k(Property<?, Float> property, float... fArr) {
        return new a(property, fArr);
    }

    public static t l(String str, float... fArr) {
        return new a(str, fArr);
    }

    private void r(Class<?> cls) {
        this.f12490d = u(cls, f12486o, "get", null);
    }

    private Method u(Class<?> cls, HashMap<Class<?>, HashMap<String, Method>> map, String str, Class<?> cls2) {
        Method methodG;
        boolean zContainsKey;
        synchronized (map) {
            try {
                HashMap<String, Method> map2 = map.get(cls);
                methodG = null;
                if (map2 != null) {
                    zContainsKey = map2.containsKey(this.f12487a);
                    if (zContainsKey) {
                        methodG = map2.get(this.f12487a);
                    }
                } else {
                    zContainsKey = false;
                }
                if (!zContainsKey) {
                    methodG = g(cls, str, cls2);
                    if (map2 == null) {
                        map2 = new HashMap<>();
                        map.put(cls, map2);
                    }
                    map2.put(this.f12487a, methodG);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return methodG;
    }

    void a(float f6) {
        Object objF = this.f12492f.F(f6);
        u uVar = this.f12496j;
        if (uVar != null) {
            objF = uVar.a(objF);
        }
        this.f12495i = objF;
    }

    @Override // 
    @SuppressLint({"NoClone"})
    /* JADX INFO: renamed from: b */
    public t clone() {
        try {
            t tVar = (t) super.clone();
            tVar.f12487a = this.f12487a;
            tVar.f12488b = this.f12488b;
            tVar.f12492f = this.f12492f.m60clone();
            tVar.f12494h = this.f12494h;
            return tVar;
        } catch (CloneNotSupportedException unused) {
            return null;
        }
    }

    Object d() {
        return this.f12495i;
    }

    public String h() {
        return this.f12487a;
    }

    void j() {
        v vVarB;
        if (this.f12494h == null) {
            Class<?> cls = this.f12491e;
            if (cls == Integer.class) {
                vVarB = l.b();
            } else {
                vVarB = cls == Float.class ? i.b() : null;
            }
            this.f12494h = vVarB;
        }
        v vVar = this.f12494h;
        if (vVar != null) {
            this.f12492f.W(vVar);
        }
    }

    void m(Object obj) {
        Property property = this.f12488b;
        if (property != null) {
            property.set(obj, d());
        }
        if (this.f12489c != null) {
            try {
                this.f12493g[0] = d();
                this.f12489c.invoke(obj, this.f12493g);
            } catch (IllegalAccessException e7) {
                e7.toString();
            } catch (InvocationTargetException e8) {
                e8.toString();
            }
        }
    }

    public void n(float... fArr) {
        this.f12491e = Float.TYPE;
        this.f12492f = o.a(fArr);
    }

    public void o(Property property) {
        this.f12488b = property;
    }

    public void p(String str) {
        this.f12487a = str;
    }

    void s(Class<?> cls) {
        u uVar = this.f12496j;
        this.f12489c = u(cls, f12485n, "set", uVar == null ? this.f12491e : uVar.b());
    }

    void t(Object obj) {
        if (this.f12488b != null) {
            try {
                List listI = this.f12492f.i();
                int size = listI == null ? 0 : listI.size();
                Object objC = null;
                for (int i6 = 0; i6 < size; i6++) {
                    n nVar = (n) listI.get(i6);
                    if (!nVar.e() || nVar.m()) {
                        if (objC == null) {
                            objC = c(this.f12488b.get(obj));
                        }
                        nVar.k(objC);
                        nVar.l(true);
                    }
                }
                return;
            } catch (ClassCastException unused) {
                this.f12488b.getName();
                Objects.toString(obj);
                this.f12488b = null;
            }
        }
        if (this.f12488b == null) {
            Class<?> cls = obj.getClass();
            if (this.f12489c == null) {
                s(cls);
            }
            List listI2 = this.f12492f.i();
            int size2 = listI2 == null ? 0 : listI2.size();
            for (int i7 = 0; i7 < size2; i7++) {
                n nVar2 = (n) listI2.get(i7);
                if (!nVar2.e() || nVar2.m()) {
                    if (this.f12490d == null) {
                        r(cls);
                        if (this.f12490d == null) {
                            return;
                        }
                    }
                    try {
                        nVar2.k(c(this.f12490d.invoke(obj, null)));
                        nVar2.l(true);
                    } catch (IllegalAccessException e7) {
                        e7.toString();
                    } catch (InvocationTargetException e8) {
                        e8.toString();
                    }
                }
            }
        }
    }

    public String toString() {
        return this.f12487a + ": " + this.f12492f.toString();
    }

    static class a extends t {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private k f12497p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        p.a f12498q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        float f12499r;

        a(String str, float... fArr) {
            super(str);
            n(fArr);
        }

        @Override // f4.t
        void a(float f6) {
            this.f12499r = this.f12498q.B(f6);
        }

        @Override // f4.t
        Object d() {
            return Float.valueOf(this.f12499r);
        }

        @Override // f4.t
        void m(Object obj) {
            k kVar = this.f12497p;
            if (kVar != null) {
                kVar.b(obj, this.f12499r);
                return;
            }
            Property property = this.f12488b;
            if (property != null) {
                property.set(obj, Float.valueOf(this.f12499r));
                return;
            }
            if (this.f12489c != null) {
                try {
                    this.f12493g[0] = Float.valueOf(this.f12499r);
                    this.f12489c.invoke(obj, this.f12493g);
                } catch (IllegalAccessException e7) {
                    e7.toString();
                } catch (InvocationTargetException e8) {
                    e8.toString();
                }
            }
        }

        @Override // f4.t
        public void n(float... fArr) {
            super.n(fArr);
            this.f12498q = (p.a) this.f12492f;
        }

        @Override // f4.t
        public void o(Property property) {
            if (property instanceof k) {
                this.f12497p = (k) property;
            } else {
                super.o(property);
            }
        }

        @Override // f4.t
        /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public a clone() {
            a aVar = (a) super.clone();
            aVar.f12498q = (p.a) aVar.f12492f;
            return aVar;
        }

        a(Property property, float... fArr) {
            super(property);
            n(fArr);
            if (property instanceof k) {
                this.f12497p = (k) this.f12488b;
            }
        }
    }

    t(Property property) {
        this.f12489c = null;
        this.f12490d = null;
        this.f12492f = null;
        this.f12493g = new Object[1];
        this.f12488b = property;
        if (property != null) {
            this.f12487a = property.getName();
        }
    }
}
