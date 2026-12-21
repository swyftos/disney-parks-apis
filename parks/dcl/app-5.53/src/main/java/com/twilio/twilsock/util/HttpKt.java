package com.twilio.twilsock.util;

import kotlin.Metadata;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;

/* JADX INFO: compiled from: http.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\"\u0013\u0010\u0000\u001a\u00020\u0001¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b\u0002\u0010\u0003*\n\u0010\u0005\"\u00020\u00062\u00020\u0006¨\u0006\u0007"}, d2 = {"kDefaultRequestTimeout", "Lkotlin/time/Duration;", "getKDefaultRequestTimeout", "()J", "J", "Payload", "", "twilsock_release"}, k = 2, mv = {1, 9, 0}, xi = 48)
public final class HttpKt {
    private static final long kDefaultRequestTimeout;

    static {
        Duration.Companion companion = Duration.Companion;
        kDefaultRequestTimeout = DurationKt.toDuration(10, DurationUnit.SECONDS);
    }

    public static final long getKDefaultRequestTimeout() {
        return kDefaultRequestTimeout;
    }
}
