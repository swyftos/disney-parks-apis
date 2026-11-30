package com.disney.wdpro.ma.orion.pam.payments.di;

import com.disney.wdpro.ma.orion.pam.payments.data.payment.OrionPamPaymentMethodRepositoryMock;
import com.disney.wdpro.ma.orion.pam.payments.domain.OrionPamPaymentMethodRepository;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class OrionPamPaymentFragmentModule_ProvideOrionPamPaymentRepository$orion_pam_payments_releaseFactory implements e<OrionPamPaymentMethodRepository> {
    private final OrionPamPaymentFragmentModule module;
    private final j<OrionPamPaymentMethodRepositoryMock> orionPamPaymentMethodRepositoryMockProvider;

    private OrionPamPaymentFragmentModule_ProvideOrionPamPaymentRepository$orion_pam_payments_releaseFactory(OrionPamPaymentFragmentModule orionPamPaymentFragmentModule, j<OrionPamPaymentMethodRepositoryMock> jVar) {
        this.module = orionPamPaymentFragmentModule;
        this.orionPamPaymentMethodRepositoryMockProvider = jVar;
    }

    public static OrionPamPaymentFragmentModule_ProvideOrionPamPaymentRepository$orion_pam_payments_releaseFactory create(OrionPamPaymentFragmentModule orionPamPaymentFragmentModule, j<OrionPamPaymentMethodRepositoryMock> jVar) {
        return new OrionPamPaymentFragmentModule_ProvideOrionPamPaymentRepository$orion_pam_payments_releaseFactory(orionPamPaymentFragmentModule, jVar);
    }

    public static OrionPamPaymentMethodRepository provideOrionPamPaymentRepository$orion_pam_payments_release(OrionPamPaymentFragmentModule orionPamPaymentFragmentModule, OrionPamPaymentMethodRepositoryMock orionPamPaymentMethodRepositoryMock) {
        return (OrionPamPaymentMethodRepository) i.e(orionPamPaymentFragmentModule.provideOrionPamPaymentRepository$orion_pam_payments_release(orionPamPaymentMethodRepositoryMock));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionPamPaymentMethodRepository m133get() {
        return provideOrionPamPaymentRepository$orion_pam_payments_release(this.module, (OrionPamPaymentMethodRepositoryMock) this.orionPamPaymentMethodRepositoryMockProvider.get());
    }
}
