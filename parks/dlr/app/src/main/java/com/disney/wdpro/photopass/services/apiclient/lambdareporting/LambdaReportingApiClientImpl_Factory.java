package com.disney.wdpro.photopass.services.apiclient.lambdareporting;

import com.disney.wdpro.httpclient.y;
import com.disney.wdpro.photopass.services.configuration.PhotoPassLambdaReportingURLProvider;
import com.google.gson.Gson;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes5.dex */
public final class LambdaReportingApiClientImpl_Factory implements e<LambdaReportingApiClientImpl> {
    private final j<Gson> gsonProvider;
    private final j<y> oauthApiClientProvider;
    private final j<PhotoPassLambdaReportingURLProvider> urlProvider;

    private LambdaReportingApiClientImpl_Factory(j<y> jVar, j<PhotoPassLambdaReportingURLProvider> jVar2, j<Gson> jVar3) {
        this.oauthApiClientProvider = jVar;
        this.urlProvider = jVar2;
        this.gsonProvider = jVar3;
    }

    public static LambdaReportingApiClientImpl_Factory create(j<y> jVar, j<PhotoPassLambdaReportingURLProvider> jVar2, j<Gson> jVar3) {
        return new LambdaReportingApiClientImpl_Factory(jVar, jVar2, jVar3);
    }

    public static LambdaReportingApiClientImpl newInstance(y yVar, PhotoPassLambdaReportingURLProvider photoPassLambdaReportingURLProvider, Gson gson) {
        return new LambdaReportingApiClientImpl(yVar, photoPassLambdaReportingURLProvider, gson);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public LambdaReportingApiClientImpl m33get() {
        return newInstance((y) this.oauthApiClientProvider.get(), (PhotoPassLambdaReportingURLProvider) this.urlProvider.get(), (Gson) this.gsonProvider.get());
    }
}
