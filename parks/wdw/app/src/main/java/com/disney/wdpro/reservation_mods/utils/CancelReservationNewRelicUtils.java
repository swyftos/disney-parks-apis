package com.disney.wdpro.reservation_mods.utils;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\n\b\u0007\u0018\u0000 \"2\u00020\u0001:\u0001\"B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007Ja\u0010\u0015\u001a\u00020\u00142\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\n\u001a\u0004\u0018\u00010\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u000b¢\u0006\u0004\b\u0015\u0010\u0016JQ\u0010\u001e\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\b2\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010 R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010!¨\u0006#"}, d2 = {"Lcom/disney/wdpro/reservation_mods/utils/CancelReservationNewRelicUtils;", "", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "<init>", "(Lcom/disney/wdpro/analytics/o;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;)V", "", "swid", "reservationNumber", "", "isDisneyOwned", CancelReservationNewRelicUtils.IS_PRIMARY_GUEST, "isLoggedInUserAdult", "isCurrentGuestPartOfTheReservation", CancelReservationNewRelicUtils.IS_CANCELLABLE, CancelReservationNewRelicUtils.IS_ANY_ACCOMMODATION_NOT_BOOKED, "isAnyReservationRoomOnly", "isExpiredReservation", "", "trackCancelReservationEvent", "(Ljava/lang/String;Ljava/lang/String;ZZZZZZZZ)V", "methodCalled", "errorTypeValue", "", CancelReservationNewRelicUtils.ERROR_CODE, CancelReservationNewRelicUtils.ERROR_MESSAGE, CancelReservationNewRelicUtils.RESERVATION_NUMBER, CancelReservationNewRelicUtils.URL, "trackPageViewErrorEvent", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lcom/disney/wdpro/analytics/o;", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "Companion", "reservation-mods_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CancelReservationNewRelicUtils {

    @NotNull
    private static final String CUSTOM_EVENT_TYPE = "Mobile_Eservices";

    @NotNull
    private static final String DISNEY_OWNED = "disneyOwned";

    @NotNull
    private static final String ERROR_CODE = "errorCode";

    @NotNull
    private static final String ERROR_MESSAGE = "errorMessage";

    @NotNull
    private static final String ERROR_TYPE = "errorType";

    @NotNull
    private static final String IS_ANY_ACCOMMODATION_NOT_BOOKED = "isAnyAccommodationNotBooked";

    @NotNull
    private static final String IS_CANCELLABLE = "isCancellable";

    @NotNull
    private static final String IS_GUEST = "isGuest";

    @NotNull
    private static final String IS_PRIMARY_GUEST = "isPrimaryGuest";

    @NotNull
    private static final String METHOD_CALL = "methodName";

    @NotNull
    private static final String NOT_PAST_RESERVATION = "notPastReservation";

    @NotNull
    private static final String PAGE_VIEW_DATA_EVENT = "WebViewDataError";

    @NotNull
    private static final String RESERVATION_NUMBER = "reservationId";

    @NotNull
    private static final String RESORT_CANCEL_RESERVATION_EVENT = "CancelReservation";

    @NotNull
    private static final String ROOM_ONLY = "roomOnly";

    @NotNull
    private static final String URL = "url";

    @NotNull
    private static final String USER_ADULT = "userAdult";

    @NotNull
    private static final String USER_SWID = "swid";

    @NotNull
    private final AuthenticationManager authenticationManager;

    @NotNull
    private final o crashHelper;

    @Inject
    public CancelReservationNewRelicUtils(@NotNull o oVar, @NotNull AuthenticationManager authenticationManager) {
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        this.crashHelper = oVar;
        this.authenticationManager = authenticationManager;
    }

    public static /* synthetic */ void trackPageViewErrorEvent$default(CancelReservationNewRelicUtils cancelReservationNewRelicUtils, String str, String str2, Integer num, String str3, String str4, String str5, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = "";
        }
        if ((i & 4) != 0) {
            num = 0;
        }
        if ((i & 8) != 0) {
            str3 = "";
        }
        if ((i & 16) != 0) {
            str4 = "";
        }
        if ((i & 32) != 0) {
            str5 = "";
        }
        cancelReservationNewRelicUtils.trackPageViewErrorEvent(str, str2, num, str3, str4, str5);
    }

    public final void trackCancelReservationEvent(@Nullable String swid, @Nullable String reservationNumber, boolean isDisneyOwned, boolean isPrimaryGuest, boolean isLoggedInUserAdult, boolean isCurrentGuestPartOfTheReservation, boolean isCancellable, boolean isAnyAccommodationNotBooked, boolean isAnyReservationRoomOnly, boolean isExpiredReservation) {
        this.crashHelper.recordCustomEvent(CUSTOM_EVENT_TYPE, RESORT_CANCEL_RESERVATION_EVENT, MapsKt.hashMapOf(new Pair[]{TuplesKt.to("swid", swid), TuplesKt.to(RESERVATION_NUMBER, reservationNumber), TuplesKt.to(DISNEY_OWNED, Boolean.valueOf(isDisneyOwned)), TuplesKt.to(USER_ADULT, Boolean.valueOf(isLoggedInUserAdult)), TuplesKt.to(IS_GUEST, Boolean.valueOf(isCurrentGuestPartOfTheReservation)), TuplesKt.to(IS_CANCELLABLE, Boolean.valueOf(isCancellable)), TuplesKt.to(IS_ANY_ACCOMMODATION_NOT_BOOKED, Boolean.valueOf(isAnyAccommodationNotBooked)), TuplesKt.to(ROOM_ONLY, Boolean.valueOf(isAnyReservationRoomOnly)), TuplesKt.to(NOT_PAST_RESERVATION, Boolean.valueOf(isExpiredReservation)), TuplesKt.to(IS_PRIMARY_GUEST, Boolean.valueOf(isPrimaryGuest))}));
    }

    public final void trackPageViewErrorEvent(@NotNull String methodCalled, @Nullable String errorTypeValue, @Nullable Integer errorCode, @Nullable String errorMessage, @Nullable String reservationId, @Nullable String url) {
        Intrinsics.checkNotNullParameter(methodCalled, "methodCalled");
        this.crashHelper.recordCustomEvent(CUSTOM_EVENT_TYPE, PAGE_VIEW_DATA_EVENT, MapsKt.hashMapOf(new Pair[]{TuplesKt.to("swid", this.authenticationManager.getUserSwid()), TuplesKt.to(METHOD_CALL, methodCalled), TuplesKt.to(ERROR_TYPE, errorTypeValue), TuplesKt.to(ERROR_CODE, errorCode), TuplesKt.to(ERROR_MESSAGE, errorMessage), TuplesKt.to(RESERVATION_NUMBER, reservationId), TuplesKt.to(URL, url)}));
    }
}
