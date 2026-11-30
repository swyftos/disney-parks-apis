package com.disney.wdpro.secommerce.ui.adapters;

import com.disney.wdpro.secommerce.ui.calendar.model.PriceCellMap;
import com.disney.wdpro.support.calendar.configurations.k;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import n70.c;
import n70.e;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public class PriceCalendarCategoryAdapter extends com.disney.wdpro.support.calendar.a {
    private Calendar endDate;
    private PriceCellMap priceCellsMap;
    private Calendar startDate;

    public PriceCalendarCategoryAdapter(Calendar calendar, Calendar calendar2) {
        this.startDate = calendar;
        this.endDate = calendar2;
    }

    @Override // com.disney.wdpro.support.calendar.a
    public List<e> getDateRangeListForCategory(c cVar) {
        ArrayList arrayList = new ArrayList();
        boolean zEquals = k.NON_SELECTABLE_CATEGORY.equals(cVar.d());
        boolean z = !zEquals;
        PriceCellMap priceCellMap = this.priceCellsMap;
        if (priceCellMap != null && !priceCellMap.isEmpty()) {
            if (this.priceCellsMap != null) {
                Calendar calendar = (Calendar) this.startDate.clone();
                while (true) {
                    if (!calendar.before(this.endDate) && !calendar.equals(this.endDate)) {
                        break;
                    }
                    if (this.priceCellsMap.containsKey(calendar.getTime()) == z) {
                        Calendar calendar2 = (Calendar) calendar.clone();
                        arrayList.add(new e(calendar2, calendar2));
                    }
                    calendar.add(5, 1);
                }
            }
        } else if (zEquals) {
            arrayList.add(new e((Calendar) this.startDate.clone(), (Calendar) this.endDate.clone()));
        }
        return arrayList;
    }

    public void setEndDate(Calendar calendar) {
        this.endDate = calendar;
    }

    public void setPrices(PriceCellMap priceCellMap) {
        this.priceCellsMap = priceCellMap;
    }

    public void setStartDate(Calendar calendar) {
        this.startDate = calendar;
    }
}
