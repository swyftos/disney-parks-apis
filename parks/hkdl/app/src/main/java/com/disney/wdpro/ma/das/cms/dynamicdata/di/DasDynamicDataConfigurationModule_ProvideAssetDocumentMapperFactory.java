package com.disney.wdpro.ma.das.cms.dynamicdata.di;

import android.content.Context;
import com.disney.wdpro.ma.assets.adapter.MADefaultAssetDocumentToAssetTypeMapper;
import com.disney.wdpro.ma.das.cms.dynamicdata.DasCMSDocument;
import dl0.e;
import dl0.i;
import dl0.j;
import qm.n;

/* JADX INFO: loaded from: hkdl-dex\classes15.dex */
public final class DasDynamicDataConfigurationModule_ProvideAssetDocumentMapperFactory implements e<MADefaultAssetDocumentToAssetTypeMapper<DasCMSDocument>> {
    private final j<Context> contextProvider;
    private final j<n> crashHelperProvider;
    private final DasDynamicDataConfigurationModule module;

    private DasDynamicDataConfigurationModule_ProvideAssetDocumentMapperFactory(DasDynamicDataConfigurationModule dasDynamicDataConfigurationModule, j<Context> jVar, j<n> jVar2) {
        this.module = dasDynamicDataConfigurationModule;
        this.contextProvider = jVar;
        this.crashHelperProvider = jVar2;
    }

    public static DasDynamicDataConfigurationModule_ProvideAssetDocumentMapperFactory create(DasDynamicDataConfigurationModule dasDynamicDataConfigurationModule, j<Context> jVar, j<n> jVar2) {
        return new DasDynamicDataConfigurationModule_ProvideAssetDocumentMapperFactory(dasDynamicDataConfigurationModule, jVar, jVar2);
    }

    public static MADefaultAssetDocumentToAssetTypeMapper<DasCMSDocument> provideAssetDocumentMapper(DasDynamicDataConfigurationModule dasDynamicDataConfigurationModule, Context context, n nVar) {
        return (MADefaultAssetDocumentToAssetTypeMapper) i.e(dasDynamicDataConfigurationModule.provideAssetDocumentMapper(context, nVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MADefaultAssetDocumentToAssetTypeMapper<DasCMSDocument> m17get() {
        return provideAssetDocumentMapper(this.module, (Context) this.contextProvider.get(), (n) this.crashHelperProvider.get());
    }
}
