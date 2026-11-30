package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import androidx.core.view.b1;
import androidx.core.view.d1;
import androidx.core.view.r0;

/* JADX INFO: loaded from: classes.dex */
public class l0 implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Toolbar f1781a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f1782b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private View f1783c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private View f1784d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Drawable f1785e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Drawable f1786f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Drawable f1787g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f1788h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    CharSequence f1789i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private CharSequence f1790j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private CharSequence f1791k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    Window.Callback f1792l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    boolean f1793m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private ActionMenuPresenter f1794n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f1795o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f1796p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Drawable f1797q;

    class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final n.a f1798a;

        a() {
            this.f1798a = new n.a(l0.this.f1781a.getContext(), 0, R.id.home, 0, 0, l0.this.f1789i);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            l0 l0Var = l0.this;
            Window.Callback callback = l0Var.f1792l;
            if (callback == null || !l0Var.f1793m) {
                return;
            }
            callback.onMenuItemSelected(0, this.f1798a);
        }
    }

    class b extends d1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f1800a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f1801b;

        b(int i6) {
            this.f1801b = i6;
        }

        @Override // androidx.core.view.d1, androidx.core.view.c1
        public void onAnimationCancel(View view) {
            this.f1800a = true;
        }

        @Override // androidx.core.view.c1
        public void onAnimationEnd(View view) {
            if (this.f1800a) {
                return;
            }
            l0.this.f1781a.setVisibility(this.f1801b);
        }

        @Override // androidx.core.view.d1, androidx.core.view.c1
        public void onAnimationStart(View view) {
            l0.this.f1781a.setVisibility(0);
        }
    }

    public l0(Toolbar toolbar, boolean z5) {
        this(toolbar, z5, i.h.abc_action_bar_up_description, i.e.abc_ic_ab_back_material);
    }

    private void F(CharSequence charSequence) {
        this.f1789i = charSequence;
        if ((this.f1782b & 8) != 0) {
            this.f1781a.setTitle(charSequence);
            if (this.f1788h) {
                r0.p0(this.f1781a.getRootView(), charSequence);
            }
        }
    }

    private void G() {
        if ((this.f1782b & 4) != 0) {
            if (TextUtils.isEmpty(this.f1791k)) {
                this.f1781a.setNavigationContentDescription(this.f1796p);
            } else {
                this.f1781a.setNavigationContentDescription(this.f1791k);
            }
        }
    }

    private void H() {
        if ((this.f1782b & 4) == 0) {
            this.f1781a.setNavigationIcon((Drawable) null);
            return;
        }
        Toolbar toolbar = this.f1781a;
        Drawable drawable = this.f1787g;
        if (drawable == null) {
            drawable = this.f1797q;
        }
        toolbar.setNavigationIcon(drawable);
    }

    private void I() {
        Drawable drawable;
        int i6 = this.f1782b;
        if ((i6 & 2) == 0) {
            drawable = null;
        } else if ((i6 & 1) == 0 || (drawable = this.f1786f) == null) {
            drawable = this.f1785e;
        }
        this.f1781a.setLogo(drawable);
    }

    private int w() {
        if (this.f1781a.getNavigationIcon() == null) {
            return 11;
        }
        this.f1797q = this.f1781a.getNavigationIcon();
        return 15;
    }

    public void A(int i6) {
        B(i6 == 0 ? null : getContext().getString(i6));
    }

    public void B(CharSequence charSequence) {
        this.f1791k = charSequence;
        G();
    }

    public void C(Drawable drawable) {
        this.f1787g = drawable;
        H();
    }

    public void D(CharSequence charSequence) {
        this.f1790j = charSequence;
        if ((this.f1782b & 8) != 0) {
            this.f1781a.setSubtitle(charSequence);
        }
    }

    public void E(CharSequence charSequence) {
        this.f1788h = true;
        F(charSequence);
    }

    @Override // androidx.appcompat.widget.r
    public boolean a() {
        return this.f1781a.d();
    }

    @Override // androidx.appcompat.widget.r
    public boolean b() {
        return this.f1781a.Q();
    }

    @Override // androidx.appcompat.widget.r
    public boolean c() {
        return this.f1781a.B();
    }

    @Override // androidx.appcompat.widget.r
    public void collapseActionView() {
        this.f1781a.e();
    }

    @Override // androidx.appcompat.widget.r
    public boolean d() {
        return this.f1781a.w();
    }

    @Override // androidx.appcompat.widget.r
    public void e(Menu menu, androidx.appcompat.view.menu.k.a aVar) {
        if (this.f1794n == null) {
            ActionMenuPresenter actionMenuPresenter = new ActionMenuPresenter(this.f1781a.getContext());
            this.f1794n = actionMenuPresenter;
            actionMenuPresenter.p(i.f.action_menu_presenter);
        }
        this.f1794n.h(aVar);
        this.f1781a.K((androidx.appcompat.view.menu.f) menu, this.f1794n);
    }

    @Override // androidx.appcompat.widget.r
    public void f() {
        this.f1793m = true;
    }

    @Override // androidx.appcompat.widget.r
    public boolean g() {
        return this.f1781a.A();
    }

    @Override // androidx.appcompat.widget.r
    public Context getContext() {
        return this.f1781a.getContext();
    }

    @Override // androidx.appcompat.widget.r
    public CharSequence getTitle() {
        return this.f1781a.getTitle();
    }

    @Override // androidx.appcompat.widget.r
    public boolean h() {
        return this.f1781a.v();
    }

    @Override // androidx.appcompat.widget.r
    public void i(int i6) {
        View view;
        int i7 = this.f1782b ^ i6;
        this.f1782b = i6;
        if (i7 != 0) {
            if ((i7 & 4) != 0) {
                if ((i6 & 4) != 0) {
                    G();
                }
                H();
            }
            if ((i7 & 3) != 0) {
                I();
            }
            if ((i7 & 8) != 0) {
                if ((i6 & 8) != 0) {
                    this.f1781a.setTitle(this.f1789i);
                    this.f1781a.setSubtitle(this.f1790j);
                } else {
                    this.f1781a.setTitle((CharSequence) null);
                    this.f1781a.setSubtitle((CharSequence) null);
                }
            }
            if ((i7 & 16) == 0 || (view = this.f1784d) == null) {
                return;
            }
            if ((i6 & 16) != 0) {
                this.f1781a.addView(view);
            } else {
                this.f1781a.removeView(view);
            }
        }
    }

    @Override // androidx.appcompat.widget.r
    public int j() {
        return this.f1795o;
    }

    @Override // androidx.appcompat.widget.r
    public void k() {
    }

    @Override // androidx.appcompat.widget.r
    public void l(boolean z5) {
        this.f1781a.setCollapsible(z5);
    }

    @Override // androidx.appcompat.widget.r
    public void m() {
        this.f1781a.f();
    }

    @Override // androidx.appcompat.widget.r
    public int n() {
        return this.f1782b;
    }

    @Override // androidx.appcompat.widget.r
    public void o() {
    }

    @Override // androidx.appcompat.widget.r
    public Menu p() {
        return this.f1781a.getMenu();
    }

    @Override // androidx.appcompat.widget.r
    public b1 q(int i6, long j6) {
        return r0.e(this.f1781a).b(i6 == 0 ? 1.0f : 0.0f).e(j6).g(new b(i6));
    }

    @Override // androidx.appcompat.widget.r
    public ViewGroup r() {
        return this.f1781a;
    }

    @Override // androidx.appcompat.widget.r
    public void s(boolean z5) {
    }

    @Override // androidx.appcompat.widget.r
    public void setIcon(int i6) {
        setIcon(i6 != 0 ? j.a.b(getContext(), i6) : null);
    }

    @Override // androidx.appcompat.widget.r
    public void setVisibility(int i6) {
        this.f1781a.setVisibility(i6);
    }

    @Override // androidx.appcompat.widget.r
    public void setWindowCallback(Window.Callback callback) {
        this.f1792l = callback;
    }

    @Override // androidx.appcompat.widget.r
    public void setWindowTitle(CharSequence charSequence) {
        if (this.f1788h) {
            return;
        }
        F(charSequence);
    }

    @Override // androidx.appcompat.widget.r
    public void t(ScrollingTabContainerView scrollingTabContainerView) {
        View view = this.f1783c;
        if (view != null) {
            ViewParent parent = view.getParent();
            Toolbar toolbar = this.f1781a;
            if (parent == toolbar) {
                toolbar.removeView(this.f1783c);
            }
        }
        this.f1783c = scrollingTabContainerView;
        if (scrollingTabContainerView == null || this.f1795o != 2) {
            return;
        }
        this.f1781a.addView(scrollingTabContainerView, 0);
        Toolbar.g gVar = (Toolbar.g) this.f1783c.getLayoutParams();
        ((ViewGroup.MarginLayoutParams) gVar).width = -2;
        ((ViewGroup.MarginLayoutParams) gVar).height = -2;
        gVar.f971a = 8388691;
        scrollingTabContainerView.setAllowCollapse(true);
    }

    @Override // androidx.appcompat.widget.r
    public void u(int i6) {
        z(i6 != 0 ? j.a.b(getContext(), i6) : null);
    }

    @Override // androidx.appcompat.widget.r
    public void v(androidx.appcompat.view.menu.k.a aVar, androidx.appcompat.view.menu.f.a aVar2) {
        this.f1781a.L(aVar, aVar2);
    }

    public void x(View view) {
        View view2 = this.f1784d;
        if (view2 != null && (this.f1782b & 16) != 0) {
            this.f1781a.removeView(view2);
        }
        this.f1784d = view;
        if (view == null || (this.f1782b & 16) == 0) {
            return;
        }
        this.f1781a.addView(view);
    }

    public void y(int i6) {
        if (i6 == this.f1796p) {
            return;
        }
        this.f1796p = i6;
        if (TextUtils.isEmpty(this.f1781a.getNavigationContentDescription())) {
            A(this.f1796p);
        }
    }

    public void z(Drawable drawable) {
        this.f1786f = drawable;
        I();
    }

    public l0(Toolbar toolbar, boolean z5, int i6, int i7) {
        Drawable drawable;
        this.f1795o = 0;
        this.f1796p = 0;
        this.f1781a = toolbar;
        this.f1789i = toolbar.getTitle();
        this.f1790j = toolbar.getSubtitle();
        this.f1788h = this.f1789i != null;
        this.f1787g = toolbar.getNavigationIcon();
        h0 h0VarV = h0.v(toolbar.getContext(), null, i.j.ActionBar, i.a.actionBarStyle, 0);
        this.f1797q = h0VarV.g(i.j.ActionBar_homeAsUpIndicator);
        if (z5) {
            CharSequence charSequenceP = h0VarV.p(i.j.ActionBar_title);
            if (!TextUtils.isEmpty(charSequenceP)) {
                E(charSequenceP);
            }
            CharSequence charSequenceP2 = h0VarV.p(i.j.ActionBar_subtitle);
            if (!TextUtils.isEmpty(charSequenceP2)) {
                D(charSequenceP2);
            }
            Drawable drawableG = h0VarV.g(i.j.ActionBar_logo);
            if (drawableG != null) {
                z(drawableG);
            }
            Drawable drawableG2 = h0VarV.g(i.j.ActionBar_icon);
            if (drawableG2 != null) {
                setIcon(drawableG2);
            }
            if (this.f1787g == null && (drawable = this.f1797q) != null) {
                C(drawable);
            }
            i(h0VarV.k(i.j.ActionBar_displayOptions, 0));
            int iN = h0VarV.n(i.j.ActionBar_customNavigationLayout, 0);
            if (iN != 0) {
                x(LayoutInflater.from(this.f1781a.getContext()).inflate(iN, (ViewGroup) this.f1781a, false));
                i(this.f1782b | 16);
            }
            int iM = h0VarV.m(i.j.ActionBar_height, 0);
            if (iM > 0) {
                ViewGroup.LayoutParams layoutParams = this.f1781a.getLayoutParams();
                layoutParams.height = iM;
                this.f1781a.setLayoutParams(layoutParams);
            }
            int iE = h0VarV.e(i.j.ActionBar_contentInsetStart, -1);
            int iE2 = h0VarV.e(i.j.ActionBar_contentInsetEnd, -1);
            if (iE >= 0 || iE2 >= 0) {
                this.f1781a.J(Math.max(iE, 0), Math.max(iE2, 0));
            }
            int iN2 = h0VarV.n(i.j.ActionBar_titleTextStyle, 0);
            if (iN2 != 0) {
                Toolbar toolbar2 = this.f1781a;
                toolbar2.N(toolbar2.getContext(), iN2);
            }
            int iN3 = h0VarV.n(i.j.ActionBar_subtitleTextStyle, 0);
            if (iN3 != 0) {
                Toolbar toolbar3 = this.f1781a;
                toolbar3.M(toolbar3.getContext(), iN3);
            }
            int iN4 = h0VarV.n(i.j.ActionBar_popupTheme, 0);
            if (iN4 != 0) {
                this.f1781a.setPopupTheme(iN4);
            }
        } else {
            this.f1782b = w();
        }
        h0VarV.x();
        y(i6);
        this.f1791k = this.f1781a.getNavigationContentDescription();
        this.f1781a.setNavigationOnClickListener(new a());
    }

    @Override // androidx.appcompat.widget.r
    public void setIcon(Drawable drawable) {
        this.f1785e = drawable;
        I();
    }
}
