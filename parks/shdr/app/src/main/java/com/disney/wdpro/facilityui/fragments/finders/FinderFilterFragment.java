package com.disney.wdpro.facilityui.fragments.finders;

import android.app.Activity;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.disney.wdpro.commons.BaseFragment;
import com.disney.wdpro.facilityui.FacilityUIComponentProvider;
import com.disney.wdpro.facilityui.R;
import com.disney.wdpro.facilityui.manager.FacilityUIManager;
import com.disney.wdpro.facilityui.model.FacetCategory;
import com.disney.wdpro.facilityui.model.FacilityFilter;
import com.disney.wdpro.facilityui.model.finderfilter.FinderFacetItem;
import com.disney.wdpro.facilityui.model.finderfilter.FinderFilterCategoryWrapper;
import com.disney.wdpro.facilityui.model.finderfilter.LocationFilterItem;
import com.disney.wdpro.facilityui.model.finderfilter.LocationFinderFacetItem;
import com.disney.wdpro.facilityui.views.FilterCategoryView;
import com.disney.wdpro.profile_ui.utils.Constants;
import com.disney.wdpro.support.util.AccessibilityUtil;
import com.google.common.collect.ArrayListMultimap;
import com.google.common.collect.ImmutableMultimap;
import com.google.common.collect.LinkedListMultimap;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.collect.Multimap;
import com.google.common.collect.Sets;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.squareup.otto.Subscribe;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.inject.Inject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
public class FinderFilterFragment extends BaseFragment {
    public static final String ANALYTICS_NO_FILTER_APPLIED = "NoFilterApplied";
    private static final String EXPANDED_FILTERS = "expandedFilters";
    private static final String FACILITY_TYPE_ARGS = "facilityTypeArgs";
    private static final String LOCATION_FILTERS = "locationFilters";
    private static final String LOCATION_FILTER_ARGS = "locationFilterArgs";
    private static final String PARK_HOURS_LOCATION_ARGS = "parkHoursLocation";
    private static final String PRE_SELECTED_LOCATIONS_ARGS = "preSelectedLocationsArgs";
    private static final String SELECTED_FACETS = "savedSelectedFacets";
    private static final String SELECTED_FACILITY_TYPE = "selectedFacilityType";
    private static final String SELECTED_LOCATIONS = "selectedLocations";
    private String dummyType;

    @Inject
    protected FacilityUIManager facilityUIManager;
    private FilterActionsListener filterActionsListener;
    private List<FilterCategoryView> filterCategoryViews;
    private ImageView filterClose;
    private Button filterComplete;
    private LinearLayout filterGroupContainer;
    private List<FilterGroup> filterGroupList;
    private FilterGroup heightFilterGroup;
    private ArrayList<LocationFilterItem> locationFilterItems;
    private boolean parkHoursLocation;
    private ScrollView scrollViewFilter;
    private TextView titleScreen;
    private boolean isClearingFilters = false;
    private Set<String> listExpandedFilters = Sets.newHashSet();
    private boolean isItemStatusChanged = true;
    private boolean adjustCount = false;
    private List<FinderFacetItem> selectedLocations = Lists.newArrayList();
    private HashMap<String, Multimap<FacetCategory.FacetCategoryTypes, FinderFacetItem>> selectedFacilityFacets = Maps.newHashMap();
    private HashMap<String, Multimap<FacetCategory.FacetCategoryTypes, FinderFacetItem>> liveSelectFacilityFacets = Maps.newHashMap();

    public interface FilterActionsListener {
        void onApplyFilter(FacilityFilter facilityFilter, List<FinderFacetItem> list, HashMap<String, Multimap<FacetCategory.FacetCategoryTypes, FinderFacetItem>> map);

        void onApplyLiveFilter(FacilityFilter facilityFilter, HashMap<String, Multimap<FacetCategory.FacetCategoryTypes, FinderFacetItem>> map, boolean z);

        void onClearFilter();

        void onShouldDismissFilter();
    }

    public class FilterGroup {
        private FinderFilterCategoryWrapper categoryWrapper;
        private List<FinderFacetItem> filterValues;

        FilterGroup(FinderFilterCategoryWrapper finderFilterCategoryWrapper, List<FinderFacetItem> list) {
            this.categoryWrapper = finderFilterCategoryWrapper;
            this.filterValues = list;
        }

        public FinderFilterCategoryWrapper getCategoryWrapper() {
            return this.categoryWrapper;
        }

        public List<FinderFacetItem> getFilterValues() {
            return this.filterValues;
        }

        public void setCategoryWrapper(FinderFilterCategoryWrapper finderFilterCategoryWrapper) {
            this.categoryWrapper = finderFilterCategoryWrapper;
        }

        public void setFilterValues(List<FinderFacetItem> list) {
            this.filterValues = list;
        }
    }

    /* JADX INFO: renamed from: $r8$lambda$IGqQRKi3-cyR3ifEBSK_IBmPoiI, reason: not valid java name */
    public static /* synthetic */ void m2101$r8$lambda$IGqQRKi3cyR3ifEBSK_IBmPoiI(FinderFilterFragment finderFilterFragment, View view) {
        finderFilterFragment.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        finderFilterFragment.setSelectedLocations();
        FilterActionsListener filterActionsListener = finderFilterFragment.filterActionsListener;
        if (filterActionsListener != null) {
            filterActionsListener.onApplyFilter(finderFilterFragment.getFilter(), finderFilterFragment.selectedLocations, finderFilterFragment.selectedFacilityFacets);
        }
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    public static /* synthetic */ void $r8$lambda$eB_e0vaeB8yuvJk0vHNXgY4x3cU(FinderFilterFragment finderFilterFragment, View view) {
        finderFilterFragment.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        finderFilterFragment.resetFilterSelection();
        FilterActionsListener filterActionsListener = finderFilterFragment.filterActionsListener;
        if (filterActionsListener != null) {
            filterActionsListener.onClearFilter();
        }
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    public static /* synthetic */ void $r8$lambda$hnpKz4V_LYl8xII0Pmc3xJFMaLA(FinderFilterFragment finderFilterFragment, View view) {
        finderFilterFragment.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        FilterActionsListener filterActionsListener = finderFilterFragment.filterActionsListener;
        if (filterActionsListener != null) {
            filterActionsListener.onShouldDismissFilter();
        }
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    private List<FilterCategoryView> createFilterItems(List<FilterGroup> list) {
        Multimap<FacetCategory.FacetCategoryTypes, FinderFacetItem> multimap = this.selectedFacilityFacets.get(this.dummyType);
        ArrayList arrayListNewArrayList = Lists.newArrayList();
        for (final FilterGroup filterGroup : list) {
            FilterCategoryView filterCategoryView = new FilterCategoryView(getContext());
            filterCategoryView.setFilterGroup(filterGroup);
            if (multimap != null && multimap.containsKey(filterGroup.getCategoryWrapper().getFacetCategoryType())) {
                filterCategoryView.setSelectedFilters(Lists.newArrayList(multimap.get(filterGroup.getCategoryWrapper().getFacetCategoryType())));
            }
            if (filterGroup.getCategoryWrapper().getFacetCategoryType() == FacetCategory.FacetCategoryTypes.LOCATION) {
                filterCategoryView.setItemsByGroup(createLocationSubgroups(filterGroup.filterValues));
            } else {
                filterCategoryView.setItems(filterGroup.filterValues);
            }
            if (filterGroup.getCategoryWrapper().getFacetCategoryType().isMultipleSelectionAllowed()) {
                filterCategoryView.setSelectionMode(FilterCategoryView.SelectionMode.MULTIPLE);
            } else {
                filterCategoryView.setSelectionMode(FilterCategoryView.SelectionMode.SINGLE);
            }
            if (this.listExpandedFilters.contains(filterGroup.getCategoryWrapper().getCategoryLegend())) {
                filterCategoryView.setState(FilterCategoryView.ViewState.EXPANDED);
            } else {
                filterCategoryView.setState(FilterCategoryView.ViewState.COLLAPSED);
            }
            filterCategoryView.setListener(new FilterCategoryView.FilterCategoryViewListener() { // from class: com.disney.wdpro.facilityui.fragments.finders.FinderFilterFragment.2
                @Override // com.disney.wdpro.facilityui.views.FilterCategoryView.FilterCategoryViewListener
                public void onChangeState(FilterCategoryView.ViewState viewState) {
                    if (FilterCategoryView.ViewState.NOT_EXPANDABLE != viewState) {
                        if (FilterCategoryView.ViewState.EXPANDED == viewState) {
                            FinderFilterFragment.this.listExpandedFilters.add(filterGroup.getCategoryWrapper().getCategoryLegend());
                        } else {
                            FinderFilterFragment.this.listExpandedFilters.remove(filterGroup.getCategoryWrapper().getCategoryLegend());
                        }
                    }
                }

                @Override // com.disney.wdpro.facilityui.views.FilterCategoryView.FilterCategoryViewListener
                public void onItemChecked(FinderFacetItem finderFacetItem, boolean z, CompoundButton compoundButton) {
                    Collection collection = ((Multimap) FinderFilterFragment.this.selectedFacilityFacets.get(FinderFilterFragment.this.dummyType)).get(filterGroup.getCategoryWrapper().getFacetCategoryType());
                    if (z) {
                        compoundButton.setTextAppearance(R.style.filterSelect);
                        collection.add(finderFacetItem);
                    } else {
                        compoundButton.setTextAppearance(R.style.filterNormal);
                        collection.remove(finderFacetItem);
                    }
                    if (!FinderFilterFragment.this.isClearingFilters && FinderFilterFragment.this.filterActionsListener != null && FinderFilterFragment.this.isItemStatusChanged) {
                        FinderFilterFragment.this.isItemStatusChanged = false;
                        FinderFilterFragment.this.adjustCount = true;
                        FinderFilterFragment.this.filterActionsListener.onApplyLiveFilter(FinderFilterFragment.this.getFilter(), FinderFilterFragment.this.liveSelectFacilityFacets, false);
                    }
                    FinderFilterFragment finderFilterFragment = FinderFilterFragment.this;
                    finderFilterFragment.setFilterTitle(((Multimap) finderFilterFragment.selectedFacilityFacets.get(FinderFilterFragment.this.dummyType)).values().size());
                }
            });
            arrayListNewArrayList.add(filterCategoryView);
        }
        return arrayListNewArrayList;
    }

    private Map<String, List<FinderFacetItem>> createLocationSubgroups(List<FinderFacetItem> list) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(getString(LocationFilterItem.NO_GROUPING), Lists.newArrayList());
        for (FinderFacetItem finderFacetItem : list) {
            String string = getString(((LocationFinderFacetItem) finderFacetItem).getLocationFinderItem().getSubCategory());
            if (!linkedHashMap.containsKey(string)) {
                linkedHashMap.put(string, Lists.newArrayList());
            }
            ((List) linkedHashMap.get(string)).add(finderFacetItem);
        }
        return linkedHashMap;
    }

    private void initViewAccessibility() {
        AccessibilityUtil.setAccessibilityDelegate(this.filterClose, getString(R.string.accessibility_finder_list_filter_close_content_description), Button.class.getName());
    }

    public static FinderFilterFragment newInstance(String str, ArrayList<FinderFacetItem> arrayList, HashMap<String, Multimap<FacetCategory.FacetCategoryTypes, FinderFacetItem>> map, List<LocationFilterItem> list) {
        Bundle bundle = new Bundle();
        bundle.putSerializable(FACILITY_TYPE_ARGS, str);
        bundle.putSerializable(PRE_SELECTED_LOCATIONS_ARGS, arrayList);
        bundle.putSerializable(SELECTED_FACETS, map);
        bundle.putSerializable(LOCATION_FILTER_ARGS, Lists.newArrayList(list));
        FinderFilterFragment finderFilterFragment = new FinderFilterFragment();
        finderFilterFragment.setArguments(bundle);
        return finderFilterFragment;
    }

    public static FinderFilterFragment newInstance(String str, ArrayList<FinderFacetItem> arrayList, List<LocationFilterItem> list) {
        Bundle bundle = new Bundle();
        bundle.putSerializable(FACILITY_TYPE_ARGS, str);
        bundle.putSerializable(PRE_SELECTED_LOCATIONS_ARGS, arrayList);
        bundle.putSerializable(LOCATION_FILTER_ARGS, Lists.newArrayList(list));
        FinderFilterFragment finderFilterFragment = new FinderFilterFragment();
        finderFilterFragment.setArguments(bundle);
        return finderFilterFragment;
    }

    public static FinderFilterFragment newInstance(String str, HashMap<String, Multimap<FacetCategory.FacetCategoryTypes, FinderFacetItem>> map, List<LocationFilterItem> list) {
        Bundle bundle = new Bundle();
        bundle.putSerializable(FACILITY_TYPE_ARGS, str);
        bundle.putSerializable(SELECTED_FACETS, map);
        bundle.putSerializable(LOCATION_FILTER_ARGS, Lists.newArrayList(list));
        FinderFilterFragment finderFilterFragment = new FinderFilterFragment();
        finderFilterFragment.setArguments(bundle);
        return finderFilterFragment;
    }

    public static FinderFilterFragment newInstance(String str, List<LocationFilterItem> list) {
        return newInstance(str, list, false);
    }

    public static FinderFilterFragment newInstance(String str, List<LocationFilterItem> list, boolean z) {
        Bundle bundle = new Bundle();
        bundle.putSerializable(FACILITY_TYPE_ARGS, str);
        bundle.putSerializable(LOCATION_FILTER_ARGS, Lists.newArrayList(list));
        bundle.putSerializable(PARK_HOURS_LOCATION_ARGS, Boolean.valueOf(z));
        FinderFilterFragment finderFilterFragment = new FinderFilterFragment();
        finderFilterFragment.setArguments(bundle);
        return finderFilterFragment;
    }

    public static FinderFilterFragment newInstance(List<LocationFilterItem> list, boolean z) {
        return newInstance((String) null, list, z);
    }

    private void setCurrentResultNum() {
        if (this.filterActionsListener != null) {
            if (this.selectedLocations.isEmpty() && this.selectedFacilityFacets.isEmpty()) {
                return;
            }
            this.filterActionsListener.onApplyLiveFilter(getFilter(), this.liveSelectFacilityFacets, true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setFilterTitle(int i) {
        if (i <= 0) {
            this.titleScreen.setText(getString(R.string.finder_filter_title));
        } else {
            this.titleScreen.setText(getString(R.string.finder_filter_title_with_counter, Integer.valueOf(i)));
        }
    }

    @Override // com.disney.wdpro.commons.BaseFragment
    public String getAnalyticsPageName() {
        return "ignore";
    }

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public /* bridge */ /* synthetic */ CreationExtras getDefaultViewModelCreationExtras() {
        return super.getDefaultViewModelCreationExtras();
    }

    public FacilityFilter getFilter() {
        FilterGroup filterGroup;
        Multimap<FacetCategory.FacetCategoryTypes, FinderFacetItem> filterData = getFilterData();
        List<FilterGroup> list = this.filterGroupList;
        if ((list == null || list.isEmpty()) && filterData.containsKey(FacetCategory.FacetCategoryTypes.HEIGHT) && (filterGroup = this.heightFilterGroup) != null) {
            this.filterGroupList = Lists.newArrayList(filterGroup);
        }
        FilterFacets filterFacets = new FilterFacets(filterData, this.filterGroupList);
        return new FacilityFilter.Builder(requireContext()).inLocations(filterFacets.getLocationIds()).withFacets(filterFacets.getFilterFacets()).withLocationNames(filterFacets.getLocationNames()).build();
    }

    public Multimap<FacetCategory.FacetCategoryTypes, FinderFacetItem> getFilterData() {
        return this.selectedFacilityFacets.get(this.dummyType) == null ? ImmutableMultimap.of() : ImmutableMultimap.copyOf(this.selectedFacilityFacets.get(this.dummyType));
    }

    public String getFilterList() {
        StringBuilder sb = new StringBuilder();
        Multimap<FacetCategory.FacetCategoryTypes, FinderFacetItem> filterData = getFilterData();
        boolean z = true;
        for (FacetCategory.FacetCategoryTypes facetCategoryTypes : filterData.keySet()) {
            for (FinderFacetItem finderFacetItem : filterData.get(facetCategoryTypes)) {
                String id = finderFacetItem.getId();
                if (id.contains(Constants.SEMICOLON_STRING)) {
                    id = finderFacetItem.getId().split(Constants.SEMICOLON_STRING)[0];
                }
                if (!z) {
                    sb.append(", ");
                }
                sb.append(facetCategoryTypes.name());
                sb.append(":");
                sb.append(id);
                z = false;
            }
        }
        return sb.length() == 0 ? ANALYTICS_NO_FILTER_APPLIED : sb.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        if (activity instanceof FilterActionsListener) {
            this.filterActionsListener = (FilterActionsListener) activity;
        }
    }

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ((FacilityUIComponentProvider) getActivity().getApplication()).getFacilityUiComponent().inject(this);
        if (getArguments() != null) {
            if (getArguments().containsKey(LOCATION_FILTER_ARGS)) {
                this.locationFilterItems = (ArrayList) getArguments().getSerializable(LOCATION_FILTER_ARGS);
            }
            if (getArguments().containsKey(PARK_HOURS_LOCATION_ARGS)) {
                this.parkHoursLocation = getArguments().getBoolean(PARK_HOURS_LOCATION_ARGS);
            }
            if (getArguments().containsKey(PRE_SELECTED_LOCATIONS_ARGS)) {
                this.selectedLocations = (List) getArguments().getSerializable(PRE_SELECTED_LOCATIONS_ARGS);
            }
            if (getArguments().containsKey(SELECTED_FACETS)) {
                this.selectedFacilityFacets = (HashMap) getArguments().getSerializable(SELECTED_FACETS);
            }
            if (getArguments().containsKey(FACILITY_TYPE_ARGS)) {
                setDummyType((String) getArguments().getSerializable(FACILITY_TYPE_ARGS));
            }
        }
        this.filterGroupList = Lists.newArrayList();
        if (bundle != null) {
            this.dummyType = (String) bundle.getSerializable(SELECTED_FACILITY_TYPE);
            this.selectedFacilityFacets = (HashMap) bundle.getSerializable(SELECTED_FACETS);
            this.selectedLocations = (List) bundle.getSerializable(SELECTED_LOCATIONS);
            this.listExpandedFilters = (HashSet) bundle.getSerializable(EXPANDED_FILTERS);
            this.locationFilterItems = (ArrayList) bundle.getSerializable(LOCATION_FILTERS);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, viewGroup);
        View viewInflate = layoutInflater.inflate(R.layout.fragment_finder_filter, viewGroup, false);
        ((ViewGroup) viewInflate.findViewById(R.id.filter_header)).setOnTouchListener(new View.OnTouchListener() { // from class: com.disney.wdpro.facilityui.fragments.finders.FinderFilterFragment.1
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                return true;
            }
        });
        ImageView imageView = (ImageView) viewInflate.findViewById(R.id.filter_close);
        this.filterClose = imageView;
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.facilityui.fragments.finders.FinderFilterFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FinderFilterFragment.$r8$lambda$hnpKz4V_LYl8xII0Pmc3xJFMaLA(this.f$0, view);
            }
        });
        this.filterComplete = (Button) viewInflate.findViewById(R.id.filter_complete);
        Button button = (Button) viewInflate.findViewById(R.id.filter_reset);
        this.filterComplete.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.facilityui.fragments.finders.FinderFilterFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FinderFilterFragment.m2101$r8$lambda$IGqQRKi3cyR3ifEBSK_IBmPoiI(this.f$0, view);
            }
        });
        button.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.facilityui.fragments.finders.FinderFilterFragment$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FinderFilterFragment.$r8$lambda$eB_e0vaeB8yuvJk0vHNXgY4x3cU(this.f$0, view);
            }
        });
        this.titleScreen = (TextView) viewInflate.findViewById(R.id.filter_title);
        this.filterGroupContainer = (LinearLayout) viewInflate.findViewById(R.id.filter_group_container);
        setFilterTitle(0);
        setCurrentResultNum();
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Subscribe
    public void onFilterFacetsQueried(FacilityUIManager.FilterFacetsQueryEvent filterFacetsQueryEvent) {
        if (filterFacetsQueryEvent.isSuccess()) {
            LinkedListMultimap<FinderFilterCategoryWrapper, FinderFacetItem> payload = filterFacetsQueryEvent.getPayload();
            this.filterGroupList.clear();
            for (FinderFilterCategoryWrapper finderFilterCategoryWrapper : payload.keySet()) {
                FilterGroup filterGroup = new FilterGroup(finderFilterCategoryWrapper, payload.get(finderFilterCategoryWrapper));
                this.filterGroupList.add(filterGroup);
                if (finderFilterCategoryWrapper.getFacetCategoryType() == FacetCategory.FacetCategoryTypes.HEIGHT) {
                    this.heightFilterGroup = filterGroup;
                }
            }
            this.filterGroupContainer.removeAllViews();
            List<FilterCategoryView> listCreateFilterItems = createFilterItems(this.filterGroupList);
            this.filterCategoryViews = listCreateFilterItems;
            Iterator<FilterCategoryView> it = listCreateFilterItems.iterator();
            while (it.hasNext()) {
                this.filterGroupContainer.addView(it.next());
            }
            if (this.selectedFacilityFacets.containsKey(this.dummyType)) {
                setFilterTitle(this.selectedFacilityFacets.get(this.dummyType).values().size());
            }
        }
    }

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
        if (z || !this.filterGroupList.isEmpty()) {
            return;
        }
        this.facilityUIManager.lookupFilterFacets(this.dummyType, this.locationFilterItems);
    }

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        if (this.filterGroupList.isEmpty()) {
            this.facilityUIManager.lookupFilterFacets(this.dummyType, this.locationFilterItems);
        }
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putSerializable(SELECTED_FACETS, this.selectedFacilityFacets);
        bundle.putSerializable(SELECTED_LOCATIONS, Lists.newArrayList(getFilterData().get(FacetCategory.FacetCategoryTypes.LOCATION)));
        bundle.putSerializable(SELECTED_FACILITY_TYPE, this.dummyType);
        bundle.putSerializable(EXPANDED_FILTERS, (HashSet) this.listExpandedFilters);
        bundle.putSerializable(LOCATION_FILTERS, this.locationFilterItems);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        initViewAccessibility();
    }

    public void resetFilterSelection() {
        this.isClearingFilters = true;
        for (FilterCategoryView filterCategoryView : this.filterCategoryViews) {
            filterCategoryView.clearSelection();
            if (FilterCategoryView.ViewState.EXPANDED == filterCategoryView.getState()) {
                filterCategoryView.setState(FilterCategoryView.ViewState.COLLAPSED, true);
            }
        }
        this.listExpandedFilters.clear();
        this.filterGroupContainer.invalidate();
        Iterator<String> it = this.selectedFacilityFacets.keySet().iterator();
        while (it.hasNext()) {
            this.selectedFacilityFacets.get(it.next()).clear();
        }
        this.isClearingFilters = false;
    }

    public void setDummyType(String str) {
        List<FilterGroup> list;
        if (this.dummyType != str && (list = this.filterGroupList) != null) {
            list.clear();
        }
        if (this.selectedFacilityFacets.get(str) == null) {
            this.selectedFacilityFacets.put(str, ArrayListMultimap.create());
        }
        Multimap<FacetCategory.FacetCategoryTypes, FinderFacetItem> multimap = this.selectedFacilityFacets.get(str);
        FacetCategory.FacetCategoryTypes facetCategoryTypes = FacetCategory.FacetCategoryTypes.LOCATION;
        multimap.removeAll(facetCategoryTypes);
        this.selectedFacilityFacets.get(str).putAll(facetCategoryTypes, this.selectedLocations);
        HashMap<String, Multimap<FacetCategory.FacetCategoryTypes, FinderFacetItem>> mapNewHashMap = Maps.newHashMap();
        for (String str2 : this.selectedFacilityFacets.keySet()) {
            ArrayListMultimap arrayListMultimapCreate = ArrayListMultimap.create();
            if (this.selectedFacilityFacets.get(str2) != null) {
                arrayListMultimapCreate.putAll(this.selectedFacilityFacets.get(str2));
                mapNewHashMap.put(str2, arrayListMultimapCreate);
            }
        }
        this.liveSelectFacilityFacets = mapNewHashMap;
        this.dummyType = str;
    }

    public void setFilterActionsListener(FilterActionsListener filterActionsListener) {
        this.filterActionsListener = filterActionsListener;
    }

    public void setFilterResultNum(int i) {
        if (getFilter().isEmpty()) {
            this.filterComplete.setText(getString(R.string.finder_filter_complete));
        } else if (this.isItemStatusChanged) {
            this.filterComplete.setText(getString(R.string.finder_filter_complete_with_count, Integer.valueOf(i)));
        }
        this.isItemStatusChanged = true;
        if (this.adjustCount) {
            this.adjustCount = false;
            this.filterActionsListener.onApplyLiveFilter(getFilter(), this.liveSelectFacilityFacets, false);
        }
    }

    public void setSelectedLocations() {
        Multimap<FacetCategory.FacetCategoryTypes, FinderFacetItem> filterData = getFilterData();
        FacetCategory.FacetCategoryTypes facetCategoryTypes = FacetCategory.FacetCategoryTypes.LOCATION;
        if (filterData.containsKey(facetCategoryTypes)) {
            this.selectedLocations = Lists.newArrayList(filterData.get(facetCategoryTypes));
        } else {
            this.selectedLocations.clear();
        }
    }
}
