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
import androidx.core.app.AppLocalesStorageHelper;
import java.lang.ref.WeakReference;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.Queue;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static c f980a = new c(new d());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static int f981b = -100;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static t4.j f982c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static t4.j f983d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static Boolean f984e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static boolean f985f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final androidx.collection.b<WeakReference<g>> f986g = new androidx.collection.b<>();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Object f987h = new Object();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final Object f988i = new Object();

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
        private final Object f989a = new Object();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Queue<Runnable> f990b = new ArrayDeque();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final Executor f991c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Runnable f992d;

        c(Executor executor) {
            this.f991c = executor;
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
            synchronized (this.f989a) {
                try {
                    Runnable runnablePoll = this.f990b.poll();
                    this.f992d = runnablePoll;
                    if (runnablePoll != null) {
                        this.f991c.execute(runnablePoll);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // java.util.concurrent.Executor
        public void execute(final Runnable runnable) {
            synchronized (this.f989a) {
                try {
                    this.f990b.add(new Runnable() { // from class: androidx.appcompat.app.h
                        @Override // java.lang.Runnable
                        public final void run() {
                            g.c.a(this.f993a, runnable);
                        }
                    });
                    if (this.f992d == null) {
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

    static boolean A(Context context) {
        if (f984e == null) {
            try {
                Bundle bundle = p.a(context).metaData;
                if (bundle != null) {
                    f984e = Boolean.valueOf(bundle.getBoolean("autoStoreLocales"));
                }
            } catch (PackageManager.NameNotFoundException unused) {
                f984e = Boolean.FALSE;
            }
        }
        return f984e.booleanValue();
    }

    static void J(g gVar) {
        synchronized (f987h) {
            K(gVar);
        }
    }

    private static void K(g gVar) {
        synchronized (f987h) {
            try {
                Iterator<WeakReference<g>> it = f986g.iterator();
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

    public static void P(int i6) {
        if ((i6 == -1 || i6 == 0 || i6 == 1 || i6 == 2 || i6 == 3) && f981b != i6) {
            f981b = i6;
            h();
        }
    }

    static void W(Context context) {
        if (Build.VERSION.SDK_INT >= 33) {
            ComponentName componentName = new ComponentName(context, "androidx.appcompat.app.AppLocalesMetadataHolderService");
            if (context.getPackageManager().getComponentEnabledSetting(componentName) != 1) {
                if (p().f()) {
                    String locales = AppLocalesStorageHelper.readLocales(context);
                    Object systemService = context.getSystemService("locale");
                    if (systemService != null) {
                        b.b(systemService, a.a(locales));
                    }
                }
                context.getPackageManager().setComponentEnabledSetting(componentName, 1, 1);
            }
        }
    }

    static void X(final Context context) {
        if (A(context)) {
            if (Build.VERSION.SDK_INT >= 33) {
                if (f985f) {
                    return;
                }
                f980a.execute(new Runnable() { // from class: androidx.appcompat.app.f
                    @Override // java.lang.Runnable
                    public final void run() {
                        g.d(context);
                    }
                });
                return;
            }
            synchronized (f988i) {
                try {
                    t4.j jVar = f982c;
                    if (jVar == null) {
                        if (f983d == null) {
                            f983d = t4.j.b(AppLocalesStorageHelper.readLocales(context));
                        }
                        if (f983d.f()) {
                        } else {
                            f982c = f983d;
                        }
                    } else if (!jVar.equals(f983d)) {
                        t4.j jVar2 = f982c;
                        f983d = jVar2;
                        AppLocalesStorageHelper.persistLocales(context, jVar2.h());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public static /* synthetic */ void d(Context context) {
        W(context);
        f985f = true;
    }

    static void e(g gVar) {
        synchronized (f987h) {
            K(gVar);
            f986g.add(new WeakReference<>(gVar));
        }
    }

    private static void h() {
        synchronized (f987h) {
            try {
                Iterator<WeakReference<g>> it = f986g.iterator();
                while (it.hasNext()) {
                    g gVar = it.next().get();
                    if (gVar != null) {
                        gVar.g();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static g k(Activity activity, e eVar) {
        return new AppCompatDelegateImpl(activity, eVar);
    }

    public static g m(Dialog dialog, e eVar) {
        return new AppCompatDelegateImpl(dialog, eVar);
    }

    public static t4.j p() {
        if (Build.VERSION.SDK_INT >= 33) {
            Object objU = u();
            if (objU != null) {
                return t4.j.j(b.a(objU));
            }
        } else {
            t4.j jVar = f982c;
            if (jVar != null) {
                return jVar;
            }
        }
        return t4.j.e();
    }

    public static int r() {
        return f981b;
    }

    static Object u() {
        Context contextQ;
        Iterator<WeakReference<g>> it = f986g.iterator();
        while (it.hasNext()) {
            g gVar = it.next().get();
            if (gVar != null && (contextQ = gVar.q()) != null) {
                return contextQ.getSystemService("locale");
            }
        }
        return null;
    }

    static t4.j w() {
        return f982c;
    }

    public abstract void B(Configuration configuration);

    public abstract void C(Bundle bundle);

    public abstract void D();

    public abstract void E(Bundle bundle);

    public abstract void F();

    public abstract void G(Bundle bundle);

    public abstract void H();

    public abstract void I();

    public abstract boolean L(int i6);

    public abstract void M(int i6);

    public abstract void N(View view);

    public abstract void O(View view, ViewGroup.LayoutParams layoutParams);

    public abstract void Q(int i6);

    public void R(OnBackInvokedDispatcher onBackInvokedDispatcher) {
    }

    public abstract void S(Toolbar toolbar);

    public void T(int i6) {
    }

    public abstract void U(CharSequence charSequence);

    public abstract androidx.appcompat.view.b V(androidx.appcompat.view.b.a aVar);

    public abstract void f(View view, ViewGroup.LayoutParams layoutParams);

    public abstract boolean g();

    @Deprecated
    public void i(Context context) {
    }

    public Context j(Context context) {
        i(context);
        return context;
    }

    public abstract <T extends View> T n(int i6);

    public Context q() {
        return null;
    }

    public abstract androidx.appcompat.app.b s();

    public int t() {
        return -100;
    }

    public abstract MenuInflater v();

    public abstract androidx.appcompat.app.a x();

    public abstract void y();

    public abstract void z();
}
