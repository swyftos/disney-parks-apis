package com.disney.wdpro.ma.orion.ui.pam.confirmation.di;

import com.disney.wdpro.ma.orion.ui.pam.confirmation.content.OrionPamPaymentConfirmedScreenContent;
import com.disney.wdpro.ma.orion.ui.pam.confirmation.content.OrionPamPaymentConfirmedScreenContentRepository;
import com.disney.wdpro.ma.support.couchbase.MAScreenContentSuspendRepository;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionPamPaymentConfirmedFragmentModule_ProvideScreenContentRepository$orion_ui_releaseFactory implements e<MAScreenContentSuspendRepository<OrionPamPaymentConfirmedScreenContent>> {
    private final OrionPamPaymentConfirmedFragmentModule module;
    private final j<OrionPamPaymentConfirmedScreenContentRepository> screenContentRepositoryProvider;

    private OrionPamPaymentConfirmedFragmentModule_ProvideScreenContentRepository$orion_ui_releaseFactory(OrionPamPaymentConfirmedFragmentModule orionPamPaymentConfirmedFragmentModule, j<OrionPamPaymentConfirmedScreenContentRepository> jVar) {
        this.module = orionPamPaymentConfirmedFragmentModule;
        this.screenContentRepositoryProvider = jVar;
    }

    public static OrionPamPaymentConfirmedFragmentModule_ProvideScreenContentRepository$orion_ui_releaseFactory create(OrionPamPaymentConfirmedFragmentModule orionPamPaymentConfirmedFragmentModule, j<OrionPamPaymentConfirmedScreenContentRepository> jVar) {
        return new OrionPamPaymentConfirmedFragmentModule_ProvideScreenContentRepository$orion_ui_releaseFactory(orionPamPaymentConfirmedFragmentModule, jVar);
    }

    public static MAScreenContentSuspendRepository<OrionPamPaymentConfirmedScreenContent> provideScreenContentRepository$orion_ui_release(OrionPamPaymentConfirmedFragmentModule orionPamPaymentConfirmedFragmentModule, OrionPamPaymentConfirmedScreenContentRepository orionPamPaymentConfirmedScreenContentRepository) {
        return (MAScreenContentSuspendRepository) i.e(orionPamPaymentConfirmedFragmentModule.provideScreenContentRepository$orion_ui_release(orionPamPaymentConfirmedScreenContentRepository));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAScreenContentSuspendRepository<OrionPamPaymentConfirmedScreenContent> m545get() {
        return provideScreenContentRepository$orion_ui_release(this.module, (OrionPamPaymentConfirmedScreenContentRepository) this.screenContentRepositoryProvider.get());
    }
}
