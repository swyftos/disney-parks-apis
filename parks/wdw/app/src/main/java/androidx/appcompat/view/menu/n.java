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
import androidx.appcompat.widget.MenuPopupWindow;

/* JADX INFO: loaded from: classes.dex */
final class n extends i implements PopupWindow.OnDismissListener, AdapterView.OnItemClickListener, k, View.OnKeyListener {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final int f1332v = i.g.abc_popup_menu_item_layout;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f1333b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final f f1334c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final e f1335d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f1336e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f1337f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f1338g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f1339h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final MenuPopupWindow f1340i;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private PopupWindow.OnDismissListener f1343l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private View f1344m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    View f1345n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private k.a f1346o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    ViewTreeObserver f1347p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f1348q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f1349r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f1350s;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f1352u;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final ViewTreeObserver.OnGlobalLayoutListener f1341j = new a();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final View.OnAttachStateChangeListener f1342k = new b();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f1351t = 0;

    class a implements ViewTreeObserver.OnGlobalLayoutListener {
        a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (!n.this.a() || n.this.f1340i.A()) {
                return;
            }
            View view = n.this.f1345n;
            if (view == null || !view.isShown()) {
                n.this.dismiss();
            } else {
                n.this.f1340i.show();
            }
        }
    }

    class b implements View.OnAttachStateChangeListener {
        b() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            ViewTreeObserver viewTreeObserver = n.this.f1347p;
            if (viewTreeObserver != null) {
                if (!viewTreeObserver.isAlive()) {
                    n.this.f1347p = view.getViewTreeObserver();
                }
                n nVar = n.this;
                nVar.f1347p.removeGlobalOnLayoutListener(nVar.f1341j);
            }
            view.removeOnAttachStateChangeListener(this);
        }
    }

    public n(Context context, f fVar, View view, int i6, int i7, boolean z5) {
        this.f1333b = context;
        this.f1334c = fVar;
        this.f1336e = z5;
        this.f1335d = new e(fVar, LayoutInflater.from(context), z5, f1332v);
        this.f1338g = i6;
        this.f1339h = i7;
        Resources resources = context.getResources();
        this.f1337f = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(i.d.abc_config_prefDialogWidth));
        this.f1344m = view;
        this.f1340i = new MenuPopupWindow(context, null, i6, i7);
        fVar.c(this, context);
    }

    private boolean y() {
        View view;
        if (a()) {
            return true;
        }
        if (this.f1348q || (view = this.f1344m) == null) {
            return false;
        }
        this.f1345n = view;
        this.f1340i.J(this);
        this.f1340i.K(this);
        this.f1340i.I(true);
        View view2 = this.f1345n;
        boolean z5 = this.f1347p == null;
        ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
        this.f1347p = viewTreeObserver;
        if (z5) {
            viewTreeObserver.addOnGlobalLayoutListener(this.f1341j);
        }
        view2.addOnAttachStateChangeListener(this.f1342k);
        this.f1340i.C(view2);
        this.f1340i.F(this.f1351t);
        if (!this.f1349r) {
            this.f1350s = i.n(this.f1335d, null, this.f1333b, this.f1337f);
            this.f1349r = true;
        }
        this.f1340i.E(this.f1350s);
        this.f1340i.H(2);
        this.f1340i.G(m());
        this.f1340i.show();
        ListView listViewJ = this.f1340i.j();
        listViewJ.setOnKeyListener(this);
        if (this.f1352u && this.f1334c.x() != null) {
            FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(this.f1333b).inflate(i.g.abc_popup_menu_header_item_layout, (ViewGroup) listViewJ, false);
            TextView textView = (TextView) frameLayout.findViewById(R.id.title);
            if (textView != null) {
                textView.setText(this.f1334c.x());
            }
            frameLayout.setEnabled(false);
            listViewJ.addHeaderView(frameLayout, null, false);
        }
        this.f1340i.o(this.f1335d);
        this.f1340i.show();
        return true;
    }

    @Override // n.b
    public boolean a() {
        return !this.f1348q && this.f1340i.a();
    }

    @Override // androidx.appcompat.view.menu.k
    public void b(f fVar, boolean z5) {
        if (fVar != this.f1334c) {
            return;
        }
        dismiss();
        k.a aVar = this.f1346o;
        if (aVar != null) {
            aVar.b(fVar, z5);
        }
    }

    @Override // androidx.appcompat.view.menu.k
    public void d(boolean z5) {
        this.f1349r = false;
        e eVar = this.f1335d;
        if (eVar != null) {
            eVar.notifyDataSetChanged();
        }
    }

    @Override // n.b
    public void dismiss() {
        if (a()) {
            this.f1340i.dismiss();
        }
    }

    @Override // androidx.appcompat.view.menu.k
    public boolean e() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.k
    public void h(k.a aVar) {
        this.f1346o = aVar;
    }

    @Override // androidx.appcompat.view.menu.k
    public boolean i(o oVar) {
        if (oVar.hasVisibleItems()) {
            j jVar = new j(this.f1333b, oVar, this.f1345n, this.f1336e, this.f1338g, this.f1339h);
            jVar.j(this.f1346o);
            jVar.g(i.w(oVar));
            jVar.i(this.f1343l);
            this.f1343l = null;
            this.f1334c.e(false);
            int iK = this.f1340i.k();
            int iH = this.f1340i.h();
            if ((Gravity.getAbsoluteGravity(this.f1351t, this.f1344m.getLayoutDirection()) & 7) == 5) {
                iK += this.f1344m.getWidth();
            }
            if (jVar.n(iK, iH)) {
                k.a aVar = this.f1346o;
                if (aVar == null) {
                    return true;
                }
                aVar.c(oVar);
                return true;
            }
        }
        return false;
    }

    @Override // n.b
    public ListView j() {
        return this.f1340i.j();
    }

    @Override // androidx.appcompat.view.menu.i
    public void k(f fVar) {
    }

    @Override // androidx.appcompat.view.menu.i
    public void o(View view) {
        this.f1344m = view;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        this.f1348q = true;
        this.f1334c.close();
        ViewTreeObserver viewTreeObserver = this.f1347p;
        if (viewTreeObserver != null) {
            if (!viewTreeObserver.isAlive()) {
                this.f1347p = this.f1345n.getViewTreeObserver();
            }
            this.f1347p.removeGlobalOnLayoutListener(this.f1341j);
            this.f1347p = null;
        }
        this.f1345n.removeOnAttachStateChangeListener(this.f1342k);
        PopupWindow.OnDismissListener onDismissListener = this.f1343l;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    @Override // android.view.View.OnKeyListener
    public boolean onKey(View view, int i6, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i6 != 82) {
            return false;
        }
        dismiss();
        return true;
    }

    @Override // androidx.appcompat.view.menu.i
    public void q(boolean z5) {
        this.f1335d.d(z5);
    }

    @Override // androidx.appcompat.view.menu.i
    public void r(int i6) {
        this.f1351t = i6;
    }

    @Override // androidx.appcompat.view.menu.i
    public void s(int i6) {
        this.f1340i.l(i6);
    }

    @Override // n.b
    public void show() {
        if (!y()) {
            throw new IllegalStateException("StandardMenuPopup cannot be used without an anchor");
        }
    }

    @Override // androidx.appcompat.view.menu.i
    public void t(PopupWindow.OnDismissListener onDismissListener) {
        this.f1343l = onDismissListener;
    }

    @Override // androidx.appcompat.view.menu.i
    public void u(boolean z5) {
        this.f1352u = z5;
    }

    @Override // androidx.appcompat.view.menu.i
    public void v(int i6) {
        this.f1340i.e(i6);
    }
}
