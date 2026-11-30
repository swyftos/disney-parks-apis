package com.disney.wdpro.digital_key_core.utils;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import com.assaabloy.mobilekeys.api.MobileKeysApiErrorCode;
import com.assaabloy.mobilekeys.api.ble.OpeningStatus;
import com.disney.wdpro.digital_key_core.mobilekeys.ReaderPayloadHelper;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ErrorCodeUtils.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u0005\u001a\u00020\u0006J\u0006\u0010\u0007\u001a\u00020\bJ\u0006\u0010\t\u001a\u00020\u0006J\u0006\u0010\n\u001a\u00020\bJ\u0006\u0010\u000b\u001a\u00020\u0006J\u0006\u0010\f\u001a\u00020\u0006J\u0006\u0010\r\u001a\u00020\bJ\u0006\u0010\u000e\u001a\u00020\u0006J\u0006\u0010\u000f\u001a\u00020\bJ\u0006\u0010\u0010\u001a\u00020\bJ\u0006\u0010\u0011\u001a\u00020\u0006J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u00062\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u00062\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016J\u0010\u0010\u0017\u001a\u00020\u00062\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016J\u0010\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/digital_key_core/utils/ErrorCodeUtils;", "", "readerPayloadHelper", "Lcom/disney/wdpro/digital_key_core/mobilekeys/ReaderPayloadHelper;", "(Lcom/disney/wdpro/digital_key_core/mobilekeys/ReaderPayloadHelper;)V", "getDeviceDeactivatedError", "Lcom/disney/wdpro/digital_key_core/utils/Error;", "getDeviceDeactivatedErrorCode", "", "getEndpointSetupError", "getEndpointSetupErrorCode", "getInvalidInvitationCodeError", "getInvalidReservationError", "getInvalidReservationErrorCode", "getLocalKeysAbsenceError", "getNonDTRError", "getUnavailableCode", "getUnavailableError", "getUnlockError", "openingStatus", "Lcom/assaabloy/mobilekeys/api/ble/OpeningStatus;", AssuranceConstants.AssuranceEventKeys.PAYLOAD, "", "getUnlockErrorCode", "isUnlockSuccessfull", "", "byteArray", "Companion", "digital-key-core_release"}, k = 1, mv = {1, 8, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class ErrorCodeUtils {
    public static final String EMPTY_STRING = "";
    public static final String ENDPOINT = "{endpoint}";
    public static final String ERROR_CODE_C_0 = "C0";
    public static final String ERROR_CODE_C_1 = "C1";
    public static final String ERROR_CODE_C_2 = "C2";
    public static final String ERROR_CODE_C_3 = "C3";
    public static final String ERROR_CODE_C_4 = "C4";
    public static final String ERROR_CODE_G = "G";
    public static final String ERROR_CODE_G_1 = "G1";
    public static final String ERROR_MESSAGE_SETUP_ENDPOINT = "{endpoint}ENDPOINT SETUP UNCOMPLETED";
    public static final String INVITATION_CODE_NOT_RETRIEVED = "INVITATION CODE NOT RETRIEVED";
    public static final String MOBILE_KEYS_TRANSACTION_FAIL = "MOBILE KEYS TRANSACTION FAILED";
    public static final String MOBILE_KEYS_TRANSACTION_UNCOMPLETED = "MOBILE KEYS TRANSACTION UNCOMPLETED";
    public static final String UNKNOWN_ERROR = "UNKNOWN ERROR";
    private final ReaderPayloadHelper readerPayloadHelper;

    @Inject
    public ErrorCodeUtils(ReaderPayloadHelper readerPayloadHelper) {
        Intrinsics.checkNotNullParameter(readerPayloadHelper, "readerPayloadHelper");
        this.readerPayloadHelper = readerPayloadHelper;
    }

    public final Error getLocalKeysAbsenceError() {
        return new Error(ERROR_CODE_C_4, true, null, 4, null);
    }

    public final String getDeviceDeactivatedErrorCode() {
        return ERROR_CODE_C_2;
    }

    public final String getInvalidReservationErrorCode() {
        return ERROR_CODE_C_1;
    }

    public final Error getInvalidReservationError() {
        return new Error(ERROR_CODE_C_1, true, null, 4, null);
    }

    public final Error getDeviceDeactivatedError() {
        return new Error(ERROR_CODE_C_2, false, null, 4, null);
    }

    public final String getUnavailableCode() {
        return ERROR_CODE_C_0;
    }

    public final Error getUnavailableError() {
        return new Error(ERROR_CODE_C_0, true, null, 4, null);
    }

    public final String getEndpointSetupErrorCode() {
        return ErrorCodeUtilsKt.getError(MobileKeysApiErrorCode.ENDPOINT_NOT_SETUP).getCode();
    }

    public final Error getEndpointSetupError() {
        return ErrorCodeUtilsKt.getError(MobileKeysApiErrorCode.ENDPOINT_NOT_SETUP);
    }

    public final String getNonDTRError() {
        return ERROR_CODE_C_3;
    }

    public final Error getInvalidInvitationCodeError() {
        return ErrorCodeUtilsKt.getError(MobileKeysApiErrorCode.INVALID_INVITATION_CODE);
    }

    public final boolean isUnlockSuccessfull(byte[] byteArray) {
        return this.readerPayloadHelper.isUnlockSuccessful(byteArray);
    }

    public final Error getUnlockError(byte[] payload) {
        return this.readerPayloadHelper.getUnlockErrorCode(payload);
    }

    public final Error getUnlockError(OpeningStatus openingStatus) {
        if (openingStatus != null) {
            return ErrorCodeUtilsKt.getError(openingStatus);
        }
        return null;
    }

    public final Error getUnlockErrorCode(byte[] payload) {
        return this.readerPayloadHelper.getUnlockErrorCode(payload);
    }
}
