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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class c0 implements F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Toolbar f7035a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f7036b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private View f7037c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private View f7038d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Drawable f7039e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Drawable f7040f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Drawable f7041g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f7042h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    CharSequence f7043i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private CharSequence f7044j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private CharSequence f7045k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    Window.Callback f7046l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    boolean f7047m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private C0776c f7048n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f7049o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f7050p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Drawable f7051q;

    /* JADX INFO: compiled from: ToolbarWidgetWrapper.java */
    class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final androidx.appcompat.view.menu.a f7052a;

        a() {
            this.f7052a = new androidx.appcompat.view.menu.a(c0.this.f7035a.getContext(), 0, R.id.home, 0, 0, c0.this.f7043i);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            c0 c0Var = c0.this;
            Window.Callback callback = c0Var.f7046l;
            if (callback == null || !c0Var.f7047m) {
                return;
            }
            callback.onMenuItemSelected(0, this.f7052a);
        }
    }

    /* JADX INFO: compiled from: ToolbarWidgetWrapper.java */
    class b extends Ta.c0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f7054a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f7055b;

        b(int i5) {
            this.f7055b = i5;
        }

        @Override // Ta.c0, Ta.b0
        public void a(View view) {
            this.f7054a = true;
        }

        @Override // Ta.b0
        public void b(View view) {
            if (this.f7054a) {
                return;
            }
            c0.this.f7035a.setVisibility(this.f7055b);
        }

        @Override // Ta.c0, Ta.b0
        public void c(View view) {
            c0.this.f7035a.setVisibility(0);
        }
    }

    public c0(Toolbar toolbar, boolean z4) {
        this(toolbar, z4, R$string.abc_action_bar_up_description, R$drawable.abc_ic_ab_back_material);
    }

    private void F(CharSequence charSequence) {
        this.f7043i = charSequence;
        if ((this.f7036b & 8) != 0) {
            this.f7035a.setTitle(charSequence);
            if (this.f7042h) {
                Ta.Q.n0(this.f7035a.getRootView(), charSequence);
            }
        }
    }

    private void G() {
        if ((this.f7036b & 4) != 0) {
            if (TextUtils.isEmpty(this.f7045k)) {
                this.f7035a.setNavigationContentDescription(this.f7050p);
            } else {
                this.f7035a.setNavigationContentDescription(this.f7045k);
            }
        }
    }

    private void H() {
        if ((this.f7036b & 4) == 0) {
            this.f7035a.setNavigationIcon((Drawable) null);
            return;
        }
        Toolbar toolbar = this.f7035a;
        Drawable drawable = this.f7041g;
        if (drawable == null) {
            drawable = this.f7051q;
        }
        toolbar.setNavigationIcon(drawable);
    }

    private void I() {
        Drawable drawable;
        int i5 = this.f7036b;
        if ((i5 & 2) == 0) {
            drawable = null;
        } else if ((i5 & 1) == 0 || (drawable = this.f7040f) == null) {
            drawable = this.f7039e;
        }
        this.f7035a.setLogo(drawable);
    }

    private int x() {
        if (this.f7035a.getNavigationIcon() == null) {
            return 11;
        }
        this.f7051q = this.f7035a.getNavigationIcon();
        return 15;
    }

    public void A(Drawable drawable) {
        this.f7040f = drawable;
        I();
    }

    public void B(int i5) {
        C(i5 == 0 ? null : getContext().getString(i5));
    }

    public void C(CharSequence charSequence) {
        this.f7045k = charSequence;
        G();
    }

    public void D(Drawable drawable) {
        this.f7041g = drawable;
        H();
    }

    public void E(CharSequence charSequence) {
        this.f7044j = charSequence;
        if ((this.f7036b & 8) != 0) {
            this.f7035a.setSubtitle(charSequence);
        }
    }

    @Override // androidx.appcompat.widget.F
    public boolean a() {
        return this.f7035a.d();
    }

    @Override // androidx.appcompat.widget.F
    public boolean b() {
        return this.f7035a.w();
    }

    @Override // androidx.appcompat.widget.F
    public boolean c() {
        return this.f7035a.Q();
    }

    @Override // androidx.appcompat.widget.F
    public void collapseActionView() {
        this.f7035a.e();
    }

    @Override // androidx.appcompat.widget.F
    public void d(Menu menu, androidx.appcompat.view.menu.m.a aVar) {
        if (this.f7048n == null) {
            C0776c c0776c = new C0776c(this.f7035a.getContext());
            this.f7048n = c0776c;
            c0776c.p(R$id.action_menu_presenter);
        }
        this.f7048n.e(aVar);
        this.f7035a.K((androidx.appcompat.view.menu.g) menu, this.f7048n);
    }

    @Override // androidx.appcompat.widget.F
    public boolean e() {
        return this.f7035a.B();
    }

    @Override // androidx.appcompat.widget.F
    public void f() {
        this.f7047m = true;
    }

    @Override // androidx.appcompat.widget.F
    public boolean g() {
        return this.f7035a.A();
    }

    @Override // androidx.appcompat.widget.F
    public Context getContext() {
        return this.f7035a.getContext();
    }

    @Override // androidx.appcompat.widget.F
    public CharSequence getTitle() {
        return this.f7035a.getTitle();
    }

    @Override // androidx.appcompat.widget.F
    public boolean h() {
        return this.f7035a.v();
    }

    @Override // androidx.appcompat.widget.F
    public void i(int i5) {
        View view;
        int i6 = this.f7036b ^ i5;
        this.f7036b = i5;
        if (i6 != 0) {
            if ((i6 & 4) != 0) {
                if ((i5 & 4) != 0) {
                    G();
                }
                H();
            }
            if ((i6 & 3) != 0) {
                I();
            }
            if ((i6 & 8) != 0) {
                if ((i5 & 8) != 0) {
                    this.f7035a.setTitle(this.f7043i);
                    this.f7035a.setSubtitle(this.f7044j);
                } else {
                    this.f7035a.setTitle((CharSequence) null);
                    this.f7035a.setSubtitle((CharSequence) null);
                }
            }
            if ((i6 & 16) == 0 || (view = this.f7038d) == null) {
                return;
            }
            if ((i5 & 16) != 0) {
                this.f7035a.addView(view);
            } else {
                this.f7035a.removeView(view);
            }
        }
    }

    @Override // androidx.appcompat.widget.F
    public Menu j() {
        return this.f7035a.getMenu();
    }

    @Override // androidx.appcompat.widget.F
    public int k() {
        return this.f7049o;
    }

    @Override // androidx.appcompat.widget.F
    public Ta.a0 l(int i5, long j5) {
        return Ta.Q.e(this.f7035a).b(i5 == 0 ? 1.0f : 0.0f).g(j5).i(new b(i5));
    }

    @Override // androidx.appcompat.widget.F
    public ViewGroup m() {
        return this.f7035a;
    }

    @Override // androidx.appcompat.widget.F
    public void o() {
        Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
    }

    @Override // androidx.appcompat.widget.F
    public void p(boolean z4) {
        this.f7035a.setCollapsible(z4);
    }

    @Override // androidx.appcompat.widget.F
    public void q() {
        this.f7035a.f();
    }

    @Override // androidx.appcompat.widget.F
    public void r(Q q5) {
        View view = this.f7037c;
        if (view != null) {
            ViewParent parent = view.getParent();
            Toolbar toolbar = this.f7035a;
            if (parent == toolbar) {
                toolbar.removeView(this.f7037c);
            }
        }
        this.f7037c = q5;
        if (q5 == null || this.f7049o != 2) {
            return;
        }
        this.f7035a.addView(q5, 0);
        Toolbar.g gVar = (Toolbar.g) this.f7037c.getLayoutParams();
        ((ViewGroup.MarginLayoutParams) gVar).width = -2;
        ((ViewGroup.MarginLayoutParams) gVar).height = -2;
        gVar.f5984a = 8388691;
        q5.setAllowCollapse(true);
    }

    @Override // androidx.appcompat.widget.F
    public void s(int i5) {
        A(i5 != 0 ? p021e.a.b(getContext(), i5) : null);
    }

    @Override // androidx.appcompat.widget.F
    public void setIcon(int i5) {
        setIcon(i5 != 0 ? p021e.a.b(getContext(), i5) : null);
    }

    @Override // androidx.appcompat.widget.F
    public void setTitle(CharSequence charSequence) {
        this.f7042h = true;
        F(charSequence);
    }

    @Override // androidx.appcompat.widget.F
    public void setWindowCallback(Window.Callback callback) {
        this.f7046l = callback;
    }

    @Override // androidx.appcompat.widget.F
    public void setWindowTitle(CharSequence charSequence) {
        if (this.f7042h) {
            return;
        }
        F(charSequence);
    }

    @Override // androidx.appcompat.widget.F
    public void t(androidx.appcompat.view.menu.m.a aVar, androidx.appcompat.view.menu.g.a aVar2) {
        this.f7035a.L(aVar, aVar2);
    }

    @Override // androidx.appcompat.widget.F
    public void u(int i5) {
        this.f7035a.setVisibility(i5);
    }

    @Override // androidx.appcompat.widget.F
    public int v() {
        return this.f7036b;
    }

    @Override // androidx.appcompat.widget.F
    public void w() {
        Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
    }

    public void y(View view) {
        View view2 = this.f7038d;
        if (view2 != null && (this.f7036b & 16) != 0) {
            this.f7035a.removeView(view2);
        }
        this.f7038d = view;
        if (view == null || (this.f7036b & 16) == 0) {
            return;
        }
        this.f7035a.addView(view);
    }

    public void z(int i5) {
        if (i5 == this.f7050p) {
            return;
        }
        this.f7050p = i5;
        if (TextUtils.isEmpty(this.f7035a.getNavigationContentDescription())) {
            B(this.f7050p);
        }
    }

    public c0(Toolbar toolbar, boolean z4, int i5, int i6) {
        Drawable drawable;
        this.f7049o = 0;
        this.f7050p = 0;
        this.f7035a = toolbar;
        this.f7043i = toolbar.getTitle();
        this.f7044j = toolbar.getSubtitle();
        this.f7042h = this.f7043i != null;
        this.f7041g = toolbar.getNavigationIcon();
        Y yV = Y.v(toolbar.getContext(), null, R$styleable.ActionBar, R$attr.actionBarStyle, 0);
        this.f7051q = yV.g(R$styleable.ActionBar_homeAsUpIndicator);
        if (z4) {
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
            if (this.f7041g == null && (drawable = this.f7051q) != null) {
                D(drawable);
            }
            i(yV.k(R$styleable.ActionBar_displayOptions, 0));
            int iN = yV.n(R$styleable.ActionBar_customNavigationLayout, 0);
            if (iN != 0) {
                y(LayoutInflater.from(this.f7035a.getContext()).inflate(iN, (ViewGroup) this.f7035a, false));
                i(this.f7036b | 16);
            }
            int iM = yV.m(R$styleable.ActionBar_height, 0);
            if (iM > 0) {
                ViewGroup.LayoutParams layoutParams = this.f7035a.getLayoutParams();
                layoutParams.height = iM;
                this.f7035a.setLayoutParams(layoutParams);
            }
            int iE = yV.e(R$styleable.ActionBar_contentInsetStart, -1);
            int iE2 = yV.e(R$styleable.ActionBar_contentInsetEnd, -1);
            if (iE >= 0 || iE2 >= 0) {
                this.f7035a.J(Math.max(iE, 0), Math.max(iE2, 0));
            }
            int iN2 = yV.n(R$styleable.ActionBar_titleTextStyle, 0);
            if (iN2 != 0) {
                Toolbar toolbar2 = this.f7035a;
                toolbar2.N(toolbar2.getContext(), iN2);
            }
            int iN3 = yV.n(R$styleable.ActionBar_subtitleTextStyle, 0);
            if (iN3 != 0) {
                Toolbar toolbar3 = this.f7035a;
                toolbar3.M(toolbar3.getContext(), iN3);
            }
            int iN4 = yV.n(R$styleable.ActionBar_popupTheme, 0);
            if (iN4 != 0) {
                this.f7035a.setPopupTheme(iN4);
            }
        } else {
            this.f7036b = x();
        }
        yV.w();
        z(i5);
        this.f7045k = this.f7035a.getNavigationContentDescription();
        this.f7035a.setNavigationOnClickListener(new a());
    }

    @Override // androidx.appcompat.widget.F
    public void setIcon(Drawable drawable) {
        this.f7039e = drawable;
        I();
    }

    @Override // androidx.appcompat.widget.F
    public void n(boolean z4) {
    }
}
