package androidx.appcompat.view.menu;

import Ta.C1309s;
import Ta.Q;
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
import androidx.appcompat.R$dimen;
import androidx.appcompat.R$layout;
import androidx.appcompat.widget.L;
import androidx.appcompat.widget.M;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: CascadingMenuPopup.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class d extends k implements m, View.OnKeyListener, PopupWindow.OnDismissListener {

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private static final int f6328B = R$layout.abc_cascading_menu_item_layout;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    boolean f6329A;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f6330b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f6331c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f6332d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f6333e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f6334f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final Handler f6335g;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private View f6343o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    View f6344p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f6346r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f6347s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f6348t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f6349u;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f6351w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private m.a f6352x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    ViewTreeObserver f6353y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private PopupWindow.OnDismissListener f6354z;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final List<g> f6336h = new ArrayList();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final List<C0072d> f6337i = new ArrayList();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final ViewTreeObserver.OnGlobalLayoutListener f6338j = new a();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final View.OnAttachStateChangeListener f6339k = new b();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final L f6340l = new c();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f6341m = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f6342n = 0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f6350v = false;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f6345q = D();

    /* JADX INFO: compiled from: CascadingMenuPopup.java */
    class a implements ViewTreeObserver.OnGlobalLayoutListener {
        a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (!d.this.a() || d.this.f6337i.size() <= 0 || d.this.f6337i.get(0).f6362a.B()) {
                return;
            }
            View view = d.this.f6344p;
            if (view == null || !view.isShown()) {
                d.this.dismiss();
                return;
            }
            Iterator<C0072d> it = d.this.f6337i.iterator();
            while (it.hasNext()) {
                it.next().f6362a.c();
            }
        }
    }

    /* JADX INFO: compiled from: CascadingMenuPopup.java */
    class c implements L {

        /* JADX INFO: compiled from: CascadingMenuPopup.java */
        class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ C0072d f6358a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ MenuItem f6359b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ g f6360c;

            a(C0072d c0072d, MenuItem menuItem, g gVar) {
                this.f6358a = c0072d;
                this.f6359b = menuItem;
                this.f6360c = gVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                C0072d c0072d = this.f6358a;
                if (c0072d != null) {
                    d.this.f6329A = true;
                    c0072d.f6363b.e(false);
                    d.this.f6329A = false;
                }
                if (this.f6359b.isEnabled() && this.f6359b.hasSubMenu()) {
                    this.f6360c.L(this.f6359b, 4);
                }
            }
        }

        c() {
        }

        @Override // androidx.appcompat.widget.L
        public void e(g gVar, MenuItem menuItem) {
            d.this.f6335g.removeCallbacksAndMessages(null);
            int size = d.this.f6337i.size();
            int i5 = 0;
            while (true) {
                if (i5 >= size) {
                    i5 = -1;
                    break;
                } else if (gVar == d.this.f6337i.get(i5).f6363b) {
                    break;
                } else {
                    i5++;
                }
            }
            if (i5 == -1) {
                return;
            }
            int i6 = i5 + 1;
            d.this.f6335g.postAtTime(new a(i6 < d.this.f6337i.size() ? d.this.f6337i.get(i6) : null, menuItem, gVar), gVar, SystemClock.uptimeMillis() + 200);
        }

        @Override // androidx.appcompat.widget.L
        public void o(g gVar, MenuItem menuItem) {
            d.this.f6335g.removeCallbacksAndMessages(gVar);
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.view.menu.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CascadingMenuPopup.java */
    private static class C0072d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final M f6362a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final g f6363b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f6364c;

        public C0072d(M m5, g gVar, int i5) {
            this.f6362a = m5;
            this.f6363b = gVar;
            this.f6364c = i5;
        }

        public ListView a() {
            return this.f6362a.p();
        }
    }

    public d(Context context, View view, int i5, int i6, boolean z4) {
        this.f6330b = context;
        this.f6343o = view;
        this.f6332d = i5;
        this.f6333e = i6;
        this.f6334f = z4;
        Resources resources = context.getResources();
        this.f6331c = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R$dimen.abc_config_prefDialogWidth));
        this.f6335g = new Handler();
    }

    private int A(g gVar) {
        int size = this.f6337i.size();
        for (int i5 = 0; i5 < size; i5++) {
            if (gVar == this.f6337i.get(i5).f6363b) {
                return i5;
            }
        }
        return -1;
    }

    private MenuItem B(g gVar, g gVar2) {
        int size = gVar.size();
        for (int i5 = 0; i5 < size; i5++) {
            MenuItem item = gVar.getItem(i5);
            if (item.hasSubMenu() && gVar2 == item.getSubMenu()) {
                return item;
            }
        }
        return null;
    }

    private View C(C0072d c0072d, g gVar) {
        f fVar;
        int headersCount;
        int firstVisiblePosition;
        MenuItem menuItemB = B(c0072d.f6363b, gVar);
        if (menuItemB == null) {
            return null;
        }
        ListView listViewA = c0072d.a();
        ListAdapter adapter = listViewA.getAdapter();
        int i5 = 0;
        if (adapter instanceof HeaderViewListAdapter) {
            HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
            headersCount = headerViewListAdapter.getHeadersCount();
            fVar = (f) headerViewListAdapter.getWrappedAdapter();
        } else {
            fVar = (f) adapter;
            headersCount = 0;
        }
        int count = fVar.getCount();
        while (true) {
            if (i5 >= count) {
                i5 = -1;
                break;
            }
            if (menuItemB == fVar.getItem(i5)) {
                break;
            }
            i5++;
        }
        if (i5 != -1 && (firstVisiblePosition = (i5 + headersCount) - listViewA.getFirstVisiblePosition()) >= 0 && firstVisiblePosition < listViewA.getChildCount()) {
            return listViewA.getChildAt(firstVisiblePosition);
        }
        return null;
    }

    private int D() {
        return Q.y(this.f6343o) == 1 ? 0 : 1;
    }

    private int E(int i5) {
        List<C0072d> list = this.f6337i;
        ListView listViewA = list.get(list.size() - 1).a();
        int[] iArr = new int[2];
        listViewA.getLocationOnScreen(iArr);
        Rect rect = new Rect();
        this.f6344p.getWindowVisibleDisplayFrame(rect);
        if (this.f6345q == 1) {
            return (iArr[0] + listViewA.getWidth()) + i5 > rect.right ? 0 : 1;
        }
        return iArr[0] - i5 < 0 ? 1 : 0;
    }

    private void F(g gVar) {
        C0072d c0072d;
        View viewC;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.f6330b);
        f fVar = new f(gVar, layoutInflaterFrom, this.f6334f, f6328B);
        if (!a() && this.f6350v) {
            fVar.d(true);
        } else if (a()) {
            fVar.d(k.x(gVar));
        }
        int iN = k.n(fVar, null, this.f6330b, this.f6331c);
        M mZ = z();
        mZ.n(fVar);
        mZ.F(iN);
        mZ.G(this.f6342n);
        if (this.f6337i.size() > 0) {
            List<C0072d> list = this.f6337i;
            c0072d = list.get(list.size() - 1);
            viewC = C(c0072d, gVar);
        } else {
            c0072d = null;
            viewC = null;
        }
        if (viewC != null) {
            mZ.U(false);
            mZ.R(null);
            int iE = E(iN);
            boolean z4 = iE == 1;
            this.f6345q = iE;
            mZ.D(viewC);
            if ((this.f6342n & 5) != 5) {
                iN = z4 ? viewC.getWidth() : 0 - iN;
            } else if (!z4) {
                iN = 0 - viewC.getWidth();
            }
            mZ.f(iN);
            mZ.M(true);
            mZ.j(0);
        } else {
            if (this.f6346r) {
                mZ.f(this.f6348t);
            }
            if (this.f6347s) {
                mZ.j(this.f6349u);
            }
            mZ.H(m());
        }
        this.f6337i.add(new C0072d(mZ, gVar, this.f6345q));
        mZ.c();
        ListView listViewP = mZ.p();
        listViewP.setOnKeyListener(this);
        if (c0072d == null && this.f6351w && gVar.x() != null) {
            FrameLayout frameLayout = (FrameLayout) layoutInflaterFrom.inflate(R$layout.abc_popup_menu_header_item_layout, (ViewGroup) listViewP, false);
            TextView textView = (TextView) frameLayout.findViewById(R.id.title);
            frameLayout.setEnabled(false);
            textView.setText(gVar.x());
            listViewP.addHeaderView(frameLayout, null, false);
            mZ.c();
        }
    }

    private M z() {
        M m5 = new M(this.f6330b, null, this.f6332d, this.f6333e);
        m5.T(this.f6340l);
        m5.L(this);
        m5.K(this);
        m5.D(this.f6343o);
        m5.G(this.f6342n);
        m5.J(true);
        m5.I(2);
        return m5;
    }

    @Override // androidx.appcompat.view.menu.p
    public boolean a() {
        return this.f6337i.size() > 0 && this.f6337i.get(0).f6362a.a();
    }

    @Override // androidx.appcompat.view.menu.m
    public void b(g gVar, boolean z4) {
        int iA = A(gVar);
        if (iA < 0) {
            return;
        }
        int i5 = iA + 1;
        if (i5 < this.f6337i.size()) {
            this.f6337i.get(i5).f6363b.e(false);
        }
        C0072d c0072dRemove = this.f6337i.remove(iA);
        c0072dRemove.f6363b.O(this);
        if (this.f6329A) {
            c0072dRemove.f6362a.S(null);
            c0072dRemove.f6362a.E(0);
        }
        c0072dRemove.f6362a.dismiss();
        int size = this.f6337i.size();
        if (size > 0) {
            this.f6345q = this.f6337i.get(size - 1).f6364c;
        } else {
            this.f6345q = D();
        }
        if (size != 0) {
            if (z4) {
                this.f6337i.get(0).f6363b.e(false);
                return;
            }
            return;
        }
        dismiss();
        m.a aVar = this.f6352x;
        if (aVar != null) {
            aVar.b(gVar, true);
        }
        ViewTreeObserver viewTreeObserver = this.f6353y;
        if (viewTreeObserver != null) {
            if (viewTreeObserver.isAlive()) {
                this.f6353y.removeGlobalOnLayoutListener(this.f6338j);
            }
            this.f6353y = null;
        }
        this.f6344p.removeOnAttachStateChangeListener(this.f6339k);
        this.f6354z.onDismiss();
    }

    @Override // androidx.appcompat.view.menu.p
    public void c() {
        if (a()) {
            return;
        }
        Iterator<g> it = this.f6336h.iterator();
        while (it.hasNext()) {
            F(it.next());
        }
        this.f6336h.clear();
        View view = this.f6343o;
        this.f6344p = view;
        if (view != null) {
            boolean z4 = this.f6353y == null;
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            this.f6353y = viewTreeObserver;
            if (z4) {
                viewTreeObserver.addOnGlobalLayoutListener(this.f6338j);
            }
            this.f6344p.addOnAttachStateChangeListener(this.f6339k);
        }
    }

    @Override // androidx.appcompat.view.menu.p
    public void dismiss() {
        int size = this.f6337i.size();
        if (size > 0) {
            C0072d[] c0072dArr = (C0072d[]) this.f6337i.toArray(new C0072d[size]);
            for (int i5 = size - 1; i5 >= 0; i5--) {
                C0072d c0072d = c0072dArr[i5];
                if (c0072d.f6362a.a()) {
                    c0072d.f6362a.dismiss();
                }
            }
        }
    }

    @Override // androidx.appcompat.view.menu.m
    public void e(m.a aVar) {
        this.f6352x = aVar;
    }

    @Override // androidx.appcompat.view.menu.m
    public boolean f(r rVar) {
        for (C0072d c0072d : this.f6337i) {
            if (rVar == c0072d.f6363b) {
                c0072d.a().requestFocus();
                return true;
            }
        }
        if (!rVar.hasVisibleItems()) {
            return false;
        }
        k(rVar);
        m.a aVar = this.f6352x;
        if (aVar != null) {
            aVar.c(rVar);
        }
        return true;
    }

    @Override // androidx.appcompat.view.menu.m
    public void g(boolean z4) {
        Iterator<C0072d> it = this.f6337i.iterator();
        while (it.hasNext()) {
            k.y(it.next().a().getAdapter()).notifyDataSetChanged();
        }
    }

    @Override // androidx.appcompat.view.menu.m
    public boolean h() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.k
    public void k(g gVar) {
        gVar.c(this, this.f6330b);
        if (a()) {
            F(gVar);
        } else {
            this.f6336h.add(gVar);
        }
    }

    @Override // androidx.appcompat.view.menu.k
    protected boolean l() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.k
    public void o(View view) {
        if (this.f6343o != view) {
            this.f6343o = view;
            this.f6342n = C1309s.b(this.f6341m, Q.y(view));
        }
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        C0072d c0072d;
        int size = this.f6337i.size();
        int i5 = 0;
        while (true) {
            if (i5 >= size) {
                c0072d = null;
                break;
            }
            c0072d = this.f6337i.get(i5);
            if (!c0072d.f6362a.a()) {
                break;
            } else {
                i5++;
            }
        }
        if (c0072d != null) {
            c0072d.f6363b.e(false);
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
        if (this.f6337i.isEmpty()) {
            return null;
        }
        List<C0072d> list = this.f6337i;
        return list.get(list.size() - 1).a();
    }

    @Override // androidx.appcompat.view.menu.k
    public void r(boolean z4) {
        this.f6350v = z4;
    }

    @Override // androidx.appcompat.view.menu.k
    public void s(int i5) {
        if (this.f6341m != i5) {
            this.f6341m = i5;
            this.f6342n = C1309s.b(i5, Q.y(this.f6343o));
        }
    }

    @Override // androidx.appcompat.view.menu.k
    public void t(int i5) {
        this.f6346r = true;
        this.f6348t = i5;
    }

    @Override // androidx.appcompat.view.menu.k
    public void u(PopupWindow.OnDismissListener onDismissListener) {
        this.f6354z = onDismissListener;
    }

    @Override // androidx.appcompat.view.menu.k
    public void v(boolean z4) {
        this.f6351w = z4;
    }

    @Override // androidx.appcompat.view.menu.k
    public void w(int i5) {
        this.f6347s = true;
        this.f6349u = i5;
    }

    /* JADX INFO: compiled from: CascadingMenuPopup.java */
    class b implements View.OnAttachStateChangeListener {
        b() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            ViewTreeObserver viewTreeObserver = d.this.f6353y;
            if (viewTreeObserver != null) {
                if (!viewTreeObserver.isAlive()) {
                    d.this.f6353y = view.getViewTreeObserver();
                }
                d dVar = d.this;
                dVar.f6353y.removeGlobalOnLayoutListener(dVar.f6338j);
            }
            view.removeOnAttachStateChangeListener(this);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }
    }
}
