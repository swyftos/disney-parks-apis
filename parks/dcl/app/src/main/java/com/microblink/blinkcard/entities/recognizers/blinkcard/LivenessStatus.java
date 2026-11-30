package com.microblink.blinkcard.entities.recognizers.blinkcard;

import androidx.annotation.Keep;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: classes6.dex */
public enum LivenessStatus {
    NotAvailable,
    HandNotPresent,
    NotEnoughHandPresent,
    DocumentNotInHand,
    DocumentInHand;

    @Keep
    public static LivenessStatus fromId(int i) {
        return values()[i];
    }
}
