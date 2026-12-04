package com.amazonaws.auth;

import com.contentsquare.android.error.analysis.crash.CrashDataUploader;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
public enum SignatureVersion {
    V1(CrashDataUploader.CRASH_EVENT_PROTOBUF_VERSION),
    V2("2");

    private String value;

    SignatureVersion(String str) {
        this.value = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.value;
    }
}
