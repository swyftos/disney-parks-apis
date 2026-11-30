package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.widget.GridView;
import android.widget.ListAdapter;
import androidx.appcompat.widget.AppCompatButton;
import androidx.core.view.r0;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.v;
import com.google.android.material.button.MaterialButton;
import java.util.Calendar;
import java.util.Iterator;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class e<S> extends o {
    static final Object r = "MONTHS_VIEW_GROUP_TAG";
    static final Object s = "NAVIGATION_PREV_TAG";
    static final Object t = "NAVIGATION_NEXT_TAG";
    static final Object u = "SELECTOR_TOGGLE_TAG";
    private int c;
    private DateSelector<S> d;
    private CalendarConstraints e;
    private DayViewDecorator f;
    private Month g;
    private l h;
    private com.google.android.material.datepicker.b i;
    private RecyclerView j;
    private RecyclerView k;
    private View l;
    private View m;
    private View n;
    private View o;
    private MaterialButton p;
    private AccessibilityManager q;

    class a implements View.OnClickListener {
        final /* synthetic */ com.google.android.material.datepicker.m a;

        a(com.google.android.material.datepicker.m mVar) {
            this.a = mVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            e.this.q0(this.a.J(e.this.getLayoutManager().findLastVisibleItemPosition() - 1));
        }
    }

    class b implements Runnable {
        final /* synthetic */ int a;

        b(int i) {
            this.a = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            e.this.k.smoothScrollToPosition(this.a);
        }
    }

    class c extends androidx.core.view.a {
        c() {
        }

        public void onInitializeAccessibilityNodeInfo(View view, y4.j jVar) {
            super.onInitializeAccessibilityNodeInfo(view, jVar);
            jVar.s0((Object) null);
        }
    }

    class d extends p {
        final /* synthetic */ int a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(Context context, int i, boolean z, int i2) {
            super(context, i, z);
            this.a = i2;
        }

        protected void calculateExtraLayoutSpace(RecyclerView.c0 c0Var, int[] iArr) {
            if (this.a == 0) {
                iArr[0] = e.this.k.getWidth();
                iArr[1] = e.this.k.getWidth();
            } else {
                iArr[0] = e.this.k.getHeight();
                iArr[1] = e.this.k.getHeight();
            }
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.datepicker.e$e, reason: collision with other inner class name */
    class C0011e implements m {
        C0011e() {
        }

        @Override // com.google.android.material.datepicker.e.m
        public void a(long j) {
            if (e.this.e.g().D(j)) {
                e.this.d.A0(j);
                Iterator<n<Object>> it = e.this.a.iterator();
                while (it.hasNext()) {
                    it.next().a(e.this.d.v0());
                }
                e.this.k.getAdapter().notifyDataSetChanged();
                if (e.this.j != null) {
                    e.this.j.getAdapter().notifyDataSetChanged();
                }
            }
        }
    }

    class f extends androidx.core.view.a {
        f() {
        }

        public void onInitializeAccessibilityNodeInfo(View view, y4.j jVar) {
            super.onInitializeAccessibilityNodeInfo(view, jVar);
            jVar.U0(false);
        }
    }

    class g extends RecyclerView.p {
        private final Calendar a = r.i();
        private final Calendar b = r.i();

        g() {
        }

        public void onDraw(Canvas canvas, RecyclerView recyclerView, RecyclerView.c0 c0Var) {
            if ((recyclerView.getAdapter() instanceof s) && (recyclerView.getLayoutManager() instanceof GridLayoutManager)) {
                s sVar = (s) recyclerView.getAdapter();
                GridLayoutManager layoutManager = recyclerView.getLayoutManager();
                for (x4.e<Long, Long> eVar : e.this.d.B1()) {
                    Object obj = eVar.a;
                    if (obj != null && eVar.b != null) {
                        this.a.setTimeInMillis(((Long) obj).longValue());
                        this.b.setTimeInMillis(((Long) eVar.b).longValue());
                        int iK = sVar.K(this.a.get(1));
                        int iK2 = sVar.K(this.b.get(1));
                        View viewFindViewByPosition = layoutManager.findViewByPosition(iK);
                        View viewFindViewByPosition2 = layoutManager.findViewByPosition(iK2);
                        int iA = iK / layoutManager.A();
                        int iA2 = iK2 / layoutManager.A();
                        int i = iA;
                        while (i <= iA2) {
                            View viewFindViewByPosition3 = layoutManager.findViewByPosition(layoutManager.A() * i);
                            if (viewFindViewByPosition3 != null) {
                                canvas.drawRect((i != iA || viewFindViewByPosition == null) ? 0 : viewFindViewByPosition.getLeft() + (viewFindViewByPosition.getWidth() / 2), viewFindViewByPosition3.getTop() + e.this.i.d.c(), (i != iA2 || viewFindViewByPosition2 == null) ? recyclerView.getWidth() : viewFindViewByPosition2.getLeft() + (viewFindViewByPosition2.getWidth() / 2), viewFindViewByPosition3.getBottom() - e.this.i.d.b(), e.this.i.h);
                            }
                            i++;
                        }
                    }
                }
            }
        }
    }

    class h extends androidx.core.view.a {
        h() {
        }

        public void onInitializeAccessibilityNodeInfo(View view, y4.j jVar) {
            super.onInitializeAccessibilityNodeInfo(view, jVar);
            jVar.b(new y4.j.a(16, e.this.o.getVisibility() == 0 ? e.this.getString(i90.k.C) : e.this.getString(i90.k.A)));
        }
    }

    class i extends RecyclerView.v {
        final /* synthetic */ com.google.android.material.datepicker.m a;

        i(com.google.android.material.datepicker.m mVar) {
            this.a = mVar;
        }

        public void onScrolled(RecyclerView recyclerView, int i, int i2) {
            int iFindFirstVisibleItemPosition = i < 0 ? e.this.getLayoutManager().findFirstVisibleItemPosition() : e.this.getLayoutManager().findLastVisibleItemPosition();
            Month monthJ = this.a.J(iFindFirstVisibleItemPosition);
            e.this.g = monthJ;
            e.this.p.setText(this.a.K(iFindFirstVisibleItemPosition));
            e.this.u0(this.a.L(monthJ));
        }
    }

    class j implements View.OnClickListener {
        j() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            e.this.t0();
        }
    }

    class k implements View.OnClickListener {
        final /* synthetic */ com.google.android.material.datepicker.m a;

        k(com.google.android.material.datepicker.m mVar) {
            this.a = mVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            e.this.q0(this.a.J(e.this.getLayoutManager().findFirstVisibleItemPosition() + 1));
        }
    }

    enum l {
        DAY,
        YEAR
    }

    interface m {
        void a(long j);
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [android.view.View, com.google.android.material.button.MaterialButton] */
    private void f0(View view, com.google.android.material.datepicker.m mVar) {
        ?? r0 = (MaterialButton) view.findViewById(i90.g.t);
        this.p = r0;
        r0.setTag(u);
        r0.n0(this.p, new h());
        View viewFindViewById = view.findViewById(i90.g.v);
        this.l = viewFindViewById;
        viewFindViewById.setTag(s);
        View viewFindViewById2 = view.findViewById(i90.g.u);
        this.m = viewFindViewById2;
        viewFindViewById2.setTag(t);
        this.n = view.findViewById(i90.g.C);
        this.o = view.findViewById(i90.g.x);
        r0(l.DAY);
        this.p.setText(this.g.i());
        this.k.addOnScrollListener(new i(mVar));
        this.p.setOnClickListener(new j());
        this.m.setOnClickListener(new k(mVar));
        this.l.setOnClickListener(new a(mVar));
        u0(mVar.L(this.g));
    }

    private RecyclerView.p g0() {
        return new g();
    }

    static int l0(Context context) {
        return context.getResources().getDimensionPixelSize(i90.e.e0);
    }

    private static int m0(Context context) {
        Resources resources = context.getResources();
        int dimensionPixelSize = resources.getDimensionPixelSize(i90.e.l0) + resources.getDimensionPixelOffset(i90.e.m0) + resources.getDimensionPixelOffset(i90.e.k0);
        int dimensionPixelSize2 = resources.getDimensionPixelSize(i90.e.g0);
        int i2 = com.google.android.material.datepicker.l.g;
        return dimensionPixelSize + dimensionPixelSize2 + (resources.getDimensionPixelSize(i90.e.e0) * i2) + ((i2 - 1) * resources.getDimensionPixelOffset(i90.e.j0)) + resources.getDimensionPixelOffset(i90.e.c0);
    }

    public static <T> e<T> n0(DateSelector<T> dateSelector, int i2, CalendarConstraints calendarConstraints, DayViewDecorator dayViewDecorator) {
        e<T> eVar = new e<>();
        Bundle bundle = new Bundle();
        bundle.putInt("THEME_RES_ID_KEY", i2);
        bundle.putParcelable("GRID_SELECTOR_KEY", dateSelector);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", calendarConstraints);
        bundle.putParcelable("DAY_VIEW_DECORATOR_KEY", dayViewDecorator);
        bundle.putParcelable("CURRENT_MONTH_KEY", calendarConstraints.k());
        eVar.setArguments(bundle);
        return eVar;
    }

    private void o0(int i2) {
        this.k.post(new b(i2));
    }

    private void s0() {
        r0.n0(this.k, new f());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void u0(int i2) {
        this.m.setEnabled(i2 + 1 < this.k.getAdapter().getItemCount());
        this.l.setEnabled(i2 - 1 >= 0);
    }

    @Override // com.google.android.material.datepicker.o
    public boolean R(n<S> nVar) {
        return super.R(nVar);
    }

    LinearLayoutManager getLayoutManager() {
        return this.k.getLayoutManager();
    }

    CalendarConstraints h0() {
        return this.e;
    }

    com.google.android.material.datepicker.b i0() {
        return this.i;
    }

    Month j0() {
        return this.g;
    }

    public DateSelector<S> k0() {
        return this.d;
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle == null) {
            bundle = getArguments();
        }
        this.c = bundle.getInt("THEME_RES_ID_KEY");
        this.d = (DateSelector) bundle.getParcelable("GRID_SELECTOR_KEY");
        this.e = (CalendarConstraints) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
        this.f = (DayViewDecorator) bundle.getParcelable("DAY_VIEW_DECORATOR_KEY");
        this.g = (Month) bundle.getParcelable("CURRENT_MONTH_KEY");
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i2;
        int i3;
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(getContext(), this.c);
        this.i = new com.google.android.material.datepicker.b(contextThemeWrapper);
        LayoutInflater layoutInflaterCloneInContext = layoutInflater.cloneInContext(contextThemeWrapper);
        this.q = (AccessibilityManager) requireContext().getSystemService("accessibility");
        Month monthL = this.e.l();
        if (com.google.android.material.datepicker.i.g0(contextThemeWrapper)) {
            i2 = i90.i.t;
            i3 = 1;
        } else {
            i2 = i90.i.r;
            i3 = 0;
        }
        View viewInflate = layoutInflaterCloneInContext.inflate(i2, viewGroup, false);
        viewInflate.setMinimumHeight(m0(requireContext()));
        GridView gridView = (GridView) viewInflate.findViewById(i90.g.y);
        r0.n0(gridView, new c());
        int i4 = this.e.i();
        gridView.setAdapter((ListAdapter) (i4 > 0 ? new com.google.android.material.datepicker.d(i4) : new com.google.android.material.datepicker.d()));
        gridView.setNumColumns(monthL.d);
        gridView.setEnabled(false);
        this.k = viewInflate.findViewById(i90.g.B);
        this.k.setLayoutManager(new d(getContext(), i3, false, i3));
        this.k.setTag(r);
        com.google.android.material.datepicker.m mVar = new com.google.android.material.datepicker.m(contextThemeWrapper, this.d, this.e, this.f, new C0011e());
        this.k.setAdapter(mVar);
        int integer = contextThemeWrapper.getResources().getInteger(i90.h.c);
        RecyclerView recyclerViewFindViewById = viewInflate.findViewById(i90.g.C);
        this.j = recyclerViewFindViewById;
        if (recyclerViewFindViewById != null) {
            recyclerViewFindViewById.setHasFixedSize(true);
            this.j.setLayoutManager(new GridLayoutManager(contextThemeWrapper, integer, 1, false));
            this.j.setAdapter(new s(this));
            this.j.addItemDecoration(g0());
        }
        if (viewInflate.findViewById(i90.g.t) != null) {
            f0(viewInflate, mVar);
        }
        if (!com.google.android.material.datepicker.i.g0(contextThemeWrapper)) {
            new v().attachToRecyclerView(this.k);
        }
        this.k.scrollToPosition(mVar.L(this.g));
        s0();
        return viewInflate;
    }

    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putInt("THEME_RES_ID_KEY", this.c);
        bundle.putParcelable("GRID_SELECTOR_KEY", this.d);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", this.e);
        bundle.putParcelable("DAY_VIEW_DECORATOR_KEY", this.f);
        bundle.putParcelable("CURRENT_MONTH_KEY", this.g);
    }

    void p0() {
        AppCompatButton appCompatButton = this.p;
        if (appCompatButton != null) {
            appCompatButton.sendAccessibilityEvent(8);
        }
    }

    void q0(Month month) {
        com.google.android.material.datepicker.m mVar = (com.google.android.material.datepicker.m) this.k.getAdapter();
        int iL = mVar.L(month);
        AccessibilityManager accessibilityManager = this.q;
        if (accessibilityManager == null || !accessibilityManager.isEnabled()) {
            int iL2 = iL - mVar.L(this.g);
            boolean z = Math.abs(iL2) > 3;
            boolean z2 = iL2 > 0;
            this.g = month;
            if (z && z2) {
                this.k.scrollToPosition(iL - 3);
                o0(iL);
            } else if (z) {
                this.k.scrollToPosition(iL + 3);
                o0(iL);
            } else {
                o0(iL);
            }
        } else {
            this.g = month;
            this.k.scrollToPosition(iL);
        }
        u0(iL);
    }

    void r0(l lVar) {
        this.h = lVar;
        if (lVar == l.YEAR) {
            this.j.getLayoutManager().scrollToPosition(((s) this.j.getAdapter()).K(this.g.c));
            this.n.setVisibility(0);
            this.o.setVisibility(8);
            this.l.setVisibility(8);
            this.m.setVisibility(8);
            return;
        }
        if (lVar == l.DAY) {
            this.n.setVisibility(8);
            this.o.setVisibility(0);
            this.l.setVisibility(0);
            this.m.setVisibility(0);
            q0(this.g);
        }
    }

    void t0() {
        l lVar = this.h;
        l lVar2 = l.YEAR;
        if (lVar == lVar2) {
            r0(l.DAY);
            this.k.announceForAccessibility(getString(i90.k.D));
        } else if (lVar == l.DAY) {
            r0(lVar2);
            this.j.announceForAccessibility(getString(i90.k.E));
        }
    }
}
