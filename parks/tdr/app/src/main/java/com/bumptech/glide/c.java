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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class c implements ComponentCallbacks2 {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static volatile c f15530k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static volatile boolean f15531l;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.bumptech.glide.load.engine.j f15532a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final A3.d f15533b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final B3.h f15534c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final e f15535d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final A3.b f15536e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final n f15537f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final com.bumptech.glide.manager.c f15538g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final a f15540i;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final List<k> f15539h = new ArrayList();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private g f15541j = g.NORMAL;

    /* JADX INFO: compiled from: Glide.java */
    public interface a {
        N3.i build();
    }

    c(Context context, com.bumptech.glide.load.engine.j jVar, B3.h hVar, A3.d dVar, A3.b bVar, n nVar, com.bumptech.glide.manager.c cVar, int i5, a aVar, Map<Class<?>, l<?, ?>> map, List<N3.h<Object>> list, List<L3.b> list2, L3.a aVar2, f fVar) {
        this.f15532a = jVar;
        this.f15533b = dVar;
        this.f15536e = bVar;
        this.f15534c = hVar;
        this.f15537f = nVar;
        this.f15538g = cVar;
        this.f15540i = aVar;
        this.f15535d = new e(context, bVar, i.d(this, list2, aVar2), new O3.f(), aVar, map, list, jVar, fVar, i5);
    }

    static void a(Context context, GeneratedAppGlideModule generatedAppGlideModule) {
        if (f15531l) {
            throw new IllegalStateException("Glide has been called recursively, this is probably an internal library error!");
        }
        f15531l = true;
        try {
            n(context, generatedAppGlideModule);
        } finally {
            f15531l = false;
        }
    }

    public static c d(Context context) {
        if (f15530k == null) {
            GeneratedAppGlideModule generatedAppGlideModuleE = e(context.getApplicationContext());
            synchronized (c.class) {
                try {
                    if (f15530k == null) {
                        a(context, generatedAppGlideModuleE);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f15530k;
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
        } catch (IllegalAccessException e5) {
            r(e5);
            return null;
        } catch (InstantiationException e6) {
            r(e6);
            return null;
        } catch (NoSuchMethodException e7) {
            r(e7);
            return null;
        } catch (InvocationTargetException e8) {
            r(e8);
            return null;
        }
    }

    private static n m(Context context) {
        R3.k.e(context, "You cannot start a load on a not yet attached View or a Fragment where getActivity() returns null (which usually occurs when getActivity() is called before the Fragment is attached or after the Fragment is destroyed).");
        return d(context).l();
    }

    private static void n(Context context, GeneratedAppGlideModule generatedAppGlideModule) {
        o(context, new d(), generatedAppGlideModule);
    }

    private static void o(Context context, d dVar, GeneratedAppGlideModule generatedAppGlideModule) {
        Context applicationContext = context.getApplicationContext();
        List<L3.b> listB = Collections.EMPTY_LIST;
        if (generatedAppGlideModule == null || generatedAppGlideModule.c()) {
            listB = new L3.d(applicationContext).b();
        }
        if (generatedAppGlideModule != null && !generatedAppGlideModule.d().isEmpty()) {
            Set<Class<?>> setD = generatedAppGlideModule.d();
            Iterator<L3.b> it = listB.iterator();
            while (it.hasNext()) {
                L3.b next = it.next();
                if (setD.contains(next.getClass())) {
                    if (Log.isLoggable("Glide", 3)) {
                        Log.d("Glide", "AppGlideModule excludes manifest GlideModule: " + next);
                    }
                    it.remove();
                }
            }
        }
        if (Log.isLoggable("Glide", 3)) {
            Iterator<L3.b> it2 = listB.iterator();
            while (it2.hasNext()) {
                Log.d("Glide", "Discovered GlideModule from manifest: " + it2.next().getClass());
            }
        }
        dVar.c(generatedAppGlideModule != null ? generatedAppGlideModule.e() : null);
        Iterator<L3.b> it3 = listB.iterator();
        while (it3.hasNext()) {
            it3.next().a(applicationContext, dVar);
        }
        if (generatedAppGlideModule != null) {
            generatedAppGlideModule.b(applicationContext, dVar);
        }
        c cVarA = dVar.a(applicationContext, listB, generatedAppGlideModule);
        applicationContext.registerComponentCallbacks(cVarA);
        f15530k = cVarA;
    }

    private static void r(Exception exc) {
        throw new IllegalStateException("GeneratedAppGlideModuleImpl is implemented incorrectly. If you've manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation.", exc);
    }

    public static k u(Context context) {
        return m(context).d(context);
    }

    public void b() {
        R3.l.a();
        this.f15532a.e();
    }

    public void c() {
        R3.l.b();
        this.f15534c.b();
        this.f15533b.b();
        this.f15536e.b();
    }

    public A3.b f() {
        return this.f15536e;
    }

    public A3.d g() {
        return this.f15533b;
    }

    com.bumptech.glide.manager.c h() {
        return this.f15538g;
    }

    public Context i() {
        return this.f15535d.getBaseContext();
    }

    e j() {
        return this.f15535d;
    }

    public Registry k() {
        return this.f15535d.i();
    }

    public n l() {
        return this.f15537f;
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
        c();
    }

    @Override // android.content.ComponentCallbacks2
    public void onTrimMemory(int i5) {
        s(i5);
    }

    void p(k kVar) {
        synchronized (this.f15539h) {
            try {
                if (this.f15539h.contains(kVar)) {
                    throw new IllegalStateException("Cannot register already registered manager");
                }
                this.f15539h.add(kVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    boolean q(O3.i<?> iVar) {
        synchronized (this.f15539h) {
            try {
                Iterator<k> it = this.f15539h.iterator();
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

    public void s(int i5) {
        R3.l.b();
        synchronized (this.f15539h) {
            try {
                Iterator<k> it = this.f15539h.iterator();
                while (it.hasNext()) {
                    it.next().onTrimMemory(i5);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f15534c.a(i5);
        this.f15533b.a(i5);
        this.f15536e.a(i5);
    }

    void t(k kVar) {
        synchronized (this.f15539h) {
            try {
                if (!this.f15539h.contains(kVar)) {
                    throw new IllegalStateException("Cannot unregister not yet registered manager");
                }
                this.f15539h.remove(kVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
    }
}
