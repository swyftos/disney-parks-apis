package com.disney.cruise.disneycruise.viewmodels;

import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.Transformations;
import com.disney.cruise.disneycruise.DclApplication;
import com.disney.cruise.disneycruise.UserDataSession;
import com.disney.cruise.disneycruise.analytics.FinderAnalytics;
import com.disney.cruise.disneycruise.cache.FilterSession;
import com.disney.cruise.disneycruise.model.SelectedFilter;
import com.disney.cruise.disneycruise.repositories.FinderRepository;
import com.disney.wdpro.commons.utils.CollectionsUtils;
import com.disney.wdpro.support.filter.BasicFilterItem;
import com.disney.wdpro.support.filter.FilterItem;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.util.DateUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public class FinderFilterViewModel extends AndroidViewModel {
    private final MediatorLiveData<Integer> activitiesCountLiveData;
    private LiveData<List<FilterItem>> basicFilterItemListLiveData;
    private final LiveData<Boolean> clearCheckButtonLiveData;
    private final LiveData<Integer> filterCountLiveData;
    private List<String> filterTypes;
    private LiveData<List<SelectedFilter>> filtersLiveData;
    private final FinderAnalytics finderAnalytics;
    private FinderRepository finderRepository;
    private final MutableLiveData<Boolean> refreshTriggerLiveData;
    private List<FilterItem> savedFiltersSelectedList;
    private String selectedDay;

    public FinderFilterViewModel(Application application, FinderRepository finderRepository) {
        super(application);
        this.finderRepository = finderRepository;
        this.finderAnalytics = new FinderAnalytics(((DclApplication) application).getDclOnBoardCommonsComponent().provideDclOnBoardAnalyticsHelper());
        LiveData<List<FilterItem>> selectedFilters = FilterSession.getInstance().getSelectedFilters();
        this.savedFiltersSelectedList = new ArrayList(FilterSession.getInstance().getSelectedFiltersList());
        MutableLiveData<Boolean> mutableLiveData = new MutableLiveData<>();
        this.refreshTriggerLiveData = mutableLiveData;
        this.clearCheckButtonLiveData = Transformations.map(selectedFilters, new Function1() { // from class: com.disney.cruise.disneycruise.viewmodels.FinderFilterViewModel$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(!CollectionsUtils.isNullOrEmpty((List) obj));
            }
        });
        LiveData<List<SelectedFilter>> liveDataSwitchMap = Transformations.switchMap(mutableLiveData, new Function1() { // from class: com.disney.cruise.disneycruise.viewmodels.FinderFilterViewModel$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.f$0.lambda$new$1((Boolean) obj);
            }
        });
        this.filtersLiveData = liveDataSwitchMap;
        this.basicFilterItemListLiveData = Transformations.map(liveDataSwitchMap, new Function1() { // from class: com.disney.cruise.disneycruise.viewmodels.FinderFilterViewModel$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.f$0.getBasicFilterItemList((List) obj);
            }
        });
        MediatorLiveData<Integer> mediatorLiveData = new MediatorLiveData<>();
        this.activitiesCountLiveData = mediatorLiveData;
        mediatorLiveData.addSource(selectedFilters, new Observer() { // from class: com.disney.cruise.disneycruise.viewmodels.FinderFilterViewModel$$ExternalSyntheticLambda3
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f$0.setFilterIdsListValue((List) obj);
            }
        });
        mediatorLiveData.addSource(this.filtersLiveData, new Observer() { // from class: com.disney.cruise.disneycruise.viewmodels.FinderFilterViewModel$$ExternalSyntheticLambda4
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f$0.setActivityCountSource((List) obj);
            }
        });
        this.filterCountLiveData = Transformations.map(selectedFilters, new Function1() { // from class: com.disney.cruise.disneycruise.viewmodels.FinderFilterViewModel$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.f$0.getSelectedFilterCount((List) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ LiveData lambda$new$1(Boolean bool) {
        return getFilterListLiveData();
    }

    public LiveData<Integer> getFilterCountLiveData() {
        return this.filterCountLiveData;
    }

    public LiveData<Integer> getActivitiesCountLiveData() {
        return this.activitiesCountLiveData;
    }

    public LiveData<Boolean> getClearCheckButtonLiveData() {
        return this.clearCheckButtonLiveData;
    }

    public LiveData<List<FilterItem>> getBasicFilterItemListLiveData() {
        return this.basicFilterItemListLiveData;
    }

    public LiveData<List<FilterItem>> getSelectedFilters() {
        return FilterSession.getInstance().getSelectedFilters();
    }

    public List<FilterItem> getSavedFiltersSelectedList() {
        return this.savedFiltersSelectedList;
    }

    public void refresh(List<String> filterTypes) {
        this.selectedDay = DateUtils.formatLocalDate(UserDataSession.getInstance().getDaySelectDate());
        this.filterTypes = filterTypes;
        this.refreshTriggerLiveData.setValue(Boolean.TRUE);
    }

    public void onFilterSelected(FilterItem filterItem, boolean added) {
        if (added) {
            FilterSession.getInstance().addFilter(filterItem);
        } else {
            FilterSession.getInstance().removeFilter(filterItem);
        }
    }

    public void onClearFilterList() {
        FilterSession.getInstance().clearActiveFilters();
    }

    private LiveData<List<SelectedFilter>> getFilterListLiveData() {
        if (GuestData.getInstance().isAuthenticated()) {
            return this.finderRepository.getAuthenticatedFiltersBlocking();
        }
        return this.finderRepository.getNotAuthenticatedFiltersBlocking();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List<FilterItem> getBasicFilterItemList(List<SelectedFilter> selectedFilterList) {
        ArrayList arrayList = new ArrayList();
        for (SelectedFilter selectedFilter : selectedFilterList) {
            arrayList.add(new BasicFilterItem(selectedFilter.getId(), selectedFilter.getName(), false));
        }
        return arrayList;
    }

    private void getActivitiesCountLiveData(List<FilterItem> filterList) {
        final LiveData<Integer> activityScheduleListCountBlocking;
        ArrayList arrayList = new ArrayList();
        Iterator<FilterItem> it = filterList.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getId());
        }
        if (arrayList.contains("favorites;type=filter")) {
            FinderRepository finderRepository = this.finderRepository;
            List<String> list = this.filterTypes;
            String str = this.selectedDay;
            activityScheduleListCountBlocking = finderRepository.getActivityScheduleListCountWithFavoritesBlocking(arrayList, list, str, DateUtils.addTimeToLocalDate(str, TimeUnit.DAYS.toMillis(1L)));
        } else {
            FinderRepository finderRepository2 = this.finderRepository;
            List<String> list2 = this.filterTypes;
            String str2 = this.selectedDay;
            activityScheduleListCountBlocking = finderRepository2.getActivityScheduleListCountBlocking(arrayList, list2, str2, DateUtils.addTimeToLocalDate(str2, TimeUnit.DAYS.toMillis(1L)));
        }
        this.activitiesCountLiveData.addSource(activityScheduleListCountBlocking, new Observer() { // from class: com.disney.cruise.disneycruise.viewmodels.FinderFilterViewModel$$ExternalSyntheticLambda6
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f$0.lambda$getActivitiesCountLiveData$2(activityScheduleListCountBlocking, (Integer) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getActivitiesCountLiveData$2(LiveData liveData, Integer num) {
        this.activitiesCountLiveData.removeSource(liveData);
        this.activitiesCountLiveData.setValue(num);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Integer getSelectedFilterCount(List<FilterItem> filterList) {
        return Integer.valueOf(CollectionsUtils.isNullOrEmpty(filterList) ? 0 : filterList.size());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setFilterIdsListValue(List<FilterItem> filtersId) {
        if (CollectionsUtils.isNullOrEmpty(filtersId)) {
            getActivitiesCountLiveData(getFilterIdsList(this.filtersLiveData.getValue()));
        } else {
            getActivitiesCountLiveData(filtersId);
        }
    }

    private List<FilterItem> getFilterIdsList(List<SelectedFilter> selectedFilters) {
        ArrayList arrayList = new ArrayList();
        if (!CollectionsUtils.isNullOrEmpty(selectedFilters)) {
            for (SelectedFilter selectedFilter : selectedFilters) {
                arrayList.add(new BasicFilterItem(selectedFilter.getId(), selectedFilter.getName(), false));
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setActivityCountSource(List<SelectedFilter> selectedFilters) {
        if (CollectionsUtils.isNullOrEmpty(FilterSession.getInstance().getSelectedFilters().getValue())) {
            getActivitiesCountLiveData(getFilterIdsList(selectedFilters));
        }
    }

    public void trackFilterState() {
        this.finderAnalytics.trackFilterState();
    }

    public void trackClearFiltersAction() {
        this.finderAnalytics.trackFilterClearAction();
    }

    public void trackApplyButtonAction() {
        List<FilterItem> selectedFiltersList = FilterSession.getInstance().getSelectedFiltersList();
        ArrayList arrayList = new ArrayList();
        Iterator<FilterItem> it = selectedFiltersList.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getValue());
        }
        this.finderAnalytics.trackFilterApplyAction(this.activitiesCountLiveData.getValue(), arrayList);
    }
}
