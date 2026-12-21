package com.amplitude.core.utilities.http;

import com.amplitude.core.utilities.JSONUtilKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/amplitude/core/utilities/http/PayloadTooLargeResponse;", "Lcom/amplitude/core/utilities/http/AnalyticsResponse;", "response", "Lorg/json/JSONObject;", "(Lorg/json/JSONObject;)V", "error", "", "getError", "()Ljava/lang/String;", "status", "Lcom/amplitude/core/utilities/http/HttpStatus;", "getStatus", "()Lcom/amplitude/core/utilities/http/HttpStatus;", "core"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class PayloadTooLargeResponse implements AnalyticsResponse {
    private final String error;
    private final HttpStatus status;

    public PayloadTooLargeResponse(@NotNull JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(jSONObject, "response");
        this.status = HttpStatus.PAYLOAD_TOO_LARGE;
        this.error = JSONUtilKt.getStringWithDefault(jSONObject, "error", "");
    }

    @Override // com.amplitude.core.utilities.http.AnalyticsResponse
    @NotNull
    public HttpStatus getStatus() {
        return this.status;
    }

    @NotNull
    public final String getError() {
        return this.error;
    }
}
