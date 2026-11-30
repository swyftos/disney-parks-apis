package com.disney.wdpro.eservices_ui.key.component;

import android.content.Context;
import com.assaabloy.mobilekeys.api.ble.ScanConfiguration;
import com.disney.wdpro.eservices_ui.key.domain.DigitalKeyConfiguration;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class ResortKeyModule_ProvideScanConfigurationFactory implements e<ScanConfiguration> {
    private final j<DigitalKeyConfiguration> configurationProvider;
    private final j<Context> contextProvider;
    private final ResortKeyModule module;

    private ResortKeyModule_ProvideScanConfigurationFactory(ResortKeyModule resortKeyModule, j<Context> jVar, j<DigitalKeyConfiguration> jVar2) {
        this.module = resortKeyModule;
        this.contextProvider = jVar;
        this.configurationProvider = jVar2;
    }

    public static ResortKeyModule_ProvideScanConfigurationFactory create(ResortKeyModule resortKeyModule, j<Context> jVar, j<DigitalKeyConfiguration> jVar2) {
        return new ResortKeyModule_ProvideScanConfigurationFactory(resortKeyModule, jVar, jVar2);
    }

    public static ScanConfiguration provideScanConfiguration(ResortKeyModule resortKeyModule, Context context, DigitalKeyConfiguration digitalKeyConfiguration) {
        return (ScanConfiguration) i.e(resortKeyModule.provideScanConfiguration(context, digitalKeyConfiguration));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ScanConfiguration m64get() {
        return provideScanConfiguration(this.module, (Context) this.contextProvider.get(), (DigitalKeyConfiguration) this.configurationProvider.get());
    }
}
