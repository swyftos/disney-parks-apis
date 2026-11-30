package com.disney.wdpro.secommerce.ui.calendar.model;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.secommerce.ui.calendar.model.PriceCell;
import com.google.common.collect.n1;
import com.google.common.collect.q1;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public class PriceCellMap {
    private final SimpleDateFormat dateFormatter;
    private final Map<String, PriceCell> priceCellMap = q1.t();

    public PriceCellMap(x xVar) {
        this.dateFormatter = xVar.y();
    }

    private void clearPriceCellMapSelection() {
        Iterator<Map.Entry<String, PriceCell>> it = this.priceCellMap.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().setSelected(false);
        }
    }

    private String getKey(Date date) {
        return this.dateFormatter.format(date);
    }

    public void clear() {
        this.priceCellMap.clear();
    }

    public boolean containsKey(Date date) {
        return this.priceCellMap.containsKey(getKey(date));
    }

    public PriceCell get(Calendar calendar) {
        return this.priceCellMap.get(getKey(calendar.getTime()));
    }

    public List<PriceCell> getCalendarPrices() {
        ArrayList arrayListI = n1.i();
        for (Map.Entry<String, PriceCell> entry : this.priceCellMap.entrySet()) {
            arrayListI.add(new PriceCell(entry.getValue().getDate(), entry.getValue().getFormattedPricePerDay()));
        }
        Collections.sort(arrayListI, new Comparator() { // from class: b70.a
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return ((PriceCell) obj).getDate().compareTo(((PriceCell) obj2).getDate());
            }
        });
        return arrayListI;
    }

    public boolean isEmpty() {
        return this.priceCellMap.isEmpty();
    }

    public void put(Date date, PriceCell priceCell) {
        this.priceCellMap.put(getKey(date), priceCell);
    }

    public void setSelectedDate(Calendar calendar) {
        clearPriceCellMapSelection();
        if (get(calendar) != null) {
            get(calendar).setSelected(true);
        }
    }

    public PriceCell get(String str) {
        return this.priceCellMap.get(str);
    }
}
