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
import androidx.appcompat.widget.ActionBarContainer;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.ScrollingTabContainerView;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.b1;
import androidx.core.view.c1;
import androidx.core.view.d1;
import androidx.core.view.e1;
import androidx.core.view.r0;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class z extends androidx.appcompat.app.a implements ActionBarOverlayLayout.d {
    private static final Interpolator E = new AccelerateInterpolator();
    private static final Interpolator F = new DecelerateInterpolator();
    boolean A;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Context f1054a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f1055b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Activity f1056c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    ActionBarOverlayLayout f1057d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    ActionBarContainer f1058e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    androidx.appcompat.widget.r f1059f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    ActionBarContextView f1060g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    View f1061h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    ScrollingTabContainerView f1062i;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f1065l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    d f1066m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    androidx.appcompat.view.b f1067n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    androidx.appcompat.view.b.a f1068o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f1069p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f1071r;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    boolean f1074u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    boolean f1075v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f1076w;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    androidx.appcompat.view.h f1078y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f1079z;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private ArrayList<Object> f1063j = new ArrayList<>();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f1064k = -1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private ArrayList<androidx.appcompat.app.a.b> f1070q = new ArrayList<>();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f1072s = 0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    boolean f1073t = true;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f1077x = true;
    final c1 B = new a();
    final c1 C = new b();
    final e1 D = new c();

    class a extends d1 {
        a() {
        }

        @Override // androidx.core.view.c1
        public void onAnimationEnd(View view) {
            View view2;
            z zVar = z.this;
            if (zVar.f1073t && (view2 = zVar.f1061h) != null) {
                view2.setTranslationY(0.0f);
                z.this.f1058e.setTranslationY(0.0f);
            }
            z.this.f1058e.setVisibility(8);
            z.this.f1058e.setTransitioning(false);
            z zVar2 = z.this;
            zVar2.f1078y = null;
            zVar2.B();
            ActionBarOverlayLayout actionBarOverlayLayout = z.this.f1057d;
            if (actionBarOverlayLayout != null) {
                r0.k0(actionBarOverlayLayout);
            }
        }
    }

    class b extends d1 {
        b() {
        }

        @Override // androidx.core.view.c1
        public void onAnimationEnd(View view) {
            z zVar = z.this;
            zVar.f1078y = null;
            zVar.f1058e.requestLayout();
        }
    }

    class c implements e1 {
        c() {
        }

        @Override // androidx.core.view.e1
        public void a(View view) {
            ((View) z.this.f1058e.getParent()).invalidate();
        }
    }

    public class d extends androidx.appcompat.view.b implements androidx.appcompat.view.menu.f.a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Context f1083c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final androidx.appcompat.view.menu.f f1084d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private androidx.appcompat.view.b.a f1085e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private WeakReference<View> f1086f;

        public d(Context context, androidx.appcompat.view.b.a aVar) {
            this.f1083c = context;
            this.f1085e = aVar;
            androidx.appcompat.view.menu.f fVarT = new androidx.appcompat.view.menu.f(context).T(1);
            this.f1084d = fVarT;
            fVarT.S(this);
        }

        @Override // androidx.appcompat.view.menu.f.a
        public boolean a(androidx.appcompat.view.menu.f fVar, MenuItem menuItem) {
            androidx.appcompat.view.b.a aVar = this.f1085e;
            if (aVar != null) {
                return aVar.b(this, menuItem);
            }
            return false;
        }

        @Override // androidx.appcompat.view.menu.f.a
        public void b(androidx.appcompat.view.menu.f fVar) {
            if (this.f1085e == null) {
                return;
            }
            k();
            z.this.f1060g.l();
        }

        @Override // androidx.appcompat.view.b
        public void c() {
            z zVar = z.this;
            if (zVar.f1066m != this) {
                return;
            }
            if (z.A(zVar.f1074u, zVar.f1075v, false)) {
                this.f1085e.d(this);
            } else {
                z zVar2 = z.this;
                zVar2.f1067n = this;
                zVar2.f1068o = this.f1085e;
            }
            this.f1085e = null;
            z.this.z(false);
            z.this.f1060g.g();
            z zVar3 = z.this;
            zVar3.f1057d.setHideOnContentScrollEnabled(zVar3.A);
            z.this.f1066m = null;
        }

        @Override // androidx.appcompat.view.b
        public View d() {
            WeakReference<View> weakReference = this.f1086f;
            if (weakReference != null) {
                return weakReference.get();
            }
            return null;
        }

        @Override // androidx.appcompat.view.b
        public Menu e() {
            return this.f1084d;
        }

        @Override // androidx.appcompat.view.b
        public MenuInflater f() {
            return new androidx.appcompat.view.g(this.f1083c);
        }

        @Override // androidx.appcompat.view.b
        public CharSequence g() {
            return z.this.f1060g.getSubtitle();
        }

        @Override // androidx.appcompat.view.b
        public CharSequence i() {
            return z.this.f1060g.getTitle();
        }

        @Override // androidx.appcompat.view.b
        public void k() {
            if (z.this.f1066m != this) {
                return;
            }
            this.f1084d.e0();
            try {
                this.f1085e.c(this, this.f1084d);
            } finally {
                this.f1084d.d0();
            }
        }

        @Override // androidx.appcompat.view.b
        public boolean l() {
            return z.this.f1060g.j();
        }

        @Override // androidx.appcompat.view.b
        public void m(View view) {
            z.this.f1060g.setCustomView(view);
            this.f1086f = new WeakReference<>(view);
        }

        @Override // androidx.appcompat.view.b
        public void n(int i6) {
            o(z.this.f1054a.getResources().getString(i6));
        }

        @Override // androidx.appcompat.view.b
        public void o(CharSequence charSequence) {
            z.this.f1060g.setSubtitle(charSequence);
        }

        @Override // androidx.appcompat.view.b
        public void q(int i6) {
            r(z.this.f1054a.getResources().getString(i6));
        }

        @Override // androidx.appcompat.view.b
        public void r(CharSequence charSequence) {
            z.this.f1060g.setTitle(charSequence);
        }

        @Override // androidx.appcompat.view.b
        public void s(boolean z5) {
            super.s(z5);
            z.this.f1060g.setTitleOptional(z5);
        }

        public boolean t() {
            this.f1084d.e0();
            try {
                return this.f1085e.a(this, this.f1084d);
            } finally {
                this.f1084d.d0();
            }
        }
    }

    public z(Activity activity, boolean z5) {
        this.f1056c = activity;
        View decorView = activity.getWindow().getDecorView();
        H(decorView);
        if (z5) {
            return;
        }
        this.f1061h = decorView.findViewById(R.id.content);
    }

    static boolean A(boolean z5, boolean z6, boolean z7) {
        if (z7) {
            return true;
        }
        return (z5 || z6) ? false : true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private androidx.appcompat.widget.r E(View view) {
        if (view instanceof androidx.appcompat.widget.r) {
            return (androidx.appcompat.widget.r) view;
        }
        if (view instanceof Toolbar) {
            return ((Toolbar) view).getWrapper();
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Can't make a decor toolbar out of ");
        sb.append(view != 0 ? view.getClass().getSimpleName() : "null");
        throw new IllegalStateException(sb.toString());
    }

    private void G() {
        if (this.f1076w) {
            this.f1076w = false;
            ActionBarOverlayLayout actionBarOverlayLayout = this.f1057d;
            if (actionBarOverlayLayout != null) {
                actionBarOverlayLayout.setShowingForActionMode(false);
            }
            O(false);
        }
    }

    private void H(View view) {
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) view.findViewById(i.f.decor_content_parent);
        this.f1057d = actionBarOverlayLayout;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setActionBarVisibilityCallback(this);
        }
        this.f1059f = E(view.findViewById(i.f.action_bar));
        this.f1060g = (ActionBarContextView) view.findViewById(i.f.action_context_bar);
        ActionBarContainer actionBarContainer = (ActionBarContainer) view.findViewById(i.f.action_bar_container);
        this.f1058e = actionBarContainer;
        androidx.appcompat.widget.r rVar = this.f1059f;
        if (rVar == null || this.f1060g == null || actionBarContainer == null) {
            throw new IllegalStateException(getClass().getSimpleName() + " can only be used with a compatible window decor layout");
        }
        this.f1054a = rVar.getContext();
        boolean z5 = (this.f1059f.n() & 4) != 0;
        if (z5) {
            this.f1065l = true;
        }
        androidx.appcompat.view.a aVarB = androidx.appcompat.view.a.b(this.f1054a);
        v(aVarB.a() || z5);
        K(aVarB.g());
        TypedArray typedArrayObtainStyledAttributes = this.f1054a.obtainStyledAttributes(null, i.j.ActionBar, i.a.actionBarStyle, 0);
        if (typedArrayObtainStyledAttributes.getBoolean(i.j.ActionBar_hideOnContentScroll, false)) {
            L(true);
        }
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(i.j.ActionBar_elevation, 0);
        if (dimensionPixelSize != 0) {
            J(dimensionPixelSize);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    private void K(boolean z5) {
        this.f1071r = z5;
        if (z5) {
            this.f1058e.setTabContainer(null);
            this.f1059f.t(this.f1062i);
        } else {
            this.f1059f.t(null);
            this.f1058e.setTabContainer(this.f1062i);
        }
        boolean z6 = F() == 2;
        ScrollingTabContainerView scrollingTabContainerView = this.f1062i;
        if (scrollingTabContainerView != null) {
            if (z6) {
                scrollingTabContainerView.setVisibility(0);
                ActionBarOverlayLayout actionBarOverlayLayout = this.f1057d;
                if (actionBarOverlayLayout != null) {
                    r0.k0(actionBarOverlayLayout);
                }
            } else {
                scrollingTabContainerView.setVisibility(8);
            }
        }
        this.f1059f.l(!this.f1071r && z6);
        this.f1057d.setHasNonEmbeddedTabs(!this.f1071r && z6);
    }

    private boolean M() {
        return this.f1058e.isLaidOut();
    }

    private void N() {
        if (this.f1076w) {
            return;
        }
        this.f1076w = true;
        ActionBarOverlayLayout actionBarOverlayLayout = this.f1057d;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setShowingForActionMode(true);
        }
        O(false);
    }

    private void O(boolean z5) {
        if (A(this.f1074u, this.f1075v, this.f1076w)) {
            if (this.f1077x) {
                return;
            }
            this.f1077x = true;
            D(z5);
            return;
        }
        if (this.f1077x) {
            this.f1077x = false;
            C(z5);
        }
    }

    void B() {
        androidx.appcompat.view.b.a aVar = this.f1068o;
        if (aVar != null) {
            aVar.d(this.f1067n);
            this.f1067n = null;
            this.f1068o = null;
        }
    }

    public void C(boolean z5) {
        View view;
        androidx.appcompat.view.h hVar = this.f1078y;
        if (hVar != null) {
            hVar.a();
        }
        if (this.f1072s != 0 || (!this.f1079z && !z5)) {
            this.B.onAnimationEnd(null);
            return;
        }
        this.f1058e.setAlpha(1.0f);
        this.f1058e.setTransitioning(true);
        androidx.appcompat.view.h hVar2 = new androidx.appcompat.view.h();
        float f6 = -this.f1058e.getHeight();
        if (z5) {
            int[] iArr = {0, 0};
            this.f1058e.getLocationInWindow(iArr);
            f6 -= iArr[1];
        }
        b1 b1VarM = r0.e(this.f1058e).m(f6);
        b1VarM.j(this.D);
        hVar2.c(b1VarM);
        if (this.f1073t && (view = this.f1061h) != null) {
            hVar2.c(r0.e(view).m(f6));
        }
        hVar2.f(E);
        hVar2.e(250L);
        hVar2.g(this.B);
        this.f1078y = hVar2;
        hVar2.h();
    }

    public void D(boolean z5) {
        View view;
        View view2;
        androidx.appcompat.view.h hVar = this.f1078y;
        if (hVar != null) {
            hVar.a();
        }
        this.f1058e.setVisibility(0);
        if (this.f1072s == 0 && (this.f1079z || z5)) {
            this.f1058e.setTranslationY(0.0f);
            float f6 = -this.f1058e.getHeight();
            if (z5) {
                int[] iArr = {0, 0};
                this.f1058e.getLocationInWindow(iArr);
                f6 -= iArr[1];
            }
            this.f1058e.setTranslationY(f6);
            androidx.appcompat.view.h hVar2 = new androidx.appcompat.view.h();
            b1 b1VarM = r0.e(this.f1058e).m(0.0f);
            b1VarM.j(this.D);
            hVar2.c(b1VarM);
            if (this.f1073t && (view2 = this.f1061h) != null) {
                view2.setTranslationY(f6);
                hVar2.c(r0.e(this.f1061h).m(0.0f));
            }
            hVar2.f(F);
            hVar2.e(250L);
            hVar2.g(this.C);
            this.f1078y = hVar2;
            hVar2.h();
        } else {
            this.f1058e.setAlpha(1.0f);
            this.f1058e.setTranslationY(0.0f);
            if (this.f1073t && (view = this.f1061h) != null) {
                view.setTranslationY(0.0f);
            }
            this.C.onAnimationEnd(null);
        }
        ActionBarOverlayLayout actionBarOverlayLayout = this.f1057d;
        if (actionBarOverlayLayout != null) {
            r0.k0(actionBarOverlayLayout);
        }
    }

    public int F() {
        return this.f1059f.j();
    }

    public void I(int i6, int i7) {
        int iN = this.f1059f.n();
        if ((i7 & 4) != 0) {
            this.f1065l = true;
        }
        this.f1059f.i((i6 & i7) | ((~i7) & iN));
    }

    public void J(float f6) {
        r0.u0(this.f1058e, f6);
    }

    public void L(boolean z5) {
        if (z5 && !this.f1057d.r()) {
            throw new IllegalStateException("Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to enable hide on content scroll");
        }
        this.A = z5;
        this.f1057d.setHideOnContentScrollEnabled(z5);
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void a() {
        if (this.f1075v) {
            this.f1075v = false;
            O(true);
        }
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void b() {
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void c() {
        if (this.f1075v) {
            return;
        }
        this.f1075v = true;
        O(true);
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void d() {
        androidx.appcompat.view.h hVar = this.f1078y;
        if (hVar != null) {
            hVar.a();
            this.f1078y = null;
        }
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void e(boolean z5) {
        this.f1073t = z5;
    }

    @Override // androidx.appcompat.app.a
    public boolean g() {
        androidx.appcompat.widget.r rVar = this.f1059f;
        if (rVar == null || !rVar.h()) {
            return false;
        }
        this.f1059f.collapseActionView();
        return true;
    }

    @Override // androidx.appcompat.app.a
    public void h(boolean z5) {
        if (z5 == this.f1069p) {
            return;
        }
        this.f1069p = z5;
        int size = this.f1070q.size();
        for (int i6 = 0; i6 < size; i6++) {
            this.f1070q.get(i6).onMenuVisibilityChanged(z5);
        }
    }

    @Override // androidx.appcompat.app.a
    public int i() {
        return this.f1059f.n();
    }

    @Override // androidx.appcompat.app.a
    public Context j() {
        if (this.f1055b == null) {
            TypedValue typedValue = new TypedValue();
            this.f1054a.getTheme().resolveAttribute(i.a.actionBarWidgetTheme, typedValue, true);
            int i6 = typedValue.resourceId;
            if (i6 != 0) {
                this.f1055b = new ContextThemeWrapper(this.f1054a, i6);
            } else {
                this.f1055b = this.f1054a;
            }
        }
        return this.f1055b;
    }

    @Override // androidx.appcompat.app.a
    public void k() {
        if (this.f1074u) {
            return;
        }
        this.f1074u = true;
        O(false);
    }

    @Override // androidx.appcompat.app.a
    public void m(Configuration configuration) {
        K(androidx.appcompat.view.a.b(this.f1054a).g());
    }

    @Override // androidx.appcompat.app.a
    public boolean o(int i6, KeyEvent keyEvent) {
        Menu menuE;
        d dVar = this.f1066m;
        if (dVar == null || (menuE = dVar.e()) == null) {
            return false;
        }
        menuE.setQwertyMode(KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1);
        return menuE.performShortcut(i6, keyEvent, 0);
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void onWindowVisibilityChanged(int i6) {
        this.f1072s = i6;
    }

    @Override // androidx.appcompat.app.a
    public void r(boolean z5) {
        if (this.f1065l) {
            return;
        }
        s(z5);
    }

    @Override // androidx.appcompat.app.a
    public void s(boolean z5) {
        I(z5 ? 4 : 0, 4);
    }

    @Override // androidx.appcompat.app.a
    public void t(boolean z5) {
        I(z5 ? 2 : 0, 2);
    }

    @Override // androidx.appcompat.app.a
    public void u(boolean z5) {
        I(z5 ? 8 : 0, 8);
    }

    @Override // androidx.appcompat.app.a
    public void v(boolean z5) {
        this.f1059f.s(z5);
    }

    @Override // androidx.appcompat.app.a
    public void w(boolean z5) {
        androidx.appcompat.view.h hVar;
        this.f1079z = z5;
        if (z5 || (hVar = this.f1078y) == null) {
            return;
        }
        hVar.a();
    }

    @Override // androidx.appcompat.app.a
    public void x(CharSequence charSequence) {
        this.f1059f.setWindowTitle(charSequence);
    }

    @Override // androidx.appcompat.app.a
    public androidx.appcompat.view.b y(androidx.appcompat.view.b.a aVar) {
        d dVar = this.f1066m;
        if (dVar != null) {
            dVar.c();
        }
        this.f1057d.setHideOnContentScrollEnabled(false);
        this.f1060g.k();
        d dVar2 = new d(this.f1060g.getContext(), aVar);
        if (!dVar2.t()) {
            return null;
        }
        this.f1066m = dVar2;
        dVar2.k();
        this.f1060g.h(dVar2);
        z(true);
        return dVar2;
    }

    public void z(boolean z5) {
        b1 b1VarF;
        b1 b1VarF2;
        if (z5) {
            N();
        } else {
            G();
        }
        if (!M()) {
            if (z5) {
                this.f1059f.setVisibility(4);
                this.f1060g.setVisibility(0);
                return;
            } else {
                this.f1059f.setVisibility(0);
                this.f1060g.setVisibility(8);
                return;
            }
        }
        if (z5) {
            b1VarF = this.f1059f.q(4, 100L);
            b1VarF2 = this.f1060g.f(0, 200L);
        } else {
            b1 b1VarQ = this.f1059f.q(0, 200L);
            b1VarF = this.f1060g.f(8, 100L);
            b1VarF2 = b1VarQ;
        }
        androidx.appcompat.view.h hVar = new androidx.appcompat.view.h();
        hVar.d(b1VarF, b1VarF2);
        hVar.h();
    }

    public z(Dialog dialog) {
        H(dialog.getWindow().getDecorView());
    }
}
