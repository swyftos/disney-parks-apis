package com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.eligible_experiences;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class OrionEligibleExperiencesModalViewModel$fetchEligibleExperiences$input$1 extends FunctionReferenceImpl implements Function0<Unit> {
    OrionEligibleExperiencesModalViewModel$fetchEligibleExperiences$input$1(Object obj) {
        super(0, obj, OrionEligibleExperiencesModalViewModel.class, "onRetryCtaClicked", "onRetryCtaClicked()V", 0);
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        m750invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m750invoke() {
        ((OrionEligibleExperiencesModalViewModel) ((CallableReference) this).receiver).onRetryCtaClicked();
    }
}
