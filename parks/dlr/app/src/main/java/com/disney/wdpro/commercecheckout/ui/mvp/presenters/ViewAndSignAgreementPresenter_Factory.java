package com.disney.wdpro.commercecheckout.ui.mvp.presenters;

import com.disney.wdpro.commercecheckout.ui.handlers.ApsContractHandler;
import com.disney.wdpro.commercecheckout.ui.managers.CommerceCheckoutDataManager;
import com.squareup.otto.Bus;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class ViewAndSignAgreementPresenter_Factory implements e<ViewAndSignAgreementPresenter> {
    private final j<ApsContractHandler> apsContractHandlerProvider;
    private final j<Bus> busProvider;
    private final j<CommerceCheckoutDataManager> commerceCheckoutDataManagerProvider;

    private ViewAndSignAgreementPresenter_Factory(j<Bus> jVar, j<CommerceCheckoutDataManager> jVar2, j<ApsContractHandler> jVar3) {
        this.busProvider = jVar;
        this.commerceCheckoutDataManagerProvider = jVar2;
        this.apsContractHandlerProvider = jVar3;
    }

    public static ViewAndSignAgreementPresenter_Factory create(j<Bus> jVar, j<CommerceCheckoutDataManager> jVar2, j<ApsContractHandler> jVar3) {
        return new ViewAndSignAgreementPresenter_Factory(jVar, jVar2, jVar3);
    }

    public static ViewAndSignAgreementPresenter newInstance(Bus bus, CommerceCheckoutDataManager commerceCheckoutDataManager, ApsContractHandler apsContractHandler) {
        return new ViewAndSignAgreementPresenter(bus, commerceCheckoutDataManager, apsContractHandler);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ViewAndSignAgreementPresenter m52get() {
        return newInstance((Bus) this.busProvider.get(), (CommerceCheckoutDataManager) this.commerceCheckoutDataManagerProvider.get(), (ApsContractHandler) this.apsContractHandlerProvider.get());
    }
}
