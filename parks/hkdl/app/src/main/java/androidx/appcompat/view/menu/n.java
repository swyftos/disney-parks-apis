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

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
final class n extends i implements PopupWindow.OnDismissListener, AdapterView.OnItemClickListener, k, View.OnKeyListener {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final int f1415v = i.g.f16872m;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f1416b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final f f1417c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final e f1418d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f1419e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f1420f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f1421g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f1422h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final MenuPopupWindow f1423i;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private PopupWindow.OnDismissListener f1426l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private View f1427m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    View f1428n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private k.a f1429o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    ViewTreeObserver f1430p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f1431q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f1432r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f1433s;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f1435u;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final ViewTreeObserver.OnGlobalLayoutListener f1424j = new a();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final View.OnAttachStateChangeListener f1425k = new b();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f1434t = 0;

    class a implements ViewTreeObserver.OnGlobalLayoutListener {
        a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (!n.this.a() || n.this.f1423i.A()) {
                return;
            }
            View view = n.this.f1428n;
            if (view == null || !view.isShown()) {
                n.this.dismiss();
            } else {
                n.this.f1423i.show();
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
            ViewTreeObserver viewTreeObserver = n.this.f1430p;
            if (viewTreeObserver != null) {
                if (!viewTreeObserver.isAlive()) {
                    n.this.f1430p = view.getViewTreeObserver();
                }
                n nVar = n.this;
                nVar.f1430p.removeGlobalOnLayoutListener(nVar.f1424j);
            }
            view.removeOnAttachStateChangeListener(this);
        }
    }

    public n(Context context, f fVar, View view, int i6, int i7, boolean z6) {
        this.f1416b = context;
        this.f1417c = fVar;
        this.f1419e = z6;
        this.f1418d = new e(fVar, LayoutInflater.from(context), z6, f1415v);
        this.f1421g = i6;
        this.f1422h = i7;
        Resources resources = context.getResources();
        this.f1420f = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(i.d.f16800d));
        this.f1427m = view;
        this.f1423i = new MenuPopupWindow(context, null, i6, i7);
        fVar.c(this, context);
    }

    private boolean y() {
        View view;
        if (a()) {
            return true;
        }
        if (this.f1431q || (view = this.f1427m) == null) {
            return false;
        }
        this.f1428n = view;
        this.f1423i.J(this);
        this.f1423i.K(this);
        this.f1423i.I(true);
        View view2 = this.f1428n;
        boolean z6 = this.f1430p == null;
        ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
        this.f1430p = viewTreeObserver;
        if (z6) {
            viewTreeObserver.addOnGlobalLayoutListener(this.f1424j);
        }
        view2.addOnAttachStateChangeListener(this.f1425k);
        this.f1423i.C(view2);
        this.f1423i.F(this.f1434t);
        if (!this.f1432r) {
            this.f1433s = i.n(this.f1418d, null, this.f1416b, this.f1420f);
            this.f1432r = true;
        }
        this.f1423i.E(this.f1433s);
        this.f1423i.H(2);
        this.f1423i.G(m());
        this.f1423i.show();
        ListView listViewJ = this.f1423i.j();
        listViewJ.setOnKeyListener(this);
        if (this.f1435u && this.f1417c.x() != null) {
            FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(this.f1416b).inflate(i.g.f16871l, (ViewGroup) listViewJ, false);
            TextView textView = (TextView) frameLayout.findViewById(R.id.title);
            if (textView != null) {
                textView.setText(this.f1417c.x());
            }
            frameLayout.setEnabled(false);
            listViewJ.addHeaderView(frameLayout, null, false);
        }
        this.f1423i.o(this.f1418d);
        this.f1423i.show();
        return true;
    }

    @Override // n.b
    public boolean a() {
        return !this.f1431q && this.f1423i.a();
    }

    @Override // androidx.appcompat.view.menu.k
    public void b(f fVar, boolean z6) {
        if (fVar != this.f1417c) {
            return;
        }
        dismiss();
        k.a aVar = this.f1429o;
        if (aVar != null) {
            aVar.b(fVar, z6);
        }
    }

    @Override // androidx.appcompat.view.menu.k
    public void d(boolean z6) {
        this.f1432r = false;
        e eVar = this.f1418d;
        if (eVar != null) {
            eVar.notifyDataSetChanged();
        }
    }

    @Override // n.b
    public void dismiss() {
        if (a()) {
            this.f1423i.dismiss();
        }
    }

    @Override // androidx.appcompat.view.menu.k
    public boolean e() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.k
    public void h(k.a aVar) {
        this.f1429o = aVar;
    }

    @Override // androidx.appcompat.view.menu.k
    public boolean i(o oVar) {
        if (oVar.hasVisibleItems()) {
            j jVar = new j(this.f1416b, oVar, this.f1428n, this.f1419e, this.f1421g, this.f1422h);
            jVar.j(this.f1429o);
            jVar.g(i.w(oVar));
            jVar.i(this.f1426l);
            this.f1426l = null;
            this.f1417c.e(false);
            int iK = this.f1423i.k();
            int iH = this.f1423i.h();
            if ((Gravity.getAbsoluteGravity(this.f1434t, this.f1427m.getLayoutDirection()) & 7) == 5) {
                iK += this.f1427m.getWidth();
            }
            if (jVar.n(iK, iH)) {
                k.a aVar = this.f1429o;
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
        return this.f1423i.j();
    }

    @Override // androidx.appcompat.view.menu.i
    public void k(f fVar) {
    }

    @Override // androidx.appcompat.view.menu.i
    public void o(View view) {
        this.f1427m = view;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        this.f1431q = true;
        this.f1417c.close();
        ViewTreeObserver viewTreeObserver = this.f1430p;
        if (viewTreeObserver != null) {
            if (!viewTreeObserver.isAlive()) {
                this.f1430p = this.f1428n.getViewTreeObserver();
            }
            this.f1430p.removeGlobalOnLayoutListener(this.f1424j);
            this.f1430p = null;
        }
        this.f1428n.removeOnAttachStateChangeListener(this.f1425k);
        PopupWindow.OnDismissListener onDismissListener = this.f1426l;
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
    public void q(boolean z6) {
        this.f1418d.d(z6);
    }

    @Override // androidx.appcompat.view.menu.i
    public void r(int i6) {
        this.f1434t = i6;
    }

    @Override // androidx.appcompat.view.menu.i
    public void s(int i6) {
        this.f1423i.l(i6);
    }

    @Override // n.b
    public void show() {
        if (!y()) {
            throw new IllegalStateException("StandardMenuPopup cannot be used without an anchor");
        }
    }

    @Override // androidx.appcompat.view.menu.i
    public void t(PopupWindow.OnDismissListener onDismissListener) {
        this.f1426l = onDismissListener;
    }

    @Override // androidx.appcompat.view.menu.i
    public void u(boolean z6) {
        this.f1435u = z6;
    }

    @Override // androidx.appcompat.view.menu.i
    public void v(int i6) {
        this.f1423i.e(i6);
    }
}
