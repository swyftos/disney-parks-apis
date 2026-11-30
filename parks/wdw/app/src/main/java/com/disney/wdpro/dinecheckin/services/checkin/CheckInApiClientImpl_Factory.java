package com.disney.wdpro.dinecheckin.services.checkin;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.httpclient.x;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes36.dex */
public final class CheckInApiClientImpl_Factory implements e<CheckInApiClientImpl> {
    private final j<o> crashHelperProvider;
    private final j<x> oAuthApiClientProvider;
    private final j<CheckInUrlBuilder> urlBuilderProvider;

    private CheckInApiClientImpl_Factory(j<x> jVar, j<CheckInUrlBuilder> jVar2, j<o> jVar3) {
        this.oAuthApiClientProvider = jVar;
        this.urlBuilderProvider = jVar2;
        this.crashHelperProvider = jVar3;
    }

    public static CheckInApiClientImpl_Factory create(j<x> jVar, j<CheckInUrlBuilder> jVar2, j<o> jVar3) {
        return new CheckInApiClientImpl_Factory(jVar, jVar2, jVar3);
    }

    public static CheckInApiClientImpl newInstance(x xVar, CheckInUrlBuilder checkInUrlBuilder, o oVar) {
        return new CheckInApiClientImpl(xVar, checkInUrlBuilder, oVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CheckInApiClientImpl m168get() {
        return newInstance((x) this.oAuthApiClientProvider.get(), (CheckInUrlBuilder) this.urlBuilderProvider.get(), (o) this.crashHelperProvider.get());
    }
}
