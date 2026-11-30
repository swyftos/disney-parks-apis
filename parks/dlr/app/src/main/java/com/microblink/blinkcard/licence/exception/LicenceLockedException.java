package com.microblink.blinkcard.licence.exception;

import androidx.annotation.Keep;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Keep
public class LicenceLockedException extends LicenceKeyException {
    public LicenceLockedException() {
        super("Active licence has been remotely locked");
    }
}
