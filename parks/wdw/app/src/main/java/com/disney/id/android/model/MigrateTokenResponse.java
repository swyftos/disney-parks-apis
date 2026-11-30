package com.disney.id.android.model;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.uxproxy.UXProxyConstants;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0081\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0017"}, d2 = {"Lcom/disney/id/android/model/MigrateTokenResponse;", C4Constants.LogDomain.DEFAULT, "idToken", C4Constants.LogDomain.DEFAULT, UXProxyConstants.SemanticAction.EXPIRES_IN_KEY, C4Constants.LogDomain.DEFAULT, "interactionToken", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getIdToken", "()Ljava/lang/String;", "getExpiresIn", "()I", "getInteractionToken", "component1", "component2", "component3", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", "toString", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class MigrateTokenResponse {
    public static final int $stable = 0;

    @SerializedName("expires_in")
    private final int expiresIn;

    @SerializedName("id_token")
    @NotNull
    private final String idToken;

    @SerializedName("interaction_token")
    @NotNull
    private final String interactionToken;

    public MigrateTokenResponse(@NotNull String str, int i, @NotNull String str2) {
        Intrinsics.checkNotNullParameter(str, "idToken");
        Intrinsics.checkNotNullParameter(str2, "interactionToken");
        this.idToken = str;
        this.expiresIn = i;
        this.interactionToken = str2;
    }

    public static /* synthetic */ MigrateTokenResponse copy$default(MigrateTokenResponse migrateTokenResponse, String str, int i, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = migrateTokenResponse.idToken;
        }
        if ((i2 & 2) != 0) {
            i = migrateTokenResponse.expiresIn;
        }
        if ((i2 & 4) != 0) {
            str2 = migrateTokenResponse.interactionToken;
        }
        return migrateTokenResponse.copy(str, i, str2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getIdToken() {
        return this.idToken;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getExpiresIn() {
        return this.expiresIn;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getInteractionToken() {
        return this.interactionToken;
    }

    @NotNull
    public final MigrateTokenResponse copy(@NotNull String idToken, int expiresIn, @NotNull String interactionToken) {
        Intrinsics.checkNotNullParameter(idToken, "idToken");
        Intrinsics.checkNotNullParameter(interactionToken, "interactionToken");
        return new MigrateTokenResponse(idToken, expiresIn, interactionToken);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MigrateTokenResponse)) {
            return false;
        }
        MigrateTokenResponse migrateTokenResponse = (MigrateTokenResponse) other;
        return Intrinsics.areEqual(this.idToken, migrateTokenResponse.idToken) && this.expiresIn == migrateTokenResponse.expiresIn && Intrinsics.areEqual(this.interactionToken, migrateTokenResponse.interactionToken);
    }

    public final int getExpiresIn() {
        return this.expiresIn;
    }

    @NotNull
    public final String getIdToken() {
        return this.idToken;
    }

    @NotNull
    public final String getInteractionToken() {
        return this.interactionToken;
    }

    public int hashCode() {
        return (((this.idToken.hashCode() * 31) + Integer.hashCode(this.expiresIn)) * 31) + this.interactionToken.hashCode();
    }

    @NotNull
    public String toString() {
        return "MigrateTokenResponse(idToken=" + this.idToken + ", expiresIn=" + this.expiresIn + ", interactionToken=" + this.interactionToken + ")";
    }
}
