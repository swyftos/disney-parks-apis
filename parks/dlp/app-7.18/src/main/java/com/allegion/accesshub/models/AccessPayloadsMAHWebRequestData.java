package com.allegion.accesshub.models;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(bv = {}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010$\n\u0002\b\b\b\u0016\u0018\u00002\u00020\u0001B5\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0002\u0012\n\b\u0001\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\u0016\b\u0001\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000b¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\t\u0010\u0006R(\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0013"}, d2 = {"Lcom/allegion/accesshub/models/AccessPayloadsMAHWebRequestData;", "Ljava/io/Serializable;", "", "a", "Ljava/lang/String;", "getPayloadType", "()Ljava/lang/String;", "payloadType", "b", "getMobileDevicePropertyBag", "mobileDevicePropertyBag", "", "c", "Ljava/util/Map;", "getPayloadArgs", "()Ljava/util/Map;", "payloadArgs", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "AccessHub_prodRelease"}, k = 1, mv = {1, 4, 3})
public class AccessPayloadsMAHWebRequestData implements Serializable {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @SerializedName("payloadType")
    @NotNull
    private final String payloadType;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("mobileDevicePropertyBag")
    @Nullable
    private final String mobileDevicePropertyBag;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @SerializedName("payloadArgs")
    @NotNull
    private final Map<String, Serializable> payloadArgs;

    /* JADX WARN: Multi-variable type inference failed */
    public AccessPayloadsMAHWebRequestData(@JsonProperty("payloadType") @NotNull String str, @JsonProperty("mobileDevicePropertyBag") @Nullable String str2, @JsonProperty("payloadArgs") @NotNull Map<String, ? extends Serializable> map) {
        Intrinsics.checkNotNullParameter(str, "payloadType");
        Intrinsics.checkNotNullParameter(map, "payloadArgs");
        this.payloadType = str;
        this.mobileDevicePropertyBag = str2;
        this.payloadArgs = map;
    }

    @Nullable
    public final String getMobileDevicePropertyBag() {
        return this.mobileDevicePropertyBag;
    }

    @NotNull
    public final Map<String, Serializable> getPayloadArgs() {
        return this.payloadArgs;
    }

    @NotNull
    public final String getPayloadType() {
        return this.payloadType;
    }
}
