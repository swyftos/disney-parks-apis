package com.disney.wdpro.ma.orion.cms.dynamicdata.di;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.dash.couchbase.w;
import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionCouchbaseChannel;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.premier_important_details.OrionCMSPremierImportantDetailsDocument;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicDataChangeNotifier;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class OrionDynamicDataModule_ProvideCMSPremierImportantDetailsDynamicDataFactory implements e<MagicAccessDynamicData<OrionCMSPremierImportantDetailsDocument>> {
    private final j<OrionCouchbaseChannel> channelProvider;
    private final j<o> crashHelperProvider;
    private final j<w> databaseProvider;
    private final j<String> documentIdSlugProvider;
    private final j<MagicAccessDynamicDataChangeNotifier<OrionCMSPremierImportantDetailsDocument>> dynamicDataChangeNotifierProvider;
    private final OrionDynamicDataModule module;

    private OrionDynamicDataModule_ProvideCMSPremierImportantDetailsDynamicDataFactory(OrionDynamicDataModule orionDynamicDataModule, j<w> jVar, j<OrionCouchbaseChannel> jVar2, j<o> jVar3, j<String> jVar4, j<MagicAccessDynamicDataChangeNotifier<OrionCMSPremierImportantDetailsDocument>> jVar5) {
        this.module = orionDynamicDataModule;
        this.databaseProvider = jVar;
        this.channelProvider = jVar2;
        this.crashHelperProvider = jVar3;
        this.documentIdSlugProvider = jVar4;
        this.dynamicDataChangeNotifierProvider = jVar5;
    }

    public static OrionDynamicDataModule_ProvideCMSPremierImportantDetailsDynamicDataFactory create(OrionDynamicDataModule orionDynamicDataModule, j<w> jVar, j<OrionCouchbaseChannel> jVar2, j<o> jVar3, j<String> jVar4, j<MagicAccessDynamicDataChangeNotifier<OrionCMSPremierImportantDetailsDocument>> jVar5) {
        return new OrionDynamicDataModule_ProvideCMSPremierImportantDetailsDynamicDataFactory(orionDynamicDataModule, jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static MagicAccessDynamicData<OrionCMSPremierImportantDetailsDocument> provideCMSPremierImportantDetailsDynamicData(OrionDynamicDataModule orionDynamicDataModule, w wVar, OrionCouchbaseChannel orionCouchbaseChannel, o oVar, String str, MagicAccessDynamicDataChangeNotifier<OrionCMSPremierImportantDetailsDocument> magicAccessDynamicDataChangeNotifier) {
        return (MagicAccessDynamicData) i.e(orionDynamicDataModule.provideCMSPremierImportantDetailsDynamicData(wVar, orionCouchbaseChannel, oVar, str, magicAccessDynamicDataChangeNotifier));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MagicAccessDynamicData<OrionCMSPremierImportantDetailsDocument> m114get() {
        return provideCMSPremierImportantDetailsDynamicData(this.module, (w) this.databaseProvider.get(), (OrionCouchbaseChannel) this.channelProvider.get(), (o) this.crashHelperProvider.get(), (String) this.documentIdSlugProvider.get(), (MagicAccessDynamicDataChangeNotifier) this.dynamicDataChangeNotifierProvider.get());
    }
}
