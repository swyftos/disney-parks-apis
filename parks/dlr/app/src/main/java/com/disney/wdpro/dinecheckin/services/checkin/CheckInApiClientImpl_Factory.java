package com.disney.wdpro.dinecheckin.services.checkin;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.httpclient.y;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class CheckInApiClientImpl_Factory implements e<CheckInApiClientImpl> {
    private final j<o> crashHelperProvider;
    private final j<y> oAuthApiClientProvider;
    private final j<CheckInUrlBuilder> urlBuilderProvider;

    private CheckInApiClientImpl_Factory(j<y> jVar, j<CheckInUrlBuilder> jVar2, j<o> jVar3) {
        this.oAuthApiClientProvider = jVar;
        this.urlBuilderProvider = jVar2;
        this.crashHelperProvider = jVar3;
    }

    public static CheckInApiClientImpl_Factory create(j<y> jVar, j<CheckInUrlBuilder> jVar2, j<o> jVar3) {
        return new CheckInApiClientImpl_Factory(jVar, jVar2, jVar3);
    }

    public static CheckInApiClientImpl newInstance(y yVar, CheckInUrlBuilder checkInUrlBuilder, o oVar) {
        return new CheckInApiClientImpl(yVar, checkInUrlBuilder, oVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CheckInApiClientImpl m168get() {
        return newInstance((y) this.oAuthApiClientProvider.get(), (CheckInUrlBuilder) this.urlBuilderProvider.get(), (o) this.crashHelperProvider.get());
    }
}
