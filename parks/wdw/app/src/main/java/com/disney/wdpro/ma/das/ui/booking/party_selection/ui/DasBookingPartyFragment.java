package com.disney.wdpro.ma.das.ui.booking.party_selection.ui;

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
import com.disney.wdpro.ma.das.ui.R;
import com.disney.wdpro.ma.das.ui.booking.party_selection.adapter.DasFootertInfoAdapter;
import com.disney.wdpro.ma.das.ui.booking.party_selection.adapter.delegate.DasPartyPrimaryGuestDelegateAdapter;
import com.disney.wdpro.ma.das.ui.booking.party_selection.navigation.DasBookingPartyNavData;
import com.disney.wdpro.ma.das.ui.common.ui.DasFragment;
import com.disney.wdpro.ma.das.ui.errors.BannerActionAdapterKt;
import com.disney.wdpro.ma.das.ui.errors.DasErrorBannerMsgsDataSource;
import com.disney.wdpro.ma.das.ui.errors.DasErrors;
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
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MARadioButtonGroupDelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MAStickySectionTitleDelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MATitleWithMessageDelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MAUnableToDisplayDelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import com.disney.wdpro.ma.support.list_ui.adapter.recyclerview.MAViewHolderReUserItemAnimator;
import com.disney.wdpro.ma.view_commons.ViewExtensionsKt;
import com.disney.wdpro.support.dialog.Banner;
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
@Metadata(d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 G2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001GB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010+\u001a\u00020,2\b\u0010-\u001a\u0004\u0018\u00010.H\u0016J&\u0010/\u001a\u0004\u0018\u0001002\u0006\u00101\u001a\u0002022\b\u00103\u001a\u0004\u0018\u0001042\b\u0010-\u001a\u0004\u0018\u00010.H\u0016J\u001a\u00105\u001a\u00020,2\u0006\u00106\u001a\u0002002\b\u0010-\u001a\u0004\u0018\u00010.H\u0016J\u0012\u00107\u001a\u00020,2\b\u0010-\u001a\u0004\u0018\u00010.H\u0017J\u0010\u00108\u001a\u00020,2\u0006\u00109\u001a\u00020%H\u0016J\u0018\u0010:\u001a\u00020,2\u0006\u0010;\u001a\u00020\u00072\u0006\u00109\u001a\u00020%H\u0016J\u0012\u0010<\u001a\u00020,2\b\u0010=\u001a\u0004\u0018\u00010>H\u0002J\b\u0010?\u001a\u00020,H\u0002J*\u0010@\u001a\u00020,2\f\u0010A\u001a\b\u0012\u0004\u0012\u00020C0B2\b\b\u0002\u0010D\u001a\u00020\u00072\b\b\u0002\u0010E\u001a\u00020\u0007H\u0002J\b\u0010F\u001a\u00020,H\u0002R\u0014\u0010\u0006\u001a\u00020\u0007X\u0094D¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR$\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R.\u0010\u0011\u001a\u0012\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00140\u0012j\u0002`\u00158\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020!X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020#X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020%X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010&\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b'\u0010(¨\u0006H"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/booking/party_selection/ui/DasBookingPartyFragment;", "Lcom/disney/wdpro/ma/das/ui/common/ui/DasFragment;", "Lcom/disney/wdpro/ma/support/choose_party/adapter/delegates/MAPartyMemberDelegateAdapter$Listener;", "Lcom/disney/wdpro/ma/support/choose_party/adapter/delegates/MASelectAllDelegateAdapter$Listener;", "<init>", "()V", "screenLoaderTag", _UrlKt.FRAGMENT_ENCODE_SET, "getScreenLoaderTag", "()Ljava/lang/String;", "viewModelFactory", "Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "Lcom/disney/wdpro/ma/das/ui/booking/party_selection/ui/DasBookingPartyViewModel;", "getViewModelFactory$ma_das_ui_release", "()Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "setViewModelFactory$ma_das_ui_release", "(Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;)V", "bannerFactory", "Lcom/disney/wdpro/ma/support/banner/BannerFactory;", "Lcom/disney/wdpro/ma/das/ui/errors/DasErrors;", "Lcom/disney/wdpro/ma/das/ui/errors/DasErrorBannerMsgsDataSource;", "Lcom/disney/wdpro/ma/das/ui/errors/DasErrorBannerFactory;", "getBannerFactory$ma_das_ui_release", "()Lcom/disney/wdpro/ma/support/banner/BannerFactory;", "setBannerFactory$ma_das_ui_release", "(Lcom/disney/wdpro/ma/support/banner/BannerFactory;)V", "navData", "Lcom/disney/wdpro/ma/das/ui/booking/party_selection/navigation/DasBookingPartyNavData;", "adapter", "Lcom/disney/wdpro/ma/support/choose_party/adapter/MAPartyMemberSelectionDiffUtilAdapter;", "layoutManager", "Landroidx/recyclerview/widget/LinearLayoutManager;", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "continueButton", "Lcom/disney/wdpro/support/views/HyperionButton;", "isInitialLoad", _UrlKt.FRAGMENT_ENCODE_SET, "viewModel", "getViewModel", "()Lcom/disney/wdpro/ma/das/ui/booking/party_selection/ui/DasBookingPartyViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "onCreate", _UrlKt.FRAGMENT_ENCODE_SET, "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onViewCreated", "view", "onActivityCreated", "onSelectAllGuestsSelected", "isSelected", "onGuestSelected", "guestId", "onUIStateChange", "state", "Lcom/disney/wdpro/ma/das/ui/booking/party_selection/ui/DasBookingPartyViewModel$UIState;", "setupAccessibility", "updateItemsToDisplay", "updatedItems", _UrlKt.FRAGMENT_ENCODE_SET, "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "accessibilityFocusId", "accessibilityMessage", "initializeRecyclerView", "Companion", "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDasBookingPartyFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DasBookingPartyFragment.kt\ncom/disney/wdpro/ma/das/ui/booking/party_selection/ui/DasBookingPartyFragment\n+ 2 BundleExtensions.kt\ncom/disney/wdpro/ma/support/core/extensions/BundleExtensionsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 ViewComponentExtensions.kt\ncom/disney/wdpro/ma/support/core/vm/ViewComponentExtensionsKt\n+ 6 ViewComponentExtensions.kt\ncom/disney/wdpro/ma/support/core/vm/ViewComponentExtensionsKt$getViewModel$1\n*L\n1#1,264:1\n9#2,4:265\n360#3,7:269\n1#4:276\n10#5,3:277\n13#5:281\n10#6:280\n*S KotlinDebug\n*F\n+ 1 DasBookingPartyFragment.kt\ncom/disney/wdpro/ma/das/ui/booking/party_selection/ui/DasBookingPartyFragment\n*L\n72#1:265,4\n205#1:269,7\n67#1:277,3\n67#1:281\n67#1:280\n*E\n"})
public final class DasBookingPartyFragment extends DasFragment implements MAPartyMemberDelegateAdapter.Listener, MASelectAllDelegateAdapter.Listener {

    @NotNull
    private static final String ARG_DAS_BOOKING_PARTY_NAV_DATA = "DAS_BOOKING_PARTY_NAV_DATA";
    private MAPartyMemberSelectionDiffUtilAdapter adapter;

    @Inject
    public BannerFactory<DasErrors, DasErrorBannerMsgsDataSource> bannerFactory;
    private HyperionButton continueButton;
    private LinearLayoutManager layoutManager;
    private DasBookingPartyNavData navData;
    private RecyclerView recyclerView;

    @Inject
    public MAViewModelFactory<DasBookingPartyViewModel> viewModelFactory;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @NotNull
    private final String screenLoaderTag = "DasBookingPartyLoader";
    private boolean isInitialLoad = true;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.ma.das.ui.booking.party_selection.ui.e
        public final Object invoke() {
            return DasBookingPartyFragment.viewModel_delegate$lambda$0(this.a);
        }
    });

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/booking/party_selection/ui/DasBookingPartyFragment$Companion;", _UrlKt.FRAGMENT_ENCODE_SET, "<init>", "()V", "ARG_DAS_BOOKING_PARTY_NAV_DATA", _UrlKt.FRAGMENT_ENCODE_SET, "newInstance", "Lcom/disney/wdpro/ma/das/ui/booking/party_selection/ui/DasBookingPartyFragment;", "navData", "Lcom/disney/wdpro/ma/das/ui/booking/party_selection/navigation/DasBookingPartyNavData;", "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final DasBookingPartyFragment newInstance(@NotNull DasBookingPartyNavData navData) {
            Intrinsics.checkNotNullParameter(navData, "navData");
            DasBookingPartyFragment dasBookingPartyFragment = new DasBookingPartyFragment();
            Bundle bundle = new Bundle();
            bundle.putParcelable(DasBookingPartyFragment.ARG_DAS_BOOKING_PARTY_NAV_DATA, navData);
            dasBookingPartyFragment.setArguments(bundle);
            return dasBookingPartyFragment;
        }

        private Companion() {
        }
    }

    private final DasBookingPartyViewModel getViewModel() {
        return (DasBookingPartyViewModel) this.viewModel.getValue();
    }

    private final void initializeRecyclerView() {
        MAStickyHeaderLinearLayoutManager linearLayoutManager;
        this.adapter = new MAPartyMemberSelectionDiffUtilAdapter(MapsKt.mutableMapOf(new Pair[]{TuplesKt.to(Integer.valueOf(MASelectAllDelegateAdapter.Companion.getVIEW_TYPE()), new MASelectAllDelegateAdapter(this)), TuplesKt.to(Integer.valueOf(MAHorzLineDelegateAdapter.Companion.getVIEW_TYPE()), new MAHorzLineDelegateAdapter()), TuplesKt.to(Integer.valueOf(MAStickySectionTitleDelegateAdapter.Companion.getVIEW_TYPE()), new MAStickySectionTitleDelegateAdapter()), TuplesKt.to(Integer.valueOf(MADisplayMessageDelegateAdapter.Companion.getVIEW_TYPE()), new MADisplayMessageDelegateAdapter((MADisplayMessageDelegateAdapter.Listener) null, 1, (DefaultConstructorMarker) null)), TuplesKt.to(Integer.valueOf(MADisplayMessageWithCTADelegateAdapter.Companion.getVIEW_TYPE()), new MADisplayMessageWithCTADelegateAdapter()), TuplesKt.to(Integer.valueOf(MAPartyMemberDelegateAdapter.Companion.getVIEW_TYPE()), new MAPartyMemberDelegateAdapter(this, getRendererFactory())), TuplesKt.to(Integer.valueOf(MAAddAGuestDelegateAdapter.Companion.getVIEW_TYPE()), new MAAddAGuestDelegateAdapter(getRendererFactory())), TuplesKt.to(Integer.valueOf(MAUnableToDisplayDelegateAdapter.Companion.getVIEW_TYPE()), new MAUnableToDisplayDelegateAdapter(getRendererFactory())), TuplesKt.to(Integer.valueOf(MANoGuestsMessageDelegateAdapter.Companion.getVIEW_TYPE()), new MANoGuestsMessageDelegateAdapter()), TuplesKt.to(Integer.valueOf(MAImageWithMessageDelegateAdapter.Companion.getVIEW_TYPE()), new MAImageWithMessageDelegateAdapter(getRendererFactory())), TuplesKt.to(Integer.valueOf(MATitleWithMessageDelegateAdapter.Companion.getVIEW_TYPE()), new MATitleWithMessageDelegateAdapter()), TuplesKt.to(Integer.valueOf(MARadioButtonGroupDelegateAdapter.Companion.getVIEW_TYPE()), new MARadioButtonGroupDelegateAdapter()), TuplesKt.to(Integer.valueOf(DasPartyPrimaryGuestDelegateAdapter.INSTANCE.getVIEW_TYPE()), new DasPartyPrimaryGuestDelegateAdapter(getRendererFactory())), TuplesKt.to(Integer.valueOf(DasFootertInfoAdapter.INSTANCE.getVIEW_TYPE()), new DasFootertInfoAdapter(getRendererFactory()))}));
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
        RecyclerView.h hVar = this.adapter;
        if (hVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            hVar = null;
        }
        recyclerView2.setAdapter(hVar);
    }

    @JvmStatic
    @NotNull
    public static final DasBookingPartyFragment newInstance(@NotNull DasBookingPartyNavData dasBookingPartyNavData) {
        return INSTANCE.newInstance(dasBookingPartyNavData);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit onActivityCreated$lambda$0(DasBookingPartyFragment dasBookingPartyFragment, DasBookingPartyViewModel.UIState uIState) throws NoWhenBranchMatchedException {
        dasBookingPartyFragment.onUIStateChange(uIState);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onActivityCreated$lambda$1(DasBookingPartyFragment dasBookingPartyFragment) {
        if (!dasBookingPartyFragment.isInitialLoad) {
            dasBookingPartyFragment.getViewModel().onResumeFlow();
            return;
        }
        dasBookingPartyFragment.isInitialLoad = false;
        DasBookingPartyViewModel viewModel = dasBookingPartyFragment.getViewModel();
        DasBookingPartyNavData dasBookingPartyNavData = dasBookingPartyFragment.navData;
        if (dasBookingPartyNavData == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navData");
            dasBookingPartyNavData = null;
        }
        viewModel.initBookingPartyFlow(dasBookingPartyNavData);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void onUIStateChange(DasBookingPartyViewModel.UIState state) throws NoWhenBranchMatchedException {
        if (state instanceof DasBookingPartyViewModel.UIState.Loading) {
            showLoadingScreen(((DasBookingPartyViewModel.UIState.Loading) state).getLoaderConfig());
            return;
        }
        TextView textView = null;
        if (state instanceof DasBookingPartyViewModel.UIState.ScreenContentObtained) {
            DasBookingPartyViewModel.UIState.ScreenContentObtained screenContentObtained = (DasBookingPartyViewModel.UIState.ScreenContentObtained) state;
            getSnowballHeaderHelper().setTitle(screenContentObtained.getScreenTitle());
            TextView textView2 = this.continueButton;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("continueButton");
            } else {
                textView = textView2;
            }
            textView.setText(screenContentObtained.getContinueButtonText().getText());
            showLoadingScreen(screenContentObtained.getLoaderConfig());
            return;
        }
        if (state instanceof DasBookingPartyViewModel.UIState.AllGuestsRetrieved) {
            View view = this.continueButton;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("continueButton");
                view = null;
            }
            view.setVisibility(0);
            MAPartyMemberSelectionDiffUtilAdapter mAPartyMemberSelectionDiffUtilAdapter = this.adapter;
            if (mAPartyMemberSelectionDiffUtilAdapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                mAPartyMemberSelectionDiffUtilAdapter = null;
            }
            DasBookingPartyViewModel.UIState.AllGuestsRetrieved allGuestsRetrieved = (DasBookingPartyViewModel.UIState.AllGuestsRetrieved) state;
            mAPartyMemberSelectionDiffUtilAdapter.updateAccessibility(allGuestsRetrieved.getAccessibilityFocusId(), allGuestsRetrieved.getAccessibilityMessage());
            r rVar = this.adapter;
            if (rVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                rVar = null;
            }
            rVar.submitList(allGuestsRetrieved.getViewTypes());
            DasFragment.dismissLoadingScreen$default(this, null, 1, null);
            return;
        }
        if (state instanceof DasBookingPartyViewModel.UIState.GuestSelected) {
            DasBookingPartyViewModel.UIState.GuestSelected guestSelected = (DasBookingPartyViewModel.UIState.GuestSelected) state;
            updateItemsToDisplay(guestSelected.getViewTypes(), guestSelected.getAccessibilityFocusId(), guestSelected.getAccessibilityMessage());
            return;
        }
        if (state instanceof DasBookingPartyViewModel.UIState.SelectAllSelected) {
            DasBookingPartyViewModel.UIState.SelectAllSelected selectAllSelected = (DasBookingPartyViewModel.UIState.SelectAllSelected) state;
            updateItemsToDisplay$default(this, selectAllSelected.getViewTypes(), null, null, 6, null);
            if (!selectAllSelected.isAllSelected()) {
                Banner.dismissCurrentBanner();
            }
            View view2 = getView();
            if (view2 != null) {
                announceForAccessibilityIfScreenReaderOn(view2, selectAllSelected.getAccessibilityText());
                return;
            }
            return;
        }
        if (state instanceof DasBookingPartyViewModel.UIState.ResumeScreenState) {
            DasBookingPartyViewModel.UIState.ResumeScreenState resumeScreenState = (DasBookingPartyViewModel.UIState.ResumeScreenState) state;
            getSnowballHeaderHelper().setTitle(resumeScreenState.getScreenTitle());
            TextView textView3 = this.continueButton;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("continueButton");
                textView3 = null;
            }
            textView3.setText(resumeScreenState.getContinueButtonText().getText());
            updateItemsToDisplay$default(this, resumeScreenState.getViewTypes(), null, null, 6, null);
            DasFragment.dismissLoadingScreen$default(this, null, 1, null);
            return;
        }
        if (state instanceof DasBookingPartyViewModel.UIState.DismissLoader) {
            DasFragment.dismissLoadingScreen$default(this, null, 1, null);
            return;
        }
        if (!(state instanceof DasBookingPartyViewModel.UIState.Error)) {
            if (state != null) {
                throw new NoWhenBranchMatchedException();
            }
            getCrashHelper().recordHandledException(new IllegalStateException("onUIStateChange processed a null state"));
            return;
        }
        View view3 = this.continueButton;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("continueButton");
            view3 = null;
        }
        DasBookingPartyViewModel.UIState.Error error = (DasBookingPartyViewModel.UIState.Error) state;
        view3.setEnabled(error.isContinueEnabled());
        DasFragment.dismissLoadingScreen$default(this, null, 1, null);
        getBannerFactory$ma_das_ui_release().showBannerForMessageType(error.getErrorType(), BannerActionAdapterKt.toBannerActionListener(error.getBannerActionListener()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$0(DasBookingPartyFragment dasBookingPartyFragment) {
        dasBookingPartyFragment.getViewModel().onContinuePressed();
        return Unit.INSTANCE;
    }

    private final void setupAccessibility() {
        View view = this.continueButton;
        RecyclerView recyclerView = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("continueButton");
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
        getSnowballHeaderHelper().requestFocusOnHeader(new Function0() { // from class: com.disney.wdpro.ma.das.ui.booking.party_selection.ui.a
            public final Object invoke() {
                return DasBookingPartyFragment.setupAccessibility$lambda$0(this.a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setupAccessibility$lambda$0(DasBookingPartyFragment dasBookingPartyFragment) {
        View view = dasBookingPartyFragment.recyclerView;
        View view2 = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            view = null;
        }
        view.setFocusable(true);
        View view3 = dasBookingPartyFragment.continueButton;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("continueButton");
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

    static /* synthetic */ void updateItemsToDisplay$default(DasBookingPartyFragment dasBookingPartyFragment, List list, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str = _UrlKt.FRAGMENT_ENCODE_SET;
        }
        if ((i & 4) != 0) {
            str2 = _UrlKt.FRAGMENT_ENCODE_SET;
        }
        dasBookingPartyFragment.updateItemsToDisplay(list, str, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DasBookingPartyViewModel viewModel_delegate$lambda$0(DasBookingPartyFragment dasBookingPartyFragment) {
        return (DasBookingPartyViewModel) v1.d(dasBookingPartyFragment, dasBookingPartyFragment.getViewModelFactory$ma_das_ui_release()).a(DasBookingPartyViewModel.class);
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
    public final MAViewModelFactory<DasBookingPartyViewModel> getViewModelFactory$ma_das_ui_release() {
        MAViewModelFactory<DasBookingPartyViewModel> mAViewModelFactory = this.viewModelFactory;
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
        View view = this.recyclerView;
        View view2 = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            view = null;
        }
        if (AccessibilityManagerExtensionsKt.isScreenReaderOn(getAccessibilityManager(view))) {
            setupAccessibility();
        } else {
            RecyclerView recyclerView = this.recyclerView;
            if (recyclerView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                recyclerView = null;
            }
            recyclerView.setItemAnimator(new MAViewHolderReUserItemAnimator());
        }
        getViewModel().getStateChanges().observe(getViewLifecycleOwner(), new DasBookingPartyFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.ma.das.ui.booking.party_selection.ui.b
            public final Object invoke(Object obj) {
                return DasBookingPartyFragment.onActivityCreated$lambda$0(this.a, (DasBookingPartyViewModel.UIState) obj);
            }
        }));
        View view3 = this.recyclerView;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
        } else {
            view2 = view3;
        }
        view2.post(new Runnable() { // from class: com.disney.wdpro.ma.das.ui.booking.party_selection.ui.c
            @Override // java.lang.Runnable
            public final void run() {
                DasBookingPartyFragment.onActivityCreated$lambda$1(this.a);
            }
        });
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        Parcelable parcelable;
        super/*androidx.fragment.app.Fragment*/.onCreate(savedInstanceState);
        Bundle arguments = getArguments();
        DasBookingPartyNavData dasBookingPartyNavData = null;
        if (arguments != null) {
            if (Build.VERSION.SDK_INT >= 33) {
                parcelable = (Parcelable) arguments.getParcelable(ARG_DAS_BOOKING_PARTY_NAV_DATA, DasBookingPartyNavData.class);
            } else {
                Parcelable parcelable2 = arguments.getParcelable(ARG_DAS_BOOKING_PARTY_NAV_DATA);
                parcelable = (DasBookingPartyNavData) (parcelable2 instanceof DasBookingPartyNavData ? parcelable2 : null);
            }
            dasBookingPartyNavData = (DasBookingPartyNavData) parcelable;
        }
        if (dasBookingPartyNavData == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        this.navData = dasBookingPartyNavData;
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(R.layout.fragment_das_party_selection, container, false);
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
        View viewFindViewById = view.findViewById(R.id.das_button_continue);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        View view2 = (HyperionButton) viewFindViewById;
        this.continueButton = view2;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("continueButton");
            view2 = null;
        }
        ViewExtensionsKt.setOnDebouncedClickListener$default(view2, 0, new Function0() { // from class: com.disney.wdpro.ma.das.ui.booking.party_selection.ui.d
            public final Object invoke() {
                return DasBookingPartyFragment.onViewCreated$lambda$0(this.a);
            }
        }, 1, (Object) null);
    }

    public final void setBannerFactory$ma_das_ui_release(@NotNull BannerFactory<DasErrors, DasErrorBannerMsgsDataSource> bannerFactory) {
        Intrinsics.checkNotNullParameter(bannerFactory, "<set-?>");
        this.bannerFactory = bannerFactory;
    }

    public final void setViewModelFactory$ma_das_ui_release(@NotNull MAViewModelFactory<DasBookingPartyViewModel> mAViewModelFactory) {
        Intrinsics.checkNotNullParameter(mAViewModelFactory, "<set-?>");
        this.viewModelFactory = mAViewModelFactory;
    }
}
