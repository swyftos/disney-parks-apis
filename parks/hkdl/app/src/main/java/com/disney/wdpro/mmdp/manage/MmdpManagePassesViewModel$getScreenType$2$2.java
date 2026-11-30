package com.disney.wdpro.mmdp.manage;

import com.disney.wdpro.mmdp.data.model.content.MmdpLearnMoreCard;
import com.disney.wdpro.park.actionsheet.anim.ActionSheetAnimator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class MmdpManagePassesViewModel$getScreenType$2$2 extends FunctionReferenceImpl implements Function1<MmdpLearnMoreCard.LearnMoreCardDestination, Unit> {
    MmdpManagePassesViewModel$getScreenType$2$2(Object obj) {
        super(1, obj, MmdpManagePassesViewModel.class, "getLearnMoreAction", "getLearnMoreAction(Lcom/disney/wdpro/mmdp/data/model/content/MmdpLearnMoreCard$LearnMoreCardDestination;)V", 0);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((MmdpLearnMoreCard.LearnMoreCardDestination) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(MmdpLearnMoreCard.LearnMoreCardDestination learnMoreCardDestination) {
        Intrinsics.checkNotNullParameter(learnMoreCardDestination, "p0");
        ((MmdpManagePassesViewModel) ((CallableReference) this).receiver).getLearnMoreAction(learnMoreCardDestination);
    }
}
