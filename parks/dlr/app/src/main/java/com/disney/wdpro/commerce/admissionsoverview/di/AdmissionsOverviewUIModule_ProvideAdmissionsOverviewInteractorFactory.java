package com.disney.wdpro.commerce.admissionsoverview.di;

import com.disney.wdpro.commerce.admissionsoverview.mvp.interactors.AdmissionsOverviewInteractor;
import com.disney.wdpro.commerce.admissionsoverview.mvp.interactors.AdmissionsOverviewInteractorImpl;
import com.disney.wdpro.midichlorian.ProxyFactory;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
public final class AdmissionsOverviewUIModule_ProvideAdmissionsOverviewInteractorFactory implements e<AdmissionsOverviewInteractor> {
    private final j<AdmissionsOverviewInteractorImpl> admissionsOverviewInteractorProvider;
    private final AdmissionsOverviewUIModule module;
    private final j<ProxyFactory> proxyFactoryProvider;

    private AdmissionsOverviewUIModule_ProvideAdmissionsOverviewInteractorFactory(AdmissionsOverviewUIModule admissionsOverviewUIModule, j<ProxyFactory> jVar, j<AdmissionsOverviewInteractorImpl> jVar2) {
        this.module = admissionsOverviewUIModule;
        this.proxyFactoryProvider = jVar;
        this.admissionsOverviewInteractorProvider = jVar2;
    }

    public static AdmissionsOverviewUIModule_ProvideAdmissionsOverviewInteractorFactory create(AdmissionsOverviewUIModule admissionsOverviewUIModule, j<ProxyFactory> jVar, j<AdmissionsOverviewInteractorImpl> jVar2) {
        return new AdmissionsOverviewUIModule_ProvideAdmissionsOverviewInteractorFactory(admissionsOverviewUIModule, jVar, jVar2);
    }

    public static AdmissionsOverviewInteractor provideAdmissionsOverviewInteractor(AdmissionsOverviewUIModule admissionsOverviewUIModule, ProxyFactory proxyFactory, AdmissionsOverviewInteractorImpl admissionsOverviewInteractorImpl) {
        return (AdmissionsOverviewInteractor) i.e(admissionsOverviewUIModule.provideAdmissionsOverviewInteractor(proxyFactory, admissionsOverviewInteractorImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AdmissionsOverviewInteractor m8get() {
        return provideAdmissionsOverviewInteractor(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (AdmissionsOverviewInteractorImpl) this.admissionsOverviewInteractorProvider.get());
    }
}
