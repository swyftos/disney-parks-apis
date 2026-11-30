package com.disney.wdpro.eservices_ui.olci.ui.screens;

import com.disney.wdpro.eservices_ui.olci.viewmodels.ResortMessagingViewModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class CheckInResortMessagingScreenKt$CheckInResortMessagingRoute$4$1 extends FunctionReferenceImpl implements Function0<Unit> {
    CheckInResortMessagingScreenKt$CheckInResortMessagingRoute$4$1(Object obj) {
        super(0, obj, ResortMessagingViewModel.class, "onRemoveEmailError", "onRemoveEmailError()V", 0);
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        m329invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m329invoke() {
        ((ResortMessagingViewModel) ((CallableReference) this).receiver).onRemoveEmailError();
    }
}
