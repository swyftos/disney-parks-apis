package com.allegion.accesshub.models;

import com.amplitude.android.migration.DatabaseConstants;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.Arrays;
import java.util.HashMap;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(bv = {}, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0017\b\u0086\b\u0018\u00002\u00020\u0001BU\u0012\b\b\u0001\u0010\u0013\u001a\u00020\n\u0012\u000e\b\u0001\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\b0\f\u0012\b\b\u0001\u0010\u0015\u001a\u00020\n\u0012(\b\u0001\u0010\u0016\u001a\"\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0018\u00010\u0010j\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0018\u0001`\u0011¢\u0006\u0004\b&\u0010'J\u0013\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0096\u0002J\b\u0010\u0007\u001a\u00020\u0006H\u0016J\b\u0010\t\u001a\u00020\bH\u0016J\t\u0010\u000b\u001a\u00020\nHÆ\u0003J\u0016\u0010\r\u001a\b\u0012\u0004\u0012\u00020\b0\fHÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u000f\u001a\u00020\nHÆ\u0003J)\u0010\u0012\u001a\"\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0018\u00010\u0010j\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0018\u0001`\u0011HÆ\u0003J^\u0010\u0017\u001a\u00020\u00002\b\b\u0003\u0010\u0013\u001a\u00020\n2\u000e\b\u0003\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\b0\f2\b\b\u0003\u0010\u0015\u001a\u00020\n2(\b\u0003\u0010\u0016\u001a\"\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0018\u00010\u0010j\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0018\u0001`\u0011HÆ\u0001¢\u0006\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0013\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR \u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\b0\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010\u000eR\u001a\u0010\u0015\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b \u0010\u001a\u001a\u0004\b!\u0010\u001cR:\u0010\u0016\u001a\"\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0018\u00010\u0010j\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0018\u0001`\u00118\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%¨\u0006("}, d2 = {"Lcom/allegion/accesshub/models/GetRightsMAHResponse;", "Ljava/io/Serializable;", "", "other", "", "equals", "", "hashCode", "", "toString", "Ljava/util/UUID;", "component1", "", "component2", "()[Ljava/lang/String;", "component3", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "component4", DatabaseConstants.ID_FIELD, "payloadTypes", "connectedAccountId", "attributes", "copy", "(Ljava/util/UUID;[Ljava/lang/String;Ljava/util/UUID;Ljava/util/HashMap;)Lcom/allegion/accesshub/models/GetRightsMAHResponse;", "a", "Ljava/util/UUID;", "getId", "()Ljava/util/UUID;", "b", "[Ljava/lang/String;", "getPayloadTypes", "c", "getConnectedAccountId", "d", "Ljava/util/HashMap;", "getAttributes", "()Ljava/util/HashMap;", "<init>", "(Ljava/util/UUID;[Ljava/lang/String;Ljava/util/UUID;Ljava/util/HashMap;)V", "AccessHub_prodRelease"}, k = 1, mv = {1, 4, 3})
public final /* data */ class GetRightsMAHResponse implements Serializable {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @SerializedName(DatabaseConstants.ID_FIELD)
    @NotNull
    private final UUID id;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("payloadTypes")
    @NotNull
    private final String[] payloadTypes;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @SerializedName("connectedAccountId")
    @NotNull
    private final UUID connectedAccountId;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @SerializedName("attributes")
    @Nullable
    private final HashMap<String, String> attributes;

    public GetRightsMAHResponse(@JsonProperty(DatabaseConstants.ID_FIELD) @NotNull UUID uuid, @JsonProperty("payloadTypes") @NotNull String[] strArr, @JsonProperty("connectedAccountId") @NotNull UUID uuid2, @JsonProperty("attributes") @Nullable HashMap<String, String> map) {
        Intrinsics.checkNotNullParameter(uuid, DatabaseConstants.ID_FIELD);
        Intrinsics.checkNotNullParameter(strArr, "payloadTypes");
        Intrinsics.checkNotNullParameter(uuid2, "connectedAccountId");
        this.id = uuid;
        this.payloadTypes = strArr;
        this.connectedAccountId = uuid2;
        this.attributes = map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GetRightsMAHResponse copy$default(GetRightsMAHResponse getRightsMAHResponse, UUID uuid, String[] strArr, UUID uuid2, HashMap map, int i, Object obj) {
        if ((i & 1) != 0) {
            uuid = getRightsMAHResponse.id;
        }
        if ((i & 2) != 0) {
            strArr = getRightsMAHResponse.payloadTypes;
        }
        if ((i & 4) != 0) {
            uuid2 = getRightsMAHResponse.connectedAccountId;
        }
        if ((i & 8) != 0) {
            map = getRightsMAHResponse.attributes;
        }
        return getRightsMAHResponse.copy(uuid, strArr, uuid2, map);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final UUID getId() {
        return this.id;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String[] getPayloadTypes() {
        return this.payloadTypes;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final UUID getConnectedAccountId() {
        return this.connectedAccountId;
    }

    @Nullable
    public final HashMap<String, String> component4() {
        return this.attributes;
    }

    @NotNull
    public final GetRightsMAHResponse copy(@JsonProperty(DatabaseConstants.ID_FIELD) @NotNull UUID id, @JsonProperty("payloadTypes") @NotNull String[] payloadTypes, @JsonProperty("connectedAccountId") @NotNull UUID connectedAccountId, @JsonProperty("attributes") @Nullable HashMap<String, String> attributes) {
        Intrinsics.checkNotNullParameter(id, DatabaseConstants.ID_FIELD);
        Intrinsics.checkNotNullParameter(payloadTypes, "payloadTypes");
        Intrinsics.checkNotNullParameter(connectedAccountId, "connectedAccountId");
        return new GetRightsMAHResponse(id, payloadTypes, connectedAccountId, attributes);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(GetRightsMAHResponse.class, other != null ? other.getClass() : null)) {
            return false;
        }
        if (other == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.allegion.accesshub.models.GetRightsMAHResponse");
        }
        GetRightsMAHResponse getRightsMAHResponse = (GetRightsMAHResponse) other;
        return Intrinsics.areEqual(this.id, getRightsMAHResponse.id) && Arrays.equals(this.payloadTypes, getRightsMAHResponse.payloadTypes) && Intrinsics.areEqual(this.connectedAccountId, getRightsMAHResponse.connectedAccountId) && Intrinsics.areEqual(this.attributes, getRightsMAHResponse.attributes);
    }

    @Nullable
    public final HashMap<String, String> getAttributes() {
        return this.attributes;
    }

    @NotNull
    public final UUID getConnectedAccountId() {
        return this.connectedAccountId;
    }

    @NotNull
    public final UUID getId() {
        return this.id;
    }

    @NotNull
    public final String[] getPayloadTypes() {
        return this.payloadTypes;
    }

    public int hashCode() {
        int iHashCode = (this.connectedAccountId.hashCode() + (((this.id.hashCode() * 31) + Arrays.hashCode(this.payloadTypes)) * 31)) * 31;
        HashMap<String, String> map = this.attributes;
        return iHashCode + (map != null ? map.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "GetRightsResponse: id: [" + this.id + "], payloadTypes: [" + this.payloadTypes + "], connectedAccountId: [" + this.connectedAccountId + "], attributes: [" + this.attributes + "]";
    }
}
