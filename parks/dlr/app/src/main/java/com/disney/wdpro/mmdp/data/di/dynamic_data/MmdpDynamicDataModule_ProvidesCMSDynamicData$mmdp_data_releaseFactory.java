package com.disney.wdpro.mmdp.data.di.dynamic_data;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.mmdp.data.common.couchbase.MmdpCouchbaseChannel;
import com.disney.wdpro.mmdp.data.common.couchbase.MmdpDocumentDatabase;
import com.disney.wdpro.mmdp.data.dynamic_data.MmdpDynamicData;
import com.disney.wdpro.mmdp.data.dynamic_data.MmdpDynamicDataChangeNotifier;
import com.disney.wdpro.mmdp.data.dynamic_data.cms.MmdpCMSDocument;
import com.google.gson.Gson;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
public final class MmdpDynamicDataModule_ProvidesCMSDynamicData$mmdp_data_releaseFactory implements e<MmdpDynamicData<MmdpCMSDocument>> {
    private final j<MmdpCouchbaseChannel> channelProvider;
    private final j<o> crashHelperProvider;
    private final j<MmdpDocumentDatabase> documentDatabaseProvider;
    private final j<String> documentIdProvider;
    private final j<MmdpDynamicDataChangeNotifier<MmdpCMSDocument>> dynamicDataChangeNotifierProvider;
    private final j<Gson> gsonProvider;
    private final MmdpDynamicDataModule module;

    private MmdpDynamicDataModule_ProvidesCMSDynamicData$mmdp_data_releaseFactory(MmdpDynamicDataModule mmdpDynamicDataModule, j<MmdpDocumentDatabase> jVar, j<MmdpCouchbaseChannel> jVar2, j<o> jVar3, j<Gson> jVar4, j<String> jVar5, j<MmdpDynamicDataChangeNotifier<MmdpCMSDocument>> jVar6) {
        this.module = mmdpDynamicDataModule;
        this.documentDatabaseProvider = jVar;
        this.channelProvider = jVar2;
        this.crashHelperProvider = jVar3;
        this.gsonProvider = jVar4;
        this.documentIdProvider = jVar5;
        this.dynamicDataChangeNotifierProvider = jVar6;
    }

    public static MmdpDynamicDataModule_ProvidesCMSDynamicData$mmdp_data_releaseFactory create(MmdpDynamicDataModule mmdpDynamicDataModule, j<MmdpDocumentDatabase> jVar, j<MmdpCouchbaseChannel> jVar2, j<o> jVar3, j<Gson> jVar4, j<String> jVar5, j<MmdpDynamicDataChangeNotifier<MmdpCMSDocument>> jVar6) {
        return new MmdpDynamicDataModule_ProvidesCMSDynamicData$mmdp_data_releaseFactory(mmdpDynamicDataModule, jVar, jVar2, jVar3, jVar4, jVar5, jVar6);
    }

    public static MmdpDynamicData<MmdpCMSDocument> providesCMSDynamicData$mmdp_data_release(MmdpDynamicDataModule mmdpDynamicDataModule, MmdpDocumentDatabase mmdpDocumentDatabase, MmdpCouchbaseChannel mmdpCouchbaseChannel, o oVar, Gson gson, String str, MmdpDynamicDataChangeNotifier<MmdpCMSDocument> mmdpDynamicDataChangeNotifier) {
        return (MmdpDynamicData) i.e(mmdpDynamicDataModule.providesCMSDynamicData$mmdp_data_release(mmdpDocumentDatabase, mmdpCouchbaseChannel, oVar, gson, str, mmdpDynamicDataChangeNotifier));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MmdpDynamicData<MmdpCMSDocument> m72get() {
        return providesCMSDynamicData$mmdp_data_release(this.module, (MmdpDocumentDatabase) this.documentDatabaseProvider.get(), (MmdpCouchbaseChannel) this.channelProvider.get(), (o) this.crashHelperProvider.get(), (Gson) this.gsonProvider.get(), (String) this.documentIdProvider.get(), (MmdpDynamicDataChangeNotifier) this.dynamicDataChangeNotifierProvider.get());
    }
}
