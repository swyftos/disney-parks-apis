package com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.presentation;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.transition.Fade;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.compose.ui.platform.ComposeView;
import androidx.lifecycle.m0;
import androidx.lifecycle.v1;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.fnb.commons.k;
import com.disney.wdpro.fnb.commons.util.ViewModelExtKt;
import com.disney.wdpro.fnb.commons.util.t;
import com.disney.wdpro.fnb.commons.views.ViewExtKt;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.common.OppActionsActivity;
import com.disney.wdpro.opp.dine.common.OppSession;
import com.disney.wdpro.opp.dine.data.services.order.model.CartEntry;
import com.disney.wdpro.opp.dine.data.services.order.model.MenuProduct;
import com.disney.wdpro.opp.dine.databinding.OppDineCartFragmentBinding;
import com.disney.wdpro.opp.dine.mvvm.core.fragment.MobileOrderBuyFlowFragment;
import com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.presentation.adapter.CartUpsellDA;
import com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.presentation.adapter.DinePlanCartFooterDA;
import com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.presentation.adapter.DinePlanCartViewAdapter;
import com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.presentation.adapter.DinePlanCartWarningBannerDA;
import com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.presentation.adapter.EmptyCartDA;
import com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.presentation.adapter.model.CartUpsellRecyclerModel;
import com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.presentation.adapter.model.DinePlanCartViewModel;
import com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.presentation.adapter.model.DinePlanCartWarningRecyclerModel;
import com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.presentation.di.MobileOrderDinePlanCartFragmentSubComponent;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.inventory_check.monitoring.MobileOrderInventoryCheckEventRecorder;
import com.disney.wdpro.opp.dine.mvvm.inventory_check.presentation.components.MobileOrderInventoryCheckDialogKt;
import com.disney.wdpro.opp.dine.mvvm.inventory_check.presentation.components.MobileOrderInventoryCheckDialogModel;
import com.disney.wdpro.opp.dine.mvvm.product.presentation.ProductNavigationListener;
import com.disney.wdpro.opp.dine.ui.SnowballOnlySlideOutAnimation;
import com.disney.wdpro.opp.dine.ui.cart.adapter.da.BasePromoLineItemDA;
import com.disney.wdpro.opp.dine.ui.cart.adapter.da.DinePlanCartItemFooterBaseDA;
import com.disney.wdpro.opp.dine.ui.cart.adapter.da.DinePlanCartItemModifyDA;
import com.disney.wdpro.opp.dine.ui.cart.adapter.decorator.StickyFooterItemDecoration;
import com.disney.wdpro.opp.dine.ui.model.CouponPair;
import com.disney.wdpro.opp.dine.ui.model.DinePlanCartItemModifyRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.MenuProductWrapper;
import com.disney.wdpro.opp.dine.ui.util.ViewExtensionKt;
import com.disney.wdpro.opp.dine.util.AccessibilityUtil;
import com.disney.wdpro.opp.dine.util.OppDineUtils;
import com.disney.wdpro.support.widget.Loader;
import java.util.HashMap;
import java.util.List;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u0086\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0017\u0018\u0000 \u0094\u00012\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u00072\u00020\b:\u0004\u0095\u0001\u0094\u0001B\u0007¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\nJ\u000f\u0010\u0011\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0011\u0010\nJ\u000f\u0010\u0012\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0012\u0010\nJ\u000f\u0010\u0013\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0013\u0010\nJ\u000f\u0010\u0014\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0014\u0010\nJ)\u0010\u001b\u001a\u00020\r2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0019\u0010\u001f\u001a\u00020\r2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0019\u0010#\u001a\u00020\r2\b\u0010\"\u001a\u0004\u0018\u00010!H\u0002¢\u0006\u0004\b#\u0010$J\u0017\u0010'\u001a\u00020\r2\u0006\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\rH\u0002¢\u0006\u0004\b)\u0010\nJA\u0010/\u001a\u00020\r2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2&\u0010.\u001a\"\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020,\u0018\u00010*j\u0010\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020,\u0018\u0001`-H\u0002¢\u0006\u0004\b/\u00100J#\u00102\u001a\u00020\r2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\b\u0001\u00101\u001a\u00020\u0017H\u0002¢\u0006\u0004\b2\u00103J\u0017\u00106\u001a\u00020\r2\u0006\u00105\u001a\u000204H\u0002¢\u0006\u0004\b6\u00107J\u000f\u00108\u001a\u00020\rH\u0002¢\u0006\u0004\b8\u0010\nJ!\u0010=\u001a\u00020\r2\u0006\u0010:\u001a\u0002092\b\u0010<\u001a\u0004\u0018\u00010;H\u0016¢\u0006\u0004\b=\u0010>J\u000f\u0010?\u001a\u00020\rH\u0016¢\u0006\u0004\b?\u0010\nJ\u0017\u0010@\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b@\u0010AJ\u0019\u0010B\u001a\u00020\r2\b\u0010<\u001a\u0004\u0018\u00010;H\u0016¢\u0006\u0004\bB\u0010CJ\u0019\u0010D\u001a\u00020\r2\b\u0010<\u001a\u0004\u0018\u00010;H\u0016¢\u0006\u0004\bD\u0010CJ-\u0010I\u001a\u0004\u0018\u0001092\u0006\u0010F\u001a\u00020E2\b\u0010H\u001a\u0004\u0018\u00010G2\b\u0010<\u001a\u0004\u0018\u00010;H\u0016¢\u0006\u0004\bI\u0010JJ\u000f\u0010K\u001a\u00020\rH\u0016¢\u0006\u0004\bK\u0010\nJ\u000f\u0010L\u001a\u00020\rH\u0016¢\u0006\u0004\bL\u0010\nJ'\u0010P\u001a\u00020\r2\u0006\u0010M\u001a\u00020+2\u0006\u0010N\u001a\u00020\u00172\u0006\u0010O\u001a\u00020\u0019H\u0004¢\u0006\u0004\bP\u0010QJ\u0017\u0010S\u001a\u00020\r2\u0006\u00105\u001a\u00020RH\u0004¢\u0006\u0004\bS\u0010TJ\u0019\u0010V\u001a\u00020\r2\b\u00105\u001a\u0004\u0018\u00010UH\u0004¢\u0006\u0004\bV\u0010WJ\u000f\u0010X\u001a\u00020\rH\u0004¢\u0006\u0004\bX\u0010\nJ\u0017\u0010Z\u001a\u00020\r2\u0006\u0010Y\u001a\u00020RH\u0004¢\u0006\u0004\bZ\u0010TJ\u000f\u0010[\u001a\u00020\rH\u0016¢\u0006\u0004\b[\u0010\nJ\u000f\u0010\\\u001a\u00020\rH\u0016¢\u0006\u0004\b\\\u0010\nJ\u000f\u0010]\u001a\u00020\rH\u0016¢\u0006\u0004\b]\u0010\nJ\u000f\u0010^\u001a\u00020\rH\u0016¢\u0006\u0004\b^\u0010\nJ\u0017\u0010`\u001a\u00020\r2\u0006\u0010_\u001a\u00020+H\u0016¢\u0006\u0004\b`\u0010aJ\u0019\u0010d\u001a\u00020\r2\b\u0010c\u001a\u0004\u0018\u00010bH\u0016¢\u0006\u0004\bd\u0010eJ\u0017\u0010g\u001a\u00020\r2\u0006\u00105\u001a\u00020fH\u0016¢\u0006\u0004\bg\u0010hJ\u0017\u0010i\u001a\u00020\r2\u0006\u00105\u001a\u00020fH\u0016¢\u0006\u0004\bi\u0010hJ\u000f\u0010j\u001a\u00020\rH\u0016¢\u0006\u0004\bj\u0010\nJ\u0019\u0010l\u001a\u00020\r2\b\u0010k\u001a\u0004\u0018\u00010+H\u0016¢\u0006\u0004\bl\u0010aR\u0016\u0010n\u001a\u00020m8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bn\u0010oR\u0016\u0010q\u001a\u00020p8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bq\u0010rR\u0018\u0010t\u001a\u0004\u0018\u00010s8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bt\u0010uR\u0018\u0010w\u001a\u0004\u0018\u00010v8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bw\u0010xR\u0016\u0010y\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\by\u0010zR\u0016\u0010|\u001a\u00020{8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b|\u0010}R\u0019\u0010\u007f\u001a\u0004\u0018\u00010~8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u007f\u0010\u0080\u0001R\u001a\u0010\u0082\u0001\u001a\u00030\u0081\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0082\u0001\u0010\u0083\u0001R\u001c\u0010\u0085\u0001\u001a\u0005\u0018\u00010\u0084\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0085\u0001\u0010\u0086\u0001R1\u0010\u0089\u0001\u001a\n\u0012\u0005\u0012\u00030\u0088\u00010\u0087\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u0089\u0001\u0010\u008a\u0001\u001a\u0006\b\u008b\u0001\u0010\u008c\u0001\"\u0006\b\u008d\u0001\u0010\u008e\u0001R!\u0010\u0093\u0001\u001a\u00030\u0088\u00018DX\u0084\u0084\u0002¢\u0006\u0010\n\u0006\b\u008f\u0001\u0010\u0090\u0001\u001a\u0006\b\u0091\u0001\u0010\u0092\u0001¨\u0006\u0096\u0001"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/MobileOrderDinePlanCartFragment;", "Lcom/disney/wdpro/opp/dine/mvvm/core/fragment/MobileOrderBuyFlowFragment;", "Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/adapter/EmptyCartDA$EmptyCartViewActions;", "Lcom/disney/wdpro/opp/dine/ui/cart/adapter/da/DinePlanCartItemFooterBaseDA$CartItemFooterViewActions;", "Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/adapter/CartUpsellDA$CartUpsellItemActions;", "Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/adapter/DinePlanCartFooterDA$Listener;", "Lcom/disney/wdpro/opp/dine/ui/cart/adapter/da/DinePlanCartItemModifyDA$Listener;", "Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/adapter/DinePlanCartWarningBannerDA$Listener;", "Lcom/disney/wdpro/opp/dine/ui/cart/adapter/da/BasePromoLineItemDA$ActionListener;", "<init>", "()V", "Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/MobileOrderDinePlanCartViewModel$DinePlanCartEvents;", "event", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "handleCartEvents", "(Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/MobileOrderDinePlanCartViewModel$DinePlanCartEvents;)V", "setUpRecyclerView", "initCartViewAdapter", "initFadeRecyclerViewItems", "releaseResources", "hideLoader", "Landroid/content/Context;", "context", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "cartSize", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "isInEditMode", "announceForAccessibility", "(Landroid/content/Context;IZ)V", "Lcom/disney/wdpro/opp/dine/data/services/order/model/CartEntry;", "cartEntry", "goToEditProductInCart", "(Lcom/disney/wdpro/opp/dine/data/services/order/model/CartEntry;)V", "Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/adapter/model/CartUpsellRecyclerModel;", "cartUpsellRecyclerModel", "displayUpsell", "(Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/adapter/model/CartUpsellRecyclerModel;)V", "Lcom/disney/wdpro/opp/dine/ui/model/MenuProductWrapper;", "menuProductWrapper", "goToProductScreenForUpsell", "(Lcom/disney/wdpro/opp/dine/ui/model/MenuProductWrapper;)V", "navigateToReviewAndPurchase", "Ljava/util/HashMap;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "Lcom/disney/wdpro/opp/dine/ui/model/CouponPair;", "Lkotlin/collections/HashMap;", "dinePlanMap", "navigateToDinePlanOptions", "(Lcom/disney/wdpro/opp/dine/data/services/order/model/CartEntry;Ljava/util/HashMap;)V", "resId", "setRecyclerViewBackgroundColor", "(Landroid/content/Context;I)V", "Lcom/disney/wdpro/opp/dine/mvvm/inventory_check/presentation/components/MobileOrderInventoryCheckDialogModel;", "model", "displayInventoryCheckDialog", "(Lcom/disney/wdpro/opp/dine/mvvm/inventory_check/presentation/components/MobileOrderInventoryCheckDialogModel;)V", "hideHalfStackDialog", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onResume", "onAttach", "(Landroid/content/Context;)V", "onCreate", "(Landroid/os/Bundle;)V", "onActivityCreated", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onStart", "onStop", "header", "size", "isEditMode", "displayCartSize", "(Ljava/lang/String;IZ)V", "Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/adapter/model/DinePlanCartViewModel;", "displayCartDetails", "(Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/adapter/model/DinePlanCartViewModel;)V", "Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/adapter/model/DinePlanCartWarningRecyclerModel;", "displayMissOutBanner", "(Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/adapter/model/DinePlanCartWarningRecyclerModel;)V", "displayLoader", "cartViewModel", "displayEditMode", "onModifyButtonClicked", "onReviewOrderButtonClicked", "onAddMoreItemsClicked", "onClickViewMenu", "cartEntryId", "onChangeDiningPlanClicked", "(Ljava/lang/String;)V", "Lcom/disney/wdpro/opp/dine/data/services/order/model/MenuProduct;", "product", "onUpsellItemClicked", "(Lcom/disney/wdpro/opp/dine/data/services/order/model/MenuProduct;)V", "Lcom/disney/wdpro/opp/dine/ui/model/DinePlanCartItemModifyRecyclerModel;", "onEditProductClicked", "(Lcom/disney/wdpro/opp/dine/ui/model/DinePlanCartItemModifyRecyclerModel;)V", "onDeleteProductClicked", "onAddItemButtonClicked", "promotionId", "onSeeOfferDetails", "Lcom/disney/wdpro/opp/dine/databinding/OppDineCartFragmentBinding;", "binding", "Lcom/disney/wdpro/opp/dine/databinding/OppDineCartFragmentBinding;", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/adapter/DinePlanCartViewAdapter;", "cartViewAdapter", "Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/adapter/DinePlanCartViewAdapter;", "Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/MobileOrderDinePlanCartFragment$Listener;", "listener", "Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/MobileOrderDinePlanCartFragment$Listener;", "delayToShowEditMode", "I", "Lcom/disney/wdpro/support/widget/Loader;", "loader", "Lcom/disney/wdpro/support/widget/Loader;", "Lcom/disney/wdpro/support/recyclerview/fade/c;", "fadeRecyclerViewItems", "Lcom/disney/wdpro/support/recyclerview/fade/c;", "Landroidx/compose/ui/platform/ComposeView;", "halfStackDialog", "Landroidx/compose/ui/platform/ComposeView;", "Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/di/MobileOrderDinePlanCartFragmentSubComponent;", "component", "Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/di/MobileOrderDinePlanCartFragmentSubComponent;", "Lcom/disney/wdpro/fnb/commons/k;", "Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/MobileOrderDinePlanCartViewModel;", "viewModelFactory", "Lcom/disney/wdpro/fnb/commons/k;", "getViewModelFactory", "()Lcom/disney/wdpro/fnb/commons/k;", "setViewModelFactory", "(Lcom/disney/wdpro/fnb/commons/k;)V", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/MobileOrderDinePlanCartViewModel;", "viewModel", "Companion", "Listener", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMobileOrderDinePlanCartFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MobileOrderDinePlanCartFragment.kt\ncom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/MobileOrderDinePlanCartFragment\n+ 2 ViewModelExt.kt\ncom/disney/wdpro/fnb/commons/util/ViewModelExtKt\n+ 3 ViewModelExt.kt\ncom/disney/wdpro/fnb/commons/util/ViewModelExtKt$getViewModel$1\n*L\n1#1,572:1\n65#2,2:573\n50#2:575\n67#2:576\n34#2,3:577\n37#2:581\n34#3:580\n*S KotlinDebug\n*F\n+ 1 MobileOrderDinePlanCartFragment.kt\ncom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/MobileOrderDinePlanCartFragment\n*L\n97#1:573,2\n97#1:575\n97#1:576\n89#1:577,3\n89#1:581\n89#1:580\n*E\n"})
public class MobileOrderDinePlanCartFragment extends MobileOrderBuyFlowFragment implements EmptyCartDA.EmptyCartViewActions, DinePlanCartItemFooterBaseDA.CartItemFooterViewActions, CartUpsellDA.CartUpsellItemActions, DinePlanCartFooterDA.Listener, DinePlanCartItemModifyDA.Listener, DinePlanCartWarningBannerDA.Listener, BasePromoLineItemDA.ActionListener {
    private static final long DISPLAY_MISS_OUT_BANNER_DELAY = 1000;

    @NotNull
    private static final String KEY_SHOW_ERROR_ON_INITIALIZATION = "KEY_SHOW_ERROR_ON_INITIALIZATION";

    @NotNull
    private static final String KEY_USE_DINE_PLAN_FLOW = "KEY_USE_DINE_PLAN_FLOW";

    @NotNull
    private static final String TAG;
    private OppDineCartFragmentBinding binding;

    @Nullable
    private DinePlanCartViewAdapter cartViewAdapter;

    @Nullable
    private MobileOrderDinePlanCartFragmentSubComponent component;
    private int delayToShowEditMode;

    @Nullable
    private com.disney.wdpro.support.recyclerview.fade.c fadeRecyclerViewItems;
    private ComposeView halfStackDialog;

    @Nullable
    private Listener listener;
    private Loader loader;
    private RecyclerView recyclerView;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel = t.a(new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.presentation.b
        public final Object invoke() {
            return MobileOrderDinePlanCartFragment.viewModel_delegate$lambda$0(this.a);
        }
    });

    @Inject
    public k<MobileOrderDinePlanCartViewModel> viewModelFactory;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u0011\u0010\t\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/MobileOrderDinePlanCartFragment$Companion;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "()V", "DISPLAY_MISS_OUT_BANNER_DELAY", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, MobileOrderDinePlanCartFragment.KEY_SHOW_ERROR_ON_INITIALIZATION, FetchHomeLocationsUseCaseImpl.EMPTY_STRING, MobileOrderDinePlanCartFragment.KEY_USE_DINE_PLAN_FLOW, "TAG", "getTAG", "()Ljava/lang/String;", "newInstance", "Lcom/disney/wdpro/aligator/FragmentNavigationEntry;", "showErrorMessageOnInitialization", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "oppSession", "Lcom/disney/wdpro/opp/dine/common/OppSession;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final String getTAG() {
            return MobileOrderDinePlanCartFragment.TAG;
        }

        @Nullable
        public final FragmentNavigationEntry newInstance(boolean showErrorMessageOnInitialization, @NotNull OppSession oppSession) {
            Intrinsics.checkNotNullParameter(oppSession, "oppSession");
            MobileOrderDinePlanCartFragment mobileOrderDinePlanCartFragment = new MobileOrderDinePlanCartFragment();
            Fade fade = new Fade(1);
            fade.setDuration(MobileOrderDinePlanCartFragment.DISPLAY_MISS_OUT_BANNER_DELAY);
            mobileOrderDinePlanCartFragment.setEnterTransition(fade);
            Bundle bundle = new Bundle();
            bundle.putBoolean(MobileOrderDinePlanCartFragment.KEY_SHOW_ERROR_ON_INITIALIZATION, showErrorMessageOnInitialization);
            bundle.putBoolean(MobileOrderDinePlanCartFragment.KEY_USE_DINE_PLAN_FLOW, oppSession.getDinePlanStatus().hasDinePlan());
            mobileOrderDinePlanCartFragment.setArguments(bundle);
            return new FragmentNavigationEntry.b(mobileOrderDinePlanCartFragment).withAnimations(new SnowballOnlySlideOutAnimation()).p(getTAG()).k();
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0005H&J:\u0010\u0006\u001a\u00020\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\b2&\u0010\t\u001a\"\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0018\u00010\nj\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0018\u0001`\rH&J\b\u0010\u000e\u001a\u00020\u0005H&J\u0012\u0010\u000f\u001a\u00020\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\bH&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0010À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/MobileOrderDinePlanCartFragment$Listener;", "Lcom/disney/wdpro/opp/dine/mvvm/product/presentation/ProductNavigationListener;", "getDinePlanCartSubComponent", "Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/di/MobileOrderDinePlanCartFragmentSubComponent;", "goToMenuScreenFromCart", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "goToDinePlanOptionsScreen", "cartEntry", "Lcom/disney/wdpro/opp/dine/data/services/order/model/CartEntry;", "dinePlanMap", "Ljava/util/HashMap;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "Lcom/disney/wdpro/opp/dine/ui/model/CouponPair;", "Lkotlin/collections/HashMap;", "goToReviewAndPurchaseScreen", "goToEditProductInCart", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface Listener extends ProductNavigationListener {
        @NotNull
        MobileOrderDinePlanCartFragmentSubComponent getDinePlanCartSubComponent();

        void goToDinePlanOptionsScreen(@Nullable CartEntry cartEntry, @Nullable HashMap<String, CouponPair> dinePlanMap);

        void goToEditProductInCart(@Nullable CartEntry cartEntry);

        void goToMenuScreenFromCart();

        void goToReviewAndPurchaseScreen();
    }

    static {
        String simpleName = MobileOrderDinePlanCartFragment.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        TAG = simpleName;
    }

    private final void announceForAccessibility(Context context, int cartSize, boolean isInEditMode) {
        if (AccessibilityUtil.isAccessibilityManagerEnabled(context)) {
            com.disney.wdpro.support.accessibility.d dVar = new com.disney.wdpro.support.accessibility.d(context);
            View view = null;
            Resources resources = context != null ? context.getResources() : null;
            if (!isInEditMode) {
                dVar.m(resources != null ? resources.getString(R.string.opp_dine_cart_fragment_header) : null);
                dVar.f(resources != null ? resources.getQuantityString(R.plurals.opp_dine_cart_item_count_text, cartSize, Integer.valueOf(cartSize)) : null);
                View view2 = this.recyclerView;
                if (view2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                } else {
                    view = view2;
                }
                view.announceForAccessibility(dVar.p());
                return;
            }
            dVar.k(R.string.opp_dine_accessibility_modify_order_notification).f(resources != null ? resources.getQuantityString(R.plurals.opp_dine_cart_item_count_text, cartSize, Integer.valueOf(cartSize)) : null);
            View view3 = this.recyclerView;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                view3 = null;
            }
            view3.announceForAccessibility(dVar.p());
            View view4 = this.recyclerView;
            if (view4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            } else {
                view = view4;
            }
            view.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.presentation.MobileOrderDinePlanCartFragment.announceForAccessibility.1
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public void onGlobalLayout() {
                    View childAt;
                    DinePlanCartViewAdapter dinePlanCartViewAdapter = MobileOrderDinePlanCartFragment.this.cartViewAdapter;
                    View view5 = null;
                    if (dinePlanCartViewAdapter != null) {
                        ViewGroup viewGroup = MobileOrderDinePlanCartFragment.this.recyclerView;
                        if (viewGroup == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                            viewGroup = null;
                        }
                        childAt = viewGroup.getChildAt(dinePlanCartViewAdapter.getFirstProductPosition());
                    } else {
                        childAt = null;
                    }
                    if (childAt != null) {
                        childAt.requestFocus();
                        AccessibilityUtil.sendAccessibilityFocusedEventDelayed(childAt);
                    }
                    View view6 = MobileOrderDinePlanCartFragment.this.recyclerView;
                    if (view6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                    } else {
                        view5 = view6;
                    }
                    view5.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void displayEditMode$lambda$0(MobileOrderDinePlanCartFragment mobileOrderDinePlanCartFragment, DinePlanCartViewModel dinePlanCartViewModel) {
        Context context = mobileOrderDinePlanCartFragment.getContext();
        if (mobileOrderDinePlanCartFragment.cartViewAdapter == null || context == null) {
            return;
        }
        int totalCartSize = dinePlanCartViewModel.getTotalCartSize();
        boolean z = totalCartSize > 0;
        mobileOrderDinePlanCartFragment.setRecyclerViewBackgroundColor(context, z ? R.color.sb_line_gray : R.color.white);
        DinePlanCartViewAdapter dinePlanCartViewAdapter = mobileOrderDinePlanCartFragment.cartViewAdapter;
        if (dinePlanCartViewAdapter != null) {
            dinePlanCartViewAdapter.showEditMode(dinePlanCartViewModel);
        }
        if (z) {
            mobileOrderDinePlanCartFragment.announceForAccessibility(context, totalCartSize, true);
        }
        mobileOrderDinePlanCartFragment.hideLoader();
    }

    private final void displayInventoryCheckDialog(MobileOrderInventoryCheckDialogModel model) {
        hideLoader();
        ComposeView composeView = this.halfStackDialog;
        if (composeView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("halfStackDialog");
            composeView = null;
        }
        MobileOrderInventoryCheckDialogKt.displayInventoryCheckHalfStackDialog(composeView, model, new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.presentation.c
            public final Object invoke(Object obj) {
                return MobileOrderDinePlanCartFragment.displayInventoryCheckDialog$lambda$0(this.a, (MobileOrderInventoryCheckDialogModel) obj);
            }
        }, new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.presentation.d
            public final Object invoke(Object obj) {
                return MobileOrderDinePlanCartFragment.displayInventoryCheckDialog$lambda$1(this.a, (MobileOrderInventoryCheckDialogModel) obj);
            }
        }, new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.presentation.e
            public final Object invoke(Object obj, Object obj2) {
                return MobileOrderDinePlanCartFragment.displayInventoryCheckDialog$lambda$2(this.a, (MobileOrderInventoryCheckDialogModel) obj, ((Boolean) obj2).booleanValue());
            }
        }, new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.presentation.f
            public final Object invoke(Object obj) {
                return MobileOrderDinePlanCartFragment.displayInventoryCheckDialog$lambda$3(this.a, (MobileOrderInventoryCheckEventRecorder.InventoryCheckHalfStackAction) obj);
            }
        });
        enableScreenNavigationActions();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit displayInventoryCheckDialog$lambda$0(MobileOrderDinePlanCartFragment mobileOrderDinePlanCartFragment, MobileOrderInventoryCheckDialogModel mobileOrderInventoryCheckDialogModel) {
        Intrinsics.checkNotNullParameter(mobileOrderInventoryCheckDialogModel, "modelDialog");
        mobileOrderDinePlanCartFragment.hideHalfStackDialog();
        mobileOrderDinePlanCartFragment.getViewModel().trackAnalyticsInventoryCheckDialogDismissed(mobileOrderInventoryCheckDialogModel, false);
        mobileOrderDinePlanCartFragment.getViewModel().onReviewOrderButtonClicked();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit displayInventoryCheckDialog$lambda$1(MobileOrderDinePlanCartFragment mobileOrderDinePlanCartFragment, MobileOrderInventoryCheckDialogModel mobileOrderInventoryCheckDialogModel) {
        Intrinsics.checkNotNullParameter(mobileOrderInventoryCheckDialogModel, "modelDialog");
        mobileOrderDinePlanCartFragment.hideHalfStackDialog();
        mobileOrderDinePlanCartFragment.onAddMoreItemsClicked();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit displayInventoryCheckDialog$lambda$2(MobileOrderDinePlanCartFragment mobileOrderDinePlanCartFragment, MobileOrderInventoryCheckDialogModel mobileOrderInventoryCheckDialogModel, boolean z) {
        Intrinsics.checkNotNullParameter(mobileOrderInventoryCheckDialogModel, "modelDialog");
        mobileOrderDinePlanCartFragment.getViewModel().trackAnalyticsInventoryCheckDialogDismissed(mobileOrderInventoryCheckDialogModel, z);
        mobileOrderDinePlanCartFragment.hideHalfStackDialog();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit displayInventoryCheckDialog$lambda$3(MobileOrderDinePlanCartFragment mobileOrderDinePlanCartFragment, MobileOrderInventoryCheckEventRecorder.InventoryCheckHalfStackAction inventoryCheckHalfStackAction) {
        Intrinsics.checkNotNullParameter(inventoryCheckHalfStackAction, "action");
        mobileOrderDinePlanCartFragment.getViewModel().recordInventoryCheckHalfStackEvent(inventoryCheckHalfStackAction.getAction());
        return Unit.INSTANCE;
    }

    private final void displayUpsell(CartUpsellRecyclerModel cartUpsellRecyclerModel) {
        DinePlanCartViewAdapter dinePlanCartViewAdapter = this.cartViewAdapter;
        if (dinePlanCartViewAdapter != null) {
            dinePlanCartViewAdapter.displayUpsellItem(cartUpsellRecyclerModel);
        }
    }

    private final void goToEditProductInCart(CartEntry cartEntry) {
        Listener listener = this.listener;
        if (listener != null) {
            listener.goToEditProductInCart(cartEntry);
        }
    }

    private final void goToProductScreenForUpsell(MenuProductWrapper menuProductWrapper) {
        Listener listener = this.listener;
        if (listener != null) {
            listener.goToProductScreen(menuProductWrapper);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void handleCartEvents(MobileOrderDinePlanCartViewModel.DinePlanCartEvents event) throws NoWhenBranchMatchedException {
        if (event != null) {
            if (event instanceof MobileOrderDinePlanCartViewModel.DinePlanCartEvents.DisplayCartDetails) {
                hideLoader();
                MobileOrderDinePlanCartViewModel.DinePlanCartEvents.DisplayCartDetails displayCartDetails = (MobileOrderDinePlanCartViewModel.DinePlanCartEvents.DisplayCartDetails) event;
                if (displayCartDetails.getIsEditMode()) {
                    displayEditMode(displayCartDetails.getViewModel());
                } else {
                    displayCartDetails(displayCartDetails.getViewModel());
                }
                displayCartSize(displayCartDetails.getHeader().getHeader(), displayCartDetails.getHeader().getCartSize(), displayCartDetails.getHeader().isInEditMode());
                MobileOrderInventoryCheckDialogModel dialogModel = displayCartDetails.getDialogModel();
                if (dialogModel != null) {
                    displayInventoryCheckDialog(dialogModel);
                    return;
                }
                return;
            }
            if (Intrinsics.areEqual(event, MobileOrderDinePlanCartViewModel.DinePlanCartEvents.HideLoader.INSTANCE)) {
                hideLoader();
                return;
            }
            if (event instanceof MobileOrderDinePlanCartViewModel.DinePlanCartEvents.ShowLoader) {
                displayLoader();
                return;
            }
            if (event instanceof MobileOrderDinePlanCartViewModel.DinePlanCartEvents.ShowErrorBanner) {
                hideLoader();
                displayErrorBanner(((MobileOrderDinePlanCartViewModel.DinePlanCartEvents.ShowErrorBanner) event).getModel());
                return;
            }
            if (Intrinsics.areEqual(event, MobileOrderDinePlanCartViewModel.DinePlanCartEvents.NavigateToOrderSummary.INSTANCE)) {
                navigateToReviewAndPurchase();
                return;
            }
            if (event instanceof MobileOrderDinePlanCartViewModel.DinePlanCartEvents.GoToEditProduct) {
                goToEditProductInCart(((MobileOrderDinePlanCartViewModel.DinePlanCartEvents.GoToEditProduct) event).getCartEntry());
                return;
            }
            if (event instanceof MobileOrderDinePlanCartViewModel.DinePlanCartEvents.GoToDinePlanOptions) {
                MobileOrderDinePlanCartViewModel.DinePlanCartEvents.GoToDinePlanOptions goToDinePlanOptions = (MobileOrderDinePlanCartViewModel.DinePlanCartEvents.GoToDinePlanOptions) event;
                navigateToDinePlanOptions(goToDinePlanOptions.getCartEntry(), goToDinePlanOptions.getCouponMap());
            } else if (event instanceof MobileOrderDinePlanCartViewModel.DinePlanCartEvents.DisplayCartUpsell) {
                displayUpsell(((MobileOrderDinePlanCartViewModel.DinePlanCartEvents.DisplayCartUpsell) event).getModel());
            } else {
                if (!(event instanceof MobileOrderDinePlanCartViewModel.DinePlanCartEvents.GoToUpsellProductScreen)) {
                    throw new NoWhenBranchMatchedException();
                }
                goToProductScreenForUpsell(((MobileOrderDinePlanCartViewModel.DinePlanCartEvents.GoToUpsellProductScreen) event).getModel());
            }
        }
    }

    private final void hideHalfStackDialog() {
        ComposeView composeView = this.halfStackDialog;
        if (composeView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("halfStackDialog");
            composeView = null;
        }
        com.disney.wdpro.fnb.commons.util.g.a(composeView);
    }

    private final void hideLoader() {
        View view = this.loader;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loader");
            view = null;
        }
        ViewExtensionKt.setAsInvisible(view);
        initFadeRecyclerViewItems();
        com.disney.wdpro.support.recyclerview.fade.c cVar = this.fadeRecyclerViewItems;
        if (cVar != null) {
            cVar.b();
        }
    }

    private final void initCartViewAdapter() {
        if (this.cartViewAdapter == null) {
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            this.cartViewAdapter = new DinePlanCartViewAdapter(contextRequireContext, this, this, this, this, this, this, this);
        }
    }

    private final void initFadeRecyclerViewItems() {
        if (this.fadeRecyclerViewItems == null) {
            RecyclerView recyclerView = this.recyclerView;
            if (recyclerView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                recyclerView = null;
            }
            this.fadeRecyclerViewItems = new com.disney.wdpro.support.recyclerview.fade.c(recyclerView, this.cartViewAdapter);
        }
    }

    private final void navigateToDinePlanOptions(CartEntry cartEntry, HashMap<String, CouponPair> dinePlanMap) {
        Listener listener = this.listener;
        if (listener != null) {
            listener.goToDinePlanOptionsScreen(cartEntry, dinePlanMap);
        }
    }

    private final void navigateToReviewAndPurchase() {
        hideLoader();
        Listener listener = this.listener;
        if (listener != null) {
            listener.goToReviewAndPurchaseScreen();
        }
    }

    private final void releaseResources() {
        View view = this.loader;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loader");
            view = null;
        }
        ViewExtensionKt.setAsGone(view);
        RecyclerView recyclerView = this.recyclerView;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView = null;
        }
        ViewExtensionKt.clear(recyclerView);
        this.fadeRecyclerViewItems = null;
    }

    private final void setRecyclerViewBackgroundColor(Context context, int resId) {
        if (context == null) {
            return;
        }
        View view = this.recyclerView;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            view = null;
        }
        view.setBackgroundColor(androidx.core.content.a.getColor(context, resId));
    }

    private final void setUpRecyclerView() {
        RecyclerView recyclerView = this.recyclerView;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView = null;
        }
        recyclerView.setAdapter(this.cartViewAdapter);
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
        recyclerView.setItemAnimator(new androidx.recyclerview.widget.g() { // from class: com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.presentation.MobileOrderDinePlanCartFragment$setUpRecyclerView$1$1
            public void onAddFinished(final RecyclerView.g0 holder) {
                super/*androidx.recyclerview.widget.y*/.onAddFinished(holder);
                final MobileOrderDinePlanCartFragment mobileOrderDinePlanCartFragment = this.this$0;
                new Runnable() { // from class: com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.presentation.MobileOrderDinePlanCartFragment$setUpRecyclerView$1$1$onAddFinished$1
                    @Override // java.lang.Runnable
                    public void run() {
                        RecyclerView.g0 g0Var = holder;
                        if (g0Var instanceof DinePlanCartWarningBannerDA.CartWarningBannerViewHolder) {
                            ((DinePlanCartWarningBannerDA.CartWarningBannerViewHolder) g0Var).animateIcon();
                            DinePlanCartViewAdapter dinePlanCartViewAdapter = mobileOrderDinePlanCartFragment.cartViewAdapter;
                            if (dinePlanCartViewAdapter != null) {
                                dinePlanCartViewAdapter.notifyCartFooterChanged();
                            }
                        }
                    }
                };
            }
        });
        recyclerView.addItemDecoration(new StickyFooterItemDecoration());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MobileOrderDinePlanCartViewModel viewModel_delegate$lambda$0(MobileOrderDinePlanCartFragment mobileOrderDinePlanCartFragment) {
        return (MobileOrderDinePlanCartViewModel) v1.d(mobileOrderDinePlanCartFragment, mobileOrderDinePlanCartFragment.getViewModelFactory()).a(MobileOrderDinePlanCartViewModel.class);
    }

    protected final void displayCartDetails(@NotNull DinePlanCartViewModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        setRecyclerViewBackgroundColor(getContext(), model.getTotalCartSize() == 0 ? R.color.white : R.color.sb_line_gray);
        DinePlanCartViewAdapter dinePlanCartViewAdapter = this.cartViewAdapter;
        if (dinePlanCartViewAdapter != null) {
            dinePlanCartViewAdapter.setCartDetails(model);
        }
        displayMissOutBanner(model.getCartWarningRecyclerModel());
    }

    protected final void displayCartSize(@NotNull String header, int size, boolean isEditMode) {
        Intrinsics.checkNotNullParameter(header, "header");
        OppActionsActivity oppActions = getOppActions();
        if (oppActions != null) {
            CharSequence myOrdersHeaderContentDescription = OppDineUtils.getMyOrdersHeaderContentDescription(getContext(), size);
            Intrinsics.checkNotNullExpressionValue(myOrdersHeaderContentDescription, "getMyOrdersHeaderContentDescription(...)");
            oppActions.setHeaderTitle(header, myOrdersHeaderContentDescription);
        }
        if (isEditMode) {
            return;
        }
        announceForAccessibility(getContext(), size, false);
    }

    protected final void displayEditMode(@NotNull final DinePlanCartViewModel cartViewModel) {
        Intrinsics.checkNotNullParameter(cartViewModel, "cartViewModel");
        View view = this.recyclerView;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            view = null;
        }
        view.postDelayed(new Runnable() { // from class: com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.presentation.a
            @Override // java.lang.Runnable
            public final void run() {
                MobileOrderDinePlanCartFragment.displayEditMode$lambda$0(this.a, cartViewModel);
            }
        }, this.delayToShowEditMode);
    }

    protected final void displayLoader() {
        setRecyclerViewBackgroundColor(getContext(), R.color.white);
        initFadeRecyclerViewItems();
        com.disney.wdpro.support.recyclerview.fade.c cVar = this.fadeRecyclerViewItems;
        View view = null;
        if (cVar != null) {
            cVar.a((List) null, true, true);
        }
        View view2 = this.loader;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loader");
        } else {
            view = view2;
        }
        ViewExtKt.j(view);
    }

    protected final void displayMissOutBanner(@Nullable final DinePlanCartWarningRecyclerModel model) {
        if (model == null) {
            return;
        }
        if (model.getIsShowWithAnimation()) {
            View view = this.recyclerView;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                view = null;
            }
            view.postDelayed(new Runnable() { // from class: com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.presentation.MobileOrderDinePlanCartFragment.displayMissOutBanner.1
                @Override // java.lang.Runnable
                public void run() {
                    if (MobileOrderDinePlanCartFragment.this.cartViewAdapter != null) {
                        RecyclerView recyclerView = MobileOrderDinePlanCartFragment.this.recyclerView;
                        if (recyclerView == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                            recyclerView = null;
                        }
                        LinearLayoutManager layoutManager = recyclerView.getLayoutManager();
                        DinePlanCartWarningRecyclerModel dinePlanCartWarningRecyclerModel = model;
                        boolean z = false;
                        if (layoutManager != null && layoutManager.findFirstVisibleItemPosition() == 0) {
                            z = true;
                        }
                        dinePlanCartWarningRecyclerModel.setShowWithAnimation(z);
                        DinePlanCartViewAdapter dinePlanCartViewAdapter = MobileOrderDinePlanCartFragment.this.cartViewAdapter;
                        if (dinePlanCartViewAdapter != null) {
                            dinePlanCartViewAdapter.showDontMissOutBanner(model);
                        }
                    }
                }
            }, DISPLAY_MISS_OUT_BANNER_DELAY);
            return;
        }
        DinePlanCartViewAdapter dinePlanCartViewAdapter = this.cartViewAdapter;
        if (dinePlanCartViewAdapter == null || dinePlanCartViewAdapter == null) {
            return;
        }
        dinePlanCartViewAdapter.showDontMissOutBanner(model);
    }

    @NotNull
    protected final MobileOrderDinePlanCartViewModel getViewModel() {
        return (MobileOrderDinePlanCartViewModel) this.viewModel.getValue();
    }

    @NotNull
    public final k<MobileOrderDinePlanCartViewModel> getViewModelFactory() {
        k<MobileOrderDinePlanCartViewModel> kVar = this.viewModelFactory;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        Bundle arguments;
        super.onActivityCreated(savedInstanceState);
        OppActionsActivity oppActions = getOppActions();
        if (oppActions != null) {
            oppActions.removeAllHeaderRightViews();
        }
        getViewModel().init();
        Bundle arguments2 = getArguments();
        if (arguments2 == null || !arguments2.containsKey(KEY_SHOW_ERROR_ON_INITIALIZATION) || (arguments = getArguments()) == null || !arguments.getBoolean(KEY_SHOW_ERROR_ON_INITIALIZATION)) {
            return;
        }
        Bundle arguments3 = getArguments();
        if (arguments3 != null) {
            arguments3.remove(KEY_SHOW_ERROR_ON_INITIALIZATION);
        }
        getViewModel().handleErrorOnInitialization();
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.presentation.adapter.DinePlanCartWarningBannerDA.Listener
    public void onAddItemButtonClicked() {
        Listener listener = this.listener;
        if (listener != null) {
            listener.goToMenuScreenFromCart();
        }
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.presentation.adapter.DinePlanCartFooterDA.Listener
    public void onAddMoreItemsClicked() {
        Listener listener = this.listener;
        if (listener != null) {
            listener.goToMenuScreenFromCart();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.opp.dine.mvvm.core.fragment.MobileOrderBuyFlowFragment, com.disney.wdpro.opp.dine.mvvm.core.fragment.MobileOrderBaseFragment
    public void onAttach(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        if (!(context instanceof Listener)) {
            throw new IllegalStateException("Activity must implement MobileOrderDinePlanCartFragment.Listener");
        }
        this.listener = (Listener) context;
    }

    public void onChangeDiningPlanClicked(@NotNull String cartEntryId) {
        Intrinsics.checkNotNullParameter(cartEntryId, "cartEntryId");
        getViewModel().onChangeDiningPlanClicked(cartEntryId);
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.presentation.adapter.EmptyCartDA.EmptyCartViewActions
    public void onClickViewMenu() {
        getViewModel().trackActionViewMenu();
        Listener listener = this.listener;
        if (listener != null) {
            listener.goToMenuScreenFromCart();
        }
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.delayToShowEditMode = getResources().getInteger(R.integer.opp_dine_cart_loader_delay_milliseconds);
        Listener listener = this.listener;
        MobileOrderDinePlanCartFragmentSubComponent dinePlanCartSubComponent = listener != null ? listener.getDinePlanCartSubComponent() : null;
        this.component = dinePlanCartSubComponent;
        if (dinePlanCartSubComponent != null) {
            dinePlanCartSubComponent.inject(this);
        }
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        OppDineCartFragmentBinding oppDineCartFragmentBindingInflate = OppDineCartFragmentBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(oppDineCartFragmentBindingInflate, "inflate(...)");
        this.binding = oppDineCartFragmentBindingInflate;
        if (oppDineCartFragmentBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            oppDineCartFragmentBindingInflate = null;
        }
        return oppDineCartFragmentBindingInflate.getRoot();
    }

    public void onDeleteProductClicked(@NotNull DinePlanCartItemModifyRecyclerModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        getViewModel().deleteProduct(model);
    }

    public void onEditProductClicked(@NotNull DinePlanCartItemModifyRecyclerModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        getViewModel().onEditProduct(model);
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.presentation.adapter.DinePlanCartFooterDA.Listener
    public void onModifyButtonClicked() {
        getViewModel().onModifyButtonClicked();
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.core.fragment.MobileOrderBaseFragment
    public void onResume() {
        super.onResume();
        if (getViewModel().shouldRunCartOptimizationOnResume()) {
            getViewModel().init();
        } else {
            MobileOrderDinePlanCartViewModel.buildAndShowCart$default(getViewModel(), false, null, 3, null);
        }
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.presentation.adapter.DinePlanCartFooterDA.Listener
    public void onReviewOrderButtonClicked() {
        displayLoader();
        getViewModel().onReviewOrderButtonClicked();
    }

    public void onSeeOfferDetails(@Nullable String promotionId) {
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.core.fragment.MobileOrderBaseFragment
    public void onStart() {
        setUpRecyclerView();
        initFadeRecyclerViewItems();
        super.onStart();
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.core.fragment.MobileOrderBaseFragment
    public void onStop() {
        releaseResources();
        super.onStop();
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.presentation.adapter.CartUpsellDA.CartUpsellItemActions
    public void onUpsellItemClicked(@Nullable MenuProduct product) {
        getViewModel().onUpsellItemClicked(product);
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        getLifecycle().a(getViewModel());
        m0<MobileOrderDinePlanCartViewModel.DinePlanCartEvents> cartEvents = getViewModel().getCartEvents();
        ViewModelExtKt.a(this, cartEvents);
        cartEvents.observe(this, new MobileOrderDinePlanCartFragment$inlined$sam$i$androidx_lifecycle_Observer$0(new Function1<MobileOrderDinePlanCartViewModel.DinePlanCartEvents, Unit>() { // from class: com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.presentation.MobileOrderDinePlanCartFragment$onViewCreated$$inlined$reObserve$1
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            public /* bridge */ /* synthetic */ Object invoke(Object obj) throws NoWhenBranchMatchedException {
                m112invoke((MobileOrderDinePlanCartViewModel.DinePlanCartEvents) obj);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m112invoke(MobileOrderDinePlanCartViewModel.DinePlanCartEvents dinePlanCartEvents) throws NoWhenBranchMatchedException {
                this.$receiver$inlined.handleCartEvents(dinePlanCartEvents);
            }
        }));
        initCartViewAdapter();
        OppDineCartFragmentBinding oppDineCartFragmentBinding = this.binding;
        OppDineCartFragmentBinding oppDineCartFragmentBinding2 = null;
        if (oppDineCartFragmentBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            oppDineCartFragmentBinding = null;
        }
        View view2 = oppDineCartFragmentBinding.oppDineRecyclerCart;
        Intrinsics.checkNotNullExpressionValue(view2, "oppDineRecyclerCart");
        this.recyclerView = view2;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            view2 = null;
        }
        view2.setImportantForAccessibility(1);
        OppDineCartFragmentBinding oppDineCartFragmentBinding3 = this.binding;
        if (oppDineCartFragmentBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            oppDineCartFragmentBinding3 = null;
        }
        Loader loader = oppDineCartFragmentBinding3.oppCartLoader;
        Intrinsics.checkNotNullExpressionValue(loader, "oppCartLoader");
        this.loader = loader;
        OppDineCartFragmentBinding oppDineCartFragmentBinding4 = this.binding;
        if (oppDineCartFragmentBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            oppDineCartFragmentBinding2 = oppDineCartFragmentBinding4;
        }
        ComposeView composeView = oppDineCartFragmentBinding2.cartHalfStackDialog;
        Intrinsics.checkNotNullExpressionValue(composeView, "cartHalfStackDialog");
        this.halfStackDialog = composeView;
    }

    public final void setViewModelFactory(@NotNull k<MobileOrderDinePlanCartViewModel> kVar) {
        Intrinsics.checkNotNullParameter(kVar, "<set-?>");
        this.viewModelFactory = kVar;
    }
}
