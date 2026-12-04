package androidx.appcompat.app;

import Ta.a0;
import Ta.b0;
import Ta.c0;
import Ta.d0;
import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import androidx.appcompat.R$attr;
import androidx.appcompat.R$id;
import androidx.appcompat.R$styleable;
import androidx.appcompat.widget.ActionBarContainer;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.F;
import androidx.appcompat.widget.Q;
import androidx.appcompat.widget.Toolbar;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* JADX INFO: compiled from: WindowDecorActionBar.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class z extends androidx.appcompat.app.a implements ActionBarOverlayLayout.d {

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private static final Interpolator f6150E = new AccelerateInterpolator();

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private static final Interpolator f6151F = new DecelerateInterpolator();

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    boolean f6152A;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Context f6156a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f6157b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Activity f6158c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    ActionBarOverlayLayout f6159d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    ActionBarContainer f6160e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    F f6161f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    ActionBarContextView f6162g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    View f6163h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    Q f6164i;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f6167l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    d f6168m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    androidx.appcompat.view.b f6169n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    androidx.appcompat.view.b.a f6170o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f6171p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f6173r;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    boolean f6176u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    boolean f6177v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f6178w;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    androidx.appcompat.view.h f6180y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f6181z;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private ArrayList<Object> f6165j = new ArrayList<>();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f6166k = -1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private ArrayList<androidx.appcompat.app.a.b> f6172q = new ArrayList<>();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f6174s = 0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    boolean f6175t = true;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f6179x = true;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    final b0 f6153B = new a();

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    final b0 f6154C = new b();

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    final d0 f6155D = new c();

    /* JADX INFO: compiled from: WindowDecorActionBar.java */
    class a extends c0 {
        a() {
        }

        @Override // Ta.b0
        public void b(View view) {
            View view2;
            z zVar = z.this;
            if (zVar.f6175t && (view2 = zVar.f6163h) != null) {
                view2.setTranslationY(0.0f);
                z.this.f6160e.setTranslationY(0.0f);
            }
            z.this.f6160e.setVisibility(8);
            z.this.f6160e.setTransitioning(false);
            z zVar2 = z.this;
            zVar2.f6180y = null;
            zVar2.A();
            ActionBarOverlayLayout actionBarOverlayLayout = z.this.f6159d;
            if (actionBarOverlayLayout != null) {
                Ta.Q.h0(actionBarOverlayLayout);
            }
        }
    }

    /* JADX INFO: compiled from: WindowDecorActionBar.java */
    class b extends c0 {
        b() {
        }

        @Override // Ta.b0
        public void b(View view) {
            z zVar = z.this;
            zVar.f6180y = null;
            zVar.f6160e.requestLayout();
        }
    }

    /* JADX INFO: compiled from: WindowDecorActionBar.java */
    class c implements d0 {
        c() {
        }

        @Override // Ta.d0
        public void a(View view) {
            ((View) z.this.f6160e.getParent()).invalidate();
        }
    }

    /* JADX INFO: compiled from: WindowDecorActionBar.java */
    public class d extends androidx.appcompat.view.b implements androidx.appcompat.view.menu.g.a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Context f6185c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final androidx.appcompat.view.menu.g f6186d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private androidx.appcompat.view.b.a f6187e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private WeakReference<View> f6188f;

        public d(Context context, androidx.appcompat.view.b.a aVar) {
            this.f6185c = context;
            this.f6187e = aVar;
            androidx.appcompat.view.menu.g gVarS = new androidx.appcompat.view.menu.g(context).S(1);
            this.f6186d = gVarS;
            gVarS.R(this);
        }

        @Override // androidx.appcompat.view.menu.g.a
        public boolean a(androidx.appcompat.view.menu.g gVar, MenuItem menuItem) {
            androidx.appcompat.view.b.a aVar = this.f6187e;
            if (aVar != null) {
                return aVar.c(this, menuItem);
            }
            return false;
        }

        @Override // androidx.appcompat.view.menu.g.a
        public void b(androidx.appcompat.view.menu.g gVar) {
            if (this.f6187e == null) {
                return;
            }
            k();
            z.this.f6162g.l();
        }

        @Override // androidx.appcompat.view.b
        public void c() {
            z zVar = z.this;
            if (zVar.f6168m != this) {
                return;
            }
            if (z.z(zVar.f6176u, zVar.f6177v, false)) {
                this.f6187e.a(this);
            } else {
                z zVar2 = z.this;
                zVar2.f6169n = this;
                zVar2.f6170o = this.f6187e;
            }
            this.f6187e = null;
            z.this.y(false);
            z.this.f6162g.g();
            z zVar3 = z.this;
            zVar3.f6159d.setHideOnContentScrollEnabled(zVar3.f6152A);
            z.this.f6168m = null;
        }

        @Override // androidx.appcompat.view.b
        public View d() {
            WeakReference<View> weakReference = this.f6188f;
            if (weakReference != null) {
                return weakReference.get();
            }
            return null;
        }

        @Override // androidx.appcompat.view.b
        public Menu e() {
            return this.f6186d;
        }

        @Override // androidx.appcompat.view.b
        public MenuInflater f() {
            return new androidx.appcompat.view.g(this.f6185c);
        }

        @Override // androidx.appcompat.view.b
        public CharSequence g() {
            return z.this.f6162g.getSubtitle();
        }

        @Override // androidx.appcompat.view.b
        public CharSequence i() {
            return z.this.f6162g.getTitle();
        }

        @Override // androidx.appcompat.view.b
        public void k() {
            if (z.this.f6168m != this) {
                return;
            }
            this.f6186d.d0();
            try {
                this.f6187e.d(this, this.f6186d);
            } finally {
                this.f6186d.c0();
            }
        }

        @Override // androidx.appcompat.view.b
        public boolean l() {
            return z.this.f6162g.j();
        }

        @Override // androidx.appcompat.view.b
        public void m(View view) {
            z.this.f6162g.setCustomView(view);
            this.f6188f = new WeakReference<>(view);
        }

        @Override // androidx.appcompat.view.b
        public void n(int i5) {
            o(z.this.f6156a.getResources().getString(i5));
        }

        @Override // androidx.appcompat.view.b
        public void o(CharSequence charSequence) {
            z.this.f6162g.setSubtitle(charSequence);
        }

        @Override // androidx.appcompat.view.b
        public void q(int i5) {
            r(z.this.f6156a.getResources().getString(i5));
        }

        @Override // androidx.appcompat.view.b
        public void r(CharSequence charSequence) {
            z.this.f6162g.setTitle(charSequence);
        }

        @Override // androidx.appcompat.view.b
        public void s(boolean z4) {
            super.s(z4);
            z.this.f6162g.setTitleOptional(z4);
        }

        public boolean t() {
            this.f6186d.d0();
            try {
                return this.f6187e.b(this, this.f6186d);
            } finally {
                this.f6186d.c0();
            }
        }
    }

    public z(Activity activity, boolean z4) {
        this.f6158c = activity;
        View decorView = activity.getWindow().getDecorView();
        G(decorView);
        if (z4) {
            return;
        }
        this.f6163h = decorView.findViewById(R.id.content);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private F D(View view) {
        if (view instanceof F) {
            return (F) view;
        }
        if (view instanceof Toolbar) {
            return ((Toolbar) view).getWrapper();
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Can't make a decor toolbar out of ");
        sb.append(view != 0 ? view.getClass().getSimpleName() : "null");
        throw new IllegalStateException(sb.toString());
    }

    private void F() {
        if (this.f6178w) {
            this.f6178w = false;
            ActionBarOverlayLayout actionBarOverlayLayout = this.f6159d;
            if (actionBarOverlayLayout != null) {
                actionBarOverlayLayout.setShowingForActionMode(false);
            }
            O(false);
        }
    }

    private void G(View view) {
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) view.findViewById(R$id.decor_content_parent);
        this.f6159d = actionBarOverlayLayout;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setActionBarVisibilityCallback(this);
        }
        this.f6161f = D(view.findViewById(R$id.action_bar));
        this.f6162g = (ActionBarContextView) view.findViewById(R$id.action_context_bar);
        ActionBarContainer actionBarContainer = (ActionBarContainer) view.findViewById(R$id.action_bar_container);
        this.f6160e = actionBarContainer;
        F f5 = this.f6161f;
        if (f5 == null || this.f6162g == null || actionBarContainer == null) {
            throw new IllegalStateException(getClass().getSimpleName() + " can only be used with a compatible window decor layout");
        }
        this.f6156a = f5.getContext();
        boolean z4 = (this.f6161f.v() & 4) != 0;
        if (z4) {
            this.f6167l = true;
        }
        androidx.appcompat.view.a aVarB = androidx.appcompat.view.a.b(this.f6156a);
        L(aVarB.a() || z4);
        J(aVarB.g());
        TypedArray typedArrayObtainStyledAttributes = this.f6156a.obtainStyledAttributes(null, R$styleable.ActionBar, R$attr.actionBarStyle, 0);
        if (typedArrayObtainStyledAttributes.getBoolean(R$styleable.ActionBar_hideOnContentScroll, false)) {
            K(true);
        }
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.ActionBar_elevation, 0);
        if (dimensionPixelSize != 0) {
            I(dimensionPixelSize);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    private void J(boolean z4) {
        this.f6173r = z4;
        if (z4) {
            this.f6160e.setTabContainer(null);
            this.f6161f.r(this.f6164i);
        } else {
            this.f6161f.r(null);
            this.f6160e.setTabContainer(this.f6164i);
        }
        boolean z5 = E() == 2;
        Q q5 = this.f6164i;
        if (q5 != null) {
            if (z5) {
                q5.setVisibility(0);
                ActionBarOverlayLayout actionBarOverlayLayout = this.f6159d;
                if (actionBarOverlayLayout != null) {
                    Ta.Q.h0(actionBarOverlayLayout);
                }
            } else {
                q5.setVisibility(8);
            }
        }
        this.f6161f.p(!this.f6173r && z5);
        this.f6159d.setHasNonEmbeddedTabs(!this.f6173r && z5);
    }

    private boolean M() {
        return Ta.Q.P(this.f6160e);
    }

    private void N() {
        if (this.f6178w) {
            return;
        }
        this.f6178w = true;
        ActionBarOverlayLayout actionBarOverlayLayout = this.f6159d;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setShowingForActionMode(true);
        }
        O(false);
    }

    private void O(boolean z4) {
        if (z(this.f6176u, this.f6177v, this.f6178w)) {
            if (this.f6179x) {
                return;
            }
            this.f6179x = true;
            C(z4);
            return;
        }
        if (this.f6179x) {
            this.f6179x = false;
            B(z4);
        }
    }

    static boolean z(boolean z4, boolean z5, boolean z6) {
        if (z6) {
            return true;
        }
        return (z4 || z5) ? false : true;
    }

    void A() {
        androidx.appcompat.view.b.a aVar = this.f6170o;
        if (aVar != null) {
            aVar.a(this.f6169n);
            this.f6169n = null;
            this.f6170o = null;
        }
    }

    public void B(boolean z4) {
        View view;
        androidx.appcompat.view.h hVar = this.f6180y;
        if (hVar != null) {
            hVar.a();
        }
        if (this.f6174s != 0 || (!this.f6181z && !z4)) {
            this.f6153B.b(null);
            return;
        }
        this.f6160e.setAlpha(1.0f);
        this.f6160e.setTransitioning(true);
        androidx.appcompat.view.h hVar2 = new androidx.appcompat.view.h();
        float f5 = -this.f6160e.getHeight();
        if (z4) {
            int[] iArr = {0, 0};
            this.f6160e.getLocationInWindow(iArr);
            f5 -= iArr[1];
        }
        a0 a0VarN = Ta.Q.e(this.f6160e).n(f5);
        a0VarN.l(this.f6155D);
        hVar2.c(a0VarN);
        if (this.f6175t && (view = this.f6163h) != null) {
            hVar2.c(Ta.Q.e(view).n(f5));
        }
        hVar2.f(f6150E);
        hVar2.e(250L);
        hVar2.g(this.f6153B);
        this.f6180y = hVar2;
        hVar2.h();
    }

    public void C(boolean z4) {
        View view;
        View view2;
        androidx.appcompat.view.h hVar = this.f6180y;
        if (hVar != null) {
            hVar.a();
        }
        this.f6160e.setVisibility(0);
        if (this.f6174s == 0 && (this.f6181z || z4)) {
            this.f6160e.setTranslationY(0.0f);
            float f5 = -this.f6160e.getHeight();
            if (z4) {
                int[] iArr = {0, 0};
                this.f6160e.getLocationInWindow(iArr);
                f5 -= iArr[1];
            }
            this.f6160e.setTranslationY(f5);
            androidx.appcompat.view.h hVar2 = new androidx.appcompat.view.h();
            a0 a0VarN = Ta.Q.e(this.f6160e).n(0.0f);
            a0VarN.l(this.f6155D);
            hVar2.c(a0VarN);
            if (this.f6175t && (view2 = this.f6163h) != null) {
                view2.setTranslationY(f5);
                hVar2.c(Ta.Q.e(this.f6163h).n(0.0f));
            }
            hVar2.f(f6151F);
            hVar2.e(250L);
            hVar2.g(this.f6154C);
            this.f6180y = hVar2;
            hVar2.h();
        } else {
            this.f6160e.setAlpha(1.0f);
            this.f6160e.setTranslationY(0.0f);
            if (this.f6175t && (view = this.f6163h) != null) {
                view.setTranslationY(0.0f);
            }
            this.f6154C.b(null);
        }
        ActionBarOverlayLayout actionBarOverlayLayout = this.f6159d;
        if (actionBarOverlayLayout != null) {
            Ta.Q.h0(actionBarOverlayLayout);
        }
    }

    public int E() {
        return this.f6161f.k();
    }

    public void H(int i5, int i6) {
        int iV = this.f6161f.v();
        if ((i6 & 4) != 0) {
            this.f6167l = true;
        }
        this.f6161f.i((i5 & i6) | ((~i6) & iV));
    }

    public void I(float f5) {
        Ta.Q.s0(this.f6160e, f5);
    }

    public void K(boolean z4) {
        if (z4 && !this.f6159d.w()) {
            throw new IllegalStateException("Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to enable hide on content scroll");
        }
        this.f6152A = z4;
        this.f6159d.setHideOnContentScrollEnabled(z4);
    }

    public void L(boolean z4) {
        this.f6161f.n(z4);
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void a() {
        if (this.f6177v) {
            this.f6177v = false;
            O(true);
        }
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void b(int i5) {
        this.f6174s = i5;
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void d(boolean z4) {
        this.f6175t = z4;
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void e() {
        if (this.f6177v) {
            return;
        }
        this.f6177v = true;
        O(true);
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void f() {
        androidx.appcompat.view.h hVar = this.f6180y;
        if (hVar != null) {
            hVar.a();
            this.f6180y = null;
        }
    }

    @Override // androidx.appcompat.app.a
    public boolean h() {
        F f5 = this.f6161f;
        if (f5 == null || !f5.h()) {
            return false;
        }
        this.f6161f.collapseActionView();
        return true;
    }

    @Override // androidx.appcompat.app.a
    public void i(boolean z4) {
        if (z4 == this.f6171p) {
            return;
        }
        this.f6171p = z4;
        int size = this.f6172q.size();
        for (int i5 = 0; i5 < size; i5++) {
            this.f6172q.get(i5).a(z4);
        }
    }

    @Override // androidx.appcompat.app.a
    public int j() {
        return this.f6161f.v();
    }

    @Override // androidx.appcompat.app.a
    public Context k() {
        if (this.f6157b == null) {
            TypedValue typedValue = new TypedValue();
            this.f6156a.getTheme().resolveAttribute(R$attr.actionBarWidgetTheme, typedValue, true);
            int i5 = typedValue.resourceId;
            if (i5 != 0) {
                this.f6157b = new ContextThemeWrapper(this.f6156a, i5);
            } else {
                this.f6157b = this.f6156a;
            }
        }
        return this.f6157b;
    }

    @Override // androidx.appcompat.app.a
    public void m(Configuration configuration) {
        J(androidx.appcompat.view.a.b(this.f6156a).g());
    }

    @Override // androidx.appcompat.app.a
    public boolean o(int i5, KeyEvent keyEvent) {
        Menu menuE;
        d dVar = this.f6168m;
        if (dVar == null || (menuE = dVar.e()) == null) {
            return false;
        }
        menuE.setQwertyMode(KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1);
        return menuE.performShortcut(i5, keyEvent, 0);
    }

    @Override // androidx.appcompat.app.a
    public void r(boolean z4) {
        if (this.f6167l) {
            return;
        }
        s(z4);
    }

    @Override // androidx.appcompat.app.a
    public void s(boolean z4) {
        H(z4 ? 4 : 0, 4);
    }

    @Override // androidx.appcompat.app.a
    public void t(boolean z4) {
        H(z4 ? 8 : 0, 8);
    }

    @Override // androidx.appcompat.app.a
    public void u(boolean z4) {
        androidx.appcompat.view.h hVar;
        this.f6181z = z4;
        if (z4 || (hVar = this.f6180y) == null) {
            return;
        }
        hVar.a();
    }

    @Override // androidx.appcompat.app.a
    public void v(CharSequence charSequence) {
        this.f6161f.setTitle(charSequence);
    }

    @Override // androidx.appcompat.app.a
    public void w(CharSequence charSequence) {
        this.f6161f.setWindowTitle(charSequence);
    }

    @Override // androidx.appcompat.app.a
    public androidx.appcompat.view.b x(androidx.appcompat.view.b.a aVar) {
        d dVar = this.f6168m;
        if (dVar != null) {
            dVar.c();
        }
        this.f6159d.setHideOnContentScrollEnabled(false);
        this.f6162g.k();
        d dVar2 = new d(this.f6162g.getContext(), aVar);
        if (!dVar2.t()) {
            return null;
        }
        this.f6168m = dVar2;
        dVar2.k();
        this.f6162g.h(dVar2);
        y(true);
        return dVar2;
    }

    public void y(boolean z4) {
        a0 a0VarF;
        a0 a0VarF2;
        if (z4) {
            N();
        } else {
            F();
        }
        if (!M()) {
            if (z4) {
                this.f6161f.u(4);
                this.f6162g.setVisibility(0);
                return;
            } else {
                this.f6161f.u(0);
                this.f6162g.setVisibility(8);
                return;
            }
        }
        if (z4) {
            a0VarF = this.f6161f.l(4, 100L);
            a0VarF2 = this.f6162g.f(0, 200L);
        } else {
            a0 a0VarL = this.f6161f.l(0, 200L);
            a0VarF = this.f6162g.f(8, 100L);
            a0VarF2 = a0VarL;
        }
        androidx.appcompat.view.h hVar = new androidx.appcompat.view.h();
        hVar.d(a0VarF, a0VarF2);
        hVar.h();
    }

    public z(Dialog dialog) {
        G(dialog.getWindow().getDecorView());
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void c() {
    }
}
