package com.disney.wdpro.my_plans_ui.presentation.presenter;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.facilityui.manager.n;
import com.disney.wdpro.friendsservices.business.AvatarApiClient;
import com.disney.wdpro.my_plans_ui.MyPlansConfiguration;
import com.disney.wdpro.my_plans_ui.manager.MyPlansManager;
import com.disney.wdpro.my_plans_ui.presentation.analytics.MyPlansAnalyticsManager;
import com.disney.wdpro.my_plans_ui.presentation.analytics.MyPlansNewRelicManager;
import com.disney.wdpro.my_plans_ui.presentation.view.EECDetailsView;
import com.squareup.otto.Bus;
import kotlinx.coroutines.l0;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class EECDetailsPresenter_Factory<V extends EECDetailsView> implements tk0.e<EECDetailsPresenter<V>> {
    private final j<MyPlansAnalyticsManager> analyticsManagerProvider;
    private final j<AvatarApiClient> avatarApiClientProvider;
    private final j<Bus> busProvider;
    private final j<n> facilityUIManagerProvider;
    private final j<l0> ioDispatcherProvider;
    private final j<l0> mainDispatcherProvider;
    private final j<MyPlansConfiguration> myPlansConfigurationProvider;
    private final j<MyPlansManager> myPlansManagerProvider;
    private final j<MyPlansNewRelicManager> newRelicManagerProvider;
    private final j<x> timeProvider;

    private EECDetailsPresenter_Factory(j<MyPlansConfiguration> jVar, j<MyPlansManager> jVar2, j<n> jVar3, j<MyPlansAnalyticsManager> jVar4, j<x> jVar5, j<MyPlansNewRelicManager> jVar6, j<AvatarApiClient> jVar7, j<l0> jVar8, j<l0> jVar9, j<Bus> jVar10) {
        this.myPlansConfigurationProvider = jVar;
        this.myPlansManagerProvider = jVar2;
        this.facilityUIManagerProvider = jVar3;
        this.analyticsManagerProvider = jVar4;
        this.timeProvider = jVar5;
        this.newRelicManagerProvider = jVar6;
        this.avatarApiClientProvider = jVar7;
        this.ioDispatcherProvider = jVar8;
        this.mainDispatcherProvider = jVar9;
        this.busProvider = jVar10;
    }

    public static <V extends EECDetailsView> EECDetailsPresenter_Factory<V> create(j<MyPlansConfiguration> jVar, j<MyPlansManager> jVar2, j<n> jVar3, j<MyPlansAnalyticsManager> jVar4, j<x> jVar5, j<MyPlansNewRelicManager> jVar6, j<AvatarApiClient> jVar7, j<l0> jVar8, j<l0> jVar9, j<Bus> jVar10) {
        return new EECDetailsPresenter_Factory<>(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10);
    }

    public static <V extends EECDetailsView> EECDetailsPresenter<V> newInstance(MyPlansConfiguration myPlansConfiguration, MyPlansManager myPlansManager, n nVar, MyPlansAnalyticsManager myPlansAnalyticsManager, x xVar, MyPlansNewRelicManager myPlansNewRelicManager, AvatarApiClient avatarApiClient, l0 l0Var, l0 l0Var2, Bus bus) {
        return new EECDetailsPresenter<>(myPlansConfiguration, myPlansManager, nVar, myPlansAnalyticsManager, xVar, myPlansNewRelicManager, avatarApiClient, l0Var, l0Var2, bus);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public EECDetailsPresenter<V> m271get() {
        return newInstance((MyPlansConfiguration) this.myPlansConfigurationProvider.get(), (MyPlansManager) this.myPlansManagerProvider.get(), (n) this.facilityUIManagerProvider.get(), (MyPlansAnalyticsManager) this.analyticsManagerProvider.get(), (x) this.timeProvider.get(), (MyPlansNewRelicManager) this.newRelicManagerProvider.get(), (AvatarApiClient) this.avatarApiClientProvider.get(), (l0) this.ioDispatcherProvider.get(), (l0) this.mainDispatcherProvider.get(), (Bus) this.busProvider.get());
    }
}
