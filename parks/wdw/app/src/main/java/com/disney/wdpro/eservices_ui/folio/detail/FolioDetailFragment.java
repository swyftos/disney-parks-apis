package com.disney.wdpro.eservices_ui.folio.detail;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextSwitcher;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.r0;
import androidx.lifecycle.d0;
import androidx.lifecycle.u1;
import androidx.lifecycle.v1;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.analytics.t;
import com.disney.wdpro.eservices_ui.commons.checkout.ui.CheckoutDelegateAdapter;
import com.disney.wdpro.eservices_ui.commons.localization.GlueTextUtilKt;
import com.disney.wdpro.eservices_ui.commons.ui.fragments.accessibility.EservicesAccessibilityDelegate;
import com.disney.wdpro.eservices_ui.commons.ui.fragments.listeners.DismissFragmentListener;
import com.disney.wdpro.eservices_ui.commons.ui.fragments.listeners.ScrollableLayoutManager;
import com.disney.wdpro.eservices_ui.folio.R;
import com.disney.wdpro.eservices_ui.folio.data.dto.FolioDetails;
import com.disney.wdpro.eservices_ui.folio.data.dto.Transaction;
import com.disney.wdpro.eservices_ui.folio.databinding.FragmentFolioDetailBinding;
import com.disney.wdpro.eservices_ui.folio.detail.adapter.FolioAdapter;
import com.disney.wdpro.eservices_ui.folio.detail.listener.DisclaimerListener;
import com.disney.wdpro.eservices_ui.folio.utils.FolioAccessibilityUtils;
import com.disney.wdpro.eservices_ui.folio.utils.StringUtils;
import com.disney.wdpro.service.model.resort.ResortItem;
import com.disney.wdpro.support.dialog.Banner;
import com.disney.wdpro.support.dialog.p;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoader;
import com.disney.wdpro.support.radial_spinner.d;
import com.disney.wdpro.support.radial_spinner.f;
import com.disney.wdpro.support.radial_spinner.g;
import com.disney.wdpro.support.radial_spinner.h;
import com.disney.wdpro.support.radial_spinner.i;
import com.disney.wdpro.support.sticky_header.m;
import com.disney.wdpro.support.views.GlueTextView;
import com.disney.wdpro.support.widget.SnowballHeader;
import com.google.android.material.appbar.AppBarLayout;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes37.dex */
@Metadata(d1 = {"\u0000¬\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0017\u0018\u0000 u2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u0007:\u0001uB\u0007¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0012¢\u0006\u0004\b\u000b\u0010\tJ\u0017\u0010\u000e\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0012¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u0010H\u0012¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u0014H\u0012¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u001a\u001a\u00020\n2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0012¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u001cH\u0012¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\nH\u0012¢\u0006\u0004\b\u001f\u0010\tJ\u0017\u0010!\u001a\u00020\n2\u0006\u0010\r\u001a\u00020 H\u0012¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\nH\u0012¢\u0006\u0004\b#\u0010\tJ\u000f\u0010$\u001a\u00020\nH\u0012¢\u0006\u0004\b$\u0010\tJ\u000f\u0010%\u001a\u00020\nH\u0012¢\u0006\u0004\b%\u0010\tJ\u0019\u0010'\u001a\u00020\n2\b\u0010&\u001a\u0004\u0018\u00010\u0014H\u0012¢\u0006\u0004\b'\u0010\u0017J\u000f\u0010(\u001a\u00020\nH\u0012¢\u0006\u0004\b(\u0010\tJ\u0019\u0010)\u001a\u00020\n2\b\u0010&\u001a\u0004\u0018\u00010\u0014H\u0012¢\u0006\u0004\b)\u0010\u0017J\u000f\u0010*\u001a\u00020\nH\u0012¢\u0006\u0004\b*\u0010\tJ\u000f\u0010+\u001a\u00020\u0014H\u0016¢\u0006\u0004\b+\u0010,J\u0017\u0010/\u001a\u00020\u00022\u0006\u0010.\u001a\u00020-H\u0016¢\u0006\u0004\b/\u00100J-\u00108\u001a\u0004\u0018\u0001072\u0006\u00102\u001a\u0002012\b\u00104\u001a\u0004\u0018\u0001032\b\u00106\u001a\u0004\u0018\u000105H\u0016¢\u0006\u0004\b8\u00109J\u0019\u0010:\u001a\u00020\n2\b\u00106\u001a\u0004\u0018\u000105H\u0016¢\u0006\u0004\b:\u0010;J!\u0010=\u001a\u00020\n2\u0006\u0010<\u001a\u0002072\b\u00106\u001a\u0004\u0018\u000105H\u0016¢\u0006\u0004\b=\u0010>J\u000f\u0010?\u001a\u00020\nH\u0016¢\u0006\u0004\b?\u0010\tJ\u000f\u0010@\u001a\u00020\nH\u0016¢\u0006\u0004\b@\u0010\tJ\u000f\u0010A\u001a\u00020\nH\u0016¢\u0006\u0004\bA\u0010\tJ\u000f\u0010B\u001a\u00020\nH\u0016¢\u0006\u0004\bB\u0010\tJ\u0017\u0010E\u001a\u00020\n2\u0006\u0010D\u001a\u00020CH\u0016¢\u0006\u0004\bE\u0010FJ\u000f\u0010G\u001a\u00020\nH\u0016¢\u0006\u0004\bG\u0010\tJ\u000f\u0010H\u001a\u00020\nH\u0016¢\u0006\u0004\bH\u0010\tJ\u0017\u0010I\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\bI\u0010\u0017J\u000f\u0010J\u001a\u00020\nH\u0016¢\u0006\u0004\bJ\u0010\tJ\u000f\u0010K\u001a\u00020\nH\u0016¢\u0006\u0004\bK\u0010\tR\u0016\u0010L\u001a\u00020C8\u0012@\u0012X\u0092\u000e¢\u0006\u0006\n\u0004\bL\u0010MR\u0016\u0010N\u001a\u00020C8\u0012@\u0012X\u0092\u000e¢\u0006\u0006\n\u0004\bN\u0010MR\"\u0010P\u001a\u00020O8\u0016@\u0016X\u0097.¢\u0006\u0012\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010S\"\u0004\bT\u0010UR\"\u0010W\u001a\u00020V8\u0016@\u0016X\u0097.¢\u0006\u0012\n\u0004\bW\u0010X\u001a\u0004\bY\u0010Z\"\u0004\b[\u0010\\R\"\u0010^\u001a\u00020]8\u0016@\u0016X\u0097.¢\u0006\u0012\n\u0004\b^\u0010_\u001a\u0004\b`\u0010a\"\u0004\bb\u0010cR\"\u0010d\u001a\u00020\u00058\u0016@\u0016X\u0097.¢\u0006\u0012\n\u0004\bd\u0010e\u001a\u0004\bf\u0010g\"\u0004\bh\u0010iR\u0018\u0010j\u001a\u0004\u0018\u00010\u00148\u0012@\u0012X\u0092\u000e¢\u0006\u0006\n\u0004\bj\u0010kR\u0018\u0010m\u001a\u0004\u0018\u00010l8\u0012@\u0012X\u0092\u000e¢\u0006\u0006\n\u0004\bm\u0010nR\u0016\u0010p\u001a\u00020o8\u0012@\u0012X\u0092.¢\u0006\u0006\n\u0004\bp\u0010qR\u0016\u0010t\u001a\u0004\u0018\u00010l8RX\u0092\u0004¢\u0006\u0006\u001a\u0004\br\u0010s¨\u0006v"}, d2 = {"Lcom/disney/wdpro/eservices_ui/folio/detail/FolioDetailFragment;", "Lcom/disney/wdpro/commons/viewmodels/b;", "Lcom/disney/wdpro/eservices_ui/folio/detail/FolioDetailsViewModel;", "Landroidx/lifecycle/d0;", "Lcom/disney/wdpro/eservices_ui/commons/ui/fragments/listeners/DismissFragmentListener;", "Lcom/disney/wdpro/eservices_ui/folio/detail/listener/DisclaimerListener;", "Lcom/disney/wdpro/eservices_ui/commons/ui/fragments/accessibility/EservicesAccessibilityDelegate$AccessibilityListener;", "Lcom/disney/wdpro/eservices_ui/commons/checkout/ui/CheckoutDelegateAdapter$CheckOutFragmentListener;", "<init>", "()V", "", "loadObservers", "Lcom/disney/wdpro/eservices_ui/folio/detail/FolioDetailsViewModel$States;", "state", "handleStateChange", "(Lcom/disney/wdpro/eservices_ui/folio/detail/FolioDetailsViewModel$States;)V", "Lcom/disney/wdpro/eservices_ui/folio/detail/FolioDetailsViewModel$Events;", "events", "handleEvents", "(Lcom/disney/wdpro/eservices_ui/folio/detail/FolioDetailsViewModel$Events;)V", "", "phoneNumber", "phoneNumberClicked", "(Ljava/lang/String;)V", "", "type", "handleError", "(Ljava/lang/Integer;)V", "Lcom/disney/wdpro/eservices_ui/folio/detail/FolioDetailsViewModel$States$LoadedState;", "showDetails", "(Lcom/disney/wdpro/eservices_ui/folio/detail/FolioDetailsViewModel$States$LoadedState;)V", "showLoadingMessage", "Lcom/disney/wdpro/eservices_ui/folio/detail/FolioDetailsViewModel$States$Empty;", "showEmptyScreen", "(Lcom/disney/wdpro/eservices_ui/folio/detail/FolioDetailsViewModel$States$Empty;)V", "showNetworkError", "showErrorScreen", "showErrorBanner", "lastUpdateTimeStamp", "hideLoadingAndShowLastUpdate", "hideLoadingMessage", "setTimeStamp", "focusHeader", "getAnalyticsPageName", "()Ljava/lang/String;", "Landroidx/lifecycle/u1$c;", "factory", "getOrCreateViewModel", "(Landroidx/lifecycle/u1$c;)Lcom/disney/wdpro/eservices_ui/folio/detail/FolioDetailsViewModel;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onActivityCreated", "(Landroid/os/Bundle;)V", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onDestroyView", "onResume", "onPause", "onDestroy", "", "isImportant", "setRecyclerViewAsImportantForAccessibility", "(Z)V", "onDismiss", "onBackPressed", "onPhoneNumberClicked", "onUpdateCheckoutClicked", "onCheckoutViewCompleted", "updateCheckoutClicked", "Z", "goesToBackground", "Lcom/disney/wdpro/eservices_ui/folio/detail/adapter/FolioAdapter;", "adapter", "Lcom/disney/wdpro/eservices_ui/folio/detail/adapter/FolioAdapter;", "getAdapter", "()Lcom/disney/wdpro/eservices_ui/folio/detail/adapter/FolioAdapter;", "setAdapter", "(Lcom/disney/wdpro/eservices_ui/folio/detail/adapter/FolioAdapter;)V", "Lcom/disney/wdpro/eservices_ui/folio/utils/FolioAccessibilityUtils;", "folioAccessibilityUtils", "Lcom/disney/wdpro/eservices_ui/folio/utils/FolioAccessibilityUtils;", "getFolioAccessibilityUtils", "()Lcom/disney/wdpro/eservices_ui/folio/utils/FolioAccessibilityUtils;", "setFolioAccessibilityUtils", "(Lcom/disney/wdpro/eservices_ui/folio/utils/FolioAccessibilityUtils;)V", "Lcom/disney/wdpro/eservices_ui/commons/ui/fragments/listeners/ScrollableLayoutManager;", "scrollableLayoutManager", "Lcom/disney/wdpro/eservices_ui/commons/ui/fragments/listeners/ScrollableLayoutManager;", "getScrollableLayoutManager", "()Lcom/disney/wdpro/eservices_ui/commons/ui/fragments/listeners/ScrollableLayoutManager;", "setScrollableLayoutManager", "(Lcom/disney/wdpro/eservices_ui/commons/ui/fragments/listeners/ScrollableLayoutManager;)V", "disclaimerListener", "Lcom/disney/wdpro/eservices_ui/folio/detail/listener/DisclaimerListener;", "getDisclaimerListener", "()Lcom/disney/wdpro/eservices_ui/folio/detail/listener/DisclaimerListener;", "setDisclaimerListener", "(Lcom/disney/wdpro/eservices_ui/folio/detail/listener/DisclaimerListener;)V", "reservationNumber", "Ljava/lang/String;", "Lcom/disney/wdpro/eservices_ui/folio/databinding/FragmentFolioDetailBinding;", "_binding", "Lcom/disney/wdpro/eservices_ui/folio/databinding/FragmentFolioDetailBinding;", "Lcom/google/android/material/appbar/AppBarLayout$e;", "params", "Lcom/google/android/material/appbar/AppBarLayout$e;", "getBinding", "()Lcom/disney/wdpro/eservices_ui/folio/databinding/FragmentFolioDetailBinding;", "binding", "Companion", "resort-folio_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFolioDetailFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FolioDetailFragment.kt\ncom/disney/wdpro/eservices_ui/folio/detail/FolioDetailFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,436:1\n1#2:437\n*E\n"})
public class FolioDetailFragment extends com.disney.wdpro.commons.viewmodels.b<FolioDetailsViewModel> implements d0, DismissFragmentListener, DisclaimerListener, EservicesAccessibilityDelegate.AccessibilityListener, CheckoutDelegateAdapter.CheckOutFragmentListener {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String RESERVATION_PARAM = "RESERVATION_PARAM";

    @Nullable
    private FragmentFolioDetailBinding _binding;

    @Inject
    public FolioAdapter adapter;

    @Inject
    public DisclaimerListener disclaimerListener;

    @Inject
    public FolioAccessibilityUtils folioAccessibilityUtils;
    private boolean goesToBackground;
    private AppBarLayout.e params;

    @Nullable
    private String reservationNumber;

    @Inject
    public ScrollableLayoutManager scrollableLayoutManager;
    private boolean updateCheckoutClicked;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0005H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/eservices_ui/folio/detail/FolioDetailFragment$Companion;", "", "<init>", "()V", FolioDetailFragment.RESERVATION_PARAM, "", "newInstance", "Lcom/disney/wdpro/eservices_ui/folio/detail/FolioDetailFragment;", "reservationNumber", "resort-folio_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final FolioDetailFragment newInstance(@Nullable String reservationNumber) {
            FolioDetailFragment folioDetailFragment = new FolioDetailFragment();
            Bundle bundle = new Bundle();
            bundle.putString(FolioDetailFragment.RESERVATION_PARAM, reservationNumber);
            folioDetailFragment.setArguments(bundle);
            return folioDetailFragment;
        }

        private Companion() {
        }
    }

    public static final /* synthetic */ FolioDetailsViewModel access$getViewModel(FolioDetailFragment folioDetailFragment) {
        return (FolioDetailsViewModel) folioDetailFragment.getViewModel();
    }

    private void focusHeader() {
        SnowballHeader snowballHeader;
        TextSwitcher headerViewTitle;
        FragmentFolioDetailBinding fragmentFolioDetailBinding = get_binding();
        if (fragmentFolioDetailBinding == null || (snowballHeader = fragmentFolioDetailBinding.snowballHeader) == null || (headerViewTitle = snowballHeader.getHeaderViewTitle()) == null) {
            return;
        }
        headerViewTitle.sendAccessibilityEvent(8);
        headerViewTitle.requestFocus();
    }

    /* JADX INFO: renamed from: getBinding, reason: from getter */
    private FragmentFolioDetailBinding get_binding() {
        return this._binding;
    }

    private void handleError(Integer type) {
        if (type != null && type.intValue() == 0) {
            showNetworkError();
        } else if (type != null && type.intValue() == 2) {
            showErrorScreen();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private void handleEvents(FolioDetailsViewModel.Events events) throws NoWhenBranchMatchedException {
        if (!(events instanceof FolioDetailsViewModel.Events.PhoneNumberClicked)) {
            throw new NoWhenBranchMatchedException();
        }
        phoneNumberClicked(((FolioDetailsViewModel.Events.PhoneNumberClicked) events).getPhoneNumber());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private void handleStateChange(FolioDetailsViewModel.States state) throws NoWhenBranchMatchedException {
        if (state instanceof FolioDetailsViewModel.States.Loading) {
            showLoadingMessage();
            return;
        }
        if (state instanceof FolioDetailsViewModel.States.Error) {
            FolioDetailsViewModel.States.Error error = (FolioDetailsViewModel.States.Error) state;
            hideLoadingAndShowLastUpdate(error.getLastUpdated());
            handleError(error.getType());
        } else if (state instanceof FolioDetailsViewModel.States.LoadedState) {
            FolioDetailsViewModel.States.LoadedState loadedState = (FolioDetailsViewModel.States.LoadedState) state;
            setTimeStamp(loadedState.getLastUpdated());
            showDetails(loadedState);
        } else {
            if (!(state instanceof FolioDetailsViewModel.States.Empty)) {
                throw new NoWhenBranchMatchedException();
            }
            FolioDetailsViewModel.States.Empty empty = (FolioDetailsViewModel.States.Empty) state;
            setTimeStamp(empty.getLastUpdated());
            showEmptyScreen(empty);
        }
    }

    private void hideLoadingAndShowLastUpdate(String lastUpdateTimeStamp) {
        hideLoadingMessage();
        setTimeStamp(lastUpdateTimeStamp);
    }

    private void hideLoadingMessage() {
        FragmentFolioDetailBinding fragmentFolioDetailBinding = get_binding();
        if (fragmentFolioDetailBinding != null) {
            fragmentFolioDetailBinding.folioDetailLoader.stop();
            fragmentFolioDetailBinding.loadingView.setVisibility(8);
            fragmentFolioDetailBinding.lastUpdated.setVisibility(0);
            fragmentFolioDetailBinding.balanceContainer.setVisibility(0);
        }
    }

    private void loadObservers() {
        ((FolioDetailsViewModel) getViewModel()).getFolioStatesLiveData().removeObservers(getViewLifecycleOwner());
        ((FolioDetailsViewModel) getViewModel()).getFolioStatesLiveData().observe(getViewLifecycleOwner(), new FolioDetailFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.eservices_ui.folio.detail.a
            public final Object invoke(Object obj) {
                return FolioDetailFragment.loadObservers$lambda$0(this.a, (FolioDetailsViewModel.States) obj);
            }
        }));
        ((FolioDetailsViewModel) getViewModel()).getFolioEventsLiveData().removeObservers(getViewLifecycleOwner());
        ((FolioDetailsViewModel) getViewModel()).getFolioEventsLiveData().observe(getViewLifecycleOwner(), new FolioDetailFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.eservices_ui.folio.detail.b
            public final Object invoke(Object obj) {
                return FolioDetailFragment.loadObservers$lambda$1(this.a, (FolioDetailsViewModel.Events) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit loadObservers$lambda$0(FolioDetailFragment folioDetailFragment, FolioDetailsViewModel.States states) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNull(states);
        folioDetailFragment.handleStateChange(states);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit loadObservers$lambda$1(FolioDetailFragment folioDetailFragment, FolioDetailsViewModel.Events events) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNull(events);
        folioDetailFragment.handleEvents(events);
        return Unit.INSTANCE;
    }

    @JvmStatic
    @NotNull
    public static final FolioDetailFragment newInstance(@Nullable String str) {
        return INSTANCE.newInstance(str);
    }

    private void phoneNumberClicked(String phoneNumber) {
        if (this.disclaimerListener != null) {
            getDisclaimerListener().onPhoneNumberClicked(phoneNumber);
        }
    }

    private void setTimeStamp(String lastUpdateTimeStamp) {
        GlueTextView glueTextView;
        FragmentFolioDetailBinding fragmentFolioDetailBinding = get_binding();
        if (fragmentFolioDetailBinding == null || (glueTextView = fragmentFolioDetailBinding.lastUpdated) == null) {
            return;
        }
        glueTextView.setText(lastUpdateTimeStamp);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0031  */
    private void showDetails(FolioDetailsViewModel.States.LoadedState state) {
        String strAsEServicesGlueText;
        List<Transaction> listEmptyList;
        FragmentFolioDetailBinding fragmentFolioDetailBinding;
        GlueTextView glueTextView;
        RecyclerView recyclerView;
        Double currentBalance;
        FolioDetails folioDetails = state.getFolioDetails();
        if (folioDetails == null || (currentBalance = folioDetails.getCurrentBalance()) == null) {
            strAsEServicesGlueText = GlueTextUtilKt.asEServicesGlueText(getString(R.string.zero_value));
        } else {
            if (!(currentBalance.doubleValue() == 0.0d)) {
                Double currentBalance2 = state.getFolioDetails().getCurrentBalance();
                Intrinsics.checkNotNull(currentBalance2);
                strAsEServicesGlueText = StringUtils.currencyFormat(currentBalance2.doubleValue());
            } else {
                strAsEServicesGlueText = GlueTextUtilKt.asEServicesGlueText(getString(R.string.zero_value));
            }
        }
        FragmentFolioDetailBinding fragmentFolioDetailBinding2 = get_binding();
        if (fragmentFolioDetailBinding2 != null) {
            fragmentFolioDetailBinding2.transactionRecycler.setVisibility(4);
            LinearLayout linearLayout = fragmentFolioDetailBinding2.balanceContainer;
            FolioAccessibilityUtils folioAccessibilityUtils = getFolioAccessibilityUtils();
            FolioDetails folioDetails2 = state.getFolioDetails();
            linearLayout.setContentDescription(folioAccessibilityUtils.getBalanceContainerContentDescription(folioDetails2 != null ? folioDetails2.getCurrentBalance() : null));
        }
        Banner.dismissCurrentBanner();
        FolioAdapter adapter = getAdapter();
        FolioDetails folioDetails3 = state.getFolioDetails();
        Double totalChargeAmount = folioDetails3 != null ? folioDetails3.getTotalChargeAmount() : null;
        FolioDetails folioDetails4 = state.getFolioDetails();
        adapter.setSummary(totalChargeAmount, folioDetails4 != null ? folioDetails4.getTotalPaymentAmount() : null);
        getAdapter().forMultipleRooms(state.getMultipleRooms());
        getAdapter().setFooter(this);
        if (state.getCheckOutEnabled()) {
            FolioAdapter adapter2 = getAdapter();
            ResortItem resortItem = state.getResortItem();
            FolioDetails folioDetails5 = state.getFolioDetails();
            adapter2.setCheckoutInfo(resortItem, String.valueOf(folioDetails5 != null ? folioDetails5.getCurrentBalance() : null));
            getAdapter().setListener(this);
        } else {
            getAdapter().hideCheckoutInfo();
            onCheckoutViewCompleted();
        }
        FolioAdapter adapter3 = getAdapter();
        FolioDetails folioDetails6 = state.getFolioDetails();
        if (folioDetails6 == null || (listEmptyList = folioDetails6.getTransactions()) == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        adapter3.setTransactions(listEmptyList);
        getScrollableLayoutManager().setScrollEnabled(true);
        FragmentFolioDetailBinding fragmentFolioDetailBinding3 = get_binding();
        if (fragmentFolioDetailBinding3 != null && (recyclerView = fragmentFolioDetailBinding3.transactionRecycler) != null) {
            recyclerView.setAdapter(getAdapter());
        }
        AppBarLayout.e eVar = this.params;
        if (eVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("params");
            eVar = null;
        }
        eVar.g(5);
        FolioDetails folioDetails7 = state.getFolioDetails();
        if (Intrinsics.areEqual(folioDetails7 != null ? folioDetails7.getCurrentBalance() : null, 0.0d) || (fragmentFolioDetailBinding = get_binding()) == null || (glueTextView = fragmentFolioDetailBinding.currentBalance) == null) {
            return;
        }
        glueTextView.setText(strAsEServicesGlueText);
    }

    private void showEmptyScreen(FolioDetailsViewModel.States.Empty state) {
        RecyclerView recyclerView;
        Double dValueOf = Double.valueOf(0.0d);
        setRecyclerViewAsImportantForAccessibility(false);
        FragmentFolioDetailBinding fragmentFolioDetailBinding = get_binding();
        if (fragmentFolioDetailBinding != null) {
            fragmentFolioDetailBinding.transactionRecycler.setVisibility(4);
            fragmentFolioDetailBinding.balanceContainer.setContentDescription(getFolioAccessibilityUtils().getBalanceContainerContentDescription(dValueOf));
        }
        Banner.dismissCurrentBanner();
        getAdapter().setSummary(dValueOf, dValueOf);
        if (state.getCheckOutEnabled()) {
            getAdapter().setCheckoutInfo(state.getResortItem(), "0.0");
            getAdapter().setListener(this);
        } else {
            getAdapter().hideCheckoutInfo();
            onCheckoutViewCompleted();
        }
        getAdapter().setFooter(this);
        getAdapter().setEmptyScreen();
        FragmentFolioDetailBinding fragmentFolioDetailBinding2 = get_binding();
        if (fragmentFolioDetailBinding2 == null || (recyclerView = fragmentFolioDetailBinding2.transactionRecycler) == null) {
            return;
        }
        recyclerView.setAdapter(getAdapter());
    }

    private void showErrorBanner() {
        Banner.b bVar = new Banner.b(GlueTextUtilKt.asEServicesGlueText(getString(R.string.resort_error_banner_message)), FolioDetailFragment.class.getSimpleName(), getActivity());
        bVar.B().g().c(new p.d() { // from class: com.disney.wdpro.eservices_ui.folio.detail.FolioDetailFragment.showErrorBanner.1
            public void onErrorBannerDismiss(String tag) {
            }

            public void onErrorBannerRetry(String tag) {
                FolioDetailFragment.access$getViewModel(FolioDetailFragment.this).loadData(FolioDetailFragment.this.reservationNumber);
            }
        }).C(GlueTextUtilKt.asEServicesGlueText(getString(R.string.resort_error_banner_title))).w(Banner.a.ERROR);
        Banner.showBanner(bVar, getParentFragmentManager(), FolioDetailFragment.class.getSimpleName());
    }

    private void showErrorScreen() {
        FragmentFolioDetailBinding fragmentFolioDetailBinding = get_binding();
        if (fragmentFolioDetailBinding != null) {
            fragmentFolioDetailBinding.appBar.setVisibility(0);
            fragmentFolioDetailBinding.errorView.setVisibility(0);
            fragmentFolioDetailBinding.balanceContainer.setVisibility(8);
        }
        AppBarLayout.e eVar = this.params;
        if (eVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("params");
            eVar = null;
        }
        eVar.g(16);
        showErrorBanner();
    }

    private void showLoadingMessage() {
        FragmentFolioDetailBinding fragmentFolioDetailBinding = get_binding();
        if (fragmentFolioDetailBinding != null) {
            fragmentFolioDetailBinding.errorView.setVisibility(8);
            fragmentFolioDetailBinding.balanceContainer.setVisibility(8);
            fragmentFolioDetailBinding.lastUpdated.setVisibility(8);
            fragmentFolioDetailBinding.transactionRecycler.setVisibility(8);
            fragmentFolioDetailBinding.appBar.setVisibility(8);
            fragmentFolioDetailBinding.loadingView.setVisibility(0);
            fragmentFolioDetailBinding.folioDetailLoader.u();
        }
    }

    private void showNetworkError() {
        FragmentFolioDetailBinding fragmentFolioDetailBinding = get_binding();
        if (fragmentFolioDetailBinding != null) {
            fragmentFolioDetailBinding.appBar.setVisibility(0);
            fragmentFolioDetailBinding.errorView.setVisibility(0);
            fragmentFolioDetailBinding.balanceContainer.setVisibility(8);
        }
        AppBarLayout.e eVar = this.params;
        if (eVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("params");
            eVar = null;
        }
        eVar.g(16);
        new Banner.b(GlueTextUtilKt.asEServicesGlueText(getString(R.string.common_no_internet_connection)), getClass().getSimpleName(), getActivity()).A().y();
    }

    @NotNull
    public FolioAdapter getAdapter() {
        FolioAdapter folioAdapter = this.adapter;
        if (folioAdapter != null) {
            return folioAdapter;
        }
        Intrinsics.throwUninitializedPropertyAccessException("adapter");
        return null;
    }

    @NotNull
    public String getAnalyticsPageName() {
        return "ignore";
    }

    @NotNull
    public DisclaimerListener getDisclaimerListener() {
        DisclaimerListener disclaimerListener = this.disclaimerListener;
        if (disclaimerListener != null) {
            return disclaimerListener;
        }
        Intrinsics.throwUninitializedPropertyAccessException("disclaimerListener");
        return null;
    }

    @NotNull
    public FolioAccessibilityUtils getFolioAccessibilityUtils() {
        FolioAccessibilityUtils folioAccessibilityUtils = this.folioAccessibilityUtils;
        if (folioAccessibilityUtils != null) {
            return folioAccessibilityUtils;
        }
        Intrinsics.throwUninitializedPropertyAccessException("folioAccessibilityUtils");
        return null;
    }

    @NotNull
    public ScrollableLayoutManager getScrollableLayoutManager() {
        ScrollableLayoutManager scrollableLayoutManager = this.scrollableLayoutManager;
        if (scrollableLayoutManager != null) {
            return scrollableLayoutManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("scrollableLayoutManager");
        return null;
    }

    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super/*androidx.fragment.app.Fragment*/.onActivityCreated(savedInstanceState);
        Bundle arguments = getArguments();
        this.reservationNumber = arguments != null ? arguments.getString(RESERVATION_PARAM) : null;
        loadObservers();
    }

    public void onBackPressed() {
        ((FolioDetailsViewModel) getViewModel()).onBackPressed();
    }

    public void onCheckoutViewCompleted() {
        FragmentFolioDetailBinding fragmentFolioDetailBinding = get_binding();
        if (fragmentFolioDetailBinding != null) {
            fragmentFolioDetailBinding.appBar.setVisibility(0);
            fragmentFolioDetailBinding.transactionRecycler.setVisibility(0);
        }
        hideLoadingMessage();
        focusHeader();
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this._binding = FragmentFolioDetailBinding.inflate(inflater, container, false);
        FragmentFolioDetailBinding fragmentFolioDetailBinding = get_binding();
        CoordinatorLayout root = fragmentFolioDetailBinding != null ? fragmentFolioDetailBinding.getRoot() : null;
        final FragmentFolioDetailBinding fragmentFolioDetailBinding2 = get_binding();
        if (fragmentFolioDetailBinding2 != null) {
            AppBarLayout.e layoutParams = fragmentFolioDetailBinding2.snowballHeader.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type com.google.android.material.appbar.AppBarLayout.LayoutParams");
            this.params = layoutParams;
            fragmentFolioDetailBinding2.lastUpdatedView.measure(0, 0);
            final int measuredHeight = fragmentFolioDetailBinding2.lastUpdatedView.getMeasuredHeight();
            setScrollableLayoutManager(new ScrollableLayoutManager(getContext()));
            fragmentFolioDetailBinding2.transactionRecycler.setLayoutManager(getScrollableLayoutManager());
            fragmentFolioDetailBinding2.transactionRecycler.setAdapter(getAdapter());
            fragmentFolioDetailBinding2.transactionRecycler.addItemDecoration(new m(getAdapter()));
            fragmentFolioDetailBinding2.transactionRecycler.addOnScrollListener(new RecyclerView.v() { // from class: com.disney.wdpro.eservices_ui.folio.detail.FolioDetailFragment$onCreateView$1$1
                public void onScrolled(RecyclerView recyclerView, int dx, int dy) {
                    Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                    super.onScrolled(recyclerView, dx, dy);
                    View childAt = recyclerView.getChildAt(0);
                    if (childAt == null || recyclerView.getChildAdapterPosition(childAt) != 0) {
                        return;
                    }
                    ViewGroup.LayoutParams layoutParams2 = fragmentFolioDetailBinding2.lastUpdatedView.getLayoutParams();
                    int top = measuredHeight + childAt.getTop();
                    layoutParams2.height = top > 0 ? top : 0;
                    fragmentFolioDetailBinding2.lastUpdatedView.setLayoutParams(layoutParams2);
                }
            });
        }
        return root;
    }

    public void onDestroy() {
        super/*androidx.fragment.app.Fragment*/.onDestroy();
        ((FolioDetailsViewModel) getViewModel()).cleanDetailsData();
    }

    public void onDestroyView() {
        VistaRadialLoader vistaRadialLoader;
        FragmentFolioDetailBinding fragmentFolioDetailBinding = get_binding();
        if (fragmentFolioDetailBinding != null && (vistaRadialLoader = fragmentFolioDetailBinding.folioDetailLoader) != null) {
            vistaRadialLoader.stop();
        }
        super/*com.disney.wdpro.commons.f*/.onDestroyView();
        this._binding = null;
    }

    public void onDismiss() {
        ((FolioDetailsViewModel) getViewModel()).onDismiss();
    }

    public void onPause() {
        super/*com.disney.wdpro.commons.f*/.onPause();
        ((FolioDetailsViewModel) getViewModel()).stopNetworkMonitoring();
    }

    @Override // com.disney.wdpro.eservices_ui.folio.detail.listener.DisclaimerListener
    public void onPhoneNumberClicked(@NotNull String phoneNumber) {
        Intrinsics.checkNotNullParameter(phoneNumber, "phoneNumber");
        ((FolioDetailsViewModel) getViewModel()).onPhoneNumberClicked(phoneNumber);
    }

    public void onResume() {
        super/*com.disney.wdpro.commons.f*/.onResume();
        ((FolioDetailsViewModel) getViewModel()).startNetworkMonitoring();
        if (this.goesToBackground) {
            ((FolioDetailsViewModel) getViewModel()).cleanDetailsData();
            getAdapter().onPause();
        }
        if (!this.updateCheckoutClicked && getContext() != null) {
            ((FolioDetailsViewModel) getViewModel()).loadData(this.reservationNumber);
        }
        this.goesToBackground = true;
        this.updateCheckoutClicked = false;
    }

    public void onUpdateCheckoutClicked() {
        this.goesToBackground = false;
        this.updateCheckoutClicked = true;
        showLoadingMessage();
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        SnowballHeader snowballHeader;
        Intrinsics.checkNotNullParameter(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        FragmentFolioDetailBinding fragmentFolioDetailBinding = get_binding();
        if (fragmentFolioDetailBinding != null) {
            fragmentFolioDetailBinding.folioDetailLoader.i(new g((String) null, new i(GlueTextUtilKt.asEServicesGlueText(getString(R.string.resort_loading_message)), (String) null, (Integer) null, 6, (DefaultConstructorMarker) null), h.LARGE, f.STACKED, d.LOTTIE, (Function0) null, (Function0) null, 97, (DefaultConstructorMarker) null), new com.disney.wdpro.support.radial_spinner.a("ResortFolioDetailsScreen", FolioDetailFragment.class.getName(), t.c.ESERVICES, t.b.FULL, MapsKt.emptyMap()));
            if (fragmentFolioDetailBinding.loadingView.getVisibility() == 0) {
                fragmentFolioDetailBinding.folioDetailLoader.u();
            }
        }
        FragmentFolioDetailBinding fragmentFolioDetailBinding2 = get_binding();
        if (fragmentFolioDetailBinding2 == null || (snowballHeader = fragmentFolioDetailBinding2.snowballHeader) == null) {
            return;
        }
        snowballHeader.setHeaderTitle(GlueTextUtilKt.asEServicesGlueText(getString(R.string.folio_fragment_title)));
        snowballHeader.setTitleContentDescription(GlueTextUtilKt.asEServicesGlueText(getString(R.string.folio_fragment_title)));
        snowballHeader.setImportantForAccessibility(1);
        snowballHeader.sendAccessibilityEvent(8);
        snowballHeader.sendAccessibilityEvent(32768);
        r0.n0(snowballHeader, new EservicesAccessibilityDelegate(this));
    }

    public void setAdapter(@NotNull FolioAdapter folioAdapter) {
        Intrinsics.checkNotNullParameter(folioAdapter, "<set-?>");
        this.adapter = folioAdapter;
    }

    public void setDisclaimerListener(@NotNull DisclaimerListener disclaimerListener) {
        Intrinsics.checkNotNullParameter(disclaimerListener, "<set-?>");
        this.disclaimerListener = disclaimerListener;
    }

    public void setFolioAccessibilityUtils(@NotNull FolioAccessibilityUtils folioAccessibilityUtils) {
        Intrinsics.checkNotNullParameter(folioAccessibilityUtils, "<set-?>");
        this.folioAccessibilityUtils = folioAccessibilityUtils;
    }

    public void setRecyclerViewAsImportantForAccessibility(boolean isImportant) {
        RecyclerView recyclerView;
        FragmentFolioDetailBinding fragmentFolioDetailBinding = get_binding();
        if (fragmentFolioDetailBinding == null || (recyclerView = fragmentFolioDetailBinding.transactionRecycler) == null) {
            return;
        }
        recyclerView.setImportantForAccessibility(isImportant ? 1 : 2);
    }

    public void setScrollableLayoutManager(@NotNull ScrollableLayoutManager scrollableLayoutManager) {
        Intrinsics.checkNotNullParameter(scrollableLayoutManager, "<set-?>");
        this.scrollableLayoutManager = scrollableLayoutManager;
    }

    @NotNull
    /* JADX INFO: renamed from: getOrCreateViewModel, reason: merged with bridge method [inline-methods] */
    public FolioDetailsViewModel m39getOrCreateViewModel(@NotNull u1.c factory) {
        Intrinsics.checkNotNullParameter(factory, "factory");
        return (FolioDetailsViewModel) v1.f(requireActivity(), factory).a(FolioDetailsViewModel.class);
    }
}
