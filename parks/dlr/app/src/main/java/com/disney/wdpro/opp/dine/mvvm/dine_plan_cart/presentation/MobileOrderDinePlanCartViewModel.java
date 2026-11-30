package com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.presentation;

import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.e0;
import androidx.lifecycle.m0;
import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import com.disney.wdpro.opp.dine.common.data.copy.MobileOrderCopyProvider;
import com.disney.wdpro.opp.dine.data.services.order.model.CartEntry;
import com.disney.wdpro.opp.dine.data.services.order.model.MenuProduct;
import com.disney.wdpro.opp.dine.mvvm.cart_shared.domain.use_case.entity.FetchProfileResponse;
import com.disney.wdpro.opp.dine.mvvm.cart_shared.domain.use_case.entity.OrderTotalResponse;
import com.disney.wdpro.opp.dine.mvvm.core.di.MobileOrderLocationsRepositoryModule;
import com.disney.wdpro.opp.dine.mvvm.core.error.MobileOrderErrorBannerBuilder;
import com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.domain.use_case.DinePlanApplicabilityUseCase;
import com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.domain.use_case.GetCartEntryUseCase;
import com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.domain.use_case.GetUpsellProductUseCase;
import com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.domain.use_case.MobileOrderDinePlanCartFetchProfileUseCase;
import com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.domain.use_case.MobileOrderDinePlanCartOrderTotalUseCase;
import com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.domain.use_case.MobileOrderDinePlanUseCases;
import com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.domain.use_case.entity.BuildHeaderWithCartSizeWrapper;
import com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.domain.use_case.entity.DeleteProductResponseWrapper;
import com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.domain.use_case.entity.DinePlanApplicabilityWrapper;
import com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.monitoring.MobileOrderDinePlanCartEvents;
import com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.presentation.adapter.model.CartUpsellRecyclerModel;
import com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.presentation.adapter.model.DinePlanCartViewModel;
import com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.reporting.MobileOrderDinePlanCartAnalytics;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.inventory_check.domain.use_case.InventoryCheckUseCase;
import com.disney.wdpro.opp.dine.mvvm.inventory_check.domain.use_case.entity.InventoryCheckWrapper;
import com.disney.wdpro.opp.dine.mvvm.inventory_check.presentation.components.MobileOrderInventoryCheckDialogModel;
import com.disney.wdpro.opp.dine.service.model.OppVnInitErrorType;
import com.disney.wdpro.opp.dine.ui.model.CouponPair;
import com.disney.wdpro.opp.dine.ui.model.DinePlanCartItemModifyRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.MenuProductWrapper;
import java.util.HashMap;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0001HB3\b\u0007\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u001b\u0010\u0012\u001a\u00020\u00112\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J%\u0010\u0017\u001a\u00020\u00112\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u001b\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u001c\u0010\u001aJ\r\u0010\u001d\u001a\u00020\u0011¢\u0006\u0004\b\u001d\u0010\u001aJ\r\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b\u001f\u0010 J#\u0010\"\u001a\u00020\u00112\b\b\u0002\u0010!\u001a\u00020\u001e2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\"\u0010#J\u0017\u0010&\u001a\u00020\u00112\b\u0010%\u001a\u0004\u0018\u00010$¢\u0006\u0004\b&\u0010'J\r\u0010(\u001a\u00020\u0011¢\u0006\u0004\b(\u0010\u001aJ\u0015\u0010+\u001a\u00020\u00112\u0006\u0010*\u001a\u00020)¢\u0006\u0004\b+\u0010,J\r\u0010-\u001a\u00020\u0011¢\u0006\u0004\b-\u0010\u001aJ\r\u0010.\u001a\u00020\u0011¢\u0006\u0004\b.\u0010\u001aJ\u0015\u0010/\u001a\u00020\u00112\u0006\u0010*\u001a\u00020)¢\u0006\u0004\b/\u0010,J\r\u00100\u001a\u00020\u0011¢\u0006\u0004\b0\u0010\u001aJ\u0015\u00102\u001a\u00020\u00112\u0006\u00101\u001a\u00020\u0015¢\u0006\u0004\b2\u00103J\u001d\u00105\u001a\u00020\u00112\u0006\u0010*\u001a\u00020\u000f2\u0006\u00104\u001a\u00020\u001e¢\u0006\u0004\b5\u00106J\u0015\u00108\u001a\u00020\u00112\u0006\u00107\u001a\u00020\u0015¢\u0006\u0004\b8\u00103J\r\u00109\u001a\u00020\u0011¢\u0006\u0004\b9\u0010\u001aJ\r\u0010:\u001a\u00020\u0011¢\u0006\u0004\b:\u0010\u001aR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010;R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010<R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010=R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010>R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010?R\u001a\u0010B\u001a\b\u0012\u0004\u0012\u00020A0@8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010CR\u0017\u0010G\u001a\b\u0012\u0004\u0012\u00020A0D8F¢\u0006\u0006\u001a\u0004\bE\u0010F¨\u0006I"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/MobileOrderDinePlanCartViewModel;", "Landroidx/lifecycle/r1;", "Landroidx/lifecycle/DefaultLifecycleObserver;", "Lyp/b;", "dispatcherProvider", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopyProvider;", "copyProvider", "Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/domain/use_case/MobileOrderDinePlanUseCases;", "useCases", "Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/monitoring/MobileOrderDinePlanCartEvents;", "eventRecorder", "Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/reporting/MobileOrderDinePlanCartAnalytics;", "analytics", "<init>", "(Lyp/b;Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopyProvider;Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/domain/use_case/MobileOrderDinePlanUseCases;Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/monitoring/MobileOrderDinePlanCartEvents;Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/reporting/MobileOrderDinePlanCartAnalytics;)V", "Lcom/disney/wdpro/opp/dine/mvvm/inventory_check/presentation/components/MobileOrderInventoryCheckDialogModel;", "dialogModel", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "optimizeCart", "(Lcom/disney/wdpro/opp/dine/mvvm/inventory_check/presentation/components/MobileOrderInventoryCheckDialogModel;)V", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "uuids", "removeUnavailableProducts", "(Ljava/util/List;Lcom/disney/wdpro/opp/dine/mvvm/inventory_check/presentation/components/MobileOrderInventoryCheckDialogModel;)V", "shouldShowAllItemsUnavailableDialog", "()V", "fetchProfile", "fetchOrderTotal", "init", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "shouldRunCartOptimizationOnResume", "()Z", "editMode", "buildAndShowCart", "(ZLcom/disney/wdpro/opp/dine/mvvm/inventory_check/presentation/components/MobileOrderInventoryCheckDialogModel;)V", "Lcom/disney/wdpro/opp/dine/data/services/order/model/MenuProduct;", "product", "onUpsellItemClicked", "(Lcom/disney/wdpro/opp/dine/data/services/order/model/MenuProduct;)V", "onReviewOrderButtonClicked", "Lcom/disney/wdpro/opp/dine/ui/model/DinePlanCartItemModifyRecyclerModel;", "model", "deleteProduct", "(Lcom/disney/wdpro/opp/dine/ui/model/DinePlanCartItemModifyRecyclerModel;)V", "handleErrorBannerRetry", "retryFetchProfile", "onEditProduct", "onModifyButtonClicked", "cartEntryId", "onChangeDiningPlanClicked", "(Ljava/lang/String;)V", "isDismissedBySwipe", "trackAnalyticsInventoryCheckDialogDismissed", "(Lcom/disney/wdpro/opp/dine/mvvm/inventory_check/presentation/components/MobileOrderInventoryCheckDialogModel;Z)V", "action", "recordInventoryCheckHalfStackEvent", "handleErrorOnInitialization", "trackActionViewMenu", "Lyp/b;", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopyProvider;", "Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/domain/use_case/MobileOrderDinePlanUseCases;", "Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/monitoring/MobileOrderDinePlanCartEvents;", "Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/reporting/MobileOrderDinePlanCartAnalytics;", "Lcom/disney/wdpro/commons/livedata/b;", "Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/MobileOrderDinePlanCartViewModel$DinePlanCartEvents;", "cartEventMutableLiveData", "Lcom/disney/wdpro/commons/livedata/b;", "Landroidx/lifecycle/m0;", "getCartEvents", "()Landroidx/lifecycle/m0;", "cartEvents", "DinePlanCartEvents", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MobileOrderDinePlanCartViewModel extends r1 implements DefaultLifecycleObserver {
    public static final int $stable = 8;

    @NotNull
    private final MobileOrderDinePlanCartAnalytics analytics;

    @NotNull
    private final com.disney.wdpro.commons.livedata.b<DinePlanCartEvents> cartEventMutableLiveData;

    @NotNull
    private final MobileOrderCopyProvider copyProvider;

    @NotNull
    private final yp.b dispatcherProvider;

    @NotNull
    private final MobileOrderDinePlanCartEvents eventRecorder;

    @NotNull
    private final MobileOrderDinePlanUseCases useCases;

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\t\u0004\u0005\u0006\u0007\b\t\n\u000b\fB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\t\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/MobileOrderDinePlanCartViewModel$DinePlanCartEvents;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "()V", "ShowLoader", "HideLoader", "DisplayCartDetails", "ShowErrorBanner", "NavigateToOrderSummary", "GoToEditProduct", "GoToDinePlanOptions", "DisplayCartUpsell", "GoToUpsellProductScreen", "Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/MobileOrderDinePlanCartViewModel$DinePlanCartEvents$DisplayCartDetails;", "Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/MobileOrderDinePlanCartViewModel$DinePlanCartEvents$DisplayCartUpsell;", "Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/MobileOrderDinePlanCartViewModel$DinePlanCartEvents$GoToDinePlanOptions;", "Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/MobileOrderDinePlanCartViewModel$DinePlanCartEvents$GoToEditProduct;", "Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/MobileOrderDinePlanCartViewModel$DinePlanCartEvents$GoToUpsellProductScreen;", "Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/MobileOrderDinePlanCartViewModel$DinePlanCartEvents$HideLoader;", "Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/MobileOrderDinePlanCartViewModel$DinePlanCartEvents$NavigateToOrderSummary;", "Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/MobileOrderDinePlanCartViewModel$DinePlanCartEvents$ShowErrorBanner;", "Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/MobileOrderDinePlanCartViewModel$DinePlanCartEvents$ShowLoader;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class DinePlanCartEvents {
        public static final int $stable = 0;

        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/MobileOrderDinePlanCartViewModel$DinePlanCartEvents$DisplayCartDetails;", "Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/MobileOrderDinePlanCartViewModel$DinePlanCartEvents;", "isEditMode", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "viewModel", "Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/adapter/model/DinePlanCartViewModel;", "header", "Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/domain/use_case/entity/BuildHeaderWithCartSizeWrapper;", "dialogModel", "Lcom/disney/wdpro/opp/dine/mvvm/inventory_check/presentation/components/MobileOrderInventoryCheckDialogModel;", "<init>", "(ZLcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/adapter/model/DinePlanCartViewModel;Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/domain/use_case/entity/BuildHeaderWithCartSizeWrapper;Lcom/disney/wdpro/opp/dine/mvvm/inventory_check/presentation/components/MobileOrderInventoryCheckDialogModel;)V", "()Z", "getViewModel", "()Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/adapter/model/DinePlanCartViewModel;", "getHeader", "()Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/domain/use_case/entity/BuildHeaderWithCartSizeWrapper;", "getDialogModel", "()Lcom/disney/wdpro/opp/dine/mvvm/inventory_check/presentation/components/MobileOrderInventoryCheckDialogModel;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class DisplayCartDetails extends DinePlanCartEvents {
            public static final int $stable = 8;

            @Nullable
            private final MobileOrderInventoryCheckDialogModel dialogModel;

            @NotNull
            private final BuildHeaderWithCartSizeWrapper header;
            private final boolean isEditMode;

            @NotNull
            private final DinePlanCartViewModel viewModel;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public DisplayCartDetails(boolean z, @NotNull DinePlanCartViewModel dinePlanCartViewModel, @NotNull BuildHeaderWithCartSizeWrapper buildHeaderWithCartSizeWrapper, @Nullable MobileOrderInventoryCheckDialogModel mobileOrderInventoryCheckDialogModel) {
                super(null);
                Intrinsics.checkNotNullParameter(dinePlanCartViewModel, "viewModel");
                Intrinsics.checkNotNullParameter(buildHeaderWithCartSizeWrapper, "header");
                this.isEditMode = z;
                this.viewModel = dinePlanCartViewModel;
                this.header = buildHeaderWithCartSizeWrapper;
                this.dialogModel = mobileOrderInventoryCheckDialogModel;
            }

            @Nullable
            public final MobileOrderInventoryCheckDialogModel getDialogModel() {
                return this.dialogModel;
            }

            @NotNull
            public final BuildHeaderWithCartSizeWrapper getHeader() {
                return this.header;
            }

            @NotNull
            public final DinePlanCartViewModel getViewModel() {
                return this.viewModel;
            }

            /* JADX INFO: renamed from: isEditMode, reason: from getter */
            public final boolean getIsEditMode() {
                return this.isEditMode;
            }
        }

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/MobileOrderDinePlanCartViewModel$DinePlanCartEvents$DisplayCartUpsell;", "Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/MobileOrderDinePlanCartViewModel$DinePlanCartEvents;", "model", "Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/adapter/model/CartUpsellRecyclerModel;", "<init>", "(Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/adapter/model/CartUpsellRecyclerModel;)V", "getModel", "()Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/adapter/model/CartUpsellRecyclerModel;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class DisplayCartUpsell extends DinePlanCartEvents {
            public static final int $stable = 8;

            @NotNull
            private final CartUpsellRecyclerModel model;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public DisplayCartUpsell(@NotNull CartUpsellRecyclerModel cartUpsellRecyclerModel) {
                super(null);
                Intrinsics.checkNotNullParameter(cartUpsellRecyclerModel, "model");
                this.model = cartUpsellRecyclerModel;
            }

            @NotNull
            public final CartUpsellRecyclerModel getModel() {
                return this.model;
            }
        }

        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\"\u0010\u0004\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005j\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007`\b¢\u0006\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR-\u0010\u0004\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005j\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007`\b¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/MobileOrderDinePlanCartViewModel$DinePlanCartEvents$GoToDinePlanOptions;", "Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/MobileOrderDinePlanCartViewModel$DinePlanCartEvents;", "cartEntry", "Lcom/disney/wdpro/opp/dine/data/services/order/model/CartEntry;", "couponMap", "Ljava/util/HashMap;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "Lcom/disney/wdpro/opp/dine/ui/model/CouponPair;", "Lkotlin/collections/HashMap;", "<init>", "(Lcom/disney/wdpro/opp/dine/data/services/order/model/CartEntry;Ljava/util/HashMap;)V", "getCartEntry", "()Lcom/disney/wdpro/opp/dine/data/services/order/model/CartEntry;", "getCouponMap", "()Ljava/util/HashMap;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class GoToDinePlanOptions extends DinePlanCartEvents {
            public static final int $stable = 8;

            @NotNull
            private final CartEntry cartEntry;

            @NotNull
            private final HashMap<String, CouponPair> couponMap;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public GoToDinePlanOptions(@NotNull CartEntry cartEntry, @NotNull HashMap<String, CouponPair> map) {
                super(null);
                Intrinsics.checkNotNullParameter(cartEntry, "cartEntry");
                Intrinsics.checkNotNullParameter(map, "couponMap");
                this.cartEntry = cartEntry;
                this.couponMap = map;
            }

            @NotNull
            public final CartEntry getCartEntry() {
                return this.cartEntry;
            }

            @NotNull
            public final HashMap<String, CouponPair> getCouponMap() {
                return this.couponMap;
            }
        }

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/MobileOrderDinePlanCartViewModel$DinePlanCartEvents$GoToEditProduct;", "Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/MobileOrderDinePlanCartViewModel$DinePlanCartEvents;", "cartEntry", "Lcom/disney/wdpro/opp/dine/data/services/order/model/CartEntry;", "<init>", "(Lcom/disney/wdpro/opp/dine/data/services/order/model/CartEntry;)V", "getCartEntry", "()Lcom/disney/wdpro/opp/dine/data/services/order/model/CartEntry;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class GoToEditProduct extends DinePlanCartEvents {
            public static final int $stable = 8;

            @NotNull
            private final CartEntry cartEntry;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public GoToEditProduct(@NotNull CartEntry cartEntry) {
                super(null);
                Intrinsics.checkNotNullParameter(cartEntry, "cartEntry");
                this.cartEntry = cartEntry;
            }

            @NotNull
            public final CartEntry getCartEntry() {
                return this.cartEntry;
            }
        }

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/MobileOrderDinePlanCartViewModel$DinePlanCartEvents$GoToUpsellProductScreen;", "Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/MobileOrderDinePlanCartViewModel$DinePlanCartEvents;", "model", "Lcom/disney/wdpro/opp/dine/ui/model/MenuProductWrapper;", "<init>", "(Lcom/disney/wdpro/opp/dine/ui/model/MenuProductWrapper;)V", "getModel", "()Lcom/disney/wdpro/opp/dine/ui/model/MenuProductWrapper;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class GoToUpsellProductScreen extends DinePlanCartEvents {
            public static final int $stable = 8;

            @NotNull
            private final MenuProductWrapper model;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public GoToUpsellProductScreen(@NotNull MenuProductWrapper menuProductWrapper) {
                super(null);
                Intrinsics.checkNotNullParameter(menuProductWrapper, "model");
                this.model = menuProductWrapper;
            }

            @NotNull
            public final MenuProductWrapper getModel() {
                return this.model;
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/MobileOrderDinePlanCartViewModel$DinePlanCartEvents$HideLoader;", "Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/MobileOrderDinePlanCartViewModel$DinePlanCartEvents;", "<init>", "()V", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class HideLoader extends DinePlanCartEvents {
            public static final int $stable = 0;

            @NotNull
            public static final HideLoader INSTANCE = new HideLoader();

            private HideLoader() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/MobileOrderDinePlanCartViewModel$DinePlanCartEvents$NavigateToOrderSummary;", "Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/MobileOrderDinePlanCartViewModel$DinePlanCartEvents;", "<init>", "()V", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class NavigateToOrderSummary extends DinePlanCartEvents {
            public static final int $stable = 0;

            @NotNull
            public static final NavigateToOrderSummary INSTANCE = new NavigateToOrderSummary();

            private NavigateToOrderSummary() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/MobileOrderDinePlanCartViewModel$DinePlanCartEvents$ShowErrorBanner;", "Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/MobileOrderDinePlanCartViewModel$DinePlanCartEvents;", "model", "Lcom/disney/wdpro/opp/dine/mvvm/core/error/MobileOrderErrorBannerBuilder;", "<init>", "(Lcom/disney/wdpro/opp/dine/mvvm/core/error/MobileOrderErrorBannerBuilder;)V", "getModel", "()Lcom/disney/wdpro/opp/dine/mvvm/core/error/MobileOrderErrorBannerBuilder;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class ShowErrorBanner extends DinePlanCartEvents {
            public static final int $stable = 0;

            @NotNull
            private final MobileOrderErrorBannerBuilder model;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ShowErrorBanner(@NotNull MobileOrderErrorBannerBuilder mobileOrderErrorBannerBuilder) {
                super(null);
                Intrinsics.checkNotNullParameter(mobileOrderErrorBannerBuilder, "model");
                this.model = mobileOrderErrorBannerBuilder;
            }

            @NotNull
            public final MobileOrderErrorBannerBuilder getModel() {
                return this.model;
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/MobileOrderDinePlanCartViewModel$DinePlanCartEvents$ShowLoader;", "Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/MobileOrderDinePlanCartViewModel$DinePlanCartEvents;", "<init>", "()V", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class ShowLoader extends DinePlanCartEvents {
            public static final int $stable = 0;

            @NotNull
            public static final ShowLoader INSTANCE = new ShowLoader();

            private ShowLoader() {
                super(null);
            }
        }

        public /* synthetic */ DinePlanCartEvents(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private DinePlanCartEvents() {
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.presentation.MobileOrderDinePlanCartViewModel$buildAndShowCart$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.presentation.MobileOrderDinePlanCartViewModel$buildAndShowCart$1", f = "MobileOrderDinePlanCartViewModel.kt", i = {}, l = {96}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ MobileOrderInventoryCheckDialogModel $dialogModel;
        final /* synthetic */ boolean $editMode;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(boolean z, MobileOrderInventoryCheckDialogModel mobileOrderInventoryCheckDialogModel, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$editMode = z;
            this.$dialogModel = mobileOrderInventoryCheckDialogModel;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MobileOrderDinePlanCartViewModel.this.new AnonymousClass1(this.$editMode, this.$dialogModel, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            CartUpsellRecyclerModel cartUpsellRecyclerModel;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MobileOrderDinePlanCartViewModel.this.cartEventMutableLiveData.postValue(DinePlanCartEvents.ShowLoader.INSTANCE);
                GetUpsellProductUseCase getUpsellUseCase = MobileOrderDinePlanCartViewModel.this.useCases.getGetUpsellUseCase();
                this.label = 1;
                obj = getUpsellUseCase.m107invokeCmtIpJM(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            Result result = (Result) obj;
            if (result != null) {
                MobileOrderDinePlanCartViewModel mobileOrderDinePlanCartViewModel = MobileOrderDinePlanCartViewModel.this;
                Object obj2 = result.unbox-impl();
                if (Result.isSuccess-impl(obj2)) {
                    if (Result.isFailure-impl(obj2)) {
                        obj2 = null;
                    }
                    cartUpsellRecyclerModel = (CartUpsellRecyclerModel) obj2;
                    if (cartUpsellRecyclerModel != null) {
                        MobileOrderDinePlanCartEvents mobileOrderDinePlanCartEvents = mobileOrderDinePlanCartViewModel.eventRecorder;
                        String id = cartUpsellRecyclerModel.getProduct().getId();
                        Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
                        mobileOrderDinePlanCartEvents.upsellSuccess(id);
                    }
                } else {
                    mobileOrderDinePlanCartViewModel.eventRecorder.upsellFailure(Result.exceptionOrNull-impl(obj2));
                }
                cartUpsellRecyclerModel = null;
            } else {
                cartUpsellRecyclerModel = null;
            }
            DinePlanCartViewModel dinePlanCartViewModelInvoke = MobileOrderDinePlanCartViewModel.this.useCases.getBuildDinePlanCartModel().invoke(this.$editMode);
            dinePlanCartViewModelInvoke.setCartUpsellRecyclerModel(cartUpsellRecyclerModel);
            MobileOrderDinePlanCartViewModel.this.cartEventMutableLiveData.postValue(new DinePlanCartEvents.DisplayCartDetails(dinePlanCartViewModelInvoke.getIsInEditMode(), dinePlanCartViewModelInvoke, MobileOrderDinePlanCartViewModel.this.useCases.getBuildHeaderWithSizeUseCase().invoke(), this.$dialogModel));
            if (dinePlanCartViewModelInvoke.getTotalCartSize() > 0) {
                MobileOrderDinePlanCartAnalytics.trackStateCart$default(MobileOrderDinePlanCartViewModel.this.analytics, false, 1, null);
            } else {
                MobileOrderDinePlanCartViewModel.this.analytics.trackStateCart(true);
            }
            MobileOrderDinePlanCartViewModel.this.shouldShowAllItemsUnavailableDialog();
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.presentation.MobileOrderDinePlanCartViewModel$fetchOrderTotal$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.presentation.MobileOrderDinePlanCartViewModel$fetchOrderTotal$1", f = "MobileOrderDinePlanCartViewModel.kt", i = {}, l = {231}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C00231 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        C00231(Continuation<? super C00231> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0$0$0(MobileOrderDinePlanCartViewModel mobileOrderDinePlanCartViewModel) {
            mobileOrderDinePlanCartViewModel.fetchOrderTotal();
            return Unit.INSTANCE;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MobileOrderDinePlanCartViewModel.this.new C00231(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MobileOrderDinePlanCartViewModel.this.cartEventMutableLiveData.postValue(DinePlanCartEvents.ShowLoader.INSTANCE);
                MobileOrderDinePlanCartViewModel.this.eventRecorder.orderTotalBegin();
                MobileOrderDinePlanCartOrderTotalUseCase orderTotalUseCase = MobileOrderDinePlanCartViewModel.this.useCases.getOrderTotalUseCase();
                this.label = 1;
                obj = orderTotalUseCase.invoke(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            final MobileOrderDinePlanCartViewModel mobileOrderDinePlanCartViewModel = MobileOrderDinePlanCartViewModel.this;
            OrderTotalResponse orderTotalResponse = (OrderTotalResponse) obj;
            if (orderTotalResponse.getSuccess()) {
                mobileOrderDinePlanCartViewModel.eventRecorder.orderTotalSuccess();
                mobileOrderDinePlanCartViewModel.cartEventMutableLiveData.postValue(DinePlanCartEvents.NavigateToOrderSummary.INSTANCE);
            } else {
                mobileOrderDinePlanCartViewModel.eventRecorder.orderTotalFailure(orderTotalResponse.getErrorThrowable());
                MobileOrderErrorBannerBuilder.Builder errorBannerBuilder = orderTotalResponse.getErrorBannerBuilder();
                if (errorBannerBuilder != null) {
                    mobileOrderDinePlanCartViewModel.cartEventMutableLiveData.postValue(new DinePlanCartEvents.ShowErrorBanner(errorBannerBuilder.onRetry(new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.presentation.g
                        public final Object invoke() {
                            return MobileOrderDinePlanCartViewModel.C00231.invokeSuspend$lambda$0$0$0(mobileOrderDinePlanCartViewModel);
                        }
                    }).build()));
                }
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.presentation.MobileOrderDinePlanCartViewModel$fetchProfile$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.presentation.MobileOrderDinePlanCartViewModel$fetchProfile$1", f = "MobileOrderDinePlanCartViewModel.kt", i = {}, l = {212}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C00241 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        C00241(Continuation<? super C00241> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0$0$0(MobileOrderDinePlanCartViewModel mobileOrderDinePlanCartViewModel) {
            mobileOrderDinePlanCartViewModel.retryFetchProfile();
            return Unit.INSTANCE;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MobileOrderDinePlanCartViewModel.this.new C00241(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MobileOrderDinePlanCartViewModel.this.cartEventMutableLiveData.postValue(DinePlanCartEvents.ShowLoader.INSTANCE);
                MobileOrderDinePlanCartFetchProfileUseCase fetchProfileUseCase = MobileOrderDinePlanCartViewModel.this.useCases.getFetchProfileUseCase();
                this.label = 1;
                obj = fetchProfileUseCase.invoke(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            final MobileOrderDinePlanCartViewModel mobileOrderDinePlanCartViewModel = MobileOrderDinePlanCartViewModel.this;
            FetchProfileResponse fetchProfileResponse = (FetchProfileResponse) obj;
            if (fetchProfileResponse.getSuccess()) {
                mobileOrderDinePlanCartViewModel.eventRecorder.fetchProfileSuccess();
                mobileOrderDinePlanCartViewModel.fetchOrderTotal();
            } else {
                mobileOrderDinePlanCartViewModel.eventRecorder.fetchProfileError(fetchProfileResponse.getError());
                if (fetchProfileResponse.getErrorBannerBuilder() != null) {
                    mobileOrderDinePlanCartViewModel.cartEventMutableLiveData.postValue(new DinePlanCartEvents.ShowErrorBanner(fetchProfileResponse.getErrorBannerBuilder().onRetry(new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.presentation.h
                        public final Object invoke() {
                            return MobileOrderDinePlanCartViewModel.C00241.invokeSuspend$lambda$0$0$0(mobileOrderDinePlanCartViewModel);
                        }
                    }).build()));
                }
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.presentation.MobileOrderDinePlanCartViewModel$onReviewOrderButtonClicked$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.presentation.MobileOrderDinePlanCartViewModel$onReviewOrderButtonClicked$1", f = "MobileOrderDinePlanCartViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C00251 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        C00251(Continuation<? super C00251> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MobileOrderDinePlanCartViewModel.this.new C00251(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            MobileOrderDinePlanCartViewModel.this.analytics.trackReviewAndPurchaseAction();
            MobileOrderDinePlanCartViewModel.this.analytics.startTimeTrackingAction();
            Object payload = MobileOrderDinePlanCartViewModel.this.useCases.getInventoryCheckUseCase().invoke(InventoryCheckUseCase.Screen.Cart).getPayload();
            Intrinsics.checkNotNullExpressionValue(payload, "getPayload(...)");
            InventoryCheckWrapper inventoryCheckWrapper = (InventoryCheckWrapper) payload;
            MobileOrderInventoryCheckDialogModel halfStackDialogModel = inventoryCheckWrapper.getHalfStackDialogModel();
            if (halfStackDialogModel != null) {
                MobileOrderDinePlanCartViewModel.this.removeUnavailableProducts(inventoryCheckWrapper.getItemsUnavailable(), halfStackDialogModel);
                MobileOrderDinePlanCartViewModel.this.analytics.trackStateUnavailableItems(halfStackDialogModel);
            } else {
                MobileOrderDinePlanCartViewModel.this.fetchProfile();
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.presentation.MobileOrderDinePlanCartViewModel$optimizeCart$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.presentation.MobileOrderDinePlanCartViewModel$optimizeCart$1", f = "MobileOrderDinePlanCartViewModel.kt", i = {}, l = {71}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C00261 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ MobileOrderInventoryCheckDialogModel $dialogModel;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00261(MobileOrderInventoryCheckDialogModel mobileOrderInventoryCheckDialogModel, Continuation<? super C00261> continuation) {
            super(2, continuation);
            this.$dialogModel = mobileOrderInventoryCheckDialogModel;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0(MobileOrderDinePlanCartViewModel mobileOrderDinePlanCartViewModel) {
            mobileOrderDinePlanCartViewModel.handleErrorBannerRetry();
            return Unit.INSTANCE;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MobileOrderDinePlanCartViewModel.this.new C00261(this.$dialogModel, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                DinePlanApplicabilityUseCase applicabilityUSeCase = MobileOrderDinePlanCartViewModel.this.useCases.getApplicabilityUSeCase();
                this.label = 1;
                obj = applicabilityUSeCase.invoke(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            DinePlanApplicabilityWrapper dinePlanApplicabilityWrapper = (DinePlanApplicabilityWrapper) obj;
            if (dinePlanApplicabilityWrapper.getErrorModel() != null) {
                com.disney.wdpro.commons.livedata.b bVar = MobileOrderDinePlanCartViewModel.this.cartEventMutableLiveData;
                MobileOrderErrorBannerBuilder.Builder builderTitle = new MobileOrderErrorBannerBuilder.Builder().message(dinePlanApplicabilityWrapper.getErrorModel().getMessage()).title(dinePlanApplicabilityWrapper.getErrorModel().getTitle());
                final MobileOrderDinePlanCartViewModel mobileOrderDinePlanCartViewModel = MobileOrderDinePlanCartViewModel.this;
                bVar.postValue(new DinePlanCartEvents.ShowErrorBanner(builderTitle.onRetry(new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.presentation.i
                    public final Object invoke() {
                        return MobileOrderDinePlanCartViewModel.C00261.invokeSuspend$lambda$0(mobileOrderDinePlanCartViewModel);
                    }
                }).build()));
                MobileOrderDinePlanCartViewModel.this.eventRecorder.applicabilityFailure(dinePlanApplicabilityWrapper.isCustomApplicability(), dinePlanApplicabilityWrapper.getThrowable());
            } else {
                MobileOrderDinePlanCartViewModel.this.eventRecorder.applicabilitySuccess(dinePlanApplicabilityWrapper.isCustomApplicability());
            }
            MobileOrderDinePlanCartViewModel.this.cartEventMutableLiveData.postValue(DinePlanCartEvents.HideLoader.INSTANCE);
            MobileOrderDinePlanCartViewModel.buildAndShowCart$default(MobileOrderDinePlanCartViewModel.this, false, this.$dialogModel, 1, null);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public MobileOrderDinePlanCartViewModel(@Named(MobileOrderLocationsRepositoryModule.MO_DISPATCHER_PROVIDER) @NotNull yp.b bVar, @NotNull MobileOrderCopyProvider mobileOrderCopyProvider, @NotNull MobileOrderDinePlanUseCases mobileOrderDinePlanUseCases, @NotNull MobileOrderDinePlanCartEvents mobileOrderDinePlanCartEvents, @NotNull MobileOrderDinePlanCartAnalytics mobileOrderDinePlanCartAnalytics) {
        Intrinsics.checkNotNullParameter(bVar, "dispatcherProvider");
        Intrinsics.checkNotNullParameter(mobileOrderCopyProvider, "copyProvider");
        Intrinsics.checkNotNullParameter(mobileOrderDinePlanUseCases, "useCases");
        Intrinsics.checkNotNullParameter(mobileOrderDinePlanCartEvents, "eventRecorder");
        Intrinsics.checkNotNullParameter(mobileOrderDinePlanCartAnalytics, "analytics");
        this.dispatcherProvider = bVar;
        this.copyProvider = mobileOrderCopyProvider;
        this.useCases = mobileOrderDinePlanUseCases;
        this.eventRecorder = mobileOrderDinePlanCartEvents;
        this.analytics = mobileOrderDinePlanCartAnalytics;
        this.cartEventMutableLiveData = new com.disney.wdpro.commons.livedata.b<>();
    }

    public static /* synthetic */ void buildAndShowCart$default(MobileOrderDinePlanCartViewModel mobileOrderDinePlanCartViewModel, boolean z, MobileOrderInventoryCheckDialogModel mobileOrderInventoryCheckDialogModel, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        if ((i & 2) != 0) {
            mobileOrderInventoryCheckDialogModel = null;
        }
        mobileOrderDinePlanCartViewModel.buildAndShowCart(z, mobileOrderInventoryCheckDialogModel);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fetchOrderTotal() {
        kotlinx.coroutines.i.d(s1.a(this), this.dispatcherProvider.io(), (r0) null, new C00231(null), 2, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fetchProfile() {
        kotlinx.coroutines.i.d(s1.a(this), this.dispatcherProvider.io(), (r0) null, new C00241(null), 2, (Object) null);
    }

    private final void optimizeCart(MobileOrderInventoryCheckDialogModel dialogModel) {
        this.cartEventMutableLiveData.postValue(DinePlanCartEvents.ShowLoader.INSTANCE);
        this.eventRecorder.applicabilityBeginEvent();
        kotlinx.coroutines.i.d(s1.a(this), this.dispatcherProvider.io(), (r0) null, new C00261(dialogModel, null), 2, (Object) null);
    }

    static /* synthetic */ void optimizeCart$default(MobileOrderDinePlanCartViewModel mobileOrderDinePlanCartViewModel, MobileOrderInventoryCheckDialogModel mobileOrderInventoryCheckDialogModel, int i, Object obj) {
        if ((i & 1) != 0) {
            mobileOrderInventoryCheckDialogModel = null;
        }
        mobileOrderDinePlanCartViewModel.optimizeCart(mobileOrderInventoryCheckDialogModel);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void removeUnavailableProducts(List<String> uuids, MobileOrderInventoryCheckDialogModel dialogModel) {
        if (this.useCases.getDeleteProductUseCase().invoke(uuids)) {
            buildAndShowCart$default(this, false, dialogModel, 1, null);
        } else {
            optimizeCart(dialogModel);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void shouldShowAllItemsUnavailableDialog() {
        MobileOrderInventoryCheckDialogModel mobileOrderInventoryCheckDialogModelInvoke = this.useCases.getAllUnavailableUseCase().invoke();
        if (mobileOrderInventoryCheckDialogModelInvoke != null) {
            removeUnavailableProducts(this.useCases.getGetAllCartEntriesIdUseCase().invoke(), mobileOrderInventoryCheckDialogModelInvoke);
        }
    }

    public final void buildAndShowCart(boolean editMode, @Nullable MobileOrderInventoryCheckDialogModel dialogModel) {
        kotlinx.coroutines.i.d(s1.a(this), this.dispatcherProvider.io(), (r0) null, new AnonymousClass1(editMode, dialogModel, null), 2, (Object) null);
    }

    public final void deleteProduct(@NotNull DinePlanCartItemModifyRecyclerModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        DeleteProductResponseWrapper deleteProductResponseWrapperInvoke = this.useCases.getDeleteProductUseCase().invoke(model.getId());
        if (deleteProductResponseWrapperInvoke.getErrorModel() != null) {
            com.disney.wdpro.commons.livedata.b<DinePlanCartEvents> bVar = this.cartEventMutableLiveData;
            MobileOrderErrorBannerBuilder.Builder builder = new MobileOrderErrorBannerBuilder.Builder();
            String title = deleteProductResponseWrapperInvoke.getErrorModel().getTitle();
            String str = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
            if (title == null) {
                title = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
            }
            MobileOrderErrorBannerBuilder.Builder builderMessage = builder.message(title);
            String message = deleteProductResponseWrapperInvoke.getErrorModel().getMessage();
            if (message != null) {
                str = message;
            }
            bVar.setValue(new DinePlanCartEvents.ShowErrorBanner(builderMessage.title(str).build()));
        } else if (deleteProductResponseWrapperInvoke.isCartEmpty()) {
            buildAndShowCart$default(this, false, null, 3, null);
        } else {
            optimizeCart$default(this, null, 1, null);
        }
        this.analytics.trackActionDeleteItem(deleteProductResponseWrapperInvoke.getCartEntry());
    }

    @NotNull
    public final m0<DinePlanCartEvents> getCartEvents() {
        return this.cartEventMutableLiveData;
    }

    public final void handleErrorBannerRetry() {
        optimizeCart$default(this, null, 1, null);
    }

    public final void handleErrorOnInitialization() {
        this.cartEventMutableLiveData.setValue(new DinePlanCartEvents.ShowErrorBanner(new MobileOrderErrorBannerBuilder.Builder().message(this.copyProvider.getCartDDPBannerErrorMessage()).title(this.copyProvider.getCartDDPBannerErrorTitle()).build()));
    }

    public final void init() {
        this.analytics.endTimeTrackingAction();
        this.useCases.getBuildFacilityAndGuestCouponMapUseCase().invoke();
        if (this.useCases.getPendingCartOptimizationUseCase().invoke()) {
            optimizeCart$default(this, null, 1, null);
        } else {
            buildAndShowCart$default(this, false, null, 3, null);
        }
    }

    public final void onChangeDiningPlanClicked(@NotNull String cartEntryId) {
        Intrinsics.checkNotNullParameter(cartEntryId, "cartEntryId");
        this.analytics.trackActionChooseDinePlanOption();
        Object objM105invokeIoAF18A = this.useCases.getGetCartEntryUseCase().m105invokeIoAF18A(cartEntryId);
        if (Result.isSuccess-impl(objM105invokeIoAF18A)) {
            if (Result.isFailure-impl(objM105invokeIoAF18A)) {
                objM105invokeIoAF18A = null;
            }
            CartEntry cartEntry = (CartEntry) objM105invokeIoAF18A;
            if (cartEntry != null) {
                this.cartEventMutableLiveData.setValue(new DinePlanCartEvents.GoToDinePlanOptions(cartEntry, this.useCases.getBuildFacilityAndGuestCouponMapUseCase().getGuestFacilityCouponMap()));
            }
        }
    }

    public /* bridge */ /* synthetic */ void onCreate(@NotNull e0 e0Var) {
        super.onCreate(e0Var);
    }

    public /* bridge */ /* synthetic */ void onDestroy(@NotNull e0 e0Var) {
        super.onDestroy(e0Var);
    }

    public final void onEditProduct(@NotNull DinePlanCartItemModifyRecyclerModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.analytics.trackActionEditItem();
        GetCartEntryUseCase getCartEntryUseCase = this.useCases.getGetCartEntryUseCase();
        String id = model.getId();
        Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
        Object objM105invokeIoAF18A = getCartEntryUseCase.m105invokeIoAF18A(id);
        if (Result.isSuccess-impl(objM105invokeIoAF18A)) {
            if (Result.isFailure-impl(objM105invokeIoAF18A)) {
                objM105invokeIoAF18A = null;
            }
            CartEntry cartEntry = (CartEntry) objM105invokeIoAF18A;
            if (cartEntry != null) {
                this.cartEventMutableLiveData.setValue(new DinePlanCartEvents.GoToEditProduct(cartEntry));
            }
        }
    }

    public final void onModifyButtonClicked() {
        this.cartEventMutableLiveData.postValue(DinePlanCartEvents.ShowLoader.INSTANCE);
        buildAndShowCart$default(this, false, null, 3, null);
    }

    public /* bridge */ /* synthetic */ void onPause(@NotNull e0 e0Var) {
        super.onPause(e0Var);
    }

    public /* bridge */ /* synthetic */ void onResume(@NotNull e0 e0Var) {
        super.onResume(e0Var);
    }

    public final void onReviewOrderButtonClicked() {
        kotlinx.coroutines.i.d(s1.a(this), this.dispatcherProvider.io(), (r0) null, new C00251(null), 2, (Object) null);
    }

    public /* bridge */ /* synthetic */ void onStart(@NotNull e0 e0Var) {
        super.onStart(e0Var);
    }

    public /* bridge */ /* synthetic */ void onStop(@NotNull e0 e0Var) {
        super.onStop(e0Var);
    }

    public final void onUpsellItemClicked(@Nullable MenuProduct product) {
        if (product != null) {
            this.analytics.trackActionCartUpsellTap(product);
            this.cartEventMutableLiveData.setValue(new DinePlanCartEvents.GoToUpsellProductScreen(new MenuProductWrapper.Builder(product).upsellProduct(true).build()));
        }
    }

    public final void recordInventoryCheckHalfStackEvent(@NotNull String action) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.eventRecorder.inventorCheckHalfStack(action);
    }

    public final void retryFetchProfile() {
        fetchProfile();
    }

    public final boolean shouldRunCartOptimizationOnResume() {
        return this.useCases.getPendingCartOptimizationUseCase().isPendingCartOptimization();
    }

    public final void trackActionViewMenu() {
        this.analytics.trackActionViewMenu();
    }

    public final void trackAnalyticsInventoryCheckDialogDismissed(@NotNull MobileOrderInventoryCheckDialogModel model, boolean isDismissedBySwipe) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.analytics.trackAnalyticsInventoryCheckDialogDismissed(model, isDismissedBySwipe);
    }
}
