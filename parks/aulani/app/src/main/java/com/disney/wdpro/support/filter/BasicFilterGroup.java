package com.disney.wdpro.support.filter;

import com.google.common.collect.Lists;
import java.util.List;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public class BasicFilterGroup implements FilterGroup {
    private static final long serialVersionUID = 1;
    private final FilterCategory category;
    private final List<FilterItem> filterItems;
    private final String groupTitle;
    private final List<String> visibleSubCategories;

    public BasicFilterGroup(String groupTitle, FilterCategory category, List<FilterItem> filterItems) {
        this(groupTitle, category, filterItems, Lists.newArrayList());
    }

    public BasicFilterGroup(String groupTitle, FilterCategory category, List<FilterItem> filterItems, List<String> visibleSubCategories) {
        this.groupTitle = groupTitle;
        this.category = category;
        this.filterItems = filterItems;
        this.visibleSubCategories = visibleSubCategories;
    }

    @Override // com.disney.wdpro.support.filter.FilterGroup
    public String getGroupTitle() {
        return this.groupTitle;
    }

    @Override // com.disney.wdpro.support.filter.FilterGroup
    public FilterCategory getCategory() {
        return this.category;
    }

    @Override // com.disney.wdpro.support.filter.FilterGroup
    public List<FilterItem> getFilterItems() {
        return this.filterItems;
    }

    @Override // com.disney.wdpro.support.filter.FilterGroup
    public List<String> getVisibleSubCategories() {
        return this.visibleSubCategories;
    }

    public int hashCode() {
        return (getCategory() != null ? getCategory().hashCode() : 0) * 31;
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
        return getCategory().equals(((BasicFilterGroup) obj).getCategory());
    }
}
