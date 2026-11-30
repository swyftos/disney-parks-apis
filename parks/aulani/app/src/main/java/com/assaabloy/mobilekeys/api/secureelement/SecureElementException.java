package com.assaabloy.mobilekeys.api.secureelement;

import com.assaabloy.mobilekeys.api.internal.InternalErrorCode;
import com.assaabloy.mobilekeys.api.internal.util.ApiException;
import com.assaabloy.seos.access.apdu.StatusWord;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class SecureElementException extends ApiException {
    public SecureElementException(String str) {
        this(str, null, null);
    }

    public SecureElementException(String str, StatusWord statusWord) {
        this(str, null, statusWord);
    }

    public SecureElementException(String str, Throwable th) {
        this(str, th, null);
    }

    private SecureElementException(String str, Throwable th, StatusWord statusWord) {
        super(InternalErrorCode.SECURE_ELEMENT_ERROR, th, statusWord, str);
    }
}
