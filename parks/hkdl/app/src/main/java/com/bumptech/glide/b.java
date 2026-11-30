package com.bumptech.glide;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.util.Log;
import android.view.View;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Instrumented
public class b implements ComponentCallbacks2 {
    private static volatile b k;
    private static volatile boolean l;
    private final wg.k a;
    private final xg.d b;
    private final yg.h c;
    private final d d;
    private final xg.b e;
    private final jh.o f;
    private final jh.c g;
    private final a i;
    private final List<o> h = new ArrayList();
    private h j = h.NORMAL;

    public interface a {
        com.bumptech.glide.request.g build();
    }

    b(Context context, wg.k kVar, yg.h hVar, xg.d dVar, xg.b bVar, jh.o oVar, jh.c cVar, int i, a aVar, Map<Class<?>, p<?, ?>> map, List<com.bumptech.glide.request.f<Object>> list, List<kh.b> list2, kh.a aVar2, e eVar) {
        this.a = kVar;
        this.b = dVar;
        this.e = bVar;
        this.c = hVar;
        this.f = oVar;
        this.g = cVar;
        this.i = aVar;
        this.d = new d(context, bVar, m.d(this, list2, aVar2), new mh.g(), aVar, map, list, kVar, eVar, i);
    }

    static void a(Context context, GeneratedAppGlideModule generatedAppGlideModule) {
        if (l) {
            throw new IllegalStateException("Glide has been called recursively, this is probably an internal library error!");
        }
        l = true;
        try {
            m(context, generatedAppGlideModule);
        } finally {
            l = false;
        }
    }

    public static b c(Context context) {
        if (k == null) {
            GeneratedAppGlideModule generatedAppGlideModuleD = d(context.getApplicationContext());
            synchronized (b.class) {
                try {
                    if (k == null) {
                        a(context, generatedAppGlideModuleD);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return k;
    }

    private static GeneratedAppGlideModule d(Context context) {
        try {
            return (GeneratedAppGlideModule) Class.forName("com.bumptech.glide.GeneratedAppGlideModuleImpl").getDeclaredConstructor(Context.class).newInstance(context.getApplicationContext());
        } catch (ClassNotFoundException unused) {
            if (!Log.isLoggable("Glide", 5)) {
                return null;
            }
            LogInstrumentation.w("Glide", "Failed to find GeneratedAppGlideModule. You should include an annotationProcessor compile dependency on com.github.bumptech.glide:compiler in your application and a @GlideModule annotated AppGlideModule implementation or LibraryGlideModules will be silently ignored");
            return null;
        } catch (IllegalAccessException e) {
            q(e);
            return null;
        } catch (InstantiationException e2) {
            q(e2);
            return null;
        } catch (NoSuchMethodException e3) {
            q(e3);
            return null;
        } catch (InvocationTargetException e4) {
            q(e4);
            return null;
        }
    }

    private static jh.o l(Context context) {
        ph.k.f(context, "You cannot start a load on a not yet attached View or a Fragment where getActivity() returns null (which usually occurs when getActivity() is called before the Fragment is attached or after the Fragment is destroyed).");
        return c(context).k();
    }

    private static void m(Context context, GeneratedAppGlideModule generatedAppGlideModule) {
        n(context, new c(), generatedAppGlideModule);
    }

    private static void n(Context context, c cVar, GeneratedAppGlideModule generatedAppGlideModule) {
        Context applicationContext = context.getApplicationContext();
        List<kh.b> listB = Collections.EMPTY_LIST;
        if (generatedAppGlideModule == null || generatedAppGlideModule.c()) {
            listB = new kh.d(applicationContext).b();
        }
        if (generatedAppGlideModule != null && !generatedAppGlideModule.d().isEmpty()) {
            Set<Class<?>> setD = generatedAppGlideModule.d();
            Iterator<kh.b> it = listB.iterator();
            while (it.hasNext()) {
                kh.b next = it.next();
                if (setD.contains(next.getClass())) {
                    if (Log.isLoggable("Glide", 3)) {
                        LogInstrumentation.d("Glide", "AppGlideModule excludes manifest GlideModule: " + next);
                    }
                    it.remove();
                }
            }
        }
        if (Log.isLoggable("Glide", 3)) {
            Iterator<kh.b> it2 = listB.iterator();
            while (it2.hasNext()) {
                LogInstrumentation.d("Glide", "Discovered GlideModule from manifest: " + it2.next().getClass());
            }
        }
        cVar.b(generatedAppGlideModule != null ? generatedAppGlideModule.e() : null);
        Iterator<kh.b> it3 = listB.iterator();
        while (it3.hasNext()) {
            it3.next().a(applicationContext, cVar);
        }
        if (generatedAppGlideModule != null) {
            generatedAppGlideModule.b(applicationContext, cVar);
        }
        b bVarA = cVar.a(applicationContext, listB, generatedAppGlideModule);
        applicationContext.registerComponentCallbacks(bVarA);
        k = bVarA;
    }

    private static void q(Exception exc) {
        throw new IllegalStateException("GeneratedAppGlideModuleImpl is implemented incorrectly. If you've manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation.", exc);
    }

    public static o t(Context context) {
        return l(context).f(context);
    }

    public static o u(View view) {
        return l(view.getContext()).g(view);
    }

    public void b() {
        ph.l.a();
        this.c.b();
        this.b.b();
        this.e.b();
    }

    public xg.b e() {
        return this.e;
    }

    public xg.d f() {
        return this.b;
    }

    jh.c g() {
        return this.g;
    }

    public Context h() {
        return this.d.getBaseContext();
    }

    d i() {
        return this.d;
    }

    public l j() {
        return this.d.i();
    }

    public jh.o k() {
        return this.f;
    }

    void o(o oVar) {
        synchronized (this.h) {
            try {
                if (this.h.contains(oVar)) {
                    throw new IllegalStateException("Cannot register already registered manager");
                }
                this.h.add(oVar);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
        b();
    }

    @Override // android.content.ComponentCallbacks2
    public void onTrimMemory(int i) {
        r(i);
    }

    boolean p(mh.i<?> iVar) {
        synchronized (this.h) {
            try {
                Iterator<o> it = this.h.iterator();
                while (it.hasNext()) {
                    if (it.next().u(iVar)) {
                        return true;
                    }
                }
                return false;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void r(int i) {
        ph.l.a();
        synchronized (this.h) {
            try {
                Iterator<o> it = this.h.iterator();
                while (it.hasNext()) {
                    it.next().onTrimMemory(i);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.c.a(i);
        this.b.a(i);
        this.e.a(i);
    }

    void s(o oVar) {
        synchronized (this.h) {
            try {
                if (!this.h.contains(oVar)) {
                    throw new IllegalStateException("Cannot unregister not yet registered manager");
                }
                this.h.remove(oVar);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
