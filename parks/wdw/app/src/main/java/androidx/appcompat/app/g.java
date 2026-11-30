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

/* JADX INFO: loaded from: classes.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static c f977a = new c(new d());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static int f978b = -100;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static t4.j f979c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static t4.j f980d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static Boolean f981e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static boolean f982f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final androidx.collection.b<WeakReference<g>> f983g = new androidx.collection.b<>();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Object f984h = new Object();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final Object f985i = new Object();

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
        private final Object f986a = new Object();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Queue<Runnable> f987b = new ArrayDeque();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final Executor f988c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Runnable f989d;

        c(Executor executor) {
            this.f988c = executor;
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
            synchronized (this.f986a) {
                try {
                    Runnable runnablePoll = this.f987b.poll();
                    this.f989d = runnablePoll;
                    if (runnablePoll != null) {
                        this.f988c.execute(runnablePoll);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // java.util.concurrent.Executor
        public void execute(final Runnable runnable) {
            synchronized (this.f986a) {
                try {
                    this.f987b.add(new Runnable() { // from class: androidx.appcompat.app.h
                        @Override // java.lang.Runnable
                        public final void run() {
                            g.c.a(this.f990a, runnable);
                        }
                    });
                    if (this.f989d == null) {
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

    static void H(g gVar) {
        synchronized (f984h) {
            I(gVar);
        }
    }

    private static void I(g gVar) {
        synchronized (f984h) {
            try {
                Iterator<WeakReference<g>> it = f983g.iterator();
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
        if ((i6 == -1 || i6 == 0 || i6 == 1 || i6 == 2 || i6 == 3) && f978b != i6) {
            f978b = i6;
            g();
        }
    }

    static void U(Context context) {
        if (Build.VERSION.SDK_INT >= 33) {
            ComponentName componentName = new ComponentName(context, "androidx.appcompat.app.AppLocalesMetadataHolderService");
            if (context.getPackageManager().getComponentEnabledSetting(componentName) != 1) {
                if (m().f()) {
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

    static void V(final Context context) {
        if (y(context)) {
            if (Build.VERSION.SDK_INT >= 33) {
                if (f982f) {
                    return;
                }
                f977a.execute(new Runnable() { // from class: androidx.appcompat.app.f
                    @Override // java.lang.Runnable
                    public final void run() {
                        g.c(context);
                    }
                });
                return;
            }
            synchronized (f985i) {
                try {
                    t4.j jVar = f979c;
                    if (jVar == null) {
                        if (f980d == null) {
                            f980d = t4.j.b(AppLocalesStorageHelper.readLocales(context));
                        }
                        if (f980d.f()) {
                        } else {
                            f979c = f980d;
                        }
                    } else if (!jVar.equals(f980d)) {
                        t4.j jVar2 = f979c;
                        f980d = jVar2;
                        AppLocalesStorageHelper.persistLocales(context, jVar2.h());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public static /* synthetic */ void c(Context context) {
        U(context);
        f982f = true;
    }

    static void d(g gVar) {
        synchronized (f984h) {
            I(gVar);
            f983g.add(new WeakReference<>(gVar));
        }
    }

    private static void g() {
        synchronized (f984h) {
            try {
                Iterator<WeakReference<g>> it = f983g.iterator();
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

    public static t4.j m() {
        if (Build.VERSION.SDK_INT >= 33) {
            Object objR = r();
            if (objR != null) {
                return t4.j.j(b.a(objR));
            }
        } else {
            t4.j jVar = f979c;
            if (jVar != null) {
                return jVar;
            }
        }
        return t4.j.e();
    }

    public static int o() {
        return f978b;
    }

    static Object r() {
        Context contextN;
        Iterator<WeakReference<g>> it = f983g.iterator();
        while (it.hasNext()) {
            g gVar = it.next().get();
            if (gVar != null && (contextN = gVar.n()) != null) {
                return contextN.getSystemService("locale");
            }
        }
        return null;
    }

    static t4.j t() {
        return f979c;
    }

    static boolean y(Context context) {
        if (f981e == null) {
            try {
                Bundle bundle = p.a(context).metaData;
                if (bundle != null) {
                    f981e = Boolean.valueOf(bundle.getBoolean("autoStoreLocales"));
                }
            } catch (PackageManager.NameNotFoundException unused) {
                f981e = Boolean.FALSE;
            }
        }
        return f981e.booleanValue();
    }

    public abstract void A(Bundle bundle);

    public abstract void B();

    public abstract void C(Bundle bundle);

    public abstract void D();

    public abstract void E(Bundle bundle);

    public abstract void F();

    public abstract void G();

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

    public abstract void w();

    public abstract void x();

    public abstract void z(Configuration configuration);
}
