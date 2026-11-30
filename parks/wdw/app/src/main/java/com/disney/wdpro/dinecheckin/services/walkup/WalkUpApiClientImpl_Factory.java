package com.disney.wdpro.dinecheckin.services.walkup;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.httpclient.x;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes36.dex */
public final class WalkUpApiClientImpl_Factory implements e<WalkUpApiClientImpl> {
    private final j<o> crashHelperProvider;
    private final j<x> oAuthApiClientProvider;
    private final j<WalkUpUrlBuilder> urlBuilderProvider;

    private WalkUpApiClientImpl_Factory(j<x> jVar, j<WalkUpUrlBuilder> jVar2, j<o> jVar3) {
        this.oAuthApiClientProvider = jVar;
        this.urlBuilderProvider = jVar2;
        this.crashHelperProvider = jVar3;
    }

    public static WalkUpApiClientImpl_Factory create(j<x> jVar, j<WalkUpUrlBuilder> jVar2, j<o> jVar3) {
        return new WalkUpApiClientImpl_Factory(jVar, jVar2, jVar3);
    }

    public static WalkUpApiClientImpl newInstance(x xVar, WalkUpUrlBuilder walkUpUrlBuilder, o oVar) {
        return new WalkUpApiClientImpl(xVar, walkUpUrlBuilder, oVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public WalkUpApiClientImpl m170get() {
        return newInstance((x) this.oAuthApiClientProvider.get(), (WalkUpUrlBuilder) this.urlBuilderProvider.get(), (o) this.crashHelperProvider.get());
    }
}
