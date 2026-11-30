package com.microblink.blinkcard.recognition;

import com.microblink.blinkcard.view.NotSupportedReason;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: classes6.dex */
public class FeatureNotSupportedException extends Exception {
    private final NotSupportedReason llIIlIlIIl;

    public FeatureNotSupportedException(NotSupportedReason notSupportedReason) {
        super(notSupportedReason.getDescription());
        this.llIIlIlIIl = notSupportedReason;
    }

    public NotSupportedReason getReason() {
        return this.llIIlIlIIl;
    }

    public FeatureNotSupportedException(NotSupportedReason notSupportedReason, Throwable th) {
        super(notSupportedReason.getDescription(), th);
        this.llIIlIlIIl = notSupportedReason;
    }
}
