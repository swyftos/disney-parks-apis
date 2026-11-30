package com.disney.wdpro.opp.dine.di;

import android.content.Context;
import com.disney.wdpro.opp.dine.mvvm.my_orders.presentation.adapter.MyOrdersCardWithStatusAndBarDA;
import com.disney.wdpro.opp.dine.util.OppAnalyticsHelper;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OppDineModule_ProvideOrderCardNavigationConfigurationFactory implements tk0.e<MyOrdersCardWithStatusAndBarDA.OrderCardNavigationConfiguration> {
    private final tk0.j<Context> contextProvider;
    private final OppDineModule module;
    private final tk0.j<OppAnalyticsHelper> oppAnalyticsHelperProvider;

    private OppDineModule_ProvideOrderCardNavigationConfigurationFactory(OppDineModule oppDineModule, tk0.j<Context> jVar, tk0.j<OppAnalyticsHelper> jVar2) {
        this.module = oppDineModule;
        this.contextProvider = jVar;
        this.oppAnalyticsHelperProvider = jVar2;
    }

    public static OppDineModule_ProvideOrderCardNavigationConfigurationFactory create(OppDineModule oppDineModule, tk0.j<Context> jVar, tk0.j<OppAnalyticsHelper> jVar2) {
        return new OppDineModule_ProvideOrderCardNavigationConfigurationFactory(oppDineModule, jVar, jVar2);
    }

    public static MyOrdersCardWithStatusAndBarDA.OrderCardNavigationConfiguration provideOrderCardNavigationConfiguration(OppDineModule oppDineModule, Context context, OppAnalyticsHelper oppAnalyticsHelper) {
        return (MyOrdersCardWithStatusAndBarDA.OrderCardNavigationConfiguration) tk0.i.e(oppDineModule.provideOrderCardNavigationConfiguration(context, oppAnalyticsHelper));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MyOrdersCardWithStatusAndBarDA.OrderCardNavigationConfiguration m1267get() {
        return provideOrderCardNavigationConfiguration(this.module, (Context) this.contextProvider.get(), (OppAnalyticsHelper) this.oppAnalyticsHelperProvider.get());
    }
}
