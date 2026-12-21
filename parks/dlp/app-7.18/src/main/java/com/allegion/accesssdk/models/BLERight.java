package com.allegion.accesssdk.models;

import com.amplitude.android.migration.DatabaseConstants;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.io.Serializable;
import java.util.Map;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\u0014\b\u0001\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006¢\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u0015\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0006HÆ\u0003J3\u0010\u0012\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\u0014\b\u0003\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0003\u0010\u0007\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\b\u0010\u0019\u001a\u00020\u0006H\u0016R\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u001a"}, d2 = {"Lcom/allegion/accesssdk/models/BLERight;", "Ljava/io/Serializable;", DatabaseConstants.ID_FIELD, "Ljava/util/UUID;", "attributes", "", "", "iso8601DownloadTimestamp", "(Ljava/util/UUID;Ljava/util/Map;Ljava/lang/String;)V", "getAttributes", "()Ljava/util/Map;", "getId", "()Ljava/util/UUID;", "getIso8601DownloadTimestamp", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "AccessSdk_prodRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class BLERight implements Serializable {

    @NotNull
    private final Map<String, String> attributes;

    @NotNull
    private final UUID id;

    @NotNull
    private final String iso8601DownloadTimestamp;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ BLERight copy$default(BLERight bLERight, UUID uuid, Map map, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            uuid = bLERight.id;
        }
        if ((i & 2) != 0) {
            map = bLERight.attributes;
        }
        if ((i & 4) != 0) {
            str = bLERight.iso8601DownloadTimestamp;
        }
        return bLERight.copy(uuid, map, str);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final UUID getId() {
        return this.id;
    }

    @NotNull
    public final Map<String, String> component2() {
        return this.attributes;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getIso8601DownloadTimestamp() {
        return this.iso8601DownloadTimestamp;
    }

    @NotNull
    public final BLERight copy(@JsonProperty(DatabaseConstants.ID_FIELD) @NotNull UUID id, @JsonProperty("attributes") @NotNull Map<String, String> attributes, @JsonProperty("iso8601DownloadTimestamp") @NotNull String iso8601DownloadTimestamp) {
        Intrinsics.checkNotNullParameter(id, DatabaseConstants.ID_FIELD);
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        Intrinsics.checkNotNullParameter(iso8601DownloadTimestamp, "iso8601DownloadTimestamp");
        return new BLERight(id, attributes, iso8601DownloadTimestamp);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BLERight)) {
            return false;
        }
        BLERight bLERight = (BLERight) other;
        return Intrinsics.areEqual(this.id, bLERight.id) && Intrinsics.areEqual(this.attributes, bLERight.attributes) && Intrinsics.areEqual(this.iso8601DownloadTimestamp, bLERight.iso8601DownloadTimestamp);
    }

    public int hashCode() {
        return (((this.id.hashCode() * 31) + this.attributes.hashCode()) * 31) + this.iso8601DownloadTimestamp.hashCode();
    }

    public BLERight(@JsonProperty(DatabaseConstants.ID_FIELD) @NotNull UUID uuid, @JsonProperty("attributes") @NotNull Map<String, String> map, @JsonProperty("iso8601DownloadTimestamp") @NotNull String str) {
        Intrinsics.checkNotNullParameter(uuid, DatabaseConstants.ID_FIELD);
        Intrinsics.checkNotNullParameter(map, "attributes");
        Intrinsics.checkNotNullParameter(str, "iso8601DownloadTimestamp");
        this.id = uuid;
        this.attributes = map;
        this.iso8601DownloadTimestamp = str;
    }

    @NotNull
    public final UUID getId() {
        return this.id;
    }

    @NotNull
    public final Map<String, String> getAttributes() {
        return this.attributes;
    }

    @NotNull
    public final String getIso8601DownloadTimestamp() {
        return this.iso8601DownloadTimestamp;
    }

    @NotNull
    public String toString() {
        return "BLERight: id: " + this.id + ", iso8601DownloadTimestamp: " + this.iso8601DownloadTimestamp;
    }
}
