package com.amplitude.core.utilities.http;

import ch.qos.logback.core.CoreConstants;
import com.amazonaws.util.DateUtils;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0012J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\tHÆ\u0003JD\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001¢\u0006\u0002\u0010\u001cJ\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\u0006\u0010 \u001a\u00020\u0003J\r\u0010\r\u001a\u00020\u0003H\u0000¢\u0006\u0002\b!J\t\u0010\"\u001a\u00020\u0006HÖ\u0001J\t\u0010#\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/amplitude/core/utilities/http/AnalyticsRequest;", "", "apiKey", "", "events", "minIdLength", "", "diagnostics", "clientUploadTime", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;J)V", "getApiKey", "()Ljava/lang/String;", "getClientUploadTime", "()J", "getDiagnostics", "getEvents", "getMinIdLength", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "sdf", "Ljava/text/SimpleDateFormat;", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;J)Lcom/amplitude/core/utilities/http/AnalyticsRequest;", "equals", "", "other", "getBodyStr", "getClientUploadTime$core", "hashCode", "toString", "core"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class AnalyticsRequest {
    private final String apiKey;
    private final long clientUploadTime;
    private final String diagnostics;
    private final String events;
    private final Integer minIdLength;
    private final SimpleDateFormat sdf;

    public static /* synthetic */ AnalyticsRequest copy$default(AnalyticsRequest analyticsRequest, String str, String str2, Integer num, String str3, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            str = analyticsRequest.apiKey;
        }
        if ((i & 2) != 0) {
            str2 = analyticsRequest.events;
        }
        String str4 = str2;
        if ((i & 4) != 0) {
            num = analyticsRequest.minIdLength;
        }
        Integer num2 = num;
        if ((i & 8) != 0) {
            str3 = analyticsRequest.diagnostics;
        }
        String str5 = str3;
        if ((i & 16) != 0) {
            j = analyticsRequest.clientUploadTime;
        }
        return analyticsRequest.copy(str, str4, num2, str5, j);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getApiKey() {
        return this.apiKey;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getEvents() {
        return this.events;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getMinIdLength() {
        return this.minIdLength;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getDiagnostics() {
        return this.diagnostics;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final long getClientUploadTime() {
        return this.clientUploadTime;
    }

    @NotNull
    public final AnalyticsRequest copy(@NotNull String apiKey, @NotNull String events, @Nullable Integer minIdLength, @Nullable String diagnostics, long clientUploadTime) {
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        Intrinsics.checkNotNullParameter(events, "events");
        return new AnalyticsRequest(apiKey, events, minIdLength, diagnostics, clientUploadTime);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AnalyticsRequest)) {
            return false;
        }
        AnalyticsRequest analyticsRequest = (AnalyticsRequest) other;
        return Intrinsics.areEqual(this.apiKey, analyticsRequest.apiKey) && Intrinsics.areEqual(this.events, analyticsRequest.events) && Intrinsics.areEqual(this.minIdLength, analyticsRequest.minIdLength) && Intrinsics.areEqual(this.diagnostics, analyticsRequest.diagnostics) && this.clientUploadTime == analyticsRequest.clientUploadTime;
    }

    public int hashCode() {
        int iHashCode = ((this.apiKey.hashCode() * 31) + this.events.hashCode()) * 31;
        Integer num = this.minIdLength;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.diagnostics;
        return ((iHashCode2 + (str != null ? str.hashCode() : 0)) * 31) + Long.hashCode(this.clientUploadTime);
    }

    @NotNull
    public String toString() {
        return "AnalyticsRequest(apiKey=" + this.apiKey + ", events=" + this.events + ", minIdLength=" + this.minIdLength + ", diagnostics=" + this.diagnostics + ", clientUploadTime=" + this.clientUploadTime + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }

    public AnalyticsRequest(@NotNull String str, @NotNull String str2, @Nullable Integer num, @Nullable String str3, long j) {
        Intrinsics.checkNotNullParameter(str, "apiKey");
        Intrinsics.checkNotNullParameter(str2, "events");
        this.apiKey = str;
        this.events = str2;
        this.minIdLength = num;
        this.diagnostics = str3;
        this.clientUploadTime = j;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(DateUtils.ISO8601_DATE_PATTERN, Locale.US);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        this.sdf = simpleDateFormat;
    }

    @NotNull
    public final String getApiKey() {
        return this.apiKey;
    }

    @NotNull
    public final String getEvents() {
        return this.events;
    }

    @Nullable
    public final Integer getMinIdLength() {
        return this.minIdLength;
    }

    @Nullable
    public final String getDiagnostics() {
        return this.diagnostics;
    }

    public /* synthetic */ AnalyticsRequest(String str, String str2, Integer num, String str3, long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i & 4) != 0 ? null : num, (i & 8) != 0 ? null : str3, (i & 16) != 0 ? System.currentTimeMillis() : j);
    }

    public final long getClientUploadTime() {
        return this.clientUploadTime;
    }

    @NotNull
    public final String getBodyStr() {
        StringBuilder sb = new StringBuilder();
        sb.append("{\"api_key\":\"" + this.apiKey + "\",\"client_upload_time\":\"" + getClientUploadTime$core() + "\",\"events\":" + this.events);
        if (this.minIdLength != null) {
            sb.append(",\"options\":{\"min_id_length\":" + this.minIdLength + CoreConstants.CURLY_RIGHT);
        }
        if (this.diagnostics != null) {
            sb.append(",\"request_metadata\":{\"sdk\":" + this.diagnostics + CoreConstants.CURLY_RIGHT);
        }
        sb.append("}");
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    @NotNull
    public final String getClientUploadTime$core() {
        String str = this.sdf.format(new Date(this.clientUploadTime));
        Intrinsics.checkNotNullExpressionValue(str, "sdf.format(Date(clientUploadTime))");
        return str;
    }
}
