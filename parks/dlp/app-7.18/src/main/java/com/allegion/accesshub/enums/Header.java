package com.allegion.accesshub.enums;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/allegion/accesshub/enums/Header;", "", "", "a", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "value", "CONTENT_TYPE_JSON", "SUBSCRIPTION_KEY", "DEVICE_SIG", "AUTH", "AUTOMATED_TEST", "AccessHub_prodRelease"}, k = 1, mv = {1, 4, 3})
public enum Header {
    CONTENT_TYPE_JSON("content_type"),
    SUBSCRIPTION_KEY("alle-subscription-key"),
    DEVICE_SIG("device-signature"),
    AUTH("authorization"),
    AUTOMATED_TEST("automated-api-test");


    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final String value;

    Header(String str) {
        this.value = str;
    }

    @NotNull
    public final String getValue() {
        return this.value;
    }
}
