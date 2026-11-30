package com.disney.wdpro.digital_key_core.utils;

import android.content.Context;
import android.util.Log;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.disney.wdpro.digital_key_core.domain.models.ResortReservation;
import com.newrelic.agent.android.NewRelic;
import java.util.HashMap;
import java.util.Locale;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: NewRelicUtils.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J&\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\u0006H\u0002J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0006J.\u0010\r\u001a\u00020\u000b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0006J.\u0010\u0011\u001a\u00020\u000b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u00062\b\u0010\u0013\u001a\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0006J^\u0010\u0014\u001a\u00020\u000b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u00062\b\u0010\u0013\u001a\u0004\u0018\u00010\u00062\n\b\u0001\u0010\u0015\u001a\u0004\u0018\u00010\u00062\b\u0010\u0016\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/digital_key_core/utils/NewRelicUtils;", "", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "getDKErrorMessage", "", "swid", "deviceId", NewRelicUtils.DK_ROOM_NUMBER_KEY, "initNewRelic", "", "apiToken", "logDoorUnlockSuccessful", "resortReservation", "Lcom/disney/wdpro/digital_key_core/domain/models/ResortReservation;", "doorId", "trackDigitalKeyDownloadSuccessEvent", "reservationNumber", "facilityId", "trackError", "error", "code", "mobileKeyErrorMessage", "Companion", "digital-key-core_release"}, k = 1, mv = {1, 8, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class NewRelicUtils {
    public static final String ACTIVATION = "ACTIVATION";
    public static final String CODE_KEY = "errorCode";
    public static final String CUSTOM_EVENT_TYPE = "Mobile_Eservices";
    public static final String DEVICE_ID_KEY = "deviceID";
    public static final String DEVICE_NOT_SUPPORTED = "DEVICE_NOT_SUPPORTED";
    public static final String DEVICE_NOT_SUPPORTED_ERROR = "Device not supported";
    public static final String DIGITAL_KEY_DOWNLOAD_SUCCESS_EVENT = "DigitalKeyDownloadSuccess";
    public static final String DK_DOOR_SUCCESSFUL_EVENT_NAME = "DigitalKeySuccess";
    public static final String DK_ERROR_MESSAGE = "errorMessage";
    public static final String DK_ROOM_NUMBER_KEY = "roomNumber";
    public static final String ERROR_EVENT_KEY = "DigitalKeyError";
    public static final String ERROR_FIELD = "{errorField}";
    public static final String ERROR_TYPE_INVALID_INFO = "{errorField} couldn't be retrieved";
    public static final String FACILITY_ID_KEY = "facilityId";
    public static final String INVALID_RESERVATION = "INVALID_RESERVATION";
    public static final String MISSING_KEYS = "MISSING_KEYS";
    public static final String NULL_STRING = "null";
    public static final String REGISTRATION = "REGISTRATION";
    public static final String RESERVATION_ID_KEY = "reservationId";
    public static final String SWID_KEY = "swid";
    public static final String TYPE_KEY = "errorType";
    public static final String UNLOCK = "UNLOCK";
    private final Context context;

    @Inject
    public NewRelicUtils(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    public final void initNewRelic(String apiToken) {
        Intrinsics.checkNotNullParameter(apiToken, "apiToken");
        Log.d("javaClass", "IS NEW RELIC STARTED: " + NewRelic.isStarted());
        if (NewRelic.isStarted()) {
            return;
        }
        NewRelic.withApplicationToken(apiToken).start(this.context);
    }

    private final String getDKErrorMessage(String swid, String deviceId, String roomNumber) {
        if (swid == null) {
            String upperCase = "swid".toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "this as java.lang.String).toUpperCase(Locale.ROOT)");
            return StringsKt.replace$default(ERROR_TYPE_INVALID_INFO, ERROR_FIELD, upperCase, false, 4, (Object) null);
        }
        if (deviceId == null) {
            String upperCase2 = DEVICE_ID_KEY.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase2, "this as java.lang.String).toUpperCase(Locale.ROOT)");
            return StringsKt.replace$default(ERROR_TYPE_INVALID_INFO, ERROR_FIELD, upperCase2, false, 4, (Object) null);
        }
        if (roomNumber == null) {
            String upperCase3 = DK_ROOM_NUMBER_KEY.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase3, "this as java.lang.String).toUpperCase(Locale.ROOT)");
            return StringsKt.replace$default(ERROR_TYPE_INVALID_INFO, ERROR_FIELD, upperCase3, false, 4, (Object) null);
        }
        return StringsKt.replace$default(ERROR_TYPE_INVALID_INFO, ERROR_FIELD, NULL_STRING, false, 4, (Object) null);
    }

    public static /* synthetic */ void trackError$default(NewRelicUtils newRelicUtils, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i, Object obj) {
        if ((i & 32) != 0) {
            str6 = null;
        }
        if ((i & 64) != 0) {
            str7 = null;
        }
        if ((i & 128) != 0) {
            str8 = null;
        }
        newRelicUtils.trackError(str, str2, str3, str4, str5, str6, str7, str8);
    }

    public final void trackError(String swid, String reservationNumber, String facilityId, String error, String code, String mobileKeyErrorMessage, String doorId, String deviceId) {
        Pair[] pairArr = new Pair[8];
        pairArr[0] = TuplesKt.to("swid", swid == null ? NULL_STRING : swid);
        if (error == null) {
            error = NULL_STRING;
        }
        pairArr[1] = TuplesKt.to("errorType", error);
        if (code == null) {
            code = NULL_STRING;
        }
        pairArr[2] = TuplesKt.to(CODE_KEY, code);
        if (mobileKeyErrorMessage == null) {
            mobileKeyErrorMessage = getDKErrorMessage(swid, deviceId, doorId);
        }
        pairArr[3] = TuplesKt.to("errorMessage", mobileKeyErrorMessage);
        if (reservationNumber == null) {
            reservationNumber = NULL_STRING;
        }
        pairArr[4] = TuplesKt.to("reservationId", reservationNumber);
        if (facilityId == null) {
            facilityId = NULL_STRING;
        }
        pairArr[5] = TuplesKt.to("facilityId", facilityId);
        if (doorId == null) {
            doorId = NULL_STRING;
        }
        pairArr[6] = TuplesKt.to(DK_ROOM_NUMBER_KEY, doorId);
        if (deviceId == null) {
            deviceId = NULL_STRING;
        }
        pairArr[7] = TuplesKt.to(DEVICE_ID_KEY, deviceId);
        HashMap mapHashMapOf = MapsKt.hashMapOf(pairArr);
        Log.d("javaClass", mapHashMapOf.toString());
        Log.d("javaClass", "DK ERROR SENT SUCCESS: " + NewRelic.recordCustomEvent(CUSTOM_EVENT_TYPE, ERROR_EVENT_KEY, mapHashMapOf));
    }

    public final void logDoorUnlockSuccessful(String swid, ResortReservation resortReservation, String doorId, String deviceId) {
        Pair[] pairArr = new Pair[5];
        if (swid == null) {
            swid = NULL_STRING;
        }
        pairArr[0] = TuplesKt.to("swid", swid);
        pairArr[1] = TuplesKt.to("facilityId", resortReservation != null ? resortReservation.getFacilityId() : NULL_STRING);
        pairArr[2] = TuplesKt.to("reservationId", resortReservation != null ? resortReservation.getReservationNumber() : NULL_STRING);
        if (doorId == null) {
            doorId = NULL_STRING;
        }
        pairArr[3] = TuplesKt.to(DK_ROOM_NUMBER_KEY, doorId);
        if (deviceId == null) {
            deviceId = NULL_STRING;
        }
        pairArr[4] = TuplesKt.to(DEVICE_ID_KEY, deviceId);
        HashMap mapHashMapOf = MapsKt.hashMapOf(pairArr);
        Log.d("javaClass", mapHashMapOf.toString());
        Log.d("javaClass", "DOOR UNLOCK EVENT SENT SUCCESS: " + NewRelic.recordCustomEvent(CUSTOM_EVENT_TYPE, DK_DOOR_SUCCESSFUL_EVENT_NAME, mapHashMapOf));
    }

    public final void trackDigitalKeyDownloadSuccessEvent(String swid, String reservationNumber, String facilityId, String deviceId) {
        Pair[] pairArr = new Pair[4];
        if (swid == null) {
            swid = NULL_STRING;
        }
        pairArr[0] = TuplesKt.to("swid", swid);
        if (reservationNumber == null) {
            reservationNumber = NULL_STRING;
        }
        pairArr[1] = TuplesKt.to("reservationId", reservationNumber);
        if (facilityId == null) {
            facilityId = NULL_STRING;
        }
        pairArr[2] = TuplesKt.to("facilityId", facilityId);
        if (deviceId == null) {
            deviceId = NULL_STRING;
        }
        pairArr[3] = TuplesKt.to(DEVICE_ID_KEY, deviceId);
        HashMap mapHashMapOf = MapsKt.hashMapOf(pairArr);
        Log.d("javaClass", mapHashMapOf.toString());
        Log.d("javaClass", "DOWNLOAD KEY EVENT SENT SUCCESS: " + NewRelic.recordCustomEvent(CUSTOM_EVENT_TYPE, DIGITAL_KEY_DOWNLOAD_SUCCESS_EVENT, mapHashMapOf));
    }
}
