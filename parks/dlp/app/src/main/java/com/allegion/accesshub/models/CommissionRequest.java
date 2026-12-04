package com.allegion.accesshub.models;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0017\u0018\u00002\u00020\u0001BC\u0012\b\b\u0001\u0010\u0010\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0016\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0013\u001a\u00020\u0002\u0012\b\b\u0001\u0010\r\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0001\u0010\n\u001a\u00020\u0002¢\u0006\u0004\b\u0017\u0010\u0018R\u001c\u0010\u0007\u001a\u00020\u00028\u0006@\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\n\u001a\u00020\u00028\u0006@\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\t\u0010\u0006R\u001c\u0010\r\u001a\u00020\u00028\u0006@\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\f\u0010\u0006R\u001c\u0010\u0010\u001a\u00020\u00028\u0006@\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u0004\u001a\u0004\b\u000f\u0010\u0006R\u001c\u0010\u0013\u001a\u00020\u00028\u0006@\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0004\u001a\u0004\b\u0012\u0010\u0006R\u001c\u0010\u0016\u001a\u00020\u00028\u0006@\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0004\u001a\u0004\b\u0015\u0010\u0006¨\u0006\u0019"}, d2 = {"Lcom/allegion/accesshub/models/CommissionRequest;", "Ljava/io/Serializable;", "", "e", "Ljava/lang/String;", "getSerialNumber", "()Ljava/lang/String;", "serialNumber", "f", "getZone", "zone", "d", "getPayload", "payload", "a", "getAccessToken", "accessToken", "c", "getDuid", "duid", "b", "getSiteId", "siteId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "AccessHub_prodRelease"}, k = 1, mv = {1, 4, 0})
public final class CommissionRequest implements Serializable {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @SerializedName("accessToken")
    @NotNull
    private final String accessToken;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("siteId")
    @NotNull
    private final String siteId;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @SerializedName("duid")
    @NotNull
    private final String duid;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @SerializedName("payload")
    @NotNull
    private final String payload;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @SerializedName("serialNumber")
    @NotNull
    private final String serialNumber;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @SerializedName("zone")
    @NotNull
    private final String zone;

    public CommissionRequest(@JsonProperty("accessToken") @NotNull String str, @JsonProperty("siteId") @NotNull String str2, @JsonProperty("duid") @NotNull String str3, @JsonProperty("payload") @NotNull String str4, @JsonProperty("serialNumber") @NotNull String str5, @JsonProperty("zone") @NotNull String str6) {
        Intrinsics.checkParameterIsNotNull(str, "accessToken");
        Intrinsics.checkParameterIsNotNull(str2, "siteId");
        Intrinsics.checkParameterIsNotNull(str3, "duid");
        Intrinsics.checkParameterIsNotNull(str4, "payload");
        Intrinsics.checkParameterIsNotNull(str5, "serialNumber");
        Intrinsics.checkParameterIsNotNull(str6, "zone");
        this.accessToken = str;
        this.siteId = str2;
        this.duid = str3;
        this.payload = str4;
        this.serialNumber = str5;
        this.zone = str6;
    }

    @NotNull
    public final String getAccessToken() {
        return this.accessToken;
    }

    @NotNull
    public final String getDuid() {
        return this.duid;
    }

    @NotNull
    public final String getPayload() {
        return this.payload;
    }

    @NotNull
    public final String getSerialNumber() {
        return this.serialNumber;
    }

    @NotNull
    public final String getSiteId() {
        return this.siteId;
    }

    @NotNull
    public final String getZone() {
        return this.zone;
    }
}
