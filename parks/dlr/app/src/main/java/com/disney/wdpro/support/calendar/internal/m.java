package com.disney.wdpro.support.calendar.internal;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.google.common.collect.n1;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public class m extends RecyclerView.h<RecyclerView.g0> {
    private static final int MESSAGE_HOLDER_TYPE = -1;
    private static final int MONTH_HOLDER_TYPE = 0;
    private final com.disney.wdpro.support.calendar.a calendarCategoryAdapter;
    private final Map<k, n70.a> calendarViewDataMap = new HashMap();
    private final com.disney.wdpro.support.calendar.configurations.g configuration;
    private final n70.e dateRange;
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

    m(n70.e eVar, MonthModeRecyclerView.d dVar, com.disney.wdpro.support.calendar.configurations.g gVar, u uVar) {
        this.dateRange = eVar;
        this.selectionManager = dVar;
        this.configuration = gVar;
        this.calendarCategoryAdapter = gVar.getAdapter();
        this.focusedMonth = (Calendar) eVar.b().clone();
        int iD = s.d(eVar.b(), eVar.a());
        int i = iD + 1;
        this.monthCount = i;
        this.itemCount = gVar.isEndOfCalendarOn() ? iD + 2 : i;
        this.peekingLayoutParamsBuilder = uVar;
        J(gVar, eVar);
    }

    private void J(com.disney.wdpro.support.calendar.configurations.g gVar, n70.e eVar) {
        i.a aVarE = new i.a().h(gVar.getLocale()).e(eVar);
        k disabledDateStyle = gVar.getDisabledDateStyle();
        if (disabledDateStyle != null) {
            aVarE.g(disabledDateStyle);
        }
        for (n70.a aVar : gVar.getCalendarCategoryList()) {
            n70.c cVarB = aVar.b();
            com.disney.wdpro.support.calendar.a aVar2 = this.calendarCategoryAdapter;
            List<n70.e> dateRangeListForCategory = aVar2 != null ? aVar2.getDateRangeListForCategory(cVarB) : n1.i();
            k kVarO = O(aVar);
            aVarE.d(dateRangeListForCategory, kVarO);
            this.calendarViewDataMap.put(kVarO, aVar);
        }
        if (gVar.getDefaultCalendarCategory() != null) {
            aVarE.f(O(gVar.getDefaultCalendarCategory()));
        }
        this.monthCellStyleFactory = aVarE.c();
    }

    private Map.Entry<k, n70.a> N(n70.a aVar) {
        Iterator<Map.Entry<k, n70.a>> it = this.calendarViewDataMap.entrySet().iterator();
        Map.Entry<k, n70.a> next = null;
        while (it.hasNext() && (next == null || !aVar.equals(next.getValue()))) {
            next = it.next();
        }
        return next;
    }

    private k O(n70.a aVar) {
        n70.c cVarB = aVar.b();
        return new k.a().z(aVar.f()).s(cVarB.d()).C(cVarB.f()).y(cVarB.e()).o(cVarB.a()).p(cVarB.b()).q(aVar.a()).v(aVar.c()).A(aVar.d()).B(aVar.e()).x(aVar.g()).r();
    }

    public void K(boolean z) {
        this.selectionManager.a(z);
    }

    n70.a L(Calendar calendar) {
        return this.calendarViewDataMap.get(this.monthCellStyleFactory.d(calendar));
    }

    int M(Calendar calendar) {
        return s.d(this.dateRange.b(), calendar);
    }

    boolean P(int i) {
        return getItemViewType(i) >= 0;
    }

    void Q() {
        for (n70.a aVar : this.configuration.getCalendarCategoryList()) {
            List<n70.e> dateRangeListForCategory = this.calendarCategoryAdapter.getDateRangeListForCategory(aVar.b());
            Map.Entry<k, n70.a> entryN = N(aVar);
            if (entryN != null && aVar.equals(entryN.getValue())) {
                this.monthCellStyleFactory.e(entryN.getKey(), dateRangeListForCategory);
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
        com.disney.wdpro.support.calendar.configurations.j monthCellRecyclerItemAnimatorProvider = this.configuration.getMonthCellRecyclerItemAnimatorProvider();
        if (monthCellRecyclerItemAnimatorProvider != null) {
            monthCellRecyclerView.setItemAnimator(monthCellRecyclerItemAnimatorProvider.a());
        }
        monthCellRecyclerView.setSelectionManager(this.selectionManager);
        int dimensionPixelSize = viewGroup.getResources().getDimensionPixelSize(h70.d.calendar_month_separation);
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, -2);
        marginLayoutParams.setMargins(dimensionPixelSize, 0, dimensionPixelSize, 0);
        monthCellRecyclerView.setLayoutParams(marginLayoutParams);
        b bVar = new b(monthCellRecyclerView);
        bVar.c(this.monthCellStyleFactory);
        return bVar;
    }
}
