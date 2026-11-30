package com.disney.wdpro.commercecheckout.ui.mvp.presenters;

import com.disney.wdpro.commercecheckout.ui.factory.ConfirmationPresenterFactory;
import com.disney.wdpro.commercecheckout.ui.managers.CommerceCheckoutDataManager;
import com.disney.wdpro.commons.n;
import com.squareup.otto.Bus;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class ConfirmationPresenter_Factory implements e<ConfirmationPresenter> {
    private final j<Bus> busProvider;
    private final j<CommerceCheckoutDataManager> commerceCheckoutDataManagerProvider;
    private final j<ConfirmationPresenterFactory> confirmationPresenterFactoryProvider;
    private final j<n> parkAppConfigurationProvider;

    private ConfirmationPresenter_Factory(j<Bus> jVar, j<CommerceCheckoutDataManager> jVar2, j<ConfirmationPresenterFactory> jVar3, j<n> jVar4) {
        this.busProvider = jVar;
        this.commerceCheckoutDataManagerProvider = jVar2;
        this.confirmationPresenterFactoryProvider = jVar3;
        this.parkAppConfigurationProvider = jVar4;
    }

    public static ConfirmationPresenter_Factory create(j<Bus> jVar, j<CommerceCheckoutDataManager> jVar2, j<ConfirmationPresenterFactory> jVar3, j<n> jVar4) {
        return new ConfirmationPresenter_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static ConfirmationPresenter newInstance(Bus bus, CommerceCheckoutDataManager commerceCheckoutDataManager, ConfirmationPresenterFactory confirmationPresenterFactory, n nVar) {
        return new ConfirmationPresenter(bus, commerceCheckoutDataManager, confirmationPresenterFactory, nVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ConfirmationPresenter m47get() {
        return newInstance((Bus) this.busProvider.get(), (CommerceCheckoutDataManager) this.commerceCheckoutDataManagerProvider.get(), (ConfirmationPresenterFactory) this.confirmationPresenterFactoryProvider.get(), (n) this.parkAppConfigurationProvider.get());
    }
}
