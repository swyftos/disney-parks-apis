package com.assaabloy.mobilekeys.api.secureelement;

import com.assaabloy.mobilekeys.api.MobileKeysApiAdditionalErrorCode;
import com.assaabloy.mobilekeys.api.internal.InternalErrorCode;
import com.assaabloy.mobilekeys.api.internal.util.ApiException;
import com.assaabloy.seos.access.apdu.StatusWord;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public class SecureElementException extends ApiException {
    public SecureElementException(String str, MobileKeysApiAdditionalErrorCode mobileKeysApiAdditionalErrorCode) {
        this(str, null, null, mobileKeysApiAdditionalErrorCode);
    }

    public SecureElementException(String str, Throwable th2, MobileKeysApiAdditionalErrorCode mobileKeysApiAdditionalErrorCode) {
        this(str, th2, null, mobileKeysApiAdditionalErrorCode);
    }

    public SecureElementException(String str, StatusWord statusWord, MobileKeysApiAdditionalErrorCode mobileKeysApiAdditionalErrorCode) {
        this(str, null, statusWord, mobileKeysApiAdditionalErrorCode);
    }

    private SecureElementException(String str, Throwable th2, StatusWord statusWord, MobileKeysApiAdditionalErrorCode mobileKeysApiAdditionalErrorCode) {
        super(InternalErrorCode.SECURE_ELEMENT_ERROR, th2, statusWord, str, mobileKeysApiAdditionalErrorCode);
    }
}
