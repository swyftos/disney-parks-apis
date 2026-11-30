package com.disney.wdpro.photopass.services.apiclient.lambdareporting;

import com.disney.wdpro.httpclient.x;
import com.disney.wdpro.photopass.services.configuration.PhotoPassLambdaReportingURLProvider;
import com.google.gson.Gson;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes34.dex */
public final class LambdaReportingApiClientImpl_Factory implements e<LambdaReportingApiClientImpl> {
    private final j<Gson> gsonProvider;
    private final j<x> oauthApiClientProvider;
    private final j<PhotoPassLambdaReportingURLProvider> urlProvider;

    private LambdaReportingApiClientImpl_Factory(j<x> jVar, j<PhotoPassLambdaReportingURLProvider> jVar2, j<Gson> jVar3) {
        this.oauthApiClientProvider = jVar;
        this.urlProvider = jVar2;
        this.gsonProvider = jVar3;
    }

    public static LambdaReportingApiClientImpl_Factory create(j<x> jVar, j<PhotoPassLambdaReportingURLProvider> jVar2, j<Gson> jVar3) {
        return new LambdaReportingApiClientImpl_Factory(jVar, jVar2, jVar3);
    }

    public static LambdaReportingApiClientImpl newInstance(x xVar, PhotoPassLambdaReportingURLProvider photoPassLambdaReportingURLProvider, Gson gson) {
        return new LambdaReportingApiClientImpl(xVar, photoPassLambdaReportingURLProvider, gson);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public LambdaReportingApiClientImpl m188get() {
        return newInstance((x) this.oauthApiClientProvider.get(), (PhotoPassLambdaReportingURLProvider) this.urlProvider.get(), (Gson) this.gsonProvider.get());
    }
}
