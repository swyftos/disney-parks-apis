package com.disney.wdpro.sag.price_checker.data.api;

import com.disney.wdpro.httpclient.h;
import com.disney.wdpro.httpclient.x;
import com.disney.wdpro.sag.data.configuration.ScanAndGoApiConfiguration;
import jm0.e;
import jm0.j;
import oq.b;

/* JADX INFO: loaded from: classes27.dex */
public final class PriceCheckerApiClientImpl_Factory implements e<PriceCheckerApiClientImpl> {
    private final j<h.a> decoderProvider;
    private final j<b> dispatcherProvider;
    private final j<x> httpApiClientProvider;
    private final j<ScanAndGoApiConfiguration> scanAndGoApiConfigurationProvider;

    private PriceCheckerApiClientImpl_Factory(j<x> jVar, j<h.a> jVar2, j<ScanAndGoApiConfiguration> jVar3, j<b> jVar4) {
        this.httpApiClientProvider = jVar;
        this.decoderProvider = jVar2;
        this.scanAndGoApiConfigurationProvider = jVar3;
        this.dispatcherProvider = jVar4;
    }

    public static PriceCheckerApiClientImpl_Factory create(j<x> jVar, j<h.a> jVar2, j<ScanAndGoApiConfiguration> jVar3, j<b> jVar4) {
        return new PriceCheckerApiClientImpl_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static PriceCheckerApiClientImpl newInstance(x xVar, h.a aVar, ScanAndGoApiConfiguration scanAndGoApiConfiguration, b bVar) {
        return new PriceCheckerApiClientImpl(xVar, aVar, scanAndGoApiConfiguration, bVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PriceCheckerApiClientImpl m169get() {
        return newInstance((x) this.httpApiClientProvider.get(), (h.a) this.decoderProvider.get(), (ScanAndGoApiConfiguration) this.scanAndGoApiConfigurationProvider.get(), (b) this.dispatcherProvider.get());
    }
}
