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
import androidx.appcompat.R$dimen;
import androidx.appcompat.R$layout;
import androidx.appcompat.widget.L;
import androidx.appcompat.widget.M;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p159m0.C4523s;
import p159m0.Q;

/* JADX INFO: compiled from: CascadingMenuPopup.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class d extends k implements m, View.OnKeyListener, PopupWindow.OnDismissListener {

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private static final int f15680B = R$layout.abc_cascading_menu_item_layout;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    boolean f15681A;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f15682b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f15683c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f15684d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f15685e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f15686f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final Handler f15687g;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private View f15695o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    View f15696p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f15698r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f15699s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f15700t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f15701u;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f15703w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private m.a f15704x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    ViewTreeObserver f15705y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private PopupWindow.OnDismissListener f15706z;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final List<g> f15688h = new ArrayList();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final List<C0188d> f15689i = new ArrayList();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final ViewTreeObserver.OnGlobalLayoutListener f15690j = new a();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final View.OnAttachStateChangeListener f15691k = new b();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final L f15692l = new c();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f15693m = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f15694n = 0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f15702v = false;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f15697q = D();

    /* JADX INFO: compiled from: CascadingMenuPopup.java */
    class a implements ViewTreeObserver.OnGlobalLayoutListener {
        a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (!d.this.a() || d.this.f15689i.size() <= 0 || d.this.f15689i.get(0).f15714a.B()) {
                return;
            }
            View view = d.this.f15696p;
            if (view == null || !view.isShown()) {
                d.this.dismiss();
                return;
            }
            Iterator<C0188d> it = d.this.f15689i.iterator();
            while (it.hasNext()) {
                it.next().f15714a.c();
            }
        }
    }

    /* JADX INFO: compiled from: CascadingMenuPopup.java */
    class c implements L {

        /* JADX INFO: compiled from: CascadingMenuPopup.java */
        class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ C0188d f15710a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ MenuItem f15711b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ g f15712c;

            a(C0188d c0188d, MenuItem menuItem, g gVar) {
                this.f15710a = c0188d;
                this.f15711b = menuItem;
                this.f15712c = gVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                C0188d c0188d = this.f15710a;
                if (c0188d != null) {
                    d.this.f15681A = true;
                    c0188d.f15715b.e(false);
                    d.this.f15681A = false;
                }
                if (this.f15711b.isEnabled() && this.f15711b.hasSubMenu()) {
                    this.f15712c.L(this.f15711b, 4);
                }
            }
        }

        c() {
        }

        @Override // androidx.appcompat.widget.L
        public void e(g gVar, MenuItem menuItem) {
            d.this.f15687g.removeCallbacksAndMessages(null);
            int size = d.this.f15689i.size();
            int i10 = 0;
            while (true) {
                if (i10 >= size) {
                    i10 = -1;
                    break;
                } else if (gVar == d.this.f15689i.get(i10).f15715b) {
                    break;
                } else {
                    i10++;
                }
            }
            if (i10 == -1) {
                return;
            }
            int i11 = i10 + 1;
            d.this.f15687g.postAtTime(new a(i11 < d.this.f15689i.size() ? d.this.f15689i.get(i11) : null, menuItem, gVar), gVar, SystemClock.uptimeMillis() + 200);
        }

        @Override // androidx.appcompat.widget.L
        public void o(g gVar, MenuItem menuItem) {
            d.this.f15687g.removeCallbacksAndMessages(gVar);
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.view.menu.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CascadingMenuPopup.java */
    private static class C0188d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final M f15714a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final g f15715b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f15716c;

        public C0188d(M m10, g gVar, int i10) {
            this.f15714a = m10;
            this.f15715b = gVar;
            this.f15716c = i10;
        }

        public ListView a() {
            return this.f15714a.p();
        }
    }

    public d(Context context, View view, int i10, int i11, boolean z10) {
        this.f15682b = context;
        this.f15695o = view;
        this.f15684d = i10;
        this.f15685e = i11;
        this.f15686f = z10;
        Resources resources = context.getResources();
        this.f15683c = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R$dimen.abc_config_prefDialogWidth));
        this.f15687g = new Handler();
    }

    private int A(g gVar) {
        int size = this.f15689i.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (gVar == this.f15689i.get(i10).f15715b) {
                return i10;
            }
        }
        return -1;
    }

    private MenuItem B(g gVar, g gVar2) {
        int size = gVar.size();
        for (int i10 = 0; i10 < size; i10++) {
            MenuItem item = gVar.getItem(i10);
            if (item.hasSubMenu() && gVar2 == item.getSubMenu()) {
                return item;
            }
        }
        return null;
    }

    private View C(C0188d c0188d, g gVar) {
        f fVar;
        int headersCount;
        int firstVisiblePosition;
        MenuItem menuItemB = B(c0188d.f15715b, gVar);
        if (menuItemB == null) {
            return null;
        }
        ListView listViewA = c0188d.a();
        ListAdapter adapter = listViewA.getAdapter();
        int i10 = 0;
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
            if (i10 >= count) {
                i10 = -1;
                break;
            }
            if (menuItemB == fVar.getItem(i10)) {
                break;
            }
            i10++;
        }
        if (i10 != -1 && (firstVisiblePosition = (i10 + headersCount) - listViewA.getFirstVisiblePosition()) >= 0 && firstVisiblePosition < listViewA.getChildCount()) {
            return listViewA.getChildAt(firstVisiblePosition);
        }
        return null;
    }

    private int D() {
        return Q.y(this.f15695o) == 1 ? 0 : 1;
    }

    private int E(int i10) {
        List<C0188d> list = this.f15689i;
        ListView listViewA = list.get(list.size() - 1).a();
        int[] iArr = new int[2];
        listViewA.getLocationOnScreen(iArr);
        Rect rect = new Rect();
        this.f15696p.getWindowVisibleDisplayFrame(rect);
        if (this.f15697q == 1) {
            return (iArr[0] + listViewA.getWidth()) + i10 > rect.right ? 0 : 1;
        }
        return iArr[0] - i10 < 0 ? 1 : 0;
    }

    private void F(g gVar) {
        C0188d c0188d;
        View viewC;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.f15682b);
        f fVar = new f(gVar, layoutInflaterFrom, this.f15686f, f15680B);
        if (!a() && this.f15702v) {
            fVar.d(true);
        } else if (a()) {
            fVar.d(k.x(gVar));
        }
        int iN = k.n(fVar, null, this.f15682b, this.f15683c);
        M mZ = z();
        mZ.n(fVar);
        mZ.F(iN);
        mZ.G(this.f15694n);
        if (this.f15689i.size() > 0) {
            List<C0188d> list = this.f15689i;
            c0188d = list.get(list.size() - 1);
            viewC = C(c0188d, gVar);
        } else {
            c0188d = null;
            viewC = null;
        }
        if (viewC != null) {
            mZ.U(false);
            mZ.R(null);
            int iE = E(iN);
            boolean z10 = iE == 1;
            this.f15697q = iE;
            mZ.D(viewC);
            if ((this.f15694n & 5) != 5) {
                iN = z10 ? viewC.getWidth() : 0 - iN;
            } else if (!z10) {
                iN = 0 - viewC.getWidth();
            }
            mZ.f(iN);
            mZ.M(true);
            mZ.j(0);
        } else {
            if (this.f15698r) {
                mZ.f(this.f15700t);
            }
            if (this.f15699s) {
                mZ.j(this.f15701u);
            }
            mZ.H(m());
        }
        this.f15689i.add(new C0188d(mZ, gVar, this.f15697q));
        mZ.c();
        ListView listViewP = mZ.p();
        listViewP.setOnKeyListener(this);
        if (c0188d == null && this.f15703w && gVar.x() != null) {
            FrameLayout frameLayout = (FrameLayout) layoutInflaterFrom.inflate(R$layout.abc_popup_menu_header_item_layout, (ViewGroup) listViewP, false);
            TextView textView = (TextView) frameLayout.findViewById(R.id.title);
            frameLayout.setEnabled(false);
            textView.setText(gVar.x());
            listViewP.addHeaderView(frameLayout, null, false);
            mZ.c();
        }
    }

    private M z() {
        M m10 = new M(this.f15682b, null, this.f15684d, this.f15685e);
        m10.T(this.f15692l);
        m10.L(this);
        m10.K(this);
        m10.D(this.f15695o);
        m10.G(this.f15694n);
        m10.J(true);
        m10.I(2);
        return m10;
    }

    @Override // androidx.appcompat.view.menu.p
    public boolean a() {
        return this.f15689i.size() > 0 && this.f15689i.get(0).f15714a.a();
    }

    @Override // androidx.appcompat.view.menu.m
    public void b(g gVar, boolean z10) {
        int iA = A(gVar);
        if (iA < 0) {
            return;
        }
        int i10 = iA + 1;
        if (i10 < this.f15689i.size()) {
            this.f15689i.get(i10).f15715b.e(false);
        }
        C0188d c0188dRemove = this.f15689i.remove(iA);
        c0188dRemove.f15715b.O(this);
        if (this.f15681A) {
            c0188dRemove.f15714a.S(null);
            c0188dRemove.f15714a.E(0);
        }
        c0188dRemove.f15714a.dismiss();
        int size = this.f15689i.size();
        if (size > 0) {
            this.f15697q = this.f15689i.get(size - 1).f15716c;
        } else {
            this.f15697q = D();
        }
        if (size != 0) {
            if (z10) {
                this.f15689i.get(0).f15715b.e(false);
                return;
            }
            return;
        }
        dismiss();
        m.a aVar = this.f15704x;
        if (aVar != null) {
            aVar.b(gVar, true);
        }
        ViewTreeObserver viewTreeObserver = this.f15705y;
        if (viewTreeObserver != null) {
            if (viewTreeObserver.isAlive()) {
                this.f15705y.removeGlobalOnLayoutListener(this.f15690j);
            }
            this.f15705y = null;
        }
        this.f15696p.removeOnAttachStateChangeListener(this.f15691k);
        this.f15706z.onDismiss();
    }

    @Override // androidx.appcompat.view.menu.p
    public void c() {
        if (a()) {
            return;
        }
        Iterator<g> it = this.f15688h.iterator();
        while (it.hasNext()) {
            F(it.next());
        }
        this.f15688h.clear();
        View view = this.f15695o;
        this.f15696p = view;
        if (view != null) {
            boolean z10 = this.f15705y == null;
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            this.f15705y = viewTreeObserver;
            if (z10) {
                viewTreeObserver.addOnGlobalLayoutListener(this.f15690j);
            }
            this.f15696p.addOnAttachStateChangeListener(this.f15691k);
        }
    }

    @Override // androidx.appcompat.view.menu.p
    public void dismiss() {
        int size = this.f15689i.size();
        if (size > 0) {
            C0188d[] c0188dArr = (C0188d[]) this.f15689i.toArray(new C0188d[size]);
            for (int i10 = size - 1; i10 >= 0; i10--) {
                C0188d c0188d = c0188dArr[i10];
                if (c0188d.f15714a.a()) {
                    c0188d.f15714a.dismiss();
                }
            }
        }
    }

    @Override // androidx.appcompat.view.menu.m
    public void e(m.a aVar) {
        this.f15704x = aVar;
    }

    @Override // androidx.appcompat.view.menu.m
    public boolean f(r rVar) {
        for (C0188d c0188d : this.f15689i) {
            if (rVar == c0188d.f15715b) {
                c0188d.a().requestFocus();
                return true;
            }
        }
        if (!rVar.hasVisibleItems()) {
            return false;
        }
        k(rVar);
        m.a aVar = this.f15704x;
        if (aVar != null) {
            aVar.c(rVar);
        }
        return true;
    }

    @Override // androidx.appcompat.view.menu.m
    public void g(boolean z10) {
        Iterator<C0188d> it = this.f15689i.iterator();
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
        gVar.c(this, this.f15682b);
        if (a()) {
            F(gVar);
        } else {
            this.f15688h.add(gVar);
        }
    }

    @Override // androidx.appcompat.view.menu.k
    protected boolean l() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.k
    public void o(View view) {
        if (this.f15695o != view) {
            this.f15695o = view;
            this.f15694n = C4523s.b(this.f15693m, Q.y(view));
        }
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        C0188d c0188d;
        int size = this.f15689i.size();
        int i10 = 0;
        while (true) {
            if (i10 >= size) {
                c0188d = null;
                break;
            }
            c0188d = this.f15689i.get(i10);
            if (!c0188d.f15714a.a()) {
                break;
            } else {
                i10++;
            }
        }
        if (c0188d != null) {
            c0188d.f15715b.e(false);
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
        if (this.f15689i.isEmpty()) {
            return null;
        }
        List<C0188d> list = this.f15689i;
        return list.get(list.size() - 1).a();
    }

    @Override // androidx.appcompat.view.menu.k
    public void r(boolean z10) {
        this.f15702v = z10;
    }

    @Override // androidx.appcompat.view.menu.k
    public void s(int i10) {
        if (this.f15693m != i10) {
            this.f15693m = i10;
            this.f15694n = C4523s.b(i10, Q.y(this.f15695o));
        }
    }

    @Override // androidx.appcompat.view.menu.k
    public void t(int i10) {
        this.f15698r = true;
        this.f15700t = i10;
    }

    @Override // androidx.appcompat.view.menu.k
    public void u(PopupWindow.OnDismissListener onDismissListener) {
        this.f15706z = onDismissListener;
    }

    @Override // androidx.appcompat.view.menu.k
    public void v(boolean z10) {
        this.f15703w = z10;
    }

    @Override // androidx.appcompat.view.menu.k
    public void w(int i10) {
        this.f15699s = true;
        this.f15701u = i10;
    }

    /* JADX INFO: compiled from: CascadingMenuPopup.java */
    class b implements View.OnAttachStateChangeListener {
        b() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            ViewTreeObserver viewTreeObserver = d.this.f15705y;
            if (viewTreeObserver != null) {
                if (!viewTreeObserver.isAlive()) {
                    d.this.f15705y = view.getViewTreeObserver();
                }
                d dVar = d.this;
                dVar.f15705y.removeGlobalOnLayoutListener(dVar.f15690j);
            }
            view.removeOnAttachStateChangeListener(this);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }
    }
}
