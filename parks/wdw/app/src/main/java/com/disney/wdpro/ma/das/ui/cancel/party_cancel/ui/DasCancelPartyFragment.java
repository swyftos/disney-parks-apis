package com.disney.wdpro.ma.das.ui.cancel.party_cancel.ui;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.r;
import androidx.lifecycle.v1;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.ma.accessibility.AccessibilityManagerExtensionsKt;
import com.disney.wdpro.ma.accessibility.delegates.MARecyclerViewAccessibilityDelegate;
import com.disney.wdpro.ma.das.ui.R;
import com.disney.wdpro.ma.das.ui.cancel.party_cancel.navigation.DasCancelPartyNavData;
import com.disney.wdpro.ma.das.ui.common.models.DasFullScreenLoaderConfig;
import com.disney.wdpro.ma.das.ui.common.ui.DasFragment;
import com.disney.wdpro.ma.das.ui.errors.DasErrorBannerMsgsDataSource;
import com.disney.wdpro.ma.das.ui.errors.DasErrors;
import com.disney.wdpro.ma.support.banner.BannerAction;
import com.disney.wdpro.ma.support.banner.BannerFactory;
import com.disney.wdpro.ma.support.choose_party.adapter.MAPartyMemberSelectionDiffUtilAdapter;
import com.disney.wdpro.ma.support.choose_party.adapter.delegates.MAAddAGuestDelegateAdapter;
import com.disney.wdpro.ma.support.choose_party.adapter.delegates.MANoGuestsMessageDelegateAdapter;
import com.disney.wdpro.ma.support.choose_party.adapter.delegates.MAPartyMemberDelegateAdapter;
import com.disney.wdpro.ma.support.choose_party.adapter.delegates.MASelectAllDelegateAdapter;
import com.disney.wdpro.ma.support.choose_party.adapter.viewtype.MAFocusableGuestViewType;
import com.disney.wdpro.ma.support.core.vm.MAViewModelFactory;
import com.disney.wdpro.ma.support.list_ui.adapter.MAStickyHeaderLinearLayoutManager;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MADisplayMessageDelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MADisplayMessageWithCTADelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MAHorzLineDelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MAImageWithMessageDelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MAStickySectionTitleDelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MATitleWithMessageDelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MAUnableToDisplayDelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import com.disney.wdpro.ma.support.list_ui.adapter.recyclerview.MAViewHolderReUserItemAnimator;
import com.disney.wdpro.ma.view_commons.ViewExtensionsKt;
import com.disney.wdpro.support.views.HyperionButton;
import java.util.Iterator;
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
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.url._UrlKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000´\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 T2\u00020\u00012\u00020\u00022\u00020\u0003:\u0002STB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010-\u001a\u00020.2\b\u0010/\u001a\u0004\u0018\u000100H\u0016J&\u00101\u001a\u0004\u0018\u0001022\u0006\u00103\u001a\u0002042\b\u00105\u001a\u0004\u0018\u0001062\b\u0010/\u001a\u0004\u0018\u000100H\u0016J\u001a\u00107\u001a\u00020.2\u0006\u00108\u001a\u0002022\b\u0010/\u001a\u0004\u0018\u000100H\u0016J\u0010\u00109\u001a\u00020.2\u0006\u0010:\u001a\u00020;H\u0016J\u0012\u0010<\u001a\u00020.2\b\u0010/\u001a\u0004\u0018\u000100H\u0017J\u0018\u0010=\u001a\u00020.2\u0006\u0010>\u001a\u00020\u00072\u0006\u0010?\u001a\u00020%H\u0016J\u0010\u0010@\u001a\u00020.2\u0006\u0010?\u001a\u00020%H\u0016J\u0012\u0010A\u001a\u00020.2\b\u0010B\u001a\u0004\u0018\u00010CH\u0002J*\u0010D\u001a\u00020.2\f\u0010E\u001a\b\u0012\u0004\u0012\u00020G0F2\b\b\u0002\u0010H\u001a\u00020\u00072\b\b\u0002\u0010I\u001a\u00020\u0007H\u0002J\b\u0010J\u001a\u00020.H\u0002J\b\u0010K\u001a\u00020.H\u0002J0\u0010L\u001a\u00020.2\u0006\u0010M\u001a\u00020\u00132\b\u0010N\u001a\u0004\u0018\u00010O2\u0006\u0010P\u001a\u00020%2\f\u0010Q\u001a\b\u0012\u0004\u0012\u00020.0RH\u0002R\u0014\u0010\u0006\u001a\u00020\u0007X\u0094D¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR$\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R.\u0010\u0011\u001a\u0012\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00140\u0012j\u0002`\u00158\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020!X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020#X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020%X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010&\u001a\u0004\u0018\u00010'X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010(\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b)\u0010*¨\u0006U"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/cancel/party_cancel/ui/DasCancelPartyFragment;", "Lcom/disney/wdpro/ma/das/ui/common/ui/DasFragment;", "Lcom/disney/wdpro/ma/support/choose_party/adapter/delegates/MAPartyMemberDelegateAdapter$Listener;", "Lcom/disney/wdpro/ma/support/choose_party/adapter/delegates/MASelectAllDelegateAdapter$Listener;", "<init>", "()V", "screenLoaderTag", _UrlKt.FRAGMENT_ENCODE_SET, "getScreenLoaderTag", "()Ljava/lang/String;", "viewModelFactory", "Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "Lcom/disney/wdpro/ma/das/ui/cancel/party_cancel/ui/DasCancelPartyViewModel;", "getViewModelFactory$ma_das_ui_release", "()Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "setViewModelFactory$ma_das_ui_release", "(Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;)V", "bannerFactory", "Lcom/disney/wdpro/ma/support/banner/BannerFactory;", "Lcom/disney/wdpro/ma/das/ui/errors/DasErrors;", "Lcom/disney/wdpro/ma/das/ui/errors/DasErrorBannerMsgsDataSource;", "Lcom/disney/wdpro/ma/das/ui/errors/DasErrorBannerFactory;", "getBannerFactory$ma_das_ui_release", "()Lcom/disney/wdpro/ma/support/banner/BannerFactory;", "setBannerFactory$ma_das_ui_release", "(Lcom/disney/wdpro/ma/support/banner/BannerFactory;)V", "navData", "Lcom/disney/wdpro/ma/das/ui/cancel/party_cancel/navigation/DasCancelPartyNavData;", "adapter", "Lcom/disney/wdpro/ma/support/choose_party/adapter/MAPartyMemberSelectionDiffUtilAdapter;", "layoutManager", "Landroidx/recyclerview/widget/LinearLayoutManager;", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "cancelButton", "Lcom/disney/wdpro/support/views/HyperionButton;", "isInitialLoad", _UrlKt.FRAGMENT_ENCODE_SET, "listener", "Lcom/disney/wdpro/ma/das/ui/cancel/party_cancel/ui/DasCancelPartyFragment$Listener;", "viewModel", "getViewModel", "()Lcom/disney/wdpro/ma/das/ui/cancel/party_cancel/ui/DasCancelPartyViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "onCreate", _UrlKt.FRAGMENT_ENCODE_SET, "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onViewCreated", "view", "onAttach", "context", "Landroid/content/Context;", "onActivityCreated", "onGuestSelected", "guestId", "isSelected", "onSelectAllGuestsSelected", "onUIStateChange", "state", "Lcom/disney/wdpro/ma/das/ui/cancel/party_cancel/ui/DasCancelPartyViewModel$UIState;", "updateItemsToDisplay", "updatedItems", _UrlKt.FRAGMENT_ENCODE_SET, "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "accessibilityFocusId", "accessibilityMessage", "initializeRecyclerView", "setupAccessibility", "createErrorBanner", "errorType", "loaderConfig", "Lcom/disney/wdpro/ma/das/ui/common/models/DasFullScreenLoaderConfig;", "goBackOnDismiss", "retryTask", "Lkotlin/Function0;", "Listener", "Companion", "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDasCancelPartyFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DasCancelPartyFragment.kt\ncom/disney/wdpro/ma/das/ui/cancel/party_cancel/ui/DasCancelPartyFragment\n+ 2 BundleExtensions.kt\ncom/disney/wdpro/ma/support/core/extensions/BundleExtensionsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 ViewComponentExtensions.kt\ncom/disney/wdpro/ma/support/core/vm/ViewComponentExtensionsKt\n+ 6 ViewComponentExtensions.kt\ncom/disney/wdpro/ma/support/core/vm/ViewComponentExtensionsKt$getViewModel$1\n*L\n1#1,305:1\n9#2,4:306\n360#3,7:310\n1#4:317\n10#5,3:318\n13#5:322\n10#6:321\n*S KotlinDebug\n*F\n+ 1 DasCancelPartyFragment.kt\ncom/disney/wdpro/ma/das/ui/cancel/party_cancel/ui/DasCancelPartyFragment\n*L\n85#1:306,4\n202#1:310,7\n80#1:318,3\n80#1:322\n80#1:321\n*E\n"})
public final class DasCancelPartyFragment extends DasFragment implements MAPartyMemberDelegateAdapter.Listener, MASelectAllDelegateAdapter.Listener {

    @NotNull
    private static final String ARG_DAS_CANCEL_PARTY_NAV_DATA = "DAS_CANCEL_PARTY_NAV_DATA";
    private MAPartyMemberSelectionDiffUtilAdapter adapter;

    @Inject
    public BannerFactory<DasErrors, DasErrorBannerMsgsDataSource> bannerFactory;
    private HyperionButton cancelButton;
    private LinearLayoutManager layoutManager;

    @Nullable
    private Listener listener;
    private DasCancelPartyNavData navData;
    private RecyclerView recyclerView;

    @Inject
    public MAViewModelFactory<DasCancelPartyViewModel> viewModelFactory;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @NotNull
    private final String screenLoaderTag = "DasCancelPartyLoader";
    private boolean isInitialLoad = true;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.ma.das.ui.cancel.party_cancel.ui.f
        public final Object invoke() {
            return DasCancelPartyFragment.viewModel_delegate$lambda$0(this.a);
        }
    });

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/cancel/party_cancel/ui/DasCancelPartyFragment$Companion;", _UrlKt.FRAGMENT_ENCODE_SET, "<init>", "()V", "ARG_DAS_CANCEL_PARTY_NAV_DATA", _UrlKt.FRAGMENT_ENCODE_SET, "newInstance", "Lcom/disney/wdpro/ma/das/ui/cancel/party_cancel/ui/DasCancelPartyFragment;", "navData", "Lcom/disney/wdpro/ma/das/ui/cancel/party_cancel/navigation/DasCancelPartyNavData;", "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final DasCancelPartyFragment newInstance(@NotNull DasCancelPartyNavData navData) {
            Intrinsics.checkNotNullParameter(navData, "navData");
            DasCancelPartyFragment dasCancelPartyFragment = new DasCancelPartyFragment();
            Bundle bundle = new Bundle();
            bundle.putParcelable(DasCancelPartyFragment.ARG_DAS_CANCEL_PARTY_NAV_DATA, navData);
            dasCancelPartyFragment.setArguments(bundle);
            return dasCancelPartyFragment;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\u001e\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\bH&¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/cancel/party_cancel/ui/DasCancelPartyFragment$Listener;", _UrlKt.FRAGMENT_ENCODE_SET, "onCancelSuccess", _UrlKt.FRAGMENT_ENCODE_SET, "entitlementIds", _UrlKt.FRAGMENT_ENCODE_SET, _UrlKt.FRAGMENT_ENCODE_SET, "isAnyPartyMemberUnselected", _UrlKt.FRAGMENT_ENCODE_SET, "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface Listener {
        void onCancelSuccess(@NotNull List<String> entitlementIds, boolean isAnyPartyMemberUnselected);
    }

    private final void createErrorBanner(DasErrors errorType, final DasFullScreenLoaderConfig loaderConfig, final boolean goBackOnDismiss, final Function0<Unit> retryTask) {
        getBannerFactory$ma_das_ui_release().showBannerForMessageType(errorType, new Function1() { // from class: com.disney.wdpro.ma.das.ui.cancel.party_cancel.ui.b
            public final Object invoke(Object obj) {
                return DasCancelPartyFragment.createErrorBanner$lambda$0(loaderConfig, retryTask, goBackOnDismiss, this, (BannerAction) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit createErrorBanner$lambda$0(DasFullScreenLoaderConfig dasFullScreenLoaderConfig, Function0 function0, boolean z, DasCancelPartyFragment dasCancelPartyFragment, BannerAction bannerAction) throws NoWhenBranchMatchedException {
        r activity;
        Intrinsics.checkNotNullParameter(bannerAction, "bannerAction");
        if (bannerAction instanceof BannerAction.Retry) {
            if (dasFullScreenLoaderConfig != null) {
                dasCancelPartyFragment.showLoadingScreen(dasFullScreenLoaderConfig);
            }
            function0.invoke();
        } else {
            if (!(bannerAction instanceof BannerAction.Dismiss)) {
                throw new NoWhenBranchMatchedException();
            }
            if (z && (activity = dasCancelPartyFragment.getActivity()) != null) {
                activity.onBackPressed();
            }
        }
        return Unit.INSTANCE;
    }

    private final DasCancelPartyViewModel getViewModel() {
        return (DasCancelPartyViewModel) this.viewModel.getValue();
    }

    private final void initializeRecyclerView() {
        MAStickyHeaderLinearLayoutManager linearLayoutManager;
        RecyclerView recyclerView = null;
        this.adapter = new MAPartyMemberSelectionDiffUtilAdapter(MapsKt.mutableMapOf(new Pair[]{TuplesKt.to(Integer.valueOf(MASelectAllDelegateAdapter.Companion.getVIEW_TYPE()), new MASelectAllDelegateAdapter(this)), TuplesKt.to(Integer.valueOf(MAHorzLineDelegateAdapter.Companion.getVIEW_TYPE()), new MAHorzLineDelegateAdapter()), TuplesKt.to(Integer.valueOf(MAStickySectionTitleDelegateAdapter.Companion.getVIEW_TYPE()), new MAStickySectionTitleDelegateAdapter()), TuplesKt.to(Integer.valueOf(MADisplayMessageDelegateAdapter.Companion.getVIEW_TYPE()), new MADisplayMessageDelegateAdapter((MADisplayMessageDelegateAdapter.Listener) null, 1, (DefaultConstructorMarker) null)), TuplesKt.to(Integer.valueOf(MADisplayMessageWithCTADelegateAdapter.Companion.getVIEW_TYPE()), new MADisplayMessageWithCTADelegateAdapter()), TuplesKt.to(Integer.valueOf(MAPartyMemberDelegateAdapter.Companion.getVIEW_TYPE()), new MAPartyMemberDelegateAdapter(this, getRendererFactory())), TuplesKt.to(Integer.valueOf(MAAddAGuestDelegateAdapter.Companion.getVIEW_TYPE()), new MAAddAGuestDelegateAdapter(getRendererFactory())), TuplesKt.to(Integer.valueOf(MAUnableToDisplayDelegateAdapter.Companion.getVIEW_TYPE()), new MAUnableToDisplayDelegateAdapter(getRendererFactory())), TuplesKt.to(Integer.valueOf(MANoGuestsMessageDelegateAdapter.Companion.getVIEW_TYPE()), new MANoGuestsMessageDelegateAdapter()), TuplesKt.to(Integer.valueOf(MAImageWithMessageDelegateAdapter.Companion.getVIEW_TYPE()), new MAImageWithMessageDelegateAdapter(getRendererFactory())), TuplesKt.to(Integer.valueOf(MATitleWithMessageDelegateAdapter.Companion.getVIEW_TYPE()), new MATitleWithMessageDelegateAdapter())}));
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
    public static final DasCancelPartyFragment newInstance(@NotNull DasCancelPartyNavData dasCancelPartyNavData) {
        return INSTANCE.newInstance(dasCancelPartyNavData);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit onActivityCreated$lambda$0(DasCancelPartyFragment dasCancelPartyFragment, DasCancelPartyViewModel.UIState uIState) throws NoWhenBranchMatchedException {
        dasCancelPartyFragment.onUIStateChange(uIState);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onActivityCreated$lambda$1(DasCancelPartyFragment dasCancelPartyFragment) {
        if (!dasCancelPartyFragment.isInitialLoad) {
            dasCancelPartyFragment.getViewModel().onResumeFlow();
            return;
        }
        dasCancelPartyFragment.isInitialLoad = false;
        DasCancelPartyViewModel viewModel = dasCancelPartyFragment.getViewModel();
        DasCancelPartyNavData dasCancelPartyNavData = dasCancelPartyFragment.navData;
        if (dasCancelPartyNavData == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navData");
            dasCancelPartyNavData = null;
        }
        viewModel.initFlow(dasCancelPartyNavData);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void onUIStateChange(final DasCancelPartyViewModel.UIState state) throws NoWhenBranchMatchedException {
        if (state instanceof DasCancelPartyViewModel.UIState.Loading) {
            showLoadingScreen(((DasCancelPartyViewModel.UIState.Loading) state).getLoaderConfig());
            return;
        }
        TextView textView = null;
        if (state instanceof DasCancelPartyViewModel.UIState.ScreenContentObtained) {
            DasCancelPartyViewModel.UIState.ScreenContentObtained screenContentObtained = (DasCancelPartyViewModel.UIState.ScreenContentObtained) state;
            showLoadingScreen(screenContentObtained.getLoaderConfig());
            getSnowballHeaderHelper().setTitle(screenContentObtained.getScreenTitle());
            TextView textView2 = this.cancelButton;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cancelButton");
            } else {
                textView = textView2;
            }
            textView.setText(screenContentObtained.getContinueButtonText().getText());
            return;
        }
        if (state instanceof DasCancelPartyViewModel.UIState.AllGuestRetrieved) {
            MAPartyMemberSelectionDiffUtilAdapter mAPartyMemberSelectionDiffUtilAdapter = this.adapter;
            if (mAPartyMemberSelectionDiffUtilAdapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                mAPartyMemberSelectionDiffUtilAdapter = null;
            }
            DasCancelPartyViewModel.UIState.AllGuestRetrieved allGuestRetrieved = (DasCancelPartyViewModel.UIState.AllGuestRetrieved) state;
            mAPartyMemberSelectionDiffUtilAdapter.updateAccessibility(allGuestRetrieved.getAccessibilityFocusId(), allGuestRetrieved.getAccessibilityMessage());
            androidx.recyclerview.widget.r rVar = this.adapter;
            if (rVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                rVar = null;
            }
            rVar.submitList(allGuestRetrieved.getViewTypes());
            DasFragment.dismissLoadingScreen$default(this, null, 1, null);
            return;
        }
        if (state instanceof DasCancelPartyViewModel.UIState.GuestSelected) {
            DasCancelPartyViewModel.UIState.GuestSelected guestSelected = (DasCancelPartyViewModel.UIState.GuestSelected) state;
            updateItemsToDisplay(guestSelected.getViewTypes(), guestSelected.getAccessibilityFocusId(), guestSelected.getAccessibilityMessage());
            TextView textView3 = this.cancelButton;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cancelButton");
            } else {
                textView = textView3;
            }
            textView.setEnabled(guestSelected.isCancelButtonEnabled());
            return;
        }
        if (state instanceof DasCancelPartyViewModel.UIState.SelectAllSelected) {
            DasCancelPartyViewModel.UIState.SelectAllSelected selectAllSelected = (DasCancelPartyViewModel.UIState.SelectAllSelected) state;
            updateItemsToDisplay$default(this, selectAllSelected.getViewTypes(), null, null, 6, null);
            TextView textView4 = this.cancelButton;
            if (textView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cancelButton");
            } else {
                textView = textView4;
            }
            textView.setEnabled(selectAllSelected.isCancelButtonEnabled());
            View view = getView();
            if (view != null) {
                announceForAccessibilityIfScreenReaderOn(view, selectAllSelected.getAccessibilityText());
                return;
            }
            return;
        }
        if (state instanceof DasCancelPartyViewModel.UIState.ResumeScreenState) {
            DasCancelPartyViewModel.UIState.ResumeScreenState resumeScreenState = (DasCancelPartyViewModel.UIState.ResumeScreenState) state;
            getSnowballHeaderHelper().setTitle(resumeScreenState.getScreenTitle());
            TextView textView5 = this.cancelButton;
            if (textView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cancelButton");
                textView5 = null;
            }
            textView5.setText(resumeScreenState.getContinueButtonText().getText());
            TextView textView6 = this.cancelButton;
            if (textView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cancelButton");
            } else {
                textView = textView6;
            }
            textView.setEnabled(resumeScreenState.isCancelButtonEnabled());
            updateItemsToDisplay$default(this, resumeScreenState.getViewTypes(), null, null, 6, null);
            return;
        }
        if (state instanceof DasCancelPartyViewModel.UIState.DismissLoader) {
            DasFragment.dismissLoadingScreen$default(this, null, 1, null);
            return;
        }
        if (state instanceof DasCancelPartyViewModel.UIState.CancelPlansResult) {
            DasFragment.dismissLoadingScreen$default(this, null, 1, null);
            Listener listener = this.listener;
            if (listener != null) {
                DasCancelPartyViewModel.UIState.CancelPlansResult cancelPlansResult = (DasCancelPartyViewModel.UIState.CancelPlansResult) state;
                listener.onCancelSuccess(cancelPlansResult.getPlanIds(), cancelPlansResult.isAnyPartyMemberUnselected());
                return;
            }
            return;
        }
        if (!(state instanceof DasCancelPartyViewModel.UIState.Error)) {
            if (state != null) {
                throw new NoWhenBranchMatchedException();
            }
            getCrashHelper().recordHandledException(new IllegalStateException("onUIStateChange processed a null state"));
        } else {
            TextView textView7 = this.cancelButton;
            if (textView7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cancelButton");
            } else {
                textView = textView7;
            }
            textView.setEnabled(((DasCancelPartyViewModel.UIState.Error) state).isCancelButtonEnabled());
            dismissLoadingScreen(new Function0() { // from class: com.disney.wdpro.ma.das.ui.cancel.party_cancel.ui.a
                public final Object invoke() {
                    return DasCancelPartyFragment.onUIStateChange$lambda$0(state, this);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onUIStateChange$lambda$0(DasCancelPartyViewModel.UIState uIState, DasCancelPartyFragment dasCancelPartyFragment) {
        DasCancelPartyViewModel.UIState.Error error = (DasCancelPartyViewModel.UIState.Error) uIState;
        Throwable throwable = error.getThrowable();
        if (throwable != null) {
            dasCancelPartyFragment.getCrashHelper().recordHandledException(new Exception(throwable));
        }
        dasCancelPartyFragment.createErrorBanner(error.getError(), error.getLoaderConfig(), error.getGoBackOnDismiss(), error.getRetryTask());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$0(DasCancelPartyFragment dasCancelPartyFragment) {
        dasCancelPartyFragment.getViewModel().cancelPlan();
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
        getSnowballHeaderHelper().requestFocusOnHeader(new Function0() { // from class: com.disney.wdpro.ma.das.ui.cancel.party_cancel.ui.g
            public final Object invoke() {
                return DasCancelPartyFragment.setupAccessibility$lambda$0(this.a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setupAccessibility$lambda$0(DasCancelPartyFragment dasCancelPartyFragment) {
        View view = dasCancelPartyFragment.recyclerView;
        View view2 = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            view = null;
        }
        view.setFocusable(true);
        View view3 = dasCancelPartyFragment.cancelButton;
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
        RecyclerView recyclerView = null;
        if (mAPartyMemberSelectionDiffUtilAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            mAPartyMemberSelectionDiffUtilAdapter = null;
        }
        mAPartyMemberSelectionDiffUtilAdapter.updateAccessibility(accessibilityFocusId, accessibilityMessage);
        androidx.recyclerview.widget.r rVar = this.adapter;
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
        View view = this.recyclerView;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            view = null;
        }
        if (AccessibilityManagerExtensionsKt.isScreenReaderOn(getAccessibilityManager(view))) {
            Iterator<? extends MADiffUtilAdapterItem> it = updatedItems.iterator();
            int i = 0;
            while (true) {
                if (!it.hasNext()) {
                    i = -1;
                    break;
                }
                MAFocusableGuestViewType mAFocusableGuestViewType = (MADiffUtilAdapterItem) it.next();
                if ((mAFocusableGuestViewType instanceof MAFocusableGuestViewType) && Intrinsics.areEqual(mAFocusableGuestViewType.getGuestId(), accessibilityFocusId)) {
                    break;
                } else {
                    i++;
                }
            }
            Integer numValueOf = Integer.valueOf(i);
            if (numValueOf.intValue() == -1) {
                numValueOf = null;
            }
            if (numValueOf != null) {
                int iIntValue = numValueOf.intValue();
                RecyclerView recyclerView2 = this.recyclerView;
                if (recyclerView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                } else {
                    recyclerView = recyclerView2;
                }
                recyclerView.scrollToPosition(iIntValue);
            }
        }
    }

    static /* synthetic */ void updateItemsToDisplay$default(DasCancelPartyFragment dasCancelPartyFragment, List list, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str = _UrlKt.FRAGMENT_ENCODE_SET;
        }
        if ((i & 4) != 0) {
            str2 = _UrlKt.FRAGMENT_ENCODE_SET;
        }
        dasCancelPartyFragment.updateItemsToDisplay(list, str, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DasCancelPartyViewModel viewModel_delegate$lambda$0(DasCancelPartyFragment dasCancelPartyFragment) {
        return (DasCancelPartyViewModel) v1.d(dasCancelPartyFragment, dasCancelPartyFragment.getViewModelFactory$ma_das_ui_release()).a(DasCancelPartyViewModel.class);
    }

    @NotNull
    public final BannerFactory<DasErrors, DasErrorBannerMsgsDataSource> getBannerFactory$ma_das_ui_release() {
        BannerFactory<DasErrors, DasErrorBannerMsgsDataSource> bannerFactory = this.bannerFactory;
        if (bannerFactory != null) {
            return bannerFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("bannerFactory");
        return null;
    }

    @Override // com.disney.wdpro.ma.das.ui.common.ui.DasFragment
    @NotNull
    protected String getScreenLoaderTag() {
        return this.screenLoaderTag;
    }

    @NotNull
    public final MAViewModelFactory<DasCancelPartyViewModel> getViewModelFactory$ma_das_ui_release() {
        MAViewModelFactory<DasCancelPartyViewModel> mAViewModelFactory = this.viewModelFactory;
        if (mAViewModelFactory != null) {
            return mAViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    @Deprecated(message = "Deprecated in Java")
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super/*androidx.fragment.app.Fragment*/.onActivityCreated(savedInstanceState);
        initializeRecyclerView();
        getViewModel().getStateChanges().observe(getViewLifecycleOwner(), new DasCancelPartyFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.ma.das.ui.cancel.party_cancel.ui.c
            public final Object invoke(Object obj) {
                return DasCancelPartyFragment.onActivityCreated$lambda$0(this.a, (DasCancelPartyViewModel.UIState) obj);
            }
        }));
        View view = this.recyclerView;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            view = null;
        }
        view.post(new Runnable() { // from class: com.disney.wdpro.ma.das.ui.cancel.party_cancel.ui.d
            @Override // java.lang.Runnable
            public final void run() {
                DasCancelPartyFragment.onActivityCreated$lambda$1(this.a);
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
        Parcelable parcelable;
        super/*androidx.fragment.app.Fragment*/.onCreate(savedInstanceState);
        Bundle arguments = getArguments();
        DasCancelPartyNavData dasCancelPartyNavData = null;
        if (arguments != null) {
            if (Build.VERSION.SDK_INT >= 33) {
                parcelable = (Parcelable) arguments.getParcelable(ARG_DAS_CANCEL_PARTY_NAV_DATA, DasCancelPartyNavData.class);
            } else {
                Parcelable parcelable2 = arguments.getParcelable(ARG_DAS_CANCEL_PARTY_NAV_DATA);
                parcelable = (DasCancelPartyNavData) (parcelable2 instanceof DasCancelPartyNavData ? parcelable2 : null);
            }
            dasCancelPartyNavData = (DasCancelPartyNavData) parcelable;
        }
        if (dasCancelPartyNavData == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        this.navData = dasCancelPartyNavData;
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(R.layout.fragment_das_cancel_party, container, false);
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
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        RecyclerView recyclerViewFindViewById = view.findViewById(R.id.das_recycler_container);
        Intrinsics.checkNotNullExpressionValue(recyclerViewFindViewById, "findViewById(...)");
        this.recyclerView = recyclerViewFindViewById;
        View viewFindViewById = view.findViewById(R.id.das_button_cancel);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        View view2 = (HyperionButton) viewFindViewById;
        this.cancelButton = view2;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cancelButton");
            view2 = null;
        }
        ViewExtensionsKt.setOnDebouncedClickListener$default(view2, 0, new Function0() { // from class: com.disney.wdpro.ma.das.ui.cancel.party_cancel.ui.e
            public final Object invoke() {
                return DasCancelPartyFragment.onViewCreated$lambda$0(this.a);
            }
        }, 1, (Object) null);
    }

    public final void setBannerFactory$ma_das_ui_release(@NotNull BannerFactory<DasErrors, DasErrorBannerMsgsDataSource> bannerFactory) {
        Intrinsics.checkNotNullParameter(bannerFactory, "<set-?>");
        this.bannerFactory = bannerFactory;
    }

    public final void setViewModelFactory$ma_das_ui_release(@NotNull MAViewModelFactory<DasCancelPartyViewModel> mAViewModelFactory) {
        Intrinsics.checkNotNullParameter(mAViewModelFactory, "<set-?>");
        this.viewModelFactory = mAViewModelFactory;
    }
}
