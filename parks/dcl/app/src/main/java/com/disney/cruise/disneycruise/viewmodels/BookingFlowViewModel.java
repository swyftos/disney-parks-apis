package com.disney.cruise.disneycruise.viewmodels;

import android.app.Application;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.disney.cruise.disneycruise.R$string;
import com.disney.cruise.disneycruise.model.BookingFlowUiModel;
import com.disney.cruise.disneycruise.model.BookingOrderBody;
import com.disney.cruise.disneycruise.model.FraudCheckParams;
import com.disney.cruise.disneycruise.model.InputValidatorStatus;
import com.disney.cruise.disneycruise.restclient.MegalodonClient;
import com.disney.cruise.disneycruise.utils.TrustDefenderHelper;
import com.go.disney.disneycruise.network.NetworkConnectionHelper;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsHelper;
import com.go.disney.disneycruise.onboard.analytics.VacationPlanningAnalytics;
import com.go.disney.disneycruise.onboard.content.data.local.BookingViewModelCallback;
import com.go.disney.disneycruise.onboard.content.data.mapper.FutureCruiseBookingMapper;
import com.go.disney.disneycruise.onboard.content.data.model.BookingEmailScreen;
import com.go.disney.disneycruise.onboard.content.data.model.BookingRoomsSelection;
import com.go.disney.disneycruise.onboard.content.data.model.BookingTravelAgent;
import com.go.disney.disneycruise.onboard.content.data.model.DepositPayment;
import com.go.disney.disneycruise.onboard.content.data.model.FutureCruiseBooking;
import com.go.disney.disneycruise.onboard.content.data.model.FutureCruiseSection;
import com.go.disney.disneycruise.onboard.content.domain.FutureCruiseBookingUseCasesImpl;
import com.go.disney.disneycruise.onboard.pin.R;
import com.go.disney.disneycruise.onboard.remote.MegalodonCallback;
import com.go.disney.disneycruise.widget.adapter.delegate.model.DepositPaymentCreditCardSectionItem;
import com.go.disney.disneycruise.widget.adapter.delegate.model.DepositPaymentCtaSectionItem;
import com.go.disney.disneycruise.widget.adapter.delegate.model.DepositPaymentStateroomSectionItem;
import com.go.disney.disneycruise.widget.adapter.delegate.model.DepositPaymentTotalSectionItem;
import com.google.android.gms.common.Scopes;
import com.google.gson.JsonObject;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.UUID;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: BookingFlowViewModel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u0000 \u0082\u00012\u00020\u0001:\u0002\u0082\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0014\u0010\u000eJ\u0015\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\f¢\u0006\u0004\b\u0017\u0010\u000eJ\r\u0010\u0018\u001a\u00020\f¢\u0006\u0004\b\u0018\u0010\u000eJ\r\u0010\u0019\u001a\u00020\f¢\u0006\u0004\b\u0019\u0010\u000eJ\r\u0010\u001a\u001a\u00020\f¢\u0006\u0004\b\u001a\u0010\u000eJ\r\u0010\u001b\u001a\u00020\f¢\u0006\u0004\b\u001b\u0010\u000eJ\r\u0010\u001c\u001a\u00020\f¢\u0006\u0004\b\u001c\u0010\u000eJ\r\u0010\u001d\u001a\u00020\f¢\u0006\u0004\b\u001d\u0010\u000eJ\r\u0010\u001e\u001a\u00020\f¢\u0006\u0004\b\u001e\u0010\u000eJ\r\u0010\u001f\u001a\u00020\f¢\u0006\u0004\b\u001f\u0010\u000eJ\r\u0010 \u001a\u00020\f¢\u0006\u0004\b \u0010\u000eJ\r\u0010!\u001a\u00020\f¢\u0006\u0004\b!\u0010\u000eJ\r\u0010\"\u001a\u00020\f¢\u0006\u0004\b\"\u0010\u000eJ\r\u0010#\u001a\u00020\f¢\u0006\u0004\b#\u0010\u000eJ%\u0010)\u001a\u00020\f2\u0006\u0010$\u001a\u00020\u000f2\u0006\u0010&\u001a\u00020%2\u0006\u0010(\u001a\u00020'¢\u0006\u0004\b)\u0010*J\u0015\u0010+\u001a\u00020\f2\u0006\u0010&\u001a\u00020%¢\u0006\u0004\b+\u0010,J\u0015\u0010-\u001a\u00020\f2\u0006\u0010$\u001a\u00020\u000f¢\u0006\u0004\b-\u0010\u0016J\u0015\u0010/\u001a\u00020\f2\u0006\u0010.\u001a\u00020\u000f¢\u0006\u0004\b/\u0010\u0016J\r\u00100\u001a\u00020\f¢\u0006\u0004\b0\u0010\u000eJ\r\u00101\u001a\u00020\f¢\u0006\u0004\b1\u0010\u000eJ\r\u00102\u001a\u00020\f¢\u0006\u0004\b2\u0010\u000eJ\r\u00103\u001a\u00020\f¢\u0006\u0004\b3\u0010\u000eJ\r\u00104\u001a\u00020\f¢\u0006\u0004\b4\u0010\u000eJ\r\u00105\u001a\u00020\f¢\u0006\u0004\b5\u0010\u000eJ\r\u00106\u001a\u00020\f¢\u0006\u0004\b6\u0010\u000eJ\u0015\u00108\u001a\u00020\f2\u0006\u00107\u001a\u00020\u000f¢\u0006\u0004\b8\u0010\u0016J\r\u00109\u001a\u00020\f¢\u0006\u0004\b9\u0010\u000eJ\r\u0010:\u001a\u00020\f¢\u0006\u0004\b:\u0010\u000eR\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010;R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010<R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010=R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010>R\u001a\u0010A\u001a\b\u0012\u0004\u0012\u00020@0?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010BR\u001a\u0010D\u001a\b\u0012\u0004\u0012\u00020C0?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010BR\u001a\u0010F\u001a\b\u0012\u0004\u0012\u00020E0?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010BR\u001a\u0010G\u001a\b\u0012\u0004\u0012\u00020\u00110?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010BR\u0018\u0010H\u001a\u0004\u0018\u00010C8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010IR$\u0010J\u001a\u0004\u0018\u00010E8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010M\"\u0004\bN\u0010OR\u001a\u0010Q\u001a\b\u0012\u0004\u0012\u00020P0?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010BR\u001a\u0010S\u001a\b\u0012\u0004\u0012\u00020R0?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010BR\u001a\u0010T\u001a\b\u0012\u0004\u0012\u00020%0?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010BR\u0018\u0010U\u001a\u0004\u0018\u00010R8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010VR\u0014\u0010X\u001a\u00020W8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010YR$\u0010$\u001a\u00020\u000f2\u0006\u0010Z\u001a\u00020\u000f8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b$\u0010[\u001a\u0004\b\\\u0010]R$\u0010&\u001a\u00020%2\u0006\u0010Z\u001a\u00020%8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b&\u0010^\u001a\u0004\b_\u0010`R\u0016\u0010a\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\ba\u0010^R\"\u0010c\u001a\u00020b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bc\u0010d\u001a\u0004\be\u0010f\"\u0004\bg\u0010hR\"\u0010\u0010\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010[\u001a\u0004\bi\u0010]\"\u0004\bj\u0010\u0016R\"\u0010k\u001a\u00020%8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bk\u0010^\u001a\u0004\bk\u0010`\"\u0004\bl\u0010,R\"\u0010.\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b.\u0010[\u001a\u0004\bm\u0010]\"\u0004\bn\u0010\u0016R\"\u0010o\u001a\u00020b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bo\u0010d\u001a\u0004\bp\u0010f\"\u0004\bq\u0010hR\u0017\u0010u\u001a\b\u0012\u0004\u0012\u00020@0r8F¢\u0006\u0006\u001a\u0004\bs\u0010tR\u0017\u0010w\u001a\b\u0012\u0004\u0012\u00020C0r8F¢\u0006\u0006\u001a\u0004\bv\u0010tR\u0017\u0010y\u001a\b\u0012\u0004\u0012\u00020E0r8F¢\u0006\u0006\u001a\u0004\bx\u0010tR\u0017\u0010{\u001a\b\u0012\u0004\u0012\u00020\u00110r8F¢\u0006\u0006\u001a\u0004\bz\u0010tR\u0017\u0010}\u001a\b\u0012\u0004\u0012\u00020P0r8F¢\u0006\u0006\u001a\u0004\b|\u0010tR\u0017\u0010\u007f\u001a\b\u0012\u0004\u0012\u00020R0r8F¢\u0006\u0006\u001a\u0004\b~\u0010tR\u0019\u0010\u0081\u0001\u001a\b\u0012\u0004\u0012\u00020%0r8F¢\u0006\u0007\u001a\u0005\b\u0080\u0001\u0010t¨\u0006\u0083\u0001"}, d2 = {"Lcom/disney/cruise/disneycruise/viewmodels/BookingFlowViewModel;", "Landroidx/lifecycle/ViewModel;", "Lcom/go/disney/disneycruise/onboard/content/domain/FutureCruiseBookingUseCasesImpl;", "bookingUseCasesImpl", "Lcom/go/disney/disneycruise/onboard/analytics/VacationPlanningAnalytics;", "analytics", "Lcom/go/disney/disneycruise/network/NetworkConnectionHelper;", "networkConnectionHelper", "Lcom/go/disney/disneycruise/onboard/analytics/OnBoardMetricsAnalyticsHelper;", "onBoardMetricsAnalyticsHelper", "<init>", "(Lcom/go/disney/disneycruise/onboard/content/domain/FutureCruiseBookingUseCasesImpl;Lcom/go/disney/disneycruise/onboard/analytics/VacationPlanningAnalytics;Lcom/go/disney/disneycruise/network/NetworkConnectionHelper;Lcom/go/disney/disneycruise/onboard/analytics/OnBoardMetricsAnalyticsHelper;)V", "", "getLocalBookingContent", "()V", "", Scopes.EMAIL, "Lcom/disney/cruise/disneycruise/model/InputValidatorStatus;", "isEmailValid", "(Ljava/lang/String;)Lcom/disney/cruise/disneycruise/model/InputValidatorStatus;", "shouldEnableCta", "onEmailChanged", "(Ljava/lang/String;)V", "trackOneStateRoom", "trackTwoStateRooms", "trackWhatIsFutureCruise", "trackRoomsSelectionState", "trackDismissBookingFlow", "trackEmailEntryState", "trackNextAction", "trackBackAction", "trackTravelAgentState", "trackConfirmation", "trackCancellation", "trackYesProceed", "trackNoProceed", "pinValue", "", "termsCheck", "Landroid/app/Application;", "application", "createBookingOrder", "(Ljava/lang/String;ZLandroid/app/Application;)V", "onCheckTermsChanged", "(Z)V", "onPinValueChanged", "zipCode", "onZipValueChanged", "trackDepositPaymentState", "trackResetAccountPIN", "trackAnotherCard", "trackTermsAndConditions", "trackOkTerms", "trackCancel", "trackDepositPaymentClicked", "errorMessage", "trackUserAlert", "validateDepositPaymentData", "trackAnotherCardState", "Lcom/go/disney/disneycruise/onboard/content/domain/FutureCruiseBookingUseCasesImpl;", "Lcom/go/disney/disneycruise/onboard/analytics/VacationPlanningAnalytics;", "Lcom/go/disney/disneycruise/network/NetworkConnectionHelper;", "Lcom/go/disney/disneycruise/onboard/analytics/OnBoardMetricsAnalyticsHelper;", "Landroidx/lifecycle/MutableLiveData;", "Lcom/go/disney/disneycruise/onboard/content/data/model/BookingRoomsSelection;", "bookingRoomSelectionMutableLiveData", "Landroidx/lifecycle/MutableLiveData;", "Lcom/go/disney/disneycruise/onboard/content/data/model/BookingEmailScreen;", "bookingEmailScreenMutableLiveData", "Lcom/go/disney/disneycruise/onboard/content/data/model/BookingTravelAgent;", "bookingTravelAgentLiveData", "enableEmailCtaLiveData", "bookingEmailScreen", "Lcom/go/disney/disneycruise/onboard/content/data/model/BookingEmailScreen;", "bookingTravelAgent", "Lcom/go/disney/disneycruise/onboard/content/data/model/BookingTravelAgent;", "getBookingTravelAgent", "()Lcom/go/disney/disneycruise/onboard/content/data/model/BookingTravelAgent;", "setBookingTravelAgent", "(Lcom/go/disney/disneycruise/onboard/content/data/model/BookingTravelAgent;)V", "Lcom/disney/cruise/disneycruise/model/BookingFlowUiModel;", "bookingFlowActionsMutable", "Lcom/go/disney/disneycruise/onboard/content/data/model/DepositPayment;", "depositPaymentLiveData", "depositPaymentCtaLiveData", "depositPayment", "Lcom/go/disney/disneycruise/onboard/content/data/model/DepositPayment;", "Ljava/text/DecimalFormat;", "precision", "Ljava/text/DecimalFormat;", "value", "Ljava/lang/String;", "getPinValue", "()Ljava/lang/String;", "Z", "getTermsCheck", "()Z", "zipEnabled", "", "numberOfRooms", "I", "getNumberOfRooms", "()I", "setNumberOfRooms", "(I)V", "getEmail", "setEmail", "isSameTravelAgent", "setSameTravelAgent", "getZipCode", "setZipCode", "bookingTotal", "getBookingTotal", "setBookingTotal", "Landroidx/lifecycle/LiveData;", "getRoomsSelectionInfo", "()Landroidx/lifecycle/LiveData;", "roomsSelectionInfo", "getEmailScreenInfo", "emailScreenInfo", "getTravelAgentInfo", "travelAgentInfo", "getShouldEmailCtaEnabled", "shouldEmailCtaEnabled", "getBookingFlowActions", "bookingFlowActions", "getDepositPaymentInfo", "depositPaymentInfo", "getDepositPaymentCtaEnabled", "depositPaymentCtaEnabled", "Companion", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBookingFlowViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BookingFlowViewModel.kt\ncom/disney/cruise/disneycruise/viewmodels/BookingFlowViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,258:1\n295#2,2:259\n626#2,12:261\n626#2,12:273\n626#2,12:285\n*S KotlinDebug\n*F\n+ 1 BookingFlowViewModel.kt\ncom/disney/cruise/disneycruise/viewmodels/BookingFlowViewModel\n*L\n210#1:259,2\n233#1:261,12\n234#1:273,12\n243#1:285,12\n*E\n"})
public final class BookingFlowViewModel extends ViewModel {
    private final VacationPlanningAnalytics analytics;
    private BookingEmailScreen bookingEmailScreen;
    private final MutableLiveData<BookingEmailScreen> bookingEmailScreenMutableLiveData;
    private final MutableLiveData<BookingFlowUiModel> bookingFlowActionsMutable;
    private final MutableLiveData<BookingRoomsSelection> bookingRoomSelectionMutableLiveData;
    private int bookingTotal;
    private BookingTravelAgent bookingTravelAgent;
    private final MutableLiveData<BookingTravelAgent> bookingTravelAgentLiveData;
    private FutureCruiseBookingUseCasesImpl bookingUseCasesImpl;
    private DepositPayment depositPayment;
    private final MutableLiveData<Boolean> depositPaymentCtaLiveData;
    private final MutableLiveData<DepositPayment> depositPaymentLiveData;
    private String email;
    private final MutableLiveData<InputValidatorStatus> enableEmailCtaLiveData;
    private boolean isSameTravelAgent;
    private final NetworkConnectionHelper networkConnectionHelper;
    private int numberOfRooms;
    private final OnBoardMetricsAnalyticsHelper onBoardMetricsAnalyticsHelper;
    private String pinValue;
    private final DecimalFormat precision;
    private boolean termsCheck;
    private String zipCode;
    private boolean zipEnabled;

    public BookingFlowViewModel(FutureCruiseBookingUseCasesImpl bookingUseCasesImpl, VacationPlanningAnalytics analytics, NetworkConnectionHelper networkConnectionHelper, OnBoardMetricsAnalyticsHelper onBoardMetricsAnalyticsHelper) {
        Intrinsics.checkNotNullParameter(bookingUseCasesImpl, "bookingUseCasesImpl");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        Intrinsics.checkNotNullParameter(networkConnectionHelper, "networkConnectionHelper");
        Intrinsics.checkNotNullParameter(onBoardMetricsAnalyticsHelper, "onBoardMetricsAnalyticsHelper");
        this.bookingUseCasesImpl = bookingUseCasesImpl;
        this.analytics = analytics;
        this.networkConnectionHelper = networkConnectionHelper;
        this.onBoardMetricsAnalyticsHelper = onBoardMetricsAnalyticsHelper;
        this.bookingRoomSelectionMutableLiveData = new MutableLiveData<>();
        this.bookingEmailScreenMutableLiveData = new MutableLiveData<>();
        this.bookingTravelAgentLiveData = new MutableLiveData<>();
        this.enableEmailCtaLiveData = new MutableLiveData<>();
        this.bookingFlowActionsMutable = new MutableLiveData<>();
        this.depositPaymentLiveData = new MutableLiveData<>();
        this.depositPaymentCtaLiveData = new MutableLiveData<>();
        this.precision = new DecimalFormat("0.00");
        this.pinValue = "";
        getLocalBookingContent();
        this.email = "";
        this.zipCode = "";
    }

    public final BookingTravelAgent getBookingTravelAgent() {
        return this.bookingTravelAgent;
    }

    public final void setBookingTravelAgent(BookingTravelAgent bookingTravelAgent) {
        this.bookingTravelAgent = bookingTravelAgent;
    }

    public final String getPinValue() {
        return this.pinValue;
    }

    public final boolean getTermsCheck() {
        return this.termsCheck;
    }

    public final LiveData<BookingRoomsSelection> getRoomsSelectionInfo() {
        return this.bookingRoomSelectionMutableLiveData;
    }

    public final LiveData<BookingEmailScreen> getEmailScreenInfo() {
        return this.bookingEmailScreenMutableLiveData;
    }

    public final LiveData<BookingTravelAgent> getTravelAgentInfo() {
        return this.bookingTravelAgentLiveData;
    }

    public final LiveData<InputValidatorStatus> getShouldEmailCtaEnabled() {
        return this.enableEmailCtaLiveData;
    }

    public final LiveData<BookingFlowUiModel> getBookingFlowActions() {
        return this.bookingFlowActionsMutable;
    }

    public final LiveData<DepositPayment> getDepositPaymentInfo() {
        return this.depositPaymentLiveData;
    }

    public final LiveData<Boolean> getDepositPaymentCtaEnabled() {
        return this.depositPaymentCtaLiveData;
    }

    public final int getNumberOfRooms() {
        return this.numberOfRooms;
    }

    public final void setNumberOfRooms(int i) {
        this.numberOfRooms = i;
    }

    public final void setEmail(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.email = str;
    }

    /* JADX INFO: renamed from: isSameTravelAgent, reason: from getter */
    public final boolean getIsSameTravelAgent() {
        return this.isSameTravelAgent;
    }

    public final void setSameTravelAgent(boolean z) {
        this.isSameTravelAgent = z;
    }

    public final int getBookingTotal() {
        return this.bookingTotal;
    }

    private final void getLocalBookingContent() {
        this.bookingUseCasesImpl.getBookingData(new BookingViewModelCallback() { // from class: com.disney.cruise.disneycruise.viewmodels.BookingFlowViewModel.getLocalBookingContent.1
            @Override // com.go.disney.disneycruise.onboard.content.data.local.BookingViewModelCallback
            public void onError() {
            }

            @Override // com.go.disney.disneycruise.onboard.content.data.local.BookingViewModelCallback
            public void onSuccess(FutureCruiseBooking section) {
                Intrinsics.checkNotNullParameter(section, "section");
                BookingFlowViewModel.this.bookingRoomSelectionMutableLiveData.postValue(section.getBookingRoomsSelection());
                BookingFlowViewModel.this.bookingEmailScreen = section.getBookingEmailScreen();
                BookingFlowViewModel.this.bookingEmailScreenMutableLiveData.postValue(section.getBookingEmailScreen());
                BookingFlowViewModel.this.setBookingTravelAgent(section.getBookingTravelAgent());
                BookingFlowViewModel.this.bookingTravelAgentLiveData.postValue(section.getBookingTravelAgent());
                BookingFlowViewModel.this.depositPayment = section.getBookingDepositPayment();
                BookingFlowViewModel.this.depositPaymentLiveData.postValue(section.getBookingDepositPayment());
            }
        });
    }

    public final void onEmailChanged(String email) {
        Intrinsics.checkNotNullParameter(email, "email");
        BookingEmailScreen value = this.bookingEmailScreenMutableLiveData.getValue();
        if (value != null) {
            value.setEmail(email);
        }
        this.bookingEmailScreenMutableLiveData.setValue(value);
        this.enableEmailCtaLiveData.setValue(isEmailValid(email));
    }

    private final InputValidatorStatus isEmailValid(String email) {
        boolean zMatches;
        BookingEmailScreen bookingEmailScreen = this.bookingEmailScreen;
        Intrinsics.checkNotNull(bookingEmailScreen);
        String pattern = bookingEmailScreen.getPattern();
        if (pattern == null || pattern.length() == 0) {
            zMatches = true;
        } else {
            BookingEmailScreen bookingEmailScreen2 = this.bookingEmailScreen;
            Intrinsics.checkNotNull(bookingEmailScreen2);
            String pattern2 = bookingEmailScreen2.getPattern();
            Intrinsics.checkNotNull(pattern2);
            zMatches = Pattern.compile(pattern2).matcher(email).matches();
        }
        boolean z = email.length() > 0 && zMatches;
        BookingEmailScreen bookingEmailScreen3 = this.bookingEmailScreen;
        Intrinsics.checkNotNull(bookingEmailScreen3);
        return new InputValidatorStatus(z, bookingEmailScreen3.getErrorMessage());
    }

    public final void trackOneStateRoom() {
        this.analytics.trackOneStateRoomAction();
    }

    public final void trackTwoStateRooms() {
        this.analytics.trackTwoStateRoomsAction();
    }

    public final void trackWhatIsFutureCruise() {
        this.analytics.trackWhatIsFutureCruiseAction();
    }

    public final void trackRoomsSelectionState() {
        this.analytics.trackYourNextCruiseState();
    }

    public final void trackDismissBookingFlow() {
        this.analytics.trackDismissFutureCruiseAction();
    }

    public final void trackEmailEntryState() {
        this.analytics.trackEmailEntryState();
    }

    public final void trackNextAction() {
        this.analytics.trackNextAction();
    }

    public final void trackBackAction() {
        this.analytics.trackBackBookingFlowAction();
    }

    public final void trackTravelAgentState() {
        this.analytics.trackTravelAgentState();
    }

    public final void trackConfirmation() {
        this.analytics.trackYesAction();
    }

    public final void trackCancellation() {
        this.analytics.trackNoAction();
    }

    public final void trackYesProceed() {
        this.analytics.trackYesProceedAction();
    }

    public final void trackNoProceed() {
        this.analytics.trackNoProceedAction();
    }

    public final void createBookingOrder(String pinValue, boolean termsCheck, Application application) throws Exception {
        Intrinsics.checkNotNullParameter(pinValue, "pinValue");
        Intrinsics.checkNotNullParameter(application, "application");
        this.bookingFlowActionsMutable.setValue(new BookingFlowUiModel.Loader(false, 1, null));
        TrustDefenderHelper trustDefenderHelper = new TrustDefenderHelper(application);
        trustDefenderHelper.init();
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        trustDefenderHelper.doProfile(new ArrayList(), string);
        MegalodonClient.getInstance().createBookingOrder(new BookingOrderBody(this.isSameTravelAgent, this.numberOfRooms, this.email, pinValue, termsCheck, this.zipCode, new FraudCheckParams(this.networkConnectionHelper.getLocalIpAddress(), string)), new MegalodonCallback<JsonObject>() { // from class: com.disney.cruise.disneycruise.viewmodels.BookingFlowViewModel.createBookingOrder.1
            @Override // com.go.disney.disneycruise.onboard.remote.MegalodonCallback
            public void onFailure(Exception e) {
                BookingFlowViewModel.this.bookingFlowActionsMutable.setValue(new BookingFlowUiModel.Loader(false));
                BookingFlowViewModel.this.bookingFlowActionsMutable.setValue(new BookingFlowUiModel.ShowError(0, 0, 3, null));
            }

            @Override // com.go.disney.disneycruise.onboard.remote.MegalodonCallback
            public void onResponseError(int errorCode) {
                if (errorCode == 403) {
                    BookingFlowViewModel.this.bookingFlowActionsMutable.setValue(new BookingFlowUiModel.Loader(false));
                    BookingFlowViewModel.this.bookingFlowActionsMutable.setValue(new BookingFlowUiModel.ShowError(R.string.something_went_wrong_text, R$string.pin_does_not_match));
                } else if (errorCode == 423) {
                    BookingFlowViewModel.this.bookingFlowActionsMutable.setValue(new BookingFlowUiModel.Loader(false));
                    BookingFlowViewModel.this.bookingFlowActionsMutable.setValue(new BookingFlowUiModel.ShowError(R$string.pin_limit_exceed_title, R$string.pin_limit_exceed));
                } else {
                    onFailure(null);
                }
            }

            @Override // com.go.disney.disneycruise.onboard.remote.MegalodonCallback
            public void onResponseSuccess(JsonObject response, boolean fromCache) {
                Intrinsics.checkNotNullParameter(response, "response");
                BookingFlowViewModel.this.analytics.trackPaymentPendingAction(BookingFlowViewModel.this.getNumberOfRooms(), BookingFlowViewModel.this.getBookingTotal());
                BookingFlowViewModel.this.bookingFlowActionsMutable.setValue(BookingFlowUiModel.BookingOrderCreated.INSTANCE);
            }
        });
    }

    public final void onCheckTermsChanged(boolean termsCheck) {
        this.termsCheck = termsCheck;
        shouldEnableCta();
    }

    public final void onPinValueChanged(String pinValue) {
        Intrinsics.checkNotNullParameter(pinValue, "pinValue");
        this.pinValue = pinValue;
        shouldEnableCta();
    }

    public final void onZipValueChanged(String zipCode) {
        Intrinsics.checkNotNullParameter(zipCode, "zipCode");
        this.zipCode = zipCode;
        shouldEnableCta();
    }

    private final void shouldEnableCta() {
        List<FutureCruiseSection> sections;
        Object next;
        boolean z = this.termsCheck && this.pinValue.length() == 4 && (!this.zipEnabled || this.zipCode.length() > 0);
        DepositPayment depositPayment = this.depositPayment;
        Object value = null;
        if (depositPayment != null && (sections = depositPayment.getSections()) != null) {
            Iterator<T> it = sections.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(((FutureCruiseSection) next).getCode(), FutureCruiseBookingMapper.SECTION_CODE_DEPOSIT_PAYMENT_CTA));
            FutureCruiseSection futureCruiseSection = (FutureCruiseSection) next;
            if (futureCruiseSection != null) {
                value = futureCruiseSection.getValue();
            }
        }
        DepositPaymentCtaSectionItem depositPaymentCtaSectionItem = (DepositPaymentCtaSectionItem) value;
        if (depositPaymentCtaSectionItem == null || depositPaymentCtaSectionItem.getEnabled() == z) {
            return;
        }
        this.depositPaymentCtaLiveData.setValue(Boolean.valueOf(z));
    }

    public final void trackDepositPaymentState() {
        this.analytics.trackDepositPaymentState();
    }

    public final void trackResetAccountPIN() {
        this.analytics.trackResetAccountPINAction();
    }

    public final void trackAnotherCard() {
        this.analytics.trackAnotherCardAction();
    }

    public final void trackTermsAndConditions() {
        this.analytics.trackTermsAndConditionsAction();
    }

    public final void trackOkTerms() {
        this.analytics.trackOKAction();
    }

    public final void trackCancel() {
        this.analytics.trackCancelAction();
    }

    public final void trackDepositPaymentClicked() {
        this.analytics.trackPayDepositAction();
    }

    public final void trackUserAlert(String errorMessage) {
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        this.analytics.trackUserAlertAction(errorMessage);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0051  */
    /* JADX WARN: Code duplicated, block: B:44:0x009b  */
    public final void validateDepositPaymentData() {
        Object value;
        Object value2;
        int priceValue;
        List<FutureCruiseSection> sections;
        List<FutureCruiseSection> sections2;
        List<FutureCruiseSection> sections3;
        try {
            DepositPayment depositPayment = this.depositPayment;
            Object value3 = null;
            if (depositPayment == null || (sections3 = depositPayment.getSections()) == null) {
                value = null;
            } else {
                Object obj = null;
                boolean z = false;
                for (Object obj2 : sections3) {
                    if (Intrinsics.areEqual(((FutureCruiseSection) obj2).getCode(), FutureCruiseBookingMapper.SECTION_CODE_DEPOSIT_PAYMENT_STATEROOMS)) {
                        if (z) {
                            throw new IllegalArgumentException("Collection contains more than one matching element.");
                        }
                        z = true;
                        obj = obj2;
                    }
                }
                if (!z) {
                    throw new NoSuchElementException("Collection contains no element matching the predicate.");
                }
                FutureCruiseSection futureCruiseSection = (FutureCruiseSection) obj;
                if (futureCruiseSection != null) {
                    value = futureCruiseSection.getValue();
                } else {
                    value = null;
                }
            }
            DepositPaymentStateroomSectionItem depositPaymentStateroomSectionItem = (DepositPaymentStateroomSectionItem) value;
            DepositPayment depositPayment2 = this.depositPayment;
            if (depositPayment2 == null || (sections2 = depositPayment2.getSections()) == null) {
                value2 = null;
            } else {
                Object obj3 = null;
                boolean z2 = false;
                for (Object obj4 : sections2) {
                    if (Intrinsics.areEqual(((FutureCruiseSection) obj4).getCode(), FutureCruiseBookingMapper.SECTION_CODE_DEPOSIT_PAYMENT_METHOD)) {
                        if (z2) {
                            throw new IllegalArgumentException("Collection contains more than one matching element.");
                        }
                        z2 = true;
                        obj3 = obj4;
                    }
                }
                if (!z2) {
                    throw new NoSuchElementException("Collection contains no element matching the predicate.");
                }
                FutureCruiseSection futureCruiseSection2 = (FutureCruiseSection) obj3;
                if (futureCruiseSection2 != null) {
                    value2 = futureCruiseSection2.getValue();
                } else {
                    value2 = null;
                }
            }
            DepositPaymentCreditCardSectionItem depositPaymentCreditCardSectionItem = (DepositPaymentCreditCardSectionItem) value2;
            Intrinsics.checkNotNull(depositPaymentCreditCardSectionItem);
            this.zipEnabled = depositPaymentCreditCardSectionItem.getZipMaxLength() > 0 || depositPaymentCreditCardSectionItem.getZipPlaceholder().length() > 0;
            if (this.numberOfRooms > 1) {
                Intrinsics.checkNotNull(depositPaymentStateroomSectionItem);
                priceValue = ((int) depositPaymentStateroomSectionItem.getItems().get(0).getPriceValue()) + ((int) depositPaymentStateroomSectionItem.getItems().get(1).getPriceValue());
            } else {
                Intrinsics.checkNotNull(depositPaymentStateroomSectionItem);
                priceValue = (int) depositPaymentStateroomSectionItem.getItems().get(0).getPriceValue();
            }
            this.bookingTotal = priceValue;
            DepositPayment depositPayment3 = this.depositPayment;
            if (depositPayment3 != null && (sections = depositPayment3.getSections()) != null) {
                Object obj5 = null;
                boolean z3 = false;
                for (Object obj6 : sections) {
                    if (Intrinsics.areEqual(((FutureCruiseSection) obj6).getCode(), FutureCruiseBookingMapper.SECTION_CODE_DEPOSIT_PAYMENT_TOTAL)) {
                        if (z3) {
                            throw new IllegalArgumentException("Collection contains more than one matching element.");
                        }
                        z3 = true;
                        obj5 = obj6;
                    }
                }
                if (!z3) {
                    throw new NoSuchElementException("Collection contains no element matching the predicate.");
                }
                FutureCruiseSection futureCruiseSection3 = (FutureCruiseSection) obj5;
                if (futureCruiseSection3 != null) {
                    value3 = futureCruiseSection3.getValue();
                }
            }
            DepositPaymentTotalSectionItem depositPaymentTotalSectionItem = (DepositPaymentTotalSectionItem) value3;
            Intrinsics.checkNotNull(depositPaymentTotalSectionItem);
            depositPaymentTotalSectionItem.setTotalPrice(depositPaymentTotalSectionItem.getCurrencySymbol() + this.precision.format(Integer.valueOf(this.bookingTotal)));
            depositPaymentStateroomSectionItem.getItems().get(1).setVisible(depositPaymentStateroomSectionItem.getItems().size() <= 1 || this.numberOfRooms != 1);
            this.depositPaymentLiveData.postValue(this.depositPayment);
        } catch (Exception e) {
            this.onBoardMetricsAnalyticsHelper.recordHandledException(e);
            System.out.println(e);
        }
    }

    public final void trackAnotherCardState() {
        this.analytics.trackAnotherCardState();
    }
}
