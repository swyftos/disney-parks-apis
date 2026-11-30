package com.disney.wdpro.ma.orion.ui.review.purchase.di;

import com.disney.wdpro.commons.utils.a;
import com.disney.wdpro.ma.orion.domain.usecases.OrionIsOneClickEnabledForConfigUseCase;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionOneClickDomainModule_ProvideIsOneClickEnabledForConfigUseCase$orion_ui_releaseFactory implements e<OrionIsOneClickEnabledForConfigUseCase> {
    private final j<a> appVersionUtilsProvider;
    private final OrionOneClickDomainModule module;

    private OrionOneClickDomainModule_ProvideIsOneClickEnabledForConfigUseCase$orion_ui_releaseFactory(OrionOneClickDomainModule orionOneClickDomainModule, j<a> jVar) {
        this.module = orionOneClickDomainModule;
        this.appVersionUtilsProvider = jVar;
    }

    public static OrionOneClickDomainModule_ProvideIsOneClickEnabledForConfigUseCase$orion_ui_releaseFactory create(OrionOneClickDomainModule orionOneClickDomainModule, j<a> jVar) {
        return new OrionOneClickDomainModule_ProvideIsOneClickEnabledForConfigUseCase$orion_ui_releaseFactory(orionOneClickDomainModule, jVar);
    }

    public static OrionIsOneClickEnabledForConfigUseCase provideIsOneClickEnabledForConfigUseCase$orion_ui_release(OrionOneClickDomainModule orionOneClickDomainModule, a aVar) {
        return (OrionIsOneClickEnabledForConfigUseCase) i.e(orionOneClickDomainModule.provideIsOneClickEnabledForConfigUseCase$orion_ui_release(aVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionIsOneClickEnabledForConfigUseCase m846get() {
        return provideIsOneClickEnabledForConfigUseCase$orion_ui_release(this.module, (a) this.appVersionUtilsProvider.get());
    }
}
