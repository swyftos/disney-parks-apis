package com.disney.wdpro.dine.util;

import android.content.Context;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.base_sales_ui_lib.analytics.TicketSalesAnalyticsConstants;
import com.disney.wdpro.bookingservices.checkout.CheckoutConstants;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.config.RemoteConfigurationKt;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.dine.mvvm.booking.adapter.SearchResultTimeModel;
import com.disney.wdpro.dine.mvvm.common.ext.TimeExtensionsUtil;
import com.disney.wdpro.dine.mvvm.common.flow.confirm.DineConfirmModel;
import com.disney.wdpro.dine.service.manager.order.CreateDineOrderModel;
import com.disney.wdpro.payments.models.ProcessedCards;
import com.disney.wdpro.service.model.PaymentSession;
import com.disney.wdpro.service.model.dining.DiningItem;
import com.disney.wdpro.service.model.dining.explorer.ExplorerDiningOffer;
import com.disney.wdpro.service.model.dining.explorer.ExplorerDiningProduct;
import com.disney.wdpro.service.model.itinerary.Link;
import com.disney.wdpro.service.model.itinerary.PartyMix;
import com.google.common.base.c0;
import com.google.common.base.p;
import com.google.common.collect.t1;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes34.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 G2\u00020\u0001:\u0001GB1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J9\u0010\u0018\u001a\u00020\u00172\b\u0010\u0014\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J-\u0010\u001c\u001a\u00020\u00172\u0006\u0010\u0015\u001a\u00020\u000e2\u0014\u0010\u001b\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ9\u0010!\u001a\u00020\u00172\b\u0010\u0014\u001a\u0004\u0018\u00010\u00112\b\u0010\u001e\u001a\u0004\u0018\u00010\u000e2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e¢\u0006\u0004\b!\u0010\"J;\u0010+\u001a\u00020\u00172\b\u0010\u001e\u001a\u0004\u0018\u00010\u000e2\b\u0010$\u001a\u0004\u0018\u00010#2\u0006\u0010&\u001a\u00020%2\b\u0010(\u001a\u0004\u0018\u00010'2\u0006\u0010*\u001a\u00020)¢\u0006\u0004\b+\u0010,J%\u0010-\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e¢\u0006\u0004\b-\u0010.J/\u00100\u001a\u00020\u00172\b\u0010\u0014\u001a\u0004\u0018\u00010\u00112\u0006\u0010/\u001a\u00020%2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e¢\u0006\u0004\b0\u00101J'\u00102\u001a\u00020\u00172\b\u0010\u0014\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e¢\u0006\u0004\b2\u0010.J\u001d\u00103\u001a\u00020\u00172\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010/\u001a\u00020%¢\u0006\u0004\b3\u00104J/\u00105\u001a\u00020\u00172\b\u0010\u0014\u001a\u0004\u0018\u00010\u00112\u0006\u0010/\u001a\u00020%2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e¢\u0006\u0004\b5\u00101J9\u00106\u001a\u00020\u00172\b\u0010\u0014\u001a\u0004\u0018\u00010\u00112\b\u0010\u001e\u001a\u0004\u0018\u00010\u000e2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e¢\u0006\u0004\b6\u0010\"J'\u00107\u001a\u00020\u00172\b\u0010\u0014\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e¢\u0006\u0004\b7\u0010.J'\u00108\u001a\u00020\u00172\b\u0010\u0014\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e¢\u0006\u0004\b8\u0010.J1\u00109\u001a\u00020\u00172\b\u0010\u0014\u001a\u0004\u0018\u00010\u00112\b\u0010 \u001a\u0004\u0018\u00010\u001f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e¢\u0006\u0004\b9\u0010:J/\u0010<\u001a\u00020\u00172\b\u0010\u0014\u001a\u0004\u0018\u00010\u00112\u0006\u0010*\u001a\u00020;2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e¢\u0006\u0004\b<\u0010=J\u001d\u0010?\u001a\u00020\u00172\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010>\u001a\u00020%¢\u0006\u0004\b?\u00104R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010@R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010AR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010BR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010CR\u0014\u0010E\u001a\u00020D8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010F¨\u0006H"}, d2 = {"Lcom/disney/wdpro/dine/util/DineCrashHelper;", "", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "remoteConfiguration", "Lcom/disney/wdpro/commons/utils/a;", "appVersionUtils", "Lcom/disney/wdpro/commons/x;", DineCrashHelper.DINE_RESERVATION_TIME, "Landroid/content/Context;", "context", "<init>", "(Lcom/disney/wdpro/analytics/o;Lcom/disney/wdpro/commons/config/RemoteConfiguration;Lcom/disney/wdpro/commons/utils/a;Lcom/disney/wdpro/commons/x;Landroid/content/Context;)V", "", "methodName", "className", "", "addGenericThrowable", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Throwable;", "throwable", CheckoutConstants.ANALYTICS_COMMERCE_EVENT_NAME_KEY, DineCrashHelper.DINE_ERROR_TYPE, "", "recordGenericErrorEvent", "(Ljava/lang/Throwable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "attributes", "recordCustomEvent", "(Ljava/lang/String;Ljava/util/Map;)V", DineCrashHelper.DINE_ERROR_DESCRIPTION, "Lcom/disney/wdpro/service/model/dining/DiningItem;", "diningItem", "recordDineCancelReservationErrorEvent", "(Ljava/lang/Throwable;Ljava/lang/String;Lcom/disney/wdpro/service/model/dining/DiningItem;Ljava/lang/String;Ljava/lang/String;)V", "Lcom/disney/wdpro/service/model/PaymentSession;", "paymentSession", "", "isCardProcessError", "Lcom/disney/wdpro/payments/models/ProcessedCards;", "processedCards", "Lcom/disney/wdpro/dine/mvvm/common/flow/confirm/DineConfirmModel;", "model", "recordDinePaymentErrorEvent", "(Ljava/lang/String;Lcom/disney/wdpro/service/model/PaymentSession;ZLcom/disney/wdpro/payments/models/ProcessedCards;Lcom/disney/wdpro/dine/mvvm/common/flow/confirm/DineConfirmModel;)V", "recordSubmitOrderSpecialRequestErrorEvent", "(Ljava/lang/Throwable;Ljava/lang/String;Ljava/lang/String;)V", "isDineSubmitModifyOrder", "recordSubmitOrderAddParticipantsErrorEvent", "(Ljava/lang/Throwable;ZLjava/lang/String;Ljava/lang/String;)V", "recordSubmitOrderAddPaymentErrorEvent", "recordSubmitOrderSuccessEvent", "(Lcom/disney/wdpro/service/model/dining/DiningItem;Z)V", "recordSubmitOrderErrorEvent", "recordModifyReservationDetailsErrorEvent", "recordFetchReservationErrorEvent", "recordDineSearchErrorEvent", "recordDineSearchAvailabilityErrorEvent", "(Ljava/lang/Throwable;Lcom/disney/wdpro/service/model/dining/DiningItem;Ljava/lang/String;Ljava/lang/String;)V", "Lcom/disney/wdpro/dine/service/manager/order/CreateDineOrderModel;", "recordDineSearchBookingOrderErrorEvent", "(Ljava/lang/Throwable;Lcom/disney/wdpro/dine/service/manager/order/CreateDineOrderModel;Ljava/lang/String;Ljava/lang/String;)V", "isSupportedType", "recordReservationDetailEvent", "Lcom/disney/wdpro/analytics/o;", "Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "Lcom/disney/wdpro/commons/utils/a;", "Lcom/disney/wdpro/commons/x;", "Lcom/disney/wdpro/commons/settings/f;", "secretConfig", "Lcom/disney/wdpro/commons/settings/f;", "Companion", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDineCrashHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DineCrashHelper.kt\ncom/disney/wdpro/dine/util/DineCrashHelper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,284:1\n1#2:285\n*E\n"})
public final class DineCrashHelper {

    @NotNull
    public static final String DINE_APP_CLIENT_ID = "clientId";

    @NotNull
    public static final String DINE_APP_EVENT_NAME = "DinePaymentEvent";

    @NotNull
    public static final String DINE_APP_HMAC_HASH = "hmacHash";

    @NotNull
    public static final String DINE_APP_SESSION_TOKEN = "sessionToken";

    @NotNull
    public static final String DINE_CANCEL_RESERVATION_ERROR_TYPE = "CancelReservation";

    @NotNull
    public static final String DINE_CANCEL_RESERVATION_NAME = "DineCancelReservation";

    @NotNull
    public static final String DINE_CARD_DECLINED_ERROR = "DineCardDeclinedError";

    @NotNull
    public static final String DINE_CARD_PROCESS_ERROR = "DineCardProcessError";

    @NotNull
    public static final String DINE_ERROR_CONFIRMATION_NUMBER = "confirmationNumber";

    @NotNull
    public static final String DINE_ERROR_DESCRIPTION = "errorDescription";

    @NotNull
    public static final String DINE_ERROR_ENVIRONMENT = "environment";

    @NotNull
    public static final String DINE_ERROR_LINK = "link";

    @NotNull
    public static final String DINE_ERROR_RESERVATION_DATE = "reservationDate";

    @NotNull
    public static final String DINE_ERROR_TYPE = "errorType";

    @NotNull
    public static final String DINE_ERROR_UNTIL_DATE = "untilDate";

    @NotNull
    public static final String DINE_EVENT_TYPE = "Mobile_DineReservations";

    @NotNull
    public static final String DINE_FETCH_RESERVATION_ERROR = "FetchResortReservations";

    @NotNull
    public static final String DINE_MODIFICATION_DETAILS_ERROR = "ModifyReservationDetails";

    @NotNull
    public static final String DINE_MODS_RESERVATION_NAME = "DineModify";

    @NotNull
    public static final String DINE_PAYMENT_SHEET_ERROR = "DinePaymentSheetError";

    @NotNull
    public static final String DINE_RESERVATION_CONFIRMATION = "confirmationNumber";

    @NotNull
    public static final String DINE_RESERVATION_DATE = "date";

    @NotNull
    public static final String DINE_RESERVATION_DETAIL = "DETAIL";

    @NotNull
    public static final String DINE_RESERVATION_FACILITY = "facilityId";

    @NotNull
    public static final String DINE_RESERVATION_ITINERARY = "itineraryId";

    @NotNull
    public static final String DINE_RESERVATION_MEAL = "mealPeriod";

    @NotNull
    public static final String DINE_RESERVATION_NAME = "ReservationDetailType";

    @NotNull
    public static final String DINE_RESERVATION_PARTY = "partySize";

    @NotNull
    public static final String DINE_RESERVATION_RESTAURANT = "reservationName";

    @NotNull
    public static final String DINE_RESERVATION_TIME = "time";

    @NotNull
    public static final String DINE_RESERVATION_TYPE = "type";

    @NotNull
    public static final String DINE_RESERVATION_UNSUPPORTED = "UNSUPPORTED";

    @NotNull
    public static final String DINE_SEARCH_AVAILABILITY_ERROR = "SearchAvailability";

    @NotNull
    public static final String DINE_SEARCH_BOOKING_ERROR = "CreateBookingOrder";

    @NotNull
    public static final String DINE_SEARCH_CONFLICT_RESERVATION = "conflictReservationId";

    @NotNull
    public static final String DINE_SEARCH_DATE = "searchDate";

    @NotNull
    public static final String DINE_SEARCH_FACILITY = "facilityId";

    @NotNull
    public static final String DINE_SEARCH_MEAL = "mealPeriod";

    @NotNull
    public static final String DINE_SEARCH_NAME = "DineSearch";

    @NotNull
    public static final String DINE_SEARCH_PARTY = "partySize";

    @NotNull
    public static final String DINE_SEARCH_RESERVATIONS_ERROR = "FetchResortReservations";

    @NotNull
    public static final String DINE_SEARCH_SELECTED_AVAILABLE_TIME = "selectedAvailableTime";

    @NotNull
    public static final String DINE_SEARCH_SELECTED_DATE = "selectedDate";

    @NotNull
    public static final String DINE_SEARCH_SELECTED_OFFER = "selectedOffer";

    @NotNull
    public static final String DINE_SEARCH_SELECTED_PRODUCT_NAME = "selectedProductName";

    @NotNull
    public static final String DINE_SEARCH_TIME = "searchTime";

    @NotNull
    public static final String DINE_SUBMIT_ADD_PARTICIPANTS_ERROR = "SubmitOrderAddParticipants";

    @NotNull
    public static final String DINE_SUBMIT_ADD_PAYMENT_ERROR = "SubmitOrderAddPayment";

    @NotNull
    public static final String DINE_SUBMIT_ERROR = "SubmitOrder";

    @NotNull
    public static final String DINE_SUBMIT_MODIFY_ORDER_NAME = "DineSubmitModifyOrder";

    @NotNull
    public static final String DINE_SUBMIT_MODIFY_ORDER_SUCCESS = "DineSubmitModifyOrderSuccess";

    @NotNull
    public static final String DINE_SUBMIT_ORDER_NAME = "DineSubmitBookOrder";

    @NotNull
    public static final String DINE_SUBMIT_ORDER_SUCCESS = "DineSubmitBookOrderSuccess";

    @NotNull
    public static final String DINE_SUBMIT_SPECIAL_ERROR = "SubmitOrderSpecialRequest";

    @NotNull
    private final com.disney.wdpro.commons.utils.a appVersionUtils;

    @NotNull
    private final o crashHelper;

    @NotNull
    private final RemoteConfiguration remoteConfiguration;

    @NotNull
    private final com.disney.wdpro.commons.settings.f secretConfig;

    @NotNull
    private final x time;

    @Inject
    public DineCrashHelper(@NotNull o oVar, @NotNull RemoteConfiguration remoteConfiguration, @NotNull com.disney.wdpro.commons.utils.a aVar, @NotNull x xVar, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(remoteConfiguration, "remoteConfiguration");
        Intrinsics.checkNotNullParameter(aVar, "appVersionUtils");
        Intrinsics.checkNotNullParameter(xVar, DINE_RESERVATION_TIME);
        Intrinsics.checkNotNullParameter(context, "context");
        this.crashHelper = oVar;
        this.remoteConfiguration = remoteConfiguration;
        this.appVersionUtils = aVar;
        this.time = xVar;
        this.secretConfig = new com.disney.wdpro.commons.settings.f(context, (String) null, 2, (DefaultConstructorMarker) null).fetch();
    }

    private final Throwable addGenericThrowable(String methodName, String className) {
        return new Throwable("There was an Error in " + methodName + " inside " + className);
    }

    private final void recordCustomEvent(String eventName, Map<String, Object> attributes) {
        if (this.appVersionUtils.b(RemoteConfigurationKt.getAsString(this.remoteConfiguration, "minAppVersionMobileOrderLogEventsEnabled"), false)) {
            attributes.put("environment", this.secretConfig.getSelectedEnvironment());
            this.crashHelper.recordCustomEvent(DINE_EVENT_TYPE, eventName, attributes);
        }
    }

    private final void recordGenericErrorEvent(Throwable throwable, String eventName, String errorType, String methodName, String className) {
        HashMap mapT = t1.t();
        mapT.put(DINE_ERROR_TYPE, errorType);
        if (throwable == null) {
            throwable = addGenericThrowable(methodName, className);
        }
        mapT.put(DINE_ERROR_DESCRIPTION, c0.e(throwable));
        Intrinsics.checkNotNull(mapT);
        recordCustomEvent(eventName, mapT);
    }

    public final void recordDineCancelReservationErrorEvent(@Nullable Throwable throwable, @Nullable String errorDescription, @NotNull DiningItem diningItem, @NotNull String methodName, @NotNull String className) {
        String href;
        String dateForDiningReservationTime;
        String dateForDiningReservationTime2;
        Date until;
        Intrinsics.checkNotNullParameter(diningItem, "diningItem");
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        Intrinsics.checkNotNullParameter(className, "className");
        HashMap map = new HashMap();
        String confirmationNumber = diningItem.getConfirmationNumber();
        String str = "";
        if (confirmationNumber == null) {
            confirmationNumber = "";
        }
        map.put("confirmationNumber", confirmationNumber);
        Link link = (Link) diningItem.getLinkModels().get(TicketSalesAnalyticsConstants.CANCEL);
        if (link == null || (href = link.getHref()) == null) {
            href = "";
        }
        map.put(DINE_ERROR_LINK, href);
        Link link2 = (Link) diningItem.getLinkModels().get(TicketSalesAnalyticsConstants.CANCEL);
        if (link2 == null || (until = link2.getUntil()) == null || (dateForDiningReservationTime = TimeExtensionsUtil.formatDateForDiningReservationTime(this.time, until)) == null) {
            dateForDiningReservationTime = "";
        }
        map.put(DINE_ERROR_UNTIL_DATE, dateForDiningReservationTime);
        Date startDateTime = diningItem.getStartDateTime();
        if (startDateTime != null && (dateForDiningReservationTime2 = TimeExtensionsUtil.formatDateForDiningReservationTime(this.time, startDateTime)) != null) {
            str = dateForDiningReservationTime2;
        }
        map.put(DINE_ERROR_RESERVATION_DATE, str);
        map.put(DINE_ERROR_TYPE, DINE_CANCEL_RESERVATION_ERROR_TYPE);
        if (errorDescription == null) {
            if (throwable == null) {
                throwable = addGenericThrowable(methodName, className);
            }
            errorDescription = c0.e(throwable);
        }
        map.put(DINE_ERROR_DESCRIPTION, errorDescription);
        recordCustomEvent(DINE_CANCEL_RESERVATION_NAME, map);
    }

    public final void recordDinePaymentErrorEvent(@Nullable String errorDescription, @Nullable PaymentSession paymentSession, boolean isCardProcessError, @Nullable ProcessedCards processedCards, @NotNull DineConfirmModel model) {
        String str;
        String dateForDiningReservationTime;
        String name;
        String url;
        p offers;
        List list;
        ExplorerDiningOffer explorerDiningOffer;
        Map failed;
        Map declined;
        String tokenValue;
        Intrinsics.checkNotNullParameter(model, "model");
        HashMap map = new HashMap();
        if (paymentSession != null) {
            PaymentSession.SessionToken sessionToken = paymentSession.getSessionToken();
            if (sessionToken == null || (tokenValue = sessionToken.getTokenValue()) == null) {
                tokenValue = "";
            }
            map.put(DINE_APP_SESSION_TOKEN, tokenValue);
            String appClientId = paymentSession.getAppClientId();
            if (appClientId == null) {
                appClientId = "";
            }
            map.put(DINE_APP_CLIENT_ID, appClientId);
            String hmacHash = paymentSession.getHmacHash();
            if (hmacHash == null) {
                hmacHash = "";
            }
            map.put(DINE_APP_HMAC_HASH, hmacHash);
        }
        if (isCardProcessError) {
            str = ((processedCards == null || (declined = processedCards.getDeclined()) == null || !(declined.isEmpty() ^ true)) && (processedCards == null || (failed = processedCards.getFailed()) == null || !(failed.isEmpty() ^ true))) ? DINE_CARD_PROCESS_ERROR : DINE_CARD_DECLINED_ERROR;
        } else {
            str = DINE_PAYMENT_SHEET_ERROR;
        }
        map.put(DINE_ERROR_TYPE, str);
        map.put("partySize", String.valueOf(model.getPartySize()));
        Calendar selectedCalendar = model.getSelectedCalendar();
        if (selectedCalendar != null) {
            x xVar = this.time;
            Date time = selectedCalendar.getTime();
            Intrinsics.checkNotNullExpressionValue(time, "getTime(...)");
            dateForDiningReservationTime = TimeExtensionsUtil.formatDateForDiningReservationTime(xVar, time);
        } else {
            dateForDiningReservationTime = null;
        }
        map.put(DINE_SEARCH_SELECTED_DATE, dateForDiningReservationTime);
        ExplorerDiningProduct selectedProduct = model.getSelectedProduct();
        if (selectedProduct == null || (name = selectedProduct.getName()) == null) {
            name = "";
        }
        map.put(DINE_SEARCH_SELECTED_PRODUCT_NAME, name);
        ExplorerDiningProduct selectedProduct2 = model.getSelectedProduct();
        if (selectedProduct2 == null || (offers = selectedProduct2.getOffers()) == null || (list = (List) offers.h()) == null || (explorerDiningOffer = (ExplorerDiningOffer) CollectionsKt.firstOrNull(list)) == null || (url = explorerDiningOffer.getUrl()) == null) {
            url = "";
        }
        map.put(DINE_SEARCH_SELECTED_OFFER, url);
        if (errorDescription == null) {
            errorDescription = "";
        }
        map.put(DINE_ERROR_DESCRIPTION, errorDescription);
        recordCustomEvent(DINE_APP_EVENT_NAME, map);
    }

    public final void recordDineSearchAvailabilityErrorEvent(@Nullable Throwable throwable, @Nullable DiningItem diningItem, @NotNull String methodName, @NotNull String className) {
        String facilityId;
        String strValueOf;
        String mealPeriod;
        PartyMix partyMix;
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        Intrinsics.checkNotNullParameter(className, "className");
        HashMap map = new HashMap();
        Date dateV = x.v();
        String str = "";
        if (diningItem == null || (facilityId = diningItem.getFacilityId()) == null) {
            facilityId = "";
        }
        map.put("facilityId", facilityId);
        if (diningItem == null || (partyMix = diningItem.getPartyMix()) == null || (strValueOf = String.valueOf(partyMix.getNumberOfGuests())) == null) {
            strValueOf = "";
        }
        map.put("partySize", strValueOf);
        x xVar = this.time;
        Intrinsics.checkNotNull(dateV);
        map.put(DINE_SEARCH_TIME, TimeExtensionsUtil.formatServiceDateWithSlashCalendar(xVar, dateV));
        String str2 = this.time.C().format(dateV);
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        map.put(DINE_SEARCH_TIME, new Regex("\\s+").replace(str2, ""));
        if (diningItem != null && (mealPeriod = diningItem.getMealPeriod()) != null) {
            str = mealPeriod;
        }
        map.put("mealPeriod", str);
        map.put(DINE_ERROR_TYPE, DINE_SEARCH_AVAILABILITY_ERROR);
        if (throwable == null) {
            throwable = addGenericThrowable(methodName, className);
        }
        map.put(DINE_ERROR_DESCRIPTION, c0.e(throwable));
        recordCustomEvent(DINE_SEARCH_NAME, map);
    }

    public final void recordDineSearchBookingOrderErrorEvent(@Nullable Throwable throwable, @NotNull CreateDineOrderModel model, @NotNull String methodName, @NotNull String className) {
        String dateForDiningReservationTime;
        String name;
        ExplorerDiningProduct product;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        Intrinsics.checkNotNullParameter(className, "className");
        HashMap map = new HashMap();
        map.put("partySize", String.valueOf(model.getPartySize()));
        Calendar selectedDateTime = model.getSelectedDateTime();
        if (selectedDateTime != null) {
            x xVar = this.time;
            Date time = selectedDateTime.getTime();
            Intrinsics.checkNotNullExpressionValue(time, "getTime(...)");
            dateForDiningReservationTime = TimeExtensionsUtil.formatDateForDiningReservationTime(xVar, time);
        } else {
            dateForDiningReservationTime = null;
        }
        map.put(DINE_SEARCH_SELECTED_DATE, dateForDiningReservationTime);
        SearchResultTimeModel resultTimeModel = model.getResultTimeModel();
        map.put(DINE_SEARCH_SELECTED_AVAILABLE_TIME, resultTimeModel != null ? resultTimeModel.getFormattedTime() : null);
        SearchResultTimeModel resultTimeModel2 = model.getResultTimeModel();
        map.put(DINE_SEARCH_SELECTED_OFFER, resultTimeModel2 != null ? resultTimeModel2.getOfferLink() : null);
        SearchResultTimeModel resultTimeModel3 = model.getResultTimeModel();
        if (resultTimeModel3 == null || (product = resultTimeModel3.getProduct()) == null || (name = product.getName()) == null) {
            name = "";
        }
        map.put(DINE_SEARCH_SELECTED_PRODUCT_NAME, name);
        String conflictingReservationNumber = model.getConflictingReservationNumber();
        map.put(DINE_SEARCH_CONFLICT_RESERVATION, conflictingReservationNumber != null ? conflictingReservationNumber : "");
        map.put(DINE_ERROR_TYPE, DINE_SEARCH_BOOKING_ERROR);
        if (throwable == null) {
            throwable = addGenericThrowable(methodName, className);
        }
        map.put(DINE_ERROR_DESCRIPTION, c0.e(throwable));
        recordCustomEvent(DINE_SEARCH_NAME, map);
    }

    public final void recordDineSearchErrorEvent(@Nullable Throwable throwable, @NotNull String methodName, @NotNull String className) {
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        Intrinsics.checkNotNullParameter(className, "className");
        recordGenericErrorEvent(throwable, DINE_SEARCH_NAME, "FetchResortReservations", methodName, className);
    }

    public final void recordFetchReservationErrorEvent(@Nullable Throwable throwable, @NotNull String methodName, @NotNull String className) {
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        Intrinsics.checkNotNullParameter(className, "className");
        recordGenericErrorEvent(throwable, DINE_MODS_RESERVATION_NAME, "FetchResortReservations", methodName, className);
    }

    public final void recordModifyReservationDetailsErrorEvent(@Nullable Throwable throwable, @Nullable String errorDescription, @NotNull DiningItem diningItem, @NotNull String methodName, @NotNull String className) {
        String dateForDiningReservationTime;
        Intrinsics.checkNotNullParameter(diningItem, "diningItem");
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        Intrinsics.checkNotNullParameter(className, "className");
        HashMap map = new HashMap();
        String confirmationNumber = diningItem.getConfirmationNumber();
        String str = "";
        if (confirmationNumber == null) {
            confirmationNumber = "";
        }
        map.put("confirmationNumber", confirmationNumber);
        Date startDateTime = diningItem.getStartDateTime();
        if (startDateTime != null && (dateForDiningReservationTime = TimeExtensionsUtil.formatDateForDiningReservationTime(this.time, startDateTime)) != null) {
            str = dateForDiningReservationTime;
        }
        map.put(DINE_ERROR_RESERVATION_DATE, str);
        map.put(DINE_ERROR_TYPE, DINE_MODIFICATION_DETAILS_ERROR);
        if (errorDescription == null) {
            if (throwable == null) {
                throwable = addGenericThrowable(methodName, className);
            }
            errorDescription = c0.e(throwable);
        }
        map.put(DINE_ERROR_DESCRIPTION, errorDescription);
        recordCustomEvent(DINE_MODS_RESERVATION_NAME, map);
    }

    public final void recordReservationDetailEvent(@NotNull DiningItem diningItem, boolean isSupportedType) {
        Intrinsics.checkNotNullParameter(diningItem, "diningItem");
        HashMap map = new HashMap();
        String confirmationNumber = diningItem.getConfirmationNumber();
        if (confirmationNumber == null) {
            confirmationNumber = "";
        }
        map.put("confirmationNumber", confirmationNumber);
        String id = diningItem.getId();
        if (id == null) {
            id = "";
        }
        map.put("facilityId", id);
        String facilityName = diningItem.getFacilityName();
        map.put(DINE_RESERVATION_RESTAURANT, facilityName != null ? facilityName : "");
        map.put(DINE_RESERVATION_TYPE, isSupportedType ? DINE_RESERVATION_DETAIL : DINE_RESERVATION_UNSUPPORTED);
        recordCustomEvent(DINE_RESERVATION_NAME, map);
    }

    public final void recordSubmitOrderAddParticipantsErrorEvent(@Nullable Throwable throwable, boolean isDineSubmitModifyOrder, @NotNull String methodName, @NotNull String className) {
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        Intrinsics.checkNotNullParameter(className, "className");
        recordGenericErrorEvent(throwable, isDineSubmitModifyOrder ? DINE_SUBMIT_MODIFY_ORDER_NAME : DINE_SUBMIT_ORDER_NAME, DINE_SUBMIT_ADD_PARTICIPANTS_ERROR, methodName, className);
    }

    public final void recordSubmitOrderAddPaymentErrorEvent(@Nullable Throwable throwable, @NotNull String methodName, @NotNull String className) {
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        Intrinsics.checkNotNullParameter(className, "className");
        recordGenericErrorEvent(throwable, DINE_SUBMIT_ORDER_NAME, DINE_SUBMIT_ADD_PAYMENT_ERROR, methodName, className);
    }

    public final void recordSubmitOrderErrorEvent(@Nullable Throwable throwable, boolean isDineSubmitModifyOrder, @NotNull String methodName, @NotNull String className) {
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        Intrinsics.checkNotNullParameter(className, "className");
        recordGenericErrorEvent(throwable, isDineSubmitModifyOrder ? DINE_SUBMIT_MODIFY_ORDER_NAME : DINE_SUBMIT_ORDER_NAME, DINE_SUBMIT_ERROR, methodName, className);
    }

    public final void recordSubmitOrderSpecialRequestErrorEvent(@NotNull Throwable throwable, @NotNull String methodName, @NotNull String className) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        Intrinsics.checkNotNullParameter(className, "className");
        recordGenericErrorEvent(throwable, DINE_SUBMIT_ORDER_NAME, DINE_SUBMIT_SPECIAL_ERROR, methodName, className);
    }

    public final void recordSubmitOrderSuccessEvent(@NotNull DiningItem diningItem, boolean isDineSubmitModifyOrder) {
        String strValueOf;
        Intrinsics.checkNotNullParameter(diningItem, "diningItem");
        HashMap map = new HashMap();
        String confirmationNumber = diningItem.getConfirmationNumber();
        if (confirmationNumber == null) {
            confirmationNumber = "";
        }
        map.put("confirmationNumber", confirmationNumber);
        String id = diningItem.getId();
        if (id == null) {
            id = "";
        }
        map.put(DINE_RESERVATION_ITINERARY, id);
        String facilityName = diningItem.getFacilityName();
        if (facilityName == null) {
            facilityName = "";
        }
        map.put(DINE_RESERVATION_RESTAURANT, facilityName);
        PartyMix partyMix = diningItem.getPartyMix();
        if (partyMix == null || (strValueOf = String.valueOf(partyMix.getNumberOfGuests())) == null) {
            strValueOf = "";
        }
        map.put("partySize", strValueOf);
        x xVar = this.time;
        Date startDateTime = diningItem.getStartDateTime();
        Intrinsics.checkNotNullExpressionValue(startDateTime, "getStartDateTime(...)");
        map.put(DINE_RESERVATION_DATE, TimeExtensionsUtil.formatServiceDateWithSlashCalendar(xVar, startDateTime));
        String str = this.time.C().format(diningItem.getStartDateTime());
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        map.put(DINE_RESERVATION_TIME, new Regex("\\s+").replace(str, ""));
        String mealPeriod = diningItem.getMealPeriod();
        map.put("mealPeriod", mealPeriod != null ? mealPeriod : "");
        recordCustomEvent(isDineSubmitModifyOrder ? DINE_SUBMIT_MODIFY_ORDER_SUCCESS : DINE_SUBMIT_ORDER_SUCCESS, map);
    }
}
