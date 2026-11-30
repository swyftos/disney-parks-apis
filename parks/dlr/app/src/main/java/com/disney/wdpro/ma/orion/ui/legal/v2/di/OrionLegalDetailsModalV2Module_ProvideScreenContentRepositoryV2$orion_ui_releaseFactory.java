package com.disney.wdpro.ma.orion.ui.legal.v2.di;

import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionScreenContentRepository;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.legal.OrionGenieLegalDetailsScreenContentRepositoryV2;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.legal.OrionGenieLegalDetailsScreenContentV2;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionLegalDetailsModalV2Module_ProvideScreenContentRepositoryV2$orion_ui_releaseFactory implements e<OrionScreenContentRepository<OrionGenieLegalDetailsScreenContentV2>> {
    private final j<OrionGenieLegalDetailsScreenContentRepositoryV2> legalDetailsRepositoryV2Provider;
    private final OrionLegalDetailsModalV2Module module;

    private OrionLegalDetailsModalV2Module_ProvideScreenContentRepositoryV2$orion_ui_releaseFactory(OrionLegalDetailsModalV2Module orionLegalDetailsModalV2Module, j<OrionGenieLegalDetailsScreenContentRepositoryV2> jVar) {
        this.module = orionLegalDetailsModalV2Module;
        this.legalDetailsRepositoryV2Provider = jVar;
    }

    public static OrionLegalDetailsModalV2Module_ProvideScreenContentRepositoryV2$orion_ui_releaseFactory create(OrionLegalDetailsModalV2Module orionLegalDetailsModalV2Module, j<OrionGenieLegalDetailsScreenContentRepositoryV2> jVar) {
        return new OrionLegalDetailsModalV2Module_ProvideScreenContentRepositoryV2$orion_ui_releaseFactory(orionLegalDetailsModalV2Module, jVar);
    }

    public static OrionScreenContentRepository<OrionGenieLegalDetailsScreenContentV2> provideScreenContentRepositoryV2$orion_ui_release(OrionLegalDetailsModalV2Module orionLegalDetailsModalV2Module, OrionGenieLegalDetailsScreenContentRepositoryV2 orionGenieLegalDetailsScreenContentRepositoryV2) {
        return (OrionScreenContentRepository) i.e(orionLegalDetailsModalV2Module.provideScreenContentRepositoryV2$orion_ui_release(orionGenieLegalDetailsScreenContentRepositoryV2));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionScreenContentRepository<OrionGenieLegalDetailsScreenContentV2> m472get() {
        return provideScreenContentRepositoryV2$orion_ui_release(this.module, (OrionGenieLegalDetailsScreenContentRepositoryV2) this.legalDetailsRepositoryV2Provider.get());
    }
}
