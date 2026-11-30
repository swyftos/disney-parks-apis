package com.disney.wdpro.ma.orion.ui.booked_experiences;

import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import com.disney.wdpro.ma.orion.cms.dynamicdata.booked_experience.OrionBookedExperienceModalScreenContent;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionVirtualQueue;
import com.disney.wdpro.ma.orion.ui.booked_experiences.analytics.OrionBookedExperienceAnalyticsHelper;
import com.disney.wdpro.ma.orion.ui.booked_experiences.analytics.OrionBookedExperienceHalfStackAnalyticsHelper;
import com.disney.wdpro.ma.orion.ui.booked_experiences.config.FlexBookingCTAData;
import com.disney.wdpro.ma.orion.ui.booked_experiences.config.FlexBookingDetailCTAData;
import com.disney.wdpro.ma.orion.ui.booked_experiences.config.FlexCancelCTAData;
import com.disney.wdpro.ma.orion.ui.booked_experiences.config.FlexModifyPlanCTAData;
import com.disney.wdpro.ma.orion.ui.booked_experiences.config.IndividualLightningLaneDetailCTAData;
import com.disney.wdpro.ma.orion.ui.booked_experiences.config.IndividualLightningLaneModifyPlanCTAData;
import com.disney.wdpro.ma.orion.ui.booked_experiences.config.IndividualLightningLanePurchaseCTAData;
import com.disney.wdpro.ma.orion.ui.booked_experiences.config.OrionBookedExperienceModalNavData;
import com.disney.wdpro.ma.orion.ui.booked_experiences.config.OrionBookedExperienceType;
import com.disney.wdpro.ma.orion.ui.booked_experiences.config.VirtualQueueDetailCTAData;
import com.disney.wdpro.ma.orion.ui.booked_experiences.config.VirtualQueueJoinAnotherCTAData;
import com.disney.wdpro.ma.orion.ui.booked_experiences.config.VirtualQueueLeaveQueueCTAData;
import com.disney.wdpro.ma.orion.ui.booked_experiences.config.VirtualQueueRedeemCTAData;
import com.disney.wdpro.ma.orion.ui.booked_experiences.view_factory.OrionBookedExperiencesModalViewItemsFactory;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.configuration.MAParkAppConfiguration;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.couchbase.MAScreenContentSuspendRepository;
import com.disney.wdpro.ma.support.itinerary.cache.MAItinerary;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import java.time.LocalDate;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0001\u0018\u00002\u00020\u0001:\u0002-.B/\b\u0007\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0011\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001b\u001a\u00020\u0014¢\u0006\u0004\b\u001b\u0010\u0016R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u001cR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u001dR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u001eR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u001fR\u001c\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u001c\u0010%\u001a\b\u0012\u0004\u0012\u00020$0 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010#R\u0016\u0010\u0018\u001a\u00020\u00178\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0018\u0010&R\u0017\u0010*\u001a\b\u0012\u0004\u0012\u00020!0'8F¢\u0006\u0006\u001a\u0004\b(\u0010)R\u0017\u0010,\u001a\b\u0012\u0004\u0012\u00020$0'8F¢\u0006\u0006\u001a\u0004\b+\u0010)¨\u0006/"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/booked_experiences/OrionBookedExperienceModalViewModel;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/ma/support/couchbase/MAScreenContentSuspendRepository;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/booked_experience/OrionBookedExperienceModalScreenContent;", "contentRepository", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/view_factory/OrionBookedExperiencesModalViewItemsFactory;", "viewItemsFactory", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/analytics/OrionBookedExperienceAnalyticsHelper;", "analyticsHelper", "Lcom/disney/wdpro/ma/support/core/configuration/MAParkAppConfiguration;", "parkAppConfiguration", "<init>", "(Lcom/disney/wdpro/ma/support/couchbase/MAScreenContentSuspendRepository;Lcom/disney/wdpro/ma/orion/ui/booked_experiences/view_factory/OrionBookedExperiencesModalViewItemsFactory;Lcom/disney/wdpro/ma/orion/ui/booked_experiences/analytics/OrionBookedExperienceAnalyticsHelper;Lcom/disney/wdpro/ma/support/core/configuration/MAParkAppConfiguration;)V", "Ljava/time/LocalDate;", "getStartDate", "()Ljava/time/LocalDate;", "content", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/view_factory/OrionBookedExperiencesModalViewItemsFactory$OrionBookedExperienceCtaHandlers;", "getCtaHandlers", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/booked_experience/OrionBookedExperienceModalScreenContent;)Lcom/disney/wdpro/ma/orion/ui/booked_experiences/view_factory/OrionBookedExperiencesModalViewItemsFactory$OrionBookedExperienceCtaHandlers;", "", "onViewMyDayClicked", "()V", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/OrionBookedExperienceModalNavData;", "navData", "initialize", "(Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/OrionBookedExperienceModalNavData;)V", "onHalfStackDismiss", "Lcom/disney/wdpro/ma/support/couchbase/MAScreenContentSuspendRepository;", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/view_factory/OrionBookedExperiencesModalViewItemsFactory;", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/analytics/OrionBookedExperienceAnalyticsHelper;", "Lcom/disney/wdpro/ma/support/core/configuration/MAParkAppConfiguration;", "Landroidx/lifecycle/r0;", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/OrionBookedExperienceModalViewModel$OrionBookedExperienceScreenState;", "_screenState", "Landroidx/lifecycle/r0;", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/OrionBookedExperienceModalViewModel$OrionBookedExperienceNavState;", "_navState", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/OrionBookedExperienceModalNavData;", "Landroidx/lifecycle/m0;", "getScreenState", "()Landroidx/lifecycle/m0;", "screenState", "getNavState", "navState", "OrionBookedExperienceNavState", "OrionBookedExperienceScreenState", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionBookedExperienceModalViewModel extends r1 {
    public static final int $stable = 8;

    @NotNull
    private r0<OrionBookedExperienceNavState> _navState;

    @NotNull
    private r0<OrionBookedExperienceScreenState> _screenState;

    @NotNull
    private final OrionBookedExperienceAnalyticsHelper analyticsHelper;

    @NotNull
    private final MAScreenContentSuspendRepository<OrionBookedExperienceModalScreenContent> contentRepository;
    private OrionBookedExperienceModalNavData navData;

    @NotNull
    private final MAParkAppConfiguration parkAppConfiguration;

    @NotNull
    private final OrionBookedExperiencesModalViewItemsFactory viewItemsFactory;

    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u000e\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u000e\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001f¨\u0006 "}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/booked_experiences/OrionBookedExperienceModalViewModel$OrionBookedExperienceNavState;", "", "<init>", "()V", "SwitchToMyDayView", "NavigateToILLPurchaseFlow", "NavigateToFlexBookingFlow", "NavigateToFlexModFlow", "NavigateToILLModFlow", "NavigateToILLDetails", "NavigateToFlexDetails", "NavigateToFlexCancel", "NavigateToVQDetails", "NavigateToVQLeaveQueue", "NavigateToVQJoinAnother", "NavigateToVQRedeem", "NavigateToFlexRedeem", "NavigateToILLRedeem", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/OrionBookedExperienceModalViewModel$OrionBookedExperienceNavState$NavigateToFlexBookingFlow;", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/OrionBookedExperienceModalViewModel$OrionBookedExperienceNavState$NavigateToFlexCancel;", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/OrionBookedExperienceModalViewModel$OrionBookedExperienceNavState$NavigateToFlexDetails;", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/OrionBookedExperienceModalViewModel$OrionBookedExperienceNavState$NavigateToFlexModFlow;", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/OrionBookedExperienceModalViewModel$OrionBookedExperienceNavState$NavigateToFlexRedeem;", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/OrionBookedExperienceModalViewModel$OrionBookedExperienceNavState$NavigateToILLDetails;", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/OrionBookedExperienceModalViewModel$OrionBookedExperienceNavState$NavigateToILLModFlow;", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/OrionBookedExperienceModalViewModel$OrionBookedExperienceNavState$NavigateToILLPurchaseFlow;", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/OrionBookedExperienceModalViewModel$OrionBookedExperienceNavState$NavigateToILLRedeem;", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/OrionBookedExperienceModalViewModel$OrionBookedExperienceNavState$NavigateToVQDetails;", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/OrionBookedExperienceModalViewModel$OrionBookedExperienceNavState$NavigateToVQJoinAnother;", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/OrionBookedExperienceModalViewModel$OrionBookedExperienceNavState$NavigateToVQLeaveQueue;", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/OrionBookedExperienceModalViewModel$OrionBookedExperienceNavState$NavigateToVQRedeem;", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/OrionBookedExperienceModalViewModel$OrionBookedExperienceNavState$SwitchToMyDayView;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class OrionBookedExperienceNavState {
        public static final int $stable = 0;

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/booked_experiences/OrionBookedExperienceModalViewModel$OrionBookedExperienceNavState$NavigateToFlexBookingFlow;", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/OrionBookedExperienceModalViewModel$OrionBookedExperienceNavState;", "data", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/FlexBookingCTAData;", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/FlexBookingCTAData;)V", "getData", "()Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/FlexBookingCTAData;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class NavigateToFlexBookingFlow extends OrionBookedExperienceNavState {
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

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/booked_experiences/OrionBookedExperienceModalViewModel$OrionBookedExperienceNavState$NavigateToFlexCancel;", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/OrionBookedExperienceModalViewModel$OrionBookedExperienceNavState;", "data", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/FlexCancelCTAData;", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/FlexCancelCTAData;)V", "getData", "()Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/FlexCancelCTAData;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class NavigateToFlexCancel extends OrionBookedExperienceNavState {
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

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/booked_experiences/OrionBookedExperienceModalViewModel$OrionBookedExperienceNavState$NavigateToFlexDetails;", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/OrionBookedExperienceModalViewModel$OrionBookedExperienceNavState;", "data", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/FlexBookingDetailCTAData;", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/FlexBookingDetailCTAData;)V", "getData", "()Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/FlexBookingDetailCTAData;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class NavigateToFlexDetails extends OrionBookedExperienceNavState {
            public static final int $stable = 8;

            @NotNull
            private final FlexBookingDetailCTAData data;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public NavigateToFlexDetails(@NotNull FlexBookingDetailCTAData flexBookingDetailCTAData) {
                super(null);
                Intrinsics.checkNotNullParameter(flexBookingDetailCTAData, "data");
                this.data = flexBookingDetailCTAData;
            }

            @NotNull
            public final FlexBookingDetailCTAData getData() {
                return this.data;
            }
        }

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/booked_experiences/OrionBookedExperienceModalViewModel$OrionBookedExperienceNavState$NavigateToFlexModFlow;", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/OrionBookedExperienceModalViewModel$OrionBookedExperienceNavState;", "data", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/FlexModifyPlanCTAData;", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/FlexModifyPlanCTAData;)V", "getData", "()Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/FlexModifyPlanCTAData;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class NavigateToFlexModFlow extends OrionBookedExperienceNavState {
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

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/booked_experiences/OrionBookedExperienceModalViewModel$OrionBookedExperienceNavState$NavigateToFlexRedeem;", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/OrionBookedExperienceModalViewModel$OrionBookedExperienceNavState;", "data", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/FlexBookingDetailCTAData;", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/FlexBookingDetailCTAData;)V", "getData", "()Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/FlexBookingDetailCTAData;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class NavigateToFlexRedeem extends OrionBookedExperienceNavState {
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

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/booked_experiences/OrionBookedExperienceModalViewModel$OrionBookedExperienceNavState$NavigateToILLDetails;", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/OrionBookedExperienceModalViewModel$OrionBookedExperienceNavState;", "data", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/IndividualLightningLaneDetailCTAData;", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/IndividualLightningLaneDetailCTAData;)V", "getData", "()Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/IndividualLightningLaneDetailCTAData;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class NavigateToILLDetails extends OrionBookedExperienceNavState {
            public static final int $stable = 8;

            @NotNull
            private final IndividualLightningLaneDetailCTAData data;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public NavigateToILLDetails(@NotNull IndividualLightningLaneDetailCTAData individualLightningLaneDetailCTAData) {
                super(null);
                Intrinsics.checkNotNullParameter(individualLightningLaneDetailCTAData, "data");
                this.data = individualLightningLaneDetailCTAData;
            }

            @NotNull
            public final IndividualLightningLaneDetailCTAData getData() {
                return this.data;
            }
        }

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/booked_experiences/OrionBookedExperienceModalViewModel$OrionBookedExperienceNavState$NavigateToILLModFlow;", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/OrionBookedExperienceModalViewModel$OrionBookedExperienceNavState;", "data", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/IndividualLightningLaneModifyPlanCTAData;", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/IndividualLightningLaneModifyPlanCTAData;)V", "getData", "()Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/IndividualLightningLaneModifyPlanCTAData;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class NavigateToILLModFlow extends OrionBookedExperienceNavState {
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

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/booked_experiences/OrionBookedExperienceModalViewModel$OrionBookedExperienceNavState$NavigateToILLPurchaseFlow;", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/OrionBookedExperienceModalViewModel$OrionBookedExperienceNavState;", "data", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/IndividualLightningLanePurchaseCTAData;", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/IndividualLightningLanePurchaseCTAData;)V", "getData", "()Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/IndividualLightningLanePurchaseCTAData;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class NavigateToILLPurchaseFlow extends OrionBookedExperienceNavState {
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

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/booked_experiences/OrionBookedExperienceModalViewModel$OrionBookedExperienceNavState$NavigateToILLRedeem;", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/OrionBookedExperienceModalViewModel$OrionBookedExperienceNavState;", "data", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/IndividualLightningLaneDetailCTAData;", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/IndividualLightningLaneDetailCTAData;)V", "getData", "()Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/IndividualLightningLaneDetailCTAData;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class NavigateToILLRedeem extends OrionBookedExperienceNavState {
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

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/booked_experiences/OrionBookedExperienceModalViewModel$OrionBookedExperienceNavState$NavigateToVQDetails;", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/OrionBookedExperienceModalViewModel$OrionBookedExperienceNavState;", "data", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/VirtualQueueDetailCTAData;", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/VirtualQueueDetailCTAData;)V", "getData", "()Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/VirtualQueueDetailCTAData;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class NavigateToVQDetails extends OrionBookedExperienceNavState {
            public static final int $stable = 8;

            @NotNull
            private final VirtualQueueDetailCTAData data;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public NavigateToVQDetails(@NotNull VirtualQueueDetailCTAData virtualQueueDetailCTAData) {
                super(null);
                Intrinsics.checkNotNullParameter(virtualQueueDetailCTAData, "data");
                this.data = virtualQueueDetailCTAData;
            }

            @NotNull
            public final VirtualQueueDetailCTAData getData() {
                return this.data;
            }
        }

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/booked_experiences/OrionBookedExperienceModalViewModel$OrionBookedExperienceNavState$NavigateToVQJoinAnother;", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/OrionBookedExperienceModalViewModel$OrionBookedExperienceNavState;", "data", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/VirtualQueueJoinAnotherCTAData;", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/VirtualQueueJoinAnotherCTAData;)V", "getData", "()Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/VirtualQueueJoinAnotherCTAData;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class NavigateToVQJoinAnother extends OrionBookedExperienceNavState {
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

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/booked_experiences/OrionBookedExperienceModalViewModel$OrionBookedExperienceNavState$NavigateToVQLeaveQueue;", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/OrionBookedExperienceModalViewModel$OrionBookedExperienceNavState;", "data", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/VirtualQueueLeaveQueueCTAData;", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/VirtualQueueLeaveQueueCTAData;)V", "getData", "()Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/VirtualQueueLeaveQueueCTAData;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class NavigateToVQLeaveQueue extends OrionBookedExperienceNavState {
            public static final int $stable = 8;

            @NotNull
            private final VirtualQueueLeaveQueueCTAData data;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public NavigateToVQLeaveQueue(@NotNull VirtualQueueLeaveQueueCTAData virtualQueueLeaveQueueCTAData) {
                super(null);
                Intrinsics.checkNotNullParameter(virtualQueueLeaveQueueCTAData, "data");
                this.data = virtualQueueLeaveQueueCTAData;
            }

            @NotNull
            public final VirtualQueueLeaveQueueCTAData getData() {
                return this.data;
            }
        }

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/booked_experiences/OrionBookedExperienceModalViewModel$OrionBookedExperienceNavState$NavigateToVQRedeem;", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/OrionBookedExperienceModalViewModel$OrionBookedExperienceNavState;", "data", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/VirtualQueueRedeemCTAData;", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/VirtualQueueRedeemCTAData;)V", "getData", "()Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/VirtualQueueRedeemCTAData;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class NavigateToVQRedeem extends OrionBookedExperienceNavState {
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

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/booked_experiences/OrionBookedExperienceModalViewModel$OrionBookedExperienceNavState$SwitchToMyDayView;", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/OrionBookedExperienceModalViewModel$OrionBookedExperienceNavState;", "<init>", "()V", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class SwitchToMyDayView extends OrionBookedExperienceNavState {
            public static final int $stable = 0;

            @NotNull
            public static final SwitchToMyDayView INSTANCE = new SwitchToMyDayView();

            private SwitchToMyDayView() {
                super(null);
            }
        }

        public /* synthetic */ OrionBookedExperienceNavState(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private OrionBookedExperienceNavState() {
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/booked_experiences/OrionBookedExperienceModalViewModel$OrionBookedExperienceScreenState;", "", "<init>", "()V", "Loading", "DisplayOptions", "ScreenContentError", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/OrionBookedExperienceModalViewModel$OrionBookedExperienceScreenState$DisplayOptions;", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/OrionBookedExperienceModalViewModel$OrionBookedExperienceScreenState$Loading;", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/OrionBookedExperienceModalViewModel$OrionBookedExperienceScreenState$ScreenContentError;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class OrionBookedExperienceScreenState {
        public static final int $stable = 0;

        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/booked_experiences/OrionBookedExperienceModalViewModel$OrionBookedExperienceScreenState$DisplayOptions;", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/OrionBookedExperienceModalViewModel$OrionBookedExperienceScreenState;", "options", "", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "<init>", "(Ljava/util/List;)V", "getOptions", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class DisplayOptions extends OrionBookedExperienceScreenState {
            public static final int $stable = 8;

            @NotNull
            private final List<MADiffUtilAdapterItem> options;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public DisplayOptions(@NotNull List<? extends MADiffUtilAdapterItem> list) {
                super(null);
                Intrinsics.checkNotNullParameter(list, "options");
                this.options = list;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ DisplayOptions copy$default(DisplayOptions displayOptions, List list, int i, Object obj) {
                if ((i & 1) != 0) {
                    list = displayOptions.options;
                }
                return displayOptions.copy(list);
            }

            @NotNull
            public final List<MADiffUtilAdapterItem> component1() {
                return this.options;
            }

            @NotNull
            public final DisplayOptions copy(@NotNull List<? extends MADiffUtilAdapterItem> options) {
                Intrinsics.checkNotNullParameter(options, "options");
                return new DisplayOptions(options);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof DisplayOptions) && Intrinsics.areEqual(this.options, ((DisplayOptions) other).options);
            }

            @NotNull
            public final List<MADiffUtilAdapterItem> getOptions() {
                return this.options;
            }

            public int hashCode() {
                return this.options.hashCode();
            }

            @NotNull
            public String toString() {
                return "DisplayOptions(options=" + this.options + ")";
            }
        }

        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/booked_experiences/OrionBookedExperienceModalViewModel$OrionBookedExperienceScreenState$Loading;", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/OrionBookedExperienceModalViewModel$OrionBookedExperienceScreenState;", "message", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "getMessage", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Loading extends OrionBookedExperienceScreenState {
            public static final int $stable = 8;

            @NotNull
            private final TextWithAccessibility message;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Loading(@NotNull TextWithAccessibility textWithAccessibility) {
                super(null);
                Intrinsics.checkNotNullParameter(textWithAccessibility, "message");
                this.message = textWithAccessibility;
            }

            public static /* synthetic */ Loading copy$default(Loading loading, TextWithAccessibility textWithAccessibility, int i, Object obj) {
                if ((i & 1) != 0) {
                    textWithAccessibility = loading.message;
                }
                return loading.copy(textWithAccessibility);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final TextWithAccessibility getMessage() {
                return this.message;
            }

            @NotNull
            public final Loading copy(@NotNull TextWithAccessibility message) {
                Intrinsics.checkNotNullParameter(message, "message");
                return new Loading(message);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Loading) && Intrinsics.areEqual(this.message, ((Loading) other).message);
            }

            @NotNull
            public final TextWithAccessibility getMessage() {
                return this.message;
            }

            public int hashCode() {
                return this.message.hashCode();
            }

            @NotNull
            public String toString() {
                return "Loading(message=" + this.message + ")";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/booked_experiences/OrionBookedExperienceModalViewModel$OrionBookedExperienceScreenState$ScreenContentError;", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/OrionBookedExperienceModalViewModel$OrionBookedExperienceScreenState;", "<init>", "()V", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class ScreenContentError extends OrionBookedExperienceScreenState {
            public static final int $stable = 0;

            @NotNull
            public static final ScreenContentError INSTANCE = new ScreenContentError();

            private ScreenContentError() {
                super(null);
            }
        }

        public /* synthetic */ OrionBookedExperienceScreenState(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private OrionBookedExperienceScreenState() {
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.booked_experiences.OrionBookedExperienceModalViewModel$initialize$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.ui.booked_experiences.OrionBookedExperienceModalViewModel$initialize$1", f = "OrionBookedExperienceModalViewModel.kt", i = {}, l = {160}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ OrionBookedExperienceModalNavData $navData;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(OrionBookedExperienceModalNavData orionBookedExperienceModalNavData, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$navData = orionBookedExperienceModalNavData;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OrionBookedExperienceModalViewModel.this.new AnonymousClass1(this.$navData, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            r0 r0Var;
            Object displayOptions;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                OrionBookedExperienceModalViewModel.this._screenState.setValue(new OrionBookedExperienceScreenState.Loading(new TextWithAccessibility("Loading ...", (String) null, 2, (DefaultConstructorMarker) null)));
                r0 r0Var2 = OrionBookedExperienceModalViewModel.this._screenState;
                MAScreenContentSuspendRepository mAScreenContentSuspendRepository = OrionBookedExperienceModalViewModel.this.contentRepository;
                this.L$0 = r0Var2;
                this.label = 1;
                Object screenContent = mAScreenContentSuspendRepository.getScreenContent(this);
                if (screenContent == coroutine_suspended) {
                    return coroutine_suspended;
                }
                r0Var = r0Var2;
                obj = screenContent;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r0Var = (r0) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            Result.Success success = (Result) obj;
            if (success instanceof Result.Success) {
                Result.Success success2 = success;
                displayOptions = new OrionBookedExperienceScreenState.DisplayOptions(OrionBookedExperienceModalViewModel.this.viewItemsFactory.getViewItems((OrionBookedExperienceModalScreenContent) success2.getData(), new OrionBookedExperiencesModalViewItemsFactory.OrionBookedExperienceModalViewItem(new TextWithAccessibility(this.$navData.getExperienceType().getTitle(), (String) null, 2, (DefaultConstructorMarker) null), new TextWithAccessibility(this.$navData.getExperienceType().getSubTitle(), (String) null, 2, (DefaultConstructorMarker) null), this.$navData.getExperienceType().getIsCurrentlyOffered(), this.$navData.getExperienceType().getCanModify(), this.$navData.getExperienceType().getCanRedeem(), OrionBookedExperienceModalViewModel.this.getCtaHandlers((OrionBookedExperienceModalScreenContent) success2.getData()), OrionBookedExperienceModalViewModel.this.getStartDate())));
            } else {
                if (!(success instanceof Result.Failure)) {
                    throw new NoWhenBranchMatchedException();
                }
                displayOptions = OrionBookedExperienceScreenState.ScreenContentError.INSTANCE;
            }
            r0Var.setValue(displayOptions);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public OrionBookedExperienceModalViewModel(@NotNull MAScreenContentSuspendRepository<OrionBookedExperienceModalScreenContent> mAScreenContentSuspendRepository, @NotNull OrionBookedExperiencesModalViewItemsFactory orionBookedExperiencesModalViewItemsFactory, @NotNull OrionBookedExperienceAnalyticsHelper orionBookedExperienceAnalyticsHelper, @NotNull MAParkAppConfiguration mAParkAppConfiguration) {
        Intrinsics.checkNotNullParameter(mAScreenContentSuspendRepository, "contentRepository");
        Intrinsics.checkNotNullParameter(orionBookedExperiencesModalViewItemsFactory, "viewItemsFactory");
        Intrinsics.checkNotNullParameter(orionBookedExperienceAnalyticsHelper, "analyticsHelper");
        Intrinsics.checkNotNullParameter(mAParkAppConfiguration, "parkAppConfiguration");
        this.contentRepository = mAScreenContentSuspendRepository;
        this.viewItemsFactory = orionBookedExperiencesModalViewItemsFactory;
        this.analyticsHelper = orionBookedExperienceAnalyticsHelper;
        this.parkAppConfiguration = mAParkAppConfiguration;
        this._screenState = new r0<>();
        this._navState = new r0<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final OrionBookedExperiencesModalViewItemsFactory.OrionBookedExperienceCtaHandlers getCtaHandlers(OrionBookedExperienceModalScreenContent content) throws NoWhenBranchMatchedException {
        MAItinerary.MAEntitlementPlan.MAVirtualQueueEntitlementPlan.VirtualQueueStatus status;
        OrionVirtualQueue.VQPreexistingPlanData preexistingPlanData;
        OrionVirtualQueue.VQPreexistingPlanData preexistingPlanData2;
        OrionBookedExperienceModalNavData orionBookedExperienceModalNavData = this.navData;
        Function0 function0 = null;
        if (orionBookedExperienceModalNavData == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navData");
            orionBookedExperienceModalNavData = null;
        }
        final OrionBookedExperienceType experienceType = orionBookedExperienceModalNavData.getExperienceType();
        if (experienceType instanceof OrionBookedExperienceType.Flex) {
            return new OrionBookedExperiencesModalViewItemsFactory.OrionBookedExperienceCtaHandlers.GeniePlusLightningLaneCtaHandlers(new Function0() { // from class: com.disney.wdpro.ma.orion.ui.booked_experiences.c
                public final Object invoke() {
                    return OrionBookedExperienceModalViewModel.getCtaHandlers$lambda$0(this.a, experienceType);
                }
            }, new Function0() { // from class: com.disney.wdpro.ma.orion.ui.booked_experiences.p
                public final Object invoke() {
                    return OrionBookedExperienceModalViewModel.getCtaHandlers$lambda$1(this.a, experienceType);
                }
            }, new Function0() { // from class: com.disney.wdpro.ma.orion.ui.booked_experiences.q
                public final Object invoke() {
                    return OrionBookedExperienceModalViewModel.getCtaHandlers$lambda$2(this.a, experienceType);
                }
            }, new Function0() { // from class: com.disney.wdpro.ma.orion.ui.booked_experiences.r
                public final Object invoke() {
                    return OrionBookedExperienceModalViewModel.getCtaHandlers$lambda$3(this.a, experienceType);
                }
            }, new Function0() { // from class: com.disney.wdpro.ma.orion.ui.booked_experiences.d
                public final Object invoke() {
                    return OrionBookedExperienceModalViewModel.getCtaHandlers$lambda$4(this.a, experienceType);
                }
            }, new Function0() { // from class: com.disney.wdpro.ma.orion.ui.booked_experiences.e
                public final Object invoke() {
                    return OrionBookedExperienceModalViewModel.getCtaHandlers$lambda$5(this.a, experienceType);
                }
            });
        }
        if (experienceType instanceof OrionBookedExperienceType.IndividualLightningLane) {
            return new OrionBookedExperiencesModalViewItemsFactory.OrionBookedExperienceCtaHandlers.IndividualLightningLaneCtaHandlers(new Function0() { // from class: com.disney.wdpro.ma.orion.ui.booked_experiences.f
                public final Object invoke() {
                    return OrionBookedExperienceModalViewModel.getCtaHandlers$lambda$6(this.a, experienceType);
                }
            }, new Function0() { // from class: com.disney.wdpro.ma.orion.ui.booked_experiences.g
                public final Object invoke() {
                    return OrionBookedExperienceModalViewModel.getCtaHandlers$lambda$7(this.a, experienceType);
                }
            }, new Function0() { // from class: com.disney.wdpro.ma.orion.ui.booked_experiences.h
                public final Object invoke() {
                    return OrionBookedExperienceModalViewModel.getCtaHandlers$lambda$8(this.a, experienceType);
                }
            }, new Function0() { // from class: com.disney.wdpro.ma.orion.ui.booked_experiences.i
                public final Object invoke() {
                    return OrionBookedExperienceModalViewModel.getCtaHandlers$lambda$9(this.a, experienceType);
                }
            }, new Function0() { // from class: com.disney.wdpro.ma.orion.ui.booked_experiences.j
                public final Object invoke() {
                    return OrionBookedExperienceModalViewModel.getCtaHandlers$lambda$10(this.a, experienceType);
                }
            });
        }
        if (!(experienceType instanceof OrionBookedExperienceType.VirtualQueue)) {
            throw new NoWhenBranchMatchedException();
        }
        OrionBookedExperienceType.VirtualQueue virtualQueue = (OrionBookedExperienceType.VirtualQueue) experienceType;
        OrionVirtualQueue virtualQueue2 = virtualQueue.getDetailCTAData().getExperience().getVirtualQueue();
        if (virtualQueue2 == null || (preexistingPlanData2 = virtualQueue2.getPreexistingPlanData()) == null || (status = preexistingPlanData2.getStatus()) == null) {
            status = MAItinerary.MAEntitlementPlan.MAVirtualQueueEntitlementPlan.VirtualQueueStatus.UNKNOWN;
        }
        OrionVirtualQueue virtualQueue3 = virtualQueue.getDetailCTAData().getExperience().getVirtualQueue();
        int id = (virtualQueue3 == null || (preexistingPlanData = virtualQueue3.getPreexistingPlanData()) == null) ? 0 : preexistingPlanData.getId();
        Function0 function1 = new Function0() { // from class: com.disney.wdpro.ma.orion.ui.booked_experiences.k
            public final Object invoke() {
                return OrionBookedExperienceModalViewModel.getCtaHandlers$lambda$11(this.a, experienceType);
            }
        };
        Function0 function2 = new Function0() { // from class: com.disney.wdpro.ma.orion.ui.booked_experiences.l
            public final Object invoke() {
                return OrionBookedExperienceModalViewModel.getCtaHandlers$lambda$12(this.a, experienceType);
            }
        };
        Function0 function3 = new Function0() { // from class: com.disney.wdpro.ma.orion.ui.booked_experiences.m
            public final Object invoke() {
                return OrionBookedExperienceModalViewModel.getCtaHandlers$lambda$13(this.a, experienceType);
            }
        };
        Function0 function4 = new Function0() { // from class: com.disney.wdpro.ma.orion.ui.booked_experiences.n
            public final Object invoke() {
                return OrionBookedExperienceModalViewModel.getCtaHandlers$lambda$14(this.a, experienceType);
            }
        };
        if (this.parkAppConfiguration.isDLR() && (id == 0 || status == MAItinerary.MAEntitlementPlan.MAVirtualQueueEntitlementPlan.VirtualQueueStatus.SUMMONED || status == MAItinerary.MAEntitlementPlan.MAVirtualQueueEntitlementPlan.VirtualQueueStatus.EXPIRED)) {
            function0 = new Function0() { // from class: com.disney.wdpro.ma.orion.ui.booked_experiences.o
                public final Object invoke() {
                    return OrionBookedExperienceModalViewModel.getCtaHandlers$lambda$15(this.a, experienceType);
                }
            };
        }
        return new OrionBookedExperiencesModalViewItemsFactory.OrionBookedExperienceCtaHandlers.VirtueQueueCtaHandlers(function1, function2, function3, function4, function0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getCtaHandlers$lambda$0(OrionBookedExperienceModalViewModel orionBookedExperienceModalViewModel, OrionBookedExperienceType orionBookedExperienceType) {
        OrionBookedExperienceType.Flex flex = (OrionBookedExperienceType.Flex) orionBookedExperienceType;
        orionBookedExperienceModalViewModel.analyticsHelper.trackActionFlexHalfStackCTA(flex.getBookCTAData(), OrionBookedExperienceHalfStackAnalyticsHelper.GetDetails);
        orionBookedExperienceModalViewModel._navState.setValue(new OrionBookedExperienceNavState.NavigateToFlexDetails(flex.getDetailCTAData()));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getCtaHandlers$lambda$1(OrionBookedExperienceModalViewModel orionBookedExperienceModalViewModel, OrionBookedExperienceType orionBookedExperienceType) {
        orionBookedExperienceModalViewModel.analyticsHelper.trackActionFlexHalfStackCTA(((OrionBookedExperienceType.Flex) orionBookedExperienceType).getBookCTAData(), OrionBookedExperienceHalfStackAnalyticsHelper.ViewMyDay);
        orionBookedExperienceModalViewModel.onViewMyDayClicked();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getCtaHandlers$lambda$10(OrionBookedExperienceModalViewModel orionBookedExperienceModalViewModel, OrionBookedExperienceType orionBookedExperienceType) {
        orionBookedExperienceModalViewModel._navState.setValue(new OrionBookedExperienceNavState.NavigateToILLRedeem(((OrionBookedExperienceType.IndividualLightningLane) orionBookedExperienceType).getDetailCTAData()));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getCtaHandlers$lambda$11(OrionBookedExperienceModalViewModel orionBookedExperienceModalViewModel, OrionBookedExperienceType orionBookedExperienceType) {
        OrionBookedExperienceType.VirtualQueue virtualQueue = (OrionBookedExperienceType.VirtualQueue) orionBookedExperienceType;
        orionBookedExperienceModalViewModel.analyticsHelper.trackActionVQHalfStackCTA(virtualQueue.getDetailCTAData(), OrionBookedExperienceHalfStackAnalyticsHelper.GetDetails);
        orionBookedExperienceModalViewModel._navState.setValue(new OrionBookedExperienceNavState.NavigateToVQDetails(virtualQueue.getDetailCTAData()));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getCtaHandlers$lambda$12(OrionBookedExperienceModalViewModel orionBookedExperienceModalViewModel, OrionBookedExperienceType orionBookedExperienceType) {
        orionBookedExperienceModalViewModel.analyticsHelper.trackActionVQHalfStackCTA(((OrionBookedExperienceType.VirtualQueue) orionBookedExperienceType).getDetailCTAData(), OrionBookedExperienceHalfStackAnalyticsHelper.ViewMyDay);
        orionBookedExperienceModalViewModel.onViewMyDayClicked();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getCtaHandlers$lambda$13(OrionBookedExperienceModalViewModel orionBookedExperienceModalViewModel, OrionBookedExperienceType orionBookedExperienceType) {
        OrionBookedExperienceType.VirtualQueue virtualQueue = (OrionBookedExperienceType.VirtualQueue) orionBookedExperienceType;
        orionBookedExperienceModalViewModel.analyticsHelper.trackActionVQHalfStackCTA(virtualQueue.getDetailCTAData(), OrionBookedExperienceHalfStackAnalyticsHelper.LeaveQueue);
        orionBookedExperienceModalViewModel._navState.setValue(new OrionBookedExperienceNavState.NavigateToVQLeaveQueue(virtualQueue.getLeaveQueueCTAData()));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getCtaHandlers$lambda$14(OrionBookedExperienceModalViewModel orionBookedExperienceModalViewModel, OrionBookedExperienceType orionBookedExperienceType) {
        OrionBookedExperienceType.VirtualQueue virtualQueue = (OrionBookedExperienceType.VirtualQueue) orionBookedExperienceType;
        orionBookedExperienceModalViewModel.analyticsHelper.trackActionVQHalfStackCTA(virtualQueue.getDetailCTAData(), OrionBookedExperienceHalfStackAnalyticsHelper.JoinAnother);
        orionBookedExperienceModalViewModel._navState.setValue(new OrionBookedExperienceNavState.NavigateToVQJoinAnother(virtualQueue.getJoinAnotherCTAData()));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getCtaHandlers$lambda$15(OrionBookedExperienceModalViewModel orionBookedExperienceModalViewModel, OrionBookedExperienceType orionBookedExperienceType) {
        OrionBookedExperienceType.VirtualQueue virtualQueue = (OrionBookedExperienceType.VirtualQueue) orionBookedExperienceType;
        orionBookedExperienceModalViewModel.analyticsHelper.trackActionVQHalfStackCTA(virtualQueue.getDetailCTAData(), OrionBookedExperienceHalfStackAnalyticsHelper.JoinAnother);
        orionBookedExperienceModalViewModel._navState.setValue(new OrionBookedExperienceNavState.NavigateToVQRedeem(virtualQueue.getRedeemCTAData()));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getCtaHandlers$lambda$2(OrionBookedExperienceModalViewModel orionBookedExperienceModalViewModel, OrionBookedExperienceType orionBookedExperienceType) {
        OrionBookedExperienceType.Flex flex = (OrionBookedExperienceType.Flex) orionBookedExperienceType;
        orionBookedExperienceModalViewModel.analyticsHelper.trackActionFlexModsHalfStackCTA(flex.getModifyCTAData());
        orionBookedExperienceModalViewModel._navState.setValue(new OrionBookedExperienceNavState.NavigateToFlexModFlow(flex.getModifyCTAData()));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getCtaHandlers$lambda$3(OrionBookedExperienceModalViewModel orionBookedExperienceModalViewModel, OrionBookedExperienceType orionBookedExperienceType) {
        OrionBookedExperienceType.Flex flex = (OrionBookedExperienceType.Flex) orionBookedExperienceType;
        orionBookedExperienceModalViewModel.analyticsHelper.trackActionFlexHalfStackCTA(flex.getBookCTAData(), OrionBookedExperienceHalfStackAnalyticsHelper.CancelPlan);
        orionBookedExperienceModalViewModel._navState.setValue(new OrionBookedExperienceNavState.NavigateToFlexCancel(flex.getCancelCTAData()));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getCtaHandlers$lambda$4(OrionBookedExperienceModalViewModel orionBookedExperienceModalViewModel, OrionBookedExperienceType orionBookedExperienceType) {
        OrionBookedExperienceType.Flex flex = (OrionBookedExperienceType.Flex) orionBookedExperienceType;
        orionBookedExperienceModalViewModel.analyticsHelper.trackActionFlexHalfStackCTA(flex.getBookCTAData(), OrionBookedExperienceHalfStackAnalyticsHelper.BookAnother);
        orionBookedExperienceModalViewModel._navState.setValue(new OrionBookedExperienceNavState.NavigateToFlexBookingFlow(flex.getBookCTAData()));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getCtaHandlers$lambda$5(OrionBookedExperienceModalViewModel orionBookedExperienceModalViewModel, OrionBookedExperienceType orionBookedExperienceType) {
        orionBookedExperienceModalViewModel._navState.setValue(new OrionBookedExperienceNavState.NavigateToFlexRedeem(((OrionBookedExperienceType.Flex) orionBookedExperienceType).getDetailCTAData()));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getCtaHandlers$lambda$6(OrionBookedExperienceModalViewModel orionBookedExperienceModalViewModel, OrionBookedExperienceType orionBookedExperienceType) {
        OrionBookedExperienceType.IndividualLightningLane individualLightningLane = (OrionBookedExperienceType.IndividualLightningLane) orionBookedExperienceType;
        orionBookedExperienceModalViewModel.analyticsHelper.trackActionEAHalfStackCTA(individualLightningLane.getPurchaseCTAData(), OrionBookedExperienceHalfStackAnalyticsHelper.GetDetails);
        orionBookedExperienceModalViewModel._navState.setValue(new OrionBookedExperienceNavState.NavigateToILLDetails(individualLightningLane.getDetailCTAData()));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getCtaHandlers$lambda$7(OrionBookedExperienceModalViewModel orionBookedExperienceModalViewModel, OrionBookedExperienceType orionBookedExperienceType) {
        orionBookedExperienceModalViewModel.analyticsHelper.trackActionEAHalfStackCTA(((OrionBookedExperienceType.IndividualLightningLane) orionBookedExperienceType).getPurchaseCTAData(), OrionBookedExperienceHalfStackAnalyticsHelper.ViewMyDay);
        orionBookedExperienceModalViewModel.onViewMyDayClicked();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getCtaHandlers$lambda$8(OrionBookedExperienceModalViewModel orionBookedExperienceModalViewModel, OrionBookedExperienceType orionBookedExperienceType) {
        OrionBookedExperienceType.IndividualLightningLane individualLightningLane = (OrionBookedExperienceType.IndividualLightningLane) orionBookedExperienceType;
        orionBookedExperienceModalViewModel.analyticsHelper.trackActionEAHalfStackCTA(individualLightningLane.getPurchaseCTAData(), OrionBookedExperienceHalfStackAnalyticsHelper.Modify);
        orionBookedExperienceModalViewModel._navState.setValue(new OrionBookedExperienceNavState.NavigateToILLModFlow(individualLightningLane.getModifyCTAData()));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getCtaHandlers$lambda$9(OrionBookedExperienceModalViewModel orionBookedExperienceModalViewModel, OrionBookedExperienceType orionBookedExperienceType) {
        OrionBookedExperienceType.IndividualLightningLane individualLightningLane = (OrionBookedExperienceType.IndividualLightningLane) orionBookedExperienceType;
        orionBookedExperienceModalViewModel.analyticsHelper.trackActionEAHalfStackCTA(individualLightningLane.getPurchaseCTAData(), OrionBookedExperienceHalfStackAnalyticsHelper.PurchaseAnother);
        orionBookedExperienceModalViewModel._navState.setValue(new OrionBookedExperienceNavState.NavigateToILLPurchaseFlow(individualLightningLane.getPurchaseCTAData()));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LocalDate getStartDate() {
        OrionBookedExperienceModalNavData orionBookedExperienceModalNavData = this.navData;
        if (orionBookedExperienceModalNavData == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navData");
            orionBookedExperienceModalNavData = null;
        }
        OrionBookedExperienceType experienceType = orionBookedExperienceModalNavData.getExperienceType();
        if (experienceType instanceof OrionBookedExperienceType.Flex) {
            return ((OrionBookedExperienceType.Flex) experienceType).getStartDate();
        }
        return null;
    }

    private final void onViewMyDayClicked() {
        this._navState.setValue(OrionBookedExperienceNavState.SwitchToMyDayView.INSTANCE);
    }

    @NotNull
    public final m0<OrionBookedExperienceNavState> getNavState() {
        return this._navState;
    }

    @NotNull
    public final m0<OrionBookedExperienceScreenState> getScreenState() {
        return this._screenState;
    }

    public final void initialize(@NotNull OrionBookedExperienceModalNavData navData) {
        Intrinsics.checkNotNullParameter(navData, "navData");
        this.navData = navData;
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass1(navData, null), 3, (Object) null);
    }

    public final void onHalfStackDismiss() {
        this.analyticsHelper.trackHalfStackDismissAction();
    }
}
