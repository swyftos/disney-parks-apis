package com.disney.wdpro.opp.dine.mvvm.my_orders.presentation;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.lifecycle.m0;
import androidx.lifecycle.v1;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.fnb.commons.k;
import com.disney.wdpro.fnb.commons.util.ViewModelExtKt;
import com.disney.wdpro.fnb.commons.util.t;
import com.disney.wdpro.fnb.commons.views.ViewExtKt;
import com.disney.wdpro.opp.dine.common.OppActionsActivity;
import com.disney.wdpro.opp.dine.common.view.OppErrorView;
import com.disney.wdpro.opp.dine.common.view.OppErrorViewBuilder;
import com.disney.wdpro.opp.dine.data.services.order.model.OppOrder;
import com.disney.wdpro.opp.dine.databinding.OppDineMyOrdersFragmentBinding;
import com.disney.wdpro.opp.dine.mvvm.core.fragment.MobileOrderBaseFragment;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.my_orders.di.MobileOrderMyOrdersFragmentSubcomponent;
import com.disney.wdpro.opp.dine.mvvm.my_orders.presentation.adapter.MyOrdersCardViewHolder;
import com.disney.wdpro.opp.dine.mvvm.my_orders.presentation.adapter.MyOrdersCardWithStatusAndBarDA;
import com.disney.wdpro.opp.dine.mvvm.my_orders.presentation.adapter.MyOrdersLandingAdapter;
import com.disney.wdpro.opp.dine.mvvm.my_orders.presentation.adapter.MyOrdersViewModelWrapper;
import com.disney.wdpro.opp.dine.mvvm.my_orders.presentation.adapter.NewOrderButtonDA;
import com.disney.wdpro.opp.dine.mvvm.my_orders.presentation.adapter.OrdersListEmptyDA;
import com.disney.wdpro.opp.dine.mvvm.my_orders.presentation.decorators.MyOrdersVerticalSpaceItemDecoration;
import com.disney.wdpro.opp.dine.mvvm.my_orders.presentation.model.MyOrderRecyclerModel;
import com.disney.wdpro.opp.dine.util.OppDineViewUtils;
import com.disney.wdpro.profile_ui.R;
import com.disney.wdpro.support.bottombar.b0;
import com.disney.wdpro.support.dialog.ErrorBannerFragment;
import com.disney.wdpro.support.dialog.c;
import com.disney.wdpro.support.widget.SnowballHeader;
import com.google.common.base.s;
import java.util.List;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000à\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0007\u0018\u0000 z2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u0006:\u0002{zB\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\bJ\u000f\u0010\u000b\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\bJ\u0019\u0010\u000e\u001a\u00020\t2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0012\u001a\u00020\t2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0014\u0010\bJ\u000f\u0010\u0015\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0015\u0010\bJ\u0017\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001e\u0010\u001dJ\u001f\u0010\"\u001a\u00020\t2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u001fH\u0002¢\u0006\u0004\b\"\u0010#J\u0019\u0010&\u001a\u00020\t2\b\b\u0001\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b&\u0010'J\u001f\u0010+\u001a\u00020\t2\u0006\u0010)\u001a\u00020(2\u0006\u0010*\u001a\u00020(H\u0002¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\tH\u0002¢\u0006\u0004\b-\u0010\bJ\u000f\u0010.\u001a\u00020\tH\u0002¢\u0006\u0004\b.\u0010\bJ1\u0010&\u001a\u00020\t2\u0006\u0010/\u001a\u00020(2\u000e\u00101\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u0001002\b\u00102\u001a\u0004\u0018\u00010(H\u0002¢\u0006\u0004\b&\u00103J\u000f\u00104\u001a\u00020\tH\u0002¢\u0006\u0004\b4\u0010\bJ\u0017\u00106\u001a\u00020\t2\u0006\u00105\u001a\u00020(H\u0002¢\u0006\u0004\b6\u00107J\u000f\u00108\u001a\u00020\tH\u0002¢\u0006\u0004\b8\u0010\bJ\u0017\u0010;\u001a\u00020\t2\u0006\u0010:\u001a\u000209H\u0016¢\u0006\u0004\b;\u0010<J\u0019\u0010?\u001a\u00020\t2\b\u0010>\u001a\u0004\u0018\u00010=H\u0016¢\u0006\u0004\b?\u0010@J+\u0010F\u001a\u00020E2\u0006\u0010B\u001a\u00020A2\b\u0010D\u001a\u0004\u0018\u00010C2\b\u0010>\u001a\u0004\u0018\u00010=H\u0016¢\u0006\u0004\bF\u0010GJ!\u0010I\u001a\u00020\t2\u0006\u0010H\u001a\u00020E2\b\u0010>\u001a\u0004\u0018\u00010=H\u0016¢\u0006\u0004\bI\u0010JJ\u0017\u0010L\u001a\u00020\t2\u0006\u0010K\u001a\u00020=H\u0016¢\u0006\u0004\bL\u0010@J\u0017\u0010M\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\bM\u0010\u001dJ\u0019\u0010N\u001a\u00020\t2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\bN\u0010\u001dJ\u000f\u0010O\u001a\u00020\tH\u0016¢\u0006\u0004\bO\u0010\bJ\u0015\u0010Q\u001a\b\u0012\u0004\u0012\u00020E0PH\u0016¢\u0006\u0004\bQ\u0010RR\u0018\u0010T\u001a\u0004\u0018\u00010S8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010UR(\u0010X\u001a\b\u0012\u0004\u0012\u00020W0V8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bX\u0010Y\u001a\u0004\bZ\u0010[\"\u0004\b\\\u0010]R\u001b\u0010b\u001a\u00020W8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b^\u0010_\u001a\u0004\b`\u0010aR\u0016\u0010d\u001a\u00020c8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bd\u0010eR\u0018\u0010g\u001a\u0004\u0018\u00010f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bg\u0010hR\u0018\u0010i\u001a\u0004\u0018\u00010E8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bi\u0010jR\u0018\u0010l\u001a\u0004\u0018\u00010k8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bl\u0010mR\u0018\u0010o\u001a\u0004\u0018\u00010n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bo\u0010pR\u0018\u0010r\u001a\u0004\u0018\u00010q8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\br\u0010sR\u0016\u0010u\u001a\u00020t8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bu\u0010vR\u0016\u0010x\u001a\u00020w8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bx\u0010y¨\u0006|"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/MobileOrderMyOrdersFragment;", "Lcom/disney/wdpro/opp/dine/mvvm/core/fragment/MobileOrderBaseFragment;", "Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/adapter/MyOrdersCardWithStatusAndBarDA$Listener;", "Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/adapter/MyOrdersCardViewHolder$Listener;", "Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/adapter/OrdersListEmptyDA$OrderListEmptyViewActions;", "Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/adapter/NewOrderButtonDA$NewOrderButtonActions;", "Lcom/disney/wdpro/support/bottombar/b0;", "<init>", "()V", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "checkAndAddPlusButtonToHeader", "initObservers", "Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/MobileOrderMyOrdersViewModel$MobileOrderMyOrdersState;", "state", "handleScreenStates", "(Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/MobileOrderMyOrdersViewModel$MobileOrderMyOrdersState;)V", "Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/MobileOrderMyOrdersViewModel$MobileOrderMyOrdersEvent;", "event", "handleScreenEvents", "(Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/MobileOrderMyOrdersViewModel$MobileOrderMyOrdersEvent;)V", "displayLoader", "hideLoader", "Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/adapter/MyOrdersViewModelWrapper;", "myOrdersViewModelWrapper", "showMyOrders", "(Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/adapter/MyOrdersViewModelWrapper;)V", "Lcom/disney/wdpro/opp/dine/data/services/order/model/OppOrder;", "oppOrder", "showOrderDetail", "(Lcom/disney/wdpro/opp/dine/data/services/order/model/OppOrder;)V", "showOrderDetailAndTransitionToBeingPrepared", "Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/model/MyOrderRecyclerModel;", "oldRecyclerModel", "newRecyclerModel", "updateOrderCard", "(Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/model/MyOrderRecyclerModel;Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/model/MyOrderRecyclerModel;)V", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "errorRes", "displayErrorBanner", "(I)V", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "title", "message", "showErrorView", "(Ljava/lang/String;Ljava/lang/String;)V", "hideErrorView", "navigateToFacilities", "errorInfo", "Lkotlin/Function0;", "onRetry", "errorTitle", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Ljava/lang/String;)V", "performReadyForPickUpVibration", "header", "showHeader", "(Ljava/lang/String;)V", "checkShowErrorBanner", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "outState", "onSaveInstanceState", "onImHereClicked", "onCardClicked", "onClickCreateNewOrder", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "getInsetTargetViews", "()Ljava/util/List;", "Lcom/disney/wdpro/opp/dine/mvvm/my_orders/di/MobileOrderMyOrdersFragmentSubcomponent;", "component", "Lcom/disney/wdpro/opp/dine/mvvm/my_orders/di/MobileOrderMyOrdersFragmentSubcomponent;", "Lcom/disney/wdpro/fnb/commons/k;", "Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/MobileOrderMyOrdersViewModel;", "viewModelFactory", "Lcom/disney/wdpro/fnb/commons/k;", "getViewModelFactory", "()Lcom/disney/wdpro/fnb/commons/k;", "setViewModelFactory", "(Lcom/disney/wdpro/fnb/commons/k;)V", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/MobileOrderMyOrdersViewModel;", "viewModel", "Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/MobileOrderMyOrdersFragment$Listener;", "listener", "Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/MobileOrderMyOrdersFragment$Listener;", "Landroidx/recyclerview/widget/RecyclerView;", "myOrdersRecyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "loader", "Landroid/view/View;", "Lcom/disney/wdpro/opp/dine/common/view/OppErrorView;", "errorView", "Lcom/disney/wdpro/opp/dine/common/view/OppErrorView;", "Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/adapter/MyOrdersLandingAdapter;", "adapter", "Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/adapter/MyOrdersLandingAdapter;", "Landroid/widget/ImageView;", "plusButton", "Landroid/widget/ImageView;", "Lcom/disney/wdpro/opp/dine/databinding/OppDineMyOrdersFragmentBinding;", "binding", "Lcom/disney/wdpro/opp/dine/databinding/OppDineMyOrdersFragmentBinding;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "errorBannerAlreadyShown", "Z", "Companion", "Listener", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMobileOrderMyOrdersFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MobileOrderMyOrdersFragment.kt\ncom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/MobileOrderMyOrdersFragment\n+ 2 ViewModelExt.kt\ncom/disney/wdpro/fnb/commons/util/ViewModelExtKt\n+ 3 ViewModelExt.kt\ncom/disney/wdpro/fnb/commons/util/ViewModelExtKt$getViewModel$1\n*L\n1#1,348:1\n65#2,2:349\n50#2:351\n67#2:352\n65#2,2:353\n50#2:355\n67#2:356\n34#2,3:357\n37#2:361\n34#3:360\n*S KotlinDebug\n*F\n+ 1 MobileOrderMyOrdersFragment.kt\ncom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/MobileOrderMyOrdersFragment\n*L\n116#1:349,2\n116#1:351\n116#1:352\n117#1:353,2\n117#1:355\n117#1:356\n68#1:357,3\n68#1:361\n68#1:360\n*E\n"})
public final class MobileOrderMyOrdersFragment extends MobileOrderBaseFragment implements MyOrdersCardWithStatusAndBarDA.Listener, MyOrdersCardViewHolder.Listener, OrdersListEmptyDA.OrderListEmptyViewActions, NewOrderButtonDA.NewOrderButtonActions, b0 {

    @NotNull
    private static final String ARG_ERROR_MSG_TO_SHOW = "ErrorMessageToShow";

    @NotNull
    private static final String BANNER_TAG = "MyOrdersLandingFragmentErrorBannerTag";

    @NotNull
    private static final String KEY_ERROR_MSG_SHOWN = "ERROR_MSG_SHOWN";

    @Nullable
    private MyOrdersLandingAdapter adapter;
    private OppDineMyOrdersFragmentBinding binding;

    @Nullable
    private MobileOrderMyOrdersFragmentSubcomponent component;
    private boolean errorBannerAlreadyShown;

    @Nullable
    private OppErrorView errorView;
    private Listener listener;

    @Nullable
    private View loader;

    @Nullable
    private RecyclerView myOrdersRecyclerView;

    @Nullable
    private ImageView plusButton;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel = t.a(new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.my_orders.presentation.a
        public final Object invoke() {
            return MobileOrderMyOrdersFragment.viewModel_delegate$lambda$0(this.a);
        }
    });

    @Inject
    public k<MobileOrderMyOrdersViewModel> viewModelFactory;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\r\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0007¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0010¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/MobileOrderMyOrdersFragment$Companion;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "()V", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "clearHistory", "Lcom/disney/wdpro/aligator/NavigationEntry$b;", "customAnimations", "Lcom/disney/wdpro/aligator/FragmentNavigationEntry;", "createNavigationEntry", "(ZLcom/disney/wdpro/aligator/NavigationEntry$b;)Lcom/disney/wdpro/aligator/FragmentNavigationEntry;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "errorMessage", "createNavigationEntryWithErrorMessage", "(Ljava/lang/String;)Lcom/disney/wdpro/aligator/FragmentNavigationEntry;", "BANNER_TAG", "Ljava/lang/String;", "ARG_ERROR_MSG_TO_SHOW", "KEY_ERROR_MSG_SHOWN", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ FragmentNavigationEntry createNavigationEntry$default(Companion companion, boolean z, NavigationEntry.b bVar, int i, Object obj) {
            if ((i & 1) != 0) {
                z = false;
            }
            if ((i & 2) != 0) {
                bVar = null;
            }
            return companion.createNavigationEntry(z, bVar);
        }

        @JvmStatic
        @JvmOverloads
        @NotNull
        public final FragmentNavigationEntry createNavigationEntry() {
            return createNavigationEntry$default(this, false, null, 3, null);
        }

        @JvmStatic
        @NotNull
        public final FragmentNavigationEntry createNavigationEntryWithErrorMessage(@Nullable String errorMessage) {
            Bundle bundle = new Bundle();
            bundle.putString(MobileOrderMyOrdersFragment.ARG_ERROR_MSG_TO_SHOW, errorMessage);
            MobileOrderMyOrdersFragment mobileOrderMyOrdersFragment = new MobileOrderMyOrdersFragment();
            mobileOrderMyOrdersFragment.setArguments(bundle);
            FragmentNavigationEntry fragmentNavigationEntryK = new FragmentNavigationEntry.b(mobileOrderMyOrdersFragment).m().withLoginCheck().k();
            Intrinsics.checkNotNullExpressionValue(fragmentNavigationEntryK, "build(...)");
            return fragmentNavigationEntryK;
        }

        private Companion() {
        }

        @JvmStatic
        @JvmOverloads
        @NotNull
        public final FragmentNavigationEntry createNavigationEntry(boolean z) {
            return createNavigationEntry$default(this, z, null, 2, null);
        }

        @JvmStatic
        @JvmOverloads
        @NotNull
        public final FragmentNavigationEntry createNavigationEntry(boolean clearHistory, @Nullable NavigationEntry.b customAnimations) {
            FragmentNavigationEntry.b bVarWithLoginCheck = new FragmentNavigationEntry.b(new MobileOrderMyOrdersFragment()).m().withLoginCheck();
            if (clearHistory) {
                bVarWithLoginCheck.l();
            }
            if (customAnimations != null) {
                bVarWithLoginCheck.withAnimations(customAnimations);
            }
            FragmentNavigationEntry fragmentNavigationEntryK = bVarWithLoginCheck.k();
            Intrinsics.checkNotNullExpressionValue(fragmentNavigationEntryK, "build(...)");
            return fragmentNavigationEntryK;
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH&J\u0012\u0010\n\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH&J\b\u0010\u000b\u001a\u00020\u0007H&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\fÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/MobileOrderMyOrdersFragment$Listener;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "mobileOrderMyOrdersFragmentSubcomponent", "Lcom/disney/wdpro/opp/dine/mvvm/my_orders/di/MobileOrderMyOrdersFragmentSubcomponent;", "getMobileOrderMyOrdersFragmentSubcomponent", "()Lcom/disney/wdpro/opp/dine/mvvm/my_orders/di/MobileOrderMyOrdersFragmentSubcomponent;", "navigateToOrderDetailFragment", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "oppOrder", "Lcom/disney/wdpro/opp/dine/data/services/order/model/OppOrder;", "navigateToOrderDetailFragmentAndTransitionToBeingPrepared", "navigateToFacilitiesScreenFromOrdersListScreen", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface Listener {
        @NotNull
        MobileOrderMyOrdersFragmentSubcomponent getMobileOrderMyOrdersFragmentSubcomponent();

        void navigateToFacilitiesScreenFromOrdersListScreen();

        void navigateToOrderDetailFragment(@Nullable OppOrder oppOrder);

        void navigateToOrderDetailFragmentAndTransitionToBeingPrepared(@Nullable OppOrder oppOrder);
    }

    private final void checkAndAddPlusButtonToHeader() {
        OppActionsActivity oppActions = getOppActions();
        SnowballHeader snowballHeader = oppActions != null ? oppActions.getSnowballHeader() : null;
        if (snowballHeader == null || snowballHeader.getRightViewContainer().findViewById(R.id.show_add_a_card_cta_btn) != null) {
            return;
        }
        ImageView plusIcon = OppDineViewUtils.getPlusIcon(getContext(), new View.OnClickListener() { // from class: com.disney.wdpro.opp.dine.mvvm.my_orders.presentation.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MobileOrderMyOrdersFragment.checkAndAddPlusButtonToHeader$lambda$0(this.a, view);
            }
        });
        this.plusButton = plusIcon;
        snowballHeader.addRightView(plusIcon);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void checkAndAddPlusButtonToHeader$lambda$0(MobileOrderMyOrdersFragment mobileOrderMyOrdersFragment, View view) {
        mobileOrderMyOrdersFragment.getViewModel().navigateToFacilities();
    }

    private final void checkShowErrorBanner() {
        Bundle arguments = getArguments();
        if (arguments == null || !arguments.containsKey(ARG_ERROR_MSG_TO_SHOW)) {
            return;
        }
        getViewModel().showErrorBannerWithError(arguments.getInt(ARG_ERROR_MSG_TO_SHOW));
    }

    @JvmStatic
    @JvmOverloads
    @NotNull
    public static final FragmentNavigationEntry createNavigationEntry() {
        return INSTANCE.createNavigationEntry();
    }

    @JvmStatic
    @NotNull
    public static final FragmentNavigationEntry createNavigationEntryWithErrorMessage(@Nullable String str) {
        return INSTANCE.createNavigationEntryWithErrorMessage(str);
    }

    private final void displayErrorBanner(int errorRes) {
        OppActionsActivity oppActions = getOppActions();
        if (oppActions != null) {
            String string = getString(errorRes);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            oppActions.showErrorBanner(string, (String) null, BANNER_TAG, c.c.SERVICE_ERROR, false, (ErrorBannerFragment.d) null);
        }
    }

    private final void displayLoader() {
        View view = this.loader;
        if (view != null) {
            ViewExtKt.j(view);
        }
    }

    private final MobileOrderMyOrdersViewModel getViewModel() {
        return (MobileOrderMyOrdersViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleScreenEvents(MobileOrderMyOrdersViewModel.MobileOrderMyOrdersEvent event) {
        if (event instanceof MobileOrderMyOrdersViewModel.MobileOrderMyOrdersEvent.DisplayErrorBanner) {
            MobileOrderMyOrdersViewModel.MobileOrderMyOrdersEvent.DisplayErrorBanner displayErrorBanner = (MobileOrderMyOrdersViewModel.MobileOrderMyOrdersEvent.DisplayErrorBanner) event;
            displayErrorBanner(displayErrorBanner.getMessage(), displayErrorBanner.getOnRetry(), displayErrorBanner.getTitle());
            return;
        }
        if (event instanceof MobileOrderMyOrdersViewModel.MobileOrderMyOrdersEvent.DisplayLoader) {
            if (!((MobileOrderMyOrdersViewModel.MobileOrderMyOrdersEvent.DisplayLoader) event).getShow()) {
                hideLoader();
                return;
            } else {
                hideErrorView();
                displayLoader();
                return;
            }
        }
        if (Intrinsics.areEqual(event, MobileOrderMyOrdersViewModel.MobileOrderMyOrdersEvent.NavigateToFacilities.INSTANCE)) {
            navigateToFacilities();
            return;
        }
        if (Intrinsics.areEqual(event, MobileOrderMyOrdersViewModel.MobileOrderMyOrdersEvent.PerformReadyForPickUpVibration.INSTANCE)) {
            performReadyForPickUpVibration();
            return;
        }
        if (event instanceof MobileOrderMyOrdersViewModel.MobileOrderMyOrdersEvent.ShowErrorBannerWithError) {
            displayErrorBanner(((MobileOrderMyOrdersViewModel.MobileOrderMyOrdersEvent.ShowErrorBannerWithError) event).getResString());
            return;
        }
        if (!(event instanceof MobileOrderMyOrdersViewModel.MobileOrderMyOrdersEvent.ShowOrderDetail)) {
            if (event instanceof MobileOrderMyOrdersViewModel.MobileOrderMyOrdersEvent.UpdateOrderCard) {
                MobileOrderMyOrdersViewModel.MobileOrderMyOrdersEvent.UpdateOrderCard updateOrderCard = (MobileOrderMyOrdersViewModel.MobileOrderMyOrdersEvent.UpdateOrderCard) event;
                updateOrderCard(updateOrderCard.getOldRecyclerModel(), updateOrderCard.getNewRecyclerModel());
                return;
            }
            return;
        }
        MobileOrderMyOrdersViewModel.MobileOrderMyOrdersEvent.ShowOrderDetail showOrderDetail = (MobileOrderMyOrdersViewModel.MobileOrderMyOrdersEvent.ShowOrderDetail) event;
        if (showOrderDetail.getWithTransition()) {
            showOrderDetailAndTransitionToBeingPrepared(showOrderDetail.getOppOrder());
        } else {
            showOrderDetail(showOrderDetail.getOppOrder());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleScreenStates(MobileOrderMyOrdersViewModel.MobileOrderMyOrdersState state) {
        if (state instanceof MobileOrderMyOrdersViewModel.MobileOrderMyOrdersState.Init) {
            showHeader(((MobileOrderMyOrdersViewModel.MobileOrderMyOrdersState.Init) state).getHeader());
            return;
        }
        if (state instanceof MobileOrderMyOrdersViewModel.MobileOrderMyOrdersState.ShowMyOrders) {
            showMyOrders(((MobileOrderMyOrdersViewModel.MobileOrderMyOrdersState.ShowMyOrders) state).getMyOrdersViewModelWrapper());
        } else if (state instanceof MobileOrderMyOrdersViewModel.MobileOrderMyOrdersState.ShowErrorView) {
            MobileOrderMyOrdersViewModel.MobileOrderMyOrdersState.ShowErrorView showErrorView = (MobileOrderMyOrdersViewModel.MobileOrderMyOrdersState.ShowErrorView) state;
            showErrorView(showErrorView.getTitle(), showErrorView.getMessage());
        }
    }

    private final void hideErrorView() {
        OppErrorView oppErrorView = this.errorView;
        if (oppErrorView != null) {
            ViewExtKt.i(oppErrorView);
        }
        RecyclerView recyclerView = this.myOrdersRecyclerView;
        if (recyclerView != null) {
            ViewExtKt.j(recyclerView);
        }
    }

    private final void hideLoader() {
        View view = this.loader;
        if (view != null) {
            ViewExtKt.i(view);
        }
    }

    private final void initObservers() {
        getLifecycle().a(getViewModel());
        m0<MobileOrderMyOrdersViewModel.MobileOrderMyOrdersState> myOrdersState = getViewModel().getMyOrdersState();
        ViewModelExtKt.a(this, myOrdersState);
        myOrdersState.observe(this, new MobileOrderMyOrdersFragment$inlined$sam$i$androidx_lifecycle_Observer$0(new Function1<MobileOrderMyOrdersViewModel.MobileOrderMyOrdersState, Unit>() { // from class: com.disney.wdpro.opp.dine.mvvm.my_orders.presentation.MobileOrderMyOrdersFragment$initObservers$$inlined$reObserve$1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m245invoke((MobileOrderMyOrdersViewModel.MobileOrderMyOrdersState) obj);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m245invoke(MobileOrderMyOrdersViewModel.MobileOrderMyOrdersState mobileOrderMyOrdersState) {
                this.$receiver$inlined.handleScreenStates(mobileOrderMyOrdersState);
            }
        }));
        m0<MobileOrderMyOrdersViewModel.MobileOrderMyOrdersEvent> myOrdersEvent = getViewModel().getMyOrdersEvent();
        ViewModelExtKt.a(this, myOrdersEvent);
        myOrdersEvent.observe(this, new MobileOrderMyOrdersFragment$inlined$sam$i$androidx_lifecycle_Observer$0(new Function1<MobileOrderMyOrdersViewModel.MobileOrderMyOrdersEvent, Unit>() { // from class: com.disney.wdpro.opp.dine.mvvm.my_orders.presentation.MobileOrderMyOrdersFragment$initObservers$$inlined$reObserve$2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m246invoke((MobileOrderMyOrdersViewModel.MobileOrderMyOrdersEvent) obj);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m246invoke(MobileOrderMyOrdersViewModel.MobileOrderMyOrdersEvent mobileOrderMyOrdersEvent) {
                this.$receiver$inlined.handleScreenEvents(mobileOrderMyOrdersEvent);
            }
        }));
        getViewModel().init(this.errorBannerAlreadyShown);
    }

    private final void navigateToFacilities() {
        Listener listener = this.listener;
        if (listener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("listener");
            listener = null;
        }
        listener.navigateToFacilitiesScreenFromOrdersListScreen();
    }

    private final void performReadyForPickUpVibration() {
        ViewExtKt.f(this.myOrdersRecyclerView);
    }

    private final void showErrorView(String title, String message) {
        OppErrorViewBuilder.Builder builder = new OppErrorViewBuilder.Builder();
        builder.icon(OppErrorViewBuilder.AlertIcon.WARNING);
        builder.header(title);
        builder.message(message);
        OppErrorView oppErrorView = this.errorView;
        if (oppErrorView != null) {
            ViewExtKt.j(oppErrorView);
        }
        OppErrorView oppErrorView2 = this.errorView;
        if (oppErrorView2 != null) {
            oppErrorView2.display(builder.build());
        }
        RecyclerView recyclerView = this.myOrdersRecyclerView;
        if (recyclerView != null) {
            ViewExtKt.i(recyclerView);
        }
    }

    private final void showHeader(String header) {
        OppActionsActivity oppActions = getOppActions();
        if (oppActions != null) {
            oppActions.setHeaderTitle(header);
        }
    }

    private final void showMyOrders(MyOrdersViewModelWrapper myOrdersViewModelWrapper) {
        hideErrorView();
        MyOrdersLandingAdapter myOrdersLandingAdapter = this.adapter;
        if (myOrdersLandingAdapter != null) {
            myOrdersLandingAdapter.setMyOrders(myOrdersViewModelWrapper);
        }
    }

    private final void showOrderDetail(OppOrder oppOrder) {
        Listener listener = this.listener;
        if (listener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("listener");
            listener = null;
        }
        listener.navigateToOrderDetailFragment(oppOrder);
    }

    private final void showOrderDetailAndTransitionToBeingPrepared(OppOrder oppOrder) {
        Listener listener = this.listener;
        if (listener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("listener");
            listener = null;
        }
        listener.navigateToOrderDetailFragmentAndTransitionToBeingPrepared(oppOrder);
    }

    private final void updateOrderCard(MyOrderRecyclerModel oldRecyclerModel, MyOrderRecyclerModel newRecyclerModel) {
        MyOrdersLandingAdapter myOrdersLandingAdapter = this.adapter;
        if (myOrdersLandingAdapter != null) {
            myOrdersLandingAdapter.updateOrderCard(oldRecyclerModel, newRecyclerModel);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MobileOrderMyOrdersViewModel viewModel_delegate$lambda$0(MobileOrderMyOrdersFragment mobileOrderMyOrdersFragment) {
        return (MobileOrderMyOrdersViewModel) v1.d(mobileOrderMyOrdersFragment, mobileOrderMyOrdersFragment.getViewModelFactory()).a(MobileOrderMyOrdersViewModel.class);
    }

    @NotNull
    public /* bridge */ /* synthetic */ List getInsetMarginViews() {
        return super.getInsetMarginViews();
    }

    @NotNull
    public List<View> getInsetTargetViews() {
        OppDineMyOrdersFragmentBinding oppDineMyOrdersFragmentBinding = this.binding;
        if (oppDineMyOrdersFragmentBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            oppDineMyOrdersFragmentBinding = null;
        }
        return CollectionsKt.listOf(oppDineMyOrdersFragmentBinding.oppRecyclerView);
    }

    @NotNull
    public final k<MobileOrderMyOrdersViewModel> getViewModelFactory() {
        k<MobileOrderMyOrdersViewModel> kVar = this.viewModelFactory;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.opp.dine.mvvm.core.fragment.MobileOrderBaseFragment
    public void onAttach(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        s.F(context instanceof Listener, "activity must implement " + Listener.class.getName(), new Object[0]);
        this.listener = (Listener) context;
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.my_orders.presentation.adapter.MyOrdersCardViewHolder.Listener
    public void onCardClicked(@Nullable OppOrder oppOrder) {
        getViewModel().onCardClicked(oppOrder);
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.my_orders.presentation.adapter.OrdersListEmptyDA.OrderListEmptyViewActions, com.disney.wdpro.opp.dine.mvvm.my_orders.presentation.adapter.NewOrderButtonDA.NewOrderButtonActions
    public void onClickCreateNewOrder() {
        getViewModel().navigateToFacilities();
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Listener listener = this.listener;
        if (listener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("listener");
            listener = null;
        }
        MobileOrderMyOrdersFragmentSubcomponent mobileOrderMyOrdersFragmentSubcomponent = listener.getMobileOrderMyOrdersFragmentSubcomponent();
        this.component = mobileOrderMyOrdersFragmentSubcomponent;
        if (mobileOrderMyOrdersFragmentSubcomponent != null) {
            mobileOrderMyOrdersFragmentSubcomponent.inject(this);
        }
        checkShowErrorBanner();
    }

    @NotNull
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        OppDineMyOrdersFragmentBinding oppDineMyOrdersFragmentBindingInflate = OppDineMyOrdersFragmentBinding.inflate(inflater);
        Intrinsics.checkNotNullExpressionValue(oppDineMyOrdersFragmentBindingInflate, "inflate(...)");
        this.binding = oppDineMyOrdersFragmentBindingInflate;
        if (oppDineMyOrdersFragmentBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            oppDineMyOrdersFragmentBindingInflate = null;
        }
        FrameLayout root = oppDineMyOrdersFragmentBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.my_orders.presentation.adapter.MyOrdersCardWithStatusAndBarDA.Listener
    public void onImHereClicked(@NotNull OppOrder oppOrder) {
        Intrinsics.checkNotNullParameter(oppOrder, "oppOrder");
        getViewModel().onImHereButtonClicked(oppOrder);
    }

    public void onSaveInstanceState(@NotNull Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        outState.putBoolean(KEY_ERROR_MSG_SHOWN, this.errorBannerAlreadyShown);
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        this.errorBannerAlreadyShown = savedInstanceState != null ? savedInstanceState.getBoolean(KEY_ERROR_MSG_SHOWN) : false;
        initObservers();
        OppDineMyOrdersFragmentBinding oppDineMyOrdersFragmentBinding = this.binding;
        OppDineMyOrdersFragmentBinding oppDineMyOrdersFragmentBinding2 = null;
        if (oppDineMyOrdersFragmentBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            oppDineMyOrdersFragmentBinding = null;
        }
        this.myOrdersRecyclerView = oppDineMyOrdersFragmentBinding.oppRecyclerView;
        OppDineMyOrdersFragmentBinding oppDineMyOrdersFragmentBinding3 = this.binding;
        if (oppDineMyOrdersFragmentBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            oppDineMyOrdersFragmentBinding3 = null;
        }
        this.loader = oppDineMyOrdersFragmentBinding3.oppLoader;
        OppDineMyOrdersFragmentBinding oppDineMyOrdersFragmentBinding4 = this.binding;
        if (oppDineMyOrdersFragmentBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            oppDineMyOrdersFragmentBinding2 = oppDineMyOrdersFragmentBinding4;
        }
        this.errorView = oppDineMyOrdersFragmentBinding2.oppDineErrorMessageView;
        RecyclerView recyclerView = this.myOrdersRecyclerView;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        }
        MyOrdersLandingAdapter myOrdersLandingAdapter = new MyOrdersLandingAdapter(this, this, this, this);
        this.adapter = myOrdersLandingAdapter;
        RecyclerView recyclerView2 = this.myOrdersRecyclerView;
        if (recyclerView2 != null) {
            recyclerView2.setAdapter(myOrdersLandingAdapter);
        }
        RecyclerView recyclerView3 = this.myOrdersRecyclerView;
        if (recyclerView3 != null) {
            Resources resources = getResources();
            Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
            recyclerView3.addItemDecoration(new MyOrdersVerticalSpaceItemDecoration(resources));
        }
        checkAndAddPlusButtonToHeader();
    }

    public final void setViewModelFactory(@NotNull k<MobileOrderMyOrdersViewModel> kVar) {
        Intrinsics.checkNotNullParameter(kVar, "<set-?>");
        this.viewModelFactory = kVar;
    }

    @JvmStatic
    @JvmOverloads
    @NotNull
    public static final FragmentNavigationEntry createNavigationEntry(boolean z) {
        return INSTANCE.createNavigationEntry(z);
    }

    @JvmStatic
    @JvmOverloads
    @NotNull
    public static final FragmentNavigationEntry createNavigationEntry(boolean z, @Nullable NavigationEntry.b bVar) {
        return INSTANCE.createNavigationEntry(z, bVar);
    }

    private final void displayErrorBanner(String errorInfo, final Function0<Unit> onRetry, String errorTitle) {
        hideLoader();
        OppActionsActivity oppActions = getOppActions();
        if (oppActions != null) {
            oppActions.showErrorBanner(errorInfo, errorTitle, BANNER_TAG, c.c.SERVICE_ERROR, onRetry != null, new ErrorBannerFragment.d() { // from class: com.disney.wdpro.opp.dine.mvvm.my_orders.presentation.MobileOrderMyOrdersFragment.displayErrorBanner.1
                public void onErrorBannerDismiss(String tag) {
                }

                public void onErrorBannerRetry(String tag) {
                    Function0<Unit> function0 = onRetry;
                    if (function0 != null) {
                        function0.invoke();
                    }
                }
            });
        }
    }
}
