package com.adobe.marketing.mobile.lifecycle;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
enum v {
    MOBILE("mobile"),
    TABLET("tablet");

    private final String value;

    v(String str) {
        this.value = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.value;
    }
}
