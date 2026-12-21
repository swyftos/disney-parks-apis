package com.google.firebase;

import A4.l;
import A4.m;
import C5.n;
import C5.t;
import android.annotation.TargetApi;
import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.util.Log;
import com.google.android.gms.common.api.internal.ComponentCallbacks2C2573c;
import com.google.android.gms.common.internal.C2607l;
import com.google.android.gms.common.internal.C2608m;
import com.google.firebase.components.ComponentDiscoveryService;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: FirebaseApp.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class e {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final Object f31822k = new Object();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    static final Map<String, e> f31823l = new S.a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f31824a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f31825b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final j f31826c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final n f31827d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final t<p086g6.a> f31830g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final p007a6.b<Y5.f> f31831h;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final AtomicBoolean f31828e = new AtomicBoolean(false);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final AtomicBoolean f31829f = new AtomicBoolean();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final List<a> f31832i = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final List<Object> f31833j = new CopyOnWriteArrayList();

    /* JADX INFO: compiled from: FirebaseApp.java */
    public interface a {
        void a(boolean z10);
    }

    /* JADX INFO: compiled from: FirebaseApp.java */
    @TargetApi(14)
    private static class b implements ComponentCallbacks2C2573c.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static AtomicReference<b> f31834a = new AtomicReference<>();

        private b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void c(Context context) {
            if (l.a() && (context.getApplicationContext() instanceof Application)) {
                Application application = (Application) context.getApplicationContext();
                if (f31834a.get() == null) {
                    b bVar = new b();
                    if (O.d.a(f31834a, null, bVar)) {
                        ComponentCallbacks2C2573c.c(application);
                        ComponentCallbacks2C2573c.b().a(bVar);
                    }
                }
            }
        }

        @Override // com.google.android.gms.common.api.internal.ComponentCallbacks2C2573c.a
        public void a(boolean z10) {
            synchronized (e.f31822k) {
                try {
                    for (e eVar : new ArrayList(e.f31823l.values())) {
                        if (eVar.f31828e.get()) {
                            eVar.v(z10);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: compiled from: FirebaseApp.java */
    @TargetApi(24)
    private static class c extends BroadcastReceiver {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static AtomicReference<c> f31835b = new AtomicReference<>();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f31836a;

        public c(Context context) {
            this.f31836a = context;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void b(Context context) {
            if (f31835b.get() == null) {
                c cVar = new c(context);
                if (O.d.a(f31835b, null, cVar)) {
                    context.registerReceiver(cVar, new IntentFilter("android.intent.action.USER_UNLOCKED"));
                }
            }
        }

        public void c() {
            this.f31836a.unregisterReceiver(this);
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            synchronized (e.f31822k) {
                try {
                    Iterator<e> it = e.f31823l.values().iterator();
                    while (it.hasNext()) {
                        it.next().o();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            c();
        }
    }

    protected e(final Context context, String str, j jVar) {
        this.f31824a = (Context) C2608m.l(context);
        this.f31825b = C2608m.f(str);
        this.f31826c = (j) C2608m.l(jVar);
        k kVarA = p138k6.a.a();
        p152l6.c.b("Firebase");
        p152l6.c.b("ComponentDiscovery");
        List<p007a6.b<ComponentRegistrar>> listB = C5.f.c(context, ComponentDiscoveryService.class).b();
        p152l6.c.a();
        p152l6.c.b("Runtime");
        n.b bVarF = n.m(D5.k.INSTANCE).d(listB).c(new FirebaseCommonRegistrar()).c(new ExecutorsRegistrar()).b(C5.c.q(context, Context.class, new Class[0])).b(C5.c.q(this, e.class, new Class[0])).b(C5.c.q(jVar, j.class, new Class[0])).f(new p152l6.b());
        if (p106i0.l.a(context) && p138k6.a.b()) {
            bVarF.b(C5.c.q(kVarA, k.class, new Class[0]));
        }
        n nVarE = bVarF.e();
        this.f31827d = nVarE;
        p152l6.c.a();
        this.f31830g = new t<>(new p007a6.b() { // from class: com.google.firebase.c
            @Override // p007a6.b
            public final Object get() {
                return e.b(this.f31761a, context);
            }
        });
        this.f31831h = nVarE.h(Y5.f.class);
        g(new a() { // from class: com.google.firebase.d
            @Override // com.google.firebase.e.a
            public final void a(boolean z10) {
                e.a(this.f31821a, z10);
            }
        });
        p152l6.c.a();
    }

    public static /* synthetic */ void a(e eVar, boolean z10) {
        if (z10) {
            eVar.getClass();
        } else {
            eVar.f31831h.get().h();
        }
    }

    public static /* synthetic */ p086g6.a b(e eVar, Context context) {
        return new p086g6.a(context, eVar.n(), (X5.c) eVar.f31827d.a(X5.c.class));
    }

    private void h() {
        C2608m.q(!this.f31829f.get(), "FirebaseApp was deleted");
    }

    public static e k() {
        e eVar;
        synchronized (f31822k) {
            try {
                eVar = f31823l.get("[DEFAULT]");
                if (eVar == null) {
                    throw new IllegalStateException("Default FirebaseApp is not initialized in this process " + m.a() + ". Make sure to call FirebaseApp.initializeApp(Context) first.");
                }
                eVar.f31831h.get().h();
            } catch (Throwable th) {
                throw th;
            }
        }
        return eVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o() {
        if (!p106i0.l.a(this.f31824a)) {
            Log.i("FirebaseApp", "Device in Direct Boot Mode: postponing initialization of Firebase APIs for app " + l());
            c.b(this.f31824a);
            return;
        }
        Log.i("FirebaseApp", "Device unlocked: initializing all Firebase APIs for app " + l());
        this.f31827d.p(t());
        this.f31831h.get().h();
    }

    public static e p(Context context) {
        synchronized (f31822k) {
            try {
                if (f31823l.containsKey("[DEFAULT]")) {
                    return k();
                }
                j jVarA = j.a(context);
                if (jVarA == null) {
                    Log.w("FirebaseApp", "Default FirebaseApp failed to initialize because no default options were found. This usually means that com.google.gms:google-services was not applied to your gradle project.");
                    return null;
                }
                return q(context, jVarA);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static e q(Context context, j jVar) {
        return r(context, jVar, "[DEFAULT]");
    }

    public static e r(Context context, j jVar, String str) {
        e eVar;
        b.c(context);
        String strU = u(str);
        if (context.getApplicationContext() != null) {
            context = context.getApplicationContext();
        }
        synchronized (f31822k) {
            Map<String, e> map = f31823l;
            C2608m.q(!map.containsKey(strU), "FirebaseApp name " + strU + " already exists!");
            C2608m.m(context, "Application context cannot be null.");
            eVar = new e(context, strU, jVar);
            map.put(strU, eVar);
        }
        eVar.o();
        return eVar;
    }

    private static String u(String str) {
        return str.trim();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void v(boolean z10) {
        Log.d("FirebaseApp", "Notifying background state change listeners.");
        Iterator<a> it = this.f31832i.iterator();
        while (it.hasNext()) {
            it.next().a(z10);
        }
    }

    public boolean equals(Object obj) {
        if (obj instanceof e) {
            return this.f31825b.equals(((e) obj).l());
        }
        return false;
    }

    public void g(a aVar) {
        h();
        if (this.f31828e.get() && ComponentCallbacks2C2573c.b().d()) {
            aVar.a(true);
        }
        this.f31832i.add(aVar);
    }

    public int hashCode() {
        return this.f31825b.hashCode();
    }

    public <T> T i(Class<T> cls) {
        h();
        return (T) this.f31827d.a(cls);
    }

    public Context j() {
        h();
        return this.f31824a;
    }

    public String l() {
        h();
        return this.f31825b;
    }

    public j m() {
        h();
        return this.f31826c;
    }

    public String n() {
        return A4.c.a(l().getBytes(Charset.defaultCharset())) + "+" + A4.c.a(m().c().getBytes(Charset.defaultCharset()));
    }

    public boolean s() {
        h();
        return this.f31830g.get().b();
    }

    public boolean t() {
        return "[DEFAULT]".equals(l());
    }

    public String toString() {
        return C2607l.c(this).a("name", this.f31825b).a("options", this.f31826c).toString();
    }
}
