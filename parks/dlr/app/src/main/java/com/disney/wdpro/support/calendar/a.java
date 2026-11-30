package com.disney.wdpro.support.calendar;

import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public abstract class a {
    private c dataObserver;

    void bindDataObserver(c cVar) {
        this.dataObserver = cVar;
    }

    public abstract List<n70.e> getDateRangeListForCategory(n70.c cVar);

    public final void notifyDataSetChanged() {
        c cVar = this.dataObserver;
        if (cVar != null) {
            cVar.onDataSetChange();
        }
    }
}
