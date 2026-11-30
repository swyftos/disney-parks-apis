package com.disney.wdpro.ma.orion.ui.review.purchase.individual.di;

import com.disney.wdpro.httpclient.authentication.f;
import com.disney.wdpro.ma.coroutines.MADispatchers;
import com.disney.wdpro.ma.support.authentication.MAHighTrustAuthenticationExecutor;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionReviewSelectionModule_ProvideHighTrustExecutor$orion_ui_releaseFactory implements e<MAHighTrustAuthenticationExecutor> {
    private final j<f> authenticationManagerProvider;
    private final j<MADispatchers> coroutineDispatchersProvider;
    private final OrionReviewSelectionModule module;

    private OrionReviewSelectionModule_ProvideHighTrustExecutor$orion_ui_releaseFactory(OrionReviewSelectionModule orionReviewSelectionModule, j<MADispatchers> jVar, j<f> jVar2) {
        this.module = orionReviewSelectionModule;
        this.coroutineDispatchersProvider = jVar;
        this.authenticationManagerProvider = jVar2;
    }

    public static OrionReviewSelectionModule_ProvideHighTrustExecutor$orion_ui_releaseFactory create(OrionReviewSelectionModule orionReviewSelectionModule, j<MADispatchers> jVar, j<f> jVar2) {
        return new OrionReviewSelectionModule_ProvideHighTrustExecutor$orion_ui_releaseFactory(orionReviewSelectionModule, jVar, jVar2);
    }

    public static MAHighTrustAuthenticationExecutor provideHighTrustExecutor$orion_ui_release(OrionReviewSelectionModule orionReviewSelectionModule, MADispatchers mADispatchers, f fVar) {
        return (MAHighTrustAuthenticationExecutor) i.e(orionReviewSelectionModule.provideHighTrustExecutor$orion_ui_release(mADispatchers, fVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAHighTrustAuthenticationExecutor m906get() {
        return provideHighTrustExecutor$orion_ui_release(this.module, (MADispatchers) this.coroutineDispatchersProvider.get(), (f) this.authenticationManagerProvider.get());
    }
}
