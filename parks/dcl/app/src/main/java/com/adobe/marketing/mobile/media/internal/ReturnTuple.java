package com.adobe.marketing.mobile.media.internal;

/* JADX INFO: compiled from: MediaReportHelper.java */
/* JADX INFO: loaded from: classes2.dex */
class ReturnTuple {
    private final String error;
    private final boolean success;

    ReturnTuple(boolean z, String str) {
        this.success = z;
        this.error = str;
    }

    boolean isSuccess() {
        return this.success;
    }

    String getError() {
        return this.error;
    }
}
