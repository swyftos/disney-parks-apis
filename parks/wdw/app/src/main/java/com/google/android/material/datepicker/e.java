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

/* JADX INFO: loaded from: classes30.dex */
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
            e.this.F0(this.a.c0(e.this.getLayoutManager().findLastVisibleItemPosition() - 1));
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
    class C0024e implements m {
        C0024e() {
        }

        @Override // com.google.android.material.datepicker.e.m
        public void a(long j) {
            if (e.this.e.g().F(j)) {
                e.this.d.z0(j);
                Iterator<n<Object>> it = e.this.a.iterator();
                while (it.hasNext()) {
                    it.next().a(e.this.d.u0());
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
                for (x4.e<Long, Long> eVar : e.this.d.v1()) {
                    Object obj = eVar.a;
                    if (obj != null && eVar.b != null) {
                        this.a.setTimeInMillis(((Long) obj).longValue());
                        this.b.setTimeInMillis(((Long) eVar.b).longValue());
                        int iD0 = sVar.d0(this.a.get(1));
                        int iD1 = sVar.d0(this.b.get(1));
                        View viewFindViewByPosition = layoutManager.findViewByPosition(iD0);
                        View viewFindViewByPosition2 = layoutManager.findViewByPosition(iD1);
                        int iA = iD0 / layoutManager.A();
                        int iA2 = iD1 / layoutManager.A();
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
            jVar.b(new y4.j.a(16, e.this.o.getVisibility() == 0 ? e.this.getString(qa0.k.mtrl_picker_toggle_to_year_selection) : e.this.getString(qa0.k.mtrl_picker_toggle_to_day_selection)));
        }
    }

    class i extends RecyclerView.v {
        final /* synthetic */ com.google.android.material.datepicker.m a;

        i(com.google.android.material.datepicker.m mVar) {
            this.a = mVar;
        }

        public void onScrolled(RecyclerView recyclerView, int i, int i2) {
            int iFindFirstVisibleItemPosition = i < 0 ? e.this.getLayoutManager().findFirstVisibleItemPosition() : e.this.getLayoutManager().findLastVisibleItemPosition();
            Month monthC0 = this.a.c0(iFindFirstVisibleItemPosition);
            e.this.g = monthC0;
            e.this.p.setText(this.a.d0(iFindFirstVisibleItemPosition));
            e.this.M0(this.a.e0(monthC0));
        }
    }

    class j implements View.OnClickListener {
        j() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            e.this.L0();
        }
    }

    class k implements View.OnClickListener {
        final /* synthetic */ com.google.android.material.datepicker.m a;

        k(com.google.android.material.datepicker.m mVar) {
            this.a = mVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            e.this.F0(this.a.c0(e.this.getLayoutManager().findFirstVisibleItemPosition() + 1));
        }
    }

    enum l {
        DAY,
        YEAR
    }

    interface m {
        void a(long j);
    }

    static int A0(Context context) {
        return context.getResources().getDimensionPixelSize(qa0.e.mtrl_calendar_day_height);
    }

    private static int B0(Context context) {
        Resources resources = context.getResources();
        int dimensionPixelSize = resources.getDimensionPixelSize(qa0.e.mtrl_calendar_navigation_height) + resources.getDimensionPixelOffset(qa0.e.mtrl_calendar_navigation_top_padding) + resources.getDimensionPixelOffset(qa0.e.mtrl_calendar_navigation_bottom_padding);
        int dimensionPixelSize2 = resources.getDimensionPixelSize(qa0.e.mtrl_calendar_days_of_week_height);
        int i2 = com.google.android.material.datepicker.l.g;
        return dimensionPixelSize + dimensionPixelSize2 + (resources.getDimensionPixelSize(qa0.e.mtrl_calendar_day_height) * i2) + ((i2 - 1) * resources.getDimensionPixelOffset(qa0.e.mtrl_calendar_month_vertical_padding)) + resources.getDimensionPixelOffset(qa0.e.mtrl_calendar_bottom_padding);
    }

    public static <T> e<T> C0(DateSelector<T> dateSelector, int i2, CalendarConstraints calendarConstraints, DayViewDecorator dayViewDecorator) {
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

    private void D0(int i2) {
        this.k.post(new b(i2));
    }

    private void K0() {
        r0.n0(this.k, new f());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void M0(int i2) {
        this.m.setEnabled(i2 + 1 < this.k.getAdapter().getItemCount());
        this.l.setEnabled(i2 - 1 >= 0);
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [android.view.View, com.google.android.material.button.MaterialButton] */
    private void u0(View view, com.google.android.material.datepicker.m mVar) {
        ?? r0 = (MaterialButton) view.findViewById(qa0.g.month_navigation_fragment_toggle);
        this.p = r0;
        r0.setTag(u);
        r0.n0(this.p, new h());
        View viewFindViewById = view.findViewById(qa0.g.month_navigation_previous);
        this.l = viewFindViewById;
        viewFindViewById.setTag(s);
        View viewFindViewById2 = view.findViewById(qa0.g.month_navigation_next);
        this.m = viewFindViewById2;
        viewFindViewById2.setTag(t);
        this.n = view.findViewById(qa0.g.mtrl_calendar_year_selector_frame);
        this.o = view.findViewById(qa0.g.mtrl_calendar_day_selector_frame);
        G0(l.DAY);
        this.p.setText(this.g.i());
        this.k.addOnScrollListener(new i(mVar));
        this.p.setOnClickListener(new j());
        this.m.setOnClickListener(new k(mVar));
        this.l.setOnClickListener(new a(mVar));
        M0(mVar.e0(this.g));
    }

    private RecyclerView.p v0() {
        return new g();
    }

    void E0() {
        AppCompatButton appCompatButton = this.p;
        if (appCompatButton != null) {
            appCompatButton.sendAccessibilityEvent(8);
        }
    }

    void F0(Month month) {
        com.google.android.material.datepicker.m mVar = (com.google.android.material.datepicker.m) this.k.getAdapter();
        int iE0 = mVar.e0(month);
        AccessibilityManager accessibilityManager = this.q;
        if (accessibilityManager == null || !accessibilityManager.isEnabled()) {
            int iE1 = iE0 - mVar.e0(this.g);
            boolean z = Math.abs(iE1) > 3;
            boolean z2 = iE1 > 0;
            this.g = month;
            if (z && z2) {
                this.k.scrollToPosition(iE0 - 3);
                D0(iE0);
            } else if (z) {
                this.k.scrollToPosition(iE0 + 3);
                D0(iE0);
            } else {
                D0(iE0);
            }
        } else {
            this.g = month;
            this.k.scrollToPosition(iE0);
        }
        M0(iE0);
    }

    void G0(l lVar) {
        this.h = lVar;
        if (lVar == l.YEAR) {
            this.j.getLayoutManager().scrollToPosition(((s) this.j.getAdapter()).d0(this.g.c));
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
            F0(this.g);
        }
    }

    void L0() {
        l lVar = this.h;
        l lVar2 = l.YEAR;
        if (lVar == lVar2) {
            G0(l.DAY);
            this.k.announceForAccessibility(getString(qa0.k.mtrl_picker_toggled_to_day_selection));
        } else if (lVar == l.DAY) {
            G0(lVar2);
            this.j.announceForAccessibility(getString(qa0.k.mtrl_picker_toggled_to_year_selection));
        }
    }

    LinearLayoutManager getLayoutManager() {
        return this.k.getLayoutManager();
    }

    @Override // com.google.android.material.datepicker.o
    public boolean h0(n<S> nVar) {
        return super.h0(nVar);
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
        if (com.google.android.material.datepicker.i.v0(contextThemeWrapper)) {
            i2 = qa0.i.mtrl_calendar_vertical;
            i3 = 1;
        } else {
            i2 = qa0.i.mtrl_calendar_horizontal;
            i3 = 0;
        }
        View viewInflate = layoutInflaterCloneInContext.inflate(i2, viewGroup, false);
        viewInflate.setMinimumHeight(B0(requireContext()));
        GridView gridView = (GridView) viewInflate.findViewById(qa0.g.mtrl_calendar_days_of_week);
        r0.n0(gridView, new c());
        int i4 = this.e.i();
        gridView.setAdapter((ListAdapter) (i4 > 0 ? new com.google.android.material.datepicker.d(i4) : new com.google.android.material.datepicker.d()));
        gridView.setNumColumns(monthL.d);
        gridView.setEnabled(false);
        this.k = viewInflate.findViewById(qa0.g.mtrl_calendar_months);
        this.k.setLayoutManager(new d(getContext(), i3, false, i3));
        this.k.setTag(r);
        com.google.android.material.datepicker.m mVar = new com.google.android.material.datepicker.m(contextThemeWrapper, this.d, this.e, this.f, new C0024e());
        this.k.setAdapter(mVar);
        int integer = contextThemeWrapper.getResources().getInteger(qa0.h.mtrl_calendar_year_selector_span);
        RecyclerView recyclerViewFindViewById = viewInflate.findViewById(qa0.g.mtrl_calendar_year_selector_frame);
        this.j = recyclerViewFindViewById;
        if (recyclerViewFindViewById != null) {
            recyclerViewFindViewById.setHasFixedSize(true);
            this.j.setLayoutManager(new GridLayoutManager(contextThemeWrapper, integer, 1, false));
            this.j.setAdapter(new s(this));
            this.j.addItemDecoration(v0());
        }
        if (viewInflate.findViewById(qa0.g.month_navigation_fragment_toggle) != null) {
            u0(viewInflate, mVar);
        }
        if (!com.google.android.material.datepicker.i.v0(contextThemeWrapper)) {
            new v().attachToRecyclerView(this.k);
        }
        this.k.scrollToPosition(mVar.e0(this.g));
        K0();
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

    CalendarConstraints w0() {
        return this.e;
    }

    com.google.android.material.datepicker.b x0() {
        return this.i;
    }

    Month y0() {
        return this.g;
    }

    public DateSelector<S> z0() {
        return this.d;
    }
}
