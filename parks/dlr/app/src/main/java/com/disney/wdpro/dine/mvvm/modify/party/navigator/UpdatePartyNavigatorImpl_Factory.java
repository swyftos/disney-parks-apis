package com.disney.wdpro.dine.mvvm.modify.party.navigator;

import com.disney.wdpro.dine.host.DineConfiguration;
import com.disney.wdpro.dine.mvvm.common.navigation.NavigatorProvider;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class UpdatePartyNavigatorImpl_Factory implements e<UpdatePartyNavigatorImpl> {
    private final j<DineConfiguration> dineConfigurationProvider;
    private final j<NavigatorProvider> navigatorProvider;

    private UpdatePartyNavigatorImpl_Factory(j<NavigatorProvider> jVar, j<DineConfiguration> jVar2) {
        this.navigatorProvider = jVar;
        this.dineConfigurationProvider = jVar2;
    }

    public static UpdatePartyNavigatorImpl_Factory create(j<NavigatorProvider> jVar, j<DineConfiguration> jVar2) {
        return new UpdatePartyNavigatorImpl_Factory(jVar, jVar2);
    }

    public static UpdatePartyNavigatorImpl newInstance(NavigatorProvider navigatorProvider, DineConfiguration dineConfiguration) {
        return new UpdatePartyNavigatorImpl(navigatorProvider, dineConfiguration);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public UpdatePartyNavigatorImpl m351get() {
        return newInstance((NavigatorProvider) this.navigatorProvider.get(), (DineConfiguration) this.dineConfigurationProvider.get());
    }
}
