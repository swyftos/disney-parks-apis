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

/* JADX INFO: loaded from: dlr-dex\classes.dex */
final class n extends i implements PopupWindow.OnDismissListener, AdapterView.OnItemClickListener, k, View.OnKeyListener {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final int f1335v = i.g.f12257m;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f1336b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final f f1337c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final e f1338d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f1339e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f1340f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f1341g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f1342h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final MenuPopupWindow f1343i;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private PopupWindow.OnDismissListener f1346l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private View f1347m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    View f1348n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private k.a f1349o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    ViewTreeObserver f1350p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f1351q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f1352r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f1353s;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f1355u;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final ViewTreeObserver.OnGlobalLayoutListener f1344j = new a();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final View.OnAttachStateChangeListener f1345k = new b();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f1354t = 0;

    class a implements ViewTreeObserver.OnGlobalLayoutListener {
        a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (!n.this.a() || n.this.f1343i.A()) {
                return;
            }
            View view = n.this.f1348n;
            if (view == null || !view.isShown()) {
                n.this.dismiss();
            } else {
                n.this.f1343i.show();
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
            ViewTreeObserver viewTreeObserver = n.this.f1350p;
            if (viewTreeObserver != null) {
                if (!viewTreeObserver.isAlive()) {
                    n.this.f1350p = view.getViewTreeObserver();
                }
                n nVar = n.this;
                nVar.f1350p.removeGlobalOnLayoutListener(nVar.f1344j);
            }
            view.removeOnAttachStateChangeListener(this);
        }
    }

    public n(Context context, f fVar, View view, int i6, int i7, boolean z5) {
        this.f1336b = context;
        this.f1337c = fVar;
        this.f1339e = z5;
        this.f1338d = new e(fVar, LayoutInflater.from(context), z5, f1335v);
        this.f1341g = i6;
        this.f1342h = i7;
        Resources resources = context.getResources();
        this.f1340f = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(i.d.f12185d));
        this.f1347m = view;
        this.f1343i = new MenuPopupWindow(context, null, i6, i7);
        fVar.c(this, context);
    }

    private boolean y() {
        View view;
        if (a()) {
            return true;
        }
        if (this.f1351q || (view = this.f1347m) == null) {
            return false;
        }
        this.f1348n = view;
        this.f1343i.J(this);
        this.f1343i.K(this);
        this.f1343i.I(true);
        View view2 = this.f1348n;
        boolean z5 = this.f1350p == null;
        ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
        this.f1350p = viewTreeObserver;
        if (z5) {
            viewTreeObserver.addOnGlobalLayoutListener(this.f1344j);
        }
        view2.addOnAttachStateChangeListener(this.f1345k);
        this.f1343i.C(view2);
        this.f1343i.F(this.f1354t);
        if (!this.f1352r) {
            this.f1353s = i.n(this.f1338d, null, this.f1336b, this.f1340f);
            this.f1352r = true;
        }
        this.f1343i.E(this.f1353s);
        this.f1343i.H(2);
        this.f1343i.G(m());
        this.f1343i.show();
        ListView listViewJ = this.f1343i.j();
        listViewJ.setOnKeyListener(this);
        if (this.f1355u && this.f1337c.x() != null) {
            FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(this.f1336b).inflate(i.g.f12256l, (ViewGroup) listViewJ, false);
            TextView textView = (TextView) frameLayout.findViewById(R.id.title);
            if (textView != null) {
                textView.setText(this.f1337c.x());
            }
            frameLayout.setEnabled(false);
            listViewJ.addHeaderView(frameLayout, null, false);
        }
        this.f1343i.o(this.f1338d);
        this.f1343i.show();
        return true;
    }

    @Override // n.b
    public boolean a() {
        return !this.f1351q && this.f1343i.a();
    }

    @Override // androidx.appcompat.view.menu.k
    public void b(f fVar, boolean z5) {
        if (fVar != this.f1337c) {
            return;
        }
        dismiss();
        k.a aVar = this.f1349o;
        if (aVar != null) {
            aVar.b(fVar, z5);
        }
    }

    @Override // androidx.appcompat.view.menu.k
    public void d(boolean z5) {
        this.f1352r = false;
        e eVar = this.f1338d;
        if (eVar != null) {
            eVar.notifyDataSetChanged();
        }
    }

    @Override // n.b
    public void dismiss() {
        if (a()) {
            this.f1343i.dismiss();
        }
    }

    @Override // androidx.appcompat.view.menu.k
    public boolean e() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.k
    public void h(k.a aVar) {
        this.f1349o = aVar;
    }

    @Override // androidx.appcompat.view.menu.k
    public boolean i(o oVar) {
        if (oVar.hasVisibleItems()) {
            j jVar = new j(this.f1336b, oVar, this.f1348n, this.f1339e, this.f1341g, this.f1342h);
            jVar.j(this.f1349o);
            jVar.g(i.w(oVar));
            jVar.i(this.f1346l);
            this.f1346l = null;
            this.f1337c.e(false);
            int iK = this.f1343i.k();
            int iH = this.f1343i.h();
            if ((Gravity.getAbsoluteGravity(this.f1354t, this.f1347m.getLayoutDirection()) & 7) == 5) {
                iK += this.f1347m.getWidth();
            }
            if (jVar.n(iK, iH)) {
                k.a aVar = this.f1349o;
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
        return this.f1343i.j();
    }

    @Override // androidx.appcompat.view.menu.i
    public void k(f fVar) {
    }

    @Override // androidx.appcompat.view.menu.i
    public void o(View view) {
        this.f1347m = view;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        this.f1351q = true;
        this.f1337c.close();
        ViewTreeObserver viewTreeObserver = this.f1350p;
        if (viewTreeObserver != null) {
            if (!viewTreeObserver.isAlive()) {
                this.f1350p = this.f1348n.getViewTreeObserver();
            }
            this.f1350p.removeGlobalOnLayoutListener(this.f1344j);
            this.f1350p = null;
        }
        this.f1348n.removeOnAttachStateChangeListener(this.f1345k);
        PopupWindow.OnDismissListener onDismissListener = this.f1346l;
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
        this.f1338d.d(z5);
    }

    @Override // androidx.appcompat.view.menu.i
    public void r(int i6) {
        this.f1354t = i6;
    }

    @Override // androidx.appcompat.view.menu.i
    public void s(int i6) {
        this.f1343i.l(i6);
    }

    @Override // n.b
    public void show() {
        if (!y()) {
            throw new IllegalStateException("StandardMenuPopup cannot be used without an anchor");
        }
    }

    @Override // androidx.appcompat.view.menu.i
    public void t(PopupWindow.OnDismissListener onDismissListener) {
        this.f1346l = onDismissListener;
    }

    @Override // androidx.appcompat.view.menu.i
    public void u(boolean z5) {
        this.f1355u = z5;
    }

    @Override // androidx.appcompat.view.menu.i
    public void v(int i6) {
        this.f1343i.e(i6);
    }
}
