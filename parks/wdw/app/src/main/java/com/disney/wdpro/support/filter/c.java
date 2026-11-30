package com.disney.wdpro.support.filter;

import com.google.common.collect.q1;
import java.util.List;

/* JADX INFO: loaded from: classes12.dex */
public class c implements u {
    private static final long serialVersionUID = 1;
    private final e category;
    private final List<w> filterItems;
    private final String groupTitle;
    private final List<String> visibleSubCategories;

    public c(String str, e eVar, List<w> list) {
        this(str, eVar, list, q1.i());
    }

    @Override // com.disney.wdpro.support.filter.u
    public List<w> K1() {
        return this.filterItems;
    }

    @Override // com.disney.wdpro.support.filter.u
    public List<String> N0() {
        return this.visibleSubCategories;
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

    @Override // com.disney.wdpro.support.filter.u
    public String h1() {
        return this.groupTitle;
    }

    public int hashCode() {
        return (getCategory() != null ? getCategory().hashCode() : 0) * 31;
    }

    public c(String str, e eVar, List<w> list, List<String> list2) {
        this.groupTitle = str;
        this.category = eVar;
        this.filterItems = list;
        this.visibleSubCategories = list2;
    }
}
