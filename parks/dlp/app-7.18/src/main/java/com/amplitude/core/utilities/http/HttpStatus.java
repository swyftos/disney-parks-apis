package com.amplitude.core.utilities.http;

import com.contentsquare.android.api.Currencies;
import kotlin.Metadata;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\n\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/amplitude/core/utilities/http/HttpStatus;", "", "code", "", "(Ljava/lang/String;II)V", "getCode", "()I", "SUCCESS", "BAD_REQUEST", "TIMEOUT", "PAYLOAD_TOO_LARGE", "TOO_MANY_REQUESTS", "FAILED", "core"}, k = 1, mv = {1, 8, 0}, xi = 48)
public enum HttpStatus {
    SUCCESS(200),
    BAD_REQUEST(Currencies.JOD),
    TIMEOUT(Currencies.KPW),
    PAYLOAD_TOO_LARGE(413),
    TOO_MANY_REQUESTS(429),
    FAILED(500);

    private final int code;

    HttpStatus(int i) {
        this.code = i;
    }

    public final int getCode() {
        return this.code;
    }
}
