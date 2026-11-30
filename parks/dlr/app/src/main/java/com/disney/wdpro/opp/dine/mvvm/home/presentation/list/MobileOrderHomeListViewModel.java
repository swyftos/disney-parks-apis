package com.disney.wdpro.opp.dine.mvvm.home.presentation.list;

import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.k0;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.z;
import com.disney.wdpro.fnb.commons.geolocation.model.ContentModel;
import com.disney.wdpro.opp.dine.common.data.copy.MobileOrderCopyProvider;
import com.disney.wdpro.opp.dine.data.services.arrival.model.ArrivalWindowOffer;
import com.disney.wdpro.opp.dine.data.services.arrival.model.FreezeArrivalWindowResponseModel;
import com.disney.wdpro.opp.dine.monitoring.list.MobileOrderHomeListEventRecorder;
import com.disney.wdpro.opp.dine.monitoring.utils.LoadMenuErrorType;
import com.disney.wdpro.opp.dine.mvvm.arrival_window_error.domain.entity.ArrivalWindowErrorModel;
import com.disney.wdpro.opp.dine.mvvm.arrival_window_error.domain.entity.Offer;
import com.disney.wdpro.opp.dine.mvvm.core.di.MobileOrderLocationsRepositoryModule;
import com.disney.wdpro.opp.dine.mvvm.home.domain.entity.FreezeArrivalTimeWindowResponse;
import com.disney.wdpro.opp.dine.mvvm.home.domain.entity.MobileOrderFilterId;
import com.disney.wdpro.opp.dine.mvvm.home.domain.entity.MobileOrderListSectionResponse;
import com.disney.wdpro.opp.dine.mvvm.home.domain.entity.MobileOrderListToggle;
import com.disney.wdpro.opp.dine.mvvm.home.domain.entity.MobileOrderListToggleKt;
import com.disney.wdpro.opp.dine.mvvm.home.domain.entity.QuickFilterToggleModel;
import com.disney.wdpro.opp.dine.mvvm.home.domain.entity.QuickFilterToggleModelKt;
import com.disney.wdpro.opp.dine.mvvm.home.domain.entity.QuickFiltersModel;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.CompleteFiltersUseCase;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCase;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FreezeArrivalTimeWindowUseCase;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.GetQuickFiltersUseCase;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.MobileOrderHomeUseCases;
import com.disney.wdpro.opp.dine.mvvm.home.presentation.MobileOrderHomeActivity;
import com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.MobileOrderListSectionModel;
import com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.MobileOrderLocationCardModel;
import com.disney.wdpro.opp.dine.mvvm.home.presentation.list.navigation.MobileOrderHomeListNavigator;
import com.disney.wdpro.opp.dine.mvvm.home.reporting.list.MobileOrderHomeListAnalyticsManager;
import com.disney.wdpro.opp.dine.mvvm.menu.adapter.MenuCategoryHeaderDA;
import com.disney.wdpro.opp.dine.service.model.OppVnInitErrorType;
import com.disney.wdpro.opp.dine.ui.util.ArrivalWindowExtensionKt;
import com.disney.wdpro.opp.dine.util.TrackTimeAction;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ro.x;
import zm0.d0;
import zm0.s0;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000É\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001{\b\u0007\u0018\u0000 \u0082\u00012\u00020\u0001:\u0006\u0083\u0001\u0084\u0001\u0082\u0001B;\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J&\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00152\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017H\u0082@¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\u00122\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010$\u001a\u00020\u00122\u0006\u0010!\u001a\u00020 2\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b$\u0010%J%\u0010'\u001a\u00020\u00122\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b'\u0010(J\u0015\u0010)\u001a\b\u0012\u0004\u0012\u00020\u001c0\u0017H\u0002¢\u0006\u0004\b)\u0010*J\u001f\u0010,\u001a\u00020\u00122\u0006\u0010+\u001a\u00020\u001c2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b,\u0010-J\u001f\u00100\u001a\u00020\u00122\u0006\u0010.\u001a\u00020\u001c2\u0006\u0010/\u001a\u00020\u001cH\u0002¢\u0006\u0004\b0\u00101J'\u00104\u001a\u00020\u00122\u0006\u00103\u001a\u0002022\u0006\u0010.\u001a\u00020\u001c2\u0006\u0010/\u001a\u00020\u001cH\u0002¢\u0006\u0004\b4\u00105J\u001f\u00109\u001a\u0002082\u0006\u0010/\u001a\u00020\u001c2\u0006\u00107\u001a\u000206H\u0002¢\u0006\u0004\b9\u0010:J1\u0010>\u001a\u00020\u00122\b\b\u0002\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010;\u001a\u00020\u00152\u0006\u0010<\u001a\u00020\u00152\u0006\u0010=\u001a\u00020\u0015¢\u0006\u0004\b>\u0010?J\u0015\u0010B\u001a\u00020\u00122\u0006\u0010A\u001a\u00020@¢\u0006\u0004\bB\u0010CJ\u0015\u0010D\u001a\u00020\u00122\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\bD\u0010\u001fJ\u0015\u0010F\u001a\u00020\u00122\u0006\u0010E\u001a\u00020\u001c¢\u0006\u0004\bF\u0010\u001fJ\u001d\u0010G\u001a\u00020\u00122\u0006\u0010!\u001a\u00020 2\u0006\u0010#\u001a\u00020\"¢\u0006\u0004\bG\u0010%J\u0015\u0010J\u001a\u00020\u00122\u0006\u0010I\u001a\u00020H¢\u0006\u0004\bJ\u0010KJ\r\u0010L\u001a\u00020\u0012¢\u0006\u0004\bL\u0010MJ\r\u0010N\u001a\u00020\u0012¢\u0006\u0004\bN\u0010MJ\r\u0010O\u001a\u00020\u0012¢\u0006\u0004\bO\u0010MJ\r\u0010P\u001a\u00020\u0012¢\u0006\u0004\bP\u0010MJ\u001d\u0010S\u001a\u00020\u00122\u0006\u0010Q\u001a\u00020\u00152\u0006\u0010R\u001a\u00020\u001c¢\u0006\u0004\bS\u0010TJ\r\u0010U\u001a\u00020\u0012¢\u0006\u0004\bU\u0010MJ\r\u0010V\u001a\u00020\u0012¢\u0006\u0004\bV\u0010MJ\u001d\u0010Y\u001a\u00020\u00122\u0006\u0010X\u001a\u00020W2\u0006\u0010#\u001a\u00020\"¢\u0006\u0004\bY\u0010ZJ\u0017\u0010\\\u001a\u00020\u00122\u0006\u0010[\u001a\u00020\u0015H\u0007¢\u0006\u0004\b\\\u0010]R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010^R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010_R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010`R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010aR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010bR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010cR\u001a\u0010f\u001a\b\u0012\u0004\u0012\u00020e0d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bf\u0010gR\u001a\u0010j\u001a\b\u0012\u0004\u0012\u00020i0h8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bj\u0010kR\u001d\u0010m\u001a\b\u0012\u0004\u0012\u00020i0l8\u0006¢\u0006\f\n\u0004\bm\u0010n\u001a\u0004\bo\u0010pR0\u0010s\u001a\u0010\u0012\f\u0012\n r*\u0004\u0018\u00010\u00150\u00150q8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bs\u0010t\u001a\u0004\bs\u0010u\"\u0004\bv\u0010wR\u0016\u0010x\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bx\u0010yR\u0016\u0010z\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bz\u0010yR\u0016\u0010O\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010yR\u0016\u0010<\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010yR\u0016\u0010=\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010yR\u0014\u0010|\u001a\u00020{8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b|\u0010}R\u0019\u0010\u0081\u0001\u001a\b\u0012\u0004\u0012\u00020e0~8F¢\u0006\u0007\u001a\u0005\b\u007f\u0010\u0080\u0001¨\u0006\u0085\u0001"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/list/MobileOrderHomeListViewModel;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/opp/dine/mvvm/home/domain/use_case/MobileOrderHomeUseCases;", "useCases", "Lyp/b;", "dispatcherProvider", "Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/list/navigation/MobileOrderHomeListNavigator;", "navigator", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopyProvider;", "copyProvider", "Lcom/disney/wdpro/opp/dine/mvvm/home/reporting/list/MobileOrderHomeListAnalyticsManager;", "analyticsManager", "Lcom/disney/wdpro/opp/dine/monitoring/list/MobileOrderHomeListEventRecorder;", "listEventRecorder", "<init>", "(Lcom/disney/wdpro/opp/dine/mvvm/home/domain/use_case/MobileOrderHomeUseCases;Lyp/b;Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/list/navigation/MobileOrderHomeListNavigator;Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopyProvider;Lcom/disney/wdpro/opp/dine/mvvm/home/reporting/list/MobileOrderHomeListAnalyticsManager;Lcom/disney/wdpro/opp/dine/monitoring/list/MobileOrderHomeListEventRecorder;)V", "Lrp/e;", "errorScreenModel", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "updateErrorState", "(Lrp/e;)V", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "pageLoad", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/list/components/MobileOrderListSectionModel;", "sectionsList", "updateLoadedState", "(ZLjava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "idFilter", "trackActionFilterClick", "(Ljava/lang/String;)V", "Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/list/components/MobileOrderLocationCardModel;", "cardModel", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "position", "trackActionModuleClick", "(Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/list/components/MobileOrderLocationCardModel;I)V", "sections", "trackStateAsapOrSfl", "(Ljava/util/List;Z)V", "buildAffiliationsListForPreferences", "()Ljava/util/List;", "locationId", "trackArrivalWindowErrorState", "(Ljava/lang/String;Lrp/e;)V", "offerId", "facilityId", "recordLoadMenuBegin", "(Ljava/lang/String;Ljava/lang/String;)V", "Lcom/disney/wdpro/opp/dine/monitoring/utils/LoadMenuErrorType;", "errorType", "recordLoadMenuFailure", "(Lcom/disney/wdpro/opp/dine/monitoring/utils/LoadMenuErrorType;Ljava/lang/String;Ljava/lang/String;)V", "Lcom/disney/wdpro/opp/dine/mvvm/home/domain/entity/FreezeArrivalTimeWindowResponse;", "frozenArrivalWindow", "Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/domain/entity/ArrivalWindowErrorModel;", "buildRecommendArrivalWindowScreenModel", "(Ljava/lang/String;Lcom/disney/wdpro/opp/dine/mvvm/home/domain/entity/FreezeArrivalTimeWindowResponse;)Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/domain/entity/ArrivalWindowErrorModel;", "forceUpdate", "isDeeplink", "isQrCode", "fetchData", "(ZZZZ)V", "Lcom/disney/wdpro/fnb/commons/compose/ui/components/tabs/j;", "toggle", "onArrivalWindowListToggleSelected", "(Lcom/disney/wdpro/fnb/commons/compose/ui/components/tabs/j;)V", "onToggleQuickFilter", "id", "getFinderItem", "onArrivalWindowClicked", "Lcom/disney/wdpro/fnb/commons/compose/ui/components/filters/n;", "filter", "buildLocationValidatorContentOverride", "(Lcom/disney/wdpro/fnb/commons/compose/ui/components/filters/n;)V", "reloadList", "()V", "displayMapIcon", "restoreMapIconVisibility", "displayMapIconAfterAppResume", "expanded", "sectionName", "trackSectionExpandedOrCollapsed", "(ZLjava/lang/String;)V", "trackExpandMapAction", "trackUnavailableMapAction", "Lcom/disney/wdpro/fnb/commons/compose/ui/components/location/k0;", "model", "trackActionMediaGallery", "(Lcom/disney/wdpro/fnb/commons/compose/ui/components/location/k0;I)V", "showLoader", "updateLoadingState", "(Z)V", "Lcom/disney/wdpro/opp/dine/mvvm/home/domain/use_case/MobileOrderHomeUseCases;", "Lyp/b;", "Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/list/navigation/MobileOrderHomeListNavigator;", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopyProvider;", "Lcom/disney/wdpro/opp/dine/mvvm/home/reporting/list/MobileOrderHomeListAnalyticsManager;", "Lcom/disney/wdpro/opp/dine/monitoring/list/MobileOrderHomeListEventRecorder;", "Lcom/disney/wdpro/commons/livedata/b;", "Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/list/MobileOrderHomeListViewModel$MobileOrderHomeListEvent;", "homeListEventMutableLiveData", "Lcom/disney/wdpro/commons/livedata/b;", "Lzm0/d0;", "Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/list/MobileOrderHomeListViewModel$MobileOrderHomeState;", "_homeScreenState", "Lzm0/d0;", "Lkotlinx/coroutines/flow/StateFlow;", "homeScreenState", "Lkotlinx/coroutines/flow/StateFlow;", "getHomeScreenState", "()Lkotlinx/coroutines/flow/StateFlow;", "Landroidx/lifecycle/r0;", "kotlin.jvm.PlatformType", "isErrorScreen", "Landroidx/lifecycle/r0;", "()Landroidx/lifecycle/r0;", "setErrorScreen", "(Landroidx/lifecycle/r0;)V", "headerToggleSelected", "Z", "runMapIconFirstLaunchAnimation", "com/disney/wdpro/opp/dine/mvvm/home/presentation/list/MobileOrderHomeListViewModel$cardsActionListener$1", "cardsActionListener", "Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/list/MobileOrderHomeListViewModel$cardsActionListener$1;", "Landroidx/lifecycle/m0;", "getHomeListEvents", "()Landroidx/lifecycle/m0;", "homeListEvents", "Companion", "MobileOrderHomeListEvent", "MobileOrderHomeState", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMobileOrderHomeListViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MobileOrderHomeListViewModel.kt\ncom/disney/wdpro/opp/dine/mvvm/home/presentation/list/MobileOrderHomeListViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,464:1\n1563#2:465\n1634#2,3:466\n230#3,5:469\n230#3,5:478\n126#4:474\n153#4,3:475\n*S KotlinDebug\n*F\n+ 1 MobileOrderHomeListViewModel.kt\ncom/disney/wdpro/opp/dine/mvvm/home/presentation/list/MobileOrderHomeListViewModel\n*L\n75#1:465\n75#1:466,3\n126#1:469,5\n412#1:478,5\n365#1:474\n365#1:475,3\n*E\n"})
public final class MobileOrderHomeListViewModel extends r1 {

    @NotNull
    private static final String MO_LOCATIONS_PARAM = "MobileOrderLocations";

    @NotNull
    private final d0<MobileOrderHomeState> _homeScreenState;

    @NotNull
    private final MobileOrderHomeListAnalyticsManager analyticsManager;

    @NotNull
    private final MobileOrderHomeListViewModel$cardsActionListener$1 cardsActionListener;

    @NotNull
    private final MobileOrderCopyProvider copyProvider;

    @NotNull
    private final yp.b dispatcherProvider;
    private boolean headerToggleSelected;

    @NotNull
    private final com.disney.wdpro.commons.livedata.b<MobileOrderHomeListEvent> homeListEventMutableLiveData;

    @NotNull
    private final StateFlow<MobileOrderHomeState> homeScreenState;
    private boolean isDeeplink;

    @NotNull
    private r0<Boolean> isErrorScreen;
    private boolean isQrCode;

    @NotNull
    private final MobileOrderHomeListEventRecorder listEventRecorder;

    @NotNull
    private final MobileOrderHomeListNavigator navigator;
    private boolean restoreMapIconVisibility;
    private boolean runMapIconFirstLaunchAnimation;

    @NotNull
    private final MobileOrderHomeUseCases useCases;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0005\t\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/list/MobileOrderHomeListViewModel$MobileOrderHomeListEvent;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "()V", "LocationValidatorContent", "RecenterMapWidget", "DisplayMapIcon", "StoreAffiliations", "NavigateToFinder", "Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/list/MobileOrderHomeListViewModel$MobileOrderHomeListEvent$DisplayMapIcon;", "Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/list/MobileOrderHomeListViewModel$MobileOrderHomeListEvent$LocationValidatorContent;", "Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/list/MobileOrderHomeListViewModel$MobileOrderHomeListEvent$NavigateToFinder;", "Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/list/MobileOrderHomeListViewModel$MobileOrderHomeListEvent$RecenterMapWidget;", "Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/list/MobileOrderHomeListViewModel$MobileOrderHomeListEvent$StoreAffiliations;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class MobileOrderHomeListEvent {
        public static final int $stable = 0;

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/list/MobileOrderHomeListViewModel$MobileOrderHomeListEvent$DisplayMapIcon;", "Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/list/MobileOrderHomeListViewModel$MobileOrderHomeListEvent;", "firstLaunch", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "(Z)V", "getFirstLaunch", "()Z", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class DisplayMapIcon extends MobileOrderHomeListEvent {
            public static final int $stable = 0;
            private final boolean firstLaunch;

            public DisplayMapIcon(boolean z) {
                super(null);
                this.firstLaunch = z;
            }

            public final boolean getFirstLaunch() {
                return this.firstLaunch;
            }
        }

        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/list/MobileOrderHomeListViewModel$MobileOrderHomeListEvent$LocationValidatorContent;", "Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/list/MobileOrderHomeListViewModel$MobileOrderHomeListEvent;", "Lcom/disney/wdpro/fnb/commons/compose/ui/components/filters/n;", "filter", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "Lcom/disney/wdpro/fnb/commons/geolocation/model/ContentModel;", "content", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "header", "<init>", "(Lcom/disney/wdpro/fnb/commons/compose/ui/components/filters/n;Ljava/util/List;Ljava/lang/String;)V", "Lcom/disney/wdpro/fnb/commons/compose/ui/components/filters/n;", "getFilter", "()Lcom/disney/wdpro/fnb/commons/compose/ui/components/filters/n;", "Ljava/util/List;", "getContent", "()Ljava/util/List;", "Ljava/lang/String;", "getHeader", "()Ljava/lang/String;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class LocationValidatorContent extends MobileOrderHomeListEvent {
            public static final int $stable = 8;

            @NotNull
            private final List<ContentModel> content;

            @NotNull
            private final com.disney.wdpro.fnb.commons.compose.ui.components.filters.n filter;

            @NotNull
            private final String header;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public LocationValidatorContent(@NotNull com.disney.wdpro.fnb.commons.compose.ui.components.filters.n nVar, @NotNull List<ContentModel> list, @NotNull String str) {
                super(null);
                Intrinsics.checkNotNullParameter(nVar, "filter");
                Intrinsics.checkNotNullParameter(list, "content");
                Intrinsics.checkNotNullParameter(str, "header");
                this.filter = nVar;
                this.content = list;
                this.header = str;
            }

            @NotNull
            public final List<ContentModel> getContent() {
                return this.content;
            }

            @NotNull
            public final com.disney.wdpro.fnb.commons.compose.ui.components.filters.n getFilter() {
                return this.filter;
            }

            @NotNull
            public final String getHeader() {
                return this.header;
            }
        }

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/list/MobileOrderHomeListViewModel$MobileOrderHomeListEvent$NavigateToFinder;", "Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/list/MobileOrderHomeListViewModel$MobileOrderHomeListEvent;", "Lro/x;", "finderItem", "<init>", "(Lro/x;)V", "Lro/x;", "getFinderItem", "()Lro/x;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class NavigateToFinder extends MobileOrderHomeListEvent {
            public static final int $stable = 8;

            @NotNull
            private final x finderItem;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public NavigateToFinder(@NotNull x xVar) {
                super(null);
                Intrinsics.checkNotNullParameter(xVar, "finderItem");
                this.finderItem = xVar;
            }

            @NotNull
            public final x getFinderItem() {
                return this.finderItem;
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/list/MobileOrderHomeListViewModel$MobileOrderHomeListEvent$RecenterMapWidget;", "Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/list/MobileOrderHomeListViewModel$MobileOrderHomeListEvent;", "<init>", "()V", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class RecenterMapWidget extends MobileOrderHomeListEvent {
            public static final int $stable = 0;

            @NotNull
            public static final RecenterMapWidget INSTANCE = new RecenterMapWidget();

            private RecenterMapWidget() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/list/MobileOrderHomeListViewModel$MobileOrderHomeListEvent$StoreAffiliations;", "Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/list/MobileOrderHomeListViewModel$MobileOrderHomeListEvent;", "affiliations", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "(Ljava/util/List;)V", "getAffiliations", "()Ljava/util/List;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class StoreAffiliations extends MobileOrderHomeListEvent {
            public static final int $stable = 8;

            @NotNull
            private final List<String> affiliations;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public StoreAffiliations(@NotNull List<String> list) {
                super(null);
                Intrinsics.checkNotNullParameter(list, "affiliations");
                this.affiliations = list;
            }

            @NotNull
            public final List<String> getAffiliations() {
                return this.affiliations;
            }
        }

        public /* synthetic */ MobileOrderHomeListEvent(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private MobileOrderHomeListEvent() {
        }
    }

    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b2\b\u0087\b\u0018\u00002\u00020\u0001B\u009d\u0001\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u0005\u0012\b\b\u0002\u0010\r\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\t\u0012\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\t\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001aJ\u0010\u0010\u001c\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0016\u0010 \u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0003¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\"\u0010\u001dJ\u0010\u0010#\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b#\u0010\u001aJ\u0016\u0010$\u001a\b\u0012\u0004\u0012\u00020\u000e0\tHÆ\u0003¢\u0006\u0004\b$\u0010!J\u0016\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00100\tHÆ\u0003¢\u0006\u0004\b%\u0010!J\u0012\u0010&\u001a\u0004\u0018\u00010\u0012HÆ\u0003¢\u0006\u0004\b&\u0010'J\u0010\u0010(\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b(\u0010\u001aJ\u0010\u0010)\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b)\u0010\u001aJ\u0010\u0010*\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b*\u0010\u001aJ¦\u0001\u0010+\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\b\b\u0002\u0010\f\u001a\u00020\u00052\b\b\u0002\u0010\r\u001a\u00020\u00022\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\t2\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\t2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0014\u001a\u00020\u00022\b\b\u0002\u0010\u0015\u001a\u00020\u00022\b\b\u0002\u0010\u0016\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b+\u0010,J\u0010\u0010-\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b-\u0010\u001aJ\u0010\u0010.\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b.\u0010\u001dJ\u001a\u00100\u001a\u00020\u00072\b\u0010/\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b0\u00101R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u00102\u001a\u0004\b3\u0010\u001aR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u00102\u001a\u0004\b4\u0010\u001aR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u00105\u001a\u0004\b6\u0010\u001dR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u00107\u001a\u0004\b8\u0010\u001fR\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0006¢\u0006\f\n\u0004\b\u000b\u00109\u001a\u0004\b:\u0010!R\u0017\u0010\f\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\f\u00105\u001a\u0004\b;\u0010\u001dR\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u00102\u001a\u0004\b<\u0010\u001aR\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\t8\u0006¢\u0006\f\n\u0004\b\u000f\u00109\u001a\u0004\b=\u0010!R\u001d\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\t8\u0006¢\u0006\f\n\u0004\b\u0011\u00109\u001a\u0004\b>\u0010!R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006¢\u0006\f\n\u0004\b\u0013\u0010?\u001a\u0004\b@\u0010'R\u0017\u0010\u0014\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u00102\u001a\u0004\bA\u0010\u001aR\u0017\u0010\u0015\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u00102\u001a\u0004\bB\u0010\u001aR\u0017\u0010\u0016\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u00102\u001a\u0004\bC\u0010\u001a¨\u0006D"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/list/MobileOrderHomeListViewModel$MobileOrderHomeState;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "screenTitle", "screenSubtitle", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "appBarIcon", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "loading", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "Lcom/disney/wdpro/fnb/commons/compose/ui/components/tabs/j;", "arrivalWindowToggles", "arrivalWindowToggleSelected", "quickFiltersText", "Lcom/disney/wdpro/fnb/commons/compose/ui/components/filters/n;", "quickFilterOptions", "Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/list/components/MobileOrderListSectionModel;", "sections", "Lrp/e;", "errorScreenModel", "screenTitleContentDescription", "screenSubtitleContentDescription", "appBarIconContentDescription", "<init>", "(Ljava/lang/String;Ljava/lang/String;IZLjava/util/List;ILjava/lang/String;Ljava/util/List;Ljava/util/List;Lrp/e;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()I", "component4", "()Z", "component5", "()Ljava/util/List;", "component6", "component7", "component8", "component9", "component10", "()Lrp/e;", "component11", "component12", "component13", "copy", "(Ljava/lang/String;Ljava/lang/String;IZLjava/util/List;ILjava/lang/String;Ljava/util/List;Ljava/util/List;Lrp/e;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/list/MobileOrderHomeListViewModel$MobileOrderHomeState;", "toString", "hashCode", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getScreenTitle", "getScreenSubtitle", "I", "getAppBarIcon", "Z", "getLoading", "Ljava/util/List;", "getArrivalWindowToggles", "getArrivalWindowToggleSelected", "getQuickFiltersText", "getQuickFilterOptions", "getSections", "Lrp/e;", "getErrorScreenModel", "getScreenTitleContentDescription", "getScreenSubtitleContentDescription", "getAppBarIconContentDescription", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class MobileOrderHomeState {
        public static final int $stable = 8;
        private final int appBarIcon;

        @NotNull
        private final String appBarIconContentDescription;
        private final int arrivalWindowToggleSelected;

        @NotNull
        private final List<com.disney.wdpro.fnb.commons.compose.ui.components.tabs.j> arrivalWindowToggles;

        @Nullable
        private final rp.e errorScreenModel;
        private final boolean loading;

        @NotNull
        private final List<com.disney.wdpro.fnb.commons.compose.ui.components.filters.n> quickFilterOptions;

        @NotNull
        private final String quickFiltersText;

        @NotNull
        private final String screenSubtitle;

        @NotNull
        private final String screenSubtitleContentDescription;

        @NotNull
        private final String screenTitle;

        @NotNull
        private final String screenTitleContentDescription;

        @NotNull
        private final List<MobileOrderListSectionModel> sections;

        public MobileOrderHomeState() {
            this(null, null, 0, false, null, 0, null, null, null, null, null, null, null, 8191, null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ MobileOrderHomeState copy$default(MobileOrderHomeState mobileOrderHomeState, String str, String str2, int i, boolean z, List list, int i2, String str3, List list2, List list3, rp.e eVar, String str4, String str5, String str6, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                str = mobileOrderHomeState.screenTitle;
            }
            return mobileOrderHomeState.copy(str, (i3 & 2) != 0 ? mobileOrderHomeState.screenSubtitle : str2, (i3 & 4) != 0 ? mobileOrderHomeState.appBarIcon : i, (i3 & 8) != 0 ? mobileOrderHomeState.loading : z, (i3 & 16) != 0 ? mobileOrderHomeState.arrivalWindowToggles : list, (i3 & 32) != 0 ? mobileOrderHomeState.arrivalWindowToggleSelected : i2, (i3 & 64) != 0 ? mobileOrderHomeState.quickFiltersText : str3, (i3 & 128) != 0 ? mobileOrderHomeState.quickFilterOptions : list2, (i3 & 256) != 0 ? mobileOrderHomeState.sections : list3, (i3 & 512) != 0 ? mobileOrderHomeState.errorScreenModel : eVar, (i3 & 1024) != 0 ? mobileOrderHomeState.screenTitleContentDescription : str4, (i3 & 2048) != 0 ? mobileOrderHomeState.screenSubtitleContentDescription : str5, (i3 & 4096) != 0 ? mobileOrderHomeState.appBarIconContentDescription : str6);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getScreenTitle() {
            return this.screenTitle;
        }

        @Nullable
        /* JADX INFO: renamed from: component10, reason: from getter */
        public final rp.e getErrorScreenModel() {
            return this.errorScreenModel;
        }

        @NotNull
        /* JADX INFO: renamed from: component11, reason: from getter */
        public final String getScreenTitleContentDescription() {
            return this.screenTitleContentDescription;
        }

        @NotNull
        /* JADX INFO: renamed from: component12, reason: from getter */
        public final String getScreenSubtitleContentDescription() {
            return this.screenSubtitleContentDescription;
        }

        @NotNull
        /* JADX INFO: renamed from: component13, reason: from getter */
        public final String getAppBarIconContentDescription() {
            return this.appBarIconContentDescription;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getScreenSubtitle() {
            return this.screenSubtitle;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getAppBarIcon() {
            return this.appBarIcon;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final boolean getLoading() {
            return this.loading;
        }

        @NotNull
        public final List<com.disney.wdpro.fnb.commons.compose.ui.components.tabs.j> component5() {
            return this.arrivalWindowToggles;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final int getArrivalWindowToggleSelected() {
            return this.arrivalWindowToggleSelected;
        }

        @NotNull
        /* JADX INFO: renamed from: component7, reason: from getter */
        public final String getQuickFiltersText() {
            return this.quickFiltersText;
        }

        @NotNull
        public final List<com.disney.wdpro.fnb.commons.compose.ui.components.filters.n> component8() {
            return this.quickFilterOptions;
        }

        @NotNull
        public final List<MobileOrderListSectionModel> component9() {
            return this.sections;
        }

        @NotNull
        public final MobileOrderHomeState copy(@NotNull String screenTitle, @NotNull String screenSubtitle, int appBarIcon, boolean loading, @NotNull List<com.disney.wdpro.fnb.commons.compose.ui.components.tabs.j> arrivalWindowToggles, int arrivalWindowToggleSelected, @NotNull String quickFiltersText, @NotNull List<com.disney.wdpro.fnb.commons.compose.ui.components.filters.n> quickFilterOptions, @NotNull List<MobileOrderListSectionModel> sections, @Nullable rp.e errorScreenModel, @NotNull String screenTitleContentDescription, @NotNull String screenSubtitleContentDescription, @NotNull String appBarIconContentDescription) {
            Intrinsics.checkNotNullParameter(screenTitle, "screenTitle");
            Intrinsics.checkNotNullParameter(screenSubtitle, "screenSubtitle");
            Intrinsics.checkNotNullParameter(arrivalWindowToggles, "arrivalWindowToggles");
            Intrinsics.checkNotNullParameter(quickFiltersText, "quickFiltersText");
            Intrinsics.checkNotNullParameter(quickFilterOptions, "quickFilterOptions");
            Intrinsics.checkNotNullParameter(sections, "sections");
            Intrinsics.checkNotNullParameter(screenTitleContentDescription, "screenTitleContentDescription");
            Intrinsics.checkNotNullParameter(screenSubtitleContentDescription, "screenSubtitleContentDescription");
            Intrinsics.checkNotNullParameter(appBarIconContentDescription, "appBarIconContentDescription");
            return new MobileOrderHomeState(screenTitle, screenSubtitle, appBarIcon, loading, arrivalWindowToggles, arrivalWindowToggleSelected, quickFiltersText, quickFilterOptions, sections, errorScreenModel, screenTitleContentDescription, screenSubtitleContentDescription, appBarIconContentDescription);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MobileOrderHomeState)) {
                return false;
            }
            MobileOrderHomeState mobileOrderHomeState = (MobileOrderHomeState) other;
            return Intrinsics.areEqual(this.screenTitle, mobileOrderHomeState.screenTitle) && Intrinsics.areEqual(this.screenSubtitle, mobileOrderHomeState.screenSubtitle) && this.appBarIcon == mobileOrderHomeState.appBarIcon && this.loading == mobileOrderHomeState.loading && Intrinsics.areEqual(this.arrivalWindowToggles, mobileOrderHomeState.arrivalWindowToggles) && this.arrivalWindowToggleSelected == mobileOrderHomeState.arrivalWindowToggleSelected && Intrinsics.areEqual(this.quickFiltersText, mobileOrderHomeState.quickFiltersText) && Intrinsics.areEqual(this.quickFilterOptions, mobileOrderHomeState.quickFilterOptions) && Intrinsics.areEqual(this.sections, mobileOrderHomeState.sections) && Intrinsics.areEqual(this.errorScreenModel, mobileOrderHomeState.errorScreenModel) && Intrinsics.areEqual(this.screenTitleContentDescription, mobileOrderHomeState.screenTitleContentDescription) && Intrinsics.areEqual(this.screenSubtitleContentDescription, mobileOrderHomeState.screenSubtitleContentDescription) && Intrinsics.areEqual(this.appBarIconContentDescription, mobileOrderHomeState.appBarIconContentDescription);
        }

        public final int getAppBarIcon() {
            return this.appBarIcon;
        }

        @NotNull
        public final String getAppBarIconContentDescription() {
            return this.appBarIconContentDescription;
        }

        public final int getArrivalWindowToggleSelected() {
            return this.arrivalWindowToggleSelected;
        }

        @NotNull
        public final List<com.disney.wdpro.fnb.commons.compose.ui.components.tabs.j> getArrivalWindowToggles() {
            return this.arrivalWindowToggles;
        }

        @Nullable
        public final rp.e getErrorScreenModel() {
            return this.errorScreenModel;
        }

        public final boolean getLoading() {
            return this.loading;
        }

        @NotNull
        public final List<com.disney.wdpro.fnb.commons.compose.ui.components.filters.n> getQuickFilterOptions() {
            return this.quickFilterOptions;
        }

        @NotNull
        public final String getQuickFiltersText() {
            return this.quickFiltersText;
        }

        @NotNull
        public final String getScreenSubtitle() {
            return this.screenSubtitle;
        }

        @NotNull
        public final String getScreenSubtitleContentDescription() {
            return this.screenSubtitleContentDescription;
        }

        @NotNull
        public final String getScreenTitle() {
            return this.screenTitle;
        }

        @NotNull
        public final String getScreenTitleContentDescription() {
            return this.screenTitleContentDescription;
        }

        @NotNull
        public final List<MobileOrderListSectionModel> getSections() {
            return this.sections;
        }

        public int hashCode() {
            int iHashCode = ((((((((((((((((this.screenTitle.hashCode() * 31) + this.screenSubtitle.hashCode()) * 31) + Integer.hashCode(this.appBarIcon)) * 31) + Boolean.hashCode(this.loading)) * 31) + this.arrivalWindowToggles.hashCode()) * 31) + Integer.hashCode(this.arrivalWindowToggleSelected)) * 31) + this.quickFiltersText.hashCode()) * 31) + this.quickFilterOptions.hashCode()) * 31) + this.sections.hashCode()) * 31;
            rp.e eVar = this.errorScreenModel;
            return ((((((iHashCode + (eVar == null ? 0 : eVar.hashCode())) * 31) + this.screenTitleContentDescription.hashCode()) * 31) + this.screenSubtitleContentDescription.hashCode()) * 31) + this.appBarIconContentDescription.hashCode();
        }

        @NotNull
        public String toString() {
            return "MobileOrderHomeState(screenTitle=" + this.screenTitle + ", screenSubtitle=" + this.screenSubtitle + ", appBarIcon=" + this.appBarIcon + ", loading=" + this.loading + ", arrivalWindowToggles=" + this.arrivalWindowToggles + ", arrivalWindowToggleSelected=" + this.arrivalWindowToggleSelected + ", quickFiltersText=" + this.quickFiltersText + ", quickFilterOptions=" + this.quickFilterOptions + ", sections=" + this.sections + ", errorScreenModel=" + this.errorScreenModel + ", screenTitleContentDescription=" + this.screenTitleContentDescription + ", screenSubtitleContentDescription=" + this.screenSubtitleContentDescription + ", appBarIconContentDescription=" + this.appBarIconContentDescription + ")";
        }

        public MobileOrderHomeState(@NotNull String str, @NotNull String str2, int i, boolean z, @NotNull List<com.disney.wdpro.fnb.commons.compose.ui.components.tabs.j> list, int i2, @NotNull String str3, @NotNull List<com.disney.wdpro.fnb.commons.compose.ui.components.filters.n> list2, @NotNull List<MobileOrderListSectionModel> list3, @Nullable rp.e eVar, @NotNull String str4, @NotNull String str5, @NotNull String str6) {
            Intrinsics.checkNotNullParameter(str, "screenTitle");
            Intrinsics.checkNotNullParameter(str2, "screenSubtitle");
            Intrinsics.checkNotNullParameter(list, "arrivalWindowToggles");
            Intrinsics.checkNotNullParameter(str3, "quickFiltersText");
            Intrinsics.checkNotNullParameter(list2, "quickFilterOptions");
            Intrinsics.checkNotNullParameter(list3, "sections");
            Intrinsics.checkNotNullParameter(str4, "screenTitleContentDescription");
            Intrinsics.checkNotNullParameter(str5, "screenSubtitleContentDescription");
            Intrinsics.checkNotNullParameter(str6, "appBarIconContentDescription");
            this.screenTitle = str;
            this.screenSubtitle = str2;
            this.appBarIcon = i;
            this.loading = z;
            this.arrivalWindowToggles = list;
            this.arrivalWindowToggleSelected = i2;
            this.quickFiltersText = str3;
            this.quickFilterOptions = list2;
            this.sections = list3;
            this.errorScreenModel = eVar;
            this.screenTitleContentDescription = str4;
            this.screenSubtitleContentDescription = str5;
            this.appBarIconContentDescription = str6;
        }

        public /* synthetic */ MobileOrderHomeState(String str, String str2, int i, boolean z, List list, int i2, String str3, List list2, List list3, rp.e eVar, String str4, String str5, String str6, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this((i3 & 1) != 0 ? FetchHomeLocationsUseCaseImpl.EMPTY_STRING : str, (i3 & 2) != 0 ? FetchHomeLocationsUseCaseImpl.EMPTY_STRING : str2, (i3 & 4) != 0 ? 58174 : i, (i3 & 8) != 0 ? true : z, (i3 & 16) != 0 ? CollectionsKt.emptyList() : list, (i3 & 32) != 0 ? 0 : i2, (i3 & 64) != 0 ? FetchHomeLocationsUseCaseImpl.EMPTY_STRING : str3, (i3 & 128) != 0 ? CollectionsKt.emptyList() : list2, (i3 & 256) != 0 ? CollectionsKt.emptyList() : list3, (i3 & 512) != 0 ? null : eVar, (i3 & 1024) != 0 ? FetchHomeLocationsUseCaseImpl.EMPTY_STRING : str4, (i3 & 2048) != 0 ? FetchHomeLocationsUseCaseImpl.EMPTY_STRING : str5, (i3 & 4096) != 0 ? FetchHomeLocationsUseCaseImpl.EMPTY_STRING : str6);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.MobileOrderHomeListViewModel$fetchData$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.opp.dine.mvvm.home.presentation.list.MobileOrderHomeListViewModel$fetchData$1", f = "MobileOrderHomeListViewModel.kt", i = {1, 2}, l = {109, 113, 117}, m = "invokeSuspend", n = {"listSectionResponse", "listSectionResponse"}, s = {"L$0", "L$0"}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $forceUpdate;
        final /* synthetic */ boolean $pageLoad;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(boolean z, boolean z2, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$forceUpdate = z;
            this.$pageLoad = z2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MobileOrderHomeListViewModel.this.new AnonymousClass1(this.$forceUpdate, this.$pageLoad, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:20:0x0078  */
        /* JADX WARN: Code duplicated, block: B:21:0x007e  */
        /* JADX WARN: Code restructure failed: missing block: B:22:0x0092, code lost:
        
            if (r7.updateLoadedState(r3, r4, r6) == r0) goto L23;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            MobileOrderListSectionResponse mobileOrderListSectionResponse;
            rp.e errorScreenModel;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MobileOrderHomeListViewModel.this.updateLoadingState(true);
                FetchHomeLocationsUseCase fetchListLocationsUseCase = MobileOrderHomeListViewModel.this.useCases.getFetchListLocationsUseCase();
                MobileOrderHomeListViewModel$cardsActionListener$1 mobileOrderHomeListViewModel$cardsActionListener$1 = MobileOrderHomeListViewModel.this.cardsActionListener;
                boolean z = this.$forceUpdate;
                this.label = 1;
                obj = fetchListLocationsUseCase.getList(mobileOrderHomeListViewModel$cardsActionListener$1, z, this);
                if (obj != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else if (i == 2) {
                mobileOrderListSectionResponse = (MobileOrderListSectionResponse) this.L$0;
                ResultKt.throwOnFailure(obj);
                MobileOrderHomeListViewModel.this.analyticsManager.endTimeTracking();
                errorScreenModel = mobileOrderListSectionResponse.getErrorScreenModel();
                if (errorScreenModel != null) {
                    MobileOrderHomeListViewModel.this.updateErrorState(errorScreenModel);
                } else {
                    MobileOrderHomeListViewModel mobileOrderHomeListViewModel = MobileOrderHomeListViewModel.this;
                    boolean z2 = this.$pageLoad;
                    List<MobileOrderListSectionModel> successfulResponseModel = mobileOrderListSectionResponse.getSuccessfulResponseModel();
                    this.L$0 = SpillingKt.nullOutSpilledVariable(mobileOrderListSectionResponse);
                    this.label = 3;
                }
            } else {
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
            mobileOrderListSectionResponse = (MobileOrderListSectionResponse) obj;
            CompleteFiltersUseCase completeFiltersUseCase = MobileOrderHomeListViewModel.this.useCases.getCompleteFiltersUseCase();
            this.L$0 = mobileOrderListSectionResponse;
            this.label = 2;
            if (completeFiltersUseCase.invoke(this) != coroutine_suspended) {
                MobileOrderHomeListViewModel.this.analyticsManager.endTimeTracking();
                errorScreenModel = mobileOrderListSectionResponse.getErrorScreenModel();
                if (errorScreenModel != null) {
                    MobileOrderHomeListViewModel.this.updateErrorState(errorScreenModel);
                } else {
                    MobileOrderHomeListViewModel mobileOrderHomeListViewModel2 = MobileOrderHomeListViewModel.this;
                    boolean z3 = this.$pageLoad;
                    List<MobileOrderListSectionModel> successfulResponseModel2 = mobileOrderListSectionResponse.getSuccessfulResponseModel();
                    this.L$0 = SpillingKt.nullOutSpilledVariable(mobileOrderListSectionResponse);
                    this.label = 3;
                }
                return Unit.INSTANCE;
            }
            return coroutine_suspended;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.MobileOrderHomeListViewModel$onArrivalWindowClicked$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.opp.dine.mvvm.home.presentation.list.MobileOrderHomeListViewModel$onArrivalWindowClicked$1", f = "MobileOrderHomeListViewModel.kt", i = {0}, l = {186}, m = "invokeSuspend", n = {"facilityId"}, s = {"L$0"}, v = 1)
    static final class C00391 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ z $arrivalWindow;
        final /* synthetic */ MobileOrderLocationCardModel $cardModel;
        final /* synthetic */ Pair<String, String> $freezeData;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00391(Pair<String, String> pair, z zVar, MobileOrderLocationCardModel mobileOrderLocationCardModel, Continuation<? super C00391> continuation) {
            super(2, continuation);
            this.$freezeData = pair;
            this.$arrivalWindow = zVar;
            this.$cardModel = mobileOrderLocationCardModel;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0(MobileOrderHomeListViewModel mobileOrderHomeListViewModel) {
            mobileOrderHomeListViewModel.isErrorScreen().postValue(Boolean.FALSE);
            MobileOrderHomeListViewModel.fetchData$default(mobileOrderHomeListViewModel, false, true, mobileOrderHomeListViewModel.isDeeplink, mobileOrderHomeListViewModel.isQrCode, 1, null);
            return Unit.INSTANCE;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MobileOrderHomeListViewModel.this.new C00391(this.$freezeData, this.$arrivalWindow, this.$cardModel, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            C00391 c00391;
            String str;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MobileOrderHomeListViewModel.this.updateLoadingState(true);
                MobileOrderHomeListViewModel.this.analyticsManager.startTimeTracking(TrackTimeAction.selectArrivalWindow);
                String str2 = (String) this.$freezeData.getSecond();
                FreezeArrivalTimeWindowUseCase freezeArrivalTimeWindowUseCase = MobileOrderHomeListViewModel.this.useCases.getFreezeArrivalTimeWindowUseCase();
                String str3 = (String) this.$freezeData.getFirst();
                boolean zIsNowBrickSelected = com.disney.wdpro.opp.dine.mvvm.home.domain.location.z.isNowBrickSelected(this.$arrivalWindow);
                final MobileOrderHomeListViewModel mobileOrderHomeListViewModel = MobileOrderHomeListViewModel.this;
                Function0<Unit> function0 = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.t
                    public final Object invoke() {
                        return MobileOrderHomeListViewModel.C00391.invokeSuspend$lambda$0(mobileOrderHomeListViewModel);
                    }
                };
                this.L$0 = str2;
                this.label = 1;
                c00391 = this;
                obj = freezeArrivalTimeWindowUseCase.invoke(str3, str2, zIsNowBrickSelected, function0, c00391);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                str = str2;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str = (String) this.L$0;
                ResultKt.throwOnFailure(obj);
                c00391 = this;
            }
            FreezeArrivalTimeWindowResponse freezeArrivalTimeWindowResponse = (FreezeArrivalTimeWindowResponse) obj;
            MobileOrderHomeListViewModel.this.analyticsManager.endTimeTracking();
            if (freezeArrivalTimeWindowResponse.getSuccessfulResponseModel() != null) {
                if (ArrivalWindowExtensionKt.isRecommendedArrivalWindow(freezeArrivalTimeWindowResponse.getSuccessfulResponseModel())) {
                    MobileOrderHomeListViewModel.this.updateLoadingState(false);
                    MobileOrderHomeListViewModel.this.navigator.toArrivalWindowErrorScreen(MobileOrderHomeListViewModel.this.buildRecommendArrivalWindowScreenModel(str, freezeArrivalTimeWindowResponse));
                } else {
                    MobileOrderHomeListViewModel.this.recordLoadMenuBegin((String) c00391.$freezeData.getFirst(), (String) c00391.$freezeData.getSecond());
                    x finderItem = MobileOrderHomeListViewModel.this.useCases.getFetchListLocationsUseCase().getFinderItem(str);
                    if (finderItem != null) {
                        MobileOrderHomeListViewModel mobileOrderHomeListViewModel2 = MobileOrderHomeListViewModel.this;
                        mobileOrderHomeListViewModel2.navigator.toMenuScreen(freezeArrivalTimeWindowResponse, finderItem, mobileOrderHomeListViewModel2.isDeeplink, mobileOrderHomeListViewModel2.isQrCode);
                    }
                    MobileOrderHomeListViewModel.this.isErrorScreen().postValue(Boxing.boxBoolean(false));
                    MobileOrderHomeListViewModel.this.updateLoadingState(false);
                }
            } else if (freezeArrivalTimeWindowResponse.isMaxOrderBookingError()) {
                MobileOrderHomeListViewModel.this.recordLoadMenuFailure(LoadMenuErrorType.MaxOrders, (String) c00391.$freezeData.getFirst(), (String) c00391.$freezeData.getSecond());
                MobileOrderHomeListViewModel.this.navigator.toOrderLimitReachedFragment();
            } else if (freezeArrivalTimeWindowResponse.getErrorScreenModel() != null) {
                MobileOrderHomeListViewModel.this.trackArrivalWindowErrorState(c00391.$cardModel.getLocationDetailCardModel().b(), freezeArrivalTimeWindowResponse.getErrorScreenModel());
                MobileOrderHomeListViewModel.this.recordLoadMenuFailure(LoadMenuErrorType.OfferUnavailable, (String) c00391.$freezeData.getFirst(), (String) c00391.$freezeData.getSecond());
                MobileOrderHomeListViewModel.this.updateLoadingState(false);
                MobileOrderHomeListViewModel.this.navigator.toArrivalWindowErrorScreen(MobileOrderHomeListViewModel.this.buildRecommendArrivalWindowScreenModel(str, freezeArrivalTimeWindowResponse));
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.MobileOrderHomeListViewModel$reloadList$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.opp.dine.mvvm.home.presentation.list.MobileOrderHomeListViewModel$reloadList$1", f = "MobileOrderHomeListViewModel.kt", i = {}, l = {276}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nMobileOrderHomeListViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MobileOrderHomeListViewModel.kt\ncom/disney/wdpro/opp/dine/mvvm/home/presentation/list/MobileOrderHomeListViewModel$reloadList$1\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n*L\n1#1,464:1\n230#2,5:465\n230#2,5:470\n*S KotlinDebug\n*F\n+ 1 MobileOrderHomeListViewModel.kt\ncom/disney/wdpro/opp/dine/mvvm/home/presentation/list/MobileOrderHomeListViewModel$reloadList$1\n*L\n275#1:465,5\n278#1:470,5\n*E\n"})
    static final class C00401 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        C00401(Continuation<? super C00401> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MobileOrderHomeListViewModel.this.new C00401(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object value;
            Object objUpdateListSort;
            Object value2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (!((MobileOrderHomeState) MobileOrderHomeListViewModel.this._homeScreenState.getValue()).getLoading()) {
                    MobileOrderHomeListViewModel.this.updateLoadingState(true);
                    d0 d0Var = MobileOrderHomeListViewModel.this._homeScreenState;
                    do {
                        value = d0Var.getValue();
                    } while (!d0Var.b(value, MobileOrderHomeState.copy$default((MobileOrderHomeState) value, null, null, 0, false, null, 0, null, null, CollectionsKt.emptyList(), null, null, null, null, 7935, null)));
                    FetchHomeLocationsUseCase fetchListLocationsUseCase = MobileOrderHomeListViewModel.this.useCases.getFetchListLocationsUseCase();
                    this.label = 1;
                    objUpdateListSort = fetchListLocationsUseCase.updateListSort(this);
                    if (objUpdateListSort == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return Unit.INSTANCE;
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            objUpdateListSort = obj;
            List list = (List) objUpdateListSort;
            MobileOrderHomeListViewModel.this.updateLoadingState(false);
            d0 d0Var2 = MobileOrderHomeListViewModel.this._homeScreenState;
            do {
                value2 = d0Var2.getValue();
            } while (!d0Var2.b(value2, MobileOrderHomeState.copy$default((MobileOrderHomeState) value2, null, null, 0, false, null, 0, null, null, list, null, null, null, null, 7935, null)));
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.MobileOrderHomeListViewModel$updateLoadedState$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.opp.dine.mvvm.home.presentation.list.MobileOrderHomeListViewModel", f = "MobileOrderHomeListViewModel.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 1}, l = {140, 141}, m = "updateLoadedState", n = {"sectionsList", "quickFilters", "toggles", "pageLoad", "sectionsList", "quickFilters", "toggles", "sections", "pageLoad"}, s = {"L$0", "L$1", "L$2", "Z$0", "L$0", "L$1", "L$2", "L$3", "Z$0"}, v = 1)
    static final class C00411 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C00411(Continuation<? super C00411> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MobileOrderHomeListViewModel.this.updateLoadedState(false, null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.MobileOrderHomeListViewModel$updateLoadedState$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.opp.dine.mvvm.home.presentation.list.MobileOrderHomeListViewModel$updateLoadedState$2", f = "MobileOrderHomeListViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nMobileOrderHomeListViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MobileOrderHomeListViewModel.kt\ncom/disney/wdpro/opp/dine/mvvm/home/presentation/list/MobileOrderHomeListViewModel$updateLoadedState$2\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,464:1\n230#2,3:465\n233#2,2:483\n1563#3:468\n1634#3,3:469\n360#3,7:472\n1563#3:479\n1634#3,3:480\n*S KotlinDebug\n*F\n+ 1 MobileOrderHomeListViewModel.kt\ncom/disney/wdpro/opp/dine/mvvm/home/presentation/list/MobileOrderHomeListViewModel$updateLoadedState$2\n*L\n144#1:465,3\n144#1:483,2\n148#1:468\n148#1:469,3\n149#1:472,7\n151#1:479\n151#1:480,3\n*E\n"})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $pageLoad;
        final /* synthetic */ QuickFiltersModel $quickFilters;
        final /* synthetic */ List<MobileOrderListSectionModel> $sections;
        final /* synthetic */ List<MobileOrderListToggle> $toggles;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(List<MobileOrderListSectionModel> list, boolean z, QuickFiltersModel quickFiltersModel, List<MobileOrderListToggle> list2, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$sections = list;
            this.$pageLoad = z;
            this.$quickFilters = quickFiltersModel;
            this.$toggles = list2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MobileOrderHomeListViewModel.this.new AnonymousClass2(this.$sections, this.$pageLoad, this.$quickFilters, this.$toggles, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object value;
            MobileOrderHomeState mobileOrderHomeState;
            String quickFiltersText;
            ArrayList arrayList;
            int i;
            ArrayList arrayList2;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            MobileOrderHomeListViewModel.this.trackStateAsapOrSfl(this.$sections, this.$pageLoad);
            MobileOrderHomeListViewModel.this.homeListEventMutableLiveData.setValue(MobileOrderHomeListEvent.RecenterMapWidget.INSTANCE);
            d0 d0Var = MobileOrderHomeListViewModel.this._homeScreenState;
            QuickFiltersModel quickFiltersModel = this.$quickFilters;
            List<MobileOrderListToggle> list = this.$toggles;
            List<MobileOrderListSectionModel> list2 = this.$sections;
            do {
                value = d0Var.getValue();
                mobileOrderHomeState = (MobileOrderHomeState) value;
                quickFiltersText = quickFiltersModel.getQuickFiltersText();
                List<QuickFilterToggleModel> quickFiltersOptions = quickFiltersModel.getQuickFiltersOptions();
                arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(quickFiltersOptions, 10));
                Iterator<T> it = quickFiltersOptions.iterator();
                while (it.hasNext()) {
                    arrayList.add(QuickFilterToggleModelKt.toComposeModel((QuickFilterToggleModel) it.next()));
                }
                Iterator<MobileOrderListToggle> it2 = list.iterator();
                int i2 = 0;
                while (true) {
                    if (!it2.hasNext()) {
                        i2 = -1;
                        break;
                    }
                    if (it2.next().getEnabled()) {
                        break;
                    }
                    i2++;
                }
                i = i2;
                List<MobileOrderListToggle> list3 = list;
                arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
                Iterator<T> it3 = list3.iterator();
                while (it3.hasNext()) {
                    arrayList2.add(MobileOrderListToggleKt.toComposeModel((MobileOrderListToggle) it3.next()));
                }
            } while (!d0Var.b(value, MobileOrderHomeState.copy$default(mobileOrderHomeState, null, null, 0, false, arrayList2, i, quickFiltersText, arrayList, list2, null, null, null, null, 7687, null)));
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: Type inference failed for: r1v9, types: [com.disney.wdpro.opp.dine.mvvm.home.presentation.list.MobileOrderHomeListViewModel$cardsActionListener$1] */
    @Inject
    public MobileOrderHomeListViewModel(@NotNull MobileOrderHomeUseCases mobileOrderHomeUseCases, @Named(MobileOrderLocationsRepositoryModule.MO_DISPATCHER_PROVIDER) @NotNull yp.b bVar, @NotNull MobileOrderHomeListNavigator mobileOrderHomeListNavigator, @NotNull MobileOrderCopyProvider mobileOrderCopyProvider, @NotNull MobileOrderHomeListAnalyticsManager mobileOrderHomeListAnalyticsManager, @NotNull MobileOrderHomeListEventRecorder mobileOrderHomeListEventRecorder) {
        Intrinsics.checkNotNullParameter(mobileOrderHomeUseCases, "useCases");
        Intrinsics.checkNotNullParameter(bVar, "dispatcherProvider");
        Intrinsics.checkNotNullParameter(mobileOrderHomeListNavigator, "navigator");
        Intrinsics.checkNotNullParameter(mobileOrderCopyProvider, "copyProvider");
        Intrinsics.checkNotNullParameter(mobileOrderHomeListAnalyticsManager, "analyticsManager");
        Intrinsics.checkNotNullParameter(mobileOrderHomeListEventRecorder, "listEventRecorder");
        this.useCases = mobileOrderHomeUseCases;
        this.dispatcherProvider = bVar;
        this.navigator = mobileOrderHomeListNavigator;
        this.copyProvider = mobileOrderCopyProvider;
        this.analyticsManager = mobileOrderHomeListAnalyticsManager;
        this.listEventRecorder = mobileOrderHomeListEventRecorder;
        this.homeListEventMutableLiveData = new com.disney.wdpro.commons.livedata.b<>();
        String homeScreenTitle = mobileOrderCopyProvider.getHomeScreenTitle();
        String homeScreenSubtitle = mobileOrderCopyProvider.getHomeScreenSubtitle();
        int homeListScreenAppBarIcon = mobileOrderCopyProvider.getHomeListScreenAppBarIcon();
        String homeListScreenTitleContentDescription = mobileOrderCopyProvider.getHomeListScreenTitleContentDescription();
        String homeListScreenSubtitleContentDescription = mobileOrderCopyProvider.getHomeListScreenSubtitleContentDescription();
        String homeListScreenAppBarIconContentDescription = mobileOrderCopyProvider.getHomeListScreenAppBarIconContentDescription();
        List<MobileOrderListToggle> listInvoke = mobileOrderHomeUseCases.getGetHomeListTogglesUseCase().invoke();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listInvoke, 10));
        Iterator<T> it = listInvoke.iterator();
        while (it.hasNext()) {
            arrayList.add(MobileOrderListToggleKt.toComposeModel((MobileOrderListToggle) it.next()));
        }
        d0<MobileOrderHomeState> d0VarA = s0.a(new MobileOrderHomeState(homeScreenTitle, homeScreenSubtitle, homeListScreenAppBarIcon, false, arrayList, 0, null, null, null, null, homeListScreenTitleContentDescription, homeListScreenSubtitleContentDescription, homeListScreenAppBarIconContentDescription, MenuCategoryHeaderDA.VIEW_TYPE, null));
        this._homeScreenState = d0VarA;
        this.homeScreenState = zm0.k.c(d0VarA);
        this.isErrorScreen = new r0<>(Boolean.FALSE);
        this.runMapIconFirstLaunchAnimation = true;
        this.cardsActionListener = new FetchHomeLocationsUseCaseImpl.LocationCardActionListener() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.MobileOrderHomeListViewModel$cardsActionListener$1
            @Override // com.disney.wdpro.opp.dine.mvvm.home.domain.use_case.FetchHomeLocationsUseCaseImpl.LocationCardActionListener
            public void onGetDirectionsCtaClicked(String facilityId) {
                Intrinsics.checkNotNullParameter(facilityId, "facilityId");
                this.this$0.navigator.toGetDirections(facilityId);
            }
        };
    }

    private final List<String> buildAffiliationsListForPreferences() {
        Map<String, String> mapOfAffiliations = this.useCases.getFetchListLocationsUseCase().getMapOfAffiliations();
        ArrayList arrayList = new ArrayList(mapOfAffiliations.size());
        for (Map.Entry<String, String> entry : mapOfAffiliations.entrySet()) {
            arrayList.add(((Object) entry.getKey()) + "%" + ((Object) entry.getValue()));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ArrivalWindowErrorModel buildRecommendArrivalWindowScreenModel(String facilityId, FreezeArrivalTimeWindowResponse frozenArrivalWindow) {
        x finderItem = this.useCases.getFetchListLocationsUseCase().getFinderItem(facilityId);
        Offer offerMapPreviousOfferToRecommendArrivalWindowModel = ArrivalWindowExtensionKt.mapPreviousOfferToRecommendArrivalWindowModel(frozenArrivalWindow.getSuccessfulResponseModel());
        FreezeArrivalWindowResponseModel successfulResponseModel = frozenArrivalWindow.getSuccessfulResponseModel();
        ArrivalWindowOffer offer = successfulResponseModel != null ? successfulResponseModel.getOffer() : null;
        FreezeArrivalWindowResponseModel successfulResponseModel2 = frozenArrivalWindow.getSuccessfulResponseModel();
        String requestId = successfulResponseModel2 != null ? successfulResponseModel2.getRequestId() : null;
        if (requestId == null) {
            requestId = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
        }
        String str = requestId;
        boolean zIsNowTimeBrickSelected = frozenArrivalWindow.isNowTimeBrickSelected();
        boolean z = frozenArrivalWindow.getErrorScreenModel() != null;
        String simpleName = MobileOrderHomeActivity.Companion.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        return new ArrivalWindowErrorModel(z, simpleName, finderItem, offerMapPreviousOfferToRecommendArrivalWindowModel, offer, str, zIsNowTimeBrickSelected);
    }

    public static /* synthetic */ void fetchData$default(MobileOrderHomeListViewModel mobileOrderHomeListViewModel, boolean z, boolean z2, boolean z3, boolean z4, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        if ((i & 2) != 0) {
            z2 = false;
        }
        mobileOrderHomeListViewModel.fetchData(z, z2, z3, z4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void recordLoadMenuBegin(String offerId, String facilityId) {
        this.listEventRecorder.loadMenu(new MobileOrderHomeListEventRecorder.LoadMenuParams.Begin(offerId, facilityId, (hq.e) null, (hq.c) null, this.isQrCode, this.isDeeplink, 12, (DefaultConstructorMarker) null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void recordLoadMenuFailure(LoadMenuErrorType errorType, String offerId, String facilityId) {
        this.listEventRecorder.loadMenu(new MobileOrderHomeListEventRecorder.LoadMenuParams.Failure(errorType, facilityId, offerId, (hq.e) null, (hq.c) null, (Throwable) null, this.isQrCode, this.isDeeplink, 56, (DefaultConstructorMarker) null));
    }

    private final void trackActionFilterClick(String idFilter) {
        this.analyticsManager.trackActionFilterClick(idFilter);
    }

    private final void trackActionModuleClick(MobileOrderLocationCardModel cardModel, int position) {
        this.analyticsManager.trackActionModuleClick(cardModel, position);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void trackArrivalWindowErrorState(String locationId, rp.e errorScreenModel) {
        this.analyticsManager.trackStateArrivalWindowError(this.useCases.getFetchListLocationsUseCase().getFinderItem(locationId), errorScreenModel);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void trackStateAsapOrSfl(List<MobileOrderListSectionModel> sections, boolean pageLoad) {
        if (this.headerToggleSelected || pageLoad) {
            this.analyticsManager.trackStateAsapOrSfl(sections, this.useCases.getFetchListLocationsUseCase().getAnalyticsAffiliationsValue());
            this.homeListEventMutableLiveData.setValue(new MobileOrderHomeListEvent.StoreAffiliations(buildAffiliationsListForPreferences()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateErrorState(rp.e errorScreenModel) {
        Object value;
        this.isErrorScreen.postValue(Boolean.TRUE);
        d0<MobileOrderHomeState> d0Var = this._homeScreenState;
        do {
            value = d0Var.getValue();
        } while (!d0Var.b(value, MobileOrderHomeState.copy$default((MobileOrderHomeState) value, null, null, 0, false, null, 0, null, null, null, rp.e.b(errorScreenModel, 0, 0L, 0L, 0L, (String) null, 0L, 0L, (String) null, 0L, 0L, (String) null, false, new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.s
            public final Object invoke() {
                return MobileOrderHomeListViewModel.updateErrorState$lambda$0$0(this.a);
            }
        }, 4095, (Object) null), null, null, null, 7671, null)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit updateErrorState$lambda$0$0(MobileOrderHomeListViewModel mobileOrderHomeListViewModel) {
        mobileOrderHomeListViewModel.isErrorScreen.postValue(Boolean.FALSE);
        fetchData$default(mobileOrderHomeListViewModel, false, true, mobileOrderHomeListViewModel.isDeeplink, mobileOrderHomeListViewModel.isQrCode, 1, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x00c1, code lost:
    
        if (kotlinx.coroutines.i.g(r13, r5, r0) == r1) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object updateLoadedState(boolean z, List<MobileOrderListSectionModel> list, Continuation<? super Unit> continuation) {
        C00411 c00411;
        QuickFiltersModel quickFiltersModelInvoke$default;
        List<MobileOrderListToggle> list2;
        if (continuation instanceof C00411) {
            c00411 = (C00411) continuation;
            int i = c00411.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00411.label = i - Integer.MIN_VALUE;
            } else {
                c00411 = new C00411(continuation);
            }
        } else {
            c00411 = new C00411(continuation);
        }
        Object obj = c00411.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c00411.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            quickFiltersModelInvoke$default = GetQuickFiltersUseCase.invoke$default(this.useCases.getGetQuickFiltersUseCase(), null, 1, null);
            List<MobileOrderListToggle> listInvoke = this.useCases.getGetHomeListTogglesUseCase().invoke();
            FetchHomeLocationsUseCase fetchListLocationsUseCase = this.useCases.getFetchListLocationsUseCase();
            c00411.L$0 = SpillingKt.nullOutSpilledVariable(list);
            c00411.L$1 = quickFiltersModelInvoke$default;
            c00411.L$2 = listInvoke;
            c00411.Z$0 = z;
            c00411.label = 1;
            Object objApplyNearbyFilterIfEnabled = fetchListLocationsUseCase.applyNearbyFilterIfEnabled(list, c00411);
            if (objApplyNearbyFilterIfEnabled != coroutine_suspended) {
                list2 = listInvoke;
                obj = objApplyNearbyFilterIfEnabled;
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            z = c00411.Z$0;
            List<MobileOrderListToggle> list3 = (List) c00411.L$2;
            quickFiltersModelInvoke$default = (QuickFiltersModel) c00411.L$1;
            List<MobileOrderListSectionModel> list4 = (List) c00411.L$0;
            ResultKt.throwOnFailure(obj);
            list2 = list3;
            list = list4;
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
        boolean z2 = z;
        QuickFiltersModel quickFiltersModel = quickFiltersModelInvoke$default;
        List list5 = (List) obj;
        l0 l0VarMain = this.dispatcherProvider.main();
        AnonymousClass2 anonymousClass2 = new AnonymousClass2(list5, z2, quickFiltersModel, list2, null);
        c00411.L$0 = SpillingKt.nullOutSpilledVariable(list);
        c00411.L$1 = SpillingKt.nullOutSpilledVariable(quickFiltersModel);
        c00411.L$2 = SpillingKt.nullOutSpilledVariable(list2);
        c00411.L$3 = SpillingKt.nullOutSpilledVariable(list5);
        c00411.Z$0 = z2;
        c00411.label = 2;
    }

    public final void buildLocationValidatorContentOverride(@NotNull com.disney.wdpro.fnb.commons.compose.ui.components.filters.n filter) {
        Intrinsics.checkNotNullParameter(filter, "filter");
        this.homeListEventMutableLiveData.setValue(new MobileOrderHomeListEvent.LocationValidatorContent(filter, CollectionsKt.listOf(new ContentModel[]{new ContentModel(this.copyProvider.getNearbyLocationServicesDisabledTitlePage(), this.copyProvider.getNearbyLocationServicesDisabledHeader(), this.copyProvider.getNearbyLocationServicesDisabledSubHeader(), this.copyProvider.getNearbyLocationServicesDisabledPrimaryButton(), (String) null, cq.a.LOCATION_DISABLED, 16, (DefaultConstructorMarker) null), new ContentModel(this.copyProvider.getNearbyPreciseLocationDisabledHeader(), this.copyProvider.getNearbyPreciseLocationDisabledHeader(), this.copyProvider.getNearbyPreciseLocationDisabledSubHeader(), this.copyProvider.getNearbyPreciseLocationDisabledPrimaryButton(), (String) null, cq.a.PRECISE_LOCATION, 16, (DefaultConstructorMarker) null)}), this.copyProvider.getNearbyLocationServicesDisabledHeader()));
    }

    public final void displayMapIcon() {
        this.homeListEventMutableLiveData.setValue(new MobileOrderHomeListEvent.DisplayMapIcon(this.runMapIconFirstLaunchAnimation));
        this.runMapIconFirstLaunchAnimation = false;
    }

    public final void displayMapIconAfterAppResume() {
        if (this.restoreMapIconVisibility) {
            this.restoreMapIconVisibility = false;
            displayMapIcon();
        }
    }

    public final void fetchData(boolean pageLoad, boolean forceUpdate, boolean isDeeplink, boolean isQrCode) {
        this.isDeeplink = isDeeplink;
        this.isQrCode = isQrCode;
        kotlinx.coroutines.i.d(s1.a(this), this.dispatcherProvider.io(), (kotlinx.coroutines.r0) null, new AnonymousClass1(forceUpdate, pageLoad, null), 2, (Object) null);
    }

    public final void getFinderItem(@NotNull String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        x finderItem = this.useCases.getFetchListLocationsUseCase().getFinderItem(id);
        if (finderItem != null) {
            this.homeListEventMutableLiveData.setValue(new MobileOrderHomeListEvent.NavigateToFinder(finderItem));
        }
    }

    @NotNull
    public final m0<MobileOrderHomeListEvent> getHomeListEvents() {
        return this.homeListEventMutableLiveData;
    }

    @NotNull
    public final StateFlow<MobileOrderHomeState> getHomeScreenState() {
        return this.homeScreenState;
    }

    @NotNull
    public final r0<Boolean> isErrorScreen() {
        return this.isErrorScreen;
    }

    public final void onArrivalWindowClicked(@NotNull MobileOrderLocationCardModel cardModel, int position) {
        Intrinsics.checkNotNullParameter(cardModel, "cardModel");
        z arrivalWindowsModel = cardModel.getArrivalWindowsModel();
        trackActionModuleClick(cardModel, position);
        kotlinx.coroutines.i.d(s1.a(this), this.dispatcherProvider.io(), (kotlinx.coroutines.r0) null, new C00391(com.disney.wdpro.opp.dine.mvvm.home.domain.location.z.toFreezeData(arrivalWindowsModel), arrivalWindowsModel, cardModel, null), 2, (Object) null);
    }

    public final void onArrivalWindowListToggleSelected(@NotNull com.disney.wdpro.fnb.commons.compose.ui.components.tabs.j toggle) {
        Intrinsics.checkNotNullParameter(toggle, "toggle");
        this.headerToggleSelected = Intrinsics.areEqual(toggle.a(), MobileOrderFilterId.AS_SOON_AS_POSSIBLE.getId()) || Intrinsics.areEqual(toggle.a(), MobileOrderFilterId.SCHEDULE_FOR_LATER.getId());
        this.useCases.getToggleFilterUseCase().invoke(toggle.a());
        fetchData$default(this, false, false, this.isDeeplink, this.isQrCode, 3, null);
    }

    public final void onToggleQuickFilter(@NotNull String idFilter) {
        Intrinsics.checkNotNullParameter(idFilter, "idFilter");
        this.useCases.getToggleFilterUseCase().invoke(idFilter);
        trackActionFilterClick(idFilter);
        fetchData$default(this, false, false, this.isDeeplink, this.isQrCode, 3, null);
    }

    public final void reloadList() {
        kotlinx.coroutines.i.d(s1.a(this), this.dispatcherProvider.io(), (kotlinx.coroutines.r0) null, new C00401(null), 2, (Object) null);
    }

    public final void restoreMapIconVisibility() {
        this.restoreMapIconVisibility = true;
    }

    public final void setErrorScreen(@NotNull r0<Boolean> r0Var) {
        Intrinsics.checkNotNullParameter(r0Var, "<set-?>");
        this.isErrorScreen = r0Var;
    }

    public final void trackActionMediaGallery(@NotNull k0 model, int position) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.analyticsManager.trackActionMediaGallery(model, position);
    }

    public final void trackExpandMapAction() {
        this.analyticsManager.trackActionExpandMap();
    }

    public final void trackSectionExpandedOrCollapsed(boolean expanded, @NotNull String sectionName) {
        Intrinsics.checkNotNullParameter(sectionName, "sectionName");
        this.analyticsManager.trackActionExpandCollapseSection(expanded, sectionName);
    }

    public final void trackUnavailableMapAction() {
        this.analyticsManager.trackUnavailableMapAction();
    }

    public final void updateLoadingState(boolean showLoader) {
        Object value;
        d0<MobileOrderHomeState> d0Var = this._homeScreenState;
        do {
            value = d0Var.getValue();
        } while (!d0Var.b(value, MobileOrderHomeState.copy$default((MobileOrderHomeState) value, null, null, 0, showLoader, null, 0, null, null, null, null, null, null, null, 8183, null)));
    }
}
