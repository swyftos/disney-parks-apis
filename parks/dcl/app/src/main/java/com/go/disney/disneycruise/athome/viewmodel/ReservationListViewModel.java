package com.go.disney.disneycruise.athome.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import com.go.disney.disneycruise.analytics.AdobeAnalyticsHelper;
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
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: ReservationListViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000¬\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001BY\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0015¢\u0006\u0004\b\u0016\u0010\u0017J\u000e\u00104\u001a\u0002052\u0006\u00106\u001a\u000207J\u0016\u00108\u001a\u0002052\f\u00109\u001a\b\u0012\u0004\u0012\u00020\"0#H\u0002J\u0010\u0010:\u001a\u0002052\u0006\u0010;\u001a\u00020\u001aH\u0002J\u0010\u0010<\u001a\u0002052\u0006\u0010=\u001a\u000207H\u0007J\u0006\u0010>\u001a\u000205J\u0006\u0010?\u001a\u000205J\b\u0010@\u001a\u000205H\u0007J\u0010\u0010A\u001a\u0002052\u0006\u0010=\u001a\u000207H\u0007J\u0006\u0010B\u001a\u000205J\u000e\u0010C\u001a\u0002052\u0006\u0010D\u001a\u000207J\u0006\u0010E\u001a\u000205J*\u0010F\u001a\u0002052\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010G\u001a\u00020H2\b\u0010I\u001a\u0004\u0018\u0001072\b\u0010J\u001a\u0004\u0018\u00010\u001aJ\u0012\u0010K\u001a\u00060Lj\u0002`M2\u0006\u0010J\u001a\u00020\u001aJ$\u0010N\u001a\u00060Lj\u0002`M2\u0006\u0010O\u001a\u00020H2\u0006\u0010P\u001a\u00020H2\u0006\u0010Q\u001a\u00020HH\u0002J\u0006\u0010R\u001a\u00020(J\u0018\u0010S\u001a\u0002052\b\u0010T\u001a\u0004\u0018\u0001072\u0006\u0010U\u001a\u00020VJ\u0010\u0010W\u001a\u0002052\b\u0010X\u001a\u0004\u0018\u00010YJ\u0010\u0010Z\u001a\u0002052\b\u0010[\u001a\u0004\u0018\u00010\"J\u0006\u0010\\\u001a\u000205J\u0006\u0010]\u001a\u000205R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u001c8F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001eR(\u0010\u001f\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\"\u0012\n\u0012\b\u0012\u0004\u0012\u00020$0#\u0018\u00010!0 X\u0082\u0004¢\u0006\u0002\n\u0000R+\u0010%\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\"\u0012\n\u0012\b\u0012\u0004\u0012\u00020$0#\u0018\u00010!0\u001c8F¢\u0006\u0006\u001a\u0004\b&\u0010\u001eR\u0014\u0010'\u001a\b\u0012\u0004\u0012\u00020(0\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010)\u001a\b\u0012\u0004\u0012\u00020(0\u001c8F¢\u0006\u0006\u001a\u0004\b*\u0010\u001eR\u0016\u0010+\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\"0\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010,\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\"0\u001c8F¢\u0006\u0006\u001a\u0004\b-\u0010\u001eR\u000e\u0010.\u001a\u00020(X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010/\u001a\u00020(8F¢\u0006\u0006\u001a\u0004\b0\u00101R\u000e\u00102\u001a\u00020(X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u00103\u001a\u00020(8F¢\u0006\u0006\u001a\u0004\b3\u00101¨\u0006^"}, d2 = {"Lcom/go/disney/disneycruise/athome/viewmodel/ReservationListViewModel;", "Lcom/go/disney/disneycruise/athome/viewmodel/BaseViewModel;", "reservationsRepository", "Lcom/go/disney/disneycruise/athome/repository/ReservationsRepository;", "notificationsPermissionHelper", "Lcom/go/disney/disneycruise/util/NotificationsPermissionHelper;", "networkConnectionHelper", "Lcom/go/disney/disneycruise/network/NetworkConnectionHelper;", "atHomeToOnboardDataBinder", "Lcom/go/disney/disneycruise/athome/embarking/AtHomeToOnboardDataBinder;", "gtmConfig", "Lcom/go/disney/disneycruise/settings/GtmConfig;", "atHomeConfigPreference", "Lcom/go/disney/disneycruise/athome/vendomatic/AtHomeConfigPreference;", "defaultDispatcher", "Lkotlinx/coroutines/CoroutineDispatcher;", "adobeIdentityHelper", "Lcom/go/disney/disneycruise/identity/AdobeIdentityHelper;", "atHomeGuestData", "Lcom/go/disney/disneycruise/athome/data/AtHomeGuestData;", "atHomeAnalytics", "Lcom/go/disney/disneycruise/athome/utils/AtHomeAnalytics;", "<init>", "(Lcom/go/disney/disneycruise/athome/repository/ReservationsRepository;Lcom/go/disney/disneycruise/util/NotificationsPermissionHelper;Lcom/go/disney/disneycruise/network/NetworkConnectionHelper;Lcom/go/disney/disneycruise/athome/embarking/AtHomeToOnboardDataBinder;Lcom/go/disney/disneycruise/settings/GtmConfig;Lcom/go/disney/disneycruise/athome/vendomatic/AtHomeConfigPreference;Lkotlinx/coroutines/CoroutineDispatcher;Lcom/go/disney/disneycruise/identity/AdobeIdentityHelper;Lcom/go/disney/disneycruise/athome/data/AtHomeGuestData;Lcom/go/disney/disneycruise/athome/utils/AtHomeAnalytics;)V", "_reservationsData", "Landroidx/lifecycle/MutableLiveData;", "Lcom/go/disney/disneycruise/athome/model/reservation/ReservationDataClass;", "reservationsData", "Landroidx/lifecycle/LiveData;", "getReservationsData", "()Landroidx/lifecycle/LiveData;", "_currentReservationData", "Lcom/go/disney/disneycruise/util/SingleLiveEvent;", "Lkotlin/Pair;", "Lcom/go/disney/disneycruise/athome/model/reservation/Item;", "", "Lcom/go/disney/disneycruise/athome/model/reservation/ResProfile;", "currentReservationData", "getCurrentReservationData", "_forcePaymentBackNavigation", "", "forceBackNavigation", "getForceBackNavigation", "_reservationData", "reservationData", "getReservationData", "_reservationsServiceExecuting", "reservationsServiceExecuting", "getReservationsServiceExecuting", "()Z", "_isReservationServicesAlreadyExecuted", "isReservationServicesAlreadyExecuted", "makeReservationsListAPIRequest", "", "swidId", "", "updateProhibitedItemsAcknowledgments", "upcomingReservations", "saveAtHomeToOnboardLoginData", "reservationResponse", "loadReservationData", "id", "hideErrorBanner", "onPaymentBackNavigation", "loadReservations", "setSelectedReservation", "setNoSelectedReservations", "getReservationDataByConfirmation", "confirmationNumber", "showProgressDialog", "trackAtHomeUserSettingsAnalytics", "batteryLevel", "", AnalyticsConstants.AFFILIATIONS, "reservationDataClass", "calculateBookingFamilyMakeupAnalyticsData", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "generateBookingFamilyMakeupString", "guestCount", "adultCount", "childCount", "isGJEEnabled", "updateIdentity", "swid", "authType", "Lcom/go/disney/disneycruise/identity/AuthType;", "trackPastReservationCard", "pastVoyageItem", "Lcom/go/disney/disneycruise/athome/model/reservation/PastVoyageItem;", "trackReservationCard", "item", "trackProfileIcon", "trackAddReservationButton", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nReservationListViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReservationListViewModel.kt\ncom/go/disney/disneycruise/athome/viewmodel/ReservationListViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,305:1\n1611#2,9:306\n1863#2:315\n1864#2:317\n1620#2:318\n1557#2:319\n1628#2,2:320\n1630#2:328\n1#3:316\n3829#4:322\n4344#4,2:323\n3829#4:325\n4344#4,2:326\n*S KotlinDebug\n*F\n+ 1 ReservationListViewModel.kt\ncom/go/disney/disneycruise/athome/viewmodel/ReservationListViewModel\n*L\n117#1:306,9\n117#1:315\n117#1:317\n117#1:318\n236#1:319\n236#1:320,2\n236#1:328\n117#1:316\n238#1:322\n238#1:323,2\n239#1:325\n239#1:326,2\n*E\n"})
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
    private final ReservationsRepository reservationsRepository;

    public /* synthetic */ ReservationListViewModel(ReservationsRepository reservationsRepository, NotificationsPermissionHelper notificationsPermissionHelper, NetworkConnectionHelper networkConnectionHelper, AtHomeToOnboardDataBinder atHomeToOnboardDataBinder, GtmConfig gtmConfig, AtHomeConfigPreference atHomeConfigPreference, CoroutineDispatcher coroutineDispatcher, AdobeIdentityHelper adobeIdentityHelper, AtHomeGuestData atHomeGuestData, AtHomeAnalytics atHomeAnalytics, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(reservationsRepository, notificationsPermissionHelper, networkConnectionHelper, atHomeToOnboardDataBinder, gtmConfig, atHomeConfigPreference, (i & 64) != 0 ? Dispatchers.getIO() : coroutineDispatcher, adobeIdentityHelper, atHomeGuestData, atHomeAnalytics);
    }

    public ReservationListViewModel(ReservationsRepository reservationsRepository, NotificationsPermissionHelper notificationsPermissionHelper, NetworkConnectionHelper networkConnectionHelper, AtHomeToOnboardDataBinder atHomeToOnboardDataBinder, GtmConfig gtmConfig, AtHomeConfigPreference atHomeConfigPreference, CoroutineDispatcher defaultDispatcher, AdobeIdentityHelper adobeIdentityHelper, AtHomeGuestData atHomeGuestData, AtHomeAnalytics atHomeAnalytics) {
        Intrinsics.checkNotNullParameter(reservationsRepository, "reservationsRepository");
        Intrinsics.checkNotNullParameter(notificationsPermissionHelper, "notificationsPermissionHelper");
        Intrinsics.checkNotNullParameter(networkConnectionHelper, "networkConnectionHelper");
        Intrinsics.checkNotNullParameter(atHomeToOnboardDataBinder, "atHomeToOnboardDataBinder");
        Intrinsics.checkNotNullParameter(gtmConfig, "gtmConfig");
        Intrinsics.checkNotNullParameter(atHomeConfigPreference, "atHomeConfigPreference");
        Intrinsics.checkNotNullParameter(defaultDispatcher, "defaultDispatcher");
        Intrinsics.checkNotNullParameter(adobeIdentityHelper, "adobeIdentityHelper");
        Intrinsics.checkNotNullParameter(atHomeGuestData, "atHomeGuestData");
        Intrinsics.checkNotNullParameter(atHomeAnalytics, "atHomeAnalytics");
        this.reservationsRepository = reservationsRepository;
        this.notificationsPermissionHelper = notificationsPermissionHelper;
        this.networkConnectionHelper = networkConnectionHelper;
        this.atHomeToOnboardDataBinder = atHomeToOnboardDataBinder;
        this.gtmConfig = gtmConfig;
        this.atHomeConfigPreference = atHomeConfigPreference;
        this.defaultDispatcher = defaultDispatcher;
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
            return;
        }
        getProgressDialog().postValue(Boolean.TRUE);
        this._reservationsServiceExecuting = true;
        this.reservationsRepository.fetchReservations(swidId, new ResponseListener<ReservationDataClass>() { // from class: com.go.disney.disneycruise.athome.viewmodel.ReservationListViewModel.makeReservationsListAPIRequest.1
            @Override // com.go.disney.disneycruise.athome.manager.ResponseListener
            public void onSuccess(ReservationDataClass reservationResponse) {
                Intrinsics.checkNotNullParameter(reservationResponse, "reservationResponse");
                BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(ReservationListViewModel.this), ReservationListViewModel.this.defaultDispatcher, null, new ReservationListViewModel$makeReservationsListAPIRequest$1$onSuccess$1(ReservationListViewModel.this, reservationResponse, null), 2, null);
            }

            @Override // com.go.disney.disneycruise.athome.manager.ResponseListener
            public void onError(String msg) {
                ReservationListViewModel.this._reservationsServiceExecuting = false;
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
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.go.disney.disneycruise.athome.viewmodel.ReservationListViewModel$loadReservationData$1", f = "ReservationListViewModel.kt", i = {}, l = {Constants.DEFAULT_CARD_HEIGHT}, m = "invokeSuspend", n = {}, s = {})
    static final class C13201 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $id;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C13201(String str, Continuation<? super C13201> continuation) {
            super(2, continuation);
            this.$id = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C13201 c13201 = ReservationListViewModel.this.new C13201(this.$id, continuation);
            c13201.L$0 = obj;
            return c13201;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C13201) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.go.disney.disneycruise.athome.viewmodel.ReservationListViewModel$loadReservationData$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: ReservationListViewModel.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class C01531<T> implements FlowCollector {
            final /* synthetic */ CoroutineScope $$this$launch;
            final /* synthetic */ ReservationListViewModel this$0;

            C01531(CoroutineScope coroutineScope, ReservationListViewModel reservationListViewModel) {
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
                        FlowCollector<? super List<ResProfile>> flowCollector = new FlowCollector() { // from class: com.go.disney.disneycruise.athome.viewmodel.ReservationListViewModel$loadReservationData$1$1$1$1
                            @Override // kotlinx.coroutines.flow.FlowCollector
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
                        reservationListViewModel2._currentReservationData.postValue(null);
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

            @Override // kotlinx.coroutines.flow.FlowCollector
            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                return emit((Item) obj, (Continuation<? super Unit>) continuation);
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                Flow<Item> reservation = ReservationListViewModel.this.reservationsRepository.getReservation(this.$id);
                C01531 c01531 = new C01531(coroutineScope, ReservationListViewModel.this);
                this.label = 1;
                if (reservation.collect(c01531, this) == coroutine_suspended) {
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
        Intrinsics.checkNotNullParameter(id, "id");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), this.defaultDispatcher, null, new C13201(id, null), 2, null);
    }

    public final void hideErrorBanner() {
        getErrorMsg().postValue(null);
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.athome.viewmodel.ReservationListViewModel$onPaymentBackNavigation$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ReservationListViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.go.disney.disneycruise.athome.viewmodel.ReservationListViewModel$onPaymentBackNavigation$1", f = "ReservationListViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C13231 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C13231(Continuation<? super C13231> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ReservationListViewModel.this.new C13231(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C13231) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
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
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), this.defaultDispatcher, null, new C13231(null), 2, null);
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.athome.viewmodel.ReservationListViewModel$loadReservations$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ReservationListViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.go.disney.disneycruise.athome.viewmodel.ReservationListViewModel$loadReservations$1", f = "ReservationListViewModel.kt", i = {}, l = {157}, m = "invokeSuspend", n = {}, s = {})
    static final class C13211 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C13211(Continuation<? super C13211> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ReservationListViewModel.this.new C13211(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C13211) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ReservationListViewModel.this.progressDialog.postValue(Boxing.boxBoolean(true));
                Flow<ReservationDataClass> reservationsData = ReservationListViewModel.this.reservationsRepository.getReservationsData();
                final ReservationListViewModel reservationListViewModel = ReservationListViewModel.this;
                FlowCollector<? super ReservationDataClass> flowCollector = new FlowCollector() { // from class: com.go.disney.disneycruise.athome.viewmodel.ReservationListViewModel.loadReservations.1.1
                    @Override // kotlinx.coroutines.flow.FlowCollector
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
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), this.defaultDispatcher, null, new C13211(null), 2, null);
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.athome.viewmodel.ReservationListViewModel$setSelectedReservation$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ReservationListViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.go.disney.disneycruise.athome.viewmodel.ReservationListViewModel$setSelectedReservation$1", f = "ReservationListViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C13251 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $id;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C13251(String str, Continuation<? super C13251> continuation) {
            super(2, continuation);
            this.$id = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ReservationListViewModel.this.new C13251(this.$id, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C13251) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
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
        Intrinsics.checkNotNullParameter(id, "id");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), this.defaultDispatcher, null, new C13251(id, null), 2, null);
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.athome.viewmodel.ReservationListViewModel$setNoSelectedReservations$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ReservationListViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.go.disney.disneycruise.athome.viewmodel.ReservationListViewModel$setNoSelectedReservations$1", f = "ReservationListViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C13241 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C13241(Continuation<? super C13241> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ReservationListViewModel.this.new C13241(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C13241) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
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
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), this.defaultDispatcher, null, new C13241(null), 2, null);
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.athome.viewmodel.ReservationListViewModel$getReservationDataByConfirmation$1, reason: invalid class name */
    /* JADX INFO: compiled from: ReservationListViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.go.disney.disneycruise.athome.viewmodel.ReservationListViewModel$getReservationDataByConfirmation$1", f = "ReservationListViewModel.kt", i = {}, l = {180}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $confirmationNumber;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$confirmationNumber = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ReservationListViewModel.this.new AnonymousClass1(this.$confirmationNumber, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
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
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), this.defaultDispatcher, null, new AnonymousClass1(confirmationNumber, null), 2, null);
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

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.CharSequence, java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    public final StringBuilder calculateBookingFamilyMakeupAnalyticsData(ReservationDataClass reservationDataClass) {
        ?? GenerateBookingFamilyMakeupString;
        Intrinsics.checkNotNullParameter(reservationDataClass, "reservationDataClass");
        List<Item> items = reservationDataClass.getItems();
        StringBuilder sb = new StringBuilder();
        Intrinsics.checkNotNull(items);
        List<Item> list = items;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        ?? r0 = sb;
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
            if (r0.length() > 0) {
                StringBuilder sbGenerateBookingFamilyMakeupString = generateBookingFamilyMakeupString(guests.length, size, size2);
                r0.append(AnalyticsConstants.ANALYTICS_DELIMITER);
                r0.append(sbGenerateBookingFamilyMakeupString);
                GenerateBookingFamilyMakeupString = r0;
            } else {
                GenerateBookingFamilyMakeupString = generateBookingFamilyMakeupString(guests.length, size, size2);
                r0 = Unit.INSTANCE;
            }
            arrayList.add(r0);
            r0 = GenerateBookingFamilyMakeupString;
        }
        return r0;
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
