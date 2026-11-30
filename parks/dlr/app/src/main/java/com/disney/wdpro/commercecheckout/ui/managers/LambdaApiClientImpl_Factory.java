package com.disney.wdpro.commercecheckout.ui.managers;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.bookingservices.model.CommerceCheckoutEnvironment;
import com.disney.wdpro.httpclient.y;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class LambdaApiClientImpl_Factory implements e<LambdaApiClientImpl> {
    private final j<CommerceCheckoutEnvironment> commerceCheckoutEnvironmentProvider;
    private final j<o> crashHelperProvider;
    private final j<y> httpApiClientProvider;

    private LambdaApiClientImpl_Factory(j<y> jVar, j<CommerceCheckoutEnvironment> jVar2, j<o> jVar3) {
        this.httpApiClientProvider = jVar;
        this.commerceCheckoutEnvironmentProvider = jVar2;
        this.crashHelperProvider = jVar3;
    }

    public static LambdaApiClientImpl_Factory create(j<y> jVar, j<CommerceCheckoutEnvironment> jVar2, j<o> jVar3) {
        return new LambdaApiClientImpl_Factory(jVar, jVar2, jVar3);
    }

    public static LambdaApiClientImpl newInstance(y yVar, CommerceCheckoutEnvironment commerceCheckoutEnvironment, o oVar) {
        return new LambdaApiClientImpl(yVar, commerceCheckoutEnvironment, oVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public LambdaApiClientImpl m39get() {
        return newInstance((y) this.httpApiClientProvider.get(), (CommerceCheckoutEnvironment) this.commerceCheckoutEnvironmentProvider.get(), (o) this.crashHelperProvider.get());
    }
}
