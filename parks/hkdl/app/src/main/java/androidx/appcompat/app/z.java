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
import androidx.core.view.a1;
import androidx.core.view.b1;
import androidx.core.view.c1;
import androidx.core.view.d1;
import androidx.core.view.q0;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class z extends androidx.appcompat.app.a implements ActionBarOverlayLayout.d {
    private static final Interpolator E = new AccelerateInterpolator();
    private static final Interpolator F = new DecelerateInterpolator();
    boolean A;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Context f1137a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f1138b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Activity f1139c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    ActionBarOverlayLayout f1140d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    ActionBarContainer f1141e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    androidx.appcompat.widget.r f1142f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    ActionBarContextView f1143g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    View f1144h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    ScrollingTabContainerView f1145i;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f1148l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    d f1149m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    androidx.appcompat.view.b f1150n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    androidx.appcompat.view.b.a f1151o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f1152p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f1154r;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    boolean f1157u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    boolean f1158v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f1159w;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    androidx.appcompat.view.h f1161y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f1162z;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private ArrayList<Object> f1146j = new ArrayList<>();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f1147k = -1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private ArrayList<androidx.appcompat.app.a.b> f1153q = new ArrayList<>();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f1155s = 0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    boolean f1156t = true;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f1160x = true;
    final b1 B = new a();
    final b1 C = new b();
    final d1 D = new c();

    class a extends c1 {
        a() {
        }

        @Override // androidx.core.view.b1
        public void onAnimationEnd(View view) {
            View view2;
            z zVar = z.this;
            if (zVar.f1156t && (view2 = zVar.f1144h) != null) {
                view2.setTranslationY(0.0f);
                z.this.f1141e.setTranslationY(0.0f);
            }
            z.this.f1141e.setVisibility(8);
            z.this.f1141e.setTransitioning(false);
            z zVar2 = z.this;
            zVar2.f1161y = null;
            zVar2.B();
            ActionBarOverlayLayout actionBarOverlayLayout = z.this.f1140d;
            if (actionBarOverlayLayout != null) {
                q0.i0(actionBarOverlayLayout);
            }
        }
    }

    class b extends c1 {
        b() {
        }

        @Override // androidx.core.view.b1
        public void onAnimationEnd(View view) {
            z zVar = z.this;
            zVar.f1161y = null;
            zVar.f1141e.requestLayout();
        }
    }

    class c implements d1 {
        c() {
        }

        @Override // androidx.core.view.d1
        public void a(View view) {
            ((View) z.this.f1141e.getParent()).invalidate();
        }
    }

    public class d extends androidx.appcompat.view.b implements androidx.appcompat.view.menu.f.a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Context f1166c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final androidx.appcompat.view.menu.f f1167d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private androidx.appcompat.view.b.a f1168e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private WeakReference<View> f1169f;

        public d(Context context, androidx.appcompat.view.b.a aVar) {
            this.f1166c = context;
            this.f1168e = aVar;
            androidx.appcompat.view.menu.f fVarT = new androidx.appcompat.view.menu.f(context).T(1);
            this.f1167d = fVarT;
            fVarT.S(this);
        }

        @Override // androidx.appcompat.view.menu.f.a
        public boolean a(androidx.appcompat.view.menu.f fVar, MenuItem menuItem) {
            androidx.appcompat.view.b.a aVar = this.f1168e;
            if (aVar != null) {
                return aVar.b(this, menuItem);
            }
            return false;
        }

        @Override // androidx.appcompat.view.menu.f.a
        public void b(androidx.appcompat.view.menu.f fVar) {
            if (this.f1168e == null) {
                return;
            }
            k();
            z.this.f1143g.l();
        }

        @Override // androidx.appcompat.view.b
        public void c() {
            z zVar = z.this;
            if (zVar.f1149m != this) {
                return;
            }
            if (z.A(zVar.f1157u, zVar.f1158v, false)) {
                this.f1168e.d(this);
            } else {
                z zVar2 = z.this;
                zVar2.f1150n = this;
                zVar2.f1151o = this.f1168e;
            }
            this.f1168e = null;
            z.this.z(false);
            z.this.f1143g.g();
            z zVar3 = z.this;
            zVar3.f1140d.setHideOnContentScrollEnabled(zVar3.A);
            z.this.f1149m = null;
        }

        @Override // androidx.appcompat.view.b
        public View d() {
            WeakReference<View> weakReference = this.f1169f;
            if (weakReference != null) {
                return weakReference.get();
            }
            return null;
        }

        @Override // androidx.appcompat.view.b
        public Menu e() {
            return this.f1167d;
        }

        @Override // androidx.appcompat.view.b
        public MenuInflater f() {
            return new androidx.appcompat.view.g(this.f1166c);
        }

        @Override // androidx.appcompat.view.b
        public CharSequence g() {
            return z.this.f1143g.getSubtitle();
        }

        @Override // androidx.appcompat.view.b
        public CharSequence i() {
            return z.this.f1143g.getTitle();
        }

        @Override // androidx.appcompat.view.b
        public void k() {
            if (z.this.f1149m != this) {
                return;
            }
            this.f1167d.e0();
            try {
                this.f1168e.c(this, this.f1167d);
            } finally {
                this.f1167d.d0();
            }
        }

        @Override // androidx.appcompat.view.b
        public boolean l() {
            return z.this.f1143g.j();
        }

        @Override // androidx.appcompat.view.b
        public void m(View view) {
            z.this.f1143g.setCustomView(view);
            this.f1169f = new WeakReference<>(view);
        }

        @Override // androidx.appcompat.view.b
        public void n(int i6) {
            o(z.this.f1137a.getResources().getString(i6));
        }

        @Override // androidx.appcompat.view.b
        public void o(CharSequence charSequence) {
            z.this.f1143g.setSubtitle(charSequence);
        }

        @Override // androidx.appcompat.view.b
        public void q(int i6) {
            r(z.this.f1137a.getResources().getString(i6));
        }

        @Override // androidx.appcompat.view.b
        public void r(CharSequence charSequence) {
            z.this.f1143g.setTitle(charSequence);
        }

        @Override // androidx.appcompat.view.b
        public void s(boolean z6) {
            super.s(z6);
            z.this.f1143g.setTitleOptional(z6);
        }

        public boolean t() {
            this.f1167d.e0();
            try {
                return this.f1168e.a(this, this.f1167d);
            } finally {
                this.f1167d.d0();
            }
        }
    }

    public z(Activity activity, boolean z6) {
        this.f1139c = activity;
        View decorView = activity.getWindow().getDecorView();
        H(decorView);
        if (z6) {
            return;
        }
        this.f1144h = decorView.findViewById(R.id.content);
    }

    static boolean A(boolean z6, boolean z7, boolean z8) {
        if (z8) {
            return true;
        }
        return (z6 || z7) ? false : true;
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
        if (this.f1159w) {
            this.f1159w = false;
            ActionBarOverlayLayout actionBarOverlayLayout = this.f1140d;
            if (actionBarOverlayLayout != null) {
                actionBarOverlayLayout.setShowingForActionMode(false);
            }
            O(false);
        }
    }

    private void H(View view) {
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) view.findViewById(i.f.f16849p);
        this.f1140d = actionBarOverlayLayout;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setActionBarVisibilityCallback(this);
        }
        this.f1142f = E(view.findViewById(i.f.f16834a));
        this.f1143g = (ActionBarContextView) view.findViewById(i.f.f16839f);
        ActionBarContainer actionBarContainer = (ActionBarContainer) view.findViewById(i.f.f16836c);
        this.f1141e = actionBarContainer;
        androidx.appcompat.widget.r rVar = this.f1142f;
        if (rVar == null || this.f1143g == null || actionBarContainer == null) {
            throw new IllegalStateException(getClass().getSimpleName() + " can only be used with a compatible window decor layout");
        }
        this.f1137a = rVar.getContext();
        boolean z6 = (this.f1142f.n() & 4) != 0;
        if (z6) {
            this.f1148l = true;
        }
        androidx.appcompat.view.a aVarB = androidx.appcompat.view.a.b(this.f1137a);
        u(aVarB.a() || z6);
        K(aVarB.g());
        TypedArray typedArrayObtainStyledAttributes = this.f1137a.obtainStyledAttributes(null, i.j.f16901a, i.a.f16764c, 0);
        if (typedArrayObtainStyledAttributes.getBoolean(i.j.f16951k, false)) {
            L(true);
        }
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(i.j.f16941i, 0);
        if (dimensionPixelSize != 0) {
            J(dimensionPixelSize);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    private void K(boolean z6) {
        this.f1154r = z6;
        if (z6) {
            this.f1141e.setTabContainer(null);
            this.f1142f.t(this.f1145i);
        } else {
            this.f1142f.t(null);
            this.f1141e.setTabContainer(this.f1145i);
        }
        boolean z7 = F() == 2;
        ScrollingTabContainerView scrollingTabContainerView = this.f1145i;
        if (scrollingTabContainerView != null) {
            if (z7) {
                scrollingTabContainerView.setVisibility(0);
                ActionBarOverlayLayout actionBarOverlayLayout = this.f1140d;
                if (actionBarOverlayLayout != null) {
                    q0.i0(actionBarOverlayLayout);
                }
            } else {
                scrollingTabContainerView.setVisibility(8);
            }
        }
        this.f1142f.l(!this.f1154r && z7);
        this.f1140d.setHasNonEmbeddedTabs(!this.f1154r && z7);
    }

    private boolean M() {
        return this.f1141e.isLaidOut();
    }

    private void N() {
        if (this.f1159w) {
            return;
        }
        this.f1159w = true;
        ActionBarOverlayLayout actionBarOverlayLayout = this.f1140d;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setShowingForActionMode(true);
        }
        O(false);
    }

    private void O(boolean z6) {
        if (A(this.f1157u, this.f1158v, this.f1159w)) {
            if (this.f1160x) {
                return;
            }
            this.f1160x = true;
            D(z6);
            return;
        }
        if (this.f1160x) {
            this.f1160x = false;
            C(z6);
        }
    }

    void B() {
        androidx.appcompat.view.b.a aVar = this.f1151o;
        if (aVar != null) {
            aVar.d(this.f1150n);
            this.f1150n = null;
            this.f1151o = null;
        }
    }

    public void C(boolean z6) {
        View view;
        androidx.appcompat.view.h hVar = this.f1161y;
        if (hVar != null) {
            hVar.a();
        }
        if (this.f1155s != 0 || (!this.f1162z && !z6)) {
            this.B.onAnimationEnd(null);
            return;
        }
        this.f1141e.setAlpha(1.0f);
        this.f1141e.setTransitioning(true);
        androidx.appcompat.view.h hVar2 = new androidx.appcompat.view.h();
        float f6 = -this.f1141e.getHeight();
        if (z6) {
            int[] iArr = {0, 0};
            this.f1141e.getLocationInWindow(iArr);
            f6 -= iArr[1];
        }
        a1 a1VarM = q0.e(this.f1141e).m(f6);
        a1VarM.j(this.D);
        hVar2.c(a1VarM);
        if (this.f1156t && (view = this.f1144h) != null) {
            hVar2.c(q0.e(view).m(f6));
        }
        hVar2.f(E);
        hVar2.e(250L);
        hVar2.g(this.B);
        this.f1161y = hVar2;
        hVar2.h();
    }

    public void D(boolean z6) {
        View view;
        View view2;
        androidx.appcompat.view.h hVar = this.f1161y;
        if (hVar != null) {
            hVar.a();
        }
        this.f1141e.setVisibility(0);
        if (this.f1155s == 0 && (this.f1162z || z6)) {
            this.f1141e.setTranslationY(0.0f);
            float f6 = -this.f1141e.getHeight();
            if (z6) {
                int[] iArr = {0, 0};
                this.f1141e.getLocationInWindow(iArr);
                f6 -= iArr[1];
            }
            this.f1141e.setTranslationY(f6);
            androidx.appcompat.view.h hVar2 = new androidx.appcompat.view.h();
            a1 a1VarM = q0.e(this.f1141e).m(0.0f);
            a1VarM.j(this.D);
            hVar2.c(a1VarM);
            if (this.f1156t && (view2 = this.f1144h) != null) {
                view2.setTranslationY(f6);
                hVar2.c(q0.e(this.f1144h).m(0.0f));
            }
            hVar2.f(F);
            hVar2.e(250L);
            hVar2.g(this.C);
            this.f1161y = hVar2;
            hVar2.h();
        } else {
            this.f1141e.setAlpha(1.0f);
            this.f1141e.setTranslationY(0.0f);
            if (this.f1156t && (view = this.f1144h) != null) {
                view.setTranslationY(0.0f);
            }
            this.C.onAnimationEnd(null);
        }
        ActionBarOverlayLayout actionBarOverlayLayout = this.f1140d;
        if (actionBarOverlayLayout != null) {
            q0.i0(actionBarOverlayLayout);
        }
    }

    public int F() {
        return this.f1142f.j();
    }

    public void I(int i6, int i7) {
        int iN = this.f1142f.n();
        if ((i7 & 4) != 0) {
            this.f1148l = true;
        }
        this.f1142f.i((i6 & i7) | ((~i7) & iN));
    }

    public void J(float f6) {
        q0.s0(this.f1141e, f6);
    }

    public void L(boolean z6) {
        if (z6 && !this.f1140d.x()) {
            throw new IllegalStateException("Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to enable hide on content scroll");
        }
        this.A = z6;
        this.f1140d.setHideOnContentScrollEnabled(z6);
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void a() {
        if (this.f1158v) {
            this.f1158v = false;
            O(true);
        }
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void b() {
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void c() {
        if (this.f1158v) {
            return;
        }
        this.f1158v = true;
        O(true);
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void d() {
        androidx.appcompat.view.h hVar = this.f1161y;
        if (hVar != null) {
            hVar.a();
            this.f1161y = null;
        }
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void e(boolean z6) {
        this.f1156t = z6;
    }

    @Override // androidx.appcompat.app.a
    public boolean g() {
        androidx.appcompat.widget.r rVar = this.f1142f;
        if (rVar == null || !rVar.h()) {
            return false;
        }
        this.f1142f.collapseActionView();
        return true;
    }

    @Override // androidx.appcompat.app.a
    public void h(boolean z6) {
        if (z6 == this.f1152p) {
            return;
        }
        this.f1152p = z6;
        int size = this.f1153q.size();
        for (int i6 = 0; i6 < size; i6++) {
            this.f1153q.get(i6).a(z6);
        }
    }

    @Override // androidx.appcompat.app.a
    public int i() {
        return this.f1142f.n();
    }

    @Override // androidx.appcompat.app.a
    public Context j() {
        if (this.f1138b == null) {
            TypedValue typedValue = new TypedValue();
            this.f1137a.getTheme().resolveAttribute(i.a.f16768g, typedValue, true);
            int i6 = typedValue.resourceId;
            if (i6 != 0) {
                this.f1138b = new ContextThemeWrapper(this.f1137a, i6);
            } else {
                this.f1138b = this.f1137a;
            }
        }
        return this.f1138b;
    }

    @Override // androidx.appcompat.app.a
    public void k() {
        if (this.f1157u) {
            return;
        }
        this.f1157u = true;
        O(false);
    }

    @Override // androidx.appcompat.app.a
    public void m(Configuration configuration) {
        K(androidx.appcompat.view.a.b(this.f1137a).g());
    }

    @Override // androidx.appcompat.app.a
    public boolean o(int i6, KeyEvent keyEvent) {
        Menu menuE;
        d dVar = this.f1149m;
        if (dVar == null || (menuE = dVar.e()) == null) {
            return false;
        }
        menuE.setQwertyMode(KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1);
        return menuE.performShortcut(i6, keyEvent, 0);
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void onWindowVisibilityChanged(int i6) {
        this.f1155s = i6;
    }

    @Override // androidx.appcompat.app.a
    public void r(boolean z6) {
        if (this.f1148l) {
            return;
        }
        s(z6);
    }

    @Override // androidx.appcompat.app.a
    public void s(boolean z6) {
        I(z6 ? 4 : 0, 4);
    }

    @Override // androidx.appcompat.app.a
    public void t(boolean z6) {
        I(z6 ? 2 : 0, 2);
    }

    @Override // androidx.appcompat.app.a
    public void u(boolean z6) {
        this.f1142f.s(z6);
    }

    @Override // androidx.appcompat.app.a
    public void v(boolean z6) {
        androidx.appcompat.view.h hVar;
        this.f1162z = z6;
        if (z6 || (hVar = this.f1161y) == null) {
            return;
        }
        hVar.a();
    }

    @Override // androidx.appcompat.app.a
    public void w(CharSequence charSequence) {
        this.f1142f.setTitle(charSequence);
    }

    @Override // androidx.appcompat.app.a
    public void x(CharSequence charSequence) {
        this.f1142f.setWindowTitle(charSequence);
    }

    @Override // androidx.appcompat.app.a
    public androidx.appcompat.view.b y(androidx.appcompat.view.b.a aVar) {
        d dVar = this.f1149m;
        if (dVar != null) {
            dVar.c();
        }
        this.f1140d.setHideOnContentScrollEnabled(false);
        this.f1143g.k();
        d dVar2 = new d(this.f1143g.getContext(), aVar);
        if (!dVar2.t()) {
            return null;
        }
        this.f1149m = dVar2;
        dVar2.k();
        this.f1143g.h(dVar2);
        z(true);
        return dVar2;
    }

    public void z(boolean z6) {
        a1 a1VarF;
        a1 a1VarF2;
        if (z6) {
            N();
        } else {
            G();
        }
        if (!M()) {
            if (z6) {
                this.f1142f.setVisibility(4);
                this.f1143g.setVisibility(0);
                return;
            } else {
                this.f1142f.setVisibility(0);
                this.f1143g.setVisibility(8);
                return;
            }
        }
        if (z6) {
            a1VarF = this.f1142f.q(4, 100L);
            a1VarF2 = this.f1143g.f(0, 200L);
        } else {
            a1 a1VarQ = this.f1142f.q(0, 200L);
            a1VarF = this.f1143g.f(8, 100L);
            a1VarF2 = a1VarQ;
        }
        androidx.appcompat.view.h hVar = new androidx.appcompat.view.h();
        hVar.d(a1VarF, a1VarF2);
        hVar.h();
    }

    public z(Dialog dialog) {
        H(dialog.getWindow().getDecorView());
    }
}
