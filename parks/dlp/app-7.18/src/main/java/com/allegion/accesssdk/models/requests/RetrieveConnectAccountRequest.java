package com.allegion.accesssdk.models.requests;

import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0013"}, d2 = {"Lcom/allegion/accesssdk/models/requests/RetrieveConnectAccountRequest;", "", "accountId", "Ljava/util/UUID;", "connectedAccountId", "(Ljava/util/UUID;Ljava/util/UUID;)V", "getAccountId", "()Ljava/util/UUID;", "getConnectedAccountId", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "AccessSdk_prodRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class RetrieveConnectAccountRequest {

    @NotNull
    private final UUID accountId;

    @NotNull
    private final UUID connectedAccountId;

    public static /* synthetic */ RetrieveConnectAccountRequest copy$default(RetrieveConnectAccountRequest retrieveConnectAccountRequest, UUID uuid, UUID uuid2, int i, Object obj) {
        if ((i & 1) != 0) {
            uuid = retrieveConnectAccountRequest.accountId;
        }
        if ((i & 2) != 0) {
            uuid2 = retrieveConnectAccountRequest.connectedAccountId;
        }
        return retrieveConnectAccountRequest.copy(uuid, uuid2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final UUID getAccountId() {
        return this.accountId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final UUID getConnectedAccountId() {
        return this.connectedAccountId;
    }

    @NotNull
    public final RetrieveConnectAccountRequest copy(@NotNull UUID accountId, @NotNull UUID connectedAccountId) {
        Intrinsics.checkNotNullParameter(accountId, "accountId");
        Intrinsics.checkNotNullParameter(connectedAccountId, "connectedAccountId");
        return new RetrieveConnectAccountRequest(accountId, connectedAccountId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RetrieveConnectAccountRequest)) {
            return false;
        }
        RetrieveConnectAccountRequest retrieveConnectAccountRequest = (RetrieveConnectAccountRequest) other;
        return Intrinsics.areEqual(this.accountId, retrieveConnectAccountRequest.accountId) && Intrinsics.areEqual(this.connectedAccountId, retrieveConnectAccountRequest.connectedAccountId);
    }

    public int hashCode() {
        return (this.accountId.hashCode() * 31) + this.connectedAccountId.hashCode();
    }

    @NotNull
    public String toString() {
        return "RetrieveConnectAccountRequest(accountId=" + this.accountId + ", connectedAccountId=" + this.connectedAccountId + ")";
    }

    public RetrieveConnectAccountRequest(@NotNull UUID uuid, @NotNull UUID uuid2) {
        Intrinsics.checkNotNullParameter(uuid, "accountId");
        Intrinsics.checkNotNullParameter(uuid2, "connectedAccountId");
        this.accountId = uuid;
        this.connectedAccountId = uuid2;
    }

    @NotNull
    public final UUID getAccountId() {
        return this.accountId;
    }

    @NotNull
    public final UUID getConnectedAccountId() {
        return this.connectedAccountId;
    }
}
