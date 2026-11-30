package com.disney.wdpro.my_plans_ui.presentation.presenter;

import com.disney.wdpro.httpclient.authentication.f;
import com.disney.wdpro.my_plans_ui.model.MyPlansFilterStorage;
import com.disney.wdpro.my_plans_ui.presentation.analytics.MyPlansAnalyticsManager;
import com.disney.wdpro.my_plans_ui.presentation.view.FilterToggleView;
import com.disney.wdpro.profile_ui.mvp.BasePresenter;
import com.disney.wdpro.support.filter.u;
import com.disney.wdpro.support.filter.w;
import com.google.common.collect.m;
import com.squareup.otto.Bus;
import java.util.ArrayList;
import javax.inject.Inject;
import javax.inject.Singleton;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Singleton
public class FilterTogglePresenter extends BasePresenter<FilterToggleView> implements MyPlansFilterStorage.OnFiltersChangeObserver, MyPlansFilterStorage.OnFilterSelectedChangeObserver {
    public static final int STACK_LEVEL_LANDING = 1;
    private final MyPlansAnalyticsManager analyticsManager;
    private final f authenticationManager;
    private final MyPlansFilterStorage myPlansFilterStorage;

    @Inject
    public FilterTogglePresenter(Bus bus, MyPlansFilterStorage myPlansFilterStorage, f fVar, MyPlansAnalyticsManager myPlansAnalyticsManager) {
        super(bus);
        this.myPlansFilterStorage = myPlansFilterStorage;
        this.authenticationManager = fVar;
        this.analyticsManager = myPlansAnalyticsManager;
    }

    public void applyFilter(com.disney.wdpro.support.filter.a aVar) {
        this.myPlansFilterStorage.setSelectedFilterItems(aVar.a());
        this.analyticsManager.trackFiltersApplied(aVar);
        this.analyticsManager.trackFilterDismissed();
    }

    public void clearFilters() {
        this.myPlansFilterStorage.setSelectedFilterItems(null);
        this.analyticsManager.trackClearFilters();
    }

    public ArrayList<u> getFilterGroups() {
        return this.myPlansFilterStorage.getFilterGroups(this.authenticationManager.getUserSwid());
    }

    public m<u, w> getSelectedFilterItems() {
        return this.myPlansFilterStorage.getSelectedFilterItems(this.authenticationManager.getUserSwid());
    }

    public boolean isFilterApplied() {
        m<u, w> selectedFilterItems = this.myPlansFilterStorage.getSelectedFilterItems(this.authenticationManager.getUserSwid());
        return (selectedFilterItems == null || selectedFilterItems.isEmpty()) ? false : true;
    }

    public boolean isUserLoggedIn() {
        return this.authenticationManager.b() != null;
    }

    public void landingBackAction() {
        this.analyticsManager.trackBackAction(1);
    }

    @Override // com.disney.wdpro.my_plans_ui.model.MyPlansFilterStorage.OnFilterSelectedChangeObserver
    public void onFilterSelectedChange(m<u, w> mVar) {
        if (isViewAttached()) {
            ((FilterToggleView) ((BasePresenter) this).view).updateFilterButtonColor((mVar == null || mVar.isEmpty()) ? false : true);
        }
    }

    @Override // com.disney.wdpro.my_plans_ui.model.MyPlansFilterStorage.OnFiltersChangeObserver
    public void onFiltersChange(ArrayList<u> arrayList) {
        if (isViewAttached()) {
            ((FilterToggleView) ((BasePresenter) this).view).updateFilterView(!arrayList.isEmpty());
        }
    }

    public void register() {
        this.myPlansFilterStorage.addOnFiltersChangeObserver(this);
        this.myPlansFilterStorage.addOnFilterSelectedChangeObserver(this);
    }

    public void trackFilterDismissed() {
        this.analyticsManager.trackFilterDismissed();
    }

    public void trackFilterOpened() {
        this.analyticsManager.trackFilterOpened();
    }

    public void trackFiltersButtonClicked() {
        this.analyticsManager.trackFiltersButtonClicked();
    }

    public void unregister() {
        this.myPlansFilterStorage.removeOnFiltersChangeObserver(this);
        this.myPlansFilterStorage.removeOnFilterSelectedChangeObserver(this);
    }
}
