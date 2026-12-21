package com.allegion.accesssdk.models.requests;

import com.allegion.accesssdk.models.Account;
import com.allegion.accesssdk.utilities.AnalyticsConstants;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0007HÆ\u0003J'\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\b\u0010\u0018\u001a\u00020\u0007H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0019"}, d2 = {"Lcom/allegion/accesssdk/models/requests/CreateConnectedAccountRequest;", "", AnalyticsConstants.ACCOUNT_CATEGORY, "Lcom/allegion/accesssdk/models/Account;", "integrationId", "Ljava/util/UUID;", "idToken", "", "(Lcom/allegion/accesssdk/models/Account;Ljava/util/UUID;Ljava/lang/String;)V", "getAccount", "()Lcom/allegion/accesssdk/models/Account;", "getIdToken", "()Ljava/lang/String;", "getIntegrationId", "()Ljava/util/UUID;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "AccessSdk_prodRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class CreateConnectedAccountRequest {

    @NotNull
    private final Account account;

    @NotNull
    private final String idToken;

    @NotNull
    private final UUID integrationId;

    public static /* synthetic */ CreateConnectedAccountRequest copy$default(CreateConnectedAccountRequest createConnectedAccountRequest, Account account, UUID uuid, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            account = createConnectedAccountRequest.account;
        }
        if ((i & 2) != 0) {
            uuid = createConnectedAccountRequest.integrationId;
        }
        if ((i & 4) != 0) {
            str = createConnectedAccountRequest.idToken;
        }
        return createConnectedAccountRequest.copy(account, uuid, str);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Account getAccount() {
        return this.account;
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
    public final CreateConnectedAccountRequest copy(@NotNull Account account, @NotNull UUID integrationId, @NotNull String idToken) {
        Intrinsics.checkNotNullParameter(account, AnalyticsConstants.ACCOUNT_CATEGORY);
        Intrinsics.checkNotNullParameter(integrationId, "integrationId");
        Intrinsics.checkNotNullParameter(idToken, "idToken");
        return new CreateConnectedAccountRequest(account, integrationId, idToken);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CreateConnectedAccountRequest)) {
            return false;
        }
        CreateConnectedAccountRequest createConnectedAccountRequest = (CreateConnectedAccountRequest) other;
        return Intrinsics.areEqual(this.account, createConnectedAccountRequest.account) && Intrinsics.areEqual(this.integrationId, createConnectedAccountRequest.integrationId) && Intrinsics.areEqual(this.idToken, createConnectedAccountRequest.idToken);
    }

    public int hashCode() {
        return (((this.account.hashCode() * 31) + this.integrationId.hashCode()) * 31) + this.idToken.hashCode();
    }

    public CreateConnectedAccountRequest(@NotNull Account account, @NotNull UUID uuid, @NotNull String str) {
        Intrinsics.checkNotNullParameter(account, AnalyticsConstants.ACCOUNT_CATEGORY);
        Intrinsics.checkNotNullParameter(uuid, "integrationId");
        Intrinsics.checkNotNullParameter(str, "idToken");
        this.account = account;
        this.integrationId = uuid;
        this.idToken = str;
    }

    @NotNull
    public final Account getAccount() {
        return this.account;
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
        return "CreateConnectedAccountRequest: account: [" + this.account + "] integrationId: [" + this.integrationId + "] idToken: [length: " + this.idToken.length() + "]";
    }
}
