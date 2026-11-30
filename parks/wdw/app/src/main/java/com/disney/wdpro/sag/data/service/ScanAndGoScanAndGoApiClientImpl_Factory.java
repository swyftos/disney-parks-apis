package com.disney.wdpro.sag.data.service;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.httpclient.h;
import com.disney.wdpro.httpclient.x;
import com.disney.wdpro.sag.data.configuration.ScanAndGoApiConfiguration;
import com.disney.wdpro.sag.util.crash_helper.ScanAndGoCrashHelper;
import com.disney.wdpro.service.model.ProfileEnvironment;
import jm0.e;
import jm0.j;
import oq.b;

/* JADX INFO: loaded from: classes27.dex */
public final class ScanAndGoScanAndGoApiClientImpl_Factory implements e<ScanAndGoScanAndGoApiClientImpl> {
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<ScanAndGoCrashHelper> crashHelperProvider;
    private final j<h.a> decoderProvider;
    private final j<b> dispatcherProvider;
    private final j<x> httpApiClientProvider;
    private final j<ProfileEnvironment> profileEnvironmentProvider;
    private final j<ScanAndGoApiConfiguration> scanAndGoApiConfigurationProvider;

    private ScanAndGoScanAndGoApiClientImpl_Factory(j<AuthenticationManager> jVar, j<x> jVar2, j<h.a> jVar3, j<ScanAndGoApiConfiguration> jVar4, j<ProfileEnvironment> jVar5, j<ScanAndGoCrashHelper> jVar6, j<b> jVar7) {
        this.authenticationManagerProvider = jVar;
        this.httpApiClientProvider = jVar2;
        this.decoderProvider = jVar3;
        this.scanAndGoApiConfigurationProvider = jVar4;
        this.profileEnvironmentProvider = jVar5;
        this.crashHelperProvider = jVar6;
        this.dispatcherProvider = jVar7;
    }

    public static ScanAndGoScanAndGoApiClientImpl_Factory create(j<AuthenticationManager> jVar, j<x> jVar2, j<h.a> jVar3, j<ScanAndGoApiConfiguration> jVar4, j<ProfileEnvironment> jVar5, j<ScanAndGoCrashHelper> jVar6, j<b> jVar7) {
        return new ScanAndGoScanAndGoApiClientImpl_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7);
    }

    public static ScanAndGoScanAndGoApiClientImpl newInstance(AuthenticationManager authenticationManager, x xVar, h.a aVar, ScanAndGoApiConfiguration scanAndGoApiConfiguration, ProfileEnvironment profileEnvironment, ScanAndGoCrashHelper scanAndGoCrashHelper, b bVar) {
        return new ScanAndGoScanAndGoApiClientImpl(authenticationManager, xVar, aVar, scanAndGoApiConfiguration, profileEnvironment, scanAndGoCrashHelper, bVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ScanAndGoScanAndGoApiClientImpl m87get() {
        return newInstance((AuthenticationManager) this.authenticationManagerProvider.get(), (x) this.httpApiClientProvider.get(), (h.a) this.decoderProvider.get(), (ScanAndGoApiConfiguration) this.scanAndGoApiConfigurationProvider.get(), (ProfileEnvironment) this.profileEnvironmentProvider.get(), (ScanAndGoCrashHelper) this.crashHelperProvider.get(), (b) this.dispatcherProvider.get());
    }
}
