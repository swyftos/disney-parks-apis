package com.disney.wdpro.ma.orion.payments.ui.one_click.di;

import com.disney.wdpro.ma.orion.payments.ui.one_click.OrionOneClickTransitionStateMachine;
import com.disney.wdpro.ma.support.core.graphics.MACrossFadeAnimator;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes10.dex */
public final class OrionOneClickPaymentViewsModule_ProvideTransitionStateMachine$orion_payments_releaseFactory implements e<OrionOneClickTransitionStateMachine> {
    private final j<MACrossFadeAnimator> crossFadeAnimatorProvider;
    private final OrionOneClickPaymentViewsModule module;

    private OrionOneClickPaymentViewsModule_ProvideTransitionStateMachine$orion_payments_releaseFactory(OrionOneClickPaymentViewsModule orionOneClickPaymentViewsModule, j<MACrossFadeAnimator> jVar) {
        this.module = orionOneClickPaymentViewsModule;
        this.crossFadeAnimatorProvider = jVar;
    }

    public static OrionOneClickPaymentViewsModule_ProvideTransitionStateMachine$orion_payments_releaseFactory create(OrionOneClickPaymentViewsModule orionOneClickPaymentViewsModule, j<MACrossFadeAnimator> jVar) {
        return new OrionOneClickPaymentViewsModule_ProvideTransitionStateMachine$orion_payments_releaseFactory(orionOneClickPaymentViewsModule, jVar);
    }

    public static OrionOneClickTransitionStateMachine provideTransitionStateMachine$orion_payments_release(OrionOneClickPaymentViewsModule orionOneClickPaymentViewsModule, MACrossFadeAnimator mACrossFadeAnimator) {
        return (OrionOneClickTransitionStateMachine) i.e(orionOneClickPaymentViewsModule.provideTransitionStateMachine$orion_payments_release(mACrossFadeAnimator));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionOneClickTransitionStateMachine m49get() {
        return provideTransitionStateMachine$orion_payments_release(this.module, (MACrossFadeAnimator) this.crossFadeAnimatorProvider.get());
    }
}
