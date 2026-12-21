package com.allegion.accesssdk.models;

import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J1\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\b\u0010\u0019\u001a\u00020\u0003H\u0016R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u001a"}, d2 = {"Lcom/allegion/accesssdk/models/AuthenticationElements;", "", "assignmentIdentity", "", "integrationId", "Ljava/util/UUID;", "idToken", "accessToken", "(Ljava/lang/String;Ljava/util/UUID;Ljava/lang/String;Ljava/lang/String;)V", "getAccessToken", "()Ljava/lang/String;", "getAssignmentIdentity", "getIdToken", "getIntegrationId", "()Ljava/util/UUID;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "AccessSdk_prodRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class AuthenticationElements {

    @NotNull
    private final String accessToken;

    @NotNull
    private final String assignmentIdentity;

    @NotNull
    private final String idToken;

    @NotNull
    private final UUID integrationId;

    public static /* synthetic */ AuthenticationElements copy$default(AuthenticationElements authenticationElements, String str, UUID uuid, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = authenticationElements.assignmentIdentity;
        }
        if ((i & 2) != 0) {
            uuid = authenticationElements.integrationId;
        }
        if ((i & 4) != 0) {
            str2 = authenticationElements.idToken;
        }
        if ((i & 8) != 0) {
            str3 = authenticationElements.accessToken;
        }
        return authenticationElements.copy(str, uuid, str2, str3);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAssignmentIdentity() {
        return this.assignmentIdentity;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final UUID getIntegrationId() {
        return this.integrationId;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getIdToken() {
        return this.idToken;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getAccessToken() {
        return this.accessToken;
    }

    @NotNull
    public final AuthenticationElements copy(@NotNull String assignmentIdentity, @NotNull UUID integrationId, @NotNull String idToken, @NotNull String accessToken) {
        Intrinsics.checkNotNullParameter(assignmentIdentity, "assignmentIdentity");
        Intrinsics.checkNotNullParameter(integrationId, "integrationId");
        Intrinsics.checkNotNullParameter(idToken, "idToken");
        Intrinsics.checkNotNullParameter(accessToken, "accessToken");
        return new AuthenticationElements(assignmentIdentity, integrationId, idToken, accessToken);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AuthenticationElements)) {
            return false;
        }
        AuthenticationElements authenticationElements = (AuthenticationElements) other;
        return Intrinsics.areEqual(this.assignmentIdentity, authenticationElements.assignmentIdentity) && Intrinsics.areEqual(this.integrationId, authenticationElements.integrationId) && Intrinsics.areEqual(this.idToken, authenticationElements.idToken) && Intrinsics.areEqual(this.accessToken, authenticationElements.accessToken);
    }

    public int hashCode() {
        return (((((this.assignmentIdentity.hashCode() * 31) + this.integrationId.hashCode()) * 31) + this.idToken.hashCode()) * 31) + this.accessToken.hashCode();
    }

    public AuthenticationElements(@NotNull String str, @NotNull UUID uuid, @NotNull String str2, @NotNull String str3) {
        Intrinsics.checkNotNullParameter(str, "assignmentIdentity");
        Intrinsics.checkNotNullParameter(uuid, "integrationId");
        Intrinsics.checkNotNullParameter(str2, "idToken");
        Intrinsics.checkNotNullParameter(str3, "accessToken");
        this.assignmentIdentity = str;
        this.integrationId = uuid;
        this.idToken = str2;
        this.accessToken = str3;
    }

    @NotNull
    public final String getAssignmentIdentity() {
        return this.assignmentIdentity;
    }

    @NotNull
    public final UUID getIntegrationId() {
        return this.integrationId;
    }

    @NotNull
    public final String getIdToken() {
        return this.idToken;
    }

    @NotNull
    public final String getAccessToken() {
        return this.accessToken;
    }

    @NotNull
    public String toString() {
        return "AuthenticationElements: assignmentIdentity:[" + this.assignmentIdentity + "] integrationId:[" + this.integrationId + "] idToken:[length: " + this.idToken.length() + "] accessToken:[length: " + this.accessToken.length() + "]";
    }
}
