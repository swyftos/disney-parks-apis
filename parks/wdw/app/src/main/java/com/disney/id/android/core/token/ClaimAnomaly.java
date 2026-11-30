package com.disney.id.android.core.token;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/id/android/core/token/ClaimAnomaly;", C4Constants.LogDomain.DEFAULT, "claim", C4Constants.LogDomain.DEFAULT, "found", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getClaim", "()Ljava/lang/String;", "getFound", "component1", "component2", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class ClaimAnomaly {
    public static final int $stable = 0;

    @NotNull
    private final String claim;

    @NotNull
    private final String found;

    public ClaimAnomaly(@NotNull String str, @NotNull String str2) {
        Intrinsics.checkNotNullParameter(str, "claim");
        Intrinsics.checkNotNullParameter(str2, "found");
        this.claim = str;
        this.found = str2;
    }

    public static /* synthetic */ ClaimAnomaly copy$default(ClaimAnomaly claimAnomaly, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = claimAnomaly.claim;
        }
        if ((i & 2) != 0) {
            str2 = claimAnomaly.found;
        }
        return claimAnomaly.copy(str, str2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getClaim() {
        return this.claim;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getFound() {
        return this.found;
    }

    @NotNull
    public final ClaimAnomaly copy(@NotNull String claim, @NotNull String found) {
        Intrinsics.checkNotNullParameter(claim, "claim");
        Intrinsics.checkNotNullParameter(found, "found");
        return new ClaimAnomaly(claim, found);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ClaimAnomaly)) {
            return false;
        }
        ClaimAnomaly claimAnomaly = (ClaimAnomaly) other;
        return Intrinsics.areEqual(this.claim, claimAnomaly.claim) && Intrinsics.areEqual(this.found, claimAnomaly.found);
    }

    @NotNull
    public final String getClaim() {
        return this.claim;
    }

    @NotNull
    public final String getFound() {
        return this.found;
    }

    public int hashCode() {
        return (this.claim.hashCode() * 31) + this.found.hashCode();
    }

    @NotNull
    public String toString() {
        return "ClaimAnomaly(claim=" + this.claim + ", found=" + this.found + ")";
    }
}
