package com.disney.wdpro.mmdp.manage;

import com.disney.wdpro.mmdp.manage.adapter.GuestDigitalPassDelegateAdapter;
import com.disney.wdpro.park.actionsheet.anim.ActionSheetAnimator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class MmdpManagePassesViewModel$getScreenType$2$1 extends FunctionReferenceImpl implements Function1<GuestDigitalPassDelegateAdapter.Model, Unit> {
    MmdpManagePassesViewModel$getScreenType$2$1(Object obj) {
        super(1, obj, MmdpManagePassesViewModel.class, "getThemeSelectionAction", "getThemeSelectionAction(Lcom/disney/wdpro/mmdp/manage/adapter/GuestDigitalPassDelegateAdapter$Model;)V", 0);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((GuestDigitalPassDelegateAdapter.Model) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(GuestDigitalPassDelegateAdapter.Model model) {
        Intrinsics.checkNotNullParameter(model, "p0");
        ((MmdpManagePassesViewModel) ((CallableReference) this).receiver).getThemeSelectionAction(model);
    }
}
