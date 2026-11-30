package com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.eligible_experiences;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class OrionEligibleExperiencesModalActivityV2$onCreate$3$2$1$1 extends FunctionReferenceImpl implements Function0<Unit> {
    OrionEligibleExperiencesModalActivityV2$onCreate$3$2$1$1(Object obj) {
        super(0, obj, OrionEligibleExperiencesModalActivityV2.class, "onModalDismissed", "onModalDismissed()V", 0);
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        m748invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m748invoke() {
        ((OrionEligibleExperiencesModalActivityV2) ((CallableReference) this).receiver).onModalDismissed();
    }
}
