package com.go.disney.disneycruise.athome.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import com.go.disney.disneycruise.analytics.AdobeAnalyticsHelper;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.data.AtHomeGuestData;
import com.go.disney.disneycruise.athome.embarking.AtHomeToOnboardDataBinder;
import com.go.disney.disneycruise.athome.manager.ResponseListener;
import com.go.disney.disneycruise.athome.model.reservation.Guest;
import com.go.disney.disneycruise.athome.model.reservation.Item;
import com.go.disney.disneycruise.athome.model.reservation.PastVoyageItem;
import com.go.disney.disneycruise.athome.model.reservation.ResProfile;
import com.go.disney.disneycruise.athome.model.reservation.ReservationDataClass;
import com.go.disney.disneycruise.athome.repository.ReservationsRepository;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.go.disney.disneycruise.athome.utils.AtHomeAnalytics;
import com.go.disney.disneycruise.athome.utils.Constants;
import com.go.disney.disneycruise.athome.utils.ReservationUtils;
import com.go.disney.disneycruise.athome.utils.UserReservations;
import com.go.disney.disneycruise.athome.vendomatic.AtHomeConfigPreference;
import com.go.disney.disneycruise.identity.AdobeIdentityHelper;
import com.go.disney.disneycruise.identity.AuthType;
import com.go.disney.disneycruise.network.NetworkConnectionHelper;
import com.go.disney.disneycruise.settings.GtmConfig;
import com.go.disney.disneycruise.util.NotificationsPermissionHelper;
import com.go.disney.disneycruise.util.SingleLiveEvent;
import com.google.common.collect.Maps;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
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
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: ReservationListViewModel.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000®\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001BY\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0015¢\u0006\u0004\b\u0016\u0010\u0017J\u000e\u00107\u001a\u0002082\u0006\u00109\u001a\u000204J\u0010\u0010:\u001a\u0002082\u0006\u00109\u001a\u000204H\u0002J\u0016\u0010;\u001a\u0002082\f\u0010<\u001a\b\u0012\u0004\u0012\u00020\"0#H\u0002J\u0010\u0010=\u001a\u0002082\u0006\u0010>\u001a\u00020\u001aH\u0002J\u0010\u0010?\u001a\u0002082\u0006\u0010@\u001a\u000204H\u0007J\u0006\u0010A\u001a\u000208J\u0006\u0010B\u001a\u000208J\b\u0010C\u001a\u000208H\u0007J\u0010\u0010D\u001a\u0002082\u0006\u0010@\u001a\u000204H\u0007J\u0006\u0010E\u001a\u000208J\u000e\u0010F\u001a\u0002082\u0006\u0010G\u001a\u000204J\u0006\u0010H\u001a\u000208J*\u0010I\u001a\u0002082\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010J\u001a\u00020K2\b\u0010L\u001a\u0004\u0018\u0001042\b\u0010M\u001a\u0004\u0018\u00010\u001aJ\u0012\u0010N\u001a\u00060Oj\u0002`P2\u0006\u0010M\u001a\u00020\u001aJ$\u0010Q\u001a\u00060Oj\u0002`P2\u0006\u0010R\u001a\u00020K2\u0006\u0010S\u001a\u00020K2\u0006\u0010T\u001a\u00020KH\u0002J\u0006\u0010U\u001a\u00020(J\u0018\u0010V\u001a\u0002082\b\u0010W\u001a\u0004\u0018\u0001042\u0006\u0010X\u001a\u00020YJ\u0010\u0010Z\u001a\u0002082\b\u0010[\u001a\u0004\u0018\u00010\\J\u0010\u0010]\u001a\u0002082\b\u0010^\u001a\u0004\u0018\u00010\"J\u0006\u0010_\u001a\u000208J\u0006\u0010`\u001a\u000208R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u001c8F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001eR(\u0010\u001f\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\"\u0012\n\u0012\b\u0012\u0004\u0012\u00020$0#\u0018\u00010!0 X\u0082\u0004¢\u0006\u0002\n\u0000R+\u0010%\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\"\u0012\n\u0012\b\u0012\u0004\u0012\u00020$0#\u0018\u00010!0\u001c8F¢\u0006\u0006\u001a\u0004\b&\u0010\u001eR\u0014\u0010'\u001a\b\u0012\u0004\u0012\u00020(0\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010)\u001a\b\u0012\u0004\u0012\u00020(0\u001c8F¢\u0006\u0006\u001a\u0004\b*\u0010\u001eR\u0016\u0010+\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\"0\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010,\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\"0\u001c8F¢\u0006\u0006\u001a\u0004\b-\u0010\u001eR\u000e\u0010.\u001a\u00020(X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010/\u001a\u00020(8F¢\u0006\u0006\u001a\u0004\b0\u00101R\u000e\u00102\u001a\u00020(X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00103\u001a\u0004\u0018\u000104X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u00020(X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u00106\u001a\u00020(8F¢\u0006\u0006\u001a\u0004\b6\u00101¨\u0006a"}, d2 = {"Lcom/go/disney/disneycruise/athome/viewmodel/ReservationListViewModel;", "Lcom/go/disney/disneycruise/athome/viewmodel/BaseViewModel;", "reservationsRepository", "Lcom/go/disney/disneycruise/athome/repository/ReservationsRepository;", "notificationsPermissionHelper", "Lcom/go/disney/disneycruise/util/NotificationsPermissionHelper;", "networkConnectionHelper", "Lcom/go/disney/disneycruise/network/NetworkConnectionHelper;", "atHomeToOnboardDataBinder", "Lcom/go/disney/disneycruise/athome/embarking/AtHomeToOnboardDataBinder;", "gtmConfig", "Lcom/go/disney/disneycruise/settings/GtmConfig;", "atHomeConfigPreference", "Lcom/go/disney/disneycruise/athome/vendomatic/AtHomeConfigPreference;", "defaultDispatcher", "Lkotlinx/coroutines/CoroutineDispatcher;", "adobeIdentityHelper", "Lcom/go/disney/disneycruise/identity/AdobeIdentityHelper;", "atHomeGuestData", "Lcom/go/disney/disneycruise/athome/data/AtHomeGuestData;", "atHomeAnalytics", "Lcom/go/disney/disneycruise/athome/utils/AtHomeAnalytics;", "<init>", "(Lcom/go/disney/disneycruise/athome/repository/ReservationsRepository;Lcom/go/disney/disneycruise/util/NotificationsPermissionHelper;Lcom/go/disney/disneycruise/network/NetworkConnectionHelper;Lcom/go/disney/disneycruise/athome/embarking/AtHomeToOnboardDataBinder;Lcom/go/disney/disneycruise/settings/GtmConfig;Lcom/go/disney/disneycruise/athome/vendomatic/AtHomeConfigPreference;Lkotlinx/coroutines/CoroutineDispatcher;Lcom/go/disney/disneycruise/identity/AdobeIdentityHelper;Lcom/go/disney/disneycruise/athome/data/AtHomeGuestData;Lcom/go/disney/disneycruise/athome/utils/AtHomeAnalytics;)V", "_reservationsData", "Landroidx/lifecycle/MutableLiveData;", "Lcom/go/disney/disneycruise/athome/model/reservation/ReservationDataClass;", "reservationsData", "Landroidx/lifecycle/LiveData;", "getReservationsData", "()Landroidx/lifecycle/LiveData;", "_currentReservationData", "Lcom/go/disney/disneycruise/util/SingleLiveEvent;", "Lkotlin/Pair;", "Lcom/go/disney/disneycruise/athome/model/reservation/Item;", "", "Lcom/go/disney/disneycruise/athome/model/reservation/ResProfile;", "currentReservationData", "getCurrentReservationData", "_forcePaymentBackNavigation", "", "forceBackNavigation", "getForceBackNavigation", "_reservationData", "reservationData", "getReservationData", "_reservationsServiceExecuting", "reservationsServiceExecuting", "getReservationsServiceExecuting", "()Z", "pendingWebFlowReservationRefresh", "pendingWebFlowRefreshSwid", "", "_isReservationServicesAlreadyExecuted", "isReservationServicesAlreadyExecuted", "makeReservationsListAPIRequest", "", "swidId", "startReservationsListAPIRequest", "updateProhibitedItemsAcknowledgments", "upcomingReservations", "saveAtHomeToOnboardLoginData", "reservationResponse", "loadReservationData", AnalyticsConstants.EVENT_ID, "hideErrorBanner", "onPaymentBackNavigation", "loadReservations", "setSelectedReservation", "setNoSelectedReservations", "getReservationDataByConfirmation", "confirmationNumber", "showProgressDialog", "trackAtHomeUserSettingsAnalytics", "batteryLevel", "", AnalyticsConstants.AFFILIATIONS, "reservationDataClass", "calculateBookingFamilyMakeupAnalyticsData", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "generateBookingFamilyMakeupString", "guestCount", "adultCount", "childCount", "isGJEEnabled", "updateIdentity", AnalyticsConstants.KEY_SWID, "authType", "Lcom/go/disney/disneycruise/identity/AuthType;", "trackPastReservationCard", "pastVoyageItem", "Lcom/go/disney/disneycruise/athome/model/reservation/PastVoyageItem;", "trackReservationCard", "item", "trackProfileIcon", "trackAddReservationButton", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nReservationListViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReservationListViewModel.kt\ncom/go/disney/disneycruise/athome/viewmodel/ReservationListViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,323:1\n1611#2,9:324\n1863#2:333\n1864#2:335\n1620#2:336\n1557#2:337\n1628#2,2:338\n1630#2:346\n1#3:334\n3829#4:340\n4344#4,2:341\n3829#4:343\n4344#4,2:344\n*S KotlinDebug\n*F\n+ 1 ReservationListViewModel.kt\ncom/go/disney/disneycruise/athome/viewmodel/ReservationListViewModel\n*L\n135#1:324,9\n135#1:333\n135#1:335\n135#1:336\n254#1:337\n254#1:338,2\n254#1:346\n135#1:334\n256#1:340\n256#1:341,2\n257#1:343\n257#1:344,2\n*E\n"})
public final class ReservationListViewModel extends BaseViewModel {
    public static final int $stable = 8;
    private final SingleLiveEvent<Pair<Item, List<ResProfile>>> _currentReservationData;
    private final MutableLiveData<Boolean> _forcePaymentBackNavigation;
    private boolean _isReservationServicesAlreadyExecuted;
    private final MutableLiveData<Item> _reservationData;
    private final MutableLiveData<ReservationDataClass> _reservationsData;
    private boolean _reservationsServiceExecuting;
    private final AdobeIdentityHelper adobeIdentityHelper;
    private final AtHomeAnalytics atHomeAnalytics;
    private final AtHomeConfigPreference atHomeConfigPreference;
    private final AtHomeGuestData atHomeGuestData;
    private final AtHomeToOnboardDataBinder atHomeToOnboardDataBinder;
    private final CoroutineDispatcher defaultDispatcher;
    private final GtmConfig gtmConfig;
    private final NetworkConnectionHelper networkConnectionHelper;
    private final NotificationsPermissionHelper notificationsPermissionHelper;
    private String pendingWebFlowRefreshSwid;
    private boolean pendingWebFlowReservationRefresh;
    private final ReservationsRepository reservationsRepository;

    public /* synthetic */ ReservationListViewModel(ReservationsRepository reservationsRepository, NotificationsPermissionHelper notificationsPermissionHelper, NetworkConnectionHelper networkConnectionHelper, AtHomeToOnboardDataBinder atHomeToOnboardDataBinder, GtmConfig gtmConfig, AtHomeConfigPreference atHomeConfigPreference, CoroutineDispatcher coroutineDispatcher, AdobeIdentityHelper adobeIdentityHelper, AtHomeGuestData atHomeGuestData, AtHomeAnalytics atHomeAnalytics, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(reservationsRepository, notificationsPermissionHelper, networkConnectionHelper, atHomeToOnboardDataBinder, gtmConfig, atHomeConfigPreference, (i & 64) != 0 ? Dispatchers.getIO() : coroutineDispatcher, adobeIdentityHelper, atHomeGuestData, atHomeAnalytics);
    }

    public ReservationListViewModel(ReservationsRepository reservationsRepository, NotificationsPermissionHelper notificationsPermissionHelper, NetworkConnectionHelper networkConnectionHelper, AtHomeToOnboardDataBinder atHomeToOnboardDataBinder, GtmConfig gtmConfig, AtHomeConfigPreference atHomeConfigPreference, CoroutineDispatcher coroutineDispatcher, AdobeIdentityHelper adobeIdentityHelper, AtHomeGuestData atHomeGuestData, AtHomeAnalytics atHomeAnalytics) {
        Intrinsics.checkNotNullParameter(reservationsRepository, "reservationsRepository");
        Intrinsics.checkNotNullParameter(notificationsPermissionHelper, "notificationsPermissionHelper");
        Intrinsics.checkNotNullParameter(networkConnectionHelper, "networkConnectionHelper");
        Intrinsics.checkNotNullParameter(atHomeToOnboardDataBinder, "atHomeToOnboardDataBinder");
        Intrinsics.checkNotNullParameter(gtmConfig, "gtmConfig");
        Intrinsics.checkNotNullParameter(atHomeConfigPreference, "atHomeConfigPreference");
        Intrinsics.checkNotNullParameter(coroutineDispatcher, "defaultDispatcher");
        Intrinsics.checkNotNullParameter(adobeIdentityHelper, "adobeIdentityHelper");
        Intrinsics.checkNotNullParameter(atHomeGuestData, "atHomeGuestData");
        Intrinsics.checkNotNullParameter(atHomeAnalytics, "atHomeAnalytics");
        this.reservationsRepository = reservationsRepository;
        this.notificationsPermissionHelper = notificationsPermissionHelper;
        this.networkConnectionHelper = networkConnectionHelper;
        this.atHomeToOnboardDataBinder = atHomeToOnboardDataBinder;
        this.gtmConfig = gtmConfig;
        this.atHomeConfigPreference = atHomeConfigPreference;
        this.defaultDispatcher = coroutineDispatcher;
        this.adobeIdentityHelper = adobeIdentityHelper;
        this.atHomeGuestData = atHomeGuestData;
        this.atHomeAnalytics = atHomeAnalytics;
        this._reservationsData = new MutableLiveData<>();
        this._currentReservationData = new SingleLiveEvent<>();
        this._forcePaymentBackNavigation = new MutableLiveData<>();
        this._reservationData = new MutableLiveData<>();
    }

    public final LiveData<ReservationDataClass> getReservationsData() {
        return this._reservationsData;
    }

    public final LiveData<Pair<Item, List<ResProfile>>> getCurrentReservationData() {
        return this._currentReservationData;
    }

    public final LiveData<Boolean> getForceBackNavigation() {
        return this._forcePaymentBackNavigation;
    }

    public final LiveData<Item> getReservationData() {
        return this._reservationData;
    }

    /* JADX INFO: renamed from: getReservationsServiceExecuting, reason: from getter */
    public final boolean get_reservationsServiceExecuting() {
        return this._reservationsServiceExecuting;
    }

    /* JADX INFO: renamed from: isReservationServicesAlreadyExecuted, reason: from getter */
    public final boolean get_isReservationServicesAlreadyExecuted() {
        return this._isReservationServicesAlreadyExecuted;
    }

    public final void makeReservationsListAPIRequest(String swidId) {
        Intrinsics.checkNotNullParameter(swidId, "swidId");
        this._isReservationServicesAlreadyExecuted = true;
        if (get_reservationsServiceExecuting()) {
            this.pendingWebFlowReservationRefresh = true;
            this.pendingWebFlowRefreshSwid = swidId;
        } else {
            startReservationsListAPIRequest(swidId);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void startReservationsListAPIRequest(final String swidId) {
        getProgressDialog().postValue(Boolean.TRUE);
        this._reservationsServiceExecuting = true;
        this.reservationsRepository.fetchReservations(swidId, new ResponseListener<ReservationDataClass>() { // from class: com.go.disney.disneycruise.athome.viewmodel.ReservationListViewModel.startReservationsListAPIRequest.1
            @Override // com.go.disney.disneycruise.athome.manager.ResponseListener
            public void onSuccess(ReservationDataClass reservationResponse) {
                Intrinsics.checkNotNullParameter(reservationResponse, "reservationResponse");
                BuildersKt.launch$default(ViewModelKt.getViewModelScope(ReservationListViewModel.this), ReservationListViewModel.this.defaultDispatcher, (CoroutineStart) null, new ReservationListViewModel$startReservationsListAPIRequest$1$onSuccess$1(ReservationListViewModel.this, reservationResponse, swidId, null), 2, (Object) null);
            }

            @Override // com.go.disney.disneycruise.athome.manager.ResponseListener
            public void onError(String msg) {
                ReservationListViewModel.this._reservationsServiceExecuting = false;
                ReservationListViewModel.this.pendingWebFlowReservationRefresh = false;
                ReservationListViewModel.this.pendingWebFlowRefreshSwid = null;
                UserReservations.getInstance().setReservationCallStatus(false);
                ReservationListViewModel.this.getProgressDialog().postValue(Boolean.FALSE);
                ReservationListViewModel.this.getErrorMsg().postValue(msg);
                AtHomeAnalytics atHomeAnalytics = ReservationListViewModel.this.atHomeAnalytics;
                if (msg == null) {
                    msg = AnalyticsConstants.INVALID_TOKEN_NAME;
                }
                atHomeAnalytics.recordReservationListIntent(msg);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateProhibitedItemsAcknowledgments(List<? extends Item> upcomingReservations) {
        AtHomeGuestData atHomeGuestData = this.atHomeGuestData;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = upcomingReservations.iterator();
        while (it.hasNext()) {
            String confirmationNumber = ((Item) it.next()).getConfirmationNumber();
            if (confirmationNumber != null) {
                arrayList.add(confirmationNumber);
            }
        }
        atHomeGuestData.updateProhibitedItemsAcknowledgments(CollectionsKt.toSet(arrayList));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void saveAtHomeToOnboardLoginData(ReservationDataClass reservationResponse) {
        List<Item> items = reservationResponse.getItems();
        Intrinsics.checkNotNullExpressionValue(items, "getItems(...)");
        if (items.isEmpty()) {
            return;
        }
        this.atHomeToOnboardDataBinder.saveReservationData(reservationResponse);
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.athome.viewmodel.ReservationListViewModel$loadReservationData$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ReservationListViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.athome.viewmodel.ReservationListViewModel$loadReservationData$1", f = "ReservationListViewModel.kt", i = {}, l = {148}, m = "invokeSuspend", n = {}, s = {})
    static final class C05201 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $id;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C05201(String str, Continuation<? super C05201> continuation) {
            super(2, continuation);
            this.$id = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C05201 c05201 = ReservationListViewModel.this.new C05201(this.$id, continuation);
            c05201.L$0 = obj;
            return c05201;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.go.disney.disneycruise.athome.viewmodel.ReservationListViewModel$loadReservationData$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: ReservationListViewModel.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
        static final class C00121<T> implements FlowCollector {
            final /* synthetic */ CoroutineScope $$this$launch;
            final /* synthetic */ ReservationListViewModel this$0;

            C00121(CoroutineScope coroutineScope, ReservationListViewModel reservationListViewModel) {
                this.$$this$launch = coroutineScope;
                this.this$0 = reservationListViewModel;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            public final Object emit(final Item item, Continuation<? super Unit> continuation) {
                ReservationListViewModel$loadReservationData$1$1$emit$1 reservationListViewModel$loadReservationData$1$1$emit$1;
                if (continuation instanceof ReservationListViewModel$loadReservationData$1$1$emit$1) {
                    reservationListViewModel$loadReservationData$1$1$emit$1 = (ReservationListViewModel$loadReservationData$1$1$emit$1) continuation;
                    int i = reservationListViewModel$loadReservationData$1$1$emit$1.label;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        reservationListViewModel$loadReservationData$1$1$emit$1.label = i - Integer.MIN_VALUE;
                    } else {
                        reservationListViewModel$loadReservationData$1$1$emit$1 = new ReservationListViewModel$loadReservationData$1$1$emit$1(this, continuation);
                    }
                } else {
                    reservationListViewModel$loadReservationData$1$1$emit$1 = new ReservationListViewModel$loadReservationData$1$1$emit$1(this, continuation);
                }
                Object obj = reservationListViewModel$loadReservationData$1$1$emit$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i2 = reservationListViewModel$loadReservationData$1$1$emit$1.label;
                if (i2 == 0) {
                    ResultKt.throwOnFailure(obj);
                    if (item != null) {
                        final ReservationListViewModel reservationListViewModel = this.this$0;
                        ReservationsRepository reservationsRepository = reservationListViewModel.reservationsRepository;
                        List<String> guestIdsFromSelectedItem = ReservationUtils.getGuestIdsFromSelectedItem(item);
                        Intrinsics.checkNotNullExpressionValue(guestIdsFromSelectedItem, "getGuestIdsFromSelectedItem(...)");
                        Flow<List<ResProfile>> profilesByIds = reservationsRepository.getProfilesByIds(guestIdsFromSelectedItem);
                        FlowCollector flowCollector = new FlowCollector() { // from class: com.go.disney.disneycruise.athome.viewmodel.ReservationListViewModel$loadReservationData$1$1$1$1
                            public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation2) {
                                return emit((List<? extends ResProfile>) obj2, (Continuation<? super Unit>) continuation2);
                            }

                            public final Object emit(List<? extends ResProfile> list, Continuation<? super Unit> continuation2) {
                                reservationListViewModel._currentReservationData.postValue(new Pair(item, list));
                                return Unit.INSTANCE;
                            }
                        };
                        reservationListViewModel$loadReservationData$1$1$emit$1.L$0 = this;
                        reservationListViewModel$loadReservationData$1$1$emit$1.label = 1;
                        if (profilesByIds.collect(flowCollector, reservationListViewModel$loadReservationData$1$1$emit$1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        ReservationListViewModel reservationListViewModel2 = this.this$0;
                        reservationListViewModel2._currentReservationData.postValue((Object) null);
                        reservationListViewModel2._forcePaymentBackNavigation.postValue(Boxing.boxBoolean(true));
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }

            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                return emit((Item) obj, (Continuation<? super Unit>) continuation);
            }
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                Flow<Item> reservation = ReservationListViewModel.this.reservationsRepository.getReservation(this.$id);
                C00121 c00121 = new C00121(coroutineScope, ReservationListViewModel.this);
                this.label = 1;
                if (reservation.collect(c00121, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    public final void loadReservationData(String id) {
        Intrinsics.checkNotNullParameter(id, AnalyticsConstants.EVENT_ID);
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), this.defaultDispatcher, (CoroutineStart) null, new C05201(id, null), 2, (Object) null);
    }

    public final void hideErrorBanner() {
        getErrorMsg().postValue(null);
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.athome.viewmodel.ReservationListViewModel$onPaymentBackNavigation$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ReservationListViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.athome.viewmodel.ReservationListViewModel$onPaymentBackNavigation$1", f = "ReservationListViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C05221 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C05221(Continuation<? super C05221> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ReservationListViewModel.this.new C05221(continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                ReservationListViewModel.this._forcePaymentBackNavigation.postValue(Boxing.boxBoolean(false));
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final void onPaymentBackNavigation() {
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), this.defaultDispatcher, (CoroutineStart) null, new C05221(null), 2, (Object) null);
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.athome.viewmodel.ReservationListViewModel$loadReservations$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ReservationListViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.athome.viewmodel.ReservationListViewModel$loadReservations$1", f = "ReservationListViewModel.kt", i = {}, l = {175}, m = "invokeSuspend", n = {}, s = {})
    static final class C05211 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C05211(Continuation<? super C05211> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ReservationListViewModel.this.new C05211(continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ReservationListViewModel.this.progressDialog.postValue(Boxing.boxBoolean(true));
                Flow<ReservationDataClass> reservationsData = ReservationListViewModel.this.reservationsRepository.getReservationsData();
                final ReservationListViewModel reservationListViewModel = ReservationListViewModel.this;
                FlowCollector flowCollector = new FlowCollector() { // from class: com.go.disney.disneycruise.athome.viewmodel.ReservationListViewModel.loadReservations.1.1
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((ReservationDataClass) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(ReservationDataClass reservationDataClass, Continuation<? super Unit> continuation) {
                        reservationListViewModel.progressDialog.postValue(Boxing.boxBoolean(false));
                        reservationListViewModel._reservationsData.postValue(reservationDataClass);
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (reservationsData.collect(flowCollector, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    public final void loadReservations() {
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), this.defaultDispatcher, (CoroutineStart) null, new C05211(null), 2, (Object) null);
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.athome.viewmodel.ReservationListViewModel$setSelectedReservation$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ReservationListViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.athome.viewmodel.ReservationListViewModel$setSelectedReservation$1", f = "ReservationListViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C05241 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $id;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C05241(String str, Continuation<? super C05241> continuation) {
            super(2, continuation);
            this.$id = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ReservationListViewModel.this.new C05241(this.$id, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                ReservationListViewModel.this.reservationsRepository.setSelectedReservation(this.$id);
                ReservationListViewModel.this.loadReservationData(this.$id);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final void setSelectedReservation(String id) {
        Intrinsics.checkNotNullParameter(id, AnalyticsConstants.EVENT_ID);
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), this.defaultDispatcher, (CoroutineStart) null, new C05241(id, null), 2, (Object) null);
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.athome.viewmodel.ReservationListViewModel$setNoSelectedReservations$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ReservationListViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.athome.viewmodel.ReservationListViewModel$setNoSelectedReservations$1", f = "ReservationListViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C05231 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C05231(Continuation<? super C05231> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ReservationListViewModel.this.new C05231(continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                ReservationListViewModel.this.reservationsRepository.setNoSelectedReservations();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final void setNoSelectedReservations() {
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), this.defaultDispatcher, (CoroutineStart) null, new C05231(null), 2, (Object) null);
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.athome.viewmodel.ReservationListViewModel$getReservationDataByConfirmation$1, reason: invalid class name */
    /* JADX INFO: compiled from: ReservationListViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.athome.viewmodel.ReservationListViewModel$getReservationDataByConfirmation$1", f = "ReservationListViewModel.kt", i = {}, l = {198}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $confirmationNumber;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$confirmationNumber = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ReservationListViewModel.this.new AnonymousClass1(this.$confirmationNumber, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ReservationsRepository reservationsRepository = ReservationListViewModel.this.reservationsRepository;
                this.label = 1;
                obj = reservationsRepository.getSelectedReservation(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            Item item = (Item) obj;
            if (item != null) {
                String str = this.$confirmationNumber;
                ReservationListViewModel reservationListViewModel = ReservationListViewModel.this;
                if (Intrinsics.areEqual(str, item.getConfirmationNumber())) {
                    reservationListViewModel._reservationData.postValue(item);
                }
            }
            return Unit.INSTANCE;
        }
    }

    public final void getReservationDataByConfirmation(String confirmationNumber) {
        Intrinsics.checkNotNullParameter(confirmationNumber, "confirmationNumber");
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), this.defaultDispatcher, (CoroutineStart) null, new AnonymousClass1(confirmationNumber, null), 2, (Object) null);
    }

    public final void showProgressDialog() {
        this.progressDialog.postValue(Boolean.TRUE);
    }

    public final void trackAtHomeUserSettingsAnalytics(AtHomeAnalytics atHomeAnalytics, int batteryLevel, String affiliations, ReservationDataClass reservationDataClass) {
        AdobeAnalyticsHelper.AnalyticsBuilder analyticsBuilderAddContextData;
        Intrinsics.checkNotNullParameter(atHomeAnalytics, "atHomeAnalytics");
        AdobeAnalyticsHelper.AnalyticsBuilder analyticsBuilderCreateBasicAnalytics = atHomeAnalytics.createBasicAnalytics();
        HashMap mapNewHashMap = Maps.newHashMap();
        Intrinsics.checkNotNullExpressionValue(mapNewHashMap, "newHashMap(...)");
        if (batteryLevel <= 20) {
            mapNewHashMap.put(AnalyticsConstants.LOW_BATTERY, AnalyticsConstants.LOW_BATTERY_ENABLED);
        } else {
            mapNewHashMap.put(AnalyticsConstants.LOW_BATTERY, AnalyticsConstants.LOW_BATTERY_NOT_ENABLED);
        }
        if (this.networkConnectionHelper.isConnectedToAnyNetwork()) {
            mapNewHashMap.put(AnalyticsConstants.CONNECTIVITY, AnalyticsConstants.INTERNET_CONNECTED);
        } else {
            mapNewHashMap.put(AnalyticsConstants.CONNECTIVITY, AnalyticsConstants.INTERNET_NOT_CONNECTED);
        }
        if (this.notificationsPermissionHelper.isPermissionEnabled()) {
            mapNewHashMap.put(AnalyticsConstants.OPTIN_NOTIFICATION, AnalyticsConstants.OPTED_IN);
        } else {
            mapNewHashMap.put(AnalyticsConstants.OPTIN_NOTIFICATION, AnalyticsConstants.OPTED_OUT);
        }
        if (affiliations != null && affiliations.length() > 0) {
            mapNewHashMap.put(AnalyticsConstants.AFFILIATIONS, affiliations);
        }
        if (reservationDataClass != null) {
            mapNewHashMap.put(AnalyticsConstants.BOOKING_FAMILY_MAKEUP, calculateBookingFamilyMakeupAnalyticsData(reservationDataClass).toString());
        }
        if (analyticsBuilderCreateBasicAnalytics == null || (analyticsBuilderAddContextData = analyticsBuilderCreateBasicAnalytics.addContextData(mapNewHashMap)) == null) {
            return;
        }
        analyticsBuilderAddContextData.trackAction(AnalyticsConstants.AT_HOME_USER_SETTINGS);
    }

    public final StringBuilder calculateBookingFamilyMakeupAnalyticsData(ReservationDataClass reservationDataClass) {
        StringBuilder sbGenerateBookingFamilyMakeupString;
        Intrinsics.checkNotNullParameter(reservationDataClass, "reservationDataClass");
        List<Item> items = reservationDataClass.getItems();
        StringBuilder sb = new StringBuilder();
        Intrinsics.checkNotNull(items);
        List<Item> list = items;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            Guest[] guests = ((Item) it.next()).getGuests();
            Intrinsics.checkNotNull(guests);
            ArrayList arrayList2 = new ArrayList();
            for (Guest guest : guests) {
                if (Intrinsics.areEqual(Constants.ADULT, guest.getAgeGroup())) {
                    arrayList2.add(guest);
                }
            }
            int size = arrayList2.size();
            ArrayList arrayList3 = new ArrayList();
            for (Guest guest2 : guests) {
                if (Intrinsics.areEqual(Constants.CHILD, guest2.getAgeGroup())) {
                    arrayList3.add(guest2);
                }
            }
            int size2 = arrayList3.size();
            if (sb.length() > 0) {
                StringBuilder sbGenerateBookingFamilyMakeupString2 = generateBookingFamilyMakeupString(guests.length, size, size2);
                sb.append(AnalyticsConstants.ANALYTICS_DELIMITER);
                sb.append((CharSequence) sbGenerateBookingFamilyMakeupString2);
                sbGenerateBookingFamilyMakeupString = sb;
            } else {
                sbGenerateBookingFamilyMakeupString = generateBookingFamilyMakeupString(guests.length, size, size2);
                sb = Unit.INSTANCE;
            }
            arrayList.add(sb);
            sb = sbGenerateBookingFamilyMakeupString;
        }
        return sb;
    }

    private final StringBuilder generateBookingFamilyMakeupString(int guestCount, int adultCount, int childCount) {
        StringBuilder sb = new StringBuilder();
        sb.append(guestCount + ":");
        sb.append(String.valueOf(adultCount));
        sb.append("A:");
        sb.append(String.valueOf(childCount));
        sb.append("C:");
        sb.append("1S");
        return sb;
    }

    public final boolean isGJEEnabled() {
        return this.atHomeConfigPreference.isGuestJourneyFeatureEnabled() || this.gtmConfig.isGJEEnabled();
    }

    public final void updateIdentity(String swid, AuthType authType) {
        Intrinsics.checkNotNullParameter(authType, "authType");
        this.adobeIdentityHelper.updateIdentity(swid, authType);
    }

    public final void trackPastReservationCard(PastVoyageItem pastVoyageItem) {
        if (pastVoyageItem != null) {
            this.atHomeAnalytics.createPastSingleReservationAnalytics(pastVoyageItem).addContextData(AnalyticsConstants.RESERVATION_LIST_LINK_CATEGORY_CONTEXT).trackAction(AnalyticsConstants.PAST_STATEROOM_ACTION);
        }
    }

    public final void trackReservationCard(Item item) {
        if (item != null) {
            this.atHomeAnalytics.createSingleReservationAnalytics(item).addContextData(AnalyticsConstants.RESERVATION_LIST_LINK_CATEGORY_CONTEXT).trackAction("stateroom");
        }
    }

    public final void trackProfileIcon() {
        this.atHomeAnalytics.createBasicAnalytics().addContextData(AnalyticsConstants.RESERVATION_LIST_LINK_CATEGORY_CONTEXT).trackAction("profile");
    }

    public final void trackAddReservationButton() {
        this.atHomeAnalytics.createBasicAnalytics().addContextData(this.atHomeAnalytics.createServiceActionContext(AnalyticsConstants.RESERVATION_LIST, null, "addreservation", AnalyticsConstants.SELF_SERVICE_INITIATED, "1")).trackAction("addreservation");
    }
}
