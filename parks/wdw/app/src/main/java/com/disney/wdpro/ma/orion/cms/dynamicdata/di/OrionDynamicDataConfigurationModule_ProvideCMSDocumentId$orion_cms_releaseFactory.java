package com.disney.wdpro.ma.orion.cms.dynamicdata.di;

import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionCouchbaseChannel;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes9.dex */
public final class OrionDynamicDataConfigurationModule_ProvideCMSDocumentId$orion_cms_releaseFactory implements e<String> {
    private final j<OrionCouchbaseChannel> channelProvider;
    private final OrionDynamicDataConfigurationModule module;

    private OrionDynamicDataConfigurationModule_ProvideCMSDocumentId$orion_cms_releaseFactory(OrionDynamicDataConfigurationModule orionDynamicDataConfigurationModule, j<OrionCouchbaseChannel> jVar) {
        this.module = orionDynamicDataConfigurationModule;
        this.channelProvider = jVar;
    }

    public static OrionDynamicDataConfigurationModule_ProvideCMSDocumentId$orion_cms_releaseFactory create(OrionDynamicDataConfigurationModule orionDynamicDataConfigurationModule, j<OrionCouchbaseChannel> jVar) {
        return new OrionDynamicDataConfigurationModule_ProvideCMSDocumentId$orion_cms_releaseFactory(orionDynamicDataConfigurationModule, jVar);
    }

    public static String provideCMSDocumentId$orion_cms_release(OrionDynamicDataConfigurationModule orionDynamicDataConfigurationModule, OrionCouchbaseChannel orionCouchbaseChannel) {
        return (String) i.e(orionDynamicDataConfigurationModule.provideCMSDocumentId$orion_cms_release(orionCouchbaseChannel));
    }

    public String get() {
        return provideCMSDocumentId$orion_cms_release(this.module, (OrionCouchbaseChannel) this.channelProvider.get());
    }
}
