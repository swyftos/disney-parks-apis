package com.disney.wdpro.photopasslib.ezprint.ui;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class EzPrintActivity$setUpComposeContent$composeView$1$1$1$1$2$1 extends FunctionReferenceImpl implements Function1<String, Unit> {
    EzPrintActivity$setUpComposeContent$composeView$1$1$1$1$2$1(Object obj) {
        super(1, obj, EzPrintActivity.class, "onContinueClick", "onContinueClick(Ljava/lang/String;)V", 0);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((String) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(String str) {
        Intrinsics.checkNotNullParameter(str, "p0");
        ((EzPrintActivity) ((CallableReference) this).receiver).onContinueClick(str);
    }
}
