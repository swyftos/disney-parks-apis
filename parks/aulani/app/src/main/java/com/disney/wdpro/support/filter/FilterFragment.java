package com.disney.wdpro.support.filter;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import com.disney.wdpro.commons.BaseFragment;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.accessibility.ContentDescriptionBuilder;
import com.disney.wdpro.support.util.AccessibilityUtil;
import com.google.common.base.Preconditions;
import com.google.common.collect.Lists;
import com.google.common.collect.Sets;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public abstract class FilterFragment<T> extends BaseFragment {
    private static final String EXPANDED_FILTERS = "EXPANDED_FILTERS";
    protected static final String FILTER_ITEMS = "FILTER_ITEMS";
    private TextView clearTextView;
    private boolean clearingFilters = false;
    protected boolean collapseOnClear = true;
    private FilterActionsListener filterActionsListener;
    private List<FilterCategoryView> filterCategoryViews;
    protected LinearLayout filterGroupContainer;
    protected List<FilterGroup> filterGroupList;
    private Set<String> listExpandedFilters;
    private Set<String> listUncollapsibleFilters;
    private ScrollView scrollViewFilter;
    protected TextView titleScreenTextView;

    public interface FilterActionsListener {
        void onApplyFilter(Object filter);

        void onApplyLiveFilter(Object filter);

        void onClearFilter();

        void onShouldDismissFilter();
    }

    static /* synthetic */ boolean lambda$onCreateView$0(View view, MotionEvent motionEvent) {
        return true;
    }

    protected abstract void clearSelectedFilters();

    protected abstract Collection<FilterItem> getAllSelectedItems();

    public abstract T getFilter();

    protected abstract Collection<FilterItem> getSelectedItemForGroup(FilterGroup filterGroup);

    protected void groupViewCreated(FilterGroup filterGroup, FilterCategoryView groupView) {
    }

    protected abstract boolean isSelectedFilterEmpty();

    protected abstract void setItemsToGroupView(FilterGroup filterGroup, FilterCategoryView groupView);

    protected abstract void updateFilterItemSelection(FilterGroup group, FilterItem filterItem, boolean isChecked);

    public Set<String> getListUncollapsibleFilters() {
        return this.listUncollapsibleFilters;
    }

    public void onAttach(Context context) {
        super.onAttach(context);
        this.filterActionsListener = getFilterActionsListener(context);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected FilterActionsListener getFilterActionsListener(Context context) {
        if (context instanceof FilterActionsListener) {
            return (FilterActionsListener) context;
        }
        throw new IllegalStateException("Context must implement FilterActionsListener.");
    }

    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.listExpandedFilters = Sets.newHashSet();
        this.listUncollapsibleFilters = Sets.newHashSet();
        this.filterGroupList = Lists.newArrayList();
        if (savedInstanceState != null) {
            this.listExpandedFilters = (HashSet) savedInstanceState.getSerializable(EXPANDED_FILTERS);
        }
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View viewInflate = inflater.inflate(getLayoutResourceId(), container, false);
        ((ViewGroup) viewInflate.findViewById(R.id.filter_header)).setOnTouchListener(new View.OnTouchListener() { // from class: com.disney.wdpro.support.filter.FilterFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return FilterFragment.lambda$onCreateView$0(view, motionEvent);
            }
        });
        TextView textView = (TextView) viewInflate.findViewById(R.id.filter_apply);
        AccessibilityUtil.addButtonSuffix(textView, new ContentDescriptionBuilder(getContext()).appendWithSeparator(getString(R.string.accessibility_filter_action_done)).toString());
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.support.filter.FilterFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m82xc1a2a9df(view);
            }
        });
        this.titleScreenTextView = (TextView) viewInflate.findViewById(R.id.filter_title);
        TextView textView2 = (TextView) viewInflate.findViewById(R.id.filter_clear);
        this.clearTextView = textView2;
        AccessibilityUtil.addButtonSuffix(textView2, new ContentDescriptionBuilder(getContext()).appendWithSeparator(getString(R.string.accessibility_filter_action_clear)).toString());
        this.clearTextView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.support.filter.FilterFragment$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m83xfb6d4bbe(view);
            }
        });
        this.filterGroupContainer = (LinearLayout) viewInflate.findViewById(R.id.filter_group_container);
        this.scrollViewFilter = (ScrollView) viewInflate.findViewById(R.id.scroll_finder_filter);
        viewInflate.findViewById(R.id.filter_footer).setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.support.filter.FilterFragment$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m84x3537ed9d(view);
            }
        });
        onFilterSelectionChanged();
        setFilterTitle(0);
        return viewInflate;
    }

    /* JADX INFO: renamed from: lambda$onCreateView$1$com-disney-wdpro-support-filter-FilterFragment, reason: not valid java name */
    /* synthetic */ void m82xc1a2a9df(View view) {
        applyFilter();
    }

    /* JADX INFO: renamed from: lambda$onCreateView$2$com-disney-wdpro-support-filter-FilterFragment, reason: not valid java name */
    /* synthetic */ void m83xfb6d4bbe(View view) {
        clearFilters();
    }

    /* JADX INFO: renamed from: lambda$onCreateView$3$com-disney-wdpro-support-filter-FilterFragment, reason: not valid java name */
    /* synthetic */ void m84x3537ed9d(View view) {
        dismissFilter();
    }

    protected int getLayoutResourceId() {
        return R.layout.filter_fragment;
    }

    public void onResume() {
        super.onResume();
        initAccessibility();
    }

    public void initAccessibility() {
        if (this.clearTextView != null) {
            AccessibilityUtil.getInstance(getContext()).sendPostForFocus(this.clearTextView);
        }
    }

    protected void clearFilters() {
        resetFilterSelection();
        this.filterActionsListener.onClearFilter();
        updateFilterTitle();
        setClearFilterState(false);
        this.scrollViewFilter.smoothScrollTo(0, 0);
    }

    protected void setClearFilterState(boolean enabled) {
        this.clearTextView.setEnabled(enabled);
    }

    protected void dismissFilter() {
        this.filterActionsListener.onShouldDismissFilter();
    }

    protected void applyFilter() {
        this.filterActionsListener.onApplyFilter(getFilter());
    }

    protected Set<String> getExpandedFilters() {
        return new HashSet(this.listExpandedFilters);
    }

    protected void setExpandedFilters(Set<String> expandedFilters) {
        this.listExpandedFilters = expandedFilters;
    }

    public void onViewCreated(View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        if (getArguments() == null || !getArguments().containsKey(FILTER_ITEMS)) {
            return;
        }
        populateFilterGroupList((List) getArguments().getSerializable(FILTER_ITEMS));
    }

    public void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putSerializable(EXPANDED_FILTERS, (HashSet) this.listExpandedFilters);
    }

    public void populateFilterGroupList(List<FilterGroup> filterGroupList) {
        Preconditions.checkNotNull(filterGroupList, "Filter Group List should not be null.");
        this.filterGroupList.clear();
        this.filterGroupList.addAll(filterGroupList);
        this.filterGroupContainer.removeAllViews();
        List<FilterCategoryView> listCreateFilterItems = createFilterItems();
        this.filterCategoryViews = listCreateFilterItems;
        Iterator<FilterCategoryView> it = listCreateFilterItems.iterator();
        while (it.hasNext()) {
            this.filterGroupContainer.addView(it.next());
        }
        onFilterSelectionChanged();
        updateFilterTitle();
    }

    protected void updateFilterTitle() {
        setFilterTitle(getAllSelectedItems().size());
    }

    protected List<FilterCategoryView> createFilterItems() {
        ArrayList arrayListNewArrayList = Lists.newArrayList();
        for (final FilterGroup filterGroup : this.filterGroupList) {
            final FilterCategoryView filterCategoryView = new FilterCategoryView(getContext());
            filterCategoryView.setFilterGroup(filterGroup);
            filterCategoryView.setSelectedFilters(getSelectedItemForGroup(filterGroup));
            setItemsToGroupView(filterGroup, filterCategoryView);
            if (filterGroup.getCategory().isMultipleSelectionAllowed()) {
                filterCategoryView.setSelectionMode(FilterCategoryView.SelectionMode.MULTIPLE);
            } else {
                filterCategoryView.setSelectionMode(FilterCategoryView.SelectionMode.SINGLE);
            }
            if (this.listExpandedFilters.contains(filterGroup.getGroupTitle())) {
                filterCategoryView.setState(FilterCategoryView.ViewState.EXPANDED);
            } else {
                filterCategoryView.setState(FilterCategoryView.ViewState.COLLAPSED);
            }
            if (this.listUncollapsibleFilters.contains(filterGroup.getGroupTitle())) {
                filterCategoryView.setState(FilterCategoryView.ViewState.EXPANDED);
                filterCategoryView.showToggleButton(false);
            }
            groupViewCreated(filterGroup, filterCategoryView);
            filterCategoryView.setListener(new FilterCategoryView.FilterCategoryViewListener() { // from class: com.disney.wdpro.support.filter.FilterFragment.1
                @Override // com.disney.wdpro.support.filter.FilterCategoryView.FilterCategoryViewListener
                public void onChangeState(FilterCategoryView.ViewState state) {
                    if (FilterCategoryView.ViewState.NOT_EXPANDABLE != state) {
                        FilterFragment.this.scrollTopSection(filterCategoryView);
                        FilterFragment.this.setListExpandedFilters(state, filterGroup);
                    }
                }

                @Override // com.disney.wdpro.support.filter.FilterCategoryView.FilterCategoryViewListener
                public void onItemChecked(FilterItem filterItem, boolean isChecked) {
                    FilterFragment.this.updateFilterItemSelection(filterGroup, filterItem, isChecked);
                    if (!FilterFragment.this.clearingFilters) {
                        FilterFragment.this.filterActionsListener.onApplyLiveFilter(FilterFragment.this.getFilter());
                    }
                    FilterFragment.this.onFilterSelectionChanged();
                    FilterFragment.this.updateFilterTitle();
                }
            });
            arrayListNewArrayList.add(filterCategoryView);
        }
        return arrayListNewArrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setListExpandedFilters(FilterCategoryView.ViewState state, FilterGroup filterGroup) {
        if (FilterCategoryView.ViewState.EXPANDED == state) {
            this.listExpandedFilters.add(filterGroup.getGroupTitle());
        } else {
            this.listExpandedFilters.remove(filterGroup.getGroupTitle());
        }
    }

    public void resetFilterSelection() {
        this.clearingFilters = true;
        for (FilterCategoryView filterCategoryView : this.filterCategoryViews) {
            filterCategoryView.clearSelection();
            if (FilterCategoryView.ViewState.EXPANDED == filterCategoryView.getState() && !this.listUncollapsibleFilters.contains(filterCategoryView.getFilterGroup().getGroupTitle()) && this.collapseOnClear) {
                filterCategoryView.setState(FilterCategoryView.ViewState.COLLAPSED, true);
            }
        }
        if (this.collapseOnClear) {
            this.listExpandedFilters.clear();
        }
        this.filterGroupContainer.invalidate();
        clearSelectedFilters();
        this.clearingFilters = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onFilterSelectionChanged() {
        setClearFilterState(!isSelectedFilterEmpty());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void scrollTopSection(final View viewToFocus) {
        LinearLayout linearLayout;
        int iIndexOfChild;
        if (viewToFocus == null || this.scrollViewFilter == null || (linearLayout = this.filterGroupContainer) == null || (iIndexOfChild = linearLayout.indexOfChild(viewToFocus)) == -1) {
            return;
        }
        this.scrollViewFilter.smoothScrollTo(0, this.filterGroupContainer.getChildAt(iIndexOfChild).getTop());
    }

    protected void setFilterTitle(int size) {
        if (size <= 0) {
            this.titleScreenTextView.setText(getString(R.string.filter_title));
        } else {
            this.titleScreenTextView.setText(getResources().getString(R.string.filter_title_with_counter, Integer.valueOf(size)));
        }
    }
}
