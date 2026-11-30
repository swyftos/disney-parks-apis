package com.disney.wdpro.support.filter;

import com.google.common.collect.Lists;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public interface FilterGroup extends Serializable {
    FilterCategory getCategory();

    List<FilterItem> getFilterItems();

    String getGroupTitle();

    default List<String> getVisibleSubCategories() {
        return Lists.newArrayList();
    }
}
