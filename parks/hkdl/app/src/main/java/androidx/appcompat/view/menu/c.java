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

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
final class c extends i implements k, View.OnKeyListener, PopupWindow.OnDismissListener {
    private static final int B = i.g.f16864e;
    boolean A;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f1291b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f1292c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f1293d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f1294e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f1295f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final Handler f1296g;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private View f1304o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    View f1305p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f1307r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f1308s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f1309t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f1310u;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f1312w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private k.a f1313x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    ViewTreeObserver f1314y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private PopupWindow.OnDismissListener f1315z;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final List<f> f1297h = new ArrayList();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final List<d> f1298i = new ArrayList();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final ViewTreeObserver.OnGlobalLayoutListener f1299j = new a();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final View.OnAttachStateChangeListener f1300k = new b();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final w f1301l = new C0015c();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f1302m = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f1303n = 0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f1311v = false;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f1306q = C();

    class a implements ViewTreeObserver.OnGlobalLayoutListener {
        a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (!c.this.a() || c.this.f1298i.size() <= 0 || c.this.f1298i.get(0).f1323a.A()) {
                return;
            }
            View view = c.this.f1305p;
            if (view == null || !view.isShown()) {
                c.this.dismiss();
                return;
            }
            Iterator<d> it = c.this.f1298i.iterator();
            while (it.hasNext()) {
                it.next().f1323a.show();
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
            ViewTreeObserver viewTreeObserver = c.this.f1314y;
            if (viewTreeObserver != null) {
                if (!viewTreeObserver.isAlive()) {
                    c.this.f1314y = view.getViewTreeObserver();
                }
                c cVar = c.this;
                cVar.f1314y.removeGlobalOnLayoutListener(cVar.f1299j);
            }
            view.removeOnAttachStateChangeListener(this);
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.view.menu.c$c, reason: collision with other inner class name */
    class C0015c implements w {

        /* JADX INFO: renamed from: androidx.appcompat.view.menu.c$c$a */
        class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ d f1319a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ MenuItem f1320b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ f f1321c;

            a(d dVar, MenuItem menuItem, f fVar) {
                this.f1319a = dVar;
                this.f1320b = menuItem;
                this.f1321c = fVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                d dVar = this.f1319a;
                if (dVar != null) {
                    c.this.A = true;
                    dVar.f1324b.e(false);
                    c.this.A = false;
                }
                if (this.f1320b.isEnabled() && this.f1320b.hasSubMenu()) {
                    this.f1321c.M(this.f1320b, 4);
                }
            }
        }

        C0015c() {
        }

        @Override // androidx.appcompat.widget.w
        public void c(f fVar, MenuItem menuItem) {
            c.this.f1296g.removeCallbacksAndMessages(null);
            int size = c.this.f1298i.size();
            int i6 = 0;
            while (true) {
                if (i6 >= size) {
                    i6 = -1;
                    break;
                } else if (fVar == c.this.f1298i.get(i6).f1324b) {
                    break;
                } else {
                    i6++;
                }
            }
            if (i6 == -1) {
                return;
            }
            int i7 = i6 + 1;
            c.this.f1296g.postAtTime(new a(i7 < c.this.f1298i.size() ? c.this.f1298i.get(i7) : null, menuItem, fVar), fVar, SystemClock.uptimeMillis() + 200);
        }

        @Override // androidx.appcompat.widget.w
        public void i(f fVar, MenuItem menuItem) {
            c.this.f1296g.removeCallbacksAndMessages(fVar);
        }
    }

    private static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final MenuPopupWindow f1323a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final f f1324b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f1325c;

        public d(MenuPopupWindow menuPopupWindow, f fVar, int i6) {
            this.f1323a = menuPopupWindow;
            this.f1324b = fVar;
            this.f1325c = i6;
        }

        public ListView a() {
            return this.f1323a.j();
        }
    }

    public c(Context context, View view, int i6, int i7, boolean z6) {
        this.f1291b = context;
        this.f1304o = view;
        this.f1293d = i6;
        this.f1294e = i7;
        this.f1295f = z6;
        Resources resources = context.getResources();
        this.f1292c = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(i.d.f16800d));
        this.f1296g = new Handler();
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
        MenuItem menuItemA = A(dVar.f1324b, fVar);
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
        return this.f1304o.getLayoutDirection() == 1 ? 0 : 1;
    }

    private int D(int i6) {
        List<d> list = this.f1298i;
        ListView listViewA = list.get(list.size() - 1).a();
        int[] iArr = new int[2];
        listViewA.getLocationOnScreen(iArr);
        Rect rect = new Rect();
        this.f1305p.getWindowVisibleDisplayFrame(rect);
        if (this.f1306q == 1) {
            return (iArr[0] + listViewA.getWidth()) + i6 > rect.right ? 0 : 1;
        }
        return iArr[0] - i6 < 0 ? 1 : 0;
    }

    private void E(f fVar) {
        d dVar;
        View viewB;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.f1291b);
        e eVar = new e(fVar, layoutInflaterFrom, this.f1295f, B);
        if (!a() && this.f1311v) {
            eVar.d(true);
        } else if (a()) {
            eVar.d(i.w(fVar));
        }
        int iN = i.n(eVar, null, this.f1291b, this.f1292c);
        MenuPopupWindow menuPopupWindowY = y();
        menuPopupWindowY.o(eVar);
        menuPopupWindowY.E(iN);
        menuPopupWindowY.F(this.f1303n);
        if (this.f1298i.size() > 0) {
            List<d> list = this.f1298i;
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
            boolean z6 = iD == 1;
            this.f1306q = iD;
            menuPopupWindowY.C(viewB);
            if ((this.f1303n & 5) != 5) {
                iN = z6 ? viewB.getWidth() : 0 - iN;
            } else if (!z6) {
                iN = 0 - viewB.getWidth();
            }
            menuPopupWindowY.l(iN);
            menuPopupWindowY.M(true);
            menuPopupWindowY.e(0);
        } else {
            if (this.f1307r) {
                menuPopupWindowY.l(this.f1309t);
            }
            if (this.f1308s) {
                menuPopupWindowY.e(this.f1310u);
            }
            menuPopupWindowY.G(m());
        }
        this.f1298i.add(new d(menuPopupWindowY, fVar, this.f1306q));
        menuPopupWindowY.show();
        ListView listViewJ = menuPopupWindowY.j();
        listViewJ.setOnKeyListener(this);
        if (dVar == null && this.f1312w && fVar.x() != null) {
            FrameLayout frameLayout = (FrameLayout) layoutInflaterFrom.inflate(i.g.f16871l, (ViewGroup) listViewJ, false);
            TextView textView = (TextView) frameLayout.findViewById(R.id.title);
            frameLayout.setEnabled(false);
            textView.setText(fVar.x());
            listViewJ.addHeaderView(frameLayout, null, false);
            menuPopupWindowY.show();
        }
    }

    private MenuPopupWindow y() {
        MenuPopupWindow menuPopupWindow = new MenuPopupWindow(this.f1291b, null, this.f1293d, this.f1294e);
        menuPopupWindow.T(this.f1301l);
        menuPopupWindow.K(this);
        menuPopupWindow.J(this);
        menuPopupWindow.C(this.f1304o);
        menuPopupWindow.F(this.f1303n);
        menuPopupWindow.I(true);
        menuPopupWindow.H(2);
        return menuPopupWindow;
    }

    private int z(f fVar) {
        int size = this.f1298i.size();
        for (int i6 = 0; i6 < size; i6++) {
            if (fVar == this.f1298i.get(i6).f1324b) {
                return i6;
            }
        }
        return -1;
    }

    @Override // n.b
    public boolean a() {
        return this.f1298i.size() > 0 && this.f1298i.get(0).f1323a.a();
    }

    @Override // androidx.appcompat.view.menu.k
    public void b(f fVar, boolean z6) {
        int iZ = z(fVar);
        if (iZ < 0) {
            return;
        }
        int i6 = iZ + 1;
        if (i6 < this.f1298i.size()) {
            this.f1298i.get(i6).f1324b.e(false);
        }
        d dVarRemove = this.f1298i.remove(iZ);
        dVarRemove.f1324b.P(this);
        if (this.A) {
            dVarRemove.f1323a.S(null);
            dVarRemove.f1323a.D(0);
        }
        dVarRemove.f1323a.dismiss();
        int size = this.f1298i.size();
        if (size > 0) {
            this.f1306q = this.f1298i.get(size - 1).f1325c;
        } else {
            this.f1306q = C();
        }
        if (size != 0) {
            if (z6) {
                this.f1298i.get(0).f1324b.e(false);
                return;
            }
            return;
        }
        dismiss();
        k.a aVar = this.f1313x;
        if (aVar != null) {
            aVar.b(fVar, true);
        }
        ViewTreeObserver viewTreeObserver = this.f1314y;
        if (viewTreeObserver != null) {
            if (viewTreeObserver.isAlive()) {
                this.f1314y.removeGlobalOnLayoutListener(this.f1299j);
            }
            this.f1314y = null;
        }
        this.f1305p.removeOnAttachStateChangeListener(this.f1300k);
        this.f1315z.onDismiss();
    }

    @Override // androidx.appcompat.view.menu.k
    public void d(boolean z6) {
        Iterator<d> it = this.f1298i.iterator();
        while (it.hasNext()) {
            i.x(it.next().a().getAdapter()).notifyDataSetChanged();
        }
    }

    @Override // n.b
    public void dismiss() {
        int size = this.f1298i.size();
        if (size > 0) {
            d[] dVarArr = (d[]) this.f1298i.toArray(new d[size]);
            for (int i6 = size - 1; i6 >= 0; i6--) {
                d dVar = dVarArr[i6];
                if (dVar.f1323a.a()) {
                    dVar.f1323a.dismiss();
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
        this.f1313x = aVar;
    }

    @Override // androidx.appcompat.view.menu.k
    public boolean i(o oVar) {
        for (d dVar : this.f1298i) {
            if (oVar == dVar.f1324b) {
                dVar.a().requestFocus();
                return true;
            }
        }
        if (!oVar.hasVisibleItems()) {
            return false;
        }
        k(oVar);
        k.a aVar = this.f1313x;
        if (aVar != null) {
            aVar.c(oVar);
        }
        return true;
    }

    @Override // n.b
    public ListView j() {
        if (this.f1298i.isEmpty()) {
            return null;
        }
        List<d> list = this.f1298i;
        return list.get(list.size() - 1).a();
    }

    @Override // androidx.appcompat.view.menu.i
    public void k(f fVar) {
        fVar.c(this, this.f1291b);
        if (a()) {
            E(fVar);
        } else {
            this.f1297h.add(fVar);
        }
    }

    @Override // androidx.appcompat.view.menu.i
    protected boolean l() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.i
    public void o(View view) {
        if (this.f1304o != view) {
            this.f1304o = view;
            this.f1303n = androidx.core.view.m.b(this.f1302m, view.getLayoutDirection());
        }
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        d dVar;
        int size = this.f1298i.size();
        int i6 = 0;
        while (true) {
            if (i6 >= size) {
                dVar = null;
                break;
            }
            dVar = this.f1298i.get(i6);
            if (!dVar.f1323a.a()) {
                break;
            } else {
                i6++;
            }
        }
        if (dVar != null) {
            dVar.f1324b.e(false);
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
        this.f1311v = z6;
    }

    @Override // androidx.appcompat.view.menu.i
    public void r(int i6) {
        if (this.f1302m != i6) {
            this.f1302m = i6;
            this.f1303n = androidx.core.view.m.b(i6, this.f1304o.getLayoutDirection());
        }
    }

    @Override // androidx.appcompat.view.menu.i
    public void s(int i6) {
        this.f1307r = true;
        this.f1309t = i6;
    }

    @Override // n.b
    public void show() {
        if (a()) {
            return;
        }
        Iterator<f> it = this.f1297h.iterator();
        while (it.hasNext()) {
            E(it.next());
        }
        this.f1297h.clear();
        View view = this.f1304o;
        this.f1305p = view;
        if (view != null) {
            boolean z6 = this.f1314y == null;
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            this.f1314y = viewTreeObserver;
            if (z6) {
                viewTreeObserver.addOnGlobalLayoutListener(this.f1299j);
            }
            this.f1305p.addOnAttachStateChangeListener(this.f1300k);
        }
    }

    @Override // androidx.appcompat.view.menu.i
    public void t(PopupWindow.OnDismissListener onDismissListener) {
        this.f1315z = onDismissListener;
    }

    @Override // androidx.appcompat.view.menu.i
    public void u(boolean z6) {
        this.f1312w = z6;
    }

    @Override // androidx.appcompat.view.menu.i
    public void v(int i6) {
        this.f1308s = true;
        this.f1310u = i6;
    }
}
