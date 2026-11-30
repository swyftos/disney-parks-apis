package com.disney.wdpro.smed_ui.di;

import androidx.lifecycle.ViewModel;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.commons.di.CommonsModule;
import com.disney.wdpro.commons.viewmodels.ViewModelKey;
import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.smed_ui.service.business.HarmonyApiClient;
import com.disney.wdpro.smed_ui.service.business.HarmonyApiClientImpl;
import com.disney.wdpro.smed_ui.service.manager.HarmonyAnalyticsHelper;
import com.disney.wdpro.smed_ui.service.manager.HarmonyManager;
import com.disney.wdpro.smed_ui.service.manager.HarmonyManagerImpl;
import com.disney.wdpro.smed_ui.ui.activities.PartyConfirmViewModel;
import com.disney.wdpro.smed_ui.ui.fragment.TCViewModel;
import javax.inject.Named;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0007J\u0018\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\rH\u0007J\u0012\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0007J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0007J\u0010\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0017H\u0007¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/smed_ui/di/HarmonyUIModule;", "", "<init>", "()V", "providerHarmonyManager", "Lcom/disney/wdpro/smed_ui/service/manager/HarmonyManager;", "proxyFactory", "Lcom/disney/wdpro/midichlorian/ProxyFactory;", "harmonyManager", "Lcom/disney/wdpro/smed_ui/service/manager/HarmonyManagerImpl;", "providerHarmonyApiClient", "Lcom/disney/wdpro/smed_ui/service/business/HarmonyApiClient;", "harmonyApiClient", "Lcom/disney/wdpro/smed_ui/service/business/HarmonyApiClientImpl;", "provideHarmonyAnalyticsHelper", "Lcom/disney/wdpro/smed_ui/service/manager/HarmonyAnalyticsHelper;", "analyticsHelper", "Lcom/disney/wdpro/analytics/AnalyticsHelper;", "provideTCViewModel", "Landroidx/lifecycle/ViewModel;", "model", "Lcom/disney/wdpro/smed_ui/ui/fragment/TCViewModel;", "providePartyConfirmViewModel", "Lcom/disney/wdpro/smed_ui/ui/activities/PartyConfirmViewModel;", "smed-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class HarmonyUIModule {
    @Singleton
    public final HarmonyAnalyticsHelper provideHarmonyAnalyticsHelper(AnalyticsHelper analyticsHelper) {
        Intrinsics.checkNotNull(analyticsHelper);
        return new HarmonyAnalyticsHelper(analyticsHelper);
    }

    @ViewModelKey(PartyConfirmViewModel.class)
    @Named(CommonsModule.VIEW_MODELS)
    public final ViewModel providePartyConfirmViewModel(PartyConfirmViewModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        return model;
    }

    @ViewModelKey(TCViewModel.class)
    @Named(CommonsModule.VIEW_MODELS)
    public final ViewModel provideTCViewModel(TCViewModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        return model;
    }

    @Singleton
    public final HarmonyApiClient providerHarmonyApiClient(ProxyFactory proxyFactory, HarmonyApiClientImpl harmonyApiClient) {
        Intrinsics.checkNotNullParameter(proxyFactory, "proxyFactory");
        Intrinsics.checkNotNullParameter(harmonyApiClient, "harmonyApiClient");
        Object objCreateProxy = proxyFactory.createProxy(harmonyApiClient);
        Intrinsics.checkNotNullExpressionValue(objCreateProxy, "createProxy(...)");
        return (HarmonyApiClient) objCreateProxy;
    }

    @Singleton
    public final HarmonyManager providerHarmonyManager(ProxyFactory proxyFactory, HarmonyManagerImpl harmonyManager) {
        Intrinsics.checkNotNullParameter(proxyFactory, "proxyFactory");
        Intrinsics.checkNotNullParameter(harmonyManager, "harmonyManager");
        Object objCreateProxy = proxyFactory.createProxy(harmonyManager);
        Intrinsics.checkNotNullExpressionValue(objCreateProxy, "createProxy(...)");
        return (HarmonyManager) objCreateProxy;
    }
}
