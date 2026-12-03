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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile a f12695d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Object f12696e = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final Context f12699c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Set<Class<? extends V1.a<?>>> f12698b = new HashSet();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Map<Class<?>, Object> f12697a = new HashMap();

    a(Context context) {
        this.f12699c = context.getApplicationContext();
    }

    private <T> T d(Class<? extends V1.a<?>> cls, Set<Class<?>> set) {
        T t5;
        if (W1.a.c()) {
            try {
                W1.a.a(cls.getSimpleName());
            } catch (Throwable th) {
                W1.a.b();
                throw th;
            }
        }
        if (set.contains(cls)) {
            throw new IllegalStateException(String.format("Cannot initialize %s. Cycle detected.", cls.getName()));
        }
        if (this.f12697a.containsKey(cls)) {
            t5 = (T) this.f12697a.get(cls);
        } else {
            set.add(cls);
            try {
                V1.a<?> aVarNewInstance = cls.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                List<Class<? extends V1.a<?>>> listA = aVarNewInstance.a();
                if (!listA.isEmpty()) {
                    for (Class<? extends V1.a<?>> cls2 : listA) {
                        if (!this.f12697a.containsKey(cls2)) {
                            d(cls2, set);
                        }
                    }
                }
                t5 = (T) aVarNewInstance.b(this.f12699c);
                set.remove(cls);
                this.f12697a.put(cls, t5);
            } catch (Throwable th2) {
                throw new StartupException(th2);
            }
        }
        W1.a.b();
        return t5;
    }

    public static a e(Context context) {
        if (f12695d == null) {
            synchronized (f12696e) {
                try {
                    if (f12695d == null) {
                        f12695d = new a(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f12695d;
    }

    void a() {
        try {
            try {
                W1.a.a("Startup");
                b(this.f12699c.getPackageManager().getProviderInfo(new ComponentName(this.f12699c.getPackageName(), InitializationProvider.class.getName()), 128).metaData);
                W1.a.b();
            } catch (PackageManager.NameNotFoundException e5) {
                throw new StartupException(e5);
            }
        } catch (Throwable th) {
            W1.a.b();
            throw th;
        }
    }

    void b(Bundle bundle) {
        String string = this.f12699c.getString(R$string.androidx_startup);
        if (bundle != null) {
            try {
                HashSet hashSet = new HashSet();
                for (String str : bundle.keySet()) {
                    if (string.equals(bundle.getString(str, null))) {
                        Class<?> cls = Class.forName(str);
                        if (V1.a.class.isAssignableFrom(cls)) {
                            this.f12698b.add((Class<? extends V1.a<?>>) cls);
                        }
                    }
                }
                Iterator<Class<? extends V1.a<?>>> it = this.f12698b.iterator();
                while (it.hasNext()) {
                    d(it.next(), hashSet);
                }
            } catch (ClassNotFoundException e5) {
                throw new StartupException(e5);
            }
        }
    }

    <T> T c(Class<? extends V1.a<?>> cls) {
        T t5;
        synchronized (f12696e) {
            try {
                t5 = (T) this.f12697a.get(cls);
                if (t5 == null) {
                    t5 = (T) d(cls, new HashSet());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return t5;
    }

    public <T> T f(Class<? extends V1.a<T>> cls) {
        return (T) c(cls);
    }

    public boolean g(Class<? extends V1.a<?>> cls) {
        return this.f12698b.contains(cls);
    }
}
