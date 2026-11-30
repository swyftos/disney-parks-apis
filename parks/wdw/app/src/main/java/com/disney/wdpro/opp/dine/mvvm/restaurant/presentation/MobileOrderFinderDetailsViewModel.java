package com.disney.wdpro.opp.dine.mvvm.restaurant.presentation;

import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.fnb.commons.util.z;
import com.disney.wdpro.opp.dine.common.FrozenArrivalWindow;
import com.disney.wdpro.opp.dine.common.config.MobileOrderLiveConfigurations;
import com.disney.wdpro.opp.dine.common.data.copy.MobileOrderCopyProvider;
import com.disney.wdpro.opp.dine.data.services.arrival.model.ArrivalWindowOffer;
import com.disney.wdpro.opp.dine.data.services.arrival.model.ArrivalWindowResponseModel;
import com.disney.wdpro.opp.dine.data.services.arrival.model.FreezeArrivalWindowResponseModel;
import com.disney.wdpro.opp.dine.monitoring.locationDetails.MobileOrderLocationDetailsEventRecorder;
import com.disney.wdpro.opp.dine.monitoring.utils.LoadMenuErrorType;
import com.disney.wdpro.opp.dine.mvvm.arrival_window_error.domain.entity.ArrivalWindowErrorModel;
import com.disney.wdpro.opp.dine.mvvm.change_arrival_window.domain.ext.ChangeArrivalWindowResultExtensionsKt;
import com.disney.wdpro.opp.dine.mvvm.core.di.MobileOrderLocationsRepositoryModule;
import com.disney.wdpro.opp.dine.mvvm.restaurant.domain.model.MobileOrderArrivalWindowTimeBrickModel;
import com.disney.wdpro.opp.dine.mvvm.restaurant.domain.model.MobileOrderFreezeArrivalWindowResponseModel;
import com.disney.wdpro.opp.dine.mvvm.restaurant.domain.model.MobileOrderOrderFoodCTAModel;
import com.disney.wdpro.opp.dine.mvvm.restaurant.domain.model.MobileOrderViewMenuCTAModel;
import com.disney.wdpro.opp.dine.mvvm.restaurant.domain.use_case.FreezeArrivalWindowUseCase;
import com.disney.wdpro.opp.dine.mvvm.restaurant.domain.use_case.MobileOrderFinderDetailsAnalyticsUseCase;
import com.disney.wdpro.opp.dine.mvvm.restaurant.domain.use_case.MobileOrderFinderDetailsRecordEventUseCase;
import com.disney.wdpro.opp.dine.mvvm.restaurant.domain.use_case.MobileOrderFinderDetailsUseCases;
import com.disney.wdpro.opp.dine.mvvm.wasabi.analytics.WasabiAnalyticsHelper;
import com.disney.wdpro.opp.dine.service.model.OppVnInitErrorType;
import com.disney.wdpro.opp.dine.ui.util.ArrivalWindowExtensionKt;
import com.disney.wdpro.opp.dine.util.OppDineArrivalWindowOrderUtils;
import com.disney.wdpro.opp.dine.util.OppTimeFormatter;
import com.disney.wdpro.support.views.j;
import gp.x;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import xq.e;
import yo.i;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000¤\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 r2\u00020\u0001:\u0003rstB3\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001d\u0010\u001a\u001a\u00020\u00102\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u001eH\u0002¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0010H\u0002¢\u0006\u0004\b!\u0010\"J\u0017\u0010%\u001a\u00020\u00102\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b%\u0010&J\u0017\u0010)\u001a\u00020\u00102\u0006\u0010(\u001a\u00020'H\u0002¢\u0006\u0004\b)\u0010*J\u0017\u0010)\u001a\u00020\u00102\u0006\u0010,\u001a\u00020+H\u0002¢\u0006\u0004\b)\u0010-J\u000f\u0010.\u001a\u00020\u0010H\u0002¢\u0006\u0004\b.\u0010\"J\u000f\u0010/\u001a\u00020\u0010H\u0002¢\u0006\u0004\b/\u0010\"J\u000f\u00100\u001a\u00020\u0010H\u0002¢\u0006\u0004\b0\u0010\"J\u0017\u00100\u001a\u00020\u00102\u0006\u0010(\u001a\u00020'H\u0002¢\u0006\u0004\b0\u0010*J\u000f\u00101\u001a\u00020\u0010H\u0002¢\u0006\u0004\b1\u0010\"J\u0019\u00102\u001a\u00020\u000e2\b\u0010(\u001a\u0004\u0018\u00010'H\u0002¢\u0006\u0004\b2\u00103J\u0017\u00106\u001a\u00020\u00102\b\u00105\u001a\u0004\u0018\u000104¢\u0006\u0004\b6\u00107J\u0015\u00108\u001a\u00020\u00102\u0006\u00105\u001a\u000204¢\u0006\u0004\b8\u00107J\u001d\u0010;\u001a\u00020\u00102\u0006\u00109\u001a\u00020\u000e2\u0006\u0010:\u001a\u00020\u000e¢\u0006\u0004\b;\u0010<J\u0015\u0010>\u001a\u00020\u00102\u0006\u0010=\u001a\u00020+¢\u0006\u0004\b>\u0010-J\u0015\u0010?\u001a\u00020\u00102\u0006\u00105\u001a\u000204¢\u0006\u0004\b?\u00107J\r\u0010@\u001a\u00020\u0010¢\u0006\u0004\b@\u0010\"J\r\u0010A\u001a\u00020\u0010¢\u0006\u0004\bA\u0010\"J\u0015\u0010C\u001a\u00020\u00102\u0006\u0010B\u001a\u00020\u000e¢\u0006\u0004\bC\u0010\u0012J\u0015\u0010E\u001a\u00020\u00102\u0006\u0010D\u001a\u00020+¢\u0006\u0004\bE\u0010-J\u001f\u0010F\u001a\u00020\u00102\u0006\u00105\u001a\u0002042\b\b\u0002\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\bF\u0010GJ)\u0010K\u001a\u00020\u00102\b\u00105\u001a\u0004\u0018\u0001042\b\u0010I\u001a\u0004\u0018\u00010H2\u0006\u0010J\u001a\u00020\u000e¢\u0006\u0004\bK\u0010LJ\u001f\u0010M\u001a\u00020\u00102\b\u00105\u001a\u0004\u0018\u0001042\u0006\u0010J\u001a\u00020\u000e¢\u0006\u0004\bM\u0010GJ\u0017\u0010N\u001a\u00020\u00102\b\u00105\u001a\u0004\u0018\u000104¢\u0006\u0004\bN\u00107J\u0015\u0010P\u001a\u00020\u00102\u0006\u0010O\u001a\u00020+¢\u0006\u0004\bP\u0010-J\u0015\u0010S\u001a\u00020\u00102\u0006\u0010R\u001a\u00020Q¢\u0006\u0004\bS\u0010TR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010UR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010VR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010WR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010XR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010YR\u0016\u0010:\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010ZR\u0016\u00109\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010ZR\u0016\u0010=\u001a\u00020+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010[R\u0016\u0010\\\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010ZR\u0018\u00105\u001a\u0004\u0018\u0001048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u0010]R\u001e\u0010_\u001a\n\u0012\u0004\u0012\u00020Q\u0018\u00010^8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u0010`R\u0016\u0010a\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\ba\u0010ZR\u0016\u0010b\u001a\u00020+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010[R\u0016\u0010J\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010ZR\u001d\u0010d\u001a\b\u0012\u0004\u0012\u00020\u000e0c8\u0006¢\u0006\f\n\u0004\bd\u0010e\u001a\u0004\bd\u0010fR\u001a\u0010h\u001a\b\u0012\u0004\u0012\u00020g0c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bh\u0010eR\u001a\u0010k\u001a\b\u0012\u0004\u0012\u00020j0i8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bk\u0010lR\u0017\u0010n\u001a\b\u0012\u0004\u0012\u00020g0c8F¢\u0006\u0006\u001a\u0004\bm\u0010fR\u0017\u0010q\u001a\b\u0012\u0004\u0012\u00020j0i8F¢\u0006\u0006\u001a\u0004\bo\u0010p¨\u0006u"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/restaurant/presentation/MobileOrderFinderDetailsViewModel;", "Landroidx/lifecycle/r1;", "Loq/b;", "dispatcherProvider", "Lcom/disney/wdpro/opp/dine/common/config/MobileOrderLiveConfigurations;", "mobileOrderLiveConfigurations", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopyProvider;", "mobileOrderCopyProvider", "Lcom/disney/wdpro/opp/dine/util/OppTimeFormatter;", "oppTimeFormatter", "Lcom/disney/wdpro/opp/dine/mvvm/restaurant/domain/use_case/MobileOrderFinderDetailsUseCases;", "useCases", "<init>", "(Loq/b;Lcom/disney/wdpro/opp/dine/common/config/MobileOrderLiveConfigurations;Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopyProvider;Lcom/disney/wdpro/opp/dine/util/OppTimeFormatter;Lcom/disney/wdpro/opp/dine/mvvm/restaurant/domain/use_case/MobileOrderFinderDetailsUseCases;)V", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "withDelay", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "fetchArrivalWindows", "(Z)V", "Lyo/i;", "arrivalWindowItem", "updateArrivalWindows", "(Lyo/i;)V", "Lkotlin/Result;", "Lcom/disney/wdpro/opp/dine/data/services/arrival/model/ArrivalWindowResponseModel;", WasabiAnalyticsHelper.KEY_RESULT, "onArrivalWindowsResponse", "(Ljava/lang/Object;)V", "getDisplayErrorArrivalWindowItem", "()Lyo/i;", "Lcom/disney/wdpro/opp/dine/mvvm/restaurant/domain/model/MobileOrderFreezeArrivalWindowResponseModel;", "onFreezeArrivalWindowResponse", "(Lcom/disney/wdpro/opp/dine/mvvm/restaurant/domain/model/MobileOrderFreezeArrivalWindowResponseModel;)V", "recordArrivalWindowsBeginEvent", "()V", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "offers", "recordArrivalWindowsSuccessEvent", "(I)V", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "throwable", "recordArrivalWindowsFailureEvent", "(Ljava/lang/Throwable;)V", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "errorDescription", "(Ljava/lang/String;)V", "recordFreezeOfferBeginEvent", "recordFreezeOfferSuccessEvent", "recordFreezeOfferFailureEvent", "recordLoadMenuBeginEvent", "isValidThrowable", "(Ljava/lang/Throwable;)Z", "Lgp/x;", "finderItem", "trackRestaurantDetailsState", "(Lgp/x;)V", "checkAndScheduleArrivalWindowRefresh", "isQrCode", "isDeepLink", "sendFlagsDeepLink", "(ZZ)V", "completionDeeplink", "updateCompletionDeeplink", "setFinderItem", "onStateLoaded", "scheduleArrivalWindowRefreshAfterResumed", "launchedFromArrivalWindowErrorScreen", "onBackPressed", "offerId", "freezeSelectedArrivalWindow", "requestArrivalWindows", "(Lgp/x;Z)V", "Lcom/disney/wdpro/support/views/j;", "callToAction", "nowBrickSelected", "handleMobileOrderViewMenuCTAClick", "(Lgp/x;Lcom/disney/wdpro/support/views/j;Z)V", "handleOrderFoodCTAAndNavigateToMenu", "trackViewMenuCTA", "facilityId", "trackDeepLinkFacilityDetailsErrorEvent", "Lcom/disney/wdpro/opp/dine/mvvm/restaurant/domain/model/MobileOrderArrivalWindowTimeBrickModel;", "selectedArrivalWindowTimeBrickModel", "onArrivalWindowSelected", "(Lcom/disney/wdpro/opp/dine/mvvm/restaurant/domain/model/MobileOrderArrivalWindowTimeBrickModel;)V", "Loq/b;", "Lcom/disney/wdpro/opp/dine/common/config/MobileOrderLiveConfigurations;", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopyProvider;", "Lcom/disney/wdpro/opp/dine/util/OppTimeFormatter;", "Lcom/disney/wdpro/opp/dine/mvvm/restaurant/domain/use_case/MobileOrderFinderDetailsUseCases;", "Z", "Ljava/lang/String;", "scheduleArrivalWindowRefresh", "Lgp/x;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "arrivalWindowTimeBrickModelList", "Ljava/util/List;", "blockBackPress", "selectedOfferId", "Landroidx/lifecycle/r0;", "isArrivalWindowFragmentAvailable", "Landroidx/lifecycle/r0;", "()Landroidx/lifecycle/r0;", "Lcom/disney/wdpro/opp/dine/mvvm/restaurant/presentation/MobileOrderFinderDetailsViewModel$MobileOrderFinderDetailsState;", "finderDetailsStateMutable", "Lcom/disney/wdpro/commons/livedata/b;", "Lcom/disney/wdpro/opp/dine/mvvm/restaurant/presentation/MobileOrderFinderDetailsViewModel$MobileOrderFinderDetailsEvent;", "finderDetailsEventMutable", "Lcom/disney/wdpro/commons/livedata/b;", "getFinderDetailsState", "finderDetailsState", "getFinderDetailsEvent", "()Lcom/disney/wdpro/commons/livedata/b;", "finderDetailsEvent", "Companion", "MobileOrderFinderDetailsState", "MobileOrderFinderDetailsEvent", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMobileOrderFinderDetailsViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MobileOrderFinderDetailsViewModel.kt\ncom/disney/wdpro/opp/dine/mvvm/restaurant/presentation/MobileOrderFinderDetailsViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,528:1\n1#2:529\n*E\n"})
public final class MobileOrderFinderDetailsViewModel extends r1 {
    private static final int FETCH_ARRIVAL_WINDOWS_DELAY = 2000;

    @NotNull
    private static final String MISSING_OFFERS_ERROR_DESCRIPTION = "No available windows available";

    @Nullable
    private List<MobileOrderArrivalWindowTimeBrickModel> arrivalWindowTimeBrickModelList;
    private boolean blockBackPress;

    @NotNull
    private String completionDeeplink;

    @NotNull
    private final oq.b dispatcherProvider;

    @NotNull
    private final com.disney.wdpro.commons.livedata.b<MobileOrderFinderDetailsEvent> finderDetailsEventMutable;

    @NotNull
    private final r0<MobileOrderFinderDetailsState> finderDetailsStateMutable;

    @Nullable
    private x finderItem;

    @NotNull
    private final r0<Boolean> isArrivalWindowFragmentAvailable;
    private boolean isDeepLink;
    private boolean isQrCode;

    @NotNull
    private final MobileOrderCopyProvider mobileOrderCopyProvider;

    @NotNull
    private final MobileOrderLiveConfigurations mobileOrderLiveConfigurations;
    private boolean nowBrickSelected;

    @NotNull
    private final OppTimeFormatter oppTimeFormatter;
    private boolean scheduleArrivalWindowRefresh;

    @NotNull
    private String selectedOfferId;

    @NotNull
    private final MobileOrderFinderDetailsUseCases useCases;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0007\u0004\u0005\u0006\u0007\b\t\nB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0007\u000b\f\r\u000e\u000f\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/restaurant/presentation/MobileOrderFinderDetailsViewModel$MobileOrderFinderDetailsEvent;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "()V", "NavigateToLocationsList", "NavigateBack", "NavigateToMenu", "ScheduleFetchArrivalWindows", "NavigateToOrderLimitReachedScreen", "NavigateToArrivalWindowErrorScreen", "ShowErrorBanner", "Lcom/disney/wdpro/opp/dine/mvvm/restaurant/presentation/MobileOrderFinderDetailsViewModel$MobileOrderFinderDetailsEvent$NavigateBack;", "Lcom/disney/wdpro/opp/dine/mvvm/restaurant/presentation/MobileOrderFinderDetailsViewModel$MobileOrderFinderDetailsEvent$NavigateToArrivalWindowErrorScreen;", "Lcom/disney/wdpro/opp/dine/mvvm/restaurant/presentation/MobileOrderFinderDetailsViewModel$MobileOrderFinderDetailsEvent$NavigateToLocationsList;", "Lcom/disney/wdpro/opp/dine/mvvm/restaurant/presentation/MobileOrderFinderDetailsViewModel$MobileOrderFinderDetailsEvent$NavigateToMenu;", "Lcom/disney/wdpro/opp/dine/mvvm/restaurant/presentation/MobileOrderFinderDetailsViewModel$MobileOrderFinderDetailsEvent$NavigateToOrderLimitReachedScreen;", "Lcom/disney/wdpro/opp/dine/mvvm/restaurant/presentation/MobileOrderFinderDetailsViewModel$MobileOrderFinderDetailsEvent$ScheduleFetchArrivalWindows;", "Lcom/disney/wdpro/opp/dine/mvvm/restaurant/presentation/MobileOrderFinderDetailsViewModel$MobileOrderFinderDetailsEvent$ShowErrorBanner;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class MobileOrderFinderDetailsEvent {
        public static final int $stable = 0;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/restaurant/presentation/MobileOrderFinderDetailsViewModel$MobileOrderFinderDetailsEvent$NavigateBack;", "Lcom/disney/wdpro/opp/dine/mvvm/restaurant/presentation/MobileOrderFinderDetailsViewModel$MobileOrderFinderDetailsEvent;", "<init>", "()V", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class NavigateBack extends MobileOrderFinderDetailsEvent {
            public static final int $stable = 0;

            @NotNull
            public static final NavigateBack INSTANCE = new NavigateBack();

            private NavigateBack() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/restaurant/presentation/MobileOrderFinderDetailsViewModel$MobileOrderFinderDetailsEvent$NavigateToArrivalWindowErrorScreen;", "Lcom/disney/wdpro/opp/dine/mvvm/restaurant/presentation/MobileOrderFinderDetailsViewModel$MobileOrderFinderDetailsEvent;", "errorModel", "Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/domain/entity/ArrivalWindowErrorModel;", "<init>", "(Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/domain/entity/ArrivalWindowErrorModel;)V", "getErrorModel", "()Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/domain/entity/ArrivalWindowErrorModel;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class NavigateToArrivalWindowErrorScreen extends MobileOrderFinderDetailsEvent {
            public static final int $stable = 8;

            @NotNull
            private final ArrivalWindowErrorModel errorModel;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public NavigateToArrivalWindowErrorScreen(@NotNull ArrivalWindowErrorModel arrivalWindowErrorModel) {
                super(null);
                Intrinsics.checkNotNullParameter(arrivalWindowErrorModel, "errorModel");
                this.errorModel = arrivalWindowErrorModel;
            }

            @NotNull
            public final ArrivalWindowErrorModel getErrorModel() {
                return this.errorModel;
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/restaurant/presentation/MobileOrderFinderDetailsViewModel$MobileOrderFinderDetailsEvent$NavigateToLocationsList;", "Lcom/disney/wdpro/opp/dine/mvvm/restaurant/presentation/MobileOrderFinderDetailsViewModel$MobileOrderFinderDetailsEvent;", "<init>", "()V", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class NavigateToLocationsList extends MobileOrderFinderDetailsEvent {
            public static final int $stable = 0;

            @NotNull
            public static final NavigateToLocationsList INSTANCE = new NavigateToLocationsList();

            private NavigateToLocationsList() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/restaurant/presentation/MobileOrderFinderDetailsViewModel$MobileOrderFinderDetailsEvent$NavigateToOrderLimitReachedScreen;", "Lcom/disney/wdpro/opp/dine/mvvm/restaurant/presentation/MobileOrderFinderDetailsViewModel$MobileOrderFinderDetailsEvent;", "<init>", "()V", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class NavigateToOrderLimitReachedScreen extends MobileOrderFinderDetailsEvent {
            public static final int $stable = 0;

            @NotNull
            public static final NavigateToOrderLimitReachedScreen INSTANCE = new NavigateToOrderLimitReachedScreen();

            private NavigateToOrderLimitReachedScreen() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/restaurant/presentation/MobileOrderFinderDetailsViewModel$MobileOrderFinderDetailsEvent$ScheduleFetchArrivalWindows;", "Lcom/disney/wdpro/opp/dine/mvvm/restaurant/presentation/MobileOrderFinderDetailsViewModel$MobileOrderFinderDetailsEvent;", "<init>", "()V", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class ScheduleFetchArrivalWindows extends MobileOrderFinderDetailsEvent {
            public static final int $stable = 0;

            @NotNull
            public static final ScheduleFetchArrivalWindows INSTANCE = new ScheduleFetchArrivalWindows();

            private ScheduleFetchArrivalWindows() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/restaurant/presentation/MobileOrderFinderDetailsViewModel$MobileOrderFinderDetailsEvent$ShowErrorBanner;", "Lcom/disney/wdpro/opp/dine/mvvm/restaurant/presentation/MobileOrderFinderDetailsViewModel$MobileOrderFinderDetailsEvent;", "errorMessage", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "(Ljava/lang/String;)V", "getErrorMessage", "()Ljava/lang/String;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class ShowErrorBanner extends MobileOrderFinderDetailsEvent {
            public static final int $stable = 0;

            @NotNull
            private final String errorMessage;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ShowErrorBanner(@NotNull String str) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "errorMessage");
                this.errorMessage = str;
            }

            @NotNull
            public final String getErrorMessage() {
                return this.errorMessage;
            }
        }

        public /* synthetic */ MobileOrderFinderDetailsEvent(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private MobileOrderFinderDetailsEvent() {
        }

        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/restaurant/presentation/MobileOrderFinderDetailsViewModel$MobileOrderFinderDetailsEvent$NavigateToMenu;", "Lcom/disney/wdpro/opp/dine/mvvm/restaurant/presentation/MobileOrderFinderDetailsViewModel$MobileOrderFinderDetailsEvent;", "frozenArrivalWindow", "Lcom/disney/wdpro/opp/dine/common/FrozenArrivalWindow;", "nowBrickSelected", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "(Lcom/disney/wdpro/opp/dine/common/FrozenArrivalWindow;Z)V", "getFrozenArrivalWindow", "()Lcom/disney/wdpro/opp/dine/common/FrozenArrivalWindow;", "getNowBrickSelected", "()Z", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class NavigateToMenu extends MobileOrderFinderDetailsEvent {
            public static final int $stable = 8;

            @Nullable
            private final FrozenArrivalWindow frozenArrivalWindow;
            private final boolean nowBrickSelected;

            public NavigateToMenu(@Nullable FrozenArrivalWindow frozenArrivalWindow, boolean z) {
                super(null);
                this.frozenArrivalWindow = frozenArrivalWindow;
                this.nowBrickSelected = z;
            }

            @Nullable
            public final FrozenArrivalWindow getFrozenArrivalWindow() {
                return this.frozenArrivalWindow;
            }

            public final boolean getNowBrickSelected() {
                return this.nowBrickSelected;
            }

            public /* synthetic */ NavigateToMenu(FrozenArrivalWindow frozenArrivalWindow, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? null : frozenArrivalWindow, z);
            }
        }
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/restaurant/presentation/MobileOrderFinderDetailsViewModel$MobileOrderFinderDetailsState;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "()V", "Loading", "ShowArrivalWindowError", "UpdateArrivalWindows", "ArrivalWindowSelected", "Lcom/disney/wdpro/opp/dine/mvvm/restaurant/presentation/MobileOrderFinderDetailsViewModel$MobileOrderFinderDetailsState$ArrivalWindowSelected;", "Lcom/disney/wdpro/opp/dine/mvvm/restaurant/presentation/MobileOrderFinderDetailsViewModel$MobileOrderFinderDetailsState$Loading;", "Lcom/disney/wdpro/opp/dine/mvvm/restaurant/presentation/MobileOrderFinderDetailsViewModel$MobileOrderFinderDetailsState$ShowArrivalWindowError;", "Lcom/disney/wdpro/opp/dine/mvvm/restaurant/presentation/MobileOrderFinderDetailsViewModel$MobileOrderFinderDetailsState$UpdateArrivalWindows;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class MobileOrderFinderDetailsState {
        public static final int $stable = 0;

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/restaurant/presentation/MobileOrderFinderDetailsViewModel$MobileOrderFinderDetailsState$ArrivalWindowSelected;", "Lcom/disney/wdpro/opp/dine/mvvm/restaurant/presentation/MobileOrderFinderDetailsViewModel$MobileOrderFinderDetailsState;", "selectedArrivalWindowTimeBrickModel", "Lcom/disney/wdpro/opp/dine/mvvm/restaurant/domain/model/MobileOrderArrivalWindowTimeBrickModel;", "<init>", "(Lcom/disney/wdpro/opp/dine/mvvm/restaurant/domain/model/MobileOrderArrivalWindowTimeBrickModel;)V", "getSelectedArrivalWindowTimeBrickModel", "()Lcom/disney/wdpro/opp/dine/mvvm/restaurant/domain/model/MobileOrderArrivalWindowTimeBrickModel;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class ArrivalWindowSelected extends MobileOrderFinderDetailsState {
            public static final int $stable = 8;

            @NotNull
            private final MobileOrderArrivalWindowTimeBrickModel selectedArrivalWindowTimeBrickModel;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ArrivalWindowSelected(@NotNull MobileOrderArrivalWindowTimeBrickModel mobileOrderArrivalWindowTimeBrickModel) {
                super(null);
                Intrinsics.checkNotNullParameter(mobileOrderArrivalWindowTimeBrickModel, "selectedArrivalWindowTimeBrickModel");
                this.selectedArrivalWindowTimeBrickModel = mobileOrderArrivalWindowTimeBrickModel;
            }

            @NotNull
            public final MobileOrderArrivalWindowTimeBrickModel getSelectedArrivalWindowTimeBrickModel() {
                return this.selectedArrivalWindowTimeBrickModel;
            }
        }

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/restaurant/presentation/MobileOrderFinderDetailsViewModel$MobileOrderFinderDetailsState$Loading;", "Lcom/disney/wdpro/opp/dine/mvvm/restaurant/presentation/MobileOrderFinderDetailsViewModel$MobileOrderFinderDetailsState;", "show", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "(Z)V", "getShow", "()Z", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Loading extends MobileOrderFinderDetailsState {
            public static final int $stable = 0;
            private final boolean show;

            public Loading(boolean z) {
                super(null);
                this.show = z;
            }

            public final boolean getShow() {
                return this.show;
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/restaurant/presentation/MobileOrderFinderDetailsViewModel$MobileOrderFinderDetailsState$ShowArrivalWindowError;", "Lcom/disney/wdpro/opp/dine/mvvm/restaurant/presentation/MobileOrderFinderDetailsViewModel$MobileOrderFinderDetailsState;", "<init>", "()V", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class ShowArrivalWindowError extends MobileOrderFinderDetailsState {
            public static final int $stable = 0;

            @NotNull
            public static final ShowArrivalWindowError INSTANCE = new ShowArrivalWindowError();

            private ShowArrivalWindowError() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/restaurant/presentation/MobileOrderFinderDetailsViewModel$MobileOrderFinderDetailsState$UpdateArrivalWindows;", "Lcom/disney/wdpro/opp/dine/mvvm/restaurant/presentation/MobileOrderFinderDetailsViewModel$MobileOrderFinderDetailsState;", "Lyo/i;", "arrivalWindowItem", "<init>", "(Lyo/i;)V", "Lyo/i;", "getArrivalWindowItem", "()Lyo/i;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class UpdateArrivalWindows extends MobileOrderFinderDetailsState {
            public static final int $stable = 8;

            @NotNull
            private final i arrivalWindowItem;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public UpdateArrivalWindows(@NotNull i iVar) {
                super(null);
                Intrinsics.checkNotNullParameter(iVar, "arrivalWindowItem");
                this.arrivalWindowItem = iVar;
            }

            @NotNull
            public final i getArrivalWindowItem() {
                return this.arrivalWindowItem;
            }
        }

        public /* synthetic */ MobileOrderFinderDetailsState(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private MobileOrderFinderDetailsState() {
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.opp.dine.mvvm.restaurant.presentation.MobileOrderFinderDetailsViewModel$checkAndScheduleArrivalWindowRefresh$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.opp.dine.mvvm.restaurant.presentation.MobileOrderFinderDetailsViewModel$checkAndScheduleArrivalWindowRefresh$1", f = "MobileOrderFinderDetailsViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ x $finderItem;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(x xVar, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$finderItem = xVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MobileOrderFinderDetailsViewModel.this.new AnonymousClass1(this.$finderItem, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            MobileOrderFinderDetailsViewModel.this.finderItem = this.$finderItem;
            if (MobileOrderFinderDetailsViewModel.this.mobileOrderLiveConfigurations.isMobileOrderArrivalTimeWindowsEnabled() && Intrinsics.areEqual(MobileOrderFinderDetailsViewModel.this.isArrivalWindowFragmentAvailable().getValue(), Boxing.boxBoolean(true))) {
                MobileOrderFinderDetailsViewModel.this.finderDetailsEventMutable.postValue(MobileOrderFinderDetailsEvent.ScheduleFetchArrivalWindows.INSTANCE);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.opp.dine.mvvm.restaurant.presentation.MobileOrderFinderDetailsViewModel$fetchArrivalWindows$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.opp.dine.mvvm.restaurant.presentation.MobileOrderFinderDetailsViewModel$fetchArrivalWindows$1", f = "MobileOrderFinderDetailsViewModel.kt", i = {0}, l = {173, 176}, m = "invokeSuspend", n = {"currentDelay"}, s = {"I$0"}, v = 1)
    static final class C00621 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $withDelay;
        int I$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00621(boolean z, Continuation<? super C00621> continuation) {
            super(2, continuation);
            this.$withDelay = z;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MobileOrderFinderDetailsViewModel.this.new C00621(this.$withDelay, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:26:0x006c, code lost:
        
            if (r8 == r0) goto L27;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r7.label
                r2 = 0
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L25
                if (r1 == r4) goto L21
                if (r1 != r3) goto L19
                kotlin.ResultKt.throwOnFailure(r8)
                kotlin.Result r8 = (kotlin.Result) r8
                java.lang.Object r8 = r8.unbox-impl()
                goto L6f
            L19:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L21:
                kotlin.ResultKt.throwOnFailure(r8)
                goto L4a
            L25:
                kotlin.ResultKt.throwOnFailure(r8)
                com.disney.wdpro.opp.dine.mvvm.restaurant.presentation.MobileOrderFinderDetailsViewModel r8 = com.disney.wdpro.opp.dine.mvvm.restaurant.presentation.MobileOrderFinderDetailsViewModel.this
                com.disney.wdpro.opp.dine.mvvm.restaurant.presentation.MobileOrderFinderDetailsViewModel.access$recordArrivalWindowsBeginEvent(r8)
                boolean r8 = r7.$withDelay
                if (r8 == 0) goto L4a
                com.disney.wdpro.opp.dine.mvvm.restaurant.presentation.MobileOrderFinderDetailsViewModel r8 = com.disney.wdpro.opp.dine.mvvm.restaurant.presentation.MobileOrderFinderDetailsViewModel.this
                boolean r8 = com.disney.wdpro.opp.dine.mvvm.restaurant.presentation.MobileOrderFinderDetailsViewModel.access$isDeepLink$p(r8)
                if (r8 == 0) goto L3c
                r8 = 4000(0xfa0, float:5.605E-42)
                goto L3e
            L3c:
                r8 = 2000(0x7d0, float:2.803E-42)
            L3e:
                long r5 = (long) r8
                r7.I$0 = r8
                r7.label = r4
                java.lang.Object r8 = kotlinx.coroutines.z0.b(r5, r7)
                if (r8 != r0) goto L4a
                goto L6e
            L4a:
                com.disney.wdpro.opp.dine.mvvm.restaurant.presentation.MobileOrderFinderDetailsViewModel r8 = com.disney.wdpro.opp.dine.mvvm.restaurant.presentation.MobileOrderFinderDetailsViewModel.this
                com.disney.wdpro.opp.dine.mvvm.restaurant.domain.use_case.MobileOrderFinderDetailsUseCases r8 = com.disney.wdpro.opp.dine.mvvm.restaurant.presentation.MobileOrderFinderDetailsViewModel.access$getUseCases$p(r8)
                com.disney.wdpro.opp.dine.mvvm.restaurant.domain.use_case.FetchArrivalWindowsUseCase r8 = r8.getFetchArrivalWindowsUseCase()
                com.disney.wdpro.opp.dine.mvvm.restaurant.presentation.MobileOrderFinderDetailsViewModel r1 = com.disney.wdpro.opp.dine.mvvm.restaurant.presentation.MobileOrderFinderDetailsViewModel.this
                gp.x r1 = com.disney.wdpro.opp.dine.mvvm.restaurant.presentation.MobileOrderFinderDetailsViewModel.access$getFinderItem$p(r1)
                if (r1 == 0) goto L61
                java.lang.String r1 = r1.getId()
                goto L62
            L61:
                r1 = r2
            L62:
                if (r1 != 0) goto L66
                java.lang.String r1 = ""
            L66:
                r7.label = r3
                java.lang.Object r8 = r8.mo301invokegIAlus(r1, r7)
                if (r8 != r0) goto L6f
            L6e:
                return r0
            L6f:
                com.disney.wdpro.opp.dine.mvvm.restaurant.presentation.MobileOrderFinderDetailsViewModel r0 = com.disney.wdpro.opp.dine.mvvm.restaurant.presentation.MobileOrderFinderDetailsViewModel.this
                com.disney.wdpro.opp.dine.mvvm.restaurant.presentation.MobileOrderFinderDetailsViewModel.access$onArrivalWindowsResponse(r0, r8)
                com.disney.wdpro.opp.dine.mvvm.restaurant.presentation.MobileOrderFinderDetailsViewModel r7 = com.disney.wdpro.opp.dine.mvvm.restaurant.presentation.MobileOrderFinderDetailsViewModel.this
                yo.i r8 = new yo.i
                r0 = 0
                r8.<init>(r2, r4, r0)
                com.disney.wdpro.opp.dine.mvvm.restaurant.presentation.MobileOrderFinderDetailsViewModel.access$updateArrivalWindows(r7, r8)
                kotlin.Unit r7 = kotlin.Unit.INSTANCE
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.disney.wdpro.opp.dine.mvvm.restaurant.presentation.MobileOrderFinderDetailsViewModel.C00621.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.opp.dine.mvvm.restaurant.presentation.MobileOrderFinderDetailsViewModel$freezeSelectedArrivalWindow$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.opp.dine.mvvm.restaurant.presentation.MobileOrderFinderDetailsViewModel$freezeSelectedArrivalWindow$1", f = "MobileOrderFinderDetailsViewModel.kt", i = {}, l = {147}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C00631 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $offerId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00631(String str, Continuation<? super C00631> continuation) {
            super(2, continuation);
            this.$offerId = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MobileOrderFinderDetailsViewModel.this.new C00631(this.$offerId, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MobileOrderFinderDetailsViewModel.this.selectedOfferId = this.$offerId;
                MobileOrderFinderDetailsViewModel.this.recordFreezeOfferBeginEvent();
                MobileOrderFinderDetailsViewModel.this.blockBackPress = true;
                FreezeArrivalWindowUseCase freezeArrivalWindowUseCase = MobileOrderFinderDetailsViewModel.this.useCases.getFreezeArrivalWindowUseCase();
                String str = this.$offerId;
                x xVar = MobileOrderFinderDetailsViewModel.this.finderItem;
                String id = xVar != null ? xVar.getId() : null;
                if (id == null) {
                    id = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
                }
                this.label = 1;
                obj = freezeArrivalWindowUseCase.invoke(str, id, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            MobileOrderFinderDetailsViewModel.this.onFreezeArrivalWindowResponse((MobileOrderFreezeArrivalWindowResponseModel) obj);
            MobileOrderFinderDetailsViewModel.this.finderDetailsStateMutable.postValue(new MobileOrderFinderDetailsState.Loading(true));
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.opp.dine.mvvm.restaurant.presentation.MobileOrderFinderDetailsViewModel$handleMobileOrderViewMenuCTAClick$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.opp.dine.mvvm.restaurant.presentation.MobileOrderFinderDetailsViewModel$handleMobileOrderViewMenuCTAClick$1", f = "MobileOrderFinderDetailsViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C00641 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ j $callToAction;
        final /* synthetic */ x $finderItem;
        final /* synthetic */ boolean $nowBrickSelected;
        int label;
        final /* synthetic */ MobileOrderFinderDetailsViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00641(j jVar, MobileOrderFinderDetailsViewModel mobileOrderFinderDetailsViewModel, x xVar, boolean z, Continuation<? super C00641> continuation) {
            super(2, continuation);
            this.$callToAction = jVar;
            this.this$0 = mobileOrderFinderDetailsViewModel;
            this.$finderItem = xVar;
            this.$nowBrickSelected = z;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C00641(this.$callToAction, this.this$0, this.$finderItem, this.$nowBrickSelected, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            j jVar = this.$callToAction;
            if (jVar instanceof MobileOrderViewMenuCTAModel) {
                this.this$0.useCases.getMobileOrderFinderDetailsAnalyticsUseCase().trackActionViewMenu(this.$finderItem);
            } else if (jVar instanceof MobileOrderOrderFoodCTAModel) {
                MobileOrderFinderDetailsAnalyticsUseCase mobileOrderFinderDetailsAnalyticsUseCase = this.this$0.useCases.getMobileOrderFinderDetailsAnalyticsUseCase();
                String name = this.$finderItem.getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                mobileOrderFinderDetailsAnalyticsUseCase.trackActionOrderFood(name);
            }
            FrozenArrivalWindow frozenArrivalWindow = null;
            this.this$0.finderDetailsEventMutable.postValue(new MobileOrderFinderDetailsEvent.NavigateToMenu(frozenArrivalWindow, this.$nowBrickSelected, 1, frozenArrivalWindow));
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.opp.dine.mvvm.restaurant.presentation.MobileOrderFinderDetailsViewModel$handleOrderFoodCTAAndNavigateToMenu$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.opp.dine.mvvm.restaurant.presentation.MobileOrderFinderDetailsViewModel$handleOrderFoodCTAAndNavigateToMenu$1", f = "MobileOrderFinderDetailsViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C00651 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ x $finderItem;
        final /* synthetic */ boolean $nowBrickSelected;
        int label;
        final /* synthetic */ MobileOrderFinderDetailsViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00651(x xVar, MobileOrderFinderDetailsViewModel mobileOrderFinderDetailsViewModel, boolean z, Continuation<? super C00651> continuation) {
            super(2, continuation);
            this.$finderItem = xVar;
            this.this$0 = mobileOrderFinderDetailsViewModel;
            this.$nowBrickSelected = z;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C00651(this.$finderItem, this.this$0, this.$nowBrickSelected, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            x xVar = this.$finderItem;
            if (xVar != null) {
                MobileOrderFinderDetailsAnalyticsUseCase mobileOrderFinderDetailsAnalyticsUseCase = this.this$0.useCases.getMobileOrderFinderDetailsAnalyticsUseCase();
                String name = xVar.getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                mobileOrderFinderDetailsAnalyticsUseCase.trackActionOrderFood(name);
            }
            FrozenArrivalWindow frozenArrivalWindow = null;
            this.this$0.finderDetailsEventMutable.postValue(new MobileOrderFinderDetailsEvent.NavigateToMenu(frozenArrivalWindow, this.$nowBrickSelected, 1, frozenArrivalWindow));
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.opp.dine.mvvm.restaurant.presentation.MobileOrderFinderDetailsViewModel$onArrivalWindowSelected$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.opp.dine.mvvm.restaurant.presentation.MobileOrderFinderDetailsViewModel$onArrivalWindowSelected$1", f = "MobileOrderFinderDetailsViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C00661 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ MobileOrderArrivalWindowTimeBrickModel $selectedArrivalWindowTimeBrickModel;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00661(MobileOrderArrivalWindowTimeBrickModel mobileOrderArrivalWindowTimeBrickModel, Continuation<? super C00661> continuation) {
            super(2, continuation);
            this.$selectedArrivalWindowTimeBrickModel = mobileOrderArrivalWindowTimeBrickModel;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MobileOrderFinderDetailsViewModel.this.new C00661(this.$selectedArrivalWindowTimeBrickModel, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            x xVar = MobileOrderFinderDetailsViewModel.this.finderItem;
            List<MobileOrderArrivalWindowTimeBrickModel> list = MobileOrderFinderDetailsViewModel.this.arrivalWindowTimeBrickModelList;
            if (xVar != null && list != null) {
                MobileOrderFinderDetailsViewModel.this.nowBrickSelected = OppDineArrivalWindowOrderUtils.isNowBrickSelected(this.$selectedArrivalWindowTimeBrickModel.getStartTime());
                MobileOrderFinderDetailsViewModel.this.useCases.getMobileOrderFinderDetailsAnalyticsUseCase().trackActionSelectTime(xVar, this.$selectedArrivalWindowTimeBrickModel, list, MobileOrderFinderDetailsViewModel.this.nowBrickSelected);
                MobileOrderFinderDetailsViewModel.this.finderDetailsStateMutable.postValue(new MobileOrderFinderDetailsState.ArrivalWindowSelected(this.$selectedArrivalWindowTimeBrickModel));
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.opp.dine.mvvm.restaurant.presentation.MobileOrderFinderDetailsViewModel$onArrivalWindowsResponse$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.opp.dine.mvvm.restaurant.presentation.MobileOrderFinderDetailsViewModel$onArrivalWindowsResponse$1", f = "MobileOrderFinderDetailsViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C00671 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ Object $result;
        int label;
        final /* synthetic */ MobileOrderFinderDetailsViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00671(Object obj, MobileOrderFinderDetailsViewModel mobileOrderFinderDetailsViewModel, Continuation<? super C00671> continuation) {
            super(2, continuation);
            this.$result = obj;
            this.this$0 = mobileOrderFinderDetailsViewModel;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C00671(this.$result, this.this$0, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            i displayErrorArrivalWindowItem;
            MobileOrderFinderDetailsViewModel mobileOrderFinderDetailsViewModel;
            List<MobileOrderArrivalWindowTimeBrickModel> list;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (Result.isSuccess-impl(this.$result)) {
                OppTimeFormatter oppTimeFormatter = this.this$0.oppTimeFormatter;
                Object obj2 = this.$result;
                List listMapArrivalWindowResponseToRecyclerModels = OppDineArrivalWindowOrderUtils.mapArrivalWindowResponseToRecyclerModels(oppTimeFormatter, (ArrivalWindowResponseModel) (Result.isFailure-impl(obj2) ? null : obj2));
                Intrinsics.checkNotNullExpressionValue(listMapArrivalWindowResponseToRecyclerModels, "mapArrivalWindowResponseToRecyclerModels(...)");
                List list2 = CollectionsKt.toList(listMapArrivalWindowResponseToRecyclerModels);
                this.this$0.arrivalWindowTimeBrickModelList = list2;
                List list3 = this.this$0.arrivalWindowTimeBrickModelList;
                displayErrorArrivalWindowItem = (list3 == null || list3.isEmpty()) ? this.this$0.getDisplayErrorArrivalWindowItem() : new i(this.this$0.arrivalWindowTimeBrickModelList, false, 0L);
                this.this$0.recordArrivalWindowsSuccessEvent(list2.size());
            } else if (ChangeArrivalWindowResultExtensionsKt.isMissingAvailableOffers(this.$result)) {
                this.this$0.recordArrivalWindowsFailureEvent(MobileOrderFinderDetailsViewModel.MISSING_OFFERS_ERROR_DESCRIPTION);
                displayErrorArrivalWindowItem = new i((List) null, false, 2L);
            } else {
                Throwable th = Result.exceptionOrNull-impl(this.$result);
                if (th != null) {
                    MobileOrderFinderDetailsViewModel mobileOrderFinderDetailsViewModel2 = this.this$0;
                    mobileOrderFinderDetailsViewModel2.recordArrivalWindowsFailureEvent(th);
                    x xVar = mobileOrderFinderDetailsViewModel2.finderItem;
                    if (xVar != null) {
                        mobileOrderFinderDetailsViewModel2.useCases.getMobileOrderFinderDetailErrorEventUseCase().recordInitializationFreezeArrivalWindowsErrorEvent(th, xVar);
                    }
                }
                displayErrorArrivalWindowItem = this.this$0.getDisplayErrorArrivalWindowItem();
                this.this$0.getFinderDetailsEvent().postValue(new MobileOrderFinderDetailsEvent.ShowErrorBanner(this.this$0.mobileOrderCopyProvider.getFinderDetailsArrivalWindowsUnableArrivalWindowsError()));
            }
            this.this$0.updateArrivalWindows(displayErrorArrivalWindowItem);
            x xVar2 = this.this$0.finderItem;
            if (xVar2 != null && (list = (mobileOrderFinderDetailsViewModel = this.this$0).arrivalWindowTimeBrickModelList) != null) {
                mobileOrderFinderDetailsViewModel.useCases.getMobileOrderFinderDetailsAnalyticsUseCase().trackArrivalWindowLoadAction(xVar2, list);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.opp.dine.mvvm.restaurant.presentation.MobileOrderFinderDetailsViewModel$onBackPressed$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.opp.dine.mvvm.restaurant.presentation.MobileOrderFinderDetailsViewModel$onBackPressed$1", f = "MobileOrderFinderDetailsViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C00681 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $launchedFromArrivalWindowErrorScreen;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00681(boolean z, Continuation<? super C00681> continuation) {
            super(2, continuation);
            this.$launchedFromArrivalWindowErrorScreen = z;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MobileOrderFinderDetailsViewModel.this.new C00681(this.$launchedFromArrivalWindowErrorScreen, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (MobileOrderFinderDetailsViewModel.this.blockBackPress) {
                return Unit.INSTANCE;
            }
            if (this.$launchedFromArrivalWindowErrorScreen) {
                MobileOrderFinderDetailsViewModel.this.finderDetailsEventMutable.postValue(MobileOrderFinderDetailsEvent.NavigateToLocationsList.INSTANCE);
            } else {
                MobileOrderFinderDetailsViewModel.this.finderDetailsEventMutable.postValue(MobileOrderFinderDetailsEvent.NavigateBack.INSTANCE);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.opp.dine.mvvm.restaurant.presentation.MobileOrderFinderDetailsViewModel$onFreezeArrivalWindowResponse$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.opp.dine.mvvm.restaurant.presentation.MobileOrderFinderDetailsViewModel$onFreezeArrivalWindowResponse$1", f = "MobileOrderFinderDetailsViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C00691 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ MobileOrderFreezeArrivalWindowResponseModel $result;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00691(MobileOrderFreezeArrivalWindowResponseModel mobileOrderFreezeArrivalWindowResponseModel, Continuation<? super C00691> continuation) {
            super(2, continuation);
            this.$result = mobileOrderFreezeArrivalWindowResponseModel;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MobileOrderFinderDetailsViewModel.this.new C00691(this.$result, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            String requestId;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            MobileOrderFinderDetailsViewModel.this.blockBackPress = false;
            MobileOrderFinderDetailsViewModel.this.finderDetailsStateMutable.postValue(new MobileOrderFinderDetailsState.Loading(false));
            if (this.$result.getSuccessfulResponseModel() != null) {
                FreezeArrivalWindowResponseModel successfulResponseModel = this.$result.getSuccessfulResponseModel();
                boolean zIsRecommendedArrivalWindow = ArrivalWindowExtensionKt.isRecommendedArrivalWindow(successfulResponseModel);
                ArrivalWindowOffer arrivalWindowOffer = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
                if (zIsRecommendedArrivalWindow) {
                    com.disney.wdpro.commons.livedata.b bVar = MobileOrderFinderDetailsViewModel.this.finderDetailsEventMutable;
                    String simpleName = MobileOrderFinderDetailsActivity.class.getSimpleName();
                    Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
                    bVar.postValue(new MobileOrderFinderDetailsEvent.NavigateToArrivalWindowErrorScreen(new ArrivalWindowErrorModel(false, simpleName, MobileOrderFinderDetailsViewModel.this.finderItem, ArrivalWindowExtensionKt.mapPreviousOfferToRecommendArrivalWindowModel(successfulResponseModel), successfulResponseModel != null ? successfulResponseModel.getOffer() : null, (successfulResponseModel == null || (requestId = successfulResponseModel.getRequestId()) == null) ? FetchHomeLocationsUseCaseImpl.EMPTY_STRING : requestId, MobileOrderFinderDetailsViewModel.this.nowBrickSelected, false, MobileOrderFinderDetailsViewModel.this.completionDeeplink, 128, null)));
                } else {
                    x xVar = MobileOrderFinderDetailsViewModel.this.finderItem;
                    ArrivalWindowOffer id = xVar != null ? xVar.getId() : null;
                    if (id != null) {
                        arrivalWindowOffer = id;
                    }
                    if (!ArrivalWindowExtensionKt.isValidInformation(successfulResponseModel, arrivalWindowOffer)) {
                        MobileOrderFinderDetailsViewModel.this.finderDetailsStateMutable.postValue(MobileOrderFinderDetailsState.ShowArrivalWindowError.INSTANCE);
                        return Unit.INSTANCE;
                    }
                    MobileOrderFinderDetailsViewModel.this.recordFreezeOfferSuccessEvent();
                    MobileOrderFinderDetailsViewModel.this.recordLoadMenuBeginEvent();
                    MobileOrderFinderDetailsViewModel.this.getFinderDetailsEvent().postValue(new MobileOrderFinderDetailsEvent.NavigateToMenu(new FrozenArrivalWindow(successfulResponseModel.getRequestId(), successfulResponseModel.getOffer()), MobileOrderFinderDetailsViewModel.this.nowBrickSelected));
                }
            } else {
                Throwable throwable = this.$result.getThrowable();
                if (throwable != null) {
                    MobileOrderFinderDetailsViewModel mobileOrderFinderDetailsViewModel = MobileOrderFinderDetailsViewModel.this;
                    MobileOrderFreezeArrivalWindowResponseModel mobileOrderFreezeArrivalWindowResponseModel = this.$result;
                    x xVar2 = mobileOrderFinderDetailsViewModel.finderItem;
                    if (xVar2 != null) {
                        mobileOrderFinderDetailsViewModel.useCases.getMobileOrderFinderDetailErrorEventUseCase().recordInitializationFreezeArrivalWindowsErrorEvent(throwable, xVar2);
                    }
                    if (mobileOrderFreezeArrivalWindowResponseModel.isMaxOrderBookingError()) {
                        mobileOrderFinderDetailsViewModel.recordFreezeOfferFailureEvent();
                        mobileOrderFinderDetailsViewModel.finderDetailsEventMutable.postValue(MobileOrderFinderDetailsEvent.NavigateToOrderLimitReachedScreen.INSTANCE);
                        return Unit.INSTANCE;
                    }
                    mobileOrderFinderDetailsViewModel.recordFreezeOfferFailureEvent(throwable);
                    com.disney.wdpro.commons.livedata.b bVar2 = mobileOrderFinderDetailsViewModel.finderDetailsEventMutable;
                    String simpleName2 = MobileOrderFinderDetailsActivity.class.getSimpleName();
                    Intrinsics.checkNotNullExpressionValue(simpleName2, "getSimpleName(...)");
                    bVar2.postValue(new MobileOrderFinderDetailsEvent.NavigateToArrivalWindowErrorScreen(new ArrivalWindowErrorModel(true, simpleName2, mobileOrderFinderDetailsViewModel.finderItem, null, null, null, false, false, mobileOrderFinderDetailsViewModel.completionDeeplink, 248, null)));
                }
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.opp.dine.mvvm.restaurant.presentation.MobileOrderFinderDetailsViewModel$updateArrivalWindows$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.opp.dine.mvvm.restaurant.presentation.MobileOrderFinderDetailsViewModel$updateArrivalWindows$1", f = "MobileOrderFinderDetailsViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C00701 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ i $arrivalWindowItem;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00701(i iVar, Continuation<? super C00701> continuation) {
            super(2, continuation);
            this.$arrivalWindowItem = iVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MobileOrderFinderDetailsViewModel.this.new C00701(this.$arrivalWindowItem, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            MobileOrderFinderDetailsViewModel.this.finderDetailsStateMutable.postValue(new MobileOrderFinderDetailsState.UpdateArrivalWindows(this.$arrivalWindowItem));
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public MobileOrderFinderDetailsViewModel(@Named(MobileOrderLocationsRepositoryModule.MO_DISPATCHER_PROVIDER) @NotNull oq.b bVar, @NotNull MobileOrderLiveConfigurations mobileOrderLiveConfigurations, @NotNull MobileOrderCopyProvider mobileOrderCopyProvider, @NotNull OppTimeFormatter oppTimeFormatter, @NotNull MobileOrderFinderDetailsUseCases mobileOrderFinderDetailsUseCases) {
        Intrinsics.checkNotNullParameter(bVar, "dispatcherProvider");
        Intrinsics.checkNotNullParameter(mobileOrderLiveConfigurations, "mobileOrderLiveConfigurations");
        Intrinsics.checkNotNullParameter(mobileOrderCopyProvider, "mobileOrderCopyProvider");
        Intrinsics.checkNotNullParameter(oppTimeFormatter, "oppTimeFormatter");
        Intrinsics.checkNotNullParameter(mobileOrderFinderDetailsUseCases, "useCases");
        this.dispatcherProvider = bVar;
        this.mobileOrderLiveConfigurations = mobileOrderLiveConfigurations;
        this.mobileOrderCopyProvider = mobileOrderCopyProvider;
        this.oppTimeFormatter = oppTimeFormatter;
        this.useCases = mobileOrderFinderDetailsUseCases;
        this.completionDeeplink = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
        this.selectedOfferId = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
        this.isArrivalWindowFragmentAvailable = new r0<>();
        this.finderDetailsStateMutable = new r0<>();
        this.finderDetailsEventMutable = new com.disney.wdpro.commons.livedata.b<>();
    }

    private final void fetchArrivalWindows(boolean withDelay) {
        kotlinx.coroutines.i.d(s1.a(this), this.dispatcherProvider.io(), (kotlinx.coroutines.r0) null, new C00621(withDelay, null), 2, (Object) null);
    }

    static /* synthetic */ void fetchArrivalWindows$default(MobileOrderFinderDetailsViewModel mobileOrderFinderDetailsViewModel, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        mobileOrderFinderDetailsViewModel.fetchArrivalWindows(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final i getDisplayErrorArrivalWindowItem() {
        return new i((List) null, false, 1L);
    }

    private final boolean isValidThrowable(Throwable throwable) {
        return (throwable != null ? throwable.getMessage() : null) != null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onArrivalWindowsResponse(Object result) {
        kotlinx.coroutines.i.d(s1.a(this), this.dispatcherProvider.io(), (kotlinx.coroutines.r0) null, new C00671(result, this, null), 2, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onFreezeArrivalWindowResponse(MobileOrderFreezeArrivalWindowResponseModel result) {
        kotlinx.coroutines.i.d(s1.a(this), this.dispatcherProvider.io(), (kotlinx.coroutines.r0) null, new C00691(result, null), 2, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void recordArrivalWindowsBeginEvent() {
        MobileOrderFinderDetailsRecordEventUseCase mobileOrderFinderDetailsRecordEventUseCase = this.useCases.getMobileOrderFinderDetailsRecordEventUseCase();
        x xVar = this.finderItem;
        String id = xVar != null ? xVar.getId() : null;
        if (id == null) {
            id = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
        }
        mobileOrderFinderDetailsRecordEventUseCase.recordArrivalWindowsEvent(new MobileOrderLocationDetailsEventRecorder.ArrivalWindowsParams.Begin(id, (e) null, (xq.c) null, 6, (DefaultConstructorMarker) null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void recordArrivalWindowsFailureEvent(Throwable throwable) {
        String message;
        MobileOrderFinderDetailsRecordEventUseCase mobileOrderFinderDetailsRecordEventUseCase = this.useCases.getMobileOrderFinderDetailsRecordEventUseCase();
        x xVar = this.finderItem;
        String id = xVar != null ? xVar.getId() : null;
        if (id == null) {
            id = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
            message = id;
        } else {
            message = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
        }
        LoadMenuErrorType loadMenuErrorType = LoadMenuErrorType.Services;
        if (isValidThrowable(throwable)) {
            message = throwable.getMessage();
        }
        mobileOrderFinderDetailsRecordEventUseCase.recordArrivalWindowsEvent(new MobileOrderLocationDetailsEventRecorder.ArrivalWindowsParams.Failure(id, loadMenuErrorType, message, e.ERROR, xq.c.Failure, z.a(throwable)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void recordArrivalWindowsSuccessEvent(int offers) {
        MobileOrderFinderDetailsRecordEventUseCase mobileOrderFinderDetailsRecordEventUseCase = this.useCases.getMobileOrderFinderDetailsRecordEventUseCase();
        x xVar = this.finderItem;
        String id = xVar != null ? xVar.getId() : null;
        if (id == null) {
            id = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
        }
        mobileOrderFinderDetailsRecordEventUseCase.recordArrivalWindowsEvent(new MobileOrderLocationDetailsEventRecorder.ArrivalWindowsParams.Success(id, offers, (e) null, (xq.c) null, 12, (DefaultConstructorMarker) null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void recordFreezeOfferBeginEvent() {
        MobileOrderFinderDetailsRecordEventUseCase mobileOrderFinderDetailsRecordEventUseCase = this.useCases.getMobileOrderFinderDetailsRecordEventUseCase();
        x xVar = this.finderItem;
        String id = xVar != null ? xVar.getId() : null;
        if (id == null) {
            id = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
        }
        mobileOrderFinderDetailsRecordEventUseCase.recordFreezeOfferEvent(new MobileOrderLocationDetailsEventRecorder.FreezeOfferParams.Begin(id, this.selectedOfferId, (e) null, (xq.c) null, 12, (DefaultConstructorMarker) null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void recordFreezeOfferFailureEvent() {
        MobileOrderFinderDetailsRecordEventUseCase mobileOrderFinderDetailsRecordEventUseCase = this.useCases.getMobileOrderFinderDetailsRecordEventUseCase();
        x xVar = this.finderItem;
        String id = xVar != null ? xVar.getId() : null;
        if (id == null) {
            id = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
        }
        mobileOrderFinderDetailsRecordEventUseCase.recordFreezeOfferEvent(new MobileOrderLocationDetailsEventRecorder.FreezeOfferParams.Failure(id, this.selectedOfferId, MobileOrderLocationDetailsEventRecorder.FreezeOfferError.MaxOrders, (String) null, (e) null, (xq.c) null, (String) null, 120, (DefaultConstructorMarker) null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void recordFreezeOfferSuccessEvent() {
        MobileOrderFinderDetailsRecordEventUseCase mobileOrderFinderDetailsRecordEventUseCase = this.useCases.getMobileOrderFinderDetailsRecordEventUseCase();
        x xVar = this.finderItem;
        String id = xVar != null ? xVar.getId() : null;
        if (id == null) {
            id = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
        }
        mobileOrderFinderDetailsRecordEventUseCase.recordFreezeOfferEvent(new MobileOrderLocationDetailsEventRecorder.FreezeOfferParams.Success(id, this.selectedOfferId, (e) null, (xq.c) null, 12, (DefaultConstructorMarker) null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void recordLoadMenuBeginEvent() {
        MobileOrderFinderDetailsRecordEventUseCase mobileOrderFinderDetailsRecordEventUseCase = this.useCases.getMobileOrderFinderDetailsRecordEventUseCase();
        String str = this.selectedOfferId;
        x xVar = this.finderItem;
        String id = xVar != null ? xVar.getId() : null;
        if (id == null) {
            id = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
        }
        mobileOrderFinderDetailsRecordEventUseCase.recordLoadMenuEvent(new MobileOrderLocationDetailsEventRecorder.LoadMenuParams.Begin(str, id, (e) null, (xq.c) null, this.isQrCode, this.isDeepLink, 12, (DefaultConstructorMarker) null));
    }

    public static /* synthetic */ void requestArrivalWindows$default(MobileOrderFinderDetailsViewModel mobileOrderFinderDetailsViewModel, x xVar, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        mobileOrderFinderDetailsViewModel.requestArrivalWindows(xVar, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateArrivalWindows(i arrivalWindowItem) {
        kotlinx.coroutines.i.d(s1.a(this), this.dispatcherProvider.io(), (kotlinx.coroutines.r0) null, new C00701(arrivalWindowItem, null), 2, (Object) null);
    }

    public final void checkAndScheduleArrivalWindowRefresh(@NotNull x finderItem) {
        Intrinsics.checkNotNullParameter(finderItem, "finderItem");
        kotlinx.coroutines.i.d(s1.a(this), this.dispatcherProvider.io(), (kotlinx.coroutines.r0) null, new AnonymousClass1(finderItem, null), 2, (Object) null);
    }

    public final void freezeSelectedArrivalWindow(@NotNull String offerId) {
        Intrinsics.checkNotNullParameter(offerId, "offerId");
        kotlinx.coroutines.i.d(s1.a(this), this.dispatcherProvider.io(), (kotlinx.coroutines.r0) null, new C00631(offerId, null), 2, (Object) null);
    }

    @NotNull
    public final com.disney.wdpro.commons.livedata.b<MobileOrderFinderDetailsEvent> getFinderDetailsEvent() {
        return this.finderDetailsEventMutable;
    }

    @NotNull
    public final r0<MobileOrderFinderDetailsState> getFinderDetailsState() {
        return this.finderDetailsStateMutable;
    }

    public final void handleMobileOrderViewMenuCTAClick(@Nullable x finderItem, @Nullable j callToAction, boolean nowBrickSelected) {
        if (finderItem == null) {
            return;
        }
        kotlinx.coroutines.i.d(s1.a(this), this.dispatcherProvider.io(), (kotlinx.coroutines.r0) null, new C00641(callToAction, this, finderItem, nowBrickSelected, null), 2, (Object) null);
    }

    public final void handleOrderFoodCTAAndNavigateToMenu(@Nullable x finderItem, boolean nowBrickSelected) {
        kotlinx.coroutines.i.d(s1.a(this), this.dispatcherProvider.io(), (kotlinx.coroutines.r0) null, new C00651(finderItem, this, nowBrickSelected, null), 2, (Object) null);
    }

    @NotNull
    public final r0<Boolean> isArrivalWindowFragmentAvailable() {
        return this.isArrivalWindowFragmentAvailable;
    }

    public final void onArrivalWindowSelected(@NotNull MobileOrderArrivalWindowTimeBrickModel selectedArrivalWindowTimeBrickModel) {
        Intrinsics.checkNotNullParameter(selectedArrivalWindowTimeBrickModel, "selectedArrivalWindowTimeBrickModel");
        kotlinx.coroutines.i.d(s1.a(this), this.dispatcherProvider.io(), (kotlinx.coroutines.r0) null, new C00661(selectedArrivalWindowTimeBrickModel, null), 2, (Object) null);
    }

    public final void onBackPressed(boolean launchedFromArrivalWindowErrorScreen) {
        kotlinx.coroutines.i.d(s1.a(this), this.dispatcherProvider.io(), (kotlinx.coroutines.r0) null, new C00681(launchedFromArrivalWindowErrorScreen, null), 2, (Object) null);
    }

    public final void onStateLoaded() {
        this.useCases.getMobileOrderFinderDetailsAnalyticsUseCase().endTimeTrackingAction();
    }

    public final void requestArrivalWindows(@NotNull x finderItem, boolean withDelay) {
        Intrinsics.checkNotNullParameter(finderItem, "finderItem");
        setFinderItem(finderItem);
        fetchArrivalWindows(withDelay);
    }

    public final void scheduleArrivalWindowRefreshAfterResumed() {
        if (!this.scheduleArrivalWindowRefresh) {
            this.scheduleArrivalWindowRefresh = true;
            return;
        }
        this.scheduleArrivalWindowRefresh = false;
        x xVar = this.finderItem;
        if (xVar != null) {
            checkAndScheduleArrivalWindowRefresh(xVar);
        }
    }

    public final void sendFlagsDeepLink(boolean isQrCode, boolean isDeepLink) {
        this.isDeepLink = isDeepLink;
        this.isQrCode = isQrCode;
    }

    public final void setFinderItem(@NotNull x finderItem) {
        Intrinsics.checkNotNullParameter(finderItem, "finderItem");
        this.finderItem = finderItem;
    }

    public final void trackDeepLinkFacilityDetailsErrorEvent(@NotNull String facilityId) {
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        this.useCases.getMobileOrderFinderDetailErrorEventUseCase().recordDeepLinkFacilityDetailsErrorEvent(facilityId);
    }

    public final void trackRestaurantDetailsState(@Nullable x finderItem) {
        if (finderItem != null) {
            this.useCases.getMobileOrderFinderDetailsAnalyticsUseCase().trackRestaurantDetails(finderItem);
        }
    }

    public final void trackViewMenuCTA(@Nullable x finderItem) {
        if (finderItem != null) {
            MobileOrderFinderDetailsAnalyticsUseCase mobileOrderFinderDetailsAnalyticsUseCase = this.useCases.getMobileOrderFinderDetailsAnalyticsUseCase();
            String name = finderItem.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            mobileOrderFinderDetailsAnalyticsUseCase.trackActionOrderFood(name);
        }
    }

    public final void updateCompletionDeeplink(@NotNull String completionDeeplink) {
        Intrinsics.checkNotNullParameter(completionDeeplink, "completionDeeplink");
        this.completionDeeplink = completionDeeplink;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void recordFreezeOfferFailureEvent(Throwable throwable) {
        String str;
        MobileOrderFinderDetailsRecordEventUseCase mobileOrderFinderDetailsRecordEventUseCase = this.useCases.getMobileOrderFinderDetailsRecordEventUseCase();
        x xVar = this.finderItem;
        String id = xVar != null ? xVar.getId() : null;
        if (id == null) {
            id = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
            str = id;
        } else {
            str = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
        }
        String str2 = this.selectedOfferId;
        String message = str;
        MobileOrderLocationDetailsEventRecorder.FreezeOfferError freezeOfferError = MobileOrderLocationDetailsEventRecorder.FreezeOfferError.Services;
        if (isValidThrowable(throwable)) {
            message = throwable.getMessage();
        }
        mobileOrderFinderDetailsRecordEventUseCase.recordFreezeOfferEvent(new MobileOrderLocationDetailsEventRecorder.FreezeOfferParams.Failure(id, str2, freezeOfferError, message, e.ERROR, xq.c.Failure, z.a(throwable)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void recordArrivalWindowsFailureEvent(String errorDescription) {
        MobileOrderFinderDetailsRecordEventUseCase mobileOrderFinderDetailsRecordEventUseCase = this.useCases.getMobileOrderFinderDetailsRecordEventUseCase();
        x xVar = this.finderItem;
        String id = xVar != null ? xVar.getId() : null;
        if (id == null) {
            id = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
        }
        mobileOrderFinderDetailsRecordEventUseCase.recordArrivalWindowsEvent(new MobileOrderLocationDetailsEventRecorder.ArrivalWindowsParams.Failure(id, LoadMenuErrorType.Services, errorDescription, (e) null, (xq.c) null, (String) null, 56, (DefaultConstructorMarker) null));
    }
}
