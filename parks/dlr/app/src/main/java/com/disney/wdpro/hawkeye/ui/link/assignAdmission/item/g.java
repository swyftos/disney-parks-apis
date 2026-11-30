package com.disney.wdpro.hawkeye.ui.link.assignAdmission.item;

import com.disney.wdpro.hawkeye.domain.guest.model.HawkeyeAssignableGuestsInfo;
import com.disney.wdpro.hawkeye.ui.link.assignAdmission.HawkeyeAssignAdmissionActivity;
import com.disney.wdpro.ma.support.hyperion.group.MAHyperionRadioGroup;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J-\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H&¢\u0006\u0004\b\t\u0010\nJC\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00020\u00072\b\u0010\f\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u000e\u001a\u00020\r2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H&¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0011H&¢\u0006\u0004\b\u0013\u0010\u0014JW\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u0016\u001a\u00020\u00152\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u00112\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H&¢\u0006\u0004\b\u001d\u0010\u001eø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u001fÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/link/assignAdmission/item/g;", "", "Lcom/disney/wdpro/hawkeye/domain/guest/model/HawkeyeAssignableGuestsInfo$Guest;", "currentlyAssignedAdmission", "Lkotlin/Function0;", "", "ctaEventHandler", "", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "d", "(Lcom/disney/wdpro/hawkeye/domain/guest/model/HawkeyeAssignableGuestsInfo$Guest;Lkotlin/jvm/functions/Function0;)Ljava/util/List;", "assignableGuestsList", "selectedAssignableGuest", "Lcom/disney/wdpro/ma/support/hyperion/group/MAHyperionRadioGroup$MAOnCheckedChangeListener;", "onCheckedChangeListener", "a", "(Ljava/util/List;Lcom/disney/wdpro/hawkeye/domain/guest/model/HawkeyeAssignableGuestsInfo$Guest;Lcom/disney/wdpro/ma/support/hyperion/group/MAHyperionRadioGroup$MAOnCheckedChangeListener;Lkotlin/jvm/functions/Function0;)Ljava/util/List;", "Ldr/a;", "assignableGuestsSelectionScreenContent", "b", "(Ldr/a;)Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "", "isReassign", "temporalAdmissionsList", "Lcom/disney/wdpro/hawkeye/ui/link/assignAdmission/HawkeyeAssignAdmissionActivity$b;", "flowType", "screenContent", "primaryCtaEventHandler", "secondaryCtaEventHandler", "c", "(ZLjava/util/List;Lcom/disney/wdpro/hawkeye/ui/link/assignAdmission/HawkeyeAssignAdmissionActivity$b;Ldr/a;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)Ljava/util/List;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface g {
    @NotNull
    List<MADiffUtilAdapterItem> a(@NotNull List<HawkeyeAssignableGuestsInfo.Guest> assignableGuestsList, @Nullable HawkeyeAssignableGuestsInfo.Guest selectedAssignableGuest, @NotNull MAHyperionRadioGroup.MAOnCheckedChangeListener onCheckedChangeListener, @NotNull Function0<Unit> ctaEventHandler);

    @NotNull
    MADiffUtilAdapterItem b(@NotNull dr.a assignableGuestsSelectionScreenContent);

    @NotNull
    List<MADiffUtilAdapterItem> c(boolean isReassign, @NotNull List<HawkeyeAssignableGuestsInfo.Guest> temporalAdmissionsList, @NotNull HawkeyeAssignAdmissionActivity.b flowType, @NotNull dr.a screenContent, @NotNull Function0<Unit> primaryCtaEventHandler, @NotNull Function0<Unit> secondaryCtaEventHandler);

    @NotNull
    List<MADiffUtilAdapterItem> d(@Nullable HawkeyeAssignableGuestsInfo.Guest currentlyAssignedAdmission, @NotNull Function0<Unit> ctaEventHandler);
}
