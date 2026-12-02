package com.disney.wdpro.support.filter;

import com.google.common.collect.Lists;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
public class BasicFilterGroup implements FilterGroup {
    private static final long serialVersionUID = 1;
    private final List<FilterItem> filterItems;
    private final String groupTitle;
    private final List<String> visibleSubCategories;

    public FilterCategory getCategory() {
        return null;
    }

    public BasicFilterGroup(String groupTitle, FilterCategory category, List<FilterItem> filterItems) {
        this(groupTitle, category, filterItems, Lists.newArrayList());
    }

    public BasicFilterGroup(String groupTitle, FilterCategory category, List<FilterItem> filterItems, List<String> visibleSubCategories) {
        this.groupTitle = groupTitle;
        this.filterItems = filterItems;
        this.visibleSubCategories = visibleSubCategories;
    }

    @Override // com.disney.wdpro.support.filter.FilterGroup
    public String getGroupTitle() {
        return this.groupTitle;
    }

    @Override // com.disney.wdpro.support.filter.FilterGroup
    public List<String> getVisibleSubCategories() {
        return this.visibleSubCategories;
    }

    public int hashCode() {
        getCategory();
        return 0;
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
        getCategory();
        ((BasicFilterGroup) obj).getCategory();
        throw null;
    }
}
