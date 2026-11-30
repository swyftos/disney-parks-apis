package com.disney.wdpro.photopasslib.ar_plus.lens.presentation.viewmodel;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.photopass.services.configuration.PhotoPassServicesConfig;
import com.disney.wdpro.photopasslib.lal.lens.presentation.data.repository.FileManager;
import com.google.gson.Gson;
import jm0.j;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: loaded from: classes23.dex */
public final class ARPlusLensPreviewViewModel_Factory implements jm0.e<ARPlusLensPreviewViewModel> {
    private final j<AuthenticationManager> authManagerProvider;
    private final j<CoroutineContext> coroutineContextProvider;
    private final j<o> crashHelperProvider;
    private final j<FileManager> fileManagerProvider;
    private final j<Gson> gsonProvider;
    private final j<com.disney.wdpro.lambdareportinglib.a> lambdaReportingManagerProvider;
    private final j<PhotoPassServicesConfig> servicesConfigProvider;

    private ARPlusLensPreviewViewModel_Factory(j<FileManager> jVar, j<CoroutineContext> jVar2, j<PhotoPassServicesConfig> jVar3, j<AuthenticationManager> jVar4, j<Gson> jVar5, j<com.disney.wdpro.lambdareportinglib.a> jVar6, j<o> jVar7) {
        this.fileManagerProvider = jVar;
        this.coroutineContextProvider = jVar2;
        this.servicesConfigProvider = jVar3;
        this.authManagerProvider = jVar4;
        this.gsonProvider = jVar5;
        this.lambdaReportingManagerProvider = jVar6;
        this.crashHelperProvider = jVar7;
    }

    public static ARPlusLensPreviewViewModel_Factory create(j<FileManager> jVar, j<CoroutineContext> jVar2, j<PhotoPassServicesConfig> jVar3, j<AuthenticationManager> jVar4, j<Gson> jVar5, j<com.disney.wdpro.lambdareportinglib.a> jVar6, j<o> jVar7) {
        return new ARPlusLensPreviewViewModel_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7);
    }

    public static ARPlusLensPreviewViewModel newInstance(FileManager fileManager, CoroutineContext coroutineContext, PhotoPassServicesConfig photoPassServicesConfig, AuthenticationManager authenticationManager, Gson gson, com.disney.wdpro.lambdareportinglib.a aVar, o oVar) {
        return new ARPlusLensPreviewViewModel(fileManager, coroutineContext, photoPassServicesConfig, authenticationManager, gson, aVar, oVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ARPlusLensPreviewViewModel m24get() {
        return newInstance((FileManager) this.fileManagerProvider.get(), (CoroutineContext) this.coroutineContextProvider.get(), (PhotoPassServicesConfig) this.servicesConfigProvider.get(), (AuthenticationManager) this.authManagerProvider.get(), (Gson) this.gsonProvider.get(), (com.disney.wdpro.lambdareportinglib.a) this.lambdaReportingManagerProvider.get(), (o) this.crashHelperProvider.get());
    }
}
