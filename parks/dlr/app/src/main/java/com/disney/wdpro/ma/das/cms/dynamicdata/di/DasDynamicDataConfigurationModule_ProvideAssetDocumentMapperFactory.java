package com.disney.wdpro.ma.das.cms.dynamicdata.di;

import android.content.Context;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.assets.adapter.MADefaultAssetDocumentToAssetTypeMapper;
import com.disney.wdpro.ma.das.cms.dynamicdata.DasCMSDocument;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class DasDynamicDataConfigurationModule_ProvideAssetDocumentMapperFactory implements e<MADefaultAssetDocumentToAssetTypeMapper<DasCMSDocument>> {
    private final j<Context> contextProvider;
    private final j<o> crashHelperProvider;
    private final DasDynamicDataConfigurationModule module;

    private DasDynamicDataConfigurationModule_ProvideAssetDocumentMapperFactory(DasDynamicDataConfigurationModule dasDynamicDataConfigurationModule, j<Context> jVar, j<o> jVar2) {
        this.module = dasDynamicDataConfigurationModule;
        this.contextProvider = jVar;
        this.crashHelperProvider = jVar2;
    }

    public static DasDynamicDataConfigurationModule_ProvideAssetDocumentMapperFactory create(DasDynamicDataConfigurationModule dasDynamicDataConfigurationModule, j<Context> jVar, j<o> jVar2) {
        return new DasDynamicDataConfigurationModule_ProvideAssetDocumentMapperFactory(dasDynamicDataConfigurationModule, jVar, jVar2);
    }

    public static MADefaultAssetDocumentToAssetTypeMapper<DasCMSDocument> provideAssetDocumentMapper(DasDynamicDataConfigurationModule dasDynamicDataConfigurationModule, Context context, o oVar) {
        return (MADefaultAssetDocumentToAssetTypeMapper) i.e(dasDynamicDataConfigurationModule.provideAssetDocumentMapper(context, oVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MADefaultAssetDocumentToAssetTypeMapper<DasCMSDocument> m214get() {
        return provideAssetDocumentMapper(this.module, (Context) this.contextProvider.get(), (o) this.crashHelperProvider.get());
    }
}
