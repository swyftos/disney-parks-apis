package fc;

import java.util.Map;
import java.util.Properties;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: RxJavaPlugins.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public class d {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final d f33438f = new d();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static final fc.a f33439g = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicReference<fc.a> f33440a = new AtomicReference<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AtomicReference<b> f33441b = new AtomicReference<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final AtomicReference<Object> f33442c = new AtomicReference<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final AtomicReference<Object> f33443d = new AtomicReference<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final AtomicReference<e> f33444e = new AtomicReference<>();

    /* JADX INFO: compiled from: RxJavaPlugins.java */
    static class a extends fc.a {
        a() {
        }
    }

    d() {
    }

    public static d b() {
        return f33438f;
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
        } catch (ClassNotFoundException e10) {
            throw new RuntimeException(simpleName + " implementation class not found: " + property, e10);
        } catch (IllegalAccessException e11) {
            throw new RuntimeException(simpleName + " implementation not able to be accessed: " + property, e11);
        } catch (InstantiationException e12) {
            throw new RuntimeException(simpleName + " implementation not able to be instantiated: " + property, e12);
        }
    }

    public fc.a a() {
        if (this.f33440a.get() == null) {
            Object objD = d(fc.a.class, System.getProperties());
            if (objD == null) {
                O.d.a(this.f33440a, null, f33439g);
            } else {
                O.d.a(this.f33440a, null, (fc.a) objD);
            }
        }
        return this.f33440a.get();
    }

    public b c() {
        if (this.f33441b.get() == null) {
            Object objD = d(b.class, System.getProperties());
            if (objD == null) {
                O.d.a(this.f33441b, null, c.f());
            } else {
                O.d.a(this.f33441b, null, (b) objD);
            }
        }
        return this.f33441b.get();
    }

    public e e() {
        if (this.f33444e.get() == null) {
            Object objD = d(e.class, System.getProperties());
            if (objD == null) {
                O.d.a(this.f33444e, null, e.h());
            } else {
                O.d.a(this.f33444e, null, (e) objD);
            }
        }
        return this.f33444e.get();
    }
}
