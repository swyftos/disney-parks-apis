package com.disney.wdpro.ma.orion.cms.dynamicdata.di;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.dash.couchbase.w;
import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionCouchbaseChannel;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.bundle_banner.OrionCMSBundleBannerDocument;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicDataChangeNotifier;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class OrionDynamicDataModule_ProvideCMSBundleBannerDynamicDataFactory implements e<MagicAccessDynamicData<OrionCMSBundleBannerDocument>> {
    private final j<OrionCouchbaseChannel> channelProvider;
    private final j<o> crashHelperProvider;
    private final j<w> databaseProvider;
    private final j<String> documentIdSlugProvider;
    private final j<MagicAccessDynamicDataChangeNotifier<OrionCMSBundleBannerDocument>> dynamicDataChangeNotifierProvider;
    private final OrionDynamicDataModule module;

    private OrionDynamicDataModule_ProvideCMSBundleBannerDynamicDataFactory(OrionDynamicDataModule orionDynamicDataModule, j<w> jVar, j<OrionCouchbaseChannel> jVar2, j<o> jVar3, j<String> jVar4, j<MagicAccessDynamicDataChangeNotifier<OrionCMSBundleBannerDocument>> jVar5) {
        this.module = orionDynamicDataModule;
        this.databaseProvider = jVar;
        this.channelProvider = jVar2;
        this.crashHelperProvider = jVar3;
        this.documentIdSlugProvider = jVar4;
        this.dynamicDataChangeNotifierProvider = jVar5;
    }

    public static OrionDynamicDataModule_ProvideCMSBundleBannerDynamicDataFactory create(OrionDynamicDataModule orionDynamicDataModule, j<w> jVar, j<OrionCouchbaseChannel> jVar2, j<o> jVar3, j<String> jVar4, j<MagicAccessDynamicDataChangeNotifier<OrionCMSBundleBannerDocument>> jVar5) {
        return new OrionDynamicDataModule_ProvideCMSBundleBannerDynamicDataFactory(orionDynamicDataModule, jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static MagicAccessDynamicData<OrionCMSBundleBannerDocument> provideCMSBundleBannerDynamicData(OrionDynamicDataModule orionDynamicDataModule, w wVar, OrionCouchbaseChannel orionCouchbaseChannel, o oVar, String str, MagicAccessDynamicDataChangeNotifier<OrionCMSBundleBannerDocument> magicAccessDynamicDataChangeNotifier) {
        return (MagicAccessDynamicData) i.e(orionDynamicDataModule.provideCMSBundleBannerDynamicData(wVar, orionCouchbaseChannel, oVar, str, magicAccessDynamicDataChangeNotifier));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MagicAccessDynamicData<OrionCMSBundleBannerDocument> m103get() {
        return provideCMSBundleBannerDynamicData(this.module, (w) this.databaseProvider.get(), (OrionCouchbaseChannel) this.channelProvider.get(), (o) this.crashHelperProvider.get(), (String) this.documentIdSlugProvider.get(), (MagicAccessDynamicDataChangeNotifier) this.dynamicDataChangeNotifierProvider.get());
    }
}
