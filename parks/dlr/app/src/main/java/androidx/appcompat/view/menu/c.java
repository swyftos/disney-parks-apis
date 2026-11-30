package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Handler;
import android.os.SystemClock;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.appcompat.widget.MenuPopupWindow;
import androidx.appcompat.widget.w;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
final class c extends i implements k, View.OnKeyListener, PopupWindow.OnDismissListener {
    private static final int B = i.g.f12249e;
    boolean A;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f1211b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f1212c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f1213d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f1214e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f1215f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final Handler f1216g;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private View f1224o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    View f1225p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f1227r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f1228s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f1229t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f1230u;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f1232w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private k.a f1233x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    ViewTreeObserver f1234y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private PopupWindow.OnDismissListener f1235z;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final List<f> f1217h = new ArrayList();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final List<d> f1218i = new ArrayList();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final ViewTreeObserver.OnGlobalLayoutListener f1219j = new a();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final View.OnAttachStateChangeListener f1220k = new b();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final w f1221l = new C0014c();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f1222m = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f1223n = 0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f1231v = false;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f1226q = C();

    class a implements ViewTreeObserver.OnGlobalLayoutListener {
        a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (!c.this.a() || c.this.f1218i.size() <= 0 || c.this.f1218i.get(0).f1243a.A()) {
                return;
            }
            View view = c.this.f1225p;
            if (view == null || !view.isShown()) {
                c.this.dismiss();
                return;
            }
            Iterator<d> it = c.this.f1218i.iterator();
            while (it.hasNext()) {
                it.next().f1243a.show();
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
            ViewTreeObserver viewTreeObserver = c.this.f1234y;
            if (viewTreeObserver != null) {
                if (!viewTreeObserver.isAlive()) {
                    c.this.f1234y = view.getViewTreeObserver();
                }
                c cVar = c.this;
                cVar.f1234y.removeGlobalOnLayoutListener(cVar.f1219j);
            }
            view.removeOnAttachStateChangeListener(this);
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.view.menu.c$c, reason: collision with other inner class name */
    class C0014c implements w {

        /* JADX INFO: renamed from: androidx.appcompat.view.menu.c$c$a */
        class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ d f1239a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ MenuItem f1240b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ f f1241c;

            a(d dVar, MenuItem menuItem, f fVar) {
                this.f1239a = dVar;
                this.f1240b = menuItem;
                this.f1241c = fVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                d dVar = this.f1239a;
                if (dVar != null) {
                    c.this.A = true;
                    dVar.f1244b.e(false);
                    c.this.A = false;
                }
                if (this.f1240b.isEnabled() && this.f1240b.hasSubMenu()) {
                    this.f1241c.M(this.f1240b, 4);
                }
            }
        }

        C0014c() {
        }

        @Override // androidx.appcompat.widget.w
        public void c(f fVar, MenuItem menuItem) {
            c.this.f1216g.removeCallbacksAndMessages(null);
            int size = c.this.f1218i.size();
            int i6 = 0;
            while (true) {
                if (i6 >= size) {
                    i6 = -1;
                    break;
                } else if (fVar == c.this.f1218i.get(i6).f1244b) {
                    break;
                } else {
                    i6++;
                }
            }
            if (i6 == -1) {
                return;
            }
            int i7 = i6 + 1;
            c.this.f1216g.postAtTime(new a(i7 < c.this.f1218i.size() ? c.this.f1218i.get(i7) : null, menuItem, fVar), fVar, SystemClock.uptimeMillis() + 200);
        }

        @Override // androidx.appcompat.widget.w
        public void i(f fVar, MenuItem menuItem) {
            c.this.f1216g.removeCallbacksAndMessages(fVar);
        }
    }

    private static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final MenuPopupWindow f1243a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final f f1244b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f1245c;

        public d(MenuPopupWindow menuPopupWindow, f fVar, int i6) {
            this.f1243a = menuPopupWindow;
            this.f1244b = fVar;
            this.f1245c = i6;
        }

        public ListView a() {
            return this.f1243a.j();
        }
    }

    public c(Context context, View view, int i6, int i7, boolean z5) {
        this.f1211b = context;
        this.f1224o = view;
        this.f1213d = i6;
        this.f1214e = i7;
        this.f1215f = z5;
        Resources resources = context.getResources();
        this.f1212c = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(i.d.f12185d));
        this.f1216g = new Handler();
    }

    private MenuItem A(f fVar, f fVar2) {
        int size = fVar.size();
        for (int i6 = 0; i6 < size; i6++) {
            MenuItem item = fVar.getItem(i6);
            if (item.hasSubMenu() && fVar2 == item.getSubMenu()) {
                return item;
            }
        }
        return null;
    }

    private View B(d dVar, f fVar) {
        e eVar;
        int headersCount;
        int firstVisiblePosition;
        MenuItem menuItemA = A(dVar.f1244b, fVar);
        if (menuItemA == null) {
            return null;
        }
        ListView listViewA = dVar.a();
        ListAdapter adapter = listViewA.getAdapter();
        int i6 = 0;
        if (adapter instanceof HeaderViewListAdapter) {
            HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
            headersCount = headerViewListAdapter.getHeadersCount();
            eVar = (e) headerViewListAdapter.getWrappedAdapter();
        } else {
            eVar = (e) adapter;
            headersCount = 0;
        }
        int count = eVar.getCount();
        while (true) {
            if (i6 >= count) {
                i6 = -1;
                break;
            }
            if (menuItemA == eVar.getItem(i6)) {
                break;
            }
            i6++;
        }
        if (i6 != -1 && (firstVisiblePosition = (i6 + headersCount) - listViewA.getFirstVisiblePosition()) >= 0 && firstVisiblePosition < listViewA.getChildCount()) {
            return listViewA.getChildAt(firstVisiblePosition);
        }
        return null;
    }

    private int C() {
        return this.f1224o.getLayoutDirection() == 1 ? 0 : 1;
    }

    private int D(int i6) {
        List<d> list = this.f1218i;
        ListView listViewA = list.get(list.size() - 1).a();
        int[] iArr = new int[2];
        listViewA.getLocationOnScreen(iArr);
        Rect rect = new Rect();
        this.f1225p.getWindowVisibleDisplayFrame(rect);
        if (this.f1226q == 1) {
            return (iArr[0] + listViewA.getWidth()) + i6 > rect.right ? 0 : 1;
        }
        return iArr[0] - i6 < 0 ? 1 : 0;
    }

    private void E(f fVar) {
        d dVar;
        View viewB;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.f1211b);
        e eVar = new e(fVar, layoutInflaterFrom, this.f1215f, B);
        if (!a() && this.f1231v) {
            eVar.d(true);
        } else if (a()) {
            eVar.d(i.w(fVar));
        }
        int iN = i.n(eVar, null, this.f1211b, this.f1212c);
        MenuPopupWindow menuPopupWindowY = y();
        menuPopupWindowY.o(eVar);
        menuPopupWindowY.E(iN);
        menuPopupWindowY.F(this.f1223n);
        if (this.f1218i.size() > 0) {
            List<d> list = this.f1218i;
            dVar = list.get(list.size() - 1);
            viewB = B(dVar, fVar);
        } else {
            dVar = null;
            viewB = null;
        }
        if (viewB != null) {
            menuPopupWindowY.U(false);
            menuPopupWindowY.R(null);
            int iD = D(iN);
            boolean z5 = iD == 1;
            this.f1226q = iD;
            menuPopupWindowY.C(viewB);
            if ((this.f1223n & 5) != 5) {
                iN = z5 ? viewB.getWidth() : 0 - iN;
            } else if (!z5) {
                iN = 0 - viewB.getWidth();
            }
            menuPopupWindowY.l(iN);
            menuPopupWindowY.M(true);
            menuPopupWindowY.e(0);
        } else {
            if (this.f1227r) {
                menuPopupWindowY.l(this.f1229t);
            }
            if (this.f1228s) {
                menuPopupWindowY.e(this.f1230u);
            }
            menuPopupWindowY.G(m());
        }
        this.f1218i.add(new d(menuPopupWindowY, fVar, this.f1226q));
        menuPopupWindowY.show();
        ListView listViewJ = menuPopupWindowY.j();
        listViewJ.setOnKeyListener(this);
        if (dVar == null && this.f1232w && fVar.x() != null) {
            FrameLayout frameLayout = (FrameLayout) layoutInflaterFrom.inflate(i.g.f12256l, (ViewGroup) listViewJ, false);
            TextView textView = (TextView) frameLayout.findViewById(R.id.title);
            frameLayout.setEnabled(false);
            textView.setText(fVar.x());
            listViewJ.addHeaderView(frameLayout, null, false);
            menuPopupWindowY.show();
        }
    }

    private MenuPopupWindow y() {
        MenuPopupWindow menuPopupWindow = new MenuPopupWindow(this.f1211b, null, this.f1213d, this.f1214e);
        menuPopupWindow.T(this.f1221l);
        menuPopupWindow.K(this);
        menuPopupWindow.J(this);
        menuPopupWindow.C(this.f1224o);
        menuPopupWindow.F(this.f1223n);
        menuPopupWindow.I(true);
        menuPopupWindow.H(2);
        return menuPopupWindow;
    }

    private int z(f fVar) {
        int size = this.f1218i.size();
        for (int i6 = 0; i6 < size; i6++) {
            if (fVar == this.f1218i.get(i6).f1244b) {
                return i6;
            }
        }
        return -1;
    }

    @Override // n.b
    public boolean a() {
        return this.f1218i.size() > 0 && this.f1218i.get(0).f1243a.a();
    }

    @Override // androidx.appcompat.view.menu.k
    public void b(f fVar, boolean z5) {
        int iZ = z(fVar);
        if (iZ < 0) {
            return;
        }
        int i6 = iZ + 1;
        if (i6 < this.f1218i.size()) {
            this.f1218i.get(i6).f1244b.e(false);
        }
        d dVarRemove = this.f1218i.remove(iZ);
        dVarRemove.f1244b.P(this);
        if (this.A) {
            dVarRemove.f1243a.S(null);
            dVarRemove.f1243a.D(0);
        }
        dVarRemove.f1243a.dismiss();
        int size = this.f1218i.size();
        if (size > 0) {
            this.f1226q = this.f1218i.get(size - 1).f1245c;
        } else {
            this.f1226q = C();
        }
        if (size != 0) {
            if (z5) {
                this.f1218i.get(0).f1244b.e(false);
                return;
            }
            return;
        }
        dismiss();
        k.a aVar = this.f1233x;
        if (aVar != null) {
            aVar.b(fVar, true);
        }
        ViewTreeObserver viewTreeObserver = this.f1234y;
        if (viewTreeObserver != null) {
            if (viewTreeObserver.isAlive()) {
                this.f1234y.removeGlobalOnLayoutListener(this.f1219j);
            }
            this.f1234y = null;
        }
        this.f1225p.removeOnAttachStateChangeListener(this.f1220k);
        this.f1235z.onDismiss();
    }

    @Override // androidx.appcompat.view.menu.k
    public void d(boolean z5) {
        Iterator<d> it = this.f1218i.iterator();
        while (it.hasNext()) {
            i.x(it.next().a().getAdapter()).notifyDataSetChanged();
        }
    }

    @Override // n.b
    public void dismiss() {
        int size = this.f1218i.size();
        if (size > 0) {
            d[] dVarArr = (d[]) this.f1218i.toArray(new d[size]);
            for (int i6 = size - 1; i6 >= 0; i6--) {
                d dVar = dVarArr[i6];
                if (dVar.f1243a.a()) {
                    dVar.f1243a.dismiss();
                }
            }
        }
    }

    @Override // androidx.appcompat.view.menu.k
    public boolean e() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.k
    public void h(k.a aVar) {
        this.f1233x = aVar;
    }

    @Override // androidx.appcompat.view.menu.k
    public boolean i(o oVar) {
        for (d dVar : this.f1218i) {
            if (oVar == dVar.f1244b) {
                dVar.a().requestFocus();
                return true;
            }
        }
        if (!oVar.hasVisibleItems()) {
            return false;
        }
        k(oVar);
        k.a aVar = this.f1233x;
        if (aVar != null) {
            aVar.c(oVar);
        }
        return true;
    }

    @Override // n.b
    public ListView j() {
        if (this.f1218i.isEmpty()) {
            return null;
        }
        List<d> list = this.f1218i;
        return list.get(list.size() - 1).a();
    }

    @Override // androidx.appcompat.view.menu.i
    public void k(f fVar) {
        fVar.c(this, this.f1211b);
        if (a()) {
            E(fVar);
        } else {
            this.f1217h.add(fVar);
        }
    }

    @Override // androidx.appcompat.view.menu.i
    protected boolean l() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.i
    public void o(View view) {
        if (this.f1224o != view) {
            this.f1224o = view;
            this.f1223n = androidx.core.view.o.b(this.f1222m, view.getLayoutDirection());
        }
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        d dVar;
        int size = this.f1218i.size();
        int i6 = 0;
        while (true) {
            if (i6 >= size) {
                dVar = null;
                break;
            }
            dVar = this.f1218i.get(i6);
            if (!dVar.f1243a.a()) {
                break;
            } else {
                i6++;
            }
        }
        if (dVar != null) {
            dVar.f1244b.e(false);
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
        this.f1231v = z5;
    }

    @Override // androidx.appcompat.view.menu.i
    public void r(int i6) {
        if (this.f1222m != i6) {
            this.f1222m = i6;
            this.f1223n = androidx.core.view.o.b(i6, this.f1224o.getLayoutDirection());
        }
    }

    @Override // androidx.appcompat.view.menu.i
    public void s(int i6) {
        this.f1227r = true;
        this.f1229t = i6;
    }

    @Override // n.b
    public void show() {
        if (a()) {
            return;
        }
        Iterator<f> it = this.f1217h.iterator();
        while (it.hasNext()) {
            E(it.next());
        }
        this.f1217h.clear();
        View view = this.f1224o;
        this.f1225p = view;
        if (view != null) {
            boolean z5 = this.f1234y == null;
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            this.f1234y = viewTreeObserver;
            if (z5) {
                viewTreeObserver.addOnGlobalLayoutListener(this.f1219j);
            }
            this.f1225p.addOnAttachStateChangeListener(this.f1220k);
        }
    }

    @Override // androidx.appcompat.view.menu.i
    public void t(PopupWindow.OnDismissListener onDismissListener) {
        this.f1235z = onDismissListener;
    }

    @Override // androidx.appcompat.view.menu.i
    public void u(boolean z5) {
        this.f1232w = z5;
    }

    @Override // androidx.appcompat.view.menu.i
    public void v(int i6) {
        this.f1228s = true;
        this.f1230u = i6;
    }
}
