package com.disney.wdpro.ma.orion.ui.party.cancel.ui;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.lifecycle.s0;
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
import com.disney.wdpro.ma.orion.ui.errors.OrionErrors;
import com.disney.wdpro.ma.orion.ui.party.cancel.di.activity.OrionCancelPartyActivitySubComponentProvider;
import com.disney.wdpro.ma.orion.ui.party.cancel.di.fragment.OrionCancelPartyFragmentModule;
import com.disney.wdpro.ma.orion.ui.party.cancel.navigation.OrionCancelPartyNavData;
import com.disney.wdpro.ma.support.banner.BannerFactory;
import com.disney.wdpro.ma.support.choose_party.accessibility.helper.MAPartyAccessibilityGuestOnClickHelper;
import com.disney.wdpro.ma.support.choose_party.adapter.MAPartyMemberSelectionDiffUtilAdapter;
import com.disney.wdpro.ma.support.choose_party.adapter.delegates.MAAddAGuestDelegateAdapter;
import com.disney.wdpro.ma.support.choose_party.adapter.delegates.MANoGuestsMessageDelegateAdapter;
import com.disney.wdpro.ma.support.choose_party.adapter.delegates.MAPartyMemberDelegateAdapter;
import com.disney.wdpro.ma.support.choose_party.adapter.delegates.MASelectAllDelegateAdapter;
import com.disney.wdpro.ma.support.core.vm.MAViewModelFactory;
import com.disney.wdpro.ma.support.list_ui.adapter.MAStickyHeaderLinearLayoutManager;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MADisplayMessageDelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MADisplayMessageWithCTADelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MAHorzLineDelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MAImageWithMessageDelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MAStickyHeaderDelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MATitleWithMessageDelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MAUnableToDisplayDelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import com.disney.wdpro.ma.support.list_ui.adapter.recyclerview.MAViewHolderReUserItemAnimator;
import com.disney.wdpro.ma.view_commons.ViewExtensionsKt;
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
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000¦\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 O2\u00020\u00012\u00020\u00022\u00020\u0003:\u0002NOB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010(\u001a\u00020)2\b\u0010*\u001a\u0004\u0018\u00010+H\u0016J&\u0010,\u001a\u0004\u0018\u00010-2\u0006\u0010.\u001a\u00020/2\b\u00100\u001a\u0004\u0018\u0001012\b\u0010*\u001a\u0004\u0018\u00010+H\u0016J\b\u00102\u001a\u00020)H\u0016J\u001a\u00103\u001a\u00020)2\u0006\u00104\u001a\u00020-2\b\u0010*\u001a\u0004\u0018\u00010+H\u0016J\u0010\u00105\u001a\u00020)2\u0006\u00106\u001a\u000207H\u0016J\u0012\u00108\u001a\u00020)2\b\u0010*\u001a\u0004\u0018\u00010+H\u0017J\u0018\u00109\u001a\u00020)2\u0006\u0010:\u001a\u00020;2\u0006\u0010<\u001a\u00020\u001eH\u0016J\u0010\u0010=\u001a\u00020)2\u0006\u0010<\u001a\u00020\u001eH\u0016J\b\u0010>\u001a\u00020)H\u0002J\u0012\u0010?\u001a\u00020)2\b\u0010@\u001a\u0004\u0018\u00010AH\u0002J*\u0010B\u001a\u00020)2\f\u0010C\u001a\b\u0012\u0004\u0012\u00020E0D2\b\b\u0002\u0010F\u001a\u00020;2\b\b\u0002\u0010G\u001a\u00020;H\u0002J\b\u0010H\u001a\u00020)H\u0002J\b\u0010I\u001a\u00020)H\u0002J\u0010\u0010J\u001a\u00020)2\u0006\u0010K\u001a\u00020LH\u0014J\b\u0010M\u001a\u00020)H\u0014R$\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001e\u0010\r\u001a\u00020\u000e8\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001f\u001a\u0004\u0018\u00010 X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010!\u001a\u0004\u0018\u00010\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010#\u001a\u00020\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b$\u0010%¨\u0006P"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/cancel/ui/OrionCancelPartyFragment;", "Lcom/disney/wdpro/ma/orion/ui/common/ui/OrionFragment;", "Lcom/disney/wdpro/ma/support/choose_party/adapter/delegates/MAPartyMemberDelegateAdapter$Listener;", "Lcom/disney/wdpro/ma/support/choose_party/adapter/delegates/MASelectAllDelegateAdapter$Listener;", "<init>", "()V", "viewModelFactory", "Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "Lcom/disney/wdpro/ma/orion/ui/party/cancel/ui/OrionCancelPartyViewModel;", "getViewModelFactory$orion_ui_release", "()Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "setViewModelFactory$orion_ui_release", "(Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;)V", "accessibilityOnClickHelper", "Lcom/disney/wdpro/ma/support/choose_party/accessibility/helper/MAPartyAccessibilityGuestOnClickHelper;", "getAccessibilityOnClickHelper$orion_ui_release", "()Lcom/disney/wdpro/ma/support/choose_party/accessibility/helper/MAPartyAccessibilityGuestOnClickHelper;", "setAccessibilityOnClickHelper$orion_ui_release", "(Lcom/disney/wdpro/ma/support/choose_party/accessibility/helper/MAPartyAccessibilityGuestOnClickHelper;)V", "navData", "Lcom/disney/wdpro/ma/orion/ui/party/cancel/navigation/OrionCancelPartyNavData;", "adapter", "Lcom/disney/wdpro/ma/support/choose_party/adapter/MAPartyMemberSelectionDiffUtilAdapter;", "layoutManager", "Landroidx/recyclerview/widget/LinearLayoutManager;", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "cancelButton", "Lcom/disney/wdpro/support/views/HyperionButton;", "isInitialLoad", "", "listener", "Lcom/disney/wdpro/ma/orion/ui/party/cancel/ui/OrionCancelPartyFragment$Listener;", "loaderOverlay", "Lcom/disney/wdpro/ma/orion/ui/common/ui/loader/OrionVistaLoaderOverlay;", "viewModel", "getViewModel", "()Lcom/disney/wdpro/ma/orion/ui/party/cancel/ui/OrionCancelPartyViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onDestroyView", "onViewCreated", "view", "onAttach", "context", "Landroid/content/Context;", "onActivityCreated", "onGuestSelected", "guestId", "", "isSelected", "onSelectAllGuestsSelected", "initDependencyInjection", "onUIStateChange", "state", "Lcom/disney/wdpro/ma/orion/ui/party/cancel/ui/OrionCancelPartyViewModel$UIState;", "updateItemsToDisplay", "updatedItems", "", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "accessibilityFocusId", "accessibilityMessage", "initializeRecyclerView", "setupAccessibility", "showLoading", "loaderConfig", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFullScreenLoaderConfig;", "dismissLoading", "Listener", "Companion", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionCancelPartyFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionCancelPartyFragment.kt\ncom/disney/wdpro/ma/orion/ui/party/cancel/ui/OrionCancelPartyFragment\n+ 2 ViewComponentExtensions.kt\ncom/disney/wdpro/ma/support/core/vm/ViewComponentExtensionsKt\n+ 3 ViewComponentExtensions.kt\ncom/disney/wdpro/ma/support/core/vm/ViewComponentExtensionsKt$getViewModel$1\n*L\n1#1,316:1\n10#2,3:317\n13#2:321\n10#3:320\n*S KotlinDebug\n*F\n+ 1 OrionCancelPartyFragment.kt\ncom/disney/wdpro/ma/orion/ui/party/cancel/ui/OrionCancelPartyFragment\n*L\n78#1:317,3\n78#1:321\n78#1:320\n*E\n"})
public final class OrionCancelPartyFragment extends OrionFragment implements MAPartyMemberDelegateAdapter.Listener, MASelectAllDelegateAdapter.Listener {

    @NotNull
    private static final String ARG_ORION_CANCEL_PARTY_NAV_DATA = "orionCancelPartyNavData";

    @NotNull
    private static final String LOADER_TAG = "OrionCancelPartyLoader";

    @Inject
    public MAPartyAccessibilityGuestOnClickHelper accessibilityOnClickHelper;
    private MAPartyMemberSelectionDiffUtilAdapter adapter;
    private HyperionButton cancelButton;
    private LinearLayoutManager layoutManager;

    @Nullable
    private Listener listener;

    @Nullable
    private OrionVistaLoaderOverlay loaderOverlay;
    private OrionCancelPartyNavData navData;
    private RecyclerView recyclerView;

    @Inject
    public MAViewModelFactory<OrionCancelPartyViewModel> viewModelFactory;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private boolean isInitialLoad = true;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.ma.orion.ui.party.cancel.ui.a
        public final Object invoke() {
            return OrionCancelPartyFragment.viewModel_delegate$lambda$0(this.a);
        }
    });

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/cancel/ui/OrionCancelPartyFragment$Companion;", "", "<init>", "()V", "LOADER_TAG", "", "newInstance", "Lcom/disney/wdpro/ma/orion/ui/party/cancel/ui/OrionCancelPartyFragment;", "navData", "Lcom/disney/wdpro/ma/orion/ui/party/cancel/navigation/OrionCancelPartyNavData;", "ARG_ORION_CANCEL_PARTY_NAV_DATA", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final OrionCancelPartyFragment newInstance(@NotNull OrionCancelPartyNavData navData) {
            Intrinsics.checkNotNullParameter(navData, "navData");
            OrionCancelPartyFragment orionCancelPartyFragment = new OrionCancelPartyFragment();
            Bundle bundle = new Bundle();
            bundle.putParcelable(OrionCancelPartyFragment.ARG_ORION_CANCEL_PARTY_NAV_DATA, navData);
            orionCancelPartyFragment.setArguments(bundle);
            return orionCancelPartyFragment;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\u001e\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\bH&¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/cancel/ui/OrionCancelPartyFragment$Listener;", "", "onCancelSuccess", "", "entitlementIds", "", "", "isAnyPartyMemberUnselected", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface Listener {
        void onCancelSuccess(@NotNull List<String> entitlementIds, boolean isAnyPartyMemberUnselected);
    }

    private final OrionCancelPartyViewModel getViewModel() {
        return (OrionCancelPartyViewModel) this.viewModel.getValue();
    }

    private final void initDependencyInjection() {
        OrionCancelPartyActivitySubComponentProvider orionCancelPartyActivitySubComponentProviderRequireActivity = requireActivity();
        Intrinsics.checkNotNull(orionCancelPartyActivitySubComponentProviderRequireActivity, "null cannot be cast to non-null type com.disney.wdpro.ma.orion.ui.party.cancel.di.activity.OrionCancelPartyActivitySubComponentProvider");
        orionCancelPartyActivitySubComponentProviderRequireActivity.getCancelPartyActivitySubComponent().getCancelPartySubComponentBuilder().partyModule(new OrionCancelPartyFragmentModule(this)).build().inject(this);
    }

    private final void initializeRecyclerView() {
        MAStickyHeaderLinearLayoutManager linearLayoutManager;
        RecyclerView recyclerView = null;
        this.adapter = new MAPartyMemberSelectionDiffUtilAdapter(MapsKt.mutableMapOf(new Pair[]{TuplesKt.to(Integer.valueOf(MASelectAllDelegateAdapter.Companion.getVIEW_TYPE()), new MASelectAllDelegateAdapter(this)), TuplesKt.to(Integer.valueOf(MAHorzLineDelegateAdapter.Companion.getVIEW_TYPE()), new MAHorzLineDelegateAdapter()), TuplesKt.to(Integer.valueOf(MAStickyHeaderDelegateAdapter.Companion.getVIEW_TYPE()), new MAStickyHeaderDelegateAdapter()), TuplesKt.to(Integer.valueOf(MADisplayMessageDelegateAdapter.Companion.getVIEW_TYPE()), new MADisplayMessageDelegateAdapter((MADisplayMessageDelegateAdapter.Listener) null, 1, (DefaultConstructorMarker) null)), TuplesKt.to(Integer.valueOf(MADisplayMessageWithCTADelegateAdapter.Companion.getVIEW_TYPE()), new MADisplayMessageWithCTADelegateAdapter()), TuplesKt.to(Integer.valueOf(MAPartyMemberDelegateAdapter.Companion.getVIEW_TYPE()), new MAPartyMemberDelegateAdapter(this, getRendererFactory())), TuplesKt.to(Integer.valueOf(MAAddAGuestDelegateAdapter.Companion.getVIEW_TYPE()), new MAAddAGuestDelegateAdapter(getRendererFactory())), TuplesKt.to(Integer.valueOf(MAUnableToDisplayDelegateAdapter.Companion.getVIEW_TYPE()), new MAUnableToDisplayDelegateAdapter(getRendererFactory())), TuplesKt.to(Integer.valueOf(MANoGuestsMessageDelegateAdapter.Companion.getVIEW_TYPE()), new MANoGuestsMessageDelegateAdapter()), TuplesKt.to(Integer.valueOf(MAImageWithMessageDelegateAdapter.Companion.getVIEW_TYPE()), new MAImageWithMessageDelegateAdapter(getRendererFactory())), TuplesKt.to(Integer.valueOf(MATitleWithMessageDelegateAdapter.Companion.getVIEW_TYPE()), new MATitleWithMessageDelegateAdapter())}));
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
        RecyclerView recyclerView2 = this.recyclerView;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView2 = null;
        }
        RecyclerView.q qVar = this.layoutManager;
        if (qVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutManager");
            qVar = null;
        }
        recyclerView2.setLayoutManager(qVar);
        RecyclerView recyclerView3 = this.recyclerView;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView3 = null;
        }
        RecyclerView.h hVar = this.adapter;
        if (hVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            hVar = null;
        }
        recyclerView3.setAdapter(hVar);
        View view2 = this.recyclerView;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            view2 = null;
        }
        if (AccessibilityManagerExtensionsKt.isScreenReaderOn(getAccessibilityManager(view2))) {
            setupAccessibility();
            return;
        }
        RecyclerView recyclerView4 = this.recyclerView;
        if (recyclerView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
        } else {
            recyclerView = recyclerView4;
        }
        recyclerView.setItemAnimator(new MAViewHolderReUserItemAnimator());
    }

    @JvmStatic
    @NotNull
    public static final OrionCancelPartyFragment newInstance(@NotNull OrionCancelPartyNavData orionCancelPartyNavData) {
        return INSTANCE.newInstance(orionCancelPartyNavData);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onActivityCreated$lambda$1(OrionCancelPartyFragment orionCancelPartyFragment) {
        if (!orionCancelPartyFragment.isInitialLoad) {
            orionCancelPartyFragment.getViewModel().onResumeFlow();
            return;
        }
        orionCancelPartyFragment.isInitialLoad = false;
        OrionCancelPartyViewModel viewModel = orionCancelPartyFragment.getViewModel();
        OrionCancelPartyNavData orionCancelPartyNavData = orionCancelPartyFragment.navData;
        if (orionCancelPartyNavData == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navData");
            orionCancelPartyNavData = null;
        }
        viewModel.initFlow(orionCancelPartyNavData);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void onUIStateChange(OrionCancelPartyViewModel.UIState state) throws NoWhenBranchMatchedException {
        View view = null;
        if (state instanceof OrionCancelPartyViewModel.UIState.ScreenContentObtained) {
            OrionCancelPartyViewModel.UIState.ScreenContentObtained screenContentObtained = (OrionCancelPartyViewModel.UIState.ScreenContentObtained) state;
            showLoading(screenContentObtained.getLoaderConfig());
            getNavHeaderHelper().setTitle(screenContentObtained.getScreenTitle());
            TextView textView = this.cancelButton;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cancelButton");
                textView = null;
            }
            textView.setText(screenContentObtained.getContinueButtonText().getText());
            View view2 = this.cancelButton;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cancelButton");
            } else {
                view = view2;
            }
            view.setVisibility(0);
            return;
        }
        if (state instanceof OrionCancelPartyViewModel.UIState.AllGuestRetrieved) {
            View view3 = this.cancelButton;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cancelButton");
                view3 = null;
            }
            view3.setVisibility(0);
            View view4 = this.adapter;
            if (view4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
            } else {
                view = view4;
            }
            view.submitList(((OrionCancelPartyViewModel.UIState.AllGuestRetrieved) state).getViewTypes());
            dismissLoading();
            return;
        }
        if (state instanceof OrionCancelPartyViewModel.UIState.GuestSelected) {
            OrionCancelPartyViewModel.UIState.GuestSelected guestSelected = (OrionCancelPartyViewModel.UIState.GuestSelected) state;
            updateItemsToDisplay$default(this, guestSelected.getViewTypes(), null, null, 6, null);
            View view5 = this.cancelButton;
            if (view5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cancelButton");
                view5 = null;
            }
            view5.setEnabled(guestSelected.isCancelButtonEnabled());
            MAPartyAccessibilityGuestOnClickHelper accessibilityOnClickHelper$orion_ui_release = getAccessibilityOnClickHelper$orion_ui_release();
            List<MADiffUtilAdapterItem> viewTypes = guestSelected.getViewTypes();
            View view6 = this.recyclerView;
            if (view6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            } else {
                view = view6;
            }
            accessibilityOnClickHelper$orion_ui_release.focusAndAnnounceMessage(viewTypes, view, guestSelected.getAccessibilityMessage(), guestSelected.getAccessibilityFocusId());
            return;
        }
        if (state instanceof OrionCancelPartyViewModel.UIState.SelectAllSelected) {
            OrionCancelPartyViewModel.UIState.SelectAllSelected selectAllSelected = (OrionCancelPartyViewModel.UIState.SelectAllSelected) state;
            updateItemsToDisplay$default(this, selectAllSelected.getViewTypes(), null, null, 6, null);
            View view7 = this.cancelButton;
            if (view7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cancelButton");
                view7 = null;
            }
            view7.setVisibility(0);
            View view8 = this.cancelButton;
            if (view8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cancelButton");
            } else {
                view = view8;
            }
            view.setEnabled(selectAllSelected.isCancelButtonEnabled());
            View view9 = getView();
            if (view9 != null) {
                announceForAccessibilityIfScreenReaderOn(view9, selectAllSelected.getAccessibilityText());
                return;
            }
            return;
        }
        if (state instanceof OrionCancelPartyViewModel.UIState.ResumeScreenState) {
            OrionCancelPartyViewModel.UIState.ResumeScreenState resumeScreenState = (OrionCancelPartyViewModel.UIState.ResumeScreenState) state;
            getNavHeaderHelper().setTitle(resumeScreenState.getScreenTitle());
            View view10 = this.cancelButton;
            if (view10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cancelButton");
                view10 = null;
            }
            view10.setVisibility(0);
            TextView textView2 = this.cancelButton;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cancelButton");
                textView2 = null;
            }
            textView2.setText(resumeScreenState.getContinueButtonText().getText());
            View view11 = this.cancelButton;
            if (view11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cancelButton");
            } else {
                view = view11;
            }
            view.setEnabled(resumeScreenState.isCancelButtonEnabled());
            updateItemsToDisplay$default(this, resumeScreenState.getViewTypes(), null, null, 6, null);
            return;
        }
        if (state instanceof OrionCancelPartyViewModel.UIState.CancelPlansResult) {
            dismissLoading();
            OrionCancelPartyViewModel.UIState.CancelPlansResult cancelPlansResult = (OrionCancelPartyViewModel.UIState.CancelPlansResult) state;
            if (!cancelPlansResult.isSuccess()) {
                BannerFactory.showBannerForMessageType$default(getBannerFactory$orion_ui_release(), new OrionErrors.CancelEntitlementsFailure(false, 1, null), cancelPlansResult.getThrowable(), (Function1) null, 4, (Object) null);
                return;
            }
            Listener listener = this.listener;
            if (listener != null) {
                listener.onCancelSuccess(cancelPlansResult.getPlanIds(), cancelPlansResult.isAnyPartyMemberUnselected());
                return;
            }
            return;
        }
        if (!(state instanceof OrionCancelPartyViewModel.UIState.Error)) {
            if (state != null) {
                throw new NoWhenBranchMatchedException();
            }
            getCrashHelper$orion_ui_release().recordHandledException(new IllegalStateException("onUIStateChange processed a null state"));
            return;
        }
        View view12 = this.cancelButton;
        if (view12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cancelButton");
            view12 = null;
        }
        view12.setVisibility(0);
        View view13 = this.cancelButton;
        if (view13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cancelButton");
        } else {
            view = view13;
        }
        OrionCancelPartyViewModel.UIState.Error error = (OrionCancelPartyViewModel.UIState.Error) state;
        view.setEnabled(error.isCancelButtonEnabled());
        dismissLoading();
        showErrorBanner(error.getError(), error.getLoaderConfig(), error.getGoBackOnDismiss(), error.getRetryTask(), error.getThrowable());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$0(OrionCancelPartyFragment orionCancelPartyFragment) {
        orionCancelPartyFragment.getViewModel().cancelPlan();
        return Unit.INSTANCE;
    }

    private final void setupAccessibility() {
        View view = this.cancelButton;
        RecyclerView recyclerView = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cancelButton");
            view = null;
        }
        view.setFocusable(false);
        View view2 = this.recyclerView;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            view2 = null;
        }
        view2.setFocusable(false);
        RecyclerView recyclerView2 = this.recyclerView;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView2 = null;
        }
        recyclerView2.setItemAnimator((RecyclerView.n) null);
        RecyclerView recyclerView3 = this.recyclerView;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView3 = null;
        }
        MARecyclerViewAccessibilityDelegate.Config config = new MARecyclerViewAccessibilityDelegate.Config(true, true);
        RecyclerView recyclerView4 = this.recyclerView;
        if (recyclerView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
        } else {
            recyclerView = recyclerView4;
        }
        recyclerView3.setAccessibilityDelegateCompat(new MARecyclerViewAccessibilityDelegate(config, recyclerView));
        getNavHeaderHelper().requestFocusOnHeader(new Function0() { // from class: com.disney.wdpro.ma.orion.ui.party.cancel.ui.d
            public final Object invoke() {
                return OrionCancelPartyFragment.setupAccessibility$lambda$0(this.a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setupAccessibility$lambda$0(OrionCancelPartyFragment orionCancelPartyFragment) {
        View view = orionCancelPartyFragment.recyclerView;
        View view2 = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            view = null;
        }
        view.setFocusable(true);
        View view3 = orionCancelPartyFragment.cancelButton;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cancelButton");
        } else {
            view2 = view3;
        }
        view2.setFocusable(true);
        return Unit.INSTANCE;
    }

    private final void updateItemsToDisplay(List<? extends MADiffUtilAdapterItem> updatedItems, String accessibilityFocusId, String accessibilityMessage) {
        MAPartyMemberSelectionDiffUtilAdapter mAPartyMemberSelectionDiffUtilAdapter = this.adapter;
        if (mAPartyMemberSelectionDiffUtilAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            mAPartyMemberSelectionDiffUtilAdapter = null;
        }
        mAPartyMemberSelectionDiffUtilAdapter.updateAccessibility(accessibilityFocusId, accessibilityMessage);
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

    static /* synthetic */ void updateItemsToDisplay$default(OrionCancelPartyFragment orionCancelPartyFragment, List list, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str = "";
        }
        if ((i & 4) != 0) {
            str2 = "";
        }
        orionCancelPartyFragment.updateItemsToDisplay(list, str, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OrionCancelPartyViewModel viewModel_delegate$lambda$0(OrionCancelPartyFragment orionCancelPartyFragment) {
        return (OrionCancelPartyViewModel) v1.d(orionCancelPartyFragment, orionCancelPartyFragment.getViewModelFactory$orion_ui_release()).a(OrionCancelPartyViewModel.class);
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
    public final MAViewModelFactory<OrionCancelPartyViewModel> getViewModelFactory$orion_ui_release() {
        MAViewModelFactory<OrionCancelPartyViewModel> mAViewModelFactory = this.viewModelFactory;
        if (mAViewModelFactory != null) {
            return mAViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    @Deprecated(message = "Deprecated in Java")
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        initDependencyInjection();
        initializeRecyclerView();
        getViewModel().getStateChanges().observe(getViewLifecycleOwner(), new s0() { // from class: com.disney.wdpro.ma.orion.ui.party.cancel.ui.b
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            public final void onChanged(Object obj) throws NoWhenBranchMatchedException {
                this.a.onUIStateChange((OrionCancelPartyViewModel.UIState) obj);
            }
        });
        View view = this.recyclerView;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            view = null;
        }
        view.post(new Runnable() { // from class: com.disney.wdpro.ma.orion.ui.party.cancel.ui.c
            @Override // java.lang.Runnable
            public final void run() {
                OrionCancelPartyFragment.onActivityCreated$lambda$1(this.a);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onAttach(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        if (context instanceof Listener) {
            this.listener = (Listener) context;
        }
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Bundle arguments = getArguments();
        OrionCancelPartyNavData orionCancelPartyNavData = arguments != null ? (OrionCancelPartyNavData) arguments.getParcelable(ARG_ORION_CANCEL_PARTY_NAV_DATA) : null;
        if (orionCancelPartyNavData == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        this.navData = orionCancelPartyNavData;
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(R.layout.fragment_orion_choose_party, container, false);
        OrionVistaLoaderOverlay orionVistaLoaderOverlay = (OrionVistaLoaderOverlay) viewInflate.findViewById(R.id.loaderOverlay);
        if (orionVistaLoaderOverlay != null) {
            OrionVistaLoaderOverlay.configure$default(orionVistaLoaderOverlay, LOADER_TAG, Reflection.getOrCreateKotlinClass(OrionCancelPartyFragment.class).getSimpleName(), null, null, 12, null);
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
        this.cancelButton = view2;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cancelButton");
            view2 = null;
        }
        ViewExtensionsKt.setOnDebouncedClickListener$default(view2, 0, new Function0() { // from class: com.disney.wdpro.ma.orion.ui.party.cancel.ui.e
            public final Object invoke() {
                return OrionCancelPartyFragment.onViewCreated$lambda$0(this.a);
            }
        }, 1, (Object) null);
    }

    public final void setAccessibilityOnClickHelper$orion_ui_release(@NotNull MAPartyAccessibilityGuestOnClickHelper mAPartyAccessibilityGuestOnClickHelper) {
        Intrinsics.checkNotNullParameter(mAPartyAccessibilityGuestOnClickHelper, "<set-?>");
        this.accessibilityOnClickHelper = mAPartyAccessibilityGuestOnClickHelper;
    }

    public final void setViewModelFactory$orion_ui_release(@NotNull MAViewModelFactory<OrionCancelPartyViewModel> mAViewModelFactory) {
        Intrinsics.checkNotNullParameter(mAViewModelFactory, "<set-?>");
        this.viewModelFactory = mAViewModelFactory;
    }

    @Override // com.disney.wdpro.ma.orion.ui.common.ui.OrionFragment
    protected void showLoading(@NotNull OrionFullScreenLoaderConfig loaderConfig) {
        Intrinsics.checkNotNullParameter(loaderConfig, "loaderConfig");
        OrionVistaLoaderOverlay orionVistaLoaderOverlay = this.loaderOverlay;
        if (orionVistaLoaderOverlay != null) {
            orionVistaLoaderOverlay.show(loaderConfig);
        }
    }
}
