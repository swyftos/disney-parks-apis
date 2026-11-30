package androidx.startup;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import com.baidu.platform.comapi.bmsdk.animation.BmTrackAnimation;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import o9.b;
import o9.c;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class a {
    private static volatile a d;
    private static final Object e = new Object();
    final Context c;
    final Set<Class<? extends o9.a<?>>> b = new HashSet();
    final Map<Class<?>, Object> a = new HashMap();

    a(Context context) {
        this.c = context.getApplicationContext();
    }

    private <T> T d(Class<? extends o9.a<?>> cls, Set<Class<?>> set) {
        T t;
        if (q9.a.e()) {
            try {
                q9.a.b(cls.getSimpleName());
            } catch (Throwable th2) {
                q9.a.d();
                throw th2;
            }
        }
        if (set.contains(cls)) {
            throw new IllegalStateException(String.format("Cannot initialize %s. Cycle detected.", cls.getName()));
        }
        if (this.a.containsKey(cls)) {
            t = (T) this.a.get(cls);
        } else {
            set.add(cls);
            try {
                o9.a<?> aVarNewInstance = cls.getDeclaredConstructor(null).newInstance(null);
                List<Class<? extends o9.a<?>>> listDependencies = aVarNewInstance.dependencies();
                if (!listDependencies.isEmpty()) {
                    for (Class<? extends o9.a<?>> cls2 : listDependencies) {
                        if (!this.a.containsKey(cls2)) {
                            d(cls2, set);
                        }
                    }
                }
                t = (T) aVarNewInstance.create(this.c);
                set.remove(cls);
                this.a.put(cls, t);
            } catch (Throwable th3) {
                throw new c(th3);
            }
        }
        q9.a.d();
        return t;
    }

    public static a e(Context context) {
        if (d == null) {
            synchronized (e) {
                try {
                    if (d == null) {
                        d = new a(context);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return d;
    }

    void a(Bundle bundle) {
        String string = this.c.getString(b.a);
        if (bundle != null) {
            try {
                HashSet hashSet = new HashSet();
                for (String str : bundle.keySet()) {
                    if (string.equals(bundle.getString(str, null))) {
                        Class<?> cls = Class.forName(str);
                        if (o9.a.class.isAssignableFrom(cls)) {
                            this.b.add((Class<? extends o9.a<?>>) cls);
                        }
                    }
                }
                Iterator<Class<? extends o9.a<?>>> it = this.b.iterator();
                while (it.hasNext()) {
                    d(it.next(), hashSet);
                }
            } catch (ClassNotFoundException e2) {
                throw new c(e2);
            }
        }
    }

    void b(Class<? extends InitializationProvider> cls) {
        try {
            try {
                q9.a.b("Startup");
                a(this.c.getPackageManager().getProviderInfo(new ComponentName(this.c, cls), BmTrackAnimation.TRACK_MOVE_FORWARD).metaData);
                q9.a.d();
            } catch (PackageManager.NameNotFoundException e2) {
                throw new c(e2);
            }
        } catch (Throwable th2) {
            q9.a.d();
            throw th2;
        }
    }

    <T> T c(Class<? extends o9.a<?>> cls) {
        T t;
        synchronized (e) {
            try {
                t = (T) this.a.get(cls);
                if (t == null) {
                    t = (T) d(cls, new HashSet());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return t;
    }

    public <T> T f(Class<? extends o9.a<T>> cls) {
        return (T) c(cls);
    }

    public boolean g(Class<? extends o9.a<?>> cls) {
        return this.b.contains(cls);
    }
}
