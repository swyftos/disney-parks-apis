package com.disney.wdpro.ma.orion.pam.payments.ui.one_click.di;

import com.disney.wdpro.ma.orion.domain.usecases.OrionGetGuestEmailUseCase;
import com.disney.wdpro.ma.orion.domain.usecases.OrionProfileManagerGetGuestEmailUseCase;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class OrionPamOneClickPaymentDomainModule_ProvideGetGuestEmailUseCase$orion_pam_payments_releaseFactory implements e<OrionGetGuestEmailUseCase> {
    private final OrionPamOneClickPaymentDomainModule module;
    private final j<OrionProfileManagerGetGuestEmailUseCase> profileManagerGetGuestEmailProvider;

    private OrionPamOneClickPaymentDomainModule_ProvideGetGuestEmailUseCase$orion_pam_payments_releaseFactory(OrionPamOneClickPaymentDomainModule orionPamOneClickPaymentDomainModule, j<OrionProfileManagerGetGuestEmailUseCase> jVar) {
        this.module = orionPamOneClickPaymentDomainModule;
        this.profileManagerGetGuestEmailProvider = jVar;
    }

    public static OrionPamOneClickPaymentDomainModule_ProvideGetGuestEmailUseCase$orion_pam_payments_releaseFactory create(OrionPamOneClickPaymentDomainModule orionPamOneClickPaymentDomainModule, j<OrionProfileManagerGetGuestEmailUseCase> jVar) {
        return new OrionPamOneClickPaymentDomainModule_ProvideGetGuestEmailUseCase$orion_pam_payments_releaseFactory(orionPamOneClickPaymentDomainModule, jVar);
    }

    public static OrionGetGuestEmailUseCase provideGetGuestEmailUseCase$orion_pam_payments_release(OrionPamOneClickPaymentDomainModule orionPamOneClickPaymentDomainModule, OrionProfileManagerGetGuestEmailUseCase orionProfileManagerGetGuestEmailUseCase) {
        return (OrionGetGuestEmailUseCase) i.e(orionPamOneClickPaymentDomainModule.provideGetGuestEmailUseCase$orion_pam_payments_release(orionProfileManagerGetGuestEmailUseCase));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionGetGuestEmailUseCase m153get() {
        return provideGetGuestEmailUseCase$orion_pam_payments_release(this.module, (OrionProfileManagerGetGuestEmailUseCase) this.profileManagerGetGuestEmailProvider.get());
    }
}
