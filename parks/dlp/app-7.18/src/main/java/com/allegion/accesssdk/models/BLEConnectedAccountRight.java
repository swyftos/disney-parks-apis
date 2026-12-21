package com.allegion.accesssdk.models;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.io.Serializable;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\b\u0010\u0014\u001a\u00020\u0015H\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0016"}, d2 = {"Lcom/allegion/accesssdk/models/BLEConnectedAccountRight;", "Ljava/io/Serializable;", "connectedAccountID", "Ljava/util/UUID;", "bleRight", "Lcom/allegion/accesssdk/models/BLERight;", "(Ljava/util/UUID;Lcom/allegion/accesssdk/models/BLERight;)V", "getBleRight", "()Lcom/allegion/accesssdk/models/BLERight;", "getConnectedAccountID", "()Ljava/util/UUID;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "AccessSdk_prodRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class BLEConnectedAccountRight implements Serializable {

    @NotNull
    private final BLERight bleRight;

    @NotNull
    private final UUID connectedAccountID;

    public static /* synthetic */ BLEConnectedAccountRight copy$default(BLEConnectedAccountRight bLEConnectedAccountRight, UUID uuid, BLERight bLERight, int i, Object obj) {
        if ((i & 1) != 0) {
            uuid = bLEConnectedAccountRight.connectedAccountID;
        }
        if ((i & 2) != 0) {
            bLERight = bLEConnectedAccountRight.bleRight;
        }
        return bLEConnectedAccountRight.copy(uuid, bLERight);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final UUID getConnectedAccountID() {
        return this.connectedAccountID;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final BLERight getBleRight() {
        return this.bleRight;
    }

    @NotNull
    public final BLEConnectedAccountRight copy(@JsonProperty("connectedAccountID") @NotNull UUID connectedAccountID, @JsonProperty("bleRight") @NotNull BLERight bleRight) {
        Intrinsics.checkNotNullParameter(connectedAccountID, "connectedAccountID");
        Intrinsics.checkNotNullParameter(bleRight, "bleRight");
        return new BLEConnectedAccountRight(connectedAccountID, bleRight);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BLEConnectedAccountRight)) {
            return false;
        }
        BLEConnectedAccountRight bLEConnectedAccountRight = (BLEConnectedAccountRight) other;
        return Intrinsics.areEqual(this.connectedAccountID, bLEConnectedAccountRight.connectedAccountID) && Intrinsics.areEqual(this.bleRight, bLEConnectedAccountRight.bleRight);
    }

    public int hashCode() {
        return (this.connectedAccountID.hashCode() * 31) + this.bleRight.hashCode();
    }

    public BLEConnectedAccountRight(@JsonProperty("connectedAccountID") @NotNull UUID uuid, @JsonProperty("bleRight") @NotNull BLERight bLERight) {
        Intrinsics.checkNotNullParameter(uuid, "connectedAccountID");
        Intrinsics.checkNotNullParameter(bLERight, "bleRight");
        this.connectedAccountID = uuid;
        this.bleRight = bLERight;
    }

    @NotNull
    public final UUID getConnectedAccountID() {
        return this.connectedAccountID;
    }

    @NotNull
    public final BLERight getBleRight() {
        return this.bleRight;
    }

    @NotNull
    public String toString() {
        return "BLEConnectedAccountRight: connectedAccountID: " + this.connectedAccountID + ", bleRight: " + this.bleRight;
    }
}
