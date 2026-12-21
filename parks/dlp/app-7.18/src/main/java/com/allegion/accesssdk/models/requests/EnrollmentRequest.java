package com.allegion.accesssdk.models.requests;

import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\b\u0010\u0013\u001a\u00020\u0005H\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/allegion/accesssdk/models/requests/EnrollmentRequest;", "", "integrationId", "Ljava/util/UUID;", "idToken", "", "(Ljava/util/UUID;Ljava/lang/String;)V", "getIdToken", "()Ljava/lang/String;", "getIntegrationId", "()Ljava/util/UUID;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "AccessSdk_prodRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class EnrollmentRequest {

    @NotNull
    private final String idToken;

    @NotNull
    private final UUID integrationId;

    public static /* synthetic */ EnrollmentRequest copy$default(EnrollmentRequest enrollmentRequest, UUID uuid, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            uuid = enrollmentRequest.integrationId;
        }
        if ((i & 2) != 0) {
            str = enrollmentRequest.idToken;
        }
        return enrollmentRequest.copy(uuid, str);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final UUID getIntegrationId() {
        return this.integrationId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getIdToken() {
        return this.idToken;
    }

    @NotNull
    public final EnrollmentRequest copy(@NotNull UUID integrationId, @NotNull String idToken) {
        Intrinsics.checkNotNullParameter(integrationId, "integrationId");
        Intrinsics.checkNotNullParameter(idToken, "idToken");
        return new EnrollmentRequest(integrationId, idToken);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EnrollmentRequest)) {
            return false;
        }
        EnrollmentRequest enrollmentRequest = (EnrollmentRequest) other;
        return Intrinsics.areEqual(this.integrationId, enrollmentRequest.integrationId) && Intrinsics.areEqual(this.idToken, enrollmentRequest.idToken);
    }

    public int hashCode() {
        return (this.integrationId.hashCode() * 31) + this.idToken.hashCode();
    }

    public EnrollmentRequest(@NotNull UUID uuid, @NotNull String str) {
        Intrinsics.checkNotNullParameter(uuid, "integrationId");
        Intrinsics.checkNotNullParameter(str, "idToken");
        this.integrationId = uuid;
        this.idToken = str;
    }

    @NotNull
    public final String getIdToken() {
        return this.idToken;
    }

    @NotNull
    public final UUID getIntegrationId() {
        return this.integrationId;
    }

    @NotNull
    public String toString() {
        return "EnrollmentRequest: idToken: [length: " + this.idToken.length() + "] integrationId: [" + this.integrationId + "]";
    }
}
