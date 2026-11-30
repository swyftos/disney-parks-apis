package com.disney.wdpro.support.filter;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import com.google.common.collect.n1;
import com.google.common.collect.t2;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public abstract class t<T> extends com.disney.wdpro.commons.f {
    private static final String EXPANDED_FILTERS = "EXPANDED_FILTERS";
    protected static final String FILTER_ITEMS = "FILTER_ITEMS";
    protected static final String FILTER_TITLE = "FILTER_TITLE";
    public static final String USE_PILL_STYLE_KEY = "USE_PILL_STYLE_KEY";
    private TextView applyTextView;
    private TextView clearTextView;
    private b filterActionsListener;
    private List<FilterCategoryView> filterCategoryViews;
    protected LinearLayout filterGroupContainer;
    protected List<u> filterGroupList;
    private Set<String> listExpandedFilters;
    private Set<String> listUncollapsibleFilters;
    private View scrollViewFilter;
    protected TextView titleScreenTextView;
    private boolean usePillStyle = false;
    private boolean clearingFilters = false;
    protected boolean collapseOnClear = true;

    class a implements FilterCategoryView.c {
        final /* synthetic */ u val$filterGroup;
        final /* synthetic */ FilterCategoryView val$groupView;

        a(FilterCategoryView filterCategoryView, u uVar) {
            this.val$groupView = filterCategoryView;
            this.val$filterGroup = uVar;
        }

        @Override // com.disney.wdpro.support.filter.FilterCategoryView.c
        public void a(FilterCategoryView.f fVar) {
            if (FilterCategoryView.f.NOT_EXPANDABLE != fVar) {
                t.this.scrollTopSection(this.val$groupView);
                t.this.setListExpandedFilters(fVar, this.val$filterGroup);
            }
            FilterCategoryView.c onFilterCategoryViewListener = t.this.getOnFilterCategoryViewListener();
            if (onFilterCategoryViewListener != null) {
                onFilterCategoryViewListener.a(fVar);
            }
        }

        @Override // com.disney.wdpro.support.filter.FilterCategoryView.c
        public void b(w wVar, boolean z) {
            t.this.updateFilterItemSelection(this.val$filterGroup, wVar, z);
            if (!t.this.clearingFilters) {
                t.this.filterActionsListener.onApplyLiveFilter(t.this.getFilter());
            }
            t.this.onFilterSelectionChanged();
            t.this.updateFilterTitle();
            FilterCategoryView.c onFilterCategoryViewListener = t.this.getOnFilterCategoryViewListener();
            if (onFilterCategoryViewListener != null) {
                onFilterCategoryViewListener.b(wVar, z);
            }
        }
    }

    public interface b {
        void onApplyFilter(Object obj);

        void onApplyLiveFilter(Object obj);

        void onClearFilter();

        void onShouldDismissFilter();
    }

    public static /* synthetic */ boolean T(View view, MotionEvent motionEvent) {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreateView$1(View view) {
        applyFilter();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreateView$2(View view) {
        clearFilters();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreateView$3(View view) {
        dismissFilter();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onFilterSelectionChanged() {
        setClearFilterState(!isSelectedFilterEmpty());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void scrollTopSection(View view) {
        LinearLayout linearLayout;
        int iIndexOfChild;
        if (view == null || this.scrollViewFilter == null || (linearLayout = this.filterGroupContainer) == null || (iIndexOfChild = linearLayout.indexOfChild(view)) == -1) {
            return;
        }
        NestedScrollView nestedScrollView = this.scrollViewFilter;
        if (nestedScrollView instanceof ScrollView) {
            ((ScrollView) nestedScrollView).smoothScrollTo(0, this.filterGroupContainer.getChildAt(iIndexOfChild).getTop());
        } else if (nestedScrollView instanceof NestedScrollView) {
            nestedScrollView.smoothScrollTo(0, this.filterGroupContainer.getChildAt(iIndexOfChild).getTop());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setListExpandedFilters(FilterCategoryView.f fVar, u uVar) {
        if (FilterCategoryView.f.EXPANDED == fVar) {
            this.listExpandedFilters.add(uVar.m1());
        } else {
            this.listExpandedFilters.remove(uVar.m1());
        }
    }

    protected void applyFilter() {
        this.filterActionsListener.onApplyFilter(getFilter());
    }

    protected void clearFilters() {
        resetFilterSelection();
        this.filterActionsListener.onClearFilter();
        updateFilterTitle();
        setClearFilterState(false);
        NestedScrollView nestedScrollView = this.scrollViewFilter;
        if (nestedScrollView instanceof ScrollView) {
            ((ScrollView) nestedScrollView).smoothScrollTo(0, 0);
        } else if (nestedScrollView instanceof NestedScrollView) {
            nestedScrollView.smoothScrollTo(0, 0);
        }
    }

    protected abstract void clearSelectedFilters();

    protected List<FilterCategoryView> createFilterItems() {
        ArrayList arrayListI = n1.i();
        for (u uVar : this.filterGroupList) {
            FilterCategoryView filterCategoryView = new FilterCategoryView(getContext(), this.usePillStyle);
            filterCategoryView.setFilterGroup(uVar);
            filterCategoryView.setSelectedFilters(getSelectedItemForGroup(uVar));
            setItemsToGroupView(uVar, filterCategoryView);
            if (uVar.getCategory().isMultipleSelectionAllowed()) {
                filterCategoryView.setSelectionMode(FilterCategoryView.e.MULTIPLE);
            } else {
                filterCategoryView.setSelectionMode(FilterCategoryView.e.SINGLE);
            }
            if (this.listExpandedFilters.contains(uVar.m1())) {
                filterCategoryView.setState(FilterCategoryView.f.EXPANDED);
            } else {
                filterCategoryView.setState(FilterCategoryView.f.COLLAPSED);
            }
            if (this.listUncollapsibleFilters.contains(uVar.m1())) {
                filterCategoryView.setState(FilterCategoryView.f.EXPANDED);
                filterCategoryView.D(false);
            }
            groupViewCreated(uVar, filterCategoryView);
            filterCategoryView.setListener(new a(filterCategoryView, uVar));
            arrayListI.add(filterCategoryView);
        }
        return arrayListI;
    }

    protected void dismissFilter() {
        this.filterActionsListener.onShouldDismissFilter();
    }

    protected abstract Collection<w> getAllSelectedItems();

    protected TextView getApplyTextView() {
        return this.applyTextView;
    }

    protected TextView getClearTextView() {
        return this.clearTextView;
    }

    protected Set<String> getExpandedFilters() {
        return new HashSet(this.listExpandedFilters);
    }

    public abstract T getFilter();

    /* JADX WARN: Multi-variable type inference failed */
    protected b getFilterActionsListener(Context context) {
        if (context instanceof b) {
            return (b) context;
        }
        throw new IllegalStateException("Context must implement FilterActionsListener.");
    }

    protected int getLayoutResourceId() {
        return h70.i.filter_fragment;
    }

    public Set<String> getListUncollapsibleFilters() {
        return this.listUncollapsibleFilters;
    }

    protected FilterCategoryView.c getOnFilterCategoryViewListener() {
        return null;
    }

    protected abstract Collection<w> getSelectedItemForGroup(u uVar);

    protected void groupViewCreated(u uVar, FilterCategoryView filterCategoryView) {
    }

    public void initAccessibility() {
        if (this.clearTextView != null) {
            com.disney.wdpro.facility.flex.b.r(getContext()).y(this.clearTextView);
        }
    }

    protected abstract boolean isSelectedFilterEmpty();

    public void onAttach(Context context) {
        super.onAttach(context);
        this.filterActionsListener = getFilterActionsListener(context);
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.listExpandedFilters = t2.g();
        this.listUncollapsibleFilters = t2.g();
        this.filterGroupList = n1.i();
        if (bundle != null) {
            this.listExpandedFilters = (HashSet) bundle.getSerializable(EXPANDED_FILTERS);
        }
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(getLayoutResourceId(), viewGroup, false);
        ((ViewGroup) viewInflate.findViewById(h70.g.filter_header)).setOnTouchListener(new View.OnTouchListener() { // from class: com.disney.wdpro.support.filter.p
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return t.T(view, motionEvent);
            }
        });
        TextView textView = (TextView) viewInflate.findViewById(h70.g.filter_apply);
        this.applyTextView = textView;
        com.disney.wdpro.facility.flex.b.g(textView, new com.disney.wdpro.support.accessibility.d(getContext()).m(com.disney.wdpro.commons.utils.m.a(getString(h70.l.accessibility_filter_action_done))).toString());
        this.applyTextView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.support.filter.q
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$onCreateView$1(view);
            }
        });
        this.titleScreenTextView = (TextView) viewInflate.findViewById(h70.g.filter_title);
        TextView textView2 = (TextView) viewInflate.findViewById(h70.g.filter_clear);
        this.clearTextView = textView2;
        com.disney.wdpro.facility.flex.b.g(textView2, new com.disney.wdpro.support.accessibility.d(getContext()).m(com.disney.wdpro.commons.utils.m.a(getString(h70.l.accessibility_filter_action_clear))).toString());
        this.clearTextView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.support.filter.r
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$onCreateView$2(view);
            }
        });
        this.filterGroupContainer = (LinearLayout) viewInflate.findViewById(h70.g.filter_group_container);
        this.scrollViewFilter = viewInflate.findViewById(h70.g.scroll_finder_filter);
        viewInflate.findViewById(h70.g.filter_footer).setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.support.filter.s
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$onCreateView$3(view);
            }
        });
        onFilterSelectionChanged();
        setFilterTitle(0);
        if (getArguments() != null && getArguments().containsKey(USE_PILL_STYLE_KEY)) {
            this.usePillStyle = getArguments().getBoolean(USE_PILL_STYLE_KEY);
        }
        return viewInflate;
    }

    public void onResume() {
        super.onResume();
        initAccessibility();
    }

    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putSerializable(EXPANDED_FILTERS, (HashSet) this.listExpandedFilters);
    }

    public void onViewCreated(View view, Bundle bundle) {
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, bundle);
        if (getArguments() == null || !getArguments().containsKey(FILTER_ITEMS)) {
            return;
        }
        populateFilterGroupList((List) getArguments().getSerializable(FILTER_ITEMS), null);
    }

    public void populateFilterGroupList(List<u> list, Integer num) {
        com.google.common.base.s.t(list, "Filter Group List should not be null.");
        this.filterGroupList.clear();
        this.filterGroupList.addAll(list);
        this.filterGroupContainer.removeAllViews();
        List<FilterCategoryView> listCreateFilterItems = createFilterItems();
        this.filterCategoryViews = listCreateFilterItems;
        for (FilterCategoryView filterCategoryView : listCreateFilterItems) {
            if (num != null && num.intValue() > 0) {
                filterCategoryView.setState(FilterCategoryView.f.COLLAPSED);
                filterCategoryView.setNotCollapsibleLines(num);
            }
            this.filterGroupContainer.addView(filterCategoryView);
        }
        onFilterSelectionChanged();
        updateFilterTitle();
    }

    public void resetFilterSelection() {
        this.clearingFilters = true;
        for (FilterCategoryView filterCategoryView : this.filterCategoryViews) {
            filterCategoryView.n();
            if (FilterCategoryView.f.EXPANDED == filterCategoryView.getState() && !this.listUncollapsibleFilters.contains(filterCategoryView.getFilterGroup().m1()) && this.collapseOnClear) {
                filterCategoryView.C(FilterCategoryView.f.COLLAPSED, true);
            }
        }
        if (this.collapseOnClear) {
            this.listExpandedFilters.clear();
        }
        this.filterGroupContainer.invalidate();
        clearSelectedFilters();
        this.clearingFilters = false;
    }

    protected void setClearFilterState(boolean z) {
        this.clearTextView.setEnabled(z);
    }

    protected void setCustomFilterTitle(String str) {
        this.titleScreenTextView.setText(str);
    }

    protected void setExpandedFilters(Set<String> set) {
        this.listExpandedFilters = set;
    }

    protected void setFilterTitle(int i) {
        if (i <= 0) {
            this.titleScreenTextView.setText(getString(h70.l.filter_title));
        } else {
            this.titleScreenTextView.setText(com.disney.wdpro.commons.utils.m.e(getResources().getString(h70.l.filter_title_with_counter), new Object[]{Integer.valueOf(i)}));
        }
    }

    protected abstract void setItemsToGroupView(u uVar, FilterCategoryView filterCategoryView);

    protected abstract void updateFilterItemSelection(u uVar, w wVar, boolean z);

    protected void updateFilterTitle() {
        if (getArguments() == null || !getArguments().containsKey(FILTER_TITLE)) {
            setFilterTitle(getAllSelectedItems().size());
        } else {
            setCustomFilterTitle(getArguments().getSerializable(FILTER_TITLE).toString());
        }
    }
}
