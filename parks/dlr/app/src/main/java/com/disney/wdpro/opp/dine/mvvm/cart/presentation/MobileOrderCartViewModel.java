package com.disney.wdpro.opp.dine.mvvm.cart.presentation;

import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.e0;
import androidx.lifecycle.m0;
import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import com.disney.wdpro.opp.dine.analytics.CartScreenAnalyticsManager;
import com.disney.wdpro.opp.dine.common.data.copy.MobileOrderCopyProvider;
import com.disney.wdpro.opp.dine.data.services.order.model.CartEntry;
import com.disney.wdpro.opp.dine.data.services.order.model.MenuProduct;
import com.disney.wdpro.opp.dine.monitoring.cart.MobileOrderCartEventRecorder;
import com.disney.wdpro.opp.dine.mvvm.cart.domain.entity.CartDataWrapper;
import com.disney.wdpro.opp.dine.mvvm.cart.domain.use_case.AnalyticsDataUseCase;
import com.disney.wdpro.opp.dine.mvvm.cart.domain.use_case.BuildProductListUseCase;
import com.disney.wdpro.opp.dine.mvvm.cart.domain.use_case.CartAnalyticsExtensionKt;
import com.disney.wdpro.opp.dine.mvvm.cart.domain.use_case.CartItemsSorterUseCase;
import com.disney.wdpro.opp.dine.mvvm.cart.domain.use_case.CloneOrAddProductResult;
import com.disney.wdpro.opp.dine.mvvm.cart.domain.use_case.GetCartUpsellUseCase;
import com.disney.wdpro.opp.dine.mvvm.cart.domain.use_case.MobileOrderCartFetchProfileUseCase;
import com.disney.wdpro.opp.dine.mvvm.cart.domain.use_case.MobileOrderCartOrderTotalUseCase;
import com.disney.wdpro.opp.dine.mvvm.cart.domain.use_case.MobileOrderCartUseCases;
import com.disney.wdpro.opp.dine.mvvm.cart.domain.use_case.RemoveProductFromCartUseCase;
import com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.MobileOrderCartEmptyCopy;
import com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.MobileOrderCartFooterModel;
import com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.MobileOrderCartItemModel;
import com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.MobileOrderCartUpSellModel;
import com.disney.wdpro.opp.dine.mvvm.cart_shared.domain.use_case.entity.FetchProfileResponse;
import com.disney.wdpro.opp.dine.mvvm.cart_shared.domain.use_case.entity.OrderTotalResponse;
import com.disney.wdpro.opp.dine.mvvm.commons.use_case.BaseBuildFacilityHeaderUseCase;
import com.disney.wdpro.opp.dine.mvvm.core.di.MobileOrderLocationsRepositoryModule;
import com.disney.wdpro.opp.dine.mvvm.core.error.MobileOrderErrorBannerBuilder;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.inventory_check.domain.use_case.InventoryCheckUseCase;
import com.disney.wdpro.opp.dine.mvvm.inventory_check.domain.use_case.entity.InventoryCheckWrapper;
import com.disney.wdpro.opp.dine.mvvm.inventory_check.monitoring.MobileOrderInventoryCheckEventRecorder;
import com.disney.wdpro.opp.dine.mvvm.inventory_check.presentation.components.MobileOrderInventoryCheckDialogModel;
import com.disney.wdpro.opp.dine.service.model.OppVnInitErrorType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import zm0.d0;
import zm0.s0;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000Ô\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0004\u008e\u0001\u008f\u0001B3\b\u0007\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0018\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0013H\u0082@¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0010H\u0082@¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0019\u0010\u0012J\u0010\u0010\u001a\u001a\u00020\u0010H\u0082@¢\u0006\u0004\b\u001a\u0010\u0018J\u000f\u0010\u001b\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001b\u0010\u0012J\u000f\u0010\u001c\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001c\u0010\u0012J\u000f\u0010\u001d\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001d\u0010\u0012J\u000f\u0010\u001e\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001e\u0010\u0012J\u0019\u0010!\u001a\u00020\u00102\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0002¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u0010H\u0002¢\u0006\u0004\b#\u0010\u0012J\u0017\u0010&\u001a\u00020\u00102\u0006\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\u0010H\u0002¢\u0006\u0004\b(\u0010\u0012J\u000f\u0010)\u001a\u00020\u0010H\u0002¢\u0006\u0004\b)\u0010\u0012J\u0017\u0010,\u001a\u00020\u00102\u0006\u0010+\u001a\u00020*H\u0002¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\u0010H\u0002¢\u0006\u0004\b.\u0010\u0012J\u000f\u0010/\u001a\u00020\u0010H\u0002¢\u0006\u0004\b/\u0010\u0012J\u000f\u00100\u001a\u00020\u0010H\u0002¢\u0006\u0004\b0\u0010\u0012J)\u00105\u001a\u00020\u00102\u0006\u00102\u001a\u0002012\u0006\u00104\u001a\u0002032\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0002¢\u0006\u0004\b5\u00106J\u0017\u00108\u001a\u00020\u00102\u0006\u00107\u001a\u00020\u0013H\u0002¢\u0006\u0004\b8\u00109J\u000f\u0010:\u001a\u00020\u0010H\u0002¢\u0006\u0004\b:\u0010\u0012J\u000f\u00108\u001a\u00020\u0010H\u0002¢\u0006\u0004\b8\u0010\u0012J\u0017\u0010=\u001a\u00020\u00102\u0006\u0010<\u001a\u00020;H\u0002¢\u0006\u0004\b=\u0010>J\u0017\u0010@\u001a\u00020\u00102\u0006\u0010?\u001a\u00020;H\u0002¢\u0006\u0004\b@\u0010>J\u000f\u0010A\u001a\u00020\u0010H\u0002¢\u0006\u0004\bA\u0010\u0012J\u000f\u0010B\u001a\u00020\u0010H\u0002¢\u0006\u0004\bB\u0010\u0012J\u000f\u0010C\u001a\u00020\u0010H\u0002¢\u0006\u0004\bC\u0010\u0012J\u000f\u0010D\u001a\u00020\u0010H\u0002¢\u0006\u0004\bD\u0010\u0012J\u000f\u0010E\u001a\u00020\u0010H\u0002¢\u0006\u0004\bE\u0010\u0012J\u000f\u0010F\u001a\u00020\u0010H\u0002¢\u0006\u0004\bF\u0010\u0012J\u000f\u0010G\u001a\u00020\u0010H\u0002¢\u0006\u0004\bG\u0010\u0012J\u0017\u0010J\u001a\u00020\u00102\u0006\u0010I\u001a\u00020HH\u0002¢\u0006\u0004\bJ\u0010KJ\u000f\u0010L\u001a\u00020\u0010H\u0002¢\u0006\u0004\bL\u0010\u0012J\u000f\u0010M\u001a\u00020\u0010H\u0002¢\u0006\u0004\bM\u0010\u0012J\u0017\u0010P\u001a\u00020\u00102\u0006\u0010O\u001a\u00020NH\u0016¢\u0006\u0004\bP\u0010QJ\r\u0010R\u001a\u00020\u0010¢\u0006\u0004\bR\u0010\u0012J\u0017\u0010T\u001a\u00020\u00102\u0006\u0010S\u001a\u000201H\u0007¢\u0006\u0004\bT\u0010UJ\u0017\u0010V\u001a\u00020\u00102\u0006\u00102\u001a\u000201H\u0007¢\u0006\u0004\bV\u0010UJ%\u0010[\u001a\u00020\u00102\u0006\u0010X\u001a\u00020W2\f\u0010Z\u001a\b\u0012\u0004\u0012\u0002030YH\u0007¢\u0006\u0004\b[\u0010\\J\u0019\u0010_\u001a\u00020\u00102\b\u0010^\u001a\u0004\u0018\u00010]H\u0016¢\u0006\u0004\b_\u0010`J\u000f\u0010a\u001a\u00020\u0010H\u0016¢\u0006\u0004\ba\u0010\u0012J\u0019\u0010b\u001a\u00020\u00102\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0016¢\u0006\u0004\bb\u0010\"J\u0019\u0010c\u001a\u00020\u00102\b\u0010^\u001a\u0004\u0018\u00010]H\u0016¢\u0006\u0004\bc\u0010`J\r\u0010d\u001a\u00020\u0010¢\u0006\u0004\bd\u0010\u0012J\r\u0010e\u001a\u00020\u0010¢\u0006\u0004\be\u0010\u0012J\r\u0010f\u001a\u00020\u0010¢\u0006\u0004\bf\u0010\u0012J!\u0010i\u001a\u00020\u00102\n\b\u0002\u0010g\u001a\u0004\u0018\u00010\u00132\u0006\u0010S\u001a\u00020h¢\u0006\u0004\bi\u0010jJ\u0015\u0010l\u001a\u00020\u00102\u0006\u0010I\u001a\u00020k¢\u0006\u0004\bl\u0010mJ\r\u0010n\u001a\u00020\u0010¢\u0006\u0004\bn\u0010\u0012J\r\u0010o\u001a\u00020\u0010¢\u0006\u0004\bo\u0010\u0012J\r\u0010p\u001a\u00020\u0010¢\u0006\u0004\bp\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010qR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010rR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010sR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010tR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010uR\u0016\u0010v\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bv\u0010wR\u0018\u0010x\u001a\u0004\u0018\u0001038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bx\u0010yR\u001a\u0010|\u001a\b\u0012\u0004\u0012\u00020{0z8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b|\u0010}R \u0010\u007f\u001a\b\u0012\u0004\u0012\u00020{0~8\u0006¢\u0006\u000f\n\u0005\b\u007f\u0010\u0080\u0001\u001a\u0006\b\u0081\u0001\u0010\u0082\u0001R\u001f\u0010\u0085\u0001\u001a\n\u0012\u0005\u0012\u00030\u0084\u00010\u0083\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0085\u0001\u0010\u0086\u0001R\u0018\u0010\u0088\u0001\u001a\u00030\u0087\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0088\u0001\u0010\u0089\u0001R\u001c\u0010\u008d\u0001\u001a\n\u0012\u0005\u0012\u00030\u0084\u00010\u008a\u00018F¢\u0006\b\u001a\u0006\b\u008b\u0001\u0010\u008c\u0001¨\u0006\u0090\u0001"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/cart/presentation/MobileOrderCartViewModel;", "Landroidx/lifecycle/r1;", "Landroidx/lifecycle/DefaultLifecycleObserver;", "Lcom/disney/wdpro/opp/dine/mvvm/cart/domain/use_case/GetCartUpsellUseCase$Listener;", "Lyp/b;", "dispatcherProvider", "Lcom/disney/wdpro/opp/dine/mvvm/cart/domain/use_case/MobileOrderCartUseCases;", "useCases", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopyProvider;", "copyProvider", "Lcom/disney/wdpro/opp/dine/monitoring/cart/MobileOrderCartEventRecorder;", "eventRecorder", "Lcom/disney/wdpro/opp/dine/analytics/CartScreenAnalyticsManager;", "cartScreenAnalyticsManager", "<init>", "(Lyp/b;Lcom/disney/wdpro/opp/dine/mvvm/cart/domain/use_case/MobileOrderCartUseCases;Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopyProvider;Lcom/disney/wdpro/opp/dine/monitoring/cart/MobileOrderCartEventRecorder;Lcom/disney/wdpro/opp/dine/analytics/CartScreenAnalyticsManager;)V", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "refreshCartIfNeeded", "()V", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "emptyCart", "getCartUpsell", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchProfile", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "retryFetchProfile", "calculateOrderTotal", "retryCalculateOrderTotal", "displayLoader", "hideLoader", "reloadProductList", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "error", "recordUpsellFailure", "(Ljava/lang/Throwable;)V", "recordUpsellSuccess", "Lcom/disney/wdpro/opp/dine/mvvm/cart_shared/domain/use_case/entity/FetchProfileResponse;", "profileResult", "recordFetchProfileFailure", "(Lcom/disney/wdpro/opp/dine/mvvm/cart_shared/domain/use_case/entity/FetchProfileResponse;)V", "recordFetchProfileSuccess", "recordFetchProfileBegin", "Lcom/disney/wdpro/opp/dine/mvvm/cart_shared/domain/use_case/entity/OrderTotalResponse;", "orderTotalResult", "recordOrderTotalFailure", "(Lcom/disney/wdpro/opp/dine/mvvm/cart_shared/domain/use_case/entity/OrderTotalResponse;)V", "recordOrderTotalSuccess", "recordOrderTotalBegin", "recordCloneAndAddProductCartSuccess", "Lcom/disney/wdpro/opp/dine/mvvm/cart/presentation/components/MobileOrderCartItemModel;", "cartItemModel", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "errorDescription", "recordCloneAndAddProductCartFailure", "(Lcom/disney/wdpro/opp/dine/mvvm/cart/presentation/components/MobileOrderCartItemModel;Ljava/lang/String;Ljava/lang/Throwable;)V", "isCartEmpty", "trackStateCart", "(Z)V", "trackStateEmptyCart", "Lcom/disney/wdpro/opp/dine/data/services/order/model/MenuProduct;", "menuProduct", "trackActionCartUpsell", "(Lcom/disney/wdpro/opp/dine/data/services/order/model/MenuProduct;)V", "product", "trackCartUpsellTap", "trackReviewAndPurchase", "trackStartTimeAction", "trackActionEditItem", "trackAddMoreItems", "trackStepCounterAdd", "trackStepCounterRemove", "trackStepCounterDelete", "Lkp/e;", "action", "trackModifyAction", "(Lkp/e;)V", "trackSwipeRemove", "trackStateCartModify", "Landroidx/lifecycle/e0;", "owner", "onResume", "(Landroidx/lifecycle/e0;)V", "initCart", "model", "removeItem", "(Lcom/disney/wdpro/opp/dine/mvvm/cart/presentation/components/MobileOrderCartItemModel;)V", "modifyCartItem", "Lcom/disney/wdpro/opp/dine/data/services/order/model/CartEntry;", "cartEntry", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "uuids", "navigateToModifyCart", "(Lcom/disney/wdpro/opp/dine/data/services/order/model/CartEntry;Ljava/util/List;)V", "Lcom/disney/wdpro/opp/dine/mvvm/cart/presentation/components/MobileOrderCartUpSellModel;", "upsell", "onUpsellSuccess", "(Lcom/disney/wdpro/opp/dine/mvvm/cart/presentation/components/MobileOrderCartUpSellModel;)V", "onGifFetchedSuccess", "onUpsellError", "onUpsellGifAnimationEnd", "onUpsellClicked", "onAddMoreItemsClicked", "onReviewOrderSummaryClicked", "isSwipeDismiss", "Lcom/disney/wdpro/opp/dine/mvvm/inventory_check/presentation/components/MobileOrderInventoryCheckDialogModel;", "onHalfStackDismissed", "(Ljava/lang/Boolean;Lcom/disney/wdpro/opp/dine/mvvm/inventory_check/presentation/components/MobileOrderInventoryCheckDialogModel;)V", "Lcom/disney/wdpro/opp/dine/mvvm/inventory_check/monitoring/MobileOrderInventoryCheckEventRecorder$InventoryCheckHalfStackAction;", "onHalfStackActionEvent", "(Lcom/disney/wdpro/opp/dine/mvvm/inventory_check/monitoring/MobileOrderInventoryCheckEventRecorder$InventoryCheckHalfStackAction;)V", "recordLoginSuccess", "recordLoginFailure", "trackEndTimeAction", "Lyp/b;", "Lcom/disney/wdpro/opp/dine/mvvm/cart/domain/use_case/MobileOrderCartUseCases;", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopyProvider;", "Lcom/disney/wdpro/opp/dine/monitoring/cart/MobileOrderCartEventRecorder;", "Lcom/disney/wdpro/opp/dine/analytics/CartScreenAnalyticsManager;", "needToRefreshCart", "Z", "upsellProductId", "Ljava/lang/String;", "Lzm0/d0;", "Lcom/disney/wdpro/opp/dine/mvvm/cart/presentation/MobileOrderCartViewModel$MobileOrderCartState;", "_cartScreenState", "Lzm0/d0;", "Lkotlinx/coroutines/flow/StateFlow;", "cartScreenState", "Lkotlinx/coroutines/flow/StateFlow;", "getCartScreenState", "()Lkotlinx/coroutines/flow/StateFlow;", "Lcom/disney/wdpro/commons/livedata/b;", "Lcom/disney/wdpro/opp/dine/mvvm/cart/presentation/MobileOrderCartViewModel$MobileOrderCartEvent;", "cartEventMutableLiveData", "Lcom/disney/wdpro/commons/livedata/b;", "Lcom/disney/wdpro/opp/dine/mvvm/cart/domain/use_case/AnalyticsDataUseCase;", "analyticsDataUseCase", "Lcom/disney/wdpro/opp/dine/mvvm/cart/domain/use_case/AnalyticsDataUseCase;", "Landroidx/lifecycle/m0;", "getCartEvents", "()Landroidx/lifecycle/m0;", "cartEvents", "MobileOrderCartEvent", "MobileOrderCartState", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMobileOrderCartViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MobileOrderCartViewModel.kt\ncom/disney/wdpro/opp/dine/mvvm/cart/presentation/MobileOrderCartViewModel\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,600:1\n230#2,5:601\n230#2,5:607\n230#2,5:612\n230#2,5:617\n230#2,5:622\n230#2,5:627\n1#3:606\n*S KotlinDebug\n*F\n+ 1 MobileOrderCartViewModel.kt\ncom/disney/wdpro/opp/dine/mvvm/cart/presentation/MobileOrderCartViewModel\n*L\n223#1:601,5\n244#1:607,5\n253#1:612,5\n357#1:617,5\n363#1:622,5\n391#1:627,5\n*E\n"})
public final class MobileOrderCartViewModel extends r1 implements DefaultLifecycleObserver, GetCartUpsellUseCase.Listener {
    public static final int $stable = 8;

    @NotNull
    private final d0<MobileOrderCartState> _cartScreenState;

    @NotNull
    private final AnalyticsDataUseCase analyticsDataUseCase;

    @NotNull
    private final com.disney.wdpro.commons.livedata.b<MobileOrderCartEvent> cartEventMutableLiveData;

    @NotNull
    private final CartScreenAnalyticsManager cartScreenAnalyticsManager;

    @NotNull
    private final StateFlow<MobileOrderCartState> cartScreenState;

    @NotNull
    private final MobileOrderCopyProvider copyProvider;

    @NotNull
    private final yp.b dispatcherProvider;

    @NotNull
    private final MobileOrderCartEventRecorder eventRecorder;
    private boolean needToRefreshCart;

    @Nullable
    private String upsellProductId;

    @NotNull
    private final MobileOrderCartUseCases useCases;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0005\t\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/cart/presentation/MobileOrderCartViewModel$MobileOrderCartEvent;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "()V", "OnUpsellClicked", "RequestLogin", "NavigateToOrderSummary", "NavigateToEditCart", "DisplayErrorBanner", "Lcom/disney/wdpro/opp/dine/mvvm/cart/presentation/MobileOrderCartViewModel$MobileOrderCartEvent$DisplayErrorBanner;", "Lcom/disney/wdpro/opp/dine/mvvm/cart/presentation/MobileOrderCartViewModel$MobileOrderCartEvent$NavigateToEditCart;", "Lcom/disney/wdpro/opp/dine/mvvm/cart/presentation/MobileOrderCartViewModel$MobileOrderCartEvent$NavigateToOrderSummary;", "Lcom/disney/wdpro/opp/dine/mvvm/cart/presentation/MobileOrderCartViewModel$MobileOrderCartEvent$OnUpsellClicked;", "Lcom/disney/wdpro/opp/dine/mvvm/cart/presentation/MobileOrderCartViewModel$MobileOrderCartEvent$RequestLogin;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class MobileOrderCartEvent {
        public static final int $stable = 0;

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/cart/presentation/MobileOrderCartViewModel$MobileOrderCartEvent$DisplayErrorBanner;", "Lcom/disney/wdpro/opp/dine/mvvm/cart/presentation/MobileOrderCartViewModel$MobileOrderCartEvent;", "errorBanner", "Lcom/disney/wdpro/opp/dine/mvvm/core/error/MobileOrderErrorBannerBuilder;", "<init>", "(Lcom/disney/wdpro/opp/dine/mvvm/core/error/MobileOrderErrorBannerBuilder;)V", "getErrorBanner", "()Lcom/disney/wdpro/opp/dine/mvvm/core/error/MobileOrderErrorBannerBuilder;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class DisplayErrorBanner extends MobileOrderCartEvent {
            public static final int $stable = 0;

            @NotNull
            private final MobileOrderErrorBannerBuilder errorBanner;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public DisplayErrorBanner(@NotNull MobileOrderErrorBannerBuilder mobileOrderErrorBannerBuilder) {
                super(null);
                Intrinsics.checkNotNullParameter(mobileOrderErrorBannerBuilder, "errorBanner");
                this.errorBanner = mobileOrderErrorBannerBuilder;
            }

            @NotNull
            public final MobileOrderErrorBannerBuilder getErrorBanner() {
                return this.errorBanner;
            }
        }

        @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/cart/presentation/MobileOrderCartViewModel$MobileOrderCartEvent$NavigateToEditCart;", "Lcom/disney/wdpro/opp/dine/mvvm/cart/presentation/MobileOrderCartViewModel$MobileOrderCartEvent;", "cartEntry", "Lcom/disney/wdpro/opp/dine/data/services/order/model/CartEntry;", "uuids", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "(Lcom/disney/wdpro/opp/dine/data/services/order/model/CartEntry;Ljava/util/List;)V", "getCartEntry", "()Lcom/disney/wdpro/opp/dine/data/services/order/model/CartEntry;", "getUuids", "()Ljava/util/List;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class NavigateToEditCart extends MobileOrderCartEvent {
            public static final int $stable = 8;

            @NotNull
            private final CartEntry cartEntry;

            @NotNull
            private final List<String> uuids;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public NavigateToEditCart(@NotNull CartEntry cartEntry, @NotNull List<String> list) {
                super(null);
                Intrinsics.checkNotNullParameter(cartEntry, "cartEntry");
                Intrinsics.checkNotNullParameter(list, "uuids");
                this.cartEntry = cartEntry;
                this.uuids = list;
            }

            @NotNull
            public final CartEntry getCartEntry() {
                return this.cartEntry;
            }

            @NotNull
            public final List<String> getUuids() {
                return this.uuids;
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/cart/presentation/MobileOrderCartViewModel$MobileOrderCartEvent$NavigateToOrderSummary;", "Lcom/disney/wdpro/opp/dine/mvvm/cart/presentation/MobileOrderCartViewModel$MobileOrderCartEvent;", "<init>", "()V", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class NavigateToOrderSummary extends MobileOrderCartEvent {
            public static final int $stable = 0;

            @NotNull
            public static final NavigateToOrderSummary INSTANCE = new NavigateToOrderSummary();

            private NavigateToOrderSummary() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/cart/presentation/MobileOrderCartViewModel$MobileOrderCartEvent$OnUpsellClicked;", "Lcom/disney/wdpro/opp/dine/mvvm/cart/presentation/MobileOrderCartViewModel$MobileOrderCartEvent;", "product", "Lcom/disney/wdpro/opp/dine/data/services/order/model/MenuProduct;", "<init>", "(Lcom/disney/wdpro/opp/dine/data/services/order/model/MenuProduct;)V", "getProduct", "()Lcom/disney/wdpro/opp/dine/data/services/order/model/MenuProduct;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class OnUpsellClicked extends MobileOrderCartEvent {
            public static final int $stable = 8;

            @NotNull
            private final MenuProduct product;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public OnUpsellClicked(@NotNull MenuProduct menuProduct) {
                super(null);
                Intrinsics.checkNotNullParameter(menuProduct, "product");
                this.product = menuProduct;
            }

            @NotNull
            public final MenuProduct getProduct() {
                return this.product;
            }
        }

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/cart/presentation/MobileOrderCartViewModel$MobileOrderCartEvent$RequestLogin;", "Lcom/disney/wdpro/opp/dine/mvvm/cart/presentation/MobileOrderCartViewModel$MobileOrderCartEvent;", "site", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "(Ljava/lang/String;)V", "getSite", "()Ljava/lang/String;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class RequestLogin extends MobileOrderCartEvent {
            public static final int $stable = 0;

            @NotNull
            private final String site;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public RequestLogin(@NotNull String str) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "site");
                this.site = str;
            }

            @NotNull
            public final String getSite() {
                return this.site;
            }
        }

        public /* synthetic */ MobileOrderCartEvent(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private MobileOrderCartEvent() {
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.opp.dine.mvvm.cart.presentation.MobileOrderCartViewModel$calculateOrderTotal$1, reason: invalid class name */
    @Metadata(k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.opp.dine.mvvm.cart.presentation.MobileOrderCartViewModel", f = "MobileOrderCartViewModel.kt", i = {}, l = {334}, m = "calculateOrderTotal", n = {}, s = {}, v = 1)
    static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MobileOrderCartViewModel.this.calculateOrderTotal(this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.opp.dine.mvvm.cart.presentation.MobileOrderCartViewModel$fetchProfile$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.opp.dine.mvvm.cart.presentation.MobileOrderCartViewModel", f = "MobileOrderCartViewModel.kt", i = {1}, l = {309, 312}, m = "fetchProfile", n = {"profileResult"}, s = {"L$0"}, v = 1)
    static final class C00091 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C00091(Continuation<? super C00091> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MobileOrderCartViewModel.this.fetchProfile(this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.opp.dine.mvvm.cart.presentation.MobileOrderCartViewModel$initCart$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.opp.dine.mvvm.cart.presentation.MobileOrderCartViewModel$initCart$1", f = "MobileOrderCartViewModel.kt", i = {0, 0, 2, 2}, l = {94, 108, 111}, m = "invokeSuspend", n = {"dialogModel", "$i$a$-let-MobileOrderCartViewModel$initCart$1$2", "cartData", "locationBanner"}, s = {"L$1", "I$0", "L$0", "L$1"}, v = 1)
    @SourceDebugExtension({"SMAP\nMobileOrderCartViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MobileOrderCartViewModel.kt\ncom/disney/wdpro/opp/dine/mvvm/cart/presentation/MobileOrderCartViewModel$initCart$1\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,600:1\n230#2,5:601\n230#2,5:612\n230#2,3:617\n233#2,2:621\n1374#3:606\n1460#3,5:607\n1#4:620\n*S KotlinDebug\n*F\n+ 1 MobileOrderCartViewModel.kt\ncom/disney/wdpro/opp/dine/mvvm/cart/presentation/MobileOrderCartViewModel$initCart$1\n*L\n87#1:601,5\n96#1:612,5\n112#1:617,3\n112#1:621,2\n95#1:606\n95#1:607,5\n*E\n"})
    static final class C00101 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int I$0;
        Object L$0;
        Object L$1;
        int label;

        C00101(Continuation<? super C00101> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$2$1(MobileOrderCartViewModel mobileOrderCartViewModel, MobileOrderCartItemModel mobileOrderCartItemModel, int i) {
            if (i > mobileOrderCartItemModel.getQuantity()) {
                CloneOrAddProductResult cloneOrAddProductResultInvoke = mobileOrderCartViewModel.useCases.getCloneAndAddProductToCartUseCase().invoke((String) CollectionsKt.last(mobileOrderCartItemModel.getUuids()));
                mobileOrderCartViewModel.trackStepCounterAdd();
                if (cloneOrAddProductResultInvoke.getSuccess()) {
                    mobileOrderCartViewModel.recordCloneAndAddProductCartSuccess();
                } else {
                    mobileOrderCartViewModel.recordCloneAndAddProductCartFailure(mobileOrderCartItemModel, cloneOrAddProductResultInvoke.getErrorMessage(), cloneOrAddProductResultInvoke.getError());
                    if (cloneOrAddProductResultInvoke.getBlockIncreaseStepper()) {
                        mobileOrderCartViewModel.useCases.getBuildCartItemsUseCase().blockIncreaseStepperForProduct((String) CollectionsKt.last(mobileOrderCartItemModel.getUuids()));
                    }
                    mobileOrderCartViewModel.cartEventMutableLiveData.setValue(new MobileOrderCartEvent.DisplayErrorBanner(new MobileOrderErrorBannerBuilder.Builder().message(cloneOrAddProductResultInvoke.getErrorMessage()).title(cloneOrAddProductResultInvoke.getErrorTitle()).build()));
                }
                mobileOrderCartViewModel.reloadProductList();
            } else {
                CartItemsSorterUseCase.removeItems$default(mobileOrderCartViewModel.useCases.getCartItemsSorterUseCase(), null, (String) CollectionsKt.last(mobileOrderCartItemModel.getUuids()), 1, null);
                boolean zInvoke = mobileOrderCartViewModel.useCases.getRemoveProductFromCartUseCase().invoke(CollectionsKt.listOf(CollectionsKt.last(mobileOrderCartItemModel.getUuids())));
                mobileOrderCartViewModel.trackStepCounterRemove();
                if (!zInvoke) {
                    mobileOrderCartViewModel.cartEventMutableLiveData.setValue(new MobileOrderCartEvent.DisplayErrorBanner(new MobileOrderErrorBannerBuilder.Builder().message(mobileOrderCartViewModel.copyProvider.getCartDDPBannerErrorMessage()).title(mobileOrderCartViewModel.copyProvider.getCartDDPBannerErrorTitle()).build()));
                }
                if (i == 0) {
                    mobileOrderCartViewModel.trackStepCounterDelete();
                }
                mobileOrderCartViewModel.useCases.getBuildCartItemsUseCase().cleanIncreaseStepperBlockList();
                mobileOrderCartViewModel.reloadProductList();
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$2$2(MobileOrderCartViewModel mobileOrderCartViewModel, MobileOrderCartItemModel mobileOrderCartItemModel) {
            mobileOrderCartViewModel.useCases.getBuildCartItemsUseCase().cleanIncreaseStepperBlockList();
            mobileOrderCartViewModel.trackSwipeRemove();
            mobileOrderCartViewModel.removeItem(mobileOrderCartItemModel);
            CartItemsSorterUseCase.removeItems$default(mobileOrderCartViewModel.useCases.getCartItemsSorterUseCase(), mobileOrderCartItemModel.getUuids(), null, 2, null);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$2$3(MobileOrderCartViewModel mobileOrderCartViewModel, MobileOrderCartItemModel mobileOrderCartItemModel, kp.e eVar) {
            mobileOrderCartViewModel.modifyCartItem(mobileOrderCartItemModel);
            mobileOrderCartViewModel.trackModifyAction(eVar);
            return Unit.INSTANCE;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MobileOrderCartViewModel.this.new C00101(continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX WARN: Code duplicated, block: B:34:0x015a A[PHI: r2
  0x015a: PHI (r2v20 java.lang.Object) = (r2v10 java.lang.Object), (r2v27 java.lang.Object) binds: [B:32:0x0157, B:11:0x002c] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:37:0x018f  */
        /* JADX WARN: Code duplicated, block: B:42:0x01c6 A[LOOP:1: B:40:0x01c0->B:42:0x01c6, LOOP_END] */
        /* JADX WARN: Code restructure failed: missing block: B:20:0x0099, code lost:
        
            if (r9 == r1) goto L36;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            Object value;
            MobileOrderInventoryCheckDialogModel mobileOrderInventoryCheckDialogModelInvoke;
            MobileOrderCartViewModel mobileOrderCartViewModel;
            Object productList;
            Object productList2;
            Object value2;
            CartDataWrapper cartDataWrapper;
            com.disney.wdpro.fnb.commons.compose.ui.components.location.n locationBanner$default;
            MobileOrderCartViewModel mobileOrderCartViewModel2;
            boolean zIsEmpty;
            com.disney.wdpro.fnb.commons.compose.ui.components.location.n nVar;
            CartDataWrapper cartDataWrapper2;
            d0 d0Var;
            final MobileOrderCartViewModel mobileOrderCartViewModel3;
            Object value3;
            MobileOrderCartState mobileOrderCartState;
            List<MobileOrderCartItemModel> listSortItems;
            MobileOrderCopyProvider mobileOrderCopyProvider;
            Iterator<T> it;
            int quantity;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    mobileOrderInventoryCheckDialogModelInvoke = (MobileOrderInventoryCheckDialogModel) this.L$1;
                    mobileOrderCartViewModel = (MobileOrderCartViewModel) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    productList = obj;
                } else {
                    if (i == 2) {
                        ResultKt.throwOnFailure(obj);
                        productList2 = obj;
                        cartDataWrapper = (CartDataWrapper) productList2;
                        locationBanner$default = BaseBuildFacilityHeaderUseCase.getLocationBanner$default(MobileOrderCartViewModel.this.useCases.getBuildFacilityHeaderUseCase(), false, 1, null);
                        MobileOrderCartViewModel.this.trackStateCart(cartDataWrapper.getItems().isEmpty());
                        mobileOrderCartViewModel2 = MobileOrderCartViewModel.this;
                        zIsEmpty = cartDataWrapper.getItems().isEmpty();
                        this.L$0 = cartDataWrapper;
                        this.L$1 = locationBanner$default;
                        this.label = 3;
                        if (mobileOrderCartViewModel2.getCartUpsell(zIsEmpty, this) != coroutine_suspended) {
                            nVar = locationBanner$default;
                        }
                        return coroutine_suspended;
                    }
                    if (i != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    com.disney.wdpro.fnb.commons.compose.ui.components.location.n nVar2 = (com.disney.wdpro.fnb.commons.compose.ui.components.location.n) this.L$1;
                    cartDataWrapper = (CartDataWrapper) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    nVar = nVar2;
                }
                cartDataWrapper2 = cartDataWrapper;
                d0Var = MobileOrderCartViewModel.this._cartScreenState;
                mobileOrderCartViewModel3 = MobileOrderCartViewModel.this;
                do {
                    value3 = d0Var.getValue();
                    mobileOrderCartState = (MobileOrderCartState) value3;
                    listSortItems = mobileOrderCartViewModel3.useCases.getCartItemsSorterUseCase().sortItems(cartDataWrapper2.getItems());
                    mobileOrderCopyProvider = mobileOrderCartViewModel3.copyProvider;
                    it = cartDataWrapper2.getItems().iterator();
                    quantity = 0;
                    while (it.hasNext()) {
                        quantity += ((MobileOrderCartItemModel) it.next()).getQuantity();
                    }
                } while (!d0Var.b(value3, MobileOrderCartState.copy$default(mobileOrderCartState, false, listSortItems, new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.s
                    public final Object invoke(Object obj2, Object obj3) {
                        return MobileOrderCartViewModel.C00101.invokeSuspend$lambda$2$1(mobileOrderCartViewModel3, (MobileOrderCartItemModel) obj2, ((Integer) obj3).intValue());
                    }
                }, new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.t
                    public final Object invoke(Object obj2) {
                        return MobileOrderCartViewModel.C00101.invokeSuspend$lambda$2$2(mobileOrderCartViewModel3, (MobileOrderCartItemModel) obj2);
                    }
                }, new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.u
                    public final Object invoke(Object obj2, Object obj3) {
                        return MobileOrderCartViewModel.C00101.invokeSuspend$lambda$2$3(mobileOrderCartViewModel3, (MobileOrderCartItemModel) obj2, (kp.e) obj3);
                    }
                }, mobileOrderCopyProvider.getCartHeader(quantity), nVar, null, cartDataWrapper2.getFooter(), true, null, null, 3200, null)));
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            d0 d0Var2 = MobileOrderCartViewModel.this._cartScreenState;
            do {
                value = d0Var2.getValue();
            } while (!d0Var2.b(value, MobileOrderCartState.copy$default((MobileOrderCartState) value, true, null, null, null, null, null, null, null, null, false, null, null, 4094, null)));
            mobileOrderInventoryCheckDialogModelInvoke = MobileOrderCartViewModel.this.useCases.getDisplayAllUnavailableUseCase().invoke();
            if (mobileOrderInventoryCheckDialogModelInvoke != null) {
                mobileOrderCartViewModel = MobileOrderCartViewModel.this;
                BuildProductListUseCase buildCartItemsUseCase = mobileOrderCartViewModel.useCases.getBuildCartItemsUseCase();
                this.L$0 = mobileOrderCartViewModel;
                this.L$1 = mobileOrderInventoryCheckDialogModelInvoke;
                this.I$0 = 0;
                this.label = 1;
                productList = buildCartItemsUseCase.getProductList(this);
            } else {
                BuildProductListUseCase buildCartItemsUseCase2 = MobileOrderCartViewModel.this.useCases.getBuildCartItemsUseCase();
                this.L$0 = null;
                this.L$1 = null;
                this.label = 2;
                productList2 = buildCartItemsUseCase2.getProductList(this);
                if (productList2 != coroutine_suspended) {
                    cartDataWrapper = (CartDataWrapper) productList2;
                    locationBanner$default = BaseBuildFacilityHeaderUseCase.getLocationBanner$default(MobileOrderCartViewModel.this.useCases.getBuildFacilityHeaderUseCase(), false, 1, null);
                    MobileOrderCartViewModel.this.trackStateCart(cartDataWrapper.getItems().isEmpty());
                    mobileOrderCartViewModel2 = MobileOrderCartViewModel.this;
                    zIsEmpty = cartDataWrapper.getItems().isEmpty();
                    this.L$0 = cartDataWrapper;
                    this.L$1 = locationBanner$default;
                    this.label = 3;
                    if (mobileOrderCartViewModel2.getCartUpsell(zIsEmpty, this) != coroutine_suspended) {
                        nVar = locationBanner$default;
                        cartDataWrapper2 = cartDataWrapper;
                        d0Var = MobileOrderCartViewModel.this._cartScreenState;
                        mobileOrderCartViewModel3 = MobileOrderCartViewModel.this;
                        do {
                            value3 = d0Var.getValue();
                            mobileOrderCartState = (MobileOrderCartState) value3;
                            listSortItems = mobileOrderCartViewModel3.useCases.getCartItemsSorterUseCase().sortItems(cartDataWrapper2.getItems());
                            mobileOrderCopyProvider = mobileOrderCartViewModel3.copyProvider;
                            it = cartDataWrapper2.getItems().iterator();
                            quantity = 0;
                            while (it.hasNext()) {
                                quantity += ((MobileOrderCartItemModel) it.next()).getQuantity();
                            }
                        } while (!d0Var.b(value3, MobileOrderCartState.copy$default(mobileOrderCartState, false, listSortItems, new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.s
                            public final Object invoke(Object obj2, Object obj3) {
                                return MobileOrderCartViewModel.C00101.invokeSuspend$lambda$2$1(mobileOrderCartViewModel3, (MobileOrderCartItemModel) obj2, ((Integer) obj3).intValue());
                            }
                        }, new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.t
                            public final Object invoke(Object obj2) {
                                return MobileOrderCartViewModel.C00101.invokeSuspend$lambda$2$2(mobileOrderCartViewModel3, (MobileOrderCartItemModel) obj2);
                            }
                        }, new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.u
                            public final Object invoke(Object obj2, Object obj3) {
                                return MobileOrderCartViewModel.C00101.invokeSuspend$lambda$2$3(mobileOrderCartViewModel3, (MobileOrderCartItemModel) obj2, (kp.e) obj3);
                            }
                        }, mobileOrderCopyProvider.getCartHeader(quantity), nVar, null, cartDataWrapper2.getFooter(), true, null, null, 3200, null)));
                        return Unit.INSTANCE;
                    }
                }
            }
            return coroutine_suspended;
            MobileOrderInventoryCheckDialogModel mobileOrderInventoryCheckDialogModel = mobileOrderInventoryCheckDialogModelInvoke;
            CartDataWrapper cartDataWrapper3 = (CartDataWrapper) productList;
            RemoveProductFromCartUseCase removeProductFromCartUseCase = mobileOrderCartViewModel.useCases.getRemoveProductFromCartUseCase();
            List<MobileOrderCartItemModel> items = cartDataWrapper3.getItems();
            ArrayList arrayList = new ArrayList();
            Iterator<T> it2 = items.iterator();
            while (it2.hasNext()) {
                CollectionsKt.addAll(arrayList, ((MobileOrderCartItemModel) it2.next()).getUuids());
            }
            removeProductFromCartUseCase.invoke(arrayList);
            d0 d0Var3 = mobileOrderCartViewModel._cartScreenState;
            do {
                value2 = d0Var3.getValue();
            } while (!d0Var3.b(value2, MobileOrderCartState.copy$default((MobileOrderCartState) value2, false, null, null, null, null, null, null, null, null, false, null, mobileOrderInventoryCheckDialogModel, 2047, null)));
            mobileOrderCartViewModel.cartScreenAnalyticsManager.trackStateUnavailableItems(CartAnalyticsExtensionKt.toAnalyticsScreen(mobileOrderInventoryCheckDialogModel.getScreen()), cartDataWrapper3.getItems().size(), mobileOrderCartViewModel.analyticsDataUseCase.getCart(), mobileOrderInventoryCheckDialogModel.getHeaderText(), mobileOrderInventoryCheckDialogModel.getFullMessage());
            mobileOrderCartViewModel.trackStateCart(cartDataWrapper3.getItems().isEmpty());
            BuildProductListUseCase buildCartItemsUseCase3 = MobileOrderCartViewModel.this.useCases.getBuildCartItemsUseCase();
            this.L$0 = null;
            this.L$1 = null;
            this.label = 2;
            productList2 = buildCartItemsUseCase3.getProductList(this);
            if (productList2 != coroutine_suspended) {
                cartDataWrapper = (CartDataWrapper) productList2;
                locationBanner$default = BaseBuildFacilityHeaderUseCase.getLocationBanner$default(MobileOrderCartViewModel.this.useCases.getBuildFacilityHeaderUseCase(), false, 1, null);
                MobileOrderCartViewModel.this.trackStateCart(cartDataWrapper.getItems().isEmpty());
                mobileOrderCartViewModel2 = MobileOrderCartViewModel.this;
                zIsEmpty = cartDataWrapper.getItems().isEmpty();
                this.L$0 = cartDataWrapper;
                this.L$1 = locationBanner$default;
                this.label = 3;
                if (mobileOrderCartViewModel2.getCartUpsell(zIsEmpty, this) != coroutine_suspended) {
                    nVar = locationBanner$default;
                    cartDataWrapper2 = cartDataWrapper;
                    d0Var = MobileOrderCartViewModel.this._cartScreenState;
                    mobileOrderCartViewModel3 = MobileOrderCartViewModel.this;
                    do {
                        value3 = d0Var.getValue();
                        mobileOrderCartState = (MobileOrderCartState) value3;
                        listSortItems = mobileOrderCartViewModel3.useCases.getCartItemsSorterUseCase().sortItems(cartDataWrapper2.getItems());
                        mobileOrderCopyProvider = mobileOrderCartViewModel3.copyProvider;
                        it = cartDataWrapper2.getItems().iterator();
                        quantity = 0;
                        while (it.hasNext()) {
                            quantity += ((MobileOrderCartItemModel) it.next()).getQuantity();
                        }
                    } while (!d0Var.b(value3, MobileOrderCartState.copy$default(mobileOrderCartState, false, listSortItems, new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.s
                        public final Object invoke(Object obj2, Object obj3) {
                            return MobileOrderCartViewModel.C00101.invokeSuspend$lambda$2$1(mobileOrderCartViewModel3, (MobileOrderCartItemModel) obj2, ((Integer) obj3).intValue());
                        }
                    }, new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.t
                        public final Object invoke(Object obj2) {
                            return MobileOrderCartViewModel.C00101.invokeSuspend$lambda$2$2(mobileOrderCartViewModel3, (MobileOrderCartItemModel) obj2);
                        }
                    }, new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.u
                        public final Object invoke(Object obj2, Object obj3) {
                            return MobileOrderCartViewModel.C00101.invokeSuspend$lambda$2$3(mobileOrderCartViewModel3, (MobileOrderCartItemModel) obj2, (kp.e) obj3);
                        }
                    }, mobileOrderCopyProvider.getCartHeader(quantity), nVar, null, cartDataWrapper2.getFooter(), true, null, null, 3200, null)));
                    return Unit.INSTANCE;
                }
            }
            return coroutine_suspended;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.opp.dine.mvvm.cart.presentation.MobileOrderCartViewModel$onGifFetchedSuccess$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.opp.dine.mvvm.cart.presentation.MobileOrderCartViewModel$onGifFetchedSuccess$1", f = "MobileOrderCartViewModel.kt", i = {}, l = {235}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C00111 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        C00111(Continuation<? super C00111> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MobileOrderCartViewModel.this.new C00111(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                GetCartUpsellUseCase cartUpsellUseCase = MobileOrderCartViewModel.this.useCases.getCartUpsellUseCase();
                this.label = 1;
                if (cartUpsellUseCase.enqueueStaticImageRequest(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.opp.dine.mvvm.cart.presentation.MobileOrderCartViewModel$onReviewOrderSummaryClicked$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.opp.dine.mvvm.cart.presentation.MobileOrderCartViewModel$onReviewOrderSummaryClicked$1", f = "MobileOrderCartViewModel.kt", i = {0, 0}, l = {301}, m = "invokeSuspend", n = {"inventoryCheck", "payload"}, s = {"L$0", "L$1"}, v = 1)
    @SourceDebugExtension({"SMAP\nMobileOrderCartViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MobileOrderCartViewModel.kt\ncom/disney/wdpro/opp/dine/mvvm/cart/presentation/MobileOrderCartViewModel$onReviewOrderSummaryClicked$1\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n*L\n1#1,600:1\n230#2,5:601\n*S KotlinDebug\n*F\n+ 1 MobileOrderCartViewModel.kt\ncom/disney/wdpro/opp/dine/mvvm/cart/presentation/MobileOrderCartViewModel$onReviewOrderSummaryClicked$1\n*L\n295#1:601,5\n*E\n"})
    static final class C00121 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        Object L$0;
        Object L$1;
        int label;

        C00121(Continuation<? super C00121> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MobileOrderCartViewModel.this.new C00121(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object value;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MobileOrderCartViewModel.this.displayLoader();
                InventoryCheckUseCase.InventoryCheckEvent inventoryCheckEventInvoke = MobileOrderCartViewModel.this.useCases.getInventoryCheckUseCase().invoke(InventoryCheckUseCase.Screen.Cart);
                InventoryCheckWrapper inventoryCheckWrapper = (InventoryCheckWrapper) inventoryCheckEventInvoke.getPayload();
                if (inventoryCheckWrapper.getHalfStackDialogModel() != null) {
                    if (!inventoryCheckWrapper.getItemsUnavailable().isEmpty()) {
                        MobileOrderCartViewModel.this.useCases.getBuildCartItemsUseCase().cleanIncreaseStepperBlockList();
                        MobileOrderCartViewModel.this.useCases.getRemoveProductFromCartUseCase().invoke(inventoryCheckWrapper.getItemsUnavailable());
                        CartItemsSorterUseCase.removeItems$default(MobileOrderCartViewModel.this.useCases.getCartItemsSorterUseCase(), inventoryCheckWrapper.getItemsUnavailable(), null, 2, null);
                        MobileOrderCartViewModel.this.reloadProductList();
                        MobileOrderCartViewModel.this.cartScreenAnalyticsManager.trackStateUnavailableItems(lp.c.CART, inventoryCheckWrapper.getVnItemsUnavailable().size(), MobileOrderCartViewModel.this.analyticsDataUseCase.getCart(), inventoryCheckWrapper.getHalfStackDialogModel().getHeaderText(), inventoryCheckWrapper.getHalfStackDialogModel().getFullMessage());
                    }
                    d0 d0Var = MobileOrderCartViewModel.this._cartScreenState;
                    do {
                        value = d0Var.getValue();
                    } while (!d0Var.b(value, MobileOrderCartState.copy$default((MobileOrderCartState) value, false, null, null, null, null, null, null, null, null, false, null, inventoryCheckWrapper.getHalfStackDialogModel(), 2047, null)));
                } else {
                    MobileOrderCartViewModel.this.trackStartTimeAction();
                    MobileOrderCartViewModel.this.trackReviewAndPurchase();
                    MobileOrderCartViewModel mobileOrderCartViewModel = MobileOrderCartViewModel.this;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(inventoryCheckEventInvoke);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(inventoryCheckWrapper);
                    this.label = 1;
                    if (mobileOrderCartViewModel.fetchProfile(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            MobileOrderCartViewModel.this.hideLoader();
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.opp.dine.mvvm.cart.presentation.MobileOrderCartViewModel$reloadProductList$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.opp.dine.mvvm.cart.presentation.MobileOrderCartViewModel$reloadProductList$1", f = "MobileOrderCartViewModel.kt", i = {}, l = {370}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nMobileOrderCartViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MobileOrderCartViewModel.kt\ncom/disney/wdpro/opp/dine/mvvm/cart/presentation/MobileOrderCartViewModel$reloadProductList$1\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,600:1\n230#2,3:601\n233#2,2:605\n1#3:604\n*S KotlinDebug\n*F\n+ 1 MobileOrderCartViewModel.kt\ncom/disney/wdpro/opp/dine/mvvm/cart/presentation/MobileOrderCartViewModel$reloadProductList$1\n*L\n371#1:601,3\n371#1:605,2\n*E\n"})
    static final class C00131 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        C00131(Continuation<? super C00131> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MobileOrderCartViewModel.this.new C00131(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object productList;
            Object value;
            MobileOrderCartState mobileOrderCartState;
            List<MobileOrderCartItemModel> listSortItems;
            MobileOrderCopyProvider mobileOrderCopyProvider;
            int quantity;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                BuildProductListUseCase buildCartItemsUseCase = MobileOrderCartViewModel.this.useCases.getBuildCartItemsUseCase();
                this.label = 1;
                productList = buildCartItemsUseCase.getProductList(this);
                if (productList == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                productList = obj;
            }
            CartDataWrapper cartDataWrapper = (CartDataWrapper) productList;
            d0 d0Var = MobileOrderCartViewModel.this._cartScreenState;
            MobileOrderCartViewModel mobileOrderCartViewModel = MobileOrderCartViewModel.this;
            do {
                value = d0Var.getValue();
                mobileOrderCartState = (MobileOrderCartState) value;
                listSortItems = mobileOrderCartViewModel.useCases.getCartItemsSorterUseCase().sortItems(cartDataWrapper.getItems());
                mobileOrderCopyProvider = mobileOrderCartViewModel.copyProvider;
                Iterator<T> it = cartDataWrapper.getItems().iterator();
                quantity = 0;
                while (it.hasNext()) {
                    quantity += ((MobileOrderCartItemModel) it.next()).getQuantity();
                }
            } while (!d0Var.b(value, MobileOrderCartState.copy$default(mobileOrderCartState, false, listSortItems, null, null, null, mobileOrderCopyProvider.getCartHeader(quantity), null, null, cartDataWrapper.getFooter(), false, null, null, 3804, null)));
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.opp.dine.mvvm.cart.presentation.MobileOrderCartViewModel$retryCalculateOrderTotal$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.opp.dine.mvvm.cart.presentation.MobileOrderCartViewModel$retryCalculateOrderTotal$1", f = "MobileOrderCartViewModel.kt", i = {}, l = {352}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C00141 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        C00141(Continuation<? super C00141> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MobileOrderCartViewModel.this.new C00141(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MobileOrderCartViewModel.this.displayLoader();
                MobileOrderCartViewModel mobileOrderCartViewModel = MobileOrderCartViewModel.this;
                this.label = 1;
                if (mobileOrderCartViewModel.calculateOrderTotal(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.opp.dine.mvvm.cart.presentation.MobileOrderCartViewModel$retryFetchProfile$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.opp.dine.mvvm.cart.presentation.MobileOrderCartViewModel$retryFetchProfile$1", f = "MobileOrderCartViewModel.kt", i = {}, l = {328}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C00151 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        C00151(Continuation<? super C00151> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MobileOrderCartViewModel.this.new C00151(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MobileOrderCartViewModel.this.displayLoader();
                MobileOrderCartViewModel mobileOrderCartViewModel = MobileOrderCartViewModel.this;
                this.label = 1;
                if (mobileOrderCartViewModel.fetchProfile(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public MobileOrderCartViewModel(@Named(MobileOrderLocationsRepositoryModule.MO_DISPATCHER_PROVIDER) @NotNull yp.b bVar, @NotNull MobileOrderCartUseCases mobileOrderCartUseCases, @NotNull MobileOrderCopyProvider mobileOrderCopyProvider, @NotNull MobileOrderCartEventRecorder mobileOrderCartEventRecorder, @NotNull CartScreenAnalyticsManager cartScreenAnalyticsManager) {
        Intrinsics.checkNotNullParameter(bVar, "dispatcherProvider");
        Intrinsics.checkNotNullParameter(mobileOrderCartUseCases, "useCases");
        Intrinsics.checkNotNullParameter(mobileOrderCopyProvider, "copyProvider");
        Intrinsics.checkNotNullParameter(mobileOrderCartEventRecorder, "eventRecorder");
        Intrinsics.checkNotNullParameter(cartScreenAnalyticsManager, "cartScreenAnalyticsManager");
        this.dispatcherProvider = bVar;
        this.useCases = mobileOrderCartUseCases;
        this.copyProvider = mobileOrderCopyProvider;
        this.eventRecorder = mobileOrderCartEventRecorder;
        this.cartScreenAnalyticsManager = cartScreenAnalyticsManager;
        d0<MobileOrderCartState> d0VarA = s0.a(new MobileOrderCartState(false, null, null, null, null, null, null, null, null, false, new MobileOrderCartEmptyCopy(mobileOrderCopyProvider.getCartEmptyTitle(), mobileOrderCopyProvider.getCartEmptyMessage(), mobileOrderCopyProvider.getCartEmptyViewMenuCTA()), null, 3071, null));
        this._cartScreenState = d0VarA;
        this.cartScreenState = zm0.k.c(d0VarA);
        this.cartEventMutableLiveData = new com.disney.wdpro.commons.livedata.b<>();
        this.analyticsDataUseCase = mobileOrderCartUseCases.getAnalyticsDataUseCase();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object calculateOrderTotal(Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object objInvoke = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objInvoke);
            recordOrderTotalBegin();
            MobileOrderCartOrderTotalUseCase orderTotalUseCase = this.useCases.getOrderTotalUseCase();
            anonymousClass1.label = 1;
            objInvoke = orderTotalUseCase.invoke(anonymousClass1);
            if (objInvoke == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objInvoke);
        }
        OrderTotalResponse orderTotalResponse = (OrderTotalResponse) objInvoke;
        if (orderTotalResponse.getSuccess()) {
            recordOrderTotalSuccess();
            this.cartEventMutableLiveData.postValue(MobileOrderCartEvent.NavigateToOrderSummary.INSTANCE);
        } else {
            recordOrderTotalFailure(orderTotalResponse);
            this.cartScreenAnalyticsManager.endTimeTrackingAction();
            MobileOrderErrorBannerBuilder.Builder errorBannerBuilder = orderTotalResponse.getErrorBannerBuilder();
            if (errorBannerBuilder != null) {
                this.cartEventMutableLiveData.postValue(new MobileOrderCartEvent.DisplayErrorBanner(errorBannerBuilder.onRetry(new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.o
                    public final Object invoke() {
                        return MobileOrderCartViewModel.calculateOrderTotal$lambda$0$0(this.a);
                    }
                }).build()));
            }
        }
        hideLoader();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit calculateOrderTotal$lambda$0$0(MobileOrderCartViewModel mobileOrderCartViewModel) {
        mobileOrderCartViewModel.retryCalculateOrderTotal();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void displayLoader() {
        Object value;
        d0<MobileOrderCartState> d0Var = this._cartScreenState;
        do {
            value = d0Var.getValue();
        } while (!d0Var.b(value, MobileOrderCartState.copy$default((MobileOrderCartState) value, true, null, null, null, null, null, null, null, null, false, null, null, 4094, null)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0068, code lost:
    
        if (calculateOrderTotal(r0) == r1) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fetchProfile(Continuation<? super Unit> continuation) {
        C00091 c00091;
        if (continuation instanceof C00091) {
            c00091 = (C00091) continuation;
            int i = c00091.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00091.label = i - Integer.MIN_VALUE;
            } else {
                c00091 = new C00091(continuation);
            }
        } else {
            c00091 = new C00091(continuation);
        }
        Object objInvoke = c00091.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c00091.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objInvoke);
            recordFetchProfileBegin();
            MobileOrderCartFetchProfileUseCase fetchProfileUseCase = this.useCases.getFetchProfileUseCase();
            c00091.label = 1;
            objInvoke = fetchProfileUseCase.invoke(c00091);
            if (objInvoke != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            ResultKt.throwOnFailure(objInvoke);
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objInvoke);
        }
        hideLoader();
        return Unit.INSTANCE;
        FetchProfileResponse fetchProfileResponse = (FetchProfileResponse) objInvoke;
        if (fetchProfileResponse.getSuccess()) {
            recordFetchProfileSuccess();
            c00091.L$0 = SpillingKt.nullOutSpilledVariable(fetchProfileResponse);
            c00091.label = 2;
        } else {
            recordFetchProfileFailure(fetchProfileResponse);
            this.cartScreenAnalyticsManager.endTimeTrackingAction();
            MobileOrderErrorBannerBuilder.Builder errorBannerBuilder = fetchProfileResponse.getErrorBannerBuilder();
            if (errorBannerBuilder != null) {
                errorBannerBuilder.onRetry(new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.m
                    public final Object invoke() {
                        return MobileOrderCartViewModel.fetchProfile$lambda$0$0(this.a);
                    }
                });
                this.cartEventMutableLiveData.postValue(new MobileOrderCartEvent.DisplayErrorBanner(errorBannerBuilder.onRetry(new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.n
                    public final Object invoke() {
                        return MobileOrderCartViewModel.fetchProfile$lambda$0$1(this.a);
                    }
                }).build()));
            }
        }
        hideLoader();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit fetchProfile$lambda$0$0(MobileOrderCartViewModel mobileOrderCartViewModel) {
        mobileOrderCartViewModel.retryCalculateOrderTotal();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit fetchProfile$lambda$0$1(MobileOrderCartViewModel mobileOrderCartViewModel) {
        mobileOrderCartViewModel.retryFetchProfile();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object getCartUpsell(boolean z, Continuation<? super Unit> continuation) {
        Object value;
        if (z) {
            return Unit.INSTANCE;
        }
        d0<MobileOrderCartState> d0Var = this._cartScreenState;
        do {
            value = d0Var.getValue();
        } while (!d0Var.b(value, MobileOrderCartState.copy$default((MobileOrderCartState) value, false, null, null, null, null, null, null, null, null, false, null, null, 3967, null)));
        Object cartUpsell = this.useCases.getCartUpsellUseCase().getCartUpsell(this, continuation);
        return cartUpsell == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? cartUpsell : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void hideLoader() {
        Object value;
        d0<MobileOrderCartState> d0Var = this._cartScreenState;
        do {
            value = d0Var.getValue();
        } while (!d0Var.b(value, MobileOrderCartState.copy$default((MobileOrderCartState) value, false, null, null, null, null, null, null, null, null, false, null, null, 4094, null)));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static /* synthetic */ void onHalfStackDismissed$default(MobileOrderCartViewModel mobileOrderCartViewModel, Boolean bool, MobileOrderInventoryCheckDialogModel mobileOrderInventoryCheckDialogModel, int i, Object obj) throws NoWhenBranchMatchedException {
        if ((i & 1) != 0) {
            bool = null;
        }
        mobileOrderCartViewModel.onHalfStackDismissed(bool, mobileOrderInventoryCheckDialogModel);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void recordCloneAndAddProductCartFailure(MobileOrderCartItemModel cartItemModel, String errorDescription, Throwable error) {
        this.eventRecorder.cloneAndAddProduct(new MobileOrderCartEventRecorder.CloneAndAddProductToCartParams.Failure((hq.e) null, (hq.c) null, this.useCases.getAnalyticsDataUseCase().getFacilityId(), this.useCases.getAnalyticsDataUseCase().getFacilityName(), cartItemModel.getItemId(), cartItemModel.getItemName(), (MobileOrderCartEventRecorder.ErrorType) null, errorDescription, error, 67, (DefaultConstructorMarker) null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void recordCloneAndAddProductCartSuccess() {
        this.eventRecorder.cloneAndAddProduct(new MobileOrderCartEventRecorder.CloneAndAddProductToCartParams.Success((hq.e) null, (hq.c) null, this.useCases.getAnalyticsDataUseCase().getFacilityId(), 3, (DefaultConstructorMarker) null));
    }

    private final void recordFetchProfileBegin() {
        this.eventRecorder.fetchProfile(new MobileOrderCartEventRecorder.FetchProfileParams.Begin((hq.c) null, (hq.e) null, this.useCases.getAnalyticsDataUseCase().getFacilityId(), 3, (DefaultConstructorMarker) null));
    }

    private final void recordFetchProfileFailure(FetchProfileResponse profileResult) {
        this.eventRecorder.fetchProfile(new MobileOrderCartEventRecorder.FetchProfileParams.Failure((hq.c) null, (hq.e) null, this.useCases.getAnalyticsDataUseCase().getFacilityId(), (MobileOrderCartEventRecorder.ErrorType) null, profileResult.getError(), 11, (DefaultConstructorMarker) null));
    }

    private final void recordFetchProfileSuccess() {
        this.eventRecorder.fetchProfile(new MobileOrderCartEventRecorder.FetchProfileParams.Success((hq.c) null, (hq.e) null, this.useCases.getAnalyticsDataUseCase().getFacilityId(), 3, (DefaultConstructorMarker) null));
    }

    private final void recordOrderTotalBegin() {
        this.eventRecorder.orderTotal(new MobileOrderCartEventRecorder.OrderTotalParams.Begin((hq.c) null, (hq.e) null, this.useCases.getAnalyticsDataUseCase().getFacilityId(), (String) null, 11, (DefaultConstructorMarker) null));
    }

    private final void recordOrderTotalFailure(OrderTotalResponse orderTotalResult) {
        MobileOrderCartEventRecorder mobileOrderCartEventRecorder = this.eventRecorder;
        String facilityId = this.useCases.getAnalyticsDataUseCase().getFacilityId();
        MobileOrderCartEventRecorder.ErrorType errorType = MobileOrderCartEventRecorder.ErrorType.Services;
        Throwable errorThrowable = orderTotalResult.getErrorThrowable();
        String message = errorThrowable != null ? errorThrowable.getMessage() : null;
        if (message == null) {
            message = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
        }
        mobileOrderCartEventRecorder.orderTotal(new MobileOrderCartEventRecorder.OrderTotalParams.Failure((hq.c) null, (hq.e) null, facilityId, errorType, message, orderTotalResult.getErrorThrowable(), (String) null, 67, (DefaultConstructorMarker) null));
    }

    private final void recordOrderTotalSuccess() {
        this.eventRecorder.orderTotal(new MobileOrderCartEventRecorder.OrderTotalParams.Success((hq.c) null, (hq.e) null, this.useCases.getAnalyticsDataUseCase().getFacilityId(), this.useCases.getAnalyticsDataUseCase().getAppSessionId(), Boolean.valueOf(this.useCases.getAnalyticsDataUseCase().isDinePlanOnly()), 3, (DefaultConstructorMarker) null));
    }

    private final void recordUpsellFailure(Throwable error) {
        this.eventRecorder.upsell(new MobileOrderCartEventRecorder.Upsell.Failure(this.useCases.getAnalyticsDataUseCase().getFacilityId(), error, false, 4, (DefaultConstructorMarker) null));
    }

    private final void recordUpsellSuccess() {
        MobileOrderCartEventRecorder mobileOrderCartEventRecorder = this.eventRecorder;
        String facilityId = this.useCases.getAnalyticsDataUseCase().getFacilityId();
        String str = this.upsellProductId;
        if (str == null) {
            str = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
        }
        mobileOrderCartEventRecorder.upsell(new MobileOrderCartEventRecorder.Upsell.Success(facilityId, str, false, 4, (DefaultConstructorMarker) null));
    }

    private final void refreshCartIfNeeded() {
        if (this.needToRefreshCart) {
            this.needToRefreshCart = false;
            reloadProductList();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void reloadProductList() {
        kotlinx.coroutines.i.d(s1.a(this), this.dispatcherProvider.io(), (r0) null, new C00131(null), 2, (Object) null);
    }

    private final void retryCalculateOrderTotal() {
        kotlinx.coroutines.i.d(s1.a(this), this.dispatcherProvider.io(), (r0) null, new C00141(null), 2, (Object) null);
    }

    private final void retryFetchProfile() {
        kotlinx.coroutines.i.d(s1.a(this), this.dispatcherProvider.io(), (r0) null, new C00151(null), 2, (Object) null);
    }

    private final void trackActionCartUpsell(MenuProduct menuProduct) {
        this.cartScreenAnalyticsManager.trackActionCartUpsell(menuProduct);
    }

    private final void trackActionEditItem() {
        this.cartScreenAnalyticsManager.trackActionEditItem(this.analyticsDataUseCase.getFacilityName());
    }

    private final void trackAddMoreItems() {
        this.cartScreenAnalyticsManager.trackAddMoreItemsAction(this.analyticsDataUseCase.getCart());
    }

    private final void trackCartUpsellTap(MenuProduct product) {
        this.cartScreenAnalyticsManager.trackActionCartUpsellTap(product);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void trackModifyAction(kp.e action) {
        this.cartScreenAnalyticsManager.trackModifyAction(this.analyticsDataUseCase.getCart(), action);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void trackReviewAndPurchase() {
        this.cartScreenAnalyticsManager.trackReviewAndPurchaseAction(this.analyticsDataUseCase.getCart());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void trackStartTimeAction() {
        this.cartScreenAnalyticsManager.startTimeTrackingAction();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void trackStateCart(boolean isCartEmpty) {
        if (isCartEmpty) {
            trackStateEmptyCart();
        } else {
            trackStateCart();
        }
    }

    private final void trackStateCartModify() {
        this.cartScreenAnalyticsManager.trackStateCartModify(this.analyticsDataUseCase.getCart());
    }

    private final void trackStateEmptyCart() {
        this.cartScreenAnalyticsManager.trackStateCartEmpty();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void trackStepCounterAdd() {
        this.cartScreenAnalyticsManager.trackStepCounterAddAction(this.analyticsDataUseCase.getCart());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void trackStepCounterDelete() {
        this.cartScreenAnalyticsManager.trackStepCounterDeleteAction(this.analyticsDataUseCase.getCart());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void trackStepCounterRemove() {
        this.cartScreenAnalyticsManager.trackStepCounterRemoveAction(this.analyticsDataUseCase.getCart());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void trackSwipeRemove() {
        this.cartScreenAnalyticsManager.trackSwipeRemoveAction(this.analyticsDataUseCase.getCart());
    }

    @NotNull
    public final m0<MobileOrderCartEvent> getCartEvents() {
        return this.cartEventMutableLiveData;
    }

    @NotNull
    public final StateFlow<MobileOrderCartState> getCartScreenState() {
        return this.cartScreenState;
    }

    public final void initCart() {
        kotlinx.coroutines.i.d(s1.a(this), this.dispatcherProvider.io(), (r0) null, new C00101(null), 2, (Object) null);
    }

    public final void modifyCartItem(@NotNull MobileOrderCartItemModel cartItemModel) {
        Intrinsics.checkNotNullParameter(cartItemModel, "cartItemModel");
        trackActionEditItem();
        String str = (String) CollectionsKt.firstOrNull(cartItemModel.getUuids());
        if (str != null) {
            this.useCases.getCartItemsSorterUseCase().uuidToModify(str);
            CartEntry cartItemFromRepository = this.useCases.getGetCartEntryUseCase().getCartItemFromRepository(str);
            if (cartItemFromRepository != null) {
                navigateToModifyCart(cartItemFromRepository, cartItemModel.getUuids());
            }
        }
    }

    public final void navigateToModifyCart(@NotNull CartEntry cartEntry, @NotNull List<String> uuids) {
        Intrinsics.checkNotNullParameter(cartEntry, "cartEntry");
        Intrinsics.checkNotNullParameter(uuids, "uuids");
        trackStateCartModify();
        this.cartEventMutableLiveData.postValue(new MobileOrderCartEvent.NavigateToEditCart(cartEntry, uuids));
    }

    public final void onAddMoreItemsClicked() {
        trackAddMoreItems();
    }

    public /* bridge */ /* synthetic */ void onCreate(@NotNull e0 e0Var) {
        super.onCreate(e0Var);
    }

    public /* bridge */ /* synthetic */ void onDestroy(@NotNull e0 e0Var) {
        super.onDestroy(e0Var);
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.cart.domain.use_case.GetCartUpsellUseCase.Listener
    public void onGifFetchedSuccess() {
        kotlinx.coroutines.i.d(s1.a(this), this.dispatcherProvider.io(), (r0) null, new C00111(null), 2, (Object) null);
    }

    public final void onHalfStackActionEvent(@NotNull MobileOrderInventoryCheckEventRecorder.InventoryCheckHalfStackAction action) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.eventRecorder.inventorCheckHalfStack(action.getAction(), this.useCases.getAnalyticsDataUseCase().getFacilityId());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void onHalfStackDismissed(@Nullable Boolean isSwipeDismiss, @NotNull MobileOrderInventoryCheckDialogModel model) throws NoWhenBranchMatchedException {
        Object value;
        Intrinsics.checkNotNullParameter(model, "model");
        if (isSwipeDismiss != null) {
            boolean zBooleanValue = isSwipeDismiss.booleanValue();
            this.cartScreenAnalyticsManager.trackOnDismissUnavailableItemsDialog(CartAnalyticsExtensionKt.toAnalyticsScreen(model.getScreen()), zBooleanValue, model.getNumberOfItemsUnavailable(), this.useCases.getAnalyticsDataUseCase().getCart());
        }
        d0<MobileOrderCartState> d0Var = this._cartScreenState;
        do {
            value = d0Var.getValue();
        } while (!d0Var.b(value, MobileOrderCartState.copy$default((MobileOrderCartState) value, false, null, null, null, null, null, null, null, null, false, null, null, 2047, null)));
    }

    public /* bridge */ /* synthetic */ void onPause(@NotNull e0 e0Var) {
        super.onPause(e0Var);
    }

    public void onResume(@NotNull e0 owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        super.onResume(owner);
        refreshCartIfNeeded();
    }

    public final void onReviewOrderSummaryClicked() {
        kotlinx.coroutines.i.d(s1.a(this), this.dispatcherProvider.io(), (r0) null, new C00121(null), 2, (Object) null);
    }

    public /* bridge */ /* synthetic */ void onStart(@NotNull e0 e0Var) {
        super.onStart(e0Var);
    }

    public /* bridge */ /* synthetic */ void onStop(@NotNull e0 e0Var) {
        super.onStop(e0Var);
    }

    public final void onUpsellClicked() {
        this.needToRefreshCart = true;
        MenuProduct existingUpsellProduct = this.useCases.getCartUpsellUseCase().getExistingUpsellProduct(this.upsellProductId);
        if (existingUpsellProduct != null) {
            this.cartEventMutableLiveData.setValue(new MobileOrderCartEvent.OnUpsellClicked(existingUpsellProduct));
            trackCartUpsellTap(existingUpsellProduct);
        }
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.cart.domain.use_case.GetCartUpsellUseCase.Listener
    public void onUpsellError(@Nullable Throwable error) {
        recordUpsellFailure(error);
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.cart.domain.use_case.GetCartUpsellUseCase.Listener
    public void onUpsellGifAnimationEnd(@Nullable MobileOrderCartUpSellModel upsell) {
        Object value;
        d0<MobileOrderCartState> d0Var = this._cartScreenState;
        do {
            value = d0Var.getValue();
        } while (!d0Var.b(value, MobileOrderCartState.copy$default((MobileOrderCartState) value, false, null, null, null, null, null, null, upsell, null, false, null, null, 3967, null)));
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.cart.domain.use_case.GetCartUpsellUseCase.Listener
    public void onUpsellSuccess(@Nullable MobileOrderCartUpSellModel upsell) {
        Object value;
        this.upsellProductId = upsell != null ? upsell.getUpsellProductId() : null;
        d0<MobileOrderCartState> d0Var = this._cartScreenState;
        do {
            value = d0Var.getValue();
        } while (!d0Var.b(value, MobileOrderCartState.copy$default((MobileOrderCartState) value, false, null, null, null, null, null, null, upsell, null, false, null, null, 3967, null)));
        recordUpsellSuccess();
        MenuProduct existingUpsellProduct = this.useCases.getCartUpsellUseCase().getExistingUpsellProduct(this.upsellProductId);
        if (existingUpsellProduct != null) {
            trackActionCartUpsell(existingUpsellProduct);
        }
    }

    public final void recordLoginFailure() {
        this.eventRecorder.login(new MobileOrderCartEventRecorder.Login.Failure((MobileOrderCartEventRecorder.ErrorType) null, this.useCases.getAnalyticsDataUseCase().getFacilityId(), (Throwable) null, 1, (DefaultConstructorMarker) null));
    }

    public final void recordLoginSuccess() {
        this.eventRecorder.login(new MobileOrderCartEventRecorder.Login.Success(this.useCases.getAnalyticsDataUseCase().getFacilityId()));
    }

    public final void removeItem(@NotNull MobileOrderCartItemModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.useCases.getRemoveProductFromCartUseCase().invoke(model.getUuids());
        reloadProductList();
    }

    public final void trackEndTimeAction() {
        this.cartScreenAnalyticsManager.endTimeTrackingAction();
    }

    private final void trackStateCart() {
        this.cartScreenAnalyticsManager.trackStateCart(this.analyticsDataUseCase.getCart());
    }

    @Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b8\b\u0087\b\u0018\u00002\u00020\u0001B\u0084\u0002\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u00128\b\u0002\u0010\u000e\u001a2\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r0\u0007\u0012#\b\u0002\u0010\u0010\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\r0\u000f\u00128\b\u0002\u0010\u0013\u001a2\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00020\r0\u0007\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0014\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0016\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u0002\u0012\u0006\u0010\u001e\u001a\u00020\u001d\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u001f¢\u0006\u0004\b!\u0010\"J\u0010\u0010#\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b#\u0010$J\u0016\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0003¢\u0006\u0004\b%\u0010&J@\u0010'\u001a2\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r0\u0007HÆ\u0003¢\u0006\u0004\b'\u0010(J+\u0010)\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\r0\u000fHÆ\u0003¢\u0006\u0004\b)\u0010*J@\u0010+\u001a2\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00020\r0\u0007HÆ\u0003¢\u0006\u0004\b+\u0010(J\u0010\u0010,\u001a\u00020\u0014HÆ\u0003¢\u0006\u0004\b,\u0010-J\u0010\u0010.\u001a\u00020\u0016HÆ\u0003¢\u0006\u0004\b.\u0010/J\u0012\u00100\u001a\u0004\u0018\u00010\u0018HÆ\u0003¢\u0006\u0004\b0\u00101J\u0012\u00102\u001a\u0004\u0018\u00010\u001aHÆ\u0003¢\u0006\u0004\b2\u00103J\u0010\u00104\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b4\u0010$J\u0010\u00105\u001a\u00020\u001dHÆ\u0003¢\u0006\u0004\b5\u00106J\u0012\u00107\u001a\u0004\u0018\u00010\u001fHÆ\u0003¢\u0006\u0004\b7\u00108J\u008f\u0002\u00109\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u000428\b\u0002\u0010\u000e\u001a2\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r0\u00072#\b\u0002\u0010\u0010\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\r0\u000f28\b\u0002\u0010\u0013\u001a2\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00020\r0\u00072\b\b\u0002\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0017\u001a\u00020\u00162\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00182\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\b\b\u0002\u0010\u001c\u001a\u00020\u00022\b\b\u0002\u0010\u001e\u001a\u00020\u001d2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u001fHÆ\u0001¢\u0006\u0004\b9\u0010:J\u0010\u0010;\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b;\u0010-J\u0010\u0010<\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b<\u0010=J\u001a\u0010?\u001a\u00020\u00022\b\u0010>\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b?\u0010@R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010A\u001a\u0004\bB\u0010$R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010C\u001a\u0004\bD\u0010&RG\u0010\u000e\u001a2\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r0\u00078\u0006¢\u0006\f\n\u0004\b\u000e\u0010E\u001a\u0004\bF\u0010(R2\u0010\u0010\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\r0\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010G\u001a\u0004\bH\u0010*RG\u0010\u0013\u001a2\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00020\r0\u00078\u0006¢\u0006\f\n\u0004\b\u0013\u0010E\u001a\u0004\bI\u0010(R\u0017\u0010\u0015\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b\u0015\u0010J\u001a\u0004\bK\u0010-R\u0017\u0010\u0017\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b\u0017\u0010L\u001a\u0004\bM\u0010/R\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0006¢\u0006\f\n\u0004\b\u0019\u0010N\u001a\u0004\bO\u00101R\u0019\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0006¢\u0006\f\n\u0004\b\u001b\u0010P\u001a\u0004\bQ\u00103R\u0017\u0010\u001c\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010A\u001a\u0004\bR\u0010$R\u0017\u0010\u001e\u001a\u00020\u001d8\u0006¢\u0006\f\n\u0004\b\u001e\u0010S\u001a\u0004\bT\u00106R\u0019\u0010 \u001a\u0004\u0018\u00010\u001f8\u0006¢\u0006\f\n\u0004\b \u0010U\u001a\u0004\bV\u00108¨\u0006W"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/cart/presentation/MobileOrderCartViewModel$MobileOrderCartState;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "loading", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "Lcom/disney/wdpro/opp/dine/mvvm/cart/presentation/components/MobileOrderCartItemModel;", "items", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "model", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "newQuantity", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "onQuantityChanged", "Lkotlin/Function1;", "onRemoveCartItem", "Lkp/e;", "action", "onEditCartItem", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "headerScreen", "Lcom/disney/wdpro/fnb/commons/compose/ui/components/location/n;", "locationBanner", "Lcom/disney/wdpro/opp/dine/mvvm/cart/presentation/components/MobileOrderCartUpSellModel;", "upsell", "Lcom/disney/wdpro/opp/dine/mvvm/cart/presentation/components/MobileOrderCartFooterModel;", "footer", "editModeEnabled", "Lcom/disney/wdpro/opp/dine/mvvm/cart/presentation/components/MobileOrderCartEmptyCopy;", "emptyScreenCopy", "Lcom/disney/wdpro/opp/dine/mvvm/inventory_check/presentation/components/MobileOrderInventoryCheckDialogModel;", "inventoryCheckDialog", "<init>", "(ZLjava/util/List;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Ljava/lang/String;Lcom/disney/wdpro/fnb/commons/compose/ui/components/location/n;Lcom/disney/wdpro/opp/dine/mvvm/cart/presentation/components/MobileOrderCartUpSellModel;Lcom/disney/wdpro/opp/dine/mvvm/cart/presentation/components/MobileOrderCartFooterModel;ZLcom/disney/wdpro/opp/dine/mvvm/cart/presentation/components/MobileOrderCartEmptyCopy;Lcom/disney/wdpro/opp/dine/mvvm/inventory_check/presentation/components/MobileOrderInventoryCheckDialogModel;)V", "component1", "()Z", "component2", "()Ljava/util/List;", "component3", "()Lkotlin/jvm/functions/Function2;", "component4", "()Lkotlin/jvm/functions/Function1;", "component5", "component6", "()Ljava/lang/String;", "component7", "()Lcom/disney/wdpro/fnb/commons/compose/ui/components/location/n;", "component8", "()Lcom/disney/wdpro/opp/dine/mvvm/cart/presentation/components/MobileOrderCartUpSellModel;", "component9", "()Lcom/disney/wdpro/opp/dine/mvvm/cart/presentation/components/MobileOrderCartFooterModel;", "component10", "component11", "()Lcom/disney/wdpro/opp/dine/mvvm/cart/presentation/components/MobileOrderCartEmptyCopy;", "component12", "()Lcom/disney/wdpro/opp/dine/mvvm/inventory_check/presentation/components/MobileOrderInventoryCheckDialogModel;", "copy", "(ZLjava/util/List;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Ljava/lang/String;Lcom/disney/wdpro/fnb/commons/compose/ui/components/location/n;Lcom/disney/wdpro/opp/dine/mvvm/cart/presentation/components/MobileOrderCartUpSellModel;Lcom/disney/wdpro/opp/dine/mvvm/cart/presentation/components/MobileOrderCartFooterModel;ZLcom/disney/wdpro/opp/dine/mvvm/cart/presentation/components/MobileOrderCartEmptyCopy;Lcom/disney/wdpro/opp/dine/mvvm/inventory_check/presentation/components/MobileOrderInventoryCheckDialogModel;)Lcom/disney/wdpro/opp/dine/mvvm/cart/presentation/MobileOrderCartViewModel$MobileOrderCartState;", "toString", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "getLoading", "Ljava/util/List;", "getItems", "Lkotlin/jvm/functions/Function2;", "getOnQuantityChanged", "Lkotlin/jvm/functions/Function1;", "getOnRemoveCartItem", "getOnEditCartItem", "Ljava/lang/String;", "getHeaderScreen", "Lcom/disney/wdpro/fnb/commons/compose/ui/components/location/n;", "getLocationBanner", "Lcom/disney/wdpro/opp/dine/mvvm/cart/presentation/components/MobileOrderCartUpSellModel;", "getUpsell", "Lcom/disney/wdpro/opp/dine/mvvm/cart/presentation/components/MobileOrderCartFooterModel;", "getFooter", "getEditModeEnabled", "Lcom/disney/wdpro/opp/dine/mvvm/cart/presentation/components/MobileOrderCartEmptyCopy;", "getEmptyScreenCopy", "Lcom/disney/wdpro/opp/dine/mvvm/inventory_check/presentation/components/MobileOrderInventoryCheckDialogModel;", "getInventoryCheckDialog", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class MobileOrderCartState {
        public static final int $stable = 8;
        private final boolean editModeEnabled;

        @NotNull
        private final MobileOrderCartEmptyCopy emptyScreenCopy;

        @Nullable
        private final MobileOrderCartFooterModel footer;

        @NotNull
        private final String headerScreen;

        @Nullable
        private final MobileOrderInventoryCheckDialogModel inventoryCheckDialog;

        @NotNull
        private final List<MobileOrderCartItemModel> items;
        private final boolean loading;

        @NotNull
        private final com.disney.wdpro.fnb.commons.compose.ui.components.location.n locationBanner;

        @NotNull
        private final Function2<MobileOrderCartItemModel, kp.e, Unit> onEditCartItem;

        @NotNull
        private final Function2<MobileOrderCartItemModel, Integer, Unit> onQuantityChanged;

        @NotNull
        private final Function1<MobileOrderCartItemModel, Unit> onRemoveCartItem;

        @Nullable
        private final MobileOrderCartUpSellModel upsell;

        /* JADX WARN: Multi-variable type inference failed */
        public MobileOrderCartState(boolean z, @NotNull List<MobileOrderCartItemModel> list, @NotNull Function2<? super MobileOrderCartItemModel, ? super Integer, Unit> function2, @NotNull Function1<? super MobileOrderCartItemModel, Unit> function1, @NotNull Function2<? super MobileOrderCartItemModel, ? super kp.e, Unit> function3, @NotNull String str, @NotNull com.disney.wdpro.fnb.commons.compose.ui.components.location.n nVar, @Nullable MobileOrderCartUpSellModel mobileOrderCartUpSellModel, @Nullable MobileOrderCartFooterModel mobileOrderCartFooterModel, boolean z2, @NotNull MobileOrderCartEmptyCopy mobileOrderCartEmptyCopy, @Nullable MobileOrderInventoryCheckDialogModel mobileOrderInventoryCheckDialogModel) {
            Intrinsics.checkNotNullParameter(list, "items");
            Intrinsics.checkNotNullParameter(function2, "onQuantityChanged");
            Intrinsics.checkNotNullParameter(function1, "onRemoveCartItem");
            Intrinsics.checkNotNullParameter(function3, "onEditCartItem");
            Intrinsics.checkNotNullParameter(str, "headerScreen");
            Intrinsics.checkNotNullParameter(nVar, "locationBanner");
            Intrinsics.checkNotNullParameter(mobileOrderCartEmptyCopy, "emptyScreenCopy");
            this.loading = z;
            this.items = list;
            this.onQuantityChanged = function2;
            this.onRemoveCartItem = function1;
            this.onEditCartItem = function3;
            this.headerScreen = str;
            this.locationBanner = nVar;
            this.upsell = mobileOrderCartUpSellModel;
            this.footer = mobileOrderCartFooterModel;
            this.editModeEnabled = z2;
            this.emptyScreenCopy = mobileOrderCartEmptyCopy;
            this.inventoryCheckDialog = mobileOrderInventoryCheckDialogModel;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit _init_$lambda$0(MobileOrderCartItemModel mobileOrderCartItemModel, int i) {
            Intrinsics.checkNotNullParameter(mobileOrderCartItemModel, "<unused var>");
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit _init_$lambda$1(MobileOrderCartItemModel mobileOrderCartItemModel) {
            Intrinsics.checkNotNullParameter(mobileOrderCartItemModel, "it");
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit _init_$lambda$2(MobileOrderCartItemModel mobileOrderCartItemModel, kp.e eVar) {
            Intrinsics.checkNotNullParameter(mobileOrderCartItemModel, "<unused var>");
            Intrinsics.checkNotNullParameter(eVar, "<unused var>");
            return Unit.INSTANCE;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ MobileOrderCartState copy$default(MobileOrderCartState mobileOrderCartState, boolean z, List list, Function2 function2, Function1 function1, Function2 function3, String str, com.disney.wdpro.fnb.commons.compose.ui.components.location.n nVar, MobileOrderCartUpSellModel mobileOrderCartUpSellModel, MobileOrderCartFooterModel mobileOrderCartFooterModel, boolean z2, MobileOrderCartEmptyCopy mobileOrderCartEmptyCopy, MobileOrderInventoryCheckDialogModel mobileOrderInventoryCheckDialogModel, int i, Object obj) {
            if ((i & 1) != 0) {
                z = mobileOrderCartState.loading;
            }
            if ((i & 2) != 0) {
                list = mobileOrderCartState.items;
            }
            if ((i & 4) != 0) {
                function2 = mobileOrderCartState.onQuantityChanged;
            }
            if ((i & 8) != 0) {
                function1 = mobileOrderCartState.onRemoveCartItem;
            }
            if ((i & 16) != 0) {
                function3 = mobileOrderCartState.onEditCartItem;
            }
            if ((i & 32) != 0) {
                str = mobileOrderCartState.headerScreen;
            }
            if ((i & 64) != 0) {
                nVar = mobileOrderCartState.locationBanner;
            }
            if ((i & 128) != 0) {
                mobileOrderCartUpSellModel = mobileOrderCartState.upsell;
            }
            if ((i & 256) != 0) {
                mobileOrderCartFooterModel = mobileOrderCartState.footer;
            }
            if ((i & 512) != 0) {
                z2 = mobileOrderCartState.editModeEnabled;
            }
            if ((i & 1024) != 0) {
                mobileOrderCartEmptyCopy = mobileOrderCartState.emptyScreenCopy;
            }
            if ((i & 2048) != 0) {
                mobileOrderInventoryCheckDialogModel = mobileOrderCartState.inventoryCheckDialog;
            }
            MobileOrderCartEmptyCopy mobileOrderCartEmptyCopy2 = mobileOrderCartEmptyCopy;
            MobileOrderInventoryCheckDialogModel mobileOrderInventoryCheckDialogModel2 = mobileOrderInventoryCheckDialogModel;
            MobileOrderCartFooterModel mobileOrderCartFooterModel2 = mobileOrderCartFooterModel;
            boolean z3 = z2;
            com.disney.wdpro.fnb.commons.compose.ui.components.location.n nVar2 = nVar;
            MobileOrderCartUpSellModel mobileOrderCartUpSellModel2 = mobileOrderCartUpSellModel;
            Function2 function4 = function3;
            String str2 = str;
            return mobileOrderCartState.copy(z, list, function2, function1, function4, str2, nVar2, mobileOrderCartUpSellModel2, mobileOrderCartFooterModel2, z3, mobileOrderCartEmptyCopy2, mobileOrderInventoryCheckDialogModel2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getLoading() {
            return this.loading;
        }

        /* JADX INFO: renamed from: component10, reason: from getter */
        public final boolean getEditModeEnabled() {
            return this.editModeEnabled;
        }

        @NotNull
        /* JADX INFO: renamed from: component11, reason: from getter */
        public final MobileOrderCartEmptyCopy getEmptyScreenCopy() {
            return this.emptyScreenCopy;
        }

        @Nullable
        /* JADX INFO: renamed from: component12, reason: from getter */
        public final MobileOrderInventoryCheckDialogModel getInventoryCheckDialog() {
            return this.inventoryCheckDialog;
        }

        @NotNull
        public final List<MobileOrderCartItemModel> component2() {
            return this.items;
        }

        @NotNull
        public final Function2<MobileOrderCartItemModel, Integer, Unit> component3() {
            return this.onQuantityChanged;
        }

        @NotNull
        public final Function1<MobileOrderCartItemModel, Unit> component4() {
            return this.onRemoveCartItem;
        }

        @NotNull
        public final Function2<MobileOrderCartItemModel, kp.e, Unit> component5() {
            return this.onEditCartItem;
        }

        @NotNull
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getHeaderScreen() {
            return this.headerScreen;
        }

        @NotNull
        /* JADX INFO: renamed from: component7, reason: from getter */
        public final com.disney.wdpro.fnb.commons.compose.ui.components.location.n getLocationBanner() {
            return this.locationBanner;
        }

        @Nullable
        /* JADX INFO: renamed from: component8, reason: from getter */
        public final MobileOrderCartUpSellModel getUpsell() {
            return this.upsell;
        }

        @Nullable
        /* JADX INFO: renamed from: component9, reason: from getter */
        public final MobileOrderCartFooterModel getFooter() {
            return this.footer;
        }

        @NotNull
        public final MobileOrderCartState copy(boolean loading, @NotNull List<MobileOrderCartItemModel> items, @NotNull Function2<? super MobileOrderCartItemModel, ? super Integer, Unit> onQuantityChanged, @NotNull Function1<? super MobileOrderCartItemModel, Unit> onRemoveCartItem, @NotNull Function2<? super MobileOrderCartItemModel, ? super kp.e, Unit> onEditCartItem, @NotNull String headerScreen, @NotNull com.disney.wdpro.fnb.commons.compose.ui.components.location.n locationBanner, @Nullable MobileOrderCartUpSellModel upsell, @Nullable MobileOrderCartFooterModel footer, boolean editModeEnabled, @NotNull MobileOrderCartEmptyCopy emptyScreenCopy, @Nullable MobileOrderInventoryCheckDialogModel inventoryCheckDialog) {
            Intrinsics.checkNotNullParameter(items, "items");
            Intrinsics.checkNotNullParameter(onQuantityChanged, "onQuantityChanged");
            Intrinsics.checkNotNullParameter(onRemoveCartItem, "onRemoveCartItem");
            Intrinsics.checkNotNullParameter(onEditCartItem, "onEditCartItem");
            Intrinsics.checkNotNullParameter(headerScreen, "headerScreen");
            Intrinsics.checkNotNullParameter(locationBanner, "locationBanner");
            Intrinsics.checkNotNullParameter(emptyScreenCopy, "emptyScreenCopy");
            return new MobileOrderCartState(loading, items, onQuantityChanged, onRemoveCartItem, onEditCartItem, headerScreen, locationBanner, upsell, footer, editModeEnabled, emptyScreenCopy, inventoryCheckDialog);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MobileOrderCartState)) {
                return false;
            }
            MobileOrderCartState mobileOrderCartState = (MobileOrderCartState) other;
            return this.loading == mobileOrderCartState.loading && Intrinsics.areEqual(this.items, mobileOrderCartState.items) && Intrinsics.areEqual(this.onQuantityChanged, mobileOrderCartState.onQuantityChanged) && Intrinsics.areEqual(this.onRemoveCartItem, mobileOrderCartState.onRemoveCartItem) && Intrinsics.areEqual(this.onEditCartItem, mobileOrderCartState.onEditCartItem) && Intrinsics.areEqual(this.headerScreen, mobileOrderCartState.headerScreen) && Intrinsics.areEqual(this.locationBanner, mobileOrderCartState.locationBanner) && Intrinsics.areEqual(this.upsell, mobileOrderCartState.upsell) && Intrinsics.areEqual(this.footer, mobileOrderCartState.footer) && this.editModeEnabled == mobileOrderCartState.editModeEnabled && Intrinsics.areEqual(this.emptyScreenCopy, mobileOrderCartState.emptyScreenCopy) && Intrinsics.areEqual(this.inventoryCheckDialog, mobileOrderCartState.inventoryCheckDialog);
        }

        public final boolean getEditModeEnabled() {
            return this.editModeEnabled;
        }

        @NotNull
        public final MobileOrderCartEmptyCopy getEmptyScreenCopy() {
            return this.emptyScreenCopy;
        }

        @Nullable
        public final MobileOrderCartFooterModel getFooter() {
            return this.footer;
        }

        @NotNull
        public final String getHeaderScreen() {
            return this.headerScreen;
        }

        @Nullable
        public final MobileOrderInventoryCheckDialogModel getInventoryCheckDialog() {
            return this.inventoryCheckDialog;
        }

        @NotNull
        public final List<MobileOrderCartItemModel> getItems() {
            return this.items;
        }

        public final boolean getLoading() {
            return this.loading;
        }

        @NotNull
        public final com.disney.wdpro.fnb.commons.compose.ui.components.location.n getLocationBanner() {
            return this.locationBanner;
        }

        @NotNull
        public final Function2<MobileOrderCartItemModel, kp.e, Unit> getOnEditCartItem() {
            return this.onEditCartItem;
        }

        @NotNull
        public final Function2<MobileOrderCartItemModel, Integer, Unit> getOnQuantityChanged() {
            return this.onQuantityChanged;
        }

        @NotNull
        public final Function1<MobileOrderCartItemModel, Unit> getOnRemoveCartItem() {
            return this.onRemoveCartItem;
        }

        @Nullable
        public final MobileOrderCartUpSellModel getUpsell() {
            return this.upsell;
        }

        public int hashCode() {
            int iHashCode = ((((((((((((Boolean.hashCode(this.loading) * 31) + this.items.hashCode()) * 31) + this.onQuantityChanged.hashCode()) * 31) + this.onRemoveCartItem.hashCode()) * 31) + this.onEditCartItem.hashCode()) * 31) + this.headerScreen.hashCode()) * 31) + this.locationBanner.hashCode()) * 31;
            MobileOrderCartUpSellModel mobileOrderCartUpSellModel = this.upsell;
            int iHashCode2 = (iHashCode + (mobileOrderCartUpSellModel == null ? 0 : mobileOrderCartUpSellModel.hashCode())) * 31;
            MobileOrderCartFooterModel mobileOrderCartFooterModel = this.footer;
            int iHashCode3 = (((((iHashCode2 + (mobileOrderCartFooterModel == null ? 0 : mobileOrderCartFooterModel.hashCode())) * 31) + Boolean.hashCode(this.editModeEnabled)) * 31) + this.emptyScreenCopy.hashCode()) * 31;
            MobileOrderInventoryCheckDialogModel mobileOrderInventoryCheckDialogModel = this.inventoryCheckDialog;
            return iHashCode3 + (mobileOrderInventoryCheckDialogModel != null ? mobileOrderInventoryCheckDialogModel.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "MobileOrderCartState(loading=" + this.loading + ", items=" + this.items + ", onQuantityChanged=" + this.onQuantityChanged + ", onRemoveCartItem=" + this.onRemoveCartItem + ", onEditCartItem=" + this.onEditCartItem + ", headerScreen=" + this.headerScreen + ", locationBanner=" + this.locationBanner + ", upsell=" + this.upsell + ", footer=" + this.footer + ", editModeEnabled=" + this.editModeEnabled + ", emptyScreenCopy=" + this.emptyScreenCopy + ", inventoryCheckDialog=" + this.inventoryCheckDialog + ")";
        }

        public /* synthetic */ MobileOrderCartState(boolean z, List list, Function2 function2, Function1 function1, Function2 function3, String str, com.disney.wdpro.fnb.commons.compose.ui.components.location.n nVar, MobileOrderCartUpSellModel mobileOrderCartUpSellModel, MobileOrderCartFooterModel mobileOrderCartFooterModel, boolean z2, MobileOrderCartEmptyCopy mobileOrderCartEmptyCopy, MobileOrderInventoryCheckDialogModel mobileOrderInventoryCheckDialogModel, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? false : z, (i & 2) != 0 ? CollectionsKt.emptyList() : list, (i & 4) != 0 ? new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.p
                public final Object invoke(Object obj, Object obj2) {
                    return MobileOrderCartViewModel.MobileOrderCartState._init_$lambda$0((MobileOrderCartItemModel) obj, ((Integer) obj2).intValue());
                }
            } : function2, (i & 8) != 0 ? new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.q
                public final Object invoke(Object obj) {
                    return MobileOrderCartViewModel.MobileOrderCartState._init_$lambda$1((MobileOrderCartItemModel) obj);
                }
            } : function1, (i & 16) != 0 ? new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.r
                public final Object invoke(Object obj, Object obj2) {
                    return MobileOrderCartViewModel.MobileOrderCartState._init_$lambda$2((MobileOrderCartItemModel) obj, (kp.e) obj2);
                }
            } : function3, (i & 32) != 0 ? FetchHomeLocationsUseCaseImpl.EMPTY_STRING : str, (i & 64) != 0 ? new com.disney.wdpro.fnb.commons.compose.ui.components.location.n((String) null, (String) null, (String) null, false, (com.disney.wdpro.fnb.commons.compose.ui.components.location.o) null, 31, (DefaultConstructorMarker) null) : nVar, (i & 128) != 0 ? null : mobileOrderCartUpSellModel, (i & 256) != 0 ? null : mobileOrderCartFooterModel, (i & 512) != 0 ? false : z2, mobileOrderCartEmptyCopy, (i & 2048) != 0 ? null : mobileOrderInventoryCheckDialogModel);
        }
    }
}
