package com.disney.wdpro.ma.orion.ui.review.purchase.individual.di;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.ma.coroutines.MADispatchers;
import com.disney.wdpro.ma.support.authentication.MAHighTrustAuthenticationExecutor;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes14.dex */
public final class OrionReviewSelectionModule_ProvideHighTrustExecutor$orion_ui_releaseFactory implements e<MAHighTrustAuthenticationExecutor> {
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<MADispatchers> coroutineDispatchersProvider;
    private final OrionReviewSelectionModule module;

    private OrionReviewSelectionModule_ProvideHighTrustExecutor$orion_ui_releaseFactory(OrionReviewSelectionModule orionReviewSelectionModule, j<MADispatchers> jVar, j<AuthenticationManager> jVar2) {
        this.module = orionReviewSelectionModule;
        this.coroutineDispatchersProvider = jVar;
        this.authenticationManagerProvider = jVar2;
    }

    public static OrionReviewSelectionModule_ProvideHighTrustExecutor$orion_ui_releaseFactory create(OrionReviewSelectionModule orionReviewSelectionModule, j<MADispatchers> jVar, j<AuthenticationManager> jVar2) {
        return new OrionReviewSelectionModule_ProvideHighTrustExecutor$orion_ui_releaseFactory(orionReviewSelectionModule, jVar, jVar2);
    }

    public static MAHighTrustAuthenticationExecutor provideHighTrustExecutor$orion_ui_release(OrionReviewSelectionModule orionReviewSelectionModule, MADispatchers mADispatchers, AuthenticationManager authenticationManager) {
        return (MAHighTrustAuthenticationExecutor) i.e(orionReviewSelectionModule.provideHighTrustExecutor$orion_ui_release(mADispatchers, authenticationManager));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAHighTrustAuthenticationExecutor m906get() {
        return provideHighTrustExecutor$orion_ui_release(this.module, (MADispatchers) this.coroutineDispatchersProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get());
    }
}
