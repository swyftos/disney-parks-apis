package com.disney.wdpro.ma.orion.pam.payments.ui.one_click.di;

import android.content.Context;
import java.util.List;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class OrionPamOneClickPaymentDomainModule_ProvideCountryList$orion_pam_payments_releaseFactory implements e<List<com.disney.wdpro.support.international_phone_numbers.e>> {
    private final j<Context> contextProvider;
    private final OrionPamOneClickPaymentDomainModule module;

    private OrionPamOneClickPaymentDomainModule_ProvideCountryList$orion_pam_payments_releaseFactory(OrionPamOneClickPaymentDomainModule orionPamOneClickPaymentDomainModule, j<Context> jVar) {
        this.module = orionPamOneClickPaymentDomainModule;
        this.contextProvider = jVar;
    }

    public static OrionPamOneClickPaymentDomainModule_ProvideCountryList$orion_pam_payments_releaseFactory create(OrionPamOneClickPaymentDomainModule orionPamOneClickPaymentDomainModule, j<Context> jVar) {
        return new OrionPamOneClickPaymentDomainModule_ProvideCountryList$orion_pam_payments_releaseFactory(orionPamOneClickPaymentDomainModule, jVar);
    }

    public static List<com.disney.wdpro.support.international_phone_numbers.e> provideCountryList$orion_pam_payments_release(OrionPamOneClickPaymentDomainModule orionPamOneClickPaymentDomainModule, Context context) {
        return (List) i.e(orionPamOneClickPaymentDomainModule.provideCountryList$orion_pam_payments_release(context));
    }

    public List<com.disney.wdpro.support.international_phone_numbers.e> get() {
        return provideCountryList$orion_pam_payments_release(this.module, (Context) this.contextProvider.get());
    }
}
