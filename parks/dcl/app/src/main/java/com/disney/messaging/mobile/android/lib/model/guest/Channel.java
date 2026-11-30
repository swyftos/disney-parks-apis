package com.disney.messaging.mobile.android.lib.model.guest;

import com.google.android.gms.stats.CodePackage;

/* JADX INFO: loaded from: classes3.dex */
public enum Channel {
    APNS_PUSH("APNS_PUSH"),
    GCM(CodePackage.GCM),
    INBOX("INBOX"),
    EMAIL("EMAIL"),
    SMS("SMS");

    private String name;

    Channel(String str) {
        this.name = str;
    }
}
