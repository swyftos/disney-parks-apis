package com.disney.wdpro.sag.scanner.view;

import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
final /* synthetic */ class ScannerFragment$initObservers$1$2 extends FunctionReferenceImpl implements Function1<ScannerViewModel.ScannerStates, Unit> {
    ScannerFragment$initObservers$1$2(Object obj) {
        super(1, obj, ScannerFragment.class, "handleScreenState", "handleScreenState(Lcom/disney/wdpro/sag/scanner/view/ScannerViewModel$ScannerStates;)V", 0);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) throws NoWhenBranchMatchedException {
        invoke((ScannerViewModel.ScannerStates) obj);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void invoke(ScannerViewModel.ScannerStates scannerStates) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(scannerStates, "p0");
        ((ScannerFragment) ((CallableReference) this).receiver).handleScreenState(scannerStates);
    }
}
