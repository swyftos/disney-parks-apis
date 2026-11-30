package com.disney.wdpro.opp.dine.mvvm.menu.presentation;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.lifecycle.m0;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.fnb.commons.util.ViewModelExtKt;
import com.disney.wdpro.fnb.commons.views.ViewExtKt;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.common.FacilityListNavigationListener;
import com.disney.wdpro.opp.dine.common.OppActionsActivity;
import com.disney.wdpro.opp.dine.databinding.OppDineMenuFragmentBinding;
import com.disney.wdpro.opp.dine.mvvm.core.fragment.MobileOrderBuyFlowFragment;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.menu.adapter.MenuItemActions;
import com.disney.wdpro.opp.dine.mvvm.menu.presentation.tab.MenuTabsView;
import com.disney.wdpro.opp.dine.mvvm.product.presentation.ProductNavigationListener;
import com.disney.wdpro.opp.dine.ui.model.MenuProductBaseRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.MenuProductWrapper;
import com.disney.wdpro.opp.dine.ui.util.AnimUtils;
import com.disney.wdpro.opp.dine.ui.util.ViewAnimationExtensionKt;
import com.google.common.base.s;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\b'\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002:\u0001EB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#H\u0016J&\u0010$\u001a\u0004\u0018\u00010\u00152\u0006\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010(2\b\u0010)\u001a\u0004\u0018\u00010*H\u0016J\u001a\u0010+\u001a\u00020!2\u0006\u0010,\u001a\u00020\u00152\b\u0010)\u001a\u0004\u0018\u00010*H\u0016J\u0012\u0010-\u001a\u00020!2\b\u0010.\u001a\u0004\u0018\u00010/H\u0002J\u0010\u00100\u001a\u00020!2\u0006\u00101\u001a\u000202H\u0002J\b\u00103\u001a\u00020!H\u0002J\b\u00104\u001a\u00020!H\u0002J\u0012\u00105\u001a\u00020!2\b\u00106\u001a\u0004\u0018\u000107H\u0004J\u0010\u00108\u001a\u00020!2\u0006\u00109\u001a\u00020\u0003H\u0016J\u0010\u0010:\u001a\u00020!2\u0006\u0010;\u001a\u00020<H\u0002J\b\u0010=\u001a\u00020!H\u0016J\u0006\u0010>\u001a\u00020!J\u0010\u0010?\u001a\u00020!2\u0006\u0010@\u001a\u00020*H\u0016J&\u0010A\u001a\u00020!2\b\u0010B\u001a\u0004\u0018\u0001072\b\u0010C\u001a\u0004\u0018\u0001072\b\u0010D\u001a\u0004\u0018\u000107H\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R\u001a\u0010\f\u001a\u00020\rX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0015X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082.¢\u0006\u0002\n\u0000R\u0011\u0010\u0019\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001bR\u0012\u0010\u001c\u001a\u00020\u001dX¦\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001f¨\u0006F"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/menu/presentation/MobileOrderMenuBaseFragment;", "Lcom/disney/wdpro/opp/dine/mvvm/core/fragment/MobileOrderBuyFlowFragment;", "Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/MenuItemActions;", "Lcom/disney/wdpro/opp/dine/ui/model/MenuProductBaseRecyclerModel;", "<init>", "()V", "listener", "Lcom/disney/wdpro/opp/dine/mvvm/menu/presentation/MobileOrderMenuBaseFragment$Listener;", "menuRecyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "viewMyOrderBtn", "Landroid/widget/Button;", "menuTabsView", "Lcom/disney/wdpro/opp/dine/mvvm/menu/presentation/tab/MenuTabsView;", "getMenuTabsView", "()Lcom/disney/wdpro/opp/dine/mvvm/menu/presentation/tab/MenuTabsView;", "setMenuTabsView", "(Lcom/disney/wdpro/opp/dine/mvvm/menu/presentation/tab/MenuTabsView;)V", "viewMyOrderButtonAnimator", "Landroid/animation/Animator;", "rootView", "Landroid/view/View;", "menuBottomContainer", "binding", "Lcom/disney/wdpro/opp/dine/databinding/OppDineMenuFragmentBinding;", "recyclerView", "getRecyclerView", "()Landroidx/recyclerview/widget/RecyclerView;", "baseViewModel", "Lcom/disney/wdpro/opp/dine/mvvm/menu/presentation/MobileOrderMenuBaseViewModel;", "getBaseViewModel", "()Lcom/disney/wdpro/opp/dine/mvvm/menu/presentation/MobileOrderMenuBaseViewModel;", "onAttach", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "context", "Landroid/content/Context;", "onCreateView", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "view", "handleScreenEvents", "event", "Lcom/disney/wdpro/opp/dine/mvvm/menu/presentation/MobileOrderMenuBaseViewModel$MobileOrderMenuBaseEvent;", "showViewMyOrderButton", "showAnim", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "hideViewMyOrderButton", "navigateToCartScreen", "setHeaderText", "headerText", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "onClickMenuItem", "menuItem", "goToProductDetail", "productWrapper", "Lcom/disney/wdpro/opp/dine/ui/model/MenuProductWrapper;", "prepareToShowLoader", "hideLoader", "onSaveInstanceState", "outState", "menuItemImageLoadFailure", "url", "name", "id", "Listener", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMobileOrderMenuBaseFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MobileOrderMenuBaseFragment.kt\ncom/disney/wdpro/opp/dine/mvvm/menu/presentation/MobileOrderMenuBaseFragment\n+ 2 ViewModelExt.kt\ncom/disney/wdpro/fnb/commons/util/ViewModelExtKt\n+ 3 ViewAnimationExtension.kt\ncom/disney/wdpro/opp/dine/ui/util/ViewAnimationExtensionKt\n*L\n1#1,187:1\n65#2,2:188\n50#2:190\n67#2:191\n128#3,7:192\n*S KotlinDebug\n*F\n+ 1 MobileOrderMenuBaseFragment.kt\ncom/disney/wdpro/opp/dine/mvvm/menu/presentation/MobileOrderMenuBaseFragment\n*L\n77#1:188,2\n77#1:190\n77#1:191\n95#1:192,7\n*E\n"})
public abstract class MobileOrderMenuBaseFragment extends MobileOrderBuyFlowFragment implements MenuItemActions<MenuProductBaseRecyclerModel> {
    public static final int $stable = 8;
    private OppDineMenuFragmentBinding binding;
    private Listener listener;
    private View menuBottomContainer;
    private RecyclerView menuRecyclerView;
    public MenuTabsView menuTabsView;
    private View rootView;
    private Button viewMyOrderBtn;
    private Animator viewMyOrderButtonAnimator;

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u00012\u00020\u0002ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0003À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/menu/presentation/MobileOrderMenuBaseFragment$Listener;", "Lcom/disney/wdpro/opp/dine/mvvm/product/presentation/ProductNavigationListener;", "Lcom/disney/wdpro/opp/dine/common/FacilityListNavigationListener;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface Listener extends ProductNavigationListener, FacilityListNavigationListener {
    }

    private final void goToProductDetail(MenuProductWrapper productWrapper) {
        Listener listener = this.listener;
        if (listener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("listener");
            listener = null;
        }
        listener.goToProductScreen(productWrapper);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleScreenEvents(MobileOrderMenuBaseViewModel.MobileOrderMenuBaseEvent event) {
        if (event instanceof MobileOrderMenuBaseViewModel.MobileOrderMenuBaseEvent.NavigateToProductDetail) {
            goToProductDetail(((MobileOrderMenuBaseViewModel.MobileOrderMenuBaseEvent.NavigateToProductDetail) event).getMenuProductWrapper());
            return;
        }
        if (event instanceof MobileOrderMenuBaseViewModel.MobileOrderMenuBaseEvent.NavigateToCartScreen) {
            navigateToCartScreen();
            return;
        }
        if (event instanceof MobileOrderMenuBaseViewModel.MobileOrderMenuBaseEvent.DisplayMyOrderButton) {
            MobileOrderMenuBaseViewModel.MobileOrderMenuBaseEvent.DisplayMyOrderButton displayMyOrderButton = (MobileOrderMenuBaseViewModel.MobileOrderMenuBaseEvent.DisplayMyOrderButton) event;
            if (displayMyOrderButton.getShowButton()) {
                showViewMyOrderButton(displayMyOrderButton.getWithAnimation());
            } else {
                hideViewMyOrderButton();
            }
        }
    }

    private final void hideViewMyOrderButton() {
        Button button = this.viewMyOrderBtn;
        if (button == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewMyOrderBtn");
            button = null;
        }
        ViewExtKt.i(button);
    }

    private final void navigateToCartScreen() {
        getBuyFlowActions().showCart();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$0(MobileOrderMenuBaseFragment mobileOrderMenuBaseFragment, View view) {
        mobileOrderMenuBaseFragment.getBaseViewModel().analyticsTrackActionCheckout();
        mobileOrderMenuBaseFragment.getBuyFlowActions().onViewMyOrderBtnClicked();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$2(MobileOrderMenuBaseFragment mobileOrderMenuBaseFragment, View view) {
        mobileOrderMenuBaseFragment.getBaseViewModel().onCartHeaderButtonClicked();
    }

    private final void showViewMyOrderButton(boolean showAnim) {
        Button button = null;
        Animator animator = null;
        if (showAnim) {
            Button button2 = this.viewMyOrderBtn;
            if (button2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewMyOrderBtn");
                button2 = null;
            }
            if (button2.getVisibility() != 0) {
                Animator animator2 = this.viewMyOrderButtonAnimator;
                if (animator2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewMyOrderButtonAnimator");
                } else {
                    animator = animator2;
                }
                animator.start();
                return;
            }
        }
        Button button3 = this.viewMyOrderBtn;
        if (button3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewMyOrderBtn");
        } else {
            button = button3;
        }
        ViewExtKt.j(button);
    }

    @NotNull
    public abstract MobileOrderMenuBaseViewModel getBaseViewModel();

    @NotNull
    public final MenuTabsView getMenuTabsView() {
        MenuTabsView menuTabsView = this.menuTabsView;
        if (menuTabsView != null) {
            return menuTabsView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("menuTabsView");
        return null;
    }

    @NotNull
    public final RecyclerView getRecyclerView() {
        RecyclerView recyclerView = this.menuRecyclerView;
        if (recyclerView != null) {
            return recyclerView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("menuRecyclerView");
        return null;
    }

    public final void hideLoader() {
        View view = this.menuBottomContainer;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("menuBottomContainer");
            view = null;
        }
        ViewExtKt.j(view);
        OppActionsActivity oppActions = getOppActions();
        if (oppActions != null) {
            oppActions.showHideHeader(true);
        }
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.menu.adapter.MenuItemActions
    public void menuItemImageLoadFailure(@Nullable String url, @Nullable String name, @Nullable String id) {
        getBaseViewModel().recordProductImageLoadFailure(url, name, id);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.opp.dine.mvvm.core.fragment.MobileOrderBuyFlowFragment, com.disney.wdpro.opp.dine.mvvm.core.fragment.MobileOrderBaseFragment
    public void onAttach(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        s.F(context instanceof Listener, "Activity must implement " + Listener.class.getName(), new Object[0]);
        this.listener = (Listener) context;
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.menu.adapter.MenuItemActions
    public void onClickMenuItem(@NotNull MenuProductBaseRecyclerModel menuItem) {
        Intrinsics.checkNotNullParameter(menuItem, "menuItem");
        getBaseViewModel().onMenuProductSelected(menuItem);
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        OppDineMenuFragmentBinding oppDineMenuFragmentBindingInflate = OppDineMenuFragmentBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(oppDineMenuFragmentBindingInflate, "inflate(...)");
        this.binding = oppDineMenuFragmentBindingInflate;
        if (oppDineMenuFragmentBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            oppDineMenuFragmentBindingInflate = null;
        }
        RelativeLayout root = oppDineMenuFragmentBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        this.rootView = root;
        if (root != null) {
            return root;
        }
        Intrinsics.throwUninitializedPropertyAccessException("rootView");
        return null;
    }

    public void onSaveInstanceState(@NotNull Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        getBaseViewModel().onSaveInstanceState(outState);
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        getLifecycle().a(getBaseViewModel());
        m0<MobileOrderMenuBaseViewModel.MobileOrderMenuBaseEvent> baseMenuEvents = getBaseViewModel().getBaseMenuEvents();
        ViewModelExtKt.a(this, baseMenuEvents);
        baseMenuEvents.observe(this, new MobileOrderMenuBaseFragment$inlined$sam$i$androidx_lifecycle_Observer$0(new Function1<MobileOrderMenuBaseViewModel.MobileOrderMenuBaseEvent, Unit>() { // from class: com.disney.wdpro.opp.dine.mvvm.menu.presentation.MobileOrderMenuBaseFragment$onViewCreated$$inlined$reObserve$1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m227invoke((MobileOrderMenuBaseViewModel.MobileOrderMenuBaseEvent) obj);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m227invoke(MobileOrderMenuBaseViewModel.MobileOrderMenuBaseEvent mobileOrderMenuBaseEvent) {
                this.$receiver$inlined.handleScreenEvents(mobileOrderMenuBaseEvent);
            }
        }));
        getBaseViewModel().onRestore(savedInstanceState);
        OppDineMenuFragmentBinding oppDineMenuFragmentBinding = this.binding;
        Button button = null;
        if (oppDineMenuFragmentBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            oppDineMenuFragmentBinding = null;
        }
        RecyclerView recyclerView = oppDineMenuFragmentBinding.oppMenuRecyclerView;
        Intrinsics.checkNotNullExpressionValue(recyclerView, "oppMenuRecyclerView");
        this.menuRecyclerView = recyclerView;
        OppDineMenuFragmentBinding oppDineMenuFragmentBinding2 = this.binding;
        if (oppDineMenuFragmentBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            oppDineMenuFragmentBinding2 = null;
        }
        Button button2 = oppDineMenuFragmentBinding2.oppMenuViewMyorderBtn;
        Intrinsics.checkNotNullExpressionValue(button2, "oppMenuViewMyorderBtn");
        this.viewMyOrderBtn = button2;
        OppDineMenuFragmentBinding oppDineMenuFragmentBinding3 = this.binding;
        if (oppDineMenuFragmentBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            oppDineMenuFragmentBinding3 = null;
        }
        MenuTabsView menuTabsView = oppDineMenuFragmentBinding3.oppDineMenuTabList;
        Intrinsics.checkNotNullExpressionValue(menuTabsView, "oppDineMenuTabList");
        setMenuTabsView(menuTabsView);
        OppDineMenuFragmentBinding oppDineMenuFragmentBinding4 = this.binding;
        if (oppDineMenuFragmentBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            oppDineMenuFragmentBinding4 = null;
        }
        FrameLayout frameLayout = oppDineMenuFragmentBinding4.oppMenuViewBottomSection;
        Intrinsics.checkNotNullExpressionValue(frameLayout, "oppMenuViewBottomSection");
        this.menuBottomContainer = frameLayout;
        Button button3 = this.viewMyOrderBtn;
        if (button3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewMyOrderBtn");
            button3 = null;
        }
        button3.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.opp.dine.mvvm.menu.presentation.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                MobileOrderMenuBaseFragment.onViewCreated$lambda$0(this.a, view2);
            }
        });
        Button button4 = this.viewMyOrderBtn;
        if (button4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewMyOrderBtn");
        } else {
            button = button4;
        }
        ObjectAnimator objectAnimatorAnimatorTranslateY = ViewAnimationExtensionKt.animatorTranslateY(button, AnimUtils.getFloat(getResources(), R.dimen.opp_dine_menu_view_my_order_button_anim_from), AnimUtils.getFloat(getResources(), R.dimen.opp_dine_menu_view_my_order_button_anim_to), getResources().getInteger(R.integer.opp_dine_duration_slow));
        objectAnimatorAnimatorTranslateY.addListener(new AnimatorListenerAdapter() { // from class: com.disney.wdpro.opp.dine.mvvm.menu.presentation.MobileOrderMenuBaseFragment$onViewCreated$$inlined$addOnStartAnimationListener$1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationStart(animation);
                Button button5 = this.this$0.viewMyOrderBtn;
                if (button5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewMyOrderBtn");
                    button5 = null;
                }
                ViewExtKt.j(button5);
            }
        });
        this.viewMyOrderButtonAnimator = objectAnimatorAnimatorTranslateY;
        getBuyFlowActions().addCartHeaderButton(new View.OnClickListener() { // from class: com.disney.wdpro.opp.dine.mvvm.menu.presentation.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                MobileOrderMenuBaseFragment.onViewCreated$lambda$2(this.a, view2);
            }
        });
        getBuyFlowActions().disableCartHeaderButton();
    }

    public void prepareToShowLoader() {
        ViewExtKt.i(getMenuTabsView());
        View view = this.menuBottomContainer;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("menuBottomContainer");
            view = null;
        }
        ViewExtKt.i(view);
        OppActionsActivity oppActions = getOppActions();
        if (oppActions != null) {
            oppActions.showHideHeader(false);
        }
    }

    protected final void setHeaderText(@Nullable String headerText) {
        OppActionsActivity oppActions;
        if (headerText == null || StringsKt.isBlank(headerText) || (oppActions = getOppActions()) == null) {
            return;
        }
        oppActions.setHeaderTitle(headerText);
    }

    public final void setMenuTabsView(@NotNull MenuTabsView menuTabsView) {
        Intrinsics.checkNotNullParameter(menuTabsView, "<set-?>");
        this.menuTabsView = menuTabsView;
    }
}
