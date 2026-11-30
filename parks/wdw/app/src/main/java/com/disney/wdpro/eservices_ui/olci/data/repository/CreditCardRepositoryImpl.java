package com.disney.wdpro.eservices_ui.olci.data.repository;

import com.disney.wdpro.eservices_ui.commons.domain.ProfileUserInfoManager;
import com.disney.wdpro.eservices_ui.commons.utils.DateTimeUtils;
import com.disney.wdpro.eservices_ui.olci.data.datasource.local.checkin.CheckInLocalDataSource;
import com.disney.wdpro.eservices_ui.olci.data.datasource.local.content.CheckInStaticCopiesLocalDataSource;
import com.disney.wdpro.eservices_ui.olci.data.datasource.local.payment.PaymentSessionLocalDataSource;
import com.disney.wdpro.eservices_ui.olci.data.datasource.local.profile.ProfileLocalDataSource;
import com.disney.wdpro.eservices_ui.olci.data.datasource.remote.payment.PaymentSessionRemoteDataSource;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.Accommodation;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.Card;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.DpayScreenData;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.Guest;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.GuestReference;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.PaymentGuestDetails;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.PaymentReservationDetails;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.PaymentSessionDetailsResponse;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.PaymentSessionRequest;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.PaymentSessionResponse;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.PaymentUserProfile;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.PaymentUserProfileAddress;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.PaymentUserProfileName;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.RoomCheckInDetails;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.SettlementMethods;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.TravelPlanSegmentDetails;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.CheckInAllCopies;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.CheckInStaticCopies;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.CreditCardCopies;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.CreditCardDetailView;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.ErrorScreen;
import com.disney.wdpro.eservices_ui.olci.domain.PaymentSession;
import com.disney.wdpro.eservices_ui.olci.domain.PaymentSessionKt;
import com.disney.wdpro.eservices_ui.olci.domain.repository.CreditCardRepository;
import com.disney.wdpro.eservices_ui.olci.utils.OlciNewRelicUtils;
import com.disney.wdpro.eservices_ui.resort.self_encode.presentation.detail.SelfEncodeViewModel;
import com.disney.wdpro.eservices_ui.resort.ui.fragments.listeners.CallDialogFragment;
import com.disney.wdpro.service.model.Address;
import com.disney.wdpro.service.model.PersonName;
import com.disney.wdpro.service.model.Profile;
import com.disney.wdpro.service.model.resort.ResortItem;
import com.google.common.base.p;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 22\u00020\u0001:\u00012BI\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\u0016\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015H\u0096@¢\u0006\u0004\b\u0017\u0010\u0018J\u0016\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0015H\u0096@¢\u0006\u0004\b\u001b\u0010\u0018J\b\u0010\u001c\u001a\u00020\u001dH\u0016J\b\u0010\u001e\u001a\u00020\u001dH\u0016J\u001a\u0010\u001f\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010!H\u0016J\u0012\u0010#\u001a\u00020\u001d2\b\u0010$\u001a\u0004\u0018\u00010%H\u0016J\b\u0010&\u001a\u00020\u001dH\u0016J\b\u0010'\u001a\u00020\u001aH\u0002J\u0018\u0010(\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010!J\u0006\u0010)\u001a\u00020*J\u0006\u0010+\u001a\u00020,J\b\u0010-\u001a\u0004\u0018\u00010.J\f\u0010/\u001a\b\u0012\u0004\u0012\u00020100R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00063"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/data/repository/CreditCardRepositoryImpl;", "Lcom/disney/wdpro/eservices_ui/olci/domain/repository/CreditCardRepository;", "paymentSessionRemoteDataSource", "Lcom/disney/wdpro/eservices_ui/olci/data/datasource/remote/payment/PaymentSessionRemoteDataSource;", "paymentSessionLocalDataSource", "Lcom/disney/wdpro/eservices_ui/olci/data/datasource/local/payment/PaymentSessionLocalDataSource;", "checkInLocalDataSource", "Lcom/disney/wdpro/eservices_ui/olci/data/datasource/local/checkin/CheckInLocalDataSource;", "staticCopiesLocalDataSource", "Lcom/disney/wdpro/eservices_ui/olci/data/datasource/local/content/CheckInStaticCopiesLocalDataSource;", "profileLocalDataSource", "Lcom/disney/wdpro/eservices_ui/olci/data/datasource/local/profile/ProfileLocalDataSource;", "dateTimeUtils", "Lcom/disney/wdpro/eservices_ui/commons/utils/DateTimeUtils;", "profileUserInfoManager", "Lcom/disney/wdpro/eservices_ui/commons/domain/ProfileUserInfoManager;", "olciNewRelicUtils", "Lcom/disney/wdpro/eservices_ui/olci/utils/OlciNewRelicUtils;", "<init>", "(Lcom/disney/wdpro/eservices_ui/olci/data/datasource/remote/payment/PaymentSessionRemoteDataSource;Lcom/disney/wdpro/eservices_ui/olci/data/datasource/local/payment/PaymentSessionLocalDataSource;Lcom/disney/wdpro/eservices_ui/olci/data/datasource/local/checkin/CheckInLocalDataSource;Lcom/disney/wdpro/eservices_ui/olci/data/datasource/local/content/CheckInStaticCopiesLocalDataSource;Lcom/disney/wdpro/eservices_ui/olci/data/datasource/local/profile/ProfileLocalDataSource;Lcom/disney/wdpro/eservices_ui/commons/utils/DateTimeUtils;Lcom/disney/wdpro/eservices_ui/commons/domain/ProfileUserInfoManager;Lcom/disney/wdpro/eservices_ui/olci/utils/OlciNewRelicUtils;)V", "fetchPaymentSession", "Lkotlin/Result;", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/DpayScreenData;", "fetchPaymentSession-IoAF18A", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchPaymentSessionDetails", "", "fetchPaymentSessionDetails-IoAF18A", "cleanPaymentSession", "", "disableCardStep", "trackPaymentError", SelfEncodeViewModel.ERROR_CODE_KEY, "", CallDialogFragment.MESSAGE_ARGS, "saveCard", "card", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/Card;", "removeCard", "userHaveSettlementMethod", "trackDPayError", "getPaymentSessionRequest", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/PaymentSessionRequest;", "getPaymentSessionReservationDetails", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/PaymentReservationDetails;", "getAccommodation", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/Accommodation;", "getGuestDetails", "", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/PaymentGuestDetails;", "Companion", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCreditCardRepositoryImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CreditCardRepositoryImpl.kt\ncom/disney/wdpro/eservices_ui/olci/data/repository/CreditCardRepositoryImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,229:1\n1563#2:230\n1634#2,3:231\n*S KotlinDebug\n*F\n+ 1 CreditCardRepositoryImpl.kt\ncom/disney/wdpro/eservices_ui/olci/data/repository/CreditCardRepositoryImpl\n*L\n213#1:230\n213#1:231,3\n*E\n"})
public final class CreditCardRepositoryImpl implements CreditCardRepository {

    @NotNull
    private static final String DEFAULT_DATE = "MM/dd/yyyy";

    @NotNull
    private static final String DOMAIN = "https://disneyworld.disney.go.com";

    @NotNull
    private static final String REQUESTED_TIME_ZONE = "EDT";

    @NotNull
    private static final String WDW_LOCATION = "WDW";

    @NotNull
    private final CheckInLocalDataSource checkInLocalDataSource;

    @NotNull
    private final DateTimeUtils dateTimeUtils;

    @NotNull
    private final OlciNewRelicUtils olciNewRelicUtils;

    @NotNull
    private final PaymentSessionLocalDataSource paymentSessionLocalDataSource;

    @NotNull
    private final PaymentSessionRemoteDataSource paymentSessionRemoteDataSource;

    @NotNull
    private final ProfileLocalDataSource profileLocalDataSource;

    @NotNull
    private final ProfileUserInfoManager profileUserInfoManager;

    @NotNull
    private final CheckInStaticCopiesLocalDataSource staticCopiesLocalDataSource;
    public static final int $stable = 8;

    @Inject
    public CreditCardRepositoryImpl(@NotNull PaymentSessionRemoteDataSource paymentSessionRemoteDataSource, @NotNull PaymentSessionLocalDataSource paymentSessionLocalDataSource, @NotNull CheckInLocalDataSource checkInLocalDataSource, @NotNull CheckInStaticCopiesLocalDataSource checkInStaticCopiesLocalDataSource, @NotNull ProfileLocalDataSource profileLocalDataSource, @NotNull DateTimeUtils dateTimeUtils, @NotNull ProfileUserInfoManager profileUserInfoManager, @NotNull OlciNewRelicUtils olciNewRelicUtils) {
        Intrinsics.checkNotNullParameter(paymentSessionRemoteDataSource, "paymentSessionRemoteDataSource");
        Intrinsics.checkNotNullParameter(paymentSessionLocalDataSource, "paymentSessionLocalDataSource");
        Intrinsics.checkNotNullParameter(checkInLocalDataSource, "checkInLocalDataSource");
        Intrinsics.checkNotNullParameter(checkInStaticCopiesLocalDataSource, "staticCopiesLocalDataSource");
        Intrinsics.checkNotNullParameter(profileLocalDataSource, "profileLocalDataSource");
        Intrinsics.checkNotNullParameter(dateTimeUtils, "dateTimeUtils");
        Intrinsics.checkNotNullParameter(profileUserInfoManager, "profileUserInfoManager");
        Intrinsics.checkNotNullParameter(olciNewRelicUtils, "olciNewRelicUtils");
        this.paymentSessionRemoteDataSource = paymentSessionRemoteDataSource;
        this.paymentSessionLocalDataSource = paymentSessionLocalDataSource;
        this.checkInLocalDataSource = checkInLocalDataSource;
        this.staticCopiesLocalDataSource = checkInStaticCopiesLocalDataSource;
        this.profileLocalDataSource = profileLocalDataSource;
        this.dateTimeUtils = dateTimeUtils;
        this.profileUserInfoManager = profileUserInfoManager;
        this.olciNewRelicUtils = olciNewRelicUtils;
    }

    private final boolean userHaveSettlementMethod() {
        SettlementMethods settlementMethods;
        RoomCheckInDetails roomCheckInDetails = this.checkInLocalDataSource.getRoomCheckInDetails();
        return (((roomCheckInDetails == null || (settlementMethods = roomCheckInDetails.getSettlementMethods()) == null) ? null : settlementMethods.getCard()) == null && this.checkInLocalDataSource.getCard() == null) ? false : true;
    }

    @Override // com.disney.wdpro.eservices_ui.olci.domain.repository.CreditCardRepository
    public void cleanPaymentSession() {
        this.paymentSessionLocalDataSource.cleanPaymentSession();
    }

    @Override // com.disney.wdpro.eservices_ui.olci.domain.repository.CreditCardRepository
    public void disableCardStep() {
        this.checkInLocalDataSource.disableCardStep();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.eservices_ui.olci.domain.repository.CreditCardRepository
    @Nullable
    /* JADX INFO: renamed from: fetchPaymentSession-IoAF18A, reason: not valid java name */
    public Object mo77fetchPaymentSessionIoAF18A(@NotNull Continuation<? super Result<DpayScreenData>> continuation) {
        CreditCardRepositoryImpl$fetchPaymentSession$1 creditCardRepositoryImpl$fetchPaymentSession$1;
        CreditCardDetailView detailView;
        Object objMo59establishPaymentSessiongIAlus;
        CheckInAllCopies strings;
        CheckInAllCopies strings2;
        CreditCardCopies creditCard;
        if (continuation instanceof CreditCardRepositoryImpl$fetchPaymentSession$1) {
            creditCardRepositoryImpl$fetchPaymentSession$1 = (CreditCardRepositoryImpl$fetchPaymentSession$1) continuation;
            int i = creditCardRepositoryImpl$fetchPaymentSession$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                creditCardRepositoryImpl$fetchPaymentSession$1.label = i - Integer.MIN_VALUE;
            } else {
                creditCardRepositoryImpl$fetchPaymentSession$1 = new CreditCardRepositoryImpl$fetchPaymentSession$1(this, continuation);
            }
        } else {
            creditCardRepositoryImpl$fetchPaymentSession$1 = new CreditCardRepositoryImpl$fetchPaymentSession$1(this, continuation);
        }
        Object obj = creditCardRepositoryImpl$fetchPaymentSession$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = creditCardRepositoryImpl$fetchPaymentSession$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            PaymentSession paymentSession = this.paymentSessionLocalDataSource.getPaymentSession();
            CheckInStaticCopies checkInStaticCopies = this.staticCopiesLocalDataSource.getCheckInStaticCopies();
            detailView = (checkInStaticCopies == null || (strings2 = checkInStaticCopies.getStrings()) == null || (creditCard = strings2.getCreditCard()) == null) ? null : creditCard.getDetailView();
            CheckInStaticCopies checkInStaticCopies2 = this.staticCopiesLocalDataSource.getCheckInStaticCopies();
            ErrorScreen errorScreen = (checkInStaticCopies2 == null || (strings = checkInStaticCopies2.getStrings()) == null) ? null : strings.getErrorScreen();
            if (paymentSession != null) {
                Result.Companion companion = Result.Companion;
                return Result.constructor-impl(new DpayScreenData(paymentSession, detailView, errorScreen, null, Boxing.boxBoolean(userHaveSettlementMethod()), 8, null));
            }
            PaymentSessionRemoteDataSource paymentSessionRemoteDataSource = this.paymentSessionRemoteDataSource;
            PaymentSessionRequest paymentSessionRequest = getPaymentSessionRequest();
            creditCardRepositoryImpl$fetchPaymentSession$1.L$0 = SpillingKt.nullOutSpilledVariable(paymentSession);
            creditCardRepositoryImpl$fetchPaymentSession$1.L$1 = detailView;
            creditCardRepositoryImpl$fetchPaymentSession$1.L$2 = SpillingKt.nullOutSpilledVariable(errorScreen);
            creditCardRepositoryImpl$fetchPaymentSession$1.label = 1;
            objMo59establishPaymentSessiongIAlus = paymentSessionRemoteDataSource.mo59establishPaymentSessiongIAlus(paymentSessionRequest, creditCardRepositoryImpl$fetchPaymentSession$1);
            if (objMo59establishPaymentSessiongIAlus == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            CreditCardDetailView creditCardDetailView = (CreditCardDetailView) creditCardRepositoryImpl$fetchPaymentSession$1.L$1;
            ResultKt.throwOnFailure(obj);
            objMo59establishPaymentSessiongIAlus = ((Result) obj).unbox-impl();
            detailView = creditCardDetailView;
        }
        if (Result.isSuccess-impl(objMo59establishPaymentSessiongIAlus)) {
            PaymentSession paymentSession2 = PaymentSessionKt.toPaymentSession((PaymentSessionResponse) (Result.isFailure-impl(objMo59establishPaymentSessiongIAlus) ? null : objMo59establishPaymentSessiongIAlus));
            this.paymentSessionLocalDataSource.savePaymentSession(paymentSession2);
            return Result.constructor-impl(new DpayScreenData(paymentSession2, detailView, null, null, Boxing.boxBoolean(userHaveSettlementMethod()), 12, null));
        }
        Throwable th = Result.exceptionOrNull-impl(objMo59establishPaymentSessiongIAlus);
        Object message = th != null ? th.getMessage() : null;
        if (message == null) {
            message = "";
        }
        return Result.constructor-impl(new DpayScreenData(null, detailView, null, message, Boxing.boxBoolean(userHaveSettlementMethod()), 4, null));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.disney.wdpro.eservices_ui.olci.domain.repository.CreditCardRepository
    @Nullable
    /* JADX INFO: renamed from: fetchPaymentSessionDetails-IoAF18A, reason: not valid java name */
    public Object mo78fetchPaymentSessionDetailsIoAF18A(@NotNull Continuation<? super Result<Boolean>> continuation) {
        CreditCardRepositoryImpl$fetchPaymentSessionDetails$1 creditCardRepositoryImpl$fetchPaymentSessionDetails$1;
        Object objMo60retrievePaymentSessionDetailsgIAlus;
        Card card;
        if (continuation instanceof CreditCardRepositoryImpl$fetchPaymentSessionDetails$1) {
            creditCardRepositoryImpl$fetchPaymentSessionDetails$1 = (CreditCardRepositoryImpl$fetchPaymentSessionDetails$1) continuation;
            int i = creditCardRepositoryImpl$fetchPaymentSessionDetails$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                creditCardRepositoryImpl$fetchPaymentSessionDetails$1.label = i - Integer.MIN_VALUE;
            } else {
                creditCardRepositoryImpl$fetchPaymentSessionDetails$1 = new CreditCardRepositoryImpl$fetchPaymentSessionDetails$1(this, continuation);
            }
        } else {
            creditCardRepositoryImpl$fetchPaymentSessionDetails$1 = new CreditCardRepositoryImpl$fetchPaymentSessionDetails$1(this, continuation);
        }
        Object obj = creditCardRepositoryImpl$fetchPaymentSessionDetails$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = creditCardRepositoryImpl$fetchPaymentSessionDetails$1.label;
        Card card2 = null;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            PaymentSessionRemoteDataSource paymentSessionRemoteDataSource = this.paymentSessionRemoteDataSource;
            PaymentSession paymentSession = this.paymentSessionLocalDataSource.getPaymentSession();
            String sessionToken = paymentSession != null ? paymentSession.getSessionToken() : null;
            if (sessionToken == null) {
                sessionToken = "";
            }
            creditCardRepositoryImpl$fetchPaymentSessionDetails$1.label = 1;
            objMo60retrievePaymentSessionDetailsgIAlus = paymentSessionRemoteDataSource.mo60retrievePaymentSessionDetailsgIAlus(sessionToken, creditCardRepositoryImpl$fetchPaymentSessionDetails$1);
            if (objMo60retrievePaymentSessionDetailsgIAlus == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            objMo60retrievePaymentSessionDetailsgIAlus = ((Result) obj).unbox-impl();
        }
        if (!Result.isSuccess-impl(objMo60retrievePaymentSessionDetailsgIAlus)) {
            return Result.constructor-impl(Boxing.boxBoolean(false));
        }
        if (Result.isFailure-impl(objMo60retrievePaymentSessionDetailsgIAlus)) {
            objMo60retrievePaymentSessionDetailsgIAlus = null;
        }
        PaymentSessionDetailsResponse paymentSessionDetailsResponse = (PaymentSessionDetailsResponse) objMo60retrievePaymentSessionDetailsgIAlus;
        if (paymentSessionDetailsResponse != null && (card = paymentSessionDetailsResponse.getCard()) != null) {
            card.setProcessed(true);
            card2 = card;
        }
        saveCard(card2);
        return Result.constructor-impl(Boxing.boxBoolean(true));
    }

    @Nullable
    public final Accommodation getAccommodation() {
        TravelPlanSegmentDetails travelPlanSegmentDetails;
        List<Accommodation> accommodation;
        TravelPlanSegmentDetails travelPlanSegmentDetails2;
        List<Accommodation> accommodation2;
        RoomCheckInDetails roomCheckInDetails = this.checkInLocalDataSource.getRoomCheckInDetails();
        if (roomCheckInDetails == null || (travelPlanSegmentDetails = roomCheckInDetails.getTravelPlanSegmentDetails()) == null || (accommodation = travelPlanSegmentDetails.getAccommodation()) == null || !(!accommodation.isEmpty()) || (travelPlanSegmentDetails2 = roomCheckInDetails.getTravelPlanSegmentDetails()) == null || (accommodation2 = travelPlanSegmentDetails2.getAccommodation()) == null) {
            return null;
        }
        return accommodation2.get(0);
    }

    @NotNull
    public final List<PaymentGuestDetails> getGuestDetails() {
        List<GuestReference> guestReferences;
        Accommodation accommodation = getAccommodation();
        if (accommodation == null || (guestReferences = accommodation.getGuestReferences()) == null) {
            return CollectionsKt.emptyList();
        }
        List<GuestReference> list = guestReferences;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (GuestReference guestReference : list) {
            Guest guest = guestReference.getGuest();
            String firstName = guest != null ? guest.getFirstName() : null;
            String str = "";
            if (firstName == null) {
                firstName = "";
            }
            Guest guest2 = guestReference.getGuest();
            String lastName = guest2 != null ? guest2.getLastName() : null;
            if (lastName == null) {
                lastName = "";
            }
            String age = guestReference.getAge();
            if (age != null) {
                str = age;
            }
            arrayList.add(new PaymentGuestDetails(firstName, lastName, str));
        }
        return arrayList;
    }

    @NotNull
    public final PaymentSessionRequest getPaymentSessionRequest() {
        List listEmptyList;
        PersonName name;
        p lastName;
        PersonName name2;
        p firstName;
        LocalDateTime localDateTimeNow = LocalDateTime.now();
        Profile profile = this.profileLocalDataSource.getProfile();
        Address billingAddress = profile != null ? profile.getBillingAddress() : null;
        if (billingAddress != null) {
            String line1 = billingAddress.getLine1();
            if (line1 == null) {
                line1 = "";
            }
            String line2 = billingAddress.getLine2();
            String city = billingAddress.getCity();
            if (city == null) {
                city = "";
            }
            String stateOrProvince = billingAddress.getStateOrProvince();
            String country = billingAddress.getCountry();
            if (country == null) {
                country = "";
            }
            String stateOrProvince2 = billingAddress.getStateOrProvince();
            String postalCode = billingAddress.getPostalCode();
            listEmptyList = CollectionsKt.listOf(new PaymentUserProfileAddress(line1, line2, city, stateOrProvince, country, stateOrProvince2, postalCode == null ? "" : postalCode));
        } else {
            listEmptyList = CollectionsKt.emptyList();
        }
        PaymentReservationDetails paymentSessionReservationDetails = getPaymentSessionReservationDetails();
        String str = (profile == null || (name2 = profile.getName()) == null || (firstName = name2.getFirstName()) == null) ? null : (String) firstName.c();
        if (str == null) {
            str = "";
        }
        String str2 = (profile == null || (name = profile.getName()) == null || (lastName = name.getLastName()) == null) ? null : (String) lastName.c();
        if (str2 == null) {
            str2 = "";
        }
        PaymentUserProfileName paymentUserProfileName = new PaymentUserProfileName(str, str2);
        String email = profile != null ? profile.getEmail() : null;
        return new PaymentSessionRequest(paymentSessionReservationDetails, new PaymentUserProfile(paymentUserProfileName, listEmptyList, email != null ? email : ""), getGuestDetails(), DOMAIN, DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss").format(localDateTimeNow) + "-0400");
    }

    @NotNull
    public final PaymentReservationDetails getPaymentSessionReservationDetails() {
        LocalDateTime localDateTimeNow = LocalDateTime.now();
        ResortItem resortItem = this.checkInLocalDataSource.getResortItem();
        String analyticsFormattedDate = this.dateTimeUtils.getAnalyticsFormattedDate(resortItem != null ? resortItem.getStartDateTime() : null);
        if (analyticsFormattedDate == null) {
            analyticsFormattedDate = null;
        }
        String str = analyticsFormattedDate == null ? DEFAULT_DATE : analyticsFormattedDate;
        String analyticsFormattedDate2 = this.dateTimeUtils.getAnalyticsFormattedDate(resortItem != null ? resortItem.getEndDateTime() : null);
        if (analyticsFormattedDate2 == null) {
            analyticsFormattedDate2 = null;
        }
        String str2 = analyticsFormattedDate2 == null ? DEFAULT_DATE : analyticsFormattedDate2;
        Accommodation accommodation = getAccommodation();
        String resortCode = (accommodation != null ? accommodation.getResortCode() : null) != null ? accommodation.getResortCode() : null;
        if (resortCode == null) {
            throw new IllegalStateException("Required value was null.");
        }
        String reservationNumber = resortItem != null ? resortItem.getReservationNumber() : null;
        if (reservationNumber == null) {
            reservationNumber = "";
        }
        String str3 = DateTimeFormatter.ofPattern("yyyy-MM-dd").format(localDateTimeNow);
        Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
        String str4 = DateTimeFormatter.ofPattern("HH:mm").format(localDateTimeNow);
        Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
        return new PaymentReservationDetails(reservationNumber, str, str2, resortCode, WDW_LOCATION, str3, str4, REQUESTED_TIME_ZONE);
    }

    @Override // com.disney.wdpro.eservices_ui.olci.domain.repository.CreditCardRepository
    public void removeCard() {
        this.checkInLocalDataSource.removeCard();
    }

    @Override // com.disney.wdpro.eservices_ui.olci.domain.repository.CreditCardRepository
    public void saveCard(@Nullable Card card) {
        this.checkInLocalDataSource.saveCard(card);
    }

    public final void trackDPayError(@NotNull String errorCode, @Nullable String message) {
        Intrinsics.checkNotNullParameter(errorCode, SelfEncodeViewModel.ERROR_CODE_KEY);
        OlciNewRelicUtils olciNewRelicUtils = this.olciNewRelicUtils;
        String swid = this.profileUserInfoManager.getSwid();
        ResortItem resortItem = this.checkInLocalDataSource.getResortItem();
        String reservationNumber = resortItem != null ? resortItem.getReservationNumber() : null;
        PaymentSession paymentSession = this.paymentSessionLocalDataSource.getPaymentSession();
        olciNewRelicUtils.trackDPayError(errorCode, swid, reservationNumber, paymentSession != null ? paymentSession.getSessionToken() : null, message);
    }

    @Override // com.disney.wdpro.eservices_ui.olci.domain.repository.CreditCardRepository
    public void trackPaymentError(@NotNull String errorCode, @Nullable String message) {
        Intrinsics.checkNotNullParameter(errorCode, SelfEncodeViewModel.ERROR_CODE_KEY);
        trackDPayError(errorCode, message);
    }
}
