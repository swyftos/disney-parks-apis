package com.disney.wdpro.support.calendar.internal;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.google.common.collect.u0;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public class i extends RecyclerView.h<RecyclerView.f0> {
    private final com.disney.wdpro.support.calendar.a calendarCategoryAdapter;
    private final Map<h, x70.a> calendarViewDataMap = new HashMap();
    private final u70.c configuration;
    private final x70.e dateRange;
    private final Calendar focusedMonth;
    private final int itemCount;
    private g monthCellStyleFactory;
    private final int monthCount;
    private final l peekingLayoutParamsBuilder;
    private final MonthModeRecyclerView.d selectionManager;

    private class a extends RecyclerView.f0 {
        private final CalendarMessageView calendarMessageView;

        a(View view) {
            super(view);
            this.calendarMessageView = (CalendarMessageView) view;
        }

        void f(String str, String str2) {
            this.calendarMessageView.c(str);
            this.calendarMessageView.b(str2);
        }
    }

    private class b extends RecyclerView.f0 {
        private final MonthCellRecyclerView monthView;

        /* JADX WARN: Multi-variable type inference failed */
        b(View view) {
            super(view);
            this.monthView = (MonthCellRecyclerView) view;
        }

        public void f(g gVar) {
            this.monthView.p2(i.this.configuration, gVar);
        }

        public void g(int i, int i2, Calendar calendar) {
            this.monthView.s2(i, i2, i.this.configuration.h(), calendar, i.this.configuration);
        }
    }

    i(x70.e eVar, MonthModeRecyclerView.d dVar, u70.c cVar, l lVar) {
        this.dateRange = eVar;
        this.selectionManager = dVar;
        this.configuration = cVar;
        this.calendarCategoryAdapter = cVar.d();
        this.focusedMonth = (Calendar) eVar.b().clone();
        int iD = j.d(eVar.b(), eVar.a());
        int i = iD + 1;
        this.monthCount = i;
        this.itemCount = cVar.h() ? iD + 2 : i;
        this.peekingLayoutParamsBuilder = lVar;
        J(cVar, eVar);
    }

    private void J(u70.c cVar, x70.e eVar) {
        g.a aVarE = new g.a().h(cVar.getLocale()).e(eVar);
        h hVarD = cVar.D();
        if (hVarD != null) {
            aVarE.g(hVarD);
        }
        for (x70.a aVar : cVar.c()) {
            x70.c cVarB = aVar.b();
            com.disney.wdpro.support.calendar.a aVar2 = this.calendarCategoryAdapter;
            List<x70.e> listB = aVar2 != null ? aVar2.b(cVarB) : u0.h();
            h hVarO = O(aVar);
            aVarE.d(listB, hVarO);
            this.calendarViewDataMap.put(hVarO, aVar);
        }
        if (cVar.u() != null) {
            aVarE.f(O(cVar.u()));
        }
        this.monthCellStyleFactory = aVarE.c();
    }

    private Map.Entry<h, x70.a> N(x70.a aVar) {
        Iterator<Map.Entry<h, x70.a>> it = this.calendarViewDataMap.entrySet().iterator();
        Map.Entry<h, x70.a> next = null;
        while (it.hasNext() && (next == null || !aVar.equals(next.getValue()))) {
            next = it.next();
        }
        return next;
    }

    private h O(x70.a aVar) {
        x70.c cVarB = aVar.b();
        return new h.a().z(aVar.f()).s(cVarB.c()).C(cVarB.e()).y(cVarB.d()).o(cVarB.a()).p(cVarB.b()).q(aVar.a()).v(aVar.c()).A(aVar.d()).B(aVar.e()).x(aVar.g()).r();
    }

    public void K(boolean z) {
        this.selectionManager.a(z);
    }

    x70.a L(Calendar calendar) {
        return this.calendarViewDataMap.get(this.monthCellStyleFactory.d(calendar));
    }

    int M(Calendar calendar) {
        return j.d(this.dateRange.b(), calendar);
    }

    boolean P(int i) {
        return getItemViewType(i) >= 0;
    }

    void Q() {
        for (x70.a aVar : this.configuration.c()) {
            List<x70.e> listB = this.calendarCategoryAdapter.b(aVar.b());
            Map.Entry<h, x70.a> entryN = N(aVar);
            if (entryN != null && aVar.equals(entryN.getValue())) {
                this.monthCellStyleFactory.e(entryN.getKey(), listB);
            }
        }
    }

    public int getItemCount() {
        return this.itemCount;
    }

    public int getItemViewType(int i) {
        if (i < this.monthCount) {
            return i;
        }
        return -1;
    }

    public void onBindViewHolder(RecyclerView.f0 f0Var, int i) {
        if (f0Var.getItemViewType() == -1) {
            ((a) f0Var).f(this.configuration.w(), this.configuration.l());
            return;
        }
        this.focusedMonth.setTime(this.dateRange.b().getTime());
        this.focusedMonth.add(2, i);
        ((b) f0Var).g(i, this.monthCount, this.focusedMonth);
    }

    /* JADX WARN: Type inference failed for: r5v1, types: [android.view.View, com.disney.wdpro.support.calendar.internal.MonthCellRecyclerView] */
    public RecyclerView.f0 onCreateViewHolder(ViewGroup viewGroup, int i) {
        if (i == -1) {
            ViewGroup.MarginLayoutParams marginLayoutParamsD = this.peekingLayoutParamsBuilder.d(viewGroup.getWidth(), -1);
            CalendarMessageView calendarMessageView = new CalendarMessageView(viewGroup.getContext());
            calendarMessageView.setLayoutParams(marginLayoutParamsD);
            return new a(calendarMessageView);
        }
        ?? monthCellRecyclerView = new MonthCellRecyclerView(viewGroup.getContext());
        this.configuration.i();
        monthCellRecyclerView.setSelectionManager(this.selectionManager);
        int dimensionPixelSize = viewGroup.getResources().getDimensionPixelSize(j70.d.calendar_month_separation);
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, -2);
        marginLayoutParams.setMargins(dimensionPixelSize, 0, dimensionPixelSize, 0);
        monthCellRecyclerView.setLayoutParams(marginLayoutParams);
        b bVar = new b(monthCellRecyclerView);
        bVar.f(this.monthCellStyleFactory);
        return bVar;
    }
}
