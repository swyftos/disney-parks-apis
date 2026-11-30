package com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_party.ui;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.lifecycle.v1;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.r;
import com.disney.wdpro.ma.accessibility.AccessibilityManagerExtensionsKt;
import com.disney.wdpro.ma.accessibility.delegates.MARecyclerViewAccessibilityDelegate;
import com.disney.wdpro.ma.orion.ui.R;
import com.disney.wdpro.ma.orion.ui.common.models.OrionFullScreenLoaderConfig;
import com.disney.wdpro.ma.orion.ui.common.ui.OrionFragment;
import com.disney.wdpro.ma.orion.ui.common.ui.loader.OrionVistaLoaderOverlay;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_party.di.activity.OrionFlexModsChangePartyActivitySubComponentProvider;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_party.di.fragment.OrionFlexModsChangePartyFragmentModule;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_party.navigation.OrionFlexModsChangePartyNavData;
import com.disney.wdpro.ma.orion.ui.party.common.OrionPartyScreenConfig;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.choose_party.accessibility.helper.MAPartyAccessibilityGuestOnClickHelper;
import com.disney.wdpro.ma.support.choose_party.adapter.MAPartyMemberSelectionDiffUtilAdapter;
import com.disney.wdpro.ma.support.choose_party.adapter.delegates.MANoGuestsMessageDelegateAdapter;
import com.disney.wdpro.ma.support.choose_party.adapter.delegates.MAPartyMemberDelegateAdapter;
import com.disney.wdpro.ma.support.choose_party.adapter.delegates.MASelectAllDelegateAdapter;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.vm.MAViewModelFactory;
import com.disney.wdpro.ma.support.list_ui.adapter.MAStickyHeaderLinearLayoutManager;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MADisplayMessageDelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MAHorzLineDelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MAHyperionButtonDelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MAImageWithMessageDelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MAStickyHeaderDelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MATitleWithMessageDelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MAUnableToDisplayDelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import com.disney.wdpro.ma.support.list_ui.adapter.recyclerview.MAViewHolderReUserItemAnimator;
import com.disney.wdpro.ma.view_commons.ViewExtensionsKt;
import com.disney.wdpro.support.dialog.Banner;
import com.disney.wdpro.support.views.HyperionButton;
import java.util.List;
import javax.inject.Inject;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 O2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001OB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J&\u00100\u001a\u0004\u0018\u0001012\u0006\u00102\u001a\u0002032\b\u00104\u001a\u0004\u0018\u0001052\b\u00106\u001a\u0004\u0018\u000107H\u0016J\b\u00108\u001a\u000209H\u0016J\u001a\u0010:\u001a\u0002092\u0006\u0010;\u001a\u0002012\b\u00106\u001a\u0004\u0018\u000107H\u0016J\u0012\u0010<\u001a\u0002092\b\u00106\u001a\u0004\u0018\u000107H\u0017J\u0010\u0010=\u001a\u0002092\u0006\u0010>\u001a\u00020-H\u0016J\u0018\u0010?\u001a\u0002092\u0006\u0010@\u001a\u00020A2\u0006\u0010>\u001a\u00020-H\u0016J\u0010\u0010B\u001a\u0002092\u0006\u0010C\u001a\u00020DH\u0014J\b\u0010E\u001a\u000209H\u0014J\u0010\u0010F\u001a\u0002092\u0006\u0010G\u001a\u00020HH\u0002J\b\u0010I\u001a\u000209H\u0002J\u0016\u0010J\u001a\u0002092\f\u0010K\u001a\b\u0012\u0004\u0012\u00020M0LH\u0002J\b\u0010N\u001a\u000209H\u0002R$\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001e\u0010\r\u001a\u00020\u000e8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001b\u0010\u0013\u001a\u00020\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0014\u0010\u0015R\u001e\u0010\u0018\u001a\u00020\u00198\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001e\u0010\u001e\u001a\u00020\u001f8\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u000e\u0010$\u001a\u00020%X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020'X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020)X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020+X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020-X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010.\u001a\u0004\u0018\u00010/X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006P"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_party/ui/OrionFlexModsChangePartyFragment;", "Lcom/disney/wdpro/ma/orion/ui/common/ui/OrionFragment;", "Lcom/disney/wdpro/ma/support/choose_party/adapter/delegates/MAPartyMemberDelegateAdapter$Listener;", "Lcom/disney/wdpro/ma/support/choose_party/adapter/delegates/MASelectAllDelegateAdapter$Listener;", "<init>", "()V", "viewModelFactory", "Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_party/ui/OrionFlexModsChangePartyViewModel;", "getViewModelFactory$orion_ui_release", "()Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "setViewModelFactory$orion_ui_release", "(Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;)V", "screenConfig", "Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyScreenConfig;", "getScreenConfig", "()Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyScreenConfig;", "setScreenConfig", "(Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyScreenConfig;)V", "viewModel", "getViewModel", "()Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_party/ui/OrionFlexModsChangePartyViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "assetTypeRenderersFactory", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "getAssetTypeRenderersFactory", "()Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "setAssetTypeRenderersFactory", "(Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;)V", "accessibilityOnClickHelper", "Lcom/disney/wdpro/ma/support/choose_party/accessibility/helper/MAPartyAccessibilityGuestOnClickHelper;", "getAccessibilityOnClickHelper$orion_ui_release", "()Lcom/disney/wdpro/ma/support/choose_party/accessibility/helper/MAPartyAccessibilityGuestOnClickHelper;", "setAccessibilityOnClickHelper$orion_ui_release", "(Lcom/disney/wdpro/ma/support/choose_party/accessibility/helper/MAPartyAccessibilityGuestOnClickHelper;)V", "layoutManager", "Landroidx/recyclerview/widget/LinearLayoutManager;", "adapter", "Lcom/disney/wdpro/ma/support/choose_party/adapter/MAPartyMemberSelectionDiffUtilAdapter;", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "continueButton", "Lcom/disney/wdpro/support/views/HyperionButton;", "isInitialLoad", "", "loaderOverlay", "Lcom/disney/wdpro/ma/orion/ui/common/ui/loader/OrionVistaLoaderOverlay;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onDestroyView", "", "onViewCreated", "view", "onActivityCreated", "onSelectAllGuestsSelected", "isSelected", "onGuestSelected", "guestId", "", "showLoading", "loaderConfig", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFullScreenLoaderConfig;", "dismissLoading", "onUIStateChange", "state", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_party/ui/OrionFlexModsChangePartyViewModel$UIState;", "injectDependencies", "updateItemsToDisplay", "updatedItems", "", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "initializeRecyclerView", "Companion", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionFlexModsChangePartyFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionFlexModsChangePartyFragment.kt\ncom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_party/ui/OrionFlexModsChangePartyFragment\n+ 2 BundleExtensions.kt\ncom/disney/wdpro/ma/support/core/extensions/BundleExtensionsKt\n+ 3 ViewComponentExtensions.kt\ncom/disney/wdpro/ma/support/core/vm/ViewComponentExtensionsKt\n+ 4 ViewComponentExtensions.kt\ncom/disney/wdpro/ma/support/core/vm/ViewComponentExtensionsKt$getViewModel$1\n*L\n1#1,296:1\n9#2,4:297\n10#3,3:301\n13#3:305\n10#4:304\n*S KotlinDebug\n*F\n+ 1 OrionFlexModsChangePartyFragment.kt\ncom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_party/ui/OrionFlexModsChangePartyFragment\n*L\n103#1:297,4\n58#1:301,3\n58#1:305\n58#1:304\n*E\n"})
public final class OrionFlexModsChangePartyFragment extends OrionFragment implements MAPartyMemberDelegateAdapter.Listener, MASelectAllDelegateAdapter.Listener {

    @NotNull
    private static final String ARG_CHANGE_PARTY_NAV_DATA_KEY = "changePartyNavData";

    @NotNull
    private static final String LOADER_TAG = "OrionFlexModsChangePartyLoader";

    @Inject
    public MAPartyAccessibilityGuestOnClickHelper accessibilityOnClickHelper;
    private MAPartyMemberSelectionDiffUtilAdapter adapter;

    @Inject
    public MAAssetTypeRendererFactory assetTypeRenderersFactory;
    private HyperionButton continueButton;
    private LinearLayoutManager layoutManager;

    @Nullable
    private OrionVistaLoaderOverlay loaderOverlay;
    private RecyclerView recyclerView;

    @Inject
    public OrionPartyScreenConfig screenConfig;

    @Inject
    public MAViewModelFactory<OrionFlexModsChangePartyViewModel> viewModelFactory;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_party.ui.a
        public final Object invoke() {
            return OrionFlexModsChangePartyFragment.viewModel_delegate$lambda$0(this.a);
        }
    });
    private boolean isInitialLoad = true;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_party/ui/OrionFlexModsChangePartyFragment$Companion;", "", "<init>", "()V", "LOADER_TAG", "", "createNewInstance", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_party/ui/OrionFlexModsChangePartyFragment;", "navData", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_party/navigation/OrionFlexModsChangePartyNavData;", "ARG_CHANGE_PARTY_NAV_DATA_KEY", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final OrionFlexModsChangePartyFragment createNewInstance(@NotNull OrionFlexModsChangePartyNavData navData) {
            Intrinsics.checkNotNullParameter(navData, "navData");
            OrionFlexModsChangePartyFragment orionFlexModsChangePartyFragment = new OrionFlexModsChangePartyFragment();
            Bundle bundle = new Bundle();
            bundle.putParcelable(OrionFlexModsChangePartyFragment.ARG_CHANGE_PARTY_NAV_DATA_KEY, navData);
            orionFlexModsChangePartyFragment.setArguments(bundle);
            return orionFlexModsChangePartyFragment;
        }

        private Companion() {
        }
    }

    private final OrionFlexModsChangePartyViewModel getViewModel() {
        return (OrionFlexModsChangePartyViewModel) this.viewModel.getValue();
    }

    private final void initializeRecyclerView() {
        MAStickyHeaderLinearLayoutManager linearLayoutManager;
        RecyclerView.h hVar = null;
        this.adapter = new MAPartyMemberSelectionDiffUtilAdapter(MapsKt.mutableMapOf(new Pair[]{TuplesKt.to(Integer.valueOf(MASelectAllDelegateAdapter.Companion.getVIEW_TYPE()), new MASelectAllDelegateAdapter(this)), TuplesKt.to(Integer.valueOf(MAHorzLineDelegateAdapter.Companion.getVIEW_TYPE()), new MAHorzLineDelegateAdapter()), TuplesKt.to(Integer.valueOf(MAStickyHeaderDelegateAdapter.Companion.getVIEW_TYPE()), new MAStickyHeaderDelegateAdapter()), TuplesKt.to(Integer.valueOf(MADisplayMessageDelegateAdapter.Companion.getVIEW_TYPE()), new MADisplayMessageDelegateAdapter((MADisplayMessageDelegateAdapter.Listener) null, 1, (DefaultConstructorMarker) null)), TuplesKt.to(Integer.valueOf(MAPartyMemberDelegateAdapter.Companion.getVIEW_TYPE()), new MAPartyMemberDelegateAdapter(this, getRendererFactory())), TuplesKt.to(Integer.valueOf(MAUnableToDisplayDelegateAdapter.Companion.getVIEW_TYPE()), new MAUnableToDisplayDelegateAdapter(getRendererFactory())), TuplesKt.to(Integer.valueOf(MANoGuestsMessageDelegateAdapter.Companion.getVIEW_TYPE()), new MANoGuestsMessageDelegateAdapter()), TuplesKt.to(Integer.valueOf(MAImageWithMessageDelegateAdapter.Companion.getVIEW_TYPE()), new MAImageWithMessageDelegateAdapter(getRendererFactory())), TuplesKt.to(Integer.valueOf(MATitleWithMessageDelegateAdapter.Companion.getVIEW_TYPE()), new MATitleWithMessageDelegateAdapter()), TuplesKt.to(Integer.valueOf(MAHyperionButtonDelegateAdapter.Companion.getVIEW_TYPE()), new MAHyperionButtonDelegateAdapter())}));
        View view = this.recyclerView;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            view = null;
        }
        if (AccessibilityManagerExtensionsKt.isScreenReaderOn(getAccessibilityManager(view))) {
            linearLayoutManager = new LinearLayoutManager(requireContext(), 1, false);
        } else {
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            linearLayoutManager = new MAStickyHeaderLinearLayoutManager(contextRequireContext, 1, false);
        }
        this.layoutManager = linearLayoutManager;
        RecyclerView recyclerView = this.recyclerView;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView = null;
        }
        RecyclerView.q qVar = this.layoutManager;
        if (qVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutManager");
            qVar = null;
        }
        recyclerView.setLayoutManager(qVar);
        RecyclerView recyclerView2 = this.recyclerView;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView2 = null;
        }
        RecyclerView.h hVar2 = this.adapter;
        if (hVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        } else {
            hVar = hVar2;
        }
        recyclerView2.setAdapter(hVar);
    }

    private final void injectDependencies() {
        OrionFlexModsChangePartyActivitySubComponentProvider orionFlexModsChangePartyActivitySubComponentProviderRequireActivity = requireActivity();
        Intrinsics.checkNotNull(orionFlexModsChangePartyActivitySubComponentProviderRequireActivity, "null cannot be cast to non-null type com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_party.di.activity.OrionFlexModsChangePartyActivitySubComponentProvider");
        orionFlexModsChangePartyActivitySubComponentProviderRequireActivity.getFlexModsChangePartyActivitySubComponent().getFlexModsChangePartySubComponentBuilder().partyModule(new OrionFlexModsChangePartyFragmentModule(this)).build().inject(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit onActivityCreated$lambda$0(OrionFlexModsChangePartyFragment orionFlexModsChangePartyFragment, OrionFlexModsChangePartyViewModel.UIState uIState) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNull(uIState);
        orionFlexModsChangePartyFragment.onUIStateChange(uIState);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onActivityCreated$lambda$1(OrionFlexModsChangePartyFragment orionFlexModsChangePartyFragment, OrionFlexModsChangePartyNavData orionFlexModsChangePartyNavData) {
        if (!orionFlexModsChangePartyFragment.isInitialLoad) {
            orionFlexModsChangePartyFragment.getViewModel().resumeFlow();
        } else {
            orionFlexModsChangePartyFragment.getViewModel().initFlow(orionFlexModsChangePartyNavData);
            orionFlexModsChangePartyFragment.isInitialLoad = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onActivityCreated$lambda$2(OrionFlexModsChangePartyFragment orionFlexModsChangePartyFragment) {
        View view = orionFlexModsChangePartyFragment.recyclerView;
        View view2 = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            view = null;
        }
        view.setFocusable(true);
        View view3 = orionFlexModsChangePartyFragment.continueButton;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("continueButton");
        } else {
            view2 = view3;
        }
        view2.setFocusable(true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void onUIStateChange(OrionFlexModsChangePartyViewModel.UIState state) throws NoWhenBranchMatchedException {
        View view = null;
        if (state instanceof OrionFlexModsChangePartyViewModel.UIState.Loading) {
            showLoading(((OrionFlexModsChangePartyViewModel.UIState.Loading) state).getLoaderConfig());
        } else if (state instanceof OrionFlexModsChangePartyViewModel.UIState.ScreenContentObtained) {
            OrionFlexModsChangePartyViewModel.UIState.ScreenContentObtained screenContentObtained = (OrionFlexModsChangePartyViewModel.UIState.ScreenContentObtained) state;
            getNavHeaderHelper().setTitle(screenContentObtained.getScreenTitle());
            showLoading(screenContentObtained.getLoaderConfig());
        } else if (state instanceof OrionFlexModsChangePartyViewModel.UIState.AllGuestsRetrieved) {
            View view2 = this.continueButton;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("continueButton");
                view2 = null;
            }
            view2.setVisibility(0);
            TextView textView = this.continueButton;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("continueButton");
                textView = null;
            }
            OrionFlexModsChangePartyViewModel.UIState.AllGuestsRetrieved allGuestsRetrieved = (OrionFlexModsChangePartyViewModel.UIState.AllGuestsRetrieved) state;
            textView.setText(allGuestsRetrieved.getContinueCta().getText());
            View view3 = this.continueButton;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("continueButton");
                view3 = null;
            }
            view3.setContentDescription(allGuestsRetrieved.getContinueCta().getAccessibilityText());
            updateItemsToDisplay(allGuestsRetrieved.getViewTypes());
            dismissLoading();
        } else if (state instanceof OrionFlexModsChangePartyViewModel.UIState.GuestSelected) {
            OrionFlexModsChangePartyViewModel.UIState.GuestSelected guestSelected = (OrionFlexModsChangePartyViewModel.UIState.GuestSelected) state;
            updateItemsToDisplay(guestSelected.getViewTypes());
            MAPartyAccessibilityGuestOnClickHelper accessibilityOnClickHelper$orion_ui_release = getAccessibilityOnClickHelper$orion_ui_release();
            List<MADiffUtilAdapterItem> viewTypes = guestSelected.getViewTypes();
            RecyclerView recyclerView = this.recyclerView;
            if (recyclerView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                recyclerView = null;
            }
            accessibilityOnClickHelper$orion_ui_release.focusAndAnnounceMessage(viewTypes, recyclerView, guestSelected.getAccessibilityMessage(), guestSelected.getAccessibilityFocusId());
            if (guestSelected.isUnderMaxPartySize()) {
                Banner.dismissCurrentBanner();
            }
        } else if (state instanceof OrionFlexModsChangePartyViewModel.UIState.SelectAllSelected) {
            OrionFlexModsChangePartyViewModel.UIState.SelectAllSelected selectAllSelected = (OrionFlexModsChangePartyViewModel.UIState.SelectAllSelected) state;
            updateItemsToDisplay(selectAllSelected.getViewTypes());
            if (!selectAllSelected.isAllSelected()) {
                Banner.dismissCurrentBanner();
            }
            View view4 = getView();
            if (view4 != null) {
                announceForAccessibilityIfScreenReaderOn(view4, selectAllSelected.getAccessibilityText());
            }
        } else if (state instanceof OrionFlexModsChangePartyViewModel.UIState.ResumeScreenState) {
            OrionFlexModsChangePartyViewModel.UIState.ResumeScreenState resumeScreenState = (OrionFlexModsChangePartyViewModel.UIState.ResumeScreenState) state;
            getNavHeaderHelper().setTitle(resumeScreenState.getScreenTitle());
            View view5 = this.continueButton;
            if (view5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("continueButton");
                view5 = null;
            }
            view5.setVisibility(0);
            updateItemsToDisplay(resumeScreenState.getViewTypes());
            dismissLoading();
        } else if (state instanceof OrionFlexModsChangePartyViewModel.UIState.GuestRetrievalError) {
            View view6 = this.continueButton;
            if (view6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("continueButton");
                view6 = null;
            }
            view6.setVisibility(8);
            OrionFlexModsChangePartyViewModel.UIState.GuestRetrievalError guestRetrievalError = (OrionFlexModsChangePartyViewModel.UIState.GuestRetrievalError) state;
            getNavHeaderHelper().setTitle(guestRetrievalError.getSnowballHeaderText());
            r rVar = this.adapter;
            if (rVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                rVar = null;
            }
            rVar.submitList(guestRetrievalError.getViewTypes());
            dismissLoading();
            showErrorBanner(guestRetrievalError.getError(), guestRetrievalError.getLoaderConfig(), guestRetrievalError.getGoBackOnDismiss(), guestRetrievalError.getRetryTask(), guestRetrievalError.getThrowable());
        } else {
            if (!(state instanceof OrionFlexModsChangePartyViewModel.UIState.Error)) {
                throw new NoWhenBranchMatchedException();
            }
            dismissLoading();
            OrionFlexModsChangePartyViewModel.UIState.Error error = (OrionFlexModsChangePartyViewModel.UIState.Error) state;
            showErrorBanner(error.getError(), error.getLoaderConfig(), error.getGoBackOnDismiss(), error.getRetryTask(), error.getThrowable());
        }
        View view7 = this.continueButton;
        if (view7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("continueButton");
        } else {
            view = view7;
        }
        view.setEnabled(state.getIsContinueEnabled());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$0(OrionFlexModsChangePartyFragment orionFlexModsChangePartyFragment) {
        orionFlexModsChangePartyFragment.getViewModel().onContinuePressed();
        return Unit.INSTANCE;
    }

    private final void updateItemsToDisplay(List<? extends MADiffUtilAdapterItem> updatedItems) {
        r rVar = this.adapter;
        if (rVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            rVar = null;
        }
        rVar.submitList(updatedItems);
        LinearLayoutManager linearLayoutManager = this.layoutManager;
        if (linearLayoutManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutManager");
            linearLayoutManager = null;
        }
        MAStickyHeaderLinearLayoutManager mAStickyHeaderLinearLayoutManager = linearLayoutManager instanceof MAStickyHeaderLinearLayoutManager ? (MAStickyHeaderLinearLayoutManager) linearLayoutManager : null;
        if (mAStickyHeaderLinearLayoutManager != null) {
            mAStickyHeaderLinearLayoutManager.invalidate();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OrionFlexModsChangePartyViewModel viewModel_delegate$lambda$0(OrionFlexModsChangePartyFragment orionFlexModsChangePartyFragment) {
        return (OrionFlexModsChangePartyViewModel) v1.d(orionFlexModsChangePartyFragment, orionFlexModsChangePartyFragment.getViewModelFactory$orion_ui_release()).a(OrionFlexModsChangePartyViewModel.class);
    }

    @Override // com.disney.wdpro.ma.orion.ui.common.ui.OrionFragment
    protected void dismissLoading() {
        getNavHeaderHelper().setVisibility(0);
        OrionVistaLoaderOverlay orionVistaLoaderOverlay = this.loaderOverlay;
        if (orionVistaLoaderOverlay != null) {
            OrionVistaLoaderOverlay.dismiss$default(orionVistaLoaderOverlay, false, 1, null);
        }
    }

    @NotNull
    public final MAPartyAccessibilityGuestOnClickHelper getAccessibilityOnClickHelper$orion_ui_release() {
        MAPartyAccessibilityGuestOnClickHelper mAPartyAccessibilityGuestOnClickHelper = this.accessibilityOnClickHelper;
        if (mAPartyAccessibilityGuestOnClickHelper != null) {
            return mAPartyAccessibilityGuestOnClickHelper;
        }
        Intrinsics.throwUninitializedPropertyAccessException("accessibilityOnClickHelper");
        return null;
    }

    @NotNull
    public final MAAssetTypeRendererFactory getAssetTypeRenderersFactory() {
        MAAssetTypeRendererFactory mAAssetTypeRendererFactory = this.assetTypeRenderersFactory;
        if (mAAssetTypeRendererFactory != null) {
            return mAAssetTypeRendererFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("assetTypeRenderersFactory");
        return null;
    }

    @NotNull
    public final OrionPartyScreenConfig getScreenConfig() {
        OrionPartyScreenConfig orionPartyScreenConfig = this.screenConfig;
        if (orionPartyScreenConfig != null) {
            return orionPartyScreenConfig;
        }
        Intrinsics.throwUninitializedPropertyAccessException("screenConfig");
        return null;
    }

    @NotNull
    public final MAViewModelFactory<OrionFlexModsChangePartyViewModel> getViewModelFactory$orion_ui_release() {
        MAViewModelFactory<OrionFlexModsChangePartyViewModel> mAViewModelFactory = this.viewModelFactory;
        if (mAViewModelFactory != null) {
            return mAViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    @Deprecated(message = "Deprecated in Java")
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        final OrionFlexModsChangePartyNavData orionFlexModsChangePartyNavData;
        Parcelable parcelable;
        super.onActivityCreated(savedInstanceState);
        injectDependencies();
        Bundle arguments = getArguments();
        View view = null;
        if (arguments != null) {
            if (Build.VERSION.SDK_INT >= 33) {
                parcelable = (Parcelable) arguments.getParcelable(ARG_CHANGE_PARTY_NAV_DATA_KEY, OrionFlexModsChangePartyNavData.class);
            } else {
                Parcelable parcelable2 = arguments.getParcelable(ARG_CHANGE_PARTY_NAV_DATA_KEY);
                if (!(parcelable2 instanceof OrionFlexModsChangePartyNavData)) {
                    parcelable2 = null;
                }
                parcelable = (OrionFlexModsChangePartyNavData) parcelable2;
            }
            orionFlexModsChangePartyNavData = (OrionFlexModsChangePartyNavData) parcelable;
        } else {
            orionFlexModsChangePartyNavData = null;
        }
        if (orionFlexModsChangePartyNavData == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        getNavHeaderHelper().setVisibility(4);
        initializeRecyclerView();
        View view2 = this.recyclerView;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            view2 = null;
        }
        if (AccessibilityManagerExtensionsKt.isScreenReaderOn(getAccessibilityManager(view2))) {
            View view3 = this.continueButton;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("continueButton");
                view3 = null;
            }
            view3.setFocusable(false);
            View view4 = this.recyclerView;
            if (view4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                view4 = null;
            }
            view4.setFocusable(false);
            RecyclerView recyclerView = this.recyclerView;
            if (recyclerView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                recyclerView = null;
            }
            recyclerView.setItemAnimator((RecyclerView.n) null);
            RecyclerView recyclerView2 = this.recyclerView;
            if (recyclerView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                recyclerView2 = null;
            }
            MARecyclerViewAccessibilityDelegate.Config config = new MARecyclerViewAccessibilityDelegate.Config(true, true);
            RecyclerView recyclerView3 = this.recyclerView;
            if (recyclerView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                recyclerView3 = null;
            }
            recyclerView2.setAccessibilityDelegateCompat(new MARecyclerViewAccessibilityDelegate(config, recyclerView3));
        } else {
            RecyclerView recyclerView4 = this.recyclerView;
            if (recyclerView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                recyclerView4 = null;
            }
            recyclerView4.setItemAnimator(new MAViewHolderReUserItemAnimator());
        }
        getViewModel().getStateChanges().observe(getViewLifecycleOwner(), new OrionFlexModsChangePartyFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_party.ui.c
            public final Object invoke(Object obj) {
                return OrionFlexModsChangePartyFragment.onActivityCreated$lambda$0(this.a, (OrionFlexModsChangePartyViewModel.UIState) obj);
            }
        }));
        View view5 = this.recyclerView;
        if (view5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            view5 = null;
        }
        view5.post(new Runnable() { // from class: com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_party.ui.d
            @Override // java.lang.Runnable
            public final void run() {
                OrionFlexModsChangePartyFragment.onActivityCreated$lambda$1(this.a, orionFlexModsChangePartyNavData);
            }
        });
        View view6 = this.recyclerView;
        if (view6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
        } else {
            view = view6;
        }
        if (AccessibilityManagerExtensionsKt.isScreenReaderOn(getAccessibilityManager(view))) {
            getNavHeaderHelper().requestFocusOnHeader(new Function0() { // from class: com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_party.ui.e
                public final Object invoke() {
                    return OrionFlexModsChangePartyFragment.onActivityCreated$lambda$2(this.a);
                }
            });
        }
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(R.layout.fragment_orion_choose_party, container, false);
        OrionVistaLoaderOverlay orionVistaLoaderOverlay = (OrionVistaLoaderOverlay) viewInflate.findViewById(R.id.loaderOverlay);
        if (orionVistaLoaderOverlay != null) {
            OrionVistaLoaderOverlay.configure$default(orionVistaLoaderOverlay, LOADER_TAG, Reflection.getOrCreateKotlinClass(OrionFlexModsChangePartyFragment.class).getSimpleName(), null, null, 12, null);
        } else {
            orionVistaLoaderOverlay = null;
        }
        this.loaderOverlay = orionVistaLoaderOverlay;
        return viewInflate;
    }

    @Override // com.disney.wdpro.ma.orion.ui.common.ui.OrionFragment
    public void onDestroyView() {
        this.loaderOverlay = null;
        super.onDestroyView();
    }

    public void onGuestSelected(@NotNull String guestId, boolean isSelected) {
        Intrinsics.checkNotNullParameter(guestId, "guestId");
        getViewModel().selectGuest(guestId, isSelected);
    }

    public void onSelectAllGuestsSelected(boolean isSelected) {
        getViewModel().selectAll(isSelected);
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        RecyclerView recyclerViewFindViewById = view.findViewById(R.id.ma_recycler_container);
        Intrinsics.checkNotNullExpressionValue(recyclerViewFindViewById, "findViewById(...)");
        this.recyclerView = recyclerViewFindViewById;
        View viewFindViewById = view.findViewById(R.id.ma_btn_choose_party_continue);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        View view2 = (HyperionButton) viewFindViewById;
        this.continueButton = view2;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("continueButton");
            view2 = null;
        }
        ViewExtensionsKt.setOnDebouncedClickListener$default(view2, 0, new Function0() { // from class: com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_party.ui.b
            public final Object invoke() {
                return OrionFlexModsChangePartyFragment.onViewCreated$lambda$0(this.a);
            }
        }, 1, (Object) null);
    }

    public final void setAccessibilityOnClickHelper$orion_ui_release(@NotNull MAPartyAccessibilityGuestOnClickHelper mAPartyAccessibilityGuestOnClickHelper) {
        Intrinsics.checkNotNullParameter(mAPartyAccessibilityGuestOnClickHelper, "<set-?>");
        this.accessibilityOnClickHelper = mAPartyAccessibilityGuestOnClickHelper;
    }

    public final void setAssetTypeRenderersFactory(@NotNull MAAssetTypeRendererFactory mAAssetTypeRendererFactory) {
        Intrinsics.checkNotNullParameter(mAAssetTypeRendererFactory, "<set-?>");
        this.assetTypeRenderersFactory = mAAssetTypeRendererFactory;
    }

    public final void setScreenConfig(@NotNull OrionPartyScreenConfig orionPartyScreenConfig) {
        Intrinsics.checkNotNullParameter(orionPartyScreenConfig, "<set-?>");
        this.screenConfig = orionPartyScreenConfig;
    }

    public final void setViewModelFactory$orion_ui_release(@NotNull MAViewModelFactory<OrionFlexModsChangePartyViewModel> mAViewModelFactory) {
        Intrinsics.checkNotNullParameter(mAViewModelFactory, "<set-?>");
        this.viewModelFactory = mAViewModelFactory;
    }

    @Override // com.disney.wdpro.ma.orion.ui.common.ui.OrionFragment
    protected void showLoading(@NotNull OrionFullScreenLoaderConfig loaderConfig) {
        Intrinsics.checkNotNullParameter(loaderConfig, "loaderConfig");
        OrionVistaLoaderOverlay orionVistaLoaderOverlay = this.loaderOverlay;
        if (orionVistaLoaderOverlay != null) {
            orionVistaLoaderOverlay.show(new TextWithAccessibility(loaderConfig.getMessage(), (String) null, 2, (DefaultConstructorMarker) null), loaderConfig.getElapsedLoadingMessage(), loaderConfig.getElapsedLoadingMessageThresholdInSeconds(), loaderConfig.isTranslucent());
        }
    }
}
