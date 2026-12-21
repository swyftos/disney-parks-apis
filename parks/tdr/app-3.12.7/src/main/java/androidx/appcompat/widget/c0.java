package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import androidx.appcompat.R$attr;
import androidx.appcompat.R$drawable;
import androidx.appcompat.R$id;
import androidx.appcompat.R$string;
import androidx.appcompat.R$styleable;

/* JADX INFO: compiled from: ToolbarWidgetWrapper.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class c0 implements F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Toolbar f16387a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f16388b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private View f16389c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private View f16390d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Drawable f16391e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Drawable f16392f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Drawable f16393g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f16394h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    CharSequence f16395i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private CharSequence f16396j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private CharSequence f16397k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    Window.Callback f16398l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    boolean f16399m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private C2249c f16400n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f16401o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f16402p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Drawable f16403q;

    /* JADX INFO: compiled from: ToolbarWidgetWrapper.java */
    class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final androidx.appcompat.view.menu.a f16404a;

        a() {
            this.f16404a = new androidx.appcompat.view.menu.a(c0.this.f16387a.getContext(), 0, R.id.home, 0, 0, c0.this.f16395i);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            c0 c0Var = c0.this;
            Window.Callback callback = c0Var.f16398l;
            if (callback == null || !c0Var.f16399m) {
                return;
            }
            callback.onMenuItemSelected(0, this.f16404a);
        }
    }

    /* JADX INFO: compiled from: ToolbarWidgetWrapper.java */
    class b extends p159m0.c0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f16406a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f16407b;

        b(int i10) {
            this.f16407b = i10;
        }

        @Override // p159m0.c0, p159m0.b0
        public void a(View view) {
            this.f16406a = true;
        }

        @Override // p159m0.b0
        public void b(View view) {
            if (this.f16406a) {
                return;
            }
            c0.this.f16387a.setVisibility(this.f16407b);
        }

        @Override // p159m0.c0, p159m0.b0
        public void c(View view) {
            c0.this.f16387a.setVisibility(0);
        }
    }

    public c0(Toolbar toolbar, boolean z10) {
        this(toolbar, z10, R$string.abc_action_bar_up_description, R$drawable.abc_ic_ab_back_material);
    }

    private void F(CharSequence charSequence) {
        this.f16395i = charSequence;
        if ((this.f16388b & 8) != 0) {
            this.f16387a.setTitle(charSequence);
            if (this.f16394h) {
                p159m0.Q.n0(this.f16387a.getRootView(), charSequence);
            }
        }
    }

    private void G() {
        if ((this.f16388b & 4) != 0) {
            if (TextUtils.isEmpty(this.f16397k)) {
                this.f16387a.setNavigationContentDescription(this.f16402p);
            } else {
                this.f16387a.setNavigationContentDescription(this.f16397k);
            }
        }
    }

    private void H() {
        if ((this.f16388b & 4) == 0) {
            this.f16387a.setNavigationIcon((Drawable) null);
            return;
        }
        Toolbar toolbar = this.f16387a;
        Drawable drawable = this.f16393g;
        if (drawable == null) {
            drawable = this.f16403q;
        }
        toolbar.setNavigationIcon(drawable);
    }

    private void I() {
        Drawable drawable;
        int i10 = this.f16388b;
        if ((i10 & 2) == 0) {
            drawable = null;
        } else if ((i10 & 1) == 0 || (drawable = this.f16392f) == null) {
            drawable = this.f16391e;
        }
        this.f16387a.setLogo(drawable);
    }

    private int x() {
        if (this.f16387a.getNavigationIcon() == null) {
            return 11;
        }
        this.f16403q = this.f16387a.getNavigationIcon();
        return 15;
    }

    public void A(Drawable drawable) {
        this.f16392f = drawable;
        I();
    }

    public void B(int i10) {
        C(i10 == 0 ? null : getContext().getString(i10));
    }

    public void C(CharSequence charSequence) {
        this.f16397k = charSequence;
        G();
    }

    public void D(Drawable drawable) {
        this.f16393g = drawable;
        H();
    }

    public void E(CharSequence charSequence) {
        this.f16396j = charSequence;
        if ((this.f16388b & 8) != 0) {
            this.f16387a.setSubtitle(charSequence);
        }
    }

    @Override // androidx.appcompat.widget.F
    public boolean a() {
        return this.f16387a.d();
    }

    @Override // androidx.appcompat.widget.F
    public boolean b() {
        return this.f16387a.w();
    }

    @Override // androidx.appcompat.widget.F
    public boolean c() {
        return this.f16387a.Q();
    }

    @Override // androidx.appcompat.widget.F
    public void collapseActionView() {
        this.f16387a.e();
    }

    @Override // androidx.appcompat.widget.F
    public void d(Menu menu, androidx.appcompat.view.menu.m.a aVar) {
        if (this.f16400n == null) {
            C2249c c2249c = new C2249c(this.f16387a.getContext());
            this.f16400n = c2249c;
            c2249c.p(R$id.action_menu_presenter);
        }
        this.f16400n.e(aVar);
        this.f16387a.K((androidx.appcompat.view.menu.g) menu, this.f16400n);
    }

    @Override // androidx.appcompat.widget.F
    public boolean e() {
        return this.f16387a.B();
    }

    @Override // androidx.appcompat.widget.F
    public void f() {
        this.f16399m = true;
    }

    @Override // androidx.appcompat.widget.F
    public boolean g() {
        return this.f16387a.A();
    }

    @Override // androidx.appcompat.widget.F
    public Context getContext() {
        return this.f16387a.getContext();
    }

    @Override // androidx.appcompat.widget.F
    public CharSequence getTitle() {
        return this.f16387a.getTitle();
    }

    @Override // androidx.appcompat.widget.F
    public boolean h() {
        return this.f16387a.v();
    }

    @Override // androidx.appcompat.widget.F
    public void i(int i10) {
        View view;
        int i11 = this.f16388b ^ i10;
        this.f16388b = i10;
        if (i11 != 0) {
            if ((i11 & 4) != 0) {
                if ((i10 & 4) != 0) {
                    G();
                }
                H();
            }
            if ((i11 & 3) != 0) {
                I();
            }
            if ((i11 & 8) != 0) {
                if ((i10 & 8) != 0) {
                    this.f16387a.setTitle(this.f16395i);
                    this.f16387a.setSubtitle(this.f16396j);
                } else {
                    this.f16387a.setTitle((CharSequence) null);
                    this.f16387a.setSubtitle((CharSequence) null);
                }
            }
            if ((i11 & 16) == 0 || (view = this.f16390d) == null) {
                return;
            }
            if ((i10 & 16) != 0) {
                this.f16387a.addView(view);
            } else {
                this.f16387a.removeView(view);
            }
        }
    }

    @Override // androidx.appcompat.widget.F
    public Menu j() {
        return this.f16387a.getMenu();
    }

    @Override // androidx.appcompat.widget.F
    public int k() {
        return this.f16401o;
    }

    @Override // androidx.appcompat.widget.F
    public p159m0.a0 l(int i10, long j10) {
        return p159m0.Q.e(this.f16387a).b(i10 == 0 ? 1.0f : 0.0f).g(j10).i(new b(i10));
    }

    @Override // androidx.appcompat.widget.F
    public ViewGroup m() {
        return this.f16387a;
    }

    @Override // androidx.appcompat.widget.F
    public void o() {
        Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
    }

    @Override // androidx.appcompat.widget.F
    public void p(boolean z10) {
        this.f16387a.setCollapsible(z10);
    }

    @Override // androidx.appcompat.widget.F
    public void q() {
        this.f16387a.f();
    }

    @Override // androidx.appcompat.widget.F
    public void r(Q q10) {
        View view = this.f16389c;
        if (view != null) {
            ViewParent parent = view.getParent();
            Toolbar toolbar = this.f16387a;
            if (parent == toolbar) {
                toolbar.removeView(this.f16389c);
            }
        }
        this.f16389c = q10;
        if (q10 == null || this.f16401o != 2) {
            return;
        }
        this.f16387a.addView(q10, 0);
        Toolbar.g gVar = (Toolbar.g) this.f16389c.getLayoutParams();
        ((ViewGroup.MarginLayoutParams) gVar).width = -2;
        ((ViewGroup.MarginLayoutParams) gVar).height = -2;
        gVar.f15336a = 8388691;
        q10.setAllowCollapse(true);
    }

    @Override // androidx.appcompat.widget.F
    public void s(int i10) {
        A(i10 != 0 ? p053e.a.b(getContext(), i10) : null);
    }

    @Override // androidx.appcompat.widget.F
    public void setIcon(int i10) {
        setIcon(i10 != 0 ? p053e.a.b(getContext(), i10) : null);
    }

    @Override // androidx.appcompat.widget.F
    public void setTitle(CharSequence charSequence) {
        this.f16394h = true;
        F(charSequence);
    }

    @Override // androidx.appcompat.widget.F
    public void setWindowCallback(Window.Callback callback) {
        this.f16398l = callback;
    }

    @Override // androidx.appcompat.widget.F
    public void setWindowTitle(CharSequence charSequence) {
        if (this.f16394h) {
            return;
        }
        F(charSequence);
    }

    @Override // androidx.appcompat.widget.F
    public void t(androidx.appcompat.view.menu.m.a aVar, androidx.appcompat.view.menu.g.a aVar2) {
        this.f16387a.L(aVar, aVar2);
    }

    @Override // androidx.appcompat.widget.F
    public void u(int i10) {
        this.f16387a.setVisibility(i10);
    }

    @Override // androidx.appcompat.widget.F
    public int v() {
        return this.f16388b;
    }

    @Override // androidx.appcompat.widget.F
    public void w() {
        Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
    }

    public void y(View view) {
        View view2 = this.f16390d;
        if (view2 != null && (this.f16388b & 16) != 0) {
            this.f16387a.removeView(view2);
        }
        this.f16390d = view;
        if (view == null || (this.f16388b & 16) == 0) {
            return;
        }
        this.f16387a.addView(view);
    }

    public void z(int i10) {
        if (i10 == this.f16402p) {
            return;
        }
        this.f16402p = i10;
        if (TextUtils.isEmpty(this.f16387a.getNavigationContentDescription())) {
            B(this.f16402p);
        }
    }

    public c0(Toolbar toolbar, boolean z10, int i10, int i11) {
        Drawable drawable;
        this.f16401o = 0;
        this.f16402p = 0;
        this.f16387a = toolbar;
        this.f16395i = toolbar.getTitle();
        this.f16396j = toolbar.getSubtitle();
        this.f16394h = this.f16395i != null;
        this.f16393g = toolbar.getNavigationIcon();
        Y yV = Y.v(toolbar.getContext(), null, R$styleable.ActionBar, R$attr.actionBarStyle, 0);
        this.f16403q = yV.g(R$styleable.ActionBar_homeAsUpIndicator);
        if (z10) {
            CharSequence charSequenceP = yV.p(R$styleable.ActionBar_title);
            if (!TextUtils.isEmpty(charSequenceP)) {
                setTitle(charSequenceP);
            }
            CharSequence charSequenceP2 = yV.p(R$styleable.ActionBar_subtitle);
            if (!TextUtils.isEmpty(charSequenceP2)) {
                E(charSequenceP2);
            }
            Drawable drawableG = yV.g(R$styleable.ActionBar_logo);
            if (drawableG != null) {
                A(drawableG);
            }
            Drawable drawableG2 = yV.g(R$styleable.ActionBar_icon);
            if (drawableG2 != null) {
                setIcon(drawableG2);
            }
            if (this.f16393g == null && (drawable = this.f16403q) != null) {
                D(drawable);
            }
            i(yV.k(R$styleable.ActionBar_displayOptions, 0));
            int iN = yV.n(R$styleable.ActionBar_customNavigationLayout, 0);
            if (iN != 0) {
                y(LayoutInflater.from(this.f16387a.getContext()).inflate(iN, (ViewGroup) this.f16387a, false));
                i(this.f16388b | 16);
            }
            int iM = yV.m(R$styleable.ActionBar_height, 0);
            if (iM > 0) {
                ViewGroup.LayoutParams layoutParams = this.f16387a.getLayoutParams();
                layoutParams.height = iM;
                this.f16387a.setLayoutParams(layoutParams);
            }
            int iE = yV.e(R$styleable.ActionBar_contentInsetStart, -1);
            int iE2 = yV.e(R$styleable.ActionBar_contentInsetEnd, -1);
            if (iE >= 0 || iE2 >= 0) {
                this.f16387a.J(Math.max(iE, 0), Math.max(iE2, 0));
            }
            int iN2 = yV.n(R$styleable.ActionBar_titleTextStyle, 0);
            if (iN2 != 0) {
                Toolbar toolbar2 = this.f16387a;
                toolbar2.N(toolbar2.getContext(), iN2);
            }
            int iN3 = yV.n(R$styleable.ActionBar_subtitleTextStyle, 0);
            if (iN3 != 0) {
                Toolbar toolbar3 = this.f16387a;
                toolbar3.M(toolbar3.getContext(), iN3);
            }
            int iN4 = yV.n(R$styleable.ActionBar_popupTheme, 0);
            if (iN4 != 0) {
                this.f16387a.setPopupTheme(iN4);
            }
        } else {
            this.f16388b = x();
        }
        yV.w();
        z(i10);
        this.f16397k = this.f16387a.getNavigationContentDescription();
        this.f16387a.setNavigationOnClickListener(new a());
    }

    @Override // androidx.appcompat.widget.F
    public void setIcon(Drawable drawable) {
        this.f16391e = drawable;
        I();
    }

    @Override // androidx.appcompat.widget.F
    public void n(boolean z10) {
    }
}
