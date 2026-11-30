package com.disney.wdpro.ma.orion.cms.dynamicdata.di;

import android.content.Context;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class OrionDynamicDataConfigurationModule_ProvideDeviceDpi$orion_cms_releaseFactory implements e<String> {
    private final j<Context> contextProvider;
    private final OrionDynamicDataConfigurationModule module;

    private OrionDynamicDataConfigurationModule_ProvideDeviceDpi$orion_cms_releaseFactory(OrionDynamicDataConfigurationModule orionDynamicDataConfigurationModule, j<Context> jVar) {
        this.module = orionDynamicDataConfigurationModule;
        this.contextProvider = jVar;
    }

    public static OrionDynamicDataConfigurationModule_ProvideDeviceDpi$orion_cms_releaseFactory create(OrionDynamicDataConfigurationModule orionDynamicDataConfigurationModule, j<Context> jVar) {
        return new OrionDynamicDataConfigurationModule_ProvideDeviceDpi$orion_cms_releaseFactory(orionDynamicDataConfigurationModule, jVar);
    }

    public static String provideDeviceDpi$orion_cms_release(OrionDynamicDataConfigurationModule orionDynamicDataConfigurationModule, Context context) {
        return (String) i.e(orionDynamicDataConfigurationModule.provideDeviceDpi$orion_cms_release(context));
    }

    public String get() {
        return provideDeviceDpi$orion_cms_release(this.module, (Context) this.contextProvider.get());
    }
}
