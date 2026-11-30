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
import androidx.appcompat.view.WindowCallbackWrapper;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ContentFrameLayout;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.ViewStubCompat;
import androidx.appcompat.widget.h0;
import androidx.appcompat.widget.n0;
import androidx.appcompat.widget.o0;
import androidx.collection.l1;
import androidx.core.view.a1;
import androidx.core.view.c0;
import androidx.core.view.c1;
import androidx.core.view.k1;
import androidx.core.view.q0;
import androidx.p001lifecycle.e0;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
class AppCompatDelegateImpl extends androidx.appcompat.app.g implements androidx.appcompat.view.menu.f.a, LayoutInflater.Factory2 {

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private static final l1<String, Integer> f977j0 = new l1<>();

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private static final boolean f978k0 = false;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private static final int[] f979l0 = {R.attr.windowBackground};

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private static final boolean f980m0 = !"robolectric".equals(Build.FINGERPRINT);
    private boolean A;
    ViewGroup B;
    private TextView C;
    private View D;
    private boolean E;
    private boolean F;
    boolean G;
    boolean H;
    boolean I;
    boolean J;
    boolean K;
    private boolean L;
    private r[] M;
    private r N;
    private boolean O;
    private boolean P;
    private boolean Q;
    boolean R;
    private Configuration S;
    private int T;
    private int U;
    private int V;
    private boolean W;
    private p X;
    private p Y;
    boolean Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    int f981a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private final Runnable f982b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private boolean f983c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private Rect f984d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private Rect f985e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private androidx.appcompat.app.o f986f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private androidx.appcompat.app.q f987g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private OnBackInvokedDispatcher f988h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private OnBackInvokedCallback f989i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final Object f990j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final Context f991k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    Window f992l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private n f993m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    final androidx.appcompat.app.e f994n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    androidx.appcompat.app.a f995o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    MenuInflater f996p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private CharSequence f997q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private androidx.appcompat.widget.q f998r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private h f999s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private s f1000t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    androidx.appcompat.view.b f1001u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    ActionBarContextView f1002v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    PopupWindow f1003w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    Runnable f1004x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    a1 f1005y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f1006z;

    private class ListMenuDecorView extends ContentFrameLayout {
        public ListMenuDecorView(Context context) {
            super(context);
        }

        private boolean b(int i6, int i7) {
            return i6 < -5 || i7 < -5 || i6 > getWidth() + 5 || i7 > getHeight() + 5;
        }

        @Override // android.view.ViewGroup, android.view.View
        public boolean dispatchKeyEvent(KeyEvent keyEvent) {
            return AppCompatDelegateImpl.this.l0(keyEvent) || super.dispatchKeyEvent(keyEvent);
        }

        @Override // android.view.ViewGroup
        public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
            if (motionEvent.getAction() != 0 || !b((int) motionEvent.getX(), (int) motionEvent.getY())) {
                return super.onInterceptTouchEvent(motionEvent);
            }
            AppCompatDelegateImpl.this.f0(0);
            return true;
        }

        @Override // android.view.View
        public void setBackgroundResource(int i6) {
            setBackgroundDrawable(j.a.b(getContext(), i6));
        }
    }

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AppCompatDelegateImpl appCompatDelegateImpl = AppCompatDelegateImpl.this;
            if ((appCompatDelegateImpl.f981a0 & 1) != 0) {
                appCompatDelegateImpl.m0(0);
            }
            AppCompatDelegateImpl appCompatDelegateImpl2 = AppCompatDelegateImpl.this;
            if ((appCompatDelegateImpl2.f981a0 & 4096) != 0) {
                appCompatDelegateImpl2.m0(108);
            }
            AppCompatDelegateImpl appCompatDelegateImpl3 = AppCompatDelegateImpl.this;
            appCompatDelegateImpl3.Z = false;
            appCompatDelegateImpl3.f981a0 = 0;
        }
    }

    class b implements c0 {
        b() {
        }

        @Override // androidx.core.view.c0
        public k1 b(View view, k1 k1Var) {
            int iM = k1Var.m();
            int iJ1 = AppCompatDelegateImpl.this.j1(k1Var, null);
            if (iM != iJ1) {
                k1Var = k1Var.v(k1Var.k(), iJ1, k1Var.l(), k1Var.j());
            }
            return q0.X(view, k1Var);
        }
    }

    class c implements ContentFrameLayout.a {
        c() {
        }

        @Override // androidx.appcompat.widget.ContentFrameLayout.a
        public void a() {
        }

        @Override // androidx.appcompat.widget.ContentFrameLayout.a
        public void onDetachedFromWindow() {
            AppCompatDelegateImpl.this.k0();
        }
    }

    class d implements Runnable {

        class a extends c1 {
            a() {
            }

            @Override // androidx.core.view.b1
            public void onAnimationEnd(View view) {
                AppCompatDelegateImpl.this.f1002v.setAlpha(1.0f);
                AppCompatDelegateImpl.this.f1005y.g(null);
                AppCompatDelegateImpl.this.f1005y = null;
            }

            @Override // androidx.core.view.c1, androidx.core.view.b1
            public void onAnimationStart(View view) {
                AppCompatDelegateImpl.this.f1002v.setVisibility(0);
            }
        }

        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AppCompatDelegateImpl appCompatDelegateImpl = AppCompatDelegateImpl.this;
            appCompatDelegateImpl.f1003w.showAtLocation(appCompatDelegateImpl.f1002v, 55, 0, 0);
            AppCompatDelegateImpl.this.n0();
            if (!AppCompatDelegateImpl.this.Z0()) {
                AppCompatDelegateImpl.this.f1002v.setAlpha(1.0f);
                AppCompatDelegateImpl.this.f1002v.setVisibility(0);
            } else {
                AppCompatDelegateImpl.this.f1002v.setAlpha(0.0f);
                AppCompatDelegateImpl appCompatDelegateImpl2 = AppCompatDelegateImpl.this;
                appCompatDelegateImpl2.f1005y = q0.e(appCompatDelegateImpl2.f1002v).b(1.0f);
                AppCompatDelegateImpl.this.f1005y.g(new a());
            }
        }
    }

    class e extends c1 {
        e() {
        }

        @Override // androidx.core.view.b1
        public void onAnimationEnd(View view) {
            AppCompatDelegateImpl.this.f1002v.setAlpha(1.0f);
            AppCompatDelegateImpl.this.f1005y.g(null);
            AppCompatDelegateImpl.this.f1005y = null;
        }

        @Override // androidx.core.view.c1, androidx.core.view.b1
        public void onAnimationStart(View view) {
            AppCompatDelegateImpl.this.f1002v.setVisibility(0);
            if (AppCompatDelegateImpl.this.f1002v.getParent() instanceof View) {
                q0.i0((View) AppCompatDelegateImpl.this.f1002v.getParent());
            }
        }
    }

    private class f implements androidx.appcompat.app.b {
        f() {
        }
    }

    interface g {
        boolean a(int i6);

        View onCreatePanelView(int i6);
    }

    private final class h implements androidx.appcompat.view.menu.k.a {
        h() {
        }

        @Override // androidx.appcompat.view.menu.k.a
        public void b(androidx.appcompat.view.menu.f fVar, boolean z6) {
            AppCompatDelegateImpl.this.d0(fVar);
        }

        @Override // androidx.appcompat.view.menu.k.a
        public boolean c(androidx.appcompat.view.menu.f fVar) {
            Window.Callback callbackZ0 = AppCompatDelegateImpl.this.z0();
            if (callbackZ0 == null) {
                return true;
            }
            callbackZ0.onMenuOpened(108, fVar);
            return true;
        }
    }

    class i implements androidx.appcompat.view.b.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private androidx.appcompat.view.b.a f1016a;

        class a extends c1 {
            a() {
            }

            @Override // androidx.core.view.b1
            public void onAnimationEnd(View view) {
                AppCompatDelegateImpl.this.f1002v.setVisibility(8);
                AppCompatDelegateImpl appCompatDelegateImpl = AppCompatDelegateImpl.this;
                PopupWindow popupWindow = appCompatDelegateImpl.f1003w;
                if (popupWindow != null) {
                    popupWindow.dismiss();
                } else if (appCompatDelegateImpl.f1002v.getParent() instanceof View) {
                    q0.i0((View) AppCompatDelegateImpl.this.f1002v.getParent());
                }
                AppCompatDelegateImpl.this.f1002v.k();
                AppCompatDelegateImpl.this.f1005y.g(null);
                AppCompatDelegateImpl appCompatDelegateImpl2 = AppCompatDelegateImpl.this;
                appCompatDelegateImpl2.f1005y = null;
                q0.i0(appCompatDelegateImpl2.B);
            }
        }

        public i(androidx.appcompat.view.b.a aVar) {
            this.f1016a = aVar;
        }

        @Override // androidx.appcompat.view.b.a
        public boolean a(androidx.appcompat.view.b bVar, Menu menu) {
            return this.f1016a.a(bVar, menu);
        }

        @Override // androidx.appcompat.view.b.a
        public boolean b(androidx.appcompat.view.b bVar, MenuItem menuItem) {
            return this.f1016a.b(bVar, menuItem);
        }

        @Override // androidx.appcompat.view.b.a
        public boolean c(androidx.appcompat.view.b bVar, Menu menu) {
            q0.i0(AppCompatDelegateImpl.this.B);
            return this.f1016a.c(bVar, menu);
        }

        @Override // androidx.appcompat.view.b.a
        public void d(androidx.appcompat.view.b bVar) {
            this.f1016a.d(bVar);
            AppCompatDelegateImpl appCompatDelegateImpl = AppCompatDelegateImpl.this;
            if (appCompatDelegateImpl.f1003w != null) {
                appCompatDelegateImpl.f992l.getDecorView().removeCallbacks(AppCompatDelegateImpl.this.f1004x);
            }
            AppCompatDelegateImpl appCompatDelegateImpl2 = AppCompatDelegateImpl.this;
            if (appCompatDelegateImpl2.f1002v != null) {
                appCompatDelegateImpl2.n0();
                AppCompatDelegateImpl appCompatDelegateImpl3 = AppCompatDelegateImpl.this;
                appCompatDelegateImpl3.f1005y = q0.e(appCompatDelegateImpl3.f1002v).b(0.0f);
                AppCompatDelegateImpl.this.f1005y.g(new a());
            }
            AppCompatDelegateImpl appCompatDelegateImpl4 = AppCompatDelegateImpl.this;
            androidx.appcompat.app.e eVar = appCompatDelegateImpl4.f994n;
            if (eVar != null) {
                eVar.onSupportActionModeFinished(appCompatDelegateImpl4.f1001u);
            }
            AppCompatDelegateImpl appCompatDelegateImpl5 = AppCompatDelegateImpl.this;
            appCompatDelegateImpl5.f1001u = null;
            q0.i0(appCompatDelegateImpl5.B);
            AppCompatDelegateImpl.this.h1();
        }
    }

    static class j {
        static boolean a(PowerManager powerManager) {
            return powerManager.isPowerSaveMode();
        }

        static String b(Locale locale) {
            return locale.toLanguageTag();
        }
    }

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

        static p4.j b(Configuration configuration) {
            return p4.j.b(configuration.getLocales().toLanguageTags());
        }

        public static void c(p4.j jVar) {
            LocaleList.setDefault(LocaleList.forLanguageTags(jVar.g()));
        }

        static void d(Configuration configuration, p4.j jVar) {
            configuration.setLocales(LocaleList.forLanguageTags(jVar.g()));
        }
    }

    static class l {
        static void a(Configuration configuration, Configuration configuration2, Configuration configuration3) {
            int i6 = configuration.colorMode & 3;
            int i7 = configuration2.colorMode;
            if (i6 != (i7 & 3)) {
                configuration3.colorMode |= i7 & 3;
            }
            int i8 = configuration.colorMode & 12;
            int i9 = configuration2.colorMode;
            if (i8 != (i9 & 12)) {
                configuration3.colorMode |= i9 & 12;
            }
        }
    }

    static class m {
        static OnBackInvokedDispatcher a(Activity activity) {
            return activity.getOnBackInvokedDispatcher();
        }

        static OnBackInvokedCallback b(Object obj, final AppCompatDelegateImpl appCompatDelegateImpl) {
            Objects.requireNonNull(appCompatDelegateImpl);
            OnBackInvokedCallback onBackInvokedCallback = new OnBackInvokedCallback() { // from class: androidx.appcompat.app.k
                public final void onBackInvoked() {
                    appCompatDelegateImpl.H0();
                }
            };
            androidx.appcompat.app.j.a(obj).registerOnBackInvokedCallback(1000000, onBackInvokedCallback);
            return onBackInvokedCallback;
        }

        static void c(Object obj, Object obj2) {
            androidx.appcompat.app.j.a(obj).unregisterOnBackInvokedCallback(androidx.appcompat.app.i.a(obj2));
        }
    }

    class n extends WindowCallbackWrapper {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private g f1019a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f1020b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f1021c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f1022d;

        n(Window.Callback callback) {
            super(callback);
        }

        public boolean b(Window.Callback callback, KeyEvent keyEvent) {
            try {
                this.f1021c = true;
                return callback.dispatchKeyEvent(keyEvent);
            } finally {
                this.f1021c = false;
            }
        }

        public void c(Window.Callback callback) {
            try {
                this.f1020b = true;
                callback.onContentChanged();
            } finally {
                this.f1020b = false;
            }
        }

        public void d(Window.Callback callback, int i6, Menu menu) {
            try {
                this.f1022d = true;
                callback.onPanelClosed(i6, menu);
            } finally {
                this.f1022d = false;
            }
        }

        @Override // androidx.appcompat.view.WindowCallbackWrapper, android.view.Window.Callback
        public boolean dispatchKeyEvent(KeyEvent keyEvent) {
            if (this.f1021c) {
                return a().dispatchKeyEvent(keyEvent);
            }
            return AppCompatDelegateImpl.this.l0(keyEvent) || super.dispatchKeyEvent(keyEvent);
        }

        @Override // androidx.appcompat.view.WindowCallbackWrapper, android.view.Window.Callback
        public boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
            return super.dispatchKeyShortcutEvent(keyEvent) || AppCompatDelegateImpl.this.K0(keyEvent.getKeyCode(), keyEvent);
        }

        void e(g gVar) {
            this.f1019a = gVar;
        }

        final ActionMode f(ActionMode.Callback callback) {
            androidx.appcompat.view.f.a aVar = new androidx.appcompat.view.f.a(AppCompatDelegateImpl.this.f991k, callback);
            androidx.appcompat.view.b bVarT = AppCompatDelegateImpl.this.T(aVar);
            if (bVarT != null) {
                return aVar.e(bVarT);
            }
            return null;
        }

        @Override // androidx.appcompat.view.WindowCallbackWrapper, android.view.Window.Callback
        public void onContentChanged() {
            if (this.f1020b) {
                a().onContentChanged();
            }
        }

        @Override // androidx.appcompat.view.WindowCallbackWrapper, android.view.Window.Callback
        public boolean onCreatePanelMenu(int i6, Menu menu) {
            if (i6 != 0 || (menu instanceof androidx.appcompat.view.menu.f)) {
                return super.onCreatePanelMenu(i6, menu);
            }
            return false;
        }

        @Override // androidx.appcompat.view.WindowCallbackWrapper, android.view.Window.Callback
        public View onCreatePanelView(int i6) {
            View viewOnCreatePanelView;
            g gVar = this.f1019a;
            return (gVar == null || (viewOnCreatePanelView = gVar.onCreatePanelView(i6)) == null) ? super.onCreatePanelView(i6) : viewOnCreatePanelView;
        }

        @Override // androidx.appcompat.view.WindowCallbackWrapper, android.view.Window.Callback
        public boolean onMenuOpened(int i6, Menu menu) {
            super.onMenuOpened(i6, menu);
            AppCompatDelegateImpl.this.N0(i6);
            return true;
        }

        @Override // androidx.appcompat.view.WindowCallbackWrapper, android.view.Window.Callback
        public void onPanelClosed(int i6, Menu menu) {
            if (this.f1022d) {
                a().onPanelClosed(i6, menu);
            } else {
                super.onPanelClosed(i6, menu);
                AppCompatDelegateImpl.this.O0(i6);
            }
        }

        @Override // androidx.appcompat.view.WindowCallbackWrapper, android.view.Window.Callback
        public boolean onPreparePanel(int i6, View view, Menu menu) {
            androidx.appcompat.view.menu.f fVar = menu instanceof androidx.appcompat.view.menu.f ? (androidx.appcompat.view.menu.f) menu : null;
            if (i6 == 0 && fVar == null) {
                return false;
            }
            if (fVar != null) {
                fVar.b0(true);
            }
            g gVar = this.f1019a;
            boolean zOnPreparePanel = gVar != null && gVar.a(i6);
            if (!zOnPreparePanel) {
                zOnPreparePanel = super.onPreparePanel(i6, view, menu);
            }
            if (fVar != null) {
                fVar.b0(false);
            }
            return zOnPreparePanel;
        }

        @Override // androidx.appcompat.view.WindowCallbackWrapper, android.view.Window.Callback
        public void onProvideKeyboardShortcuts(List<KeyboardShortcutGroup> list, Menu menu, int i6) {
            androidx.appcompat.view.menu.f fVar;
            r rVarX0 = AppCompatDelegateImpl.this.x0(0, true);
            if (rVarX0 == null || (fVar = rVarX0.f1040j) == null) {
                super.onProvideKeyboardShortcuts(list, menu, i6);
            } else {
                super.onProvideKeyboardShortcuts(list, fVar, i6);
            }
        }

        @Override // androidx.appcompat.view.WindowCallbackWrapper, android.view.Window.Callback
        public ActionMode onWindowStartingActionMode(ActionMode.Callback callback) {
            return null;
        }

        @Override // androidx.appcompat.view.WindowCallbackWrapper, android.view.Window.Callback
        public ActionMode onWindowStartingActionMode(ActionMode.Callback callback, int i6) {
            return (AppCompatDelegateImpl.this.F0() && i6 == 0) ? f(callback) : super.onWindowStartingActionMode(callback, i6);
        }
    }

    private class o extends p {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final PowerManager f1024c;

        o(Context context) {
            super();
            this.f1024c = (PowerManager) context.getApplicationContext().getSystemService("power");
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.p
        IntentFilter b() {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.os.action.POWER_SAVE_MODE_CHANGED");
            return intentFilter;
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.p
        public int c() {
            return j.a(this.f1024c) ? 2 : 1;
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.p
        public void d() {
            AppCompatDelegateImpl.this.f();
        }
    }

    abstract class p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private BroadcastReceiver f1026a;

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
            BroadcastReceiver broadcastReceiver = this.f1026a;
            if (broadcastReceiver != null) {
                try {
                    AppCompatDelegateImpl.this.f991k.unregisterReceiver(broadcastReceiver);
                } catch (IllegalArgumentException unused) {
                }
                this.f1026a = null;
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
            if (this.f1026a == null) {
                this.f1026a = new a();
            }
            AppCompatDelegateImpl.this.f991k.registerReceiver(this.f1026a, intentFilterB);
        }
    }

    private class q extends p {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final y f1029c;

        q(y yVar) {
            super();
            this.f1029c = yVar;
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.p
        IntentFilter b() {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.TIME_SET");
            intentFilter.addAction("android.intent.action.TIMEZONE_CHANGED");
            intentFilter.addAction("android.intent.action.TIME_TICK");
            return intentFilter;
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.p
        public int c() {
            return this.f1029c.d() ? 2 : 1;
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.p
        public void d() {
            AppCompatDelegateImpl.this.f();
        }
    }

    protected static final class r {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f1031a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f1032b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f1033c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f1034d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f1035e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f1036f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        ViewGroup f1037g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        View f1038h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        View f1039i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        androidx.appcompat.view.menu.f f1040j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        androidx.appcompat.view.menu.d f1041k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        Context f1042l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        boolean f1043m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        boolean f1044n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        boolean f1045o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public boolean f1046p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        boolean f1047q = false;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        boolean f1048r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        Bundle f1049s;

        r(int i6) {
            this.f1031a = i6;
        }

        androidx.appcompat.view.menu.l a(androidx.appcompat.view.menu.k.a aVar) {
            if (this.f1040j == null) {
                return null;
            }
            if (this.f1041k == null) {
                androidx.appcompat.view.menu.d dVar = new androidx.appcompat.view.menu.d(this.f1042l, i.g.f16869j);
                this.f1041k = dVar;
                dVar.h(aVar);
                this.f1040j.b(this.f1041k);
            }
            return this.f1041k.j(this.f1037g);
        }

        public boolean b() {
            if (this.f1038h == null) {
                return false;
            }
            return this.f1039i != null || this.f1041k.a().getCount() > 0;
        }

        void c(androidx.appcompat.view.menu.f fVar) {
            androidx.appcompat.view.menu.d dVar;
            androidx.appcompat.view.menu.f fVar2 = this.f1040j;
            if (fVar == fVar2) {
                return;
            }
            if (fVar2 != null) {
                fVar2.P(this.f1041k);
            }
            this.f1040j = fVar;
            if (fVar == null || (dVar = this.f1041k) == null) {
                return;
            }
            fVar.b(dVar);
        }

        void d(Context context) {
            TypedValue typedValue = new TypedValue();
            Resources.Theme themeNewTheme = context.getResources().newTheme();
            themeNewTheme.setTo(context.getTheme());
            themeNewTheme.resolveAttribute(i.a.f16762a, typedValue, true);
            int i6 = typedValue.resourceId;
            if (i6 != 0) {
                themeNewTheme.applyStyle(i6, true);
            }
            themeNewTheme.resolveAttribute(i.a.H, typedValue, true);
            int i7 = typedValue.resourceId;
            if (i7 != 0) {
                themeNewTheme.applyStyle(i7, true);
            } else {
                themeNewTheme.applyStyle(i.i.f16897e, true);
            }
            androidx.appcompat.view.d dVar = new androidx.appcompat.view.d(context, 0);
            dVar.getTheme().setTo(themeNewTheme);
            this.f1042l = dVar;
            TypedArray typedArrayObtainStyledAttributes = dVar.obtainStyledAttributes(i.j.f17022y0);
            this.f1032b = typedArrayObtainStyledAttributes.getResourceId(i.j.B0, 0);
            this.f1036f = typedArrayObtainStyledAttributes.getResourceId(i.j.A0, 0);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    private final class s implements androidx.appcompat.view.menu.k.a {
        s() {
        }

        @Override // androidx.appcompat.view.menu.k.a
        public void b(androidx.appcompat.view.menu.f fVar, boolean z6) {
            androidx.appcompat.view.menu.f fVarD = fVar.D();
            boolean z7 = fVarD != fVar;
            AppCompatDelegateImpl appCompatDelegateImpl = AppCompatDelegateImpl.this;
            if (z7) {
                fVar = fVarD;
            }
            r rVarQ0 = appCompatDelegateImpl.q0(fVar);
            if (rVarQ0 != null) {
                if (!z7) {
                    AppCompatDelegateImpl.this.g0(rVarQ0, z6);
                } else {
                    AppCompatDelegateImpl.this.c0(rVarQ0.f1031a, rVarQ0, fVarD);
                    AppCompatDelegateImpl.this.g0(rVarQ0, true);
                }
            }
        }

        @Override // androidx.appcompat.view.menu.k.a
        public boolean c(androidx.appcompat.view.menu.f fVar) {
            Window.Callback callbackZ0;
            if (fVar != fVar.D()) {
                return true;
            }
            AppCompatDelegateImpl appCompatDelegateImpl = AppCompatDelegateImpl.this;
            if (!appCompatDelegateImpl.G || (callbackZ0 = appCompatDelegateImpl.z0()) == null || AppCompatDelegateImpl.this.R) {
                return true;
            }
            callbackZ0.onMenuOpened(108, fVar);
            return true;
        }
    }

    AppCompatDelegateImpl(Activity activity, androidx.appcompat.app.e eVar) {
        this(activity, null, eVar, activity);
    }

    private void A0() {
        o0();
        if (this.G && this.f995o == null) {
            Object obj = this.f990j;
            if (obj instanceof Activity) {
                this.f995o = new z((Activity) this.f990j, this.H);
            } else if (obj instanceof Dialog) {
                this.f995o = new z((Dialog) this.f990j);
            }
            androidx.appcompat.app.a aVar = this.f995o;
            if (aVar != null) {
                aVar.r(this.f983c0);
            }
        }
    }

    private boolean B0(r rVar) {
        View view = rVar.f1039i;
        if (view != null) {
            rVar.f1038h = view;
            return true;
        }
        if (rVar.f1040j == null) {
            return false;
        }
        if (this.f1000t == null) {
            this.f1000t = new s();
        }
        View view2 = (View) rVar.a(this.f1000t);
        rVar.f1038h = view2;
        return view2 != null;
    }

    private boolean C0(r rVar) {
        rVar.d(s0());
        rVar.f1037g = new ListMenuDecorView(rVar.f1042l);
        rVar.f1033c = 81;
        return true;
    }

    private boolean D0(r rVar) {
        Resources.Theme themeNewTheme;
        Context context = this.f991k;
        int i6 = rVar.f1031a;
        if ((i6 == 0 || i6 == 108) && this.f998r != null) {
            TypedValue typedValue = new TypedValue();
            Resources.Theme theme = context.getTheme();
            theme.resolveAttribute(i.a.f16767f, typedValue, true);
            if (typedValue.resourceId != 0) {
                themeNewTheme = context.getResources().newTheme();
                themeNewTheme.setTo(theme);
                themeNewTheme.applyStyle(typedValue.resourceId, true);
                themeNewTheme.resolveAttribute(i.a.f16768g, typedValue, true);
            } else {
                theme.resolveAttribute(i.a.f16768g, typedValue, true);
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
        androidx.appcompat.view.menu.f fVar = new androidx.appcompat.view.menu.f(context);
        fVar.S(this);
        rVar.c(fVar);
        return true;
    }

    private void E0(int i6) {
        this.f981a0 = (1 << i6) | this.f981a0;
        if (this.Z) {
            return;
        }
        q0.d0(this.f992l.getDecorView(), this.f982b0);
        this.Z = true;
    }

    private boolean J0(int i6, KeyEvent keyEvent) {
        if (keyEvent.getRepeatCount() != 0) {
            return false;
        }
        r rVarX0 = x0(i6, true);
        if (rVarX0.f1045o) {
            return false;
        }
        return U0(rVarX0, keyEvent);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0062  */
    private boolean M0(int i6, KeyEvent keyEvent) {
        boolean zU0;
        AudioManager audioManager;
        androidx.appcompat.widget.q qVar;
        if (this.f1001u != null) {
            return false;
        }
        boolean zD = true;
        r rVarX0 = x0(i6, true);
        if (i6 != 0 || (qVar = this.f998r) == null || !qVar.a() || ViewConfiguration.get(this.f991k).hasPermanentMenuKey()) {
            boolean z6 = rVarX0.f1045o;
            if (z6 || rVarX0.f1044n) {
                g0(rVarX0, true);
                zD = z6;
            } else if (rVarX0.f1043m) {
                if (rVarX0.f1048r) {
                    rVarX0.f1043m = false;
                    zU0 = U0(rVarX0, keyEvent);
                } else {
                    zU0 = true;
                }
                if (zU0) {
                    R0(rVarX0, keyEvent);
                } else {
                    zD = false;
                }
            } else {
                zD = false;
            }
        } else if (this.f998r.c()) {
            zD = this.f998r.d();
        } else if (this.R || !U0(rVarX0, keyEvent)) {
            zD = false;
        } else {
            zD = this.f998r.b();
        }
        if (zD && (audioManager = (AudioManager) this.f991k.getApplicationContext().getSystemService("audio")) != null) {
            audioManager.playSoundEffect(0);
        }
        return zD;
    }

    /* JADX WARN: Code duplicated, block: B:64:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:70:? A[RETURN, SYNTHETIC] */
    private void R0(r rVar, KeyEvent keyEvent) {
        int i6;
        ViewGroup.LayoutParams layoutParams;
        if (rVar.f1045o || this.R) {
            return;
        }
        if (rVar.f1031a == 0 && (this.f991k.getResources().getConfiguration().screenLayout & 15) == 4) {
            return;
        }
        Window.Callback callbackZ0 = z0();
        if (callbackZ0 != null && !callbackZ0.onMenuOpened(rVar.f1031a, rVar.f1040j)) {
            g0(rVar, true);
            return;
        }
        WindowManager windowManager = (WindowManager) this.f991k.getSystemService("window");
        if (windowManager != null && U0(rVar, keyEvent)) {
            ViewGroup viewGroup = rVar.f1037g;
            if (viewGroup != null && !rVar.f1047q) {
                View view = rVar.f1039i;
                if (view != null && (layoutParams = view.getLayoutParams()) != null && layoutParams.width == -1) {
                    i6 = -1;
                }
                rVar.f1044n = false;
                WindowManager.LayoutParams layoutParams2 = new WindowManager.LayoutParams(i6, -2, rVar.f1034d, rVar.f1035e, 1002, 8519680, -3);
                layoutParams2.gravity = rVar.f1033c;
                layoutParams2.windowAnimations = rVar.f1036f;
                windowManager.addView(rVar.f1037g, layoutParams2);
                rVar.f1045o = true;
                if (rVar.f1031a == 0) {
                    h1();
                }
            }
            if (viewGroup == null) {
                if (!C0(rVar) || rVar.f1037g == null) {
                    return;
                }
            } else if (rVar.f1047q && viewGroup.getChildCount() > 0) {
                rVar.f1037g.removeAllViews();
            }
            if (!B0(rVar) || !rVar.b()) {
                rVar.f1047q = true;
                return;
            }
            ViewGroup.LayoutParams layoutParams3 = rVar.f1038h.getLayoutParams();
            if (layoutParams3 == null) {
                layoutParams3 = new ViewGroup.LayoutParams(-2, -2);
            }
            rVar.f1037g.setBackgroundResource(rVar.f1032b);
            ViewParent parent = rVar.f1038h.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(rVar.f1038h);
            }
            rVar.f1037g.addView(rVar.f1038h, layoutParams3);
            if (!rVar.f1038h.hasFocus()) {
                rVar.f1038h.requestFocus();
            }
            i6 = -2;
            rVar.f1044n = false;
            WindowManager.LayoutParams layoutParams4 = new WindowManager.LayoutParams(i6, -2, rVar.f1034d, rVar.f1035e, 1002, 8519680, -3);
            layoutParams4.gravity = rVar.f1033c;
            layoutParams4.windowAnimations = rVar.f1036f;
            windowManager.addView(rVar.f1037g, layoutParams4);
            rVar.f1045o = true;
            if (rVar.f1031a == 0) {
                h1();
            }
        }
    }

    private boolean T0(r rVar, int i6, KeyEvent keyEvent, int i7) {
        androidx.appcompat.view.menu.f fVar;
        boolean zPerformShortcut = false;
        if (keyEvent.isSystem()) {
            return false;
        }
        if ((rVar.f1043m || U0(rVar, keyEvent)) && (fVar = rVar.f1040j) != null) {
            zPerformShortcut = fVar.performShortcut(i6, keyEvent, i7);
        }
        if (zPerformShortcut && (i7 & 1) == 0 && this.f998r == null) {
            g0(rVar, true);
        }
        return zPerformShortcut;
    }

    private boolean U0(r rVar, KeyEvent keyEvent) {
        androidx.appcompat.widget.q qVar;
        androidx.appcompat.widget.q qVar2;
        androidx.appcompat.widget.q qVar3;
        if (this.R) {
            return false;
        }
        if (rVar.f1043m) {
            return true;
        }
        r rVar2 = this.N;
        if (rVar2 != null && rVar2 != rVar) {
            g0(rVar2, false);
        }
        Window.Callback callbackZ0 = z0();
        if (callbackZ0 != null) {
            rVar.f1039i = callbackZ0.onCreatePanelView(rVar.f1031a);
        }
        int i6 = rVar.f1031a;
        boolean z6 = i6 == 0 || i6 == 108;
        if (z6 && (qVar3 = this.f998r) != null) {
            qVar3.f();
        }
        if (rVar.f1039i == null && (!z6 || !(S0() instanceof w))) {
            androidx.appcompat.view.menu.f fVar = rVar.f1040j;
            if (fVar == null || rVar.f1048r) {
                if (fVar == null && (!D0(rVar) || rVar.f1040j == null)) {
                    return false;
                }
                if (z6 && this.f998r != null) {
                    if (this.f999s == null) {
                        this.f999s = new h();
                    }
                    this.f998r.e(rVar.f1040j, this.f999s);
                }
                rVar.f1040j.e0();
                if (!callbackZ0.onCreatePanelMenu(rVar.f1031a, rVar.f1040j)) {
                    rVar.c(null);
                    if (z6 && (qVar = this.f998r) != null) {
                        qVar.e(null, this.f999s);
                    }
                    return false;
                }
                rVar.f1048r = false;
            }
            rVar.f1040j.e0();
            Bundle bundle = rVar.f1049s;
            if (bundle != null) {
                rVar.f1040j.Q(bundle);
                rVar.f1049s = null;
            }
            if (!callbackZ0.onPreparePanel(0, rVar.f1039i, rVar.f1040j)) {
                if (z6 && (qVar2 = this.f998r) != null) {
                    qVar2.e(null, this.f999s);
                }
                rVar.f1040j.d0();
                return false;
            }
            boolean z7 = KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1;
            rVar.f1046p = z7;
            rVar.f1040j.setQwertyMode(z7);
            rVar.f1040j.d0();
        }
        rVar.f1043m = true;
        rVar.f1044n = false;
        this.N = rVar;
        return true;
    }

    private void V0(boolean z6) {
        androidx.appcompat.widget.q qVar = this.f998r;
        if (qVar == null || !qVar.a() || (ViewConfiguration.get(this.f991k).hasPermanentMenuKey() && !this.f998r.g())) {
            r rVarX0 = x0(0, true);
            rVarX0.f1047q = true;
            g0(rVarX0, false);
            R0(rVarX0, null);
            return;
        }
        Window.Callback callbackZ0 = z0();
        if (this.f998r.c() && z6) {
            this.f998r.d();
            if (this.R) {
                return;
            }
            callbackZ0.onPanelClosed(108, x0(0, true).f1040j);
            return;
        }
        if (callbackZ0 == null || this.R) {
            return;
        }
        if (this.Z && (this.f981a0 & 1) != 0) {
            this.f992l.getDecorView().removeCallbacks(this.f982b0);
            this.f982b0.run();
        }
        r rVarX1 = x0(0, true);
        androidx.appcompat.view.menu.f fVar = rVarX1.f1040j;
        if (fVar == null || rVarX1.f1048r || !callbackZ0.onPreparePanel(0, rVarX1.f1039i, fVar)) {
            return;
        }
        callbackZ0.onMenuOpened(108, rVarX1.f1040j);
        this.f998r.b();
    }

    private boolean W(boolean z6) {
        return X(z6, true);
    }

    private int W0(int i6) {
        if (i6 == 8) {
            return 108;
        }
        if (i6 == 9) {
            return 109;
        }
        return i6;
    }

    private boolean X(boolean z6, boolean z7) {
        if (this.R) {
            return false;
        }
        int iB0 = b0();
        int iG0 = G0(this.f991k, iB0);
        p4.j jVarA0 = Build.VERSION.SDK_INT < 33 ? a0(this.f991k) : null;
        if (!z7 && jVarA0 != null) {
            jVarA0 = w0(this.f991k.getResources().getConfiguration());
        }
        boolean zG1 = g1(iG0, jVarA0, z6);
        if (iB0 == 0) {
            v0(this.f991k).e();
        } else {
            p pVar = this.X;
            if (pVar != null) {
                pVar.a();
            }
        }
        if (iB0 == 3) {
            u0(this.f991k).e();
            return zG1;
        }
        p pVar2 = this.Y;
        if (pVar2 != null) {
            pVar2.a();
        }
        return zG1;
    }

    private void Y() {
        ContentFrameLayout contentFrameLayout = (ContentFrameLayout) this.B.findViewById(R.id.content);
        View decorView = this.f992l.getDecorView();
        contentFrameLayout.a(decorView.getPaddingLeft(), decorView.getPaddingTop(), decorView.getPaddingRight(), decorView.getPaddingBottom());
        TypedArray typedArrayObtainStyledAttributes = this.f991k.obtainStyledAttributes(i.j.f17022y0);
        typedArrayObtainStyledAttributes.getValue(i.j.K0, contentFrameLayout.getMinWidthMajor());
        typedArrayObtainStyledAttributes.getValue(i.j.L0, contentFrameLayout.getMinWidthMinor());
        if (typedArrayObtainStyledAttributes.hasValue(i.j.I0)) {
            typedArrayObtainStyledAttributes.getValue(i.j.I0, contentFrameLayout.getFixedWidthMajor());
        }
        if (typedArrayObtainStyledAttributes.hasValue(i.j.J0)) {
            typedArrayObtainStyledAttributes.getValue(i.j.J0, contentFrameLayout.getFixedWidthMinor());
        }
        if (typedArrayObtainStyledAttributes.hasValue(i.j.G0)) {
            typedArrayObtainStyledAttributes.getValue(i.j.G0, contentFrameLayout.getFixedHeightMajor());
        }
        if (typedArrayObtainStyledAttributes.hasValue(i.j.H0)) {
            typedArrayObtainStyledAttributes.getValue(i.j.H0, contentFrameLayout.getFixedHeightMinor());
        }
        typedArrayObtainStyledAttributes.recycle();
        contentFrameLayout.requestLayout();
    }

    private void Z(Window window) {
        if (this.f992l != null) {
            throw new IllegalStateException("AppCompat has already installed itself into the Window");
        }
        Window.Callback callback = window.getCallback();
        if (callback instanceof n) {
            throw new IllegalStateException("AppCompat has already installed itself into the Window");
        }
        n nVar = new n(callback);
        this.f993m = nVar;
        window.setCallback(nVar);
        h0 h0VarU = h0.u(this.f991k, null, f979l0);
        Drawable drawableH = h0VarU.h(0);
        if (drawableH != null) {
            window.setBackgroundDrawable(drawableH);
        }
        h0VarU.x();
        this.f992l = window;
        if (Build.VERSION.SDK_INT < 33 || this.f988h0 != null) {
            return;
        }
        P(null);
    }

    private boolean a1(ViewParent viewParent) {
        if (viewParent == null) {
            return false;
        }
        View decorView = this.f992l.getDecorView();
        while (viewParent != null) {
            if (viewParent == decorView || !(viewParent instanceof View) || ((View) viewParent).isAttachedToWindow()) {
                return false;
            }
            viewParent = viewParent.getParent();
        }
        return true;
    }

    private int b0() {
        int i6 = this.T;
        return i6 != -100 ? i6 : androidx.appcompat.app.g.o();
    }

    private void d1() {
        if (this.A) {
            throw new AndroidRuntimeException("Window feature must be requested before adding content");
        }
    }

    private void e0() {
        p pVar = this.X;
        if (pVar != null) {
            pVar.a();
        }
        p pVar2 = this.Y;
        if (pVar2 != null) {
            pVar2.a();
        }
    }

    private androidx.appcompat.app.d e1() {
        for (Context baseContext = this.f991k; baseContext != null; baseContext = ((ContextWrapper) baseContext).getBaseContext()) {
            if (baseContext instanceof androidx.appcompat.app.d) {
                return (androidx.appcompat.app.d) baseContext;
            }
            if (!(baseContext instanceof ContextWrapper)) {
                break;
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void f1(Configuration configuration) {
        Activity activity = (Activity) this.f990j;
        if (activity instanceof e0) {
            if (((e0) activity).getLifecycle().getCom.baidu.location.LocationConst.HDYawConst.KEY_HD_YAW_STATE java.lang.String().isAtLeast(androidx.lifecycle.u.b.CREATED)) {
                activity.onConfigurationChanged(configuration);
            }
        } else {
            if (!this.Q || this.R) {
                return;
            }
            activity.onConfigurationChanged(configuration);
        }
    }

    /* JADX WARN: Code duplicated, block: B:36:0x008c  */
    private boolean g1(int i6, p4.j jVar, boolean z6) {
        boolean z7;
        Configuration configurationH0 = h0(this.f991k, i6, jVar, null, false);
        int iT0 = t0(this.f991k);
        Configuration configuration = this.S;
        if (configuration == null) {
            configuration = this.f991k.getResources().getConfiguration();
        }
        int i7 = configuration.uiMode & 48;
        int i8 = configurationH0.uiMode & 48;
        p4.j jVarW0 = w0(configuration);
        p4.j jVarW1 = jVar == null ? null : w0(configurationH0);
        int i9 = i7 != i8 ? 512 : 0;
        if (jVarW1 != null && !jVarW0.equals(jVarW1)) {
            i9 |= 8196;
        }
        boolean z8 = true;
        if (((~iT0) & i9) != 0 && z6 && this.P && (f980m0 || this.Q)) {
            Object obj = this.f990j;
            if (!(obj instanceof Activity) || ((Activity) obj).isChild()) {
                z7 = false;
            } else {
                if (Build.VERSION.SDK_INT >= 31 && (i9 & 8192) != 0) {
                    ((Activity) this.f990j).getWindow().getDecorView().setLayoutDirection(configurationH0.getLayoutDirection());
                }
                androidx.core.app.a.e((Activity) this.f990j);
                z7 = true;
            }
        } else {
            z7 = false;
        }
        if (z7 || i9 == 0) {
            z8 = z7;
        } else {
            i1(i8, jVarW1, (i9 & iT0) == i9, null);
        }
        if (z8) {
            Object obj2 = this.f990j;
            if (obj2 instanceof androidx.appcompat.app.d) {
                if ((i9 & 512) != 0) {
                    ((androidx.appcompat.app.d) obj2).onNightModeChanged(i6);
                }
                if ((i9 & 4) != 0) {
                    ((androidx.appcompat.app.d) this.f990j).onLocalesChanged(jVar);
                }
            }
        }
        if (jVarW1 != null) {
            Y0(w0(this.f991k.getResources().getConfiguration()));
        }
        return z8;
    }

    private Configuration h0(Context context, int i6, p4.j jVar, Configuration configuration, boolean z6) {
        int i7;
        if (i6 == 1) {
            i7 = 16;
        } else if (i6 != 2) {
            i7 = z6 ? 0 : context.getApplicationContext().getResources().getConfiguration().uiMode & 48;
        } else {
            i7 = 32;
        }
        Configuration configuration2 = new Configuration();
        configuration2.fontScale = 0.0f;
        if (configuration != null) {
            configuration2.setTo(configuration);
        }
        configuration2.uiMode = i7 | (configuration2.uiMode & (-49));
        if (jVar != null) {
            X0(configuration2, jVar);
        }
        return configuration2;
    }

    private ViewGroup i0() {
        ViewGroup viewGroup;
        TypedArray typedArrayObtainStyledAttributes = this.f991k.obtainStyledAttributes(i.j.f17022y0);
        if (!typedArrayObtainStyledAttributes.hasValue(i.j.D0)) {
            typedArrayObtainStyledAttributes.recycle();
            throw new IllegalStateException("You need to use a Theme.AppCompat theme (or descendant) with this activity.");
        }
        if (typedArrayObtainStyledAttributes.getBoolean(i.j.M0, false)) {
            J(1);
        } else if (typedArrayObtainStyledAttributes.getBoolean(i.j.D0, false)) {
            J(108);
        }
        if (typedArrayObtainStyledAttributes.getBoolean(i.j.E0, false)) {
            J(109);
        }
        if (typedArrayObtainStyledAttributes.getBoolean(i.j.F0, false)) {
            J(10);
        }
        this.J = typedArrayObtainStyledAttributes.getBoolean(i.j.f17027z0, false);
        typedArrayObtainStyledAttributes.recycle();
        p0();
        this.f992l.getDecorView();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.f991k);
        if (this.K) {
            viewGroup = this.I ? (ViewGroup) layoutInflaterFrom.inflate(i.g.f16874o, (ViewGroup) null) : (ViewGroup) layoutInflaterFrom.inflate(i.g.f16873n, (ViewGroup) null);
        } else if (this.J) {
            viewGroup = (ViewGroup) layoutInflaterFrom.inflate(i.g.f16865f, (ViewGroup) null);
            this.H = false;
            this.G = false;
        } else if (this.G) {
            TypedValue typedValue = new TypedValue();
            this.f991k.getTheme().resolveAttribute(i.a.f16767f, typedValue, true);
            viewGroup = (ViewGroup) LayoutInflater.from(typedValue.resourceId != 0 ? new androidx.appcompat.view.d(this.f991k, typedValue.resourceId) : this.f991k).inflate(i.g.f16875p, (ViewGroup) null);
            androidx.appcompat.widget.q qVar = (androidx.appcompat.widget.q) viewGroup.findViewById(i.f.f16849p);
            this.f998r = qVar;
            qVar.setWindowCallback(z0());
            if (this.H) {
                this.f998r.k(109);
            }
            if (this.E) {
                this.f998r.k(2);
            }
            if (this.F) {
                this.f998r.k(5);
            }
        } else {
            viewGroup = null;
        }
        if (viewGroup == null) {
            throw new IllegalArgumentException("AppCompat does not support the current theme features: { windowActionBar: " + this.G + ", windowActionBarOverlay: " + this.H + ", android:windowIsFloating: " + this.J + ", windowActionModeOverlay: " + this.I + ", windowNoTitle: " + this.K + " }");
        }
        q0.y0(viewGroup, new b());
        if (this.f998r == null) {
            this.C = (TextView) viewGroup.findViewById(i.f.L);
        }
        o0.c(viewGroup);
        ContentFrameLayout contentFrameLayout = (ContentFrameLayout) viewGroup.findViewById(i.f.f16835b);
        ViewGroup viewGroup2 = (ViewGroup) this.f992l.findViewById(R.id.content);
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
        this.f992l.setContentView(viewGroup);
        contentFrameLayout.setAttachListener(new c());
        return viewGroup;
    }

    private void i1(int i6, p4.j jVar, boolean z6, Configuration configuration) {
        Resources resources = this.f991k.getResources();
        Configuration configuration2 = new Configuration(resources.getConfiguration());
        if (configuration != null) {
            configuration2.updateFrom(configuration);
        }
        configuration2.uiMode = i6 | (resources.getConfiguration().uiMode & (-49));
        if (jVar != null) {
            X0(configuration2, jVar);
        }
        resources.updateConfiguration(configuration2, null);
        int i7 = this.U;
        if (i7 != 0) {
            this.f991k.setTheme(i7);
            this.f991k.getTheme().applyStyle(this.U, true);
        }
        if (z6 && (this.f990j instanceof Activity)) {
            f1(configuration2);
        }
    }

    private void k1(View view) {
        view.setBackgroundColor((q0.L(view) & 8192) != 0 ? androidx.core.content.a.getColor(this.f991k, i.c.f16790b) : androidx.core.content.a.getColor(this.f991k, i.c.f16789a));
    }

    private void o0() {
        if (this.A) {
            return;
        }
        this.B = i0();
        CharSequence charSequenceY0 = y0();
        if (!TextUtils.isEmpty(charSequenceY0)) {
            androidx.appcompat.widget.q qVar = this.f998r;
            if (qVar != null) {
                qVar.setWindowTitle(charSequenceY0);
            } else if (S0() != null) {
                S0().x(charSequenceY0);
            } else {
                TextView textView = this.C;
                if (textView != null) {
                    textView.setText(charSequenceY0);
                }
            }
        }
        Y();
        P0(this.B);
        this.A = true;
        r rVarX0 = x0(0, false);
        if (this.R) {
            return;
        }
        if (rVarX0 == null || rVarX0.f1040j == null) {
            E0(108);
        }
    }

    private void p0() {
        if (this.f992l == null) {
            Object obj = this.f990j;
            if (obj instanceof Activity) {
                Z(((Activity) obj).getWindow());
            }
        }
        if (this.f992l == null) {
            throw new IllegalStateException("We have not been given a Window");
        }
    }

    private static Configuration r0(Configuration configuration, Configuration configuration2) {
        Configuration configuration3 = new Configuration();
        configuration3.fontScale = 0.0f;
        if (configuration2 != null && configuration.diff(configuration2) != 0) {
            float f6 = configuration.fontScale;
            float f7 = configuration2.fontScale;
            if (f6 != f7) {
                configuration3.fontScale = f7;
            }
            int i6 = configuration.mcc;
            int i7 = configuration2.mcc;
            if (i6 != i7) {
                configuration3.mcc = i7;
            }
            int i8 = configuration.mnc;
            int i9 = configuration2.mnc;
            if (i8 != i9) {
                configuration3.mnc = i9;
            }
            k.a(configuration, configuration2, configuration3);
            int i10 = configuration.touchscreen;
            int i11 = configuration2.touchscreen;
            if (i10 != i11) {
                configuration3.touchscreen = i11;
            }
            int i12 = configuration.keyboard;
            int i13 = configuration2.keyboard;
            if (i12 != i13) {
                configuration3.keyboard = i13;
            }
            int i14 = configuration.keyboardHidden;
            int i15 = configuration2.keyboardHidden;
            if (i14 != i15) {
                configuration3.keyboardHidden = i15;
            }
            int i16 = configuration.navigation;
            int i17 = configuration2.navigation;
            if (i16 != i17) {
                configuration3.navigation = i17;
            }
            int i18 = configuration.navigationHidden;
            int i19 = configuration2.navigationHidden;
            if (i18 != i19) {
                configuration3.navigationHidden = i19;
            }
            int i20 = configuration.orientation;
            int i21 = configuration2.orientation;
            if (i20 != i21) {
                configuration3.orientation = i21;
            }
            int i22 = configuration.screenLayout & 15;
            int i23 = configuration2.screenLayout;
            if (i22 != (i23 & 15)) {
                configuration3.screenLayout |= i23 & 15;
            }
            int i24 = configuration.screenLayout & 192;
            int i25 = configuration2.screenLayout;
            if (i24 != (i25 & 192)) {
                configuration3.screenLayout |= i25 & 192;
            }
            int i26 = configuration.screenLayout & 48;
            int i27 = configuration2.screenLayout;
            if (i26 != (i27 & 48)) {
                configuration3.screenLayout |= i27 & 48;
            }
            int i28 = configuration.screenLayout & 768;
            int i29 = configuration2.screenLayout;
            if (i28 != (i29 & 768)) {
                configuration3.screenLayout |= i29 & 768;
            }
            l.a(configuration, configuration2, configuration3);
            int i30 = configuration.uiMode & 15;
            int i31 = configuration2.uiMode;
            if (i30 != (i31 & 15)) {
                configuration3.uiMode |= i31 & 15;
            }
            int i32 = configuration.uiMode & 48;
            int i33 = configuration2.uiMode;
            if (i32 != (i33 & 48)) {
                configuration3.uiMode |= i33 & 48;
            }
            int i34 = configuration.screenWidthDp;
            int i35 = configuration2.screenWidthDp;
            if (i34 != i35) {
                configuration3.screenWidthDp = i35;
            }
            int i36 = configuration.screenHeightDp;
            int i37 = configuration2.screenHeightDp;
            if (i36 != i37) {
                configuration3.screenHeightDp = i37;
            }
            int i38 = configuration.smallestScreenWidthDp;
            int i39 = configuration2.smallestScreenWidthDp;
            if (i38 != i39) {
                configuration3.smallestScreenWidthDp = i39;
            }
            int i40 = configuration.densityDpi;
            int i41 = configuration2.densityDpi;
            if (i40 != i41) {
                configuration3.densityDpi = i41;
            }
        }
        return configuration3;
    }

    private int t0(Context context) {
        if (!this.W && (this.f990j instanceof Activity)) {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null) {
                return 0;
            }
            try {
                ActivityInfo activityInfo = packageManager.getActivityInfo(new ComponentName(context, this.f990j.getClass()), 269221888);
                if (activityInfo != null) {
                    this.V = activityInfo.configChanges;
                }
            } catch (PackageManager.NameNotFoundException unused) {
                this.V = 0;
            }
        }
        this.W = true;
        return this.V;
    }

    private p u0(Context context) {
        if (this.Y == null) {
            this.Y = new o(context);
        }
        return this.Y;
    }

    private p v0(Context context) {
        if (this.X == null) {
            this.X = new q(y.a(context));
        }
        return this.X;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0045  */
    @Override // androidx.appcompat.app.g
    public void A() {
        if (this.f990j instanceof Activity) {
            androidx.appcompat.app.g.G(this);
        }
        if (this.Z) {
            this.f992l.getDecorView().removeCallbacks(this.f982b0);
        }
        this.R = true;
        if (this.T != -100) {
            Object obj = this.f990j;
            if ((obj instanceof Activity) && ((Activity) obj).isChangingConfigurations()) {
                f977j0.put(this.f990j.getClass().getName(), Integer.valueOf(this.T));
            } else {
                f977j0.remove(this.f990j.getClass().getName());
            }
        } else {
            f977j0.remove(this.f990j.getClass().getName());
        }
        androidx.appcompat.app.a aVar = this.f995o;
        if (aVar != null) {
            aVar.n();
        }
        e0();
    }

    @Override // androidx.appcompat.app.g
    public void B(Bundle bundle) {
        o0();
    }

    @Override // androidx.appcompat.app.g
    public void C() {
        androidx.appcompat.app.a aVarU = u();
        if (aVarU != null) {
            aVarU.v(true);
        }
    }

    @Override // androidx.appcompat.app.g
    public void D(Bundle bundle) {
    }

    @Override // androidx.appcompat.app.g
    public void E() {
        X(true, false);
    }

    @Override // androidx.appcompat.app.g
    public void F() {
        androidx.appcompat.app.a aVarU = u();
        if (aVarU != null) {
            aVarU.v(false);
        }
    }

    public boolean F0() {
        return this.f1006z;
    }

    int G0(Context context, int i6) {
        if (i6 == -100) {
            return -1;
        }
        if (i6 != -1) {
            if (i6 == 0) {
                if (((UiModeManager) context.getApplicationContext().getSystemService("uimode")).getNightMode() == 0) {
                    return -1;
                }
                return v0(context).c();
            }
            if (i6 != 1 && i6 != 2) {
                if (i6 == 3) {
                    return u0(context).c();
                }
                throw new IllegalStateException("Unknown value set for night mode. Please use one of the MODE_NIGHT values from AppCompatDelegate.");
            }
        }
        return i6;
    }

    boolean H0() {
        boolean z6 = this.O;
        this.O = false;
        r rVarX0 = x0(0, false);
        if (rVarX0 != null && rVarX0.f1045o) {
            if (!z6) {
                g0(rVarX0, true);
            }
            return true;
        }
        androidx.appcompat.view.b bVar = this.f1001u;
        if (bVar != null) {
            bVar.c();
            return true;
        }
        androidx.appcompat.app.a aVarU = u();
        return aVarU != null && aVarU.g();
    }

    boolean I0(int i6, KeyEvent keyEvent) {
        if (i6 == 4) {
            this.O = (keyEvent.getFlags() & 128) != 0;
        } else if (i6 == 82) {
            J0(0, keyEvent);
            return true;
        }
        return false;
    }

    @Override // androidx.appcompat.app.g
    public boolean J(int i6) {
        int iW0 = W0(i6);
        if (this.K && iW0 == 108) {
            return false;
        }
        if (this.G && iW0 == 1) {
            this.G = false;
        }
        if (iW0 == 1) {
            d1();
            this.K = true;
            return true;
        }
        if (iW0 == 2) {
            d1();
            this.E = true;
            return true;
        }
        if (iW0 == 5) {
            d1();
            this.F = true;
            return true;
        }
        if (iW0 == 10) {
            d1();
            this.I = true;
            return true;
        }
        if (iW0 == 108) {
            d1();
            this.G = true;
            return true;
        }
        if (iW0 != 109) {
            return this.f992l.requestFeature(iW0);
        }
        d1();
        this.H = true;
        return true;
    }

    @Override // androidx.appcompat.app.g
    public void K(int i6) {
        o0();
        ViewGroup viewGroup = (ViewGroup) this.B.findViewById(R.id.content);
        viewGroup.removeAllViews();
        LayoutInflater.from(this.f991k).inflate(i6, viewGroup);
        this.f993m.c(this.f992l.getCallback());
    }

    boolean K0(int i6, KeyEvent keyEvent) {
        androidx.appcompat.app.a aVarU = u();
        if (aVarU != null && aVarU.o(i6, keyEvent)) {
            return true;
        }
        r rVar = this.N;
        if (rVar != null && T0(rVar, keyEvent.getKeyCode(), keyEvent, 1)) {
            r rVar2 = this.N;
            if (rVar2 != null) {
                rVar2.f1044n = true;
            }
            return true;
        }
        if (this.N == null) {
            r rVarX0 = x0(0, true);
            U0(rVarX0, keyEvent);
            boolean zT0 = T0(rVarX0, keyEvent.getKeyCode(), keyEvent, 1);
            rVarX0.f1043m = false;
            if (zT0) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.appcompat.app.g
    public void L(View view) {
        o0();
        ViewGroup viewGroup = (ViewGroup) this.B.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view);
        this.f993m.c(this.f992l.getCallback());
    }

    boolean L0(int i6, KeyEvent keyEvent) {
        if (i6 != 4) {
            if (i6 == 82) {
                M0(0, keyEvent);
                return true;
            }
        } else if (H0()) {
            return true;
        }
        return false;
    }

    @Override // androidx.appcompat.app.g
    public void M(View view, ViewGroup.LayoutParams layoutParams) {
        o0();
        ViewGroup viewGroup = (ViewGroup) this.B.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view, layoutParams);
        this.f993m.c(this.f992l.getCallback());
    }

    void N0(int i6) {
        androidx.appcompat.app.a aVarU;
        if (i6 != 108 || (aVarU = u()) == null) {
            return;
        }
        aVarU.h(true);
    }

    @Override // androidx.appcompat.app.g
    public void O(int i6) {
        if (this.T != i6) {
            this.T = i6;
            if (this.P) {
                f();
            }
        }
    }

    void O0(int i6) {
        if (i6 == 108) {
            androidx.appcompat.app.a aVarU = u();
            if (aVarU != null) {
                aVarU.h(false);
                return;
            }
            return;
        }
        if (i6 == 0) {
            r rVarX0 = x0(i6, true);
            if (rVarX0.f1045o) {
                g0(rVarX0, false);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x002c  */
    @Override // androidx.appcompat.app.g
    public void P(OnBackInvokedDispatcher onBackInvokedDispatcher) {
        OnBackInvokedCallback onBackInvokedCallback;
        super.P(onBackInvokedDispatcher);
        OnBackInvokedDispatcher onBackInvokedDispatcher2 = this.f988h0;
        if (onBackInvokedDispatcher2 != null && (onBackInvokedCallback = this.f989i0) != null) {
            m.c(onBackInvokedDispatcher2, onBackInvokedCallback);
            this.f989i0 = null;
        }
        if (onBackInvokedDispatcher == null) {
            Object obj = this.f990j;
            if (!(obj instanceof Activity) || ((Activity) obj).getWindow() == null) {
                this.f988h0 = onBackInvokedDispatcher;
            } else {
                this.f988h0 = m.a((Activity) this.f990j);
            }
        } else {
            this.f988h0 = onBackInvokedDispatcher;
        }
        h1();
    }

    void P0(ViewGroup viewGroup) {
    }

    @Override // androidx.appcompat.app.g
    public void Q(Toolbar toolbar) {
        if (this.f990j instanceof Activity) {
            androidx.appcompat.app.a aVarU = u();
            if (aVarU instanceof z) {
                throw new IllegalStateException("This Activity already has an action bar supplied by the window decor. Do not request Window.FEATURE_SUPPORT_ACTION_BAR and set windowActionBar to false in your theme to use a Toolbar instead.");
            }
            this.f996p = null;
            if (aVarU != null) {
                aVarU.n();
            }
            this.f995o = null;
            if (toolbar != null) {
                w wVar = new w(toolbar, y0(), this.f993m);
                this.f995o = wVar;
                this.f993m.e(wVar.f1114c);
                toolbar.setBackInvokedCallbackEnabled(true);
            } else {
                this.f993m.e(null);
            }
            w();
        }
    }

    @Override // androidx.appcompat.app.g
    public void R(int i6) {
        this.U = i6;
    }

    @Override // androidx.appcompat.app.g
    public final void S(CharSequence charSequence) {
        this.f997q = charSequence;
        androidx.appcompat.widget.q qVar = this.f998r;
        if (qVar != null) {
            qVar.setWindowTitle(charSequence);
            return;
        }
        if (S0() != null) {
            S0().x(charSequence);
            return;
        }
        TextView textView = this.C;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    final androidx.appcompat.app.a S0() {
        return this.f995o;
    }

    @Override // androidx.appcompat.app.g
    public androidx.appcompat.view.b T(androidx.appcompat.view.b.a aVar) {
        androidx.appcompat.app.e eVar;
        if (aVar == null) {
            throw new IllegalArgumentException("ActionMode callback can not be null.");
        }
        androidx.appcompat.view.b bVar = this.f1001u;
        if (bVar != null) {
            bVar.c();
        }
        i iVar = new i(aVar);
        androidx.appcompat.app.a aVarU = u();
        if (aVarU != null) {
            androidx.appcompat.view.b bVarY = aVarU.y(iVar);
            this.f1001u = bVarY;
            if (bVarY != null && (eVar = this.f994n) != null) {
                eVar.onSupportActionModeStarted(bVarY);
            }
        }
        if (this.f1001u == null) {
            this.f1001u = c1(iVar);
        }
        h1();
        return this.f1001u;
    }

    void X0(Configuration configuration, p4.j jVar) {
        k.d(configuration, jVar);
    }

    void Y0(p4.j jVar) {
        k.c(jVar);
    }

    final boolean Z0() {
        ViewGroup viewGroup;
        return this.A && (viewGroup = this.B) != null && viewGroup.isLaidOut();
    }

    @Override // androidx.appcompat.view.menu.f.a
    public boolean a(androidx.appcompat.view.menu.f fVar, MenuItem menuItem) {
        r rVarQ0;
        Window.Callback callbackZ0 = z0();
        if (callbackZ0 == null || this.R || (rVarQ0 = q0(fVar.D())) == null) {
            return false;
        }
        return callbackZ0.onMenuItemSelected(rVarQ0.f1031a, menuItem);
    }

    p4.j a0(Context context) {
        p4.j jVarT;
        if (Build.VERSION.SDK_INT >= 33 || (jVarT = androidx.appcompat.app.g.t()) == null) {
            return null;
        }
        p4.j jVarW0 = w0(context.getApplicationContext().getResources().getConfiguration());
        p4.j jVarB = androidx.appcompat.app.r.b(jVarT, jVarW0);
        return jVarB.e() ? jVarW0 : jVarB;
    }

    @Override // androidx.appcompat.view.menu.f.a
    public void b(androidx.appcompat.view.menu.f fVar) {
        V0(true);
    }

    boolean b1() {
        if (this.f988h0 == null) {
            return false;
        }
        r rVarX0 = x0(0, false);
        return (rVarX0 != null && rVarX0.f1045o) || this.f1001u != null;
    }

    void c0(int i6, r rVar, Menu menu) {
        if (menu == null) {
            if (rVar == null && i6 >= 0) {
                r[] rVarArr = this.M;
                if (i6 < rVarArr.length) {
                    rVar = rVarArr[i6];
                }
            }
            if (rVar != null) {
                menu = rVar.f1040j;
            }
        }
        if ((rVar == null || rVar.f1045o) && !this.R) {
            this.f993m.d(this.f992l.getCallback(), i6, menu);
        }
    }

    androidx.appcompat.view.b c1(androidx.appcompat.view.b.a aVar) {
        androidx.appcompat.view.b bVarOnWindowStartingSupportActionMode;
        Context dVar;
        androidx.appcompat.app.e eVar;
        n0();
        androidx.appcompat.view.b bVar = this.f1001u;
        if (bVar != null) {
            bVar.c();
        }
        if (!(aVar instanceof i)) {
            aVar = new i(aVar);
        }
        androidx.appcompat.app.e eVar2 = this.f994n;
        if (eVar2 == null || this.R) {
            bVarOnWindowStartingSupportActionMode = null;
        } else {
            try {
                bVarOnWindowStartingSupportActionMode = eVar2.onWindowStartingSupportActionMode(aVar);
            } catch (AbstractMethodError unused) {
                bVarOnWindowStartingSupportActionMode = null;
            }
        }
        if (bVarOnWindowStartingSupportActionMode != null) {
            this.f1001u = bVarOnWindowStartingSupportActionMode;
        } else {
            if (this.f1002v == null) {
                if (this.J) {
                    TypedValue typedValue = new TypedValue();
                    Resources.Theme theme = this.f991k.getTheme();
                    theme.resolveAttribute(i.a.f16767f, typedValue, true);
                    if (typedValue.resourceId != 0) {
                        Resources.Theme themeNewTheme = this.f991k.getResources().newTheme();
                        themeNewTheme.setTo(theme);
                        themeNewTheme.applyStyle(typedValue.resourceId, true);
                        dVar = new androidx.appcompat.view.d(this.f991k, 0);
                        dVar.getTheme().setTo(themeNewTheme);
                    } else {
                        dVar = this.f991k;
                    }
                    this.f1002v = new ActionBarContextView(dVar);
                    PopupWindow popupWindow = new PopupWindow(dVar, (AttributeSet) null, i.a.f16770i);
                    this.f1003w = popupWindow;
                    androidx.core.widget.h.b(popupWindow, 2);
                    this.f1003w.setContentView(this.f1002v);
                    this.f1003w.setWidth(-1);
                    dVar.getTheme().resolveAttribute(i.a.f16763b, typedValue, true);
                    this.f1002v.setContentHeight(TypedValue.complexToDimensionPixelSize(typedValue.data, dVar.getResources().getDisplayMetrics()));
                    this.f1003w.setHeight(-2);
                    this.f1004x = new d();
                } else {
                    ViewStubCompat viewStubCompat = (ViewStubCompat) this.B.findViewById(i.f.f16841h);
                    if (viewStubCompat != null) {
                        viewStubCompat.setLayoutInflater(LayoutInflater.from(s0()));
                        this.f1002v = (ActionBarContextView) viewStubCompat.a();
                    }
                }
            }
            if (this.f1002v != null) {
                n0();
                this.f1002v.k();
                androidx.appcompat.view.e eVar3 = new androidx.appcompat.view.e(this.f1002v.getContext(), this.f1002v, aVar, this.f1003w == null);
                if (aVar.a(eVar3, eVar3.e())) {
                    eVar3.k();
                    this.f1002v.h(eVar3);
                    this.f1001u = eVar3;
                    if (Z0()) {
                        this.f1002v.setAlpha(0.0f);
                        a1 a1VarB = q0.e(this.f1002v).b(1.0f);
                        this.f1005y = a1VarB;
                        a1VarB.g(new e());
                    } else {
                        this.f1002v.setAlpha(1.0f);
                        this.f1002v.setVisibility(0);
                        if (this.f1002v.getParent() instanceof View) {
                            q0.i0((View) this.f1002v.getParent());
                        }
                    }
                    if (this.f1003w != null) {
                        this.f992l.getDecorView().post(this.f1004x);
                    }
                } else {
                    this.f1001u = null;
                }
            }
        }
        androidx.appcompat.view.b bVar2 = this.f1001u;
        if (bVar2 != null && (eVar = this.f994n) != null) {
            eVar.onSupportActionModeStarted(bVar2);
        }
        h1();
        return this.f1001u;
    }

    void d0(androidx.appcompat.view.menu.f fVar) {
        if (this.L) {
            return;
        }
        this.L = true;
        this.f998r.m();
        Window.Callback callbackZ0 = z0();
        if (callbackZ0 != null && !this.R) {
            callbackZ0.onPanelClosed(108, fVar);
        }
        this.L = false;
    }

    @Override // androidx.appcompat.app.g
    public void e(View view, ViewGroup.LayoutParams layoutParams) {
        o0();
        ((ViewGroup) this.B.findViewById(R.id.content)).addView(view, layoutParams);
        this.f993m.c(this.f992l.getCallback());
    }

    @Override // androidx.appcompat.app.g
    public boolean f() {
        return W(true);
    }

    void f0(int i6) {
        g0(x0(i6, true), true);
    }

    void g0(r rVar, boolean z6) {
        ViewGroup viewGroup;
        androidx.appcompat.widget.q qVar;
        if (z6 && rVar.f1031a == 0 && (qVar = this.f998r) != null && qVar.c()) {
            d0(rVar.f1040j);
            return;
        }
        WindowManager windowManager = (WindowManager) this.f991k.getSystemService("window");
        if (windowManager != null && rVar.f1045o && (viewGroup = rVar.f1037g) != null) {
            windowManager.removeView(viewGroup);
            if (z6) {
                c0(rVar.f1031a, rVar, null);
            }
        }
        rVar.f1043m = false;
        rVar.f1044n = false;
        rVar.f1045o = false;
        rVar.f1038h = null;
        rVar.f1047q = true;
        if (this.N == rVar) {
            this.N = null;
        }
        if (rVar.f1031a == 0) {
            h1();
        }
    }

    void h1() {
        OnBackInvokedCallback onBackInvokedCallback;
        if (Build.VERSION.SDK_INT >= 33) {
            boolean zB1 = b1();
            if (zB1 && this.f989i0 == null) {
                this.f989i0 = m.b(this.f988h0, this);
            } else {
                if (zB1 || (onBackInvokedCallback = this.f989i0) == null) {
                    return;
                }
                m.c(this.f988h0, onBackInvokedCallback);
                this.f989i0 = null;
            }
        }
    }

    @Override // androidx.appcompat.app.g
    public Context i(Context context) {
        AppCompatDelegateImpl appCompatDelegateImpl;
        Context context2;
        this.P = true;
        int iG0 = G0(context, b0());
        if (androidx.appcompat.app.g.x(context)) {
            androidx.appcompat.app.g.V(context);
        }
        p4.j jVarA0 = a0(context);
        if (context instanceof ContextThemeWrapper) {
            appCompatDelegateImpl = this;
            context2 = context;
            try {
                ((ContextThemeWrapper) context2).applyOverrideConfiguration(appCompatDelegateImpl.h0(context2, iG0, jVarA0, null, false));
                return context2;
            } catch (IllegalStateException unused) {
            }
        } else {
            appCompatDelegateImpl = this;
            context2 = context;
        }
        if (context2 instanceof androidx.appcompat.view.d) {
            try {
                ((androidx.appcompat.view.d) context2).a(appCompatDelegateImpl.h0(context2, iG0, jVarA0, null, false));
                return context2;
            } catch (IllegalStateException unused2) {
            }
        }
        if (!f980m0) {
            return super.i(context2);
        }
        Configuration configuration = new Configuration();
        configuration.uiMode = -1;
        configuration.fontScale = 0.0f;
        Configuration configuration2 = context2.createConfigurationContext(configuration).getResources().getConfiguration();
        Configuration configuration3 = context2.getResources().getConfiguration();
        configuration2.uiMode = configuration3.uiMode;
        Configuration configurationH0 = appCompatDelegateImpl.h0(context2, iG0, jVarA0, !configuration2.equals(configuration3) ? r0(configuration2, configuration3) : null, true);
        androidx.appcompat.view.d dVar = new androidx.appcompat.view.d(context2, i.i.f16898f);
        dVar.a(configurationH0);
        try {
            if (context2.getTheme() != null) {
                h4.h.d.a(dVar.getTheme());
            }
        } catch (NullPointerException unused3) {
        }
        return super.i(dVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public View j0(View view, String str, Context context, AttributeSet attributeSet) {
        boolean z6;
        if (this.f986f0 == null) {
            TypedArray typedArrayObtainStyledAttributes = this.f991k.obtainStyledAttributes(i.j.f17022y0);
            String string = typedArrayObtainStyledAttributes.getString(i.j.C0);
            typedArrayObtainStyledAttributes.recycle();
            if (string == null) {
                this.f986f0 = new androidx.appcompat.app.o();
            } else {
                try {
                    this.f986f0 = (androidx.appcompat.app.o) this.f991k.getClassLoader().loadClass(string).getDeclaredConstructor(null).newInstance(null);
                } catch (Throwable unused) {
                    this.f986f0 = new androidx.appcompat.app.o();
                }
            }
        }
        boolean z7 = f978k0;
        boolean zA1 = false;
        if (z7) {
            if (this.f987g0 == null) {
                this.f987g0 = new androidx.appcompat.app.q();
            }
            if (this.f987g0.a(attributeSet)) {
                z6 = true;
            } else {
                if (!(attributeSet instanceof XmlPullParser)) {
                    zA1 = a1((ViewParent) view);
                } else if (((XmlPullParser) attributeSet).getDepth() > 1) {
                    zA1 = true;
                }
                z6 = zA1;
            }
        } else {
            z6 = zA1;
        }
        return this.f986f0.r(view, str, context, attributeSet, z6, z7, true, n0.c());
    }

    final int j1(k1 k1Var, Rect rect) {
        int iM;
        boolean z6;
        boolean z7;
        if (k1Var != null) {
            iM = k1Var.m();
        } else {
            iM = rect != null ? rect.top : 0;
        }
        ActionBarContextView actionBarContextView = this.f1002v;
        if (actionBarContextView == null || !(actionBarContextView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            z6 = false;
        } else {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f1002v.getLayoutParams();
            boolean z8 = true;
            if (this.f1002v.isShown()) {
                if (this.f984d0 == null) {
                    this.f984d0 = new Rect();
                    this.f985e0 = new Rect();
                }
                Rect rect2 = this.f984d0;
                Rect rect3 = this.f985e0;
                if (k1Var == null) {
                    rect2.set(rect);
                } else {
                    rect2.set(k1Var.k(), k1Var.m(), k1Var.l(), k1Var.j());
                }
                o0.a(this.B, rect2, rect3);
                int i6 = rect2.top;
                int i7 = rect2.left;
                int i8 = rect2.right;
                k1 k1VarE = q0.E(this.B);
                int iK = k1VarE == null ? 0 : k1VarE.k();
                int iL = k1VarE == null ? 0 : k1VarE.l();
                if (marginLayoutParams.topMargin == i6 && marginLayoutParams.leftMargin == i7 && marginLayoutParams.rightMargin == i8) {
                    z7 = false;
                } else {
                    marginLayoutParams.topMargin = i6;
                    marginLayoutParams.leftMargin = i7;
                    marginLayoutParams.rightMargin = i8;
                    z7 = true;
                }
                if (i6 <= 0 || this.D != null) {
                    View view = this.D;
                    if (view != null) {
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                        int i9 = marginLayoutParams2.height;
                        int i10 = marginLayoutParams.topMargin;
                        if (i9 != i10 || marginLayoutParams2.leftMargin != iK || marginLayoutParams2.rightMargin != iL) {
                            marginLayoutParams2.height = i10;
                            marginLayoutParams2.leftMargin = iK;
                            marginLayoutParams2.rightMargin = iL;
                            this.D.setLayoutParams(marginLayoutParams2);
                        }
                    }
                } else {
                    View view2 = new View(this.f991k);
                    this.D = view2;
                    view2.setVisibility(8);
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, marginLayoutParams.topMargin, 51);
                    layoutParams.leftMargin = iK;
                    layoutParams.rightMargin = iL;
                    this.B.addView(this.D, -1, layoutParams);
                }
                View view3 = this.D;
                z8 = view3 != null;
                if (z8 && view3.getVisibility() != 0) {
                    k1(this.D);
                }
                if (!this.I && z8) {
                    iM = 0;
                }
                z6 = z8;
                z8 = z7;
            } else if (marginLayoutParams.topMargin != 0) {
                marginLayoutParams.topMargin = 0;
                z6 = false;
            } else {
                z6 = false;
                z8 = false;
            }
            if (z8) {
                this.f1002v.setLayoutParams(marginLayoutParams);
            }
        }
        View view4 = this.D;
        if (view4 != null) {
            view4.setVisibility(z6 ? 0 : 8);
        }
        return iM;
    }

    void k0() {
        androidx.appcompat.view.menu.f fVar;
        androidx.appcompat.widget.q qVar = this.f998r;
        if (qVar != null) {
            qVar.m();
        }
        if (this.f1003w != null) {
            this.f992l.getDecorView().removeCallbacks(this.f1004x);
            if (this.f1003w.isShowing()) {
                try {
                    this.f1003w.dismiss();
                } catch (IllegalArgumentException unused) {
                }
            }
            this.f1003w = null;
        }
        n0();
        r rVarX0 = x0(0, false);
        if (rVarX0 == null || (fVar = rVarX0.f1040j) == null) {
            return;
        }
        fVar.close();
    }

    @Override // androidx.appcompat.app.g
    public <T extends View> T l(int i6) {
        o0();
        return (T) this.f992l.findViewById(i6);
    }

    boolean l0(KeyEvent keyEvent) {
        View decorView;
        Object obj = this.f990j;
        if (((obj instanceof androidx.core.view.n.a) || (obj instanceof androidx.appcompat.app.m)) && (decorView = this.f992l.getDecorView()) != null && androidx.core.view.n.a(decorView, keyEvent)) {
            return true;
        }
        if (keyEvent.getKeyCode() == 82 && this.f993m.b(this.f992l.getCallback(), keyEvent)) {
            return true;
        }
        int keyCode = keyEvent.getKeyCode();
        return keyEvent.getAction() == 0 ? I0(keyCode, keyEvent) : L0(keyCode, keyEvent);
    }

    void m0(int i6) {
        r rVarX0;
        r rVarX1 = x0(i6, true);
        if (rVarX1.f1040j != null) {
            Bundle bundle = new Bundle();
            rVarX1.f1040j.R(bundle);
            if (bundle.size() > 0) {
                rVarX1.f1049s = bundle;
            }
            rVarX1.f1040j.e0();
            rVarX1.f1040j.clear();
        }
        rVarX1.f1048r = true;
        rVarX1.f1047q = true;
        if ((i6 != 108 && i6 != 0) || this.f998r == null || (rVarX0 = x0(0, false)) == null) {
            return;
        }
        rVarX0.f1043m = false;
        U0(rVarX0, null);
    }

    @Override // androidx.appcompat.app.g
    public Context n() {
        return this.f991k;
    }

    void n0() {
        a1 a1Var = this.f1005y;
        if (a1Var != null) {
            a1Var.c();
        }
    }

    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        return j0(view, str, context, attributeSet);
    }

    @Override // androidx.appcompat.app.g
    public final androidx.appcompat.app.b p() {
        return new f();
    }

    @Override // androidx.appcompat.app.g
    public int q() {
        return this.T;
    }

    r q0(Menu menu) {
        r[] rVarArr = this.M;
        int length = rVarArr != null ? rVarArr.length : 0;
        for (int i6 = 0; i6 < length; i6++) {
            r rVar = rVarArr[i6];
            if (rVar != null && rVar.f1040j == menu) {
                return rVar;
            }
        }
        return null;
    }

    @Override // androidx.appcompat.app.g
    public MenuInflater s() {
        if (this.f996p == null) {
            A0();
            androidx.appcompat.app.a aVar = this.f995o;
            this.f996p = new androidx.appcompat.view.g(aVar != null ? aVar.j() : this.f991k);
        }
        return this.f996p;
    }

    final Context s0() {
        androidx.appcompat.app.a aVarU = u();
        Context contextJ = aVarU != null ? aVarU.j() : null;
        return contextJ == null ? this.f991k : contextJ;
    }

    @Override // androidx.appcompat.app.g
    public androidx.appcompat.app.a u() {
        A0();
        return this.f995o;
    }

    @Override // androidx.appcompat.app.g
    public void v() {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.f991k);
        if (layoutInflaterFrom.getFactory() == null) {
            androidx.core.view.o.a(layoutInflaterFrom, this);
        } else {
            layoutInflaterFrom.getFactory2();
        }
    }

    @Override // androidx.appcompat.app.g
    public void w() {
        if (S0() == null || u().l()) {
            return;
        }
        E0(0);
    }

    p4.j w0(Configuration configuration) {
        return k.b(configuration);
    }

    protected r x0(int i6, boolean z6) {
        r[] rVarArr = this.M;
        if (rVarArr == null || rVarArr.length <= i6) {
            r[] rVarArr2 = new r[i6 + 1];
            if (rVarArr != null) {
                System.arraycopy(rVarArr, 0, rVarArr2, 0, rVarArr.length);
            }
            this.M = rVarArr2;
            rVarArr = rVarArr2;
        }
        r rVar = rVarArr[i6];
        if (rVar != null) {
            return rVar;
        }
        r rVar2 = new r(i6);
        rVarArr[i6] = rVar2;
        return rVar2;
    }

    @Override // androidx.appcompat.app.g
    public void y(Configuration configuration) {
        androidx.appcompat.app.a aVarU;
        if (this.G && this.A && (aVarU = u()) != null) {
            aVarU.m(configuration);
        }
        androidx.appcompat.widget.e.b().g(this.f991k);
        this.S = new Configuration(this.f991k.getResources().getConfiguration());
        X(false, false);
    }

    final CharSequence y0() {
        Object obj = this.f990j;
        return obj instanceof Activity ? ((Activity) obj).getTitle() : this.f997q;
    }

    @Override // androidx.appcompat.app.g
    public void z(Bundle bundle) {
        String strC;
        this.P = true;
        W(false);
        p0();
        Object obj = this.f990j;
        if (obj instanceof Activity) {
            try {
                strC = androidx.core.app.k.c((Activity) obj);
            } catch (IllegalArgumentException unused) {
                strC = null;
            }
            if (strC != null) {
                androidx.appcompat.app.a aVarS0 = S0();
                if (aVarS0 == null) {
                    this.f983c0 = true;
                } else {
                    aVarS0.r(true);
                }
            }
            androidx.appcompat.app.g.d(this);
        }
        this.S = new Configuration(this.f991k.getResources().getConfiguration());
        this.Q = true;
    }

    final Window.Callback z0() {
        return this.f992l.getCallback();
    }

    AppCompatDelegateImpl(Dialog dialog, androidx.appcompat.app.e eVar) {
        this(dialog.getContext(), dialog.getWindow(), eVar, dialog);
    }

    @Override // android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }

    private AppCompatDelegateImpl(Context context, Window window, androidx.appcompat.app.e eVar, Object obj) {
        l1<String, Integer> l1Var;
        Integer num;
        androidx.appcompat.app.d dVarE1;
        this.f1005y = null;
        this.f1006z = true;
        this.T = -100;
        this.f982b0 = new a();
        this.f991k = context;
        this.f994n = eVar;
        this.f990j = obj;
        if (this.T == -100 && (obj instanceof Dialog) && (dVarE1 = e1()) != null) {
            this.T = dVarE1.getDelegate().q();
        }
        if (this.T == -100 && (num = (l1Var = f977j0).get(obj.getClass().getName())) != null) {
            this.T = num.intValue();
            l1Var.remove(obj.getClass().getName());
        }
        if (window != null) {
            Z(window);
        }
        androidx.appcompat.widget.e.h();
    }
}
