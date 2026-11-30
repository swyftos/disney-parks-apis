package com.disney.wdpro.eservices_ui.olci.ui.screens;

import com.disney.wdpro.eservices_ui.olci.viewmodels.ResortMessagingViewModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class CheckInResortMessagingScreenKt$CheckInResortMessagingRoute$1$1 extends FunctionReferenceImpl implements Function1<Integer, Unit> {
    CheckInResortMessagingScreenKt$CheckInResortMessagingRoute$1$1(Object obj) {
        super(1, obj, ResortMessagingViewModel.class, "onOptionSelected", "onOptionSelected(I)V", 0);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke(((Number) obj).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(int i) {
        ((ResortMessagingViewModel) ((CallableReference) this).receiver).onOptionSelected(i);
    }
}
