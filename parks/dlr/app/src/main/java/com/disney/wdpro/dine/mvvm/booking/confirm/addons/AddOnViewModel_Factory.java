package com.disney.wdpro.dine.mvvm.booking.confirm.addons;

import com.disney.wdpro.dine.mvvm.booking.confirm.ConfirmSessionProvider;
import com.disney.wdpro.dine.mvvm.common.adapter.addons.AddOnSummaryResourceWrapper;
import com.disney.wdpro.dine.util.DineAnalyticsHelper;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class AddOnViewModel_Factory implements tk0.e<AddOnViewModel> {
    private final tk0.j<AddOnResourceWrapper> addOnResourceWrapperProvider;
    private final tk0.j<AddOnSummaryResourceWrapper> addOnSummaryResourceWrapperProvider;
    private final tk0.j<ConfirmSessionProvider> confirmSessionProvider;
    private final tk0.j<DineAnalyticsHelper> dineAnalyticsHelperProvider;
    private final tk0.j<AddOnNavigator> navigatorProvider;

    private AddOnViewModel_Factory(tk0.j<AddOnNavigator> jVar, tk0.j<ConfirmSessionProvider> jVar2, tk0.j<AddOnSummaryResourceWrapper> jVar3, tk0.j<DineAnalyticsHelper> jVar4, tk0.j<AddOnResourceWrapper> jVar5) {
        this.navigatorProvider = jVar;
        this.confirmSessionProvider = jVar2;
        this.addOnSummaryResourceWrapperProvider = jVar3;
        this.dineAnalyticsHelperProvider = jVar4;
        this.addOnResourceWrapperProvider = jVar5;
    }

    public static AddOnViewModel_Factory create(tk0.j<AddOnNavigator> jVar, tk0.j<ConfirmSessionProvider> jVar2, tk0.j<AddOnSummaryResourceWrapper> jVar3, tk0.j<DineAnalyticsHelper> jVar4, tk0.j<AddOnResourceWrapper> jVar5) {
        return new AddOnViewModel_Factory(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static AddOnViewModel newInstance(AddOnNavigator addOnNavigator, ConfirmSessionProvider confirmSessionProvider, AddOnSummaryResourceWrapper addOnSummaryResourceWrapper, DineAnalyticsHelper dineAnalyticsHelper, AddOnResourceWrapper addOnResourceWrapper) {
        return new AddOnViewModel(addOnNavigator, confirmSessionProvider, addOnSummaryResourceWrapper, dineAnalyticsHelper, addOnResourceWrapper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AddOnViewModel m103get() {
        return newInstance((AddOnNavigator) this.navigatorProvider.get(), (ConfirmSessionProvider) this.confirmSessionProvider.get(), (AddOnSummaryResourceWrapper) this.addOnSummaryResourceWrapperProvider.get(), (DineAnalyticsHelper) this.dineAnalyticsHelperProvider.get(), (AddOnResourceWrapper) this.addOnResourceWrapperProvider.get());
    }
}
