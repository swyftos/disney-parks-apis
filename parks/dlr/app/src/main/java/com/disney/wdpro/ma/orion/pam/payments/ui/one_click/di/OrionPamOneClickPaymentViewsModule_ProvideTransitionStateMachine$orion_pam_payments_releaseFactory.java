package com.disney.wdpro.ma.orion.pam.payments.ui.one_click.di;

import com.disney.wdpro.ma.orion.pam.payments.ui.one_click.OrionPamOneClickTransitionStateMachine;
import com.disney.wdpro.ma.support.core.graphics.MACrossFadeAnimator;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class OrionPamOneClickPaymentViewsModule_ProvideTransitionStateMachine$orion_pam_payments_releaseFactory implements e<OrionPamOneClickTransitionStateMachine> {
    private final j<MACrossFadeAnimator> crossFadeAnimatorProvider;
    private final OrionPamOneClickPaymentViewsModule module;

    private OrionPamOneClickPaymentViewsModule_ProvideTransitionStateMachine$orion_pam_payments_releaseFactory(OrionPamOneClickPaymentViewsModule orionPamOneClickPaymentViewsModule, j<MACrossFadeAnimator> jVar) {
        this.module = orionPamOneClickPaymentViewsModule;
        this.crossFadeAnimatorProvider = jVar;
    }

    public static OrionPamOneClickPaymentViewsModule_ProvideTransitionStateMachine$orion_pam_payments_releaseFactory create(OrionPamOneClickPaymentViewsModule orionPamOneClickPaymentViewsModule, j<MACrossFadeAnimator> jVar) {
        return new OrionPamOneClickPaymentViewsModule_ProvideTransitionStateMachine$orion_pam_payments_releaseFactory(orionPamOneClickPaymentViewsModule, jVar);
    }

    public static OrionPamOneClickTransitionStateMachine provideTransitionStateMachine$orion_pam_payments_release(OrionPamOneClickPaymentViewsModule orionPamOneClickPaymentViewsModule, MACrossFadeAnimator mACrossFadeAnimator) {
        return (OrionPamOneClickTransitionStateMachine) i.e(orionPamOneClickPaymentViewsModule.provideTransitionStateMachine$orion_pam_payments_release(mACrossFadeAnimator));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionPamOneClickTransitionStateMachine m171get() {
        return provideTransitionStateMachine$orion_pam_payments_release(this.module, (MACrossFadeAnimator) this.crossFadeAnimatorProvider.get());
    }
}
