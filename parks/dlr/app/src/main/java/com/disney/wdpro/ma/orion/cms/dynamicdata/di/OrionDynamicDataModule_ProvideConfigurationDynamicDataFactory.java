package com.disney.wdpro.ma.orion.cms.dynamicdata.di;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.dash.couchbase.w;
import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionCouchbaseChannel;
import com.disney.wdpro.ma.orion.cms.dynamicdata.configuration.OrionRawCmsConfiguration;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class OrionDynamicDataModule_ProvideConfigurationDynamicDataFactory implements e<MagicAccessDynamicData<OrionRawCmsConfiguration>> {
    private final j<OrionCouchbaseChannel> channelProvider;
    private final j<o> crashHelperProvider;
    private final j<w> databaseProvider;
    private final j<String> documentIdSlugProvider;
    private final OrionDynamicDataModule module;

    private OrionDynamicDataModule_ProvideConfigurationDynamicDataFactory(OrionDynamicDataModule orionDynamicDataModule, j<w> jVar, j<OrionCouchbaseChannel> jVar2, j<o> jVar3, j<String> jVar4) {
        this.module = orionDynamicDataModule;
        this.databaseProvider = jVar;
        this.channelProvider = jVar2;
        this.crashHelperProvider = jVar3;
        this.documentIdSlugProvider = jVar4;
    }

    public static OrionDynamicDataModule_ProvideConfigurationDynamicDataFactory create(OrionDynamicDataModule orionDynamicDataModule, j<w> jVar, j<OrionCouchbaseChannel> jVar2, j<o> jVar3, j<String> jVar4) {
        return new OrionDynamicDataModule_ProvideConfigurationDynamicDataFactory(orionDynamicDataModule, jVar, jVar2, jVar3, jVar4);
    }

    public static MagicAccessDynamicData<OrionRawCmsConfiguration> provideConfigurationDynamicData(OrionDynamicDataModule orionDynamicDataModule, w wVar, OrionCouchbaseChannel orionCouchbaseChannel, o oVar, String str) {
        return (MagicAccessDynamicData) i.e(orionDynamicDataModule.provideConfigurationDynamicData(wVar, orionCouchbaseChannel, oVar, str));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MagicAccessDynamicData<OrionRawCmsConfiguration> m117get() {
        return provideConfigurationDynamicData(this.module, (w) this.databaseProvider.get(), (OrionCouchbaseChannel) this.channelProvider.get(), (o) this.crashHelperProvider.get(), (String) this.documentIdSlugProvider.get());
    }
}
