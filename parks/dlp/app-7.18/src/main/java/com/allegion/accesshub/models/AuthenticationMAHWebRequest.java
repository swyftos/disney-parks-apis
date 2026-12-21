package com.allegion.accesshub.models;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(bv = {}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000b\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\u0015\u0010\u0005\u001a\u00020\u00002\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002HÆ\u0001J\t\u0010\u0006\u001a\u00020\u0002HÖ\u0001J\t\u0010\b\u001a\u00020\u0007HÖ\u0001J\u0013\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0012"}, d2 = {"Lcom/allegion/accesshub/models/AuthenticationMAHWebRequest;", "", "", "component1", "inviteSecret", "copy", "toString", "", "hashCode", "other", "", "equals", "a", "Ljava/lang/String;", "getInviteSecret", "()Ljava/lang/String;", "<init>", "(Ljava/lang/String;)V", "AccessHub_prodRelease"}, k = 1, mv = {1, 4, 3})
public final /* data */ class AuthenticationMAHWebRequest {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @SerializedName("InviteSecret")
    @Nullable
    private final String inviteSecret;

    /* JADX WARN: Illegal instructions before constructor call */
    public AuthenticationMAHWebRequest() {
        String str = null;
        this(str, 1, str);
    }

    public AuthenticationMAHWebRequest(@Nullable String str) {
        this.inviteSecret = str;
    }

    public static /* synthetic */ AuthenticationMAHWebRequest copy$default(AuthenticationMAHWebRequest authenticationMAHWebRequest, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = authenticationMAHWebRequest.inviteSecret;
        }
        return authenticationMAHWebRequest.copy(str);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getInviteSecret() {
        return this.inviteSecret;
    }

    @NotNull
    public final AuthenticationMAHWebRequest copy(@Nullable String inviteSecret) {
        return new AuthenticationMAHWebRequest(inviteSecret);
    }

    public boolean equals(@Nullable Object other) {
        if (this != other) {
            return (other instanceof AuthenticationMAHWebRequest) && Intrinsics.areEqual(this.inviteSecret, ((AuthenticationMAHWebRequest) other).inviteSecret);
        }
        return true;
    }

    @Nullable
    public final String getInviteSecret() {
        return this.inviteSecret;
    }

    public int hashCode() {
        String str = this.inviteSecret;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    @NotNull
    public String toString() {
        return "AuthenticationMAHWebRequest(inviteSecret=" + this.inviteSecret + ")";
    }

    public /* synthetic */ AuthenticationMAHWebRequest(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str);
    }
}
