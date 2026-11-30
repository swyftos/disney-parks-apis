package bb;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: bb.t, reason: from toString */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0087\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B3\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00028\u0000\u0012\u0006\u0010\t\u001a\u00020\b\u0012\n\u0010\f\u001a\u00060\nj\u0002`\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0002HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u0012R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u0010R\u0017\u0010\u0007\u001a\u00028\u00008\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001d\u001a\u0004\b\u001a\u0010\u001eR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u0017\u0010!R\u001b\u0010\f\u001a\u00060\nj\u0002`\u000b8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%¨\u0006&"}, d2 = {"Lbb/t;", "T", "", "", "statusCode", "", "statusMessage", "payload", "Lbb/j;", "headers", "", "Lapptentive/com/android/core/TimeInterval;", "duration", "<init>", "(ILjava/lang/String;Ljava/lang/Object;Lbb/j;D)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "c", "b", "Ljava/lang/String;", "getStatusMessage", "Ljava/lang/Object;", "()Ljava/lang/Object;", "d", "Lbb/j;", "()Lbb/j;", "e", "D", "getDuration", "()D", "apptentive-core_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class HttpResponse<T> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final int statusCode;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    private final String statusMessage;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    private final T payload;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    private final j headers;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    private final double duration;

    public HttpResponse(int i, @NotNull String str, T t, @NotNull j jVar, double d) {
        Intrinsics.checkNotNullParameter(str, "statusMessage");
        Intrinsics.checkNotNullParameter(jVar, "headers");
        this.statusCode = i;
        this.statusMessage = str;
        this.payload = t;
        this.headers = jVar;
        this.duration = d;
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final j getHeaders() {
        return this.headers;
    }

    public final T b() {
        return this.payload;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final int getStatusCode() {
        return this.statusCode;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HttpResponse)) {
            return false;
        }
        HttpResponse httpResponse = (HttpResponse) other;
        return this.statusCode == httpResponse.statusCode && Intrinsics.areEqual(this.statusMessage, httpResponse.statusMessage) && Intrinsics.areEqual(this.payload, httpResponse.payload) && Intrinsics.areEqual(this.headers, httpResponse.headers) && Double.compare(this.duration, httpResponse.duration) == 0;
    }

    public int hashCode() {
        int iHashCode = ((Integer.hashCode(this.statusCode) * 31) + this.statusMessage.hashCode()) * 31;
        T t = this.payload;
        return ((((iHashCode + (t == null ? 0 : t.hashCode())) * 31) + this.headers.hashCode()) * 31) + Double.hashCode(this.duration);
    }

    @NotNull
    public String toString() {
        return "HttpResponse(statusCode=" + this.statusCode + ", statusMessage=" + this.statusMessage + ", payload=" + this.payload + ", headers=" + this.headers + ", duration=" + this.duration + ')';
    }
}
