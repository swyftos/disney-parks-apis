package com.disney.wdpro.dinecheckin.services.walkup;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.httpclient.y;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class WalkUpApiClientImpl_Factory implements e<WalkUpApiClientImpl> {
    private final j<o> crashHelperProvider;
    private final j<y> oAuthApiClientProvider;
    private final j<WalkUpUrlBuilder> urlBuilderProvider;

    private WalkUpApiClientImpl_Factory(j<y> jVar, j<WalkUpUrlBuilder> jVar2, j<o> jVar3) {
        this.oAuthApiClientProvider = jVar;
        this.urlBuilderProvider = jVar2;
        this.crashHelperProvider = jVar3;
    }

    public static WalkUpApiClientImpl_Factory create(j<y> jVar, j<WalkUpUrlBuilder> jVar2, j<o> jVar3) {
        return new WalkUpApiClientImpl_Factory(jVar, jVar2, jVar3);
    }

    public static WalkUpApiClientImpl newInstance(y yVar, WalkUpUrlBuilder walkUpUrlBuilder, o oVar) {
        return new WalkUpApiClientImpl(yVar, walkUpUrlBuilder, oVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public WalkUpApiClientImpl m170get() {
        return newInstance((y) this.oAuthApiClientProvider.get(), (WalkUpUrlBuilder) this.urlBuilderProvider.get(), (o) this.crashHelperProvider.get());
    }
}
