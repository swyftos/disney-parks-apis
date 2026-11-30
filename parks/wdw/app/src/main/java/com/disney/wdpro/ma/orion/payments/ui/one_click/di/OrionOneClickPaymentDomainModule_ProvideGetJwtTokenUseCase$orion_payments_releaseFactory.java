package com.disney.wdpro.ma.orion.payments.ui.one_click.di;

import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.managers.UniversalCheckoutDataManager;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.ma.orion.domain.usecases.OrionRefreshJwtTokenUseCase;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes11.dex */
public final class OrionOneClickPaymentDomainModule_ProvideGetJwtTokenUseCase$orion_payments_releaseFactory implements e<OrionRefreshJwtTokenUseCase> {
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final OrionOneClickPaymentDomainModule module;
    private final j<UniversalCheckoutDataManager> universalCheckoutDataManagerProvider;

    private OrionOneClickPaymentDomainModule_ProvideGetJwtTokenUseCase$orion_payments_releaseFactory(OrionOneClickPaymentDomainModule orionOneClickPaymentDomainModule, j<UniversalCheckoutDataManager> jVar, j<AuthenticationManager> jVar2) {
        this.module = orionOneClickPaymentDomainModule;
        this.universalCheckoutDataManagerProvider = jVar;
        this.authenticationManagerProvider = jVar2;
    }

    public static OrionOneClickPaymentDomainModule_ProvideGetJwtTokenUseCase$orion_payments_releaseFactory create(OrionOneClickPaymentDomainModule orionOneClickPaymentDomainModule, j<UniversalCheckoutDataManager> jVar, j<AuthenticationManager> jVar2) {
        return new OrionOneClickPaymentDomainModule_ProvideGetJwtTokenUseCase$orion_payments_releaseFactory(orionOneClickPaymentDomainModule, jVar, jVar2);
    }

    public static OrionRefreshJwtTokenUseCase provideGetJwtTokenUseCase$orion_payments_release(OrionOneClickPaymentDomainModule orionOneClickPaymentDomainModule, UniversalCheckoutDataManager universalCheckoutDataManager, AuthenticationManager authenticationManager) {
        return (OrionRefreshJwtTokenUseCase) i.e(orionOneClickPaymentDomainModule.provideGetJwtTokenUseCase$orion_payments_release(universalCheckoutDataManager, authenticationManager));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionRefreshJwtTokenUseCase m33get() {
        return provideGetJwtTokenUseCase$orion_payments_release(this.module, (UniversalCheckoutDataManager) this.universalCheckoutDataManagerProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get());
    }
}
