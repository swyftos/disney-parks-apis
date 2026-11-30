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
import androidx.core.app.ActivityCompat;
import androidx.core.app.NavUtils;
import androidx.core.app.NotificationCompat;
import androidx.core.view.b1;
import androidx.core.view.d0;
import androidx.core.view.d1;
import androidx.core.view.r0;
import androidx.lifecycle.e0;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: loaded from: classes.dex */
class AppCompatDelegateImpl extends androidx.appcompat.app.g implements androidx.appcompat.view.menu.f.a, LayoutInflater.Factory2 {

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    private static final l1<String, Integer> f895w0 = new l1<>();

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    private static final boolean f896x0 = false;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    private static final int[] f897y0 = {R.attr.windowBackground};

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    private static final boolean f898z0 = !"robolectric".equals(Build.FINGERPRINT);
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
    private boolean Q;
    private boolean R;
    boolean S;
    private Configuration T;
    private int V;
    private int W;
    private int X;
    private boolean Y;
    private p Z;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private p f899h0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final Object f900j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final Context f901k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    Window f902l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private n f903m;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    boolean f904m0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    final androidx.appcompat.app.e f905n;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    int f906n0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    androidx.appcompat.app.a f907o;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private final Runnable f908o0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    MenuInflater f909p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private boolean f910p0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private CharSequence f911q;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private Rect f912q0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private androidx.appcompat.widget.q f913r;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private Rect f914r0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private h f915s;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private androidx.appcompat.app.o f916s0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private s f917t;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private androidx.appcompat.app.q f918t0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    androidx.appcompat.view.b f919u;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private OnBackInvokedDispatcher f920u0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    ActionBarContextView f921v;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    private OnBackInvokedCallback f922v0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    PopupWindow f923w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    Runnable f924x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    b1 f925y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f926z;

    private class ListMenuDecorView extends ContentFrameLayout {
        public ListMenuDecorView(Context context) {
            super(context);
        }

        private boolean b(int i6, int i7) {
            return i6 < -5 || i7 < -5 || i6 > getWidth() + 5 || i7 > getHeight() + 5;
        }

        @Override // android.view.ViewGroup, android.view.View
        public boolean dispatchKeyEvent(KeyEvent keyEvent) {
            return AppCompatDelegateImpl.this.m0(keyEvent) || super.dispatchKeyEvent(keyEvent);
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
            if ((appCompatDelegateImpl.f906n0 & 1) != 0) {
                appCompatDelegateImpl.n0(0);
            }
            AppCompatDelegateImpl appCompatDelegateImpl2 = AppCompatDelegateImpl.this;
            if ((appCompatDelegateImpl2.f906n0 & NotificationCompat.FLAG_BUBBLE) != 0) {
                appCompatDelegateImpl2.n0(108);
            }
            AppCompatDelegateImpl appCompatDelegateImpl3 = AppCompatDelegateImpl.this;
            appCompatDelegateImpl3.f904m0 = false;
            appCompatDelegateImpl3.f906n0 = 0;
        }
    }

    class b implements d0 {
        b() {
        }

        @Override // androidx.core.view.d0
        public androidx.core.view.l1 a(View view, androidx.core.view.l1 l1Var) {
            int iN = l1Var.n();
            int iK1 = AppCompatDelegateImpl.this.k1(l1Var, null);
            if (iN != iK1) {
                l1Var = l1Var.w(l1Var.l(), iK1, l1Var.m(), l1Var.k());
            }
            return r0.Z(view, l1Var);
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
            AppCompatDelegateImpl.this.l0();
        }
    }

    class d implements Runnable {

        class a extends d1 {
            a() {
            }

            @Override // androidx.core.view.c1
            public void onAnimationEnd(View view) {
                AppCompatDelegateImpl.this.f921v.setAlpha(1.0f);
                AppCompatDelegateImpl.this.f925y.g(null);
                AppCompatDelegateImpl.this.f925y = null;
            }

            @Override // androidx.core.view.d1, androidx.core.view.c1
            public void onAnimationStart(View view) {
                AppCompatDelegateImpl.this.f921v.setVisibility(0);
            }
        }

        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AppCompatDelegateImpl appCompatDelegateImpl = AppCompatDelegateImpl.this;
            appCompatDelegateImpl.f923w.showAtLocation(appCompatDelegateImpl.f921v, 55, 0, 0);
            AppCompatDelegateImpl.this.p0();
            if (!AppCompatDelegateImpl.this.a1()) {
                AppCompatDelegateImpl.this.f921v.setAlpha(1.0f);
                AppCompatDelegateImpl.this.f921v.setVisibility(0);
            } else {
                AppCompatDelegateImpl.this.f921v.setAlpha(0.0f);
                AppCompatDelegateImpl appCompatDelegateImpl2 = AppCompatDelegateImpl.this;
                appCompatDelegateImpl2.f925y = r0.e(appCompatDelegateImpl2.f921v).b(1.0f);
                AppCompatDelegateImpl.this.f925y.g(new a());
            }
        }
    }

    class e extends d1 {
        e() {
        }

        @Override // androidx.core.view.c1
        public void onAnimationEnd(View view) {
            AppCompatDelegateImpl.this.f921v.setAlpha(1.0f);
            AppCompatDelegateImpl.this.f925y.g(null);
            AppCompatDelegateImpl.this.f925y = null;
        }

        @Override // androidx.core.view.d1, androidx.core.view.c1
        public void onAnimationStart(View view) {
            AppCompatDelegateImpl.this.f921v.setVisibility(0);
            if (AppCompatDelegateImpl.this.f921v.getParent() instanceof View) {
                r0.k0((View) AppCompatDelegateImpl.this.f921v.getParent());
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
        public void b(androidx.appcompat.view.menu.f fVar, boolean z5) {
            AppCompatDelegateImpl.this.d0(fVar);
        }

        @Override // androidx.appcompat.view.menu.k.a
        public boolean c(androidx.appcompat.view.menu.f fVar) {
            Window.Callback callbackB0 = AppCompatDelegateImpl.this.B0();
            if (callbackB0 == null) {
                return true;
            }
            callbackB0.onMenuOpened(108, fVar);
            return true;
        }
    }

    class i implements androidx.appcompat.view.b.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private androidx.appcompat.view.b.a f936a;

        class a extends d1 {
            a() {
            }

            @Override // androidx.core.view.c1
            public void onAnimationEnd(View view) {
                AppCompatDelegateImpl.this.f921v.setVisibility(8);
                AppCompatDelegateImpl appCompatDelegateImpl = AppCompatDelegateImpl.this;
                PopupWindow popupWindow = appCompatDelegateImpl.f923w;
                if (popupWindow != null) {
                    popupWindow.dismiss();
                } else if (appCompatDelegateImpl.f921v.getParent() instanceof View) {
                    r0.k0((View) AppCompatDelegateImpl.this.f921v.getParent());
                }
                AppCompatDelegateImpl.this.f921v.k();
                AppCompatDelegateImpl.this.f925y.g(null);
                AppCompatDelegateImpl appCompatDelegateImpl2 = AppCompatDelegateImpl.this;
                appCompatDelegateImpl2.f925y = null;
                r0.k0(appCompatDelegateImpl2.B);
            }
        }

        public i(androidx.appcompat.view.b.a aVar) {
            this.f936a = aVar;
        }

        @Override // androidx.appcompat.view.b.a
        public boolean a(androidx.appcompat.view.b bVar, Menu menu) {
            return this.f936a.a(bVar, menu);
        }

        @Override // androidx.appcompat.view.b.a
        public boolean b(androidx.appcompat.view.b bVar, MenuItem menuItem) {
            return this.f936a.b(bVar, menuItem);
        }

        @Override // androidx.appcompat.view.b.a
        public boolean c(androidx.appcompat.view.b bVar, Menu menu) {
            r0.k0(AppCompatDelegateImpl.this.B);
            return this.f936a.c(bVar, menu);
        }

        @Override // androidx.appcompat.view.b.a
        public void d(androidx.appcompat.view.b bVar) {
            this.f936a.d(bVar);
            AppCompatDelegateImpl appCompatDelegateImpl = AppCompatDelegateImpl.this;
            if (appCompatDelegateImpl.f923w != null) {
                appCompatDelegateImpl.f902l.getDecorView().removeCallbacks(AppCompatDelegateImpl.this.f924x);
            }
            AppCompatDelegateImpl appCompatDelegateImpl2 = AppCompatDelegateImpl.this;
            if (appCompatDelegateImpl2.f921v != null) {
                appCompatDelegateImpl2.p0();
                AppCompatDelegateImpl appCompatDelegateImpl3 = AppCompatDelegateImpl.this;
                appCompatDelegateImpl3.f925y = r0.e(appCompatDelegateImpl3.f921v).b(0.0f);
                AppCompatDelegateImpl.this.f925y.g(new a());
            }
            AppCompatDelegateImpl appCompatDelegateImpl4 = AppCompatDelegateImpl.this;
            androidx.appcompat.app.e eVar = appCompatDelegateImpl4.f905n;
            if (eVar != null) {
                eVar.onSupportActionModeFinished(appCompatDelegateImpl4.f919u);
            }
            AppCompatDelegateImpl appCompatDelegateImpl5 = AppCompatDelegateImpl.this;
            appCompatDelegateImpl5.f919u = null;
            r0.k0(appCompatDelegateImpl5.B);
            AppCompatDelegateImpl.this.i1();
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

        static t4.j b(Configuration configuration) {
            return t4.j.b(configuration.getLocales().toLanguageTags());
        }

        public static void c(t4.j jVar) {
            LocaleList.setDefault(LocaleList.forLanguageTags(jVar.h()));
        }

        static void d(Configuration configuration, t4.j jVar) {
            configuration.setLocales(LocaleList.forLanguageTags(jVar.h()));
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
                    appCompatDelegateImpl.J0();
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
        private g f939a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f940b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f941c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f942d;

        n(Window.Callback callback) {
            super(callback);
        }

        public boolean b(Window.Callback callback, KeyEvent keyEvent) {
            try {
                this.f941c = true;
                return callback.dispatchKeyEvent(keyEvent);
            } finally {
                this.f941c = false;
            }
        }

        public void c(Window.Callback callback) {
            try {
                this.f940b = true;
                callback.onContentChanged();
            } finally {
                this.f940b = false;
            }
        }

        public void d(Window.Callback callback, int i6, Menu menu) {
            try {
                this.f942d = true;
                callback.onPanelClosed(i6, menu);
            } finally {
                this.f942d = false;
            }
        }

        @Override // androidx.appcompat.view.WindowCallbackWrapper, android.view.Window.Callback
        public boolean dispatchKeyEvent(KeyEvent keyEvent) {
            if (this.f941c) {
                return a().dispatchKeyEvent(keyEvent);
            }
            return AppCompatDelegateImpl.this.m0(keyEvent) || super.dispatchKeyEvent(keyEvent);
        }

        @Override // androidx.appcompat.view.WindowCallbackWrapper, android.view.Window.Callback
        public boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
            return super.dispatchKeyShortcutEvent(keyEvent) || AppCompatDelegateImpl.this.M0(keyEvent.getKeyCode(), keyEvent);
        }

        void e(g gVar) {
            this.f939a = gVar;
        }

        final ActionMode f(ActionMode.Callback callback) {
            androidx.appcompat.view.f.a aVar = new androidx.appcompat.view.f.a(AppCompatDelegateImpl.this.f901k, callback);
            androidx.appcompat.view.b bVarT = AppCompatDelegateImpl.this.T(aVar);
            if (bVarT != null) {
                return aVar.e(bVarT);
            }
            return null;
        }

        @Override // androidx.appcompat.view.WindowCallbackWrapper, android.view.Window.Callback
        public void onContentChanged() {
            if (this.f940b) {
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
            g gVar = this.f939a;
            return (gVar == null || (viewOnCreatePanelView = gVar.onCreatePanelView(i6)) == null) ? super.onCreatePanelView(i6) : viewOnCreatePanelView;
        }

        @Override // androidx.appcompat.view.WindowCallbackWrapper, android.view.Window.Callback
        public boolean onMenuOpened(int i6, Menu menu) {
            super.onMenuOpened(i6, menu);
            AppCompatDelegateImpl.this.P0(i6);
            return true;
        }

        @Override // androidx.appcompat.view.WindowCallbackWrapper, android.view.Window.Callback
        public void onPanelClosed(int i6, Menu menu) {
            if (this.f942d) {
                a().onPanelClosed(i6, menu);
            } else {
                super.onPanelClosed(i6, menu);
                AppCompatDelegateImpl.this.Q0(i6);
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
            g gVar = this.f939a;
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
            r rVarZ0 = AppCompatDelegateImpl.this.z0(0, true);
            if (rVarZ0 == null || (fVar = rVarZ0.f960j) == null) {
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
            return (AppCompatDelegateImpl.this.H0() && i6 == 0) ? f(callback) : super.onWindowStartingActionMode(callback, i6);
        }
    }

    private class o extends p {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final PowerManager f944c;

        o(Context context) {
            super();
            this.f944c = (PowerManager) context.getApplicationContext().getSystemService("power");
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.p
        IntentFilter b() {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.os.action.POWER_SAVE_MODE_CHANGED");
            return intentFilter;
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.p
        public int c() {
            return j.a(this.f944c) ? 2 : 1;
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.p
        public void d() {
            AppCompatDelegateImpl.this.f();
        }
    }

    abstract class p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private BroadcastReceiver f946a;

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
            BroadcastReceiver broadcastReceiver = this.f946a;
            if (broadcastReceiver != null) {
                try {
                    AppCompatDelegateImpl.this.f901k.unregisterReceiver(broadcastReceiver);
                } catch (IllegalArgumentException unused) {
                }
                this.f946a = null;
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
            if (this.f946a == null) {
                this.f946a = new a();
            }
            AppCompatDelegateImpl.this.f901k.registerReceiver(this.f946a, intentFilterB);
        }
    }

    private class q extends p {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final y f949c;

        q(y yVar) {
            super();
            this.f949c = yVar;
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
            return this.f949c.d() ? 2 : 1;
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.p
        public void d() {
            AppCompatDelegateImpl.this.f();
        }
    }

    protected static final class r {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f951a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f952b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f953c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f954d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f955e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f956f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        ViewGroup f957g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        View f958h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        View f959i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        androidx.appcompat.view.menu.f f960j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        androidx.appcompat.view.menu.d f961k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        Context f962l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        boolean f963m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        boolean f964n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        boolean f965o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public boolean f966p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        boolean f967q = false;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        boolean f968r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        Bundle f969s;

        r(int i6) {
            this.f951a = i6;
        }

        androidx.appcompat.view.menu.l a(androidx.appcompat.view.menu.k.a aVar) {
            if (this.f960j == null) {
                return null;
            }
            if (this.f961k == null) {
                androidx.appcompat.view.menu.d dVar = new androidx.appcompat.view.menu.d(this.f962l, i.g.abc_list_menu_item_layout);
                this.f961k = dVar;
                dVar.h(aVar);
                this.f960j.b(this.f961k);
            }
            return this.f961k.j(this.f957g);
        }

        public boolean b() {
            if (this.f958h == null) {
                return false;
            }
            return this.f959i != null || this.f961k.a().getCount() > 0;
        }

        void c(androidx.appcompat.view.menu.f fVar) {
            androidx.appcompat.view.menu.d dVar;
            androidx.appcompat.view.menu.f fVar2 = this.f960j;
            if (fVar == fVar2) {
                return;
            }
            if (fVar2 != null) {
                fVar2.P(this.f961k);
            }
            this.f960j = fVar;
            if (fVar == null || (dVar = this.f961k) == null) {
                return;
            }
            fVar.b(dVar);
        }

        void d(Context context) {
            TypedValue typedValue = new TypedValue();
            Resources.Theme themeNewTheme = context.getResources().newTheme();
            themeNewTheme.setTo(context.getTheme());
            themeNewTheme.resolveAttribute(i.a.actionBarPopupTheme, typedValue, true);
            int i6 = typedValue.resourceId;
            if (i6 != 0) {
                themeNewTheme.applyStyle(i6, true);
            }
            themeNewTheme.resolveAttribute(i.a.panelMenuListTheme, typedValue, true);
            int i7 = typedValue.resourceId;
            if (i7 != 0) {
                themeNewTheme.applyStyle(i7, true);
            } else {
                themeNewTheme.applyStyle(i.i.Theme_AppCompat_CompactMenu, true);
            }
            androidx.appcompat.view.d dVar = new androidx.appcompat.view.d(context, 0);
            dVar.getTheme().setTo(themeNewTheme);
            this.f962l = dVar;
            TypedArray typedArrayObtainStyledAttributes = dVar.obtainStyledAttributes(i.j.AppCompatTheme);
            this.f952b = typedArrayObtainStyledAttributes.getResourceId(i.j.AppCompatTheme_panelBackground, 0);
            this.f956f = typedArrayObtainStyledAttributes.getResourceId(i.j.AppCompatTheme_android_windowAnimationStyle, 0);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    private final class s implements androidx.appcompat.view.menu.k.a {
        s() {
        }

        @Override // androidx.appcompat.view.menu.k.a
        public void b(androidx.appcompat.view.menu.f fVar, boolean z5) {
            androidx.appcompat.view.menu.f fVarD = fVar.D();
            boolean z6 = fVarD != fVar;
            AppCompatDelegateImpl appCompatDelegateImpl = AppCompatDelegateImpl.this;
            if (z6) {
                fVar = fVarD;
            }
            r rVarS0 = appCompatDelegateImpl.s0(fVar);
            if (rVarS0 != null) {
                if (!z6) {
                    AppCompatDelegateImpl.this.g0(rVarS0, z5);
                } else {
                    AppCompatDelegateImpl.this.c0(rVarS0.f951a, rVarS0, fVarD);
                    AppCompatDelegateImpl.this.g0(rVarS0, true);
                }
            }
        }

        @Override // androidx.appcompat.view.menu.k.a
        public boolean c(androidx.appcompat.view.menu.f fVar) {
            Window.Callback callbackB0;
            if (fVar != fVar.D()) {
                return true;
            }
            AppCompatDelegateImpl appCompatDelegateImpl = AppCompatDelegateImpl.this;
            if (!appCompatDelegateImpl.G || (callbackB0 = appCompatDelegateImpl.B0()) == null || AppCompatDelegateImpl.this.S) {
                return true;
            }
            callbackB0.onMenuOpened(108, fVar);
            return true;
        }
    }

    AppCompatDelegateImpl(Activity activity, androidx.appcompat.app.e eVar) {
        this(activity, null, eVar, activity);
    }

    private void C0() {
        q0();
        if (this.G && this.f907o == null) {
            Object obj = this.f900j;
            if (obj instanceof Activity) {
                this.f907o = new z((Activity) this.f900j, this.H);
            } else if (obj instanceof Dialog) {
                this.f907o = new z((Dialog) this.f900j);
            }
            androidx.appcompat.app.a aVar = this.f907o;
            if (aVar != null) {
                aVar.r(this.f910p0);
            }
        }
    }

    private boolean D0(r rVar) {
        View view = rVar.f959i;
        if (view != null) {
            rVar.f958h = view;
            return true;
        }
        if (rVar.f960j == null) {
            return false;
        }
        if (this.f917t == null) {
            this.f917t = new s();
        }
        View view2 = (View) rVar.a(this.f917t);
        rVar.f958h = view2;
        return view2 != null;
    }

    private boolean E0(r rVar) {
        rVar.d(u0());
        rVar.f957g = new ListMenuDecorView(rVar.f962l);
        rVar.f953c = 81;
        return true;
    }

    private boolean F0(r rVar) {
        Resources.Theme themeNewTheme;
        Context context = this.f901k;
        int i6 = rVar.f951a;
        if ((i6 == 0 || i6 == 108) && this.f913r != null) {
            TypedValue typedValue = new TypedValue();
            Resources.Theme theme = context.getTheme();
            theme.resolveAttribute(i.a.actionBarTheme, typedValue, true);
            if (typedValue.resourceId != 0) {
                themeNewTheme = context.getResources().newTheme();
                themeNewTheme.setTo(theme);
                themeNewTheme.applyStyle(typedValue.resourceId, true);
                themeNewTheme.resolveAttribute(i.a.actionBarWidgetTheme, typedValue, true);
            } else {
                theme.resolveAttribute(i.a.actionBarWidgetTheme, typedValue, true);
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

    private void G0(int i6) {
        this.f906n0 = (1 << i6) | this.f906n0;
        if (this.f904m0) {
            return;
        }
        r0.f0(this.f902l.getDecorView(), this.f908o0);
        this.f904m0 = true;
    }

    private boolean L0(int i6, KeyEvent keyEvent) {
        if (keyEvent.getRepeatCount() != 0) {
            return false;
        }
        r rVarZ0 = z0(i6, true);
        if (rVarZ0.f965o) {
            return false;
        }
        return V0(rVarZ0, keyEvent);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0062  */
    private boolean O0(int i6, KeyEvent keyEvent) {
        boolean zV0;
        AudioManager audioManager;
        androidx.appcompat.widget.q qVar;
        if (this.f919u != null) {
            return false;
        }
        boolean zD = true;
        r rVarZ0 = z0(i6, true);
        if (i6 != 0 || (qVar = this.f913r) == null || !qVar.a() || ViewConfiguration.get(this.f901k).hasPermanentMenuKey()) {
            boolean z5 = rVarZ0.f965o;
            if (z5 || rVarZ0.f964n) {
                g0(rVarZ0, true);
                zD = z5;
            } else if (rVarZ0.f963m) {
                if (rVarZ0.f968r) {
                    rVarZ0.f963m = false;
                    zV0 = V0(rVarZ0, keyEvent);
                } else {
                    zV0 = true;
                }
                if (zV0) {
                    S0(rVarZ0, keyEvent);
                } else {
                    zD = false;
                }
            } else {
                zD = false;
            }
        } else if (this.f913r.c()) {
            zD = this.f913r.d();
        } else if (this.S || !V0(rVarZ0, keyEvent)) {
            zD = false;
        } else {
            zD = this.f913r.b();
        }
        if (zD && (audioManager = (AudioManager) this.f901k.getApplicationContext().getSystemService("audio")) != null) {
            audioManager.playSoundEffect(0);
        }
        return zD;
    }

    /* JADX WARN: Code duplicated, block: B:64:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:70:? A[RETURN, SYNTHETIC] */
    private void S0(r rVar, KeyEvent keyEvent) {
        int i6;
        ViewGroup.LayoutParams layoutParams;
        if (rVar.f965o || this.S) {
            return;
        }
        if (rVar.f951a == 0 && (this.f901k.getResources().getConfiguration().screenLayout & 15) == 4) {
            return;
        }
        Window.Callback callbackB0 = B0();
        if (callbackB0 != null && !callbackB0.onMenuOpened(rVar.f951a, rVar.f960j)) {
            g0(rVar, true);
            return;
        }
        WindowManager windowManager = (WindowManager) this.f901k.getSystemService("window");
        if (windowManager != null && V0(rVar, keyEvent)) {
            ViewGroup viewGroup = rVar.f957g;
            if (viewGroup != null && !rVar.f967q) {
                View view = rVar.f959i;
                if (view != null && (layoutParams = view.getLayoutParams()) != null && layoutParams.width == -1) {
                    i6 = -1;
                }
                rVar.f964n = false;
                WindowManager.LayoutParams layoutParams2 = new WindowManager.LayoutParams(i6, -2, rVar.f954d, rVar.f955e, 1002, 8519680, -3);
                layoutParams2.gravity = rVar.f953c;
                layoutParams2.windowAnimations = rVar.f956f;
                windowManager.addView(rVar.f957g, layoutParams2);
                rVar.f965o = true;
                if (rVar.f951a == 0) {
                    i1();
                }
            }
            if (viewGroup == null) {
                if (!E0(rVar) || rVar.f957g == null) {
                    return;
                }
            } else if (rVar.f967q && viewGroup.getChildCount() > 0) {
                rVar.f957g.removeAllViews();
            }
            if (!D0(rVar) || !rVar.b()) {
                rVar.f967q = true;
                return;
            }
            ViewGroup.LayoutParams layoutParams3 = rVar.f958h.getLayoutParams();
            if (layoutParams3 == null) {
                layoutParams3 = new ViewGroup.LayoutParams(-2, -2);
            }
            rVar.f957g.setBackgroundResource(rVar.f952b);
            ViewParent parent = rVar.f958h.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(rVar.f958h);
            }
            rVar.f957g.addView(rVar.f958h, layoutParams3);
            if (!rVar.f958h.hasFocus()) {
                rVar.f958h.requestFocus();
            }
            i6 = -2;
            rVar.f964n = false;
            WindowManager.LayoutParams layoutParams4 = new WindowManager.LayoutParams(i6, -2, rVar.f954d, rVar.f955e, 1002, 8519680, -3);
            layoutParams4.gravity = rVar.f953c;
            layoutParams4.windowAnimations = rVar.f956f;
            windowManager.addView(rVar.f957g, layoutParams4);
            rVar.f965o = true;
            if (rVar.f951a == 0) {
                i1();
            }
        }
    }

    private boolean U0(r rVar, int i6, KeyEvent keyEvent, int i7) {
        androidx.appcompat.view.menu.f fVar;
        boolean zPerformShortcut = false;
        if (keyEvent.isSystem()) {
            return false;
        }
        if ((rVar.f963m || V0(rVar, keyEvent)) && (fVar = rVar.f960j) != null) {
            zPerformShortcut = fVar.performShortcut(i6, keyEvent, i7);
        }
        if (zPerformShortcut && (i7 & 1) == 0 && this.f913r == null) {
            g0(rVar, true);
        }
        return zPerformShortcut;
    }

    private boolean V0(r rVar, KeyEvent keyEvent) {
        androidx.appcompat.widget.q qVar;
        androidx.appcompat.widget.q qVar2;
        androidx.appcompat.widget.q qVar3;
        if (this.S) {
            return false;
        }
        if (rVar.f963m) {
            return true;
        }
        r rVar2 = this.N;
        if (rVar2 != null && rVar2 != rVar) {
            g0(rVar2, false);
        }
        Window.Callback callbackB0 = B0();
        if (callbackB0 != null) {
            rVar.f959i = callbackB0.onCreatePanelView(rVar.f951a);
        }
        int i6 = rVar.f951a;
        boolean z5 = i6 == 0 || i6 == 108;
        if (z5 && (qVar3 = this.f913r) != null) {
            qVar3.f();
        }
        if (rVar.f959i == null && (!z5 || !(T0() instanceof w))) {
            androidx.appcompat.view.menu.f fVar = rVar.f960j;
            if (fVar == null || rVar.f968r) {
                if (fVar == null && (!F0(rVar) || rVar.f960j == null)) {
                    return false;
                }
                if (z5 && this.f913r != null) {
                    if (this.f915s == null) {
                        this.f915s = new h();
                    }
                    this.f913r.e(rVar.f960j, this.f915s);
                }
                rVar.f960j.e0();
                if (!callbackB0.onCreatePanelMenu(rVar.f951a, rVar.f960j)) {
                    rVar.c(null);
                    if (z5 && (qVar = this.f913r) != null) {
                        qVar.e(null, this.f915s);
                    }
                    return false;
                }
                rVar.f968r = false;
            }
            rVar.f960j.e0();
            Bundle bundle = rVar.f969s;
            if (bundle != null) {
                rVar.f960j.Q(bundle);
                rVar.f969s = null;
            }
            if (!callbackB0.onPreparePanel(0, rVar.f959i, rVar.f960j)) {
                if (z5 && (qVar2 = this.f913r) != null) {
                    qVar2.e(null, this.f915s);
                }
                rVar.f960j.d0();
                return false;
            }
            boolean z6 = KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1;
            rVar.f966p = z6;
            rVar.f960j.setQwertyMode(z6);
            rVar.f960j.d0();
        }
        rVar.f963m = true;
        rVar.f964n = false;
        this.N = rVar;
        return true;
    }

    private boolean W(boolean z5) {
        return X(z5, true);
    }

    private void W0(boolean z5) {
        androidx.appcompat.widget.q qVar = this.f913r;
        if (qVar == null || !qVar.a() || (ViewConfiguration.get(this.f901k).hasPermanentMenuKey() && !this.f913r.g())) {
            r rVarZ0 = z0(0, true);
            rVarZ0.f967q = true;
            g0(rVarZ0, false);
            S0(rVarZ0, null);
            return;
        }
        Window.Callback callbackB0 = B0();
        if (this.f913r.c() && z5) {
            this.f913r.d();
            if (this.S) {
                return;
            }
            callbackB0.onPanelClosed(108, z0(0, true).f960j);
            return;
        }
        if (callbackB0 == null || this.S) {
            return;
        }
        if (this.f904m0 && (this.f906n0 & 1) != 0) {
            this.f902l.getDecorView().removeCallbacks(this.f908o0);
            this.f908o0.run();
        }
        r rVarZ1 = z0(0, true);
        androidx.appcompat.view.menu.f fVar = rVarZ1.f960j;
        if (fVar == null || rVarZ1.f968r || !callbackB0.onPreparePanel(0, rVarZ1.f959i, fVar)) {
            return;
        }
        callbackB0.onMenuOpened(108, rVarZ1.f960j);
        this.f913r.b();
    }

    private boolean X(boolean z5, boolean z6) {
        if (this.S) {
            return false;
        }
        int iB0 = b0();
        int iI0 = I0(this.f901k, iB0);
        t4.j jVarA0 = Build.VERSION.SDK_INT < 33 ? a0(this.f901k) : null;
        if (!z6 && jVarA0 != null) {
            jVarA0 = y0(this.f901k.getResources().getConfiguration());
        }
        boolean zH1 = h1(iI0, jVarA0, z5);
        if (iB0 == 0) {
            x0(this.f901k).e();
        } else {
            p pVar = this.Z;
            if (pVar != null) {
                pVar.a();
            }
        }
        if (iB0 == 3) {
            w0(this.f901k).e();
            return zH1;
        }
        p pVar2 = this.f899h0;
        if (pVar2 != null) {
            pVar2.a();
        }
        return zH1;
    }

    private int X0(int i6) {
        if (i6 == 8) {
            return 108;
        }
        if (i6 == 9) {
            return 109;
        }
        return i6;
    }

    private void Y() {
        ContentFrameLayout contentFrameLayout = (ContentFrameLayout) this.B.findViewById(R.id.content);
        View decorView = this.f902l.getDecorView();
        contentFrameLayout.a(decorView.getPaddingLeft(), decorView.getPaddingTop(), decorView.getPaddingRight(), decorView.getPaddingBottom());
        TypedArray typedArrayObtainStyledAttributes = this.f901k.obtainStyledAttributes(i.j.AppCompatTheme);
        typedArrayObtainStyledAttributes.getValue(i.j.AppCompatTheme_windowMinWidthMajor, contentFrameLayout.getMinWidthMajor());
        typedArrayObtainStyledAttributes.getValue(i.j.AppCompatTheme_windowMinWidthMinor, contentFrameLayout.getMinWidthMinor());
        if (typedArrayObtainStyledAttributes.hasValue(i.j.AppCompatTheme_windowFixedWidthMajor)) {
            typedArrayObtainStyledAttributes.getValue(i.j.AppCompatTheme_windowFixedWidthMajor, contentFrameLayout.getFixedWidthMajor());
        }
        if (typedArrayObtainStyledAttributes.hasValue(i.j.AppCompatTheme_windowFixedWidthMinor)) {
            typedArrayObtainStyledAttributes.getValue(i.j.AppCompatTheme_windowFixedWidthMinor, contentFrameLayout.getFixedWidthMinor());
        }
        if (typedArrayObtainStyledAttributes.hasValue(i.j.AppCompatTheme_windowFixedHeightMajor)) {
            typedArrayObtainStyledAttributes.getValue(i.j.AppCompatTheme_windowFixedHeightMajor, contentFrameLayout.getFixedHeightMajor());
        }
        if (typedArrayObtainStyledAttributes.hasValue(i.j.AppCompatTheme_windowFixedHeightMinor)) {
            typedArrayObtainStyledAttributes.getValue(i.j.AppCompatTheme_windowFixedHeightMinor, contentFrameLayout.getFixedHeightMinor());
        }
        typedArrayObtainStyledAttributes.recycle();
        contentFrameLayout.requestLayout();
    }

    private void Z(Window window) {
        if (this.f902l != null) {
            throw new IllegalStateException("AppCompat has already installed itself into the Window");
        }
        Window.Callback callback = window.getCallback();
        if (callback instanceof n) {
            throw new IllegalStateException("AppCompat has already installed itself into the Window");
        }
        n nVar = new n(callback);
        this.f903m = nVar;
        window.setCallback(nVar);
        h0 h0VarU = h0.u(this.f901k, null, f897y0);
        Drawable drawableH = h0VarU.h(0);
        if (drawableH != null) {
            window.setBackgroundDrawable(drawableH);
        }
        h0VarU.x();
        this.f902l = window;
        if (Build.VERSION.SDK_INT < 33 || this.f920u0 != null) {
            return;
        }
        P(null);
    }

    private int b0() {
        int i6 = this.V;
        return i6 != -100 ? i6 : androidx.appcompat.app.g.o();
    }

    private boolean b1(ViewParent viewParent) {
        if (viewParent == null) {
            return false;
        }
        View decorView = this.f902l.getDecorView();
        while (viewParent != null) {
            if (viewParent == decorView || !(viewParent instanceof View) || ((View) viewParent).isAttachedToWindow()) {
                return false;
            }
            viewParent = viewParent.getParent();
        }
        return true;
    }

    private void e0() {
        p pVar = this.Z;
        if (pVar != null) {
            pVar.a();
        }
        p pVar2 = this.f899h0;
        if (pVar2 != null) {
            pVar2.a();
        }
    }

    private void e1() {
        if (this.A) {
            throw new AndroidRuntimeException("Window feature must be requested before adding content");
        }
    }

    private androidx.appcompat.app.d f1() {
        for (Object baseContext = this.f901k; baseContext != null; baseContext = ((ContextWrapper) baseContext).getBaseContext()) {
            if (baseContext instanceof androidx.appcompat.app.d) {
                return (androidx.appcompat.app.d) baseContext;
            }
            if (!(baseContext instanceof ContextWrapper)) {
                break;
            }
        }
        return null;
    }

    private void g1(Configuration configuration) {
        e0 e0Var = (Activity) this.f900j;
        if (e0Var instanceof e0) {
            if (e0Var.getLifecycle().b().isAtLeast(androidx.lifecycle.u.b.CREATED)) {
                e0Var.onConfigurationChanged(configuration);
            }
        } else {
            if (!this.R || this.S) {
                return;
            }
            e0Var.onConfigurationChanged(configuration);
        }
    }

    /* JADX WARN: Code duplicated, block: B:36:0x008c  */
    private boolean h1(int i6, t4.j jVar, boolean z5) {
        boolean z6;
        Configuration configurationI0 = i0(this.f901k, i6, jVar, null, false);
        int iV0 = v0(this.f901k);
        Configuration configuration = this.T;
        if (configuration == null) {
            configuration = this.f901k.getResources().getConfiguration();
        }
        int i7 = configuration.uiMode & 48;
        int i8 = configurationI0.uiMode & 48;
        t4.j jVarY0 = y0(configuration);
        t4.j jVarY1 = jVar == null ? null : y0(configurationI0);
        int i9 = i7 != i8 ? 512 : 0;
        if (jVarY1 != null && !jVarY0.equals(jVarY1)) {
            i9 |= 8196;
        }
        boolean z7 = true;
        if (((~iV0) & i9) != 0 && z5 && this.Q && (f898z0 || this.R)) {
            Object obj = this.f900j;
            if (!(obj instanceof Activity) || ((Activity) obj).isChild()) {
                z6 = false;
            } else {
                if (Build.VERSION.SDK_INT >= 31 && (i9 & 8192) != 0) {
                    ((Activity) this.f900j).getWindow().getDecorView().setLayoutDirection(configurationI0.getLayoutDirection());
                }
                ActivityCompat.recreate((Activity) this.f900j);
                z6 = true;
            }
        } else {
            z6 = false;
        }
        if (z6 || i9 == 0) {
            z7 = z6;
        } else {
            j1(i8, jVarY1, (i9 & iV0) == i9, null);
        }
        if (z7) {
            Object obj2 = this.f900j;
            if (obj2 instanceof androidx.appcompat.app.d) {
                if ((i9 & 512) != 0) {
                    ((androidx.appcompat.app.d) obj2).onNightModeChanged(i6);
                }
                if ((i9 & 4) != 0) {
                    ((androidx.appcompat.app.d) this.f900j).onLocalesChanged(jVar);
                }
            }
        }
        if (jVarY1 != null) {
            Z0(y0(this.f901k.getResources().getConfiguration()));
        }
        return z7;
    }

    private Configuration i0(Context context, int i6, t4.j jVar, Configuration configuration, boolean z5) {
        int i7;
        if (i6 == 1) {
            i7 = 16;
        } else if (i6 != 2) {
            i7 = z5 ? 0 : context.getApplicationContext().getResources().getConfiguration().uiMode & 48;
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
            Y0(configuration2, jVar);
        }
        return configuration2;
    }

    private ViewGroup j0() {
        ViewGroup viewGroup;
        TypedArray typedArrayObtainStyledAttributes = this.f901k.obtainStyledAttributes(i.j.AppCompatTheme);
        if (!typedArrayObtainStyledAttributes.hasValue(i.j.AppCompatTheme_windowActionBar)) {
            typedArrayObtainStyledAttributes.recycle();
            throw new IllegalStateException("You need to use a Theme.AppCompat theme (or descendant) with this activity.");
        }
        if (typedArrayObtainStyledAttributes.getBoolean(i.j.AppCompatTheme_windowNoTitle, false)) {
            J(1);
        } else if (typedArrayObtainStyledAttributes.getBoolean(i.j.AppCompatTheme_windowActionBar, false)) {
            J(108);
        }
        if (typedArrayObtainStyledAttributes.getBoolean(i.j.AppCompatTheme_windowActionBarOverlay, false)) {
            J(109);
        }
        if (typedArrayObtainStyledAttributes.getBoolean(i.j.AppCompatTheme_windowActionModeOverlay, false)) {
            J(10);
        }
        this.J = typedArrayObtainStyledAttributes.getBoolean(i.j.AppCompatTheme_android_windowIsFloating, false);
        typedArrayObtainStyledAttributes.recycle();
        r0();
        this.f902l.getDecorView();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.f901k);
        if (this.K) {
            viewGroup = this.I ? (ViewGroup) layoutInflaterFrom.inflate(i.g.abc_screen_simple_overlay_action_mode, (ViewGroup) null) : (ViewGroup) layoutInflaterFrom.inflate(i.g.abc_screen_simple, (ViewGroup) null);
        } else if (this.J) {
            viewGroup = (ViewGroup) layoutInflaterFrom.inflate(i.g.abc_dialog_title_material, (ViewGroup) null);
            this.H = false;
            this.G = false;
        } else if (this.G) {
            TypedValue typedValue = new TypedValue();
            this.f901k.getTheme().resolveAttribute(i.a.actionBarTheme, typedValue, true);
            viewGroup = (ViewGroup) LayoutInflater.from(typedValue.resourceId != 0 ? new androidx.appcompat.view.d(this.f901k, typedValue.resourceId) : this.f901k).inflate(i.g.abc_screen_toolbar, (ViewGroup) null);
            androidx.appcompat.widget.q qVar = (androidx.appcompat.widget.q) viewGroup.findViewById(i.f.decor_content_parent);
            this.f913r = qVar;
            qVar.setWindowCallback(B0());
            if (this.H) {
                this.f913r.h(109);
            }
            if (this.E) {
                this.f913r.h(2);
            }
            if (this.F) {
                this.f913r.h(5);
            }
        } else {
            viewGroup = null;
        }
        if (viewGroup == null) {
            throw new IllegalArgumentException("AppCompat does not support the current theme features: { windowActionBar: " + this.G + ", windowActionBarOverlay: " + this.H + ", android:windowIsFloating: " + this.J + ", windowActionModeOverlay: " + this.I + ", windowNoTitle: " + this.K + " }");
        }
        r0.A0(viewGroup, new b());
        if (this.f913r == null) {
            this.C = (TextView) viewGroup.findViewById(i.f.title);
        }
        o0.c(viewGroup);
        ContentFrameLayout contentFrameLayout = (ContentFrameLayout) viewGroup.findViewById(i.f.action_bar_activity_content);
        ViewGroup viewGroup2 = (ViewGroup) this.f902l.findViewById(R.id.content);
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
        this.f902l.setContentView(viewGroup);
        contentFrameLayout.setAttachListener(new c());
        return viewGroup;
    }

    private void j1(int i6, t4.j jVar, boolean z5, Configuration configuration) {
        Resources resources = this.f901k.getResources();
        Configuration configuration2 = new Configuration(resources.getConfiguration());
        if (configuration != null) {
            configuration2.updateFrom(configuration);
        }
        configuration2.uiMode = i6 | (resources.getConfiguration().uiMode & (-49));
        if (jVar != null) {
            Y0(configuration2, jVar);
        }
        resources.updateConfiguration(configuration2, null);
        int i7 = this.W;
        if (i7 != 0) {
            this.f901k.setTheme(i7);
            this.f901k.getTheme().applyStyle(this.W, true);
        }
        if (z5 && (this.f900j instanceof Activity)) {
            g1(configuration2);
        }
    }

    private void l1(View view) {
        view.setBackgroundColor((r0.N(view) & 8192) != 0 ? androidx.core.content.a.getColor(this.f901k, i.c.abc_decor_view_status_guard_light) : androidx.core.content.a.getColor(this.f901k, i.c.abc_decor_view_status_guard));
    }

    private void q0() {
        if (this.A) {
            return;
        }
        this.B = j0();
        CharSequence charSequenceA0 = A0();
        if (!TextUtils.isEmpty(charSequenceA0)) {
            androidx.appcompat.widget.q qVar = this.f913r;
            if (qVar != null) {
                qVar.setWindowTitle(charSequenceA0);
            } else if (T0() != null) {
                T0().x(charSequenceA0);
            } else {
                TextView textView = this.C;
                if (textView != null) {
                    textView.setText(charSequenceA0);
                }
            }
        }
        Y();
        R0(this.B);
        this.A = true;
        r rVarZ0 = z0(0, false);
        if (this.S) {
            return;
        }
        if (rVarZ0 == null || rVarZ0.f960j == null) {
            G0(108);
        }
    }

    private void r0() {
        if (this.f902l == null) {
            Object obj = this.f900j;
            if (obj instanceof Activity) {
                Z(((Activity) obj).getWindow());
            }
        }
        if (this.f902l == null) {
            throw new IllegalStateException("We have not been given a Window");
        }
    }

    private static Configuration t0(Configuration configuration, Configuration configuration2) {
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

    private int v0(Context context) {
        if (!this.Y && (this.f900j instanceof Activity)) {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null) {
                return 0;
            }
            try {
                ActivityInfo activityInfo = packageManager.getActivityInfo(new ComponentName(context, this.f900j.getClass()), 269221888);
                if (activityInfo != null) {
                    this.X = activityInfo.configChanges;
                }
            } catch (PackageManager.NameNotFoundException unused) {
                this.X = 0;
            }
        }
        this.Y = true;
        return this.X;
    }

    private p w0(Context context) {
        if (this.f899h0 == null) {
            this.f899h0 = new o(context);
        }
        return this.f899h0;
    }

    private p x0(Context context) {
        if (this.Z == null) {
            this.Z = new q(y.a(context));
        }
        return this.Z;
    }

    @Override // androidx.appcompat.app.g
    public void A(Bundle bundle) {
        String parentActivityName;
        this.Q = true;
        W(false);
        r0();
        Object obj = this.f900j;
        if (obj instanceof Activity) {
            try {
                parentActivityName = NavUtils.getParentActivityName((Activity) obj);
            } catch (IllegalArgumentException unused) {
                parentActivityName = null;
            }
            if (parentActivityName != null) {
                androidx.appcompat.app.a aVarT0 = T0();
                if (aVarT0 == null) {
                    this.f910p0 = true;
                } else {
                    aVarT0.r(true);
                }
            }
            androidx.appcompat.app.g.d(this);
        }
        this.T = new Configuration(this.f901k.getResources().getConfiguration());
        this.R = true;
    }

    final CharSequence A0() {
        Object obj = this.f900j;
        return obj instanceof Activity ? ((Activity) obj).getTitle() : this.f911q;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0045  */
    @Override // androidx.appcompat.app.g
    public void B() {
        if (this.f900j instanceof Activity) {
            androidx.appcompat.app.g.H(this);
        }
        if (this.f904m0) {
            this.f902l.getDecorView().removeCallbacks(this.f908o0);
        }
        this.S = true;
        if (this.V != -100) {
            Object obj = this.f900j;
            if ((obj instanceof Activity) && ((Activity) obj).isChangingConfigurations()) {
                f895w0.put(this.f900j.getClass().getName(), Integer.valueOf(this.V));
            } else {
                f895w0.remove(this.f900j.getClass().getName());
            }
        } else {
            f895w0.remove(this.f900j.getClass().getName());
        }
        androidx.appcompat.app.a aVar = this.f907o;
        if (aVar != null) {
            aVar.n();
        }
        e0();
    }

    final Window.Callback B0() {
        return this.f902l.getCallback();
    }

    @Override // androidx.appcompat.app.g
    public void C(Bundle bundle) {
        q0();
    }

    @Override // androidx.appcompat.app.g
    public void D() {
        androidx.appcompat.app.a aVarU = u();
        if (aVarU != null) {
            aVarU.w(true);
        }
    }

    @Override // androidx.appcompat.app.g
    public void E(Bundle bundle) {
    }

    @Override // androidx.appcompat.app.g
    public void F() {
        X(true, false);
    }

    @Override // androidx.appcompat.app.g
    public void G() {
        androidx.appcompat.app.a aVarU = u();
        if (aVarU != null) {
            aVarU.w(false);
        }
    }

    public boolean H0() {
        return this.f926z;
    }

    int I0(Context context, int i6) {
        if (i6 == -100) {
            return -1;
        }
        if (i6 != -1) {
            if (i6 == 0) {
                if (((UiModeManager) context.getApplicationContext().getSystemService("uimode")).getNightMode() == 0) {
                    return -1;
                }
                return x0(context).c();
            }
            if (i6 != 1 && i6 != 2) {
                if (i6 == 3) {
                    return w0(context).c();
                }
                throw new IllegalStateException("Unknown value set for night mode. Please use one of the MODE_NIGHT values from AppCompatDelegate.");
            }
        }
        return i6;
    }

    @Override // androidx.appcompat.app.g
    public boolean J(int i6) {
        int iX0 = X0(i6);
        if (this.K && iX0 == 108) {
            return false;
        }
        if (this.G && iX0 == 1) {
            this.G = false;
        }
        if (iX0 == 1) {
            e1();
            this.K = true;
            return true;
        }
        if (iX0 == 2) {
            e1();
            this.E = true;
            return true;
        }
        if (iX0 == 5) {
            e1();
            this.F = true;
            return true;
        }
        if (iX0 == 10) {
            e1();
            this.I = true;
            return true;
        }
        if (iX0 == 108) {
            e1();
            this.G = true;
            return true;
        }
        if (iX0 != 109) {
            return this.f902l.requestFeature(iX0);
        }
        e1();
        this.H = true;
        return true;
    }

    boolean J0() {
        boolean z5 = this.O;
        this.O = false;
        r rVarZ0 = z0(0, false);
        if (rVarZ0 != null && rVarZ0.f965o) {
            if (!z5) {
                g0(rVarZ0, true);
            }
            return true;
        }
        androidx.appcompat.view.b bVar = this.f919u;
        if (bVar != null) {
            bVar.c();
            return true;
        }
        androidx.appcompat.app.a aVarU = u();
        return aVarU != null && aVarU.g();
    }

    @Override // androidx.appcompat.app.g
    public void K(int i6) {
        q0();
        ViewGroup viewGroup = (ViewGroup) this.B.findViewById(R.id.content);
        viewGroup.removeAllViews();
        LayoutInflater.from(this.f901k).inflate(i6, viewGroup);
        this.f903m.c(this.f902l.getCallback());
    }

    boolean K0(int i6, KeyEvent keyEvent) {
        if (i6 == 4) {
            this.O = (keyEvent.getFlags() & 128) != 0;
        } else if (i6 == 82) {
            L0(0, keyEvent);
            return true;
        }
        return false;
    }

    @Override // androidx.appcompat.app.g
    public void L(View view) {
        q0();
        ViewGroup viewGroup = (ViewGroup) this.B.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view);
        this.f903m.c(this.f902l.getCallback());
    }

    @Override // androidx.appcompat.app.g
    public void M(View view, ViewGroup.LayoutParams layoutParams) {
        q0();
        ViewGroup viewGroup = (ViewGroup) this.B.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view, layoutParams);
        this.f903m.c(this.f902l.getCallback());
    }

    boolean M0(int i6, KeyEvent keyEvent) {
        androidx.appcompat.app.a aVarU = u();
        if (aVarU != null && aVarU.o(i6, keyEvent)) {
            return true;
        }
        r rVar = this.N;
        if (rVar != null && U0(rVar, keyEvent.getKeyCode(), keyEvent, 1)) {
            r rVar2 = this.N;
            if (rVar2 != null) {
                rVar2.f964n = true;
            }
            return true;
        }
        if (this.N == null) {
            r rVarZ0 = z0(0, true);
            V0(rVarZ0, keyEvent);
            boolean zU0 = U0(rVarZ0, keyEvent.getKeyCode(), keyEvent, 1);
            rVarZ0.f963m = false;
            if (zU0) {
                return true;
            }
        }
        return false;
    }

    boolean N0(int i6, KeyEvent keyEvent) {
        if (i6 != 4) {
            if (i6 == 82) {
                O0(0, keyEvent);
                return true;
            }
        } else if (J0()) {
            return true;
        }
        return false;
    }

    @Override // androidx.appcompat.app.g
    public void O(int i6) {
        if (this.V != i6) {
            this.V = i6;
            if (this.Q) {
                f();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x002c  */
    @Override // androidx.appcompat.app.g
    public void P(OnBackInvokedDispatcher onBackInvokedDispatcher) {
        OnBackInvokedCallback onBackInvokedCallback;
        super.P(onBackInvokedDispatcher);
        OnBackInvokedDispatcher onBackInvokedDispatcher2 = this.f920u0;
        if (onBackInvokedDispatcher2 != null && (onBackInvokedCallback = this.f922v0) != null) {
            m.c(onBackInvokedDispatcher2, onBackInvokedCallback);
            this.f922v0 = null;
        }
        if (onBackInvokedDispatcher == null) {
            Object obj = this.f900j;
            if (!(obj instanceof Activity) || ((Activity) obj).getWindow() == null) {
                this.f920u0 = onBackInvokedDispatcher;
            } else {
                this.f920u0 = m.a((Activity) this.f900j);
            }
        } else {
            this.f920u0 = onBackInvokedDispatcher;
        }
        i1();
    }

    void P0(int i6) {
        androidx.appcompat.app.a aVarU;
        if (i6 != 108 || (aVarU = u()) == null) {
            return;
        }
        aVarU.h(true);
    }

    @Override // androidx.appcompat.app.g
    public void Q(Toolbar toolbar) {
        if (this.f900j instanceof Activity) {
            androidx.appcompat.app.a aVarU = u();
            if (aVarU instanceof z) {
                throw new IllegalStateException("This Activity already has an action bar supplied by the window decor. Do not request Window.FEATURE_SUPPORT_ACTION_BAR and set windowActionBar to false in your theme to use a Toolbar instead.");
            }
            this.f909p = null;
            if (aVarU != null) {
                aVarU.n();
            }
            this.f907o = null;
            if (toolbar != null) {
                w wVar = new w(toolbar, A0(), this.f903m);
                this.f907o = wVar;
                this.f903m.e(wVar.f1031c);
                toolbar.setBackInvokedCallbackEnabled(true);
            } else {
                this.f903m.e(null);
            }
            x();
        }
    }

    void Q0(int i6) {
        if (i6 == 108) {
            androidx.appcompat.app.a aVarU = u();
            if (aVarU != null) {
                aVarU.h(false);
                return;
            }
            return;
        }
        if (i6 == 0) {
            r rVarZ0 = z0(i6, true);
            if (rVarZ0.f965o) {
                g0(rVarZ0, false);
            }
        }
    }

    @Override // androidx.appcompat.app.g
    public void R(int i6) {
        this.W = i6;
    }

    void R0(ViewGroup viewGroup) {
    }

    @Override // androidx.appcompat.app.g
    public final void S(CharSequence charSequence) {
        this.f911q = charSequence;
        androidx.appcompat.widget.q qVar = this.f913r;
        if (qVar != null) {
            qVar.setWindowTitle(charSequence);
            return;
        }
        if (T0() != null) {
            T0().x(charSequence);
            return;
        }
        TextView textView = this.C;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    @Override // androidx.appcompat.app.g
    public androidx.appcompat.view.b T(androidx.appcompat.view.b.a aVar) {
        androidx.appcompat.app.e eVar;
        if (aVar == null) {
            throw new IllegalArgumentException("ActionMode callback can not be null.");
        }
        androidx.appcompat.view.b bVar = this.f919u;
        if (bVar != null) {
            bVar.c();
        }
        i iVar = new i(aVar);
        androidx.appcompat.app.a aVarU = u();
        if (aVarU != null) {
            androidx.appcompat.view.b bVarY = aVarU.y(iVar);
            this.f919u = bVarY;
            if (bVarY != null && (eVar = this.f905n) != null) {
                eVar.onSupportActionModeStarted(bVarY);
            }
        }
        if (this.f919u == null) {
            this.f919u = d1(iVar);
        }
        i1();
        return this.f919u;
    }

    final androidx.appcompat.app.a T0() {
        return this.f907o;
    }

    void Y0(Configuration configuration, t4.j jVar) {
        k.d(configuration, jVar);
    }

    void Z0(t4.j jVar) {
        k.c(jVar);
    }

    @Override // androidx.appcompat.view.menu.f.a
    public boolean a(androidx.appcompat.view.menu.f fVar, MenuItem menuItem) {
        r rVarS0;
        Window.Callback callbackB0 = B0();
        if (callbackB0 == null || this.S || (rVarS0 = s0(fVar.D())) == null) {
            return false;
        }
        return callbackB0.onMenuItemSelected(rVarS0.f951a, menuItem);
    }

    t4.j a0(Context context) {
        t4.j jVarT;
        if (Build.VERSION.SDK_INT >= 33 || (jVarT = androidx.appcompat.app.g.t()) == null) {
            return null;
        }
        t4.j jVarY0 = y0(context.getApplicationContext().getResources().getConfiguration());
        t4.j jVarB = androidx.appcompat.app.r.b(jVarT, jVarY0);
        return jVarB.f() ? jVarY0 : jVarB;
    }

    final boolean a1() {
        ViewGroup viewGroup;
        return this.A && (viewGroup = this.B) != null && viewGroup.isLaidOut();
    }

    @Override // androidx.appcompat.view.menu.f.a
    public void b(androidx.appcompat.view.menu.f fVar) {
        W0(true);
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
                menu = rVar.f960j;
            }
        }
        if ((rVar == null || rVar.f965o) && !this.S) {
            this.f903m.d(this.f902l.getCallback(), i6, menu);
        }
    }

    boolean c1() {
        if (this.f920u0 == null) {
            return false;
        }
        r rVarZ0 = z0(0, false);
        return (rVarZ0 != null && rVarZ0.f965o) || this.f919u != null;
    }

    void d0(androidx.appcompat.view.menu.f fVar) {
        if (this.L) {
            return;
        }
        this.L = true;
        this.f913r.i();
        Window.Callback callbackB0 = B0();
        if (callbackB0 != null && !this.S) {
            callbackB0.onPanelClosed(108, fVar);
        }
        this.L = false;
    }

    androidx.appcompat.view.b d1(androidx.appcompat.view.b.a aVar) {
        androidx.appcompat.view.b bVarOnWindowStartingSupportActionMode;
        Context dVar;
        androidx.appcompat.app.e eVar;
        p0();
        androidx.appcompat.view.b bVar = this.f919u;
        if (bVar != null) {
            bVar.c();
        }
        if (!(aVar instanceof i)) {
            aVar = new i(aVar);
        }
        androidx.appcompat.app.e eVar2 = this.f905n;
        if (eVar2 == null || this.S) {
            bVarOnWindowStartingSupportActionMode = null;
        } else {
            try {
                bVarOnWindowStartingSupportActionMode = eVar2.onWindowStartingSupportActionMode(aVar);
            } catch (AbstractMethodError unused) {
                bVarOnWindowStartingSupportActionMode = null;
            }
        }
        if (bVarOnWindowStartingSupportActionMode != null) {
            this.f919u = bVarOnWindowStartingSupportActionMode;
        } else {
            if (this.f921v == null) {
                if (this.J) {
                    TypedValue typedValue = new TypedValue();
                    Resources.Theme theme = this.f901k.getTheme();
                    theme.resolveAttribute(i.a.actionBarTheme, typedValue, true);
                    if (typedValue.resourceId != 0) {
                        Resources.Theme themeNewTheme = this.f901k.getResources().newTheme();
                        themeNewTheme.setTo(theme);
                        themeNewTheme.applyStyle(typedValue.resourceId, true);
                        dVar = new androidx.appcompat.view.d(this.f901k, 0);
                        dVar.getTheme().setTo(themeNewTheme);
                    } else {
                        dVar = this.f901k;
                    }
                    this.f921v = new ActionBarContextView(dVar);
                    PopupWindow popupWindow = new PopupWindow(dVar, (AttributeSet) null, i.a.actionModePopupWindowStyle);
                    this.f923w = popupWindow;
                    androidx.core.widget.h.b(popupWindow, 2);
                    this.f923w.setContentView(this.f921v);
                    this.f923w.setWidth(-1);
                    dVar.getTheme().resolveAttribute(i.a.actionBarSize, typedValue, true);
                    this.f921v.setContentHeight(TypedValue.complexToDimensionPixelSize(typedValue.data, dVar.getResources().getDisplayMetrics()));
                    this.f923w.setHeight(-2);
                    this.f924x = new d();
                } else {
                    ViewStubCompat viewStubCompat = (ViewStubCompat) this.B.findViewById(i.f.action_mode_bar_stub);
                    if (viewStubCompat != null) {
                        viewStubCompat.setLayoutInflater(LayoutInflater.from(u0()));
                        this.f921v = (ActionBarContextView) viewStubCompat.a();
                    }
                }
            }
            if (this.f921v != null) {
                p0();
                this.f921v.k();
                androidx.appcompat.view.e eVar3 = new androidx.appcompat.view.e(this.f921v.getContext(), this.f921v, aVar, this.f923w == null);
                if (aVar.a(eVar3, eVar3.e())) {
                    eVar3.k();
                    this.f921v.h(eVar3);
                    this.f919u = eVar3;
                    if (a1()) {
                        this.f921v.setAlpha(0.0f);
                        b1 b1VarB = r0.e(this.f921v).b(1.0f);
                        this.f925y = b1VarB;
                        b1VarB.g(new e());
                    } else {
                        this.f921v.setAlpha(1.0f);
                        this.f921v.setVisibility(0);
                        if (this.f921v.getParent() instanceof View) {
                            r0.k0((View) this.f921v.getParent());
                        }
                    }
                    if (this.f923w != null) {
                        this.f902l.getDecorView().post(this.f924x);
                    }
                } else {
                    this.f919u = null;
                }
            }
        }
        androidx.appcompat.view.b bVar2 = this.f919u;
        if (bVar2 != null && (eVar = this.f905n) != null) {
            eVar.onSupportActionModeStarted(bVar2);
        }
        i1();
        return this.f919u;
    }

    @Override // androidx.appcompat.app.g
    public void e(View view, ViewGroup.LayoutParams layoutParams) {
        q0();
        ((ViewGroup) this.B.findViewById(R.id.content)).addView(view, layoutParams);
        this.f903m.c(this.f902l.getCallback());
    }

    @Override // androidx.appcompat.app.g
    public boolean f() {
        return W(true);
    }

    void f0(int i6) {
        g0(z0(i6, true), true);
    }

    void g0(r rVar, boolean z5) {
        ViewGroup viewGroup;
        androidx.appcompat.widget.q qVar;
        if (z5 && rVar.f951a == 0 && (qVar = this.f913r) != null && qVar.c()) {
            d0(rVar.f960j);
            return;
        }
        WindowManager windowManager = (WindowManager) this.f901k.getSystemService("window");
        if (windowManager != null && rVar.f965o && (viewGroup = rVar.f957g) != null) {
            windowManager.removeView(viewGroup);
            if (z5) {
                c0(rVar.f951a, rVar, null);
            }
        }
        rVar.f963m = false;
        rVar.f964n = false;
        rVar.f965o = false;
        rVar.f958h = null;
        rVar.f967q = true;
        if (this.N == rVar) {
            this.N = null;
        }
        if (rVar.f951a == 0) {
            i1();
        }
    }

    @Override // androidx.appcompat.app.g
    public Context i(Context context) {
        AppCompatDelegateImpl appCompatDelegateImpl;
        Context context2;
        this.Q = true;
        int iI0 = I0(context, b0());
        if (androidx.appcompat.app.g.y(context)) {
            androidx.appcompat.app.g.V(context);
        }
        t4.j jVarA0 = a0(context);
        if (context instanceof ContextThemeWrapper) {
            appCompatDelegateImpl = this;
            context2 = context;
            try {
                ((ContextThemeWrapper) context2).applyOverrideConfiguration(appCompatDelegateImpl.i0(context2, iI0, jVarA0, null, false));
                return context2;
            } catch (IllegalStateException unused) {
            }
        } else {
            appCompatDelegateImpl = this;
            context2 = context;
        }
        if (context2 instanceof androidx.appcompat.view.d) {
            try {
                ((androidx.appcompat.view.d) context2).a(appCompatDelegateImpl.i0(context2, iI0, jVarA0, null, false));
                return context2;
            } catch (IllegalStateException unused2) {
            }
        }
        if (!f898z0) {
            return super.i(context2);
        }
        Configuration configuration = new Configuration();
        configuration.uiMode = -1;
        configuration.fontScale = 0.0f;
        Configuration configuration2 = context2.createConfigurationContext(configuration).getResources().getConfiguration();
        Configuration configuration3 = context2.getResources().getConfiguration();
        configuration2.uiMode = configuration3.uiMode;
        Configuration configurationI0 = appCompatDelegateImpl.i0(context2, iI0, jVarA0, !configuration2.equals(configuration3) ? t0(configuration2, configuration3) : null, true);
        androidx.appcompat.view.d dVar = new androidx.appcompat.view.d(context2, i.i.Theme_AppCompat_Empty);
        dVar.a(configurationI0);
        try {
            if (context2.getTheme() != null) {
                l4.h.d.a(dVar.getTheme());
            }
        } catch (NullPointerException unused3) {
        }
        return super.i(dVar);
    }

    void i1() {
        OnBackInvokedCallback onBackInvokedCallback;
        if (Build.VERSION.SDK_INT >= 33) {
            boolean zC1 = c1();
            if (zC1 && this.f922v0 == null) {
                this.f922v0 = m.b(this.f920u0, this);
            } else {
                if (zC1 || (onBackInvokedCallback = this.f922v0) == null) {
                    return;
                }
                m.c(this.f920u0, onBackInvokedCallback);
                this.f922v0 = null;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public View k0(View view, String str, Context context, AttributeSet attributeSet) {
        boolean z5;
        if (this.f916s0 == null) {
            TypedArray typedArrayObtainStyledAttributes = this.f901k.obtainStyledAttributes(i.j.AppCompatTheme);
            String string = typedArrayObtainStyledAttributes.getString(i.j.AppCompatTheme_viewInflaterClass);
            typedArrayObtainStyledAttributes.recycle();
            if (string == null) {
                this.f916s0 = new androidx.appcompat.app.o();
            } else {
                try {
                    this.f916s0 = (androidx.appcompat.app.o) this.f901k.getClassLoader().loadClass(string).getDeclaredConstructor(null).newInstance(null);
                } catch (Throwable unused) {
                    this.f916s0 = new androidx.appcompat.app.o();
                }
            }
        }
        boolean z6 = f896x0;
        boolean zB1 = false;
        if (z6) {
            if (this.f918t0 == null) {
                this.f918t0 = new androidx.appcompat.app.q();
            }
            if (this.f918t0.a(attributeSet)) {
                z5 = true;
            } else {
                if (!(attributeSet instanceof XmlPullParser)) {
                    zB1 = b1((ViewParent) view);
                } else if (((XmlPullParser) attributeSet).getDepth() > 1) {
                    zB1 = true;
                }
                z5 = zB1;
            }
        } else {
            z5 = zB1;
        }
        return this.f916s0.r(view, str, context, attributeSet, z5, z6, true, n0.c());
    }

    final int k1(androidx.core.view.l1 l1Var, Rect rect) {
        int iN;
        boolean z5;
        boolean z6;
        if (l1Var != null) {
            iN = l1Var.n();
        } else {
            iN = rect != null ? rect.top : 0;
        }
        ActionBarContextView actionBarContextView = this.f921v;
        if (actionBarContextView == null || !(actionBarContextView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            z5 = false;
        } else {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f921v.getLayoutParams();
            boolean z7 = true;
            if (this.f921v.isShown()) {
                if (this.f912q0 == null) {
                    this.f912q0 = new Rect();
                    this.f914r0 = new Rect();
                }
                Rect rect2 = this.f912q0;
                Rect rect3 = this.f914r0;
                if (l1Var == null) {
                    rect2.set(rect);
                } else {
                    rect2.set(l1Var.l(), l1Var.n(), l1Var.m(), l1Var.k());
                }
                o0.a(this.B, rect2, rect3);
                int i6 = rect2.top;
                int i7 = rect2.left;
                int i8 = rect2.right;
                androidx.core.view.l1 l1VarG = r0.G(this.B);
                int iL = l1VarG == null ? 0 : l1VarG.l();
                int iM = l1VarG == null ? 0 : l1VarG.m();
                if (marginLayoutParams.topMargin == i6 && marginLayoutParams.leftMargin == i7 && marginLayoutParams.rightMargin == i8) {
                    z6 = false;
                } else {
                    marginLayoutParams.topMargin = i6;
                    marginLayoutParams.leftMargin = i7;
                    marginLayoutParams.rightMargin = i8;
                    z6 = true;
                }
                if (i6 <= 0 || this.D != null) {
                    View view = this.D;
                    if (view != null) {
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                        int i9 = marginLayoutParams2.height;
                        int i10 = marginLayoutParams.topMargin;
                        if (i9 != i10 || marginLayoutParams2.leftMargin != iL || marginLayoutParams2.rightMargin != iM) {
                            marginLayoutParams2.height = i10;
                            marginLayoutParams2.leftMargin = iL;
                            marginLayoutParams2.rightMargin = iM;
                            this.D.setLayoutParams(marginLayoutParams2);
                        }
                    }
                } else {
                    View view2 = new View(this.f901k);
                    this.D = view2;
                    view2.setVisibility(8);
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, marginLayoutParams.topMargin, 51);
                    layoutParams.leftMargin = iL;
                    layoutParams.rightMargin = iM;
                    this.B.addView(this.D, -1, layoutParams);
                }
                View view3 = this.D;
                z7 = view3 != null;
                if (z7 && view3.getVisibility() != 0) {
                    l1(this.D);
                }
                if (!this.I && z7) {
                    iN = 0;
                }
                z5 = z7;
                z7 = z6;
            } else if (marginLayoutParams.topMargin != 0) {
                marginLayoutParams.topMargin = 0;
                z5 = false;
            } else {
                z5 = false;
                z7 = false;
            }
            if (z7) {
                this.f921v.setLayoutParams(marginLayoutParams);
            }
        }
        View view4 = this.D;
        if (view4 != null) {
            view4.setVisibility(z5 ? 0 : 8);
        }
        return iN;
    }

    @Override // androidx.appcompat.app.g
    public <T extends View> T l(int i6) {
        q0();
        return (T) this.f902l.findViewById(i6);
    }

    void l0() {
        androidx.appcompat.view.menu.f fVar;
        androidx.appcompat.widget.q qVar = this.f913r;
        if (qVar != null) {
            qVar.i();
        }
        if (this.f923w != null) {
            this.f902l.getDecorView().removeCallbacks(this.f924x);
            if (this.f923w.isShowing()) {
                try {
                    this.f923w.dismiss();
                } catch (IllegalArgumentException unused) {
                }
            }
            this.f923w = null;
        }
        p0();
        r rVarZ0 = z0(0, false);
        if (rVarZ0 == null || (fVar = rVarZ0.f960j) == null) {
            return;
        }
        fVar.close();
    }

    boolean m0(KeyEvent keyEvent) {
        View decorView;
        Object obj = this.f900j;
        if (((obj instanceof androidx.core.view.p.a) || (obj instanceof androidx.appcompat.app.m)) && (decorView = this.f902l.getDecorView()) != null && androidx.core.view.p.a(decorView, keyEvent)) {
            return true;
        }
        if (keyEvent.getKeyCode() == 82 && this.f903m.b(this.f902l.getCallback(), keyEvent)) {
            return true;
        }
        int keyCode = keyEvent.getKeyCode();
        return keyEvent.getAction() == 0 ? K0(keyCode, keyEvent) : N0(keyCode, keyEvent);
    }

    @Override // androidx.appcompat.app.g
    public Context n() {
        return this.f901k;
    }

    void n0(int i6) {
        r rVarZ0;
        r rVarZ1 = z0(i6, true);
        if (rVarZ1.f960j != null) {
            Bundle bundle = new Bundle();
            rVarZ1.f960j.R(bundle);
            if (bundle.size() > 0) {
                rVarZ1.f969s = bundle;
            }
            rVarZ1.f960j.e0();
            rVarZ1.f960j.clear();
        }
        rVarZ1.f968r = true;
        rVarZ1.f967q = true;
        if ((i6 != 108 && i6 != 0) || this.f913r == null || (rVarZ0 = z0(0, false)) == null) {
            return;
        }
        rVarZ0.f963m = false;
        V0(rVarZ0, null);
    }

    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        return k0(view, str, context, attributeSet);
    }

    @Override // androidx.appcompat.app.g
    public final androidx.appcompat.app.b p() {
        return new f();
    }

    void p0() {
        b1 b1Var = this.f925y;
        if (b1Var != null) {
            b1Var.c();
        }
    }

    @Override // androidx.appcompat.app.g
    public int q() {
        return this.V;
    }

    @Override // androidx.appcompat.app.g
    public MenuInflater s() {
        if (this.f909p == null) {
            C0();
            androidx.appcompat.app.a aVar = this.f907o;
            this.f909p = new androidx.appcompat.view.g(aVar != null ? aVar.j() : this.f901k);
        }
        return this.f909p;
    }

    r s0(Menu menu) {
        r[] rVarArr = this.M;
        int length = rVarArr != null ? rVarArr.length : 0;
        for (int i6 = 0; i6 < length; i6++) {
            r rVar = rVarArr[i6];
            if (rVar != null && rVar.f960j == menu) {
                return rVar;
            }
        }
        return null;
    }

    @Override // androidx.appcompat.app.g
    public androidx.appcompat.app.a u() {
        C0();
        return this.f907o;
    }

    final Context u0() {
        androidx.appcompat.app.a aVarU = u();
        Context contextJ = aVarU != null ? aVarU.j() : null;
        return contextJ == null ? this.f901k : contextJ;
    }

    @Override // androidx.appcompat.app.g
    public void w() {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.f901k);
        if (layoutInflaterFrom.getFactory() == null) {
            androidx.core.view.q.a(layoutInflaterFrom, this);
        } else {
            layoutInflaterFrom.getFactory2();
        }
    }

    @Override // androidx.appcompat.app.g
    public void x() {
        if (T0() == null || u().l()) {
            return;
        }
        G0(0);
    }

    t4.j y0(Configuration configuration) {
        return k.b(configuration);
    }

    @Override // androidx.appcompat.app.g
    public void z(Configuration configuration) {
        androidx.appcompat.app.a aVarU;
        if (this.G && this.A && (aVarU = u()) != null) {
            aVarU.m(configuration);
        }
        androidx.appcompat.widget.e.b().g(this.f901k);
        this.T = new Configuration(this.f901k.getResources().getConfiguration());
        X(false, false);
    }

    protected r z0(int i6, boolean z5) {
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
        androidx.appcompat.app.d dVarF1;
        this.f925y = null;
        this.f926z = true;
        this.V = -100;
        this.f908o0 = new a();
        this.f901k = context;
        this.f905n = eVar;
        this.f900j = obj;
        if (this.V == -100 && (obj instanceof Dialog) && (dVarF1 = f1()) != null) {
            this.V = dVarF1.getDelegate().q();
        }
        if (this.V == -100 && (num = (l1Var = f895w0).get(obj.getClass().getName())) != null) {
            this.V = num.intValue();
            l1Var.remove(obj.getClass().getName());
        }
        if (window != null) {
            Z(window);
        }
        androidx.appcompat.widget.e.h();
    }
}
