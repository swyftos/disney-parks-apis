package com.assaabloy.mobilekeys.api;

import com.assaabloy.mobilekeys.api.internal.InternalErrorCode;
import com.assaabloy.seos.access.apdu.StatusWord;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public class MobileKeysException extends Exception {
    private static final String UNKNOWN_CAUSE = "Unknown cause";
    private final MobileKeysApiAdditionalErrorCode additionalErrorCode;
    private final MobileKeysApiErrorCode errorCode;
    private final ErrorStatus errorStatus;

    public static class ErrorStatus {
        private final StatusWord statusWord;

        public ErrorStatus(StatusWord statusWord) {
            this.statusWord = statusWord;
        }

        public byte[] asBytes() {
            return this.statusWord.toBytes();
        }

        public String asHex() {
            return this.statusWord.toHexString();
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ErrorStatus)) {
                return false;
            }
            ErrorStatus errorStatus = (ErrorStatus) obj;
            StatusWord statusWord = this.statusWord;
            return statusWord == null ? errorStatus.statusWord == null : statusWord.equals(errorStatus.statusWord);
        }

        public int hashCode() {
            StatusWord statusWord = this.statusWord;
            if (statusWord != null) {
                return statusWord.hashCode();
            }
            return 0;
        }
    }

    public MobileKeysException(InternalErrorCode internalErrorCode, MobileKeysApiAdditionalErrorCode mobileKeysApiAdditionalErrorCode) {
        this(internalErrorCode, (Throwable) null, (StatusWord) null, mobileKeysApiAdditionalErrorCode);
    }

    public MobileKeysApiAdditionalErrorCode getAdditionalErrorCode() {
        return this.additionalErrorCode;
    }

    public String getCauseMessage() {
        return getCause() != null ? getCause().getMessage() : UNKNOWN_CAUSE;
    }

    public MobileKeysApiErrorCode getErrorCode() {
        return this.errorCode;
    }

    public ErrorStatus getErrorStatus() {
        return this.errorStatus;
    }

    public MobileKeysException(InternalErrorCode internalErrorCode, Throwable th2, MobileKeysApiAdditionalErrorCode mobileKeysApiAdditionalErrorCode) {
        this(internalErrorCode, th2, (StatusWord) null, mobileKeysApiAdditionalErrorCode);
    }

    public MobileKeysException(InternalErrorCode internalErrorCode, Throwable th2, StatusWord statusWord, MobileKeysApiAdditionalErrorCode mobileKeysApiAdditionalErrorCode) {
        this(InternalErrorCode.toSdkErrorCode(internalErrorCode), th2, statusWord, mobileKeysApiAdditionalErrorCode);
    }

    public MobileKeysException(MobileKeysApiErrorCode mobileKeysApiErrorCode, MobileKeysApiAdditionalErrorCode mobileKeysApiAdditionalErrorCode) {
        this(mobileKeysApiErrorCode, (Throwable) null, (StatusWord) null, mobileKeysApiAdditionalErrorCode);
    }

    public MobileKeysException(MobileKeysApiErrorCode mobileKeysApiErrorCode, Throwable th2, MobileKeysApiAdditionalErrorCode mobileKeysApiAdditionalErrorCode) {
        this(mobileKeysApiErrorCode, th2, (StatusWord) null, mobileKeysApiAdditionalErrorCode);
    }

    public MobileKeysException(MobileKeysApiErrorCode mobileKeysApiErrorCode, Throwable th2, StatusWord statusWord, MobileKeysApiAdditionalErrorCode mobileKeysApiAdditionalErrorCode) {
        this(null, mobileKeysApiErrorCode, th2, statusWord, mobileKeysApiAdditionalErrorCode);
    }

    public MobileKeysException(String str, MobileKeysApiErrorCode mobileKeysApiErrorCode, Throwable th2, StatusWord statusWord, MobileKeysApiAdditionalErrorCode mobileKeysApiAdditionalErrorCode) {
        super(str, th2);
        this.errorCode = mobileKeysApiErrorCode;
        this.errorStatus = new ErrorStatus(statusWord);
        this.additionalErrorCode = mobileKeysApiAdditionalErrorCode;
    }
}
