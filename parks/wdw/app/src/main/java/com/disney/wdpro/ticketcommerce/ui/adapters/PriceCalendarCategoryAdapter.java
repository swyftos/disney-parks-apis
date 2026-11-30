package com.disney.wdpro.ticketcommerce.ui.adapters;

import com.disney.wdpro.ticketcommerce.ui.model.PriceCellMap;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

/* JADX INFO: loaded from: classes28.dex */
public class PriceCalendarCategoryAdapter extends com.disney.wdpro.support.calendar.a {
    private Calendar endDate;
    private PriceCellMap priceCellsMap;
    private List<n80.e> selectableList = new ArrayList();
    private Calendar startDate;

    public PriceCalendarCategoryAdapter(Calendar calendar, Calendar calendar2) {
        this.startDate = calendar;
        this.endDate = calendar2;
    }

    public List<n80.e> getDateRangeListForCategory(n80.c cVar) {
        return "SELECTABLE_CATEGORY".equals(cVar.c()) ? this.selectableList : new ArrayList();
    }

    public List<n80.e> getSelectableList() {
        return this.selectableList;
    }

    public void setEndDate(Calendar calendar) {
        this.endDate = calendar;
    }

    public void setPrices(PriceCellMap priceCellMap) {
        this.priceCellsMap = priceCellMap;
    }

    public void setSelectableList(List<n80.e> list) {
        this.selectableList = list;
    }
}
