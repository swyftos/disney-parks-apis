package com.disney.id.android.model;

import com.couchbase.lite.internal.core.C4Constants;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/disney/id/android/model/GetGuestResponse;", C4Constants.LogDomain.DEFAULT, "getUserBySwid", "Lcom/disney/id/android/model/User;", "<init>", "(Lcom/disney/id/android/model/User;)V", "getGetUserBySwid", "()Lcom/disney/id/android/model/User;", "component1", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", C4Constants.LogDomain.DEFAULT, "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class GetGuestResponse {
    public static final int $stable = 8;

    @SerializedName("getUserBySwid")
    @NotNull
    private final User getUserBySwid;

    public GetGuestResponse(@NotNull User user) {
        Intrinsics.checkNotNullParameter(user, "getUserBySwid");
        this.getUserBySwid = user;
    }

    public static /* synthetic */ GetGuestResponse copy$default(GetGuestResponse getGuestResponse, User user, int i, Object obj) {
        if ((i & 1) != 0) {
            user = getGuestResponse.getUserBySwid;
        }
        return getGuestResponse.copy(user);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final User getGetUserBySwid() {
        return this.getUserBySwid;
    }

    @NotNull
    public final GetGuestResponse copy(@NotNull User getUserBySwid) {
        Intrinsics.checkNotNullParameter(getUserBySwid, "getUserBySwid");
        return new GetGuestResponse(getUserBySwid);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof GetGuestResponse) && Intrinsics.areEqual(this.getUserBySwid, ((GetGuestResponse) other).getUserBySwid);
    }

    @NotNull
    public final User getGetUserBySwid() {
        return this.getUserBySwid;
    }

    public int hashCode() {
        return this.getUserBySwid.hashCode();
    }

    @NotNull
    public String toString() {
        return "GetGuestResponse(getUserBySwid=" + this.getUserBySwid + ")";
    }
}
