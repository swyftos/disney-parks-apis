package androidx.appcompat.view.menu;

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
import p159m0.Q;

/* JADX INFO: compiled from: StandardMenuPopup.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class q extends k implements PopupWindow.OnDismissListener, AdapterView.OnItemClickListener, m, View.OnKeyListener {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final int f15823v = R$layout.abc_popup_menu_item_layout;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f15824b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final g f15825c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final f f15826d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f15827e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f15828f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f15829g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f15830h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final M f15831i;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private PopupWindow.OnDismissListener f15834l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private View f15835m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    View f15836n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private m.a f15837o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    ViewTreeObserver f15838p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f15839q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f15840r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f15841s;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f15843u;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final ViewTreeObserver.OnGlobalLayoutListener f15832j = new a();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final View.OnAttachStateChangeListener f15833k = new b();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f15842t = 0;

    /* JADX INFO: compiled from: StandardMenuPopup.java */
    class a implements ViewTreeObserver.OnGlobalLayoutListener {
        a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (!q.this.a() || q.this.f15831i.B()) {
                return;
            }
            View view = q.this.f15836n;
            if (view == null || !view.isShown()) {
                q.this.dismiss();
            } else {
                q.this.f15831i.c();
            }
        }
    }

    public q(Context context, g gVar, View view, int i10, int i11, boolean z10) {
        this.f15824b = context;
        this.f15825c = gVar;
        this.f15827e = z10;
        this.f15826d = new f(gVar, LayoutInflater.from(context), z10, f15823v);
        this.f15829g = i10;
        this.f15830h = i11;
        Resources resources = context.getResources();
        this.f15828f = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R$dimen.abc_config_prefDialogWidth));
        this.f15835m = view;
        this.f15831i = new M(context, null, i10, i11);
        gVar.c(this, context);
    }

    private boolean z() {
        View view;
        if (a()) {
            return true;
        }
        if (this.f15839q || (view = this.f15835m) == null) {
            return false;
        }
        this.f15836n = view;
        this.f15831i.K(this);
        this.f15831i.L(this);
        this.f15831i.J(true);
        View view2 = this.f15836n;
        boolean z10 = this.f15838p == null;
        ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
        this.f15838p = viewTreeObserver;
        if (z10) {
            viewTreeObserver.addOnGlobalLayoutListener(this.f15832j);
        }
        view2.addOnAttachStateChangeListener(this.f15833k);
        this.f15831i.D(view2);
        this.f15831i.G(this.f15842t);
        if (!this.f15840r) {
            this.f15841s = k.n(this.f15826d, null, this.f15824b, this.f15828f);
            this.f15840r = true;
        }
        this.f15831i.F(this.f15841s);
        this.f15831i.I(2);
        this.f15831i.H(m());
        this.f15831i.c();
        ListView listViewP = this.f15831i.p();
        listViewP.setOnKeyListener(this);
        if (this.f15843u && this.f15825c.x() != null) {
            FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(this.f15824b).inflate(R$layout.abc_popup_menu_header_item_layout, (ViewGroup) listViewP, false);
            TextView textView = (TextView) frameLayout.findViewById(R.id.title);
            if (textView != null) {
                textView.setText(this.f15825c.x());
            }
            frameLayout.setEnabled(false);
            listViewP.addHeaderView(frameLayout, null, false);
        }
        this.f15831i.n(this.f15826d);
        this.f15831i.c();
        return true;
    }

    @Override // androidx.appcompat.view.menu.p
    public boolean a() {
        return !this.f15839q && this.f15831i.a();
    }

    @Override // androidx.appcompat.view.menu.m
    public void b(g gVar, boolean z10) {
        if (gVar != this.f15825c) {
            return;
        }
        dismiss();
        m.a aVar = this.f15837o;
        if (aVar != null) {
            aVar.b(gVar, z10);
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
            this.f15831i.dismiss();
        }
    }

    @Override // androidx.appcompat.view.menu.m
    public void e(m.a aVar) {
        this.f15837o = aVar;
    }

    @Override // androidx.appcompat.view.menu.m
    public boolean f(r rVar) {
        if (rVar.hasVisibleItems()) {
            l lVar = new l(this.f15824b, rVar, this.f15836n, this.f15827e, this.f15829g, this.f15830h);
            lVar.j(this.f15837o);
            lVar.g(k.x(rVar));
            lVar.i(this.f15834l);
            this.f15834l = null;
            this.f15825c.e(false);
            int iD = this.f15831i.d();
            int iM = this.f15831i.m();
            if ((Gravity.getAbsoluteGravity(this.f15842t, Q.y(this.f15835m)) & 7) == 5) {
                iD += this.f15835m.getWidth();
            }
            if (lVar.n(iD, iM)) {
                m.a aVar = this.f15837o;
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
    public void g(boolean z10) {
        this.f15840r = false;
        f fVar = this.f15826d;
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
        this.f15835m = view;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        this.f15839q = true;
        this.f15825c.close();
        ViewTreeObserver viewTreeObserver = this.f15838p;
        if (viewTreeObserver != null) {
            if (!viewTreeObserver.isAlive()) {
                this.f15838p = this.f15836n.getViewTreeObserver();
            }
            this.f15838p.removeGlobalOnLayoutListener(this.f15832j);
            this.f15838p = null;
        }
        this.f15836n.removeOnAttachStateChangeListener(this.f15833k);
        PopupWindow.OnDismissListener onDismissListener = this.f15834l;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    @Override // android.view.View.OnKeyListener
    public boolean onKey(View view, int i10, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i10 != 82) {
            return false;
        }
        dismiss();
        return true;
    }

    @Override // androidx.appcompat.view.menu.p
    public ListView p() {
        return this.f15831i.p();
    }

    @Override // androidx.appcompat.view.menu.k
    public void r(boolean z10) {
        this.f15826d.d(z10);
    }

    @Override // androidx.appcompat.view.menu.k
    public void s(int i10) {
        this.f15842t = i10;
    }

    @Override // androidx.appcompat.view.menu.k
    public void t(int i10) {
        this.f15831i.f(i10);
    }

    @Override // androidx.appcompat.view.menu.k
    public void u(PopupWindow.OnDismissListener onDismissListener) {
        this.f15834l = onDismissListener;
    }

    @Override // androidx.appcompat.view.menu.k
    public void v(boolean z10) {
        this.f15843u = z10;
    }

    @Override // androidx.appcompat.view.menu.k
    public void w(int i10) {
        this.f15831i.j(i10);
    }

    /* JADX INFO: compiled from: StandardMenuPopup.java */
    class b implements View.OnAttachStateChangeListener {
        b() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            ViewTreeObserver viewTreeObserver = q.this.f15838p;
            if (viewTreeObserver != null) {
                if (!viewTreeObserver.isAlive()) {
                    q.this.f15838p = view.getViewTreeObserver();
                }
                q qVar = q.this;
                qVar.f15838p.removeGlobalOnLayoutListener(qVar.f15832j);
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
