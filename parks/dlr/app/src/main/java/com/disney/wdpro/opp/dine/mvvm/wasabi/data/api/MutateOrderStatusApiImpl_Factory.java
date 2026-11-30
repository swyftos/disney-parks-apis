package com.disney.wdpro.opp.dine.mvvm.wasabi.data.api;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.httpclient.h;
import com.disney.wdpro.httpclient.y;
import com.disney.wdpro.opp.dine.mvvm.core.data.api.moo.url.MooUrlBuilder;
import tk0.e;
import tk0.j;
import yp.b;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class MutateOrderStatusApiImpl_Factory implements e<MutateOrderStatusApiImpl> {
    private final j<String> appVersionNameProvider;
    private final j<o> crashHelperProvider;
    private final j<h.a> decoderProvider;
    private final j<b> dispatcherProvider;
    private final j<y> oAuthApiClientProvider;
    private final j<MooUrlBuilder> urlBuilderProvider;

    private MutateOrderStatusApiImpl_Factory(j<MooUrlBuilder> jVar, j<y> jVar2, j<h.a> jVar3, j<String> jVar4, j<o> jVar5, j<b> jVar6) {
        this.urlBuilderProvider = jVar;
        this.oAuthApiClientProvider = jVar2;
        this.decoderProvider = jVar3;
        this.appVersionNameProvider = jVar4;
        this.crashHelperProvider = jVar5;
        this.dispatcherProvider = jVar6;
    }

    public static MutateOrderStatusApiImpl_Factory create(j<MooUrlBuilder> jVar, j<y> jVar2, j<h.a> jVar3, j<String> jVar4, j<o> jVar5, j<b> jVar6) {
        return new MutateOrderStatusApiImpl_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6);
    }

    public static MutateOrderStatusApiImpl newInstance(MooUrlBuilder mooUrlBuilder, y yVar, h.a aVar, String str, o oVar, b bVar) {
        return new MutateOrderStatusApiImpl(mooUrlBuilder, yVar, aVar, str, oVar, bVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MutateOrderStatusApiImpl m329get() {
        return newInstance((MooUrlBuilder) this.urlBuilderProvider.get(), (y) this.oAuthApiClientProvider.get(), (h.a) this.decoderProvider.get(), (String) this.appVersionNameProvider.get(), (o) this.crashHelperProvider.get(), (b) this.dispatcherProvider.get());
    }
}
