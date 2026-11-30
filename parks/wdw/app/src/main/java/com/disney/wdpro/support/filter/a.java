package com.disney.wdpro.support.filter;

import com.google.common.collect.u1;
import java.io.Serializable;

/* JADX INFO: loaded from: classes12.dex */
public class a implements Serializable {
    private static final long serialVersionUID = 1;
    protected final u1<u, w> selectedFilters;

    public a(u1<u, w> u1Var) {
        com.google.common.base.s.t(u1Var, "Selected Filters should not be null.");
        this.selectedFilters = u1Var;
    }

    public u1<u, w> a() {
        return this.selectedFilters;
    }

    public boolean b() {
        return this.selectedFilters.isEmpty();
    }
}
