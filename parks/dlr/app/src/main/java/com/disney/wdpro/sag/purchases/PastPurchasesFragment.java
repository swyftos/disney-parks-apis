package com.disney.wdpro.sag.purchases;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.t0;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.r;
import androidx.lifecycle.s0;
import androidx.lifecycle.v1;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.fnb.commons.k;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.base.ScanAndGoBaseFragment;
import com.disney.wdpro.sag.common.OnBackButtonPressedListener;
import com.disney.wdpro.sag.common.ext.ViewExtensionsKt;
import com.disney.wdpro.sag.common.header.HeaderManager;
import com.disney.wdpro.sag.confirmation.OrderConfirmationFragment;
import com.disney.wdpro.sag.data.service.ScanAndGoApiPathConstants;
import com.disney.wdpro.sag.databinding.FragmentScanandgoPastPurchasesBinding;
import com.disney.wdpro.sag.loader.FullScreenLoaderDialogFragment;
import com.disney.wdpro.sag.purchases.adapter.ScanAndGoPastOrderAdapter;
import com.disney.wdpro.sag.purchases.adapter.ScanAndGoPastOrderDelegateAdapter;
import com.disney.wdpro.sag.purchases.di.PastPurchasesModule;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import com.disney.wdpro.sag.util.decorations.HeaderItemDecoration;
import com.disney.wdpro.support.widget.Loader;
import java.util.List;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 L2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001LB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u000f\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\u0005J\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u0010\u001a\u00020\u00062\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\u0005J\u000f\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001a\u0010\u0005J+\u0010\"\u001a\u00020!2\u0006\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0016¢\u0006\u0004\b\"\u0010#J\u0019\u0010$\u001a\u00020\u00062\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0016¢\u0006\u0004\b$\u0010%J)\u0010+\u001a\u00020\u00062\u0006\u0010'\u001a\u00020&2\u0006\u0010(\u001a\u00020&2\b\u0010*\u001a\u0004\u0018\u00010)H\u0016¢\u0006\u0004\b+\u0010,J\u0017\u0010.\u001a\u00020\u00062\u0006\u0010-\u001a\u00020\u0016H\u0016¢\u0006\u0004\b.\u0010\u0019J\u000f\u0010/\u001a\u00020\u0006H\u0016¢\u0006\u0004\b/\u0010\u0005R(\u00102\u001a\b\u0012\u0004\u0012\u000201008\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\"\u00109\u001a\u0002088\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R\u001c\u0010@\u001a\u0004\u0018\u00010?8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\bB\u0010CR\u001b\u0010H\u001a\u0002018BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bD\u0010E\u001a\u0004\bF\u0010GR\u0016\u0010J\u001a\u00020I8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bJ\u0010K¨\u0006M"}, d2 = {"Lcom/disney/wdpro/sag/purchases/PastPurchasesFragment;", "Lcom/disney/wdpro/sag/base/ScanAndGoBaseFragment;", "Lcom/disney/wdpro/sag/purchases/adapter/ScanAndGoPastOrderDelegateAdapter$OnOrderSelectedListener;", "Lcom/disney/wdpro/sag/common/OnBackButtonPressedListener;", "<init>", "()V", "", "initHeader", "startObserving", "Lcom/disney/wdpro/sag/purchases/PastPurchasesViewModel$OrdersStates;", "states", "handleOrderEvent", "(Lcom/disney/wdpro/sag/purchases/PastPurchasesViewModel$OrdersStates;)V", "", "Lcom/disney/wdpro/commons/adapter/g;", "orders", "updateOrders", "(Ljava/util/List;)V", "initViews", "Lcom/disney/wdpro/sag/util/decorations/HeaderItemDecoration;", "addHeaderDecoration", "()Lcom/disney/wdpro/sag/util/decorations/HeaderItemDecoration;", "Lcom/disney/wdpro/sag/purchases/adapter/ScanAndGoPastOrderDelegateAdapter$Model;", "model", "goToOrderConfirmation", "(Lcom/disney/wdpro/sag/purchases/adapter/ScanAndGoPastOrderDelegateAdapter$Model;)V", "presentEmptyPurchases", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onActivityCreated", "(Landroid/os/Bundle;)V", "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", ScanAndGoApiPathConstants.PATH_ORDER, "onOrderSelected", "onBackPressed", "Lcom/disney/wdpro/fnb/commons/k;", "Lcom/disney/wdpro/sag/purchases/PastPurchasesViewModel;", "viewModelFactory", "Lcom/disney/wdpro/fnb/commons/k;", "getViewModelFactory", "()Lcom/disney/wdpro/fnb/commons/k;", "setViewModelFactory", "(Lcom/disney/wdpro/fnb/commons/k;)V", "Lcom/disney/wdpro/sag/purchases/adapter/ScanAndGoPastOrderAdapter;", "ordersAdapter", "Lcom/disney/wdpro/sag/purchases/adapter/ScanAndGoPastOrderAdapter;", "getOrdersAdapter$scan_and_go_lib_release", "()Lcom/disney/wdpro/sag/purchases/adapter/ScanAndGoPastOrderAdapter;", "setOrdersAdapter$scan_and_go_lib_release", "(Lcom/disney/wdpro/sag/purchases/adapter/ScanAndGoPastOrderAdapter;)V", "Lcom/disney/wdpro/sag/loader/FullScreenLoaderDialogFragment;", "fullScreenLoader", "Lcom/disney/wdpro/sag/loader/FullScreenLoaderDialogFragment;", "getFullScreenLoader", "()Lcom/disney/wdpro/sag/loader/FullScreenLoaderDialogFragment;", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lcom/disney/wdpro/sag/purchases/PastPurchasesViewModel;", "viewModel", "Lcom/disney/wdpro/sag/databinding/FragmentScanandgoPastPurchasesBinding;", "binding", "Lcom/disney/wdpro/sag/databinding/FragmentScanandgoPastPurchasesBinding;", "Companion", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPastPurchasesFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PastPurchasesFragment.kt\ncom/disney/wdpro/sag/purchases/PastPurchasesFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,173:1\n1#2:174\n*E\n"})
public final class PastPurchasesFragment extends ScanAndGoBaseFragment implements ScanAndGoPastOrderDelegateAdapter.OnOrderSelectedListener, OnBackButtonPressedListener {
    private FragmentScanandgoPastPurchasesBinding binding;

    @Nullable
    private final FullScreenLoaderDialogFragment fullScreenLoader;

    @Inject
    public ScanAndGoPastOrderAdapter ordersAdapter;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel = LazyKt.lazy(LazyThreadSafetyMode.NONE, new Function0() { // from class: com.disney.wdpro.sag.purchases.c
        public final Object invoke() {
            return PastPurchasesFragment.viewModel_delegate$lambda$0(this.a);
        }
    });

    @Inject
    public k<PastPurchasesViewModel> viewModelFactory;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/sag/purchases/PastPurchasesFragment$Companion;", "", "<init>", "()V", "createNavigationEntry", "Lcom/disney/wdpro/aligator/FragmentNavigationEntry;", "push", "", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ FragmentNavigationEntry createNavigationEntry$default(Companion companion, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                z = true;
            }
            return companion.createNavigationEntry(z);
        }

        @NotNull
        public final FragmentNavigationEntry createNavigationEntry(boolean push) {
            FragmentNavigationEntry.b bVar = new FragmentNavigationEntry.b(new PastPurchasesFragment());
            if (!push) {
                bVar.m();
            }
            FragmentNavigationEntry fragmentNavigationEntryK = bVar.k();
            Intrinsics.checkNotNullExpressionValue(fragmentNavigationEntryK, "build(...)");
            return fragmentNavigationEntryK;
        }

        private Companion() {
        }
    }

    private final HeaderItemDecoration addHeaderDecoration() {
        FragmentScanandgoPastPurchasesBinding fragmentScanandgoPastPurchasesBinding = this.binding;
        if (fragmentScanandgoPastPurchasesBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentScanandgoPastPurchasesBinding = null;
        }
        RecyclerView recyclerView = fragmentScanandgoPastPurchasesBinding.pastOrdersList;
        Intrinsics.checkNotNullExpressionValue(recyclerView, "pastOrdersList");
        return new HeaderItemDecoration(recyclerView, false, new Function1() { // from class: com.disney.wdpro.sag.purchases.b
            public final Object invoke(Object obj) {
                return Boolean.valueOf(PastPurchasesFragment.addHeaderDecoration$lambda$0(this.a, ((Integer) obj).intValue()));
            }
        }, 0, false, 10, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean addHeaderDecoration$lambda$0(PastPurchasesFragment pastPurchasesFragment, int i) {
        return pastPurchasesFragment.getOrdersAdapter$scan_and_go_lib_release().getItemViewType(i) == 4206;
    }

    private final PastPurchasesViewModel getViewModel() {
        return (PastPurchasesViewModel) this.viewModel.getValue();
    }

    private final void goToOrderConfirmation(ScanAndGoPastOrderDelegateAdapter.Model model) {
        getNavigator().o(OrderConfirmationFragment.INSTANCE.createNavigationEntry(model.getId(), model.getPurchaseDate(), true, false));
        getViewModel().handleAnalytics(PastPurchasesViewModel.AnalyticsStatesAndActions.ACTION_VIEW_DETAILS);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void handleOrderEvent(PastPurchasesViewModel.OrdersStates states) throws NoWhenBranchMatchedException {
        if (!(states instanceof PastPurchasesViewModel.OrdersStates.OrdersLoaded)) {
            if (!(states instanceof PastPurchasesViewModel.OrdersStates.OrdersEmpty)) {
                throw new NoWhenBranchMatchedException();
            }
            getHeaderManager().updateTitle(((PastPurchasesViewModel.OrdersStates.OrdersEmpty) states).getHeader());
            presentEmptyPurchases();
            return;
        }
        PastPurchasesViewModel.OrdersStates.OrdersLoaded ordersLoaded = (PastPurchasesViewModel.OrdersStates.OrdersLoaded) states;
        getHeaderManager().updateTitle(ordersLoaded.getHeader());
        List<g> pastOrders = ordersLoaded.getPastOrders();
        if (pastOrders != null) {
            updateOrders(pastOrders);
        }
    }

    private final void initHeader() {
        HeaderManager headerManager = getHeaderManager();
        headerManager.showActionBarHeader();
        headerManager.hideDismissNavigation();
        headerManager.modifyHeaderRightView(null);
    }

    private final void initViews() {
        FragmentScanandgoPastPurchasesBinding fragmentScanandgoPastPurchasesBinding = this.binding;
        if (fragmentScanandgoPastPurchasesBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentScanandgoPastPurchasesBinding = null;
        }
        RecyclerView recyclerView = fragmentScanandgoPastPurchasesBinding.pastOrdersList;
        recyclerView.setAdapter(getOrdersAdapter$scan_and_go_lib_release());
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
        recyclerView.addItemDecoration(addHeaderDecoration());
    }

    private final void presentEmptyPurchases() {
        FragmentScanandgoPastPurchasesBinding fragmentScanandgoPastPurchasesBinding = this.binding;
        FragmentScanandgoPastPurchasesBinding fragmentScanandgoPastPurchasesBinding2 = null;
        if (fragmentScanandgoPastPurchasesBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentScanandgoPastPurchasesBinding = null;
        }
        Loader loader = fragmentScanandgoPastPurchasesBinding.loader;
        Intrinsics.checkNotNullExpressionValue(loader, "loader");
        ViewExtensionsKt.makeGone(loader);
        FragmentScanandgoPastPurchasesBinding fragmentScanandgoPastPurchasesBinding3 = this.binding;
        if (fragmentScanandgoPastPurchasesBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentScanandgoPastPurchasesBinding3 = null;
        }
        ConstraintLayout root = fragmentScanandgoPastPurchasesBinding3.noPurchases.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        ViewExtensionsKt.makeVisible(root);
        FragmentScanandgoPastPurchasesBinding fragmentScanandgoPastPurchasesBinding4 = this.binding;
        if (fragmentScanandgoPastPurchasesBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            fragmentScanandgoPastPurchasesBinding2 = fragmentScanandgoPastPurchasesBinding4;
        }
        RecyclerView recyclerView = fragmentScanandgoPastPurchasesBinding2.pastOrdersList;
        Intrinsics.checkNotNullExpressionValue(recyclerView, "pastOrdersList");
        ViewExtensionsKt.makeGone(recyclerView);
    }

    private final void startObserving() {
        getViewModel().getOrdersStatesLiveData().removeObservers(this);
        getViewModel().getOrdersStatesLiveData().observe(this, new s0() { // from class: com.disney.wdpro.sag.purchases.a
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            public final void onChanged(Object obj) throws NoWhenBranchMatchedException {
                PastPurchasesFragment.startObserving$lambda$0(this.a, (PastPurchasesViewModel.OrdersStates) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void startObserving$lambda$0(PastPurchasesFragment pastPurchasesFragment, PastPurchasesViewModel.OrdersStates ordersStates) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNull(ordersStates);
        pastPurchasesFragment.handleOrderEvent(ordersStates);
    }

    private final void updateOrders(List<? extends g> orders) {
        FragmentScanandgoPastPurchasesBinding fragmentScanandgoPastPurchasesBinding = this.binding;
        FragmentScanandgoPastPurchasesBinding fragmentScanandgoPastPurchasesBinding2 = null;
        if (fragmentScanandgoPastPurchasesBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentScanandgoPastPurchasesBinding = null;
        }
        Loader loader = fragmentScanandgoPastPurchasesBinding.loader;
        Intrinsics.checkNotNullExpressionValue(loader, "loader");
        ViewExtensionsKt.makeGone(loader);
        FragmentScanandgoPastPurchasesBinding fragmentScanandgoPastPurchasesBinding3 = this.binding;
        if (fragmentScanandgoPastPurchasesBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentScanandgoPastPurchasesBinding3 = null;
        }
        ConstraintLayout root = fragmentScanandgoPastPurchasesBinding3.noPurchases.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        ViewExtensionsKt.makeGone(root);
        FragmentScanandgoPastPurchasesBinding fragmentScanandgoPastPurchasesBinding4 = this.binding;
        if (fragmentScanandgoPastPurchasesBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            fragmentScanandgoPastPurchasesBinding2 = fragmentScanandgoPastPurchasesBinding4;
        }
        RecyclerView recyclerView = fragmentScanandgoPastPurchasesBinding2.pastOrdersList;
        Intrinsics.checkNotNullExpressionValue(recyclerView, "pastOrdersList");
        ViewExtensionsKt.makeVisible(recyclerView);
        getOrdersAdapter$scan_and_go_lib_release().setItemsAndNotify(orders);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PastPurchasesViewModel viewModel_delegate$lambda$0(PastPurchasesFragment pastPurchasesFragment) {
        return (PastPurchasesViewModel) v1.d(pastPurchasesFragment, pastPurchasesFragment.getViewModelFactory()).a(PastPurchasesViewModel.class);
    }

    @Override // com.disney.wdpro.sag.base.ScanAndGoBaseFragment
    @Nullable
    public FullScreenLoaderDialogFragment getFullScreenLoader() {
        return this.fullScreenLoader;
    }

    @NotNull
    public final ScanAndGoPastOrderAdapter getOrdersAdapter$scan_and_go_lib_release() {
        ScanAndGoPastOrderAdapter scanAndGoPastOrderAdapter = this.ordersAdapter;
        if (scanAndGoPastOrderAdapter != null) {
            return scanAndGoPastOrderAdapter;
        }
        Intrinsics.throwUninitializedPropertyAccessException("ordersAdapter");
        return null;
    }

    @NotNull
    public final k<PastPurchasesViewModel> getViewModelFactory() {
        k<PastPurchasesViewModel> kVar = this.viewModelFactory;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        getScanAndGoComponent().getPastPurchasesSubcomponentBuilder().pastPurchasesModule(new PastPurchasesModule(this)).build().inject(this);
        initViews();
        startObserving();
        initHeader();
        getViewModel().loadOrders();
    }

    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        if (requestCode == 9002 && resultCode == 100) {
            getViewModel().loadOrders();
        } else {
            super.onActivityResult(requestCode, resultCode, data);
        }
    }

    @Override // com.disney.wdpro.sag.common.OnBackButtonPressedListener
    public void onBackPressed() {
        t0 onBackPressedDispatcher;
        getViewModel().recordBackEvent();
        r activity = getActivity();
        if (activity == null || (onBackPressedDispatcher = activity.getOnBackPressedDispatcher()) == null) {
            return;
        }
        onBackPressedDispatcher.l();
    }

    @NotNull
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        FragmentScanandgoPastPurchasesBinding fragmentScanandgoPastPurchasesBindingInflate = FragmentScanandgoPastPurchasesBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(fragmentScanandgoPastPurchasesBindingInflate, "inflate(...)");
        this.binding = fragmentScanandgoPastPurchasesBindingInflate;
        if (fragmentScanandgoPastPurchasesBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentScanandgoPastPurchasesBindingInflate = null;
        }
        ConstraintLayout root = fragmentScanandgoPastPurchasesBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // com.disney.wdpro.sag.purchases.adapter.ScanAndGoPastOrderDelegateAdapter.OnOrderSelectedListener
    public void onOrderSelected(@NotNull ScanAndGoPastOrderDelegateAdapter.Model order) {
        Intrinsics.checkNotNullParameter(order, ScanAndGoApiPathConstants.PATH_ORDER);
        getViewModel().recordViewDetailsEvent(order);
        goToOrderConfirmation(order);
    }

    public final void setOrdersAdapter$scan_and_go_lib_release(@NotNull ScanAndGoPastOrderAdapter scanAndGoPastOrderAdapter) {
        Intrinsics.checkNotNullParameter(scanAndGoPastOrderAdapter, "<set-?>");
        this.ordersAdapter = scanAndGoPastOrderAdapter;
    }

    public final void setViewModelFactory(@NotNull k<PastPurchasesViewModel> kVar) {
        Intrinsics.checkNotNullParameter(kVar, "<set-?>");
        this.viewModelFactory = kVar;
    }
}
