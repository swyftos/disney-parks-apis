package com.adobe.marketing.mobile.util;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes.dex */
public class CloneFailedException extends Exception {
    private final Reason reason;

    enum Reason {
        MAX_DEPTH_REACHED,
        UNSUPPORTED_TYPE,
        UNKNOWN
    }

    public CloneFailedException(String str) {
        this(str, Reason.UNKNOWN);
    }

    CloneFailedException(Reason reason) {
        this(reason.toString(), reason);
    }

    private CloneFailedException(String str, Reason reason) {
        super(str);
        this.reason = reason;
    }

    Reason getReason() {
        return this.reason;
    }
}
