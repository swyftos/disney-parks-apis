package com.disney.wdpro.my_plans_ui.presentation.presenter;

import com.disney.wdpro.httpclient.authentication.AuthEnvironment;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.my_plans_ui.MyPlansConfiguration;
import com.disney.wdpro.my_plans_ui.model.MyPlansFilterStorage;
import com.disney.wdpro.my_plans_ui.presentation.analytics.MyPlansAnalyticsManager;
import com.disney.wdpro.my_plans_ui.util.ItemsMapping;
import com.squareup.otto.Bus;
import jm0.j;

/* JADX INFO: loaded from: classes10.dex */
public final class MyPlansFilterPresenter_Factory implements jm0.e<MyPlansFilterPresenter> {
    private final j<MyPlansAnalyticsManager> analyticsManagerProvider;
    private final j<AuthEnvironment> authEnvironmentProvider;
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<Bus> busProvider;
    private final j<ItemsMapping> itemMappingProvider;
    private final j<MyPlansConfiguration> myPlansConfigurationProvider;
    private final j<MyPlansFilterStorage> storageProvider;

    private MyPlansFilterPresenter_Factory(j<MyPlansConfiguration> jVar, j<AuthenticationManager> jVar2, j<MyPlansAnalyticsManager> jVar3, j<MyPlansFilterStorage> jVar4, j<Bus> jVar5, j<ItemsMapping> jVar6, j<AuthEnvironment> jVar7) {
        this.myPlansConfigurationProvider = jVar;
        this.authenticationManagerProvider = jVar2;
        this.analyticsManagerProvider = jVar3;
        this.storageProvider = jVar4;
        this.busProvider = jVar5;
        this.itemMappingProvider = jVar6;
        this.authEnvironmentProvider = jVar7;
    }

    public static MyPlansFilterPresenter_Factory create(j<MyPlansConfiguration> jVar, j<AuthenticationManager> jVar2, j<MyPlansAnalyticsManager> jVar3, j<MyPlansFilterStorage> jVar4, j<Bus> jVar5, j<ItemsMapping> jVar6, j<AuthEnvironment> jVar7) {
        return new MyPlansFilterPresenter_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7);
    }

    public static MyPlansFilterPresenter newInstance(MyPlansConfiguration myPlansConfiguration, AuthenticationManager authenticationManager, MyPlansAnalyticsManager myPlansAnalyticsManager, MyPlansFilterStorage myPlansFilterStorage, Bus bus, ItemsMapping itemsMapping, AuthEnvironment authEnvironment) {
        return new MyPlansFilterPresenter(myPlansConfiguration, authenticationManager, myPlansAnalyticsManager, myPlansFilterStorage, bus, itemsMapping, authEnvironment);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MyPlansFilterPresenter m273get() {
        return newInstance((MyPlansConfiguration) this.myPlansConfigurationProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get(), (MyPlansAnalyticsManager) this.analyticsManagerProvider.get(), (MyPlansFilterStorage) this.storageProvider.get(), (Bus) this.busProvider.get(), (ItemsMapping) this.itemMappingProvider.get(), (AuthEnvironment) this.authEnvironmentProvider.get());
    }
}
