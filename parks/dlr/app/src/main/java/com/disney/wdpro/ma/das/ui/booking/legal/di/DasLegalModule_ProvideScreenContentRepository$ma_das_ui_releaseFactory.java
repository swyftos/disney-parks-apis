package com.disney.wdpro.ma.das.ui.booking.legal.di;

import com.disney.wdpro.ma.das.cms.dynamicdata.legal.DasLegalScreenContentRepository;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MAScreenContentRepository;
import com.disney.wdpro.ma.support.legal.ui.MALegalDetailsScreenContent;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
public final class DasLegalModule_ProvideScreenContentRepository$ma_das_ui_releaseFactory implements e<MAScreenContentRepository<MALegalDetailsScreenContent>> {
    private final DasLegalModule module;
    private final j<DasLegalScreenContentRepository> repositoryProvider;

    private DasLegalModule_ProvideScreenContentRepository$ma_das_ui_releaseFactory(DasLegalModule dasLegalModule, j<DasLegalScreenContentRepository> jVar) {
        this.module = dasLegalModule;
        this.repositoryProvider = jVar;
    }

    public static DasLegalModule_ProvideScreenContentRepository$ma_das_ui_releaseFactory create(DasLegalModule dasLegalModule, j<DasLegalScreenContentRepository> jVar) {
        return new DasLegalModule_ProvideScreenContentRepository$ma_das_ui_releaseFactory(dasLegalModule, jVar);
    }

    public static MAScreenContentRepository<MALegalDetailsScreenContent> provideScreenContentRepository$ma_das_ui_release(DasLegalModule dasLegalModule, DasLegalScreenContentRepository dasLegalScreenContentRepository) {
        return (MAScreenContentRepository) i.e(dasLegalModule.provideScreenContentRepository$ma_das_ui_release(dasLegalScreenContentRepository));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAScreenContentRepository<MALegalDetailsScreenContent> m40get() {
        return provideScreenContentRepository$ma_das_ui_release(this.module, (DasLegalScreenContentRepository) this.repositoryProvider.get());
    }
}
