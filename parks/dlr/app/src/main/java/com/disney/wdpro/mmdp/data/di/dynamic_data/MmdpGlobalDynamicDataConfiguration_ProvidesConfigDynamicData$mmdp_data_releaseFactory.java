package com.disney.wdpro.mmdp.data.di.dynamic_data;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.mmdp.data.common.couchbase.MmdpCouchbaseChannel;
import com.disney.wdpro.mmdp.data.common.couchbase.MmdpDocumentDatabase;
import com.disney.wdpro.mmdp.data.dynamic_data.MmdpDynamicData;
import com.disney.wdpro.mmdp.data.dynamic_data.MmdpDynamicDataChangeNotifier;
import com.disney.wdpro.mmdp.data.dynamic_data.config.MmdpConfigDocument;
import com.google.gson.Gson;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
public final class MmdpGlobalDynamicDataConfiguration_ProvidesConfigDynamicData$mmdp_data_releaseFactory implements e<MmdpDynamicData<MmdpConfigDocument>> {
    private final j<MmdpCouchbaseChannel> channelProvider;
    private final j<o> crashHelperProvider;
    private final j<MmdpDocumentDatabase> documentDatabaseProvider;
    private final j<String> documentIdProvider;
    private final j<MmdpDynamicDataChangeNotifier<MmdpConfigDocument>> dynamicDataChangeNotifierProvider;
    private final j<Gson> gsonProvider;
    private final MmdpGlobalDynamicDataConfiguration module;

    private MmdpGlobalDynamicDataConfiguration_ProvidesConfigDynamicData$mmdp_data_releaseFactory(MmdpGlobalDynamicDataConfiguration mmdpGlobalDynamicDataConfiguration, j<MmdpDocumentDatabase> jVar, j<MmdpCouchbaseChannel> jVar2, j<o> jVar3, j<Gson> jVar4, j<String> jVar5, j<MmdpDynamicDataChangeNotifier<MmdpConfigDocument>> jVar6) {
        this.module = mmdpGlobalDynamicDataConfiguration;
        this.documentDatabaseProvider = jVar;
        this.channelProvider = jVar2;
        this.crashHelperProvider = jVar3;
        this.gsonProvider = jVar4;
        this.documentIdProvider = jVar5;
        this.dynamicDataChangeNotifierProvider = jVar6;
    }

    public static MmdpGlobalDynamicDataConfiguration_ProvidesConfigDynamicData$mmdp_data_releaseFactory create(MmdpGlobalDynamicDataConfiguration mmdpGlobalDynamicDataConfiguration, j<MmdpDocumentDatabase> jVar, j<MmdpCouchbaseChannel> jVar2, j<o> jVar3, j<Gson> jVar4, j<String> jVar5, j<MmdpDynamicDataChangeNotifier<MmdpConfigDocument>> jVar6) {
        return new MmdpGlobalDynamicDataConfiguration_ProvidesConfigDynamicData$mmdp_data_releaseFactory(mmdpGlobalDynamicDataConfiguration, jVar, jVar2, jVar3, jVar4, jVar5, jVar6);
    }

    public static MmdpDynamicData<MmdpConfigDocument> providesConfigDynamicData$mmdp_data_release(MmdpGlobalDynamicDataConfiguration mmdpGlobalDynamicDataConfiguration, MmdpDocumentDatabase mmdpDocumentDatabase, MmdpCouchbaseChannel mmdpCouchbaseChannel, o oVar, Gson gson, String str, MmdpDynamicDataChangeNotifier<MmdpConfigDocument> mmdpDynamicDataChangeNotifier) {
        return (MmdpDynamicData) i.e(mmdpGlobalDynamicDataConfiguration.providesConfigDynamicData$mmdp_data_release(mmdpDocumentDatabase, mmdpCouchbaseChannel, oVar, gson, str, mmdpDynamicDataChangeNotifier));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MmdpDynamicData<MmdpConfigDocument> m73get() {
        return providesConfigDynamicData$mmdp_data_release(this.module, (MmdpDocumentDatabase) this.documentDatabaseProvider.get(), (MmdpCouchbaseChannel) this.channelProvider.get(), (o) this.crashHelperProvider.get(), (Gson) this.gsonProvider.get(), (String) this.documentIdProvider.get(), (MmdpDynamicDataChangeNotifier) this.dynamicDataChangeNotifierProvider.get());
    }
}
