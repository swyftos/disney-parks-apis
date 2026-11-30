package com.disney.wdpro.lambdareportinglib.di;

import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.photopass.services.apiclient.lambdareporting.LambdaReportingApiClient;
import com.disney.wdpro.photopass.services.apiclient.lambdareporting.LambdaReportingApiClientImpl;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class g implements tk0.e<LambdaReportingApiClient> {
    private final j<LambdaReportingApiClientImpl> apiClientProvider;
    private final a module;
    private final j<ProxyFactory> proxyFactoryProvider;

    private g(a aVar, j<ProxyFactory> jVar, j<LambdaReportingApiClientImpl> jVar2) {
        this.module = aVar;
        this.proxyFactoryProvider = jVar;
        this.apiClientProvider = jVar2;
    }

    public static g a(a aVar, j<ProxyFactory> jVar, j<LambdaReportingApiClientImpl> jVar2) {
        return new g(aVar, jVar, jVar2);
    }

    public static LambdaReportingApiClient c(a aVar, ProxyFactory proxyFactory, LambdaReportingApiClientImpl lambdaReportingApiClientImpl) {
        return (LambdaReportingApiClient) i.e(aVar.f(proxyFactory, lambdaReportingApiClientImpl));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public LambdaReportingApiClient get() {
        return c(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (LambdaReportingApiClientImpl) this.apiClientProvider.get());
    }
}
