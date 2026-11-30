package com.disney.wdpro.ma.orion.ui.legal.di;

import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionScreenContentRepository;
import com.disney.wdpro.ma.orion.cms.dynamicdata.legal.OrionLegalDetailsScreenContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.legal.OrionLegalDetailsScreenContentRepository;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionLegalDetailsModule_ProvideScreenContentRepository$orion_ui_releaseFactory implements e<OrionScreenContentRepository<OrionLegalDetailsScreenContent>> {
    private final j<OrionLegalDetailsScreenContentRepository> legalDetailsRepositoryProvider;
    private final OrionLegalDetailsModule module;

    private OrionLegalDetailsModule_ProvideScreenContentRepository$orion_ui_releaseFactory(OrionLegalDetailsModule orionLegalDetailsModule, j<OrionLegalDetailsScreenContentRepository> jVar) {
        this.module = orionLegalDetailsModule;
        this.legalDetailsRepositoryProvider = jVar;
    }

    public static OrionLegalDetailsModule_ProvideScreenContentRepository$orion_ui_releaseFactory create(OrionLegalDetailsModule orionLegalDetailsModule, j<OrionLegalDetailsScreenContentRepository> jVar) {
        return new OrionLegalDetailsModule_ProvideScreenContentRepository$orion_ui_releaseFactory(orionLegalDetailsModule, jVar);
    }

    public static OrionScreenContentRepository<OrionLegalDetailsScreenContent> provideScreenContentRepository$orion_ui_release(OrionLegalDetailsModule orionLegalDetailsModule, OrionLegalDetailsScreenContentRepository orionLegalDetailsScreenContentRepository) {
        return (OrionScreenContentRepository) i.e(orionLegalDetailsModule.provideScreenContentRepository$orion_ui_release(orionLegalDetailsScreenContentRepository));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionScreenContentRepository<OrionLegalDetailsScreenContent> m464get() {
        return provideScreenContentRepository$orion_ui_release(this.module, (OrionLegalDetailsScreenContentRepository) this.legalDetailsRepositoryProvider.get());
    }
}
