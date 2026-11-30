package com.disney.wdpro.opp.dine.launcher.di;

import com.disney.wdpro.opp.dine.launcher.BuyFlowLauncherPresenter;
import com.disney.wdpro.opp.dine.launcher.BuyFlowLauncherPresenterImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class BuyFlowLauncherModule_ProvideBuyFlowLauncherPresenterFactory implements e<BuyFlowLauncherPresenter> {
    private final j<BuyFlowLauncherPresenterImpl> implProvider;
    private final BuyFlowLauncherModule module;

    private BuyFlowLauncherModule_ProvideBuyFlowLauncherPresenterFactory(BuyFlowLauncherModule buyFlowLauncherModule, j<BuyFlowLauncherPresenterImpl> jVar) {
        this.module = buyFlowLauncherModule;
        this.implProvider = jVar;
    }

    public static BuyFlowLauncherModule_ProvideBuyFlowLauncherPresenterFactory create(BuyFlowLauncherModule buyFlowLauncherModule, j<BuyFlowLauncherPresenterImpl> jVar) {
        return new BuyFlowLauncherModule_ProvideBuyFlowLauncherPresenterFactory(buyFlowLauncherModule, jVar);
    }

    public static BuyFlowLauncherPresenter provideBuyFlowLauncherPresenter(BuyFlowLauncherModule buyFlowLauncherModule, BuyFlowLauncherPresenterImpl buyFlowLauncherPresenterImpl) {
        return (BuyFlowLauncherPresenter) i.e(buyFlowLauncherModule.provideBuyFlowLauncherPresenter(buyFlowLauncherPresenterImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public BuyFlowLauncherPresenter m1284get() {
        return provideBuyFlowLauncherPresenter(this.module, (BuyFlowLauncherPresenterImpl) this.implProvider.get());
    }
}
