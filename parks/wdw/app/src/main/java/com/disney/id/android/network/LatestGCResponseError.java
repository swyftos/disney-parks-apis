package com.disney.id.android.network;

import com.couchbase.lite.internal.core.C4Constants;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B%\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/disney/id/android/network/LatestGCResponseError;", C4Constants.LogDomain.DEFAULT, "keyCategory", C4Constants.LogDomain.DEFAULT, "errors", C4Constants.LogDomain.DEFAULT, "Lcom/disney/id/android/network/LatestGCResponseFieldError;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getKeyCategory", "()Ljava/lang/String;", "getErrors", "()Ljava/util/List;", "component1", "component2", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class LatestGCResponseError {
    public static final int $stable = 8;

    @SerializedName("errors")
    @Nullable
    private final List<LatestGCResponseFieldError> errors;

    @SerializedName("keyCategory")
    @Nullable
    private final String keyCategory;

    /* JADX WARN: Multi-variable type inference failed */
    public LatestGCResponseError() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LatestGCResponseError copy$default(LatestGCResponseError latestGCResponseError, String str, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = latestGCResponseError.keyCategory;
        }
        if ((i & 2) != 0) {
            list = latestGCResponseError.errors;
        }
        return latestGCResponseError.copy(str, list);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getKeyCategory() {
        return this.keyCategory;
    }

    @Nullable
    public final List<LatestGCResponseFieldError> component2() {
        return this.errors;
    }

    @NotNull
    public final LatestGCResponseError copy(@Nullable String keyCategory, @Nullable List<LatestGCResponseFieldError> errors) {
        return new LatestGCResponseError(keyCategory, errors);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LatestGCResponseError)) {
            return false;
        }
        LatestGCResponseError latestGCResponseError = (LatestGCResponseError) other;
        return Intrinsics.areEqual(this.keyCategory, latestGCResponseError.keyCategory) && Intrinsics.areEqual(this.errors, latestGCResponseError.errors);
    }

    @Nullable
    public final List<LatestGCResponseFieldError> getErrors() {
        return this.errors;
    }

    @Nullable
    public final String getKeyCategory() {
        return this.keyCategory;
    }

    public int hashCode() {
        String str = this.keyCategory;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<LatestGCResponseFieldError> list = this.errors;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "LatestGCResponseError(keyCategory=" + this.keyCategory + ", errors=" + this.errors + ")";
    }

    public LatestGCResponseError(@Nullable String str, @Nullable List<LatestGCResponseFieldError> list) {
        this.keyCategory = str;
        this.errors = list;
    }

    public /* synthetic */ LatestGCResponseError(String str, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : list);
    }
}
