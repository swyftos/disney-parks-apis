package com.disney.id.android.model;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.bridge.IdentityBridge;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J+\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/disney/id/android/model/RegisterResult;", C4Constants.LogDomain.DEFAULT, IdentityBridge.USER, "Lcom/disney/id/android/model/GraphGuest;", "tokens", "Lcom/disney/id/android/model/LoginTokens;", "oneIDToken", "Lcom/disney/id/android/model/OneIDToken;", "<init>", "(Lcom/disney/id/android/model/GraphGuest;Lcom/disney/id/android/model/LoginTokens;Lcom/disney/id/android/model/OneIDToken;)V", "getUser", "()Lcom/disney/id/android/model/GraphGuest;", "getTokens", "()Lcom/disney/id/android/model/LoginTokens;", "getOneIDToken", "()Lcom/disney/id/android/model/OneIDToken;", "component1", "component2", "component3", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", C4Constants.LogDomain.DEFAULT, "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class RegisterResult {
    public static final int $stable = 8;

    @SerializedName("oneIDToken")
    @Nullable
    private final OneIDToken oneIDToken;

    @SerializedName("tokens")
    @Nullable
    private final LoginTokens tokens;

    @SerializedName(IdentityBridge.USER)
    @NotNull
    private final GraphGuest user;

    public RegisterResult(@NotNull GraphGuest graphGuest, @Nullable LoginTokens loginTokens, @Nullable OneIDToken oneIDToken) {
        Intrinsics.checkNotNullParameter(graphGuest, IdentityBridge.USER);
        this.user = graphGuest;
        this.tokens = loginTokens;
        this.oneIDToken = oneIDToken;
    }

    public static /* synthetic */ RegisterResult copy$default(RegisterResult registerResult, GraphGuest graphGuest, LoginTokens loginTokens, OneIDToken oneIDToken, int i, Object obj) {
        if ((i & 1) != 0) {
            graphGuest = registerResult.user;
        }
        if ((i & 2) != 0) {
            loginTokens = registerResult.tokens;
        }
        if ((i & 4) != 0) {
            oneIDToken = registerResult.oneIDToken;
        }
        return registerResult.copy(graphGuest, loginTokens, oneIDToken);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final GraphGuest getUser() {
        return this.user;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final LoginTokens getTokens() {
        return this.tokens;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final OneIDToken getOneIDToken() {
        return this.oneIDToken;
    }

    @NotNull
    public final RegisterResult copy(@NotNull GraphGuest user, @Nullable LoginTokens tokens, @Nullable OneIDToken oneIDToken) {
        Intrinsics.checkNotNullParameter(user, IdentityBridge.USER);
        return new RegisterResult(user, tokens, oneIDToken);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RegisterResult)) {
            return false;
        }
        RegisterResult registerResult = (RegisterResult) other;
        return Intrinsics.areEqual(this.user, registerResult.user) && Intrinsics.areEqual(this.tokens, registerResult.tokens) && Intrinsics.areEqual(this.oneIDToken, registerResult.oneIDToken);
    }

    @Nullable
    public final OneIDToken getOneIDToken() {
        return this.oneIDToken;
    }

    @Nullable
    public final LoginTokens getTokens() {
        return this.tokens;
    }

    @NotNull
    public final GraphGuest getUser() {
        return this.user;
    }

    public int hashCode() {
        int iHashCode = this.user.hashCode() * 31;
        LoginTokens loginTokens = this.tokens;
        int iHashCode2 = (iHashCode + (loginTokens == null ? 0 : loginTokens.hashCode())) * 31;
        OneIDToken oneIDToken = this.oneIDToken;
        return iHashCode2 + (oneIDToken != null ? oneIDToken.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "RegisterResult(user=" + this.user + ", tokens=" + this.tokens + ", oneIDToken=" + this.oneIDToken + ")";
    }
}
