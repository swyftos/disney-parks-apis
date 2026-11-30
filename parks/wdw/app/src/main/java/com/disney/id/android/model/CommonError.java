package com.disney.id.android.model;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.core.utilities.SensitiveDataObfuscator;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00060\u0001j\u0002`\u0002B#\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\bHÆ\u0003J)\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\bHÖ\u0001R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001c"}, d2 = {"Lcom/disney/id/android/model/CommonError;", "Ljava/lang/Error;", "Lkotlin/Error;", SensitiveDataObfuscator.SharedKeys.CODE, "Lcom/disney/id/android/model/ErrorCode;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "Lcom/disney/id/android/model/ErrorContext;", "canonicalCode", C4Constants.LogDomain.DEFAULT, "<init>", "(Lcom/disney/id/android/model/ErrorCode;Lcom/disney/id/android/model/ErrorContext;Ljava/lang/String;)V", "getCode", "()Lcom/disney/id/android/model/ErrorCode;", "getContext", "()Lcom/disney/id/android/model/ErrorContext;", "getCanonicalCode", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", C4Constants.LogDomain.DEFAULT, "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "IdentityStreamingInterface"}, k = 1, mv = {2, 0, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class CommonError extends Error {

    @Nullable
    private final String canonicalCode;

    @NotNull
    private final ErrorCode code;

    @NotNull
    private final ErrorContext context;

    public /* synthetic */ CommonError(ErrorCode errorCode, ErrorContext errorContext, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(errorCode, errorContext, (i & 4) != 0 ? null : str);
    }

    public static /* synthetic */ CommonError copy$default(CommonError commonError, ErrorCode errorCode, ErrorContext errorContext, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            errorCode = commonError.code;
        }
        if ((i & 2) != 0) {
            errorContext = commonError.context;
        }
        if ((i & 4) != 0) {
            str = commonError.canonicalCode;
        }
        return commonError.copy(errorCode, errorContext, str);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ErrorCode getCode() {
        return this.code;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ErrorContext getContext() {
        return this.context;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCanonicalCode() {
        return this.canonicalCode;
    }

    @NotNull
    public final CommonError copy(@NotNull ErrorCode code, @NotNull ErrorContext context, @Nullable String canonicalCode) {
        Intrinsics.checkNotNullParameter(code, SensitiveDataObfuscator.SharedKeys.CODE);
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        return new CommonError(code, context, canonicalCode);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CommonError)) {
            return false;
        }
        CommonError commonError = (CommonError) other;
        return this.code == commonError.code && Intrinsics.areEqual(this.context, commonError.context) && Intrinsics.areEqual(this.canonicalCode, commonError.canonicalCode);
    }

    @Nullable
    public final String getCanonicalCode() {
        return this.canonicalCode;
    }

    @NotNull
    public final ErrorCode getCode() {
        return this.code;
    }

    @NotNull
    public final ErrorContext getContext() {
        return this.context;
    }

    public int hashCode() {
        int iHashCode = ((this.code.hashCode() * 31) + this.context.hashCode()) * 31;
        String str = this.canonicalCode;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @Override // java.lang.Throwable
    @NotNull
    public String toString() {
        return "CommonError(code=" + this.code + ", context=" + this.context + ", canonicalCode=" + this.canonicalCode + ")";
    }

    public CommonError(@NotNull ErrorCode errorCode, @NotNull ErrorContext errorContext, @Nullable String str) {
        Intrinsics.checkNotNullParameter(errorCode, SensitiveDataObfuscator.SharedKeys.CODE);
        Intrinsics.checkNotNullParameter(errorContext, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        this.code = errorCode;
        this.context = errorContext;
        this.canonicalCode = str;
    }
}
