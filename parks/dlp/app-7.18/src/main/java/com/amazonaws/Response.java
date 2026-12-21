package com.amazonaws;

import com.amazonaws.http.HttpResponse;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public final class Response<T> {
    private final HttpResponse httpResponse;
    private final Object response;

    public Response(T t, HttpResponse httpResponse) {
        this.response = t;
        this.httpResponse = httpResponse;
    }

    public T getAwsResponse() {
        return (T) this.response;
    }

    public HttpResponse getHttpResponse() {
        return this.httpResponse;
    }
}
