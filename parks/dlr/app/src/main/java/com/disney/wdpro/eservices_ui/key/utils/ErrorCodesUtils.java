package com.disney.wdpro.eservices_ui.key.utils;

import com.assaabloy.mobilekeys.api.MobileKeysApiErrorCode;
import com.assaabloy.mobilekeys.api.ble.OpeningStatus;
import com.disney.wdpro.eservices_ui.key.R;
import com.disney.wdpro.eservices_ui.key.mobilekeys.ReaderPayloadHelper;
import com.disney.wdpro.httpclient.j0;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u001b\u0018\u0000 52\u00020\u0001:\u00015B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\f\u001a\u00020\rH\u0002J\b\u0010\u000e\u001a\u00020\rH\u0002J\u0010\u0010\u000f\u001a\u00020\t2\b\u0010\u0010\u001a\u0004\u0018\u00010\bJ\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\bJ\u001c\u0010\u0013\u001a\u00020\t2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0017J\u0010\u0010\u0018\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0019\u001a\u00020\u000bJ\u0010\u0010\u0018\u001a\u00020\t2\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bJ\u0010\u0010\u001c\u001a\u00020\u00122\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u001d\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010 \u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b!\u0010\u001fR\u0011\u0010\"\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b#\u0010\u001fR\u0013\u0010$\u001a\u0004\u0018\u00010\u00178F¢\u0006\u0006\u001a\u0004\b%\u0010&R\u0013\u0010'\u001a\u0004\u0018\u00010\t8F¢\u0006\u0006\u001a\u0004\b(\u0010\u001fR\u0011\u0010)\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b*\u0010\u001fR\u0011\u0010+\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b,\u0010\u001fR\u0011\u0010-\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b.\u0010\u001fR\u0011\u0010/\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b0\u0010\u001fR\u0011\u00101\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b2\u0010\u001fR\u0011\u00103\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b4\u0010\u001f¨\u00066"}, d2 = {"Lcom/disney/wdpro/eservices_ui/key/utils/ErrorCodesUtils;", "", "readerPayloadHelper", "Lcom/disney/wdpro/eservices_ui/key/mobilekeys/ReaderPayloadHelper;", "<init>", "(Lcom/disney/wdpro/eservices_ui/key/mobilekeys/ReaderPayloadHelper;)V", "errorCodes", "", "Lcom/assaabloy/mobilekeys/api/MobileKeysApiErrorCode;", "Lcom/disney/wdpro/eservices_ui/key/utils/Error;", "openingStatusErrorCodes", "Lcom/assaabloy/mobilekeys/api/ble/OpeningStatus;", "loadRegistrationAndActivationErrors", "", "loadUnlockErrors", "getAssaAbloyError", "errorCode", "isRetryable", "", "getErrorCode", "exception", "", "logMessagingError", "", "getUnlockErrorCode", "openingStatus", "payload", "", "isUnlockSuccessful", "nonDTRError", "getNonDTRError", "()Lcom/disney/wdpro/eservices_ui/key/utils/Error;", "localKeysAbsenceError", "getLocalKeysAbsenceError", "invalidReservationError", "getInvalidReservationError", "endpointSetupErrorCode", "getEndpointSetupErrorCode", "()Ljava/lang/String;", "endpointSetupError", "getEndpointSetupError", "unavailableCode", "getUnavailableCode", "deviceDeactivatedErrorCode", "getDeviceDeactivatedErrorCode", "invalidReservationErrorCode", "getInvalidReservationErrorCode", "nonDTRErrorCode", "getNonDTRErrorCode", "reservationNotFoundError", "getReservationNotFoundError", "activationEmptyResponse", "getActivationEmptyResponse", "Companion", "resort-key_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ErrorCodesUtils {

    @NotNull
    private static final String ERROR_CODE_C_0 = "C0";

    @NotNull
    private static final String ERROR_CODE_C_1 = "C1";

    @NotNull
    private static final String ERROR_CODE_C_2 = "C2";

    @NotNull
    private static final String ERROR_CODE_C_3 = "C3";

    @NotNull
    private static final String ERROR_CODE_C_4 = "C4";

    @NotNull
    private static final String ERROR_CODE_C_5 = "C5";

    @NotNull
    private static final String ERROR_CODE_G = "G";

    @NotNull
    private static final String ERROR_CODE_G_0 = "G0";

    @NotNull
    private static final String ERROR_CODE_G_1 = "G1";

    @NotNull
    public static final String ERROR_LOG_C_0_CANT_LOAD_USER = "Can not Load Current User";

    @NotNull
    public static final String ERROR_LOG_C_0_ENDPOINT_SETUP = "Error in Setup Endpoint process.";

    @NotNull
    public static final String ERROR_LOG_C_0_GENERAL = "General Error";

    @NotNull
    public static final String ERROR_LOG_C_0_NOT_IN_TRAVEL_PARTY = "No Guest in Travel Party";

    @NotNull
    public static final String ERROR_LOG_C_0_NO_DATA = "Device Identifier, SWID, username or invitationCode couldn't be retrieved.";

    @NotNull
    public static final String ERROR_LOG_C_0_NO_INTERNET = "No Internet Connection";

    @Nullable
    private Map<MobileKeysApiErrorCode, Error> errorCodes;

    @Nullable
    private Map<OpeningStatus, Error> openingStatusErrorCodes;

    @NotNull
    private final ReaderPayloadHelper readerPayloadHelper;

    @Inject
    public ErrorCodesUtils(@NotNull ReaderPayloadHelper readerPayloadHelper) {
        Intrinsics.checkNotNullParameter(readerPayloadHelper, "readerPayloadHelper");
        this.readerPayloadHelper = readerPayloadHelper;
        loadRegistrationAndActivationErrors();
        loadUnlockErrors();
    }

    public static /* synthetic */ Error getErrorCode$default(ErrorCodesUtils errorCodesUtils, Throwable th, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = null;
        }
        return errorCodesUtils.getErrorCode(th, str);
    }

    private final void loadRegistrationAndActivationErrors() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.errorCodes = linkedHashMap;
        linkedHashMap.put(MobileKeysApiErrorCode.INTERNAL_ERROR, new Error("A99", false, (String) null, (Throwable) null, 12, (DefaultConstructorMarker) null));
        linkedHashMap.put(MobileKeysApiErrorCode.ENDPOINT_NOT_SETUP, new Error("A107", true, (String) null, (Throwable) null, 12, (DefaultConstructorMarker) null));
        linkedHashMap.put(MobileKeysApiErrorCode.SDK_BUSY, new Error("A401", true, (String) null, (Throwable) null, 12, (DefaultConstructorMarker) null));
        linkedHashMap.put(MobileKeysApiErrorCode.DEVICE_NOT_ELIGIBLE, new Error("A700", false, (String) null, (Throwable) null, 12, (DefaultConstructorMarker) null));
        linkedHashMap.put(MobileKeysApiErrorCode.SDK_INCOMPATIBLE, new Error("A701", false, (String) null, (Throwable) null, 12, (DefaultConstructorMarker) null));
        linkedHashMap.put(MobileKeysApiErrorCode.SERVER_UNREACHABLE, new Error("A702", true, (String) null, (Throwable) null, 12, (DefaultConstructorMarker) null));
        linkedHashMap.put(MobileKeysApiErrorCode.DEVICE_SETUP_FAILED, new Error("A703", true, (String) null, (Throwable) null, 12, (DefaultConstructorMarker) null));
        linkedHashMap.put(MobileKeysApiErrorCode.INVALID_INVITATION_CODE, new Error("A901", true, (String) null, (Throwable) null, 12, (DefaultConstructorMarker) null));
    }

    private final void loadUnlockErrors() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.openingStatusErrorCodes = linkedHashMap;
        linkedHashMap.put(OpeningStatus.BLUETOOTH_COMMUNICATION_FAILED, new Error("A1", true, (String) null, (Throwable) null, 12, (DefaultConstructorMarker) null));
        linkedHashMap.put(OpeningStatus.TIMED_OUT, new Error("A2", true, (String) null, (Throwable) null, 12, (DefaultConstructorMarker) null));
        linkedHashMap.put(OpeningStatus.OUT_OF_RANGE, new Error("A3", true, (String) null, (Throwable) null, 12, (DefaultConstructorMarker) null));
        linkedHashMap.put(OpeningStatus.BUSY, new Error("A4", true, (String) null, (Throwable) null, 12, (DefaultConstructorMarker) null));
        linkedHashMap.put(OpeningStatus.MOTION_NOT_SUPPORTED, new Error("A5", true, (String) null, (Throwable) null, 12, (DefaultConstructorMarker) null));
        linkedHashMap.put(OpeningStatus.TAP_NOT_SUPPORTED, new Error("A6", true, (String) null, (Throwable) null, 12, (DefaultConstructorMarker) null));
        linkedHashMap.put(OpeningStatus.REJECTED, new Error("A7", true, R.string.wrong_room_error_text, this.readerPayloadHelper.getWrongErrorMessage(), null, null, 48, null));
        linkedHashMap.put(OpeningStatus.READER_ANTI_PASSBACK, new Error("A8", false, (String) null, (Throwable) null, 12, (DefaultConstructorMarker) null));
        linkedHashMap.put(OpeningStatus.READER_FAILURE, new Error("A9", true, (String) null, (Throwable) null, 12, (DefaultConstructorMarker) null));
    }

    @NotNull
    public final Error getActivationEmptyResponse() {
        return new Error(ERROR_CODE_G_0, false, (String) null, (Throwable) null, 12, (DefaultConstructorMarker) null);
    }

    @NotNull
    public final Error getAssaAbloyError(@Nullable MobileKeysApiErrorCode errorCode) {
        Error error;
        Map<MobileKeysApiErrorCode, Error> map = this.errorCodes;
        if (map == null || (error = map.get(errorCode)) == null) {
            Map<MobileKeysApiErrorCode, Error> map2 = this.errorCodes;
            error = map2 != null ? map2.get(MobileKeysApiErrorCode.INTERNAL_ERROR) : null;
        }
        Intrinsics.checkNotNull(error, "null cannot be cast to non-null type com.disney.wdpro.eservices_ui.key.utils.Error");
        return error;
    }

    @NotNull
    public final Error getDeviceDeactivatedErrorCode() {
        return new Error(ERROR_CODE_C_2, true, (String) null, (Throwable) null, 12, (DefaultConstructorMarker) null);
    }

    @Nullable
    public final Error getEndpointSetupError() {
        Map<MobileKeysApiErrorCode, Error> map = this.errorCodes;
        if (map != null) {
            return map.get(MobileKeysApiErrorCode.ENDPOINT_NOT_SETUP);
        }
        return null;
    }

    @Nullable
    public final String getEndpointSetupErrorCode() {
        Error endpointSetupError = getEndpointSetupError();
        if (endpointSetupError != null) {
            return endpointSetupError.getCode();
        }
        return null;
    }

    @NotNull
    public final Error getErrorCode(@Nullable Throwable exception, @Nullable String logMessagingError) {
        if (exception instanceof j0) {
            return new Error(ERROR_CODE_G + ((j0) exception).getStatusCode(), true, (String) null, (Throwable) null, 12, (DefaultConstructorMarker) null);
        }
        if (exception instanceof SocketTimeoutException) {
            return new Error(ERROR_CODE_G_1, true, (String) null, (Throwable) null, 12, (DefaultConstructorMarker) null);
        }
        if (exception instanceof UnknownHostException) {
            return new Error(ERROR_CODE_C_0, true, ERROR_LOG_C_0_NO_INTERNET, exception);
        }
        if (logMessagingError == null) {
            logMessagingError = ERROR_LOG_C_0_GENERAL;
        }
        return new Error(ERROR_CODE_C_0, true, logMessagingError, exception);
    }

    @NotNull
    public final Error getInvalidReservationError() {
        return new Error(ERROR_CODE_C_1, true, (String) null, (Throwable) null, 12, (DefaultConstructorMarker) null);
    }

    @NotNull
    public final Error getInvalidReservationErrorCode() {
        return new Error(ERROR_CODE_C_1, true, (String) null, (Throwable) null, 12, (DefaultConstructorMarker) null);
    }

    @NotNull
    public final Error getLocalKeysAbsenceError() {
        return new Error(ERROR_CODE_C_4, true, (String) null, (Throwable) null, 12, (DefaultConstructorMarker) null);
    }

    @NotNull
    public final Error getNonDTRError() {
        return new Error(ERROR_CODE_C_3, true, (String) null, (Throwable) null, 12, (DefaultConstructorMarker) null);
    }

    @NotNull
    public final Error getNonDTRErrorCode() {
        return new Error(ERROR_CODE_C_3, true, (String) null, (Throwable) null, 12, (DefaultConstructorMarker) null);
    }

    @NotNull
    public final Error getReservationNotFoundError() {
        return new Error(ERROR_CODE_C_5, false, (String) null, (Throwable) null, 12, (DefaultConstructorMarker) null);
    }

    @NotNull
    public final Error getUnavailableCode() {
        return new Error(ERROR_CODE_C_0, true, (String) null, (Throwable) null, 12, (DefaultConstructorMarker) null);
    }

    @Nullable
    public final Error getUnlockErrorCode(@NotNull OpeningStatus openingStatus) {
        Intrinsics.checkNotNullParameter(openingStatus, "openingStatus");
        Map<OpeningStatus, Error> map = this.openingStatusErrorCodes;
        if (map != null) {
            return map.get(openingStatus);
        }
        return null;
    }

    public final boolean isRetryable(@NotNull MobileKeysApiErrorCode errorCode) {
        Error error;
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        Map<MobileKeysApiErrorCode, Error> map = this.errorCodes;
        if (map == null || (error = map.get(errorCode)) == null) {
            return false;
        }
        return error.getIsRetryable();
    }

    public final boolean isUnlockSuccessful(@Nullable byte[] payload) {
        return this.readerPayloadHelper.isUnlockSuccessful(payload);
    }

    @NotNull
    public final Error getUnlockErrorCode(@Nullable byte[] payload) {
        return this.readerPayloadHelper.getUnlockErrorCode(payload);
    }
}
