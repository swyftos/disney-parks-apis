package com.amplitude.core.utilities.http;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bJ\u0012\u0010\t\u001a\u00020\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0002¨\u0006\u000b"}, d2 = {"Lcom/amplitude/core/utilities/http/HttpResponse;", "", "()V", "createHttpResponse", "Lcom/amplitude/core/utilities/http/AnalyticsResponse;", "code", "", "responseBody", "", "parseResponseBodyOrGetDefault", "Lorg/json/JSONObject;", "core"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class HttpResponse {

    @NotNull
    public static final HttpResponse INSTANCE = new HttpResponse();

    private HttpResponse() {
    }

    @NotNull
    public final AnalyticsResponse createHttpResponse(int code, @Nullable String responseBody) {
        if (code == HttpStatus.SUCCESS.getCode()) {
            return new SuccessResponse();
        }
        if (code == HttpStatus.BAD_REQUEST.getCode()) {
            return new BadRequestResponse(new JSONObject(responseBody));
        }
        if (code == HttpStatus.PAYLOAD_TOO_LARGE.getCode()) {
            return new PayloadTooLargeResponse(new JSONObject(responseBody));
        }
        if (code == HttpStatus.TOO_MANY_REQUESTS.getCode()) {
            return new TooManyRequestsResponse(new JSONObject(responseBody));
        }
        if (code == HttpStatus.TIMEOUT.getCode()) {
            return new TimeoutResponse();
        }
        return new FailedResponse(parseResponseBodyOrGetDefault(responseBody));
    }

    private final JSONObject parseResponseBodyOrGetDefault(String responseBody) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        if (responseBody == null || responseBody.length() == 0) {
            return jSONObject;
        }
        try {
            return new JSONObject(responseBody);
        } catch (Exception unused) {
            jSONObject.put("error", responseBody);
            return jSONObject;
        }
    }
}
