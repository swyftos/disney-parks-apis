package com.disney.wdpro.ma.orion.ui.booked_experiences;

import com.disney.wdpro.ma.orion.ui.booked_experiences.config.FlexBookingCTAData;
import com.disney.wdpro.ma.orion.ui.booked_experiences.config.FlexBookingDetailCTAData;
import com.disney.wdpro.ma.orion.ui.booked_experiences.config.FlexCancelCTAData;
import com.disney.wdpro.ma.orion.ui.booked_experiences.config.FlexModifyPlanCTAData;
import com.disney.wdpro.ma.orion.ui.booked_experiences.config.IndividualLightningLaneDetailCTAData;
import com.disney.wdpro.ma.orion.ui.booked_experiences.config.IndividualLightningLaneModifyPlanCTAData;
import com.disney.wdpro.ma.orion.ui.booked_experiences.config.IndividualLightningLanePurchaseCTAData;
import com.disney.wdpro.ma.orion.ui.booked_experiences.config.VirtualQueueDetailCTAData;
import com.disney.wdpro.ma.orion.ui.booked_experiences.config.VirtualQueueJoinAnotherCTAData;
import com.disney.wdpro.ma.orion.ui.booked_experiences.config.VirtualQueueLeaveQueueCTAData;
import com.disney.wdpro.ma.orion.ui.booked_experiences.config.VirtualQueueRedeemCTAData;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b1\u0018\u00002\u00020\u0001:\u000e\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u000e\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001f¨\u0006 "}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/booked_experiences/OrionBookedExperienceModalActivityCTAAction;", "", "<init>", "()V", "SwitchToMyDayTab", "NavigateToILLPurchaseFlow", "NavigateToFlexBookingFlow", "NavigateToFlexModFlow", "NavigateToILLModFlow", "NavigateToILLDetail", "NavigateToFlexDetail", "NavigateToFlexCancel", "NavigateToVQDetail", "NavigateToVQLeave", "NavigateToVQJoinAnother", "NavigateToVQRedeem", "NavigateToFlexRedeem", "NavigateToILLRedeem", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/OrionBookedExperienceModalActivityCTAAction$NavigateToFlexBookingFlow;", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/OrionBookedExperienceModalActivityCTAAction$NavigateToFlexCancel;", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/OrionBookedExperienceModalActivityCTAAction$NavigateToFlexDetail;", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/OrionBookedExperienceModalActivityCTAAction$NavigateToFlexModFlow;", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/OrionBookedExperienceModalActivityCTAAction$NavigateToFlexRedeem;", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/OrionBookedExperienceModalActivityCTAAction$NavigateToILLDetail;", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/OrionBookedExperienceModalActivityCTAAction$NavigateToILLModFlow;", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/OrionBookedExperienceModalActivityCTAAction$NavigateToILLPurchaseFlow;", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/OrionBookedExperienceModalActivityCTAAction$NavigateToILLRedeem;", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/OrionBookedExperienceModalActivityCTAAction$NavigateToVQDetail;", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/OrionBookedExperienceModalActivityCTAAction$NavigateToVQJoinAnother;", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/OrionBookedExperienceModalActivityCTAAction$NavigateToVQLeave;", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/OrionBookedExperienceModalActivityCTAAction$NavigateToVQRedeem;", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/OrionBookedExperienceModalActivityCTAAction$SwitchToMyDayTab;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class OrionBookedExperienceModalActivityCTAAction {
    public static final int $stable = 0;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/booked_experiences/OrionBookedExperienceModalActivityCTAAction$NavigateToFlexBookingFlow;", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/OrionBookedExperienceModalActivityCTAAction;", "data", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/FlexBookingCTAData;", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/FlexBookingCTAData;)V", "getData", "()Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/FlexBookingCTAData;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class NavigateToFlexBookingFlow extends OrionBookedExperienceModalActivityCTAAction {
        public static final int $stable = 8;

        @NotNull
        private final FlexBookingCTAData data;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NavigateToFlexBookingFlow(@NotNull FlexBookingCTAData flexBookingCTAData) {
            super(null);
            Intrinsics.checkNotNullParameter(flexBookingCTAData, "data");
            this.data = flexBookingCTAData;
        }

        @NotNull
        public final FlexBookingCTAData getData() {
            return this.data;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/booked_experiences/OrionBookedExperienceModalActivityCTAAction$NavigateToFlexCancel;", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/OrionBookedExperienceModalActivityCTAAction;", "data", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/FlexCancelCTAData;", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/FlexCancelCTAData;)V", "getData", "()Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/FlexCancelCTAData;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class NavigateToFlexCancel extends OrionBookedExperienceModalActivityCTAAction {
        public static final int $stable = 8;

        @NotNull
        private final FlexCancelCTAData data;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NavigateToFlexCancel(@NotNull FlexCancelCTAData flexCancelCTAData) {
            super(null);
            Intrinsics.checkNotNullParameter(flexCancelCTAData, "data");
            this.data = flexCancelCTAData;
        }

        @NotNull
        public final FlexCancelCTAData getData() {
            return this.data;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/booked_experiences/OrionBookedExperienceModalActivityCTAAction$NavigateToFlexDetail;", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/OrionBookedExperienceModalActivityCTAAction;", "data", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/FlexBookingDetailCTAData;", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/FlexBookingDetailCTAData;)V", "getData", "()Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/FlexBookingDetailCTAData;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class NavigateToFlexDetail extends OrionBookedExperienceModalActivityCTAAction {
        public static final int $stable = 8;

        @NotNull
        private final FlexBookingDetailCTAData data;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NavigateToFlexDetail(@NotNull FlexBookingDetailCTAData flexBookingDetailCTAData) {
            super(null);
            Intrinsics.checkNotNullParameter(flexBookingDetailCTAData, "data");
            this.data = flexBookingDetailCTAData;
        }

        @NotNull
        public final FlexBookingDetailCTAData getData() {
            return this.data;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/booked_experiences/OrionBookedExperienceModalActivityCTAAction$NavigateToFlexModFlow;", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/OrionBookedExperienceModalActivityCTAAction;", "data", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/FlexModifyPlanCTAData;", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/FlexModifyPlanCTAData;)V", "getData", "()Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/FlexModifyPlanCTAData;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class NavigateToFlexModFlow extends OrionBookedExperienceModalActivityCTAAction {
        public static final int $stable = 8;

        @NotNull
        private final FlexModifyPlanCTAData data;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NavigateToFlexModFlow(@NotNull FlexModifyPlanCTAData flexModifyPlanCTAData) {
            super(null);
            Intrinsics.checkNotNullParameter(flexModifyPlanCTAData, "data");
            this.data = flexModifyPlanCTAData;
        }

        @NotNull
        public final FlexModifyPlanCTAData getData() {
            return this.data;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/booked_experiences/OrionBookedExperienceModalActivityCTAAction$NavigateToFlexRedeem;", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/OrionBookedExperienceModalActivityCTAAction;", "data", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/FlexBookingDetailCTAData;", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/FlexBookingDetailCTAData;)V", "getData", "()Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/FlexBookingDetailCTAData;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class NavigateToFlexRedeem extends OrionBookedExperienceModalActivityCTAAction {
        public static final int $stable = 8;

        @NotNull
        private final FlexBookingDetailCTAData data;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NavigateToFlexRedeem(@NotNull FlexBookingDetailCTAData flexBookingDetailCTAData) {
            super(null);
            Intrinsics.checkNotNullParameter(flexBookingDetailCTAData, "data");
            this.data = flexBookingDetailCTAData;
        }

        @NotNull
        public final FlexBookingDetailCTAData getData() {
            return this.data;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/booked_experiences/OrionBookedExperienceModalActivityCTAAction$NavigateToILLDetail;", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/OrionBookedExperienceModalActivityCTAAction;", "data", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/IndividualLightningLaneDetailCTAData;", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/IndividualLightningLaneDetailCTAData;)V", "getData", "()Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/IndividualLightningLaneDetailCTAData;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class NavigateToILLDetail extends OrionBookedExperienceModalActivityCTAAction {
        public static final int $stable = 8;

        @NotNull
        private final IndividualLightningLaneDetailCTAData data;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NavigateToILLDetail(@NotNull IndividualLightningLaneDetailCTAData individualLightningLaneDetailCTAData) {
            super(null);
            Intrinsics.checkNotNullParameter(individualLightningLaneDetailCTAData, "data");
            this.data = individualLightningLaneDetailCTAData;
        }

        @NotNull
        public final IndividualLightningLaneDetailCTAData getData() {
            return this.data;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/booked_experiences/OrionBookedExperienceModalActivityCTAAction$NavigateToILLModFlow;", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/OrionBookedExperienceModalActivityCTAAction;", "data", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/IndividualLightningLaneModifyPlanCTAData;", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/IndividualLightningLaneModifyPlanCTAData;)V", "getData", "()Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/IndividualLightningLaneModifyPlanCTAData;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class NavigateToILLModFlow extends OrionBookedExperienceModalActivityCTAAction {
        public static final int $stable = 8;

        @NotNull
        private final IndividualLightningLaneModifyPlanCTAData data;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NavigateToILLModFlow(@NotNull IndividualLightningLaneModifyPlanCTAData individualLightningLaneModifyPlanCTAData) {
            super(null);
            Intrinsics.checkNotNullParameter(individualLightningLaneModifyPlanCTAData, "data");
            this.data = individualLightningLaneModifyPlanCTAData;
        }

        @NotNull
        public final IndividualLightningLaneModifyPlanCTAData getData() {
            return this.data;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/booked_experiences/OrionBookedExperienceModalActivityCTAAction$NavigateToILLPurchaseFlow;", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/OrionBookedExperienceModalActivityCTAAction;", "data", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/IndividualLightningLanePurchaseCTAData;", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/IndividualLightningLanePurchaseCTAData;)V", "getData", "()Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/IndividualLightningLanePurchaseCTAData;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class NavigateToILLPurchaseFlow extends OrionBookedExperienceModalActivityCTAAction {
        public static final int $stable = 8;

        @NotNull
        private final IndividualLightningLanePurchaseCTAData data;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NavigateToILLPurchaseFlow(@NotNull IndividualLightningLanePurchaseCTAData individualLightningLanePurchaseCTAData) {
            super(null);
            Intrinsics.checkNotNullParameter(individualLightningLanePurchaseCTAData, "data");
            this.data = individualLightningLanePurchaseCTAData;
        }

        @NotNull
        public final IndividualLightningLanePurchaseCTAData getData() {
            return this.data;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/booked_experiences/OrionBookedExperienceModalActivityCTAAction$NavigateToILLRedeem;", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/OrionBookedExperienceModalActivityCTAAction;", "data", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/IndividualLightningLaneDetailCTAData;", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/IndividualLightningLaneDetailCTAData;)V", "getData", "()Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/IndividualLightningLaneDetailCTAData;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class NavigateToILLRedeem extends OrionBookedExperienceModalActivityCTAAction {
        public static final int $stable = 8;

        @NotNull
        private final IndividualLightningLaneDetailCTAData data;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NavigateToILLRedeem(@NotNull IndividualLightningLaneDetailCTAData individualLightningLaneDetailCTAData) {
            super(null);
            Intrinsics.checkNotNullParameter(individualLightningLaneDetailCTAData, "data");
            this.data = individualLightningLaneDetailCTAData;
        }

        @NotNull
        public final IndividualLightningLaneDetailCTAData getData() {
            return this.data;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/booked_experiences/OrionBookedExperienceModalActivityCTAAction$NavigateToVQDetail;", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/OrionBookedExperienceModalActivityCTAAction;", "data", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/VirtualQueueDetailCTAData;", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/VirtualQueueDetailCTAData;)V", "getData", "()Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/VirtualQueueDetailCTAData;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class NavigateToVQDetail extends OrionBookedExperienceModalActivityCTAAction {
        public static final int $stable = 8;

        @NotNull
        private final VirtualQueueDetailCTAData data;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NavigateToVQDetail(@NotNull VirtualQueueDetailCTAData virtualQueueDetailCTAData) {
            super(null);
            Intrinsics.checkNotNullParameter(virtualQueueDetailCTAData, "data");
            this.data = virtualQueueDetailCTAData;
        }

        @NotNull
        public final VirtualQueueDetailCTAData getData() {
            return this.data;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/booked_experiences/OrionBookedExperienceModalActivityCTAAction$NavigateToVQJoinAnother;", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/OrionBookedExperienceModalActivityCTAAction;", "data", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/VirtualQueueJoinAnotherCTAData;", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/VirtualQueueJoinAnotherCTAData;)V", "getData", "()Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/VirtualQueueJoinAnotherCTAData;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class NavigateToVQJoinAnother extends OrionBookedExperienceModalActivityCTAAction {
        public static final int $stable = 8;

        @NotNull
        private final VirtualQueueJoinAnotherCTAData data;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NavigateToVQJoinAnother(@NotNull VirtualQueueJoinAnotherCTAData virtualQueueJoinAnotherCTAData) {
            super(null);
            Intrinsics.checkNotNullParameter(virtualQueueJoinAnotherCTAData, "data");
            this.data = virtualQueueJoinAnotherCTAData;
        }

        @NotNull
        public final VirtualQueueJoinAnotherCTAData getData() {
            return this.data;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/booked_experiences/OrionBookedExperienceModalActivityCTAAction$NavigateToVQLeave;", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/OrionBookedExperienceModalActivityCTAAction;", "data", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/VirtualQueueLeaveQueueCTAData;", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/VirtualQueueLeaveQueueCTAData;)V", "getData", "()Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/VirtualQueueLeaveQueueCTAData;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class NavigateToVQLeave extends OrionBookedExperienceModalActivityCTAAction {
        public static final int $stable = 8;

        @NotNull
        private final VirtualQueueLeaveQueueCTAData data;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NavigateToVQLeave(@NotNull VirtualQueueLeaveQueueCTAData virtualQueueLeaveQueueCTAData) {
            super(null);
            Intrinsics.checkNotNullParameter(virtualQueueLeaveQueueCTAData, "data");
            this.data = virtualQueueLeaveQueueCTAData;
        }

        @NotNull
        public final VirtualQueueLeaveQueueCTAData getData() {
            return this.data;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/booked_experiences/OrionBookedExperienceModalActivityCTAAction$NavigateToVQRedeem;", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/OrionBookedExperienceModalActivityCTAAction;", "data", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/VirtualQueueRedeemCTAData;", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/VirtualQueueRedeemCTAData;)V", "getData", "()Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/VirtualQueueRedeemCTAData;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class NavigateToVQRedeem extends OrionBookedExperienceModalActivityCTAAction {
        public static final int $stable = 8;

        @NotNull
        private final VirtualQueueRedeemCTAData data;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NavigateToVQRedeem(@NotNull VirtualQueueRedeemCTAData virtualQueueRedeemCTAData) {
            super(null);
            Intrinsics.checkNotNullParameter(virtualQueueRedeemCTAData, "data");
            this.data = virtualQueueRedeemCTAData;
        }

        @NotNull
        public final VirtualQueueRedeemCTAData getData() {
            return this.data;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/booked_experiences/OrionBookedExperienceModalActivityCTAAction$SwitchToMyDayTab;", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/OrionBookedExperienceModalActivityCTAAction;", "<init>", "()V", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class SwitchToMyDayTab extends OrionBookedExperienceModalActivityCTAAction {
        public static final int $stable = 0;

        @NotNull
        public static final SwitchToMyDayTab INSTANCE = new SwitchToMyDayTab();

        private SwitchToMyDayTab() {
            super(null);
        }
    }

    public /* synthetic */ OrionBookedExperienceModalActivityCTAAction(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private OrionBookedExperienceModalActivityCTAAction() {
    }
}
