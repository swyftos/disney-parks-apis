package androidx.appcompat.app;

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
import p159m0.a0;
import p159m0.b0;
import p159m0.c0;
import p159m0.d0;

/* JADX INFO: compiled from: WindowDecorActionBar.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class z extends androidx.appcompat.app.a implements ActionBarOverlayLayout.d {

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private static final Interpolator f15502E = new AccelerateInterpolator();

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private static final Interpolator f15503F = new DecelerateInterpolator();

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    boolean f15504A;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Context f15508a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f15509b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Activity f15510c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    ActionBarOverlayLayout f15511d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    ActionBarContainer f15512e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    F f15513f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    ActionBarContextView f15514g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    View f15515h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    Q f15516i;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f15519l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    d f15520m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    androidx.appcompat.view.b f15521n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    androidx.appcompat.view.b.a f15522o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f15523p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f15525r;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    boolean f15528u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    boolean f15529v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f15530w;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    androidx.appcompat.view.h f15532y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f15533z;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private ArrayList<Object> f15517j = new ArrayList<>();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f15518k = -1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private ArrayList<androidx.appcompat.app.a.b> f15524q = new ArrayList<>();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f15526s = 0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    boolean f15527t = true;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f15531x = true;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    final b0 f15505B = new a();

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    final b0 f15506C = new b();

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    final d0 f15507D = new c();

    /* JADX INFO: compiled from: WindowDecorActionBar.java */
    class a extends c0 {
        a() {
        }

        @Override // p159m0.b0
        public void b(View view) {
            View view2;
            z zVar = z.this;
            if (zVar.f15527t && (view2 = zVar.f15515h) != null) {
                view2.setTranslationY(0.0f);
                z.this.f15512e.setTranslationY(0.0f);
            }
            z.this.f15512e.setVisibility(8);
            z.this.f15512e.setTransitioning(false);
            z zVar2 = z.this;
            zVar2.f15532y = null;
            zVar2.A();
            ActionBarOverlayLayout actionBarOverlayLayout = z.this.f15511d;
            if (actionBarOverlayLayout != null) {
                p159m0.Q.h0(actionBarOverlayLayout);
            }
        }
    }

    /* JADX INFO: compiled from: WindowDecorActionBar.java */
    class b extends c0 {
        b() {
        }

        @Override // p159m0.b0
        public void b(View view) {
            z zVar = z.this;
            zVar.f15532y = null;
            zVar.f15512e.requestLayout();
        }
    }

    /* JADX INFO: compiled from: WindowDecorActionBar.java */
    class c implements d0 {
        c() {
        }

        @Override // p159m0.d0
        public void a(View view) {
            ((View) z.this.f15512e.getParent()).invalidate();
        }
    }

    /* JADX INFO: compiled from: WindowDecorActionBar.java */
    public class d extends androidx.appcompat.view.b implements androidx.appcompat.view.menu.g.a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Context f15537c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final androidx.appcompat.view.menu.g f15538d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private androidx.appcompat.view.b.a f15539e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private WeakReference<View> f15540f;

        public d(Context context, androidx.appcompat.view.b.a aVar) {
            this.f15537c = context;
            this.f15539e = aVar;
            androidx.appcompat.view.menu.g gVarS = new androidx.appcompat.view.menu.g(context).S(1);
            this.f15538d = gVarS;
            gVarS.R(this);
        }

        @Override // androidx.appcompat.view.menu.g.a
        public boolean a(androidx.appcompat.view.menu.g gVar, MenuItem menuItem) {
            androidx.appcompat.view.b.a aVar = this.f15539e;
            if (aVar != null) {
                return aVar.c(this, menuItem);
            }
            return false;
        }

        @Override // androidx.appcompat.view.menu.g.a
        public void b(androidx.appcompat.view.menu.g gVar) {
            if (this.f15539e == null) {
                return;
            }
            k();
            z.this.f15514g.l();
        }

        @Override // androidx.appcompat.view.b
        public void c() {
            z zVar = z.this;
            if (zVar.f15520m != this) {
                return;
            }
            if (z.z(zVar.f15528u, zVar.f15529v, false)) {
                this.f15539e.a(this);
            } else {
                z zVar2 = z.this;
                zVar2.f15521n = this;
                zVar2.f15522o = this.f15539e;
            }
            this.f15539e = null;
            z.this.y(false);
            z.this.f15514g.g();
            z zVar3 = z.this;
            zVar3.f15511d.setHideOnContentScrollEnabled(zVar3.f15504A);
            z.this.f15520m = null;
        }

        @Override // androidx.appcompat.view.b
        public View d() {
            WeakReference<View> weakReference = this.f15540f;
            if (weakReference != null) {
                return weakReference.get();
            }
            return null;
        }

        @Override // androidx.appcompat.view.b
        public Menu e() {
            return this.f15538d;
        }

        @Override // androidx.appcompat.view.b
        public MenuInflater f() {
            return new androidx.appcompat.view.g(this.f15537c);
        }

        @Override // androidx.appcompat.view.b
        public CharSequence g() {
            return z.this.f15514g.getSubtitle();
        }

        @Override // androidx.appcompat.view.b
        public CharSequence i() {
            return z.this.f15514g.getTitle();
        }

        @Override // androidx.appcompat.view.b
        public void k() {
            if (z.this.f15520m != this) {
                return;
            }
            this.f15538d.d0();
            try {
                this.f15539e.d(this, this.f15538d);
            } finally {
                this.f15538d.c0();
            }
        }

        @Override // androidx.appcompat.view.b
        public boolean l() {
            return z.this.f15514g.j();
        }

        @Override // androidx.appcompat.view.b
        public void m(View view) {
            z.this.f15514g.setCustomView(view);
            this.f15540f = new WeakReference<>(view);
        }

        @Override // androidx.appcompat.view.b
        public void n(int i10) {
            o(z.this.f15508a.getResources().getString(i10));
        }

        @Override // androidx.appcompat.view.b
        public void o(CharSequence charSequence) {
            z.this.f15514g.setSubtitle(charSequence);
        }

        @Override // androidx.appcompat.view.b
        public void q(int i10) {
            r(z.this.f15508a.getResources().getString(i10));
        }

        @Override // androidx.appcompat.view.b
        public void r(CharSequence charSequence) {
            z.this.f15514g.setTitle(charSequence);
        }

        @Override // androidx.appcompat.view.b
        public void s(boolean z10) {
            super.s(z10);
            z.this.f15514g.setTitleOptional(z10);
        }

        public boolean t() {
            this.f15538d.d0();
            try {
                return this.f15539e.b(this, this.f15538d);
            } finally {
                this.f15538d.c0();
            }
        }
    }

    public z(Activity activity, boolean z10) {
        this.f15510c = activity;
        View decorView = activity.getWindow().getDecorView();
        G(decorView);
        if (z10) {
            return;
        }
        this.f15515h = decorView.findViewById(R.id.content);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private F D(View view) {
        if (view instanceof F) {
            return (F) view;
        }
        if (view instanceof Toolbar) {
            return ((Toolbar) view).getWrapper();
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Can't make a decor toolbar out of ");
        sb2.append(view != 0 ? view.getClass().getSimpleName() : "null");
        throw new IllegalStateException(sb2.toString());
    }

    private void F() {
        if (this.f15530w) {
            this.f15530w = false;
            ActionBarOverlayLayout actionBarOverlayLayout = this.f15511d;
            if (actionBarOverlayLayout != null) {
                actionBarOverlayLayout.setShowingForActionMode(false);
            }
            O(false);
        }
    }

    private void G(View view) {
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) view.findViewById(R$id.decor_content_parent);
        this.f15511d = actionBarOverlayLayout;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setActionBarVisibilityCallback(this);
        }
        this.f15513f = D(view.findViewById(R$id.action_bar));
        this.f15514g = (ActionBarContextView) view.findViewById(R$id.action_context_bar);
        ActionBarContainer actionBarContainer = (ActionBarContainer) view.findViewById(R$id.action_bar_container);
        this.f15512e = actionBarContainer;
        F f10 = this.f15513f;
        if (f10 == null || this.f15514g == null || actionBarContainer == null) {
            throw new IllegalStateException(getClass().getSimpleName() + " can only be used with a compatible window decor layout");
        }
        this.f15508a = f10.getContext();
        boolean z10 = (this.f15513f.v() & 4) != 0;
        if (z10) {
            this.f15519l = true;
        }
        androidx.appcompat.view.a aVarB = androidx.appcompat.view.a.b(this.f15508a);
        L(aVarB.a() || z10);
        J(aVarB.g());
        TypedArray typedArrayObtainStyledAttributes = this.f15508a.obtainStyledAttributes(null, R$styleable.ActionBar, R$attr.actionBarStyle, 0);
        if (typedArrayObtainStyledAttributes.getBoolean(R$styleable.ActionBar_hideOnContentScroll, false)) {
            K(true);
        }
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.ActionBar_elevation, 0);
        if (dimensionPixelSize != 0) {
            I(dimensionPixelSize);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    private void J(boolean z10) {
        this.f15525r = z10;
        if (z10) {
            this.f15512e.setTabContainer(null);
            this.f15513f.r(this.f15516i);
        } else {
            this.f15513f.r(null);
            this.f15512e.setTabContainer(this.f15516i);
        }
        boolean z11 = E() == 2;
        Q q10 = this.f15516i;
        if (q10 != null) {
            if (z11) {
                q10.setVisibility(0);
                ActionBarOverlayLayout actionBarOverlayLayout = this.f15511d;
                if (actionBarOverlayLayout != null) {
                    p159m0.Q.h0(actionBarOverlayLayout);
                }
            } else {
                q10.setVisibility(8);
            }
        }
        this.f15513f.p(!this.f15525r && z11);
        this.f15511d.setHasNonEmbeddedTabs(!this.f15525r && z11);
    }

    private boolean M() {
        return p159m0.Q.P(this.f15512e);
    }

    private void N() {
        if (this.f15530w) {
            return;
        }
        this.f15530w = true;
        ActionBarOverlayLayout actionBarOverlayLayout = this.f15511d;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setShowingForActionMode(true);
        }
        O(false);
    }

    private void O(boolean z10) {
        if (z(this.f15528u, this.f15529v, this.f15530w)) {
            if (this.f15531x) {
                return;
            }
            this.f15531x = true;
            C(z10);
            return;
        }
        if (this.f15531x) {
            this.f15531x = false;
            B(z10);
        }
    }

    static boolean z(boolean z10, boolean z11, boolean z12) {
        if (z12) {
            return true;
        }
        return (z10 || z11) ? false : true;
    }

    void A() {
        androidx.appcompat.view.b.a aVar = this.f15522o;
        if (aVar != null) {
            aVar.a(this.f15521n);
            this.f15521n = null;
            this.f15522o = null;
        }
    }

    public void B(boolean z10) {
        View view;
        androidx.appcompat.view.h hVar = this.f15532y;
        if (hVar != null) {
            hVar.a();
        }
        if (this.f15526s != 0 || (!this.f15533z && !z10)) {
            this.f15505B.b(null);
            return;
        }
        this.f15512e.setAlpha(1.0f);
        this.f15512e.setTransitioning(true);
        androidx.appcompat.view.h hVar2 = new androidx.appcompat.view.h();
        float f10 = -this.f15512e.getHeight();
        if (z10) {
            int[] iArr = {0, 0};
            this.f15512e.getLocationInWindow(iArr);
            f10 -= iArr[1];
        }
        a0 a0VarN = p159m0.Q.e(this.f15512e).n(f10);
        a0VarN.l(this.f15507D);
        hVar2.c(a0VarN);
        if (this.f15527t && (view = this.f15515h) != null) {
            hVar2.c(p159m0.Q.e(view).n(f10));
        }
        hVar2.f(f15502E);
        hVar2.e(250L);
        hVar2.g(this.f15505B);
        this.f15532y = hVar2;
        hVar2.h();
    }

    public void C(boolean z10) {
        View view;
        View view2;
        androidx.appcompat.view.h hVar = this.f15532y;
        if (hVar != null) {
            hVar.a();
        }
        this.f15512e.setVisibility(0);
        if (this.f15526s == 0 && (this.f15533z || z10)) {
            this.f15512e.setTranslationY(0.0f);
            float f10 = -this.f15512e.getHeight();
            if (z10) {
                int[] iArr = {0, 0};
                this.f15512e.getLocationInWindow(iArr);
                f10 -= iArr[1];
            }
            this.f15512e.setTranslationY(f10);
            androidx.appcompat.view.h hVar2 = new androidx.appcompat.view.h();
            a0 a0VarN = p159m0.Q.e(this.f15512e).n(0.0f);
            a0VarN.l(this.f15507D);
            hVar2.c(a0VarN);
            if (this.f15527t && (view2 = this.f15515h) != null) {
                view2.setTranslationY(f10);
                hVar2.c(p159m0.Q.e(this.f15515h).n(0.0f));
            }
            hVar2.f(f15503F);
            hVar2.e(250L);
            hVar2.g(this.f15506C);
            this.f15532y = hVar2;
            hVar2.h();
        } else {
            this.f15512e.setAlpha(1.0f);
            this.f15512e.setTranslationY(0.0f);
            if (this.f15527t && (view = this.f15515h) != null) {
                view.setTranslationY(0.0f);
            }
            this.f15506C.b(null);
        }
        ActionBarOverlayLayout actionBarOverlayLayout = this.f15511d;
        if (actionBarOverlayLayout != null) {
            p159m0.Q.h0(actionBarOverlayLayout);
        }
    }

    public int E() {
        return this.f15513f.k();
    }

    public void H(int i10, int i11) {
        int iV = this.f15513f.v();
        if ((i11 & 4) != 0) {
            this.f15519l = true;
        }
        this.f15513f.i((i10 & i11) | ((~i11) & iV));
    }

    public void I(float f10) {
        p159m0.Q.s0(this.f15512e, f10);
    }

    public void K(boolean z10) {
        if (z10 && !this.f15511d.w()) {
            throw new IllegalStateException("Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to enable hide on content scroll");
        }
        this.f15504A = z10;
        this.f15511d.setHideOnContentScrollEnabled(z10);
    }

    public void L(boolean z10) {
        this.f15513f.n(z10);
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void a() {
        if (this.f15529v) {
            this.f15529v = false;
            O(true);
        }
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void b(int i10) {
        this.f15526s = i10;
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void d(boolean z10) {
        this.f15527t = z10;
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void e() {
        if (this.f15529v) {
            return;
        }
        this.f15529v = true;
        O(true);
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void f() {
        androidx.appcompat.view.h hVar = this.f15532y;
        if (hVar != null) {
            hVar.a();
            this.f15532y = null;
        }
    }

    @Override // androidx.appcompat.app.a
    public boolean h() {
        F f10 = this.f15513f;
        if (f10 == null || !f10.h()) {
            return false;
        }
        this.f15513f.collapseActionView();
        return true;
    }

    @Override // androidx.appcompat.app.a
    public void i(boolean z10) {
        if (z10 == this.f15523p) {
            return;
        }
        this.f15523p = z10;
        int size = this.f15524q.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f15524q.get(i10).a(z10);
        }
    }

    @Override // androidx.appcompat.app.a
    public int j() {
        return this.f15513f.v();
    }

    @Override // androidx.appcompat.app.a
    public Context k() {
        if (this.f15509b == null) {
            TypedValue typedValue = new TypedValue();
            this.f15508a.getTheme().resolveAttribute(R$attr.actionBarWidgetTheme, typedValue, true);
            int i10 = typedValue.resourceId;
            if (i10 != 0) {
                this.f15509b = new ContextThemeWrapper(this.f15508a, i10);
            } else {
                this.f15509b = this.f15508a;
            }
        }
        return this.f15509b;
    }

    @Override // androidx.appcompat.app.a
    public void m(Configuration configuration) {
        J(androidx.appcompat.view.a.b(this.f15508a).g());
    }

    @Override // androidx.appcompat.app.a
    public boolean o(int i10, KeyEvent keyEvent) {
        Menu menuE;
        d dVar = this.f15520m;
        if (dVar == null || (menuE = dVar.e()) == null) {
            return false;
        }
        menuE.setQwertyMode(KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1);
        return menuE.performShortcut(i10, keyEvent, 0);
    }

    @Override // androidx.appcompat.app.a
    public void r(boolean z10) {
        if (this.f15519l) {
            return;
        }
        s(z10);
    }

    @Override // androidx.appcompat.app.a
    public void s(boolean z10) {
        H(z10 ? 4 : 0, 4);
    }

    @Override // androidx.appcompat.app.a
    public void t(boolean z10) {
        H(z10 ? 8 : 0, 8);
    }

    @Override // androidx.appcompat.app.a
    public void u(boolean z10) {
        androidx.appcompat.view.h hVar;
        this.f15533z = z10;
        if (z10 || (hVar = this.f15532y) == null) {
            return;
        }
        hVar.a();
    }

    @Override // androidx.appcompat.app.a
    public void v(CharSequence charSequence) {
        this.f15513f.setTitle(charSequence);
    }

    @Override // androidx.appcompat.app.a
    public void w(CharSequence charSequence) {
        this.f15513f.setWindowTitle(charSequence);
    }

    @Override // androidx.appcompat.app.a
    public androidx.appcompat.view.b x(androidx.appcompat.view.b.a aVar) {
        d dVar = this.f15520m;
        if (dVar != null) {
            dVar.c();
        }
        this.f15511d.setHideOnContentScrollEnabled(false);
        this.f15514g.k();
        d dVar2 = new d(this.f15514g.getContext(), aVar);
        if (!dVar2.t()) {
            return null;
        }
        this.f15520m = dVar2;
        dVar2.k();
        this.f15514g.h(dVar2);
        y(true);
        return dVar2;
    }

    public void y(boolean z10) {
        a0 a0VarF;
        a0 a0VarF2;
        if (z10) {
            N();
        } else {
            F();
        }
        if (!M()) {
            if (z10) {
                this.f15513f.u(4);
                this.f15514g.setVisibility(0);
                return;
            } else {
                this.f15513f.u(0);
                this.f15514g.setVisibility(8);
                return;
            }
        }
        if (z10) {
            a0VarF = this.f15513f.l(4, 100L);
            a0VarF2 = this.f15514g.f(0, 200L);
        } else {
            a0 a0VarL = this.f15513f.l(0, 200L);
            a0VarF = this.f15514g.f(8, 100L);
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
