package com.disney.wdpro.opp.dine.di;

import android.content.Context;
import com.disney.wdpro.opp.dine.mvvm.my_orders.presentation.adapter.MyOrdersCardWithStatusAndBarDA;
import com.disney.wdpro.opp.dine.util.OppAnalyticsHelper;

/* JADX INFO: loaded from: classes14.dex */
public final class OppDineModule_ProvideOrderCardNavigationConfigurationFactory implements jm0.e<MyOrdersCardWithStatusAndBarDA.OrderCardNavigationConfiguration> {
    private final jm0.j<Context> contextProvider;
    private final OppDineModule module;
    private final jm0.j<OppAnalyticsHelper> oppAnalyticsHelperProvider;

    private OppDineModule_ProvideOrderCardNavigationConfigurationFactory(OppDineModule oppDineModule, jm0.j<Context> jVar, jm0.j<OppAnalyticsHelper> jVar2) {
        this.module = oppDineModule;
        this.contextProvider = jVar;
        this.oppAnalyticsHelperProvider = jVar2;
    }

    public static OppDineModule_ProvideOrderCardNavigationConfigurationFactory create(OppDineModule oppDineModule, jm0.j<Context> jVar, jm0.j<OppAnalyticsHelper> jVar2) {
        return new OppDineModule_ProvideOrderCardNavigationConfigurationFactory(oppDineModule, jVar, jVar2);
    }

    public static MyOrdersCardWithStatusAndBarDA.OrderCardNavigationConfiguration provideOrderCardNavigationConfiguration(OppDineModule oppDineModule, Context context, OppAnalyticsHelper oppAnalyticsHelper) {
        return (MyOrdersCardWithStatusAndBarDA.OrderCardNavigationConfiguration) jm0.i.e(oppDineModule.provideOrderCardNavigationConfiguration(context, oppAnalyticsHelper));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MyOrdersCardWithStatusAndBarDA.OrderCardNavigationConfiguration m1267get() {
        return provideOrderCardNavigationConfiguration(this.module, (Context) this.contextProvider.get(), (OppAnalyticsHelper) this.oppAnalyticsHelperProvider.get());
    }
}
