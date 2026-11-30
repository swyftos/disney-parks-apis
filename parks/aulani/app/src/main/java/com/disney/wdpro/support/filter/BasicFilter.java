package com.disney.wdpro.support.filter;

import com.google.common.base.Preconditions;
import com.google.common.collect.Multimap;
import java.io.Serializable;
import java.util.Collection;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public class BasicFilter implements Serializable {
    private static final long serialVersionUID = 1;
    protected final Multimap<FilterGroup, FilterItem> selectedFilters;

    public BasicFilter(Multimap<FilterGroup, FilterItem> selectedFilters) {
        Preconditions.checkNotNull(selectedFilters, "Selected Filters should not be null.");
        this.selectedFilters = selectedFilters;
    }

    public Multimap<FilterGroup, FilterItem> getAllSelectedFilters() {
        return this.selectedFilters;
    }

    public Collection<FilterItem> getSelectedFilterByGroup(FilterGroup group) {
        return this.selectedFilters.get(group);
    }

    public boolean isEmpty() {
        return this.selectedFilters.isEmpty();
    }
}
