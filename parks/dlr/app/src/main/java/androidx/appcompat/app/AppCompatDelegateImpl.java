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

/* JADX INFO: loaded from: dlr-dex\classes.dex */
class AppCompatDelegateImpl extends androidx.appcompat.app.g implements androidx.appcompat.view.menu.f.a, LayoutInflater.Factory2 {

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    private static final l1<String, Integer> f898w0 = new l1<>();

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    private static final boolean f899x0 = false;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    private static final int[] f900y0 = {R.attr.windowBackground};

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    private static final boolean f901z0 = !"robolectric".equals(Build.FINGERPRINT);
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
    private p f902h0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final Object f903j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final Context f904k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    Window f905l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private n f906m;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    boolean f907m0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    final androidx.appcompat.app.e f908n;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    int f909n0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    androidx.appcompat.app.a f910o;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private final Runnable f911o0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    MenuInflater f912p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private boolean f913p0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private CharSequence f914q;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private Rect f915q0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private androidx.appcompat.widget.q f916r;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private Rect f917r0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private h f918s;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private androidx.appcompat.app.o f919s0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private s f920t;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private androidx.appcompat.app.q f921t0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    androidx.appcompat.view.b f922u;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private OnBackInvokedDispatcher f923u0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    ActionBarContextView f924v;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    private OnBackInvokedCallback f925v0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    PopupWindow f926w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    Runnable f927x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    b1 f928y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f929z;

    private class ListMenuDecorView extends ContentFrameLayout {
        public ListMenuDecorView(Context context) {
            super(context);
        }

        private boolean b(int i6, int i7) {
            return i6 < -5 || i7 < -5 || i6 > getWidth() + 5 || i7 > getHeight() + 5;
        }

        @Override // android.view.ViewGroup, android.view.View
        public boolean dispatchKeyEvent(KeyEvent keyEvent) {
            return AppCompatDelegateImpl.this.n0(keyEvent) || super.dispatchKeyEvent(keyEvent);
        }

        @Override // android.view.ViewGroup
        public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
            if (motionEvent.getAction() != 0 || !b((int) motionEvent.getX(), (int) motionEvent.getY())) {
                return super.onInterceptTouchEvent(motionEvent);
            }
            AppCompatDelegateImpl.this.h0(0);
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
            if ((appCompatDelegateImpl.f909n0 & 1) != 0) {
                appCompatDelegateImpl.o0(0);
            }
            AppCompatDelegateImpl appCompatDelegateImpl2 = AppCompatDelegateImpl.this;
            if ((appCompatDelegateImpl2.f909n0 & NotificationCompat.FLAG_BUBBLE) != 0) {
                appCompatDelegateImpl2.o0(108);
            }
            AppCompatDelegateImpl appCompatDelegateImpl3 = AppCompatDelegateImpl.this;
            appCompatDelegateImpl3.f907m0 = false;
            appCompatDelegateImpl3.f909n0 = 0;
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
            AppCompatDelegateImpl.this.m0();
        }
    }

    class d implements Runnable {

        class a extends d1 {
            a() {
            }

            @Override // androidx.core.view.c1
            public void onAnimationEnd(View view) {
                AppCompatDelegateImpl.this.f924v.setAlpha(1.0f);
                AppCompatDelegateImpl.this.f928y.g(null);
                AppCompatDelegateImpl.this.f928y = null;
            }

            @Override // androidx.core.view.d1, androidx.core.view.c1
            public void onAnimationStart(View view) {
                AppCompatDelegateImpl.this.f924v.setVisibility(0);
            }
        }

        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AppCompatDelegateImpl appCompatDelegateImpl = AppCompatDelegateImpl.this;
            appCompatDelegateImpl.f926w.showAtLocation(appCompatDelegateImpl.f924v, 55, 0, 0);
            AppCompatDelegateImpl.this.p0();
            if (!AppCompatDelegateImpl.this.a1()) {
                AppCompatDelegateImpl.this.f924v.setAlpha(1.0f);
                AppCompatDelegateImpl.this.f924v.setVisibility(0);
            } else {
                AppCompatDelegateImpl.this.f924v.setAlpha(0.0f);
                AppCompatDelegateImpl appCompatDelegateImpl2 = AppCompatDelegateImpl.this;
                appCompatDelegateImpl2.f928y = r0.e(appCompatDelegateImpl2.f924v).b(1.0f);
                AppCompatDelegateImpl.this.f928y.g(new a());
            }
        }
    }

    class e extends d1 {
        e() {
        }

        @Override // androidx.core.view.c1
        public void onAnimationEnd(View view) {
            AppCompatDelegateImpl.this.f924v.setAlpha(1.0f);
            AppCompatDelegateImpl.this.f928y.g(null);
            AppCompatDelegateImpl.this.f928y = null;
        }

        @Override // androidx.core.view.d1, androidx.core.view.c1
        public void onAnimationStart(View view) {
            AppCompatDelegateImpl.this.f924v.setVisibility(0);
            if (AppCompatDelegateImpl.this.f924v.getParent() instanceof View) {
                r0.k0((View) AppCompatDelegateImpl.this.f924v.getParent());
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
            AppCompatDelegateImpl.this.f0(fVar);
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
        private androidx.appcompat.view.b.a f939a;

        class a extends d1 {
            a() {
            }

            @Override // androidx.core.view.c1
            public void onAnimationEnd(View view) {
                AppCompatDelegateImpl.this.f924v.setVisibility(8);
                AppCompatDelegateImpl appCompatDelegateImpl = AppCompatDelegateImpl.this;
                PopupWindow popupWindow = appCompatDelegateImpl.f926w;
                if (popupWindow != null) {
                    popupWindow.dismiss();
                } else if (appCompatDelegateImpl.f924v.getParent() instanceof View) {
                    r0.k0((View) AppCompatDelegateImpl.this.f924v.getParent());
                }
                AppCompatDelegateImpl.this.f924v.k();
                AppCompatDelegateImpl.this.f928y.g(null);
                AppCompatDelegateImpl appCompatDelegateImpl2 = AppCompatDelegateImpl.this;
                appCompatDelegateImpl2.f928y = null;
                r0.k0(appCompatDelegateImpl2.B);
            }
        }

        public i(androidx.appcompat.view.b.a aVar) {
            this.f939a = aVar;
        }

        @Override // androidx.appcompat.view.b.a
        public boolean a(androidx.appcompat.view.b bVar, Menu menu) {
            return this.f939a.a(bVar, menu);
        }

        @Override // androidx.appcompat.view.b.a
        public boolean b(androidx.appcompat.view.b bVar, MenuItem menuItem) {
            return this.f939a.b(bVar, menuItem);
        }

        @Override // androidx.appcompat.view.b.a
        public boolean c(androidx.appcompat.view.b bVar, Menu menu) {
            r0.k0(AppCompatDelegateImpl.this.B);
            return this.f939a.c(bVar, menu);
        }

        @Override // androidx.appcompat.view.b.a
        public void d(androidx.appcompat.view.b bVar) {
            this.f939a.d(bVar);
            AppCompatDelegateImpl appCompatDelegateImpl = AppCompatDelegateImpl.this;
            if (appCompatDelegateImpl.f926w != null) {
                appCompatDelegateImpl.f905l.getDecorView().removeCallbacks(AppCompatDelegateImpl.this.f927x);
            }
            AppCompatDelegateImpl appCompatDelegateImpl2 = AppCompatDelegateImpl.this;
            if (appCompatDelegateImpl2.f924v != null) {
                appCompatDelegateImpl2.p0();
                AppCompatDelegateImpl appCompatDelegateImpl3 = AppCompatDelegateImpl.this;
                appCompatDelegateImpl3.f928y = r0.e(appCompatDelegateImpl3.f924v).b(0.0f);
                AppCompatDelegateImpl.this.f928y.g(new a());
            }
            AppCompatDelegateImpl appCompatDelegateImpl4 = AppCompatDelegateImpl.this;
            androidx.appcompat.app.e eVar = appCompatDelegateImpl4.f908n;
            if (eVar != null) {
                eVar.onSupportActionModeFinished(appCompatDelegateImpl4.f922u);
            }
            AppCompatDelegateImpl appCompatDelegateImpl5 = AppCompatDelegateImpl.this;
            appCompatDelegateImpl5.f922u = null;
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
        private g f942a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f943b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f944c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f945d;

        n(Window.Callback callback) {
            super(callback);
        }

        public boolean b(Window.Callback callback, KeyEvent keyEvent) {
            try {
                this.f944c = true;
                return callback.dispatchKeyEvent(keyEvent);
            } finally {
                this.f944c = false;
            }
        }

        public void c(Window.Callback callback) {
            try {
                this.f943b = true;
                callback.onContentChanged();
            } finally {
                this.f943b = false;
            }
        }

        public void d(Window.Callback callback, int i6, Menu menu) {
            try {
                this.f945d = true;
                callback.onPanelClosed(i6, menu);
            } finally {
                this.f945d = false;
            }
        }

        @Override // androidx.appcompat.view.WindowCallbackWrapper, android.view.Window.Callback
        public boolean dispatchKeyEvent(KeyEvent keyEvent) {
            if (this.f944c) {
                return a().dispatchKeyEvent(keyEvent);
            }
            return AppCompatDelegateImpl.this.n0(keyEvent) || super.dispatchKeyEvent(keyEvent);
        }

        @Override // androidx.appcompat.view.WindowCallbackWrapper, android.view.Window.Callback
        public boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
            return super.dispatchKeyShortcutEvent(keyEvent) || AppCompatDelegateImpl.this.M0(keyEvent.getKeyCode(), keyEvent);
        }

        void e(g gVar) {
            this.f942a = gVar;
        }

        final ActionMode f(ActionMode.Callback callback) {
            androidx.appcompat.view.f.a aVar = new androidx.appcompat.view.f.a(AppCompatDelegateImpl.this.f904k, callback);
            androidx.appcompat.view.b bVarV = AppCompatDelegateImpl.this.V(aVar);
            if (bVarV != null) {
                return aVar.e(bVarV);
            }
            return null;
        }

        @Override // androidx.appcompat.view.WindowCallbackWrapper, android.view.Window.Callback
        public void onContentChanged() {
            if (this.f943b) {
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
            g gVar = this.f942a;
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
            if (this.f945d) {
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
            g gVar = this.f942a;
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
            if (rVarZ0 == null || (fVar = rVarZ0.f963j) == null) {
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
        private final PowerManager f947c;

        o(Context context) {
            super();
            this.f947c = (PowerManager) context.getApplicationContext().getSystemService("power");
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.p
        IntentFilter b() {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.os.action.POWER_SAVE_MODE_CHANGED");
            return intentFilter;
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.p
        public int c() {
            return j.a(this.f947c) ? 2 : 1;
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.p
        public void d() {
            AppCompatDelegateImpl.this.g();
        }
    }

    abstract class p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private BroadcastReceiver f949a;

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
            BroadcastReceiver broadcastReceiver = this.f949a;
            if (broadcastReceiver != null) {
                try {
                    AppCompatDelegateImpl.this.f904k.unregisterReceiver(broadcastReceiver);
                } catch (IllegalArgumentException unused) {
                }
                this.f949a = null;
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
            if (this.f949a == null) {
                this.f949a = new a();
            }
            AppCompatDelegateImpl.this.f904k.registerReceiver(this.f949a, intentFilterB);
        }
    }

    private class q extends p {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final y f952c;

        q(y yVar) {
            super();
            this.f952c = yVar;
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
            return this.f952c.d() ? 2 : 1;
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.p
        public void d() {
            AppCompatDelegateImpl.this.g();
        }
    }

    protected static final class r {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f954a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f955b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f956c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f957d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f958e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f959f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        ViewGroup f960g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        View f961h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        View f962i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        androidx.appcompat.view.menu.f f963j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        androidx.appcompat.view.menu.d f964k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        Context f965l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        boolean f966m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        boolean f967n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        boolean f968o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public boolean f969p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        boolean f970q = false;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        boolean f971r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        Bundle f972s;

        r(int i6) {
            this.f954a = i6;
        }

        androidx.appcompat.view.menu.l a(androidx.appcompat.view.menu.k.a aVar) {
            if (this.f963j == null) {
                return null;
            }
            if (this.f964k == null) {
                androidx.appcompat.view.menu.d dVar = new androidx.appcompat.view.menu.d(this.f965l, i.g.f12254j);
                this.f964k = dVar;
                dVar.h(aVar);
                this.f963j.b(this.f964k);
            }
            return this.f964k.j(this.f960g);
        }

        public boolean b() {
            if (this.f961h == null) {
                return false;
            }
            return this.f962i != null || this.f964k.a().getCount() > 0;
        }

        void c(androidx.appcompat.view.menu.f fVar) {
            androidx.appcompat.view.menu.d dVar;
            androidx.appcompat.view.menu.f fVar2 = this.f963j;
            if (fVar == fVar2) {
                return;
            }
            if (fVar2 != null) {
                fVar2.P(this.f964k);
            }
            this.f963j = fVar;
            if (fVar == null || (dVar = this.f964k) == null) {
                return;
            }
            fVar.b(dVar);
        }

        void d(Context context) {
            TypedValue typedValue = new TypedValue();
            Resources.Theme themeNewTheme = context.getResources().newTheme();
            themeNewTheme.setTo(context.getTheme());
            themeNewTheme.resolveAttribute(i.a.f12147a, typedValue, true);
            int i6 = typedValue.resourceId;
            if (i6 != 0) {
                themeNewTheme.applyStyle(i6, true);
            }
            themeNewTheme.resolveAttribute(i.a.H, typedValue, true);
            int i7 = typedValue.resourceId;
            if (i7 != 0) {
                themeNewTheme.applyStyle(i7, true);
            } else {
                themeNewTheme.applyStyle(i.i.f12282e, true);
            }
            androidx.appcompat.view.d dVar = new androidx.appcompat.view.d(context, 0);
            dVar.getTheme().setTo(themeNewTheme);
            this.f965l = dVar;
            TypedArray typedArrayObtainStyledAttributes = dVar.obtainStyledAttributes(i.j.f12407y0);
            this.f955b = typedArrayObtainStyledAttributes.getResourceId(i.j.B0, 0);
            this.f959f = typedArrayObtainStyledAttributes.getResourceId(i.j.A0, 0);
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
                    AppCompatDelegateImpl.this.i0(rVarS0, z5);
                } else {
                    AppCompatDelegateImpl.this.e0(rVarS0.f954a, rVarS0, fVarD);
                    AppCompatDelegateImpl.this.i0(rVarS0, true);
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
        if (this.G && this.f910o == null) {
            Object obj = this.f903j;
            if (obj instanceof Activity) {
                this.f910o = new z((Activity) this.f903j, this.H);
            } else if (obj instanceof Dialog) {
                this.f910o = new z((Dialog) this.f903j);
            }
            androidx.appcompat.app.a aVar = this.f910o;
            if (aVar != null) {
                aVar.r(this.f913p0);
            }
        }
    }

    private boolean D0(r rVar) {
        View view = rVar.f962i;
        if (view != null) {
            rVar.f961h = view;
            return true;
        }
        if (rVar.f963j == null) {
            return false;
        }
        if (this.f920t == null) {
            this.f920t = new s();
        }
        View view2 = (View) rVar.a(this.f920t);
        rVar.f961h = view2;
        return view2 != null;
    }

    private boolean E0(r rVar) {
        rVar.d(u0());
        rVar.f960g = new ListMenuDecorView(rVar.f965l);
        rVar.f956c = 81;
        return true;
    }

    private boolean F0(r rVar) {
        Resources.Theme themeNewTheme;
        Context context = this.f904k;
        int i6 = rVar.f954a;
        if ((i6 == 0 || i6 == 108) && this.f916r != null) {
            TypedValue typedValue = new TypedValue();
            Resources.Theme theme = context.getTheme();
            theme.resolveAttribute(i.a.f12152f, typedValue, true);
            if (typedValue.resourceId != 0) {
                themeNewTheme = context.getResources().newTheme();
                themeNewTheme.setTo(theme);
                themeNewTheme.applyStyle(typedValue.resourceId, true);
                themeNewTheme.resolveAttribute(i.a.f12153g, typedValue, true);
            } else {
                theme.resolveAttribute(i.a.f12153g, typedValue, true);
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
        this.f909n0 = (1 << i6) | this.f909n0;
        if (this.f907m0) {
            return;
        }
        r0.f0(this.f905l.getDecorView(), this.f911o0);
        this.f907m0 = true;
    }

    private boolean L0(int i6, KeyEvent keyEvent) {
        if (keyEvent.getRepeatCount() != 0) {
            return false;
        }
        r rVarZ0 = z0(i6, true);
        if (rVarZ0.f968o) {
            return false;
        }
        return V0(rVarZ0, keyEvent);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0062  */
    private boolean O0(int i6, KeyEvent keyEvent) {
        boolean zV0;
        AudioManager audioManager;
        androidx.appcompat.widget.q qVar;
        if (this.f922u != null) {
            return false;
        }
        boolean zD = true;
        r rVarZ0 = z0(i6, true);
        if (i6 != 0 || (qVar = this.f916r) == null || !qVar.a() || ViewConfiguration.get(this.f904k).hasPermanentMenuKey()) {
            boolean z5 = rVarZ0.f968o;
            if (z5 || rVarZ0.f967n) {
                i0(rVarZ0, true);
                zD = z5;
            } else if (rVarZ0.f966m) {
                if (rVarZ0.f971r) {
                    rVarZ0.f966m = false;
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
        } else if (this.f916r.c()) {
            zD = this.f916r.d();
        } else if (this.S || !V0(rVarZ0, keyEvent)) {
            zD = false;
        } else {
            zD = this.f916r.b();
        }
        if (zD && (audioManager = (AudioManager) this.f904k.getApplicationContext().getSystemService("audio")) != null) {
            audioManager.playSoundEffect(0);
        }
        return zD;
    }

    /* JADX WARN: Code duplicated, block: B:64:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:70:? A[RETURN, SYNTHETIC] */
    private void S0(r rVar, KeyEvent keyEvent) {
        int i6;
        ViewGroup.LayoutParams layoutParams;
        if (rVar.f968o || this.S) {
            return;
        }
        if (rVar.f954a == 0 && (this.f904k.getResources().getConfiguration().screenLayout & 15) == 4) {
            return;
        }
        Window.Callback callbackB0 = B0();
        if (callbackB0 != null && !callbackB0.onMenuOpened(rVar.f954a, rVar.f963j)) {
            i0(rVar, true);
            return;
        }
        WindowManager windowManager = (WindowManager) this.f904k.getSystemService("window");
        if (windowManager != null && V0(rVar, keyEvent)) {
            ViewGroup viewGroup = rVar.f960g;
            if (viewGroup != null && !rVar.f970q) {
                View view = rVar.f962i;
                if (view != null && (layoutParams = view.getLayoutParams()) != null && layoutParams.width == -1) {
                    i6 = -1;
                }
                rVar.f967n = false;
                WindowManager.LayoutParams layoutParams2 = new WindowManager.LayoutParams(i6, -2, rVar.f957d, rVar.f958e, 1002, 8519680, -3);
                layoutParams2.gravity = rVar.f956c;
                layoutParams2.windowAnimations = rVar.f959f;
                windowManager.addView(rVar.f960g, layoutParams2);
                rVar.f968o = true;
                if (rVar.f954a == 0) {
                    i1();
                }
            }
            if (viewGroup == null) {
                if (!E0(rVar) || rVar.f960g == null) {
                    return;
                }
            } else if (rVar.f970q && viewGroup.getChildCount() > 0) {
                rVar.f960g.removeAllViews();
            }
            if (!D0(rVar) || !rVar.b()) {
                rVar.f970q = true;
                return;
            }
            ViewGroup.LayoutParams layoutParams3 = rVar.f961h.getLayoutParams();
            if (layoutParams3 == null) {
                layoutParams3 = new ViewGroup.LayoutParams(-2, -2);
            }
            rVar.f960g.setBackgroundResource(rVar.f955b);
            ViewParent parent = rVar.f961h.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(rVar.f961h);
            }
            rVar.f960g.addView(rVar.f961h, layoutParams3);
            if (!rVar.f961h.hasFocus()) {
                rVar.f961h.requestFocus();
            }
            i6 = -2;
            rVar.f967n = false;
            WindowManager.LayoutParams layoutParams4 = new WindowManager.LayoutParams(i6, -2, rVar.f957d, rVar.f958e, 1002, 8519680, -3);
            layoutParams4.gravity = rVar.f956c;
            layoutParams4.windowAnimations = rVar.f959f;
            windowManager.addView(rVar.f960g, layoutParams4);
            rVar.f968o = true;
            if (rVar.f954a == 0) {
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
        if ((rVar.f966m || V0(rVar, keyEvent)) && (fVar = rVar.f963j) != null) {
            zPerformShortcut = fVar.performShortcut(i6, keyEvent, i7);
        }
        if (zPerformShortcut && (i7 & 1) == 0 && this.f916r == null) {
            i0(rVar, true);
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
        if (rVar.f966m) {
            return true;
        }
        r rVar2 = this.N;
        if (rVar2 != null && rVar2 != rVar) {
            i0(rVar2, false);
        }
        Window.Callback callbackB0 = B0();
        if (callbackB0 != null) {
            rVar.f962i = callbackB0.onCreatePanelView(rVar.f954a);
        }
        int i6 = rVar.f954a;
        boolean z5 = i6 == 0 || i6 == 108;
        if (z5 && (qVar3 = this.f916r) != null) {
            qVar3.f();
        }
        if (rVar.f962i == null && (!z5 || !(T0() instanceof w))) {
            androidx.appcompat.view.menu.f fVar = rVar.f963j;
            if (fVar == null || rVar.f971r) {
                if (fVar == null && (!F0(rVar) || rVar.f963j == null)) {
                    return false;
                }
                if (z5 && this.f916r != null) {
                    if (this.f918s == null) {
                        this.f918s = new h();
                    }
                    this.f916r.e(rVar.f963j, this.f918s);
                }
                rVar.f963j.e0();
                if (!callbackB0.onCreatePanelMenu(rVar.f954a, rVar.f963j)) {
                    rVar.c(null);
                    if (z5 && (qVar = this.f916r) != null) {
                        qVar.e(null, this.f918s);
                    }
                    return false;
                }
                rVar.f971r = false;
            }
            rVar.f963j.e0();
            Bundle bundle = rVar.f972s;
            if (bundle != null) {
                rVar.f963j.Q(bundle);
                rVar.f972s = null;
            }
            if (!callbackB0.onPreparePanel(0, rVar.f962i, rVar.f963j)) {
                if (z5 && (qVar2 = this.f916r) != null) {
                    qVar2.e(null, this.f918s);
                }
                rVar.f963j.d0();
                return false;
            }
            boolean z6 = KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1;
            rVar.f969p = z6;
            rVar.f963j.setQwertyMode(z6);
            rVar.f963j.d0();
        }
        rVar.f966m = true;
        rVar.f967n = false;
        this.N = rVar;
        return true;
    }

    private void W0(boolean z5) {
        androidx.appcompat.widget.q qVar = this.f916r;
        if (qVar == null || !qVar.a() || (ViewConfiguration.get(this.f904k).hasPermanentMenuKey() && !this.f916r.g())) {
            r rVarZ0 = z0(0, true);
            rVarZ0.f970q = true;
            i0(rVarZ0, false);
            S0(rVarZ0, null);
            return;
        }
        Window.Callback callbackB0 = B0();
        if (this.f916r.c() && z5) {
            this.f916r.d();
            if (this.S) {
                return;
            }
            callbackB0.onPanelClosed(108, z0(0, true).f963j);
            return;
        }
        if (callbackB0 == null || this.S) {
            return;
        }
        if (this.f907m0 && (this.f909n0 & 1) != 0) {
            this.f905l.getDecorView().removeCallbacks(this.f911o0);
            this.f911o0.run();
        }
        r rVarZ1 = z0(0, true);
        androidx.appcompat.view.menu.f fVar = rVarZ1.f963j;
        if (fVar == null || rVarZ1.f971r || !callbackB0.onPreparePanel(0, rVarZ1.f962i, fVar)) {
            return;
        }
        callbackB0.onMenuOpened(108, rVarZ1.f963j);
        this.f916r.b();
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

    private boolean Y(boolean z5) {
        return Z(z5, true);
    }

    private boolean Z(boolean z5, boolean z6) {
        if (this.S) {
            return false;
        }
        int iD0 = d0();
        int iI0 = I0(this.f904k, iD0);
        t4.j jVarC0 = Build.VERSION.SDK_INT < 33 ? c0(this.f904k) : null;
        if (!z6 && jVarC0 != null) {
            jVarC0 = y0(this.f904k.getResources().getConfiguration());
        }
        boolean zH1 = h1(iI0, jVarC0, z5);
        if (iD0 == 0) {
            x0(this.f904k).e();
        } else {
            p pVar = this.Z;
            if (pVar != null) {
                pVar.a();
            }
        }
        if (iD0 == 3) {
            w0(this.f904k).e();
            return zH1;
        }
        p pVar2 = this.f902h0;
        if (pVar2 != null) {
            pVar2.a();
        }
        return zH1;
    }

    private void a0() {
        ContentFrameLayout contentFrameLayout = (ContentFrameLayout) this.B.findViewById(R.id.content);
        View decorView = this.f905l.getDecorView();
        contentFrameLayout.a(decorView.getPaddingLeft(), decorView.getPaddingTop(), decorView.getPaddingRight(), decorView.getPaddingBottom());
        TypedArray typedArrayObtainStyledAttributes = this.f904k.obtainStyledAttributes(i.j.f12407y0);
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

    private void b0(Window window) {
        if (this.f905l != null) {
            throw new IllegalStateException("AppCompat has already installed itself into the Window");
        }
        Window.Callback callback = window.getCallback();
        if (callback instanceof n) {
            throw new IllegalStateException("AppCompat has already installed itself into the Window");
        }
        n nVar = new n(callback);
        this.f906m = nVar;
        window.setCallback(nVar);
        h0 h0VarU = h0.u(this.f904k, null, f900y0);
        Drawable drawableH = h0VarU.h(0);
        if (drawableH != null) {
            window.setBackgroundDrawable(drawableH);
        }
        h0VarU.x();
        this.f905l = window;
        if (Build.VERSION.SDK_INT < 33 || this.f923u0 != null) {
            return;
        }
        R(null);
    }

    private boolean b1(ViewParent viewParent) {
        if (viewParent == null) {
            return false;
        }
        View decorView = this.f905l.getDecorView();
        while (viewParent != null) {
            if (viewParent == decorView || !(viewParent instanceof View) || ((View) viewParent).isAttachedToWindow()) {
                return false;
            }
            viewParent = viewParent.getParent();
        }
        return true;
    }

    private int d0() {
        int i6 = this.V;
        return i6 != -100 ? i6 : androidx.appcompat.app.g.r();
    }

    private void e1() {
        if (this.A) {
            throw new AndroidRuntimeException("Window feature must be requested before adding content");
        }
    }

    private androidx.appcompat.app.d f1() {
        for (Object baseContext = this.f904k; baseContext != null; baseContext = ((ContextWrapper) baseContext).getBaseContext()) {
            if (baseContext instanceof androidx.appcompat.app.d) {
                return (androidx.appcompat.app.d) baseContext;
            }
            if (!(baseContext instanceof ContextWrapper)) {
                break;
            }
        }
        return null;
    }

    private void g0() {
        p pVar = this.Z;
        if (pVar != null) {
            pVar.a();
        }
        p pVar2 = this.f902h0;
        if (pVar2 != null) {
            pVar2.a();
        }
    }

    private void g1(Configuration configuration) {
        e0 e0Var = (Activity) this.f903j;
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
        Configuration configurationJ0 = j0(this.f904k, i6, jVar, null, false);
        int iV0 = v0(this.f904k);
        Configuration configuration = this.T;
        if (configuration == null) {
            configuration = this.f904k.getResources().getConfiguration();
        }
        int i7 = configuration.uiMode & 48;
        int i8 = configurationJ0.uiMode & 48;
        t4.j jVarY0 = y0(configuration);
        t4.j jVarY1 = jVar == null ? null : y0(configurationJ0);
        int i9 = i7 != i8 ? 512 : 0;
        if (jVarY1 != null && !jVarY0.equals(jVarY1)) {
            i9 |= 8196;
        }
        boolean z7 = true;
        if (((~iV0) & i9) != 0 && z5 && this.Q && (f901z0 || this.R)) {
            Object obj = this.f903j;
            if (!(obj instanceof Activity) || ((Activity) obj).isChild()) {
                z6 = false;
            } else {
                if (Build.VERSION.SDK_INT >= 31 && (i9 & 8192) != 0) {
                    ((Activity) this.f903j).getWindow().getDecorView().setLayoutDirection(configurationJ0.getLayoutDirection());
                }
                ActivityCompat.recreate((Activity) this.f903j);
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
            Object obj2 = this.f903j;
            if (obj2 instanceof androidx.appcompat.app.d) {
                if ((i9 & 512) != 0) {
                    ((androidx.appcompat.app.d) obj2).onNightModeChanged(i6);
                }
                if ((i9 & 4) != 0) {
                    ((androidx.appcompat.app.d) this.f903j).onLocalesChanged(jVar);
                }
            }
        }
        if (jVarY1 != null) {
            Z0(y0(this.f904k.getResources().getConfiguration()));
        }
        return z7;
    }

    private Configuration j0(Context context, int i6, t4.j jVar, Configuration configuration, boolean z5) {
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

    private void j1(int i6, t4.j jVar, boolean z5, Configuration configuration) {
        Resources resources = this.f904k.getResources();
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
            this.f904k.setTheme(i7);
            this.f904k.getTheme().applyStyle(this.W, true);
        }
        if (z5 && (this.f903j instanceof Activity)) {
            g1(configuration2);
        }
    }

    private ViewGroup k0() {
        ViewGroup viewGroup;
        TypedArray typedArrayObtainStyledAttributes = this.f904k.obtainStyledAttributes(i.j.f12407y0);
        if (!typedArrayObtainStyledAttributes.hasValue(i.j.D0)) {
            typedArrayObtainStyledAttributes.recycle();
            throw new IllegalStateException("You need to use a Theme.AppCompat theme (or descendant) with this activity.");
        }
        if (typedArrayObtainStyledAttributes.getBoolean(i.j.M0, false)) {
            L(1);
        } else if (typedArrayObtainStyledAttributes.getBoolean(i.j.D0, false)) {
            L(108);
        }
        if (typedArrayObtainStyledAttributes.getBoolean(i.j.E0, false)) {
            L(109);
        }
        if (typedArrayObtainStyledAttributes.getBoolean(i.j.F0, false)) {
            L(10);
        }
        this.J = typedArrayObtainStyledAttributes.getBoolean(i.j.f12412z0, false);
        typedArrayObtainStyledAttributes.recycle();
        r0();
        this.f905l.getDecorView();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.f904k);
        if (this.K) {
            viewGroup = this.I ? (ViewGroup) layoutInflaterFrom.inflate(i.g.f12259o, (ViewGroup) null) : (ViewGroup) layoutInflaterFrom.inflate(i.g.f12258n, (ViewGroup) null);
        } else if (this.J) {
            viewGroup = (ViewGroup) layoutInflaterFrom.inflate(i.g.f12250f, (ViewGroup) null);
            this.H = false;
            this.G = false;
        } else if (this.G) {
            TypedValue typedValue = new TypedValue();
            this.f904k.getTheme().resolveAttribute(i.a.f12152f, typedValue, true);
            viewGroup = (ViewGroup) LayoutInflater.from(typedValue.resourceId != 0 ? new androidx.appcompat.view.d(this.f904k, typedValue.resourceId) : this.f904k).inflate(i.g.f12260p, (ViewGroup) null);
            androidx.appcompat.widget.q qVar = (androidx.appcompat.widget.q) viewGroup.findViewById(i.f.f12234p);
            this.f916r = qVar;
            qVar.setWindowCallback(B0());
            if (this.H) {
                this.f916r.h(109);
            }
            if (this.E) {
                this.f916r.h(2);
            }
            if (this.F) {
                this.f916r.h(5);
            }
        } else {
            viewGroup = null;
        }
        if (viewGroup == null) {
            throw new IllegalArgumentException("AppCompat does not support the current theme features: { windowActionBar: " + this.G + ", windowActionBarOverlay: " + this.H + ", android:windowIsFloating: " + this.J + ", windowActionModeOverlay: " + this.I + ", windowNoTitle: " + this.K + " }");
        }
        r0.A0(viewGroup, new b());
        if (this.f916r == null) {
            this.C = (TextView) viewGroup.findViewById(i.f.L);
        }
        o0.c(viewGroup);
        ContentFrameLayout contentFrameLayout = (ContentFrameLayout) viewGroup.findViewById(i.f.f12220b);
        ViewGroup viewGroup2 = (ViewGroup) this.f905l.findViewById(R.id.content);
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
        this.f905l.setContentView(viewGroup);
        contentFrameLayout.setAttachListener(new c());
        return viewGroup;
    }

    private void l1(View view) {
        view.setBackgroundColor((r0.N(view) & 8192) != 0 ? androidx.core.content.a.getColor(this.f904k, i.c.f12175b) : androidx.core.content.a.getColor(this.f904k, i.c.f12174a));
    }

    private void q0() {
        if (this.A) {
            return;
        }
        this.B = k0();
        CharSequence charSequenceA0 = A0();
        if (!TextUtils.isEmpty(charSequenceA0)) {
            androidx.appcompat.widget.q qVar = this.f916r;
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
        a0();
        R0(this.B);
        this.A = true;
        r rVarZ0 = z0(0, false);
        if (this.S) {
            return;
        }
        if (rVarZ0 == null || rVarZ0.f963j == null) {
            G0(108);
        }
    }

    private void r0() {
        if (this.f905l == null) {
            Object obj = this.f903j;
            if (obj instanceof Activity) {
                b0(((Activity) obj).getWindow());
            }
        }
        if (this.f905l == null) {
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
        if (!this.Y && (this.f903j instanceof Activity)) {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null) {
                return 0;
            }
            try {
                ActivityInfo activityInfo = packageManager.getActivityInfo(new ComponentName(context, this.f903j.getClass()), 269221888);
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
        if (this.f902h0 == null) {
            this.f902h0 = new o(context);
        }
        return this.f902h0;
    }

    private p x0(Context context) {
        if (this.Z == null) {
            this.Z = new q(y.a(context));
        }
        return this.Z;
    }

    final CharSequence A0() {
        Object obj = this.f903j;
        return obj instanceof Activity ? ((Activity) obj).getTitle() : this.f914q;
    }

    @Override // androidx.appcompat.app.g
    public void B(Configuration configuration) {
        androidx.appcompat.app.a aVarX;
        if (this.G && this.A && (aVarX = x()) != null) {
            aVarX.m(configuration);
        }
        androidx.appcompat.widget.e.b().g(this.f904k);
        this.T = new Configuration(this.f904k.getResources().getConfiguration());
        Z(false, false);
    }

    final Window.Callback B0() {
        return this.f905l.getCallback();
    }

    @Override // androidx.appcompat.app.g
    public void C(Bundle bundle) {
        String parentActivityName;
        this.Q = true;
        Y(false);
        r0();
        Object obj = this.f903j;
        if (obj instanceof Activity) {
            try {
                parentActivityName = NavUtils.getParentActivityName((Activity) obj);
            } catch (IllegalArgumentException unused) {
                parentActivityName = null;
            }
            if (parentActivityName != null) {
                androidx.appcompat.app.a aVarT0 = T0();
                if (aVarT0 == null) {
                    this.f913p0 = true;
                } else {
                    aVarT0.r(true);
                }
            }
            androidx.appcompat.app.g.e(this);
        }
        this.T = new Configuration(this.f904k.getResources().getConfiguration());
        this.R = true;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0045  */
    @Override // androidx.appcompat.app.g
    public void D() {
        if (this.f903j instanceof Activity) {
            androidx.appcompat.app.g.J(this);
        }
        if (this.f907m0) {
            this.f905l.getDecorView().removeCallbacks(this.f911o0);
        }
        this.S = true;
        if (this.V != -100) {
            Object obj = this.f903j;
            if ((obj instanceof Activity) && ((Activity) obj).isChangingConfigurations()) {
                f898w0.put(this.f903j.getClass().getName(), Integer.valueOf(this.V));
            } else {
                f898w0.remove(this.f903j.getClass().getName());
            }
        } else {
            f898w0.remove(this.f903j.getClass().getName());
        }
        androidx.appcompat.app.a aVar = this.f910o;
        if (aVar != null) {
            aVar.n();
        }
        g0();
    }

    @Override // androidx.appcompat.app.g
    public void E(Bundle bundle) {
        q0();
    }

    @Override // androidx.appcompat.app.g
    public void F() {
        androidx.appcompat.app.a aVarX = x();
        if (aVarX != null) {
            aVarX.w(true);
        }
    }

    @Override // androidx.appcompat.app.g
    public void G(Bundle bundle) {
    }

    @Override // androidx.appcompat.app.g
    public void H() {
        Z(true, false);
    }

    public boolean H0() {
        return this.f929z;
    }

    @Override // androidx.appcompat.app.g
    public void I() {
        androidx.appcompat.app.a aVarX = x();
        if (aVarX != null) {
            aVarX.w(false);
        }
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

    boolean J0() {
        boolean z5 = this.O;
        this.O = false;
        r rVarZ0 = z0(0, false);
        if (rVarZ0 != null && rVarZ0.f968o) {
            if (!z5) {
                i0(rVarZ0, true);
            }
            return true;
        }
        androidx.appcompat.view.b bVar = this.f922u;
        if (bVar != null) {
            bVar.c();
            return true;
        }
        androidx.appcompat.app.a aVarX = x();
        return aVarX != null && aVarX.g();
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
    public boolean L(int i6) {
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
            return this.f905l.requestFeature(iX0);
        }
        e1();
        this.H = true;
        return true;
    }

    @Override // androidx.appcompat.app.g
    public void M(int i6) {
        q0();
        ViewGroup viewGroup = (ViewGroup) this.B.findViewById(R.id.content);
        viewGroup.removeAllViews();
        LayoutInflater.from(this.f904k).inflate(i6, viewGroup);
        this.f906m.c(this.f905l.getCallback());
    }

    boolean M0(int i6, KeyEvent keyEvent) {
        androidx.appcompat.app.a aVarX = x();
        if (aVarX != null && aVarX.o(i6, keyEvent)) {
            return true;
        }
        r rVar = this.N;
        if (rVar != null && U0(rVar, keyEvent.getKeyCode(), keyEvent, 1)) {
            r rVar2 = this.N;
            if (rVar2 != null) {
                rVar2.f967n = true;
            }
            return true;
        }
        if (this.N == null) {
            r rVarZ0 = z0(0, true);
            V0(rVarZ0, keyEvent);
            boolean zU0 = U0(rVarZ0, keyEvent.getKeyCode(), keyEvent, 1);
            rVarZ0.f966m = false;
            if (zU0) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.appcompat.app.g
    public void N(View view) {
        q0();
        ViewGroup viewGroup = (ViewGroup) this.B.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view);
        this.f906m.c(this.f905l.getCallback());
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
    public void O(View view, ViewGroup.LayoutParams layoutParams) {
        q0();
        ViewGroup viewGroup = (ViewGroup) this.B.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view, layoutParams);
        this.f906m.c(this.f905l.getCallback());
    }

    void P0(int i6) {
        androidx.appcompat.app.a aVarX;
        if (i6 != 108 || (aVarX = x()) == null) {
            return;
        }
        aVarX.h(true);
    }

    @Override // androidx.appcompat.app.g
    public void Q(int i6) {
        if (this.V != i6) {
            this.V = i6;
            if (this.Q) {
                g();
            }
        }
    }

    void Q0(int i6) {
        if (i6 == 108) {
            androidx.appcompat.app.a aVarX = x();
            if (aVarX != null) {
                aVarX.h(false);
                return;
            }
            return;
        }
        if (i6 == 0) {
            r rVarZ0 = z0(i6, true);
            if (rVarZ0.f968o) {
                i0(rVarZ0, false);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x002c  */
    @Override // androidx.appcompat.app.g
    public void R(OnBackInvokedDispatcher onBackInvokedDispatcher) {
        OnBackInvokedCallback onBackInvokedCallback;
        super.R(onBackInvokedDispatcher);
        OnBackInvokedDispatcher onBackInvokedDispatcher2 = this.f923u0;
        if (onBackInvokedDispatcher2 != null && (onBackInvokedCallback = this.f925v0) != null) {
            m.c(onBackInvokedDispatcher2, onBackInvokedCallback);
            this.f925v0 = null;
        }
        if (onBackInvokedDispatcher == null) {
            Object obj = this.f903j;
            if (!(obj instanceof Activity) || ((Activity) obj).getWindow() == null) {
                this.f923u0 = onBackInvokedDispatcher;
            } else {
                this.f923u0 = m.a((Activity) this.f903j);
            }
        } else {
            this.f923u0 = onBackInvokedDispatcher;
        }
        i1();
    }

    void R0(ViewGroup viewGroup) {
    }

    @Override // androidx.appcompat.app.g
    public void S(Toolbar toolbar) {
        if (this.f903j instanceof Activity) {
            androidx.appcompat.app.a aVarX = x();
            if (aVarX instanceof z) {
                throw new IllegalStateException("This Activity already has an action bar supplied by the window decor. Do not request Window.FEATURE_SUPPORT_ACTION_BAR and set windowActionBar to false in your theme to use a Toolbar instead.");
            }
            this.f912p = null;
            if (aVarX != null) {
                aVarX.n();
            }
            this.f910o = null;
            if (toolbar != null) {
                w wVar = new w(toolbar, A0(), this.f906m);
                this.f910o = wVar;
                this.f906m.e(wVar.f1034c);
                toolbar.setBackInvokedCallbackEnabled(true);
            } else {
                this.f906m.e(null);
            }
            z();
        }
    }

    @Override // androidx.appcompat.app.g
    public void T(int i6) {
        this.W = i6;
    }

    final androidx.appcompat.app.a T0() {
        return this.f910o;
    }

    @Override // androidx.appcompat.app.g
    public final void U(CharSequence charSequence) {
        this.f914q = charSequence;
        androidx.appcompat.widget.q qVar = this.f916r;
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
    public androidx.appcompat.view.b V(androidx.appcompat.view.b.a aVar) {
        androidx.appcompat.app.e eVar;
        if (aVar == null) {
            throw new IllegalArgumentException("ActionMode callback can not be null.");
        }
        androidx.appcompat.view.b bVar = this.f922u;
        if (bVar != null) {
            bVar.c();
        }
        i iVar = new i(aVar);
        androidx.appcompat.app.a aVarX = x();
        if (aVarX != null) {
            androidx.appcompat.view.b bVarY = aVarX.y(iVar);
            this.f922u = bVarY;
            if (bVarY != null && (eVar = this.f908n) != null) {
                eVar.onSupportActionModeStarted(bVarY);
            }
        }
        if (this.f922u == null) {
            this.f922u = d1(iVar);
        }
        i1();
        return this.f922u;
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
        return callbackB0.onMenuItemSelected(rVarS0.f954a, menuItem);
    }

    final boolean a1() {
        ViewGroup viewGroup;
        return this.A && (viewGroup = this.B) != null && viewGroup.isLaidOut();
    }

    @Override // androidx.appcompat.view.menu.f.a
    public void b(androidx.appcompat.view.menu.f fVar) {
        W0(true);
    }

    t4.j c0(Context context) {
        t4.j jVarW;
        if (Build.VERSION.SDK_INT >= 33 || (jVarW = androidx.appcompat.app.g.w()) == null) {
            return null;
        }
        t4.j jVarY0 = y0(context.getApplicationContext().getResources().getConfiguration());
        t4.j jVarB = androidx.appcompat.app.r.b(jVarW, jVarY0);
        return jVarB.f() ? jVarY0 : jVarB;
    }

    boolean c1() {
        if (this.f923u0 == null) {
            return false;
        }
        r rVarZ0 = z0(0, false);
        return (rVarZ0 != null && rVarZ0.f968o) || this.f922u != null;
    }

    androidx.appcompat.view.b d1(androidx.appcompat.view.b.a aVar) {
        androidx.appcompat.view.b bVarOnWindowStartingSupportActionMode;
        Context dVar;
        androidx.appcompat.app.e eVar;
        p0();
        androidx.appcompat.view.b bVar = this.f922u;
        if (bVar != null) {
            bVar.c();
        }
        if (!(aVar instanceof i)) {
            aVar = new i(aVar);
        }
        androidx.appcompat.app.e eVar2 = this.f908n;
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
            this.f922u = bVarOnWindowStartingSupportActionMode;
        } else {
            if (this.f924v == null) {
                if (this.J) {
                    TypedValue typedValue = new TypedValue();
                    Resources.Theme theme = this.f904k.getTheme();
                    theme.resolveAttribute(i.a.f12152f, typedValue, true);
                    if (typedValue.resourceId != 0) {
                        Resources.Theme themeNewTheme = this.f904k.getResources().newTheme();
                        themeNewTheme.setTo(theme);
                        themeNewTheme.applyStyle(typedValue.resourceId, true);
                        dVar = new androidx.appcompat.view.d(this.f904k, 0);
                        dVar.getTheme().setTo(themeNewTheme);
                    } else {
                        dVar = this.f904k;
                    }
                    this.f924v = new ActionBarContextView(dVar);
                    PopupWindow popupWindow = new PopupWindow(dVar, (AttributeSet) null, i.a.f12155i);
                    this.f926w = popupWindow;
                    androidx.core.widget.h.b(popupWindow, 2);
                    this.f926w.setContentView(this.f924v);
                    this.f926w.setWidth(-1);
                    dVar.getTheme().resolveAttribute(i.a.f12148b, typedValue, true);
                    this.f924v.setContentHeight(TypedValue.complexToDimensionPixelSize(typedValue.data, dVar.getResources().getDisplayMetrics()));
                    this.f926w.setHeight(-2);
                    this.f927x = new d();
                } else {
                    ViewStubCompat viewStubCompat = (ViewStubCompat) this.B.findViewById(i.f.f12226h);
                    if (viewStubCompat != null) {
                        viewStubCompat.setLayoutInflater(LayoutInflater.from(u0()));
                        this.f924v = (ActionBarContextView) viewStubCompat.a();
                    }
                }
            }
            if (this.f924v != null) {
                p0();
                this.f924v.k();
                androidx.appcompat.view.e eVar3 = new androidx.appcompat.view.e(this.f924v.getContext(), this.f924v, aVar, this.f926w == null);
                if (aVar.a(eVar3, eVar3.e())) {
                    eVar3.k();
                    this.f924v.h(eVar3);
                    this.f922u = eVar3;
                    if (a1()) {
                        this.f924v.setAlpha(0.0f);
                        b1 b1VarB = r0.e(this.f924v).b(1.0f);
                        this.f928y = b1VarB;
                        b1VarB.g(new e());
                    } else {
                        this.f924v.setAlpha(1.0f);
                        this.f924v.setVisibility(0);
                        if (this.f924v.getParent() instanceof View) {
                            r0.k0((View) this.f924v.getParent());
                        }
                    }
                    if (this.f926w != null) {
                        this.f905l.getDecorView().post(this.f927x);
                    }
                } else {
                    this.f922u = null;
                }
            }
        }
        androidx.appcompat.view.b bVar2 = this.f922u;
        if (bVar2 != null && (eVar = this.f908n) != null) {
            eVar.onSupportActionModeStarted(bVar2);
        }
        i1();
        return this.f922u;
    }

    void e0(int i6, r rVar, Menu menu) {
        if (menu == null) {
            if (rVar == null && i6 >= 0) {
                r[] rVarArr = this.M;
                if (i6 < rVarArr.length) {
                    rVar = rVarArr[i6];
                }
            }
            if (rVar != null) {
                menu = rVar.f963j;
            }
        }
        if ((rVar == null || rVar.f968o) && !this.S) {
            this.f906m.d(this.f905l.getCallback(), i6, menu);
        }
    }

    @Override // androidx.appcompat.app.g
    public void f(View view, ViewGroup.LayoutParams layoutParams) {
        q0();
        ((ViewGroup) this.B.findViewById(R.id.content)).addView(view, layoutParams);
        this.f906m.c(this.f905l.getCallback());
    }

    void f0(androidx.appcompat.view.menu.f fVar) {
        if (this.L) {
            return;
        }
        this.L = true;
        this.f916r.i();
        Window.Callback callbackB0 = B0();
        if (callbackB0 != null && !this.S) {
            callbackB0.onPanelClosed(108, fVar);
        }
        this.L = false;
    }

    @Override // androidx.appcompat.app.g
    public boolean g() {
        return Y(true);
    }

    void h0(int i6) {
        i0(z0(i6, true), true);
    }

    void i0(r rVar, boolean z5) {
        ViewGroup viewGroup;
        androidx.appcompat.widget.q qVar;
        if (z5 && rVar.f954a == 0 && (qVar = this.f916r) != null && qVar.c()) {
            f0(rVar.f963j);
            return;
        }
        WindowManager windowManager = (WindowManager) this.f904k.getSystemService("window");
        if (windowManager != null && rVar.f968o && (viewGroup = rVar.f960g) != null) {
            windowManager.removeView(viewGroup);
            if (z5) {
                e0(rVar.f954a, rVar, null);
            }
        }
        rVar.f966m = false;
        rVar.f967n = false;
        rVar.f968o = false;
        rVar.f961h = null;
        rVar.f970q = true;
        if (this.N == rVar) {
            this.N = null;
        }
        if (rVar.f954a == 0) {
            i1();
        }
    }

    void i1() {
        OnBackInvokedCallback onBackInvokedCallback;
        if (Build.VERSION.SDK_INT >= 33) {
            boolean zC1 = c1();
            if (zC1 && this.f925v0 == null) {
                this.f925v0 = m.b(this.f923u0, this);
            } else {
                if (zC1 || (onBackInvokedCallback = this.f925v0) == null) {
                    return;
                }
                m.c(this.f923u0, onBackInvokedCallback);
                this.f925v0 = null;
            }
        }
    }

    @Override // androidx.appcompat.app.g
    public Context j(Context context) {
        AppCompatDelegateImpl appCompatDelegateImpl;
        Context context2;
        this.Q = true;
        int iI0 = I0(context, d0());
        if (androidx.appcompat.app.g.A(context)) {
            androidx.appcompat.app.g.X(context);
        }
        t4.j jVarC0 = c0(context);
        if (context instanceof ContextThemeWrapper) {
            appCompatDelegateImpl = this;
            context2 = context;
            try {
                ((ContextThemeWrapper) context2).applyOverrideConfiguration(appCompatDelegateImpl.j0(context2, iI0, jVarC0, null, false));
                return context2;
            } catch (IllegalStateException unused) {
            }
        } else {
            appCompatDelegateImpl = this;
            context2 = context;
        }
        if (context2 instanceof androidx.appcompat.view.d) {
            try {
                ((androidx.appcompat.view.d) context2).a(appCompatDelegateImpl.j0(context2, iI0, jVarC0, null, false));
                return context2;
            } catch (IllegalStateException unused2) {
            }
        }
        if (!f901z0) {
            return super.j(context2);
        }
        Configuration configuration = new Configuration();
        configuration.uiMode = -1;
        configuration.fontScale = 0.0f;
        Configuration configuration2 = context2.createConfigurationContext(configuration).getResources().getConfiguration();
        Configuration configuration3 = context2.getResources().getConfiguration();
        configuration2.uiMode = configuration3.uiMode;
        Configuration configurationJ0 = appCompatDelegateImpl.j0(context2, iI0, jVarC0, !configuration2.equals(configuration3) ? t0(configuration2, configuration3) : null, true);
        androidx.appcompat.view.d dVar = new androidx.appcompat.view.d(context2, i.i.f12283f);
        dVar.a(configurationJ0);
        try {
            if (context2.getTheme() != null) {
                l4.h.d.a(dVar.getTheme());
            }
        } catch (NullPointerException unused3) {
        }
        return super.j(dVar);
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
        ActionBarContextView actionBarContextView = this.f924v;
        if (actionBarContextView == null || !(actionBarContextView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            z5 = false;
        } else {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f924v.getLayoutParams();
            boolean z7 = true;
            if (this.f924v.isShown()) {
                if (this.f915q0 == null) {
                    this.f915q0 = new Rect();
                    this.f917r0 = new Rect();
                }
                Rect rect2 = this.f915q0;
                Rect rect3 = this.f917r0;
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
                    View view2 = new View(this.f904k);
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
                this.f924v.setLayoutParams(marginLayoutParams);
            }
        }
        View view4 = this.D;
        if (view4 != null) {
            view4.setVisibility(z5 ? 0 : 8);
        }
        return iN;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public View l0(View view, String str, Context context, AttributeSet attributeSet) {
        boolean z5;
        if (this.f919s0 == null) {
            TypedArray typedArrayObtainStyledAttributes = this.f904k.obtainStyledAttributes(i.j.f12407y0);
            String string = typedArrayObtainStyledAttributes.getString(i.j.C0);
            typedArrayObtainStyledAttributes.recycle();
            if (string == null) {
                this.f919s0 = new androidx.appcompat.app.o();
            } else {
                try {
                    this.f919s0 = (androidx.appcompat.app.o) this.f904k.getClassLoader().loadClass(string).getDeclaredConstructor(null).newInstance(null);
                } catch (Throwable unused) {
                    this.f919s0 = new androidx.appcompat.app.o();
                }
            }
        }
        boolean z6 = f899x0;
        boolean zB1 = false;
        if (z6) {
            if (this.f921t0 == null) {
                this.f921t0 = new androidx.appcompat.app.q();
            }
            if (this.f921t0.a(attributeSet)) {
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
        return this.f919s0.r(view, str, context, attributeSet, z5, z6, true, n0.c());
    }

    void m0() {
        androidx.appcompat.view.menu.f fVar;
        androidx.appcompat.widget.q qVar = this.f916r;
        if (qVar != null) {
            qVar.i();
        }
        if (this.f926w != null) {
            this.f905l.getDecorView().removeCallbacks(this.f927x);
            if (this.f926w.isShowing()) {
                try {
                    this.f926w.dismiss();
                } catch (IllegalArgumentException unused) {
                }
            }
            this.f926w = null;
        }
        p0();
        r rVarZ0 = z0(0, false);
        if (rVarZ0 == null || (fVar = rVarZ0.f963j) == null) {
            return;
        }
        fVar.close();
    }

    @Override // androidx.appcompat.app.g
    public <T extends View> T n(int i6) {
        q0();
        return (T) this.f905l.findViewById(i6);
    }

    boolean n0(KeyEvent keyEvent) {
        View decorView;
        Object obj = this.f903j;
        if (((obj instanceof androidx.core.view.p.a) || (obj instanceof androidx.appcompat.app.m)) && (decorView = this.f905l.getDecorView()) != null && androidx.core.view.p.a(decorView, keyEvent)) {
            return true;
        }
        if (keyEvent.getKeyCode() == 82 && this.f906m.b(this.f905l.getCallback(), keyEvent)) {
            return true;
        }
        int keyCode = keyEvent.getKeyCode();
        return keyEvent.getAction() == 0 ? K0(keyCode, keyEvent) : N0(keyCode, keyEvent);
    }

    void o0(int i6) {
        r rVarZ0;
        r rVarZ1 = z0(i6, true);
        if (rVarZ1.f963j != null) {
            Bundle bundle = new Bundle();
            rVarZ1.f963j.R(bundle);
            if (bundle.size() > 0) {
                rVarZ1.f972s = bundle;
            }
            rVarZ1.f963j.e0();
            rVarZ1.f963j.clear();
        }
        rVarZ1.f971r = true;
        rVarZ1.f970q = true;
        if ((i6 != 108 && i6 != 0) || this.f916r == null || (rVarZ0 = z0(0, false)) == null) {
            return;
        }
        rVarZ0.f966m = false;
        V0(rVarZ0, null);
    }

    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        return l0(view, str, context, attributeSet);
    }

    void p0() {
        b1 b1Var = this.f928y;
        if (b1Var != null) {
            b1Var.c();
        }
    }

    @Override // androidx.appcompat.app.g
    public Context q() {
        return this.f904k;
    }

    @Override // androidx.appcompat.app.g
    public final androidx.appcompat.app.b s() {
        return new f();
    }

    r s0(Menu menu) {
        r[] rVarArr = this.M;
        int length = rVarArr != null ? rVarArr.length : 0;
        for (int i6 = 0; i6 < length; i6++) {
            r rVar = rVarArr[i6];
            if (rVar != null && rVar.f963j == menu) {
                return rVar;
            }
        }
        return null;
    }

    @Override // androidx.appcompat.app.g
    public int t() {
        return this.V;
    }

    final Context u0() {
        androidx.appcompat.app.a aVarX = x();
        Context contextJ = aVarX != null ? aVarX.j() : null;
        return contextJ == null ? this.f904k : contextJ;
    }

    @Override // androidx.appcompat.app.g
    public MenuInflater v() {
        if (this.f912p == null) {
            C0();
            androidx.appcompat.app.a aVar = this.f910o;
            this.f912p = new androidx.appcompat.view.g(aVar != null ? aVar.j() : this.f904k);
        }
        return this.f912p;
    }

    @Override // androidx.appcompat.app.g
    public androidx.appcompat.app.a x() {
        C0();
        return this.f910o;
    }

    @Override // androidx.appcompat.app.g
    public void y() {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.f904k);
        if (layoutInflaterFrom.getFactory() == null) {
            androidx.core.view.q.a(layoutInflaterFrom, this);
        } else {
            layoutInflaterFrom.getFactory2();
        }
    }

    t4.j y0(Configuration configuration) {
        return k.b(configuration);
    }

    @Override // androidx.appcompat.app.g
    public void z() {
        if (T0() == null || x().l()) {
            return;
        }
        G0(0);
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
        this.f928y = null;
        this.f929z = true;
        this.V = -100;
        this.f911o0 = new a();
        this.f904k = context;
        this.f908n = eVar;
        this.f903j = obj;
        if (this.V == -100 && (obj instanceof Dialog) && (dVarF1 = f1()) != null) {
            this.V = dVarF1.getDelegate().t();
        }
        if (this.V == -100 && (num = (l1Var = f898w0).get(obj.getClass().getName())) != null) {
            this.V = num.intValue();
            l1Var.remove(obj.getClass().getName());
        }
        if (window != null) {
            b0(window);
        }
        androidx.appcompat.widget.e.h();
    }
}
