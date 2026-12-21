package androidx.startup;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: AppInitializer.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile a f22047d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Object f22048e = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final Context f22051c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Set<Class<? extends U1.a<?>>> f22050b = new HashSet();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Map<Class<?>, Object> f22049a = new HashMap();

    a(Context context) {
        this.f22051c = context.getApplicationContext();
    }

    private <T> T d(Class<? extends U1.a<?>> cls, Set<Class<?>> set) {
        T t10;
        if (V1.a.c()) {
            try {
                V1.a.a(cls.getSimpleName());
            } catch (Throwable th) {
                V1.a.b();
                throw th;
            }
        }
        if (set.contains(cls)) {
            throw new IllegalStateException(String.format("Cannot initialize %s. Cycle detected.", cls.getName()));
        }
        if (this.f22049a.containsKey(cls)) {
            t10 = (T) this.f22049a.get(cls);
        } else {
            set.add(cls);
            try {
                U1.a<?> aVarNewInstance = cls.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                List<Class<? extends U1.a<?>>> listA = aVarNewInstance.a();
                if (!listA.isEmpty()) {
                    for (Class<? extends U1.a<?>> cls2 : listA) {
                        if (!this.f22049a.containsKey(cls2)) {
                            d(cls2, set);
                        }
                    }
                }
                t10 = (T) aVarNewInstance.b(this.f22051c);
                set.remove(cls);
                this.f22049a.put(cls, t10);
            } catch (Throwable th2) {
                throw new StartupException(th2);
            }
        }
        V1.a.b();
        return t10;
    }

    public static a e(Context context) {
        if (f22047d == null) {
            synchronized (f22048e) {
                try {
                    if (f22047d == null) {
                        f22047d = new a(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f22047d;
    }

    void a() {
        try {
            try {
                V1.a.a("Startup");
                b(this.f22051c.getPackageManager().getProviderInfo(new ComponentName(this.f22051c.getPackageName(), InitializationProvider.class.getName()), 128).metaData);
                V1.a.b();
            } catch (PackageManager.NameNotFoundException e10) {
                throw new StartupException(e10);
            }
        } catch (Throwable th) {
            V1.a.b();
            throw th;
        }
    }

    void b(Bundle bundle) {
        String string = this.f22051c.getString(R$string.androidx_startup);
        if (bundle != null) {
            try {
                HashSet hashSet = new HashSet();
                for (String str : bundle.keySet()) {
                    if (string.equals(bundle.getString(str, null))) {
                        Class<?> cls = Class.forName(str);
                        if (U1.a.class.isAssignableFrom(cls)) {
                            this.f22050b.add((Class<? extends U1.a<?>>) cls);
                        }
                    }
                }
                Iterator<Class<? extends U1.a<?>>> it = this.f22050b.iterator();
                while (it.hasNext()) {
                    d(it.next(), hashSet);
                }
            } catch (ClassNotFoundException e10) {
                throw new StartupException(e10);
            }
        }
    }

    <T> T c(Class<? extends U1.a<?>> cls) {
        T t10;
        synchronized (f22048e) {
            try {
                t10 = (T) this.f22049a.get(cls);
                if (t10 == null) {
                    t10 = (T) d(cls, new HashSet());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return t10;
    }

    public <T> T f(Class<? extends U1.a<T>> cls) {
        return (T) c(cls);
    }

    public boolean g(Class<? extends U1.a<?>> cls) {
        return this.f22050b.contains(cls);
    }
}
