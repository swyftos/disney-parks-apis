package com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.di;

import com.disney.wdpro.httpclient.authentication.f;
import com.disney.wdpro.ma.coroutines.MADispatchers;
import com.disney.wdpro.ma.support.authentication.MAHighTrustAuthenticationExecutor;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionGeniePlusV2ReviewDetailModule_ProvideHighTrustExecutor$orion_ui_releaseFactory implements e<MAHighTrustAuthenticationExecutor> {
    private final j<f> authenticationManagerProvider;
    private final j<MADispatchers> coroutineDispatchersProvider;
    private final OrionGeniePlusV2ReviewDetailModule module;

    private OrionGeniePlusV2ReviewDetailModule_ProvideHighTrustExecutor$orion_ui_releaseFactory(OrionGeniePlusV2ReviewDetailModule orionGeniePlusV2ReviewDetailModule, j<MADispatchers> jVar, j<f> jVar2) {
        this.module = orionGeniePlusV2ReviewDetailModule;
        this.coroutineDispatchersProvider = jVar;
        this.authenticationManagerProvider = jVar2;
    }

    public static OrionGeniePlusV2ReviewDetailModule_ProvideHighTrustExecutor$orion_ui_releaseFactory create(OrionGeniePlusV2ReviewDetailModule orionGeniePlusV2ReviewDetailModule, j<MADispatchers> jVar, j<f> jVar2) {
        return new OrionGeniePlusV2ReviewDetailModule_ProvideHighTrustExecutor$orion_ui_releaseFactory(orionGeniePlusV2ReviewDetailModule, jVar, jVar2);
    }

    public static MAHighTrustAuthenticationExecutor provideHighTrustExecutor$orion_ui_release(OrionGeniePlusV2ReviewDetailModule orionGeniePlusV2ReviewDetailModule, MADispatchers mADispatchers, f fVar) {
        return (MAHighTrustAuthenticationExecutor) i.e(orionGeniePlusV2ReviewDetailModule.provideHighTrustExecutor$orion_ui_release(mADispatchers, fVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAHighTrustAuthenticationExecutor m861get() {
        return provideHighTrustExecutor$orion_ui_release(this.module, (MADispatchers) this.coroutineDispatchersProvider.get(), (f) this.authenticationManagerProvider.get());
    }
}
