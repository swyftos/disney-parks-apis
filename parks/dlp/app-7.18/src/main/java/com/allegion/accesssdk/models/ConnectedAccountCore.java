package com.allegion.accesssdk.models;

import com.allegion.accesshub.models.CreateConnectedAccountMAHResponse;
import com.allegion.accesssdk.utilities.UUIDUtility;
import com.amplitude.android.migration.DatabaseConstants;
import com.google.gson.annotations.SerializedName;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0010\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B%\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\u0006¢\u0006\u0002\u0010\u000bJ\b\u0010\u0015\u001a\u00020\bH\u0016R\u0016\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\n\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0014\u0010\u0012\u001a\u00020\u00138VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0014¨\u0006\u0016"}, d2 = {"Lcom/allegion/accesssdk/models/ConnectedAccountCore;", "", "connectedAccountMAHResponse", "Lcom/allegion/accesshub/models/CreateConnectedAccountMAHResponse;", "(Lcom/allegion/accesshub/models/CreateConnectedAccountMAHResponse;)V", "ID", "Ljava/util/UUID;", "displayName", "", "assignmentIdentity", "integrationId", "(Ljava/util/UUID;Ljava/lang/String;Ljava/lang/String;Ljava/util/UUID;)V", "getID", "()Ljava/util/UUID;", "getAssignmentIdentity", "()Ljava/lang/String;", "getDisplayName", "getIntegrationId", "isEmpty", "", "()Z", "toString", "AccessSdk_prodRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public class ConnectedAccountCore {

    @SerializedName(DatabaseConstants.ID_FIELD)
    @NotNull
    private final UUID ID;

    @NotNull
    private final String assignmentIdentity;

    @NotNull
    private final String displayName;

    @NotNull
    private final UUID integrationId;

    public ConnectedAccountCore(@NotNull UUID uuid, @NotNull String str, @NotNull String str2, @NotNull UUID uuid2) {
        Intrinsics.checkNotNullParameter(uuid, "ID");
        Intrinsics.checkNotNullParameter(str, "displayName");
        Intrinsics.checkNotNullParameter(str2, "assignmentIdentity");
        Intrinsics.checkNotNullParameter(uuid2, "integrationId");
        this.ID = uuid;
        this.displayName = str;
        this.assignmentIdentity = str2;
        this.integrationId = uuid2;
    }

    @NotNull
    public final UUID getID() {
        return this.ID;
    }

    @NotNull
    public final String getDisplayName() {
        return this.displayName;
    }

    @NotNull
    public final String getAssignmentIdentity() {
        return this.assignmentIdentity;
    }

    @NotNull
    public final UUID getIntegrationId() {
        return this.integrationId;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ConnectedAccountCore(@NotNull CreateConnectedAccountMAHResponse createConnectedAccountMAHResponse) {
        this(createConnectedAccountMAHResponse.getId(), createConnectedAccountMAHResponse.getIntegrationDisplayName(), createConnectedAccountMAHResponse.getAssignmentIdentity(), createConnectedAccountMAHResponse.getIntegrationID());
        Intrinsics.checkNotNullParameter(createConnectedAccountMAHResponse, "connectedAccountMAHResponse");
    }

    public boolean isEmpty() {
        UUID uuid = this.ID;
        UUIDUtility.Companion companion = UUIDUtility.INSTANCE;
        return Intrinsics.areEqual(uuid, companion.empty()) || this.displayName.length() == 0 || this.assignmentIdentity.length() == 0 || Intrinsics.areEqual(this.integrationId, companion.empty());
    }

    @NotNull
    public String toString() {
        return "ConnectedAccountCore: identifier: [" + this.ID + "], displayName: [" + this.displayName + "], assignmentIdentity: [" + this.assignmentIdentity + "], integrationId: [" + this.integrationId + "]";
    }
}
