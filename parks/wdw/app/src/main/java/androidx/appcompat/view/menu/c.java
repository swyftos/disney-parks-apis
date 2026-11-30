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

/* JADX INFO: loaded from: classes.dex */
final class c extends i implements k, View.OnKeyListener, PopupWindow.OnDismissListener {
    private static final int B = i.g.abc_cascading_menu_item_layout;
    boolean A;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f1208b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f1209c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f1210d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f1211e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f1212f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final Handler f1213g;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private View f1221o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    View f1222p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f1224r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f1225s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f1226t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f1227u;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f1229w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private k.a f1230x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    ViewTreeObserver f1231y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private PopupWindow.OnDismissListener f1232z;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final List<f> f1214h = new ArrayList();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final List<d> f1215i = new ArrayList();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final ViewTreeObserver.OnGlobalLayoutListener f1216j = new a();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final View.OnAttachStateChangeListener f1217k = new b();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final w f1218l = new C0014c();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f1219m = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f1220n = 0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f1228v = false;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f1223q = C();

    class a implements ViewTreeObserver.OnGlobalLayoutListener {
        a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (!c.this.a() || c.this.f1215i.size() <= 0 || c.this.f1215i.get(0).f1240a.A()) {
                return;
            }
            View view = c.this.f1222p;
            if (view == null || !view.isShown()) {
                c.this.dismiss();
                return;
            }
            Iterator<d> it = c.this.f1215i.iterator();
            while (it.hasNext()) {
                it.next().f1240a.show();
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
            ViewTreeObserver viewTreeObserver = c.this.f1231y;
            if (viewTreeObserver != null) {
                if (!viewTreeObserver.isAlive()) {
                    c.this.f1231y = view.getViewTreeObserver();
                }
                c cVar = c.this;
                cVar.f1231y.removeGlobalOnLayoutListener(cVar.f1216j);
            }
            view.removeOnAttachStateChangeListener(this);
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.view.menu.c$c, reason: collision with other inner class name */
    class C0014c implements w {

        /* JADX INFO: renamed from: androidx.appcompat.view.menu.c$c$a */
        class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ d f1236a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ MenuItem f1237b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ f f1238c;

            a(d dVar, MenuItem menuItem, f fVar) {
                this.f1236a = dVar;
                this.f1237b = menuItem;
                this.f1238c = fVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                d dVar = this.f1236a;
                if (dVar != null) {
                    c.this.A = true;
                    dVar.f1241b.e(false);
                    c.this.A = false;
                }
                if (this.f1237b.isEnabled() && this.f1237b.hasSubMenu()) {
                    this.f1238c.M(this.f1237b, 4);
                }
            }
        }

        C0014c() {
        }

        @Override // androidx.appcompat.widget.w
        public void c(f fVar, MenuItem menuItem) {
            c.this.f1213g.removeCallbacksAndMessages(null);
            int size = c.this.f1215i.size();
            int i6 = 0;
            while (true) {
                if (i6 >= size) {
                    i6 = -1;
                    break;
                } else if (fVar == c.this.f1215i.get(i6).f1241b) {
                    break;
                } else {
                    i6++;
                }
            }
            if (i6 == -1) {
                return;
            }
            int i7 = i6 + 1;
            c.this.f1213g.postAtTime(new a(i7 < c.this.f1215i.size() ? c.this.f1215i.get(i7) : null, menuItem, fVar), fVar, SystemClock.uptimeMillis() + 200);
        }

        @Override // androidx.appcompat.widget.w
        public void i(f fVar, MenuItem menuItem) {
            c.this.f1213g.removeCallbacksAndMessages(fVar);
        }
    }

    private static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final MenuPopupWindow f1240a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final f f1241b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f1242c;

        public d(MenuPopupWindow menuPopupWindow, f fVar, int i6) {
            this.f1240a = menuPopupWindow;
            this.f1241b = fVar;
            this.f1242c = i6;
        }

        public ListView a() {
            return this.f1240a.j();
        }
    }

    public c(Context context, View view, int i6, int i7, boolean z5) {
        this.f1208b = context;
        this.f1221o = view;
        this.f1210d = i6;
        this.f1211e = i7;
        this.f1212f = z5;
        Resources resources = context.getResources();
        this.f1209c = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(i.d.abc_config_prefDialogWidth));
        this.f1213g = new Handler();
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
        MenuItem menuItemA = A(dVar.f1241b, fVar);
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
        return this.f1221o.getLayoutDirection() == 1 ? 0 : 1;
    }

    private int D(int i6) {
        List<d> list = this.f1215i;
        ListView listViewA = list.get(list.size() - 1).a();
        int[] iArr = new int[2];
        listViewA.getLocationOnScreen(iArr);
        Rect rect = new Rect();
        this.f1222p.getWindowVisibleDisplayFrame(rect);
        if (this.f1223q == 1) {
            return (iArr[0] + listViewA.getWidth()) + i6 > rect.right ? 0 : 1;
        }
        return iArr[0] - i6 < 0 ? 1 : 0;
    }

    private void E(f fVar) {
        d dVar;
        View viewB;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.f1208b);
        e eVar = new e(fVar, layoutInflaterFrom, this.f1212f, B);
        if (!a() && this.f1228v) {
            eVar.d(true);
        } else if (a()) {
            eVar.d(i.w(fVar));
        }
        int iN = i.n(eVar, null, this.f1208b, this.f1209c);
        MenuPopupWindow menuPopupWindowY = y();
        menuPopupWindowY.o(eVar);
        menuPopupWindowY.E(iN);
        menuPopupWindowY.F(this.f1220n);
        if (this.f1215i.size() > 0) {
            List<d> list = this.f1215i;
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
            this.f1223q = iD;
            menuPopupWindowY.C(viewB);
            if ((this.f1220n & 5) != 5) {
                iN = z5 ? viewB.getWidth() : 0 - iN;
            } else if (!z5) {
                iN = 0 - viewB.getWidth();
            }
            menuPopupWindowY.l(iN);
            menuPopupWindowY.M(true);
            menuPopupWindowY.e(0);
        } else {
            if (this.f1224r) {
                menuPopupWindowY.l(this.f1226t);
            }
            if (this.f1225s) {
                menuPopupWindowY.e(this.f1227u);
            }
            menuPopupWindowY.G(m());
        }
        this.f1215i.add(new d(menuPopupWindowY, fVar, this.f1223q));
        menuPopupWindowY.show();
        ListView listViewJ = menuPopupWindowY.j();
        listViewJ.setOnKeyListener(this);
        if (dVar == null && this.f1229w && fVar.x() != null) {
            FrameLayout frameLayout = (FrameLayout) layoutInflaterFrom.inflate(i.g.abc_popup_menu_header_item_layout, (ViewGroup) listViewJ, false);
            TextView textView = (TextView) frameLayout.findViewById(R.id.title);
            frameLayout.setEnabled(false);
            textView.setText(fVar.x());
            listViewJ.addHeaderView(frameLayout, null, false);
            menuPopupWindowY.show();
        }
    }

    private MenuPopupWindow y() {
        MenuPopupWindow menuPopupWindow = new MenuPopupWindow(this.f1208b, null, this.f1210d, this.f1211e);
        menuPopupWindow.T(this.f1218l);
        menuPopupWindow.K(this);
        menuPopupWindow.J(this);
        menuPopupWindow.C(this.f1221o);
        menuPopupWindow.F(this.f1220n);
        menuPopupWindow.I(true);
        menuPopupWindow.H(2);
        return menuPopupWindow;
    }

    private int z(f fVar) {
        int size = this.f1215i.size();
        for (int i6 = 0; i6 < size; i6++) {
            if (fVar == this.f1215i.get(i6).f1241b) {
                return i6;
            }
        }
        return -1;
    }

    @Override // n.b
    public boolean a() {
        return this.f1215i.size() > 0 && this.f1215i.get(0).f1240a.a();
    }

    @Override // androidx.appcompat.view.menu.k
    public void b(f fVar, boolean z5) {
        int iZ = z(fVar);
        if (iZ < 0) {
            return;
        }
        int i6 = iZ + 1;
        if (i6 < this.f1215i.size()) {
            this.f1215i.get(i6).f1241b.e(false);
        }
        d dVarRemove = this.f1215i.remove(iZ);
        dVarRemove.f1241b.P(this);
        if (this.A) {
            dVarRemove.f1240a.S(null);
            dVarRemove.f1240a.D(0);
        }
        dVarRemove.f1240a.dismiss();
        int size = this.f1215i.size();
        if (size > 0) {
            this.f1223q = this.f1215i.get(size - 1).f1242c;
        } else {
            this.f1223q = C();
        }
        if (size != 0) {
            if (z5) {
                this.f1215i.get(0).f1241b.e(false);
                return;
            }
            return;
        }
        dismiss();
        k.a aVar = this.f1230x;
        if (aVar != null) {
            aVar.b(fVar, true);
        }
        ViewTreeObserver viewTreeObserver = this.f1231y;
        if (viewTreeObserver != null) {
            if (viewTreeObserver.isAlive()) {
                this.f1231y.removeGlobalOnLayoutListener(this.f1216j);
            }
            this.f1231y = null;
        }
        this.f1222p.removeOnAttachStateChangeListener(this.f1217k);
        this.f1232z.onDismiss();
    }

    @Override // androidx.appcompat.view.menu.k
    public void d(boolean z5) {
        Iterator<d> it = this.f1215i.iterator();
        while (it.hasNext()) {
            i.x(it.next().a().getAdapter()).notifyDataSetChanged();
        }
    }

    @Override // n.b
    public void dismiss() {
        int size = this.f1215i.size();
        if (size > 0) {
            d[] dVarArr = (d[]) this.f1215i.toArray(new d[size]);
            for (int i6 = size - 1; i6 >= 0; i6--) {
                d dVar = dVarArr[i6];
                if (dVar.f1240a.a()) {
                    dVar.f1240a.dismiss();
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
        this.f1230x = aVar;
    }

    @Override // androidx.appcompat.view.menu.k
    public boolean i(o oVar) {
        for (d dVar : this.f1215i) {
            if (oVar == dVar.f1241b) {
                dVar.a().requestFocus();
                return true;
            }
        }
        if (!oVar.hasVisibleItems()) {
            return false;
        }
        k(oVar);
        k.a aVar = this.f1230x;
        if (aVar != null) {
            aVar.c(oVar);
        }
        return true;
    }

    @Override // n.b
    public ListView j() {
        if (this.f1215i.isEmpty()) {
            return null;
        }
        List<d> list = this.f1215i;
        return list.get(list.size() - 1).a();
    }

    @Override // androidx.appcompat.view.menu.i
    public void k(f fVar) {
        fVar.c(this, this.f1208b);
        if (a()) {
            E(fVar);
        } else {
            this.f1214h.add(fVar);
        }
    }

    @Override // androidx.appcompat.view.menu.i
    protected boolean l() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.i
    public void o(View view) {
        if (this.f1221o != view) {
            this.f1221o = view;
            this.f1220n = androidx.core.view.o.b(this.f1219m, view.getLayoutDirection());
        }
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        d dVar;
        int size = this.f1215i.size();
        int i6 = 0;
        while (true) {
            if (i6 >= size) {
                dVar = null;
                break;
            }
            dVar = this.f1215i.get(i6);
            if (!dVar.f1240a.a()) {
                break;
            } else {
                i6++;
            }
        }
        if (dVar != null) {
            dVar.f1241b.e(false);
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
        this.f1228v = z5;
    }

    @Override // androidx.appcompat.view.menu.i
    public void r(int i6) {
        if (this.f1219m != i6) {
            this.f1219m = i6;
            this.f1220n = androidx.core.view.o.b(i6, this.f1221o.getLayoutDirection());
        }
    }

    @Override // androidx.appcompat.view.menu.i
    public void s(int i6) {
        this.f1224r = true;
        this.f1226t = i6;
    }

    @Override // n.b
    public void show() {
        if (a()) {
            return;
        }
        Iterator<f> it = this.f1214h.iterator();
        while (it.hasNext()) {
            E(it.next());
        }
        this.f1214h.clear();
        View view = this.f1221o;
        this.f1222p = view;
        if (view != null) {
            boolean z5 = this.f1231y == null;
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            this.f1231y = viewTreeObserver;
            if (z5) {
                viewTreeObserver.addOnGlobalLayoutListener(this.f1216j);
            }
            this.f1222p.addOnAttachStateChangeListener(this.f1217k);
        }
    }

    @Override // androidx.appcompat.view.menu.i
    public void t(PopupWindow.OnDismissListener onDismissListener) {
        this.f1232z = onDismissListener;
    }

    @Override // androidx.appcompat.view.menu.i
    public void u(boolean z5) {
        this.f1229w = z5;
    }

    @Override // androidx.appcompat.view.menu.i
    public void v(int i6) {
        this.f1225s = true;
        this.f1227u = i6;
    }
}
