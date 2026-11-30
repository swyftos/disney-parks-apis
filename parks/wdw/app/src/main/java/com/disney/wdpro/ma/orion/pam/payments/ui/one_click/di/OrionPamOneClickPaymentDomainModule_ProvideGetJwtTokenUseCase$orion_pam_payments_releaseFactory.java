package com.disney.wdpro.ma.orion.pam.payments.ui.one_click.di;

import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.managers.UniversalCheckoutDataManager;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.ma.orion.domain.usecases.OrionRefreshJwtTokenUseCase;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes10.dex */
public final class OrionPamOneClickPaymentDomainModule_ProvideGetJwtTokenUseCase$orion_pam_payments_releaseFactory implements e<OrionRefreshJwtTokenUseCase> {
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final OrionPamOneClickPaymentDomainModule module;
    private final j<UniversalCheckoutDataManager> universalCheckoutDataManagerProvider;

    private OrionPamOneClickPaymentDomainModule_ProvideGetJwtTokenUseCase$orion_pam_payments_releaseFactory(OrionPamOneClickPaymentDomainModule orionPamOneClickPaymentDomainModule, j<UniversalCheckoutDataManager> jVar, j<AuthenticationManager> jVar2) {
        this.module = orionPamOneClickPaymentDomainModule;
        this.universalCheckoutDataManagerProvider = jVar;
        this.authenticationManagerProvider = jVar2;
    }

    public static OrionPamOneClickPaymentDomainModule_ProvideGetJwtTokenUseCase$orion_pam_payments_releaseFactory create(OrionPamOneClickPaymentDomainModule orionPamOneClickPaymentDomainModule, j<UniversalCheckoutDataManager> jVar, j<AuthenticationManager> jVar2) {
        return new OrionPamOneClickPaymentDomainModule_ProvideGetJwtTokenUseCase$orion_pam_payments_releaseFactory(orionPamOneClickPaymentDomainModule, jVar, jVar2);
    }

    public static OrionRefreshJwtTokenUseCase provideGetJwtTokenUseCase$orion_pam_payments_release(OrionPamOneClickPaymentDomainModule orionPamOneClickPaymentDomainModule, UniversalCheckoutDataManager universalCheckoutDataManager, AuthenticationManager authenticationManager) {
        return (OrionRefreshJwtTokenUseCase) i.e(orionPamOneClickPaymentDomainModule.provideGetJwtTokenUseCase$orion_pam_payments_release(universalCheckoutDataManager, authenticationManager));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionRefreshJwtTokenUseCase m155get() {
        return provideGetJwtTokenUseCase$orion_pam_payments_release(this.module, (UniversalCheckoutDataManager) this.universalCheckoutDataManagerProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get());
    }
}
