package com.disney.wdpro.ma.orion.ui.genie_intro.v2;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class OrionGeniePlusV2IntroViewModel$checkProductAvailability$1$uiState$1 extends FunctionReferenceImpl implements Function0<Unit> {
    OrionGeniePlusV2IntroViewModel$checkProductAvailability$1$uiState$1(Object obj) {
        super(0, obj, OrionGeniePlusV2IntroViewModel.class, "fetchAndDisplayData", "fetchAndDisplayData()V", 0);
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        m417invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m417invoke() {
        ((OrionGeniePlusV2IntroViewModel) ((CallableReference) this).receiver).fetchAndDisplayData();
    }
}
