package com.disney.wdpro.ma.das.cms.dynamicdata.di;

import android.content.Context;
import android.content.SharedPreferences;
import com.disney.wdpro.ma.das.cms.dynamicdata.DasCMSDocument;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicDataChangeNotifier;
import dl0.e;
import dl0.j;
import ep.i;
import ep.w;
import qm.n;

/* JADX INFO: loaded from: hkdl-dex\classes15.dex */
public final class DasDynamicDataModule_ProvideCMSDynamicDataFactory implements e<MagicAccessDynamicData<DasCMSDocument>> {
    private final j<i> channelProvider;
    private final j<Context> contextProvider;
    private final j<n> crashHelperProvider;
    private final j<w> databaseProvider;
    private final j<String> documentIdSlugProvider;
    private final j<MagicAccessDynamicDataChangeNotifier<DasCMSDocument>> dynamicDataChangeNotifierProvider;
    private final j<Boolean> mockCMSEnabledProvider;
    private final DasDynamicDataModule module;
    private final j<SharedPreferences> sharedPreferencesProvider;

    private DasDynamicDataModule_ProvideCMSDynamicDataFactory(DasDynamicDataModule dasDynamicDataModule, j<Boolean> jVar, j<Context> jVar2, j<SharedPreferences> jVar3, j<w> jVar4, j<i> jVar5, j<n> jVar6, j<String> jVar7, j<MagicAccessDynamicDataChangeNotifier<DasCMSDocument>> jVar8) {
        this.module = dasDynamicDataModule;
        this.mockCMSEnabledProvider = jVar;
        this.contextProvider = jVar2;
        this.sharedPreferencesProvider = jVar3;
        this.databaseProvider = jVar4;
        this.channelProvider = jVar5;
        this.crashHelperProvider = jVar6;
        this.documentIdSlugProvider = jVar7;
        this.dynamicDataChangeNotifierProvider = jVar8;
    }

    public static DasDynamicDataModule_ProvideCMSDynamicDataFactory create(DasDynamicDataModule dasDynamicDataModule, j<Boolean> jVar, j<Context> jVar2, j<SharedPreferences> jVar3, j<w> jVar4, j<i> jVar5, j<n> jVar6, j<String> jVar7, j<MagicAccessDynamicDataChangeNotifier<DasCMSDocument>> jVar8) {
        return new DasDynamicDataModule_ProvideCMSDynamicDataFactory(dasDynamicDataModule, jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8);
    }

    public static MagicAccessDynamicData<DasCMSDocument> provideCMSDynamicData(DasDynamicDataModule dasDynamicDataModule, boolean z, Context context, SharedPreferences sharedPreferences, w wVar, i iVar, n nVar, String str, MagicAccessDynamicDataChangeNotifier<DasCMSDocument> magicAccessDynamicDataChangeNotifier) {
        return (MagicAccessDynamicData) dl0.i.e(dasDynamicDataModule.provideCMSDynamicData(z, context, sharedPreferences, wVar, iVar, nVar, str, magicAccessDynamicDataChangeNotifier));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MagicAccessDynamicData<DasCMSDocument> m23get() {
        return provideCMSDynamicData(this.module, ((Boolean) this.mockCMSEnabledProvider.get()).booleanValue(), (Context) this.contextProvider.get(), (SharedPreferences) this.sharedPreferencesProvider.get(), (w) this.databaseProvider.get(), (i) this.channelProvider.get(), (n) this.crashHelperProvider.get(), (String) this.documentIdSlugProvider.get(), (MagicAccessDynamicDataChangeNotifier) this.dynamicDataChangeNotifierProvider.get());
    }
}
