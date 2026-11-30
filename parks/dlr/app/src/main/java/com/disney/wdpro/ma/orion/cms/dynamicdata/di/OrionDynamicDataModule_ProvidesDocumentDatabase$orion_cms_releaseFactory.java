package com.disney.wdpro.ma.orion.cms.dynamicdata.di;

import com.disney.wdpro.dash.couchbase.w;
import com.disney.wdpro.ma.support.couchbase.MagicAccessDocumentDatabase;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class OrionDynamicDataModule_ProvidesDocumentDatabase$orion_cms_releaseFactory implements e<MagicAccessDocumentDatabase> {
    private final j<w> databaseProvider;
    private final OrionDynamicDataModule module;

    private OrionDynamicDataModule_ProvidesDocumentDatabase$orion_cms_releaseFactory(OrionDynamicDataModule orionDynamicDataModule, j<w> jVar) {
        this.module = orionDynamicDataModule;
        this.databaseProvider = jVar;
    }

    public static OrionDynamicDataModule_ProvidesDocumentDatabase$orion_cms_releaseFactory create(OrionDynamicDataModule orionDynamicDataModule, j<w> jVar) {
        return new OrionDynamicDataModule_ProvidesDocumentDatabase$orion_cms_releaseFactory(orionDynamicDataModule, jVar);
    }

    public static MagicAccessDocumentDatabase providesDocumentDatabase$orion_cms_release(OrionDynamicDataModule orionDynamicDataModule, w wVar) {
        return (MagicAccessDocumentDatabase) i.e(orionDynamicDataModule.providesDocumentDatabase$orion_cms_release(wVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MagicAccessDocumentDatabase m118get() {
        return providesDocumentDatabase$orion_cms_release(this.module, (w) this.databaseProvider.get());
    }
}
