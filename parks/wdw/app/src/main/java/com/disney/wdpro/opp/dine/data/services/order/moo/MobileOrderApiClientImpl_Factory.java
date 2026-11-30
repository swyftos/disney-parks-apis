package com.disney.wdpro.opp.dine.data.services.order.moo;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.httpclient.h;
import com.disney.wdpro.httpclient.x;
import com.disney.wdpro.opp.dine.data.services.util.OppServicesCrashHelper;
import com.disney.wdpro.opp.dine.data.services.util.OrderTotalApiRequestBodyBuilder;
import com.disney.wdpro.opp.dine.data.services.util.UrlBuilder;
import com.google.gson.Gson;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes14.dex */
public final class MobileOrderApiClientImpl_Factory implements e<MobileOrderApiClientImpl> {
    private final j<String> appVersionNameProvider;
    private final j<o> crashHelperProvider;
    private final j<h.a> decoderProvider;
    private final j<Gson> gsonProvider;
    private final j<x> oAuthApiClientProvider;
    private final j<OppServicesCrashHelper> oppServicesCrashHelperProvider;
    private final j<OrderTotalApiRequestBodyBuilder> orderTotalApiRequestBodyBuilderProvider;
    private final j<UrlBuilder> urlBuilderProvider;

    private MobileOrderApiClientImpl_Factory(j<UrlBuilder> jVar, j<OrderTotalApiRequestBodyBuilder> jVar2, j<x> jVar3, j<h.a> jVar4, j<String> jVar5, j<o> jVar6, j<OppServicesCrashHelper> jVar7, j<Gson> jVar8) {
        this.urlBuilderProvider = jVar;
        this.orderTotalApiRequestBodyBuilderProvider = jVar2;
        this.oAuthApiClientProvider = jVar3;
        this.decoderProvider = jVar4;
        this.appVersionNameProvider = jVar5;
        this.crashHelperProvider = jVar6;
        this.oppServicesCrashHelperProvider = jVar7;
        this.gsonProvider = jVar8;
    }

    public static MobileOrderApiClientImpl_Factory create(j<UrlBuilder> jVar, j<OrderTotalApiRequestBodyBuilder> jVar2, j<x> jVar3, j<h.a> jVar4, j<String> jVar5, j<o> jVar6, j<OppServicesCrashHelper> jVar7, j<Gson> jVar8) {
        return new MobileOrderApiClientImpl_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8);
    }

    public static MobileOrderApiClientImpl newInstance(UrlBuilder urlBuilder, OrderTotalApiRequestBodyBuilder orderTotalApiRequestBodyBuilder, x xVar, h.a aVar, String str, o oVar, OppServicesCrashHelper oppServicesCrashHelper, Gson gson) {
        return new MobileOrderApiClientImpl(urlBuilder, orderTotalApiRequestBodyBuilder, xVar, aVar, str, oVar, oppServicesCrashHelper, gson);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileOrderApiClientImpl m1011get() {
        return newInstance((UrlBuilder) this.urlBuilderProvider.get(), (OrderTotalApiRequestBodyBuilder) this.orderTotalApiRequestBodyBuilderProvider.get(), (x) this.oAuthApiClientProvider.get(), (h.a) this.decoderProvider.get(), (String) this.appVersionNameProvider.get(), (o) this.crashHelperProvider.get(), (OppServicesCrashHelper) this.oppServicesCrashHelperProvider.get(), (Gson) this.gsonProvider.get());
    }
}
