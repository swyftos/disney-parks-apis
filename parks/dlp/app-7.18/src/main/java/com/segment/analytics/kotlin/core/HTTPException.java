package com.segment.analytics.kotlin.core;

import java.io.IOException;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010!\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\b\u0000\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0018\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\t0\b¢\u0006\u0002\u0010\nJ\u0006\u0010\u0012\u001a\u00020\u0013R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR#\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006\u0014"}, d2 = {"Lcom/segment/analytics/kotlin/core/HTTPException;", "Ljava/io/IOException;", "responseCode", "", "responseMessage", "", "responseBody", "responseHeaders", "", "", "(ILjava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "getResponseBody", "()Ljava/lang/String;", "getResponseCode", "()I", "getResponseHeaders", "()Ljava/util/Map;", "getResponseMessage", "is4xx", "", "core"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class HTTPException extends IOException {
    private final String responseBody;
    private final int responseCode;
    private final Map responseHeaders;
    private final String responseMessage;

    public final int getResponseCode() {
        return this.responseCode;
    }

    @NotNull
    public final String getResponseMessage() {
        return this.responseMessage;
    }

    @Nullable
    public final String getResponseBody() {
        return this.responseBody;
    }

    @NotNull
    public final Map<String, List<String>> getResponseHeaders() {
        return this.responseHeaders;
    }

    public HTTPException(int i, @NotNull String str, @Nullable String str2, @NotNull Map<String, List<String>> map) {
        Intrinsics.checkNotNullParameter(str, "responseMessage");
        Intrinsics.checkNotNullParameter(map, "responseHeaders");
        StringBuilder sb = new StringBuilder();
        sb.append("HTTP ");
        sb.append(i);
        sb.append(": ");
        sb.append(str);
        sb.append(". Response: ");
        sb.append(str2 == null ? "No response" : str2);
        super(sb.toString());
        this.responseCode = i;
        this.responseMessage = str;
        this.responseBody = str2;
        this.responseHeaders = map;
    }

    public final boolean is4xx() {
        int i = this.responseCode;
        return 400 <= i && i < 500;
    }
}
