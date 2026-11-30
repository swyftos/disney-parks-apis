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

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public class l0 implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Toolbar f1784a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f1785b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private View f1786c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private View f1787d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Drawable f1788e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Drawable f1789f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Drawable f1790g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f1791h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    CharSequence f1792i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private CharSequence f1793j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private CharSequence f1794k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    Window.Callback f1795l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    boolean f1796m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private ActionMenuPresenter f1797n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f1798o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f1799p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Drawable f1800q;

    class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final n.a f1801a;

        a() {
            this.f1801a = new n.a(l0.this.f1784a.getContext(), 0, R.id.home, 0, 0, l0.this.f1792i);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            l0 l0Var = l0.this;
            Window.Callback callback = l0Var.f1795l;
            if (callback == null || !l0Var.f1796m) {
                return;
            }
            callback.onMenuItemSelected(0, this.f1801a);
        }
    }

    class b extends d1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f1803a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f1804b;

        b(int i6) {
            this.f1804b = i6;
        }

        @Override // androidx.core.view.d1, androidx.core.view.c1
        public void onAnimationCancel(View view) {
            this.f1803a = true;
        }

        @Override // androidx.core.view.c1
        public void onAnimationEnd(View view) {
            if (this.f1803a) {
                return;
            }
            l0.this.f1784a.setVisibility(this.f1804b);
        }

        @Override // androidx.core.view.d1, androidx.core.view.c1
        public void onAnimationStart(View view) {
            l0.this.f1784a.setVisibility(0);
        }
    }

    public l0(Toolbar toolbar, boolean z5) {
        this(toolbar, z5, i.h.f12264a, i.e.f12206n);
    }

    private void F(CharSequence charSequence) {
        this.f1792i = charSequence;
        if ((this.f1785b & 8) != 0) {
            this.f1784a.setTitle(charSequence);
            if (this.f1791h) {
                r0.p0(this.f1784a.getRootView(), charSequence);
            }
        }
    }

    private void G() {
        if ((this.f1785b & 4) != 0) {
            if (TextUtils.isEmpty(this.f1794k)) {
                this.f1784a.setNavigationContentDescription(this.f1799p);
            } else {
                this.f1784a.setNavigationContentDescription(this.f1794k);
            }
        }
    }

    private void H() {
        if ((this.f1785b & 4) == 0) {
            this.f1784a.setNavigationIcon((Drawable) null);
            return;
        }
        Toolbar toolbar = this.f1784a;
        Drawable drawable = this.f1790g;
        if (drawable == null) {
            drawable = this.f1800q;
        }
        toolbar.setNavigationIcon(drawable);
    }

    private void I() {
        Drawable drawable;
        int i6 = this.f1785b;
        if ((i6 & 2) == 0) {
            drawable = null;
        } else if ((i6 & 1) == 0 || (drawable = this.f1789f) == null) {
            drawable = this.f1788e;
        }
        this.f1784a.setLogo(drawable);
    }

    private int w() {
        if (this.f1784a.getNavigationIcon() == null) {
            return 11;
        }
        this.f1800q = this.f1784a.getNavigationIcon();
        return 15;
    }

    public void A(int i6) {
        B(i6 == 0 ? null : getContext().getString(i6));
    }

    public void B(CharSequence charSequence) {
        this.f1794k = charSequence;
        G();
    }

    public void C(Drawable drawable) {
        this.f1790g = drawable;
        H();
    }

    public void D(CharSequence charSequence) {
        this.f1793j = charSequence;
        if ((this.f1785b & 8) != 0) {
            this.f1784a.setSubtitle(charSequence);
        }
    }

    public void E(CharSequence charSequence) {
        this.f1791h = true;
        F(charSequence);
    }

    @Override // androidx.appcompat.widget.r
    public boolean a() {
        return this.f1784a.d();
    }

    @Override // androidx.appcompat.widget.r
    public boolean b() {
        return this.f1784a.Q();
    }

    @Override // androidx.appcompat.widget.r
    public boolean c() {
        return this.f1784a.B();
    }

    @Override // androidx.appcompat.widget.r
    public void collapseActionView() {
        this.f1784a.e();
    }

    @Override // androidx.appcompat.widget.r
    public boolean d() {
        return this.f1784a.w();
    }

    @Override // androidx.appcompat.widget.r
    public void e(Menu menu, androidx.appcompat.view.menu.k.a aVar) {
        if (this.f1797n == null) {
            ActionMenuPresenter actionMenuPresenter = new ActionMenuPresenter(this.f1784a.getContext());
            this.f1797n = actionMenuPresenter;
            actionMenuPresenter.p(i.f.f12225g);
        }
        this.f1797n.h(aVar);
        this.f1784a.K((androidx.appcompat.view.menu.f) menu, this.f1797n);
    }

    @Override // androidx.appcompat.widget.r
    public void f() {
        this.f1796m = true;
    }

    @Override // androidx.appcompat.widget.r
    public boolean g() {
        return this.f1784a.A();
    }

    @Override // androidx.appcompat.widget.r
    public Context getContext() {
        return this.f1784a.getContext();
    }

    @Override // androidx.appcompat.widget.r
    public CharSequence getTitle() {
        return this.f1784a.getTitle();
    }

    @Override // androidx.appcompat.widget.r
    public boolean h() {
        return this.f1784a.v();
    }

    @Override // androidx.appcompat.widget.r
    public void i(int i6) {
        View view;
        int i7 = this.f1785b ^ i6;
        this.f1785b = i6;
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
                    this.f1784a.setTitle(this.f1792i);
                    this.f1784a.setSubtitle(this.f1793j);
                } else {
                    this.f1784a.setTitle((CharSequence) null);
                    this.f1784a.setSubtitle((CharSequence) null);
                }
            }
            if ((i7 & 16) == 0 || (view = this.f1787d) == null) {
                return;
            }
            if ((i6 & 16) != 0) {
                this.f1784a.addView(view);
            } else {
                this.f1784a.removeView(view);
            }
        }
    }

    @Override // androidx.appcompat.widget.r
    public int j() {
        return this.f1798o;
    }

    @Override // androidx.appcompat.widget.r
    public void k() {
    }

    @Override // androidx.appcompat.widget.r
    public void l(boolean z5) {
        this.f1784a.setCollapsible(z5);
    }

    @Override // androidx.appcompat.widget.r
    public void m() {
        this.f1784a.f();
    }

    @Override // androidx.appcompat.widget.r
    public int n() {
        return this.f1785b;
    }

    @Override // androidx.appcompat.widget.r
    public void o() {
    }

    @Override // androidx.appcompat.widget.r
    public Menu p() {
        return this.f1784a.getMenu();
    }

    @Override // androidx.appcompat.widget.r
    public b1 q(int i6, long j6) {
        return r0.e(this.f1784a).b(i6 == 0 ? 1.0f : 0.0f).e(j6).g(new b(i6));
    }

    @Override // androidx.appcompat.widget.r
    public ViewGroup r() {
        return this.f1784a;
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
        this.f1784a.setVisibility(i6);
    }

    @Override // androidx.appcompat.widget.r
    public void setWindowCallback(Window.Callback callback) {
        this.f1795l = callback;
    }

    @Override // androidx.appcompat.widget.r
    public void setWindowTitle(CharSequence charSequence) {
        if (this.f1791h) {
            return;
        }
        F(charSequence);
    }

    @Override // androidx.appcompat.widget.r
    public void t(ScrollingTabContainerView scrollingTabContainerView) {
        View view = this.f1786c;
        if (view != null) {
            ViewParent parent = view.getParent();
            Toolbar toolbar = this.f1784a;
            if (parent == toolbar) {
                toolbar.removeView(this.f1786c);
            }
        }
        this.f1786c = scrollingTabContainerView;
        if (scrollingTabContainerView == null || this.f1798o != 2) {
            return;
        }
        this.f1784a.addView(scrollingTabContainerView, 0);
        Toolbar.g gVar = (Toolbar.g) this.f1786c.getLayoutParams();
        ((ViewGroup.MarginLayoutParams) gVar).width = -2;
        ((ViewGroup.MarginLayoutParams) gVar).height = -2;
        gVar.f974a = 8388691;
        scrollingTabContainerView.setAllowCollapse(true);
    }

    @Override // androidx.appcompat.widget.r
    public void u(int i6) {
        z(i6 != 0 ? j.a.b(getContext(), i6) : null);
    }

    @Override // androidx.appcompat.widget.r
    public void v(androidx.appcompat.view.menu.k.a aVar, androidx.appcompat.view.menu.f.a aVar2) {
        this.f1784a.L(aVar, aVar2);
    }

    public void x(View view) {
        View view2 = this.f1787d;
        if (view2 != null && (this.f1785b & 16) != 0) {
            this.f1784a.removeView(view2);
        }
        this.f1787d = view;
        if (view == null || (this.f1785b & 16) == 0) {
            return;
        }
        this.f1784a.addView(view);
    }

    public void y(int i6) {
        if (i6 == this.f1799p) {
            return;
        }
        this.f1799p = i6;
        if (TextUtils.isEmpty(this.f1784a.getNavigationContentDescription())) {
            A(this.f1799p);
        }
    }

    public void z(Drawable drawable) {
        this.f1789f = drawable;
        I();
    }

    public l0(Toolbar toolbar, boolean z5, int i6, int i7) {
        Drawable drawable;
        this.f1798o = 0;
        this.f1799p = 0;
        this.f1784a = toolbar;
        this.f1792i = toolbar.getTitle();
        this.f1793j = toolbar.getSubtitle();
        this.f1791h = this.f1792i != null;
        this.f1790g = toolbar.getNavigationIcon();
        h0 h0VarV = h0.v(toolbar.getContext(), null, i.j.f12286a, i.a.f12149c, 0);
        this.f1800q = h0VarV.g(i.j.f12341l);
        if (z5) {
            CharSequence charSequenceP = h0VarV.p(i.j.f12371r);
            if (!TextUtils.isEmpty(charSequenceP)) {
                E(charSequenceP);
            }
            CharSequence charSequenceP2 = h0VarV.p(i.j.f12361p);
            if (!TextUtils.isEmpty(charSequenceP2)) {
                D(charSequenceP2);
            }
            Drawable drawableG = h0VarV.g(i.j.f12351n);
            if (drawableG != null) {
                z(drawableG);
            }
            Drawable drawableG2 = h0VarV.g(i.j.f12346m);
            if (drawableG2 != null) {
                setIcon(drawableG2);
            }
            if (this.f1790g == null && (drawable = this.f1800q) != null) {
                C(drawable);
            }
            i(h0VarV.k(i.j.f12321h, 0));
            int iN = h0VarV.n(i.j.f12316g, 0);
            if (iN != 0) {
                x(LayoutInflater.from(this.f1784a.getContext()).inflate(iN, (ViewGroup) this.f1784a, false));
                i(this.f1785b | 16);
            }
            int iM = h0VarV.m(i.j.f12331j, 0);
            if (iM > 0) {
                ViewGroup.LayoutParams layoutParams = this.f1784a.getLayoutParams();
                layoutParams.height = iM;
                this.f1784a.setLayoutParams(layoutParams);
            }
            int iE = h0VarV.e(i.j.f12311f, -1);
            int iE2 = h0VarV.e(i.j.f12306e, -1);
            if (iE >= 0 || iE2 >= 0) {
                this.f1784a.J(Math.max(iE, 0), Math.max(iE2, 0));
            }
            int iN2 = h0VarV.n(i.j.f12376s, 0);
            if (iN2 != 0) {
                Toolbar toolbar2 = this.f1784a;
                toolbar2.N(toolbar2.getContext(), iN2);
            }
            int iN3 = h0VarV.n(i.j.f12366q, 0);
            if (iN3 != 0) {
                Toolbar toolbar3 = this.f1784a;
                toolbar3.M(toolbar3.getContext(), iN3);
            }
            int iN4 = h0VarV.n(i.j.f12356o, 0);
            if (iN4 != 0) {
                this.f1784a.setPopupTheme(iN4);
            }
        } else {
            this.f1785b = w();
        }
        h0VarV.x();
        y(i6);
        this.f1794k = this.f1784a.getNavigationContentDescription();
        this.f1784a.setNavigationOnClickListener(new a());
    }

    @Override // androidx.appcompat.widget.r
    public void setIcon(Drawable drawable) {
        this.f1788e = drawable;
        I();
    }
}
