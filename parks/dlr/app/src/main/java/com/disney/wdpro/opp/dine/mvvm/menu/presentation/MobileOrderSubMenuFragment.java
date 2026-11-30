package com.disney.wdpro.opp.dine.mvvm.menu.presentation;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.m0;
import androidx.lifecycle.v1;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.fnb.commons.k;
import com.disney.wdpro.fnb.commons.util.ViewModelExtKt;
import com.disney.wdpro.fnb.commons.util.t;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.menu.adapter.PaddingItemDecoration;
import com.disney.wdpro.opp.dine.mvvm.menu.adapter.SubMenuProductModelWrapper;
import com.disney.wdpro.opp.dine.mvvm.menu.adapter.SubMenuViewAdapter;
import com.disney.wdpro.opp.dine.mvvm.menu.adapter.ZeroMenuProductsMessageDA;
import com.disney.wdpro.opp.dine.mvvm.menu.di.MobileOrderSubMenuSubComponent;
import com.disney.wdpro.opp.dine.ui.model.ZeroMenuProductsRecyclerModel;
import com.disney.wdpro.opp.dine.ui.util.ViewExtensionKt;
import com.google.common.base.s;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 92\u00020\u00012\u00020\u0002:\u0002:9B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0018\u001a\u00020\u00072\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J!\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001e\u0010\u0004R\u0018\u0010 \u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0018\u0010#\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0016\u0010&\u001a\u00020%8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b&\u0010'R(\u0010*\u001a\b\u0012\u0004\u0012\u00020)0(8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\u001b\u00104\u001a\u00020)8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R\u0014\u00108\u001a\u0002058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b6\u00107¨\u0006;"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/menu/presentation/MobileOrderSubMenuFragment;", "Lcom/disney/wdpro/opp/dine/mvvm/menu/presentation/MobileOrderMenuBaseFragment;", "Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/ZeroMenuProductsMessageDA$ZeroMenuProductsMessageActions;", "<init>", "()V", "Lcom/disney/wdpro/opp/dine/mvvm/menu/presentation/MobileOrderSubMenuViewModel$MobileOrderSubMenuState;", "state", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "handleScreenStates", "(Lcom/disney/wdpro/opp/dine/mvvm/menu/presentation/MobileOrderSubMenuViewModel$MobileOrderSubMenuState;)V", "Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/SubMenuProductModelWrapper;", "subMenuModelWrapper", "displayProducts", "(Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/SubMenuProductModelWrapper;)V", "Lcom/disney/wdpro/opp/dine/ui/model/ZeroMenuProductsRecyclerModel;", "zeroMenuProductsRecyclerModel", "showZeroProductsMessageView", "(Lcom/disney/wdpro/opp/dine/ui/model/ZeroMenuProductsRecyclerModel;)V", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onFindAnotherRestaurant", "Lcom/disney/wdpro/opp/dine/mvvm/menu/presentation/MobileOrderSubMenuFragment$Listener;", "listener", "Lcom/disney/wdpro/opp/dine/mvvm/menu/presentation/MobileOrderSubMenuFragment$Listener;", "Lcom/disney/wdpro/opp/dine/mvvm/menu/di/MobileOrderSubMenuSubComponent;", "component", "Lcom/disney/wdpro/opp/dine/mvvm/menu/di/MobileOrderSubMenuSubComponent;", "Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/SubMenuViewAdapter;", "subMenuViewAdapter", "Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/SubMenuViewAdapter;", "Lcom/disney/wdpro/fnb/commons/k;", "Lcom/disney/wdpro/opp/dine/mvvm/menu/presentation/MobileOrderSubMenuViewModel;", "viewModelFactorySubMenu", "Lcom/disney/wdpro/fnb/commons/k;", "getViewModelFactorySubMenu", "()Lcom/disney/wdpro/fnb/commons/k;", "setViewModelFactorySubMenu", "(Lcom/disney/wdpro/fnb/commons/k;)V", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lcom/disney/wdpro/opp/dine/mvvm/menu/presentation/MobileOrderSubMenuViewModel;", "viewModel", "Lcom/disney/wdpro/opp/dine/mvvm/menu/presentation/MobileOrderMenuBaseViewModel;", "getBaseViewModel", "()Lcom/disney/wdpro/opp/dine/mvvm/menu/presentation/MobileOrderMenuBaseViewModel;", "baseViewModel", "Companion", "Listener", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMobileOrderSubMenuFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MobileOrderSubMenuFragment.kt\ncom/disney/wdpro/opp/dine/mvvm/menu/presentation/MobileOrderSubMenuFragment\n+ 2 ViewModelExt.kt\ncom/disney/wdpro/fnb/commons/util/ViewModelExtKt\n+ 3 ViewModelExt.kt\ncom/disney/wdpro/fnb/commons/util/ViewModelExtKt$getViewModel$1\n*L\n1#1,158:1\n65#2,2:159\n50#2:161\n67#2:162\n34#2,3:163\n37#2:167\n34#3:166\n*S KotlinDebug\n*F\n+ 1 MobileOrderSubMenuFragment.kt\ncom/disney/wdpro/opp/dine/mvvm/menu/presentation/MobileOrderSubMenuFragment\n*L\n66#1:159,2\n66#1:161\n66#1:162\n42#1:163,3\n42#1:167\n42#1:166\n*E\n"})
public final class MobileOrderSubMenuFragment extends MobileOrderMenuBaseFragment implements ZeroMenuProductsMessageDA.ZeroMenuProductsMessageActions {

    @NotNull
    private static final String ARG_CATEGORY_ID = "category.id.arg";

    @NotNull
    private static final String ARG_PARENT_CATEGORY_NAME = "parent.category.name.arg";

    @Nullable
    private MobileOrderSubMenuSubComponent component;

    @Nullable
    private Listener listener;
    private SubMenuViewAdapter subMenuViewAdapter;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel = t.a(new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.menu.presentation.h
        public final Object invoke() {
            return MobileOrderSubMenuFragment.viewModel_delegate$lambda$0(this.a);
        }
    });

    @Inject
    public k<MobileOrderSubMenuViewModel> viewModelFactorySubMenu;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0005H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/menu/presentation/MobileOrderSubMenuFragment$Companion;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "()V", "ARG_CATEGORY_ID", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "ARG_PARENT_CATEGORY_NAME", "newInstance", "Lcom/disney/wdpro/aligator/FragmentNavigationEntry;", "categoryId", "parentCategoryName", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final FragmentNavigationEntry newInstance(@NotNull String categoryId, @NotNull String parentCategoryName) {
            Intrinsics.checkNotNullParameter(categoryId, "categoryId");
            Intrinsics.checkNotNullParameter(parentCategoryName, "parentCategoryName");
            MobileOrderSubMenuFragment mobileOrderSubMenuFragment = new MobileOrderSubMenuFragment();
            Bundle bundle = new Bundle();
            bundle.putString(MobileOrderSubMenuFragment.ARG_CATEGORY_ID, categoryId);
            bundle.putString(MobileOrderSubMenuFragment.ARG_PARENT_CATEGORY_NAME, parentCategoryName);
            mobileOrderSubMenuFragment.setArguments(bundle);
            FragmentNavigationEntry fragmentNavigationEntryK = new FragmentNavigationEntry.b(mobileOrderSubMenuFragment).withAnimations(new com.disney.wdpro.support.anim.e()).k();
            Intrinsics.checkNotNullExpressionValue(fragmentNavigationEntryK, "build(...)");
            return fragmentNavigationEntryK;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001R\u0014\u0010\u0002\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0006À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/menu/presentation/MobileOrderSubMenuFragment$Listener;", "Lcom/disney/wdpro/opp/dine/mvvm/menu/presentation/MobileOrderMenuBaseFragment$Listener;", "mobileOrderSubMenuSubComponent", "Lcom/disney/wdpro/opp/dine/mvvm/menu/di/MobileOrderSubMenuSubComponent;", "getMobileOrderSubMenuSubComponent", "()Lcom/disney/wdpro/opp/dine/mvvm/menu/di/MobileOrderSubMenuSubComponent;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface Listener extends MobileOrderMenuBaseFragment.Listener {
        @Nullable
        MobileOrderSubMenuSubComponent getMobileOrderSubMenuSubComponent();
    }

    private final void displayProducts(SubMenuProductModelWrapper subMenuModelWrapper) {
        SubMenuViewAdapter subMenuViewAdapter = this.subMenuViewAdapter;
        if (subMenuViewAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("subMenuViewAdapter");
            subMenuViewAdapter = null;
        }
        subMenuViewAdapter.displayProducts(subMenuModelWrapper);
        getBuyFlowActions().enableCartHeaderButton();
    }

    private final MobileOrderSubMenuViewModel getViewModel() {
        return (MobileOrderSubMenuViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleScreenStates(MobileOrderSubMenuViewModel.MobileOrderSubMenuState state) {
        if (state instanceof MobileOrderSubMenuViewModel.MobileOrderSubMenuState.DisplaySubMenu) {
            MobileOrderSubMenuViewModel.MobileOrderSubMenuState.DisplaySubMenu displaySubMenu = (MobileOrderSubMenuViewModel.MobileOrderSubMenuState.DisplaySubMenu) state;
            SubMenuProductModelWrapper subMenuModelWrapper = displaySubMenu.getSubMenuModelWrapper();
            if (subMenuModelWrapper != null) {
                displayProducts(subMenuModelWrapper);
            }
            ZeroMenuProductsRecyclerModel zeroMenuProductsRecyclerModel = displaySubMenu.getZeroMenuProductsRecyclerModel();
            if (zeroMenuProductsRecyclerModel != null) {
                showZeroProductsMessageView(zeroMenuProductsRecyclerModel);
            }
            setHeaderText(displaySubMenu.getHeader());
        }
    }

    @JvmStatic
    @NotNull
    public static final FragmentNavigationEntry newInstance(@NotNull String str, @NotNull String str2) {
        return INSTANCE.newInstance(str, str2);
    }

    private final void showZeroProductsMessageView(ZeroMenuProductsRecyclerModel zeroMenuProductsRecyclerModel) {
        SubMenuViewAdapter subMenuViewAdapter = this.subMenuViewAdapter;
        if (subMenuViewAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("subMenuViewAdapter");
            subMenuViewAdapter = null;
        }
        subMenuViewAdapter.setEmptyView(zeroMenuProductsRecyclerModel);
        getBuyFlowActions().enableCartHeaderButton();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MobileOrderSubMenuViewModel viewModel_delegate$lambda$0(MobileOrderSubMenuFragment mobileOrderSubMenuFragment) {
        return (MobileOrderSubMenuViewModel) v1.d(mobileOrderSubMenuFragment, mobileOrderSubMenuFragment.getViewModelFactorySubMenu()).a(MobileOrderSubMenuViewModel.class);
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.menu.presentation.MobileOrderMenuBaseFragment
    @NotNull
    public MobileOrderMenuBaseViewModel getBaseViewModel() {
        return getViewModel();
    }

    @NotNull
    public final k<MobileOrderSubMenuViewModel> getViewModelFactorySubMenu() {
        k<MobileOrderSubMenuViewModel> kVar = this.viewModelFactorySubMenu;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactorySubMenu");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.opp.dine.mvvm.menu.presentation.MobileOrderMenuBaseFragment, com.disney.wdpro.opp.dine.mvvm.core.fragment.MobileOrderBuyFlowFragment, com.disney.wdpro.opp.dine.mvvm.core.fragment.MobileOrderBaseFragment
    public void onAttach(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        boolean z = context instanceof Listener;
        s.F(z, "Activity must implement " + Listener.class.getName(), new Object[0]);
        this.listener = z ? (Listener) context : null;
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Listener listener = this.listener;
        MobileOrderSubMenuSubComponent mobileOrderSubMenuSubComponent = listener != null ? listener.getMobileOrderSubMenuSubComponent() : null;
        this.component = mobileOrderSubMenuSubComponent;
        if (mobileOrderSubMenuSubComponent != null) {
            mobileOrderSubMenuSubComponent.inject(this);
        }
        this.subMenuViewAdapter = new SubMenuViewAdapter(this, this);
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.menu.adapter.ZeroMenuProductsMessageDA.ZeroMenuProductsMessageActions
    public void onFindAnotherRestaurant() {
        getViewModel().onFindAnotherRestaurantClicked();
        Listener listener = this.listener;
        if (listener != null) {
            listener.navigateToFacilitiesScreenAndCloseCurrent();
        }
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.menu.presentation.MobileOrderMenuBaseFragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        m0<MobileOrderSubMenuViewModel.MobileOrderSubMenuState> subMenuState = getViewModel().getSubMenuState();
        ViewModelExtKt.a(this, subMenuState);
        subMenuState.observe(this, new MobileOrderSubMenuFragment$inlined$sam$i$androidx_lifecycle_Observer$0(new Function1<MobileOrderSubMenuViewModel.MobileOrderSubMenuState, Unit>() { // from class: com.disney.wdpro.opp.dine.mvvm.menu.presentation.MobileOrderSubMenuFragment$onViewCreated$$inlined$reObserve$1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m231invoke((MobileOrderSubMenuViewModel.MobileOrderSubMenuState) obj);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m231invoke(MobileOrderSubMenuViewModel.MobileOrderSubMenuState mobileOrderSubMenuState) {
                this.$receiver$inlined.handleScreenStates(mobileOrderSubMenuState);
            }
        }));
        ViewExtensionKt.setAsGone(getMenuTabsView());
        RecyclerView recyclerView = getRecyclerView();
        recyclerView.setHasFixedSize(true);
        recyclerView.setBackgroundColor(requireContext().getColor(R.color.opp_dine_menu_bg));
        recyclerView.addItemDecoration(new PaddingItemDecoration(recyclerView.getResources().getDimensionPixelSize(R.dimen.margin_xlarge), recyclerView.getResources().getDimensionPixelSize(R.dimen.margin_normal)));
        RecyclerView.h hVar = this.subMenuViewAdapter;
        if (hVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("subMenuViewAdapter");
            hVar = null;
        }
        recyclerView.setAdapter(hVar);
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
        Bundle arguments = getArguments();
        if (arguments != null) {
            String string = arguments.getString(ARG_CATEGORY_ID);
            String string2 = arguments.getString(ARG_PARENT_CATEGORY_NAME);
            if (string2 == null) {
                string2 = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
            }
            if (string == null || StringsKt.isBlank(string)) {
                return;
            }
            getViewModel().displayCategoryDetails(string, string2);
        }
    }

    public final void setViewModelFactorySubMenu(@NotNull k<MobileOrderSubMenuViewModel> kVar) {
        Intrinsics.checkNotNullParameter(kVar, "<set-?>");
        this.viewModelFactorySubMenu = kVar;
    }
}
