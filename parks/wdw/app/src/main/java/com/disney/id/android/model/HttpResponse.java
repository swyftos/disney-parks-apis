package com.disney.id.android.model;

import com.couchbase.lite.internal.core.C4Constants;
import com.couchbase.lite.internal.core.C4Replicator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.BufferedSource;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\bHÆ\u0003J5\u0010\u0014\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0006HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0004HÖ\u0001R\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001a"}, d2 = {"Lcom/disney/id/android/model/HttpResponse;", C4Constants.LogDomain.DEFAULT, C4Replicator.REPLICATOR_OPTION_EXTRA_HEADERS, C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, "statusCode", C4Constants.LogDomain.DEFAULT, "body", "Lokio/BufferedSource;", "<init>", "(Ljava/util/Map;ILokio/BufferedSource;)V", "getHeaders", "()Ljava/util/Map;", "getStatusCode", "()I", "getBody", "()Lokio/BufferedSource;", "component1", "component2", "component3", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", "toString", "IdentityStreamingInterface"}, k = 1, mv = {2, 0, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class HttpResponse {

    @Nullable
    private final BufferedSource body;

    @NotNull
    private final Map<String, String> headers;
    private final int statusCode;

    public HttpResponse(@NotNull Map<String, String> map, int i, @Nullable BufferedSource bufferedSource) {
        Intrinsics.checkNotNullParameter(map, C4Replicator.REPLICATOR_OPTION_EXTRA_HEADERS);
        this.headers = map;
        this.statusCode = i;
        this.body = bufferedSource;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ HttpResponse copy$default(HttpResponse httpResponse, Map map, int i, BufferedSource bufferedSource, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            map = httpResponse.headers;
        }
        if ((i2 & 2) != 0) {
            i = httpResponse.statusCode;
        }
        if ((i2 & 4) != 0) {
            bufferedSource = httpResponse.body;
        }
        return httpResponse.copy(map, i, bufferedSource);
    }

    @NotNull
    public final Map<String, String> component1() {
        return this.headers;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getStatusCode() {
        return this.statusCode;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final BufferedSource getBody() {
        return this.body;
    }

    @NotNull
    public final HttpResponse copy(@NotNull Map<String, String> headers, int statusCode, @Nullable BufferedSource body) {
        Intrinsics.checkNotNullParameter(headers, C4Replicator.REPLICATOR_OPTION_EXTRA_HEADERS);
        return new HttpResponse(headers, statusCode, body);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HttpResponse)) {
            return false;
        }
        HttpResponse httpResponse = (HttpResponse) other;
        return Intrinsics.areEqual(this.headers, httpResponse.headers) && this.statusCode == httpResponse.statusCode && Intrinsics.areEqual(this.body, httpResponse.body);
    }

    @Nullable
    public final BufferedSource getBody() {
        return this.body;
    }

    @NotNull
    public final Map<String, String> getHeaders() {
        return this.headers;
    }

    public final int getStatusCode() {
        return this.statusCode;
    }

    public int hashCode() {
        int iHashCode = ((this.headers.hashCode() * 31) + Integer.hashCode(this.statusCode)) * 31;
        BufferedSource bufferedSource = this.body;
        return iHashCode + (bufferedSource == null ? 0 : bufferedSource.hashCode());
    }

    @NotNull
    public String toString() {
        return "HttpResponse(headers=" + this.headers + ", statusCode=" + this.statusCode + ", body=" + this.body + ")";
    }

    public /* synthetic */ HttpResponse(Map map, int i, BufferedSource bufferedSource, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(map, i, (i2 & 4) != 0 ? null : bufferedSource);
    }
}
