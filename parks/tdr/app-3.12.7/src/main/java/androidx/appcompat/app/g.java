package androidx.appcompat.app;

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
import androidx.appcompat.widget.C2257k;
import androidx.appcompat.widget.ContentFrameLayout;
import androidx.appcompat.widget.E;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.ViewStubCompat;
import androidx.appcompat.widget.Y;
import androidx.appcompat.widget.e0;
import androidx.p013lifecycle.AbstractC2335h;
import androidx.p013lifecycle.InterfaceC2340m;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import org.xmlpull.v1.XmlPullParser;
import p159m0.C4524t;
import p159m0.C4525u;
import p159m0.G;
import p159m0.Q;
import p159m0.a0;
import p159m0.c0;
import p159m0.f0;

/* JADX INFO: compiled from: AppCompatDelegateImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
class g extends androidx.appcompat.app.f implements androidx.appcompat.view.menu.g.a, LayoutInflater.Factory2 {

    /* JADX INFO: renamed from: C0, reason: collision with root package name */
    private static final S.k<String, Integer> f15354C0 = new S.k<>();

    /* JADX INFO: renamed from: D0, reason: collision with root package name */
    private static final boolean f15355D0 = false;

    /* JADX INFO: renamed from: E0, reason: collision with root package name */
    private static final int[] f15356E0 = {R.attr.windowBackground};

    /* JADX INFO: renamed from: F0, reason: collision with root package name */
    private static final boolean f15357F0 = !"robolectric".equals(Build.FINGERPRINT);

    /* JADX INFO: renamed from: G0, reason: collision with root package name */
    private static final boolean f15358G0 = true;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private boolean f15359A;

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    private OnBackInvokedDispatcher f15360A0;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    ViewGroup f15361B;

    /* JADX INFO: renamed from: B0, reason: collision with root package name */
    private OnBackInvokedCallback f15362B0;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private TextView f15363C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private View f15364D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private boolean f15365E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private boolean f15366F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    boolean f15367G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    boolean f15368H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    boolean f15369I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    boolean f15370J;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    boolean f15371V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private boolean f15372W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    private t[] f15373X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    private t f15374Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    private boolean f15375Z;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private boolean f15376i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final Object f15377j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private boolean f15378j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final Context f15379k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    boolean f15380k0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    Window f15381l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private Configuration f15382l0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private n f15383m;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private int f15384m0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    final androidx.appcompat.app.d f15385n;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private int f15386n0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    androidx.appcompat.app.a f15387o;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private int f15388o0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    MenuInflater f15389p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private boolean f15390p0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private CharSequence f15391q;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private p f15392q0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private E f15393r;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private p f15394r0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private C0187g f15395s;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    boolean f15396s0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private u f15397t;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    int f15398t0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    androidx.appcompat.view.b f15399u;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private final Runnable f15400u0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    ActionBarContextView f15401v;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    private boolean f15402v0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    PopupWindow f15403w;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    private Rect f15404w0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    Runnable f15405x;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    private Rect f15406x0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    a0 f15407y;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    private androidx.appcompat.app.q f15408y0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f15409z;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    private androidx.appcompat.app.u f15410z0;

    /* JADX INFO: compiled from: AppCompatDelegateImpl.java */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            g gVar = g.this;
            if ((gVar.f15398t0 & 1) != 0) {
                gVar.f0(0);
            }
            g gVar2 = g.this;
            if ((gVar2.f15398t0 & 4096) != 0) {
                gVar2.f0(108);
            }
            g gVar3 = g.this;
            gVar3.f15396s0 = false;
            gVar3.f15398t0 = 0;
        }
    }

    /* JADX INFO: compiled from: AppCompatDelegateImpl.java */
    class b implements G {
        b() {
        }

        @Override // p159m0.G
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

            @Override // p159m0.b0
            public void b(View view) {
                g.this.f15401v.setAlpha(1.0f);
                g.this.f15407y.i(null);
                g.this.f15407y = null;
            }

            @Override // p159m0.c0, p159m0.b0
            public void c(View view) {
                g.this.f15401v.setVisibility(0);
            }
        }

        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            g gVar = g.this;
            gVar.f15403w.showAtLocation(gVar.f15401v, 55, 0, 0);
            g.this.g0();
            if (!g.this.R0()) {
                g.this.f15401v.setAlpha(1.0f);
                g.this.f15401v.setVisibility(0);
            } else {
                g.this.f15401v.setAlpha(0.0f);
                g gVar2 = g.this;
                gVar2.f15407y = Q.e(gVar2.f15401v).b(1.0f);
                g.this.f15407y.i(new a());
            }
        }
    }

    /* JADX INFO: compiled from: AppCompatDelegateImpl.java */
    class e extends c0 {
        e() {
        }

        @Override // p159m0.b0
        public void b(View view) {
            g.this.f15401v.setAlpha(1.0f);
            g.this.f15407y.i(null);
            g.this.f15407y = null;
        }

        @Override // p159m0.c0, p159m0.b0
        public void c(View view) {
            g.this.f15401v.setVisibility(0);
            if (g.this.f15401v.getParent() instanceof View) {
                Q.h0((View) g.this.f15401v.getParent());
            }
        }
    }

    /* JADX INFO: compiled from: AppCompatDelegateImpl.java */
    interface f {
        boolean a(int i10);

        View onCreatePanelView(int i10);
    }

    /* JADX INFO: renamed from: androidx.appcompat.app.g$g, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AppCompatDelegateImpl.java */
    private final class C0187g implements androidx.appcompat.view.menu.m.a {
        C0187g() {
        }

        @Override // androidx.appcompat.view.menu.m.a
        public void b(androidx.appcompat.view.menu.g gVar, boolean z10) {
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
        private androidx.appcompat.view.b.a f15418a;

        /* JADX INFO: compiled from: AppCompatDelegateImpl.java */
        class a extends c0 {
            a() {
            }

            @Override // p159m0.b0
            public void b(View view) {
                g.this.f15401v.setVisibility(8);
                g gVar = g.this;
                PopupWindow popupWindow = gVar.f15403w;
                if (popupWindow != null) {
                    popupWindow.dismiss();
                } else if (gVar.f15401v.getParent() instanceof View) {
                    Q.h0((View) g.this.f15401v.getParent());
                }
                g.this.f15401v.k();
                g.this.f15407y.i(null);
                g gVar2 = g.this;
                gVar2.f15407y = null;
                Q.h0(gVar2.f15361B);
            }
        }

        public h(androidx.appcompat.view.b.a aVar) {
            this.f15418a = aVar;
        }

        @Override // androidx.appcompat.view.b.a
        public void a(androidx.appcompat.view.b bVar) {
            this.f15418a.a(bVar);
            g gVar = g.this;
            if (gVar.f15403w != null) {
                gVar.f15381l.getDecorView().removeCallbacks(g.this.f15405x);
            }
            g gVar2 = g.this;
            if (gVar2.f15401v != null) {
                gVar2.g0();
                g gVar3 = g.this;
                gVar3.f15407y = Q.e(gVar3.f15401v).b(0.0f);
                g.this.f15407y.i(new a());
            }
            g gVar4 = g.this;
            androidx.appcompat.app.d dVar = gVar4.f15385n;
            if (dVar != null) {
                dVar.p0(gVar4.f15399u);
            }
            g gVar5 = g.this;
            gVar5.f15399u = null;
            Q.h0(gVar5.f15361B);
            g.this.a1();
        }

        @Override // androidx.appcompat.view.b.a
        public boolean b(androidx.appcompat.view.b bVar, Menu menu) {
            return this.f15418a.b(bVar, menu);
        }

        @Override // androidx.appcompat.view.b.a
        public boolean c(androidx.appcompat.view.b bVar, MenuItem menuItem) {
            return this.f15418a.c(bVar, menuItem);
        }

        @Override // androidx.appcompat.view.b.a
        public boolean d(androidx.appcompat.view.b bVar, Menu menu) {
            Q.h0(g.this.f15361B);
            return this.f15418a.d(bVar, menu);
        }
    }

    /* JADX INFO: compiled from: AppCompatDelegateImpl.java */
    static class i {
        static Context a(Context context, Configuration configuration) {
            return context.createConfigurationContext(configuration);
        }

        static void b(Configuration configuration, Configuration configuration2, Configuration configuration3) {
            int i10 = configuration.densityDpi;
            int i11 = configuration2.densityDpi;
            if (i10 != i11) {
                configuration3.densityDpi = i11;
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

        static p106i0.h b(Configuration configuration) {
            return p106i0.h.b(configuration.getLocales().toLanguageTags());
        }

        public static void c(p106i0.h hVar) {
            LocaleList.setDefault(LocaleList.forLanguageTags(hVar.g()));
        }

        static void d(Configuration configuration, p106i0.h hVar) {
            configuration.setLocales(LocaleList.forLanguageTags(hVar.g()));
        }
    }

    /* JADX INFO: compiled from: AppCompatDelegateImpl.java */
    static class l {
        static void a(Configuration configuration, Configuration configuration2, Configuration configuration3) {
            int i10 = configuration.colorMode & 3;
            int i11 = configuration2.colorMode;
            if (i10 != (i11 & 3)) {
                configuration3.colorMode |= i11 & 3;
            }
            int i12 = configuration.colorMode & 12;
            int i13 = configuration2.colorMode;
            if (i12 != (i13 & 12)) {
                configuration3.colorMode |= i13 & 12;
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
        private f f15421b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f15422c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f15423d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f15424e;

        n(Window.Callback callback) {
            super(callback);
        }

        public boolean b(Window.Callback callback, KeyEvent keyEvent) {
            try {
                this.f15423d = true;
                return callback.dispatchKeyEvent(keyEvent);
            } finally {
                this.f15423d = false;
            }
        }

        public void c(Window.Callback callback) {
            try {
                this.f15422c = true;
                callback.onContentChanged();
            } finally {
                this.f15422c = false;
            }
        }

        public void d(Window.Callback callback, int i10, Menu menu) {
            try {
                this.f15424e = true;
                callback.onPanelClosed(i10, menu);
            } finally {
                this.f15424e = false;
            }
        }

        @Override // androidx.appcompat.view.i, android.view.Window.Callback
        public boolean dispatchKeyEvent(KeyEvent keyEvent) {
            if (this.f15423d) {
                return a().dispatchKeyEvent(keyEvent);
            }
            return g.this.e0(keyEvent) || super.dispatchKeyEvent(keyEvent);
        }

        @Override // androidx.appcompat.view.i, android.view.Window.Callback
        public boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
            return super.dispatchKeyShortcutEvent(keyEvent) || g.this.D0(keyEvent.getKeyCode(), keyEvent);
        }

        void e(f fVar) {
            this.f15421b = fVar;
        }

        final ActionMode f(ActionMode.Callback callback) {
            androidx.appcompat.view.f.a aVar = new androidx.appcompat.view.f.a(g.this.f15379k, callback);
            androidx.appcompat.view.b bVarU0 = g.this.U0(aVar);
            if (bVarU0 != null) {
                return aVar.e(bVarU0);
            }
            return null;
        }

        @Override // android.view.Window.Callback
        public void onContentChanged() {
            if (this.f15422c) {
                a().onContentChanged();
            }
        }

        @Override // androidx.appcompat.view.i, android.view.Window.Callback
        public boolean onCreatePanelMenu(int i10, Menu menu) {
            if (i10 != 0 || (menu instanceof androidx.appcompat.view.menu.g)) {
                return super.onCreatePanelMenu(i10, menu);
            }
            return false;
        }

        @Override // androidx.appcompat.view.i, android.view.Window.Callback
        public View onCreatePanelView(int i10) {
            View viewOnCreatePanelView;
            f fVar = this.f15421b;
            return (fVar == null || (viewOnCreatePanelView = fVar.onCreatePanelView(i10)) == null) ? super.onCreatePanelView(i10) : viewOnCreatePanelView;
        }

        @Override // androidx.appcompat.view.i, android.view.Window.Callback
        public boolean onMenuOpened(int i10, Menu menu) {
            super.onMenuOpened(i10, menu);
            g.this.G0(i10);
            return true;
        }

        @Override // androidx.appcompat.view.i, android.view.Window.Callback
        public void onPanelClosed(int i10, Menu menu) {
            if (this.f15424e) {
                a().onPanelClosed(i10, menu);
            } else {
                super.onPanelClosed(i10, menu);
                g.this.H0(i10);
            }
        }

        @Override // androidx.appcompat.view.i, android.view.Window.Callback
        public boolean onPreparePanel(int i10, View view, Menu menu) {
            androidx.appcompat.view.menu.g gVar = menu instanceof androidx.appcompat.view.menu.g ? (androidx.appcompat.view.menu.g) menu : null;
            if (i10 == 0 && gVar == null) {
                return false;
            }
            if (gVar != null) {
                gVar.a0(true);
            }
            f fVar = this.f15421b;
            boolean zOnPreparePanel = fVar != null && fVar.a(i10);
            if (!zOnPreparePanel) {
                zOnPreparePanel = super.onPreparePanel(i10, view, menu);
            }
            if (gVar != null) {
                gVar.a0(false);
            }
            return zOnPreparePanel;
        }

        @Override // androidx.appcompat.view.i, android.view.Window.Callback
        public void onProvideKeyboardShortcuts(List<KeyboardShortcutGroup> list, Menu menu, int i10) {
            androidx.appcompat.view.menu.g gVar;
            t tVarQ0 = g.this.q0(0, true);
            if (tVarQ0 == null || (gVar = tVarQ0.f15443j) == null) {
                super.onProvideKeyboardShortcuts(list, menu, i10);
            } else {
                super.onProvideKeyboardShortcuts(list, gVar, i10);
            }
        }

        @Override // android.view.Window.Callback
        public ActionMode onWindowStartingActionMode(ActionMode.Callback callback) {
            return null;
        }

        @Override // androidx.appcompat.view.i, android.view.Window.Callback
        public ActionMode onWindowStartingActionMode(ActionMode.Callback callback, int i10) {
            return (g.this.y0() && i10 == 0) ? f(callback) : super.onWindowStartingActionMode(callback, i10);
        }
    }

    /* JADX INFO: compiled from: AppCompatDelegateImpl.java */
    private class o extends p {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final PowerManager f15426c;

        o(Context context) {
            super();
            this.f15426c = (PowerManager) context.getApplicationContext().getSystemService("power");
        }

        @Override // androidx.appcompat.app.g.p
        IntentFilter b() {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.os.action.POWER_SAVE_MODE_CHANGED");
            return intentFilter;
        }

        @Override // androidx.appcompat.app.g.p
        public int c() {
            return j.a(this.f15426c) ? 2 : 1;
        }

        @Override // androidx.appcompat.app.g.p
        public void d() {
            g.this.Q();
        }
    }

    /* JADX INFO: compiled from: AppCompatDelegateImpl.java */
    abstract class p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private BroadcastReceiver f15428a;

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
            BroadcastReceiver broadcastReceiver = this.f15428a;
            if (broadcastReceiver != null) {
                try {
                    g.this.f15379k.unregisterReceiver(broadcastReceiver);
                } catch (IllegalArgumentException unused) {
                }
                this.f15428a = null;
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
            if (this.f15428a == null) {
                this.f15428a = new a();
            }
            g.this.f15379k.registerReceiver(this.f15428a, intentFilterB);
        }
    }

    /* JADX INFO: compiled from: AppCompatDelegateImpl.java */
    private class q extends p {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final y f15431c;

        q(y yVar) {
            super();
            this.f15431c = yVar;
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
            return this.f15431c.d() ? 2 : 1;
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

        private boolean b(int i10, int i11) {
            return i10 < -5 || i11 < -5 || i10 > getWidth() + 5 || i11 > getHeight() + 5;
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
        public void setBackgroundResource(int i10) {
            setBackgroundDrawable(p053e.a.b(getContext(), i10));
        }
    }

    /* JADX INFO: compiled from: AppCompatDelegateImpl.java */
    protected static final class t {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f15434a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f15435b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f15436c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f15437d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f15438e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f15439f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        ViewGroup f15440g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        View f15441h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        View f15442i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        androidx.appcompat.view.menu.g f15443j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        androidx.appcompat.view.menu.e f15444k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        Context f15445l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        boolean f15446m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        boolean f15447n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        boolean f15448o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public boolean f15449p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        boolean f15450q = false;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        boolean f15451r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        Bundle f15452s;

        t(int i10) {
            this.f15434a = i10;
        }

        androidx.appcompat.view.menu.n a(androidx.appcompat.view.menu.m.a aVar) {
            if (this.f15443j == null) {
                return null;
            }
            if (this.f15444k == null) {
                androidx.appcompat.view.menu.e eVar = new androidx.appcompat.view.menu.e(this.f15445l, R$layout.abc_list_menu_item_layout);
                this.f15444k = eVar;
                eVar.e(aVar);
                this.f15443j.b(this.f15444k);
            }
            return this.f15444k.c(this.f15440g);
        }

        public boolean b() {
            if (this.f15441h == null) {
                return false;
            }
            return this.f15442i != null || this.f15444k.a().getCount() > 0;
        }

        void c(androidx.appcompat.view.menu.g gVar) {
            androidx.appcompat.view.menu.e eVar;
            androidx.appcompat.view.menu.g gVar2 = this.f15443j;
            if (gVar == gVar2) {
                return;
            }
            if (gVar2 != null) {
                gVar2.O(this.f15444k);
            }
            this.f15443j = gVar;
            if (gVar == null || (eVar = this.f15444k) == null) {
                return;
            }
            gVar.b(eVar);
        }

        void d(Context context) {
            TypedValue typedValue = new TypedValue();
            Resources.Theme themeNewTheme = context.getResources().newTheme();
            themeNewTheme.setTo(context.getTheme());
            themeNewTheme.resolveAttribute(R$attr.actionBarPopupTheme, typedValue, true);
            int i10 = typedValue.resourceId;
            if (i10 != 0) {
                themeNewTheme.applyStyle(i10, true);
            }
            themeNewTheme.resolveAttribute(R$attr.panelMenuListTheme, typedValue, true);
            int i11 = typedValue.resourceId;
            if (i11 != 0) {
                themeNewTheme.applyStyle(i11, true);
            } else {
                themeNewTheme.applyStyle(R$style.Theme_AppCompat_CompactMenu, true);
            }
            androidx.appcompat.view.d dVar = new androidx.appcompat.view.d(context, 0);
            dVar.getTheme().setTo(themeNewTheme);
            this.f15445l = dVar;
            TypedArray typedArrayObtainStyledAttributes = dVar.obtainStyledAttributes(R$styleable.AppCompatTheme);
            this.f15435b = typedArrayObtainStyledAttributes.getResourceId(R$styleable.AppCompatTheme_panelBackground, 0);
            this.f15439f = typedArrayObtainStyledAttributes.getResourceId(R$styleable.AppCompatTheme_android_windowAnimationStyle, 0);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: compiled from: AppCompatDelegateImpl.java */
    private final class u implements androidx.appcompat.view.menu.m.a {
        u() {
        }

        @Override // androidx.appcompat.view.menu.m.a
        public void b(androidx.appcompat.view.menu.g gVar, boolean z10) {
            androidx.appcompat.view.menu.g gVarD = gVar.D();
            boolean z11 = gVarD != gVar;
            g gVar2 = g.this;
            if (z11) {
                gVar = gVarD;
            }
            t tVarJ0 = gVar2.j0(gVar);
            if (tVarJ0 != null) {
                if (!z11) {
                    g.this.Z(tVarJ0, z10);
                } else {
                    g.this.V(tVarJ0.f15434a, tVarJ0, gVarD);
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
            if (!gVar2.f15367G || (callbackS0 = gVar2.s0()) == null || g.this.f15380k0) {
                return true;
            }
            callbackS0.onMenuOpened(108, gVar);
            return true;
        }
    }

    g(Activity activity, androidx.appcompat.app.d dVar) {
        this(activity, null, dVar, activity);
    }

    private boolean C0(int i10, KeyEvent keyEvent) {
        if (keyEvent.getRepeatCount() != 0) {
            return false;
        }
        t tVarQ0 = q0(i10, true);
        if (tVarQ0.f15448o) {
            return false;
        }
        return M0(tVarQ0, keyEvent);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0062  */
    private boolean F0(int i10, KeyEvent keyEvent) {
        boolean zM0;
        E e10;
        if (this.f15399u != null) {
            return false;
        }
        boolean zB = true;
        t tVarQ0 = q0(i10, true);
        if (i10 != 0 || (e10 = this.f15393r) == null || !e10.a() || ViewConfiguration.get(this.f15379k).hasPermanentMenuKey()) {
            boolean z10 = tVarQ0.f15448o;
            if (z10 || tVarQ0.f15447n) {
                Z(tVarQ0, true);
                zB = z10;
            } else if (tVarQ0.f15446m) {
                if (tVarQ0.f15451r) {
                    tVarQ0.f15446m = false;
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
        } else if (this.f15393r.e()) {
            zB = this.f15393r.b();
        } else if (this.f15380k0 || !M0(tVarQ0, keyEvent)) {
            zB = false;
        } else {
            zB = this.f15393r.c();
        }
        if (zB) {
            AudioManager audioManager = (AudioManager) this.f15379k.getApplicationContext().getSystemService("audio");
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
        int i10;
        ViewGroup.LayoutParams layoutParams;
        if (tVar.f15448o || this.f15380k0) {
            return;
        }
        if (tVar.f15434a == 0 && (this.f15379k.getResources().getConfiguration().screenLayout & 15) == 4) {
            return;
        }
        Window.Callback callbackS0 = s0();
        if (callbackS0 != null && !callbackS0.onMenuOpened(tVar.f15434a, tVar.f15443j)) {
            Z(tVar, true);
            return;
        }
        WindowManager windowManager = (WindowManager) this.f15379k.getSystemService("window");
        if (windowManager != null && M0(tVar, keyEvent)) {
            ViewGroup viewGroup = tVar.f15440g;
            if (viewGroup != null && !tVar.f15450q) {
                View view = tVar.f15442i;
                if (view != null && (layoutParams = view.getLayoutParams()) != null && layoutParams.width == -1) {
                    i10 = -1;
                }
                tVar.f15447n = false;
                WindowManager.LayoutParams layoutParams2 = new WindowManager.LayoutParams(i10, -2, tVar.f15437d, tVar.f15438e, 1002, 8519680, -3);
                layoutParams2.gravity = tVar.f15436c;
                layoutParams2.windowAnimations = tVar.f15439f;
                windowManager.addView(tVar.f15440g, layoutParams2);
                tVar.f15448o = true;
                if (tVar.f15434a == 0) {
                    a1();
                }
            }
            if (viewGroup == null) {
                if (!v0(tVar) || tVar.f15440g == null) {
                    return;
                }
            } else if (tVar.f15450q && viewGroup.getChildCount() > 0) {
                tVar.f15440g.removeAllViews();
            }
            if (!u0(tVar) || !tVar.b()) {
                tVar.f15450q = true;
                return;
            }
            ViewGroup.LayoutParams layoutParams3 = tVar.f15441h.getLayoutParams();
            if (layoutParams3 == null) {
                layoutParams3 = new ViewGroup.LayoutParams(-2, -2);
            }
            tVar.f15440g.setBackgroundResource(tVar.f15435b);
            ViewParent parent = tVar.f15441h.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(tVar.f15441h);
            }
            tVar.f15440g.addView(tVar.f15441h, layoutParams3);
            if (!tVar.f15441h.hasFocus()) {
                tVar.f15441h.requestFocus();
            }
            i10 = -2;
            tVar.f15447n = false;
            WindowManager.LayoutParams layoutParams4 = new WindowManager.LayoutParams(i10, -2, tVar.f15437d, tVar.f15438e, 1002, 8519680, -3);
            layoutParams4.gravity = tVar.f15436c;
            layoutParams4.windowAnimations = tVar.f15439f;
            windowManager.addView(tVar.f15440g, layoutParams4);
            tVar.f15448o = true;
            if (tVar.f15434a == 0) {
                a1();
            }
        }
    }

    private boolean L0(t tVar, int i10, KeyEvent keyEvent, int i11) {
        androidx.appcompat.view.menu.g gVar;
        boolean zPerformShortcut = false;
        if (keyEvent.isSystem()) {
            return false;
        }
        if ((tVar.f15446m || M0(tVar, keyEvent)) && (gVar = tVar.f15443j) != null) {
            zPerformShortcut = gVar.performShortcut(i10, keyEvent, i11);
        }
        if (zPerformShortcut && (i11 & 1) == 0 && this.f15393r == null) {
            Z(tVar, true);
        }
        return zPerformShortcut;
    }

    private boolean M0(t tVar, KeyEvent keyEvent) {
        E e10;
        E e11;
        E e12;
        if (this.f15380k0) {
            return false;
        }
        if (tVar.f15446m) {
            return true;
        }
        t tVar2 = this.f15374Y;
        if (tVar2 != null && tVar2 != tVar) {
            Z(tVar2, false);
        }
        Window.Callback callbackS0 = s0();
        if (callbackS0 != null) {
            tVar.f15442i = callbackS0.onCreatePanelView(tVar.f15434a);
        }
        int i10 = tVar.f15434a;
        boolean z10 = i10 == 0 || i10 == 108;
        if (z10 && (e12 = this.f15393r) != null) {
            e12.f();
        }
        if (tVar.f15442i == null && (!z10 || !(K0() instanceof w))) {
            androidx.appcompat.view.menu.g gVar = tVar.f15443j;
            if (gVar == null || tVar.f15451r) {
                if (gVar == null && (!w0(tVar) || tVar.f15443j == null)) {
                    return false;
                }
                if (z10 && this.f15393r != null) {
                    if (this.f15395s == null) {
                        this.f15395s = new C0187g();
                    }
                    this.f15393r.d(tVar.f15443j, this.f15395s);
                }
                tVar.f15443j.d0();
                if (!callbackS0.onCreatePanelMenu(tVar.f15434a, tVar.f15443j)) {
                    tVar.c(null);
                    if (z10 && (e10 = this.f15393r) != null) {
                        e10.d(null, this.f15395s);
                    }
                    return false;
                }
                tVar.f15451r = false;
            }
            tVar.f15443j.d0();
            Bundle bundle = tVar.f15452s;
            if (bundle != null) {
                tVar.f15443j.P(bundle);
                tVar.f15452s = null;
            }
            if (!callbackS0.onPreparePanel(0, tVar.f15442i, tVar.f15443j)) {
                if (z10 && (e11 = this.f15393r) != null) {
                    e11.d(null, this.f15395s);
                }
                tVar.f15443j.c0();
                return false;
            }
            boolean z11 = KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1;
            tVar.f15449p = z11;
            tVar.f15443j.setQwertyMode(z11);
            tVar.f15443j.c0();
        }
        tVar.f15446m = true;
        tVar.f15447n = false;
        this.f15374Y = tVar;
        return true;
    }

    private void N0(boolean z10) {
        E e10 = this.f15393r;
        if (e10 == null || !e10.a() || (ViewConfiguration.get(this.f15379k).hasPermanentMenuKey() && !this.f15393r.g())) {
            t tVarQ0 = q0(0, true);
            tVarQ0.f15450q = true;
            Z(tVarQ0, false);
            J0(tVarQ0, null);
            return;
        }
        Window.Callback callbackS0 = s0();
        if (this.f15393r.e() && z10) {
            this.f15393r.b();
            if (this.f15380k0) {
                return;
            }
            callbackS0.onPanelClosed(108, q0(0, true).f15443j);
            return;
        }
        if (callbackS0 == null || this.f15380k0) {
            return;
        }
        if (this.f15396s0 && (this.f15398t0 & 1) != 0) {
            this.f15381l.getDecorView().removeCallbacks(this.f15400u0);
            this.f15400u0.run();
        }
        t tVarQ1 = q0(0, true);
        androidx.appcompat.view.menu.g gVar = tVarQ1.f15443j;
        if (gVar == null || tVarQ1.f15451r || !callbackS0.onPreparePanel(0, tVarQ1.f15442i, gVar)) {
            return;
        }
        callbackS0.onMenuOpened(108, tVarQ1.f15443j);
        this.f15393r.c();
    }

    private boolean O(boolean z10) {
        return P(z10, true);
    }

    private int O0(int i10) {
        if (i10 == 8) {
            Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR id when requesting this feature.");
            return 108;
        }
        if (i10 != 9) {
            return i10;
        }
        Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY id when requesting this feature.");
        return 109;
    }

    private boolean P(boolean z10, boolean z11) {
        if (this.f15380k0) {
            return false;
        }
        int iU = U();
        int iZ0 = z0(this.f15379k, iU);
        p106i0.h hVarT = Build.VERSION.SDK_INT < 33 ? T(this.f15379k) : null;
        if (!z11 && hVarT != null) {
            hVarT = p0(this.f15379k.getResources().getConfiguration());
        }
        boolean zZ0 = Z0(iZ0, hVarT, z10);
        if (iU == 0) {
            o0(this.f15379k).e();
        } else {
            p pVar = this.f15392q0;
            if (pVar != null) {
                pVar.a();
            }
        }
        if (iU == 3) {
            n0(this.f15379k).e();
            return zZ0;
        }
        p pVar2 = this.f15394r0;
        if (pVar2 != null) {
            pVar2.a();
        }
        return zZ0;
    }

    private void R() {
        ContentFrameLayout contentFrameLayout = (ContentFrameLayout) this.f15361B.findViewById(R.id.content);
        View decorView = this.f15381l.getDecorView();
        contentFrameLayout.a(decorView.getPaddingLeft(), decorView.getPaddingTop(), decorView.getPaddingRight(), decorView.getPaddingBottom());
        TypedArray typedArrayObtainStyledAttributes = this.f15379k.obtainStyledAttributes(R$styleable.AppCompatTheme);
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
        if (this.f15381l != null) {
            throw new IllegalStateException("AppCompat has already installed itself into the Window");
        }
        Window.Callback callback = window.getCallback();
        if (callback instanceof n) {
            throw new IllegalStateException("AppCompat has already installed itself into the Window");
        }
        n nVar = new n(callback);
        this.f15383m = nVar;
        window.setCallback(nVar);
        Y yU = Y.u(this.f15379k, null, f15356E0);
        Drawable drawableH = yU.h(0);
        if (drawableH != null) {
            window.setBackgroundDrawable(drawableH);
        }
        yU.w();
        this.f15381l = window;
        if (Build.VERSION.SDK_INT < 33 || this.f15360A0 != null) {
            return;
        }
        J(null);
    }

    private boolean S0(ViewParent viewParent) {
        if (viewParent == null) {
            return false;
        }
        View decorView = this.f15381l.getDecorView();
        while (viewParent != null) {
            if (viewParent == decorView || !(viewParent instanceof View) || Q.O((View) viewParent)) {
                return false;
            }
            viewParent = viewParent.getParent();
        }
        return true;
    }

    private int U() {
        int i10 = this.f15384m0;
        return i10 != -100 ? i10 : androidx.appcompat.app.f.m();
    }

    private void W0() {
        if (this.f15359A) {
            throw new AndroidRuntimeException("Window feature must be requested before adding content");
        }
    }

    private void X() {
        p pVar = this.f15392q0;
        if (pVar != null) {
            pVar.a();
        }
        p pVar2 = this.f15394r0;
        if (pVar2 != null) {
            pVar2.a();
        }
    }

    private androidx.appcompat.app.c X0() {
        for (Context baseContext = this.f15379k; baseContext != null; baseContext = ((ContextWrapper) baseContext).getBaseContext()) {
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
        Activity activity = (Activity) this.f15377j;
        if (activity instanceof InterfaceC2340m) {
            if (((InterfaceC2340m) activity).getLifecycle().getState().b(AbstractC2335h.b.CREATED)) {
                activity.onConfigurationChanged(configuration);
            }
        } else {
            if (!this.f15378j0 || this.f15380k0) {
                return;
            }
            activity.onConfigurationChanged(configuration);
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x006f  */
    private boolean Z0(int i10, p106i0.h hVar, boolean z10) {
        boolean z11;
        Configuration configurationA0 = a0(this.f15379k, i10, hVar, null, false);
        int iM0 = m0(this.f15379k);
        Configuration configuration = this.f15382l0;
        if (configuration == null) {
            configuration = this.f15379k.getResources().getConfiguration();
        }
        int i11 = configuration.uiMode & 48;
        int i12 = configurationA0.uiMode & 48;
        p106i0.h hVarP0 = p0(configuration);
        p106i0.h hVarP1 = hVar == null ? null : p0(configurationA0);
        int i13 = i11 != i12 ? 512 : 0;
        if (hVarP1 != null && !hVarP0.equals(hVarP1)) {
            i13 |= 8196;
        }
        boolean z12 = true;
        if (((~iM0) & i13) != 0 && z10 && this.f15376i0 && (f15357F0 || this.f15378j0)) {
            Object obj = this.f15377j;
            if (!(obj instanceof Activity) || ((Activity) obj).isChild()) {
                z11 = false;
            } else {
                androidx.core.app.a.n((Activity) this.f15377j);
                z11 = true;
            }
        } else {
            z11 = false;
        }
        if (z11 || i13 == 0) {
            z12 = z11;
        } else {
            b1(i12, hVarP1, (iM0 & i13) == i13, null);
        }
        if (z12) {
            Object obj2 = this.f15377j;
            if (obj2 instanceof androidx.appcompat.app.c) {
                if ((i13 & 512) != 0) {
                    ((androidx.appcompat.app.c) obj2).k1(i10);
                }
                if ((i13 & 4) != 0) {
                    ((androidx.appcompat.app.c) this.f15377j).j1(hVar);
                }
            }
        }
        if (z12 && hVarP1 != null) {
            Q0(p0(this.f15379k.getResources().getConfiguration()));
        }
        return z12;
    }

    private Configuration a0(Context context, int i10, p106i0.h hVar, Configuration configuration, boolean z10) {
        int i11;
        if (i10 == 1) {
            i11 = 16;
        } else if (i10 != 2) {
            i11 = z10 ? 0 : context.getApplicationContext().getResources().getConfiguration().uiMode & 48;
        } else {
            i11 = 32;
        }
        Configuration configuration2 = new Configuration();
        configuration2.fontScale = 0.0f;
        if (configuration != null) {
            configuration2.setTo(configuration);
        }
        configuration2.uiMode = i11 | (configuration2.uiMode & (-49));
        if (hVar != null) {
            P0(configuration2, hVar);
        }
        return configuration2;
    }

    private ViewGroup b0() {
        ViewGroup viewGroup;
        TypedArray typedArrayObtainStyledAttributes = this.f15379k.obtainStyledAttributes(R$styleable.AppCompatTheme);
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
        this.f15370J = typedArrayObtainStyledAttributes.getBoolean(R$styleable.AppCompatTheme_android_windowIsFloating, false);
        typedArrayObtainStyledAttributes.recycle();
        i0();
        this.f15381l.getDecorView();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.f15379k);
        if (this.f15371V) {
            viewGroup = this.f15369I ? (ViewGroup) layoutInflaterFrom.inflate(R$layout.abc_screen_simple_overlay_action_mode, (ViewGroup) null) : (ViewGroup) layoutInflaterFrom.inflate(R$layout.abc_screen_simple, (ViewGroup) null);
        } else if (this.f15370J) {
            viewGroup = (ViewGroup) layoutInflaterFrom.inflate(R$layout.abc_dialog_title_material, (ViewGroup) null);
            this.f15368H = false;
            this.f15367G = false;
        } else if (this.f15367G) {
            TypedValue typedValue = new TypedValue();
            this.f15379k.getTheme().resolveAttribute(R$attr.actionBarTheme, typedValue, true);
            viewGroup = (ViewGroup) LayoutInflater.from(typedValue.resourceId != 0 ? new androidx.appcompat.view.d(this.f15379k, typedValue.resourceId) : this.f15379k).inflate(R$layout.abc_screen_toolbar, (ViewGroup) null);
            E e10 = (E) viewGroup.findViewById(R$id.decor_content_parent);
            this.f15393r = e10;
            e10.setWindowCallback(s0());
            if (this.f15368H) {
                this.f15393r.h(109);
            }
            if (this.f15365E) {
                this.f15393r.h(2);
            }
            if (this.f15366F) {
                this.f15393r.h(5);
            }
        } else {
            viewGroup = null;
        }
        if (viewGroup == null) {
            throw new IllegalArgumentException("AppCompat does not support the current theme features: { windowActionBar: " + this.f15367G + ", windowActionBarOverlay: " + this.f15368H + ", android:windowIsFloating: " + this.f15370J + ", windowActionModeOverlay: " + this.f15369I + ", windowNoTitle: " + this.f15371V + " }");
        }
        Q.y0(viewGroup, new b());
        if (this.f15393r == null) {
            this.f15363C = (TextView) viewGroup.findViewById(R$id.title);
        }
        androidx.appcompat.widget.f0.c(viewGroup);
        ContentFrameLayout contentFrameLayout = (ContentFrameLayout) viewGroup.findViewById(R$id.action_bar_activity_content);
        ViewGroup viewGroup2 = (ViewGroup) this.f15381l.findViewById(R.id.content);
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
        this.f15381l.setContentView(viewGroup);
        contentFrameLayout.setAttachListener(new c());
        return viewGroup;
    }

    private void b1(int i10, p106i0.h hVar, boolean z10, Configuration configuration) {
        Resources resources = this.f15379k.getResources();
        Configuration configuration2 = new Configuration(resources.getConfiguration());
        if (configuration != null) {
            configuration2.updateFrom(configuration);
        }
        configuration2.uiMode = i10 | (resources.getConfiguration().uiMode & (-49));
        if (hVar != null) {
            P0(configuration2, hVar);
        }
        resources.updateConfiguration(configuration2, null);
        int i11 = this.f15386n0;
        if (i11 != 0) {
            this.f15379k.setTheme(i11);
            this.f15379k.getTheme().applyStyle(this.f15386n0, true);
        }
        if (z10 && (this.f15377j instanceof Activity)) {
            Y0(configuration2);
        }
    }

    private void d1(View view) {
        view.setBackgroundColor((Q.H(view) & 8192) != 0 ? androidx.core.content.a.c(this.f15379k, R$color.abc_decor_view_status_guard_light) : androidx.core.content.a.c(this.f15379k, R$color.abc_decor_view_status_guard));
    }

    private void h0() {
        if (this.f15359A) {
            return;
        }
        this.f15361B = b0();
        CharSequence charSequenceR0 = r0();
        if (!TextUtils.isEmpty(charSequenceR0)) {
            E e10 = this.f15393r;
            if (e10 != null) {
                e10.setWindowTitle(charSequenceR0);
            } else if (K0() != null) {
                K0().w(charSequenceR0);
            } else {
                TextView textView = this.f15363C;
                if (textView != null) {
                    textView.setText(charSequenceR0);
                }
            }
        }
        R();
        I0(this.f15361B);
        this.f15359A = true;
        t tVarQ0 = q0(0, false);
        if (this.f15380k0) {
            return;
        }
        if (tVarQ0 == null || tVarQ0.f15443j == null) {
            x0(108);
        }
    }

    private void i0() {
        if (this.f15381l == null) {
            Object obj = this.f15377j;
            if (obj instanceof Activity) {
                S(((Activity) obj).getWindow());
            }
        }
        if (this.f15381l == null) {
            throw new IllegalStateException("We have not been given a Window");
        }
    }

    private static Configuration k0(Configuration configuration, Configuration configuration2) {
        Configuration configuration3 = new Configuration();
        configuration3.fontScale = 0.0f;
        if (configuration2 != null && configuration.diff(configuration2) != 0) {
            float f10 = configuration.fontScale;
            float f11 = configuration2.fontScale;
            if (f10 != f11) {
                configuration3.fontScale = f11;
            }
            int i10 = configuration.mcc;
            int i11 = configuration2.mcc;
            if (i10 != i11) {
                configuration3.mcc = i11;
            }
            int i12 = configuration.mnc;
            int i13 = configuration2.mnc;
            if (i12 != i13) {
                configuration3.mnc = i13;
            }
            k.a(configuration, configuration2, configuration3);
            int i14 = configuration.touchscreen;
            int i15 = configuration2.touchscreen;
            if (i14 != i15) {
                configuration3.touchscreen = i15;
            }
            int i16 = configuration.keyboard;
            int i17 = configuration2.keyboard;
            if (i16 != i17) {
                configuration3.keyboard = i17;
            }
            int i18 = configuration.keyboardHidden;
            int i19 = configuration2.keyboardHidden;
            if (i18 != i19) {
                configuration3.keyboardHidden = i19;
            }
            int i20 = configuration.navigation;
            int i21 = configuration2.navigation;
            if (i20 != i21) {
                configuration3.navigation = i21;
            }
            int i22 = configuration.navigationHidden;
            int i23 = configuration2.navigationHidden;
            if (i22 != i23) {
                configuration3.navigationHidden = i23;
            }
            int i24 = configuration.orientation;
            int i25 = configuration2.orientation;
            if (i24 != i25) {
                configuration3.orientation = i25;
            }
            int i26 = configuration.screenLayout & 15;
            int i27 = configuration2.screenLayout;
            if (i26 != (i27 & 15)) {
                configuration3.screenLayout |= i27 & 15;
            }
            int i28 = configuration.screenLayout & 192;
            int i29 = configuration2.screenLayout;
            if (i28 != (i29 & 192)) {
                configuration3.screenLayout |= i29 & 192;
            }
            int i30 = configuration.screenLayout & 48;
            int i31 = configuration2.screenLayout;
            if (i30 != (i31 & 48)) {
                configuration3.screenLayout |= i31 & 48;
            }
            int i32 = configuration.screenLayout & 768;
            int i33 = configuration2.screenLayout;
            if (i32 != (i33 & 768)) {
                configuration3.screenLayout |= i33 & 768;
            }
            l.a(configuration, configuration2, configuration3);
            int i34 = configuration.uiMode & 15;
            int i35 = configuration2.uiMode;
            if (i34 != (i35 & 15)) {
                configuration3.uiMode |= i35 & 15;
            }
            int i36 = configuration.uiMode & 48;
            int i37 = configuration2.uiMode;
            if (i36 != (i37 & 48)) {
                configuration3.uiMode |= i37 & 48;
            }
            int i38 = configuration.screenWidthDp;
            int i39 = configuration2.screenWidthDp;
            if (i38 != i39) {
                configuration3.screenWidthDp = i39;
            }
            int i40 = configuration.screenHeightDp;
            int i41 = configuration2.screenHeightDp;
            if (i40 != i41) {
                configuration3.screenHeightDp = i41;
            }
            int i42 = configuration.smallestScreenWidthDp;
            int i43 = configuration2.smallestScreenWidthDp;
            if (i42 != i43) {
                configuration3.smallestScreenWidthDp = i43;
            }
            i.b(configuration, configuration2, configuration3);
        }
        return configuration3;
    }

    private int m0(Context context) {
        if (!this.f15390p0 && (this.f15377j instanceof Activity)) {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null) {
                return 0;
            }
            try {
                ActivityInfo activityInfo = packageManager.getActivityInfo(new ComponentName(context, this.f15377j.getClass()), 269221888);
                if (activityInfo != null) {
                    this.f15388o0 = activityInfo.configChanges;
                }
            } catch (PackageManager.NameNotFoundException e10) {
                Log.d("AppCompatDelegate", "Exception while getting ActivityInfo", e10);
                this.f15388o0 = 0;
            }
        }
        this.f15390p0 = true;
        return this.f15388o0;
    }

    private p n0(Context context) {
        if (this.f15394r0 == null) {
            this.f15394r0 = new o(context);
        }
        return this.f15394r0;
    }

    private p o0(Context context) {
        if (this.f15392q0 == null) {
            this.f15392q0 = new q(y.a(context));
        }
        return this.f15392q0;
    }

    private void t0() {
        h0();
        if (this.f15367G && this.f15387o == null) {
            Object obj = this.f15377j;
            if (obj instanceof Activity) {
                this.f15387o = new z((Activity) this.f15377j, this.f15368H);
            } else if (obj instanceof Dialog) {
                this.f15387o = new z((Dialog) this.f15377j);
            }
            androidx.appcompat.app.a aVar = this.f15387o;
            if (aVar != null) {
                aVar.r(this.f15402v0);
            }
        }
    }

    private boolean u0(t tVar) {
        View view = tVar.f15442i;
        if (view != null) {
            tVar.f15441h = view;
            return true;
        }
        if (tVar.f15443j == null) {
            return false;
        }
        if (this.f15397t == null) {
            this.f15397t = new u();
        }
        View view2 = (View) tVar.a(this.f15397t);
        tVar.f15441h = view2;
        return view2 != null;
    }

    private boolean v0(t tVar) {
        tVar.d(l0());
        tVar.f15440g = new s(tVar.f15445l);
        tVar.f15436c = 81;
        return true;
    }

    private boolean w0(t tVar) {
        Resources.Theme themeNewTheme;
        Context context = this.f15379k;
        int i10 = tVar.f15434a;
        if ((i10 == 0 || i10 == 108) && this.f15393r != null) {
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

    private void x0(int i10) {
        this.f15398t0 = (1 << i10) | this.f15398t0;
        if (this.f15396s0) {
            return;
        }
        Q.c0(this.f15381l.getDecorView(), this.f15400u0);
        this.f15396s0 = true;
    }

    boolean A0() {
        boolean z10 = this.f15375Z;
        this.f15375Z = false;
        t tVarQ0 = q0(0, false);
        if (tVarQ0 != null && tVarQ0.f15448o) {
            if (!z10) {
                Z(tVarQ0, true);
            }
            return true;
        }
        androidx.appcompat.view.b bVar = this.f15399u;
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

    boolean B0(int i10, KeyEvent keyEvent) {
        if (i10 == 4) {
            this.f15375Z = (keyEvent.getFlags() & 128) != 0;
        } else if (i10 == 82) {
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

    boolean D0(int i10, KeyEvent keyEvent) {
        androidx.appcompat.app.a aVarR = r();
        if (aVarR != null && aVarR.o(i10, keyEvent)) {
            return true;
        }
        t tVar = this.f15374Y;
        if (tVar != null && L0(tVar, keyEvent.getKeyCode(), keyEvent, 1)) {
            t tVar2 = this.f15374Y;
            if (tVar2 != null) {
                tVar2.f15447n = true;
            }
            return true;
        }
        if (this.f15374Y == null) {
            t tVarQ0 = q0(0, true);
            M0(tVarQ0, keyEvent);
            boolean zL0 = L0(tVarQ0, keyEvent.getKeyCode(), keyEvent, 1);
            tVarQ0.f15446m = false;
            if (zL0) {
                return true;
            }
        }
        return false;
    }

    boolean E0(int i10, KeyEvent keyEvent) {
        if (i10 != 4) {
            if (i10 == 82) {
                F0(0, keyEvent);
                return true;
            }
        } else if (A0()) {
            return true;
        }
        return false;
    }

    @Override // androidx.appcompat.app.f
    public boolean F(int i10) {
        int iO0 = O0(i10);
        if (this.f15371V && iO0 == 108) {
            return false;
        }
        if (this.f15367G && iO0 == 1) {
            this.f15367G = false;
        }
        if (iO0 == 1) {
            W0();
            this.f15371V = true;
            return true;
        }
        if (iO0 == 2) {
            W0();
            this.f15365E = true;
            return true;
        }
        if (iO0 == 5) {
            W0();
            this.f15366F = true;
            return true;
        }
        if (iO0 == 10) {
            W0();
            this.f15369I = true;
            return true;
        }
        if (iO0 == 108) {
            W0();
            this.f15367G = true;
            return true;
        }
        if (iO0 != 109) {
            return this.f15381l.requestFeature(iO0);
        }
        W0();
        this.f15368H = true;
        return true;
    }

    @Override // androidx.appcompat.app.f
    public void G(int i10) {
        h0();
        ViewGroup viewGroup = (ViewGroup) this.f15361B.findViewById(R.id.content);
        viewGroup.removeAllViews();
        LayoutInflater.from(this.f15379k).inflate(i10, viewGroup);
        this.f15383m.c(this.f15381l.getCallback());
    }

    void G0(int i10) {
        androidx.appcompat.app.a aVarR;
        if (i10 != 108 || (aVarR = r()) == null) {
            return;
        }
        aVarR.i(true);
    }

    @Override // androidx.appcompat.app.f
    public void H(View view) {
        h0();
        ViewGroup viewGroup = (ViewGroup) this.f15361B.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view);
        this.f15383m.c(this.f15381l.getCallback());
    }

    void H0(int i10) {
        if (i10 == 108) {
            androidx.appcompat.app.a aVarR = r();
            if (aVarR != null) {
                aVarR.i(false);
                return;
            }
            return;
        }
        if (i10 == 0) {
            t tVarQ0 = q0(i10, true);
            if (tVarQ0.f15448o) {
                Z(tVarQ0, false);
            }
        }
    }

    @Override // androidx.appcompat.app.f
    public void I(View view, ViewGroup.LayoutParams layoutParams) {
        h0();
        ViewGroup viewGroup = (ViewGroup) this.f15361B.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view, layoutParams);
        this.f15383m.c(this.f15381l.getCallback());
    }

    /* JADX WARN: Code duplicated, block: B:13:0x002c  */
    @Override // androidx.appcompat.app.f
    public void J(OnBackInvokedDispatcher onBackInvokedDispatcher) {
        OnBackInvokedCallback onBackInvokedCallback;
        super.J(onBackInvokedDispatcher);
        OnBackInvokedDispatcher onBackInvokedDispatcher2 = this.f15360A0;
        if (onBackInvokedDispatcher2 != null && (onBackInvokedCallback = this.f15362B0) != null) {
            m.c(onBackInvokedDispatcher2, onBackInvokedCallback);
            this.f15362B0 = null;
        }
        if (onBackInvokedDispatcher == null) {
            Object obj = this.f15377j;
            if (!(obj instanceof Activity) || ((Activity) obj).getWindow() == null) {
                this.f15360A0 = onBackInvokedDispatcher;
            } else {
                this.f15360A0 = m.a((Activity) this.f15377j);
            }
        } else {
            this.f15360A0 = onBackInvokedDispatcher;
        }
        a1();
    }

    @Override // androidx.appcompat.app.f
    public void K(Toolbar toolbar) {
        if (this.f15377j instanceof Activity) {
            androidx.appcompat.app.a aVarR = r();
            if (aVarR instanceof z) {
                throw new IllegalStateException("This Activity already has an action bar supplied by the window decor. Do not request Window.FEATURE_SUPPORT_ACTION_BAR and set windowActionBar to false in your theme to use a Toolbar instead.");
            }
            this.f15389p = null;
            if (aVarR != null) {
                aVarR.n();
            }
            this.f15387o = null;
            if (toolbar != null) {
                w wVar = new w(toolbar, r0(), this.f15383m);
                this.f15387o = wVar;
                this.f15383m.e(wVar.f15479c);
                toolbar.setBackInvokedCallbackEnabled(true);
            } else {
                this.f15383m.e(null);
            }
            t();
        }
    }

    final androidx.appcompat.app.a K0() {
        return this.f15387o;
    }

    @Override // androidx.appcompat.app.f
    public void L(int i10) {
        this.f15386n0 = i10;
    }

    @Override // androidx.appcompat.app.f
    public final void M(CharSequence charSequence) {
        this.f15391q = charSequence;
        E e10 = this.f15393r;
        if (e10 != null) {
            e10.setWindowTitle(charSequence);
            return;
        }
        if (K0() != null) {
            K0().w(charSequence);
            return;
        }
        TextView textView = this.f15363C;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    void P0(Configuration configuration, p106i0.h hVar) {
        k.d(configuration, hVar);
    }

    public boolean Q() {
        return O(true);
    }

    void Q0(p106i0.h hVar) {
        k.c(hVar);
    }

    final boolean R0() {
        ViewGroup viewGroup;
        return this.f15359A && (viewGroup = this.f15361B) != null && Q.P(viewGroup);
    }

    p106i0.h T(Context context) {
        p106i0.h hVarQ;
        if (Build.VERSION.SDK_INT >= 33 || (hVarQ = androidx.appcompat.app.f.q()) == null) {
            return null;
        }
        p106i0.h hVarP0 = p0(context.getApplicationContext().getResources().getConfiguration());
        p106i0.h hVarB = v.b(hVarQ, hVarP0);
        return hVarB.e() ? hVarP0 : hVarB;
    }

    boolean T0() {
        if (this.f15360A0 == null) {
            return false;
        }
        t tVarQ0 = q0(0, false);
        return (tVarQ0 != null && tVarQ0.f15448o) || this.f15399u != null;
    }

    public androidx.appcompat.view.b U0(androidx.appcompat.view.b.a aVar) {
        androidx.appcompat.app.d dVar;
        if (aVar == null) {
            throw new IllegalArgumentException("ActionMode callback can not be null.");
        }
        androidx.appcompat.view.b bVar = this.f15399u;
        if (bVar != null) {
            bVar.c();
        }
        h hVar = new h(aVar);
        androidx.appcompat.app.a aVarR = r();
        if (aVarR != null) {
            androidx.appcompat.view.b bVarX = aVarR.x(hVar);
            this.f15399u = bVarX;
            if (bVarX != null && (dVar = this.f15385n) != null) {
                dVar.m0(bVarX);
            }
        }
        if (this.f15399u == null) {
            this.f15399u = V0(hVar);
        }
        a1();
        return this.f15399u;
    }

    void V(int i10, t tVar, Menu menu) {
        if (menu == null) {
            if (tVar == null && i10 >= 0) {
                t[] tVarArr = this.f15373X;
                if (i10 < tVarArr.length) {
                    tVar = tVarArr[i10];
                }
            }
            if (tVar != null) {
                menu = tVar.f15443j;
            }
        }
        if ((tVar == null || tVar.f15448o) && !this.f15380k0) {
            this.f15383m.d(this.f15381l.getCallback(), i10, menu);
        }
    }

    androidx.appcompat.view.b V0(androidx.appcompat.view.b.a aVar) {
        androidx.appcompat.view.b bVarY0;
        Context dVar;
        androidx.appcompat.app.d dVar2;
        g0();
        androidx.appcompat.view.b bVar = this.f15399u;
        if (bVar != null) {
            bVar.c();
        }
        if (!(aVar instanceof h)) {
            aVar = new h(aVar);
        }
        androidx.appcompat.app.d dVar3 = this.f15385n;
        if (dVar3 == null || this.f15380k0) {
            bVarY0 = null;
        } else {
            try {
                bVarY0 = dVar3.y0(aVar);
            } catch (AbstractMethodError unused) {
                bVarY0 = null;
            }
        }
        if (bVarY0 != null) {
            this.f15399u = bVarY0;
        } else {
            if (this.f15401v == null) {
                if (this.f15370J) {
                    TypedValue typedValue = new TypedValue();
                    Resources.Theme theme = this.f15379k.getTheme();
                    theme.resolveAttribute(R$attr.actionBarTheme, typedValue, true);
                    if (typedValue.resourceId != 0) {
                        Resources.Theme themeNewTheme = this.f15379k.getResources().newTheme();
                        themeNewTheme.setTo(theme);
                        themeNewTheme.applyStyle(typedValue.resourceId, true);
                        dVar = new androidx.appcompat.view.d(this.f15379k, 0);
                        dVar.getTheme().setTo(themeNewTheme);
                    } else {
                        dVar = this.f15379k;
                    }
                    this.f15401v = new ActionBarContextView(dVar);
                    PopupWindow popupWindow = new PopupWindow(dVar, (AttributeSet) null, R$attr.actionModePopupWindowStyle);
                    this.f15403w = popupWindow;
                    androidx.core.widget.h.b(popupWindow, 2);
                    this.f15403w.setContentView(this.f15401v);
                    this.f15403w.setWidth(-1);
                    dVar.getTheme().resolveAttribute(R$attr.actionBarSize, typedValue, true);
                    this.f15401v.setContentHeight(TypedValue.complexToDimensionPixelSize(typedValue.data, dVar.getResources().getDisplayMetrics()));
                    this.f15403w.setHeight(-2);
                    this.f15405x = new d();
                } else {
                    ViewStubCompat viewStubCompat = (ViewStubCompat) this.f15361B.findViewById(R$id.action_mode_bar_stub);
                    if (viewStubCompat != null) {
                        viewStubCompat.setLayoutInflater(LayoutInflater.from(l0()));
                        this.f15401v = (ActionBarContextView) viewStubCompat.a();
                    }
                }
            }
            if (this.f15401v != null) {
                g0();
                this.f15401v.k();
                androidx.appcompat.view.e eVar = new androidx.appcompat.view.e(this.f15401v.getContext(), this.f15401v, aVar, this.f15403w == null);
                if (aVar.b(eVar, eVar.e())) {
                    eVar.k();
                    this.f15401v.h(eVar);
                    this.f15399u = eVar;
                    if (R0()) {
                        this.f15401v.setAlpha(0.0f);
                        a0 a0VarB = Q.e(this.f15401v).b(1.0f);
                        this.f15407y = a0VarB;
                        a0VarB.i(new e());
                    } else {
                        this.f15401v.setAlpha(1.0f);
                        this.f15401v.setVisibility(0);
                        if (this.f15401v.getParent() instanceof View) {
                            Q.h0((View) this.f15401v.getParent());
                        }
                    }
                    if (this.f15403w != null) {
                        this.f15381l.getDecorView().post(this.f15405x);
                    }
                } else {
                    this.f15399u = null;
                }
            }
        }
        androidx.appcompat.view.b bVar2 = this.f15399u;
        if (bVar2 != null && (dVar2 = this.f15385n) != null) {
            dVar2.m0(bVar2);
        }
        a1();
        return this.f15399u;
    }

    void W(androidx.appcompat.view.menu.g gVar) {
        if (this.f15372W) {
            return;
        }
        this.f15372W = true;
        this.f15393r.l();
        Window.Callback callbackS0 = s0();
        if (callbackS0 != null && !this.f15380k0) {
            callbackS0.onPanelClosed(108, gVar);
        }
        this.f15372W = false;
    }

    void Y(int i10) {
        Z(q0(i10, true), true);
    }

    void Z(t tVar, boolean z10) {
        ViewGroup viewGroup;
        E e10;
        if (z10 && tVar.f15434a == 0 && (e10 = this.f15393r) != null && e10.e()) {
            W(tVar.f15443j);
            return;
        }
        WindowManager windowManager = (WindowManager) this.f15379k.getSystemService("window");
        if (windowManager != null && tVar.f15448o && (viewGroup = tVar.f15440g) != null) {
            windowManager.removeView(viewGroup);
            if (z10) {
                V(tVar.f15434a, tVar, null);
            }
        }
        tVar.f15446m = false;
        tVar.f15447n = false;
        tVar.f15448o = false;
        tVar.f15441h = null;
        tVar.f15450q = true;
        if (this.f15374Y == tVar) {
            this.f15374Y = null;
        }
        if (tVar.f15434a == 0) {
            a1();
        }
    }

    @Override // androidx.appcompat.view.menu.g.a
    public boolean a(androidx.appcompat.view.menu.g gVar, MenuItem menuItem) {
        t tVarJ0;
        Window.Callback callbackS0 = s0();
        if (callbackS0 == null || this.f15380k0 || (tVarJ0 = j0(gVar.D())) == null) {
            return false;
        }
        return callbackS0.onMenuItemSelected(tVarJ0.f15434a, menuItem);
    }

    void a1() {
        OnBackInvokedCallback onBackInvokedCallback;
        if (Build.VERSION.SDK_INT >= 33) {
            boolean zT0 = T0();
            if (zT0 && this.f15362B0 == null) {
                this.f15362B0 = m.b(this.f15360A0, this);
            } else {
                if (zT0 || (onBackInvokedCallback = this.f15362B0) == null) {
                    return;
                }
                m.c(this.f15360A0, onBackInvokedCallback);
            }
        }
    }

    @Override // androidx.appcompat.view.menu.g.a
    public void b(androidx.appcompat.view.menu.g gVar) {
        N0(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public View c0(View view, String str, Context context, AttributeSet attributeSet) {
        boolean z10;
        boolean zS0 = false;
        if (this.f15408y0 == null) {
            String string = this.f15379k.obtainStyledAttributes(R$styleable.AppCompatTheme).getString(R$styleable.AppCompatTheme_viewInflaterClass);
            if (string == null) {
                this.f15408y0 = new androidx.appcompat.app.q();
            } else {
                try {
                    this.f15408y0 = (androidx.appcompat.app.q) this.f15379k.getClassLoader().loadClass(string).getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                } catch (Throwable th) {
                    Log.i("AppCompatDelegate", "Failed to instantiate custom view inflater " + string + ". Falling back to default.", th);
                    this.f15408y0 = new androidx.appcompat.app.q();
                }
            }
        }
        boolean z11 = f15355D0;
        if (z11) {
            if (this.f15410z0 == null) {
                this.f15410z0 = new androidx.appcompat.app.u();
            }
            if (this.f15410z0.a(attributeSet)) {
                z10 = true;
            } else {
                if (!(attributeSet instanceof XmlPullParser)) {
                    zS0 = S0((ViewParent) view);
                } else if (((XmlPullParser) attributeSet).getDepth() > 1) {
                    zS0 = true;
                }
                z10 = zS0;
            }
        } else {
            z10 = zS0;
        }
        return this.f15408y0.r(view, str, context, attributeSet, z10, z11, true, e0.c());
    }

    final int c1(f0 f0Var, Rect rect) {
        int iK;
        boolean z10;
        boolean z11;
        if (f0Var != null) {
            iK = f0Var.k();
        } else {
            iK = rect != null ? rect.top : 0;
        }
        ActionBarContextView actionBarContextView = this.f15401v;
        if (actionBarContextView == null || !(actionBarContextView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            z10 = false;
        } else {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f15401v.getLayoutParams();
            boolean z12 = true;
            if (this.f15401v.isShown()) {
                if (this.f15404w0 == null) {
                    this.f15404w0 = new Rect();
                    this.f15406x0 = new Rect();
                }
                Rect rect2 = this.f15404w0;
                Rect rect3 = this.f15406x0;
                if (f0Var == null) {
                    rect2.set(rect);
                } else {
                    rect2.set(f0Var.i(), f0Var.k(), f0Var.j(), f0Var.h());
                }
                androidx.appcompat.widget.f0.a(this.f15361B, rect2, rect3);
                int i10 = rect2.top;
                int i11 = rect2.left;
                int i12 = rect2.right;
                f0 f0VarE = Q.E(this.f15361B);
                int i13 = f0VarE == null ? 0 : f0VarE.i();
                int iJ = f0VarE == null ? 0 : f0VarE.j();
                if (marginLayoutParams.topMargin == i10 && marginLayoutParams.leftMargin == i11 && marginLayoutParams.rightMargin == i12) {
                    z11 = false;
                } else {
                    marginLayoutParams.topMargin = i10;
                    marginLayoutParams.leftMargin = i11;
                    marginLayoutParams.rightMargin = i12;
                    z11 = true;
                }
                if (i10 <= 0 || this.f15364D != null) {
                    View view = this.f15364D;
                    if (view != null) {
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                        int i14 = marginLayoutParams2.height;
                        int i15 = marginLayoutParams.topMargin;
                        if (i14 != i15 || marginLayoutParams2.leftMargin != i13 || marginLayoutParams2.rightMargin != iJ) {
                            marginLayoutParams2.height = i15;
                            marginLayoutParams2.leftMargin = i13;
                            marginLayoutParams2.rightMargin = iJ;
                            this.f15364D.setLayoutParams(marginLayoutParams2);
                        }
                    }
                } else {
                    View view2 = new View(this.f15379k);
                    this.f15364D = view2;
                    view2.setVisibility(8);
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, marginLayoutParams.topMargin, 51);
                    layoutParams.leftMargin = i13;
                    layoutParams.rightMargin = iJ;
                    this.f15361B.addView(this.f15364D, -1, layoutParams);
                }
                View view3 = this.f15364D;
                z12 = view3 != null;
                if (z12 && view3.getVisibility() != 0) {
                    d1(this.f15364D);
                }
                if (!this.f15369I && z12) {
                    iK = 0;
                }
                z10 = z12;
                z12 = z11;
            } else if (marginLayoutParams.topMargin != 0) {
                marginLayoutParams.topMargin = 0;
                z10 = false;
            } else {
                z10 = false;
                z12 = false;
            }
            if (z12) {
                this.f15401v.setLayoutParams(marginLayoutParams);
            }
        }
        View view4 = this.f15364D;
        if (view4 != null) {
            view4.setVisibility(z10 ? 0 : 8);
        }
        return iK;
    }

    void d0() {
        androidx.appcompat.view.menu.g gVar;
        E e10 = this.f15393r;
        if (e10 != null) {
            e10.l();
        }
        if (this.f15403w != null) {
            this.f15381l.getDecorView().removeCallbacks(this.f15405x);
            if (this.f15403w.isShowing()) {
                try {
                    this.f15403w.dismiss();
                } catch (IllegalArgumentException unused) {
                }
            }
            this.f15403w = null;
        }
        g0();
        t tVarQ0 = q0(0, false);
        if (tVarQ0 == null || (gVar = tVarQ0.f15443j) == null) {
            return;
        }
        gVar.close();
    }

    @Override // androidx.appcompat.app.f
    public void e(View view, ViewGroup.LayoutParams layoutParams) {
        h0();
        ((ViewGroup) this.f15361B.findViewById(R.id.content)).addView(view, layoutParams);
        this.f15383m.c(this.f15381l.getCallback());
    }

    boolean e0(KeyEvent keyEvent) {
        View decorView;
        Object obj = this.f15377j;
        if (((obj instanceof C4524t.a) || (obj instanceof androidx.appcompat.app.o)) && (decorView = this.f15381l.getDecorView()) != null && C4524t.a(decorView, keyEvent)) {
            return true;
        }
        if (keyEvent.getKeyCode() == 82 && this.f15383m.b(this.f15381l.getCallback(), keyEvent)) {
            return true;
        }
        int keyCode = keyEvent.getKeyCode();
        return keyEvent.getAction() == 0 ? B0(keyCode, keyEvent) : E0(keyCode, keyEvent);
    }

    void f0(int i10) {
        t tVarQ0;
        t tVarQ1 = q0(i10, true);
        if (tVarQ1.f15443j != null) {
            Bundle bundle = new Bundle();
            tVarQ1.f15443j.Q(bundle);
            if (bundle.size() > 0) {
                tVarQ1.f15452s = bundle;
            }
            tVarQ1.f15443j.d0();
            tVarQ1.f15443j.clear();
        }
        tVarQ1.f15451r = true;
        tVarQ1.f15450q = true;
        if ((i10 != 108 && i10 != 0) || this.f15393r == null || (tVarQ0 = q0(0, false)) == null) {
            return;
        }
        tVarQ0.f15446m = false;
        M0(tVarQ0, null);
    }

    @Override // androidx.appcompat.app.f
    public Context g(Context context) {
        g gVar;
        Context context2;
        this.f15376i0 = true;
        int iZ0 = z0(context, U());
        if (androidx.appcompat.app.f.u(context)) {
            androidx.appcompat.app.f.N(context);
        }
        p106i0.h hVarT = T(context);
        if (f15358G0 && (context instanceof ContextThemeWrapper)) {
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
        if (!f15357F0) {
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
                p001a0.f.C0169f.a(dVar.getTheme());
            }
        } catch (NullPointerException unused3) {
        }
        return super.g(dVar);
    }

    void g0() {
        a0 a0Var = this.f15407y;
        if (a0Var != null) {
            a0Var.c();
        }
    }

    @Override // androidx.appcompat.app.f
    public <T extends View> T j(int i10) {
        h0();
        return (T) this.f15381l.findViewById(i10);
    }

    t j0(Menu menu) {
        t[] tVarArr = this.f15373X;
        int length = tVarArr != null ? tVarArr.length : 0;
        for (int i10 = 0; i10 < length; i10++) {
            t tVar = tVarArr[i10];
            if (tVar != null && tVar.f15443j == menu) {
                return tVar;
            }
        }
        return null;
    }

    @Override // androidx.appcompat.app.f
    public Context l() {
        return this.f15379k;
    }

    final Context l0() {
        androidx.appcompat.app.a aVarR = r();
        Context contextK = aVarR != null ? aVarR.k() : null;
        return contextK == null ? this.f15379k : contextK;
    }

    @Override // androidx.appcompat.app.f
    public int n() {
        return this.f15384m0;
    }

    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        return c0(view, str, context, attributeSet);
    }

    @Override // androidx.appcompat.app.f
    public MenuInflater p() {
        if (this.f15389p == null) {
            t0();
            androidx.appcompat.app.a aVar = this.f15387o;
            this.f15389p = new androidx.appcompat.view.g(aVar != null ? aVar.k() : this.f15379k);
        }
        return this.f15389p;
    }

    p106i0.h p0(Configuration configuration) {
        return k.b(configuration);
    }

    protected t q0(int i10, boolean z10) {
        t[] tVarArr = this.f15373X;
        if (tVarArr == null || tVarArr.length <= i10) {
            t[] tVarArr2 = new t[i10 + 1];
            if (tVarArr != null) {
                System.arraycopy(tVarArr, 0, tVarArr2, 0, tVarArr.length);
            }
            this.f15373X = tVarArr2;
            tVarArr = tVarArr2;
        }
        t tVar = tVarArr[i10];
        if (tVar != null) {
            return tVar;
        }
        t tVar2 = new t(i10);
        tVarArr[i10] = tVar2;
        return tVar2;
    }

    @Override // androidx.appcompat.app.f
    public androidx.appcompat.app.a r() {
        t0();
        return this.f15387o;
    }

    final CharSequence r0() {
        Object obj = this.f15377j;
        return obj instanceof Activity ? ((Activity) obj).getTitle() : this.f15391q;
    }

    @Override // androidx.appcompat.app.f
    public void s() {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.f15379k);
        if (layoutInflaterFrom.getFactory() == null) {
            C4525u.a(layoutInflaterFrom, this);
        } else {
            if (layoutInflaterFrom.getFactory2() instanceof g) {
                return;
            }
            Log.i("AppCompatDelegate", "The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's");
        }
    }

    final Window.Callback s0() {
        return this.f15381l.getCallback();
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
        if (this.f15367G && this.f15359A && (aVarR = r()) != null) {
            aVarR.m(configuration);
        }
        C2257k.b().g(this.f15379k);
        this.f15382l0 = new Configuration(this.f15379k.getResources().getConfiguration());
        P(false, false);
    }

    @Override // androidx.appcompat.app.f
    public void w(Bundle bundle) {
        String strC;
        this.f15376i0 = true;
        O(false);
        i0();
        Object obj = this.f15377j;
        if (obj instanceof Activity) {
            try {
                strC = androidx.core.app.g.c((Activity) obj);
            } catch (IllegalArgumentException unused) {
                strC = null;
            }
            if (strC != null) {
                androidx.appcompat.app.a aVarK0 = K0();
                if (aVarK0 == null) {
                    this.f15402v0 = true;
                } else {
                    aVarK0.r(true);
                }
            }
            androidx.appcompat.app.f.d(this);
        }
        this.f15382l0 = new Configuration(this.f15379k.getResources().getConfiguration());
        this.f15378j0 = true;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0045  */
    @Override // androidx.appcompat.app.f
    public void x() {
        if (this.f15377j instanceof Activity) {
            androidx.appcompat.app.f.D(this);
        }
        if (this.f15396s0) {
            this.f15381l.getDecorView().removeCallbacks(this.f15400u0);
        }
        this.f15380k0 = true;
        if (this.f15384m0 != -100) {
            Object obj = this.f15377j;
            if ((obj instanceof Activity) && ((Activity) obj).isChangingConfigurations()) {
                f15354C0.put(this.f15377j.getClass().getName(), Integer.valueOf(this.f15384m0));
            } else {
                f15354C0.remove(this.f15377j.getClass().getName());
            }
        } else {
            f15354C0.remove(this.f15377j.getClass().getName());
        }
        androidx.appcompat.app.a aVar = this.f15387o;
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
        return this.f15409z;
    }

    @Override // androidx.appcompat.app.f
    public void z() {
        androidx.appcompat.app.a aVarR = r();
        if (aVarR != null) {
            aVarR.u(true);
        }
    }

    int z0(Context context, int i10) {
        if (i10 == -100) {
            return -1;
        }
        if (i10 != -1) {
            if (i10 == 0) {
                if (((UiModeManager) context.getApplicationContext().getSystemService("uimode")).getNightMode() == 0) {
                    return -1;
                }
                return o0(context).c();
            }
            if (i10 != 1 && i10 != 2) {
                if (i10 == 3) {
                    return n0(context).c();
                }
                throw new IllegalStateException("Unknown value set for night mode. Please use one of the MODE_NIGHT values from AppCompatDelegate.");
            }
        }
        return i10;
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
        this.f15407y = null;
        this.f15409z = true;
        this.f15384m0 = -100;
        this.f15400u0 = new a();
        this.f15379k = context;
        this.f15385n = dVar;
        this.f15377j = obj;
        if (this.f15384m0 == -100 && (obj instanceof Dialog) && (cVarX0 = X0()) != null) {
            this.f15384m0 = cVarX0.e1().n();
        }
        if (this.f15384m0 == -100 && (num = (kVar = f15354C0).get(obj.getClass().getName())) != null) {
            this.f15384m0 = num.intValue();
            kVar.remove(obj.getClass().getName());
        }
        if (window != null) {
            S(window);
        }
        C2257k.h();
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
