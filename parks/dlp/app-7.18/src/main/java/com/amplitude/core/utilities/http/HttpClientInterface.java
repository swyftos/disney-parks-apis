package com.amplitude.core.utilities.http;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0007À\u0006\u0001"}, d2 = {"Lcom/amplitude/core/utilities/http/HttpClientInterface;", "", "upload", "Lcom/amplitude/core/utilities/http/AnalyticsResponse;", "events", "", "diagnostics", "core"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface HttpClientInterface {
    @NotNull
    AnalyticsResponse upload(@NotNull String events, @Nullable String diagnostics);

    static /* synthetic */ AnalyticsResponse upload$default(HttpClientInterface httpClientInterface, String str, String str2, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: upload");
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        return httpClientInterface.upload(str, str2);
    }
}
