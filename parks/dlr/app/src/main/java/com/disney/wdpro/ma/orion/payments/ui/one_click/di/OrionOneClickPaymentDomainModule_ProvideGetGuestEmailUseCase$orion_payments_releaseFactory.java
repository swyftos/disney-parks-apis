package com.disney.wdpro.ma.orion.payments.ui.one_click.di;

import com.disney.wdpro.ma.orion.domain.usecases.OrionGetGuestEmailUseCase;
import com.disney.wdpro.ma.orion.domain.usecases.OrionProfileManagerGetGuestEmailUseCase;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes10.dex */
public final class OrionOneClickPaymentDomainModule_ProvideGetGuestEmailUseCase$orion_payments_releaseFactory implements e<OrionGetGuestEmailUseCase> {
    private final OrionOneClickPaymentDomainModule module;
    private final j<OrionProfileManagerGetGuestEmailUseCase> profileManagerGetGuestEmailProvider;

    private OrionOneClickPaymentDomainModule_ProvideGetGuestEmailUseCase$orion_payments_releaseFactory(OrionOneClickPaymentDomainModule orionOneClickPaymentDomainModule, j<OrionProfileManagerGetGuestEmailUseCase> jVar) {
        this.module = orionOneClickPaymentDomainModule;
        this.profileManagerGetGuestEmailProvider = jVar;
    }

    public static OrionOneClickPaymentDomainModule_ProvideGetGuestEmailUseCase$orion_payments_releaseFactory create(OrionOneClickPaymentDomainModule orionOneClickPaymentDomainModule, j<OrionProfileManagerGetGuestEmailUseCase> jVar) {
        return new OrionOneClickPaymentDomainModule_ProvideGetGuestEmailUseCase$orion_payments_releaseFactory(orionOneClickPaymentDomainModule, jVar);
    }

    public static OrionGetGuestEmailUseCase provideGetGuestEmailUseCase$orion_payments_release(OrionOneClickPaymentDomainModule orionOneClickPaymentDomainModule, OrionProfileManagerGetGuestEmailUseCase orionProfileManagerGetGuestEmailUseCase) {
        return (OrionGetGuestEmailUseCase) i.e(orionOneClickPaymentDomainModule.provideGetGuestEmailUseCase$orion_payments_release(orionProfileManagerGetGuestEmailUseCase));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionGetGuestEmailUseCase m31get() {
        return provideGetGuestEmailUseCase$orion_payments_release(this.module, (OrionProfileManagerGetGuestEmailUseCase) this.profileManagerGetGuestEmailProvider.get());
    }
}
