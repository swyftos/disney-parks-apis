package com.disney.wdpro.mmdp.data.dynamic_data.di;

import com.disney.wdpro.dash.couchbase.w;
import com.disney.wdpro.mmdp.data.common.couchbase.MmdpDocumentDatabase;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes21.dex */
public final class MmdpDynamicDataConfigurationModule_ProvidesDocumentDatabase$mmdp_data_releaseFactory implements e<MmdpDocumentDatabase> {
    private final j<w> databaseProvider;
    private final MmdpDynamicDataConfigurationModule module;

    private MmdpDynamicDataConfigurationModule_ProvidesDocumentDatabase$mmdp_data_releaseFactory(MmdpDynamicDataConfigurationModule mmdpDynamicDataConfigurationModule, j<w> jVar) {
        this.module = mmdpDynamicDataConfigurationModule;
        this.databaseProvider = jVar;
    }

    public static MmdpDynamicDataConfigurationModule_ProvidesDocumentDatabase$mmdp_data_releaseFactory create(MmdpDynamicDataConfigurationModule mmdpDynamicDataConfigurationModule, j<w> jVar) {
        return new MmdpDynamicDataConfigurationModule_ProvidesDocumentDatabase$mmdp_data_releaseFactory(mmdpDynamicDataConfigurationModule, jVar);
    }

    public static MmdpDocumentDatabase providesDocumentDatabase$mmdp_data_release(MmdpDynamicDataConfigurationModule mmdpDynamicDataConfigurationModule, w wVar) {
        return (MmdpDocumentDatabase) i.e(mmdpDynamicDataConfigurationModule.providesDocumentDatabase$mmdp_data_release(wVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MmdpDocumentDatabase m78get() {
        return providesDocumentDatabase$mmdp_data_release(this.module, (w) this.databaseProvider.get());
    }
}
