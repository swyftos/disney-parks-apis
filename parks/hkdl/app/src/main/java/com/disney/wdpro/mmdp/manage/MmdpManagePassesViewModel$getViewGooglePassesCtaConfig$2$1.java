package com.disney.wdpro.mmdp.manage;

import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.park.actionsheet.anim.ActionSheetAnimator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class MmdpManagePassesViewModel$getViewGooglePassesCtaConfig$2$1 extends FunctionReferenceImpl implements Function1<IntentNavigationEntry, Unit> {
    MmdpManagePassesViewModel$getViewGooglePassesCtaConfig$2$1(Object obj) {
        super(1, obj, MmdpManagePassesViewModel.class, "getViewGooglePassesClickAction", "getViewGooglePassesClickAction(Lcom/disney/wdpro/aligator/IntentNavigationEntry;)V", 0);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((IntentNavigationEntry) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(IntentNavigationEntry intentNavigationEntry) {
        Intrinsics.checkNotNullParameter(intentNavigationEntry, "p0");
        ((MmdpManagePassesViewModel) ((CallableReference) this).receiver).getViewGooglePassesClickAction(intentNavigationEntry);
    }
}
