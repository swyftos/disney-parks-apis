package com.disney.wdpro.opp.dine.data.services.arrival;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.httpclient.h;
import com.disney.wdpro.httpclient.y;
import com.disney.wdpro.opp.dine.data.services.util.UrlBuilder;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class ArrivalWindowServiceApiClientImpl_Factory implements e<ArrivalWindowServiceApiClientImpl> {
    private final j<String> appVersionNameProvider;
    private final j<o> crashHelperProvider;
    private final j<h.a> decoderProvider;
    private final j<y> oAuthApiClientProvider;
    private final j<UrlBuilder> urlBuilderProvider;

    private ArrivalWindowServiceApiClientImpl_Factory(j<UrlBuilder> jVar, j<y> jVar2, j<h.a> jVar3, j<String> jVar4, j<o> jVar5) {
        this.urlBuilderProvider = jVar;
        this.oAuthApiClientProvider = jVar2;
        this.decoderProvider = jVar3;
        this.appVersionNameProvider = jVar4;
        this.crashHelperProvider = jVar5;
    }

    public static ArrivalWindowServiceApiClientImpl_Factory create(j<UrlBuilder> jVar, j<y> jVar2, j<h.a> jVar3, j<String> jVar4, j<o> jVar5) {
        return new ArrivalWindowServiceApiClientImpl_Factory(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static ArrivalWindowServiceApiClientImpl newInstance(UrlBuilder urlBuilder, y yVar, h.a aVar, String str, o oVar) {
        return new ArrivalWindowServiceApiClientImpl(urlBuilder, yVar, aVar, str, oVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ArrivalWindowServiceApiClientImpl m1006get() {
        return newInstance((UrlBuilder) this.urlBuilderProvider.get(), (y) this.oAuthApiClientProvider.get(), (h.a) this.decoderProvider.get(), (String) this.appVersionNameProvider.get(), (o) this.crashHelperProvider.get());
    }
}
