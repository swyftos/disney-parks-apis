package com.disney.wdpro.dine.mvvm.modify.di;

import androidx.lifecycle.v1;
import com.disney.wdpro.dine.mvvm.common.flow.OrderCreatorOrchestrator;
import com.disney.wdpro.dine.mvvm.common.navigation.NavigatorProvider;
import com.disney.wdpro.dine.mvvm.conflict.ConflictResolutionNavigator;
import com.disney.wdpro.dine.mvvm.modify.ModifyReservationActivityNavigator;
import com.disney.wdpro.dine.mvvm.modify.ModifyReservationActivityViewModel;
import com.disney.wdpro.dine.mvvm.modify.ModifyReservationFlowActivity;
import com.disney.wdpro.dine.mvvm.modify.addon.AddOnNotSoFastNavigator;
import com.disney.wdpro.dine.mvvm.modify.confirm.ModifyConfirmNavigator;
import com.disney.wdpro.dine.mvvm.modify.confirm.ModifyConfirmNavigatorImpl;
import com.disney.wdpro.dine.mvvm.modify.confirm.resource.ModifyConfirmResourceWrapper;
import com.disney.wdpro.dine.mvvm.modify.confirm.resource.ModifyConfirmResourceWrapperImpl;
import com.disney.wdpro.dine.mvvm.modify.experience.ConflictExperienceNavigator;
import com.disney.wdpro.dine.mvvm.modify.experience.ConflictExperienceResourceWrapper;
import com.disney.wdpro.dine.mvvm.modify.experience.ConflictExperienceResourceWrapperImpl;
import com.disney.wdpro.dine.mvvm.modify.model.ModifySession;
import com.disney.wdpro.dine.mvvm.modify.order.ExperienceConflictOrderCreatorOrchestrator;
import com.disney.wdpro.dine.mvvm.modify.order.OrderCreatorOrchestratorModifyFlow;
import com.disney.wdpro.dine.mvvm.modify.search.ModifyReservationFlowNavigator;
import com.disney.wdpro.dine.mvvm.restaurant.RestaurantDetailNavigator;
import com.disney.wdpro.dine.mvvm.restaurant.RestaurantDetailResourceWrapper;
import com.disney.wdpro.dine.mvvm.restaurant.RestaurantDetailResourceWrapperImpl;
import com.disney.wdpro.dinecheckin.dine.header.HeaderActions;
import com.disney.wdpro.dinecheckin.dine.header.HeaderViewModel;
import com.disney.wdpro.fnb.commons.k;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 -2\u00020\u0001:\u0001-B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J\u0015\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0001¢\u0006\u0002\b\fJ\u0015\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0001¢\u0006\u0002\b\u0011J\u0015\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u0010H\u0001¢\u0006\u0002\b\u0014J\u0015\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u000bH\u0001¢\u0006\u0002\b\u0018J\u0015\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\n\u001a\u00020\u000bH\u0001¢\u0006\u0002\b\u001bJ\u0015\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u0006\u001a\u00020\u001eH\u0001¢\u0006\u0002\b\u001fJ\u0015\u0010 \u001a\u00020!2\u0006\u0010\u0017\u001a\u00020\u000bH\u0001¢\u0006\u0002\b\"J\u0015\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\u000bH\u0001¢\u0006\u0002\b&J\u0010\u0010'\u001a\u00020(2\u0006\u0010\u0006\u001a\u00020)H\u0007J\u0010\u0010*\u001a\u00020+2\u0006\u0010\u0006\u001a\u00020,H\u0007¨\u0006."}, d2 = {"Lcom/disney/wdpro/dine/mvvm/modify/di/ModifyReservationActivityModule;", "", "<init>", "()V", "providesModifyConfirmNavigator", "Lcom/disney/wdpro/dine/mvvm/modify/confirm/ModifyConfirmNavigator;", "impl", "Lcom/disney/wdpro/dine/mvvm/modify/confirm/ModifyConfirmNavigatorImpl;", "provideReservationNavigation", "Lcom/disney/wdpro/dine/mvvm/modify/search/ModifyReservationFlowNavigator;", "reservationActivityNavigator", "Lcom/disney/wdpro/dine/mvvm/modify/ModifyReservationActivityNavigator;", "provideReservationNavigation$dine_ui_release", "provideOrderCreatorOrchestratorModifyFlow", "Lcom/disney/wdpro/dine/mvvm/common/flow/OrderCreatorOrchestrator;", "conflictResolutionOrderCreatorModifyFlow", "Lcom/disney/wdpro/dine/mvvm/modify/order/OrderCreatorOrchestratorModifyFlow;", "provideOrderCreatorOrchestratorModifyFlow$dine_ui_release", "provideExperienceConflictOrderCreatorOrchestrator", "Lcom/disney/wdpro/dine/mvvm/modify/order/ExperienceConflictOrderCreatorOrchestrator;", "provideExperienceConflictOrderCreatorOrchestrator$dine_ui_release", "provideConflictResolutionNavigator", "Lcom/disney/wdpro/dine/mvvm/conflict/ConflictResolutionNavigator;", "modifyFlowNavigator", "provideConflictResolutionNavigator$dine_ui_release", "provideRestaurantDetailNavigator", "Lcom/disney/wdpro/dine/mvvm/restaurant/RestaurantDetailNavigator;", "provideRestaurantDetailNavigator$dine_ui_release", "provideRestaurantDetailResourceWrapper", "Lcom/disney/wdpro/dine/mvvm/restaurant/RestaurantDetailResourceWrapper;", "Lcom/disney/wdpro/dine/mvvm/restaurant/RestaurantDetailResourceWrapperImpl;", "provideRestaurantDetailResourceWrapper$dine_ui_release", "provideConflictExperienceNavigator", "Lcom/disney/wdpro/dine/mvvm/modify/experience/ConflictExperienceNavigator;", "provideConflictExperienceNavigator$dine_ui_release", "provideAddOnNotSoFastNavigator", "Lcom/disney/wdpro/dine/mvvm/modify/addon/AddOnNotSoFastNavigator;", "navigator", "provideAddOnNotSoFastNavigator$dine_ui_release", "provideModifyConfirmResourceWrapper", "Lcom/disney/wdpro/dine/mvvm/modify/confirm/resource/ModifyConfirmResourceWrapper;", "Lcom/disney/wdpro/dine/mvvm/modify/confirm/resource/ModifyConfirmResourceWrapperImpl;", "provideConflictExperienceResourceWrapper", "Lcom/disney/wdpro/dine/mvvm/modify/experience/ConflictExperienceResourceWrapper;", "Lcom/disney/wdpro/dine/mvvm/modify/experience/ConflictExperienceResourceWrapperImpl;", "Companion", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ModifyReservationActivityModule {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\r\u0010\u000eJ%\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0006H\u0007¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/modify/di/ModifyReservationActivityModule$Companion;", "", "<init>", "()V", "Lcom/disney/wdpro/dine/mvvm/modify/ModifyReservationFlowActivity;", "activity", "Lcom/disney/wdpro/fnb/commons/k;", "Lcom/disney/wdpro/dine/mvvm/modify/ModifyReservationActivityViewModel;", "factory", "Lcom/disney/wdpro/dine/mvvm/modify/model/ModifySession$ModifySessionProvider;", "provideConfirmSessionProvider", "(Lcom/disney/wdpro/dine/mvvm/modify/ModifyReservationFlowActivity;Lcom/disney/wdpro/fnb/commons/k;)Lcom/disney/wdpro/dine/mvvm/modify/model/ModifySession$ModifySessionProvider;", "Lcom/disney/wdpro/dine/mvvm/common/navigation/NavigatorProvider;", "providesNavigatorProvider", "(Lcom/disney/wdpro/dine/mvvm/modify/ModifyReservationFlowActivity;)Lcom/disney/wdpro/dine/mvvm/common/navigation/NavigatorProvider;", "Lcom/disney/wdpro/dinecheckin/dine/header/HeaderViewModel;", "Lcom/disney/wdpro/dinecheckin/dine/header/HeaderActions;", "provideHeaderActions", "(Lcom/disney/wdpro/dine/mvvm/modify/ModifyReservationFlowActivity;Lcom/disney/wdpro/fnb/commons/k;)Lcom/disney/wdpro/dinecheckin/dine/header/HeaderActions;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nModifyReservationActivityModule.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ModifyReservationActivityModule.kt\ncom/disney/wdpro/dine/mvvm/modify/di/ModifyReservationActivityModule$Companion\n+ 2 ViewModelExt.kt\ncom/disney/wdpro/dinecheckin/ext/ViewModelExtKt\n+ 3 ViewModelExt.kt\ncom/disney/wdpro/dinecheckin/ext/ViewModelExtKt$getViewModel$2\n*L\n1#1,118:1\n19#2,3:119\n22#2:123\n19#2,3:124\n22#2:128\n19#3:122\n19#3:127\n*S KotlinDebug\n*F\n+ 1 ModifyReservationActivityModule.kt\ncom/disney/wdpro/dine/mvvm/modify/di/ModifyReservationActivityModule$Companion\n*L\n52#1:119,3\n52#1:123\n64#1:124,3\n64#1:128\n52#1:122\n64#1:127\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final ModifySession.ModifySessionProvider provideConfirmSessionProvider(@NotNull ModifyReservationFlowActivity activity, @NotNull k<ModifyReservationActivityViewModel> factory) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(factory, "factory");
            return v1.f(activity, factory).a(ModifyReservationActivityViewModel.class);
        }

        @NotNull
        public final HeaderActions provideHeaderActions(@NotNull ModifyReservationFlowActivity activity, @NotNull k<HeaderViewModel> factory) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(factory, "factory");
            return v1.f(activity, factory).a(HeaderViewModel.class);
        }

        @NotNull
        public final NavigatorProvider providesNavigatorProvider(@NotNull ModifyReservationFlowActivity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            return activity;
        }

        private Companion() {
        }
    }

    @NotNull
    public final AddOnNotSoFastNavigator provideAddOnNotSoFastNavigator$dine_ui_release(@NotNull ModifyReservationActivityNavigator navigator) {
        Intrinsics.checkNotNullParameter(navigator, "navigator");
        return navigator;
    }

    @NotNull
    public final ConflictExperienceNavigator provideConflictExperienceNavigator$dine_ui_release(@NotNull ModifyReservationActivityNavigator modifyFlowNavigator) {
        Intrinsics.checkNotNullParameter(modifyFlowNavigator, "modifyFlowNavigator");
        return modifyFlowNavigator;
    }

    @NotNull
    public final ConflictExperienceResourceWrapper provideConflictExperienceResourceWrapper(@NotNull ConflictExperienceResourceWrapperImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final ConflictResolutionNavigator provideConflictResolutionNavigator$dine_ui_release(@NotNull ModifyReservationActivityNavigator modifyFlowNavigator) {
        Intrinsics.checkNotNullParameter(modifyFlowNavigator, "modifyFlowNavigator");
        return modifyFlowNavigator;
    }

    @NotNull
    public final ExperienceConflictOrderCreatorOrchestrator provideExperienceConflictOrderCreatorOrchestrator$dine_ui_release(@NotNull OrderCreatorOrchestratorModifyFlow conflictResolutionOrderCreatorModifyFlow) {
        Intrinsics.checkNotNullParameter(conflictResolutionOrderCreatorModifyFlow, "conflictResolutionOrderCreatorModifyFlow");
        return conflictResolutionOrderCreatorModifyFlow;
    }

    @NotNull
    public final ModifyConfirmResourceWrapper provideModifyConfirmResourceWrapper(@NotNull ModifyConfirmResourceWrapperImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final OrderCreatorOrchestrator provideOrderCreatorOrchestratorModifyFlow$dine_ui_release(@NotNull OrderCreatorOrchestratorModifyFlow conflictResolutionOrderCreatorModifyFlow) {
        Intrinsics.checkNotNullParameter(conflictResolutionOrderCreatorModifyFlow, "conflictResolutionOrderCreatorModifyFlow");
        return conflictResolutionOrderCreatorModifyFlow;
    }

    @NotNull
    public final ModifyReservationFlowNavigator provideReservationNavigation$dine_ui_release(@NotNull ModifyReservationActivityNavigator reservationActivityNavigator) {
        Intrinsics.checkNotNullParameter(reservationActivityNavigator, "reservationActivityNavigator");
        return reservationActivityNavigator;
    }

    @NotNull
    public final RestaurantDetailNavigator provideRestaurantDetailNavigator$dine_ui_release(@NotNull ModifyReservationActivityNavigator reservationActivityNavigator) {
        Intrinsics.checkNotNullParameter(reservationActivityNavigator, "reservationActivityNavigator");
        return reservationActivityNavigator;
    }

    @NotNull
    public final RestaurantDetailResourceWrapper provideRestaurantDetailResourceWrapper$dine_ui_release(@NotNull RestaurantDetailResourceWrapperImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final ModifyConfirmNavigator providesModifyConfirmNavigator(@NotNull ModifyConfirmNavigatorImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }
}
