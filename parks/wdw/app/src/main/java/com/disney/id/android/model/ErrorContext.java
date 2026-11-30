package com.disney.id.android.model;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/disney/id/android/model/ErrorContext;", C4Constants.LogDomain.DEFAULT, "httpResponse", "Lcom/disney/id/android/model/HttpResponse;", "message", C4Constants.LogDomain.DEFAULT, "<init>", "(Lcom/disney/id/android/model/HttpResponse;Ljava/lang/String;)V", "getHttpResponse", "()Lcom/disney/id/android/model/HttpResponse;", "getMessage", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "IdentityStreamingInterface"}, k = 1, mv = {2, 0, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class ErrorContext {

    @Nullable
    private final HttpResponse httpResponse;

    @Nullable
    private final String message;

    /* JADX WARN: Multi-variable type inference failed */
    public ErrorContext() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ ErrorContext copy$default(ErrorContext errorContext, HttpResponse httpResponse, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            httpResponse = errorContext.httpResponse;
        }
        if ((i & 2) != 0) {
            str = errorContext.message;
        }
        return errorContext.copy(httpResponse, str);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final HttpResponse getHttpResponse() {
        return this.httpResponse;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    @NotNull
    public final ErrorContext copy(@Nullable HttpResponse httpResponse, @Nullable String message) {
        return new ErrorContext(httpResponse, message);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ErrorContext)) {
            return false;
        }
        ErrorContext errorContext = (ErrorContext) other;
        return Intrinsics.areEqual(this.httpResponse, errorContext.httpResponse) && Intrinsics.areEqual(this.message, errorContext.message);
    }

    @Nullable
    public final HttpResponse getHttpResponse() {
        return this.httpResponse;
    }

    @Nullable
    public final String getMessage() {
        return this.message;
    }

    public int hashCode() {
        HttpResponse httpResponse = this.httpResponse;
        int iHashCode = (httpResponse == null ? 0 : httpResponse.hashCode()) * 31;
        String str = this.message;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ErrorContext(httpResponse=" + this.httpResponse + ", message=" + this.message + ")";
    }

    public ErrorContext(@Nullable HttpResponse httpResponse, @Nullable String str) {
        this.httpResponse = httpResponse;
        this.message = str;
    }

    public /* synthetic */ ErrorContext(HttpResponse httpResponse, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : httpResponse, (i & 2) != 0 ? null : str);
    }
}
