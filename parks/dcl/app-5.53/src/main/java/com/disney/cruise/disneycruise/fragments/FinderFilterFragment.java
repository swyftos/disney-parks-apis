package com.disney.cruise.disneycruise.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.disney.cruise.disneycruise.R$id;
import com.disney.cruise.disneycruise.R$layout;
import com.disney.cruise.disneycruise.R$plurals;
import com.disney.cruise.disneycruise.cache.FilterSession;
import com.disney.cruise.disneycruise.repositories.FinderRepository;
import com.disney.cruise.disneycruise.viewmodels.FinderFilterViewModel;
import com.disney.cruise.disneycruise.viewmodels.FinderFilterViewModelFactory;
import com.disney.wdpro.commons.utils.CollectionsUtils;
import com.disney.wdpro.support.filter.BasicFilterGroup;
import com.disney.wdpro.support.filter.FilterCategoryView;
import com.disney.wdpro.support.filter.FilterItem;
import com.disney.wdpro.support.views.ExpandableFlowLayout;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class FinderFilterFragment extends RefreshableFragment {
    private Button applyButton;
    private FilterCategoryView filterCategoryView;
    private FrameLayout filtersContainer;
    private FinderFilterViewModel finderFilterViewModel;
    private FinderFilterFragmentListener listener;
    private TextView resultsCount;

    public interface FinderFilterFragmentListener {
        void changeFilterLabel(Integer filterSelectedCount);

        void setStateClearButton(boolean state);
    }

    public static FinderFilterFragment newInstance(Bundle bundle) {
        FinderFilterFragment finderFilterFragment = new FinderFilterFragment();
        finderFilterFragment.setArguments(bundle);
        return finderFilterFragment;
    }

    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ArrayList<String> stringArrayList = getArguments().getStringArrayList("finderTabTypes");
        FinderFilterViewModel finderFilterViewModel = ViewModelProviders.of(this, new FinderFilterViewModelFactory(getActivity().getApplication(), new FinderRepository(Dispatchers.getIO()))).get(FinderFilterViewModel.class);
        this.finderFilterViewModel = finderFilterViewModel;
        finderFilterViewModel.refresh(stringArrayList);
        this.finderFilterViewModel.getBasicFilterItemListLiveData().observe(this, new Observer() { // from class: com.disney.cruise.disneycruise.fragments.FinderFilterFragment$$ExternalSyntheticLambda1
            public final void onChanged(Object obj) {
                this.f$0.filterCategoryViewSetup((List) obj);
            }
        });
        this.finderFilterViewModel.getClearCheckButtonLiveData().observe(this, new Observer() { // from class: com.disney.cruise.disneycruise.fragments.FinderFilterFragment$$ExternalSyntheticLambda2
            public final void onChanged(Object obj) {
                this.f$0.onClearButtonStateChanged(((Boolean) obj).booleanValue());
            }
        });
        this.finderFilterViewModel.getFilterCountLiveData().observe(this, new Observer() { // from class: com.disney.cruise.disneycruise.fragments.FinderFilterFragment$$ExternalSyntheticLambda3
            public final void onChanged(Object obj) {
                this.f$0.onFilterSelectedCountChanged((Integer) obj);
            }
        });
        this.finderFilterViewModel.getActivitiesCountLiveData().observe(this, new Observer() { // from class: com.disney.cruise.disneycruise.fragments.FinderFilterFragment$$ExternalSyntheticLambda4
            public final void onChanged(Object obj) {
                this.f$0.onActivitiesCountChanged((Integer) obj);
            }
        });
        this.finderFilterViewModel.getSelectedFilters().observe(this, new Observer() { // from class: com.disney.cruise.disneycruise.fragments.FinderFilterFragment$$ExternalSyntheticLambda5
            public final void onChanged(Object obj) {
                this.f$0.onSelectedFiltersChanged((List) obj);
            }
        });
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        return inflater.inflate(R$layout.fragment_refact_finder_filter, container, false);
    }

    public void onViewCreated(View view, Bundle savedInstanceState) {
        super/*com.go.disney.disneycruise.app.DclFragment*/.onViewCreated(view, savedInstanceState);
        this.applyButton = (Button) view.findViewById(R$id.apply_button);
        this.resultsCount = (TextView) view.findViewById(R$id.results);
        this.filtersContainer = (FrameLayout) view.findViewById(R$id.filter_container);
        FilterCategoryView filterCategoryView = new FilterCategoryView(getContext());
        this.filterCategoryView = filterCategoryView;
        filterCategoryView.setListener(new FilterCategoryView.FilterCategoryViewListener() { // from class: com.disney.cruise.disneycruise.fragments.FinderFilterFragment.1
            @Override // com.disney.wdpro.support.filter.FilterCategoryView.FilterCategoryViewListener
            public void onChangeState(FilterCategoryView.ViewState state) {
            }

            @Override // com.disney.wdpro.support.filter.FilterCategoryView.FilterCategoryViewListener
            public void onItemChecked(FilterItem filterItem, boolean isChecked) {
                FinderFilterFragment.this.finderFilterViewModel.onFilterSelected(filterItem, isChecked);
            }
        });
        this.applyButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.cruise.disneycruise.fragments.FinderFilterFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f$0.lambda$onViewCreated$0(view2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onViewCreated$0(View view) {
        onApplyButtonClicked();
    }

    protected void trackState() {
        this.finderFilterViewModel.trackFilterState();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void filterCategoryViewSetup(List<FilterItem> filterItemList) {
        this.filterCategoryView.setFilterGroup(new BasicFilterGroup("", null, filterItemList));
        this.filterCategoryView.setItems(filterItemList);
        ((ExpandableFlowLayout) this.filterCategoryView.findViewById(com.disney.wdpro.support.R$id.options_layout)).setExpanded(true);
        this.filterCategoryView.showToggleButton(false);
        ((TextView) this.filterCategoryView.findViewById(com.disney.wdpro.support.R$id.group_header)).setVisibility(8);
        this.filtersContainer.removeAllViews();
        this.filtersContainer.addView(this.filterCategoryView);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onSelectedFiltersChanged(final List<FilterItem> selectedFilterList) {
        if (CollectionsUtils.isNullOrEmpty(selectedFilterList)) {
            return;
        }
        this.filterCategoryView.setSelectedFilters(selectedFilterList);
    }

    public void onClearButtonClicked() {
        this.filterCategoryView.clearSelection();
        this.finderFilterViewModel.onClearFilterList();
        this.finderFilterViewModel.trackClearFiltersAction();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onClearButtonStateChanged(boolean state) {
        this.listener.setStateClearButton(state);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onFilterSelectedCountChanged(final Integer filterSelectedCount) {
        this.listener.changeFilterLabel(filterSelectedCount);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onActivitiesCountChanged(Integer count) {
        if (count != null) {
            this.resultsCount.setText(getResources().getQuantityString(R$plurals.filter_title_with_counter_plural, count.intValue(), count));
        }
    }

    private void onApplyButtonClicked() {
        this.finderFilterViewModel.trackApplyButtonAction();
        getActivity().setResult(-1);
        getActivity().finish();
    }

    @Override // com.disney.cruise.disneycruise.fragments.RefreshableFragment
    protected void onDataRefresh() {
        super.onDataRefresh();
        FilterSession.getInstance().clearActiveFilters();
        getActivity().finish();
    }

    public void setListener(FinderFilterFragmentListener listener) {
        this.listener = listener;
    }

    public void onDismissFilterSelection() {
        this.finderFilterViewModel.onClearFilterList();
        Iterator<FilterItem> it = this.finderFilterViewModel.getSavedFiltersSelectedList().iterator();
        while (it.hasNext()) {
            this.finderFilterViewModel.onFilterSelected(it.next(), true);
        }
    }
}
