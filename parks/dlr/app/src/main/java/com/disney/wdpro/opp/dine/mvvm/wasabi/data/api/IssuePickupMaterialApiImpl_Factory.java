package com.disney.wdpro.opp.dine.mvvm.wasabi.data.api;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.httpclient.h;
import com.disney.wdpro.httpclient.y;
import com.disney.wdpro.opp.dine.mvvm.core.data.api.moo.url.MooUrlBuilder;
import tk0.e;
import tk0.j;
import yp.b;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class IssuePickupMaterialApiImpl_Factory implements e<IssuePickupMaterialApiImpl> {
    private final j<String> appVersionNameProvider;
    private final j<o> crashHelperProvider;
    private final j<h.a> decoderProvider;
    private final j<b> dispatcherProvider;
    private final j<y> oAuthApiClientProvider;
    private final j<MooUrlBuilder> urlBuilderProvider;

    private IssuePickupMaterialApiImpl_Factory(j<MooUrlBuilder> jVar, j<y> jVar2, j<h.a> jVar3, j<String> jVar4, j<o> jVar5, j<b> jVar6) {
        this.urlBuilderProvider = jVar;
        this.oAuthApiClientProvider = jVar2;
        this.decoderProvider = jVar3;
        this.appVersionNameProvider = jVar4;
        this.crashHelperProvider = jVar5;
        this.dispatcherProvider = jVar6;
    }

    public static IssuePickupMaterialApiImpl_Factory create(j<MooUrlBuilder> jVar, j<y> jVar2, j<h.a> jVar3, j<String> jVar4, j<o> jVar5, j<b> jVar6) {
        return new IssuePickupMaterialApiImpl_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6);
    }

    public static IssuePickupMaterialApiImpl newInstance(MooUrlBuilder mooUrlBuilder, y yVar, h.a aVar, String str, o oVar, b bVar) {
        return new IssuePickupMaterialApiImpl(mooUrlBuilder, yVar, aVar, str, oVar, bVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public IssuePickupMaterialApiImpl m328get() {
        return newInstance((MooUrlBuilder) this.urlBuilderProvider.get(), (y) this.oAuthApiClientProvider.get(), (h.a) this.decoderProvider.get(), (String) this.appVersionNameProvider.get(), (o) this.crashHelperProvider.get(), (b) this.dispatcherProvider.get());
    }
}
