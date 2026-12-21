package com.allegion.accesssdk.models;

import com.allegion.logging.AlLog;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0006¢\u0006\u0002\u0010\u0007J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u0015\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0006HÆ\u0003J3\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0006HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001J\u0015\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0003H\u0000¢\u0006\u0002\b\u001cR&\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\r¨\u0006\u001d"}, d2 = {"Lcom/allegion/accesssdk/models/PayloadRequestMetadata;", "", "payloadType", "", "propertyBag", "payloadArgs", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "getPayloadArgs", "()Ljava/util/Map;", "setPayloadArgs", "(Ljava/util/Map;)V", "getPayloadType", "()Ljava/lang/String;", "getPropertyBag", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "updatePayloadArgsWithPublicKey", "", "publicKey", "updatePayloadArgsWithPublicKey$AccessSdk_prodRelease", "AccessSdk_prodRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class PayloadRequestMetadata {

    @NotNull
    private Map<String, String> payloadArgs;

    @NotNull
    private final String payloadType;

    @NotNull
    private final String propertyBag;

    public PayloadRequestMetadata() {
        this(null, null, null, 7, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PayloadRequestMetadata copy$default(PayloadRequestMetadata payloadRequestMetadata, String str, String str2, Map map, int i, Object obj) {
        if ((i & 1) != 0) {
            str = payloadRequestMetadata.payloadType;
        }
        if ((i & 2) != 0) {
            str2 = payloadRequestMetadata.propertyBag;
        }
        if ((i & 4) != 0) {
            map = payloadRequestMetadata.payloadArgs;
        }
        return payloadRequestMetadata.copy(str, str2, map);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPayloadType() {
        return this.payloadType;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPropertyBag() {
        return this.propertyBag;
    }

    @NotNull
    public final Map<String, String> component3() {
        return this.payloadArgs;
    }

    @NotNull
    public final PayloadRequestMetadata copy(@NotNull String payloadType, @NotNull String propertyBag, @NotNull Map<String, String> payloadArgs) {
        Intrinsics.checkNotNullParameter(payloadType, "payloadType");
        Intrinsics.checkNotNullParameter(propertyBag, "propertyBag");
        Intrinsics.checkNotNullParameter(payloadArgs, "payloadArgs");
        return new PayloadRequestMetadata(payloadType, propertyBag, payloadArgs);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PayloadRequestMetadata)) {
            return false;
        }
        PayloadRequestMetadata payloadRequestMetadata = (PayloadRequestMetadata) other;
        return Intrinsics.areEqual(this.payloadType, payloadRequestMetadata.payloadType) && Intrinsics.areEqual(this.propertyBag, payloadRequestMetadata.propertyBag) && Intrinsics.areEqual(this.payloadArgs, payloadRequestMetadata.payloadArgs);
    }

    public int hashCode() {
        return (((this.payloadType.hashCode() * 31) + this.propertyBag.hashCode()) * 31) + this.payloadArgs.hashCode();
    }

    @NotNull
    public String toString() {
        return "PayloadRequestMetadata(payloadType=" + this.payloadType + ", propertyBag=" + this.propertyBag + ", payloadArgs=" + this.payloadArgs + ")";
    }

    public PayloadRequestMetadata(@NotNull String str, @NotNull String str2, @NotNull Map<String, String> map) {
        Intrinsics.checkNotNullParameter(str, "payloadType");
        Intrinsics.checkNotNullParameter(str2, "propertyBag");
        Intrinsics.checkNotNullParameter(map, "payloadArgs");
        this.payloadType = str;
        this.propertyBag = str2;
        this.payloadArgs = map;
    }

    public /* synthetic */ PayloadRequestMetadata(String str, String str2, Map map, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? MapsKt.emptyMap() : map);
    }

    @NotNull
    public final String getPayloadType() {
        return this.payloadType;
    }

    @NotNull
    public final String getPropertyBag() {
        return this.propertyBag;
    }

    @NotNull
    public final Map<String, String> getPayloadArgs() {
        return this.payloadArgs;
    }

    public final void setPayloadArgs(@NotNull Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.payloadArgs = map;
    }

    public final void updatePayloadArgsWithPublicKey$AccessSdk_prodRelease(@NotNull String publicKey) {
        Intrinsics.checkNotNullParameter(publicKey, "publicKey");
        try {
            this.payloadArgs = MapsKt.plus(this.payloadArgs, new Pair("MobileDevicePublicKey", publicKey));
        } catch (Exception e) {
            AlLog.w(e, "Failed to generate mobile device public key for PayloadRequestMetadata.", new Object[0]);
        }
    }
}
