package com.disney.wdpro.support.calendar.internal;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.google.common.collect.q1;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes12.dex */
public class m extends RecyclerView.h<RecyclerView.g0> {
    private static final int MESSAGE_HOLDER_TYPE = -1;
    private static final int MONTH_HOLDER_TYPE = 0;
    private final com.disney.wdpro.support.calendar.a calendarCategoryAdapter;
    private final Map<k, n80.a> calendarViewDataMap = new HashMap();
    private final com.disney.wdpro.support.calendar.configurations.e configuration;
    private final n80.e dateRange;
    private final Calendar focusedMonth;
    private final int itemCount;
    private i monthCellStyleFactory;
    private final int monthCount;
    private final u peekingLayoutParamsBuilder;
    private final MonthModeRecyclerView.d selectionManager;

    private class a extends RecyclerView.g0 {
        private final CalendarMessageView calendarMessageView;

        a(View view) {
            super(view);
            this.calendarMessageView = (CalendarMessageView) view;
        }

        void c(String str, String str2) {
            this.calendarMessageView.c(str);
            this.calendarMessageView.b(str2);
        }
    }

    private class b extends RecyclerView.g0 {
        private final MonthCellRecyclerView monthView;

        /* JADX WARN: Multi-variable type inference failed */
        b(View view) {
            super(view);
            this.monthView = (MonthCellRecyclerView) view;
        }

        public void c(i iVar) {
            this.monthView.u(m.this.configuration, iVar);
        }

        public void d(int i, int i2, Calendar calendar) {
            this.monthView.x(i, i2, m.this.configuration.isEndOfCalendarOn(), calendar, m.this.configuration);
        }
    }

    m(n80.e eVar, MonthModeRecyclerView.d dVar, com.disney.wdpro.support.calendar.configurations.e eVar2, u uVar) {
        this.dateRange = eVar;
        this.selectionManager = dVar;
        this.configuration = eVar2;
        this.calendarCategoryAdapter = eVar2.getAdapter();
        this.focusedMonth = (Calendar) eVar.b().clone();
        int iD = s.d(eVar.b(), eVar.a());
        int i = iD + 1;
        this.monthCount = i;
        this.itemCount = eVar2.isEndOfCalendarOn() ? iD + 2 : i;
        this.peekingLayoutParamsBuilder = uVar;
        c0(eVar2, eVar);
    }

    private void c0(com.disney.wdpro.support.calendar.configurations.e eVar, n80.e eVar2) {
        i.a aVarE = new i.a().h(eVar.getLocale()).e(eVar2);
        k disabledDateStyle = eVar.getDisabledDateStyle();
        if (disabledDateStyle != null) {
            aVarE.g(disabledDateStyle);
        }
        for (n80.a aVar : eVar.getCalendarCategoryList()) {
            n80.c cVarB = aVar.b();
            com.disney.wdpro.support.calendar.a aVar2 = this.calendarCategoryAdapter;
            List<n80.e> dateRangeListForCategory = aVar2 != null ? aVar2.getDateRangeListForCategory(cVarB) : q1.i();
            k kVarH0 = h0(aVar);
            aVarE.d(dateRangeListForCategory, kVarH0);
            this.calendarViewDataMap.put(kVarH0, aVar);
        }
        if (eVar.getDefaultCalendarCategory() != null) {
            aVarE.f(h0(eVar.getDefaultCalendarCategory()));
        }
        this.monthCellStyleFactory = aVarE.c();
    }

    private Map.Entry<k, n80.a> g0(n80.a aVar) {
        Iterator<Map.Entry<k, n80.a>> it = this.calendarViewDataMap.entrySet().iterator();
        Map.Entry<k, n80.a> next = null;
        while (it.hasNext() && (next == null || !aVar.equals(next.getValue()))) {
            next = it.next();
        }
        return next;
    }

    private k h0(n80.a aVar) {
        n80.c cVarB = aVar.b();
        return new k.a().z(aVar.f()).s(cVarB.c()).C(cVarB.e()).y(cVarB.d()).o(cVarB.a()).p(cVarB.b()).q(aVar.a()).v(aVar.c()).A(aVar.d()).B(aVar.e()).x(aVar.g()).r();
    }

    public void d0(boolean z) {
        this.selectionManager.a(z);
    }

    n80.a e0(Calendar calendar) {
        return this.calendarViewDataMap.get(this.monthCellStyleFactory.d(calendar));
    }

    int f0(Calendar calendar) {
        return s.d(this.dateRange.b(), calendar);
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

    boolean i0(int i) {
        return getItemViewType(i) >= 0;
    }

    void j0() {
        for (n80.a aVar : this.configuration.getCalendarCategoryList()) {
            List<n80.e> dateRangeListForCategory = this.calendarCategoryAdapter.getDateRangeListForCategory(aVar.b());
            Map.Entry<k, n80.a> entryG0 = g0(aVar);
            if (entryG0 != null && aVar.equals(entryG0.getValue())) {
                this.monthCellStyleFactory.e(entryG0.getKey(), dateRangeListForCategory);
            }
        }
    }

    public void onBindViewHolder(RecyclerView.g0 g0Var, int i) {
        if (g0Var.getItemViewType() == -1) {
            ((a) g0Var).c(this.configuration.getEndOfCalendarTitle(), this.configuration.getEndOfCalendarDescription());
            return;
        }
        this.focusedMonth.setTime(this.dateRange.b().getTime());
        this.focusedMonth.add(2, i);
        ((b) g0Var).d(i, this.monthCount, this.focusedMonth);
    }

    /* JADX WARN: Type inference failed for: r5v1, types: [android.view.View, androidx.recyclerview.widget.RecyclerView, com.disney.wdpro.support.calendar.internal.MonthCellRecyclerView] */
    public RecyclerView.g0 onCreateViewHolder(ViewGroup viewGroup, int i) {
        if (i == -1) {
            ViewGroup.MarginLayoutParams marginLayoutParamsB = this.peekingLayoutParamsBuilder.b(viewGroup.getWidth(), -1);
            CalendarMessageView calendarMessageView = new CalendarMessageView(viewGroup.getContext());
            calendarMessageView.setLayoutParams(marginLayoutParamsB);
            return new a(calendarMessageView);
        }
        ?? monthCellRecyclerView = new MonthCellRecyclerView(viewGroup.getContext());
        com.disney.wdpro.support.calendar.configurations.h monthCellRecyclerItemAnimatorProvider = this.configuration.getMonthCellRecyclerItemAnimatorProvider();
        if (monthCellRecyclerItemAnimatorProvider != null) {
            monthCellRecyclerView.setItemAnimator(monthCellRecyclerItemAnimatorProvider.getMonthCellRecyclerItemAnimator());
        }
        monthCellRecyclerView.setSelectionManager(this.selectionManager);
        int dimensionPixelSize = viewGroup.getResources().getDimensionPixelSize(h80.d.calendar_month_separation);
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, -2);
        marginLayoutParams.setMargins(dimensionPixelSize, 0, dimensionPixelSize, 0);
        monthCellRecyclerView.setLayoutParams(marginLayoutParams);
        b bVar = new b(monthCellRecyclerView);
        bVar.c(this.monthCellStyleFactory);
        return bVar;
    }
}
