package androidx.appcompat.app;

import Ta.C1310t;
import Ta.C1311u;
import Ta.G;
import Ta.Q;
import Ta.a0;
import Ta.c0;
import Ta.f0;
import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.app.UiModeManager;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.media.AudioManager;
import android.os.Build;
import android.os.Bundle;
import android.os.LocaleList;
import android.os.PowerManager;
import android.text.TextUtils;
import android.util.AndroidRuntimeException;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.ActionMode;
import android.view.ContextThemeWrapper;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.KeyboardShortcutGroup;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.appcompat.R$attr;
import androidx.appcompat.R$color;
import androidx.appcompat.R$id;
import androidx.appcompat.R$layout;
import androidx.appcompat.R$style;
import androidx.appcompat.R$styleable;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.C0784k;
import androidx.appcompat.widget.ContentFrameLayout;
import androidx.appcompat.widget.E;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.ViewStubCompat;
import androidx.appcompat.widget.Y;
import androidx.appcompat.widget.e0;
import androidx.p005lifecycle.AbstractC0862h;
import androidx.p005lifecycle.InterfaceC0867m;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: compiled from: AppCompatDelegateImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
class g extends androidx.appcompat.app.f implements androidx.appcompat.view.menu.g.a, LayoutInflater.Factory2 {

    /* JADX INFO: renamed from: C0, reason: collision with root package name */
    private static final S.k<String, Integer> f6002C0 = new S.k<>();

    /* JADX INFO: renamed from: D0, reason: collision with root package name */
    private static final boolean f6003D0 = false;

    /* JADX INFO: renamed from: E0, reason: collision with root package name */
    private static final int[] f6004E0 = {R.attr.windowBackground};

    /* JADX INFO: renamed from: F0, reason: collision with root package name */
    private static final boolean f6005F0 = !"robolectric".equals(Build.FINGERPRINT);

    /* JADX INFO: renamed from: G0, reason: collision with root package name */
    private static final boolean f6006G0 = true;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private boolean f6007A;

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    private OnBackInvokedDispatcher f6008A0;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    ViewGroup f6009B;

    /* JADX INFO: renamed from: B0, reason: collision with root package name */
    private OnBackInvokedCallback f6010B0;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private TextView f6011C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private View f6012D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private boolean f6013E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private boolean f6014F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    boolean f6015G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    boolean f6016H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    boolean f6017I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    boolean f6018J;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    boolean f6019V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private boolean f6020W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    private t[] f6021X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    private t f6022Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    private boolean f6023Z;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private boolean f6024i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final Object f6025j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private boolean f6026j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final Context f6027k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    boolean f6028k0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    Window f6029l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private Configuration f6030l0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private n f6031m;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private int f6032m0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    final androidx.appcompat.app.d f6033n;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private int f6034n0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    androidx.appcompat.app.a f6035o;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private int f6036o0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    MenuInflater f6037p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private boolean f6038p0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private CharSequence f6039q;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private p f6040q0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private E f6041r;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private p f6042r0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private C0071g f6043s;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    boolean f6044s0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private u f6045t;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    int f6046t0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    androidx.appcompat.view.b f6047u;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private final Runnable f6048u0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    ActionBarContextView f6049v;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    private boolean f6050v0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    PopupWindow f6051w;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    private Rect f6052w0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    Runnable f6053x;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    private Rect f6054x0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    a0 f6055y;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    private androidx.appcompat.app.q f6056y0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f6057z;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    private androidx.appcompat.app.u f6058z0;

    /* JADX INFO: compiled from: AppCompatDelegateImpl.java */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            g gVar = g.this;
            if ((gVar.f6046t0 & 1) != 0) {
                gVar.f0(0);
            }
            g gVar2 = g.this;
            if ((gVar2.f6046t0 & 4096) != 0) {
                gVar2.f0(108);
            }
            g gVar3 = g.this;
            gVar3.f6044s0 = false;
            gVar3.f6046t0 = 0;
        }
    }

    /* JADX INFO: compiled from: AppCompatDelegateImpl.java */
    class b implements G {
        b() {
        }

        @Override // Ta.G
        public f0 a(View view, f0 f0Var) {
            int iK = f0Var.k();
            int iC1 = g.this.c1(f0Var, null);
            if (iK != iC1) {
                f0Var = f0Var.p(f0Var.i(), iC1, f0Var.j(), f0Var.h());
            }
            return Q.W(view, f0Var);
        }
    }

    /* JADX INFO: compiled from: AppCompatDelegateImpl.java */
    class d implements Runnable {

        /* JADX INFO: compiled from: AppCompatDelegateImpl.java */
        class a extends c0 {
            a() {
            }

            @Override // Ta.b0
            public void b(View view) {
                g.this.f6049v.setAlpha(1.0f);
                g.this.f6055y.i(null);
                g.this.f6055y = null;
            }

            @Override // Ta.c0, Ta.b0
            public void c(View view) {
                g.this.f6049v.setVisibility(0);
            }
        }

        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            g gVar = g.this;
            gVar.f6051w.showAtLocation(gVar.f6049v, 55, 0, 0);
            g.this.g0();
            if (!g.this.R0()) {
                g.this.f6049v.setAlpha(1.0f);
                g.this.f6049v.setVisibility(0);
            } else {
                g.this.f6049v.setAlpha(0.0f);
                g gVar2 = g.this;
                gVar2.f6055y = Q.e(gVar2.f6049v).b(1.0f);
                g.this.f6055y.i(new a());
            }
        }
    }

    /* JADX INFO: compiled from: AppCompatDelegateImpl.java */
    class e extends c0 {
        e() {
        }

        @Override // Ta.b0
        public void b(View view) {
            g.this.f6049v.setAlpha(1.0f);
            g.this.f6055y.i(null);
            g.this.f6055y = null;
        }

        @Override // Ta.c0, Ta.b0
        public void c(View view) {
            g.this.f6049v.setVisibility(0);
            if (g.this.f6049v.getParent() instanceof View) {
                Q.h0((View) g.this.f6049v.getParent());
            }
        }
    }

    /* JADX INFO: compiled from: AppCompatDelegateImpl.java */
    interface f {
        boolean a(int i5);

        View onCreatePanelView(int i5);
    }

    /* JADX INFO: renamed from: androidx.appcompat.app.g$g, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AppCompatDelegateImpl.java */
    private final class C0071g implements androidx.appcompat.view.menu.m.a {
        C0071g() {
        }

        @Override // androidx.appcompat.view.menu.m.a
        public void b(androidx.appcompat.view.menu.g gVar, boolean z4) {
            g.this.W(gVar);
        }

        @Override // androidx.appcompat.view.menu.m.a
        public boolean c(androidx.appcompat.view.menu.g gVar) {
            Window.Callback callbackS0 = g.this.s0();
            if (callbackS0 == null) {
                return true;
            }
            callbackS0.onMenuOpened(108, gVar);
            return true;
        }
    }

    /* JADX INFO: compiled from: AppCompatDelegateImpl.java */
    class h implements androidx.appcompat.view.b.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private androidx.appcompat.view.b.a f6066a;

        /* JADX INFO: compiled from: AppCompatDelegateImpl.java */
        class a extends c0 {
            a() {
            }

            @Override // Ta.b0
            public void b(View view) {
                g.this.f6049v.setVisibility(8);
                g gVar = g.this;
                PopupWindow popupWindow = gVar.f6051w;
                if (popupWindow != null) {
                    popupWindow.dismiss();
                } else if (gVar.f6049v.getParent() instanceof View) {
                    Q.h0((View) g.this.f6049v.getParent());
                }
                g.this.f6049v.k();
                g.this.f6055y.i(null);
                g gVar2 = g.this;
                gVar2.f6055y = null;
                Q.h0(gVar2.f6009B);
            }
        }

        public h(androidx.appcompat.view.b.a aVar) {
            this.f6066a = aVar;
        }

        @Override // androidx.appcompat.view.b.a
        public void a(androidx.appcompat.view.b bVar) {
            this.f6066a.a(bVar);
            g gVar = g.this;
            if (gVar.f6051w != null) {
                gVar.f6029l.getDecorView().removeCallbacks(g.this.f6053x);
            }
            g gVar2 = g.this;
            if (gVar2.f6049v != null) {
                gVar2.g0();
                g gVar3 = g.this;
                gVar3.f6055y = Q.e(gVar3.f6049v).b(0.0f);
                g.this.f6055y.i(new a());
            }
            g gVar4 = g.this;
            androidx.appcompat.app.d dVar = gVar4.f6033n;
            if (dVar != null) {
                dVar.o0(gVar4.f6047u);
            }
            g gVar5 = g.this;
            gVar5.f6047u = null;
            Q.h0(gVar5.f6009B);
            g.this.a1();
        }

        @Override // androidx.appcompat.view.b.a
        public boolean b(androidx.appcompat.view.b bVar, Menu menu) {
            return this.f6066a.b(bVar, menu);
        }

        @Override // androidx.appcompat.view.b.a
        public boolean c(androidx.appcompat.view.b bVar, MenuItem menuItem) {
            return this.f6066a.c(bVar, menuItem);
        }

        @Override // androidx.appcompat.view.b.a
        public boolean d(androidx.appcompat.view.b bVar, Menu menu) {
            Q.h0(g.this.f6009B);
            return this.f6066a.d(bVar, menu);
        }
    }

    /* JADX INFO: compiled from: AppCompatDelegateImpl.java */
    static class i {
        static Context a(Context context, Configuration configuration) {
            return context.createConfigurationContext(configuration);
        }

        static void b(Configuration configuration, Configuration configuration2, Configuration configuration3) {
            int i5 = configuration.densityDpi;
            int i6 = configuration2.densityDpi;
            if (i5 != i6) {
                configuration3.densityDpi = i6;
            }
        }

        static void c(Configuration configuration, Locale locale) {
            configuration.setLayoutDirection(locale);
        }

        static void d(Configuration configuration, Locale locale) {
            configuration.setLocale(locale);
        }
    }

    /* JADX INFO: compiled from: AppCompatDelegateImpl.java */
    static class j {
        static boolean a(PowerManager powerManager) {
            return powerManager.isPowerSaveMode();
        }

        static String b(Locale locale) {
            return locale.toLanguageTag();
        }
    }

    /* JADX INFO: compiled from: AppCompatDelegateImpl.java */
    static class k {
        static void a(Configuration configuration, Configuration configuration2, Configuration configuration3) {
            LocaleList locales = configuration.getLocales();
            LocaleList locales2 = configuration2.getLocales();
            if (locales.equals(locales2)) {
                return;
            }
            configuration3.setLocales(locales2);
            configuration3.locale = configuration2.locale;
        }

        static p047j0.h b(Configuration configuration) {
            return p047j0.h.b(configuration.getLocales().toLanguageTags());
        }

        public static void c(p047j0.h hVar) {
            LocaleList.setDefault(LocaleList.forLanguageTags(hVar.g()));
        }

        static void d(Configuration configuration, p047j0.h hVar) {
            configuration.setLocales(LocaleList.forLanguageTags(hVar.g()));
        }
    }

    /* JADX INFO: compiled from: AppCompatDelegateImpl.java */
    static class l {
        static void a(Configuration configuration, Configuration configuration2, Configuration configuration3) {
            int i5 = configuration.colorMode & 3;
            int i6 = configuration2.colorMode;
            if (i5 != (i6 & 3)) {
                configuration3.colorMode |= i6 & 3;
            }
            int i7 = configuration.colorMode & 12;
            int i8 = configuration2.colorMode;
            if (i7 != (i8 & 12)) {
                configuration3.colorMode |= i8 & 12;
            }
        }
    }

    /* JADX INFO: compiled from: AppCompatDelegateImpl.java */
    static class m {
        static OnBackInvokedDispatcher a(Activity activity) {
            return activity.getOnBackInvokedDispatcher();
        }

        static OnBackInvokedCallback b(Object obj, final g gVar) {
            Objects.requireNonNull(gVar);
            OnBackInvokedCallback onBackInvokedCallback = new OnBackInvokedCallback() { // from class: androidx.appcompat.app.m
                public final void onBackInvoked() {
                    gVar.A0();
                }
            };
            androidx.appcompat.app.i.a(obj).registerOnBackInvokedCallback(1000000, onBackInvokedCallback);
            return onBackInvokedCallback;
        }

        static void c(Object obj, Object obj2) {
            androidx.appcompat.app.i.a(obj).unregisterOnBackInvokedCallback(androidx.appcompat.app.h.a(obj2));
        }
    }

    /* JADX INFO: compiled from: AppCompatDelegateImpl.java */
    class n extends androidx.appcompat.view.i {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private f f6069b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f6070c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f6071d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f6072e;

        n(Window.Callback callback) {
            super(callback);
        }

        public boolean b(Window.Callback callback, KeyEvent keyEvent) {
            try {
                this.f6071d = true;
                return callback.dispatchKeyEvent(keyEvent);
            } finally {
                this.f6071d = false;
            }
        }

        public void c(Window.Callback callback) {
            try {
                this.f6070c = true;
                callback.onContentChanged();
            } finally {
                this.f6070c = false;
            }
        }

        public void d(Window.Callback callback, int i5, Menu menu) {
            try {
                this.f6072e = true;
                callback.onPanelClosed(i5, menu);
            } finally {
                this.f6072e = false;
            }
        }

        @Override // androidx.appcompat.view.i, android.view.Window.Callback
        public boolean dispatchKeyEvent(KeyEvent keyEvent) {
            if (this.f6071d) {
                return a().dispatchKeyEvent(keyEvent);
            }
            return g.this.e0(keyEvent) || super.dispatchKeyEvent(keyEvent);
        }

        @Override // androidx.appcompat.view.i, android.view.Window.Callback
        public boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
            return super.dispatchKeyShortcutEvent(keyEvent) || g.this.D0(keyEvent.getKeyCode(), keyEvent);
        }

        void e(f fVar) {
            this.f6069b = fVar;
        }

        final ActionMode f(ActionMode.Callback callback) {
            androidx.appcompat.view.f.a aVar = new androidx.appcompat.view.f.a(g.this.f6027k, callback);
            androidx.appcompat.view.b bVarU0 = g.this.U0(aVar);
            if (bVarU0 != null) {
                return aVar.e(bVarU0);
            }
            return null;
        }

        @Override // android.view.Window.Callback
        public void onContentChanged() {
            if (this.f6070c) {
                a().onContentChanged();
            }
        }

        @Override // androidx.appcompat.view.i, android.view.Window.Callback
        public boolean onCreatePanelMenu(int i5, Menu menu) {
            if (i5 != 0 || (menu instanceof androidx.appcompat.view.menu.g)) {
                return super.onCreatePanelMenu(i5, menu);
            }
            return false;
        }

        @Override // androidx.appcompat.view.i, android.view.Window.Callback
        public View onCreatePanelView(int i5) {
            View viewOnCreatePanelView;
            f fVar = this.f6069b;
            return (fVar == null || (viewOnCreatePanelView = fVar.onCreatePanelView(i5)) == null) ? super.onCreatePanelView(i5) : viewOnCreatePanelView;
        }

        @Override // androidx.appcompat.view.i, android.view.Window.Callback
        public boolean onMenuOpened(int i5, Menu menu) {
            super.onMenuOpened(i5, menu);
            g.this.G0(i5);
            return true;
        }

        @Override // androidx.appcompat.view.i, android.view.Window.Callback
        public void onPanelClosed(int i5, Menu menu) {
            if (this.f6072e) {
                a().onPanelClosed(i5, menu);
            } else {
                super.onPanelClosed(i5, menu);
                g.this.H0(i5);
            }
        }

        @Override // androidx.appcompat.view.i, android.view.Window.Callback
        public boolean onPreparePanel(int i5, View view, Menu menu) {
            androidx.appcompat.view.menu.g gVar = menu instanceof androidx.appcompat.view.menu.g ? (androidx.appcompat.view.menu.g) menu : null;
            if (i5 == 0 && gVar == null) {
                return false;
            }
            if (gVar != null) {
                gVar.a0(true);
            }
            f fVar = this.f6069b;
            boolean zOnPreparePanel = fVar != null && fVar.a(i5);
            if (!zOnPreparePanel) {
                zOnPreparePanel = super.onPreparePanel(i5, view, menu);
            }
            if (gVar != null) {
                gVar.a0(false);
            }
            return zOnPreparePanel;
        }

        @Override // androidx.appcompat.view.i, android.view.Window.Callback
        public void onProvideKeyboardShortcuts(List<KeyboardShortcutGroup> list, Menu menu, int i5) {
            androidx.appcompat.view.menu.g gVar;
            t tVarQ0 = g.this.q0(0, true);
            if (tVarQ0 == null || (gVar = tVarQ0.f6091j) == null) {
                super.onProvideKeyboardShortcuts(list, menu, i5);
            } else {
                super.onProvideKeyboardShortcuts(list, gVar, i5);
            }
        }

        @Override // android.view.Window.Callback
        public ActionMode onWindowStartingActionMode(ActionMode.Callback callback) {
            return null;
        }

        @Override // androidx.appcompat.view.i, android.view.Window.Callback
        public ActionMode onWindowStartingActionMode(ActionMode.Callback callback, int i5) {
            return (g.this.y0() && i5 == 0) ? f(callback) : super.onWindowStartingActionMode(callback, i5);
        }
    }

    /* JADX INFO: compiled from: AppCompatDelegateImpl.java */
    private class o extends p {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final PowerManager f6074c;

        o(Context context) {
            super();
            this.f6074c = (PowerManager) context.getApplicationContext().getSystemService("power");
        }

        @Override // androidx.appcompat.app.g.p
        IntentFilter b() {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.os.action.POWER_SAVE_MODE_CHANGED");
            return intentFilter;
        }

        @Override // androidx.appcompat.app.g.p
        public int c() {
            return j.a(this.f6074c) ? 2 : 1;
        }

        @Override // androidx.appcompat.app.g.p
        public void d() {
            g.this.Q();
        }
    }

    /* JADX INFO: compiled from: AppCompatDelegateImpl.java */
    abstract class p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private BroadcastReceiver f6076a;

        /* JADX INFO: compiled from: AppCompatDelegateImpl.java */
        class a extends BroadcastReceiver {
            a() {
            }

            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                p.this.d();
            }
        }

        p() {
        }

        void a() {
            BroadcastReceiver broadcastReceiver = this.f6076a;
            if (broadcastReceiver != null) {
                try {
                    g.this.f6027k.unregisterReceiver(broadcastReceiver);
                } catch (IllegalArgumentException unused) {
                }
                this.f6076a = null;
            }
        }

        abstract IntentFilter b();

        abstract int c();

        abstract void d();

        void e() {
            a();
            IntentFilter intentFilterB = b();
            if (intentFilterB == null || intentFilterB.countActions() == 0) {
                return;
            }
            if (this.f6076a == null) {
                this.f6076a = new a();
            }
            g.this.f6027k.registerReceiver(this.f6076a, intentFilterB);
        }
    }

    /* JADX INFO: compiled from: AppCompatDelegateImpl.java */
    private class q extends p {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final y f6079c;

        q(y yVar) {
            super();
            this.f6079c = yVar;
        }

        @Override // androidx.appcompat.app.g.p
        IntentFilter b() {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.TIME_SET");
            intentFilter.addAction("android.intent.action.TIMEZONE_CHANGED");
            intentFilter.addAction("android.intent.action.TIME_TICK");
            return intentFilter;
        }

        @Override // androidx.appcompat.app.g.p
        public int c() {
            return this.f6079c.d() ? 2 : 1;
        }

        @Override // androidx.appcompat.app.g.p
        public void d() {
            g.this.Q();
        }
    }

    /* JADX INFO: compiled from: AppCompatDelegateImpl.java */
    private static class r {
        static void a(ContextThemeWrapper contextThemeWrapper, Configuration configuration) {
            contextThemeWrapper.applyOverrideConfiguration(configuration);
        }
    }

    /* JADX INFO: compiled from: AppCompatDelegateImpl.java */
    private class s extends ContentFrameLayout {
        public s(Context context) {
            super(context);
        }

        private boolean b(int i5, int i6) {
            return i5 < -5 || i6 < -5 || i5 > getWidth() + 5 || i6 > getHeight() + 5;
        }

        @Override // android.view.ViewGroup, android.view.View
        public boolean dispatchKeyEvent(KeyEvent keyEvent) {
            return g.this.e0(keyEvent) || super.dispatchKeyEvent(keyEvent);
        }

        @Override // android.view.ViewGroup
        public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
            if (motionEvent.getAction() != 0 || !b((int) motionEvent.getX(), (int) motionEvent.getY())) {
                return super.onInterceptTouchEvent(motionEvent);
            }
            g.this.Y(0);
            return true;
        }

        @Override // android.view.View
        public void setBackgroundResource(int i5) {
            setBackgroundDrawable(p021e.a.b(getContext(), i5));
        }
    }

    /* JADX INFO: compiled from: AppCompatDelegateImpl.java */
    protected static final class t {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f6082a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f6083b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f6084c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f6085d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f6086e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f6087f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        ViewGroup f6088g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        View f6089h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        View f6090i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        androidx.appcompat.view.menu.g f6091j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        androidx.appcompat.view.menu.e f6092k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        Context f6093l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        boolean f6094m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        boolean f6095n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        boolean f6096o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public boolean f6097p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        boolean f6098q = false;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        boolean f6099r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        Bundle f6100s;

        t(int i5) {
            this.f6082a = i5;
        }

        androidx.appcompat.view.menu.n a(androidx.appcompat.view.menu.m.a aVar) {
            if (this.f6091j == null) {
                return null;
            }
            if (this.f6092k == null) {
                androidx.appcompat.view.menu.e eVar = new androidx.appcompat.view.menu.e(this.f6093l, R$layout.abc_list_menu_item_layout);
                this.f6092k = eVar;
                eVar.e(aVar);
                this.f6091j.b(this.f6092k);
            }
            return this.f6092k.c(this.f6088g);
        }

        public boolean b() {
            if (this.f6089h == null) {
                return false;
            }
            return this.f6090i != null || this.f6092k.a().getCount() > 0;
        }

        void c(androidx.appcompat.view.menu.g gVar) {
            androidx.appcompat.view.menu.e eVar;
            androidx.appcompat.view.menu.g gVar2 = this.f6091j;
            if (gVar == gVar2) {
                return;
            }
            if (gVar2 != null) {
                gVar2.O(this.f6092k);
            }
            this.f6091j = gVar;
            if (gVar == null || (eVar = this.f6092k) == null) {
                return;
            }
            gVar.b(eVar);
        }

        void d(Context context) {
            TypedValue typedValue = new TypedValue();
            Resources.Theme themeNewTheme = context.getResources().newTheme();
            themeNewTheme.setTo(context.getTheme());
            themeNewTheme.resolveAttribute(R$attr.actionBarPopupTheme, typedValue, true);
            int i5 = typedValue.resourceId;
            if (i5 != 0) {
                themeNewTheme.applyStyle(i5, true);
            }
            themeNewTheme.resolveAttribute(R$attr.panelMenuListTheme, typedValue, true);
            int i6 = typedValue.resourceId;
            if (i6 != 0) {
                themeNewTheme.applyStyle(i6, true);
            } else {
                themeNewTheme.applyStyle(R$style.Theme_AppCompat_CompactMenu, true);
            }
            androidx.appcompat.view.d dVar = new androidx.appcompat.view.d(context, 0);
            dVar.getTheme().setTo(themeNewTheme);
            this.f6093l = dVar;
            TypedArray typedArrayObtainStyledAttributes = dVar.obtainStyledAttributes(R$styleable.AppCompatTheme);
            this.f6083b = typedArrayObtainStyledAttributes.getResourceId(R$styleable.AppCompatTheme_panelBackground, 0);
            this.f6087f = typedArrayObtainStyledAttributes.getResourceId(R$styleable.AppCompatTheme_android_windowAnimationStyle, 0);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: compiled from: AppCompatDelegateImpl.java */
    private final class u implements androidx.appcompat.view.menu.m.a {
        u() {
        }

        @Override // androidx.appcompat.view.menu.m.a
        public void b(androidx.appcompat.view.menu.g gVar, boolean z4) {
            androidx.appcompat.view.menu.g gVarD = gVar.D();
            boolean z5 = gVarD != gVar;
            g gVar2 = g.this;
            if (z5) {
                gVar = gVarD;
            }
            t tVarJ0 = gVar2.j0(gVar);
            if (tVarJ0 != null) {
                if (!z5) {
                    g.this.Z(tVarJ0, z4);
                } else {
                    g.this.V(tVarJ0.f6082a, tVarJ0, gVarD);
                    g.this.Z(tVarJ0, true);
                }
            }
        }

        @Override // androidx.appcompat.view.menu.m.a
        public boolean c(androidx.appcompat.view.menu.g gVar) {
            Window.Callback callbackS0;
            if (gVar != gVar.D()) {
                return true;
            }
            g gVar2 = g.this;
            if (!gVar2.f6015G || (callbackS0 = gVar2.s0()) == null || g.this.f6028k0) {
                return true;
            }
            callbackS0.onMenuOpened(108, gVar);
            return true;
        }
    }

    g(Activity activity, androidx.appcompat.app.d dVar) {
        this(activity, null, dVar, activity);
    }

    private boolean C0(int i5, KeyEvent keyEvent) {
        if (keyEvent.getRepeatCount() != 0) {
            return false;
        }
        t tVarQ0 = q0(i5, true);
        if (tVarQ0.f6096o) {
            return false;
        }
        return M0(tVarQ0, keyEvent);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0062  */
    private boolean F0(int i5, KeyEvent keyEvent) {
        boolean zM0;
        E e5;
        if (this.f6047u != null) {
            return false;
        }
        boolean zB = true;
        t tVarQ0 = q0(i5, true);
        if (i5 != 0 || (e5 = this.f6041r) == null || !e5.a() || ViewConfiguration.get(this.f6027k).hasPermanentMenuKey()) {
            boolean z4 = tVarQ0.f6096o;
            if (z4 || tVarQ0.f6095n) {
                Z(tVarQ0, true);
                zB = z4;
            } else if (tVarQ0.f6094m) {
                if (tVarQ0.f6099r) {
                    tVarQ0.f6094m = false;
                    zM0 = M0(tVarQ0, keyEvent);
                } else {
                    zM0 = true;
                }
                if (zM0) {
                    J0(tVarQ0, keyEvent);
                } else {
                    zB = false;
                }
            } else {
                zB = false;
            }
        } else if (this.f6041r.e()) {
            zB = this.f6041r.b();
        } else if (this.f6028k0 || !M0(tVarQ0, keyEvent)) {
            zB = false;
        } else {
            zB = this.f6041r.c();
        }
        if (zB) {
            AudioManager audioManager = (AudioManager) this.f6027k.getApplicationContext().getSystemService("audio");
            if (audioManager != null) {
                audioManager.playSoundEffect(0);
                return zB;
            }
            Log.w("AppCompatDelegate", "Couldn't get audio manager");
        }
        return zB;
    }

    /* JADX WARN: Code duplicated, block: B:64:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:70:? A[RETURN, SYNTHETIC] */
    private void J0(t tVar, KeyEvent keyEvent) {
        int i5;
        ViewGroup.LayoutParams layoutParams;
        if (tVar.f6096o || this.f6028k0) {
            return;
        }
        if (tVar.f6082a == 0 && (this.f6027k.getResources().getConfiguration().screenLayout & 15) == 4) {
            return;
        }
        Window.Callback callbackS0 = s0();
        if (callbackS0 != null && !callbackS0.onMenuOpened(tVar.f6082a, tVar.f6091j)) {
            Z(tVar, true);
            return;
        }
        WindowManager windowManager = (WindowManager) this.f6027k.getSystemService("window");
        if (windowManager != null && M0(tVar, keyEvent)) {
            ViewGroup viewGroup = tVar.f6088g;
            if (viewGroup != null && !tVar.f6098q) {
                View view = tVar.f6090i;
                if (view != null && (layoutParams = view.getLayoutParams()) != null && layoutParams.width == -1) {
                    i5 = -1;
                }
                tVar.f6095n = false;
                WindowManager.LayoutParams layoutParams2 = new WindowManager.LayoutParams(i5, -2, tVar.f6085d, tVar.f6086e, 1002, 8519680, -3);
                layoutParams2.gravity = tVar.f6084c;
                layoutParams2.windowAnimations = tVar.f6087f;
                windowManager.addView(tVar.f6088g, layoutParams2);
                tVar.f6096o = true;
                if (tVar.f6082a == 0) {
                    a1();
                }
            }
            if (viewGroup == null) {
                if (!v0(tVar) || tVar.f6088g == null) {
                    return;
                }
            } else if (tVar.f6098q && viewGroup.getChildCount() > 0) {
                tVar.f6088g.removeAllViews();
            }
            if (!u0(tVar) || !tVar.b()) {
                tVar.f6098q = true;
                return;
            }
            ViewGroup.LayoutParams layoutParams3 = tVar.f6089h.getLayoutParams();
            if (layoutParams3 == null) {
                layoutParams3 = new ViewGroup.LayoutParams(-2, -2);
            }
            tVar.f6088g.setBackgroundResource(tVar.f6083b);
            ViewParent parent = tVar.f6089h.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(tVar.f6089h);
            }
            tVar.f6088g.addView(tVar.f6089h, layoutParams3);
            if (!tVar.f6089h.hasFocus()) {
                tVar.f6089h.requestFocus();
            }
            i5 = -2;
            tVar.f6095n = false;
            WindowManager.LayoutParams layoutParams4 = new WindowManager.LayoutParams(i5, -2, tVar.f6085d, tVar.f6086e, 1002, 8519680, -3);
            layoutParams4.gravity = tVar.f6084c;
            layoutParams4.windowAnimations = tVar.f6087f;
            windowManager.addView(tVar.f6088g, layoutParams4);
            tVar.f6096o = true;
            if (tVar.f6082a == 0) {
                a1();
            }
        }
    }

    private boolean L0(t tVar, int i5, KeyEvent keyEvent, int i6) {
        androidx.appcompat.view.menu.g gVar;
        boolean zPerformShortcut = false;
        if (keyEvent.isSystem()) {
            return false;
        }
        if ((tVar.f6094m || M0(tVar, keyEvent)) && (gVar = tVar.f6091j) != null) {
            zPerformShortcut = gVar.performShortcut(i5, keyEvent, i6);
        }
        if (zPerformShortcut && (i6 & 1) == 0 && this.f6041r == null) {
            Z(tVar, true);
        }
        return zPerformShortcut;
    }

    private boolean M0(t tVar, KeyEvent keyEvent) {
        E e5;
        E e6;
        E e7;
        if (this.f6028k0) {
            return false;
        }
        if (tVar.f6094m) {
            return true;
        }
        t tVar2 = this.f6022Y;
        if (tVar2 != null && tVar2 != tVar) {
            Z(tVar2, false);
        }
        Window.Callback callbackS0 = s0();
        if (callbackS0 != null) {
            tVar.f6090i = callbackS0.onCreatePanelView(tVar.f6082a);
        }
        int i5 = tVar.f6082a;
        boolean z4 = i5 == 0 || i5 == 108;
        if (z4 && (e7 = this.f6041r) != null) {
            e7.f();
        }
        if (tVar.f6090i == null && (!z4 || !(K0() instanceof w))) {
            androidx.appcompat.view.menu.g gVar = tVar.f6091j;
            if (gVar == null || tVar.f6099r) {
                if (gVar == null && (!w0(tVar) || tVar.f6091j == null)) {
                    return false;
                }
                if (z4 && this.f6041r != null) {
                    if (this.f6043s == null) {
                        this.f6043s = new C0071g();
                    }
                    this.f6041r.d(tVar.f6091j, this.f6043s);
                }
                tVar.f6091j.d0();
                if (!callbackS0.onCreatePanelMenu(tVar.f6082a, tVar.f6091j)) {
                    tVar.c(null);
                    if (z4 && (e5 = this.f6041r) != null) {
                        e5.d(null, this.f6043s);
                    }
                    return false;
                }
                tVar.f6099r = false;
            }
            tVar.f6091j.d0();
            Bundle bundle = tVar.f6100s;
            if (bundle != null) {
                tVar.f6091j.P(bundle);
                tVar.f6100s = null;
            }
            if (!callbackS0.onPreparePanel(0, tVar.f6090i, tVar.f6091j)) {
                if (z4 && (e6 = this.f6041r) != null) {
                    e6.d(null, this.f6043s);
                }
                tVar.f6091j.c0();
                return false;
            }
            boolean z5 = KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1;
            tVar.f6097p = z5;
            tVar.f6091j.setQwertyMode(z5);
            tVar.f6091j.c0();
        }
        tVar.f6094m = true;
        tVar.f6095n = false;
        this.f6022Y = tVar;
        return true;
    }

    private void N0(boolean z4) {
        E e5 = this.f6041r;
        if (e5 == null || !e5.a() || (ViewConfiguration.get(this.f6027k).hasPermanentMenuKey() && !this.f6041r.g())) {
            t tVarQ0 = q0(0, true);
            tVarQ0.f6098q = true;
            Z(tVarQ0, false);
            J0(tVarQ0, null);
            return;
        }
        Window.Callback callbackS0 = s0();
        if (this.f6041r.e() && z4) {
            this.f6041r.b();
            if (this.f6028k0) {
                return;
            }
            callbackS0.onPanelClosed(108, q0(0, true).f6091j);
            return;
        }
        if (callbackS0 == null || this.f6028k0) {
            return;
        }
        if (this.f6044s0 && (this.f6046t0 & 1) != 0) {
            this.f6029l.getDecorView().removeCallbacks(this.f6048u0);
            this.f6048u0.run();
        }
        t tVarQ1 = q0(0, true);
        androidx.appcompat.view.menu.g gVar = tVarQ1.f6091j;
        if (gVar == null || tVarQ1.f6099r || !callbackS0.onPreparePanel(0, tVarQ1.f6090i, gVar)) {
            return;
        }
        callbackS0.onMenuOpened(108, tVarQ1.f6091j);
        this.f6041r.c();
    }

    private boolean O(boolean z4) {
        return P(z4, true);
    }

    private int O0(int i5) {
        if (i5 == 8) {
            Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR id when requesting this feature.");
            return 108;
        }
        if (i5 != 9) {
            return i5;
        }
        Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY id when requesting this feature.");
        return 109;
    }

    private boolean P(boolean z4, boolean z5) {
        if (this.f6028k0) {
            return false;
        }
        int iU = U();
        int iZ0 = z0(this.f6027k, iU);
        p047j0.h hVarT = Build.VERSION.SDK_INT < 33 ? T(this.f6027k) : null;
        if (!z5 && hVarT != null) {
            hVarT = p0(this.f6027k.getResources().getConfiguration());
        }
        boolean zZ0 = Z0(iZ0, hVarT, z4);
        if (iU == 0) {
            o0(this.f6027k).e();
        } else {
            p pVar = this.f6040q0;
            if (pVar != null) {
                pVar.a();
            }
        }
        if (iU == 3) {
            n0(this.f6027k).e();
            return zZ0;
        }
        p pVar2 = this.f6042r0;
        if (pVar2 != null) {
            pVar2.a();
        }
        return zZ0;
    }

    private void R() {
        ContentFrameLayout contentFrameLayout = (ContentFrameLayout) this.f6009B.findViewById(R.id.content);
        View decorView = this.f6029l.getDecorView();
        contentFrameLayout.a(decorView.getPaddingLeft(), decorView.getPaddingTop(), decorView.getPaddingRight(), decorView.getPaddingBottom());
        TypedArray typedArrayObtainStyledAttributes = this.f6027k.obtainStyledAttributes(R$styleable.AppCompatTheme);
        typedArrayObtainStyledAttributes.getValue(R$styleable.AppCompatTheme_windowMinWidthMajor, contentFrameLayout.getMinWidthMajor());
        typedArrayObtainStyledAttributes.getValue(R$styleable.AppCompatTheme_windowMinWidthMinor, contentFrameLayout.getMinWidthMinor());
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.AppCompatTheme_windowFixedWidthMajor)) {
            typedArrayObtainStyledAttributes.getValue(R$styleable.AppCompatTheme_windowFixedWidthMajor, contentFrameLayout.getFixedWidthMajor());
        }
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.AppCompatTheme_windowFixedWidthMinor)) {
            typedArrayObtainStyledAttributes.getValue(R$styleable.AppCompatTheme_windowFixedWidthMinor, contentFrameLayout.getFixedWidthMinor());
        }
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.AppCompatTheme_windowFixedHeightMajor)) {
            typedArrayObtainStyledAttributes.getValue(R$styleable.AppCompatTheme_windowFixedHeightMajor, contentFrameLayout.getFixedHeightMajor());
        }
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.AppCompatTheme_windowFixedHeightMinor)) {
            typedArrayObtainStyledAttributes.getValue(R$styleable.AppCompatTheme_windowFixedHeightMinor, contentFrameLayout.getFixedHeightMinor());
        }
        typedArrayObtainStyledAttributes.recycle();
        contentFrameLayout.requestLayout();
    }

    private void S(Window window) {
        if (this.f6029l != null) {
            throw new IllegalStateException("AppCompat has already installed itself into the Window");
        }
        Window.Callback callback = window.getCallback();
        if (callback instanceof n) {
            throw new IllegalStateException("AppCompat has already installed itself into the Window");
        }
        n nVar = new n(callback);
        this.f6031m = nVar;
        window.setCallback(nVar);
        Y yU = Y.u(this.f6027k, null, f6004E0);
        Drawable drawableH = yU.h(0);
        if (drawableH != null) {
            window.setBackgroundDrawable(drawableH);
        }
        yU.w();
        this.f6029l = window;
        if (Build.VERSION.SDK_INT < 33 || this.f6008A0 != null) {
            return;
        }
        J(null);
    }

    private boolean S0(ViewParent viewParent) {
        if (viewParent == null) {
            return false;
        }
        View decorView = this.f6029l.getDecorView();
        while (viewParent != null) {
            if (viewParent == decorView || !(viewParent instanceof View) || Q.O((View) viewParent)) {
                return false;
            }
            viewParent = viewParent.getParent();
        }
        return true;
    }

    private int U() {
        int i5 = this.f6032m0;
        return i5 != -100 ? i5 : androidx.appcompat.app.f.m();
    }

    private void W0() {
        if (this.f6007A) {
            throw new AndroidRuntimeException("Window feature must be requested before adding content");
        }
    }

    private void X() {
        p pVar = this.f6040q0;
        if (pVar != null) {
            pVar.a();
        }
        p pVar2 = this.f6042r0;
        if (pVar2 != null) {
            pVar2.a();
        }
    }

    private androidx.appcompat.app.c X0() {
        for (Context baseContext = this.f6027k; baseContext != null; baseContext = ((ContextWrapper) baseContext).getBaseContext()) {
            if (baseContext instanceof androidx.appcompat.app.c) {
                return (androidx.appcompat.app.c) baseContext;
            }
            if (!(baseContext instanceof ContextWrapper)) {
                break;
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void Y0(Configuration configuration) {
        Activity activity = (Activity) this.f6025j;
        if (activity instanceof InterfaceC0867m) {
            if (((InterfaceC0867m) activity).getLifecycle().getState().b(AbstractC0862h.b.CREATED)) {
                activity.onConfigurationChanged(configuration);
            }
        } else {
            if (!this.f6026j0 || this.f6028k0) {
                return;
            }
            activity.onConfigurationChanged(configuration);
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x006f  */
    private boolean Z0(int i5, p047j0.h hVar, boolean z4) {
        boolean z5;
        Configuration configurationA0 = a0(this.f6027k, i5, hVar, null, false);
        int iM0 = m0(this.f6027k);
        Configuration configuration = this.f6030l0;
        if (configuration == null) {
            configuration = this.f6027k.getResources().getConfiguration();
        }
        int i6 = configuration.uiMode & 48;
        int i7 = configurationA0.uiMode & 48;
        p047j0.h hVarP0 = p0(configuration);
        p047j0.h hVarP1 = hVar == null ? null : p0(configurationA0);
        int i8 = i6 != i7 ? 512 : 0;
        if (hVarP1 != null && !hVarP0.equals(hVarP1)) {
            i8 |= 8196;
        }
        boolean z6 = true;
        if (((~iM0) & i8) != 0 && z4 && this.f6024i0 && (f6005F0 || this.f6026j0)) {
            Object obj = this.f6025j;
            if (!(obj instanceof Activity) || ((Activity) obj).isChild()) {
                z5 = false;
            } else {
                androidx.core.app.a.n((Activity) this.f6025j);
                z5 = true;
            }
        } else {
            z5 = false;
        }
        if (z5 || i8 == 0) {
            z6 = z5;
        } else {
            b1(i7, hVarP1, (iM0 & i8) == i8, null);
        }
        if (z6) {
            Object obj2 = this.f6025j;
            if (obj2 instanceof androidx.appcompat.app.c) {
                if ((i8 & 512) != 0) {
                    ((androidx.appcompat.app.c) obj2).k1(i5);
                }
                if ((i8 & 4) != 0) {
                    ((androidx.appcompat.app.c) this.f6025j).j1(hVar);
                }
            }
        }
        if (z6 && hVarP1 != null) {
            Q0(p0(this.f6027k.getResources().getConfiguration()));
        }
        return z6;
    }

    private Configuration a0(Context context, int i5, p047j0.h hVar, Configuration configuration, boolean z4) {
        int i6;
        if (i5 == 1) {
            i6 = 16;
        } else if (i5 != 2) {
            i6 = z4 ? 0 : context.getApplicationContext().getResources().getConfiguration().uiMode & 48;
        } else {
            i6 = 32;
        }
        Configuration configuration2 = new Configuration();
        configuration2.fontScale = 0.0f;
        if (configuration != null) {
            configuration2.setTo(configuration);
        }
        configuration2.uiMode = i6 | (configuration2.uiMode & (-49));
        if (hVar != null) {
            P0(configuration2, hVar);
        }
        return configuration2;
    }

    private ViewGroup b0() {
        ViewGroup viewGroup;
        TypedArray typedArrayObtainStyledAttributes = this.f6027k.obtainStyledAttributes(R$styleable.AppCompatTheme);
        if (!typedArrayObtainStyledAttributes.hasValue(R$styleable.AppCompatTheme_windowActionBar)) {
            typedArrayObtainStyledAttributes.recycle();
            throw new IllegalStateException("You need to use a Theme.AppCompat theme (or descendant) with this activity.");
        }
        if (typedArrayObtainStyledAttributes.getBoolean(R$styleable.AppCompatTheme_windowNoTitle, false)) {
            F(1);
        } else if (typedArrayObtainStyledAttributes.getBoolean(R$styleable.AppCompatTheme_windowActionBar, false)) {
            F(108);
        }
        if (typedArrayObtainStyledAttributes.getBoolean(R$styleable.AppCompatTheme_windowActionBarOverlay, false)) {
            F(109);
        }
        if (typedArrayObtainStyledAttributes.getBoolean(R$styleable.AppCompatTheme_windowActionModeOverlay, false)) {
            F(10);
        }
        this.f6018J = typedArrayObtainStyledAttributes.getBoolean(R$styleable.AppCompatTheme_android_windowIsFloating, false);
        typedArrayObtainStyledAttributes.recycle();
        i0();
        this.f6029l.getDecorView();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.f6027k);
        if (this.f6019V) {
            viewGroup = this.f6017I ? (ViewGroup) layoutInflaterFrom.inflate(R$layout.abc_screen_simple_overlay_action_mode, (ViewGroup) null) : (ViewGroup) layoutInflaterFrom.inflate(R$layout.abc_screen_simple, (ViewGroup) null);
        } else if (this.f6018J) {
            viewGroup = (ViewGroup) layoutInflaterFrom.inflate(R$layout.abc_dialog_title_material, (ViewGroup) null);
            this.f6016H = false;
            this.f6015G = false;
        } else if (this.f6015G) {
            TypedValue typedValue = new TypedValue();
            this.f6027k.getTheme().resolveAttribute(R$attr.actionBarTheme, typedValue, true);
            viewGroup = (ViewGroup) LayoutInflater.from(typedValue.resourceId != 0 ? new androidx.appcompat.view.d(this.f6027k, typedValue.resourceId) : this.f6027k).inflate(R$layout.abc_screen_toolbar, (ViewGroup) null);
            E e5 = (E) viewGroup.findViewById(R$id.decor_content_parent);
            this.f6041r = e5;
            e5.setWindowCallback(s0());
            if (this.f6016H) {
                this.f6041r.h(109);
            }
            if (this.f6013E) {
                this.f6041r.h(2);
            }
            if (this.f6014F) {
                this.f6041r.h(5);
            }
        } else {
            viewGroup = null;
        }
        if (viewGroup == null) {
            throw new IllegalArgumentException("AppCompat does not support the current theme features: { windowActionBar: " + this.f6015G + ", windowActionBarOverlay: " + this.f6016H + ", android:windowIsFloating: " + this.f6018J + ", windowActionModeOverlay: " + this.f6017I + ", windowNoTitle: " + this.f6019V + " }");
        }
        Q.y0(viewGroup, new b());
        if (this.f6041r == null) {
            this.f6011C = (TextView) viewGroup.findViewById(R$id.title);
        }
        androidx.appcompat.widget.f0.c(viewGroup);
        ContentFrameLayout contentFrameLayout = (ContentFrameLayout) viewGroup.findViewById(R$id.action_bar_activity_content);
        ViewGroup viewGroup2 = (ViewGroup) this.f6029l.findViewById(R.id.content);
        if (viewGroup2 != null) {
            while (viewGroup2.getChildCount() > 0) {
                View childAt = viewGroup2.getChildAt(0);
                viewGroup2.removeViewAt(0);
                contentFrameLayout.addView(childAt);
            }
            viewGroup2.setId(-1);
            contentFrameLayout.setId(R.id.content);
            if (viewGroup2 instanceof FrameLayout) {
                ((FrameLayout) viewGroup2).setForeground(null);
            }
        }
        this.f6029l.setContentView(viewGroup);
        contentFrameLayout.setAttachListener(new c());
        return viewGroup;
    }

    private void b1(int i5, p047j0.h hVar, boolean z4, Configuration configuration) {
        Resources resources = this.f6027k.getResources();
        Configuration configuration2 = new Configuration(resources.getConfiguration());
        if (configuration != null) {
            configuration2.updateFrom(configuration);
        }
        configuration2.uiMode = i5 | (resources.getConfiguration().uiMode & (-49));
        if (hVar != null) {
            P0(configuration2, hVar);
        }
        resources.updateConfiguration(configuration2, null);
        int i6 = this.f6034n0;
        if (i6 != 0) {
            this.f6027k.setTheme(i6);
            this.f6027k.getTheme().applyStyle(this.f6034n0, true);
        }
        if (z4 && (this.f6025j instanceof Activity)) {
            Y0(configuration2);
        }
    }

    private void d1(View view) {
        view.setBackgroundColor((Q.H(view) & 8192) != 0 ? androidx.core.content.a.c(this.f6027k, R$color.abc_decor_view_status_guard_light) : androidx.core.content.a.c(this.f6027k, R$color.abc_decor_view_status_guard));
    }

    private void h0() {
        if (this.f6007A) {
            return;
        }
        this.f6009B = b0();
        CharSequence charSequenceR0 = r0();
        if (!TextUtils.isEmpty(charSequenceR0)) {
            E e5 = this.f6041r;
            if (e5 != null) {
                e5.setWindowTitle(charSequenceR0);
            } else if (K0() != null) {
                K0().w(charSequenceR0);
            } else {
                TextView textView = this.f6011C;
                if (textView != null) {
                    textView.setText(charSequenceR0);
                }
            }
        }
        R();
        I0(this.f6009B);
        this.f6007A = true;
        t tVarQ0 = q0(0, false);
        if (this.f6028k0) {
            return;
        }
        if (tVarQ0 == null || tVarQ0.f6091j == null) {
            x0(108);
        }
    }

    private void i0() {
        if (this.f6029l == null) {
            Object obj = this.f6025j;
            if (obj instanceof Activity) {
                S(((Activity) obj).getWindow());
            }
        }
        if (this.f6029l == null) {
            throw new IllegalStateException("We have not been given a Window");
        }
    }

    private static Configuration k0(Configuration configuration, Configuration configuration2) {
        Configuration configuration3 = new Configuration();
        configuration3.fontScale = 0.0f;
        if (configuration2 != null && configuration.diff(configuration2) != 0) {
            float f5 = configuration.fontScale;
            float f6 = configuration2.fontScale;
            if (f5 != f6) {
                configuration3.fontScale = f6;
            }
            int i5 = configuration.mcc;
            int i6 = configuration2.mcc;
            if (i5 != i6) {
                configuration3.mcc = i6;
            }
            int i7 = configuration.mnc;
            int i8 = configuration2.mnc;
            if (i7 != i8) {
                configuration3.mnc = i8;
            }
            k.a(configuration, configuration2, configuration3);
            int i9 = configuration.touchscreen;
            int i10 = configuration2.touchscreen;
            if (i9 != i10) {
                configuration3.touchscreen = i10;
            }
            int i11 = configuration.keyboard;
            int i12 = configuration2.keyboard;
            if (i11 != i12) {
                configuration3.keyboard = i12;
            }
            int i13 = configuration.keyboardHidden;
            int i14 = configuration2.keyboardHidden;
            if (i13 != i14) {
                configuration3.keyboardHidden = i14;
            }
            int i15 = configuration.navigation;
            int i16 = configuration2.navigation;
            if (i15 != i16) {
                configuration3.navigation = i16;
            }
            int i17 = configuration.navigationHidden;
            int i18 = configuration2.navigationHidden;
            if (i17 != i18) {
                configuration3.navigationHidden = i18;
            }
            int i19 = configuration.orientation;
            int i20 = configuration2.orientation;
            if (i19 != i20) {
                configuration3.orientation = i20;
            }
            int i21 = configuration.screenLayout & 15;
            int i22 = configuration2.screenLayout;
            if (i21 != (i22 & 15)) {
                configuration3.screenLayout |= i22 & 15;
            }
            int i23 = configuration.screenLayout & 192;
            int i24 = configuration2.screenLayout;
            if (i23 != (i24 & 192)) {
                configuration3.screenLayout |= i24 & 192;
            }
            int i25 = configuration.screenLayout & 48;
            int i26 = configuration2.screenLayout;
            if (i25 != (i26 & 48)) {
                configuration3.screenLayout |= i26 & 48;
            }
            int i27 = configuration.screenLayout & 768;
            int i28 = configuration2.screenLayout;
            if (i27 != (i28 & 768)) {
                configuration3.screenLayout |= i28 & 768;
            }
            l.a(configuration, configuration2, configuration3);
            int i29 = configuration.uiMode & 15;
            int i30 = configuration2.uiMode;
            if (i29 != (i30 & 15)) {
                configuration3.uiMode |= i30 & 15;
            }
            int i31 = configuration.uiMode & 48;
            int i32 = configuration2.uiMode;
            if (i31 != (i32 & 48)) {
                configuration3.uiMode |= i32 & 48;
            }
            int i33 = configuration.screenWidthDp;
            int i34 = configuration2.screenWidthDp;
            if (i33 != i34) {
                configuration3.screenWidthDp = i34;
            }
            int i35 = configuration.screenHeightDp;
            int i36 = configuration2.screenHeightDp;
            if (i35 != i36) {
                configuration3.screenHeightDp = i36;
            }
            int i37 = configuration.smallestScreenWidthDp;
            int i38 = configuration2.smallestScreenWidthDp;
            if (i37 != i38) {
                configuration3.smallestScreenWidthDp = i38;
            }
            i.b(configuration, configuration2, configuration3);
        }
        return configuration3;
    }

    private int m0(Context context) {
        if (!this.f6038p0 && (this.f6025j instanceof Activity)) {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null) {
                return 0;
            }
            try {
                ActivityInfo activityInfo = packageManager.getActivityInfo(new ComponentName(context, this.f6025j.getClass()), 269221888);
                if (activityInfo != null) {
                    this.f6036o0 = activityInfo.configChanges;
                }
            } catch (PackageManager.NameNotFoundException e5) {
                Log.d("AppCompatDelegate", "Exception while getting ActivityInfo", e5);
                this.f6036o0 = 0;
            }
        }
        this.f6038p0 = true;
        return this.f6036o0;
    }

    private p n0(Context context) {
        if (this.f6042r0 == null) {
            this.f6042r0 = new o(context);
        }
        return this.f6042r0;
    }

    private p o0(Context context) {
        if (this.f6040q0 == null) {
            this.f6040q0 = new q(y.a(context));
        }
        return this.f6040q0;
    }

    private void t0() {
        h0();
        if (this.f6015G && this.f6035o == null) {
            Object obj = this.f6025j;
            if (obj instanceof Activity) {
                this.f6035o = new z((Activity) this.f6025j, this.f6016H);
            } else if (obj instanceof Dialog) {
                this.f6035o = new z((Dialog) this.f6025j);
            }
            androidx.appcompat.app.a aVar = this.f6035o;
            if (aVar != null) {
                aVar.r(this.f6050v0);
            }
        }
    }

    private boolean u0(t tVar) {
        View view = tVar.f6090i;
        if (view != null) {
            tVar.f6089h = view;
            return true;
        }
        if (tVar.f6091j == null) {
            return false;
        }
        if (this.f6045t == null) {
            this.f6045t = new u();
        }
        View view2 = (View) tVar.a(this.f6045t);
        tVar.f6089h = view2;
        return view2 != null;
    }

    private boolean v0(t tVar) {
        tVar.d(l0());
        tVar.f6088g = new s(tVar.f6093l);
        tVar.f6084c = 81;
        return true;
    }

    private boolean w0(t tVar) {
        Resources.Theme themeNewTheme;
        Context context = this.f6027k;
        int i5 = tVar.f6082a;
        if ((i5 == 0 || i5 == 108) && this.f6041r != null) {
            TypedValue typedValue = new TypedValue();
            Resources.Theme theme = context.getTheme();
            theme.resolveAttribute(R$attr.actionBarTheme, typedValue, true);
            if (typedValue.resourceId != 0) {
                themeNewTheme = context.getResources().newTheme();
                themeNewTheme.setTo(theme);
                themeNewTheme.applyStyle(typedValue.resourceId, true);
                themeNewTheme.resolveAttribute(R$attr.actionBarWidgetTheme, typedValue, true);
            } else {
                theme.resolveAttribute(R$attr.actionBarWidgetTheme, typedValue, true);
                themeNewTheme = null;
            }
            if (typedValue.resourceId != 0) {
                if (themeNewTheme == null) {
                    themeNewTheme = context.getResources().newTheme();
                    themeNewTheme.setTo(theme);
                }
                themeNewTheme.applyStyle(typedValue.resourceId, true);
            }
            if (themeNewTheme != null) {
                androidx.appcompat.view.d dVar = new androidx.appcompat.view.d(context, 0);
                dVar.getTheme().setTo(themeNewTheme);
                context = dVar;
            }
        }
        androidx.appcompat.view.menu.g gVar = new androidx.appcompat.view.menu.g(context);
        gVar.R(this);
        tVar.c(gVar);
        return true;
    }

    private void x0(int i5) {
        this.f6046t0 = (1 << i5) | this.f6046t0;
        if (this.f6044s0) {
            return;
        }
        Q.c0(this.f6029l.getDecorView(), this.f6048u0);
        this.f6044s0 = true;
    }

    boolean A0() {
        boolean z4 = this.f6023Z;
        this.f6023Z = false;
        t tVarQ0 = q0(0, false);
        if (tVarQ0 != null && tVarQ0.f6096o) {
            if (!z4) {
                Z(tVarQ0, true);
            }
            return true;
        }
        androidx.appcompat.view.b bVar = this.f6047u;
        if (bVar != null) {
            bVar.c();
            return true;
        }
        androidx.appcompat.app.a aVarR = r();
        return aVarR != null && aVarR.h();
    }

    @Override // androidx.appcompat.app.f
    public void B() {
        P(true, false);
    }

    boolean B0(int i5, KeyEvent keyEvent) {
        if (i5 == 4) {
            this.f6023Z = (keyEvent.getFlags() & 128) != 0;
        } else if (i5 == 82) {
            C0(0, keyEvent);
            return true;
        }
        return false;
    }

    @Override // androidx.appcompat.app.f
    public void C() {
        androidx.appcompat.app.a aVarR = r();
        if (aVarR != null) {
            aVarR.u(false);
        }
    }

    boolean D0(int i5, KeyEvent keyEvent) {
        androidx.appcompat.app.a aVarR = r();
        if (aVarR != null && aVarR.o(i5, keyEvent)) {
            return true;
        }
        t tVar = this.f6022Y;
        if (tVar != null && L0(tVar, keyEvent.getKeyCode(), keyEvent, 1)) {
            t tVar2 = this.f6022Y;
            if (tVar2 != null) {
                tVar2.f6095n = true;
            }
            return true;
        }
        if (this.f6022Y == null) {
            t tVarQ0 = q0(0, true);
            M0(tVarQ0, keyEvent);
            boolean zL0 = L0(tVarQ0, keyEvent.getKeyCode(), keyEvent, 1);
            tVarQ0.f6094m = false;
            if (zL0) {
                return true;
            }
        }
        return false;
    }

    boolean E0(int i5, KeyEvent keyEvent) {
        if (i5 != 4) {
            if (i5 == 82) {
                F0(0, keyEvent);
                return true;
            }
        } else if (A0()) {
            return true;
        }
        return false;
    }

    @Override // androidx.appcompat.app.f
    public boolean F(int i5) {
        int iO0 = O0(i5);
        if (this.f6019V && iO0 == 108) {
            return false;
        }
        if (this.f6015G && iO0 == 1) {
            this.f6015G = false;
        }
        if (iO0 == 1) {
            W0();
            this.f6019V = true;
            return true;
        }
        if (iO0 == 2) {
            W0();
            this.f6013E = true;
            return true;
        }
        if (iO0 == 5) {
            W0();
            this.f6014F = true;
            return true;
        }
        if (iO0 == 10) {
            W0();
            this.f6017I = true;
            return true;
        }
        if (iO0 == 108) {
            W0();
            this.f6015G = true;
            return true;
        }
        if (iO0 != 109) {
            return this.f6029l.requestFeature(iO0);
        }
        W0();
        this.f6016H = true;
        return true;
    }

    @Override // androidx.appcompat.app.f
    public void G(int i5) {
        h0();
        ViewGroup viewGroup = (ViewGroup) this.f6009B.findViewById(R.id.content);
        viewGroup.removeAllViews();
        LayoutInflater.from(this.f6027k).inflate(i5, viewGroup);
        this.f6031m.c(this.f6029l.getCallback());
    }

    void G0(int i5) {
        androidx.appcompat.app.a aVarR;
        if (i5 != 108 || (aVarR = r()) == null) {
            return;
        }
        aVarR.i(true);
    }

    @Override // androidx.appcompat.app.f
    public void H(View view) {
        h0();
        ViewGroup viewGroup = (ViewGroup) this.f6009B.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view);
        this.f6031m.c(this.f6029l.getCallback());
    }

    void H0(int i5) {
        if (i5 == 108) {
            androidx.appcompat.app.a aVarR = r();
            if (aVarR != null) {
                aVarR.i(false);
                return;
            }
            return;
        }
        if (i5 == 0) {
            t tVarQ0 = q0(i5, true);
            if (tVarQ0.f6096o) {
                Z(tVarQ0, false);
            }
        }
    }

    @Override // androidx.appcompat.app.f
    public void I(View view, ViewGroup.LayoutParams layoutParams) {
        h0();
        ViewGroup viewGroup = (ViewGroup) this.f6009B.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view, layoutParams);
        this.f6031m.c(this.f6029l.getCallback());
    }

    /* JADX WARN: Code duplicated, block: B:13:0x002c  */
    @Override // androidx.appcompat.app.f
    public void J(OnBackInvokedDispatcher onBackInvokedDispatcher) {
        OnBackInvokedCallback onBackInvokedCallback;
        super.J(onBackInvokedDispatcher);
        OnBackInvokedDispatcher onBackInvokedDispatcher2 = this.f6008A0;
        if (onBackInvokedDispatcher2 != null && (onBackInvokedCallback = this.f6010B0) != null) {
            m.c(onBackInvokedDispatcher2, onBackInvokedCallback);
            this.f6010B0 = null;
        }
        if (onBackInvokedDispatcher == null) {
            Object obj = this.f6025j;
            if (!(obj instanceof Activity) || ((Activity) obj).getWindow() == null) {
                this.f6008A0 = onBackInvokedDispatcher;
            } else {
                this.f6008A0 = m.a((Activity) this.f6025j);
            }
        } else {
            this.f6008A0 = onBackInvokedDispatcher;
        }
        a1();
    }

    @Override // androidx.appcompat.app.f
    public void K(Toolbar toolbar) {
        if (this.f6025j instanceof Activity) {
            androidx.appcompat.app.a aVarR = r();
            if (aVarR instanceof z) {
                throw new IllegalStateException("This Activity already has an action bar supplied by the window decor. Do not request Window.FEATURE_SUPPORT_ACTION_BAR and set windowActionBar to false in your theme to use a Toolbar instead.");
            }
            this.f6037p = null;
            if (aVarR != null) {
                aVarR.n();
            }
            this.f6035o = null;
            if (toolbar != null) {
                w wVar = new w(toolbar, r0(), this.f6031m);
                this.f6035o = wVar;
                this.f6031m.e(wVar.f6127c);
                toolbar.setBackInvokedCallbackEnabled(true);
            } else {
                this.f6031m.e(null);
            }
            t();
        }
    }

    final androidx.appcompat.app.a K0() {
        return this.f6035o;
    }

    @Override // androidx.appcompat.app.f
    public void L(int i5) {
        this.f6034n0 = i5;
    }

    @Override // androidx.appcompat.app.f
    public final void M(CharSequence charSequence) {
        this.f6039q = charSequence;
        E e5 = this.f6041r;
        if (e5 != null) {
            e5.setWindowTitle(charSequence);
            return;
        }
        if (K0() != null) {
            K0().w(charSequence);
            return;
        }
        TextView textView = this.f6011C;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    void P0(Configuration configuration, p047j0.h hVar) {
        k.d(configuration, hVar);
    }

    public boolean Q() {
        return O(true);
    }

    void Q0(p047j0.h hVar) {
        k.c(hVar);
    }

    final boolean R0() {
        ViewGroup viewGroup;
        return this.f6007A && (viewGroup = this.f6009B) != null && Q.P(viewGroup);
    }

    p047j0.h T(Context context) {
        p047j0.h hVarQ;
        if (Build.VERSION.SDK_INT >= 33 || (hVarQ = androidx.appcompat.app.f.q()) == null) {
            return null;
        }
        p047j0.h hVarP0 = p0(context.getApplicationContext().getResources().getConfiguration());
        p047j0.h hVarB = v.b(hVarQ, hVarP0);
        return hVarB.e() ? hVarP0 : hVarB;
    }

    boolean T0() {
        if (this.f6008A0 == null) {
            return false;
        }
        t tVarQ0 = q0(0, false);
        return (tVarQ0 != null && tVarQ0.f6096o) || this.f6047u != null;
    }

    public androidx.appcompat.view.b U0(androidx.appcompat.view.b.a aVar) {
        androidx.appcompat.app.d dVar;
        if (aVar == null) {
            throw new IllegalArgumentException("ActionMode callback can not be null.");
        }
        androidx.appcompat.view.b bVar = this.f6047u;
        if (bVar != null) {
            bVar.c();
        }
        h hVar = new h(aVar);
        androidx.appcompat.app.a aVarR = r();
        if (aVarR != null) {
            androidx.appcompat.view.b bVarX = aVarR.x(hVar);
            this.f6047u = bVarX;
            if (bVarX != null && (dVar = this.f6033n) != null) {
                dVar.j0(bVarX);
            }
        }
        if (this.f6047u == null) {
            this.f6047u = V0(hVar);
        }
        a1();
        return this.f6047u;
    }

    void V(int i5, t tVar, Menu menu) {
        if (menu == null) {
            if (tVar == null && i5 >= 0) {
                t[] tVarArr = this.f6021X;
                if (i5 < tVarArr.length) {
                    tVar = tVarArr[i5];
                }
            }
            if (tVar != null) {
                menu = tVar.f6091j;
            }
        }
        if ((tVar == null || tVar.f6096o) && !this.f6028k0) {
            this.f6031m.d(this.f6029l.getCallback(), i5, menu);
        }
    }

    androidx.appcompat.view.b V0(androidx.appcompat.view.b.a aVar) {
        androidx.appcompat.view.b bVarX0;
        Context dVar;
        androidx.appcompat.app.d dVar2;
        g0();
        androidx.appcompat.view.b bVar = this.f6047u;
        if (bVar != null) {
            bVar.c();
        }
        if (!(aVar instanceof h)) {
            aVar = new h(aVar);
        }
        androidx.appcompat.app.d dVar3 = this.f6033n;
        if (dVar3 == null || this.f6028k0) {
            bVarX0 = null;
        } else {
            try {
                bVarX0 = dVar3.x0(aVar);
            } catch (AbstractMethodError unused) {
                bVarX0 = null;
            }
        }
        if (bVarX0 != null) {
            this.f6047u = bVarX0;
        } else {
            if (this.f6049v == null) {
                if (this.f6018J) {
                    TypedValue typedValue = new TypedValue();
                    Resources.Theme theme = this.f6027k.getTheme();
                    theme.resolveAttribute(R$attr.actionBarTheme, typedValue, true);
                    if (typedValue.resourceId != 0) {
                        Resources.Theme themeNewTheme = this.f6027k.getResources().newTheme();
                        themeNewTheme.setTo(theme);
                        themeNewTheme.applyStyle(typedValue.resourceId, true);
                        dVar = new androidx.appcompat.view.d(this.f6027k, 0);
                        dVar.getTheme().setTo(themeNewTheme);
                    } else {
                        dVar = this.f6027k;
                    }
                    this.f6049v = new ActionBarContextView(dVar);
                    PopupWindow popupWindow = new PopupWindow(dVar, (AttributeSet) null, R$attr.actionModePopupWindowStyle);
                    this.f6051w = popupWindow;
                    androidx.core.widget.h.b(popupWindow, 2);
                    this.f6051w.setContentView(this.f6049v);
                    this.f6051w.setWidth(-1);
                    dVar.getTheme().resolveAttribute(R$attr.actionBarSize, typedValue, true);
                    this.f6049v.setContentHeight(TypedValue.complexToDimensionPixelSize(typedValue.data, dVar.getResources().getDisplayMetrics()));
                    this.f6051w.setHeight(-2);
                    this.f6053x = new d();
                } else {
                    ViewStubCompat viewStubCompat = (ViewStubCompat) this.f6009B.findViewById(R$id.action_mode_bar_stub);
                    if (viewStubCompat != null) {
                        viewStubCompat.setLayoutInflater(LayoutInflater.from(l0()));
                        this.f6049v = (ActionBarContextView) viewStubCompat.a();
                    }
                }
            }
            if (this.f6049v != null) {
                g0();
                this.f6049v.k();
                androidx.appcompat.view.e eVar = new androidx.appcompat.view.e(this.f6049v.getContext(), this.f6049v, aVar, this.f6051w == null);
                if (aVar.b(eVar, eVar.e())) {
                    eVar.k();
                    this.f6049v.h(eVar);
                    this.f6047u = eVar;
                    if (R0()) {
                        this.f6049v.setAlpha(0.0f);
                        a0 a0VarB = Q.e(this.f6049v).b(1.0f);
                        this.f6055y = a0VarB;
                        a0VarB.i(new e());
                    } else {
                        this.f6049v.setAlpha(1.0f);
                        this.f6049v.setVisibility(0);
                        if (this.f6049v.getParent() instanceof View) {
                            Q.h0((View) this.f6049v.getParent());
                        }
                    }
                    if (this.f6051w != null) {
                        this.f6029l.getDecorView().post(this.f6053x);
                    }
                } else {
                    this.f6047u = null;
                }
            }
        }
        androidx.appcompat.view.b bVar2 = this.f6047u;
        if (bVar2 != null && (dVar2 = this.f6033n) != null) {
            dVar2.j0(bVar2);
        }
        a1();
        return this.f6047u;
    }

    void W(androidx.appcompat.view.menu.g gVar) {
        if (this.f6020W) {
            return;
        }
        this.f6020W = true;
        this.f6041r.l();
        Window.Callback callbackS0 = s0();
        if (callbackS0 != null && !this.f6028k0) {
            callbackS0.onPanelClosed(108, gVar);
        }
        this.f6020W = false;
    }

    void Y(int i5) {
        Z(q0(i5, true), true);
    }

    void Z(t tVar, boolean z4) {
        ViewGroup viewGroup;
        E e5;
        if (z4 && tVar.f6082a == 0 && (e5 = this.f6041r) != null && e5.e()) {
            W(tVar.f6091j);
            return;
        }
        WindowManager windowManager = (WindowManager) this.f6027k.getSystemService("window");
        if (windowManager != null && tVar.f6096o && (viewGroup = tVar.f6088g) != null) {
            windowManager.removeView(viewGroup);
            if (z4) {
                V(tVar.f6082a, tVar, null);
            }
        }
        tVar.f6094m = false;
        tVar.f6095n = false;
        tVar.f6096o = false;
        tVar.f6089h = null;
        tVar.f6098q = true;
        if (this.f6022Y == tVar) {
            this.f6022Y = null;
        }
        if (tVar.f6082a == 0) {
            a1();
        }
    }

    @Override // androidx.appcompat.view.menu.g.a
    public boolean a(androidx.appcompat.view.menu.g gVar, MenuItem menuItem) {
        t tVarJ0;
        Window.Callback callbackS0 = s0();
        if (callbackS0 == null || this.f6028k0 || (tVarJ0 = j0(gVar.D())) == null) {
            return false;
        }
        return callbackS0.onMenuItemSelected(tVarJ0.f6082a, menuItem);
    }

    void a1() {
        OnBackInvokedCallback onBackInvokedCallback;
        if (Build.VERSION.SDK_INT >= 33) {
            boolean zT0 = T0();
            if (zT0 && this.f6010B0 == null) {
                this.f6010B0 = m.b(this.f6008A0, this);
            } else {
                if (zT0 || (onBackInvokedCallback = this.f6010B0) == null) {
                    return;
                }
                m.c(this.f6008A0, onBackInvokedCallback);
            }
        }
    }

    @Override // androidx.appcompat.view.menu.g.a
    public void b(androidx.appcompat.view.menu.g gVar) {
        N0(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public View c0(View view, String str, Context context, AttributeSet attributeSet) {
        boolean z4;
        boolean zS0 = false;
        if (this.f6056y0 == null) {
            String string = this.f6027k.obtainStyledAttributes(R$styleable.AppCompatTheme).getString(R$styleable.AppCompatTheme_viewInflaterClass);
            if (string == null) {
                this.f6056y0 = new androidx.appcompat.app.q();
            } else {
                try {
                    this.f6056y0 = (androidx.appcompat.app.q) this.f6027k.getClassLoader().loadClass(string).getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                } catch (Throwable th) {
                    Log.i("AppCompatDelegate", "Failed to instantiate custom view inflater " + string + ". Falling back to default.", th);
                    this.f6056y0 = new androidx.appcompat.app.q();
                }
            }
        }
        boolean z5 = f6003D0;
        if (z5) {
            if (this.f6058z0 == null) {
                this.f6058z0 = new androidx.appcompat.app.u();
            }
            if (this.f6058z0.a(attributeSet)) {
                z4 = true;
            } else {
                if (!(attributeSet instanceof XmlPullParser)) {
                    zS0 = S0((ViewParent) view);
                } else if (((XmlPullParser) attributeSet).getDepth() > 1) {
                    zS0 = true;
                }
                z4 = zS0;
            }
        } else {
            z4 = zS0;
        }
        return this.f6056y0.r(view, str, context, attributeSet, z4, z5, true, e0.c());
    }

    final int c1(f0 f0Var, Rect rect) {
        int iK;
        boolean z4;
        boolean z5;
        if (f0Var != null) {
            iK = f0Var.k();
        } else {
            iK = rect != null ? rect.top : 0;
        }
        ActionBarContextView actionBarContextView = this.f6049v;
        if (actionBarContextView == null || !(actionBarContextView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            z4 = false;
        } else {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f6049v.getLayoutParams();
            boolean z6 = true;
            if (this.f6049v.isShown()) {
                if (this.f6052w0 == null) {
                    this.f6052w0 = new Rect();
                    this.f6054x0 = new Rect();
                }
                Rect rect2 = this.f6052w0;
                Rect rect3 = this.f6054x0;
                if (f0Var == null) {
                    rect2.set(rect);
                } else {
                    rect2.set(f0Var.i(), f0Var.k(), f0Var.j(), f0Var.h());
                }
                androidx.appcompat.widget.f0.a(this.f6009B, rect2, rect3);
                int i5 = rect2.top;
                int i6 = rect2.left;
                int i7 = rect2.right;
                f0 f0VarE = Q.E(this.f6009B);
                int i8 = f0VarE == null ? 0 : f0VarE.i();
                int iJ = f0VarE == null ? 0 : f0VarE.j();
                if (marginLayoutParams.topMargin == i5 && marginLayoutParams.leftMargin == i6 && marginLayoutParams.rightMargin == i7) {
                    z5 = false;
                } else {
                    marginLayoutParams.topMargin = i5;
                    marginLayoutParams.leftMargin = i6;
                    marginLayoutParams.rightMargin = i7;
                    z5 = true;
                }
                if (i5 <= 0 || this.f6012D != null) {
                    View view = this.f6012D;
                    if (view != null) {
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                        int i9 = marginLayoutParams2.height;
                        int i10 = marginLayoutParams.topMargin;
                        if (i9 != i10 || marginLayoutParams2.leftMargin != i8 || marginLayoutParams2.rightMargin != iJ) {
                            marginLayoutParams2.height = i10;
                            marginLayoutParams2.leftMargin = i8;
                            marginLayoutParams2.rightMargin = iJ;
                            this.f6012D.setLayoutParams(marginLayoutParams2);
                        }
                    }
                } else {
                    View view2 = new View(this.f6027k);
                    this.f6012D = view2;
                    view2.setVisibility(8);
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, marginLayoutParams.topMargin, 51);
                    layoutParams.leftMargin = i8;
                    layoutParams.rightMargin = iJ;
                    this.f6009B.addView(this.f6012D, -1, layoutParams);
                }
                View view3 = this.f6012D;
                z6 = view3 != null;
                if (z6 && view3.getVisibility() != 0) {
                    d1(this.f6012D);
                }
                if (!this.f6017I && z6) {
                    iK = 0;
                }
                z4 = z6;
                z6 = z5;
            } else if (marginLayoutParams.topMargin != 0) {
                marginLayoutParams.topMargin = 0;
                z4 = false;
            } else {
                z4 = false;
                z6 = false;
            }
            if (z6) {
                this.f6049v.setLayoutParams(marginLayoutParams);
            }
        }
        View view4 = this.f6012D;
        if (view4 != null) {
            view4.setVisibility(z4 ? 0 : 8);
        }
        return iK;
    }

    void d0() {
        androidx.appcompat.view.menu.g gVar;
        E e5 = this.f6041r;
        if (e5 != null) {
            e5.l();
        }
        if (this.f6051w != null) {
            this.f6029l.getDecorView().removeCallbacks(this.f6053x);
            if (this.f6051w.isShowing()) {
                try {
                    this.f6051w.dismiss();
                } catch (IllegalArgumentException unused) {
                }
            }
            this.f6051w = null;
        }
        g0();
        t tVarQ0 = q0(0, false);
        if (tVarQ0 == null || (gVar = tVarQ0.f6091j) == null) {
            return;
        }
        gVar.close();
    }

    @Override // androidx.appcompat.app.f
    public void e(View view, ViewGroup.LayoutParams layoutParams) {
        h0();
        ((ViewGroup) this.f6009B.findViewById(R.id.content)).addView(view, layoutParams);
        this.f6031m.c(this.f6029l.getCallback());
    }

    boolean e0(KeyEvent keyEvent) {
        View decorView;
        Object obj = this.f6025j;
        if (((obj instanceof C1310t.a) || (obj instanceof androidx.appcompat.app.o)) && (decorView = this.f6029l.getDecorView()) != null && C1310t.a(decorView, keyEvent)) {
            return true;
        }
        if (keyEvent.getKeyCode() == 82 && this.f6031m.b(this.f6029l.getCallback(), keyEvent)) {
            return true;
        }
        int keyCode = keyEvent.getKeyCode();
        return keyEvent.getAction() == 0 ? B0(keyCode, keyEvent) : E0(keyCode, keyEvent);
    }

    void f0(int i5) {
        t tVarQ0;
        t tVarQ1 = q0(i5, true);
        if (tVarQ1.f6091j != null) {
            Bundle bundle = new Bundle();
            tVarQ1.f6091j.Q(bundle);
            if (bundle.size() > 0) {
                tVarQ1.f6100s = bundle;
            }
            tVarQ1.f6091j.d0();
            tVarQ1.f6091j.clear();
        }
        tVarQ1.f6099r = true;
        tVarQ1.f6098q = true;
        if ((i5 != 108 && i5 != 0) || this.f6041r == null || (tVarQ0 = q0(0, false)) == null) {
            return;
        }
        tVarQ0.f6094m = false;
        M0(tVarQ0, null);
    }

    @Override // androidx.appcompat.app.f
    public Context g(Context context) {
        g gVar;
        Context context2;
        this.f6024i0 = true;
        int iZ0 = z0(context, U());
        if (androidx.appcompat.app.f.u(context)) {
            androidx.appcompat.app.f.N(context);
        }
        p047j0.h hVarT = T(context);
        if (f6006G0 && (context instanceof ContextThemeWrapper)) {
            gVar = this;
            context2 = context;
            try {
                r.a((ContextThemeWrapper) context2, gVar.a0(context2, iZ0, hVarT, null, false));
                return context2;
            } catch (IllegalStateException unused) {
            }
        } else {
            gVar = this;
            context2 = context;
        }
        if (context2 instanceof androidx.appcompat.view.d) {
            try {
                ((androidx.appcompat.view.d) context2).a(gVar.a0(context2, iZ0, hVarT, null, false));
                return context2;
            } catch (IllegalStateException unused2) {
            }
        }
        if (!f6005F0) {
            return super.g(context2);
        }
        Configuration configuration = new Configuration();
        configuration.uiMode = -1;
        configuration.fontScale = 0.0f;
        Configuration configuration2 = i.a(context2, configuration).getResources().getConfiguration();
        Configuration configuration3 = context2.getResources().getConfiguration();
        configuration2.uiMode = configuration3.uiMode;
        Configuration configurationA0 = gVar.a0(context2, iZ0, hVarT, !configuration2.equals(configuration3) ? k0(configuration2, configuration3) : null, true);
        androidx.appcompat.view.d dVar = new androidx.appcompat.view.d(context2, R$style.Theme_AppCompat_Empty);
        dVar.a(configurationA0);
        try {
            if (context2.getTheme() != null) {
                p007b0.f.C0140f.a(dVar.getTheme());
            }
        } catch (NullPointerException unused3) {
        }
        return super.g(dVar);
    }

    void g0() {
        a0 a0Var = this.f6055y;
        if (a0Var != null) {
            a0Var.c();
        }
    }

    @Override // androidx.appcompat.app.f
    public <T extends View> T j(int i5) {
        h0();
        return (T) this.f6029l.findViewById(i5);
    }

    t j0(Menu menu) {
        t[] tVarArr = this.f6021X;
        int length = tVarArr != null ? tVarArr.length : 0;
        for (int i5 = 0; i5 < length; i5++) {
            t tVar = tVarArr[i5];
            if (tVar != null && tVar.f6091j == menu) {
                return tVar;
            }
        }
        return null;
    }

    @Override // androidx.appcompat.app.f
    public Context l() {
        return this.f6027k;
    }

    final Context l0() {
        androidx.appcompat.app.a aVarR = r();
        Context contextK = aVarR != null ? aVarR.k() : null;
        return contextK == null ? this.f6027k : contextK;
    }

    @Override // androidx.appcompat.app.f
    public int n() {
        return this.f6032m0;
    }

    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        return c0(view, str, context, attributeSet);
    }

    @Override // androidx.appcompat.app.f
    public MenuInflater p() {
        if (this.f6037p == null) {
            t0();
            androidx.appcompat.app.a aVar = this.f6035o;
            this.f6037p = new androidx.appcompat.view.g(aVar != null ? aVar.k() : this.f6027k);
        }
        return this.f6037p;
    }

    p047j0.h p0(Configuration configuration) {
        return k.b(configuration);
    }

    protected t q0(int i5, boolean z4) {
        t[] tVarArr = this.f6021X;
        if (tVarArr == null || tVarArr.length <= i5) {
            t[] tVarArr2 = new t[i5 + 1];
            if (tVarArr != null) {
                System.arraycopy(tVarArr, 0, tVarArr2, 0, tVarArr.length);
            }
            this.f6021X = tVarArr2;
            tVarArr = tVarArr2;
        }
        t tVar = tVarArr[i5];
        if (tVar != null) {
            return tVar;
        }
        t tVar2 = new t(i5);
        tVarArr[i5] = tVar2;
        return tVar2;
    }

    @Override // androidx.appcompat.app.f
    public androidx.appcompat.app.a r() {
        t0();
        return this.f6035o;
    }

    final CharSequence r0() {
        Object obj = this.f6025j;
        return obj instanceof Activity ? ((Activity) obj).getTitle() : this.f6039q;
    }

    @Override // androidx.appcompat.app.f
    public void s() {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.f6027k);
        if (layoutInflaterFrom.getFactory() == null) {
            C1311u.a(layoutInflaterFrom, this);
        } else {
            if (layoutInflaterFrom.getFactory2() instanceof g) {
                return;
            }
            Log.i("AppCompatDelegate", "The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's");
        }
    }

    final Window.Callback s0() {
        return this.f6029l.getCallback();
    }

    @Override // androidx.appcompat.app.f
    public void t() {
        if (K0() == null || r().l()) {
            return;
        }
        x0(0);
    }

    @Override // androidx.appcompat.app.f
    public void v(Configuration configuration) {
        androidx.appcompat.app.a aVarR;
        if (this.f6015G && this.f6007A && (aVarR = r()) != null) {
            aVarR.m(configuration);
        }
        C0784k.b().g(this.f6027k);
        this.f6030l0 = new Configuration(this.f6027k.getResources().getConfiguration());
        P(false, false);
    }

    @Override // androidx.appcompat.app.f
    public void w(Bundle bundle) {
        String strC;
        this.f6024i0 = true;
        O(false);
        i0();
        Object obj = this.f6025j;
        if (obj instanceof Activity) {
            try {
                strC = androidx.core.app.g.c((Activity) obj);
            } catch (IllegalArgumentException unused) {
                strC = null;
            }
            if (strC != null) {
                androidx.appcompat.app.a aVarK0 = K0();
                if (aVarK0 == null) {
                    this.f6050v0 = true;
                } else {
                    aVarK0.r(true);
                }
            }
            androidx.appcompat.app.f.d(this);
        }
        this.f6030l0 = new Configuration(this.f6027k.getResources().getConfiguration());
        this.f6026j0 = true;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0045  */
    @Override // androidx.appcompat.app.f
    public void x() {
        if (this.f6025j instanceof Activity) {
            androidx.appcompat.app.f.D(this);
        }
        if (this.f6044s0) {
            this.f6029l.getDecorView().removeCallbacks(this.f6048u0);
        }
        this.f6028k0 = true;
        if (this.f6032m0 != -100) {
            Object obj = this.f6025j;
            if ((obj instanceof Activity) && ((Activity) obj).isChangingConfigurations()) {
                f6002C0.put(this.f6025j.getClass().getName(), Integer.valueOf(this.f6032m0));
            } else {
                f6002C0.remove(this.f6025j.getClass().getName());
            }
        } else {
            f6002C0.remove(this.f6025j.getClass().getName());
        }
        androidx.appcompat.app.a aVar = this.f6035o;
        if (aVar != null) {
            aVar.n();
        }
        X();
    }

    @Override // androidx.appcompat.app.f
    public void y(Bundle bundle) {
        h0();
    }

    public boolean y0() {
        return this.f6057z;
    }

    @Override // androidx.appcompat.app.f
    public void z() {
        androidx.appcompat.app.a aVarR = r();
        if (aVarR != null) {
            aVarR.u(true);
        }
    }

    int z0(Context context, int i5) {
        if (i5 == -100) {
            return -1;
        }
        if (i5 != -1) {
            if (i5 == 0) {
                if (((UiModeManager) context.getApplicationContext().getSystemService("uimode")).getNightMode() == 0) {
                    return -1;
                }
                return o0(context).c();
            }
            if (i5 != 1 && i5 != 2) {
                if (i5 == 3) {
                    return n0(context).c();
                }
                throw new IllegalStateException("Unknown value set for night mode. Please use one of the MODE_NIGHT values from AppCompatDelegate.");
            }
        }
        return i5;
    }

    g(Dialog dialog, androidx.appcompat.app.d dVar) {
        this(dialog.getContext(), dialog.getWindow(), dVar, dialog);
    }

    @Override // android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }

    private g(Context context, Window window, androidx.appcompat.app.d dVar, Object obj) {
        S.k<String, Integer> kVar;
        Integer num;
        androidx.appcompat.app.c cVarX0;
        this.f6055y = null;
        this.f6057z = true;
        this.f6032m0 = -100;
        this.f6048u0 = new a();
        this.f6027k = context;
        this.f6033n = dVar;
        this.f6025j = obj;
        if (this.f6032m0 == -100 && (obj instanceof Dialog) && (cVarX0 = X0()) != null) {
            this.f6032m0 = cVarX0.e1().n();
        }
        if (this.f6032m0 == -100 && (num = (kVar = f6002C0).get(obj.getClass().getName())) != null) {
            this.f6032m0 = num.intValue();
            kVar.remove(obj.getClass().getName());
        }
        if (window != null) {
            S(window);
        }
        C0784k.h();
    }

    /* JADX INFO: compiled from: AppCompatDelegateImpl.java */
    class c implements ContentFrameLayout.a {
        c() {
        }

        @Override // androidx.appcompat.widget.ContentFrameLayout.a
        public void onDetachedFromWindow() {
            g.this.d0();
        }

        @Override // androidx.appcompat.widget.ContentFrameLayout.a
        public void a() {
        }
    }

    @Override // androidx.appcompat.app.f
    public void A(Bundle bundle) {
    }

    void I0(ViewGroup viewGroup) {
    }
}
