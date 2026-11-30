package com.disney.wdpro.ticketcommerce.ui.model;

import com.disney.wdpro.commons.x;
import com.google.common.collect.t1;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes28.dex */
public class PriceCellMap {
    public static final int LEFT_CELL = 0;
    public static final int MIDDLE_CELL = 1;
    public static final int RIGHT_CELL = 2;
    private final SimpleDateFormat dateFormatter = new SimpleDateFormat("yyyy-MM-dd");
    private final Map<String, PriceCell> priceCellMap = t1.t();

    public PriceCellMap(x xVar) {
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

    public void clearPriceCellMapHighlighted() {
        for (Map.Entry<String, PriceCell> entry : this.priceCellMap.entrySet()) {
            entry.getValue().setDateHighlighted(false);
            entry.getValue().setHighlightedCellPosition(-1);
        }
    }

    public void clearPriceCellMapUnavailable() {
        Iterator<Map.Entry<String, PriceCell>> it = this.priceCellMap.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().setUnavailableForPurchase(false);
        }
    }

    public boolean containsKey(Calendar calendar) {
        return containsKey(calendar.getTime());
    }

    public PriceCell get(Calendar calendar) {
        return get(calendar.getTime());
    }

    public boolean isEmpty() {
        return this.priceCellMap.isEmpty();
    }

    public void put(Date date, PriceCell priceCell) {
        this.priceCellMap.put(getKey(date), priceCell);
    }

    public void setDateHighlighted(Calendar calendar, int i) {
        if (get(calendar) != null) {
            get(calendar).setDateHighlighted(true);
            get(calendar).setHighlightedCellPosition(i);
        }
    }

    public void setSelectedDate(Calendar calendar) {
        clearPriceCellMapSelection();
        if (get(calendar) != null) {
            get(calendar).setSelected(true);
        }
    }

    public void setUnavailableForPurchase(Calendar calendar) {
        clearPriceCellMapUnavailable();
        if (get(calendar) != null) {
            get(calendar).setUnavailableForPurchase(true);
        }
    }

    public boolean containsKey(Date date) {
        return this.priceCellMap.containsKey(getKey(date));
    }

    public PriceCell get(Date date) {
        return this.priceCellMap.get(getKey(date));
    }
}
