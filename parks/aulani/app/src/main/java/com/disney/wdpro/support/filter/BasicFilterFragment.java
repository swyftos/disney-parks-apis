package com.disney.wdpro.support.filter;

import android.os.Bundle;
import com.google.common.collect.ArrayListMultimap;
import com.google.common.collect.ImmutableMultimap;
import com.google.common.collect.Lists;
import com.google.common.collect.Multimap;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public class BasicFilterFragment extends FilterFragment<BasicFilter> {
    protected static final String SELECTED_FILTER_ITEMS = "SELECTED_FILTER_ITEMS";
    private Multimap<FilterGroup, FilterItem> selectedFilterItems;

    public static BasicFilterFragment newInstance(List<FilterGroup> items) {
        BasicFilterFragment basicFilterFragment = new BasicFilterFragment();
        Bundle bundle = new Bundle();
        bundle.putSerializable("FILTER_ITEMS", (ArrayList) items);
        basicFilterFragment.setArguments(bundle);
        return basicFilterFragment;
    }

    public static BasicFilterFragment newInstance(List<FilterGroup> items, ArrayListMultimap<FilterGroup, FilterItem> selectedFilterItems) {
        BasicFilterFragment basicFilterFragmentNewInstance = newInstance(items);
        if (basicFilterFragmentNewInstance.getArguments() != null) {
            basicFilterFragmentNewInstance.getArguments().putSerializable(SELECTED_FILTER_ITEMS, selectedFilterItems);
        }
        return basicFilterFragmentNewInstance;
    }

    public Multimap<FilterGroup, FilterItem> getSelectedFilterItems() {
        return this.selectedFilterItems;
    }

    protected void setSelectedFilterItems(Multimap<FilterGroup, FilterItem> selectedFilterItems) {
        if (selectedFilterItems != null) {
            this.selectedFilterItems = selectedFilterItems;
        } else {
            this.selectedFilterItems = ArrayListMultimap.create();
        }
    }

    @Override // com.disney.wdpro.support.filter.FilterFragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            if (getArguments().containsKey(SELECTED_FILTER_ITEMS)) {
                this.selectedFilterItems = getArguments().getSerializable(SELECTED_FILTER_ITEMS);
                return;
            }
            if (savedInstanceState != null && savedInstanceState.getSerializable(SELECTED_FILTER_ITEMS) != null) {
                this.selectedFilterItems = savedInstanceState.getSerializable(SELECTED_FILTER_ITEMS);
            } else if (this.selectedFilterItems == null) {
                this.selectedFilterItems = ArrayListMultimap.create();
            }
        }
    }

    @Override // com.disney.wdpro.support.filter.FilterFragment
    public void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putSerializable(SELECTED_FILTER_ITEMS, (Serializable) this.selectedFilterItems);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.disney.wdpro.support.filter.FilterFragment
    public BasicFilter getFilter() {
        return new BasicFilter(ImmutableMultimap.copyOf(this.selectedFilterItems));
    }

    @Override // com.disney.wdpro.support.filter.FilterFragment
    protected boolean isSelectedFilterEmpty() {
        return this.selectedFilterItems.isEmpty();
    }

    @Override // com.disney.wdpro.support.filter.FilterFragment
    protected Collection<FilterItem> getSelectedItemForGroup(FilterGroup filterGroup) {
        Collection<FilterItem> collection = this.selectedFilterItems.get(filterGroup);
        return collection != null ? collection : Lists.newArrayList();
    }

    @Override // com.disney.wdpro.support.filter.FilterFragment
    protected void updateFilterItemSelection(FilterGroup group, FilterItem filterItem, boolean checked) {
        if (checked) {
            this.selectedFilterItems.put(group, filterItem);
        } else {
            this.selectedFilterItems.remove(group, filterItem);
        }
    }

    @Override // com.disney.wdpro.support.filter.FilterFragment
    protected void clearSelectedFilters() {
        this.selectedFilterItems.clear();
    }

    @Override // com.disney.wdpro.support.filter.FilterFragment
    protected Collection<FilterItem> getAllSelectedItems() {
        return this.selectedFilterItems.values();
    }

    @Override // com.disney.wdpro.support.filter.FilterFragment
    protected void setItemsToGroupView(FilterGroup filterGroup, FilterCategoryView groupView) {
        groupView.setItems(filterGroup.getFilterItems());
    }

    public String getAnalyticsPageName() {
        return "ignore";
    }
}
