package com.allegion.accesssdk.exceptions;

import com.amplitude.core.events.Plan;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00060\u0001j\u0002`\u00022\u00020\u0003B?\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\t\u0012\b\b\u0002\u0010\f\u001a\u00020\t¢\u0006\u0002\u0010\rJ\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001a\u001a\u00020\tHÆ\u0003J\t\u0010\u001b\u001a\u00020\tHÆ\u0003J\t\u0010\u001c\u001a\u00020\tHÆ\u0003J\t\u0010\u001d\u001a\u00020\tHÆ\u0003JE\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\tHÆ\u0001J\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\"HÖ\u0003J\t\u0010#\u001a\u00020$HÖ\u0001J\b\u0010%\u001a\u00020\tH\u0016R\u000e\u0010\u000e\u001a\u00020\tX\u0082D¢\u0006\u0002\n\u0000R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\f\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u000b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006&"}, d2 = {"Lcom/allegion/accesssdk/exceptions/MobileAccessException;", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "Ljava/io/Serializable;", Plan.AMP_PLAN_SOURCE, "", "mobileAccessExceptionType", "Lcom/allegion/accesssdk/exceptions/MobileAccessExceptionType;", "errorDescription", "", "failureReason", "recoverySuggestion", "helpAnchor", "(Ljava/lang/Throwable;Lcom/allegion/accesssdk/exceptions/MobileAccessExceptionType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "domain", "getErrorDescription", "()Ljava/lang/String;", "getFailureReason", "getHelpAnchor", "getMobileAccessExceptionType", "()Lcom/allegion/accesssdk/exceptions/MobileAccessExceptionType;", "getRecoverySuggestion", "getSource", "()Ljava/lang/Throwable;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "", "hashCode", "", "toString", "AccessSdk_prodRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class MobileAccessException extends RuntimeException implements Serializable {

    @NotNull
    private final String domain;

    @NotNull
    private final String errorDescription;

    @NotNull
    private final String failureReason;

    @NotNull
    private final String helpAnchor;

    @NotNull
    private final MobileAccessExceptionType mobileAccessExceptionType;

    @NotNull
    private final String recoverySuggestion;

    @NotNull
    private final Throwable source;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MobileAccessException(@NotNull Throwable th, @NotNull MobileAccessExceptionType mobileAccessExceptionType) {
        this(th, mobileAccessExceptionType, null, null, null, null, 60, null);
        Intrinsics.checkNotNullParameter(th, Plan.AMP_PLAN_SOURCE);
        Intrinsics.checkNotNullParameter(mobileAccessExceptionType, "mobileAccessExceptionType");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MobileAccessException(@NotNull Throwable th, @NotNull MobileAccessExceptionType mobileAccessExceptionType, @NotNull String str) {
        this(th, mobileAccessExceptionType, str, null, null, null, 56, null);
        Intrinsics.checkNotNullParameter(th, Plan.AMP_PLAN_SOURCE);
        Intrinsics.checkNotNullParameter(mobileAccessExceptionType, "mobileAccessExceptionType");
        Intrinsics.checkNotNullParameter(str, "errorDescription");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MobileAccessException(@NotNull Throwable th, @NotNull MobileAccessExceptionType mobileAccessExceptionType, @NotNull String str, @NotNull String str2) {
        this(th, mobileAccessExceptionType, str, str2, null, null, 48, null);
        Intrinsics.checkNotNullParameter(th, Plan.AMP_PLAN_SOURCE);
        Intrinsics.checkNotNullParameter(mobileAccessExceptionType, "mobileAccessExceptionType");
        Intrinsics.checkNotNullParameter(str, "errorDescription");
        Intrinsics.checkNotNullParameter(str2, "failureReason");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MobileAccessException(@NotNull Throwable th, @NotNull MobileAccessExceptionType mobileAccessExceptionType, @NotNull String str, @NotNull String str2, @NotNull String str3) {
        this(th, mobileAccessExceptionType, str, str2, str3, null, 32, null);
        Intrinsics.checkNotNullParameter(th, Plan.AMP_PLAN_SOURCE);
        Intrinsics.checkNotNullParameter(mobileAccessExceptionType, "mobileAccessExceptionType");
        Intrinsics.checkNotNullParameter(str, "errorDescription");
        Intrinsics.checkNotNullParameter(str2, "failureReason");
        Intrinsics.checkNotNullParameter(str3, "recoverySuggestion");
    }

    public static /* synthetic */ MobileAccessException copy$default(MobileAccessException mobileAccessException, Throwable th, MobileAccessExceptionType mobileAccessExceptionType, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            th = mobileAccessException.source;
        }
        if ((i & 2) != 0) {
            mobileAccessExceptionType = mobileAccessException.mobileAccessExceptionType;
        }
        MobileAccessExceptionType mobileAccessExceptionType2 = mobileAccessExceptionType;
        if ((i & 4) != 0) {
            str = mobileAccessException.errorDescription;
        }
        String str5 = str;
        if ((i & 8) != 0) {
            str2 = mobileAccessException.failureReason;
        }
        String str6 = str2;
        if ((i & 16) != 0) {
            str3 = mobileAccessException.recoverySuggestion;
        }
        String str7 = str3;
        if ((i & 32) != 0) {
            str4 = mobileAccessException.helpAnchor;
        }
        return mobileAccessException.copy(th, mobileAccessExceptionType2, str5, str6, str7, str4);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Throwable getSource() {
        return this.source;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final MobileAccessExceptionType getMobileAccessExceptionType() {
        return this.mobileAccessExceptionType;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getErrorDescription() {
        return this.errorDescription;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getFailureReason() {
        return this.failureReason;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getRecoverySuggestion() {
        return this.recoverySuggestion;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getHelpAnchor() {
        return this.helpAnchor;
    }

    @NotNull
    public final MobileAccessException copy(@NotNull Throwable source, @NotNull MobileAccessExceptionType mobileAccessExceptionType, @NotNull String errorDescription, @NotNull String failureReason, @NotNull String recoverySuggestion, @NotNull String helpAnchor) {
        Intrinsics.checkNotNullParameter(source, Plan.AMP_PLAN_SOURCE);
        Intrinsics.checkNotNullParameter(mobileAccessExceptionType, "mobileAccessExceptionType");
        Intrinsics.checkNotNullParameter(errorDescription, "errorDescription");
        Intrinsics.checkNotNullParameter(failureReason, "failureReason");
        Intrinsics.checkNotNullParameter(recoverySuggestion, "recoverySuggestion");
        Intrinsics.checkNotNullParameter(helpAnchor, "helpAnchor");
        return new MobileAccessException(source, mobileAccessExceptionType, errorDescription, failureReason, recoverySuggestion, helpAnchor);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MobileAccessException)) {
            return false;
        }
        MobileAccessException mobileAccessException = (MobileAccessException) other;
        return Intrinsics.areEqual(this.source, mobileAccessException.source) && this.mobileAccessExceptionType == mobileAccessException.mobileAccessExceptionType && Intrinsics.areEqual(this.errorDescription, mobileAccessException.errorDescription) && Intrinsics.areEqual(this.failureReason, mobileAccessException.failureReason) && Intrinsics.areEqual(this.recoverySuggestion, mobileAccessException.recoverySuggestion) && Intrinsics.areEqual(this.helpAnchor, mobileAccessException.helpAnchor);
    }

    public int hashCode() {
        return (((((((((this.source.hashCode() * 31) + this.mobileAccessExceptionType.hashCode()) * 31) + this.errorDescription.hashCode()) * 31) + this.failureReason.hashCode()) * 31) + this.recoverySuggestion.hashCode()) * 31) + this.helpAnchor.hashCode();
    }

    public /* synthetic */ MobileAccessException(Throwable th, MobileAccessExceptionType mobileAccessExceptionType, String str, String str2, String str3, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(th, mobileAccessExceptionType, (i & 4) != 0 ? "" : str, (i & 8) != 0 ? "" : str2, (i & 16) != 0 ? "" : str3, (i & 32) != 0 ? "" : str4);
    }

    @NotNull
    public final Throwable getSource() {
        return this.source;
    }

    @NotNull
    public final MobileAccessExceptionType getMobileAccessExceptionType() {
        return this.mobileAccessExceptionType;
    }

    @NotNull
    public final String getErrorDescription() {
        return this.errorDescription;
    }

    @NotNull
    public final String getFailureReason() {
        return this.failureReason;
    }

    @NotNull
    public final String getRecoverySuggestion() {
        return this.recoverySuggestion;
    }

    @NotNull
    public final String getHelpAnchor() {
        return this.helpAnchor;
    }

    @JvmOverloads
    public MobileAccessException(@NotNull Throwable th, @NotNull MobileAccessExceptionType mobileAccessExceptionType, @NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4) {
        Intrinsics.checkNotNullParameter(th, Plan.AMP_PLAN_SOURCE);
        Intrinsics.checkNotNullParameter(mobileAccessExceptionType, "mobileAccessExceptionType");
        Intrinsics.checkNotNullParameter(str, "errorDescription");
        Intrinsics.checkNotNullParameter(str2, "failureReason");
        Intrinsics.checkNotNullParameter(str3, "recoverySuggestion");
        Intrinsics.checkNotNullParameter(str4, "helpAnchor");
        this.source = th;
        this.mobileAccessExceptionType = mobileAccessExceptionType;
        this.errorDescription = str;
        this.failureReason = str2;
        this.recoverySuggestion = str3;
        this.helpAnchor = str4;
        this.domain = "com.allegion.MobileAccessSDK";
    }

    @Override // java.lang.Throwable
    @NotNull
    public String toString() {
        return "domain: [" + this.domain + "] errorcode: [" + this.mobileAccessExceptionType.getErrorCode() + "] status: [" + this.errorDescription + "], error: [" + this.source.getLocalizedMessage() + "], errorDescription: [" + this.errorDescription + "], failureReason: [" + this.failureReason + "], recoverySuggestion: [" + this.recoverySuggestion + "], helpAnchor: [" + this.helpAnchor + "]";
    }
}
