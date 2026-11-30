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
import androidx.core.view.a1;
import androidx.core.view.c1;
import androidx.core.view.q0;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class l0 implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Toolbar f1842a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f1843b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private View f1844c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private View f1845d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Drawable f1846e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Drawable f1847f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Drawable f1848g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f1849h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    CharSequence f1850i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private CharSequence f1851j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private CharSequence f1852k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    Window.Callback f1853l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    boolean f1854m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private ActionMenuPresenter f1855n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f1856o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f1857p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Drawable f1858q;

    class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final n.a f1859a;

        a() {
            this.f1859a = new n.a(l0.this.f1842a.getContext(), 0, R.id.home, 0, 0, l0.this.f1850i);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            l0 l0Var = l0.this;
            Window.Callback callback = l0Var.f1853l;
            if (callback == null || !l0Var.f1854m) {
                return;
            }
            callback.onMenuItemSelected(0, this.f1859a);
        }
    }

    class b extends c1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f1861a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f1862b;

        b(int i6) {
            this.f1862b = i6;
        }

        @Override // androidx.core.view.c1, androidx.core.view.b1
        public void onAnimationCancel(View view) {
            this.f1861a = true;
        }

        @Override // androidx.core.view.b1
        public void onAnimationEnd(View view) {
            if (this.f1861a) {
                return;
            }
            l0.this.f1842a.setVisibility(this.f1862b);
        }

        @Override // androidx.core.view.c1, androidx.core.view.b1
        public void onAnimationStart(View view) {
            l0.this.f1842a.setVisibility(0);
        }
    }

    public l0(Toolbar toolbar, boolean z6) {
        this(toolbar, z6, i.h.f16879a, i.e.f16821n);
    }

    private void E(CharSequence charSequence) {
        this.f1850i = charSequence;
        if ((this.f1843b & 8) != 0) {
            this.f1842a.setTitle(charSequence);
            if (this.f1849h) {
                q0.n0(this.f1842a.getRootView(), charSequence);
            }
        }
    }

    private void F() {
        if ((this.f1843b & 4) != 0) {
            if (TextUtils.isEmpty(this.f1852k)) {
                this.f1842a.setNavigationContentDescription(this.f1857p);
            } else {
                this.f1842a.setNavigationContentDescription(this.f1852k);
            }
        }
    }

    private void G() {
        if ((this.f1843b & 4) == 0) {
            this.f1842a.setNavigationIcon((Drawable) null);
            return;
        }
        Toolbar toolbar = this.f1842a;
        Drawable drawable = this.f1848g;
        if (drawable == null) {
            drawable = this.f1858q;
        }
        toolbar.setNavigationIcon(drawable);
    }

    private void H() {
        Drawable drawable;
        int i6 = this.f1843b;
        if ((i6 & 2) == 0) {
            drawable = null;
        } else if ((i6 & 1) == 0 || (drawable = this.f1847f) == null) {
            drawable = this.f1846e;
        }
        this.f1842a.setLogo(drawable);
    }

    private int w() {
        if (this.f1842a.getNavigationIcon() == null) {
            return 11;
        }
        this.f1858q = this.f1842a.getNavigationIcon();
        return 15;
    }

    public void A(int i6) {
        B(i6 == 0 ? null : getContext().getString(i6));
    }

    public void B(CharSequence charSequence) {
        this.f1852k = charSequence;
        F();
    }

    public void C(Drawable drawable) {
        this.f1848g = drawable;
        G();
    }

    public void D(CharSequence charSequence) {
        this.f1851j = charSequence;
        if ((this.f1843b & 8) != 0) {
            this.f1842a.setSubtitle(charSequence);
        }
    }

    @Override // androidx.appcompat.widget.r
    public boolean a() {
        return this.f1842a.canShowOverflowMenu();
    }

    @Override // androidx.appcompat.widget.r
    public boolean b() {
        return this.f1842a.showOverflowMenu();
    }

    @Override // androidx.appcompat.widget.r
    public boolean c() {
        return this.f1842a.isOverflowMenuShowing();
    }

    @Override // androidx.appcompat.widget.r
    public void collapseActionView() {
        this.f1842a.collapseActionView();
    }

    @Override // androidx.appcompat.widget.r
    public boolean d() {
        return this.f1842a.hideOverflowMenu();
    }

    @Override // androidx.appcompat.widget.r
    public void e(Menu menu, androidx.appcompat.view.menu.k.a aVar) {
        if (this.f1855n == null) {
            ActionMenuPresenter actionMenuPresenter = new ActionMenuPresenter(this.f1842a.getContext());
            this.f1855n = actionMenuPresenter;
            actionMenuPresenter.p(i.f.f16840g);
        }
        this.f1855n.h(aVar);
        this.f1842a.setMenu((androidx.appcompat.view.menu.f) menu, this.f1855n);
    }

    @Override // androidx.appcompat.widget.r
    public void f() {
        this.f1854m = true;
    }

    @Override // androidx.appcompat.widget.r
    public boolean g() {
        return this.f1842a.isOverflowMenuShowPending();
    }

    @Override // androidx.appcompat.widget.r
    public Context getContext() {
        return this.f1842a.getContext();
    }

    @Override // androidx.appcompat.widget.r
    public CharSequence getTitle() {
        return this.f1842a.getTitle();
    }

    @Override // androidx.appcompat.widget.r
    public boolean h() {
        return this.f1842a.hasExpandedActionView();
    }

    @Override // androidx.appcompat.widget.r
    public void i(int i6) {
        View view;
        int i7 = this.f1843b ^ i6;
        this.f1843b = i6;
        if (i7 != 0) {
            if ((i7 & 4) != 0) {
                if ((i6 & 4) != 0) {
                    F();
                }
                G();
            }
            if ((i7 & 3) != 0) {
                H();
            }
            if ((i7 & 8) != 0) {
                if ((i6 & 8) != 0) {
                    this.f1842a.setTitle(this.f1850i);
                    this.f1842a.setSubtitle(this.f1851j);
                } else {
                    this.f1842a.setTitle((CharSequence) null);
                    this.f1842a.setSubtitle((CharSequence) null);
                }
            }
            if ((i7 & 16) == 0 || (view = this.f1845d) == null) {
                return;
            }
            if ((i6 & 16) != 0) {
                this.f1842a.addView(view);
            } else {
                this.f1842a.removeView(view);
            }
        }
    }

    @Override // androidx.appcompat.widget.r
    public int j() {
        return this.f1856o;
    }

    @Override // androidx.appcompat.widget.r
    public void k() {
    }

    @Override // androidx.appcompat.widget.r
    public void l(boolean z6) {
        this.f1842a.setCollapsible(z6);
    }

    @Override // androidx.appcompat.widget.r
    public void m() {
        this.f1842a.dismissPopupMenus();
    }

    @Override // androidx.appcompat.widget.r
    public int n() {
        return this.f1843b;
    }

    @Override // androidx.appcompat.widget.r
    public void o() {
    }

    @Override // androidx.appcompat.widget.r
    public Menu p() {
        return this.f1842a.getMenu();
    }

    @Override // androidx.appcompat.widget.r
    public a1 q(int i6, long j6) {
        return q0.e(this.f1842a).b(i6 == 0 ? 1.0f : 0.0f).e(j6).g(new b(i6));
    }

    @Override // androidx.appcompat.widget.r
    public ViewGroup r() {
        return this.f1842a;
    }

    @Override // androidx.appcompat.widget.r
    public void s(boolean z6) {
    }

    @Override // androidx.appcompat.widget.r
    public void setIcon(int i6) {
        setIcon(i6 != 0 ? j.a.b(getContext(), i6) : null);
    }

    @Override // androidx.appcompat.widget.r
    public void setTitle(CharSequence charSequence) {
        this.f1849h = true;
        E(charSequence);
    }

    @Override // androidx.appcompat.widget.r
    public void setVisibility(int i6) {
        this.f1842a.setVisibility(i6);
    }

    @Override // androidx.appcompat.widget.r
    public void setWindowCallback(Window.Callback callback) {
        this.f1853l = callback;
    }

    @Override // androidx.appcompat.widget.r
    public void setWindowTitle(CharSequence charSequence) {
        if (this.f1849h) {
            return;
        }
        E(charSequence);
    }

    @Override // androidx.appcompat.widget.r
    public void t(ScrollingTabContainerView scrollingTabContainerView) {
        View view = this.f1844c;
        if (view != null) {
            ViewParent parent = view.getParent();
            Toolbar toolbar = this.f1842a;
            if (parent == toolbar) {
                toolbar.removeView(this.f1844c);
            }
        }
        this.f1844c = scrollingTabContainerView;
        if (scrollingTabContainerView == null || this.f1856o != 2) {
            return;
        }
        this.f1842a.addView(scrollingTabContainerView, 0);
        Toolbar.g gVar = (Toolbar.g) this.f1844c.getLayoutParams();
        ((ViewGroup.MarginLayoutParams) gVar).width = -2;
        ((ViewGroup.MarginLayoutParams) gVar).height = -2;
        gVar.f1051a = 8388691;
        scrollingTabContainerView.setAllowCollapse(true);
    }

    @Override // androidx.appcompat.widget.r
    public void u(int i6) {
        z(i6 != 0 ? j.a.b(getContext(), i6) : null);
    }

    @Override // androidx.appcompat.widget.r
    public void v(androidx.appcompat.view.menu.k.a aVar, androidx.appcompat.view.menu.f.a aVar2) {
        this.f1842a.setMenuCallbacks(aVar, aVar2);
    }

    public void x(View view) {
        View view2 = this.f1845d;
        if (view2 != null && (this.f1843b & 16) != 0) {
            this.f1842a.removeView(view2);
        }
        this.f1845d = view;
        if (view == null || (this.f1843b & 16) == 0) {
            return;
        }
        this.f1842a.addView(view);
    }

    public void y(int i6) {
        if (i6 == this.f1857p) {
            return;
        }
        this.f1857p = i6;
        if (TextUtils.isEmpty(this.f1842a.getNavigationContentDescription())) {
            A(this.f1857p);
        }
    }

    public void z(Drawable drawable) {
        this.f1847f = drawable;
        H();
    }

    public l0(Toolbar toolbar, boolean z6, int i6, int i7) {
        Drawable drawable;
        this.f1856o = 0;
        this.f1857p = 0;
        this.f1842a = toolbar;
        this.f1850i = toolbar.getTitle();
        this.f1851j = toolbar.getSubtitle();
        this.f1849h = this.f1850i != null;
        this.f1848g = toolbar.getNavigationIcon();
        h0 h0VarV = h0.v(toolbar.getContext(), null, i.j.f16901a, i.a.f16764c, 0);
        this.f1858q = h0VarV.g(i.j.f16956l);
        if (z6) {
            CharSequence charSequenceP = h0VarV.p(i.j.f16986r);
            if (!TextUtils.isEmpty(charSequenceP)) {
                setTitle(charSequenceP);
            }
            CharSequence charSequenceP2 = h0VarV.p(i.j.f16976p);
            if (!TextUtils.isEmpty(charSequenceP2)) {
                D(charSequenceP2);
            }
            Drawable drawableG = h0VarV.g(i.j.f16966n);
            if (drawableG != null) {
                z(drawableG);
            }
            Drawable drawableG2 = h0VarV.g(i.j.f16961m);
            if (drawableG2 != null) {
                setIcon(drawableG2);
            }
            if (this.f1848g == null && (drawable = this.f1858q) != null) {
                C(drawable);
            }
            i(h0VarV.k(i.j.f16936h, 0));
            int iN = h0VarV.n(i.j.f16931g, 0);
            if (iN != 0) {
                x(LayoutInflater.from(this.f1842a.getContext()).inflate(iN, (ViewGroup) this.f1842a, false));
                i(this.f1843b | 16);
            }
            int iM = h0VarV.m(i.j.f16946j, 0);
            if (iM > 0) {
                ViewGroup.LayoutParams layoutParams = this.f1842a.getLayoutParams();
                layoutParams.height = iM;
                this.f1842a.setLayoutParams(layoutParams);
            }
            int iE = h0VarV.e(i.j.f16926f, -1);
            int iE2 = h0VarV.e(i.j.f16921e, -1);
            if (iE >= 0 || iE2 >= 0) {
                this.f1842a.setContentInsetsRelative(Math.max(iE, 0), Math.max(iE2, 0));
            }
            int iN2 = h0VarV.n(i.j.f16991s, 0);
            if (iN2 != 0) {
                Toolbar toolbar2 = this.f1842a;
                toolbar2.setTitleTextAppearance(toolbar2.getContext(), iN2);
            }
            int iN3 = h0VarV.n(i.j.f16981q, 0);
            if (iN3 != 0) {
                Toolbar toolbar3 = this.f1842a;
                toolbar3.setSubtitleTextAppearance(toolbar3.getContext(), iN3);
            }
            int iN4 = h0VarV.n(i.j.f16971o, 0);
            if (iN4 != 0) {
                this.f1842a.setPopupTheme(iN4);
            }
        } else {
            this.f1843b = w();
        }
        h0VarV.x();
        y(i6);
        this.f1852k = this.f1842a.getNavigationContentDescription();
        this.f1842a.setNavigationOnClickListener(new a());
    }

    @Override // androidx.appcompat.widget.r
    public void setIcon(Drawable drawable) {
        this.f1846e = drawable;
        H();
    }
}
