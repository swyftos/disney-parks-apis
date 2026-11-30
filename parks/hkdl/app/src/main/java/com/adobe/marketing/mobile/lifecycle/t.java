package com.adobe.marketing.mobile.lifecycle;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
enum t {
    CLOSE("close"),
    UNKNOWN("unknown");

    private final String value;

    t(String str) {
        this.value = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.value;
    }
}
