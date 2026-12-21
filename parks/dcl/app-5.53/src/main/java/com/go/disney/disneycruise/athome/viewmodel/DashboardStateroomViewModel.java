package com.go.disney.disneycruise.athome.viewmodel;

import android.net.Uri;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.data.AtHomeGuestData;
import com.go.disney.disneycruise.athome.hybrid.plugin.AuthTokenStore;
import com.go.disney.disneycruise.athome.manager.APIRepo;
import com.go.disney.disneycruise.athome.manager.ResponseListener;
import com.go.disney.disneycruise.athome.model.OlciPassportTokenParams;
import com.go.disney.disneycruise.athome.model.SingleCardItem;
import com.go.disney.disneycruise.athome.model.UserData;
import com.go.disney.disneycruise.athome.model.reservation.Item;
import com.go.disney.disneycruise.athome.repository.ReservationsRepository;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.go.disney.disneycruise.athome.utils.AtHomeAnalytics;
import com.go.disney.disneycruise.athome.utils.Constants;
import com.go.disney.disneycruise.athome.vendomatic.AtHomeConfigPreference;
import com.go.disney.disneycruise.data.model.Resource;
import com.go.disney.disneycruise.util.SingleEvent;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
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
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: DashboardStateroomViewModel.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u000e\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020\u0018J\u0006\u0010+\u001a\u00020\u0013J\u000e\u0010,\u001a\u00020\u00132\u0006\u0010*\u001a\u00020\u0018J\u000e\u0010-\u001a\u00020)2\u0006\u0010.\u001a\u00020\u0018J\u0010\u0010/\u001a\u00020)2\b\u00100\u001a\u0004\u0018\u000101J\u000e\u00102\u001a\u00020)2\u0006\u00103\u001a\u00020\u0018J\u0010\u00104\u001a\u00020)2\b\u00105\u001a\u0004\u0018\u00010\u0018J\u0006\u00106\u001a\u00020)J\u0010\u00107\u001a\u00020)2\b\u00105\u001a\u0004\u0018\u00010\u0018J\u0010\u00108\u001a\u00020)2\b\u00105\u001a\u0004\u0018\u00010\u0018J\u0006\u00109\u001a\u00020)J\u0006\u0010:\u001a\u00020)J\u0006\u0010;\u001a\u00020)R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u00170\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\u0019\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u00170\u001a8F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001cR\u001a\u0010\u001d\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u00170\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\u001e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u00170\u001a8F¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u001cR\u001c\u0010 \u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\"\u0018\u00010!0\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u001f\u0010#\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\"\u0018\u00010!0\u001a8F¢\u0006\u0006\u001a\u0004\b$\u0010\u001cR \u0010%\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180!0\u00170\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R#\u0010&\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180!0\u00170\u001a8F¢\u0006\u0006\u001a\u0004\b'\u0010\u001c¨\u0006<"}, d2 = {"Lcom/go/disney/disneycruise/athome/viewmodel/DashboardStateroomViewModel;", "Landroidx/lifecycle/ViewModel;", "atHomeAnalytics", "Lcom/go/disney/disneycruise/athome/utils/AtHomeAnalytics;", "reservationsRepository", "Lcom/go/disney/disneycruise/athome/repository/ReservationsRepository;", "defaultDispatcher", "Lkotlinx/coroutines/CoroutineDispatcher;", "atHomeConfigPreference", "Lcom/go/disney/disneycruise/athome/vendomatic/AtHomeConfigPreference;", "atHomeGuestData", "Lcom/go/disney/disneycruise/athome/data/AtHomeGuestData;", "apiRepo", "Lcom/go/disney/disneycruise/athome/manager/APIRepo;", "authenticationManager", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "<init>", "(Lcom/go/disney/disneycruise/athome/utils/AtHomeAnalytics;Lcom/go/disney/disneycruise/athome/repository/ReservationsRepository;Lkotlinx/coroutines/CoroutineDispatcher;Lcom/go/disney/disneycruise/athome/vendomatic/AtHomeConfigPreference;Lcom/go/disney/disneycruise/athome/data/AtHomeGuestData;Lcom/go/disney/disneycruise/athome/manager/APIRepo;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;)V", "isSquareCardViewed", "", "isBiteSizeCardViewed", "hyperlinkWithConfirmationMutable", "Landroidx/lifecycle/MutableLiveData;", "Lcom/go/disney/disneycruise/util/SingleEvent;", "", "hyperlinkWithConfirmation", "Landroidx/lifecycle/LiveData;", "getHyperlinkWithConfirmation", "()Landroidx/lifecycle/LiveData;", "hyperlinkWithoutConfirmationMutable", "hyperlinkWithoutConfirmation", "getHyperlinkWithoutConfirmation", "_reservationDetailsState", "Lcom/go/disney/disneycruise/data/model/Resource;", "Lcom/go/disney/disneycruise/athome/model/reservation/Item;", "reservationDetailsState", "getReservationDetailsState", "_portArrivalState", "portArrivalState", "getPortArrivalState", "getReservationDetails", "", "confirmationNumber", "isFeatureLiteReservationEnabled", "isSelectedItemCompleted", "trackSingleCardClick", "trackAction", "onSingleCardSelect", "singleCardItem", "Lcom/go/disney/disneycruise/athome/model/SingleCardItem;", "onPortArrivalClicked", "portArrivalUrl", "trackSquareCardViewed", "state", "trackBiteSizeCardViewed", "trackSquareCardPurchase", "trackSquareCardLearnMore", "trackBiteSizeCardLearnMore", "trackBiteSizeCardManageBands", "trackConnectToShipAction", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nDashboardStateroomViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DashboardStateroomViewModel.kt\ncom/go/disney/disneycruise/athome/viewmodel/DashboardStateroomViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,172:1\n1#2:173\n*E\n"})
public final class DashboardStateroomViewModel extends ViewModel {
    public static final int $stable = 8;
    private final MutableLiveData<SingleEvent<Resource<String>>> _portArrivalState;
    private final MutableLiveData<Resource<Item>> _reservationDetailsState;
    private final APIRepo apiRepo;
    private final AtHomeAnalytics atHomeAnalytics;
    private final AtHomeConfigPreference atHomeConfigPreference;
    private final AtHomeGuestData atHomeGuestData;
    private AuthenticationManager authenticationManager;
    private final CoroutineDispatcher defaultDispatcher;
    private final MutableLiveData<SingleEvent<String>> hyperlinkWithConfirmationMutable;
    private final MutableLiveData<SingleEvent<String>> hyperlinkWithoutConfirmationMutable;
    private boolean isBiteSizeCardViewed;
    private boolean isSquareCardViewed;
    private final ReservationsRepository reservationsRepository;

    public /* synthetic */ DashboardStateroomViewModel(AtHomeAnalytics atHomeAnalytics, ReservationsRepository reservationsRepository, CoroutineDispatcher coroutineDispatcher, AtHomeConfigPreference atHomeConfigPreference, AtHomeGuestData atHomeGuestData, APIRepo aPIRepo, AuthenticationManager authenticationManager, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(atHomeAnalytics, reservationsRepository, (i & 4) != 0 ? Dispatchers.getIO() : coroutineDispatcher, atHomeConfigPreference, atHomeGuestData, aPIRepo, authenticationManager);
    }

    public DashboardStateroomViewModel(AtHomeAnalytics atHomeAnalytics, ReservationsRepository reservationsRepository, CoroutineDispatcher coroutineDispatcher, AtHomeConfigPreference atHomeConfigPreference, AtHomeGuestData atHomeGuestData, APIRepo aPIRepo, AuthenticationManager authenticationManager) {
        Intrinsics.checkNotNullParameter(atHomeAnalytics, "atHomeAnalytics");
        Intrinsics.checkNotNullParameter(reservationsRepository, "reservationsRepository");
        Intrinsics.checkNotNullParameter(coroutineDispatcher, "defaultDispatcher");
        Intrinsics.checkNotNullParameter(atHomeConfigPreference, "atHomeConfigPreference");
        Intrinsics.checkNotNullParameter(atHomeGuestData, "atHomeGuestData");
        Intrinsics.checkNotNullParameter(aPIRepo, "apiRepo");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        this.atHomeAnalytics = atHomeAnalytics;
        this.reservationsRepository = reservationsRepository;
        this.defaultDispatcher = coroutineDispatcher;
        this.atHomeConfigPreference = atHomeConfigPreference;
        this.atHomeGuestData = atHomeGuestData;
        this.apiRepo = aPIRepo;
        this.authenticationManager = authenticationManager;
        this.hyperlinkWithConfirmationMutable = new MutableLiveData<>();
        this.hyperlinkWithoutConfirmationMutable = new MutableLiveData<>();
        this._reservationDetailsState = new MutableLiveData<>();
        this._portArrivalState = new MutableLiveData<>();
    }

    public final LiveData<SingleEvent<String>> getHyperlinkWithConfirmation() {
        return this.hyperlinkWithConfirmationMutable;
    }

    public final LiveData<SingleEvent<String>> getHyperlinkWithoutConfirmation() {
        return this.hyperlinkWithoutConfirmationMutable;
    }

    public final LiveData<Resource<Item>> getReservationDetailsState() {
        return this._reservationDetailsState;
    }

    public final LiveData<SingleEvent<Resource<String>>> getPortArrivalState() {
        return this._portArrivalState;
    }

    public final void getReservationDetails(String confirmationNumber) {
        Intrinsics.checkNotNullParameter(confirmationNumber, "confirmationNumber");
        if (isSelectedItemCompleted(confirmationNumber) || (this._reservationDetailsState.getValue() instanceof Resource.Loading)) {
            return;
        }
        this._reservationDetailsState.setValue(new Resource.Loading());
        this.reservationsRepository.fetchReservationDetails(confirmationNumber, new ResponseListener<Item>() { // from class: com.go.disney.disneycruise.athome.viewmodel.DashboardStateroomViewModel.getReservationDetails.1
            @Override // com.go.disney.disneycruise.athome.manager.ResponseListener
            public void onSuccess(Item item) {
                Intrinsics.checkNotNullParameter(item, "item");
                BuildersKt.launch$default(ViewModelKt.getViewModelScope(DashboardStateroomViewModel.this), DashboardStateroomViewModel.this.defaultDispatcher, (CoroutineStart) null, new DashboardStateroomViewModel$getReservationDetails$1$onSuccess$1(DashboardStateroomViewModel.this, item, null), 2, (Object) null);
            }

            @Override // com.go.disney.disneycruise.athome.manager.ResponseListener
            public void onError(String msg) {
                DashboardStateroomViewModel.this.atHomeGuestData.clearSelectedReservationCompletedNumber();
                DashboardStateroomViewModel.this._reservationDetailsState.postValue(new Resource.Error(msg));
            }
        });
    }

    public final boolean isFeatureLiteReservationEnabled() {
        return this.atHomeConfigPreference.isLiteReservationEnabled();
    }

    public final boolean isSelectedItemCompleted(String confirmationNumber) {
        Intrinsics.checkNotNullParameter(confirmationNumber, "confirmationNumber");
        return !isFeatureLiteReservationEnabled() || this.atHomeGuestData.isSelectedReservationCompletedNumber(confirmationNumber);
    }

    public final void trackSingleCardClick(String trackAction) {
        Intrinsics.checkNotNullParameter(trackAction, "trackAction");
        this.atHomeAnalytics.createSingleReservationAnalytics().addContextData(AnalyticsConstants.DASHBOARD_LINK_CATEGORY_CONTEXT).trackAction(trackAction);
    }

    public final void onSingleCardSelect(SingleCardItem singleCardItem) {
        if (singleCardItem != null) {
            String trackAction = singleCardItem.getTrackAction();
            if (trackAction != null) {
                trackSingleCardClick(trackAction);
            }
            if (singleCardItem.getLinkURL() != null) {
                if (singleCardItem.getShowConfirmationDialog()) {
                    this.hyperlinkWithConfirmationMutable.setValue(new SingleEvent(singleCardItem.getLinkURL()));
                } else {
                    this.hyperlinkWithoutConfirmationMutable.setValue(new SingleEvent(singleCardItem.getLinkURL()));
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.athome.viewmodel.DashboardStateroomViewModel$onPortArrivalClicked$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DashboardStateroomViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.athome.viewmodel.DashboardStateroomViewModel$onPortArrivalClicked$1", f = "DashboardStateroomViewModel.kt", i = {0, 1, 1}, l = {117, 125}, m = "invokeSuspend", n = {"$this$launch", "callbackUrl", "userEmail"}, s = {"L$0", "L$0", "L$1"})
    static final class C05191 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $portArrivalUrl;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C05191(String str, Continuation<? super C05191> continuation) {
            super(2, continuation);
            this.$portArrivalUrl = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C05191 c05191 = DashboardStateroomViewModel.this.new C05191(this.$portArrivalUrl, continuation);
            c05191.L$0 = obj;
            return c05191;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:33:0x00c0  */
        /* JADX WARN: Code duplicated, block: B:34:0x00c2  */
        public final Object invokeSuspend(Object obj) {
            CoroutineScope coroutineScope;
            String confirmationNumber;
            String email;
            String str;
            String str2;
            String str3;
            String str4;
            String str5;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                coroutineScope = (CoroutineScope) this.L$0;
                ReservationsRepository reservationsRepository = DashboardStateroomViewModel.this.reservationsRepository;
                this.L$0 = coroutineScope;
                this.label = 1;
                obj = reservationsRepository.getSelectedReservation(this);
                if (obj != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                coroutineScope = (CoroutineScope) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                String str6 = (String) this.L$2;
                String str7 = (String) this.L$1;
                String str8 = (String) this.L$0;
                ResultKt.throwOnFailure(obj);
                str3 = str6;
                str2 = str7;
                str = str8;
            }
            str4 = (String) obj;
            if (str4 == null) {
                str5 = "";
            } else {
                str5 = str4;
            }
            OlciPassportTokenParams olciPassportTokenParams = new OlciPassportTokenParams(str3, str5, false, str2, str);
            APIRepo aPIRepo = DashboardStateroomViewModel.this.apiRepo;
            final String str9 = this.$portArrivalUrl;
            final DashboardStateroomViewModel dashboardStateroomViewModel = DashboardStateroomViewModel.this;
            aPIRepo.getClientPassToken(new ResponseListener<String>() { // from class: com.go.disney.disneycruise.athome.viewmodel.DashboardStateroomViewModel.onPortArrivalClicked.1.1
                @Override // com.go.disney.disneycruise.athome.manager.ResponseListener
                public void onSuccess(String token) {
                    Uri.Builder builderAppendQueryParameter;
                    Intrinsics.checkNotNullParameter(token, Constants.TOKEN_KEY);
                    Uri.Builder builderBuildUpon = Uri.parse(str9).buildUpon();
                    dashboardStateroomViewModel._portArrivalState.postValue(new SingleEvent(new Resource.Success(String.valueOf((builderBuildUpon == null || (builderAppendQueryParameter = builderBuildUpon.appendQueryParameter(Constants.TOKEN_KEY, token)) == null) ? null : builderAppendQueryParameter.build()))));
                }

                @Override // com.go.disney.disneycruise.athome.manager.ResponseListener
                public void onError(String msg) {
                    dashboardStateroomViewModel._portArrivalState.postValue(new SingleEvent(new Resource.Error(msg)));
                }
            }, olciPassportTokenParams);
            return Unit.INSTANCE;
            CoroutineScope coroutineScope2 = coroutineScope;
            Item item = (Item) obj;
            if (item == null || (confirmationNumber = item.getConfirmationNumber()) == null) {
                confirmationNumber = "";
            }
            String str10 = "dcl://reservations/" + confirmationNumber;
            Deferred deferredAsync$default = BuildersKt.async$default(coroutineScope2, (CoroutineContext) null, (CoroutineStart) null, new DashboardStateroomViewModel$onPortArrivalClicked$1$accessToken$1(new AuthTokenStore(DashboardStateroomViewModel.this.authenticationManager, DashboardStateroomViewModel.this.atHomeAnalytics), null), 3, (Object) null);
            UserData userData = DashboardStateroomViewModel.this.atHomeGuestData.getUserData();
            if (userData == null || (email = userData.getEmail()) == null) {
                email = "";
            }
            String userSwid = DashboardStateroomViewModel.this.authenticationManager.getUserSwid();
            if (userSwid == null) {
                userSwid = "";
            }
            this.L$0 = str10;
            this.L$1 = email;
            this.L$2 = userSwid;
            this.label = 2;
            Object objAwait = deferredAsync$default.await(this);
            if (objAwait != coroutine_suspended) {
                str = str10;
                obj = objAwait;
                str2 = email;
                str3 = userSwid;
                str4 = (String) obj;
                if (str4 == null) {
                    str5 = "";
                } else {
                    str5 = str4;
                }
                OlciPassportTokenParams olciPassportTokenParams2 = new OlciPassportTokenParams(str3, str5, false, str2, str);
                APIRepo aPIRepo2 = DashboardStateroomViewModel.this.apiRepo;
                final String str11 = this.$portArrivalUrl;
                final DashboardStateroomViewModel dashboardStateroomViewModel2 = DashboardStateroomViewModel.this;
                aPIRepo2.getClientPassToken(new ResponseListener<String>() { // from class: com.go.disney.disneycruise.athome.viewmodel.DashboardStateroomViewModel.onPortArrivalClicked.1.1
                    @Override // com.go.disney.disneycruise.athome.manager.ResponseListener
                    public void onSuccess(String token) {
                        Uri.Builder builderAppendQueryParameter;
                        Intrinsics.checkNotNullParameter(token, Constants.TOKEN_KEY);
                        Uri.Builder builderBuildUpon = Uri.parse(str11).buildUpon();
                        dashboardStateroomViewModel2._portArrivalState.postValue(new SingleEvent(new Resource.Success(String.valueOf((builderBuildUpon == null || (builderAppendQueryParameter = builderBuildUpon.appendQueryParameter(Constants.TOKEN_KEY, token)) == null) ? null : builderAppendQueryParameter.build()))));
                    }

                    @Override // com.go.disney.disneycruise.athome.manager.ResponseListener
                    public void onError(String msg) {
                        dashboardStateroomViewModel2._portArrivalState.postValue(new SingleEvent(new Resource.Error(msg)));
                    }
                }, olciPassportTokenParams2);
                return Unit.INSTANCE;
            }
            return coroutine_suspended;
        }
    }

    public final void onPortArrivalClicked(String portArrivalUrl) {
        Intrinsics.checkNotNullParameter(portArrivalUrl, "portArrivalUrl");
        this._portArrivalState.postValue(new SingleEvent(new Resource.Loading()));
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), this.defaultDispatcher, (CoroutineStart) null, new C05191(portArrivalUrl, null), 2, (Object) null);
    }

    public final void trackSquareCardViewed(String state) {
        if (this.isSquareCardViewed) {
            return;
        }
        this.atHomeAnalytics.trackSquareCardViewed(state);
        this.isSquareCardViewed = true;
    }

    public final void trackBiteSizeCardViewed() {
        if (this.isBiteSizeCardViewed) {
            return;
        }
        this.atHomeAnalytics.trackBiteSizeCardViewed();
        this.isBiteSizeCardViewed = true;
    }

    public final void trackSquareCardPurchase(String state) {
        this.atHomeAnalytics.trackSquareCardPurchase(state);
    }

    public final void trackSquareCardLearnMore(String state) {
        this.atHomeAnalytics.trackSquareCardLearnMore(state);
    }

    public final void trackBiteSizeCardLearnMore() {
        this.atHomeAnalytics.trackBiteSizeCardLearnMore();
    }

    public final void trackBiteSizeCardManageBands() {
        this.atHomeAnalytics.trackBiteSizeCardManageBands();
    }

    public final void trackConnectToShipAction() {
        this.atHomeAnalytics.trackConnectToShipAction();
    }
}
