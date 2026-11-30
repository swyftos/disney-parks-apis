package com.disney.wdpro.support.filter;

import com.google.common.collect.r1;
import java.io.Serializable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public class a implements Serializable {
    private static final long serialVersionUID = 1;
    protected final r1<u, w> selectedFilters;

    public a(r1<u, w> r1Var) {
        com.google.common.base.s.t(r1Var, "Selected Filters should not be null.");
        this.selectedFilters = r1Var;
    }

    public r1<u, w> a() {
        return this.selectedFilters;
    }

    public boolean b() {
        return this.selectedFilters.isEmpty();
    }
}
