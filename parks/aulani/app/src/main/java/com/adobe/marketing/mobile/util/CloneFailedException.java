package com.adobe.marketing.mobile.util;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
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
