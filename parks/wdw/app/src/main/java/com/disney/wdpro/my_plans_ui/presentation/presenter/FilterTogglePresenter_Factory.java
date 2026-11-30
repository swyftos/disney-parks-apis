package com.disney.wdpro.my_plans_ui.presentation.presenter;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.my_plans_ui.model.MyPlansFilterStorage;
import com.disney.wdpro.my_plans_ui.presentation.analytics.MyPlansAnalyticsManager;
import com.squareup.otto.Bus;
import jm0.j;

/* JADX INFO: loaded from: classes10.dex */
public final class FilterTogglePresenter_Factory implements jm0.e<FilterTogglePresenter> {
    private final j<MyPlansAnalyticsManager> analyticsManagerProvider;
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<Bus> busProvider;
    private final j<MyPlansFilterStorage> myPlansFilterStorageProvider;

    private FilterTogglePresenter_Factory(j<Bus> jVar, j<MyPlansFilterStorage> jVar2, j<AuthenticationManager> jVar3, j<MyPlansAnalyticsManager> jVar4) {
        this.busProvider = jVar;
        this.myPlansFilterStorageProvider = jVar2;
        this.authenticationManagerProvider = jVar3;
        this.analyticsManagerProvider = jVar4;
    }

    public static FilterTogglePresenter_Factory create(j<Bus> jVar, j<MyPlansFilterStorage> jVar2, j<AuthenticationManager> jVar3, j<MyPlansAnalyticsManager> jVar4) {
        return new FilterTogglePresenter_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static FilterTogglePresenter newInstance(Bus bus, MyPlansFilterStorage myPlansFilterStorage, AuthenticationManager authenticationManager, MyPlansAnalyticsManager myPlansAnalyticsManager) {
        return new FilterTogglePresenter(bus, myPlansFilterStorage, authenticationManager, myPlansAnalyticsManager);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public FilterTogglePresenter m272get() {
        return newInstance((Bus) this.busProvider.get(), (MyPlansFilterStorage) this.myPlansFilterStorageProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get(), (MyPlansAnalyticsManager) this.analyticsManagerProvider.get());
    }
}
