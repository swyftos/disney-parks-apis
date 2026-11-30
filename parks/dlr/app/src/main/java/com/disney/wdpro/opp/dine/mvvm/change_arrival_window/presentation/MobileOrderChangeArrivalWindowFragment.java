package com.disney.wdpro.opp.dine.mvvm.change_arrival_window.presentation;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.lifecycle.m0;
import androidx.lifecycle.v1;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.fnb.commons.k;
import com.disney.wdpro.fnb.commons.util.ViewModelExtKt;
import com.disney.wdpro.fnb.commons.util.t;
import com.disney.wdpro.fnb.commons.views.ViewExtKt;
import com.disney.wdpro.opp.dine.common.OppActionsActivity;
import com.disney.wdpro.opp.dine.data.services.order.model.OppOrder;
import com.disney.wdpro.opp.dine.databinding.OppDineArrivalWindowsFragmentBinding;
import com.disney.wdpro.opp.dine.mvvm.change_arrival_window.di.MobileOrderChangeArrivalWindowSubcomponent;
import com.disney.wdpro.opp.dine.mvvm.core.fragment.MobileOrderBaseFragment;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.restaurant.domain.model.MobileOrderArrivalWindowTimeBrickModel;
import com.disney.wdpro.opp.dine.mvvm.restaurant.presentation.adapter.MobileOrderArrivalWindowsViewAdapter;
import com.disney.wdpro.opp.dine.mvvm.wasabi.analytics.WasabiAnalyticsHelper;
import com.disney.wdpro.opp.dine.ui.adapter.time_slots.ArrivalWindowTimeBrickViewHolder;
import com.disney.wdpro.opp.dine.ui.adapter.time_slots.ArrivalWindowTimeSlotItemDecoration;
import com.disney.wdpro.opp.dine.ui.model.SpecialEventHourRecyclerModel;
import com.disney.wdpro.support.bottombar.b0;
import com.disney.wdpro.support.dialog.ErrorBannerFragment;
import com.google.common.base.s;
import java.util.List;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000Æ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u008c\u00012\u00020\u00012\u00020\u00022\u00020\u0003:\u0004\u008d\u0001\u008c\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\r\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001e\u0010\u0005J\u001f\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\u001a2\u0006\u0010 \u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u001e\u0010!J\u001d\u0010%\u001a\u00020\b2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\"H\u0002¢\u0006\u0004\b%\u0010&J\u0019\u0010(\u001a\u00020\b2\b\u0010'\u001a\u0004\u0018\u00010#H\u0002¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\bH\u0002¢\u0006\u0004\b*\u0010\u0005J\u000f\u0010+\u001a\u00020\bH\u0002¢\u0006\u0004\b+\u0010\u0005J\u000f\u0010,\u001a\u00020\bH\u0002¢\u0006\u0004\b,\u0010\u0005J\u0017\u0010.\u001a\u00020\b2\u0006\u0010-\u001a\u00020\u000fH\u0002¢\u0006\u0004\b.\u0010\u0012J\u001f\u0010/\u001a\u00020\b2\u0006\u0010-\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b/\u0010\u0016J\u000f\u00100\u001a\u00020\bH\u0002¢\u0006\u0004\b0\u0010\u0005J\u000f\u00101\u001a\u00020\bH\u0002¢\u0006\u0004\b1\u0010\u0005J\u000f\u00102\u001a\u00020\bH\u0002¢\u0006\u0004\b2\u0010\u0005J\u000f\u00103\u001a\u00020\bH\u0002¢\u0006\u0004\b3\u0010\u0005J\u001f\u00105\u001a\u00020\b2\u0006\u00104\u001a\u00020\u000f2\u0006\u0010-\u001a\u00020\u000fH\u0002¢\u0006\u0004\b5\u0010\u0016J\u001f\u00106\u001a\u00020\b2\u0006\u0010-\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b6\u0010\u0016J\u001f\u00107\u001a\u00020\b2\u0006\u0010-\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b7\u0010\u0016J)\u0010<\u001a\u00020\b2\u0006\u00108\u001a\u00020\u000f2\u0006\u00109\u001a\u00020\u000f2\b\u0010;\u001a\u0004\u0018\u00010:H\u0002¢\u0006\u0004\b<\u0010=J\u0017\u0010@\u001a\u00020\b2\u0006\u0010?\u001a\u00020>H\u0002¢\u0006\u0004\b@\u0010AJ\u000f\u0010B\u001a\u00020\bH\u0002¢\u0006\u0004\bB\u0010\u0005J\u0017\u0010E\u001a\u00020\b2\u0006\u0010D\u001a\u00020CH\u0016¢\u0006\u0004\bE\u0010FJ\u0019\u0010I\u001a\u00020\b2\b\u0010H\u001a\u0004\u0018\u00010GH\u0016¢\u0006\u0004\bI\u0010JJ+\u0010P\u001a\u00020O2\u0006\u0010L\u001a\u00020K2\b\u0010N\u001a\u0004\u0018\u00010M2\b\u0010H\u001a\u0004\u0018\u00010GH\u0016¢\u0006\u0004\bP\u0010QJ!\u0010S\u001a\u00020\b2\u0006\u0010R\u001a\u00020O2\b\u0010H\u001a\u0004\u0018\u00010GH\u0016¢\u0006\u0004\bS\u0010TJ\u0017\u0010V\u001a\u00020\b2\u0006\u0010U\u001a\u00020GH\u0016¢\u0006\u0004\bV\u0010JJ\u0017\u0010X\u001a\u00020\b2\u0006\u0010W\u001a\u00020#H\u0016¢\u0006\u0004\bX\u0010)J\u0017\u0010Y\u001a\u00020\b2\u0006\u0010W\u001a\u00020#H\u0016¢\u0006\u0004\bY\u0010)J\u0015\u0010Z\u001a\b\u0012\u0004\u0012\u00020O0\"H\u0016¢\u0006\u0004\bZ\u0010[R\u0018\u0010\\\u001a\u0004\u0018\u00010O8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010]R\u0018\u0010^\u001a\u0004\u0018\u00010O8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010]R\u0018\u0010`\u001a\u0004\u0018\u00010_8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010aR\u0018\u0010c\u001a\u0004\u0018\u00010b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u0010dR\u0018\u0010f\u001a\u0004\u0018\u00010e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bf\u0010gR\u0018\u0010i\u001a\u0004\u0018\u00010h8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bi\u0010jR\u0018\u0010k\u001a\u0004\u0018\u00010h8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bk\u0010jR\u0018\u0010l\u001a\u0004\u0018\u00010O8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bl\u0010]R\u0018\u0010m\u001a\u0004\u0018\u00010O8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bm\u0010]R\u0018\u0010n\u001a\u0004\u0018\u00010h8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bn\u0010jR\u0018\u0010o\u001a\u0004\u0018\u00010h8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bo\u0010jR\u0018\u0010p\u001a\u0004\u0018\u00010O8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bp\u0010]R\u0018\u0010q\u001a\u0004\u0018\u00010:8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bq\u0010rR\u0018\u0010s\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bs\u0010tR\u0018\u0010v\u001a\u0004\u0018\u00010u8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bv\u0010wR\u0018\u0010'\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010xR\u0018\u0010z\u001a\u0004\u0018\u00010y8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bz\u0010{R,\u0010~\u001a\b\u0012\u0004\u0012\u00020}0|8\u0006@\u0006X\u0087.¢\u0006\u0016\n\u0004\b~\u0010\u007f\u001a\u0006\b\u0080\u0001\u0010\u0081\u0001\"\u0006\b\u0082\u0001\u0010\u0083\u0001R \u0010\u0088\u0001\u001a\u00020}8BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u0084\u0001\u0010\u0085\u0001\u001a\u0006\b\u0086\u0001\u0010\u0087\u0001R\u001a\u0010\u008a\u0001\u001a\u00030\u0089\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u008a\u0001\u0010\u008b\u0001¨\u0006\u008e\u0001"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/change_arrival_window/presentation/MobileOrderChangeArrivalWindowFragment;", "Lcom/disney/wdpro/opp/dine/mvvm/core/fragment/MobileOrderBaseFragment;", "Lcom/disney/wdpro/opp/dine/ui/adapter/time_slots/ArrivalWindowTimeBrickViewHolder$ArrivalWindowViewHolderActions;", "Lcom/disney/wdpro/support/bottombar/b0;", "<init>", "()V", "Lcom/disney/wdpro/opp/dine/mvvm/change_arrival_window/presentation/MobileOrderChangeArrivalWindowViewModel$MobileOrderChangeArrivalWindowState;", "state", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "handleScreenStates", "(Lcom/disney/wdpro/opp/dine/mvvm/change_arrival_window/presentation/MobileOrderChangeArrivalWindowViewModel$MobileOrderChangeArrivalWindowState;)V", "Lcom/disney/wdpro/opp/dine/mvvm/change_arrival_window/presentation/MobileOrderChangeArrivalWindowViewModel$MobileOrderChangeArrivalWindowEvent;", "event", "handleScreenEvents", "(Lcom/disney/wdpro/opp/dine/mvvm/change_arrival_window/presentation/MobileOrderChangeArrivalWindowViewModel$MobileOrderChangeArrivalWindowEvent;)V", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "cta", "setupSpecialEventContinueCtaLayout", "(Ljava/lang/String;)V", "changeArrivalActionAccessibilityEnable", "changeArrivalActionAccessibilityDisable", "setSaveButtonAccessibility", "(Ljava/lang/String;Ljava/lang/String;)V", "Lcom/disney/wdpro/opp/dine/mvvm/change_arrival_window/presentation/MobileOrderChangeArrivalWindowViewModel$MobileOrderChangeArrivalWindowState$Init;", "setUI", "(Lcom/disney/wdpro/opp/dine/mvvm/change_arrival_window/presentation/MobileOrderChangeArrivalWindowViewModel$MobileOrderChangeArrivalWindowState$Init;)V", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "enabled", "enableSaveButton", "(Z)V", "navigateBack", "nowBrickSelected", "arrivalWindowSelected", "(ZLjava/lang/String;)V", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "Lcom/disney/wdpro/opp/dine/mvvm/restaurant/domain/model/MobileOrderArrivalWindowTimeBrickModel;", "arrivalWindowTimeBricks", "displayArrivalWindows", "(Ljava/util/List;)V", "selectedArrivalWindow", "notifyArrivalWindowSelectionChanged", "(Lcom/disney/wdpro/opp/dine/mvvm/restaurant/domain/model/MobileOrderArrivalWindowTimeBrickModel;)V", "displayFetchingLoader", "hideFetchingLoader", "displayArrivalWindowFetchError", "message", "displayErrorBannerUnableToLoadArrivalWindows", "displayMissingAvailableOffersError", "enableScreenNavigationActions", "disableScreenNavigationActions", "displayConfirmingLoader", "hideConfirmingLoader", "title", "displayErrorBannerUnableToChangeTime", "displayWindowUnavailableError", "displayUnableToUpdateVNError", "errorTextId", "buttonTextId", "Landroid/view/View$OnClickListener;", "buttonClickListener", "displayFullScreenErrorView", "(Ljava/lang/String;Ljava/lang/String;Landroid/view/View$OnClickListener;)V", "Lcom/disney/wdpro/opp/dine/ui/model/SpecialEventHourRecyclerModel;", "recyclerModel", "showSpecialEventDisclaimer", "(Lcom/disney/wdpro/opp/dine/ui/model/SpecialEventHourRecyclerModel;)V", "hideSpecialEventDisclaimer", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "outState", "onSaveInstanceState", "arrivalWindowTimeBrickModel", "scrollToItem", "onArrivalWindowSelected", "getInsetTargetViews", "()Ljava/util/List;", "confirmContainer", "Landroid/view/View;", "windowUnavailableContainer", "Lcom/disney/wdpro/opp/dine/mvvm/restaurant/presentation/adapter/MobileOrderArrivalWindowsViewAdapter;", "arrivalWindowsAdapter", "Lcom/disney/wdpro/opp/dine/mvvm/restaurant/presentation/adapter/MobileOrderArrivalWindowsViewAdapter;", "Lcom/disney/wdpro/opp/dine/mvvm/change_arrival_window/presentation/MobileOrderChangeArrivalWindowFragment$Listener;", "listener", "Lcom/disney/wdpro/opp/dine/mvvm/change_arrival_window/presentation/MobileOrderChangeArrivalWindowFragment$Listener;", "Landroid/widget/Button;", "saveButton", "Landroid/widget/Button;", "Landroid/widget/TextView;", "fullScreenErrorButton", "Landroid/widget/TextView;", "fullScreenErrorTextView", "arrivalWindowsDisclaimer", "specialEventDisclaimerContainer", "specialEventDisclaimerHeader", "specialEventDisclaimerSummary", "specialEventCtaContainer", "errorViewRefreshATWBtnListener", "Landroid/view/View$OnClickListener;", WasabiAnalyticsHelper.KEY_ENTRY_POINT, "Ljava/lang/String;", "Lcom/disney/wdpro/opp/dine/data/services/order/model/OppOrder;", "oppOrder", "Lcom/disney/wdpro/opp/dine/data/services/order/model/OppOrder;", "Lcom/disney/wdpro/opp/dine/mvvm/restaurant/domain/model/MobileOrderArrivalWindowTimeBrickModel;", "Lcom/disney/wdpro/opp/dine/mvvm/change_arrival_window/di/MobileOrderChangeArrivalWindowSubcomponent;", "component", "Lcom/disney/wdpro/opp/dine/mvvm/change_arrival_window/di/MobileOrderChangeArrivalWindowSubcomponent;", "Lcom/disney/wdpro/fnb/commons/k;", "Lcom/disney/wdpro/opp/dine/mvvm/change_arrival_window/presentation/MobileOrderChangeArrivalWindowViewModel;", "viewModelFactory", "Lcom/disney/wdpro/fnb/commons/k;", "getViewModelFactory", "()Lcom/disney/wdpro/fnb/commons/k;", "setViewModelFactory", "(Lcom/disney/wdpro/fnb/commons/k;)V", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lcom/disney/wdpro/opp/dine/mvvm/change_arrival_window/presentation/MobileOrderChangeArrivalWindowViewModel;", "viewModel", "Lcom/disney/wdpro/opp/dine/databinding/OppDineArrivalWindowsFragmentBinding;", "binding", "Lcom/disney/wdpro/opp/dine/databinding/OppDineArrivalWindowsFragmentBinding;", "Companion", "Listener", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMobileOrderChangeArrivalWindowFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MobileOrderChangeArrivalWindowFragment.kt\ncom/disney/wdpro/opp/dine/mvvm/change_arrival_window/presentation/MobileOrderChangeArrivalWindowFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 ViewModelExt.kt\ncom/disney/wdpro/fnb/commons/util/ViewModelExtKt\n+ 4 ViewModelExt.kt\ncom/disney/wdpro/fnb/commons/util/ViewModelExtKt$getViewModel$1\n*L\n1#1,517:1\n1#2:518\n65#3,2:519\n50#3:521\n67#3:522\n65#3,2:523\n50#3:525\n67#3:526\n34#3,3:527\n37#3:531\n34#4:530\n*S KotlinDebug\n*F\n+ 1 MobileOrderChangeArrivalWindowFragment.kt\ncom/disney/wdpro/opp/dine/mvvm/change_arrival_window/presentation/MobileOrderChangeArrivalWindowFragment\n*L\n105#1:519,2\n105#1:521\n105#1:522\n106#1:523,2\n106#1:525\n106#1:526\n69#1:527,3\n69#1:531\n69#1:530\n*E\n"})
public final class MobileOrderChangeArrivalWindowFragment extends MobileOrderBaseFragment implements ArrivalWindowTimeBrickViewHolder.ArrivalWindowViewHolderActions, b0 {

    @NotNull
    private static final String ARG_ENTRY_POINT = "arg_entry_point";

    @NotNull
    private static final String ARG_OPP_ORDER = "arg_opp_order";

    @NotNull
    private static final String KEY_OPP_ORDER = "KEY_OPP_ORDER";

    @NotNull
    private static final String KEY_SELECTED_ARRIVAL_WINDOW = "KEY_SELECTED_ARRIVAL_WINDOW";

    @Nullable
    private MobileOrderArrivalWindowsViewAdapter arrivalWindowsAdapter;

    @Nullable
    private View arrivalWindowsDisclaimer;
    private OppDineArrivalWindowsFragmentBinding binding;

    @Nullable
    private MobileOrderChangeArrivalWindowSubcomponent component;

    @Nullable
    private View confirmContainer;

    @Nullable
    private View.OnClickListener errorViewRefreshATWBtnListener;

    @Nullable
    private TextView fullScreenErrorButton;

    @Nullable
    private TextView fullScreenErrorTextView;

    @Nullable
    private Listener listener;

    @Nullable
    private OppOrder oppOrder;

    @Nullable
    private Button saveButton;

    @Nullable
    private MobileOrderArrivalWindowTimeBrickModel selectedArrivalWindow;

    @Nullable
    private View specialEventCtaContainer;

    @Nullable
    private View specialEventDisclaimerContainer;

    @Nullable
    private TextView specialEventDisclaimerHeader;

    @Nullable
    private TextView specialEventDisclaimerSummary;

    @Inject
    public k<MobileOrderChangeArrivalWindowViewModel> viewModelFactory;

    @Nullable
    private View windowUnavailableContainer;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @NotNull
    private static final String BANNER_TAG = MobileOrderChangeArrivalWindowFragment.class.getSimpleName() + "Tag";

    @Nullable
    private String entryPoint = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel = t.a(new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.change_arrival_window.presentation.e
        public final Object invoke() {
            return MobileOrderChangeArrivalWindowFragment.viewModel_delegate$lambda$0(this.a);
        }
    });

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0005J\u0018\u0010\u000f\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/change_arrival_window/presentation/MobileOrderChangeArrivalWindowFragment$Companion;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "()V", "ARG_OPP_ORDER", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, MobileOrderChangeArrivalWindowFragment.KEY_SELECTED_ARRIVAL_WINDOW, MobileOrderChangeArrivalWindowFragment.KEY_OPP_ORDER, "ARG_ENTRY_POINT", "BANNER_TAG", "createFragmentNavigationEntry", "Lcom/disney/wdpro/aligator/FragmentNavigationEntry;", "oppOrder", "Lcom/disney/wdpro/opp/dine/data/services/order/model/OppOrder;", WasabiAnalyticsHelper.KEY_ENTRY_POINT, "newInstance", "Lcom/disney/wdpro/opp/dine/mvvm/change_arrival_window/presentation/MobileOrderChangeArrivalWindowFragment;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final MobileOrderChangeArrivalWindowFragment newInstance(OppOrder oppOrder, String entryPoint) {
            Bundle bundle = new Bundle();
            bundle.putSerializable(MobileOrderChangeArrivalWindowFragment.ARG_OPP_ORDER, oppOrder);
            bundle.putString(MobileOrderChangeArrivalWindowFragment.ARG_ENTRY_POINT, entryPoint);
            MobileOrderChangeArrivalWindowFragment mobileOrderChangeArrivalWindowFragment = new MobileOrderChangeArrivalWindowFragment();
            mobileOrderChangeArrivalWindowFragment.setArguments(bundle);
            return mobileOrderChangeArrivalWindowFragment;
        }

        @NotNull
        public final FragmentNavigationEntry createFragmentNavigationEntry(@NotNull OppOrder oppOrder, @NotNull String entryPoint) {
            Intrinsics.checkNotNullParameter(oppOrder, "oppOrder");
            Intrinsics.checkNotNullParameter(entryPoint, WasabiAnalyticsHelper.KEY_ENTRY_POINT);
            FragmentNavigationEntry fragmentNavigationEntryK = new FragmentNavigationEntry.b(newInstance(oppOrder, entryPoint)).withAnimations(new com.disney.wdpro.support.anim.e()).k();
            Intrinsics.checkNotNullExpressionValue(fragmentNavigationEntryK, "build(...)");
            return fragmentNavigationEntryK;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0006\u001a\u00020\u0007H&J\u001a\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH&R\u0014\u0010\u0002\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\fÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/change_arrival_window/presentation/MobileOrderChangeArrivalWindowFragment$Listener;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "mobileOrderChangeArrivalWindowSubComponent", "Lcom/disney/wdpro/opp/dine/mvvm/change_arrival_window/di/MobileOrderChangeArrivalWindowSubcomponent;", "getMobileOrderChangeArrivalWindowSubComponent", "()Lcom/disney/wdpro/opp/dine/mvvm/change_arrival_window/di/MobileOrderChangeArrivalWindowSubcomponent;", "navigateOneStepBack", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "nowBrickSelected", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "arrivalWindowSelected", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface Listener {
        @Nullable
        MobileOrderChangeArrivalWindowSubcomponent getMobileOrderChangeArrivalWindowSubComponent();

        void navigateOneStepBack();

        void navigateOneStepBack(boolean nowBrickSelected, @Nullable String arrivalWindowSelected);
    }

    private final void disableScreenNavigationActions() {
        OppActionsActivity oppActions = getOppActions();
        if (oppActions != null) {
            oppActions.disableHeader();
        }
    }

    private final void displayArrivalWindowFetchError() {
        OppDineArrivalWindowsFragmentBinding oppDineArrivalWindowsFragmentBinding = this.binding;
        OppDineArrivalWindowsFragmentBinding oppDineArrivalWindowsFragmentBinding2 = null;
        if (oppDineArrivalWindowsFragmentBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            oppDineArrivalWindowsFragmentBinding = null;
        }
        ViewExtKt.i(oppDineArrivalWindowsFragmentBinding.loadingView);
        OppDineArrivalWindowsFragmentBinding oppDineArrivalWindowsFragmentBinding3 = this.binding;
        if (oppDineArrivalWindowsFragmentBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            oppDineArrivalWindowsFragmentBinding3 = null;
        }
        ViewExtKt.i(oppDineArrivalWindowsFragmentBinding3.timeSlotsRecyclerView);
        OppDineArrivalWindowsFragmentBinding oppDineArrivalWindowsFragmentBinding4 = this.binding;
        if (oppDineArrivalWindowsFragmentBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            oppDineArrivalWindowsFragmentBinding2 = oppDineArrivalWindowsFragmentBinding4;
        }
        ViewExtKt.j(oppDineArrivalWindowsFragmentBinding2.noArrivalWindowsAlertContainer);
    }

    private final void displayArrivalWindows(List<MobileOrderArrivalWindowTimeBrickModel> arrivalWindowTimeBricks) {
        MobileOrderArrivalWindowsViewAdapter mobileOrderArrivalWindowsViewAdapter = this.arrivalWindowsAdapter;
        if (mobileOrderArrivalWindowsViewAdapter != null) {
            mobileOrderArrivalWindowsViewAdapter.setArrivalTimeWindows(arrivalWindowTimeBricks);
        }
        OppDineArrivalWindowsFragmentBinding oppDineArrivalWindowsFragmentBinding = this.binding;
        if (oppDineArrivalWindowsFragmentBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            oppDineArrivalWindowsFragmentBinding = null;
        }
        ViewExtKt.j(oppDineArrivalWindowsFragmentBinding.timeSlotsRecyclerView);
    }

    private final void displayConfirmingLoader() {
        View view = this.confirmContainer;
        if (view != null) {
            ViewExtKt.j(view);
        }
    }

    private final void displayErrorBannerUnableToChangeTime(String title, String message) {
        OppActionsActivity oppActions = getOppActions();
        if (oppActions != null) {
            oppActions.showErrorBanner(title, message, BANNER_TAG, com.disney.wdpro.support.dialog.c.c.VALIDATION_ALERT, false, new ErrorBannerFragment.d() { // from class: com.disney.wdpro.opp.dine.mvvm.change_arrival_window.presentation.MobileOrderChangeArrivalWindowFragment.displayErrorBannerUnableToChangeTime.1
                public void onErrorBannerDismiss(String tag) {
                    Intrinsics.checkNotNullParameter(tag, "tag");
                    MobileOrderChangeArrivalWindowFragment.this.enableSaveButton(true);
                }

                public void onErrorBannerRetry(String tag) {
                    Intrinsics.checkNotNullParameter(tag, "tag");
                }
            });
        }
    }

    private final void displayErrorBannerUnableToLoadArrivalWindows(String message) {
        OppActionsActivity oppActions = getOppActions();
        if (oppActions != null) {
            oppActions.showErrorBanner(message, (String) null, BANNER_TAG, com.disney.wdpro.support.dialog.c.c.SERVICE_ERROR, true, new ErrorBannerFragment.d() { // from class: com.disney.wdpro.opp.dine.mvvm.change_arrival_window.presentation.MobileOrderChangeArrivalWindowFragment.displayErrorBannerUnableToLoadArrivalWindows.1
                public void onErrorBannerDismiss(String s) {
                    Intrinsics.checkNotNullParameter(s, "s");
                }

                public void onErrorBannerRetry(String s) {
                    Intrinsics.checkNotNullParameter(s, "s");
                    MobileOrderChangeArrivalWindowFragment.this.getViewModel().refreshArrivalWindows();
                }
            });
        }
    }

    private final void displayFetchingLoader() {
        OppDineArrivalWindowsFragmentBinding oppDineArrivalWindowsFragmentBinding = this.binding;
        OppDineArrivalWindowsFragmentBinding oppDineArrivalWindowsFragmentBinding2 = null;
        if (oppDineArrivalWindowsFragmentBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            oppDineArrivalWindowsFragmentBinding = null;
        }
        ViewExtKt.j(oppDineArrivalWindowsFragmentBinding.loadingView);
        OppDineArrivalWindowsFragmentBinding oppDineArrivalWindowsFragmentBinding3 = this.binding;
        if (oppDineArrivalWindowsFragmentBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            oppDineArrivalWindowsFragmentBinding3 = null;
        }
        ViewExtKt.i(oppDineArrivalWindowsFragmentBinding3.timeSlotsRecyclerView);
        OppDineArrivalWindowsFragmentBinding oppDineArrivalWindowsFragmentBinding4 = this.binding;
        if (oppDineArrivalWindowsFragmentBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            oppDineArrivalWindowsFragmentBinding2 = oppDineArrivalWindowsFragmentBinding4;
        }
        ViewExtKt.i(oppDineArrivalWindowsFragmentBinding2.noArrivalWindowsAlertContainer);
    }

    private final void displayFullScreenErrorView(String errorTextId, String buttonTextId, View.OnClickListener buttonClickListener) {
        Button button = this.saveButton;
        if (button != null) {
            button.setEnabled(false);
        }
        TextView textView = this.fullScreenErrorTextView;
        if (textView != null) {
            textView.setText(errorTextId);
        }
        TextView textView2 = this.fullScreenErrorButton;
        if (textView2 != null) {
            textView2.setText(buttonTextId);
        }
        TextView textView3 = this.fullScreenErrorButton;
        if (textView3 != null) {
            textView3.setOnClickListener(buttonClickListener);
        }
        View view = this.windowUnavailableContainer;
        if (view != null) {
            ViewExtKt.j(view);
        }
    }

    private final void displayMissingAvailableOffersError(String message, String cta) {
        displayFullScreenErrorView(message, cta, new View.OnClickListener() { // from class: com.disney.wdpro.opp.dine.mvvm.change_arrival_window.presentation.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MobileOrderChangeArrivalWindowFragment.displayMissingAvailableOffersError$lambda$0(this.a, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void displayMissingAvailableOffersError$lambda$0(MobileOrderChangeArrivalWindowFragment mobileOrderChangeArrivalWindowFragment, View view) {
        mobileOrderChangeArrivalWindowFragment.getViewModel().onViewOrderDetailsClicked();
    }

    private final void displayUnableToUpdateVNError(String message, String cta) {
        displayFullScreenErrorView(message, cta, this.errorViewRefreshATWBtnListener);
    }

    private final void displayWindowUnavailableError(String message, String cta) {
        displayFullScreenErrorView(message, cta, this.errorViewRefreshATWBtnListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void enableSaveButton(boolean enabled) {
        Button button = this.saveButton;
        if (button != null) {
            button.setEnabled(enabled);
        }
    }

    private final void enableScreenNavigationActions() {
        OppActionsActivity oppActions = getOppActions();
        if (oppActions != null) {
            oppActions.enableHeader();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MobileOrderChangeArrivalWindowViewModel getViewModel() {
        return (MobileOrderChangeArrivalWindowViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleScreenEvents(MobileOrderChangeArrivalWindowViewModel.MobileOrderChangeArrivalWindowEvent event) {
        if (event instanceof MobileOrderChangeArrivalWindowViewModel.MobileOrderChangeArrivalWindowEvent.ConfirmingLoader) {
            if (((MobileOrderChangeArrivalWindowViewModel.MobileOrderChangeArrivalWindowEvent.ConfirmingLoader) event).getShow()) {
                displayConfirmingLoader();
                return;
            } else {
                hideConfirmingLoader();
                return;
            }
        }
        if (event instanceof MobileOrderChangeArrivalWindowViewModel.MobileOrderChangeArrivalWindowEvent.FetchingLoader) {
            if (((MobileOrderChangeArrivalWindowViewModel.MobileOrderChangeArrivalWindowEvent.FetchingLoader) event).getShow()) {
                displayFetchingLoader();
                return;
            } else {
                hideFetchingLoader();
                return;
            }
        }
        if (event instanceof MobileOrderChangeArrivalWindowViewModel.MobileOrderChangeArrivalWindowEvent.NavigateBack) {
            MobileOrderChangeArrivalWindowViewModel.MobileOrderChangeArrivalWindowEvent.NavigateBack navigateBack = (MobileOrderChangeArrivalWindowViewModel.MobileOrderChangeArrivalWindowEvent.NavigateBack) event;
            if (navigateBack.getNowBrickSelected() == null || navigateBack.getArrivalWindowSelected() == null) {
                navigateBack();
                return;
            } else {
                navigateBack(navigateBack.getNowBrickSelected().booleanValue(), navigateBack.getArrivalWindowSelected());
                return;
            }
        }
        if (event instanceof MobileOrderChangeArrivalWindowViewModel.MobileOrderChangeArrivalWindowEvent.NotifyArrivalWindowSelectionChanged) {
            notifyArrivalWindowSelectionChanged(((MobileOrderChangeArrivalWindowViewModel.MobileOrderChangeArrivalWindowEvent.NotifyArrivalWindowSelectionChanged) event).getSelectedArrivalWindow());
            return;
        }
        if (event instanceof MobileOrderChangeArrivalWindowViewModel.MobileOrderChangeArrivalWindowEvent.UnableToLoadArrivalWindows) {
            displayArrivalWindowFetchError();
            displayErrorBannerUnableToLoadArrivalWindows(((MobileOrderChangeArrivalWindowViewModel.MobileOrderChangeArrivalWindowEvent.UnableToLoadArrivalWindows) event).getMessage());
            return;
        }
        if (event instanceof MobileOrderChangeArrivalWindowViewModel.MobileOrderChangeArrivalWindowEvent.EnableScreenNavigationActions) {
            if (((MobileOrderChangeArrivalWindowViewModel.MobileOrderChangeArrivalWindowEvent.EnableScreenNavigationActions) event).getEnabled()) {
                enableScreenNavigationActions();
                return;
            } else {
                disableScreenNavigationActions();
                return;
            }
        }
        if (event instanceof MobileOrderChangeArrivalWindowViewModel.MobileOrderChangeArrivalWindowEvent.EnableSaveButton) {
            enableSaveButton(((MobileOrderChangeArrivalWindowViewModel.MobileOrderChangeArrivalWindowEvent.EnableSaveButton) event).getEnabled());
            return;
        }
        if (!(event instanceof MobileOrderChangeArrivalWindowViewModel.MobileOrderChangeArrivalWindowEvent.ShowEventDisclaimer)) {
            if (event instanceof MobileOrderChangeArrivalWindowViewModel.MobileOrderChangeArrivalWindowEvent.ErrorBannerUnableToChangeTime) {
                MobileOrderChangeArrivalWindowViewModel.MobileOrderChangeArrivalWindowEvent.ErrorBannerUnableToChangeTime errorBannerUnableToChangeTime = (MobileOrderChangeArrivalWindowViewModel.MobileOrderChangeArrivalWindowEvent.ErrorBannerUnableToChangeTime) event;
                displayErrorBannerUnableToChangeTime(errorBannerUnableToChangeTime.getTitle(), errorBannerUnableToChangeTime.getMessage());
                return;
            }
            return;
        }
        SpecialEventHourRecyclerModel model = ((MobileOrderChangeArrivalWindowViewModel.MobileOrderChangeArrivalWindowEvent.ShowEventDisclaimer) event).getModel();
        if (model != null) {
            showSpecialEventDisclaimer(model);
        } else {
            hideSpecialEventDisclaimer();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleScreenStates(MobileOrderChangeArrivalWindowViewModel.MobileOrderChangeArrivalWindowState state) {
        if (state instanceof MobileOrderChangeArrivalWindowViewModel.MobileOrderChangeArrivalWindowState.Init) {
            setUI((MobileOrderChangeArrivalWindowViewModel.MobileOrderChangeArrivalWindowState.Init) state);
            return;
        }
        if (state instanceof MobileOrderChangeArrivalWindowViewModel.MobileOrderChangeArrivalWindowState.ShowArrivalWindowTimeBricks) {
            displayArrivalWindows(((MobileOrderChangeArrivalWindowViewModel.MobileOrderChangeArrivalWindowState.ShowArrivalWindowTimeBricks) state).getBricks());
            return;
        }
        if (state instanceof MobileOrderChangeArrivalWindowViewModel.MobileOrderChangeArrivalWindowState.ErrorShowArrivalWindowTimeBricks) {
            MobileOrderChangeArrivalWindowViewModel.MobileOrderChangeArrivalWindowState.ErrorShowArrivalWindowTimeBricks errorShowArrivalWindowTimeBricks = (MobileOrderChangeArrivalWindowViewModel.MobileOrderChangeArrivalWindowState.ErrorShowArrivalWindowTimeBricks) state;
            displayMissingAvailableOffersError(errorShowArrivalWindowTimeBricks.getMessage(), errorShowArrivalWindowTimeBricks.getCta());
        } else if (state instanceof MobileOrderChangeArrivalWindowViewModel.MobileOrderChangeArrivalWindowState.ErrorArrivalWindowUnavailable) {
            MobileOrderChangeArrivalWindowViewModel.MobileOrderChangeArrivalWindowState.ErrorArrivalWindowUnavailable errorArrivalWindowUnavailable = (MobileOrderChangeArrivalWindowViewModel.MobileOrderChangeArrivalWindowState.ErrorArrivalWindowUnavailable) state;
            displayWindowUnavailableError(errorArrivalWindowUnavailable.getMessage(), errorArrivalWindowUnavailable.getCta());
        } else if (state instanceof MobileOrderChangeArrivalWindowViewModel.MobileOrderChangeArrivalWindowState.ErrorEnableToUpdateVN) {
            MobileOrderChangeArrivalWindowViewModel.MobileOrderChangeArrivalWindowState.ErrorEnableToUpdateVN errorEnableToUpdateVN = (MobileOrderChangeArrivalWindowViewModel.MobileOrderChangeArrivalWindowState.ErrorEnableToUpdateVN) state;
            displayUnableToUpdateVNError(errorEnableToUpdateVN.getMessage(), errorEnableToUpdateVN.getCta());
        }
    }

    private final void hideConfirmingLoader() {
        View view = this.confirmContainer;
        if (view != null) {
            ViewExtKt.i(view);
        }
    }

    private final void hideFetchingLoader() {
        OppDineArrivalWindowsFragmentBinding oppDineArrivalWindowsFragmentBinding = this.binding;
        if (oppDineArrivalWindowsFragmentBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            oppDineArrivalWindowsFragmentBinding = null;
        }
        ViewExtKt.i(oppDineArrivalWindowsFragmentBinding.loadingView);
    }

    private final void hideSpecialEventDisclaimer() {
        View view = this.specialEventDisclaimerContainer;
        if (view != null) {
            ViewExtKt.i(view);
        }
        View view2 = this.specialEventCtaContainer;
        if (view2 != null) {
            ViewExtKt.j(view2);
        }
        Button button = this.saveButton;
        if (button != null) {
            ViewExtKt.j(button);
        }
        View view3 = this.arrivalWindowsDisclaimer;
        if (view3 != null) {
            ViewExtKt.j(view3);
        }
    }

    private final void navigateBack() {
        Listener listener = this.listener;
        if (listener != null) {
            listener.navigateOneStepBack();
        }
    }

    private final void notifyArrivalWindowSelectionChanged(MobileOrderArrivalWindowTimeBrickModel selectedArrivalWindow) {
        MobileOrderArrivalWindowsViewAdapter mobileOrderArrivalWindowsViewAdapter;
        if (selectedArrivalWindow == null || (mobileOrderArrivalWindowsViewAdapter = this.arrivalWindowsAdapter) == null) {
            return;
        }
        mobileOrderArrivalWindowsViewAdapter.setSelectedArrivalWindow(selectedArrivalWindow);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$1(MobileOrderChangeArrivalWindowFragment mobileOrderChangeArrivalWindowFragment, View view) {
        View view2 = mobileOrderChangeArrivalWindowFragment.windowUnavailableContainer;
        if (view2 != null) {
            ViewExtKt.i(view2);
        }
        mobileOrderChangeArrivalWindowFragment.getViewModel().refreshArrivalWindows();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$2(MobileOrderChangeArrivalWindowFragment mobileOrderChangeArrivalWindowFragment, View view) {
        mobileOrderChangeArrivalWindowFragment.getViewModel().onSaveButtonClicked();
    }

    private final void setSaveButtonAccessibility(String changeArrivalActionAccessibilityEnable, String changeArrivalActionAccessibilityDisable) {
        com.disney.wdpro.support.accessibility.d dVar = new com.disney.wdpro.support.accessibility.d(getContext());
        Button button = this.saveButton;
        if (button == null || !button.isEnabled()) {
            changeArrivalActionAccessibilityEnable = changeArrivalActionAccessibilityDisable;
        }
        dVar.f(changeArrivalActionAccessibilityEnable);
        Button button2 = this.saveButton;
        if (button2 != null) {
            button2.setContentDescription(dVar.p());
        }
    }

    private final void setUI(MobileOrderChangeArrivalWindowViewModel.MobileOrderChangeArrivalWindowState.Init state) {
        OppDineArrivalWindowsFragmentBinding oppDineArrivalWindowsFragmentBinding = this.binding;
        OppDineArrivalWindowsFragmentBinding oppDineArrivalWindowsFragmentBinding2 = null;
        if (oppDineArrivalWindowsFragmentBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            oppDineArrivalWindowsFragmentBinding = null;
        }
        ViewExtKt.j(oppDineArrivalWindowsFragmentBinding.timeSlotsRecyclerView);
        OppDineArrivalWindowsFragmentBinding oppDineArrivalWindowsFragmentBinding3 = this.binding;
        if (oppDineArrivalWindowsFragmentBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            oppDineArrivalWindowsFragmentBinding3 = null;
        }
        ViewExtKt.i(oppDineArrivalWindowsFragmentBinding3.loadingView);
        OppDineArrivalWindowsFragmentBinding oppDineArrivalWindowsFragmentBinding4 = this.binding;
        if (oppDineArrivalWindowsFragmentBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            oppDineArrivalWindowsFragmentBinding2 = oppDineArrivalWindowsFragmentBinding4;
        }
        ViewExtKt.i(oppDineArrivalWindowsFragmentBinding2.noArrivalWindowsAlertContainer);
        View view = this.windowUnavailableContainer;
        if (view != null) {
            ViewExtKt.i(view);
        }
        OppActionsActivity oppActions = getOppActions();
        if (oppActions != null) {
            oppActions.setHeaderTitle(state.getHeader());
        }
        setupSpecialEventContinueCtaLayout(state.getChangeActionHandlerAccessibilityEnable());
        setSaveButtonAccessibility(state.getChangeActionHandlerAccessibilityEnable(), state.getChangeActionHandlerAccessibilityDisable());
    }

    private final void setupSpecialEventContinueCtaLayout(String cta) {
        OppDineArrivalWindowsFragmentBinding oppDineArrivalWindowsFragmentBinding = this.binding;
        if (oppDineArrivalWindowsFragmentBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            oppDineArrivalWindowsFragmentBinding = null;
        }
        Button button = oppDineArrivalWindowsFragmentBinding.specialEventHourCtaContainer.specialEventContinueCta;
        Intrinsics.checkNotNullExpressionValue(button, "specialEventContinueCta");
        button.setText(cta);
        button.setContentDescription(cta);
        button.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.opp.dine.mvvm.change_arrival_window.presentation.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MobileOrderChangeArrivalWindowFragment.setupSpecialEventContinueCtaLayout$lambda$0(this.a, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupSpecialEventContinueCtaLayout$lambda$0(MobileOrderChangeArrivalWindowFragment mobileOrderChangeArrivalWindowFragment, View view) {
        mobileOrderChangeArrivalWindowFragment.getViewModel().onSpecialHourEventContinueCtaClick();
    }

    private final void showSpecialEventDisclaimer(SpecialEventHourRecyclerModel recyclerModel) {
        TextView textView = this.specialEventDisclaimerHeader;
        if (textView != null) {
            textView.setText(recyclerModel.getCopyHeader());
        }
        TextView textView2 = this.specialEventDisclaimerSummary;
        if (textView2 != null) {
            textView2.setText(recyclerModel.getCopySummary());
        }
        Button button = this.saveButton;
        if (button != null) {
            ViewExtKt.i(button);
        }
        View view = this.arrivalWindowsDisclaimer;
        if (view != null) {
            ViewExtKt.i(view);
        }
        View view2 = this.specialEventCtaContainer;
        if (view2 != null) {
            ViewExtKt.j(view2);
        }
        View view3 = this.specialEventDisclaimerContainer;
        if (view3 != null) {
            ViewExtKt.j(view3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MobileOrderChangeArrivalWindowViewModel viewModel_delegate$lambda$0(MobileOrderChangeArrivalWindowFragment mobileOrderChangeArrivalWindowFragment) {
        return (MobileOrderChangeArrivalWindowViewModel) v1.d(mobileOrderChangeArrivalWindowFragment, mobileOrderChangeArrivalWindowFragment.getViewModelFactory()).a(MobileOrderChangeArrivalWindowViewModel.class);
    }

    @NotNull
    public /* bridge */ /* synthetic */ List getInsetMarginViews() {
        return super.getInsetMarginViews();
    }

    @NotNull
    public List<View> getInsetTargetViews() {
        OppDineArrivalWindowsFragmentBinding oppDineArrivalWindowsFragmentBinding = this.binding;
        if (oppDineArrivalWindowsFragmentBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            oppDineArrivalWindowsFragmentBinding = null;
        }
        return CollectionsKt.listOf(oppDineArrivalWindowsFragmentBinding.arrivalWindowResultsContainer);
    }

    @NotNull
    public final k<MobileOrderChangeArrivalWindowViewModel> getViewModelFactory() {
        k<MobileOrderChangeArrivalWindowViewModel> kVar = this.viewModelFactory;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    public void onArrivalWindowSelected(@NotNull MobileOrderArrivalWindowTimeBrickModel arrivalWindowTimeBrickModel) {
        Intrinsics.checkNotNullParameter(arrivalWindowTimeBrickModel, "arrivalWindowTimeBrickModel");
        getViewModel().onArrivalWindowSelected(arrivalWindowTimeBrickModel);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.opp.dine.mvvm.core.fragment.MobileOrderBaseFragment
    public void onAttach(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        s.F(context instanceof Listener, "activity must implement " + Listener.class.getName(), new Object[0]);
        this.listener = (Listener) context;
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Listener listener = this.listener;
        MobileOrderChangeArrivalWindowSubcomponent mobileOrderChangeArrivalWindowSubComponent = listener != null ? listener.getMobileOrderChangeArrivalWindowSubComponent() : null;
        this.component = mobileOrderChangeArrivalWindowSubComponent;
        if (mobileOrderChangeArrivalWindowSubComponent != null) {
            mobileOrderChangeArrivalWindowSubComponent.inject(this);
        }
        this.arrivalWindowsAdapter = new MobileOrderArrivalWindowsViewAdapter(this);
        Bundle arguments = getArguments();
        if (arguments == null || !arguments.containsKey(ARG_OPP_ORDER)) {
            throw new IllegalArgumentException("Opp Order must be provided. Use #createFragmentNavigationEntry(OppOrder)");
        }
    }

    @NotNull
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        OppDineArrivalWindowsFragmentBinding oppDineArrivalWindowsFragmentBindingInflate = OppDineArrivalWindowsFragmentBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(oppDineArrivalWindowsFragmentBindingInflate, "inflate(...)");
        this.binding = oppDineArrivalWindowsFragmentBindingInflate;
        if (oppDineArrivalWindowsFragmentBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            oppDineArrivalWindowsFragmentBindingInflate = null;
        }
        FrameLayout root = oppDineArrivalWindowsFragmentBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    public void onSaveInstanceState(@NotNull Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        outState.putParcelable(KEY_SELECTED_ARRIVAL_WINDOW, this.selectedArrivalWindow);
        OppOrder oppOrder = this.oppOrder;
        if (oppOrder != null) {
            outState.putSerializable(KEY_OPP_ORDER, oppOrder);
        }
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        Bundle arguments = getArguments();
        OppDineArrivalWindowsFragmentBinding oppDineArrivalWindowsFragmentBinding = null;
        this.oppOrder = (OppOrder) (arguments != null ? arguments.getSerializable(ARG_OPP_ORDER) : null);
        Bundle arguments2 = getArguments();
        this.selectedArrivalWindow = arguments2 != null ? (MobileOrderArrivalWindowTimeBrickModel) arguments2.getParcelable(KEY_SELECTED_ARRIVAL_WINDOW) : null;
        m0<MobileOrderChangeArrivalWindowViewModel.MobileOrderChangeArrivalWindowState> changeAWState = getViewModel().getChangeAWState();
        ViewModelExtKt.a(this, changeAWState);
        changeAWState.observe(this, new MobileOrderChangeArrivalWindowFragment$inlined$sam$i$androidx_lifecycle_Observer$0(new Function1<MobileOrderChangeArrivalWindowViewModel.MobileOrderChangeArrivalWindowState, Unit>() { // from class: com.disney.wdpro.opp.dine.mvvm.change_arrival_window.presentation.MobileOrderChangeArrivalWindowFragment$onViewCreated$$inlined$reObserve$1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m84invoke((MobileOrderChangeArrivalWindowViewModel.MobileOrderChangeArrivalWindowState) obj);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m84invoke(MobileOrderChangeArrivalWindowViewModel.MobileOrderChangeArrivalWindowState mobileOrderChangeArrivalWindowState) {
                this.$receiver$inlined.handleScreenStates(mobileOrderChangeArrivalWindowState);
            }
        }));
        m0<MobileOrderChangeArrivalWindowViewModel.MobileOrderChangeArrivalWindowEvent> changeAWEvents = getViewModel().getChangeAWEvents();
        ViewModelExtKt.a(this, changeAWEvents);
        changeAWEvents.observe(this, new MobileOrderChangeArrivalWindowFragment$inlined$sam$i$androidx_lifecycle_Observer$0(new Function1<MobileOrderChangeArrivalWindowViewModel.MobileOrderChangeArrivalWindowEvent, Unit>() { // from class: com.disney.wdpro.opp.dine.mvvm.change_arrival_window.presentation.MobileOrderChangeArrivalWindowFragment$onViewCreated$$inlined$reObserve$2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m85invoke((MobileOrderChangeArrivalWindowViewModel.MobileOrderChangeArrivalWindowEvent) obj);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m85invoke(MobileOrderChangeArrivalWindowViewModel.MobileOrderChangeArrivalWindowEvent mobileOrderChangeArrivalWindowEvent) {
                this.$receiver$inlined.handleScreenEvents(mobileOrderChangeArrivalWindowEvent);
            }
        }));
        getViewModel().init(this.oppOrder, this.selectedArrivalWindow);
        Bundle arguments3 = getArguments();
        this.entryPoint = arguments3 != null ? arguments3.getString(ARG_ENTRY_POINT) : null;
        OppDineArrivalWindowsFragmentBinding oppDineArrivalWindowsFragmentBinding2 = this.binding;
        if (oppDineArrivalWindowsFragmentBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            oppDineArrivalWindowsFragmentBinding2 = null;
        }
        this.confirmContainer = oppDineArrivalWindowsFragmentBinding2.oppDineArrivalWindowsLoaderView.oppDineArrivalWindowLoader;
        OppDineArrivalWindowsFragmentBinding oppDineArrivalWindowsFragmentBinding3 = this.binding;
        if (oppDineArrivalWindowsFragmentBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            oppDineArrivalWindowsFragmentBinding3 = null;
        }
        this.windowUnavailableContainer = oppDineArrivalWindowsFragmentBinding3.windowUnavailableErrorContainer.getRoot();
        OppDineArrivalWindowsFragmentBinding oppDineArrivalWindowsFragmentBinding4 = this.binding;
        if (oppDineArrivalWindowsFragmentBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            oppDineArrivalWindowsFragmentBinding4 = null;
        }
        this.saveButton = oppDineArrivalWindowsFragmentBinding4.oppDineArrivalWindowsActionButton;
        OppDineArrivalWindowsFragmentBinding oppDineArrivalWindowsFragmentBinding5 = this.binding;
        if (oppDineArrivalWindowsFragmentBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            oppDineArrivalWindowsFragmentBinding5 = null;
        }
        this.arrivalWindowsDisclaimer = oppDineArrivalWindowsFragmentBinding5.arrivalWindowsDisclaimer;
        OppDineArrivalWindowsFragmentBinding oppDineArrivalWindowsFragmentBinding6 = this.binding;
        if (oppDineArrivalWindowsFragmentBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            oppDineArrivalWindowsFragmentBinding6 = null;
        }
        this.specialEventDisclaimerContainer = oppDineArrivalWindowsFragmentBinding6.specialEventHourDisclaimer;
        OppDineArrivalWindowsFragmentBinding oppDineArrivalWindowsFragmentBinding7 = this.binding;
        if (oppDineArrivalWindowsFragmentBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            oppDineArrivalWindowsFragmentBinding7 = null;
        }
        this.specialEventCtaContainer = oppDineArrivalWindowsFragmentBinding7.specialEventHourCtaContainer.getRoot();
        OppDineArrivalWindowsFragmentBinding oppDineArrivalWindowsFragmentBinding8 = this.binding;
        if (oppDineArrivalWindowsFragmentBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            oppDineArrivalWindowsFragmentBinding8 = null;
        }
        this.specialEventDisclaimerHeader = oppDineArrivalWindowsFragmentBinding8.oppDineMenuSpecialEventLayout.specialEventCopyHeader;
        OppDineArrivalWindowsFragmentBinding oppDineArrivalWindowsFragmentBinding9 = this.binding;
        if (oppDineArrivalWindowsFragmentBinding9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            oppDineArrivalWindowsFragmentBinding9 = null;
        }
        this.specialEventDisclaimerSummary = oppDineArrivalWindowsFragmentBinding9.oppDineMenuSpecialEventLayout.specialEventCopySummary;
        Button button = this.saveButton;
        if (button != null) {
            button.setEnabled(false);
        }
        OppDineArrivalWindowsFragmentBinding oppDineArrivalWindowsFragmentBinding10 = this.binding;
        if (oppDineArrivalWindowsFragmentBinding10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            oppDineArrivalWindowsFragmentBinding10 = null;
        }
        this.fullScreenErrorTextView = oppDineArrivalWindowsFragmentBinding10.windowUnavailableErrorContainer.oppDineErrorMsgText;
        OppDineArrivalWindowsFragmentBinding oppDineArrivalWindowsFragmentBinding11 = this.binding;
        if (oppDineArrivalWindowsFragmentBinding11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            oppDineArrivalWindowsFragmentBinding11 = null;
        }
        this.fullScreenErrorButton = oppDineArrivalWindowsFragmentBinding11.windowUnavailableErrorContainer.oppDineErrorMsgButton;
        this.errorViewRefreshATWBtnListener = new View.OnClickListener() { // from class: com.disney.wdpro.opp.dine.mvvm.change_arrival_window.presentation.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                MobileOrderChangeArrivalWindowFragment.onViewCreated$lambda$1(this.a, view2);
            }
        };
        OppDineArrivalWindowsFragmentBinding oppDineArrivalWindowsFragmentBinding12 = this.binding;
        if (oppDineArrivalWindowsFragmentBinding12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            oppDineArrivalWindowsFragmentBinding12 = null;
        }
        oppDineArrivalWindowsFragmentBinding12.timeSlotsRecyclerView.setAdapter(this.arrivalWindowsAdapter);
        OppDineArrivalWindowsFragmentBinding oppDineArrivalWindowsFragmentBinding13 = this.binding;
        if (oppDineArrivalWindowsFragmentBinding13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            oppDineArrivalWindowsFragmentBinding13 = null;
        }
        oppDineArrivalWindowsFragmentBinding13.timeSlotsRecyclerView.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        OppDineArrivalWindowsFragmentBinding oppDineArrivalWindowsFragmentBinding14 = this.binding;
        if (oppDineArrivalWindowsFragmentBinding14 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            oppDineArrivalWindowsFragmentBinding = oppDineArrivalWindowsFragmentBinding14;
        }
        oppDineArrivalWindowsFragmentBinding.timeSlotsRecyclerView.addItemDecoration(new ArrivalWindowTimeSlotItemDecoration(getResources()));
        ViewExtKt.k(this.saveButton, new View.OnClickListener() { // from class: com.disney.wdpro.opp.dine.mvvm.change_arrival_window.presentation.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                MobileOrderChangeArrivalWindowFragment.onViewCreated$lambda$2(this.a, view2);
            }
        });
        OppOrder oppOrder = this.oppOrder;
        if (oppOrder != null) {
            getViewModel().fetchArrivalWindows(oppOrder, this.entryPoint);
        }
    }

    public void scrollToItem(@NotNull MobileOrderArrivalWindowTimeBrickModel arrivalWindowTimeBrickModel) {
        List items;
        Intrinsics.checkNotNullParameter(arrivalWindowTimeBrickModel, "arrivalWindowTimeBrickModel");
        OppDineArrivalWindowsFragmentBinding oppDineArrivalWindowsFragmentBinding = this.binding;
        if (oppDineArrivalWindowsFragmentBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            oppDineArrivalWindowsFragmentBinding = null;
        }
        LinearLayoutManager layoutManager = oppDineArrivalWindowsFragmentBinding.timeSlotsRecyclerView.getLayoutManager();
        MobileOrderArrivalWindowsViewAdapter mobileOrderArrivalWindowsViewAdapter = this.arrivalWindowsAdapter;
        Integer numValueOf = (mobileOrderArrivalWindowsViewAdapter == null || (items = mobileOrderArrivalWindowsViewAdapter.getItems()) == null) ? null : Integer.valueOf(items.indexOf(arrivalWindowTimeBrickModel));
        if (!(layoutManager instanceof LinearLayoutManager) || numValueOf == null || numValueOf.intValue() == -1) {
            return;
        }
        LinearLayoutManager linearLayoutManager = layoutManager;
        OppDineArrivalWindowsFragmentBinding oppDineArrivalWindowsFragmentBinding2 = this.binding;
        if (oppDineArrivalWindowsFragmentBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            oppDineArrivalWindowsFragmentBinding2 = null;
        }
        linearLayoutManager.smoothScrollToPosition(oppDineArrivalWindowsFragmentBinding2.timeSlotsRecyclerView, (RecyclerView.c0) null, numValueOf.intValue());
    }

    public final void setViewModelFactory(@NotNull k<MobileOrderChangeArrivalWindowViewModel> kVar) {
        Intrinsics.checkNotNullParameter(kVar, "<set-?>");
        this.viewModelFactory = kVar;
    }

    private final void navigateBack(boolean nowBrickSelected, String arrivalWindowSelected) {
        Listener listener = this.listener;
        if (listener != null) {
            listener.navigateOneStepBack(nowBrickSelected, arrivalWindowSelected);
        }
    }
}
