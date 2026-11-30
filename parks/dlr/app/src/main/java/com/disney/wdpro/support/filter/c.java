package com.disney.wdpro.support.filter;

import com.google.common.collect.n1;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public class c implements u {
    private static final long serialVersionUID = 1;
    private final e category;
    private final List<w> filterItems;
    private final String groupTitle;
    private final List<String> visibleSubCategories;

    public c(String str, e eVar, List<w> list) {
        this(str, eVar, list, n1.i());
    }

    @Override // com.disney.wdpro.support.filter.u
    public List<String> P0() {
        return this.visibleSubCategories;
    }

    @Override // com.disney.wdpro.support.filter.u
    public List<w> Q1() {
        return this.filterItems;
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (obj.getClass() != getClass()) {
            return false;
        }
        return getCategory().equals(((c) obj).getCategory());
    }

    @Override // com.disney.wdpro.support.filter.u
    public e getCategory() {
        return this.category;
    }

    public int hashCode() {
        return (getCategory() != null ? getCategory().hashCode() : 0) * 31;
    }

    @Override // com.disney.wdpro.support.filter.u
    public String m1() {
        return this.groupTitle;
    }

    public c(String str, e eVar, List<w> list, List<String> list2) {
        this.groupTitle = str;
        this.category = eVar;
        this.filterItems = list;
        this.visibleSubCategories = list2;
    }
}
