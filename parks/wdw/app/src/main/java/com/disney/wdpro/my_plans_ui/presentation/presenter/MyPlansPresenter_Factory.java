package com.disney.wdpro.my_plans_ui.presentation.presenter;

import com.disney.wdpro.httpclient.authentication.AuthEnvironment;
import com.disney.wdpro.my_plans_ui.MyPlansConfiguration;
import com.disney.wdpro.my_plans_ui.presentation.analytics.MyPlansAnalyticsManager;
import com.disney.wdpro.my_plans_ui.presentation.view.MyPlansView;
import com.disney.wdpro.my_plans_ui.util.ItemsMapping;
import com.squareup.otto.Bus;
import jm0.j;

/* JADX INFO: loaded from: classes10.dex */
public final class MyPlansPresenter_Factory<V extends MyPlansView> implements jm0.e<MyPlansPresenter<V>> {
    private final j<MyPlansAnalyticsManager> analyticsManagerProvider;
    private final j<AuthEnvironment> authEnvironmentProvider;
    private final j<Bus> busProvider;
    private final j<ItemsMapping> itemMappingProvider;
    private final j<MyPlansConfiguration> myPlansConfigurationProvider;

    private MyPlansPresenter_Factory(j<MyPlansConfiguration> jVar, j<MyPlansAnalyticsManager> jVar2, j<Bus> jVar3, j<ItemsMapping> jVar4, j<AuthEnvironment> jVar5) {
        this.myPlansConfigurationProvider = jVar;
        this.analyticsManagerProvider = jVar2;
        this.busProvider = jVar3;
        this.itemMappingProvider = jVar4;
        this.authEnvironmentProvider = jVar5;
    }

    public static <V extends MyPlansView> MyPlansPresenter_Factory<V> create(j<MyPlansConfiguration> jVar, j<MyPlansAnalyticsManager> jVar2, j<Bus> jVar3, j<ItemsMapping> jVar4, j<AuthEnvironment> jVar5) {
        return new MyPlansPresenter_Factory<>(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static <V extends MyPlansView> MyPlansPresenter<V> newInstance(MyPlansConfiguration myPlansConfiguration, MyPlansAnalyticsManager myPlansAnalyticsManager, Bus bus, ItemsMapping itemsMapping, AuthEnvironment authEnvironment) {
        return new MyPlansPresenter<>(myPlansConfiguration, myPlansAnalyticsManager, bus, itemsMapping, authEnvironment);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MyPlansPresenter<V> m274get() {
        return newInstance((MyPlansConfiguration) this.myPlansConfigurationProvider.get(), (MyPlansAnalyticsManager) this.analyticsManagerProvider.get(), (Bus) this.busProvider.get(), (ItemsMapping) this.itemMappingProvider.get(), (AuthEnvironment) this.authEnvironmentProvider.get());
    }
}
