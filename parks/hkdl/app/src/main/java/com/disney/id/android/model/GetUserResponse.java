package com.disney.id.android.model;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/disney/id/android/model/GetUserResponse;", "", "getUserBySwid", "Lcom/disney/id/android/model/UserNode;", "<init>", "(Lcom/disney/id/android/model/UserNode;)V", "getGetUserBySwid", "()Lcom/disney/id/android/model/UserNode;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class GetUserResponse {
    public static final int $stable = 8;

    @SerializedName("getUserBySwid")
    private final UserNode getUserBySwid;

    public GetUserResponse(UserNode userNode) {
        this.getUserBySwid = userNode;
    }

    public static /* synthetic */ GetUserResponse copy$default(GetUserResponse getUserResponse, UserNode userNode, int i, Object obj) {
        if ((i & 1) != 0) {
            userNode = getUserResponse.getUserBySwid;
        }
        return getUserResponse.copy(userNode);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final UserNode getGetUserBySwid() {
        return this.getUserBySwid;
    }

    public final GetUserResponse copy(UserNode getUserBySwid) {
        return new GetUserResponse(getUserBySwid);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof GetUserResponse) && Intrinsics.areEqual(this.getUserBySwid, ((GetUserResponse) other).getUserBySwid);
    }

    public final UserNode getGetUserBySwid() {
        return this.getUserBySwid;
    }

    public int hashCode() {
        UserNode userNode = this.getUserBySwid;
        if (userNode == null) {
            return 0;
        }
        return userNode.hashCode();
    }

    public String toString() {
        return "GetUserResponse(getUserBySwid=" + this.getUserBySwid + ")";
    }
}
