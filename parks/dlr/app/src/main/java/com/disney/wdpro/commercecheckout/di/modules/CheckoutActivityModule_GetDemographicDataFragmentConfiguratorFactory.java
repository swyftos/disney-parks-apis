package com.disney.wdpro.commercecheckout.di.modules;

import android.content.Context;
import com.disney.wdpro.commercecheckout.ui.fragments.CommerceAPDemographicInfoFragment;
import com.disney.wdpro.commercecheckout.ui.handlers.AnnualPassDemographicsHandler;
import com.disney.wdpro.commercecheckout.ui.managers.CheckoutResourceManager;
import com.disney.wdpro.commons.x;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class CheckoutActivityModule_GetDemographicDataFragmentConfiguratorFactory implements e<CommerceAPDemographicInfoFragment.DemographicDataFragmentConfigurator> {
    private final j<AnnualPassDemographicsHandler> annualPassDemographicsHandlerProvider;
    private final j<CheckoutResourceManager> checkoutResourceManagerProvider;
    private final j<Context> contextProvider;
    private final CheckoutActivityModule module;
    private final j<x> timeProvider;

    private CheckoutActivityModule_GetDemographicDataFragmentConfiguratorFactory(CheckoutActivityModule checkoutActivityModule, j<x> jVar, j<Context> jVar2, j<AnnualPassDemographicsHandler> jVar3, j<CheckoutResourceManager> jVar4) {
        this.module = checkoutActivityModule;
        this.timeProvider = jVar;
        this.contextProvider = jVar2;
        this.annualPassDemographicsHandlerProvider = jVar3;
        this.checkoutResourceManagerProvider = jVar4;
    }

    public static CheckoutActivityModule_GetDemographicDataFragmentConfiguratorFactory create(CheckoutActivityModule checkoutActivityModule, j<x> jVar, j<Context> jVar2, j<AnnualPassDemographicsHandler> jVar3, j<CheckoutResourceManager> jVar4) {
        return new CheckoutActivityModule_GetDemographicDataFragmentConfiguratorFactory(checkoutActivityModule, jVar, jVar2, jVar3, jVar4);
    }

    public static CommerceAPDemographicInfoFragment.DemographicDataFragmentConfigurator getDemographicDataFragmentConfigurator(CheckoutActivityModule checkoutActivityModule, x xVar, Context context, AnnualPassDemographicsHandler annualPassDemographicsHandler, CheckoutResourceManager checkoutResourceManager) {
        return (CommerceAPDemographicInfoFragment.DemographicDataFragmentConfigurator) i.e(checkoutActivityModule.getDemographicDataFragmentConfigurator(xVar, context, annualPassDemographicsHandler, checkoutResourceManager));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CommerceAPDemographicInfoFragment.DemographicDataFragmentConfigurator m3get() {
        return getDemographicDataFragmentConfigurator(this.module, (x) this.timeProvider.get(), (Context) this.contextProvider.get(), (AnnualPassDemographicsHandler) this.annualPassDemographicsHandlerProvider.get(), (CheckoutResourceManager) this.checkoutResourceManagerProvider.get());
    }
}
