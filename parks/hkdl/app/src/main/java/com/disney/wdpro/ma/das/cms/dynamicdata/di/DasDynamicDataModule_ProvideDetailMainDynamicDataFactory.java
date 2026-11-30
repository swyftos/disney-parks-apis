package com.disney.wdpro.ma.das.cms.dynamicdata.di;

import com.disney.wdpro.ma.das.cms.dynamicdata.DasDetailMainDocument;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicDataChangeNotifier;
import dl0.e;
import dl0.j;
import ep.i;
import ep.w;
import qm.n;

/* JADX INFO: loaded from: hkdl-dex\classes15.dex */
public final class DasDynamicDataModule_ProvideDetailMainDynamicDataFactory implements e<MagicAccessDynamicData<DasDetailMainDocument>> {
    private final j<i> channelProvider;
    private final j<n> crashHelperProvider;
    private final j<w> databaseProvider;
    private final j<String> documentIdSlugProvider;
    private final j<MagicAccessDynamicDataChangeNotifier<DasDetailMainDocument>> dynamicDataChangeNotifierProvider;
    private final DasDynamicDataModule module;

    private DasDynamicDataModule_ProvideDetailMainDynamicDataFactory(DasDynamicDataModule dasDynamicDataModule, j<w> jVar, j<i> jVar2, j<n> jVar3, j<String> jVar4, j<MagicAccessDynamicDataChangeNotifier<DasDetailMainDocument>> jVar5) {
        this.module = dasDynamicDataModule;
        this.databaseProvider = jVar;
        this.channelProvider = jVar2;
        this.crashHelperProvider = jVar3;
        this.documentIdSlugProvider = jVar4;
        this.dynamicDataChangeNotifierProvider = jVar5;
    }

    public static DasDynamicDataModule_ProvideDetailMainDynamicDataFactory create(DasDynamicDataModule dasDynamicDataModule, j<w> jVar, j<i> jVar2, j<n> jVar3, j<String> jVar4, j<MagicAccessDynamicDataChangeNotifier<DasDetailMainDocument>> jVar5) {
        return new DasDynamicDataModule_ProvideDetailMainDynamicDataFactory(dasDynamicDataModule, jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static MagicAccessDynamicData<DasDetailMainDocument> provideDetailMainDynamicData(DasDynamicDataModule dasDynamicDataModule, w wVar, i iVar, n nVar, String str, MagicAccessDynamicDataChangeNotifier<DasDetailMainDocument> magicAccessDynamicDataChangeNotifier) {
        return (MagicAccessDynamicData) dl0.i.e(dasDynamicDataModule.provideDetailMainDynamicData(wVar, iVar, nVar, str, magicAccessDynamicDataChangeNotifier));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MagicAccessDynamicData<DasDetailMainDocument> m26get() {
        return provideDetailMainDynamicData(this.module, (w) this.databaseProvider.get(), (i) this.channelProvider.get(), (n) this.crashHelperProvider.get(), (String) this.documentIdSlugProvider.get(), (MagicAccessDynamicDataChangeNotifier) this.dynamicDataChangeNotifierProvider.get());
    }
}
