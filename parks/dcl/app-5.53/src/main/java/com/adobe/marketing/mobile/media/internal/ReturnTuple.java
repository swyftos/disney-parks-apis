package com.adobe.marketing.mobile.media.internal;

/* JADX INFO: compiled from: MediaReportHelper.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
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
