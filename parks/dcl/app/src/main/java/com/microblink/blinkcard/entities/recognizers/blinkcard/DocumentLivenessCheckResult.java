package com.microblink.blinkcard.entities.recognizers.blinkcard;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: classes6.dex */
public final class DocumentLivenessCheckResult {
    private final Object IlIllIlIIl;
    private final long llIIlIlIIl;

    public DocumentLivenessCheckResult(long j, Object obj) {
        this.llIIlIlIIl = j;
        this.IlIllIlIIl = obj;
    }

    private static native DocumentLivenessCheckSingleSideResult backNativeGet(long j);

    private static native DocumentLivenessCheckSingleSideResult frontNativeGet(long j);

    public DocumentLivenessCheckSingleSideResult getBack() {
        return backNativeGet(this.llIIlIlIIl);
    }

    public DocumentLivenessCheckSingleSideResult getFront() {
        return frontNativeGet(this.llIIlIlIIl);
    }
}
