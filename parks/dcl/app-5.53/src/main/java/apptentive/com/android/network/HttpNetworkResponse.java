package apptentive.com.android.network;

import com.adobe.marketing.mobile.analytics.internal.AnalyticsConstants;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: HttpNetworkResponse.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\n\u0010\f\u001a\u00060\nj\u0002`\u000b¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\u0004¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001b\u0010\u0010R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\u001f\u001a\u0004\b \u0010!R\u001b\u0010\f\u001a\u00060\nj\u0002`\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\"\u001a\u0004\b#\u0010$¨\u0006%"}, d2 = {"Lapptentive/com/android/network/HttpNetworkResponse;", "", "", "statusCode", "", "statusMessage", "", "data", "Lapptentive/com/android/network/HttpHeaders;", AnalyticsConstants.EventDataKeys.Analytics.HEADERS_RESPONSE, "", "Lapptentive/com/android/core/TimeInterval;", "duration", "<init>", "(ILjava/lang/String;[BLapptentive/com/android/network/HttpHeaders;D)V", "asString", "()Ljava/lang/String;", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "I", "getStatusCode", "Ljava/lang/String;", "getStatusMessage", "[B", "getData", "()[B", "Lapptentive/com/android/network/HttpHeaders;", "getHeaders", "()Lapptentive/com/android/network/HttpHeaders;", "D", "getDuration", "()D", "apptentive-core_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class HttpNetworkResponse {
    private final byte[] data;
    private final double duration;
    private final HttpHeaders headers;
    private final int statusCode;
    private final String statusMessage;

    public String toString() {
        return "HttpNetworkResponse(statusCode=" + this.statusCode + ", statusMessage=" + this.statusMessage + ", data=" + Arrays.toString(this.data) + ", headers=" + this.headers + ", duration=" + this.duration + ')';
    }

    public HttpNetworkResponse(int i, String str, byte[] bArr, HttpHeaders httpHeaders, double d) {
        Intrinsics.checkNotNullParameter(str, "statusMessage");
        Intrinsics.checkNotNullParameter(bArr, "data");
        Intrinsics.checkNotNullParameter(httpHeaders, AnalyticsConstants.EventDataKeys.Analytics.HEADERS_RESPONSE);
        this.statusCode = i;
        this.statusMessage = str;
        this.data = bArr;
        this.headers = httpHeaders;
        this.duration = d;
    }

    public final int getStatusCode() {
        return this.statusCode;
    }

    public final String getStatusMessage() {
        return this.statusMessage;
    }

    public final byte[] getData() {
        return this.data;
    }

    public final HttpHeaders getHeaders() {
        return this.headers;
    }

    public final double getDuration() {
        return this.duration;
    }

    public final String asString() {
        return new String(this.data, Charsets.UTF_8);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(HttpNetworkResponse.class, other != null ? other.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type apptentive.com.android.network.HttpNetworkResponse");
        HttpNetworkResponse httpNetworkResponse = (HttpNetworkResponse) other;
        return this.statusCode == httpNetworkResponse.statusCode && Intrinsics.areEqual(this.statusMessage, httpNetworkResponse.statusMessage) && Arrays.equals(this.data, httpNetworkResponse.data) && Intrinsics.areEqual(this.headers, httpNetworkResponse.headers) && this.duration == httpNetworkResponse.duration;
    }

    public int hashCode() {
        return (((((((this.statusCode * 31) + this.statusMessage.hashCode()) * 31) + Arrays.hashCode(this.data)) * 31) + this.headers.hashCode()) * 31) + Double.hashCode(this.duration);
    }
}
