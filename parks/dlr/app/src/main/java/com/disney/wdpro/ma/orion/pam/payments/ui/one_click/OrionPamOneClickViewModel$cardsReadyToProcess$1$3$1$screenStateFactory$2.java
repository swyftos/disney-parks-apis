package com.disney.wdpro.ma.orion.pam.payments.ui.one_click;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class OrionPamOneClickViewModel$cardsReadyToProcess$1$3$1$screenStateFactory$2 extends FunctionReferenceImpl implements Function0<Unit> {
    OrionPamOneClickViewModel$cardsReadyToProcess$1$3$1$screenStateFactory$2(Object obj) {
        super(0, obj, OrionPamOneClickViewModel.class, "onTermsAndConditionsClicked", "onTermsAndConditionsClicked()V", 0);
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        m138invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m138invoke() {
        ((OrionPamOneClickViewModel) ((CallableReference) this).receiver).onTermsAndConditionsClicked();
    }
}
