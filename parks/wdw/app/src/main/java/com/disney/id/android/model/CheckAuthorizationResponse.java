package com.disney.id.android.model;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.Guest;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/disney/id/android/model/CheckAuthorizationResponse;", C4Constants.LogDomain.DEFAULT, Guest.ETAG, "Lcom/disney/id/android/model/Etag;", "<init>", "(Lcom/disney/id/android/model/Etag;)V", "getEtag", "()Lcom/disney/id/android/model/Etag;", "component1", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", C4Constants.LogDomain.DEFAULT, "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class CheckAuthorizationResponse {
    public static final int $stable = 0;

    @SerializedName("checkAuthorization")
    @NotNull
    private final Etag etag;

    public CheckAuthorizationResponse(@NotNull Etag etag) {
        Intrinsics.checkNotNullParameter(etag, Guest.ETAG);
        this.etag = etag;
    }

    public static /* synthetic */ CheckAuthorizationResponse copy$default(CheckAuthorizationResponse checkAuthorizationResponse, Etag etag, int i, Object obj) {
        if ((i & 1) != 0) {
            etag = checkAuthorizationResponse.etag;
        }
        return checkAuthorizationResponse.copy(etag);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Etag getEtag() {
        return this.etag;
    }

    @NotNull
    public final CheckAuthorizationResponse copy(@NotNull Etag etag) {
        Intrinsics.checkNotNullParameter(etag, Guest.ETAG);
        return new CheckAuthorizationResponse(etag);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof CheckAuthorizationResponse) && Intrinsics.areEqual(this.etag, ((CheckAuthorizationResponse) other).etag);
    }

    @NotNull
    public final Etag getEtag() {
        return this.etag;
    }

    public int hashCode() {
        return this.etag.hashCode();
    }

    @NotNull
    public String toString() {
        return "CheckAuthorizationResponse(etag=" + this.etag + ")";
    }
}
