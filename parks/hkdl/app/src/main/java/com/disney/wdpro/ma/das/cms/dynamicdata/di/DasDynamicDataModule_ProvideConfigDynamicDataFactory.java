package com.disney.wdpro.ma.das.cms.dynamicdata.di;

import android.content.Context;
import android.content.SharedPreferences;
import com.disney.wdpro.ma.das.cms.dynamicdata.FdsConfigDocument;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicDataChangeNotifier;
import dl0.e;
import dl0.j;
import ep.i;
import ep.w;
import qm.n;

/* JADX INFO: loaded from: hkdl-dex\classes15.dex */
public final class DasDynamicDataModule_ProvideConfigDynamicDataFactory implements e<MagicAccessDynamicData<FdsConfigDocument>> {
    private final j<i> channelProvider;
    private final j<Context> contextProvider;
    private final j<n> crashHelperProvider;
    private final j<w> databaseProvider;
    private final j<String> documentIdSlugProvider;
    private final j<MagicAccessDynamicDataChangeNotifier<FdsConfigDocument>> dynamicDataChangeNotifierProvider;
    private final j<Boolean> mockConfigEnabledProvider;
    private final DasDynamicDataModule module;
    private final j<SharedPreferences> sharedPreferencesProvider;

    private DasDynamicDataModule_ProvideConfigDynamicDataFactory(DasDynamicDataModule dasDynamicDataModule, j<Boolean> jVar, j<Context> jVar2, j<SharedPreferences> jVar3, j<w> jVar4, j<i> jVar5, j<n> jVar6, j<String> jVar7, j<MagicAccessDynamicDataChangeNotifier<FdsConfigDocument>> jVar8) {
        this.module = dasDynamicDataModule;
        this.mockConfigEnabledProvider = jVar;
        this.contextProvider = jVar2;
        this.sharedPreferencesProvider = jVar3;
        this.databaseProvider = jVar4;
        this.channelProvider = jVar5;
        this.crashHelperProvider = jVar6;
        this.documentIdSlugProvider = jVar7;
        this.dynamicDataChangeNotifierProvider = jVar8;
    }

    public static DasDynamicDataModule_ProvideConfigDynamicDataFactory create(DasDynamicDataModule dasDynamicDataModule, j<Boolean> jVar, j<Context> jVar2, j<SharedPreferences> jVar3, j<w> jVar4, j<i> jVar5, j<n> jVar6, j<String> jVar7, j<MagicAccessDynamicDataChangeNotifier<FdsConfigDocument>> jVar8) {
        return new DasDynamicDataModule_ProvideConfigDynamicDataFactory(dasDynamicDataModule, jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8);
    }

    public static MagicAccessDynamicData<FdsConfigDocument> provideConfigDynamicData(DasDynamicDataModule dasDynamicDataModule, boolean z, Context context, SharedPreferences sharedPreferences, w wVar, i iVar, n nVar, String str, MagicAccessDynamicDataChangeNotifier<FdsConfigDocument> magicAccessDynamicDataChangeNotifier) {
        return (MagicAccessDynamicData) dl0.i.e(dasDynamicDataModule.provideConfigDynamicData(z, context, sharedPreferences, wVar, iVar, nVar, str, magicAccessDynamicDataChangeNotifier));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MagicAccessDynamicData<FdsConfigDocument> m24get() {
        return provideConfigDynamicData(this.module, ((Boolean) this.mockConfigEnabledProvider.get()).booleanValue(), (Context) this.contextProvider.get(), (SharedPreferences) this.sharedPreferencesProvider.get(), (w) this.databaseProvider.get(), (i) this.channelProvider.get(), (n) this.crashHelperProvider.get(), (String) this.documentIdSlugProvider.get(), (MagicAccessDynamicDataChangeNotifier) this.dynamicDataChangeNotifierProvider.get());
    }
}
