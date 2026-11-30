package com.disney.wdpro.ma.orion.ui.booked_experiences;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Parcelable;
import com.disney.wdpro.ma.orion.ui.booked_experiences.config.FlexBookingCTAData;
import com.disney.wdpro.ma.orion.ui.booked_experiences.config.FlexBookingDetailCTAData;
import com.disney.wdpro.ma.orion.ui.booked_experiences.config.FlexCancelCTAData;
import com.disney.wdpro.ma.orion.ui.booked_experiences.config.FlexModifyPlanCTAData;
import com.disney.wdpro.ma.orion.ui.booked_experiences.config.IndividualLightningLaneDetailCTAData;
import com.disney.wdpro.ma.orion.ui.booked_experiences.config.IndividualLightningLaneModifyPlanCTAData;
import com.disney.wdpro.ma.orion.ui.booked_experiences.config.IndividualLightningLanePurchaseCTAData;
import com.disney.wdpro.ma.orion.ui.booked_experiences.config.OrionBookedExperienceModalNavData;
import com.disney.wdpro.ma.orion.ui.booked_experiences.config.VirtualQueueDetailCTAData;
import com.disney.wdpro.ma.orion.ui.booked_experiences.config.VirtualQueueJoinAnotherCTAData;
import com.disney.wdpro.ma.orion.ui.booked_experiences.config.VirtualQueueLeaveQueueCTAData;
import com.disney.wdpro.ma.orion.ui.booked_experiences.config.VirtualQueueRedeemCTAData;
import com.disney.wdpro.ma.support.core.result.Result;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0001\u0018\u00002\u001e\u0012\u0004\u0012\u00020\u0002\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u00050\u0001B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\rJ1\u0010\u0011\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u00052\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/booked_experiences/OrionBookedExperienceModalActivityContract;", "Lh/a;", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/OrionBookedExperienceModalNavData;", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/OrionBookedExperienceModalActivityResult;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "<init>", "()V", "Landroid/content/Context;", "context", "input", "Landroid/content/Intent;", "createIntent", "(Landroid/content/Context;Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/OrionBookedExperienceModalNavData;)Landroid/content/Intent;", "", "resultCode", "intent", "parseResult", "(ILandroid/content/Intent;)Lcom/disney/wdpro/ma/support/core/result/Result;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionBookedExperienceModalActivityContract.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionBookedExperienceModalActivityContract.kt\ncom/disney/wdpro/ma/orion/ui/booked_experiences/OrionBookedExperienceModalActivityContract\n+ 2 IntentExtensions.kt\ncom/disney/wdpro/ma/support/core/extensions/IntentExtensionsKt\n*L\n1#1,188:1\n9#2,4:189\n9#2,4:193\n9#2,4:197\n9#2,4:201\n9#2,4:205\n9#2,4:209\n9#2,4:213\n9#2,4:217\n9#2,4:221\n9#2,4:225\n9#2,4:229\n9#2,4:233\n9#2,4:237\n*S KotlinDebug\n*F\n+ 1 OrionBookedExperienceModalActivityContract.kt\ncom/disney/wdpro/ma/orion/ui/booked_experiences/OrionBookedExperienceModalActivityContract\n*L\n66#1:189,4\n67#1:193,4\n68#1:197,4\n69#1:201,4\n70#1:205,4\n71#1:209,4\n72#1:213,4\n73#1:217,4\n74#1:221,4\n75#1:225,4\n76#1:229,4\n77#1:233,4\n78#1:237,4\n*E\n"})
public final class OrionBookedExperienceModalActivityContract extends h.a<OrionBookedExperienceModalNavData, Result<? extends OrionBookedExperienceModalActivityResult>> {
    public static final int $stable = 8;

    @NotNull
    public Intent createIntent(@NotNull Context context, @NotNull OrionBookedExperienceModalNavData input) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(input, "input");
        return OrionBookedExperienceModalActivity.INSTANCE.createIntent(context, input);
    }

    @NotNull
    /* JADX INFO: renamed from: parseResult, reason: merged with bridge method [inline-methods] */
    public Result<OrionBookedExperienceModalActivityResult> m6parseResult(int resultCode, @Nullable Intent intent) {
        Parcelable parcelable;
        Parcelable parcelable2;
        Parcelable parcelable3;
        Parcelable parcelable4;
        Parcelable parcelable5;
        Parcelable parcelable6;
        Parcelable parcelable7;
        Parcelable parcelable8;
        Parcelable parcelable9;
        Parcelable parcelable10;
        Parcelable parcelable11;
        Parcelable parcelable12;
        Parcelable parcelable13;
        if (resultCode != -1 || intent == null) {
            return new Result.Failure(new OrionBookedExperienceModalErrorException("Modal was not successful"));
        }
        boolean booleanExtra = intent.getBooleanExtra(OrionBookedExperienceModalFragment.BOOKED_EXPERIENCE_NAV_SWITCH_TO_MY_DAY_TAB, false);
        int i = Build.VERSION.SDK_INT;
        if (i >= 33) {
            parcelable = (Parcelable) intent.getParcelableExtra(OrionBookedExperienceModalFragment.BOOKED_EXPERIENCE_NAV_TO_FLEX_BOOKING_FLOW, FlexBookingCTAData.class);
        } else {
            Parcelable parcelableExtra = intent.getParcelableExtra(OrionBookedExperienceModalFragment.BOOKED_EXPERIENCE_NAV_TO_FLEX_BOOKING_FLOW);
            if (!(parcelableExtra instanceof FlexBookingCTAData)) {
                parcelableExtra = null;
            }
            parcelable = (FlexBookingCTAData) parcelableExtra;
        }
        FlexBookingCTAData flexBookingCTAData = (FlexBookingCTAData) parcelable;
        if (i >= 33) {
            parcelable2 = (Parcelable) intent.getParcelableExtra(OrionBookedExperienceModalFragment.BOOKED_EXPERIENCE_NAV_TO_ILL_PURCHASE_FLOW, IndividualLightningLanePurchaseCTAData.class);
        } else {
            Parcelable parcelableExtra2 = intent.getParcelableExtra(OrionBookedExperienceModalFragment.BOOKED_EXPERIENCE_NAV_TO_ILL_PURCHASE_FLOW);
            if (!(parcelableExtra2 instanceof IndividualLightningLanePurchaseCTAData)) {
                parcelableExtra2 = null;
            }
            parcelable2 = (IndividualLightningLanePurchaseCTAData) parcelableExtra2;
        }
        IndividualLightningLanePurchaseCTAData individualLightningLanePurchaseCTAData = (IndividualLightningLanePurchaseCTAData) parcelable2;
        if (i >= 33) {
            parcelable3 = (Parcelable) intent.getParcelableExtra(OrionBookedExperienceModalFragment.BOOKED_EXPERIENCE_NAV_TO_FLEX_DETAILS, FlexBookingDetailCTAData.class);
        } else {
            Parcelable parcelableExtra3 = intent.getParcelableExtra(OrionBookedExperienceModalFragment.BOOKED_EXPERIENCE_NAV_TO_FLEX_DETAILS);
            if (!(parcelableExtra3 instanceof FlexBookingDetailCTAData)) {
                parcelableExtra3 = null;
            }
            parcelable3 = (FlexBookingDetailCTAData) parcelableExtra3;
        }
        FlexBookingDetailCTAData flexBookingDetailCTAData = (FlexBookingDetailCTAData) parcelable3;
        if (i >= 33) {
            parcelable4 = (Parcelable) intent.getParcelableExtra(OrionBookedExperienceModalFragment.BOOKED_EXPERIENCE_NAV_TO_FLEX_MODS, FlexModifyPlanCTAData.class);
        } else {
            Parcelable parcelableExtra4 = intent.getParcelableExtra(OrionBookedExperienceModalFragment.BOOKED_EXPERIENCE_NAV_TO_FLEX_MODS);
            if (!(parcelableExtra4 instanceof FlexModifyPlanCTAData)) {
                parcelableExtra4 = null;
            }
            parcelable4 = (FlexModifyPlanCTAData) parcelableExtra4;
        }
        FlexModifyPlanCTAData flexModifyPlanCTAData = (FlexModifyPlanCTAData) parcelable4;
        if (i >= 33) {
            parcelable5 = (Parcelable) intent.getParcelableExtra(OrionBookedExperienceModalFragment.BOOKED_EXPERIENCE_NAV_TO_ILL_MODS, IndividualLightningLaneModifyPlanCTAData.class);
        } else {
            Parcelable parcelableExtra5 = intent.getParcelableExtra(OrionBookedExperienceModalFragment.BOOKED_EXPERIENCE_NAV_TO_ILL_MODS);
            if (!(parcelableExtra5 instanceof IndividualLightningLaneModifyPlanCTAData)) {
                parcelableExtra5 = null;
            }
            parcelable5 = (IndividualLightningLaneModifyPlanCTAData) parcelableExtra5;
        }
        IndividualLightningLaneModifyPlanCTAData individualLightningLaneModifyPlanCTAData = (IndividualLightningLaneModifyPlanCTAData) parcelable5;
        if (i >= 33) {
            parcelable6 = (Parcelable) intent.getParcelableExtra(OrionBookedExperienceModalFragment.BOOKED_EXPERIENCE_NAV_TO_FLEX_CANCEL, FlexCancelCTAData.class);
        } else {
            Parcelable parcelableExtra6 = intent.getParcelableExtra(OrionBookedExperienceModalFragment.BOOKED_EXPERIENCE_NAV_TO_FLEX_CANCEL);
            if (!(parcelableExtra6 instanceof FlexCancelCTAData)) {
                parcelableExtra6 = null;
            }
            parcelable6 = (FlexCancelCTAData) parcelableExtra6;
        }
        FlexCancelCTAData flexCancelCTAData = (FlexCancelCTAData) parcelable6;
        if (i >= 33) {
            parcelable7 = (Parcelable) intent.getParcelableExtra(OrionBookedExperienceModalFragment.BOOKED_EXPERIENCE_NAV_TO_ILL_DETAILS, IndividualLightningLaneDetailCTAData.class);
        } else {
            Parcelable parcelableExtra7 = intent.getParcelableExtra(OrionBookedExperienceModalFragment.BOOKED_EXPERIENCE_NAV_TO_ILL_DETAILS);
            if (!(parcelableExtra7 instanceof IndividualLightningLaneDetailCTAData)) {
                parcelableExtra7 = null;
            }
            parcelable7 = (IndividualLightningLaneDetailCTAData) parcelableExtra7;
        }
        IndividualLightningLaneDetailCTAData individualLightningLaneDetailCTAData = (IndividualLightningLaneDetailCTAData) parcelable7;
        if (i >= 33) {
            parcelable8 = (Parcelable) intent.getParcelableExtra(OrionBookedExperienceModalFragment.BOOKED_EXPERIENCE_NAV_TO_VQ_DETAILS, VirtualQueueDetailCTAData.class);
        } else {
            Parcelable parcelableExtra8 = intent.getParcelableExtra(OrionBookedExperienceModalFragment.BOOKED_EXPERIENCE_NAV_TO_VQ_DETAILS);
            if (!(parcelableExtra8 instanceof VirtualQueueDetailCTAData)) {
                parcelableExtra8 = null;
            }
            parcelable8 = (VirtualQueueDetailCTAData) parcelableExtra8;
        }
        VirtualQueueDetailCTAData virtualQueueDetailCTAData = (VirtualQueueDetailCTAData) parcelable8;
        if (i >= 33) {
            parcelable9 = (Parcelable) intent.getParcelableExtra(OrionBookedExperienceModalFragment.BOOKED_EXPERIENCE_NAV_TO_VQ_JOIN_ANOTHER, VirtualQueueJoinAnotherCTAData.class);
        } else {
            Parcelable parcelableExtra9 = intent.getParcelableExtra(OrionBookedExperienceModalFragment.BOOKED_EXPERIENCE_NAV_TO_VQ_JOIN_ANOTHER);
            if (!(parcelableExtra9 instanceof VirtualQueueJoinAnotherCTAData)) {
                parcelableExtra9 = null;
            }
            parcelable9 = (VirtualQueueJoinAnotherCTAData) parcelableExtra9;
        }
        VirtualQueueJoinAnotherCTAData virtualQueueJoinAnotherCTAData = (VirtualQueueJoinAnotherCTAData) parcelable9;
        if (i >= 33) {
            parcelable10 = (Parcelable) intent.getParcelableExtra(OrionBookedExperienceModalFragment.BOOKED_EXPERIENCE_NAV_TO_VQ_LEAVE_QUEUE, VirtualQueueLeaveQueueCTAData.class);
        } else {
            Parcelable parcelableExtra10 = intent.getParcelableExtra(OrionBookedExperienceModalFragment.BOOKED_EXPERIENCE_NAV_TO_VQ_LEAVE_QUEUE);
            if (!(parcelableExtra10 instanceof VirtualQueueLeaveQueueCTAData)) {
                parcelableExtra10 = null;
            }
            parcelable10 = (VirtualQueueLeaveQueueCTAData) parcelableExtra10;
        }
        VirtualQueueLeaveQueueCTAData virtualQueueLeaveQueueCTAData = (VirtualQueueLeaveQueueCTAData) parcelable10;
        if (i >= 33) {
            parcelable11 = (Parcelable) intent.getParcelableExtra(OrionBookedExperienceModalFragment.BOOKED_EXPERIENCE_NAV_TO_VQ_REDEEM, VirtualQueueRedeemCTAData.class);
        } else {
            Parcelable parcelableExtra11 = intent.getParcelableExtra(OrionBookedExperienceModalFragment.BOOKED_EXPERIENCE_NAV_TO_VQ_REDEEM);
            if (!(parcelableExtra11 instanceof VirtualQueueRedeemCTAData)) {
                parcelableExtra11 = null;
            }
            parcelable11 = (VirtualQueueRedeemCTAData) parcelableExtra11;
        }
        VirtualQueueRedeemCTAData virtualQueueRedeemCTAData = (VirtualQueueRedeemCTAData) parcelable11;
        if (i >= 33) {
            parcelable12 = (Parcelable) intent.getParcelableExtra(OrionBookedExperienceModalFragment.BOOKED_EXPERIENCE_NAV_TO_FLEX_REDEEM, FlexBookingDetailCTAData.class);
        } else {
            Parcelable parcelableExtra12 = intent.getParcelableExtra(OrionBookedExperienceModalFragment.BOOKED_EXPERIENCE_NAV_TO_FLEX_REDEEM);
            if (!(parcelableExtra12 instanceof FlexBookingDetailCTAData)) {
                parcelableExtra12 = null;
            }
            parcelable12 = (FlexBookingDetailCTAData) parcelableExtra12;
        }
        FlexBookingDetailCTAData flexBookingDetailCTAData2 = (FlexBookingDetailCTAData) parcelable12;
        if (i >= 33) {
            parcelable13 = (Parcelable) intent.getParcelableExtra(OrionBookedExperienceModalFragment.BOOKED_EXPERIENCE_NAV_TO_ILL_REDEEM, IndividualLightningLaneDetailCTAData.class);
        } else {
            Parcelable parcelableExtra13 = intent.getParcelableExtra(OrionBookedExperienceModalFragment.BOOKED_EXPERIENCE_NAV_TO_ILL_REDEEM);
            if (!(parcelableExtra13 instanceof IndividualLightningLaneDetailCTAData)) {
                parcelableExtra13 = null;
            }
            parcelable13 = (IndividualLightningLaneDetailCTAData) parcelableExtra13;
        }
        IndividualLightningLaneDetailCTAData individualLightningLaneDetailCTAData2 = (IndividualLightningLaneDetailCTAData) parcelable13;
        if (booleanExtra) {
            return new Result.Success(new OrionBookedExperienceModalActivityResult(OrionBookedExperienceModalActivityCTAAction.SwitchToMyDayTab.INSTANCE));
        }
        if (flexBookingCTAData != null) {
            return new Result.Success(new OrionBookedExperienceModalActivityResult(new OrionBookedExperienceModalActivityCTAAction.NavigateToFlexBookingFlow(flexBookingCTAData)));
        }
        if (individualLightningLanePurchaseCTAData != null) {
            return new Result.Success(new OrionBookedExperienceModalActivityResult(new OrionBookedExperienceModalActivityCTAAction.NavigateToILLPurchaseFlow(individualLightningLanePurchaseCTAData)));
        }
        if (flexBookingDetailCTAData != null) {
            return new Result.Success(new OrionBookedExperienceModalActivityResult(new OrionBookedExperienceModalActivityCTAAction.NavigateToFlexDetail(flexBookingDetailCTAData)));
        }
        if (flexModifyPlanCTAData != null) {
            return new Result.Success(new OrionBookedExperienceModalActivityResult(new OrionBookedExperienceModalActivityCTAAction.NavigateToFlexModFlow(flexModifyPlanCTAData)));
        }
        if (individualLightningLaneModifyPlanCTAData != null) {
            return new Result.Success(new OrionBookedExperienceModalActivityResult(new OrionBookedExperienceModalActivityCTAAction.NavigateToILLModFlow(individualLightningLaneModifyPlanCTAData)));
        }
        if (individualLightningLaneDetailCTAData != null) {
            return new Result.Success(new OrionBookedExperienceModalActivityResult(new OrionBookedExperienceModalActivityCTAAction.NavigateToILLDetail(individualLightningLaneDetailCTAData)));
        }
        if (flexCancelCTAData != null) {
            return new Result.Success(new OrionBookedExperienceModalActivityResult(new OrionBookedExperienceModalActivityCTAAction.NavigateToFlexCancel(flexCancelCTAData)));
        }
        if (virtualQueueDetailCTAData != null) {
            return new Result.Success(new OrionBookedExperienceModalActivityResult(new OrionBookedExperienceModalActivityCTAAction.NavigateToVQDetail(virtualQueueDetailCTAData)));
        }
        if (virtualQueueJoinAnotherCTAData != null) {
            return new Result.Success(new OrionBookedExperienceModalActivityResult(new OrionBookedExperienceModalActivityCTAAction.NavigateToVQJoinAnother(virtualQueueJoinAnotherCTAData)));
        }
        if (virtualQueueLeaveQueueCTAData != null) {
            return new Result.Success(new OrionBookedExperienceModalActivityResult(new OrionBookedExperienceModalActivityCTAAction.NavigateToVQLeave(virtualQueueLeaveQueueCTAData)));
        }
        if (virtualQueueRedeemCTAData != null) {
            return new Result.Success(new OrionBookedExperienceModalActivityResult(new OrionBookedExperienceModalActivityCTAAction.NavigateToVQRedeem(virtualQueueRedeemCTAData)));
        }
        if (flexBookingDetailCTAData2 != null) {
            return new Result.Success(new OrionBookedExperienceModalActivityResult(new OrionBookedExperienceModalActivityCTAAction.NavigateToFlexRedeem(flexBookingDetailCTAData2)));
        }
        if (individualLightningLaneDetailCTAData2 != null) {
            return new Result.Success(new OrionBookedExperienceModalActivityResult(new OrionBookedExperienceModalActivityCTAAction.NavigateToILLRedeem(individualLightningLaneDetailCTAData2)));
        }
        return new Result.Failure(new OrionBookedExperienceModalErrorException("Modal has unknown resultCode " + resultCode));
    }
}
