package androidx.appcompat.app;

import android.app.Activity;
import android.app.Dialog;
import android.app.LocaleManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.LocaleList;
import android.view.MenuInflater;
import android.view.View;
import android.view.ViewGroup;
import android.window.OnBackInvokedDispatcher;
import androidx.appcompat.widget.Toolbar;
import java.lang.ref.WeakReference;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.Queue;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static c f1058a = new c(new d());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static int f1059b = -100;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static p4.j f1060c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static p4.j f1061d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static Boolean f1062e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static boolean f1063f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final androidx.collection.b<WeakReference<g>> f1064g = new androidx.collection.b<>();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Object f1065h = new Object();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final Object f1066i = new Object();

    static class a {
        static LocaleList a(String str) {
            return LocaleList.forLanguageTags(str);
        }
    }

    static class b {
        static LocaleList a(Object obj) {
            return ((LocaleManager) obj).getApplicationLocales();
        }

        static void b(Object obj, LocaleList localeList) {
            ((LocaleManager) obj).setApplicationLocales(localeList);
        }
    }

    static class c implements Executor {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f1067a = new Object();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Queue<Runnable> f1068b = new ArrayDeque();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final Executor f1069c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Runnable f1070d;

        c(Executor executor) {
            this.f1069c = executor;
        }

        public static /* synthetic */ void a(c cVar, Runnable runnable) {
            cVar.getClass();
            try {
                runnable.run();
            } finally {
                cVar.b();
            }
        }

        protected void b() {
            synchronized (this.f1067a) {
                try {
                    Runnable runnablePoll = this.f1068b.poll();
                    this.f1070d = runnablePoll;
                    if (runnablePoll != null) {
                        this.f1069c.execute(runnablePoll);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // java.util.concurrent.Executor
        public void execute(final Runnable runnable) {
            synchronized (this.f1067a) {
                try {
                    this.f1068b.add(new Runnable() { // from class: androidx.appcompat.app.h
                        @Override // java.lang.Runnable
                        public final void run() {
                            g.c.a(this.f1071a, runnable);
                        }
                    });
                    if (this.f1070d == null) {
                        b();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    static class d implements Executor {
        d() {
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            new Thread(runnable).start();
        }
    }

    g() {
    }

    static void G(g gVar) {
        synchronized (f1065h) {
            I(gVar);
        }
    }

    private static void I(g gVar) {
        synchronized (f1065h) {
            try {
                Iterator<WeakReference<g>> it = f1064g.iterator();
                while (it.hasNext()) {
                    g gVar2 = it.next().get();
                    if (gVar2 == gVar || gVar2 == null) {
                        it.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void N(int i6) {
        if ((i6 == -1 || i6 == 0 || i6 == 1 || i6 == 2 || i6 == 3) && f1059b != i6) {
            f1059b = i6;
            g();
        }
    }

    static void U(Context context) {
        if (Build.VERSION.SDK_INT >= 33) {
            ComponentName componentName = new ComponentName(context, "androidx.appcompat.app.AppLocalesMetadataHolderService");
            if (context.getPackageManager().getComponentEnabledSetting(componentName) != 1) {
                if (m().e()) {
                    String strB = androidx.core.app.d.b(context);
                    Object systemService = context.getSystemService("locale");
                    if (systemService != null) {
                        b.b(systemService, a.a(strB));
                    }
                }
                context.getPackageManager().setComponentEnabledSetting(componentName, 1, 1);
            }
        }
    }

    static void V(final Context context) {
        if (x(context)) {
            if (Build.VERSION.SDK_INT >= 33) {
                if (f1063f) {
                    return;
                }
                f1058a.execute(new Runnable() { // from class: androidx.appcompat.app.f
                    @Override // java.lang.Runnable
                    public final void run() {
                        g.c(context);
                    }
                });
                return;
            }
            synchronized (f1066i) {
                try {
                    p4.j jVar = f1060c;
                    if (jVar == null) {
                        if (f1061d == null) {
                            f1061d = p4.j.b(androidx.core.app.d.b(context));
                        }
                        if (f1061d.e()) {
                        } else {
                            f1060c = f1061d;
                        }
                    } else if (!jVar.equals(f1061d)) {
                        p4.j jVar2 = f1060c;
                        f1061d = jVar2;
                        androidx.core.app.d.a(context, jVar2.g());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public static /* synthetic */ void c(Context context) {
        U(context);
        f1063f = true;
    }

    static void d(g gVar) {
        synchronized (f1065h) {
            I(gVar);
            f1064g.add(new WeakReference<>(gVar));
        }
    }

    private static void g() {
        synchronized (f1065h) {
            try {
                Iterator<WeakReference<g>> it = f1064g.iterator();
                while (it.hasNext()) {
                    g gVar = it.next().get();
                    if (gVar != null) {
                        gVar.f();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static g j(Activity activity, e eVar) {
        return new AppCompatDelegateImpl(activity, eVar);
    }

    public static g k(Dialog dialog, e eVar) {
        return new AppCompatDelegateImpl(dialog, eVar);
    }

    public static p4.j m() {
        if (Build.VERSION.SDK_INT >= 33) {
            Object objR = r();
            if (objR != null) {
                return p4.j.i(b.a(objR));
            }
        } else {
            p4.j jVar = f1060c;
            if (jVar != null) {
                return jVar;
            }
        }
        return p4.j.d();
    }

    public static int o() {
        return f1059b;
    }

    static Object r() {
        Context contextN;
        Iterator<WeakReference<g>> it = f1064g.iterator();
        while (it.hasNext()) {
            g gVar = it.next().get();
            if (gVar != null && (contextN = gVar.n()) != null) {
                return contextN.getSystemService("locale");
            }
        }
        return null;
    }

    static p4.j t() {
        return f1060c;
    }

    static boolean x(Context context) {
        if (f1062e == null) {
            try {
                Bundle bundle = p.a(context).metaData;
                if (bundle != null) {
                    f1062e = Boolean.valueOf(bundle.getBoolean("autoStoreLocales"));
                }
            } catch (PackageManager.NameNotFoundException unused) {
                f1062e = Boolean.FALSE;
            }
        }
        return f1062e.booleanValue();
    }

    public abstract void A();

    public abstract void B(Bundle bundle);

    public abstract void C();

    public abstract void D(Bundle bundle);

    public abstract void E();

    public abstract void F();

    public abstract boolean J(int i6);

    public abstract void K(int i6);

    public abstract void L(View view);

    public abstract void M(View view, ViewGroup.LayoutParams layoutParams);

    public abstract void O(int i6);

    public void P(OnBackInvokedDispatcher onBackInvokedDispatcher) {
    }

    public abstract void Q(Toolbar toolbar);

    public void R(int i6) {
    }

    public abstract void S(CharSequence charSequence);

    public abstract androidx.appcompat.view.b T(androidx.appcompat.view.b.a aVar);

    public abstract void e(View view, ViewGroup.LayoutParams layoutParams);

    public abstract boolean f();

    @Deprecated
    public void h(Context context) {
    }

    public Context i(Context context) {
        h(context);
        return context;
    }

    public abstract <T extends View> T l(int i6);

    public Context n() {
        return null;
    }

    public abstract androidx.appcompat.app.b p();

    public int q() {
        return -100;
    }

    public abstract MenuInflater s();

    public abstract androidx.appcompat.app.a u();

    public abstract void v();

    public abstract void w();

    public abstract void y(Configuration configuration);

    public abstract void z(Bundle bundle);
}
