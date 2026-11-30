package com.disney.wdpro.lambdareportinglib.di;

import com.disney.wdpro.photopass.services.configuration.PhotoPassEnvironment;
import com.disney.wdpro.photopass.services.configuration.PhotoPassLambdaReportingURLProvider;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes5.dex */
public final class d implements jm0.e<PhotoPassLambdaReportingURLProvider> {
    private final j<PhotoPassEnvironment> lambdaReportingEnvironmentProvider;
    private final a module;

    private d(a aVar, j<PhotoPassEnvironment> jVar) {
        this.module = aVar;
        this.lambdaReportingEnvironmentProvider = jVar;
    }

    public static d a(a aVar, j<PhotoPassEnvironment> jVar) {
        return new d(aVar, jVar);
    }

    public static PhotoPassLambdaReportingURLProvider c(a aVar, PhotoPassEnvironment photoPassEnvironment) {
        return (PhotoPassLambdaReportingURLProvider) i.e(aVar.c(photoPassEnvironment));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public PhotoPassLambdaReportingURLProvider get() {
        return c(this.module, (PhotoPassEnvironment) this.lambdaReportingEnvironmentProvider.get());
    }
}
