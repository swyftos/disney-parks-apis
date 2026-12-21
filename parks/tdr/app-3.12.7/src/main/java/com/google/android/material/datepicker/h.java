package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridView;
import android.widget.ListAdapter;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.u;
import com.google.android.material.R$dimen;
import com.google.android.material.R$id;
import com.google.android.material.R$integer;
import com.google.android.material.R$layout;
import com.google.android.material.R$string;
import com.google.android.material.button.MaterialButton;
import java.util.Calendar;
import java.util.Iterator;
import p159m0.C4506a;
import p159m0.Q;

/* JADX INFO: compiled from: MaterialCalendar.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class h<S> extends p<S> {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    static final Object f30916l = "MONTHS_VIEW_GROUP_TAG";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    static final Object f30917m = "NAVIGATION_PREV_TAG";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    static final Object f30918n = "NAVIGATION_NEXT_TAG";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    static final Object f30919o = "SELECTOR_TOGGLE_TAG";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f30920b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.google.android.material.datepicker.d<S> f30921c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.android.material.datepicker.a f30922d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private com.google.android.material.datepicker.l f30923e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private k f30924f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private com.google.android.material.datepicker.c f30925g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private RecyclerView f30926h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private RecyclerView f30927i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private View f30928j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private View f30929k;

    /* JADX INFO: compiled from: MaterialCalendar.java */
    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f30930a;

        a(int i10) {
            this.f30930a = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            h.this.f30927i.L1(this.f30930a);
        }
    }

    /* JADX INFO: compiled from: MaterialCalendar.java */
    class b extends C4506a {
        b() {
        }

        @Override // p159m0.C4506a
        public void g(View view, p172n0.h hVar) {
            super.g(view, hVar);
            hVar.f0(null);
        }
    }

    /* JADX INFO: compiled from: MaterialCalendar.java */
    class c extends q {

        /* JADX INFO: renamed from: I, reason: collision with root package name */
        final /* synthetic */ int f30933I;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(Context context, int i10, boolean z10, int i11) {
            super(context, i10, z10);
            this.f30933I = i11;
        }

        @Override // androidx.recyclerview.widget.LinearLayoutManager
        protected void V1(RecyclerView.B b10, int[] iArr) {
            if (this.f30933I == 0) {
                iArr[0] = h.this.f30927i.getWidth();
                iArr[1] = h.this.f30927i.getWidth();
            } else {
                iArr[0] = h.this.f30927i.getHeight();
                iArr[1] = h.this.f30927i.getHeight();
            }
        }
    }

    /* JADX INFO: compiled from: MaterialCalendar.java */
    class d implements l {
        d() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.android.material.datepicker.h.l
        public void a(long j10) {
            if (h.this.f30922d.f().w(j10)) {
                h.this.f30921c.W(j10);
                Iterator<o<S>> it = h.this.f31009a.iterator();
                while (it.hasNext()) {
                    it.next().a(h.this.f30921c.R());
                }
                h.this.f30927i.getAdapter().notifyDataSetChanged();
                if (h.this.f30926h != null) {
                    h.this.f30926h.getAdapter().notifyDataSetChanged();
                }
            }
        }
    }

    /* JADX INFO: compiled from: MaterialCalendar.java */
    class e extends RecyclerView.o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Calendar f30936a = s.i();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Calendar f30937b = s.i();

        e() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.o
        public void onDraw(Canvas canvas, RecyclerView recyclerView, RecyclerView.B b10) {
            if ((recyclerView.getAdapter() instanceof t) && (recyclerView.getLayoutManager() instanceof GridLayoutManager)) {
                t tVar = (t) recyclerView.getAdapter();
                GridLayoutManager gridLayoutManager = (GridLayoutManager) recyclerView.getLayoutManager();
                for (p146l0.d<Long, Long> dVar : h.this.f30921c.D()) {
                    Long l10 = dVar.f47324a;
                    if (l10 != null && dVar.f47325b != null) {
                        this.f30936a.setTimeInMillis(l10.longValue());
                        this.f30937b.setTimeInMillis(dVar.f47325b.longValue());
                        int iL = tVar.l(this.f30936a.get(1));
                        int iL2 = tVar.l(this.f30937b.get(1));
                        View viewN = gridLayoutManager.N(iL);
                        View viewN2 = gridLayoutManager.N(iL2);
                        int iF3 = iL / gridLayoutManager.f3();
                        int iF4 = iL2 / gridLayoutManager.f3();
                        int i10 = iF3;
                        while (i10 <= iF4) {
                            View viewN3 = gridLayoutManager.N(gridLayoutManager.f3() * i10);
                            if (viewN3 != null) {
                                canvas.drawRect(i10 == iF3 ? viewN.getLeft() + (viewN.getWidth() / 2) : 0, viewN3.getTop() + h.this.f30925g.f30906d.c(), i10 == iF4 ? viewN2.getLeft() + (viewN2.getWidth() / 2) : recyclerView.getWidth(), viewN3.getBottom() - h.this.f30925g.f30906d.b(), h.this.f30925g.f30910h);
                            }
                            i10++;
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: compiled from: MaterialCalendar.java */
    class f extends C4506a {
        f() {
        }

        @Override // p159m0.C4506a
        public void g(View view, p172n0.h hVar) {
            super.g(view, hVar);
            hVar.o0(h.this.f30929k.getVisibility() == 0 ? h.this.getString(R$string.mtrl_picker_toggle_to_year_selection) : h.this.getString(R$string.mtrl_picker_toggle_to_day_selection));
        }
    }

    /* JADX INFO: compiled from: MaterialCalendar.java */
    class g extends RecyclerView.u {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ n f30940a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ MaterialButton f30941b;

        g(n nVar, MaterialButton materialButton) {
            this.f30940a = nVar;
            this.f30941b = materialButton;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.u
        public void a(RecyclerView recyclerView, int i10) {
            if (i10 == 0) {
                recyclerView.announceForAccessibility(this.f30941b.getText());
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.u
        public void b(RecyclerView recyclerView, int i10, int i11) {
            int iI2 = i10 < 0 ? h.this.L().i2() : h.this.L().l2();
            h.this.f30923e = this.f30940a.k(iI2);
            this.f30941b.setText(this.f30940a.l(iI2));
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.datepicker.h$h, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MaterialCalendar.java */
    class ViewOnClickListenerC0297h implements View.OnClickListener {
        ViewOnClickListenerC0297h() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            h.this.R();
        }
    }

    /* JADX INFO: compiled from: MaterialCalendar.java */
    class i implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ n f30944a;

        i(n nVar) {
            this.f30944a = nVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int iI2 = h.this.L().i2() + 1;
            if (iI2 < h.this.f30927i.getAdapter().getGlobalSize()) {
                h.this.O(this.f30944a.k(iI2));
            }
        }
    }

    /* JADX INFO: compiled from: MaterialCalendar.java */
    class j implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ n f30946a;

        j(n nVar) {
            this.f30946a = nVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int iL2 = h.this.L().l2() - 1;
            if (iL2 >= 0) {
                h.this.O(this.f30946a.k(iL2));
            }
        }
    }

    /* JADX INFO: compiled from: MaterialCalendar.java */
    enum k {
        DAY,
        YEAR
    }

    /* JADX INFO: compiled from: MaterialCalendar.java */
    interface l {
        void a(long j10);
    }

    private void D(View view, n nVar) {
        MaterialButton materialButton = (MaterialButton) view.findViewById(R$id.month_navigation_fragment_toggle);
        materialButton.setTag(f30919o);
        Q.k0(materialButton, new f());
        MaterialButton materialButton2 = (MaterialButton) view.findViewById(R$id.month_navigation_previous);
        materialButton2.setTag(f30917m);
        MaterialButton materialButton3 = (MaterialButton) view.findViewById(R$id.month_navigation_next);
        materialButton3.setTag(f30918n);
        this.f30928j = view.findViewById(R$id.mtrl_calendar_year_selector_frame);
        this.f30929k = view.findViewById(R$id.mtrl_calendar_day_selector_frame);
        Q(k.DAY);
        materialButton.setText(this.f30923e.F());
        this.f30927i.s(new g(nVar, materialButton));
        materialButton.setOnClickListener(new ViewOnClickListenerC0297h());
        materialButton3.setOnClickListener(new i(nVar));
        materialButton2.setOnClickListener(new j(nVar));
    }

    private RecyclerView.o E() {
        return new e();
    }

    static int J(Context context) {
        return context.getResources().getDimensionPixelSize(R$dimen.mtrl_calendar_day_height);
    }

    private static int K(Context context) {
        Resources resources = context.getResources();
        int dimensionPixelSize = resources.getDimensionPixelSize(R$dimen.mtrl_calendar_navigation_height) + resources.getDimensionPixelOffset(R$dimen.mtrl_calendar_navigation_top_padding) + resources.getDimensionPixelOffset(R$dimen.mtrl_calendar_navigation_bottom_padding);
        int dimensionPixelSize2 = resources.getDimensionPixelSize(R$dimen.mtrl_calendar_days_of_week_height);
        int i10 = m.f30995f;
        return dimensionPixelSize + dimensionPixelSize2 + (resources.getDimensionPixelSize(R$dimen.mtrl_calendar_day_height) * i10) + ((i10 - 1) * resources.getDimensionPixelOffset(R$dimen.mtrl_calendar_month_vertical_padding)) + resources.getDimensionPixelOffset(R$dimen.mtrl_calendar_bottom_padding);
    }

    public static <T> h<T> M(com.google.android.material.datepicker.d<T> dVar, int i10, com.google.android.material.datepicker.a aVar) {
        h<T> hVar = new h<>();
        Bundle bundle = new Bundle();
        bundle.putInt("THEME_RES_ID_KEY", i10);
        bundle.putParcelable("GRID_SELECTOR_KEY", dVar);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", aVar);
        bundle.putParcelable("CURRENT_MONTH_KEY", aVar.m());
        hVar.setArguments(bundle);
        return hVar;
    }

    private void N(int i10) {
        this.f30927i.post(new a(i10));
    }

    com.google.android.material.datepicker.a F() {
        return this.f30922d;
    }

    com.google.android.material.datepicker.c G() {
        return this.f30925g;
    }

    com.google.android.material.datepicker.l H() {
        return this.f30923e;
    }

    public com.google.android.material.datepicker.d<S> I() {
        return this.f30921c;
    }

    LinearLayoutManager L() {
        return (LinearLayoutManager) this.f30927i.getLayoutManager();
    }

    void O(com.google.android.material.datepicker.l lVar) {
        n nVar = (n) this.f30927i.getAdapter();
        int iM = nVar.m(lVar);
        int iM2 = iM - nVar.m(this.f30923e);
        boolean z10 = Math.abs(iM2) > 3;
        boolean z11 = iM2 > 0;
        this.f30923e = lVar;
        if (z10 && z11) {
            this.f30927i.C1(iM - 3);
            N(iM);
        } else if (!z10) {
            N(iM);
        } else {
            this.f30927i.C1(iM + 3);
            N(iM);
        }
    }

    void Q(k kVar) {
        this.f30924f = kVar;
        if (kVar == k.YEAR) {
            this.f30926h.getLayoutManager().G1(((t) this.f30926h.getAdapter()).l(this.f30923e.f30990c));
            this.f30928j.setVisibility(0);
            this.f30929k.setVisibility(8);
        } else if (kVar == k.DAY) {
            this.f30928j.setVisibility(8);
            this.f30929k.setVisibility(0);
            O(this.f30923e);
        }
    }

    void R() {
        k kVar = this.f30924f;
        k kVar2 = k.YEAR;
        if (kVar == kVar2) {
            Q(k.DAY);
        } else if (kVar == k.DAY) {
            Q(kVar2);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle == null) {
            bundle = getArguments();
        }
        this.f30920b = bundle.getInt("THEME_RES_ID_KEY");
        this.f30921c = (com.google.android.material.datepicker.d) bundle.getParcelable("GRID_SELECTOR_KEY");
        this.f30922d = (com.google.android.material.datepicker.a) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
        this.f30923e = (com.google.android.material.datepicker.l) bundle.getParcelable("CURRENT_MONTH_KEY");
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i10;
        int i11;
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(getContext(), this.f30920b);
        this.f30925g = new com.google.android.material.datepicker.c(contextThemeWrapper);
        LayoutInflater layoutInflaterCloneInContext = layoutInflater.cloneInContext(contextThemeWrapper);
        com.google.android.material.datepicker.l lVarO = this.f30922d.o();
        if (com.google.android.material.datepicker.i.h0(contextThemeWrapper)) {
            i10 = R$layout.mtrl_calendar_vertical;
            i11 = 1;
        } else {
            i10 = R$layout.mtrl_calendar_horizontal;
            i11 = 0;
        }
        View viewInflate = layoutInflaterCloneInContext.inflate(i10, viewGroup, false);
        viewInflate.setMinimumHeight(K(requireContext()));
        GridView gridView = (GridView) viewInflate.findViewById(R$id.mtrl_calendar_days_of_week);
        Q.k0(gridView, new b());
        gridView.setAdapter((ListAdapter) new com.google.android.material.datepicker.g());
        gridView.setNumColumns(lVarO.f30991d);
        gridView.setEnabled(false);
        this.f30927i = (RecyclerView) viewInflate.findViewById(R$id.mtrl_calendar_months);
        this.f30927i.setLayoutManager(new c(getContext(), i11, false, i11));
        this.f30927i.setTag(f30916l);
        n nVar = new n(contextThemeWrapper, this.f30921c, this.f30922d, new d());
        this.f30927i.setAdapter(nVar);
        int integer = contextThemeWrapper.getResources().getInteger(R$integer.mtrl_calendar_year_selector_span);
        RecyclerView recyclerView = (RecyclerView) viewInflate.findViewById(R$id.mtrl_calendar_year_selector_frame);
        this.f30926h = recyclerView;
        if (recyclerView != null) {
            recyclerView.setHasFixedSize(true);
            this.f30926h.setLayoutManager(new GridLayoutManager((Context) contextThemeWrapper, integer, 1, false));
            this.f30926h.setAdapter(new t(this));
            this.f30926h.o(E());
        }
        if (viewInflate.findViewById(R$id.month_navigation_fragment_toggle) != null) {
            D(viewInflate, nVar);
        }
        if (!com.google.android.material.datepicker.i.h0(contextThemeWrapper)) {
            new u().b(this.f30927i);
        }
        this.f30927i.C1(nVar.m(this.f30923e));
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putInt("THEME_RES_ID_KEY", this.f30920b);
        bundle.putParcelable("GRID_SELECTOR_KEY", this.f30921c);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", this.f30922d);
        bundle.putParcelable("CURRENT_MONTH_KEY", this.f30923e);
    }

    @Override // com.google.android.material.datepicker.p
    public boolean t(o<S> oVar) {
        return super.t(oVar);
    }
}
