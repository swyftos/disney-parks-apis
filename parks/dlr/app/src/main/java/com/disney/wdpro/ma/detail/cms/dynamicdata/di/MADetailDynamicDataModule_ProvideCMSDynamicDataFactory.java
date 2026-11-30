package com.disney.wdpro.ma.detail.cms.dynamicdata.di;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.dash.couchbase.w;
import com.disney.wdpro.ma.detail.cms.dynamicdata.MADetailCMSDocument;
import com.disney.wdpro.ma.detail.cms.dynamicdata.MADetailCouchbaseChannel;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicDataChangeNotifier;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
public final class MADetailDynamicDataModule_ProvideCMSDynamicDataFactory implements e<MagicAccessDynamicData<MADetailCMSDocument>> {
    private final j<MADetailCouchbaseChannel> channelProvider;
    private final j<o> crashHelperProvider;
    private final j<w> databaseProvider;
    private final j<String> documentIdSlugProvider;
    private final j<MagicAccessDynamicDataChangeNotifier<MADetailCMSDocument>> dynamicDataChangeNotifierProvider;
    private final MADetailDynamicDataModule module;

    private MADetailDynamicDataModule_ProvideCMSDynamicDataFactory(MADetailDynamicDataModule mADetailDynamicDataModule, j<w> jVar, j<MADetailCouchbaseChannel> jVar2, j<o> jVar3, j<String> jVar4, j<MagicAccessDynamicDataChangeNotifier<MADetailCMSDocument>> jVar5) {
        this.module = mADetailDynamicDataModule;
        this.databaseProvider = jVar;
        this.channelProvider = jVar2;
        this.crashHelperProvider = jVar3;
        this.documentIdSlugProvider = jVar4;
        this.dynamicDataChangeNotifierProvider = jVar5;
    }

    public static MADetailDynamicDataModule_ProvideCMSDynamicDataFactory create(MADetailDynamicDataModule mADetailDynamicDataModule, j<w> jVar, j<MADetailCouchbaseChannel> jVar2, j<o> jVar3, j<String> jVar4, j<MagicAccessDynamicDataChangeNotifier<MADetailCMSDocument>> jVar5) {
        return new MADetailDynamicDataModule_ProvideCMSDynamicDataFactory(mADetailDynamicDataModule, jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static MagicAccessDynamicData<MADetailCMSDocument> provideCMSDynamicData(MADetailDynamicDataModule mADetailDynamicDataModule, w wVar, MADetailCouchbaseChannel mADetailCouchbaseChannel, o oVar, String str, MagicAccessDynamicDataChangeNotifier<MADetailCMSDocument> magicAccessDynamicDataChangeNotifier) {
        return (MagicAccessDynamicData) i.e(mADetailDynamicDataModule.provideCMSDynamicData(wVar, mADetailCouchbaseChannel, oVar, str, magicAccessDynamicDataChangeNotifier));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MagicAccessDynamicData<MADetailCMSDocument> m9get() {
        return provideCMSDynamicData(this.module, (w) this.databaseProvider.get(), (MADetailCouchbaseChannel) this.channelProvider.get(), (o) this.crashHelperProvider.get(), (String) this.documentIdSlugProvider.get(), (MagicAccessDynamicDataChangeNotifier) this.dynamicDataChangeNotifierProvider.get());
    }
}
