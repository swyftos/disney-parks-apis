package com.disney.messaging.mobile.android.lib.model.guest;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
public enum Channel {
    APNS_PUSH("APNS_PUSH"),
    GCM("GCM"),
    INBOX("INBOX"),
    EMAIL("EMAIL"),
    SMS("SMS");

    private String name;

    Channel(String str) {
        this.name = str;
    }
}
