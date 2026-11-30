package com.disney.wdpro.ma.detail.cms.dynamicdata.di;

import com.disney.wdpro.dash.couchbase.w;
import com.disney.wdpro.ma.support.couchbase.MagicAccessDocumentDatabase;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
public final class MADetailDynamicDataModule_ProvidesDocumentDatabase$ma_detail_cms_releaseFactory implements e<MagicAccessDocumentDatabase> {
    private final j<w> databaseProvider;
    private final MADetailDynamicDataModule module;

    private MADetailDynamicDataModule_ProvidesDocumentDatabase$ma_detail_cms_releaseFactory(MADetailDynamicDataModule mADetailDynamicDataModule, j<w> jVar) {
        this.module = mADetailDynamicDataModule;
        this.databaseProvider = jVar;
    }

    public static MADetailDynamicDataModule_ProvidesDocumentDatabase$ma_detail_cms_releaseFactory create(MADetailDynamicDataModule mADetailDynamicDataModule, j<w> jVar) {
        return new MADetailDynamicDataModule_ProvidesDocumentDatabase$ma_detail_cms_releaseFactory(mADetailDynamicDataModule, jVar);
    }

    public static MagicAccessDocumentDatabase providesDocumentDatabase$ma_detail_cms_release(MADetailDynamicDataModule mADetailDynamicDataModule, w wVar) {
        return (MagicAccessDocumentDatabase) i.e(mADetailDynamicDataModule.providesDocumentDatabase$ma_detail_cms_release(wVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MagicAccessDocumentDatabase m10get() {
        return providesDocumentDatabase$ma_detail_cms_release(this.module, (w) this.databaseProvider.get());
    }
}
