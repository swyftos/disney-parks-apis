package com.bumptech.glide;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.util.Log;
import com.bumptech.glide.manager.n;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: Glide.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class c implements ComponentCallbacks2 {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static volatile c f25008k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static volatile boolean f25009l;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.bumptech.glide.load.engine.j f25010a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p330z3.d f25011b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final A3.h f25012c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final e f25013d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final p330z3.b f25014e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final n f25015f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final com.bumptech.glide.manager.c f25016g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final a f25018i;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final List<k> f25017h = new ArrayList();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private g f25019j = g.NORMAL;

    /* JADX INFO: compiled from: Glide.java */
    public interface a {
        M3.i build();
    }

    c(Context context, com.bumptech.glide.load.engine.j jVar, A3.h hVar, p330z3.d dVar, p330z3.b bVar, n nVar, com.bumptech.glide.manager.c cVar, int i10, a aVar, Map<Class<?>, l<?, ?>> map, List<M3.h<Object>> list, List<K3.b> list2, K3.a aVar2, f fVar) {
        this.f25010a = jVar;
        this.f25011b = dVar;
        this.f25014e = bVar;
        this.f25012c = hVar;
        this.f25015f = nVar;
        this.f25016g = cVar;
        this.f25018i = aVar;
        this.f25013d = new e(context, bVar, i.d(this, list2, aVar2), new N3.f(), aVar, map, list, jVar, fVar, i10);
    }

    static void a(Context context, GeneratedAppGlideModule generatedAppGlideModule) {
        if (f25009l) {
            throw new IllegalStateException("Glide has been called recursively, this is probably an internal library error!");
        }
        f25009l = true;
        try {
            n(context, generatedAppGlideModule);
        } finally {
            f25009l = false;
        }
    }

    public static c d(Context context) {
        if (f25008k == null) {
            GeneratedAppGlideModule generatedAppGlideModuleE = e(context.getApplicationContext());
            synchronized (c.class) {
                try {
                    if (f25008k == null) {
                        a(context, generatedAppGlideModuleE);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f25008k;
    }

    private static GeneratedAppGlideModule e(Context context) {
        try {
            return (GeneratedAppGlideModule) GeneratedAppGlideModuleImpl.class.getDeclaredConstructor(Context.class).newInstance(context.getApplicationContext());
        } catch (ClassNotFoundException unused) {
            if (!Log.isLoggable("Glide", 5)) {
                return null;
            }
            Log.w("Glide", "Failed to find GeneratedAppGlideModule. You should include an annotationProcessor compile dependency on com.github.bumptech.glide:compiler in your application and a @GlideModule annotated AppGlideModule implementation or LibraryGlideModules will be silently ignored");
            return null;
        } catch (IllegalAccessException e10) {
            r(e10);
            return null;
        } catch (InstantiationException e11) {
            r(e11);
            return null;
        } catch (NoSuchMethodException e12) {
            r(e12);
            return null;
        } catch (InvocationTargetException e13) {
            r(e13);
            return null;
        }
    }

    private static n m(Context context) {
        Q3.k.e(context, "You cannot start a load on a not yet attached View or a Fragment where getActivity() returns null (which usually occurs when getActivity() is called before the Fragment is attached or after the Fragment is destroyed).");
        return d(context).l();
    }

    private static void n(Context context, GeneratedAppGlideModule generatedAppGlideModule) {
        o(context, new d(), generatedAppGlideModule);
    }

    private static void o(Context context, d dVar, GeneratedAppGlideModule generatedAppGlideModule) {
        Context applicationContext = context.getApplicationContext();
        List<K3.b> listB = Collections.EMPTY_LIST;
        if (generatedAppGlideModule == null || generatedAppGlideModule.c()) {
            listB = new K3.d(applicationContext).b();
        }
        if (generatedAppGlideModule != null && !generatedAppGlideModule.d().isEmpty()) {
            Set<Class<?>> setD = generatedAppGlideModule.d();
            Iterator<K3.b> it = listB.iterator();
            while (it.hasNext()) {
                K3.b next = it.next();
                if (setD.contains(next.getClass())) {
                    if (Log.isLoggable("Glide", 3)) {
                        Log.d("Glide", "AppGlideModule excludes manifest GlideModule: " + next);
                    }
                    it.remove();
                }
            }
        }
        if (Log.isLoggable("Glide", 3)) {
            Iterator<K3.b> it2 = listB.iterator();
            while (it2.hasNext()) {
                Log.d("Glide", "Discovered GlideModule from manifest: " + it2.next().getClass());
            }
        }
        dVar.c(generatedAppGlideModule != null ? generatedAppGlideModule.e() : null);
        Iterator<K3.b> it3 = listB.iterator();
        while (it3.hasNext()) {
            it3.next().a(applicationContext, dVar);
        }
        if (generatedAppGlideModule != null) {
            generatedAppGlideModule.b(applicationContext, dVar);
        }
        c cVarA = dVar.a(applicationContext, listB, generatedAppGlideModule);
        applicationContext.registerComponentCallbacks(cVarA);
        f25008k = cVarA;
    }

    private static void r(Exception exc) {
        throw new IllegalStateException("GeneratedAppGlideModuleImpl is implemented incorrectly. If you've manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation.", exc);
    }

    public static k u(Context context) {
        return m(context).d(context);
    }

    public void b() {
        Q3.l.a();
        this.f25010a.e();
    }

    public void c() {
        Q3.l.b();
        this.f25012c.b();
        this.f25011b.b();
        this.f25014e.b();
    }

    public p330z3.b f() {
        return this.f25014e;
    }

    public p330z3.d g() {
        return this.f25011b;
    }

    com.bumptech.glide.manager.c h() {
        return this.f25016g;
    }

    public Context i() {
        return this.f25013d.getBaseContext();
    }

    e j() {
        return this.f25013d;
    }

    public Registry k() {
        return this.f25013d.i();
    }

    public n l() {
        return this.f25015f;
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
        c();
    }

    @Override // android.content.ComponentCallbacks2
    public void onTrimMemory(int i10) {
        s(i10);
    }

    void p(k kVar) {
        synchronized (this.f25017h) {
            try {
                if (this.f25017h.contains(kVar)) {
                    throw new IllegalStateException("Cannot register already registered manager");
                }
                this.f25017h.add(kVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    boolean q(N3.i<?> iVar) {
        synchronized (this.f25017h) {
            try {
                Iterator<k> it = this.f25017h.iterator();
                while (it.hasNext()) {
                    if (it.next().D(iVar)) {
                        return true;
                    }
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void s(int i10) {
        Q3.l.b();
        synchronized (this.f25017h) {
            try {
                Iterator<k> it = this.f25017h.iterator();
                while (it.hasNext()) {
                    it.next().onTrimMemory(i10);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f25012c.a(i10);
        this.f25011b.a(i10);
        this.f25014e.a(i10);
    }

    void t(k kVar) {
        synchronized (this.f25017h) {
            try {
                if (!this.f25017h.contains(kVar)) {
                    throw new IllegalStateException("Cannot unregister not yet registered manager");
                }
                this.f25017h.remove(kVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
    }
}
