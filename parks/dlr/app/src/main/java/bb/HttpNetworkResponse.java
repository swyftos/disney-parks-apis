package bb;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: bb.p, reason: from toString */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\n\u0010\f\u001a\u00060\nj\u0002`\u000b¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\u0004¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0018\u001a\u0004\b\u0019\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u0010R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001a\u0010\u001fR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b \u0010\"R\u001b\u0010\f\u001a\u00060\nj\u0002`\u000b8\u0006¢\u0006\f\n\u0004\b\u0019\u0010#\u001a\u0004\b\u001d\u0010$¨\u0006%"}, d2 = {"Lbb/p;", "", "", "statusCode", "", "statusMessage", "", "data", "Lbb/j;", "headers", "", "Lapptentive/com/android/core/TimeInterval;", "duration", "<init>", "(ILjava/lang/String;[BLbb/j;D)V", "a", "()Ljava/lang/String;", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "I", "e", "b", "Ljava/lang/String;", "f", "c", "[B", "()[B", "d", "Lbb/j;", "()Lbb/j;", "D", "()D", "apptentive-core_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class HttpNetworkResponse {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final int statusCode;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    private final String statusMessage;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    private final byte[] data;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    private final j headers;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    private final double duration;

    public HttpNetworkResponse(int i, @NotNull String str, @NotNull byte[] bArr, @NotNull j jVar, double d) {
        Intrinsics.checkNotNullParameter(str, "statusMessage");
        Intrinsics.checkNotNullParameter(bArr, "data");
        Intrinsics.checkNotNullParameter(jVar, "headers");
        this.statusCode = i;
        this.statusMessage = str;
        this.data = bArr;
        this.headers = jVar;
        this.duration = d;
    }

    @NotNull
    public final String a() {
        return new String(this.data, Charsets.UTF_8);
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final byte[] getData() {
        return this.data;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final double getDuration() {
        return this.duration;
    }

    @NotNull
    /* JADX INFO: renamed from: d, reason: from getter */
    public final j getHeaders() {
        return this.headers;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final int getStatusCode() {
        return this.statusCode;
    }

    public boolean equals(@Nullable Object other) {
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

    @NotNull
    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getStatusMessage() {
        return this.statusMessage;
    }

    public int hashCode() {
        return (((((((this.statusCode * 31) + this.statusMessage.hashCode()) * 31) + Arrays.hashCode(this.data)) * 31) + this.headers.hashCode()) * 31) + Double.hashCode(this.duration);
    }

    @NotNull
    public String toString() {
        return "HttpNetworkResponse(statusCode=" + this.statusCode + ", statusMessage=" + this.statusMessage + ", data=" + Arrays.toString(this.data) + ", headers=" + this.headers + ", duration=" + this.duration + ')';
    }
}
