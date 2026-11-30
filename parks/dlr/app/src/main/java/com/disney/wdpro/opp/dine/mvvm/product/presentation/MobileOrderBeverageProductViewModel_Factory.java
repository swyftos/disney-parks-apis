package com.disney.wdpro.opp.dine.mvvm.product.presentation;

import com.disney.wdpro.opp.dine.analytics.ItemDetailsScreenAnalyticsManager;
import com.disney.wdpro.opp.dine.common.OppSession;
import com.disney.wdpro.opp.dine.common.data.copy.MobileOrderCopyProvider;
import com.disney.wdpro.opp.dine.monitoring.menu_item.MobileOrderMenuItemEventRecorder;
import com.disney.wdpro.opp.dine.mvvm.product.domain.use_case.MobileOrderProductDetailUseCases;
import com.disney.wdpro.opp.dine.mvvm.product.model.ProductState;
import com.disney.wdpro.opp.dine.util.OppAnalyticsHelper;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class MobileOrderBeverageProductViewModel_Factory implements tk0.e<MobileOrderBeverageProductViewModel> {
    private final tk0.j<OppAnalyticsHelper> analyticsHelperProvider;
    private final tk0.j<MobileOrderCopyProvider> copyProvider;
    private final tk0.j<MobileOrderMenuItemEventRecorder> eventRecorderProvider;
    private final tk0.j<ItemDetailsScreenAnalyticsManager> itemDetailsScreenAnalyticsManagerProvider;
    private final tk0.j<OppSession> oppSessionProvider;
    private final tk0.j<MobileOrderProductDetailUseCases> productDetailUseCasesProvider;
    private final tk0.j<ProductState> productStateProvider;

    private MobileOrderBeverageProductViewModel_Factory(tk0.j<OppAnalyticsHelper> jVar, tk0.j<ItemDetailsScreenAnalyticsManager> jVar2, tk0.j<MobileOrderCopyProvider> jVar3, tk0.j<OppSession> jVar4, tk0.j<MobileOrderMenuItemEventRecorder> jVar5, tk0.j<MobileOrderProductDetailUseCases> jVar6, tk0.j<ProductState> jVar7) {
        this.analyticsHelperProvider = jVar;
        this.itemDetailsScreenAnalyticsManagerProvider = jVar2;
        this.copyProvider = jVar3;
        this.oppSessionProvider = jVar4;
        this.eventRecorderProvider = jVar5;
        this.productDetailUseCasesProvider = jVar6;
        this.productStateProvider = jVar7;
    }

    public static MobileOrderBeverageProductViewModel_Factory create(tk0.j<OppAnalyticsHelper> jVar, tk0.j<ItemDetailsScreenAnalyticsManager> jVar2, tk0.j<MobileOrderCopyProvider> jVar3, tk0.j<OppSession> jVar4, tk0.j<MobileOrderMenuItemEventRecorder> jVar5, tk0.j<MobileOrderProductDetailUseCases> jVar6, tk0.j<ProductState> jVar7) {
        return new MobileOrderBeverageProductViewModel_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7);
    }

    public static MobileOrderBeverageProductViewModel newInstance(OppAnalyticsHelper oppAnalyticsHelper, ItemDetailsScreenAnalyticsManager itemDetailsScreenAnalyticsManager, MobileOrderCopyProvider mobileOrderCopyProvider, OppSession oppSession, MobileOrderMenuItemEventRecorder mobileOrderMenuItemEventRecorder, MobileOrderProductDetailUseCases mobileOrderProductDetailUseCases, ProductState productState) {
        return new MobileOrderBeverageProductViewModel(oppAnalyticsHelper, itemDetailsScreenAnalyticsManager, mobileOrderCopyProvider, oppSession, mobileOrderMenuItemEventRecorder, mobileOrderProductDetailUseCases, productState);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileOrderBeverageProductViewModel m278get() {
        return newInstance((OppAnalyticsHelper) this.analyticsHelperProvider.get(), (ItemDetailsScreenAnalyticsManager) this.itemDetailsScreenAnalyticsManagerProvider.get(), (MobileOrderCopyProvider) this.copyProvider.get(), (OppSession) this.oppSessionProvider.get(), (MobileOrderMenuItemEventRecorder) this.eventRecorderProvider.get(), (MobileOrderProductDetailUseCases) this.productDetailUseCasesProvider.get(), (ProductState) this.productStateProvider.get());
    }
}
