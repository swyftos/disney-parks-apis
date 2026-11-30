package com.disney.wdpro.ma.orion.payments.ui.one_click.di;

import android.content.Context;
import java.util.List;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes10.dex */
public final class OrionOneClickPaymentDomainModule_ProvideCountryList$orion_payments_releaseFactory implements e<List<com.disney.wdpro.support.international_phone_numbers.e>> {
    private final j<Context> contextProvider;
    private final OrionOneClickPaymentDomainModule module;

    private OrionOneClickPaymentDomainModule_ProvideCountryList$orion_payments_releaseFactory(OrionOneClickPaymentDomainModule orionOneClickPaymentDomainModule, j<Context> jVar) {
        this.module = orionOneClickPaymentDomainModule;
        this.contextProvider = jVar;
    }

    public static OrionOneClickPaymentDomainModule_ProvideCountryList$orion_payments_releaseFactory create(OrionOneClickPaymentDomainModule orionOneClickPaymentDomainModule, j<Context> jVar) {
        return new OrionOneClickPaymentDomainModule_ProvideCountryList$orion_payments_releaseFactory(orionOneClickPaymentDomainModule, jVar);
    }

    public static List<com.disney.wdpro.support.international_phone_numbers.e> provideCountryList$orion_payments_release(OrionOneClickPaymentDomainModule orionOneClickPaymentDomainModule, Context context) {
        return (List) i.e(orionOneClickPaymentDomainModule.provideCountryList$orion_payments_release(context));
    }

    public List<com.disney.wdpro.support.international_phone_numbers.e> get() {
        return provideCountryList$orion_payments_release(this.module, (Context) this.contextProvider.get());
    }
}
