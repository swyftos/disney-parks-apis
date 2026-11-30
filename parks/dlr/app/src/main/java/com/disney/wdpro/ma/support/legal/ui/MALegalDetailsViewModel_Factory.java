package com.disney.wdpro.ma.support.legal.ui;

import com.disney.wdpro.ma.support.couchbase.dynamicdata.MAScreenContentRepository;
import com.disney.wdpro.ma.support.legal.ui.adapter.MALegalDetailsViewItemsFactory;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes17.dex */
public final class MALegalDetailsViewModel_Factory implements e<MALegalDetailsViewModel> {
    private final j<MAScreenContentRepository<MALegalDetailsScreenContent>> screenContentRepositoryProvider;
    private final j<MALegalDetailsViewItemsFactory> viewItemsFactoryProvider;

    private MALegalDetailsViewModel_Factory(j<MALegalDetailsViewItemsFactory> jVar, j<MAScreenContentRepository<MALegalDetailsScreenContent>> jVar2) {
        this.viewItemsFactoryProvider = jVar;
        this.screenContentRepositoryProvider = jVar2;
    }

    public static MALegalDetailsViewModel_Factory create(j<MALegalDetailsViewItemsFactory> jVar, j<MAScreenContentRepository<MALegalDetailsScreenContent>> jVar2) {
        return new MALegalDetailsViewModel_Factory(jVar, jVar2);
    }

    public static MALegalDetailsViewModel newInstance(MALegalDetailsViewItemsFactory mALegalDetailsViewItemsFactory, MAScreenContentRepository<MALegalDetailsScreenContent> mAScreenContentRepository) {
        return new MALegalDetailsViewModel(mALegalDetailsViewItemsFactory, mAScreenContentRepository);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MALegalDetailsViewModel m23get() {
        return newInstance((MALegalDetailsViewItemsFactory) this.viewItemsFactoryProvider.get(), (MAScreenContentRepository) this.screenContentRepositoryProvider.get());
    }
}
