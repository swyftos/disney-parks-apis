package com.disney.wdpro.opp.dine.mvvm.cart_shared.data.api.order_total;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.httpclient.h;
import com.disney.wdpro.httpclient.y;
import com.disney.wdpro.opp.dine.data.services.util.OrderTotalApiRequestBodyBuilder;
import com.disney.wdpro.opp.dine.mvvm.core.data.api.moo.url.MooUrlBuilder;
import tk0.e;
import tk0.j;
import yp.b;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class OrderTotalApiImpl_Factory implements e<OrderTotalApiImpl> {
    private final j<String> appVersionNameProvider;
    private final j<OrderTotalApiRequestBodyBuilder> bodyBuilderProvider;
    private final j<o> crashHelperProvider;
    private final j<h.a> decoderProvider;
    private final j<b> dispatcherProvider;
    private final j<y> oAuthApiClientProvider;
    private final j<MooUrlBuilder> urlBuilderProvider;

    private OrderTotalApiImpl_Factory(j<OrderTotalApiRequestBodyBuilder> jVar, j<MooUrlBuilder> jVar2, j<y> jVar3, j<h.a> jVar4, j<String> jVar5, j<o> jVar6, j<b> jVar7) {
        this.bodyBuilderProvider = jVar;
        this.urlBuilderProvider = jVar2;
        this.oAuthApiClientProvider = jVar3;
        this.decoderProvider = jVar4;
        this.appVersionNameProvider = jVar5;
        this.crashHelperProvider = jVar6;
        this.dispatcherProvider = jVar7;
    }

    public static OrderTotalApiImpl_Factory create(j<OrderTotalApiRequestBodyBuilder> jVar, j<MooUrlBuilder> jVar2, j<y> jVar3, j<h.a> jVar4, j<String> jVar5, j<o> jVar6, j<b> jVar7) {
        return new OrderTotalApiImpl_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7);
    }

    public static OrderTotalApiImpl newInstance(OrderTotalApiRequestBodyBuilder orderTotalApiRequestBodyBuilder, MooUrlBuilder mooUrlBuilder, y yVar, h.a aVar, String str, o oVar, b bVar) {
        return new OrderTotalApiImpl(orderTotalApiRequestBodyBuilder, mooUrlBuilder, yVar, aVar, str, oVar, bVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrderTotalApiImpl m68get() {
        return newInstance((OrderTotalApiRequestBodyBuilder) this.bodyBuilderProvider.get(), (MooUrlBuilder) this.urlBuilderProvider.get(), (y) this.oAuthApiClientProvider.get(), (h.a) this.decoderProvider.get(), (String) this.appVersionNameProvider.get(), (o) this.crashHelperProvider.get(), (b) this.dispatcherProvider.get());
    }
}
