package com.allegion.accesssdk.exceptions;

import com.amazonaws.services.s3.internal.Constants;
import com.contentsquare.android.api.Currencies;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u001e\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b ¨\u0006!"}, d2 = {"Lcom/allegion/accesssdk/exceptions/MobileAccessExceptionType;", "", "errorCode", "", "(Ljava/lang/String;II)V", "getErrorCode", "()I", "setErrorCode", "(I)V", "GENERAL_ERROR", "OPERATION_FAILED", "CONNECTED_ACCOUNT_NOT_FOUND", "UNABLE_TO_UPDATE_ACCESS_TOKEN", "UNABLE_TO_SELECT_CONNECTED_ACCOUNT", "NO_CONNECTED_ACCOUNT_SELECTED", "ACCOUNT_NOT_FOUND", "PLENARY_IDENTITY_NOT_FOUND", "TOKEN_MISSING_REQUIRED_CLAIM", "INVALID_INTEGRATION_ID", "ILLEGAL_STATE", "SDK_NOT_INITIALIZED", "SDK_NOT_ENROLLED", "REQUESTED_OPERATION_IN_PROGRESS", "UNKNOWN_STATE", "GENERAL_STATE_MANAGEMENT_ERROR", "FAILED_TO_STORE_MODEL", "FAILED_TO_RETRIEVE_MODEL", "FAILED_TO_SERIALIZE_MODEL", "FAILED_TO_DESERIALIZE_MODEL", "UNKNOWN_MODEL_TYPE", "MODEL_EXISTS", "MODEL_DOES_NOT_EXIST", "MODEL_CONTENT", "AccessSdk_prodRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public enum MobileAccessExceptionType {
    GENERAL_ERROR(100),
    OPERATION_FAILED(101),
    CONNECTED_ACCOUNT_NOT_FOUND(200),
    UNABLE_TO_UPDATE_ACCESS_TOKEN(201),
    UNABLE_TO_SELECT_CONNECTED_ACCOUNT(202),
    NO_CONNECTED_ACCOUNT_SELECTED(Currencies.CZK),
    ACCOUNT_NOT_FOUND(204),
    PLENARY_IDENTITY_NOT_FOUND(205),
    TOKEN_MISSING_REQUIRED_CLAIM(206),
    INVALID_INTEGRATION_ID(207),
    ILLEGAL_STATE(300),
    SDK_NOT_INITIALIZED(Constants.BUCKET_REDIRECT_STATUS_CODE),
    SDK_NOT_ENROLLED(302),
    REQUESTED_OPERATION_IN_PROGRESS(303),
    UNKNOWN_STATE(304),
    GENERAL_STATE_MANAGEMENT_ERROR(305),
    FAILED_TO_STORE_MODEL(Currencies.JOD),
    FAILED_TO_RETRIEVE_MODEL(401),
    FAILED_TO_SERIALIZE_MODEL(402),
    FAILED_TO_DESERIALIZE_MODEL(Constants.BUCKET_ACCESS_FORBIDDEN_STATUS_CODE),
    UNKNOWN_MODEL_TYPE(404),
    MODEL_EXISTS(405),
    MODEL_DOES_NOT_EXIST(406),
    MODEL_CONTENT(407);

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private int errorCode;

    @NotNull
    public static EnumEntries<MobileAccessExceptionType> getEntries() {
        return $ENTRIES;
    }

    MobileAccessExceptionType(int i) {
        this.errorCode = i;
    }

    public final int getErrorCode() {
        return this.errorCode;
    }

    public final void setErrorCode(int i) {
        this.errorCode = i;
    }
}
