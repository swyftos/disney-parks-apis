package com.allegion.accesshub.models;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@JsonInclude(JsonInclude.Include.NON_NULL)
@Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0007\u0018\u00002\u00020\u0001B'\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0001\u0010\n\u001a\u00020\u0002\u0012\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\n\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\t\u0010\u0006R\u001c\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\f\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/allegion/accesshub/models/AccessPayloadsMAHResponseData;", "Ljava/io/Serializable;", "", "a", "Ljava/lang/String;", "getPayloadType", "()Ljava/lang/String;", "payloadType", "b", "getPayload", "payload", "c", "getDeviceId", "deviceId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "AccessHub_prodRelease"}, k = 1, mv = {1, 4, 3})
public final class AccessPayloadsMAHResponseData implements Serializable {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @SerializedName("payloadType")
    @NotNull
    private final String payloadType;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("payload")
    @NotNull
    private final String payload;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @SerializedName("deviceId")
    @Nullable
    private final String deviceId;

    public AccessPayloadsMAHResponseData(@JsonProperty("payloadType") @NotNull String str, @JsonProperty("payload") @NotNull String str2, @JsonProperty("deviceId") @Nullable String str3) {
        Intrinsics.checkNotNullParameter(str, "payloadType");
        Intrinsics.checkNotNullParameter(str2, "payload");
        this.payloadType = str;
        this.payload = str2;
        this.deviceId = str3;
    }

    @Nullable
    public final String getDeviceId() {
        return this.deviceId;
    }

    @NotNull
    public final String getPayload() {
        return this.payload;
    }

    @NotNull
    public final String getPayloadType() {
        return this.payloadType;
    }

    public /* synthetic */ AccessPayloadsMAHResponseData(String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i & 4) != 0 ? null : str3);
    }
}
