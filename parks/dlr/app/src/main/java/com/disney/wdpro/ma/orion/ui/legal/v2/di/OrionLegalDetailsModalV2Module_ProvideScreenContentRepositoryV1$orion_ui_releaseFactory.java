package com.disney.wdpro.ma.orion.ui.legal.v2.di;

import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionScreenContentRepository;
import com.disney.wdpro.ma.orion.cms.dynamicdata.legal.OrionLegalDetailsScreenContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.legal.OrionLegalDetailsScreenContentRepository;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionLegalDetailsModalV2Module_ProvideScreenContentRepositoryV1$orion_ui_releaseFactory implements e<OrionScreenContentRepository<OrionLegalDetailsScreenContent>> {
    private final j<OrionLegalDetailsScreenContentRepository> legalDetailsRepositoryProvider;
    private final OrionLegalDetailsModalV2Module module;

    private OrionLegalDetailsModalV2Module_ProvideScreenContentRepositoryV1$orion_ui_releaseFactory(OrionLegalDetailsModalV2Module orionLegalDetailsModalV2Module, j<OrionLegalDetailsScreenContentRepository> jVar) {
        this.module = orionLegalDetailsModalV2Module;
        this.legalDetailsRepositoryProvider = jVar;
    }

    public static OrionLegalDetailsModalV2Module_ProvideScreenContentRepositoryV1$orion_ui_releaseFactory create(OrionLegalDetailsModalV2Module orionLegalDetailsModalV2Module, j<OrionLegalDetailsScreenContentRepository> jVar) {
        return new OrionLegalDetailsModalV2Module_ProvideScreenContentRepositoryV1$orion_ui_releaseFactory(orionLegalDetailsModalV2Module, jVar);
    }

    public static OrionScreenContentRepository<OrionLegalDetailsScreenContent> provideScreenContentRepositoryV1$orion_ui_release(OrionLegalDetailsModalV2Module orionLegalDetailsModalV2Module, OrionLegalDetailsScreenContentRepository orionLegalDetailsScreenContentRepository) {
        return (OrionScreenContentRepository) i.e(orionLegalDetailsModalV2Module.provideScreenContentRepositoryV1$orion_ui_release(orionLegalDetailsScreenContentRepository));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionScreenContentRepository<OrionLegalDetailsScreenContent> m471get() {
        return provideScreenContentRepositoryV1$orion_ui_release(this.module, (OrionLegalDetailsScreenContentRepository) this.legalDetailsRepositoryProvider.get());
    }
}
