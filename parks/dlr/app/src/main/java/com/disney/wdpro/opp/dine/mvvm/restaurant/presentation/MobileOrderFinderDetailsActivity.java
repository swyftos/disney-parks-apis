package com.disney.wdpro.opp.dine.mvvm.restaurant.presentation;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.r0;
import androidx.lifecycle.v1;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.aligator.d;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.commons.utils.m;
import com.disney.wdpro.facilityui.activities.FinderDetailsActivity;
import com.disney.wdpro.facilityui.fragments.v0;
import com.disney.wdpro.facilityui.manager.n;
import com.disney.wdpro.facilityui.n2;
import com.disney.wdpro.fnb.commons.k;
import com.disney.wdpro.fnb.commons.util.ViewModelExtKt;
import com.disney.wdpro.fnb.commons.util.r;
import com.disney.wdpro.fnb.commons.util.t;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.activity.OppDineActivity;
import com.disney.wdpro.opp.dine.atw.order_limit_reached.ArrivalWindowOrderLimitReachedFragment;
import com.disney.wdpro.opp.dine.atw.order_limit_reached.di.ArrivalWindowOrderLimitReachedModule;
import com.disney.wdpro.opp.dine.atw.order_limit_reached.di.ArrivalWindowOrderLimitReachedSubComponent;
import com.disney.wdpro.opp.dine.common.FrozenArrivalWindow;
import com.disney.wdpro.opp.dine.common.MobileOrderOnBackPressedListener;
import com.disney.wdpro.opp.dine.common.OPPBaseFragment;
import com.disney.wdpro.opp.dine.common.OppActionsActivity;
import com.disney.wdpro.opp.dine.databinding.OppDineActivityFinderDetailsFragmentContainerBinding;
import com.disney.wdpro.opp.dine.di.OppDineComponentProvider;
import com.disney.wdpro.opp.dine.mvvm.arrival_window_error.di.MobileOrderArrivalWindowErrorModule;
import com.disney.wdpro.opp.dine.mvvm.arrival_window_error.di.MobileOrderArrivalWindowErrorSubComponent;
import com.disney.wdpro.opp.dine.mvvm.arrival_window_error.domain.entity.ArrivalWindowErrorModel;
import com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.MobileOrderArrivalWindowErrorFragment;
import com.disney.wdpro.opp.dine.mvvm.core.fragment.MobileOrderBaseFragment;
import com.disney.wdpro.opp.dine.mvvm.core.navigation.NavigationProvider;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.home.presentation.MobileOrderHomeActivity;
import com.disney.wdpro.opp.dine.mvvm.restaurant.di.MobileOrderFinderDetailsActivitySubcomponent;
import com.disney.wdpro.opp.dine.mvvm.restaurant.domain.model.MobileOrderArrivalWindowTimeBrickModel;
import com.disney.wdpro.opp.dine.mvvm.restaurant.domain.model.MobileOrderOrderFoodCTAModel;
import com.disney.wdpro.opp.dine.mvvm.restaurant.domain.model.MobileOrderViewMenuCTAModel;
import com.disney.wdpro.opp.dine.mvvm.restaurant.presentation.adapter.MobileOrderDiningArrivalTimeWindowDelegateAdapter;
import com.disney.wdpro.opp.dine.restaurant.list.activity.ArrivalWindowErrorStateSession;
import com.disney.wdpro.opp.dine.ui.arrival_window.error_state.ArrivalWindowErrorStateFragment;
import com.disney.wdpro.opp.dine.ui.arrival_window.error_state.di.ArrivalWindowErrorStateModule;
import com.disney.wdpro.opp.dine.ui.arrival_window.error_state.di.ArrivalWindowErrorStateSubComponent;
import com.disney.wdpro.opp.dine.ui.util.FadeTransitionAnimation;
import com.disney.wdpro.opp.dine.ui.util.ViewExtensionKt;
import com.disney.wdpro.opp.dine.util.ActivityExtKt;
import com.disney.wdpro.opp.dine.util.OppDineArrivalWindowOrderUtils;
import com.disney.wdpro.support.anim.e;
import com.disney.wdpro.support.dialog.ErrorBannerFragment;
import com.disney.wdpro.support.views.j;
import com.squareup.otto.Subscribe;
import java.io.Serializable;
import java.util.List;
import javax.inject.Inject;
import jo.i;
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
import ro.x;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000´\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 ±\u00012\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u0007:\u0002±\u0001B\u0007¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\tJ\u0019\u0010\u000e\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0012\u001a\u00020\n2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001c\u0010\tJ\u0017\u0010\u001f\u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\nH\u0002¢\u0006\u0004\b!\u0010\tJ\u000f\u0010\"\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\"\u0010#J\u0019\u0010&\u001a\u00020\n2\b\u0010%\u001a\u0004\u0018\u00010$H\u0016¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\nH\u0014¢\u0006\u0004\b(\u0010\tJ\u000f\u0010)\u001a\u00020\nH\u0014¢\u0006\u0004\b)\u0010\tJ\u000f\u0010*\u001a\u00020\nH\u0014¢\u0006\u0004\b*\u0010\tJ\u0017\u0010-\u001a\u00020\n2\u0006\u0010,\u001a\u00020+H\u0007¢\u0006\u0004\b-\u0010.J\u0017\u00100\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020/H\u0007¢\u0006\u0004\b0\u00101J\u000f\u00102\u001a\u00020\nH\u0016¢\u0006\u0004\b2\u0010\tJ\r\u00103\u001a\u00020\n¢\u0006\u0004\b3\u0010\tJ\u0017\u00106\u001a\u00020\n2\b\u00105\u001a\u0004\u0018\u000104¢\u0006\u0004\b6\u00107J\u0017\u00109\u001a\u00020\n2\u0006\u0010\u0011\u001a\u000208H\u0007¢\u0006\u0004\b9\u0010:J\u0015\u0010<\u001a\u00020\n2\u0006\u0010;\u001a\u00020\u0014¢\u0006\u0004\b<\u0010\u0017J\u001f\u0010<\u001a\u00020\n2\b\u0010>\u001a\u0004\u0018\u00010=2\u0006\u0010;\u001a\u00020\u0014¢\u0006\u0004\b<\u0010?J\u0015\u0010A\u001a\u00020\n2\u0006\u0010@\u001a\u00020\u001d¢\u0006\u0004\bA\u0010BJ\u0017\u0010E\u001a\u00020\n2\u0006\u0010D\u001a\u00020CH\u0014¢\u0006\u0004\bE\u0010FJ\r\u0010G\u001a\u00020\n¢\u0006\u0004\bG\u0010\tJ\r\u0010H\u001a\u00020\n¢\u0006\u0004\bH\u0010\tJ\r\u0010I\u001a\u00020\n¢\u0006\u0004\bI\u0010\tJ\u000f\u0010K\u001a\u00020JH\u0016¢\u0006\u0004\bK\u0010LJ\u000f\u0010M\u001a\u00020\nH\u0016¢\u0006\u0004\bM\u0010\tJ\u0019\u0010P\u001a\u00020\n2\b\u0010O\u001a\u0004\u0018\u00010NH\u0016¢\u0006\u0004\bP\u0010QJ\r\u0010R\u001a\u00020\n¢\u0006\u0004\bR\u0010\tJ\u0015\u0010U\u001a\u00020\n2\u0006\u0010T\u001a\u00020S¢\u0006\u0004\bU\u0010VJ\r\u0010W\u001a\u00020\n¢\u0006\u0004\bW\u0010\tJ\u0011\u0010Y\u001a\u0004\u0018\u00010XH\u0016¢\u0006\u0004\bY\u0010ZJ\u000f\u0010\\\u001a\u00020[H\u0016¢\u0006\u0004\b\\\u0010]J'\u0010b\u001a\u00020\n2\f\u0010_\u001a\b\u0012\u0002\b\u0003\u0018\u00010^2\b\u0010a\u001a\u0004\u0018\u00010`H\u0016¢\u0006\u0004\bb\u0010cJ)\u0010h\u001a\u00020\n2\u0006\u0010e\u001a\u00020d2\u0006\u0010f\u001a\u00020d2\b\u0010g\u001a\u0004\u0018\u00010CH\u0014¢\u0006\u0004\bh\u0010iJ\u000f\u0010k\u001a\u00020jH\u0016¢\u0006\u0004\bk\u0010lJ\u0011\u0010n\u001a\u0004\u0018\u00010mH\u0016¢\u0006\u0004\bn\u0010oJ\u0015\u0010r\u001a\u00020\n2\u0006\u0010q\u001a\u00020p¢\u0006\u0004\br\u0010sJ\u000f\u0010t\u001a\u00020\nH\u0016¢\u0006\u0004\bt\u0010\tJ\r\u0010u\u001a\u00020\n¢\u0006\u0004\bu\u0010\tR\u0016\u0010v\u001a\u00020\u001d8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bv\u0010wR\"\u0010y\u001a\u00020x8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\by\u0010z\u001a\u0004\b{\u0010|\"\u0004\b}\u0010~R)\u0010\u0080\u0001\u001a\u00020\u007f8\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u0080\u0001\u0010\u0081\u0001\u001a\u0006\b\u0082\u0001\u0010\u0083\u0001\"\u0006\b\u0084\u0001\u0010\u0085\u0001R1\u0010\u0088\u0001\u001a\n\u0012\u0005\u0012\u00030\u0087\u00010\u0086\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u0088\u0001\u0010\u0089\u0001\u001a\u0006\b\u008a\u0001\u0010\u008b\u0001\"\u0006\b\u008c\u0001\u0010\u008d\u0001R!\u0010\u0092\u0001\u001a\u00030\u0087\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u008e\u0001\u0010\u008f\u0001\u001a\u0006\b\u0090\u0001\u0010\u0091\u0001R\u001c\u0010\u0094\u0001\u001a\u0005\u0018\u00010\u0093\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0094\u0001\u0010\u0095\u0001R\u0019\u0010T\u001a\u0004\u0018\u00010S8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bT\u0010\u0096\u0001R\u001a\u0010\u0098\u0001\u001a\u00030\u0097\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0098\u0001\u0010\u0099\u0001R\u001a\u0010\u009b\u0001\u001a\u00030\u009a\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u009b\u0001\u0010\u009c\u0001R\u0019\u0010\u009d\u0001\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009d\u0001\u0010\u009e\u0001R\u0019\u0010\u009f\u0001\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009f\u0001\u0010\u009e\u0001R\u001a\u0010 \u0001\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b \u0001\u0010wR\u001a\u0010¢\u0001\u001a\u00030¡\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b¢\u0001\u0010£\u0001R\u001a\u0010¥\u0001\u001a\u00030¤\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b¥\u0001\u0010¦\u0001R\u0018\u0010¨\u0001\u001a\u00030§\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¨\u0001\u0010©\u0001R\u001e\u0010\u00ad\u0001\u001a\t\u0012\u0002\b\u0003\u0018\u00010ª\u00018BX\u0082\u0004¢\u0006\b\u001a\u0006\b«\u0001\u0010¬\u0001R\u0019\u0010°\u0001\u001a\u0004\u0018\u0001048BX\u0082\u0004¢\u0006\b\u001a\u0006\b®\u0001\u0010¯\u0001¨\u0006²\u0001"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/restaurant/presentation/MobileOrderFinderDetailsActivity;", "Lcom/disney/wdpro/facilityui/activities/FinderDetailsActivity;", "Lcom/disney/wdpro/opp/dine/ui/arrival_window/error_state/ArrivalWindowErrorStateFragment$Listener;", "Lcom/disney/wdpro/opp/dine/common/OPPBaseFragment$OppActivityActionsProvider;", "Lcom/disney/wdpro/opp/dine/atw/order_limit_reached/ArrivalWindowOrderLimitReachedFragment$Listener;", "Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/presentation/MobileOrderArrivalWindowErrorFragment$Listener;", "Lcom/disney/wdpro/opp/dine/mvvm/core/navigation/NavigationProvider;", "Lcom/disney/wdpro/opp/dine/mvvm/core/fragment/MobileOrderBaseFragment$Listener;", "<init>", "()V", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "initObservers", "Lcom/disney/wdpro/opp/dine/mvvm/restaurant/presentation/MobileOrderFinderDetailsViewModel$MobileOrderFinderDetailsState;", "state", "handleScreenStates", "(Lcom/disney/wdpro/opp/dine/mvvm/restaurant/presentation/MobileOrderFinderDetailsViewModel$MobileOrderFinderDetailsState;)V", "Lcom/disney/wdpro/opp/dine/mvvm/restaurant/presentation/MobileOrderFinderDetailsViewModel$MobileOrderFinderDetailsEvent;", "event", "handleScreenEvents", "(Lcom/disney/wdpro/opp/dine/mvvm/restaurant/presentation/MobileOrderFinderDetailsViewModel$MobileOrderFinderDetailsEvent;)V", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "show", "showArrivalWindowLoader", "(Z)V", "Lcom/disney/wdpro/opp/dine/mvvm/restaurant/domain/model/MobileOrderArrivalWindowTimeBrickModel;", "arrivalWindowTimeBrickModel", "freezeSelectedArrivalWindow", "(Lcom/disney/wdpro/opp/dine/mvvm/restaurant/domain/model/MobileOrderArrivalWindowTimeBrickModel;)V", "refreshArrivalWindowsIfRequired", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "tag", "isFragmentVisible", "(Ljava/lang/String;)Z", "trackDeepLinkFacilityDetailsError", "overlapToolbar", "()Z", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onResume", "onResumeFragments", "onPause", "Lcom/disney/wdpro/facilityui/manager/n$d;", "finderItemEvent", "onFinderItemResponse", "(Lcom/disney/wdpro/facilityui/manager/n$d;)V", "Lho/d$a;", "handleFindOnMapEvent", "(Lho/d$a;)V", "onBackPressed", "navigateBack", "Ljo/i;", "arrivalWindowItem", "updateArrivalWindows", "(Ljo/i;)V", "Lcom/disney/wdpro/opp/dine/mvvm/restaurant/presentation/adapter/MobileOrderDiningArrivalTimeWindowDelegateAdapter$OnArrivalWindowSelectedEvent;", "onArrivalWindowSelected", "(Lcom/disney/wdpro/opp/dine/mvvm/restaurant/presentation/adapter/MobileOrderDiningArrivalTimeWindowDelegateAdapter$OnArrivalWindowSelectedEvent;)V", "nowBrickSelected", "navigateToMenu", "Lcom/disney/wdpro/opp/dine/common/FrozenArrivalWindow;", "frozenArrivalWindow", "(Lcom/disney/wdpro/opp/dine/common/FrozenArrivalWindow;Z)V", "errorMessage", "displayUnavailableArrivalWindowsErrorBanner", "(Ljava/lang/String;)V", "Landroid/content/Intent;", "intent", "onNewIntent", "(Landroid/content/Intent;)V", "displayArrivalWindowSelectedLoader", "hideArrivalWindowSelectedLoader", "displayArrivalWindowErrorScreen", "Lcom/disney/wdpro/opp/dine/ui/arrival_window/error_state/di/ArrivalWindowErrorStateSubComponent;", "createAndGetArrivalWindowErrorStateComponent", "()Lcom/disney/wdpro/opp/dine/ui/arrival_window/error_state/di/ArrivalWindowErrorStateSubComponent;", "navigateOneStepBack", "Lcom/disney/wdpro/support/views/j;", "callToAction", "onCallToActionClicked", "(Lcom/disney/wdpro/support/views/j;)V", "scheduleFetchArrivalWindows", "Lro/x;", "finderItem", "navigateToMap", "(Lro/x;)V", "navigateToOrderLimitReachedScreen", "Lcom/disney/wdpro/opp/dine/common/OppActionsActivity;", "getOppActionsActivity", "()Lcom/disney/wdpro/opp/dine/common/OppActionsActivity;", "Lcom/disney/wdpro/opp/dine/atw/order_limit_reached/di/ArrivalWindowOrderLimitReachedSubComponent;", "createArrivalWindowOrderLimitReachedComponent", "()Lcom/disney/wdpro/opp/dine/atw/order_limit_reached/di/ArrivalWindowOrderLimitReachedSubComponent;", "Lcom/disney/wdpro/aligator/NavigationEntry;", "navigationEntry", "Lcom/disney/wdpro/commons/adapter/g;", "recyclerViewType", "onItemClicked", "(Lcom/disney/wdpro/aligator/NavigationEntry;Lcom/disney/wdpro/commons/adapter/g;)V", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "requestCode", "resultCode", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "Lcom/disney/wdpro/aligator/c;", "getNavigator", "()Lcom/disney/wdpro/aligator/c;", "Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/di/MobileOrderArrivalWindowErrorSubComponent;", "getMobileOrderRecommendArrivalWindowFragmentSubComponent", "()Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/di/MobileOrderArrivalWindowErrorSubComponent;", "Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/domain/entity/ArrivalWindowErrorModel;", "params", "navigateToArrivalWindowErrorScreen", "(Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/domain/entity/ArrivalWindowErrorModel;)V", "onNavigateToMenuFromRecommendArrivalWindow", "navigateToLocationsList", "orderFoodCtaText", "Ljava/lang/String;", "Lcom/disney/wdpro/opp/dine/restaurant/list/activity/ArrivalWindowErrorStateSession;", "arrivalWindowErrorStateSession", "Lcom/disney/wdpro/opp/dine/restaurant/list/activity/ArrivalWindowErrorStateSession;", "getArrivalWindowErrorStateSession", "()Lcom/disney/wdpro/opp/dine/restaurant/list/activity/ArrivalWindowErrorStateSession;", "setArrivalWindowErrorStateSession", "(Lcom/disney/wdpro/opp/dine/restaurant/list/activity/ArrivalWindowErrorStateSession;)V", "Lcom/disney/wdpro/facilityui/manager/n;", "facilityUIManager", "Lcom/disney/wdpro/facilityui/manager/n;", "getFacilityUIManager", "()Lcom/disney/wdpro/facilityui/manager/n;", "setFacilityUIManager", "(Lcom/disney/wdpro/facilityui/manager/n;)V", "Lcom/disney/wdpro/fnb/commons/k;", "Lcom/disney/wdpro/opp/dine/mvvm/restaurant/presentation/MobileOrderFinderDetailsViewModel;", "viewModelFactory", "Lcom/disney/wdpro/fnb/commons/k;", "getViewModelFactory", "()Lcom/disney/wdpro/fnb/commons/k;", "setViewModelFactory", "(Lcom/disney/wdpro/fnb/commons/k;)V", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lcom/disney/wdpro/opp/dine/mvvm/restaurant/presentation/MobileOrderFinderDetailsViewModel;", "viewModel", "Lcom/disney/wdpro/facilityui/fragments/detail/n;", "finderDetailFragment", "Lcom/disney/wdpro/facilityui/fragments/detail/n;", "Lro/x;", "Landroid/view/View;", "arrivalWindowLoader", "Landroid/view/View;", "Lcom/disney/wdpro/opp/dine/mvvm/restaurant/di/MobileOrderFinderDetailsActivitySubcomponent;", "activitySubComponent", "Lcom/disney/wdpro/opp/dine/mvvm/restaurant/di/MobileOrderFinderDetailsActivitySubcomponent;", "isDeepLink", "Z", "isQrCode", "completionDeepLink", "Landroidx/fragment/app/FragmentManager$m;", "fragmentLifecycleCallbacks", "Landroidx/fragment/app/FragmentManager$m;", "Lcom/disney/wdpro/opp/dine/databinding/OppDineActivityFinderDetailsFragmentContainerBinding;", "binding", "Lcom/disney/wdpro/opp/dine/databinding/OppDineActivityFinderDetailsFragmentContainerBinding;", "Lcom/disney/wdpro/support/dialog/ErrorBannerFragment$d;", "errorBannerListener", "Lcom/disney/wdpro/support/dialog/ErrorBannerFragment$d;", "Ljava/lang/Class;", "getParentActivityClass", "()Ljava/lang/Class;", "parentActivityClass", "getArrivalWindowSectionItem", "()Ljo/i;", "arrivalWindowSectionItem", "Companion", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMobileOrderFinderDetailsActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MobileOrderFinderDetailsActivity.kt\ncom/disney/wdpro/opp/dine/mvvm/restaurant/presentation/MobileOrderFinderDetailsActivity\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 ViewModelExt.kt\ncom/disney/wdpro/fnb/commons/util/ViewModelExtKt\n+ 4 ViewModelExt.kt\ncom/disney/wdpro/fnb/commons/util/ViewModelExtKt$getViewModel$2\n*L\n1#1,683:1\n1#2:684\n65#3,2:685\n50#3:687\n67#3:688\n65#3,2:689\n50#3:691\n67#3:692\n40#3,3:693\n43#3:697\n40#4:696\n*S KotlinDebug\n*F\n+ 1 MobileOrderFinderDetailsActivity.kt\ncom/disney/wdpro/opp/dine/mvvm/restaurant/presentation/MobileOrderFinderDetailsActivity\n*L\n154#1:685,2\n154#1:687\n154#1:688\n155#1:689,2\n155#1:691\n155#1:692\n94#1:693,3\n94#1:697\n94#1:696\n*E\n"})
public final class MobileOrderFinderDetailsActivity extends FinderDetailsActivity implements ArrivalWindowErrorStateFragment.Listener, OPPBaseFragment.OppActivityActionsProvider, ArrivalWindowOrderLimitReachedFragment.Listener, MobileOrderArrivalWindowErrorFragment.Listener, NavigationProvider, MobileOrderBaseFragment.Listener {

    @NotNull
    private static final String COMPLETION_DEEP_LINK = "COMPLETION_DEEP_LINK";

    @NotNull
    private static final String DEEP_LINK_CONTEXT = "MO_DEEP_LINK_CONTEXT";

    @NotNull
    private static final String DEEP_LINK_QR = "DEEP_LINK_QR";

    @NotNull
    private static final String FACILITY_ID_PARAM = "facility_id";

    @NotNull
    private static final String HIDE_RELATED_LOCATION_AREA_PARAM = "hideRelatedLocationArea";

    @NotNull
    private static final String LAUNCHED_FROM_ARRIVAL_WINDOW_ERROR_SCREEN_PARAM = "LAUNCHED_FROM_ARRIVAL_WINDOW_ERROR_SCREEN_PARAM";

    @NotNull
    private static final String MAP_FRAGMENT_TAG = "MAP_FRAGMENT_TAG";

    @NotNull
    private static final String PARENT_ACTIVITY_PARAM = "parent_activity";
    private MobileOrderFinderDetailsActivitySubcomponent activitySubComponent;

    @Inject
    public ArrivalWindowErrorStateSession arrivalWindowErrorStateSession;
    private View arrivalWindowLoader;
    private OppDineActivityFinderDetailsFragmentContainerBinding binding;

    @Nullable
    private String completionDeepLink;

    @Inject
    public n facilityUIManager;

    @Nullable
    private com.disney.wdpro.facilityui.fragments.detail.n finderDetailFragment;

    @Nullable
    private x finderItem;
    private FragmentManager.m fragmentLifecycleCallbacks;
    private boolean isDeepLink;
    private boolean isQrCode;
    private String orderFoodCtaText;

    @Inject
    public k<MobileOrderFinderDetailsViewModel> viewModelFactory;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel = t.a(new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.restaurant.presentation.c
        public final Object invoke() {
            return MobileOrderFinderDetailsActivity.viewModel_delegate$lambda$0(this.a);
        }
    });

    @NotNull
    private final ErrorBannerFragment.d errorBannerListener = new ErrorBannerFragment.d() { // from class: com.disney.wdpro.opp.dine.mvvm.restaurant.presentation.MobileOrderFinderDetailsActivity$errorBannerListener$1
        public void onErrorBannerDismiss(String s) {
            Intrinsics.checkNotNullParameter(s, "s");
        }

        public void onErrorBannerRetry(String s) {
            Intrinsics.checkNotNullParameter(s, "s");
            x xVar = this.this$0.finderItem;
            if (xVar != null) {
                MobileOrderFinderDetailsViewModel.requestArrivalWindows$default(this.this$0.getViewModel(), xVar, false, 2, null);
            }
        }
    };

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ'\u0010\r\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ/\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0014J)\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0015\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0016\u0010\u0017J%\u0010\r\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u0010¢\u0006\u0004\b\r\u0010\u0019R\u0014\u0010\u001a\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001c\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001c\u0010\u001bR\u0014\u0010\u001d\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001d\u0010\u001bR\u0014\u0010\u001e\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001e\u0010\u001bR\u0014\u0010\u001f\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001f\u0010\u001bR\u0014\u0010 \u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b \u0010\u001bR\u0014\u0010!\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b!\u0010\u001bR\u0014\u0010\"\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\"\u0010\u001b¨\u0006#"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/restaurant/presentation/MobileOrderFinderDetailsActivity$Companion;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "()V", "Landroid/content/Context;", "context", "Lro/x;", "facility", "Landroid/content/Intent;", "createIntentForMobileOrderFacility", "(Landroid/content/Context;Lro/x;)Landroid/content/Intent;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "headerText", "oppCreateIntentForFacility", "(Landroid/content/Context;Lro/x;Ljava/lang/String;)Landroid/content/Intent;", "facilityId", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "isDeepLink", "isQrCode", "createNavigationEntryForFacilityId", "(Landroid/content/Context;Ljava/lang/String;ZZ)Landroid/content/Intent;", "completionDeepLink", "createNavigationEntryFromArrivalWindowErrorScreen", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;", MobileOrderFinderDetailsActivity.HIDE_RELATED_LOCATION_AREA_PARAM, "(Landroid/content/Context;Lro/x;Z)Landroid/content/Intent;", "HIDE_RELATED_LOCATION_AREA_PARAM", "Ljava/lang/String;", "PARENT_ACTIVITY_PARAM", "FACILITY_ID_PARAM", MobileOrderFinderDetailsActivity.MAP_FRAGMENT_TAG, "DEEP_LINK_CONTEXT", MobileOrderFinderDetailsActivity.DEEP_LINK_QR, MobileOrderFinderDetailsActivity.COMPLETION_DEEP_LINK, MobileOrderFinderDetailsActivity.LAUNCHED_FROM_ARRIVAL_WINDOW_ERROR_SCREEN_PARAM, "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final Intent createIntentForMobileOrderFacility(@NotNull Context context, @NotNull x facility) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(facility, "facility");
            Intent intentOppCreateIntentForFacility = oppCreateIntentForFacility(context, facility, m.a(context.getString(n2.mobile_order_restaurant)));
            intentOppCreateIntentForFacility.putExtra(FinderDetailsActivity.DETAILS_CONTEXT_PARAM, (Serializable) FinderDetailsActivity.b.MOBILE_ORDER);
            return intentOppCreateIntentForFacility;
        }

        @NotNull
        public final Intent createNavigationEntryForFacilityId(@NotNull Context context, @Nullable String facilityId, boolean isDeepLink, boolean isQrCode) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intent = new Intent(context, (Class<?>) MobileOrderFinderDetailsActivity.class);
            intent.putExtra(MobileOrderFinderDetailsActivity.FACILITY_ID_PARAM, facilityId);
            intent.putExtra(FinderDetailsActivity.DETAILS_CONTEXT_PARAM, (Serializable) FinderDetailsActivity.b.MOBILE_ORDER);
            intent.putExtra("aligator_extra_activity_type", (Serializable) d.STACK);
            intent.putExtra(MobileOrderFinderDetailsActivity.DEEP_LINK_CONTEXT, isDeepLink);
            intent.putExtra(MobileOrderFinderDetailsActivity.DEEP_LINK_QR, isQrCode);
            return intent;
        }

        @NotNull
        public final Intent createNavigationEntryFromArrivalWindowErrorScreen(@NotNull Context context, @Nullable String facilityId, @Nullable String completionDeepLink) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intent = new Intent(context, (Class<?>) MobileOrderFinderDetailsActivity.class);
            intent.putExtra(MobileOrderFinderDetailsActivity.FACILITY_ID_PARAM, facilityId);
            intent.putExtra(FinderDetailsActivity.DETAILS_CONTEXT_PARAM, (Serializable) FinderDetailsActivity.b.MOBILE_ORDER);
            intent.putExtra("aligator_extra_activity_type", (Serializable) d.STACK);
            intent.putExtra(MobileOrderFinderDetailsActivity.DEEP_LINK_CONTEXT, true);
            intent.putExtra(MobileOrderFinderDetailsActivity.LAUNCHED_FROM_ARRIVAL_WINDOW_ERROR_SCREEN_PARAM, true);
            intent.putExtra(MobileOrderFinderDetailsActivity.COMPLETION_DEEP_LINK, completionDeepLink);
            return intent;
        }

        @NotNull
        public final Intent oppCreateIntentForFacility(@NotNull Context context, @NotNull x facility, @Nullable String headerText) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(facility, "facility");
            Intent intentOppCreateIntentForFacility = oppCreateIntentForFacility(context, facility, false);
            intentOppCreateIntentForFacility.putExtra(FinderDetailsActivity.RESORT_HEADER_PARAM, headerText);
            return intentOppCreateIntentForFacility;
        }

        private Companion() {
        }

        @NotNull
        public final Intent oppCreateIntentForFacility(@NotNull Context context, @NotNull x facility, boolean hideRelatedLocationArea) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(facility, "facility");
            Intent intent = new Intent(context, (Class<?>) MobileOrderFinderDetailsActivity.class);
            intent.putExtra(FinderDetailsActivity.FACILITY_PARAM, (Serializable) facility);
            intent.putExtra(MobileOrderFinderDetailsActivity.HIDE_RELATED_LOCATION_AREA_PARAM, hideRelatedLocationArea);
            intent.putExtra("aligator_extra_activity_type", (Serializable) d.STACK);
            return intent;
        }
    }

    private final void freezeSelectedArrivalWindow(MobileOrderArrivalWindowTimeBrickModel arrivalWindowTimeBrickModel) {
        getViewModel().freezeSelectedArrivalWindow(arrivalWindowTimeBrickModel.getOfferId());
    }

    private final i getArrivalWindowSectionItem() {
        com.disney.wdpro.facilityui.fragments.detail.c cVarP0;
        com.disney.wdpro.facilityui.fragments.detail.n nVar = this.finderDetailFragment;
        if (nVar == null || nVar == null || (cVarP0 = nVar.p0()) == null) {
            return null;
        }
        return cVarP0.M(25031);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final Class<?> getParentActivityClass() {
        if (!getIntent().hasExtra(PARENT_ACTIVITY_PARAM)) {
            return MobileOrderFinderDetailsActivity.class;
        }
        Serializable serializableExtra = getIntent().getSerializableExtra(PARENT_ACTIVITY_PARAM);
        if (serializableExtra instanceof Class) {
            return (Class) serializableExtra;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MobileOrderFinderDetailsViewModel getViewModel() {
        return (MobileOrderFinderDetailsViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleScreenEvents(MobileOrderFinderDetailsViewModel.MobileOrderFinderDetailsEvent event) {
        if (event instanceof MobileOrderFinderDetailsViewModel.MobileOrderFinderDetailsEvent.NavigateBack) {
            navigateBack();
            return;
        }
        if (event instanceof MobileOrderFinderDetailsViewModel.MobileOrderFinderDetailsEvent.NavigateToLocationsList) {
            navigateToLocationsList();
            return;
        }
        if (event instanceof MobileOrderFinderDetailsViewModel.MobileOrderFinderDetailsEvent.NavigateToMenu) {
            MobileOrderFinderDetailsViewModel.MobileOrderFinderDetailsEvent.NavigateToMenu navigateToMenu = (MobileOrderFinderDetailsViewModel.MobileOrderFinderDetailsEvent.NavigateToMenu) event;
            navigateToMenu(navigateToMenu.getFrozenArrivalWindow(), navigateToMenu.getNowBrickSelected());
            return;
        }
        if (event instanceof MobileOrderFinderDetailsViewModel.MobileOrderFinderDetailsEvent.ScheduleFetchArrivalWindows) {
            scheduleFetchArrivalWindows();
            return;
        }
        if (event instanceof MobileOrderFinderDetailsViewModel.MobileOrderFinderDetailsEvent.NavigateToOrderLimitReachedScreen) {
            navigateToOrderLimitReachedScreen();
        } else if (event instanceof MobileOrderFinderDetailsViewModel.MobileOrderFinderDetailsEvent.NavigateToArrivalWindowErrorScreen) {
            navigateToArrivalWindowErrorScreen(((MobileOrderFinderDetailsViewModel.MobileOrderFinderDetailsEvent.NavigateToArrivalWindowErrorScreen) event).getErrorModel());
        } else if (event instanceof MobileOrderFinderDetailsViewModel.MobileOrderFinderDetailsEvent.ShowErrorBanner) {
            displayUnavailableArrivalWindowsErrorBanner(((MobileOrderFinderDetailsViewModel.MobileOrderFinderDetailsEvent.ShowErrorBanner) event).getErrorMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleScreenStates(MobileOrderFinderDetailsViewModel.MobileOrderFinderDetailsState state) {
        if (state instanceof MobileOrderFinderDetailsViewModel.MobileOrderFinderDetailsState.Loading) {
            showArrivalWindowLoader(((MobileOrderFinderDetailsViewModel.MobileOrderFinderDetailsState.Loading) state).getShow());
            return;
        }
        if (state instanceof MobileOrderFinderDetailsViewModel.MobileOrderFinderDetailsState.ShowArrivalWindowError) {
            displayArrivalWindowErrorScreen();
        } else if (state instanceof MobileOrderFinderDetailsViewModel.MobileOrderFinderDetailsState.UpdateArrivalWindows) {
            updateArrivalWindows(((MobileOrderFinderDetailsViewModel.MobileOrderFinderDetailsState.UpdateArrivalWindows) state).getArrivalWindowItem());
        } else if (state instanceof MobileOrderFinderDetailsViewModel.MobileOrderFinderDetailsState.ArrivalWindowSelected) {
            freezeSelectedArrivalWindow(((MobileOrderFinderDetailsViewModel.MobileOrderFinderDetailsState.ArrivalWindowSelected) state).getSelectedArrivalWindowTimeBrickModel());
        }
    }

    private final void initObservers() {
        r0<MobileOrderFinderDetailsViewModel.MobileOrderFinderDetailsState> finderDetailsState = getViewModel().getFinderDetailsState();
        ViewModelExtKt.a(this, finderDetailsState);
        finderDetailsState.observe(this, new MobileOrderFinderDetailsActivity$inlined$sam$i$androidx_lifecycle_Observer$0(new Function1<MobileOrderFinderDetailsViewModel.MobileOrderFinderDetailsState, Unit>() { // from class: com.disney.wdpro.opp.dine.mvvm.restaurant.presentation.MobileOrderFinderDetailsActivity$initObservers$$inlined$reObserve$1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m307invoke((MobileOrderFinderDetailsViewModel.MobileOrderFinderDetailsState) obj);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m307invoke(MobileOrderFinderDetailsViewModel.MobileOrderFinderDetailsState mobileOrderFinderDetailsState) {
                this.$receiver$inlined.handleScreenStates(mobileOrderFinderDetailsState);
            }
        }));
        com.disney.wdpro.commons.livedata.b<MobileOrderFinderDetailsViewModel.MobileOrderFinderDetailsEvent> finderDetailsEvent = getViewModel().getFinderDetailsEvent();
        ViewModelExtKt.a(this, finderDetailsEvent);
        finderDetailsEvent.observe(this, new MobileOrderFinderDetailsActivity$inlined$sam$i$androidx_lifecycle_Observer$0(new Function1<MobileOrderFinderDetailsViewModel.MobileOrderFinderDetailsEvent, Unit>() { // from class: com.disney.wdpro.opp.dine.mvvm.restaurant.presentation.MobileOrderFinderDetailsActivity$initObservers$$inlined$reObserve$2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m308invoke((MobileOrderFinderDetailsViewModel.MobileOrderFinderDetailsEvent) obj);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m308invoke(MobileOrderFinderDetailsViewModel.MobileOrderFinderDetailsEvent mobileOrderFinderDetailsEvent) {
                this.$receiver$inlined.handleScreenEvents(mobileOrderFinderDetailsEvent);
            }
        }));
    }

    private final boolean isFragmentVisible(String tag) {
        Fragment fragmentO0 = getSupportFragmentManager().o0(tag);
        return fragmentO0 != null && fragmentO0.isVisible();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$0(View view) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$1(MobileOrderFinderDetailsActivity mobileOrderFinderDetailsActivity) {
        x xVar;
        if (mobileOrderFinderDetailsActivity.getSupportFragmentManager().x0() != 0 || (xVar = mobileOrderFinderDetailsActivity.finderItem) == null) {
            return;
        }
        mobileOrderFinderDetailsActivity.getViewModel().checkAndScheduleArrivalWindowRefresh(xVar);
    }

    private final void refreshArrivalWindowsIfRequired() {
        x xVar;
        if (!getArrivalWindowErrorStateSession().getAndResetRefreshTimesRequested() || (xVar = this.finderItem) == null) {
            return;
        }
        getViewModel().checkAndScheduleArrivalWindowRefresh(xVar);
    }

    private final void showArrivalWindowLoader(boolean show) {
        if (show) {
            displayArrivalWindowSelectedLoader();
        } else {
            hideArrivalWindowSelectedLoader();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void trackDeepLinkFacilityDetailsError() {
        String stringExtra;
        Intent intent = getIntent();
        if (intent == null || !intent.getBooleanExtra(DEEP_LINK_CONTEXT, false) || (stringExtra = intent.getStringExtra(FACILITY_ID_PARAM)) == null) {
            return;
        }
        getViewModel().trackDeepLinkFacilityDetailsErrorEvent(stringExtra);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MobileOrderFinderDetailsViewModel viewModel_delegate$lambda$0(MobileOrderFinderDetailsActivity mobileOrderFinderDetailsActivity) {
        return (MobileOrderFinderDetailsViewModel) v1.f(mobileOrderFinderDetailsActivity, mobileOrderFinderDetailsActivity.getViewModelFactory()).a(MobileOrderFinderDetailsViewModel.class);
    }

    @NotNull
    public ArrivalWindowErrorStateSubComponent createAndGetArrivalWindowErrorStateComponent() {
        MobileOrderFinderDetailsActivitySubcomponent mobileOrderFinderDetailsActivitySubcomponent = this.activitySubComponent;
        if (mobileOrderFinderDetailsActivitySubcomponent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("activitySubComponent");
            mobileOrderFinderDetailsActivitySubcomponent = null;
        }
        return mobileOrderFinderDetailsActivitySubcomponent.plus(new ArrivalWindowErrorStateModule());
    }

    @NotNull
    public ArrivalWindowOrderLimitReachedSubComponent createArrivalWindowOrderLimitReachedComponent() {
        MobileOrderFinderDetailsActivitySubcomponent mobileOrderFinderDetailsActivitySubcomponent = this.activitySubComponent;
        if (mobileOrderFinderDetailsActivitySubcomponent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("activitySubComponent");
            mobileOrderFinderDetailsActivitySubcomponent = null;
        }
        return mobileOrderFinderDetailsActivitySubcomponent.plus(new ArrivalWindowOrderLimitReachedModule());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void displayArrivalWindowErrorScreen() {
        ((com.disney.wdpro.commons.d) this).navigator.v(ArrivalWindowErrorStateFragment.newInstance(getIntent().getStringExtra(FinderDetailsActivity.RESORT_HEADER_PARAM))).withAnimations(new FadeTransitionAnimation()).p(ArrivalWindowErrorStateFragment.TAG).navigate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void displayArrivalWindowSelectedLoader() {
        View view = this.arrivalWindowLoader;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("arrivalWindowLoader");
            view = null;
        }
        view.setVisibility(0);
        view.requestFocus();
        view.announceForAccessibility(getString(R.string.opp_dine_menu_loader_accessibility_text));
    }

    public final void displayUnavailableArrivalWindowsErrorBanner(@NotNull String errorMessage) {
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        new com.disney.wdpro.support.dialog.c.b(errorMessage, MobileOrderFinderDetailsActivity.class.getSimpleName(), this).g().w(com.disney.wdpro.support.dialog.c.a.ERROR).x(com.disney.wdpro.support.dialog.c.c.SERVICE_ERROR_RETRY).B().c(this.errorBannerListener).y();
    }

    @NotNull
    public final ArrivalWindowErrorStateSession getArrivalWindowErrorStateSession() {
        ArrivalWindowErrorStateSession arrivalWindowErrorStateSession = this.arrivalWindowErrorStateSession;
        if (arrivalWindowErrorStateSession != null) {
            return arrivalWindowErrorStateSession;
        }
        Intrinsics.throwUninitializedPropertyAccessException("arrivalWindowErrorStateSession");
        return null;
    }

    @NotNull
    public final n getFacilityUIManager() {
        n nVar = this.facilityUIManager;
        if (nVar != null) {
            return nVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("facilityUIManager");
        return null;
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.MobileOrderArrivalWindowErrorFragment.Listener
    @Nullable
    public MobileOrderArrivalWindowErrorSubComponent getMobileOrderRecommendArrivalWindowFragmentSubComponent() {
        MobileOrderFinderDetailsActivitySubcomponent mobileOrderFinderDetailsActivitySubcomponent = this.activitySubComponent;
        if (mobileOrderFinderDetailsActivitySubcomponent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("activitySubComponent");
            mobileOrderFinderDetailsActivitySubcomponent = null;
        }
        return mobileOrderFinderDetailsActivitySubcomponent.plus(new MobileOrderArrivalWindowErrorModule());
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.core.navigation.NavigationProvider
    @NotNull
    public com.disney.wdpro.aligator.c getNavigator() {
        com.disney.wdpro.aligator.c cVar = ((com.disney.wdpro.commons.d) this).navigator;
        Intrinsics.checkNotNullExpressionValue(cVar, "navigator");
        return cVar;
    }

    @Nullable
    public OppActionsActivity getOppActionsActivity() {
        return null;
    }

    @NotNull
    public final k<MobileOrderFinderDetailsViewModel> getViewModelFactory() {
        k<MobileOrderFinderDetailsViewModel> kVar = this.viewModelFactory;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    @Subscribe
    public final void handleFindOnMapEvent(@NotNull ho.d.a event) {
        Intrinsics.checkNotNullParameter(event, "event");
        x xVarA = event.a();
        Intrinsics.checkNotNullExpressionValue(xVarA, "getFinderItem(...)");
        navigateToMap(xVarA);
    }

    public final void hideArrivalWindowSelectedLoader() {
        View view = this.arrivalWindowLoader;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("arrivalWindowLoader");
            view = null;
        }
        view.setVisibility(8);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0024  */
    /* JADX WARN: Code duplicated, block: B:12:0x0028  */
    public final void navigateBack() {
        x xVar;
        String str = ArrivalWindowErrorStateFragment.TAG;
        Intrinsics.checkNotNullExpressionValue(str, "TAG");
        if (isFragmentVisible(str)) {
            finish();
            return;
        }
        if (isFragmentVisible(MAP_FRAGMENT_TAG)) {
            xVar = this.finderItem;
            if (xVar != null) {
                getViewModel().checkAndScheduleArrivalWindowRefresh(xVar);
            }
        } else {
            String str2 = ArrivalWindowOrderLimitReachedFragment.TAG;
            Intrinsics.checkNotNullExpressionValue(str2, "TAG");
            if (isFragmentVisible(str2)) {
                xVar = this.finderItem;
                if (xVar != null) {
                    getViewModel().checkAndScheduleArrivalWindowRefresh(xVar);
                }
            }
        }
        super.onBackPressed();
    }

    public void navigateOneStepBack() {
        ((com.disney.wdpro.commons.d) this).navigator.j();
        refreshArrivalWindowsIfRequired();
    }

    public final void navigateToArrivalWindowErrorScreen(@NotNull ArrivalWindowErrorModel params) {
        Intrinsics.checkNotNullParameter(params, "params");
        getArrivalWindowErrorStateSession().setRefreshTimesRequested(true);
        ((com.disney.wdpro.commons.d) this).navigator.v(MobileOrderArrivalWindowErrorFragment.INSTANCE.newInstance(params, false)).withAnimations(new e()).p(MobileOrderArrivalWindowErrorFragment.TAG).navigate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void navigateToLocationsList() {
        ((com.disney.wdpro.commons.d) this).navigator.o(MobileOrderHomeActivity.INSTANCE.createIntentNavigation(this, this.isDeepLink, this.isQrCode));
        finish();
    }

    public final void navigateToMap(@NotNull x finderItem) {
        Intrinsics.checkNotNullParameter(finderItem, "finderItem");
        ((com.disney.wdpro.commons.d) this).navigator.v(v0.newInstance(finderItem, true)).withAnimations(new e()).p(MAP_FRAGMENT_TAG).navigate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void navigateToMenu(boolean nowBrickSelected) {
        ((com.disney.wdpro.commons.d) this).navigator.o(OppDineActivity.createIntentNavigationToMenuList(this, this.finderItem, new com.disney.wdpro.support.anim.c(), getParentActivityClass(), true, true, nowBrickSelected, this.isQrCode, this.isDeepLink));
    }

    public final void navigateToOrderLimitReachedScreen() {
        ((com.disney.wdpro.commons.d) this).navigator.o(ArrivalWindowOrderLimitReachedFragment.createNavigationEntry());
    }

    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        ActivityExtKt.onActivityResultCloseFlow(this, requestCode, data);
        super.onActivityResult(requestCode, resultCode, data);
    }

    @Subscribe
    public final void onArrivalWindowSelected(@NotNull MobileOrderDiningArrivalTimeWindowDelegateAdapter.OnArrivalWindowSelectedEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        MobileOrderArrivalWindowTimeBrickModel mobileOrderArrivalWindowTimeBrickModel = (MobileOrderArrivalWindowTimeBrickModel) event.getPayload();
        if (mobileOrderArrivalWindowTimeBrickModel != null) {
            getViewModel().onArrivalWindowSelected(mobileOrderArrivalWindowTimeBrickModel);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onBackPressed() {
        MobileOrderOnBackPressedListener mobileOrderOnBackPressedListenerA = r.a(getSupportFragmentManager());
        if (mobileOrderOnBackPressedListenerA instanceof MobileOrderOnBackPressedListener) {
            MobileOrderOnBackPressedListener mobileOrderOnBackPressedListener = mobileOrderOnBackPressedListenerA;
            if (mobileOrderOnBackPressedListener.registeredToBackPressedEvent()) {
                mobileOrderOnBackPressedListener.onBackPressed();
                return;
            }
            return;
        }
        MobileOrderFinderDetailsViewModel viewModel = getViewModel();
        boolean z = false;
        if (getIntent().hasExtra(LAUNCHED_FROM_ARRIVAL_WINDOW_ERROR_SCREEN_PARAM) && getIntent().getBooleanExtra(LAUNCHED_FROM_ARRIVAL_WINDOW_ERROR_SCREEN_PARAM, false)) {
            z = true;
        }
        viewModel.onBackPressed(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onCallToActionClicked(@Nullable j callToAction) {
        i arrivalWindowSectionItem = getArrivalWindowSectionItem();
        List listC = arrivalWindowSectionItem != null ? arrivalWindowSectionItem.c() : CollectionsKt.emptyList();
        boolean zIsNowBrickSelected = false;
        if (listC != null && !listC.isEmpty()) {
            zIsNowBrickSelected = OppDineArrivalWindowOrderUtils.isNowBrickSelected(((jo.j) listC.get(0)).getStartTime());
        }
        if ((callToAction instanceof MobileOrderViewMenuCTAModel) || (callToAction instanceof MobileOrderOrderFoodCTAModel)) {
            getViewModel().handleMobileOrderViewMenuCTAClick(this.finderItem, callToAction, zIsNowBrickSelected);
            return;
        }
        String str = this.orderFoodCtaText;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("orderFoodCtaText");
            str = null;
        }
        if (Intrinsics.areEqual(str, callToAction != null ? callToAction.text(this) : null)) {
            getViewModel().handleOrderFoodCTAAndNavigateToMenu(this.finderItem, zIsNowBrickSelected);
            return;
        }
        if (!Intrinsics.areEqual(getString(R.string.opp_view_menu), callToAction != null ? callToAction.text(this) : null)) {
            super.onCallToActionClicked(callToAction);
        } else {
            getViewModel().trackViewMenuCTA(this.finderItem);
            super.onCallToActionClicked(callToAction);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        OppDineActivityFinderDetailsFragmentContainerBinding oppDineActivityFinderDetailsFragmentContainerBindingInflate = OppDineActivityFinderDetailsFragmentContainerBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(oppDineActivityFinderDetailsFragmentContainerBindingInflate, "inflate(...)");
        this.binding = oppDineActivityFinderDetailsFragmentContainerBindingInflate;
        View view = null;
        if (oppDineActivityFinderDetailsFragmentContainerBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            oppDineActivityFinderDetailsFragmentContainerBindingInflate = null;
        }
        setContentView(oppDineActivityFinderDetailsFragmentContainerBindingInflate.getRoot());
        OppDineComponentProvider application = getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.opp.dine.di.OppDineComponentProvider");
        this.activitySubComponent = application.getOppDineComponent().mobileOrderFinderDetailsActivitySubcomponent().navigationProvider(this).build();
        dagger.android.a.a(this);
        String string = getString(R.string.opp_order_food);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this.orderFoodCtaText = string;
        x serializableExtra = getIntent().getSerializableExtra(FinderDetailsActivity.FACILITY_PARAM);
        this.finderItem = serializableExtra;
        if (serializableExtra != null) {
            getViewModel().trackRestaurantDetailsState(this.finderItem);
        } else {
            trackDeepLinkFacilityDetailsError();
        }
        OppDineActivityFinderDetailsFragmentContainerBinding oppDineActivityFinderDetailsFragmentContainerBinding = this.binding;
        if (oppDineActivityFinderDetailsFragmentContainerBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            oppDineActivityFinderDetailsFragmentContainerBinding = null;
        }
        View view2 = oppDineActivityFinderDetailsFragmentContainerBinding.oppDineArrivalWindow.oppDineArrivalWindowLoader;
        Intrinsics.checkNotNullExpressionValue(view2, "oppDineArrivalWindowLoader");
        this.arrivalWindowLoader = view2;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("arrivalWindowLoader");
        } else {
            view = view2;
        }
        view.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.opp.dine.mvvm.restaurant.presentation.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                MobileOrderFinderDetailsActivity.onCreate$lambda$0(view3);
            }
        });
        getSupportFragmentManager().m(new FragmentManager.o() { // from class: com.disney.wdpro.opp.dine.mvvm.restaurant.presentation.b
            public final void onBackStackChanged() {
                MobileOrderFinderDetailsActivity.onCreate$lambda$1(this.a);
            }
        });
        this.isDeepLink = getIntent().getBooleanExtra(DEEP_LINK_CONTEXT, false);
        this.isQrCode = getIntent().getBooleanExtra(DEEP_LINK_QR, false);
        getViewModel().sendFlagsDeepLink(this.isQrCode, this.isDeepLink);
        String stringExtra = getIntent().getStringExtra(COMPLETION_DEEP_LINK);
        this.completionDeepLink = stringExtra;
        if (stringExtra != null) {
            getViewModel().updateCompletionDeeplink(stringExtra);
        }
        ViewExtensionKt.setAsGone(getHeader());
        initObservers();
    }

    @Subscribe
    public final void onFinderItemResponse(@NotNull n.d finderItemEvent) {
        Intrinsics.checkNotNullParameter(finderItemEvent, "finderItemEvent");
        if (!finderItemEvent.isSuccess()) {
            trackDeepLinkFacilityDetailsError();
            return;
        }
        x xVar = (x) finderItemEvent.getPayload();
        this.finderItem = xVar;
        if (xVar != null) {
            getViewModel().checkAndScheduleArrivalWindowRefresh(xVar);
        }
    }

    public void onItemClicked(@Nullable NavigationEntry<?> navigationEntry, @Nullable g recyclerViewType) {
        super.onItemClicked(navigationEntry, recyclerViewType);
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.MobileOrderArrivalWindowErrorFragment.Listener
    public void onNavigateToMenuFromRecommendArrivalWindow() {
        getSupportFragmentManager().l1();
        getViewModel().scheduleArrivalWindowRefreshAfterResumed();
    }

    protected void onNewIntent(@NotNull Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        intent.putExtra(FinderDetailsActivity.DETAILS_CONTEXT_PARAM, (Serializable) FinderDetailsActivity.b.MOBILE_ORDER);
        intent.putExtra(FinderDetailsActivity.FACILITY_PARAM, (Serializable) this.finderItem);
        super.onNewIntent(intent);
    }

    protected void onPause() {
        super/*com.disney.wdpro.commons.d*/.onPause();
        if (this.finderDetailFragment != null) {
            getViewModel().isArrivalWindowFragmentAvailable().setValue(Boolean.FALSE);
        }
    }

    protected void onResume() {
        super/*com.disney.wdpro.commons.d*/.onResume();
        getViewModel().onStateLoaded();
        getViewModel().scheduleArrivalWindowRefreshAfterResumed();
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onResumeFragments() {
        super/*androidx.fragment.app.r*/.onResumeFragments();
        String str = ArrivalWindowErrorStateFragment.TAG;
        Intrinsics.checkNotNullExpressionValue(str, "TAG");
        if (isFragmentVisible(str)) {
            return;
        }
        if (this.finderDetailFragment == null) {
            com.disney.wdpro.facilityui.fragments.detail.n nVarO0 = getSupportFragmentManager().o0(com.disney.wdpro.facilityui.fragments.detail.n.TAG);
            this.finderDetailFragment = nVarO0 instanceof com.disney.wdpro.facilityui.fragments.detail.n ? nVarO0 : null;
        }
        if (this.finderDetailFragment != null) {
            getViewModel().isArrivalWindowFragmentAvailable().setValue(Boolean.TRUE);
        }
        x xVar = this.finderItem;
        if (xVar == null) {
            getFacilityUIManager().n(getIntent().getStringExtra(FACILITY_ID_PARAM));
        } else if (xVar != null) {
            getViewModel().checkAndScheduleArrivalWindowRefresh(xVar);
        }
    }

    public boolean overlapToolbar() {
        return true;
    }

    public final void scheduleFetchArrivalWindows() {
        updateArrivalWindows(new i((List) null, true, 0L));
        x xVar = this.finderItem;
        if (xVar != null) {
            getViewModel().requestArrivalWindows(xVar, true);
        }
    }

    public final void setArrivalWindowErrorStateSession(@NotNull ArrivalWindowErrorStateSession arrivalWindowErrorStateSession) {
        Intrinsics.checkNotNullParameter(arrivalWindowErrorStateSession, "<set-?>");
        this.arrivalWindowErrorStateSession = arrivalWindowErrorStateSession;
    }

    public final void setFacilityUIManager(@NotNull n nVar) {
        Intrinsics.checkNotNullParameter(nVar, "<set-?>");
        this.facilityUIManager = nVar;
    }

    public final void setViewModelFactory(@NotNull k<MobileOrderFinderDetailsViewModel> kVar) {
        Intrinsics.checkNotNullParameter(kVar, "<set-?>");
        this.viewModelFactory = kVar;
    }

    public final void updateArrivalWindows(@Nullable i arrivalWindowItem) {
        com.disney.wdpro.facilityui.fragments.detail.n nVar = this.finderDetailFragment;
        if (nVar == null) {
            return;
        }
        com.disney.wdpro.facilityui.fragments.detail.c cVarP0 = nVar != null ? nVar.p0() : null;
        if (cVarP0 == null || arrivalWindowItem == null) {
            return;
        }
        g gVarM = cVarP0.M(25031);
        i iVar = gVarM instanceof i ? (i) gVarM : null;
        if (iVar == null) {
            return;
        }
        iVar.f(arrivalWindowItem.c());
        iVar.e(arrivalWindowItem.b());
        iVar.d(arrivalWindowItem.a());
        cVarP0.notifySectionChanged(iVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void navigateToMenu(@Nullable FrozenArrivalWindow frozenArrivalWindow, boolean nowBrickSelected) {
        if (frozenArrivalWindow == null) {
            navigateToMenu(nowBrickSelected);
        } else {
            ((com.disney.wdpro.commons.d) this).navigator.o(OppDineActivity.createIntentNavigationToMenuList(this, this.finderItem, frozenArrivalWindow, new com.disney.wdpro.support.anim.c(), getParentActivityClass(), true, nowBrickSelected, this.isQrCode, this.isDeepLink, this.completionDeepLink));
        }
    }
}
