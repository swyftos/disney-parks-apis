package androidx.appcompat.view.menu;

import Ta.Q;
import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.appcompat.R$dimen;
import androidx.appcompat.R$layout;
import androidx.appcompat.widget.M;

/* JADX INFO: compiled from: StandardMenuPopup.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class q extends k implements PopupWindow.OnDismissListener, AdapterView.OnItemClickListener, m, View.OnKeyListener {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final int f6471v = R$layout.abc_popup_menu_item_layout;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f6472b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final g f6473c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final f f6474d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f6475e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f6476f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f6477g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f6478h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final M f6479i;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private PopupWindow.OnDismissListener f6482l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private View f6483m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    View f6484n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private m.a f6485o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    ViewTreeObserver f6486p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f6487q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f6488r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f6489s;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f6491u;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final ViewTreeObserver.OnGlobalLayoutListener f6480j = new a();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final View.OnAttachStateChangeListener f6481k = new b();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f6490t = 0;

    /* JADX INFO: compiled from: StandardMenuPopup.java */
    class a implements ViewTreeObserver.OnGlobalLayoutListener {
        a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (!q.this.a() || q.this.f6479i.B()) {
                return;
            }
            View view = q.this.f6484n;
            if (view == null || !view.isShown()) {
                q.this.dismiss();
            } else {
                q.this.f6479i.c();
            }
        }
    }

    public q(Context context, g gVar, View view, int i5, int i6, boolean z4) {
        this.f6472b = context;
        this.f6473c = gVar;
        this.f6475e = z4;
        this.f6474d = new f(gVar, LayoutInflater.from(context), z4, f6471v);
        this.f6477g = i5;
        this.f6478h = i6;
        Resources resources = context.getResources();
        this.f6476f = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R$dimen.abc_config_prefDialogWidth));
        this.f6483m = view;
        this.f6479i = new M(context, null, i5, i6);
        gVar.c(this, context);
    }

    private boolean z() {
        View view;
        if (a()) {
            return true;
        }
        if (this.f6487q || (view = this.f6483m) == null) {
            return false;
        }
        this.f6484n = view;
        this.f6479i.K(this);
        this.f6479i.L(this);
        this.f6479i.J(true);
        View view2 = this.f6484n;
        boolean z4 = this.f6486p == null;
        ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
        this.f6486p = viewTreeObserver;
        if (z4) {
            viewTreeObserver.addOnGlobalLayoutListener(this.f6480j);
        }
        view2.addOnAttachStateChangeListener(this.f6481k);
        this.f6479i.D(view2);
        this.f6479i.G(this.f6490t);
        if (!this.f6488r) {
            this.f6489s = k.n(this.f6474d, null, this.f6472b, this.f6476f);
            this.f6488r = true;
        }
        this.f6479i.F(this.f6489s);
        this.f6479i.I(2);
        this.f6479i.H(m());
        this.f6479i.c();
        ListView listViewP = this.f6479i.p();
        listViewP.setOnKeyListener(this);
        if (this.f6491u && this.f6473c.x() != null) {
            FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(this.f6472b).inflate(R$layout.abc_popup_menu_header_item_layout, (ViewGroup) listViewP, false);
            TextView textView = (TextView) frameLayout.findViewById(R.id.title);
            if (textView != null) {
                textView.setText(this.f6473c.x());
            }
            frameLayout.setEnabled(false);
            listViewP.addHeaderView(frameLayout, null, false);
        }
        this.f6479i.n(this.f6474d);
        this.f6479i.c();
        return true;
    }

    @Override // androidx.appcompat.view.menu.p
    public boolean a() {
        return !this.f6487q && this.f6479i.a();
    }

    @Override // androidx.appcompat.view.menu.m
    public void b(g gVar, boolean z4) {
        if (gVar != this.f6473c) {
            return;
        }
        dismiss();
        m.a aVar = this.f6485o;
        if (aVar != null) {
            aVar.b(gVar, z4);
        }
    }

    @Override // androidx.appcompat.view.menu.p
    public void c() {
        if (!z()) {
            throw new IllegalStateException("StandardMenuPopup cannot be used without an anchor");
        }
    }

    @Override // androidx.appcompat.view.menu.p
    public void dismiss() {
        if (a()) {
            this.f6479i.dismiss();
        }
    }

    @Override // androidx.appcompat.view.menu.m
    public void e(m.a aVar) {
        this.f6485o = aVar;
    }

    @Override // androidx.appcompat.view.menu.m
    public boolean f(r rVar) {
        if (rVar.hasVisibleItems()) {
            l lVar = new l(this.f6472b, rVar, this.f6484n, this.f6475e, this.f6477g, this.f6478h);
            lVar.j(this.f6485o);
            lVar.g(k.x(rVar));
            lVar.i(this.f6482l);
            this.f6482l = null;
            this.f6473c.e(false);
            int iD = this.f6479i.d();
            int iM = this.f6479i.m();
            if ((Gravity.getAbsoluteGravity(this.f6490t, Q.y(this.f6483m)) & 7) == 5) {
                iD += this.f6483m.getWidth();
            }
            if (lVar.n(iD, iM)) {
                m.a aVar = this.f6485o;
                if (aVar == null) {
                    return true;
                }
                aVar.c(rVar);
                return true;
            }
        }
        return false;
    }

    @Override // androidx.appcompat.view.menu.m
    public void g(boolean z4) {
        this.f6488r = false;
        f fVar = this.f6474d;
        if (fVar != null) {
            fVar.notifyDataSetChanged();
        }
    }

    @Override // androidx.appcompat.view.menu.m
    public boolean h() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.k
    public void o(View view) {
        this.f6483m = view;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        this.f6487q = true;
        this.f6473c.close();
        ViewTreeObserver viewTreeObserver = this.f6486p;
        if (viewTreeObserver != null) {
            if (!viewTreeObserver.isAlive()) {
                this.f6486p = this.f6484n.getViewTreeObserver();
            }
            this.f6486p.removeGlobalOnLayoutListener(this.f6480j);
            this.f6486p = null;
        }
        this.f6484n.removeOnAttachStateChangeListener(this.f6481k);
        PopupWindow.OnDismissListener onDismissListener = this.f6482l;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    @Override // android.view.View.OnKeyListener
    public boolean onKey(View view, int i5, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i5 != 82) {
            return false;
        }
        dismiss();
        return true;
    }

    @Override // androidx.appcompat.view.menu.p
    public ListView p() {
        return this.f6479i.p();
    }

    @Override // androidx.appcompat.view.menu.k
    public void r(boolean z4) {
        this.f6474d.d(z4);
    }

    @Override // androidx.appcompat.view.menu.k
    public void s(int i5) {
        this.f6490t = i5;
    }

    @Override // androidx.appcompat.view.menu.k
    public void t(int i5) {
        this.f6479i.f(i5);
    }

    @Override // androidx.appcompat.view.menu.k
    public void u(PopupWindow.OnDismissListener onDismissListener) {
        this.f6482l = onDismissListener;
    }

    @Override // androidx.appcompat.view.menu.k
    public void v(boolean z4) {
        this.f6491u = z4;
    }

    @Override // androidx.appcompat.view.menu.k
    public void w(int i5) {
        this.f6479i.j(i5);
    }

    /* JADX INFO: compiled from: StandardMenuPopup.java */
    class b implements View.OnAttachStateChangeListener {
        b() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            ViewTreeObserver viewTreeObserver = q.this.f6486p;
            if (viewTreeObserver != null) {
                if (!viewTreeObserver.isAlive()) {
                    q.this.f6486p = view.getViewTreeObserver();
                }
                q qVar = q.this;
                qVar.f6486p.removeGlobalOnLayoutListener(qVar.f6480j);
            }
            view.removeOnAttachStateChangeListener(this);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }
    }

    @Override // androidx.appcompat.view.menu.k
    public void k(g gVar) {
    }
}
