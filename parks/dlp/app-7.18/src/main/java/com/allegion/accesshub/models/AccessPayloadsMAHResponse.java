package com.allegion.accesshub.models;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(bv = {}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B!\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0002\u0012\u000e\b\u0001\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R \u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u0011"}, d2 = {"Lcom/allegion/accesshub/models/AccessPayloadsMAHResponse;", "Ljava/io/Serializable;", "Ljava/util/UUID;", "a", "Ljava/util/UUID;", "getAccessRightId", "()Ljava/util/UUID;", "accessRightId", "", "Lcom/allegion/accesshub/models/AccessPayloadsMAHResponseData;", "b", "[Lcom/allegion/accesshub/models/AccessPayloadsMAHResponseData;", "getPayloads", "()[Lcom/allegion/accesshub/models/AccessPayloadsMAHResponseData;", "payloads", "<init>", "(Ljava/util/UUID;[Lcom/allegion/accesshub/models/AccessPayloadsMAHResponseData;)V", "AccessHub_prodRelease"}, k = 1, mv = {1, 4, 3})
public final class AccessPayloadsMAHResponse implements Serializable {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @SerializedName("accessRightId")
    @NotNull
    private final UUID accessRightId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("payloads")
    @NotNull
    private final AccessPayloadsMAHResponseData[] payloads;

    public AccessPayloadsMAHResponse(@JsonProperty("accessRightId") @NotNull UUID uuid, @JsonProperty("payloads") @NotNull AccessPayloadsMAHResponseData[] accessPayloadsMAHResponseDataArr) {
        Intrinsics.checkNotNullParameter(uuid, "accessRightId");
        Intrinsics.checkNotNullParameter(accessPayloadsMAHResponseDataArr, "payloads");
        this.accessRightId = uuid;
        this.payloads = accessPayloadsMAHResponseDataArr;
    }

    @NotNull
    public final UUID getAccessRightId() {
        return this.accessRightId;
    }

    @NotNull
    public final AccessPayloadsMAHResponseData[] getPayloads() {
        return this.payloads;
    }
}
