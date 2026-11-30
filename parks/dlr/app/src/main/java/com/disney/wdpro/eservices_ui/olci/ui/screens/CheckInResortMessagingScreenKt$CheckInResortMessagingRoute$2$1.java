package com.disney.wdpro.eservices_ui.olci.ui.screens;

import com.disney.wdpro.eservices_ui.olci.viewmodels.ResortMessagingViewModel;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class CheckInResortMessagingScreenKt$CheckInResortMessagingRoute$2$1 extends FunctionReferenceImpl implements Function1<String, Unit> {
    CheckInResortMessagingScreenKt$CheckInResortMessagingRoute$2$1(Object obj) {
        super(1, obj, ResortMessagingViewModel.class, "onNumberChange", "onNumberChange(Ljava/lang/String;)V", 0);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) throws IOException {
        invoke((String) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(String str) throws IOException {
        Intrinsics.checkNotNullParameter(str, "p0");
        ((ResortMessagingViewModel) ((CallableReference) this).receiver).onNumberChange(str);
    }
}
