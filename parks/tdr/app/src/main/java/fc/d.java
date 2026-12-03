package fc;

import java.util.Map;
import java.util.Properties;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: RxJavaPlugins.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public class d {
    private static final d f = new d();
    static final fc.a g = new a();
    private final AtomicReference<fc.a> a = new AtomicReference<>();
    private final AtomicReference<b> b = new AtomicReference<>();
    private final AtomicReference<Object> c = new AtomicReference<>();
    private final AtomicReference<Object> d = new AtomicReference<>();
    private final AtomicReference<e> e = new AtomicReference<>();

    /* JADX INFO: compiled from: RxJavaPlugins.java */
    static class a extends fc.a {
        a() {
        }
    }

    d() {
    }

    public static d b() {
        return f;
    }

    static Object d(Class<?> cls, Properties properties) {
        Properties properties2 = (Properties) properties.clone();
        String simpleName = cls.getSimpleName();
        String property = properties2.getProperty("rxjava.plugin." + simpleName + ".implementation");
        if (property == null) {
            for (Map.Entry entry : properties2.entrySet()) {
                String string = entry.getKey().toString();
                if (string.startsWith("rxjava.plugin.") && string.endsWith(".class") && simpleName.equals(entry.getValue().toString())) {
                    String str = "rxjava.plugin." + string.substring(0, string.length() - 6).substring(14) + ".impl";
                    String property2 = properties2.getProperty(str);
                    if (property2 != null) {
                        property = property2;
                        break;
                    }
                    throw new RuntimeException("Implementing class declaration for " + simpleName + " missing: " + str);
                }
            }
        }
        if (property == null) {
            return null;
        }
        try {
            return Class.forName(property).asSubclass(cls).newInstance();
        } catch (ClassCastException unused) {
            throw new RuntimeException(simpleName + " implementation is not an instance of " + simpleName + ": " + property);
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(simpleName + " implementation class not found: " + property, e);
        } catch (IllegalAccessException e2) {
            throw new RuntimeException(simpleName + " implementation not able to be accessed: " + property, e2);
        } catch (InstantiationException e3) {
            throw new RuntimeException(simpleName + " implementation not able to be instantiated: " + property, e3);
        }
    }

    public fc.a a() {
        if (this.a.get() == null) {
            Object objD = d(fc.a.class, System.getProperties());
            if (objD == null) {
                O.d.a(this.a, (Object) null, g);
            } else {
                O.d.a(this.a, (Object) null, (fc.a) objD);
            }
        }
        return this.a.get();
    }

    public b c() {
        if (this.b.get() == null) {
            Object objD = d(b.class, System.getProperties());
            if (objD == null) {
                O.d.a(this.b, (Object) null, c.f());
            } else {
                O.d.a(this.b, (Object) null, (b) objD);
            }
        }
        return this.b.get();
    }

    public e e() {
        if (this.e.get() == null) {
            Object objD = d(e.class, System.getProperties());
            if (objD == null) {
                O.d.a(this.e, (Object) null, e.h());
            } else {
                O.d.a(this.e, (Object) null, (e) objD);
            }
        }
        return this.e.get();
    }
}
