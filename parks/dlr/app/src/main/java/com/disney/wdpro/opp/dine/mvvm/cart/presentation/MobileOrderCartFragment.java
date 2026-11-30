package com.disney.wdpro.opp.dine.mvvm.cart.presentation;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.m0;
import androidx.lifecycle.v1;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.fnb.commons.util.ViewModelExtKt;
import com.disney.wdpro.opp.dine.common.OppActionsActivity;
import com.disney.wdpro.opp.dine.data.services.order.model.CartEntry;
import com.disney.wdpro.opp.dine.data.services.order.model.MenuProduct;
import com.disney.wdpro.opp.dine.databinding.MobileOrderCartFragmentBinding;
import com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.MobileOrderCartScreenKt;
import com.disney.wdpro.opp.dine.mvvm.cart.presentation.di.MobileOrderCartFragmentSubComponent;
import com.disney.wdpro.opp.dine.mvvm.core.fragment.MobileOrderBaseFragment;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.inventory_check.monitoring.MobileOrderInventoryCheckEventRecorder;
import com.disney.wdpro.opp.dine.mvvm.inventory_check.presentation.components.MobileOrderInventoryCheckDialogModel;
import java.util.List;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.j4;
import n1.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import v1.v;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 32\u00020\u0001:\u000243B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0019\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\f\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J+\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J!\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u00162\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001c\u0010\u0003R\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR(\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0 8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u001b\u0010,\u001a\u00020!8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u0018\u0010.\u001a\u0004\u0018\u00010-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u00101\u001a\u0002008\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b1\u00102¨\u00065"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/cart/presentation/MobileOrderCartFragment;", "Lcom/disney/wdpro/opp/dine/mvvm/core/fragment/MobileOrderBaseFragment;", "<init>", "()V", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "handleStates", "Lcom/disney/wdpro/opp/dine/mvvm/cart/presentation/MobileOrderCartViewModel$MobileOrderCartEvent;", "event", "handleHomeMapEvents", "(Lcom/disney/wdpro/opp/dine/mvvm/cart/presentation/MobileOrderCartViewModel$MobileOrderCartEvent;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onResume", "Lcom/disney/wdpro/opp/dine/mvvm/cart/presentation/di/MobileOrderCartFragmentSubComponent;", "component", "Lcom/disney/wdpro/opp/dine/mvvm/cart/presentation/di/MobileOrderCartFragmentSubComponent;", "Lcom/disney/wdpro/fnb/commons/k;", "Lcom/disney/wdpro/opp/dine/mvvm/cart/presentation/MobileOrderCartViewModel;", "viewModelFactory", "Lcom/disney/wdpro/fnb/commons/k;", "getViewModelFactory", "()Lcom/disney/wdpro/fnb/commons/k;", "setViewModelFactory", "(Lcom/disney/wdpro/fnb/commons/k;)V", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lcom/disney/wdpro/opp/dine/mvvm/cart/presentation/MobileOrderCartViewModel;", "viewModel", "Lcom/disney/wdpro/opp/dine/mvvm/cart/presentation/MobileOrderCartFragment$Listener;", "listener", "Lcom/disney/wdpro/opp/dine/mvvm/cart/presentation/MobileOrderCartFragment$Listener;", "Lcom/disney/wdpro/opp/dine/databinding/MobileOrderCartFragmentBinding;", "binding", "Lcom/disney/wdpro/opp/dine/databinding/MobileOrderCartFragmentBinding;", "Companion", "Listener", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMobileOrderCartFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MobileOrderCartFragment.kt\ncom/disney/wdpro/opp/dine/mvvm/cart/presentation/MobileOrderCartFragment\n+ 2 ViewModelExt.kt\ncom/disney/wdpro/fnb/commons/util/ViewModelExtKt\n+ 3 ViewModelExt.kt\ncom/disney/wdpro/fnb/commons/util/ViewModelExtKt$getViewModel$1\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,190:1\n65#2,2:191\n50#2:193\n67#2:194\n34#2,3:195\n37#2:199\n34#3:198\n1282#4,6:200\n1282#4,6:206\n1282#4,6:212\n1282#4,6:218\n1282#4,6:224\n1282#4,6:230\n1282#4,6:236\n1282#4,6:242\n*S KotlinDebug\n*F\n+ 1 MobileOrderCartFragment.kt\ncom/disney/wdpro/opp/dine/mvvm/cart/presentation/MobileOrderCartFragment\n*L\n68#1:191,2\n68#1:193\n68#1:194\n35#1:195,3\n35#1:199\n35#1:198\n87#1:200,6\n90#1:206,6\n93#1:212,6\n96#1:218,6\n100#1:224,6\n107#1:230,6\n113#1:236,6\n119#1:242,6\n*E\n"})
public final class MobileOrderCartFragment extends MobileOrderBaseFragment {

    @NotNull
    private static final String TAG;
    private MobileOrderCartFragmentBinding binding;

    @Nullable
    private MobileOrderCartFragmentSubComponent component;

    @Nullable
    private Listener listener;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel = com.disney.wdpro.fnb.commons.util.t.a(new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.b
        public final Object invoke() {
            return MobileOrderCartFragment.viewModel_delegate$lambda$0(this.a);
        }
    });

    @Inject
    public com.disney.wdpro.fnb.commons.k<MobileOrderCartViewModel> viewModelFactory;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\b\u001a\u00020\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/cart/presentation/MobileOrderCartFragment$Companion;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "()V", "TAG", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "getTAG", "()Ljava/lang/String;", "createNavigationEntry", "Lcom/disney/wdpro/aligator/FragmentNavigationEntry;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final FragmentNavigationEntry createNavigationEntry() {
            FragmentNavigationEntry fragmentNavigationEntryK = new FragmentNavigationEntry.b(new MobileOrderCartFragment()).withAnimations(new com.disney.wdpro.support.anim.e()).p(getTAG()).k();
            Intrinsics.checkNotNullExpressionValue(fragmentNavigationEntryK, "build(...)");
            return fragmentNavigationEntryK;
        }

        @NotNull
        public final String getTAG() {
            return MobileOrderCartFragment.TAG;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\n\u0010\u0002\u001a\u0004\u0018\u00010\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\b\u0010\b\u001a\u00020\u0005H&J\b\u0010\t\u001a\u00020\u0005H&J\u001e\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0010À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/cart/presentation/MobileOrderCartFragment$Listener;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "getMobileOrderCartFragmentSubComponent", "Lcom/disney/wdpro/opp/dine/mvvm/cart/presentation/di/MobileOrderCartFragmentSubComponent;", "onUpsellClicked", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "product", "Lcom/disney/wdpro/opp/dine/data/services/order/model/MenuProduct;", "onViewMenuFromCart", "onNavigateToOrderSummaryFromCart", "modifyProductInCart", "cartEntry", "Lcom/disney/wdpro/opp/dine/data/services/order/model/CartEntry;", "uuids", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface Listener {
        @Nullable
        MobileOrderCartFragmentSubComponent getMobileOrderCartFragmentSubComponent();

        void modifyProductInCart(@NotNull CartEntry cartEntry, @NotNull List<String> uuids);

        void onNavigateToOrderSummaryFromCart();

        void onUpsellClicked(@NotNull MenuProduct product);

        void onViewMenuFromCart();
    }

    static {
        String simpleName = MobileOrderCartFragment.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        TAG = simpleName;
    }

    private final MobileOrderCartViewModel getViewModel() {
        return (MobileOrderCartViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleHomeMapEvents(MobileOrderCartViewModel.MobileOrderCartEvent event) {
        if (event instanceof MobileOrderCartViewModel.MobileOrderCartEvent.OnUpsellClicked) {
            Listener listener = this.listener;
            if (listener != null) {
                listener.onUpsellClicked(((MobileOrderCartViewModel.MobileOrderCartEvent.OnUpsellClicked) event).getProduct());
                return;
            }
            return;
        }
        if (event instanceof MobileOrderCartViewModel.MobileOrderCartEvent.RequestLogin) {
            launchLogin(((MobileOrderCartViewModel.MobileOrderCartEvent.RequestLogin) event).getSite(), new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.k
                public final Object invoke() {
                    return MobileOrderCartFragment.handleHomeMapEvents$lambda$0(this.a);
                }
            }, new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.l
                public final Object invoke() {
                    return MobileOrderCartFragment.handleHomeMapEvents$lambda$1(this.a);
                }
            });
            return;
        }
        if (event instanceof MobileOrderCartViewModel.MobileOrderCartEvent.NavigateToOrderSummary) {
            Listener listener2 = this.listener;
            if (listener2 != null) {
                listener2.onNavigateToOrderSummaryFromCart();
                return;
            }
            return;
        }
        if (!(event instanceof MobileOrderCartViewModel.MobileOrderCartEvent.NavigateToEditCart)) {
            if (event instanceof MobileOrderCartViewModel.MobileOrderCartEvent.DisplayErrorBanner) {
                displayErrorBanner(((MobileOrderCartViewModel.MobileOrderCartEvent.DisplayErrorBanner) event).getErrorBanner());
            }
        } else {
            Listener listener3 = this.listener;
            if (listener3 != null) {
                MobileOrderCartViewModel.MobileOrderCartEvent.NavigateToEditCart navigateToEditCart = (MobileOrderCartViewModel.MobileOrderCartEvent.NavigateToEditCart) event;
                listener3.modifyProductInCart(navigateToEditCart.getCartEntry(), navigateToEditCart.getUuids());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit handleHomeMapEvents$lambda$0(MobileOrderCartFragment mobileOrderCartFragment) {
        MobileOrderCartViewModel viewModel = mobileOrderCartFragment.getViewModel();
        viewModel.onReviewOrderSummaryClicked();
        viewModel.recordLoginSuccess();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit handleHomeMapEvents$lambda$1(MobileOrderCartFragment mobileOrderCartFragment) {
        mobileOrderCartFragment.getViewModel().recordLoginFailure();
        return Unit.INSTANCE;
    }

    private final void handleStates() {
        MobileOrderCartFragmentBinding mobileOrderCartFragmentBinding = this.binding;
        if (mobileOrderCartFragmentBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            mobileOrderCartFragmentBinding = null;
        }
        mobileOrderCartFragmentBinding.composeViewCart.setContent(v.c(-478700850, true, new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.c
            public final Object invoke(Object obj, Object obj2) {
                return MobileOrderCartFragment.handleStates$lambda$0(this.a, (n1.m) obj, ((Integer) obj2).intValue());
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit handleStates$lambda$0(final MobileOrderCartFragment mobileOrderCartFragment, n1.m mVar, int i) {
        OppActionsActivity oppActions;
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (w.P()) {
                w.Y(-478700850, i, -1, "com.disney.wdpro.opp.dine.mvvm.cart.presentation.MobileOrderCartFragment.handleStates.<anonymous> (MobileOrderCartFragment.kt:80)");
            }
            MobileOrderCartViewModel.MobileOrderCartState mobileOrderCartState = (MobileOrderCartViewModel.MobileOrderCartState) j4.a(mobileOrderCartFragment.getViewModel().getCartScreenState(), (CoroutineContext) null, mVar, 0, 1).getValue();
            if (mobileOrderCartFragment.isVisible() && (oppActions = mobileOrderCartFragment.getOppActions()) != null) {
                oppActions.setHeaderTitle(mobileOrderCartState.getHeaderScreen());
            }
            boolean zP = mVar.P(mobileOrderCartFragment);
            Object objN = mVar.N();
            if (zP || objN == n1.m.a.a()) {
                objN = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.a
                    public final Object invoke() {
                        return MobileOrderCartFragment.handleStates$lambda$0$0$0(this.a);
                    }
                };
                mVar.G(objN);
            }
            Function0 function0 = (Function0) objN;
            boolean zP2 = mVar.P(mobileOrderCartFragment);
            Object objN2 = mVar.N();
            if (zP2 || objN2 == n1.m.a.a()) {
                objN2 = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.d
                    public final Object invoke() {
                        return MobileOrderCartFragment.handleStates$lambda$0$1$0(this.a);
                    }
                };
                mVar.G(objN2);
            }
            Function0 function1 = (Function0) objN2;
            boolean zP3 = mVar.P(mobileOrderCartFragment);
            Object objN3 = mVar.N();
            if (zP3 || objN3 == n1.m.a.a()) {
                objN3 = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.e
                    public final Object invoke() {
                        return MobileOrderCartFragment.handleStates$lambda$0$2$0(this.a);
                    }
                };
                mVar.G(objN3);
            }
            Function0 function2 = (Function0) objN3;
            boolean zP4 = mVar.P(mobileOrderCartFragment);
            Object objN4 = mVar.N();
            if (zP4 || objN4 == n1.m.a.a()) {
                objN4 = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.f
                    public final Object invoke() {
                        return MobileOrderCartFragment.handleStates$lambda$0$3$0(this.a);
                    }
                };
                mVar.G(objN4);
            }
            Function0 function3 = (Function0) objN4;
            boolean zP5 = mVar.P(mobileOrderCartFragment);
            Object objN5 = mVar.N();
            if (zP5 || objN5 == n1.m.a.a()) {
                objN5 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.g
                    public final Object invoke(Object obj) {
                        return MobileOrderCartFragment.handleStates$lambda$0$4$0(this.a, (MobileOrderInventoryCheckDialogModel) obj);
                    }
                };
                mVar.G(objN5);
            }
            Function1 function4 = (Function1) objN5;
            boolean zP6 = mVar.P(mobileOrderCartFragment);
            Object objN6 = mVar.N();
            if (zP6 || objN6 == n1.m.a.a()) {
                objN6 = new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.h
                    public final Object invoke(Object obj, Object obj2) {
                        return MobileOrderCartFragment.handleStates$lambda$0$5$0(this.a, (MobileOrderInventoryCheckDialogModel) obj, ((Boolean) obj2).booleanValue());
                    }
                };
                mVar.G(objN6);
            }
            Function2 function5 = (Function2) objN6;
            boolean zP7 = mVar.P(mobileOrderCartFragment);
            Object objN7 = mVar.N();
            if (zP7 || objN7 == n1.m.a.a()) {
                objN7 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.i
                    public final Object invoke(Object obj) {
                        return MobileOrderCartFragment.handleStates$lambda$0$6$0(this.a, (MobileOrderInventoryCheckDialogModel) obj);
                    }
                };
                mVar.G(objN7);
            }
            Function1 function6 = (Function1) objN7;
            boolean zP8 = mVar.P(mobileOrderCartFragment);
            Object objN8 = mVar.N();
            if (zP8 || objN8 == n1.m.a.a()) {
                objN8 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.j
                    public final Object invoke(Object obj) {
                        return MobileOrderCartFragment.handleStates$lambda$0$7$0(this.a, (MobileOrderInventoryCheckEventRecorder.InventoryCheckHalfStackAction) obj);
                    }
                };
                mVar.G(objN8);
            }
            MobileOrderCartScreenKt.MobileOrderCartScreen(mobileOrderCartState, function0, function1, function2, function3, function4, function5, function6, (Function1) objN8, mVar, 0, 0);
            if (w.P()) {
                w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit handleStates$lambda$0$0$0(MobileOrderCartFragment mobileOrderCartFragment) {
        mobileOrderCartFragment.getViewModel().onUpsellClicked();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit handleStates$lambda$0$1$0(MobileOrderCartFragment mobileOrderCartFragment) {
        Listener listener = mobileOrderCartFragment.listener;
        if (listener != null) {
            listener.onViewMenuFromCart();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit handleStates$lambda$0$2$0(MobileOrderCartFragment mobileOrderCartFragment) {
        mobileOrderCartFragment.getViewModel().onReviewOrderSummaryClicked();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit handleStates$lambda$0$3$0(MobileOrderCartFragment mobileOrderCartFragment) {
        mobileOrderCartFragment.getViewModel().onAddMoreItemsClicked();
        Listener listener = mobileOrderCartFragment.listener;
        if (listener != null) {
            listener.onViewMenuFromCart();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit handleStates$lambda$0$4$0(MobileOrderCartFragment mobileOrderCartFragment, MobileOrderInventoryCheckDialogModel mobileOrderInventoryCheckDialogModel) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(mobileOrderInventoryCheckDialogModel, "model");
        mobileOrderCartFragment.getViewModel().onHalfStackDismissed(Boolean.FALSE, mobileOrderInventoryCheckDialogModel);
        mobileOrderCartFragment.getViewModel().onReviewOrderSummaryClicked();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit handleStates$lambda$0$5$0(MobileOrderCartFragment mobileOrderCartFragment, MobileOrderInventoryCheckDialogModel mobileOrderInventoryCheckDialogModel, boolean z) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(mobileOrderInventoryCheckDialogModel, "model");
        mobileOrderCartFragment.getViewModel().onHalfStackDismissed(Boolean.valueOf(z), mobileOrderInventoryCheckDialogModel);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit handleStates$lambda$0$6$0(MobileOrderCartFragment mobileOrderCartFragment, MobileOrderInventoryCheckDialogModel mobileOrderInventoryCheckDialogModel) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(mobileOrderInventoryCheckDialogModel, "model");
        MobileOrderCartViewModel.onHalfStackDismissed$default(mobileOrderCartFragment.getViewModel(), null, mobileOrderInventoryCheckDialogModel, 1, null);
        Listener listener = mobileOrderCartFragment.listener;
        if (listener != null) {
            listener.onViewMenuFromCart();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit handleStates$lambda$0$7$0(MobileOrderCartFragment mobileOrderCartFragment, MobileOrderInventoryCheckEventRecorder.InventoryCheckHalfStackAction inventoryCheckHalfStackAction) {
        Intrinsics.checkNotNullParameter(inventoryCheckHalfStackAction, "action");
        mobileOrderCartFragment.getViewModel().onHalfStackActionEvent(inventoryCheckHalfStackAction);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MobileOrderCartViewModel viewModel_delegate$lambda$0(MobileOrderCartFragment mobileOrderCartFragment) {
        return (MobileOrderCartViewModel) v1.d(mobileOrderCartFragment, mobileOrderCartFragment.getViewModelFactory()).a(MobileOrderCartViewModel.class);
    }

    @NotNull
    public final com.disney.wdpro.fnb.commons.k<MobileOrderCartViewModel> getViewModelFactory() {
        com.disney.wdpro.fnb.commons.k<MobileOrderCartViewModel> kVar = this.viewModelFactory;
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
        com.google.common.base.s.F(context instanceof Listener, "activity must implement " + Listener.class.getName(), new Object[0]);
        this.listener = (Listener) context;
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Listener listener = this.listener;
        MobileOrderCartFragmentSubComponent mobileOrderCartFragmentSubComponent = listener != null ? listener.getMobileOrderCartFragmentSubComponent() : null;
        this.component = mobileOrderCartFragmentSubComponent;
        if (mobileOrderCartFragmentSubComponent != null) {
            mobileOrderCartFragmentSubComponent.inject(this);
        }
    }

    @NotNull
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        MobileOrderCartFragmentBinding mobileOrderCartFragmentBindingInflate = MobileOrderCartFragmentBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(mobileOrderCartFragmentBindingInflate, "inflate(...)");
        this.binding = mobileOrderCartFragmentBindingInflate;
        if (mobileOrderCartFragmentBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            mobileOrderCartFragmentBindingInflate = null;
        }
        ConstraintLayout root = mobileOrderCartFragmentBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.core.fragment.MobileOrderBaseFragment
    public void onResume() {
        super.onResume();
        OppActionsActivity oppActions = getOppActions();
        if (oppActions != null) {
            oppActions.removeAllHeaderRightViews();
        }
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        m0<MobileOrderCartViewModel.MobileOrderCartEvent> cartEvents = getViewModel().getCartEvents();
        ViewModelExtKt.a(this, cartEvents);
        cartEvents.observe(this, new MobileOrderCartFragment$inlined$sam$i$androidx_lifecycle_Observer$0(new Function1<MobileOrderCartViewModel.MobileOrderCartEvent, Unit>() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.MobileOrderCartFragment$onViewCreated$$inlined$reObserve$1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m49invoke((MobileOrderCartViewModel.MobileOrderCartEvent) obj);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m49invoke(MobileOrderCartViewModel.MobileOrderCartEvent mobileOrderCartEvent) {
                this.$receiver$inlined.handleHomeMapEvents(mobileOrderCartEvent);
            }
        }));
        handleStates();
        getViewModel().initCart();
        getViewModel().trackEndTimeAction();
    }

    public final void setViewModelFactory(@NotNull com.disney.wdpro.fnb.commons.k<MobileOrderCartViewModel> kVar) {
        Intrinsics.checkNotNullParameter(kVar, "<set-?>");
        this.viewModelFactory = kVar;
    }
}
