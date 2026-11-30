package com.disney.wdpro.opp.dine.di;

import com.disney.wdpro.facilityui.fragments.detail.config.c2;
import com.disney.wdpro.opp.dine.common.config.MobileOrderLiveConfigurations;
import com.disney.wdpro.opp.dine.mvvm.restaurant.presentation.adapter.MobileOrderDiningArrivalTimeWindowDelegateAdapter;
import javax.inject.Singleton;

/* JADX INFO: loaded from: classes14.dex */
public class MobileOrderFinderModule {
    public com.disney.wdpro.commons.adapter.c provideArrivalTimeWindowsAdapter(MobileOrderDiningArrivalTimeWindowDelegateAdapter mobileOrderDiningArrivalTimeWindowDelegateAdapter) {
        return mobileOrderDiningArrivalTimeWindowDelegateAdapter;
    }

    @Singleton
    public c2 providesMobileOrderFinderConfig(MobileOrderLiveConfigurations mobileOrderLiveConfigurations) {
        return new MobileOrderFinderConfigImpl(mobileOrderLiveConfigurations);
    }
}
