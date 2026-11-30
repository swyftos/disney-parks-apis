package com.disney.wdpro.ma.orion.ui.booked_experiences.view_factory;

import com.disney.wdpro.ma.orion.cms.dynamicdata.booked_experience.OrionBookedExperienceModalScreenContent;
import com.disney.wdpro.ma.orion.ui.booked_experiences.adapter.delegates.OrionBookedExperienceHeaderDelegateAdapter;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.common.ViewMargins;
import com.disney.wdpro.ma.support.core.extensions.ListExtensionsKt;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MAHorzLineDelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001:\u0002\u001b\u001cB!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b*\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J*\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J\u001c\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/booked_experiences/view_factory/OrionBookedExperiencesModalViewItemsFactory;", "", "gplusOptionItemsFactory", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/view_factory/OrionFlexBookedExperienceOptionItemsFactoryImpl;", "individualLLOptionItemsFactory", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/view_factory/OrionIndividualLLBookedExperienceOptionItemsFactory;", "virtualQueueOptionItemsFactory", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/view_factory/OrionVirtualQueueBookedExperienceOptionItemsFactory;", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/booked_experiences/view_factory/OrionFlexBookedExperienceOptionItemsFactoryImpl;Lcom/disney/wdpro/ma/orion/ui/booked_experiences/view_factory/OrionIndividualLLBookedExperienceOptionItemsFactory;Lcom/disney/wdpro/ma/orion/ui/booked_experiences/view_factory/OrionVirtualQueueBookedExperienceOptionItemsFactory;)V", "getCtaViewItems", "", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/view_factory/OrionBookedExperiencesModalViewItemsFactory$OrionBookedExperienceModalViewItem;", "content", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/booked_experience/OrionBookedExperienceModalScreenContent;", "getHeaderViewItem", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/adapter/delegates/OrionBookedExperienceHeaderDelegateAdapter$OrionBookedExperienceHeaderViewType;", "title", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "subtitle", "startDate", "Ljava/time/LocalDate;", "operationalDateToday", "", "getViewItems", "modalData", "OrionBookedExperienceModalViewItem", "OrionBookedExperienceCtaHandlers", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionBookedExperiencesModalViewItemsFactory {
    public static final int $stable = 8;

    @NotNull
    private final OrionFlexBookedExperienceOptionItemsFactoryImpl gplusOptionItemsFactory;

    @NotNull
    private final OrionIndividualLLBookedExperienceOptionItemsFactory individualLLOptionItemsFactory;

    @NotNull
    private final OrionVirtualQueueBookedExperienceOptionItemsFactory virtualQueueOptionItemsFactory;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u000b\f\rB%\b\u0004\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\t\u0082\u0001\u0003\u000e\u000f\u0010¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/booked_experiences/view_factory/OrionBookedExperiencesModalViewItemsFactory$OrionBookedExperienceCtaHandlers;", "", "detailsHandler", "Lkotlin/Function0;", "", "viewMyDayHandler", "<init>", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "getDetailsHandler", "()Lkotlin/jvm/functions/Function0;", "getViewMyDayHandler", "GeniePlusLightningLaneCtaHandlers", "IndividualLightningLaneCtaHandlers", "VirtueQueueCtaHandlers", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/view_factory/OrionBookedExperiencesModalViewItemsFactory$OrionBookedExperienceCtaHandlers$GeniePlusLightningLaneCtaHandlers;", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/view_factory/OrionBookedExperiencesModalViewItemsFactory$OrionBookedExperienceCtaHandlers$IndividualLightningLaneCtaHandlers;", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/view_factory/OrionBookedExperiencesModalViewItemsFactory$OrionBookedExperienceCtaHandlers$VirtueQueueCtaHandlers;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class OrionBookedExperienceCtaHandlers {
        public static final int $stable = 0;

        @NotNull
        private final Function0<Unit> detailsHandler;

        @NotNull
        private final Function0<Unit> viewMyDayHandler;

        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B[\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003Ji\u0010\u0019\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dHÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020!HÖ\u0001R\u001a\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\r¨\u0006\""}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/booked_experiences/view_factory/OrionBookedExperiencesModalViewItemsFactory$OrionBookedExperienceCtaHandlers$GeniePlusLightningLaneCtaHandlers;", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/view_factory/OrionBookedExperiencesModalViewItemsFactory$OrionBookedExperienceCtaHandlers;", "detailsHandler", "Lkotlin/Function0;", "", "viewMyDayHandler", "modifyPlanHandler", "cancelPlanHandler", "bookForAnotherGuestHandler", "redeemHandler", "<init>", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "getDetailsHandler", "()Lkotlin/jvm/functions/Function0;", "getViewMyDayHandler", "getModifyPlanHandler", "getCancelPlanHandler", "getBookForAnotherGuestHandler", "getRedeemHandler", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class GeniePlusLightningLaneCtaHandlers extends OrionBookedExperienceCtaHandlers {
            public static final int $stable = 0;

            @NotNull
            private final Function0<Unit> bookForAnotherGuestHandler;

            @NotNull
            private final Function0<Unit> cancelPlanHandler;

            @NotNull
            private final Function0<Unit> detailsHandler;

            @NotNull
            private final Function0<Unit> modifyPlanHandler;

            @NotNull
            private final Function0<Unit> redeemHandler;

            @NotNull
            private final Function0<Unit> viewMyDayHandler;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public GeniePlusLightningLaneCtaHandlers(@NotNull Function0<Unit> function0, @NotNull Function0<Unit> function1, @NotNull Function0<Unit> function2, @NotNull Function0<Unit> function3, @NotNull Function0<Unit> function4, @NotNull Function0<Unit> function5) {
                super(function0, function1, null);
                Intrinsics.checkNotNullParameter(function0, "detailsHandler");
                Intrinsics.checkNotNullParameter(function1, "viewMyDayHandler");
                Intrinsics.checkNotNullParameter(function2, "modifyPlanHandler");
                Intrinsics.checkNotNullParameter(function3, "cancelPlanHandler");
                Intrinsics.checkNotNullParameter(function4, "bookForAnotherGuestHandler");
                Intrinsics.checkNotNullParameter(function5, "redeemHandler");
                this.detailsHandler = function0;
                this.viewMyDayHandler = function1;
                this.modifyPlanHandler = function2;
                this.cancelPlanHandler = function3;
                this.bookForAnotherGuestHandler = function4;
                this.redeemHandler = function5;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ GeniePlusLightningLaneCtaHandlers copy$default(GeniePlusLightningLaneCtaHandlers geniePlusLightningLaneCtaHandlers, Function0 function0, Function0 function1, Function0 function2, Function0 function3, Function0 function4, Function0 function5, int i, Object obj) {
                if ((i & 1) != 0) {
                    function0 = geniePlusLightningLaneCtaHandlers.detailsHandler;
                }
                if ((i & 2) != 0) {
                    function1 = geniePlusLightningLaneCtaHandlers.viewMyDayHandler;
                }
                if ((i & 4) != 0) {
                    function2 = geniePlusLightningLaneCtaHandlers.modifyPlanHandler;
                }
                if ((i & 8) != 0) {
                    function3 = geniePlusLightningLaneCtaHandlers.cancelPlanHandler;
                }
                if ((i & 16) != 0) {
                    function4 = geniePlusLightningLaneCtaHandlers.bookForAnotherGuestHandler;
                }
                if ((i & 32) != 0) {
                    function5 = geniePlusLightningLaneCtaHandlers.redeemHandler;
                }
                Function0 function6 = function4;
                Function0 function7 = function5;
                return geniePlusLightningLaneCtaHandlers.copy(function0, function1, function2, function3, function6, function7);
            }

            @NotNull
            public final Function0<Unit> component1() {
                return this.detailsHandler;
            }

            @NotNull
            public final Function0<Unit> component2() {
                return this.viewMyDayHandler;
            }

            @NotNull
            public final Function0<Unit> component3() {
                return this.modifyPlanHandler;
            }

            @NotNull
            public final Function0<Unit> component4() {
                return this.cancelPlanHandler;
            }

            @NotNull
            public final Function0<Unit> component5() {
                return this.bookForAnotherGuestHandler;
            }

            @NotNull
            public final Function0<Unit> component6() {
                return this.redeemHandler;
            }

            @NotNull
            public final GeniePlusLightningLaneCtaHandlers copy(@NotNull Function0<Unit> detailsHandler, @NotNull Function0<Unit> viewMyDayHandler, @NotNull Function0<Unit> modifyPlanHandler, @NotNull Function0<Unit> cancelPlanHandler, @NotNull Function0<Unit> bookForAnotherGuestHandler, @NotNull Function0<Unit> redeemHandler) {
                Intrinsics.checkNotNullParameter(detailsHandler, "detailsHandler");
                Intrinsics.checkNotNullParameter(viewMyDayHandler, "viewMyDayHandler");
                Intrinsics.checkNotNullParameter(modifyPlanHandler, "modifyPlanHandler");
                Intrinsics.checkNotNullParameter(cancelPlanHandler, "cancelPlanHandler");
                Intrinsics.checkNotNullParameter(bookForAnotherGuestHandler, "bookForAnotherGuestHandler");
                Intrinsics.checkNotNullParameter(redeemHandler, "redeemHandler");
                return new GeniePlusLightningLaneCtaHandlers(detailsHandler, viewMyDayHandler, modifyPlanHandler, cancelPlanHandler, bookForAnotherGuestHandler, redeemHandler);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof GeniePlusLightningLaneCtaHandlers)) {
                    return false;
                }
                GeniePlusLightningLaneCtaHandlers geniePlusLightningLaneCtaHandlers = (GeniePlusLightningLaneCtaHandlers) other;
                return Intrinsics.areEqual(this.detailsHandler, geniePlusLightningLaneCtaHandlers.detailsHandler) && Intrinsics.areEqual(this.viewMyDayHandler, geniePlusLightningLaneCtaHandlers.viewMyDayHandler) && Intrinsics.areEqual(this.modifyPlanHandler, geniePlusLightningLaneCtaHandlers.modifyPlanHandler) && Intrinsics.areEqual(this.cancelPlanHandler, geniePlusLightningLaneCtaHandlers.cancelPlanHandler) && Intrinsics.areEqual(this.bookForAnotherGuestHandler, geniePlusLightningLaneCtaHandlers.bookForAnotherGuestHandler) && Intrinsics.areEqual(this.redeemHandler, geniePlusLightningLaneCtaHandlers.redeemHandler);
            }

            @NotNull
            public final Function0<Unit> getBookForAnotherGuestHandler() {
                return this.bookForAnotherGuestHandler;
            }

            @NotNull
            public final Function0<Unit> getCancelPlanHandler() {
                return this.cancelPlanHandler;
            }

            @Override // com.disney.wdpro.ma.orion.ui.booked_experiences.view_factory.OrionBookedExperiencesModalViewItemsFactory.OrionBookedExperienceCtaHandlers
            @NotNull
            public Function0<Unit> getDetailsHandler() {
                return this.detailsHandler;
            }

            @NotNull
            public final Function0<Unit> getModifyPlanHandler() {
                return this.modifyPlanHandler;
            }

            @NotNull
            public final Function0<Unit> getRedeemHandler() {
                return this.redeemHandler;
            }

            @Override // com.disney.wdpro.ma.orion.ui.booked_experiences.view_factory.OrionBookedExperiencesModalViewItemsFactory.OrionBookedExperienceCtaHandlers
            @NotNull
            public Function0<Unit> getViewMyDayHandler() {
                return this.viewMyDayHandler;
            }

            public int hashCode() {
                return (((((((((this.detailsHandler.hashCode() * 31) + this.viewMyDayHandler.hashCode()) * 31) + this.modifyPlanHandler.hashCode()) * 31) + this.cancelPlanHandler.hashCode()) * 31) + this.bookForAnotherGuestHandler.hashCode()) * 31) + this.redeemHandler.hashCode();
            }

            @NotNull
            public String toString() {
                return "GeniePlusLightningLaneCtaHandlers(detailsHandler=" + this.detailsHandler + ", viewMyDayHandler=" + this.viewMyDayHandler + ", modifyPlanHandler=" + this.modifyPlanHandler + ", cancelPlanHandler=" + this.cancelPlanHandler + ", bookForAnotherGuestHandler=" + this.bookForAnotherGuestHandler + ", redeemHandler=" + this.redeemHandler + ")";
            }
        }

        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001BM\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003JY\u0010\u0016\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001R\u001a\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\f¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/booked_experiences/view_factory/OrionBookedExperiencesModalViewItemsFactory$OrionBookedExperienceCtaHandlers$IndividualLightningLaneCtaHandlers;", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/view_factory/OrionBookedExperiencesModalViewItemsFactory$OrionBookedExperienceCtaHandlers;", "detailsHandler", "Lkotlin/Function0;", "", "viewMyDayHandler", "modifyPlanHandler", "purchaseForAnotherGuestHandler", "redeemHandler", "<init>", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "getDetailsHandler", "()Lkotlin/jvm/functions/Function0;", "getViewMyDayHandler", "getModifyPlanHandler", "getPurchaseForAnotherGuestHandler", "getRedeemHandler", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class IndividualLightningLaneCtaHandlers extends OrionBookedExperienceCtaHandlers {
            public static final int $stable = 0;

            @NotNull
            private final Function0<Unit> detailsHandler;

            @NotNull
            private final Function0<Unit> modifyPlanHandler;

            @NotNull
            private final Function0<Unit> purchaseForAnotherGuestHandler;

            @NotNull
            private final Function0<Unit> redeemHandler;

            @NotNull
            private final Function0<Unit> viewMyDayHandler;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public IndividualLightningLaneCtaHandlers(@NotNull Function0<Unit> function0, @NotNull Function0<Unit> function1, @NotNull Function0<Unit> function2, @NotNull Function0<Unit> function3, @NotNull Function0<Unit> function4) {
                super(function0, function1, null);
                Intrinsics.checkNotNullParameter(function0, "detailsHandler");
                Intrinsics.checkNotNullParameter(function1, "viewMyDayHandler");
                Intrinsics.checkNotNullParameter(function2, "modifyPlanHandler");
                Intrinsics.checkNotNullParameter(function3, "purchaseForAnotherGuestHandler");
                Intrinsics.checkNotNullParameter(function4, "redeemHandler");
                this.detailsHandler = function0;
                this.viewMyDayHandler = function1;
                this.modifyPlanHandler = function2;
                this.purchaseForAnotherGuestHandler = function3;
                this.redeemHandler = function4;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ IndividualLightningLaneCtaHandlers copy$default(IndividualLightningLaneCtaHandlers individualLightningLaneCtaHandlers, Function0 function0, Function0 function1, Function0 function2, Function0 function3, Function0 function4, int i, Object obj) {
                if ((i & 1) != 0) {
                    function0 = individualLightningLaneCtaHandlers.detailsHandler;
                }
                if ((i & 2) != 0) {
                    function1 = individualLightningLaneCtaHandlers.viewMyDayHandler;
                }
                if ((i & 4) != 0) {
                    function2 = individualLightningLaneCtaHandlers.modifyPlanHandler;
                }
                if ((i & 8) != 0) {
                    function3 = individualLightningLaneCtaHandlers.purchaseForAnotherGuestHandler;
                }
                if ((i & 16) != 0) {
                    function4 = individualLightningLaneCtaHandlers.redeemHandler;
                }
                Function0 function5 = function4;
                Function0 function6 = function2;
                return individualLightningLaneCtaHandlers.copy(function0, function1, function6, function3, function5);
            }

            @NotNull
            public final Function0<Unit> component1() {
                return this.detailsHandler;
            }

            @NotNull
            public final Function0<Unit> component2() {
                return this.viewMyDayHandler;
            }

            @NotNull
            public final Function0<Unit> component3() {
                return this.modifyPlanHandler;
            }

            @NotNull
            public final Function0<Unit> component4() {
                return this.purchaseForAnotherGuestHandler;
            }

            @NotNull
            public final Function0<Unit> component5() {
                return this.redeemHandler;
            }

            @NotNull
            public final IndividualLightningLaneCtaHandlers copy(@NotNull Function0<Unit> detailsHandler, @NotNull Function0<Unit> viewMyDayHandler, @NotNull Function0<Unit> modifyPlanHandler, @NotNull Function0<Unit> purchaseForAnotherGuestHandler, @NotNull Function0<Unit> redeemHandler) {
                Intrinsics.checkNotNullParameter(detailsHandler, "detailsHandler");
                Intrinsics.checkNotNullParameter(viewMyDayHandler, "viewMyDayHandler");
                Intrinsics.checkNotNullParameter(modifyPlanHandler, "modifyPlanHandler");
                Intrinsics.checkNotNullParameter(purchaseForAnotherGuestHandler, "purchaseForAnotherGuestHandler");
                Intrinsics.checkNotNullParameter(redeemHandler, "redeemHandler");
                return new IndividualLightningLaneCtaHandlers(detailsHandler, viewMyDayHandler, modifyPlanHandler, purchaseForAnotherGuestHandler, redeemHandler);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof IndividualLightningLaneCtaHandlers)) {
                    return false;
                }
                IndividualLightningLaneCtaHandlers individualLightningLaneCtaHandlers = (IndividualLightningLaneCtaHandlers) other;
                return Intrinsics.areEqual(this.detailsHandler, individualLightningLaneCtaHandlers.detailsHandler) && Intrinsics.areEqual(this.viewMyDayHandler, individualLightningLaneCtaHandlers.viewMyDayHandler) && Intrinsics.areEqual(this.modifyPlanHandler, individualLightningLaneCtaHandlers.modifyPlanHandler) && Intrinsics.areEqual(this.purchaseForAnotherGuestHandler, individualLightningLaneCtaHandlers.purchaseForAnotherGuestHandler) && Intrinsics.areEqual(this.redeemHandler, individualLightningLaneCtaHandlers.redeemHandler);
            }

            @Override // com.disney.wdpro.ma.orion.ui.booked_experiences.view_factory.OrionBookedExperiencesModalViewItemsFactory.OrionBookedExperienceCtaHandlers
            @NotNull
            public Function0<Unit> getDetailsHandler() {
                return this.detailsHandler;
            }

            @NotNull
            public final Function0<Unit> getModifyPlanHandler() {
                return this.modifyPlanHandler;
            }

            @NotNull
            public final Function0<Unit> getPurchaseForAnotherGuestHandler() {
                return this.purchaseForAnotherGuestHandler;
            }

            @NotNull
            public final Function0<Unit> getRedeemHandler() {
                return this.redeemHandler;
            }

            @Override // com.disney.wdpro.ma.orion.ui.booked_experiences.view_factory.OrionBookedExperiencesModalViewItemsFactory.OrionBookedExperienceCtaHandlers
            @NotNull
            public Function0<Unit> getViewMyDayHandler() {
                return this.viewMyDayHandler;
            }

            public int hashCode() {
                return (((((((this.detailsHandler.hashCode() * 31) + this.viewMyDayHandler.hashCode()) * 31) + this.modifyPlanHandler.hashCode()) * 31) + this.purchaseForAnotherGuestHandler.hashCode()) * 31) + this.redeemHandler.hashCode();
            }

            @NotNull
            public String toString() {
                return "IndividualLightningLaneCtaHandlers(detailsHandler=" + this.detailsHandler + ", viewMyDayHandler=" + this.viewMyDayHandler + ", modifyPlanHandler=" + this.modifyPlanHandler + ", purchaseForAnotherGuestHandler=" + this.purchaseForAnotherGuestHandler + ", redeemHandler=" + this.redeemHandler + ")";
            }
        }

        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001BO\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0011\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J[\u0010\u0016\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001R\u001a\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0019\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\f¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/booked_experiences/view_factory/OrionBookedExperiencesModalViewItemsFactory$OrionBookedExperienceCtaHandlers$VirtueQueueCtaHandlers;", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/view_factory/OrionBookedExperiencesModalViewItemsFactory$OrionBookedExperienceCtaHandlers;", "detailsHandler", "Lkotlin/Function0;", "", "viewMyDayHandler", "leaveQueueHandler", "joinAnotherGuestHandler", "redeemHandler", "<init>", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "getDetailsHandler", "()Lkotlin/jvm/functions/Function0;", "getViewMyDayHandler", "getLeaveQueueHandler", "getJoinAnotherGuestHandler", "getRedeemHandler", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class VirtueQueueCtaHandlers extends OrionBookedExperienceCtaHandlers {
            public static final int $stable = 0;

            @NotNull
            private final Function0<Unit> detailsHandler;

            @NotNull
            private final Function0<Unit> joinAnotherGuestHandler;

            @NotNull
            private final Function0<Unit> leaveQueueHandler;

            @Nullable
            private final Function0<Unit> redeemHandler;

            @NotNull
            private final Function0<Unit> viewMyDayHandler;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public VirtueQueueCtaHandlers(@NotNull Function0<Unit> function0, @NotNull Function0<Unit> function1, @NotNull Function0<Unit> function2, @NotNull Function0<Unit> function3, @Nullable Function0<Unit> function4) {
                super(function0, function1, null);
                Intrinsics.checkNotNullParameter(function0, "detailsHandler");
                Intrinsics.checkNotNullParameter(function1, "viewMyDayHandler");
                Intrinsics.checkNotNullParameter(function2, "leaveQueueHandler");
                Intrinsics.checkNotNullParameter(function3, "joinAnotherGuestHandler");
                this.detailsHandler = function0;
                this.viewMyDayHandler = function1;
                this.leaveQueueHandler = function2;
                this.joinAnotherGuestHandler = function3;
                this.redeemHandler = function4;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ VirtueQueueCtaHandlers copy$default(VirtueQueueCtaHandlers virtueQueueCtaHandlers, Function0 function0, Function0 function1, Function0 function2, Function0 function3, Function0 function4, int i, Object obj) {
                if ((i & 1) != 0) {
                    function0 = virtueQueueCtaHandlers.detailsHandler;
                }
                if ((i & 2) != 0) {
                    function1 = virtueQueueCtaHandlers.viewMyDayHandler;
                }
                if ((i & 4) != 0) {
                    function2 = virtueQueueCtaHandlers.leaveQueueHandler;
                }
                if ((i & 8) != 0) {
                    function3 = virtueQueueCtaHandlers.joinAnotherGuestHandler;
                }
                if ((i & 16) != 0) {
                    function4 = virtueQueueCtaHandlers.redeemHandler;
                }
                Function0 function5 = function4;
                Function0 function6 = function2;
                return virtueQueueCtaHandlers.copy(function0, function1, function6, function3, function5);
            }

            @NotNull
            public final Function0<Unit> component1() {
                return this.detailsHandler;
            }

            @NotNull
            public final Function0<Unit> component2() {
                return this.viewMyDayHandler;
            }

            @NotNull
            public final Function0<Unit> component3() {
                return this.leaveQueueHandler;
            }

            @NotNull
            public final Function0<Unit> component4() {
                return this.joinAnotherGuestHandler;
            }

            @Nullable
            public final Function0<Unit> component5() {
                return this.redeemHandler;
            }

            @NotNull
            public final VirtueQueueCtaHandlers copy(@NotNull Function0<Unit> detailsHandler, @NotNull Function0<Unit> viewMyDayHandler, @NotNull Function0<Unit> leaveQueueHandler, @NotNull Function0<Unit> joinAnotherGuestHandler, @Nullable Function0<Unit> redeemHandler) {
                Intrinsics.checkNotNullParameter(detailsHandler, "detailsHandler");
                Intrinsics.checkNotNullParameter(viewMyDayHandler, "viewMyDayHandler");
                Intrinsics.checkNotNullParameter(leaveQueueHandler, "leaveQueueHandler");
                Intrinsics.checkNotNullParameter(joinAnotherGuestHandler, "joinAnotherGuestHandler");
                return new VirtueQueueCtaHandlers(detailsHandler, viewMyDayHandler, leaveQueueHandler, joinAnotherGuestHandler, redeemHandler);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof VirtueQueueCtaHandlers)) {
                    return false;
                }
                VirtueQueueCtaHandlers virtueQueueCtaHandlers = (VirtueQueueCtaHandlers) other;
                return Intrinsics.areEqual(this.detailsHandler, virtueQueueCtaHandlers.detailsHandler) && Intrinsics.areEqual(this.viewMyDayHandler, virtueQueueCtaHandlers.viewMyDayHandler) && Intrinsics.areEqual(this.leaveQueueHandler, virtueQueueCtaHandlers.leaveQueueHandler) && Intrinsics.areEqual(this.joinAnotherGuestHandler, virtueQueueCtaHandlers.joinAnotherGuestHandler) && Intrinsics.areEqual(this.redeemHandler, virtueQueueCtaHandlers.redeemHandler);
            }

            @Override // com.disney.wdpro.ma.orion.ui.booked_experiences.view_factory.OrionBookedExperiencesModalViewItemsFactory.OrionBookedExperienceCtaHandlers
            @NotNull
            public Function0<Unit> getDetailsHandler() {
                return this.detailsHandler;
            }

            @NotNull
            public final Function0<Unit> getJoinAnotherGuestHandler() {
                return this.joinAnotherGuestHandler;
            }

            @NotNull
            public final Function0<Unit> getLeaveQueueHandler() {
                return this.leaveQueueHandler;
            }

            @Nullable
            public final Function0<Unit> getRedeemHandler() {
                return this.redeemHandler;
            }

            @Override // com.disney.wdpro.ma.orion.ui.booked_experiences.view_factory.OrionBookedExperiencesModalViewItemsFactory.OrionBookedExperienceCtaHandlers
            @NotNull
            public Function0<Unit> getViewMyDayHandler() {
                return this.viewMyDayHandler;
            }

            public int hashCode() {
                int iHashCode = ((((((this.detailsHandler.hashCode() * 31) + this.viewMyDayHandler.hashCode()) * 31) + this.leaveQueueHandler.hashCode()) * 31) + this.joinAnotherGuestHandler.hashCode()) * 31;
                Function0<Unit> function0 = this.redeemHandler;
                return iHashCode + (function0 == null ? 0 : function0.hashCode());
            }

            @NotNull
            public String toString() {
                return "VirtueQueueCtaHandlers(detailsHandler=" + this.detailsHandler + ", viewMyDayHandler=" + this.viewMyDayHandler + ", leaveQueueHandler=" + this.leaveQueueHandler + ", joinAnotherGuestHandler=" + this.joinAnotherGuestHandler + ", redeemHandler=" + this.redeemHandler + ")";
            }
        }

        public /* synthetic */ OrionBookedExperienceCtaHandlers(Function0 function0, Function0 function1, DefaultConstructorMarker defaultConstructorMarker) {
            this(function0, function1);
        }

        @NotNull
        public Function0<Unit> getDetailsHandler() {
            return this.detailsHandler;
        }

        @NotNull
        public Function0<Unit> getViewMyDayHandler() {
            return this.viewMyDayHandler;
        }

        private OrionBookedExperienceCtaHandlers(Function0<Unit> function0, Function0<Unit> function1) {
            this.detailsHandler = function0;
            this.viewMyDayHandler = function1;
        }
    }

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001e\u001a\u00020\nHÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\fHÆ\u0003JQ\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fHÆ\u0001J\u0013\u0010!\u001a\u00020\u00062\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010#\u001a\u00020$HÖ\u0001J\t\u0010%\u001a\u00020&HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006'"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/booked_experiences/view_factory/OrionBookedExperiencesModalViewItemsFactory$OrionBookedExperienceModalViewItem;", "", "title", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "subtitle", "isCurrentlyOffered", "", "canModify", "canRedeem", "ctaHandlers", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/view_factory/OrionBookedExperiencesModalViewItemsFactory$OrionBookedExperienceCtaHandlers;", "startDate", "Ljava/time/LocalDate;", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;ZZZLcom/disney/wdpro/ma/orion/ui/booked_experiences/view_factory/OrionBookedExperiencesModalViewItemsFactory$OrionBookedExperienceCtaHandlers;Ljava/time/LocalDate;)V", "getTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getSubtitle", "()Z", "getCanModify", "getCanRedeem", "getCtaHandlers", "()Lcom/disney/wdpro/ma/orion/ui/booked_experiences/view_factory/OrionBookedExperiencesModalViewItemsFactory$OrionBookedExperienceCtaHandlers;", "getStartDate", "()Ljava/time/LocalDate;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OrionBookedExperienceModalViewItem {
        public static final int $stable = 8;
        private final boolean canModify;
        private final boolean canRedeem;

        @NotNull
        private final OrionBookedExperienceCtaHandlers ctaHandlers;
        private final boolean isCurrentlyOffered;

        @Nullable
        private final LocalDate startDate;

        @NotNull
        private final TextWithAccessibility subtitle;

        @NotNull
        private final TextWithAccessibility title;

        public OrionBookedExperienceModalViewItem(@NotNull TextWithAccessibility textWithAccessibility, @NotNull TextWithAccessibility textWithAccessibility2, boolean z, boolean z2, boolean z3, @NotNull OrionBookedExperienceCtaHandlers orionBookedExperienceCtaHandlers, @Nullable LocalDate localDate) {
            Intrinsics.checkNotNullParameter(textWithAccessibility, "title");
            Intrinsics.checkNotNullParameter(textWithAccessibility2, "subtitle");
            Intrinsics.checkNotNullParameter(orionBookedExperienceCtaHandlers, "ctaHandlers");
            this.title = textWithAccessibility;
            this.subtitle = textWithAccessibility2;
            this.isCurrentlyOffered = z;
            this.canModify = z2;
            this.canRedeem = z3;
            this.ctaHandlers = orionBookedExperienceCtaHandlers;
            this.startDate = localDate;
        }

        public static /* synthetic */ OrionBookedExperienceModalViewItem copy$default(OrionBookedExperienceModalViewItem orionBookedExperienceModalViewItem, TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, boolean z, boolean z2, boolean z3, OrionBookedExperienceCtaHandlers orionBookedExperienceCtaHandlers, LocalDate localDate, int i, Object obj) {
            if ((i & 1) != 0) {
                textWithAccessibility = orionBookedExperienceModalViewItem.title;
            }
            if ((i & 2) != 0) {
                textWithAccessibility2 = orionBookedExperienceModalViewItem.subtitle;
            }
            if ((i & 4) != 0) {
                z = orionBookedExperienceModalViewItem.isCurrentlyOffered;
            }
            if ((i & 8) != 0) {
                z2 = orionBookedExperienceModalViewItem.canModify;
            }
            if ((i & 16) != 0) {
                z3 = orionBookedExperienceModalViewItem.canRedeem;
            }
            if ((i & 32) != 0) {
                orionBookedExperienceCtaHandlers = orionBookedExperienceModalViewItem.ctaHandlers;
            }
            if ((i & 64) != 0) {
                localDate = orionBookedExperienceModalViewItem.startDate;
            }
            OrionBookedExperienceCtaHandlers orionBookedExperienceCtaHandlers2 = orionBookedExperienceCtaHandlers;
            LocalDate localDate2 = localDate;
            boolean z4 = z3;
            boolean z5 = z;
            return orionBookedExperienceModalViewItem.copy(textWithAccessibility, textWithAccessibility2, z5, z2, z4, orionBookedExperienceCtaHandlers2, localDate2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final TextWithAccessibility getTitle() {
            return this.title;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final TextWithAccessibility getSubtitle() {
            return this.subtitle;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final boolean getIsCurrentlyOffered() {
            return this.isCurrentlyOffered;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final boolean getCanModify() {
            return this.canModify;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final boolean getCanRedeem() {
            return this.canRedeem;
        }

        @NotNull
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final OrionBookedExperienceCtaHandlers getCtaHandlers() {
            return this.ctaHandlers;
        }

        @Nullable
        /* JADX INFO: renamed from: component7, reason: from getter */
        public final LocalDate getStartDate() {
            return this.startDate;
        }

        @NotNull
        public final OrionBookedExperienceModalViewItem copy(@NotNull TextWithAccessibility title, @NotNull TextWithAccessibility subtitle, boolean isCurrentlyOffered, boolean canModify, boolean canRedeem, @NotNull OrionBookedExperienceCtaHandlers ctaHandlers, @Nullable LocalDate startDate) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(subtitle, "subtitle");
            Intrinsics.checkNotNullParameter(ctaHandlers, "ctaHandlers");
            return new OrionBookedExperienceModalViewItem(title, subtitle, isCurrentlyOffered, canModify, canRedeem, ctaHandlers, startDate);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OrionBookedExperienceModalViewItem)) {
                return false;
            }
            OrionBookedExperienceModalViewItem orionBookedExperienceModalViewItem = (OrionBookedExperienceModalViewItem) other;
            return Intrinsics.areEqual(this.title, orionBookedExperienceModalViewItem.title) && Intrinsics.areEqual(this.subtitle, orionBookedExperienceModalViewItem.subtitle) && this.isCurrentlyOffered == orionBookedExperienceModalViewItem.isCurrentlyOffered && this.canModify == orionBookedExperienceModalViewItem.canModify && this.canRedeem == orionBookedExperienceModalViewItem.canRedeem && Intrinsics.areEqual(this.ctaHandlers, orionBookedExperienceModalViewItem.ctaHandlers) && Intrinsics.areEqual(this.startDate, orionBookedExperienceModalViewItem.startDate);
        }

        public final boolean getCanModify() {
            return this.canModify;
        }

        public final boolean getCanRedeem() {
            return this.canRedeem;
        }

        @NotNull
        public final OrionBookedExperienceCtaHandlers getCtaHandlers() {
            return this.ctaHandlers;
        }

        @Nullable
        public final LocalDate getStartDate() {
            return this.startDate;
        }

        @NotNull
        public final TextWithAccessibility getSubtitle() {
            return this.subtitle;
        }

        @NotNull
        public final TextWithAccessibility getTitle() {
            return this.title;
        }

        public int hashCode() {
            int iHashCode = ((((((((((this.title.hashCode() * 31) + this.subtitle.hashCode()) * 31) + Boolean.hashCode(this.isCurrentlyOffered)) * 31) + Boolean.hashCode(this.canModify)) * 31) + Boolean.hashCode(this.canRedeem)) * 31) + this.ctaHandlers.hashCode()) * 31;
            LocalDate localDate = this.startDate;
            return iHashCode + (localDate == null ? 0 : localDate.hashCode());
        }

        public final boolean isCurrentlyOffered() {
            return this.isCurrentlyOffered;
        }

        @NotNull
        public String toString() {
            return "OrionBookedExperienceModalViewItem(title=" + this.title + ", subtitle=" + this.subtitle + ", isCurrentlyOffered=" + this.isCurrentlyOffered + ", canModify=" + this.canModify + ", canRedeem=" + this.canRedeem + ", ctaHandlers=" + this.ctaHandlers + ", startDate=" + this.startDate + ")";
        }
    }

    @Inject
    public OrionBookedExperiencesModalViewItemsFactory(@NotNull OrionFlexBookedExperienceOptionItemsFactoryImpl orionFlexBookedExperienceOptionItemsFactoryImpl, @NotNull OrionIndividualLLBookedExperienceOptionItemsFactory orionIndividualLLBookedExperienceOptionItemsFactory, @NotNull OrionVirtualQueueBookedExperienceOptionItemsFactory orionVirtualQueueBookedExperienceOptionItemsFactory) {
        Intrinsics.checkNotNullParameter(orionFlexBookedExperienceOptionItemsFactoryImpl, "gplusOptionItemsFactory");
        Intrinsics.checkNotNullParameter(orionIndividualLLBookedExperienceOptionItemsFactory, "individualLLOptionItemsFactory");
        Intrinsics.checkNotNullParameter(orionVirtualQueueBookedExperienceOptionItemsFactory, "virtualQueueOptionItemsFactory");
        this.gplusOptionItemsFactory = orionFlexBookedExperienceOptionItemsFactoryImpl;
        this.individualLLOptionItemsFactory = orionIndividualLLBookedExperienceOptionItemsFactory;
        this.virtualQueueOptionItemsFactory = orionVirtualQueueBookedExperienceOptionItemsFactory;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final List<MADiffUtilAdapterItem> getCtaViewItems(OrionBookedExperienceModalViewItem orionBookedExperienceModalViewItem, OrionBookedExperienceModalScreenContent orionBookedExperienceModalScreenContent) throws NoWhenBranchMatchedException {
        OrionBookedExperienceCtaHandlers ctaHandlers = orionBookedExperienceModalViewItem.getCtaHandlers();
        if (ctaHandlers instanceof OrionBookedExperienceCtaHandlers.GeniePlusLightningLaneCtaHandlers) {
            return this.gplusOptionItemsFactory.getCtaViewItems(orionBookedExperienceModalScreenContent, orionBookedExperienceModalViewItem.isCurrentlyOffered(), orionBookedExperienceModalViewItem.getCanModify(), orionBookedExperienceModalViewItem.getCanRedeem(), orionBookedExperienceModalViewItem.getCtaHandlers());
        }
        if (ctaHandlers instanceof OrionBookedExperienceCtaHandlers.IndividualLightningLaneCtaHandlers) {
            return this.individualLLOptionItemsFactory.getCtaViewItems(orionBookedExperienceModalScreenContent, orionBookedExperienceModalViewItem.isCurrentlyOffered(), orionBookedExperienceModalViewItem.getCanModify(), orionBookedExperienceModalViewItem.getCanRedeem(), orionBookedExperienceModalViewItem.getCtaHandlers());
        }
        if (ctaHandlers instanceof OrionBookedExperienceCtaHandlers.VirtueQueueCtaHandlers) {
            return this.virtualQueueOptionItemsFactory.getCtaViewItems(orionBookedExperienceModalScreenContent, orionBookedExperienceModalViewItem.isCurrentlyOffered(), orionBookedExperienceModalViewItem.getCanModify(), orionBookedExperienceModalViewItem.getCanRedeem(), orionBookedExperienceModalViewItem.getCtaHandlers());
        }
        throw new NoWhenBranchMatchedException();
    }

    private final OrionBookedExperienceHeaderDelegateAdapter.OrionBookedExperienceHeaderViewType getHeaderViewItem(TextWithAccessibility title, TextWithAccessibility subtitle, LocalDate startDate, String operationalDateToday) {
        return new OrionBookedExperienceHeaderDelegateAdapter.OrionBookedExperienceHeaderViewType(title, subtitle, startDate, operationalDateToday);
    }

    @NotNull
    public final List<MADiffUtilAdapterItem> getViewItems(@NotNull OrionBookedExperienceModalScreenContent content, @NotNull OrionBookedExperienceModalViewItem modalData) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(modalData, "modalData");
        ArrayList arrayList = new ArrayList();
        arrayList.add(getHeaderViewItem(modalData.getTitle(), modalData.getSubtitle(), modalData.getStartDate(), content.getOperationalDateToday()));
        arrayList.add(new MAHorzLineDelegateAdapter.MAHorzLineViewType((MAHorzLineDelegateAdapter.DividerType) null, (ViewMargins) null, (Integer) null, (MADimensionSpec) null, 15, (DefaultConstructorMarker) null));
        arrayList.addAll(ListExtensionsKt.intersperse(getCtaViewItems(modalData, content), new MAHorzLineDelegateAdapter.MAHorzLineViewType((MAHorzLineDelegateAdapter.DividerType) null, (ViewMargins) null, (Integer) null, (MADimensionSpec) null, 15, (DefaultConstructorMarker) null)));
        return arrayList;
    }
}
