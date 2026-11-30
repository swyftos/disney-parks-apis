package com.assaabloy.mobilekeys.api.internal.util;

import com.assaabloy.mobilekeys.api.MobileKeysApiAdditionalErrorCode;
import com.assaabloy.mobilekeys.api.internal.InternalErrorCode;
import com.assaabloy.seos.access.apdu.StatusWord;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public class ApiException extends RuntimeException {
    private final MobileKeysApiAdditionalErrorCode additionalErrorCode;
    private final InternalErrorCode errorCode;
    private final StatusWord errorStatus;

    public ApiException(InternalErrorCode internalErrorCode, MobileKeysApiAdditionalErrorCode mobileKeysApiAdditionalErrorCode) {
        this(internalErrorCode, null, null, internalErrorCode.name(), mobileKeysApiAdditionalErrorCode);
    }

    public MobileKeysApiAdditionalErrorCode getAdditionalErrorCode() {
        return this.additionalErrorCode;
    }

    public InternalErrorCode getErrorCode() {
        return this.errorCode;
    }

    public StatusWord getErrorStatus() {
        return this.errorStatus;
    }

    public ApiException(InternalErrorCode internalErrorCode, String str, MobileKeysApiAdditionalErrorCode mobileKeysApiAdditionalErrorCode) {
        this(internalErrorCode, null, null, str, mobileKeysApiAdditionalErrorCode);
    }

    public ApiException(InternalErrorCode internalErrorCode, Throwable th2, MobileKeysApiAdditionalErrorCode mobileKeysApiAdditionalErrorCode) {
        this(internalErrorCode, th2, null, th2.getMessage(), mobileKeysApiAdditionalErrorCode);
    }

    public ApiException(InternalErrorCode internalErrorCode, StatusWord statusWord, MobileKeysApiAdditionalErrorCode mobileKeysApiAdditionalErrorCode) {
        this(internalErrorCode, (Throwable) null, statusWord, mobileKeysApiAdditionalErrorCode);
    }

    public ApiException(InternalErrorCode internalErrorCode, Throwable th2, StatusWord statusWord, MobileKeysApiAdditionalErrorCode mobileKeysApiAdditionalErrorCode) {
        this(internalErrorCode, th2, statusWord, th2 != null ? th2.getMessage() : null, mobileKeysApiAdditionalErrorCode);
    }

    public ApiException(InternalErrorCode internalErrorCode, Throwable th2, String str, MobileKeysApiAdditionalErrorCode mobileKeysApiAdditionalErrorCode) {
        this(internalErrorCode, th2, null, str, mobileKeysApiAdditionalErrorCode);
    }

    public ApiException(InternalErrorCode internalErrorCode, Throwable th2, StatusWord statusWord, String str, MobileKeysApiAdditionalErrorCode mobileKeysApiAdditionalErrorCode) {
        super(str, th2);
        this.errorCode = internalErrorCode;
        this.errorStatus = statusWord;
        this.additionalErrorCode = mobileKeysApiAdditionalErrorCode;
    }
}
