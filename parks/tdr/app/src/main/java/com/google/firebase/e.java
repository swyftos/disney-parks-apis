package com.google.firebase;

import B4.m;
import F5.n;
import F5.t;
import android.annotation.TargetApi;
import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.util.Log;
import com.google.android.gms.common.api.internal.ComponentCallbacks2C0784c;
import com.google.android.gms.common.internal.C0818l;
import com.google.android.gms.common.internal.C0819m;
import com.google.firebase.components.ComponentDiscoveryService;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import j0.l;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: FirebaseApp.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class e {
    private static final Object k = new Object();
    static final Map<String, e> l = new S.a();
    private final Context a;
    private final String b;
    private final j c;
    private final n d;
    private final t<p026j6.a> g;
    private final p008d6.b<p003b6.f> h;
    private final AtomicBoolean e = new AtomicBoolean(false);
    private final AtomicBoolean f = new AtomicBoolean();
    private final List<a> i = new CopyOnWriteArrayList();
    private final List<Object> j = new CopyOnWriteArrayList();

    /* JADX INFO: compiled from: FirebaseApp.java */
    public interface a {
        void a(boolean z);
    }

    /* JADX INFO: compiled from: FirebaseApp.java */
    @TargetApi(14)
    private static class b implements ComponentCallbacks2C0784c.a {
        private static AtomicReference<b> a = new AtomicReference<>();

        private b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void c(Context context) {
            if (m.a() && (context.getApplicationContext() instanceof Application)) {
                Application application = (Application) context.getApplicationContext();
                if (a.get() == null) {
                    b bVar = new b();
                    if (O.d.a(a, (Object) null, bVar)) {
                        ComponentCallbacks2C0784c.c(application);
                        ComponentCallbacks2C0784c.b().a(bVar);
                    }
                }
            }
        }

        @Override // com.google.android.gms.common.api.internal.ComponentCallbacks2C0784c.a
        public void a(boolean z) {
            synchronized (e.k) {
                try {
                    for (e eVar : new ArrayList(e.l.values())) {
                        if (eVar.e.get()) {
                            eVar.v(z);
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
        private static AtomicReference<c> b = new AtomicReference<>();
        private final Context a;

        public c(Context context) {
            this.a = context;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void b(Context context) {
            if (b.get() == null) {
                c cVar = new c(context);
                if (O.d.a(b, (Object) null, cVar)) {
                    context.registerReceiver(cVar, new IntentFilter("android.intent.action.USER_UNLOCKED"));
                }
            }
        }

        public void c() {
            this.a.unregisterReceiver(this);
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            synchronized (e.k) {
                try {
                    Iterator<e> it = e.l.values().iterator();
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
        this.a = (Context) C0819m.l(context);
        this.b = C0819m.f(str);
        this.c = (j) C0819m.l(jVar);
        k kVarA = p038n6.a.a();
        p044p6.c.b("Firebase");
        p044p6.c.b("ComponentDiscovery");
        List<p008d6.b<ComponentRegistrar>> listB = F5.f.c(context, ComponentDiscoveryService.class).b();
        p044p6.c.a();
        p044p6.c.b("Runtime");
        n.b bVarF = n.m(G5.k.INSTANCE).d(listB).c(new FirebaseCommonRegistrar()).c(new ExecutorsRegistrar()).b(F5.c.q(context, Context.class, new Class[0])).b(F5.c.q(this, e.class, new Class[0])).b(F5.c.q(jVar, j.class, new Class[0])).f(new p044p6.b());
        if (l.a(context) && p038n6.a.b()) {
            bVarF.b(F5.c.q(kVarA, k.class, new Class[0]));
        }
        n nVarE = bVarF.e();
        this.d = nVarE;
        p044p6.c.a();
        this.g = new t<>(new p008d6.b() { // from class: com.google.firebase.c
            @Override // p008d6.b
            public final Object get() {
                return e.b(this.a, context);
            }
        });
        this.h = nVarE.g(p003b6.f.class);
        g(new a() { // from class: com.google.firebase.d
            @Override // com.google.firebase.e.a
            public final void a(boolean z) {
                e.a(this.a, z);
            }
        });
        p044p6.c.a();
    }

    public static /* synthetic */ void a(e eVar, boolean z) {
        if (z) {
            eVar.getClass();
        } else {
            eVar.h.get().h();
        }
    }

    public static /* synthetic */ p026j6.a b(e eVar, Context context) {
        return new p026j6.a(context, eVar.n(), (p001a6.c) eVar.d.a(p001a6.c.class));
    }

    private void h() {
        C0819m.q(!this.f.get(), "FirebaseApp was deleted");
    }

    public static e k() {
        e eVar;
        synchronized (k) {
            try {
                eVar = l.get("[DEFAULT]");
                if (eVar == null) {
                    throw new IllegalStateException("Default FirebaseApp is not initialized in this process " + B4.n.a() + ". Make sure to call FirebaseApp.initializeApp(Context) first.");
                }
                eVar.h.get().h();
            } catch (Throwable th) {
                throw th;
            }
        }
        return eVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o() {
        if (!l.a(this.a)) {
            Log.i("FirebaseApp", "Device in Direct Boot Mode: postponing initialization of Firebase APIs for app " + l());
            c.b(this.a);
            return;
        }
        Log.i("FirebaseApp", "Device unlocked: initializing all Firebase APIs for app " + l());
        this.d.p(t());
        this.h.get().h();
    }

    public static e p(Context context) {
        synchronized (k) {
            try {
                if (l.containsKey("[DEFAULT]")) {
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
        synchronized (k) {
            Map<String, e> map = l;
            C0819m.q(!map.containsKey(strU), "FirebaseApp name " + strU + " already exists!");
            C0819m.m(context, "Application context cannot be null.");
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
    public void v(boolean z) {
        Log.d("FirebaseApp", "Notifying background state change listeners.");
        Iterator<a> it = this.i.iterator();
        while (it.hasNext()) {
            it.next().a(z);
        }
    }

    public boolean equals(Object obj) {
        if (obj instanceof e) {
            return this.b.equals(((e) obj).l());
        }
        return false;
    }

    public void g(a aVar) {
        h();
        if (this.e.get() && ComponentCallbacks2C0784c.b().d()) {
            aVar.a(true);
        }
        this.i.add(aVar);
    }

    public int hashCode() {
        return this.b.hashCode();
    }

    public <T> T i(Class<T> cls) {
        h();
        return (T) this.d.a(cls);
    }

    public Context j() {
        h();
        return this.a;
    }

    public String l() {
        h();
        return this.b;
    }

    public j m() {
        h();
        return this.c;
    }

    public String n() {
        return B4.c.a(l().getBytes(Charset.defaultCharset())) + "+" + B4.c.a(m().c().getBytes(Charset.defaultCharset()));
    }

    public boolean s() {
        h();
        return this.g.get().b();
    }

    public boolean t() {
        return "[DEFAULT]".equals(l());
    }

    public String toString() {
        return C0818l.c(this).a("name", this.b).a("options", this.c).toString();
    }
}
