package com.disney.wdpro.ma.support.legal.ui;

import com.disney.wdpro.ma.support.couchbase.dynamicdata.MAScreenContentRepository;
import com.disney.wdpro.ma.support.legal.ui.adapter.MALegalDetailsViewItemsFactory;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes6.dex */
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
    public MALegalDetailsViewModel m9get() {
        return newInstance((MALegalDetailsViewItemsFactory) this.viewItemsFactoryProvider.get(), (MAScreenContentRepository) this.screenContentRepositoryProvider.get());
    }
}
