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
import n0.Q;

/* JADX INFO: compiled from: MaterialCalendar.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class h<S> extends p<S> {
    static final Object l = "MONTHS_VIEW_GROUP_TAG";
    static final Object m = "NAVIGATION_PREV_TAG";
    static final Object n = "NAVIGATION_NEXT_TAG";
    static final Object o = "SELECTOR_TOGGLE_TAG";
    private int b;
    private com.google.android.material.datepicker.d<S> c;
    private com.google.android.material.datepicker.a d;
    private com.google.android.material.datepicker.l e;
    private k f;
    private com.google.android.material.datepicker.c g;
    private RecyclerView h;
    private RecyclerView i;
    private View j;
    private View k;

    /* JADX INFO: compiled from: MaterialCalendar.java */
    class a implements Runnable {
        final /* synthetic */ int a;

        a(int i) {
            this.a = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            h.this.i.L1(this.a);
        }
    }

    /* JADX INFO: compiled from: MaterialCalendar.java */
    class b extends n0.a {
        b() {
        }

        public void g(View view, o0.h hVar) {
            super.g(view, hVar);
            hVar.f0((Object) null);
        }
    }

    /* JADX INFO: compiled from: MaterialCalendar.java */
    class c extends q {
        final /* synthetic */ int I;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(Context context, int i, boolean z, int i2) {
            super(context, i, z);
            this.I = i2;
        }

        protected void V1(RecyclerView.B b, int[] iArr) {
            if (this.I == 0) {
                iArr[0] = h.this.i.getWidth();
                iArr[1] = h.this.i.getWidth();
            } else {
                iArr[0] = h.this.i.getHeight();
                iArr[1] = h.this.i.getHeight();
            }
        }
    }

    /* JADX INFO: compiled from: MaterialCalendar.java */
    class d implements l {
        d() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.android.material.datepicker.h.l
        public void a(long j) {
            if (h.this.d.f().x(j)) {
                h.this.c.W(j);
                Iterator<o<S>> it = h.this.a.iterator();
                while (it.hasNext()) {
                    it.next().a(h.this.c.Q());
                }
                h.this.i.getAdapter().notifyDataSetChanged();
                if (h.this.h != null) {
                    h.this.h.getAdapter().notifyDataSetChanged();
                }
            }
        }
    }

    /* JADX INFO: compiled from: MaterialCalendar.java */
    class e extends RecyclerView.o {
        private final Calendar a = s.i();
        private final Calendar b = s.i();

        e() {
        }

        public void onDraw(Canvas canvas, RecyclerView recyclerView, RecyclerView.B b) {
            if ((recyclerView.getAdapter() instanceof t) && (recyclerView.getLayoutManager() instanceof GridLayoutManager)) {
                t tVar = (t) recyclerView.getAdapter();
                GridLayoutManager layoutManager = recyclerView.getLayoutManager();
                for (m0.d<Long, Long> dVar : h.this.c.E()) {
                    Object obj = dVar.a;
                    if (obj != null && dVar.b != null) {
                        this.a.setTimeInMillis(((Long) obj).longValue());
                        this.b.setTimeInMillis(((Long) dVar.b).longValue());
                        int iL = tVar.l(this.a.get(1));
                        int iL2 = tVar.l(this.b.get(1));
                        View viewN = layoutManager.N(iL);
                        View viewN2 = layoutManager.N(iL2);
                        int iF3 = iL / layoutManager.f3();
                        int iF4 = iL2 / layoutManager.f3();
                        int i = iF3;
                        while (i <= iF4) {
                            View viewN3 = layoutManager.N(layoutManager.f3() * i);
                            if (viewN3 != null) {
                                canvas.drawRect(i == iF3 ? viewN.getLeft() + (viewN.getWidth() / 2) : 0, viewN3.getTop() + h.this.g.d.c(), i == iF4 ? viewN2.getLeft() + (viewN2.getWidth() / 2) : recyclerView.getWidth(), viewN3.getBottom() - h.this.g.d.b(), h.this.g.h);
                            }
                            i++;
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: compiled from: MaterialCalendar.java */
    class f extends n0.a {
        f() {
        }

        public void g(View view, o0.h hVar) {
            super.g(view, hVar);
            hVar.o0(h.this.k.getVisibility() == 0 ? h.this.getString(R$string.mtrl_picker_toggle_to_year_selection) : h.this.getString(R$string.mtrl_picker_toggle_to_day_selection));
        }
    }

    /* JADX INFO: compiled from: MaterialCalendar.java */
    class g extends RecyclerView.u {
        final /* synthetic */ n a;
        final /* synthetic */ MaterialButton b;

        g(n nVar, MaterialButton materialButton) {
            this.a = nVar;
            this.b = materialButton;
        }

        public void a(RecyclerView recyclerView, int i) {
            if (i == 0) {
                recyclerView.announceForAccessibility(this.b.getText());
            }
        }

        public void b(RecyclerView recyclerView, int i, int i2) {
            int iI2 = i < 0 ? h.this.N().i2() : h.this.N().l2();
            h.this.e = this.a.k(iI2);
            this.b.setText(this.a.l(iI2));
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.datepicker.h$h, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MaterialCalendar.java */
    class ViewOnClickListenerC0063h implements View.OnClickListener {
        ViewOnClickListenerC0063h() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            h.this.S();
        }
    }

    /* JADX INFO: compiled from: MaterialCalendar.java */
    class i implements View.OnClickListener {
        final /* synthetic */ n a;

        i(n nVar) {
            this.a = nVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int iI2 = h.this.N().i2() + 1;
            if (iI2 < h.this.i.getAdapter().getItemCount()) {
                h.this.Q(this.a.k(iI2));
            }
        }
    }

    /* JADX INFO: compiled from: MaterialCalendar.java */
    class j implements View.OnClickListener {
        final /* synthetic */ n a;

        j(n nVar) {
            this.a = nVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int iL2 = h.this.N().l2() - 1;
            if (iL2 >= 0) {
                h.this.Q(this.a.k(iL2));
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
        void a(long j);
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [android.view.View, android.widget.TextView, com.google.android.material.button.MaterialButton] */
    private void D(View view, n nVar) {
        ?? r0 = (MaterialButton) view.findViewById(R$id.month_navigation_fragment_toggle);
        r0.setTag(o);
        Q.k0((View) r0, new f());
        androidx.appcompat.widget.f fVar = (MaterialButton) view.findViewById(R$id.month_navigation_previous);
        fVar.setTag(m);
        androidx.appcompat.widget.f fVar2 = (MaterialButton) view.findViewById(R$id.month_navigation_next);
        fVar2.setTag(n);
        this.j = view.findViewById(R$id.mtrl_calendar_year_selector_frame);
        this.k = view.findViewById(R$id.mtrl_calendar_day_selector_frame);
        R(k.DAY);
        r0.setText(this.e.H());
        this.i.r(new g(nVar, r0));
        r0.setOnClickListener(new ViewOnClickListenerC0063h());
        fVar2.setOnClickListener(new i(nVar));
        fVar.setOnClickListener(new j(nVar));
    }

    private RecyclerView.o F() {
        return new e();
    }

    static int L(Context context) {
        return context.getResources().getDimensionPixelSize(R$dimen.mtrl_calendar_day_height);
    }

    private static int M(Context context) {
        Resources resources = context.getResources();
        int dimensionPixelSize = resources.getDimensionPixelSize(R$dimen.mtrl_calendar_navigation_height) + resources.getDimensionPixelOffset(R$dimen.mtrl_calendar_navigation_top_padding) + resources.getDimensionPixelOffset(R$dimen.mtrl_calendar_navigation_bottom_padding);
        int dimensionPixelSize2 = resources.getDimensionPixelSize(R$dimen.mtrl_calendar_days_of_week_height);
        int i2 = m.f;
        return dimensionPixelSize + dimensionPixelSize2 + (resources.getDimensionPixelSize(R$dimen.mtrl_calendar_day_height) * i2) + ((i2 - 1) * resources.getDimensionPixelOffset(R$dimen.mtrl_calendar_month_vertical_padding)) + resources.getDimensionPixelOffset(R$dimen.mtrl_calendar_bottom_padding);
    }

    public static <T> h<T> O(com.google.android.material.datepicker.d<T> dVar, int i2, com.google.android.material.datepicker.a aVar) {
        h<T> hVar = new h<>();
        Bundle bundle = new Bundle();
        bundle.putInt("THEME_RES_ID_KEY", i2);
        bundle.putParcelable("GRID_SELECTOR_KEY", dVar);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", aVar);
        bundle.putParcelable("CURRENT_MONTH_KEY", aVar.m());
        hVar.setArguments(bundle);
        return hVar;
    }

    private void P(int i2) {
        this.i.post(new a(i2));
    }

    com.google.android.material.datepicker.a G() {
        return this.d;
    }

    com.google.android.material.datepicker.c H() {
        return this.g;
    }

    com.google.android.material.datepicker.l J() {
        return this.e;
    }

    public com.google.android.material.datepicker.d<S> K() {
        return this.c;
    }

    LinearLayoutManager N() {
        return this.i.getLayoutManager();
    }

    void Q(com.google.android.material.datepicker.l lVar) {
        n nVar = (n) this.i.getAdapter();
        int iM = nVar.m(lVar);
        int iM2 = iM - nVar.m(this.e);
        boolean z = Math.abs(iM2) > 3;
        boolean z2 = iM2 > 0;
        this.e = lVar;
        if (z && z2) {
            this.i.C1(iM - 3);
            P(iM);
        } else if (!z) {
            P(iM);
        } else {
            this.i.C1(iM + 3);
            P(iM);
        }
    }

    void R(k kVar) {
        this.f = kVar;
        if (kVar == k.YEAR) {
            this.h.getLayoutManager().G1(((t) this.h.getAdapter()).l(this.e.c));
            this.j.setVisibility(0);
            this.k.setVisibility(8);
        } else if (kVar == k.DAY) {
            this.j.setVisibility(8);
            this.k.setVisibility(0);
            Q(this.e);
        }
    }

    void S() {
        k kVar = this.f;
        k kVar2 = k.YEAR;
        if (kVar == kVar2) {
            R(k.DAY);
        } else if (kVar == k.DAY) {
            R(kVar2);
        }
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle == null) {
            bundle = getArguments();
        }
        this.b = bundle.getInt("THEME_RES_ID_KEY");
        this.c = (com.google.android.material.datepicker.d) bundle.getParcelable("GRID_SELECTOR_KEY");
        this.d = (com.google.android.material.datepicker.a) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
        this.e = (com.google.android.material.datepicker.l) bundle.getParcelable("CURRENT_MONTH_KEY");
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i2;
        int i3;
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(getContext(), this.b);
        this.g = new com.google.android.material.datepicker.c(contextThemeWrapper);
        LayoutInflater layoutInflaterCloneInContext = layoutInflater.cloneInContext(contextThemeWrapper);
        com.google.android.material.datepicker.l lVarO = this.d.o();
        if (com.google.android.material.datepicker.i.h0(contextThemeWrapper)) {
            i2 = R$layout.mtrl_calendar_vertical;
            i3 = 1;
        } else {
            i2 = R$layout.mtrl_calendar_horizontal;
            i3 = 0;
        }
        View viewInflate = layoutInflaterCloneInContext.inflate(i2, viewGroup, false);
        viewInflate.setMinimumHeight(M(requireContext()));
        GridView gridView = (GridView) viewInflate.findViewById(R$id.mtrl_calendar_days_of_week);
        Q.k0(gridView, new b());
        gridView.setAdapter((ListAdapter) new com.google.android.material.datepicker.g());
        gridView.setNumColumns(lVarO.d);
        gridView.setEnabled(false);
        this.i = viewInflate.findViewById(R$id.mtrl_calendar_months);
        this.i.setLayoutManager(new c(getContext(), i3, false, i3));
        this.i.setTag(l);
        n nVar = new n(contextThemeWrapper, this.c, this.d, new d());
        this.i.setAdapter(nVar);
        int integer = contextThemeWrapper.getResources().getInteger(R$integer.mtrl_calendar_year_selector_span);
        RecyclerView recyclerViewFindViewById = viewInflate.findViewById(R$id.mtrl_calendar_year_selector_frame);
        this.h = recyclerViewFindViewById;
        if (recyclerViewFindViewById != null) {
            recyclerViewFindViewById.setHasFixedSize(true);
            this.h.setLayoutManager(new GridLayoutManager(contextThemeWrapper, integer, 1, false));
            this.h.setAdapter(new t(this));
            this.h.n(F());
        }
        if (viewInflate.findViewById(R$id.month_navigation_fragment_toggle) != null) {
            D(viewInflate, nVar);
        }
        if (!com.google.android.material.datepicker.i.h0(contextThemeWrapper)) {
            new u().b(this.i);
        }
        this.i.C1(nVar.m(this.e));
        return viewInflate;
    }

    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putInt("THEME_RES_ID_KEY", this.b);
        bundle.putParcelable("GRID_SELECTOR_KEY", this.c);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", this.d);
        bundle.putParcelable("CURRENT_MONTH_KEY", this.e);
    }

    @Override // com.google.android.material.datepicker.p
    public boolean t(o<S> oVar) {
        return super.t(oVar);
    }
}
