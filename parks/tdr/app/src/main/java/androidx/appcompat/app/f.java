package androidx.appcompat.app;

import android.app.Activity;
import android.app.Dialog;
import android.app.LocaleManager;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.LocaleList;
import android.util.Log;
import android.view.MenuInflater;
import android.view.View;
import android.view.ViewGroup;
import android.window.OnBackInvokedDispatcher;
import androidx.appcompat.widget.Toolbar;
import java.lang.ref.WeakReference;
import java.util.Iterator;

/* JADX INFO: compiled from: AppCompatDelegate.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static t.a f5993a = new t.a(new t.b());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static int f5994b = -100;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static p047j0.h f5995c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static p047j0.h f5996d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static Boolean f5997e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static boolean f5998f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final S.b<WeakReference<f>> f5999g = new S.b<>();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Object f6000h = new Object();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final Object f6001i = new Object();

    /* JADX INFO: compiled from: AppCompatDelegate.java */
    static class a {
        static LocaleList a(String str) {
            return LocaleList.forLanguageTags(str);
        }
    }

    /* JADX INFO: compiled from: AppCompatDelegate.java */
    static class b {
        static LocaleList a(Object obj) {
            return ((LocaleManager) obj).getApplicationLocales();
        }

        static void b(Object obj, LocaleList localeList) {
            ((LocaleManager) obj).setApplicationLocales(localeList);
        }
    }

    f() {
    }

    static void D(f fVar) {
        synchronized (f6000h) {
            E(fVar);
        }
    }

    private static void E(f fVar) {
        synchronized (f6000h) {
            try {
                Iterator<WeakReference<f>> it = f5999g.iterator();
                while (it.hasNext()) {
                    f fVar2 = it.next().get();
                    if (fVar2 == fVar || fVar2 == null) {
                        it.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    static void N(final Context context) {
        if (u(context)) {
            if (p047j0.a.c()) {
                if (f5998f) {
                    return;
                }
                f5993a.execute(new Runnable() { // from class: androidx.appcompat.app.e
                    @Override // java.lang.Runnable
                    public final void run() {
                        f.c(context);
                    }
                });
                return;
            }
            synchronized (f6001i) {
                try {
                    p047j0.h hVar = f5995c;
                    if (hVar == null) {
                        if (f5996d == null) {
                            f5996d = p047j0.h.b(t.b(context));
                        }
                        if (f5996d.e()) {
                        } else {
                            f5995c = f5996d;
                        }
                    } else if (!hVar.equals(f5996d)) {
                        p047j0.h hVar2 = f5995c;
                        f5996d = hVar2;
                        t.a(context, hVar2.g());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public static /* synthetic */ void c(Context context) {
        t.c(context);
        f5998f = true;
    }

    static void d(f fVar) {
        synchronized (f6000h) {
            E(fVar);
            f5999g.add(new WeakReference<>(fVar));
        }
    }

    public static f h(Activity activity, d dVar) {
        return new g(activity, dVar);
    }

    public static f i(Dialog dialog, d dVar) {
        return new g(dialog, dVar);
    }

    public static p047j0.h k() {
        if (p047j0.a.c()) {
            Object objO = o();
            if (objO != null) {
                return p047j0.h.h(b.a(objO));
            }
        } else {
            p047j0.h hVar = f5995c;
            if (hVar != null) {
                return hVar;
            }
        }
        return p047j0.h.d();
    }

    public static int m() {
        return f5994b;
    }

    static Object o() {
        Context contextL;
        Iterator<WeakReference<f>> it = f5999g.iterator();
        while (it.hasNext()) {
            f fVar = it.next().get();
            if (fVar != null && (contextL = fVar.l()) != null) {
                return contextL.getSystemService("locale");
            }
        }
        return null;
    }

    static p047j0.h q() {
        return f5995c;
    }

    static boolean u(Context context) {
        if (f5997e == null) {
            try {
                Bundle bundle = r.a(context).metaData;
                if (bundle != null) {
                    f5997e = Boolean.valueOf(bundle.getBoolean("autoStoreLocales"));
                }
            } catch (PackageManager.NameNotFoundException unused) {
                Log.d("AppCompatDelegate", "Checking for metadata for AppLocalesMetadataHolderService : Service not found");
                f5997e = Boolean.FALSE;
            }
        }
        return f5997e.booleanValue();
    }

    public abstract void A(Bundle bundle);

    public abstract void B();

    public abstract void C();

    public abstract boolean F(int i5);

    public abstract void G(int i5);

    public abstract void H(View view);

    public abstract void I(View view, ViewGroup.LayoutParams layoutParams);

    public abstract void K(Toolbar toolbar);

    public abstract void M(CharSequence charSequence);

    public abstract void e(View view, ViewGroup.LayoutParams layoutParams);

    public Context g(Context context) {
        f(context);
        return context;
    }

    public abstract <T extends View> T j(int i5);

    public Context l() {
        return null;
    }

    public int n() {
        return -100;
    }

    public abstract MenuInflater p();

    public abstract androidx.appcompat.app.a r();

    public abstract void s();

    public abstract void t();

    public abstract void v(Configuration configuration);

    public abstract void w(Bundle bundle);

    public abstract void x();

    public abstract void y(Bundle bundle);

    public abstract void z();

    public void J(OnBackInvokedDispatcher onBackInvokedDispatcher) {
    }

    public void L(int i5) {
    }

    @Deprecated
    public void f(Context context) {
    }
}
