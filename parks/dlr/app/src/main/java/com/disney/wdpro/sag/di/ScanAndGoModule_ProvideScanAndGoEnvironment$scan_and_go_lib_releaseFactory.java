package com.disney.wdpro.sag.di;

import com.disney.wdpro.sag.data.configuration.ScanAndGoApiConfiguration;
import com.disney.wdpro.sag.data.configuration.ScanAndGoEnvironment;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class ScanAndGoModule_ProvideScanAndGoEnvironment$scan_and_go_lib_releaseFactory implements tk0.e<ScanAndGoApiConfiguration> {
    private final ScanAndGoModule module;
    private final j<ScanAndGoEnvironment> scanAndGoEnvironmentProvider;

    private ScanAndGoModule_ProvideScanAndGoEnvironment$scan_and_go_lib_releaseFactory(ScanAndGoModule scanAndGoModule, j<ScanAndGoEnvironment> jVar) {
        this.module = scanAndGoModule;
        this.scanAndGoEnvironmentProvider = jVar;
    }

    public static ScanAndGoModule_ProvideScanAndGoEnvironment$scan_and_go_lib_releaseFactory create(ScanAndGoModule scanAndGoModule, j<ScanAndGoEnvironment> jVar) {
        return new ScanAndGoModule_ProvideScanAndGoEnvironment$scan_and_go_lib_releaseFactory(scanAndGoModule, jVar);
    }

    public static ScanAndGoApiConfiguration provideScanAndGoEnvironment$scan_and_go_lib_release(ScanAndGoModule scanAndGoModule, ScanAndGoEnvironment scanAndGoEnvironment) {
        return (ScanAndGoApiConfiguration) i.e(scanAndGoModule.provideScanAndGoEnvironment$scan_and_go_lib_release(scanAndGoEnvironment));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ScanAndGoApiConfiguration m238get() {
        return provideScanAndGoEnvironment$scan_and_go_lib_release(this.module, (ScanAndGoEnvironment) this.scanAndGoEnvironmentProvider.get());
    }
}
