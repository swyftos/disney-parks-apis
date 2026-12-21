package com.allegion.accesshub.models;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(bv = {}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0019\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0001\u0010\n\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u000b\u001a\u00020\u0002\u0012\b\b\u0001\u0010\f\u001a\u00020\u0006\u0012\b\b\u0001\u0010\r\u001a\u00020\b¢\u0006\u0004\b(\u0010)J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\t\u0010\u0004\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0005\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0007\u001a\u00020\u0006HÆ\u0003J\t\u0010\t\u001a\u00020\bHÆ\u0003J1\u0010\u000e\u001a\u00020\u00002\b\b\u0003\u0010\n\u001a\u00020\u00022\b\b\u0003\u0010\u000b\u001a\u00020\u00022\b\b\u0003\u0010\f\u001a\u00020\u00062\b\b\u0003\u0010\r\u001a\u00020\bHÆ\u0001J\t\u0010\u0010\u001a\u00020\u000fHÖ\u0001J\u0013\u0010\u0013\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003R\"\u0010\n\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\"\u0010\u000b\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u0015\u001a\u0004\b\u001b\u0010\u0017\"\u0004\b\u001c\u0010\u0019R\"\u0010\f\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\f\u0010\u001f\"\u0004\b \u0010!R\"\u0010\r\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'¨\u0006*"}, d2 = {"Lcom/allegion/accesshub/models/SaveLinkMAHResponse;", "Ljava/io/Serializable;", "", "toString", "component1", "component2", "", "component3", "Ljava/util/UUID;", "component4", "accountHubID", "serviceProviderID", "isCardDigitized", "deepLinkId", "copy", "", "hashCode", "", "other", "equals", "a", "Ljava/lang/String;", "getAccountHubID", "()Ljava/lang/String;", "setAccountHubID", "(Ljava/lang/String;)V", "b", "getServiceProviderID", "setServiceProviderID", "c", "Z", "()Z", "setCardDigitized", "(Z)V", "d", "Ljava/util/UUID;", "getDeepLinkId", "()Ljava/util/UUID;", "setDeepLinkId", "(Ljava/util/UUID;)V", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZLjava/util/UUID;)V", "AccessHub_prodRelease"}, k = 1, mv = {1, 4, 3})
public final /* data */ class SaveLinkMAHResponse implements Serializable {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @SerializedName("accountHubId")
    @NotNull
    private String accountHubID;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("serviceProviderId")
    @NotNull
    private String serviceProviderID;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @SerializedName("isCardDigitized")
    private boolean isCardDigitized;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @SerializedName("deepLinkId")
    @NotNull
    private UUID deepLinkId;

    public SaveLinkMAHResponse(@JsonProperty("accountHubId") @NotNull String str, @JsonProperty("serviceProviderId") @NotNull String str2, @JsonProperty("isCardDigitized") boolean z, @JsonProperty("deepLinkId") @NotNull UUID uuid) {
        Intrinsics.checkNotNullParameter(str, "accountHubID");
        Intrinsics.checkNotNullParameter(str2, "serviceProviderID");
        Intrinsics.checkNotNullParameter(uuid, "deepLinkId");
        this.accountHubID = str;
        this.serviceProviderID = str2;
        this.isCardDigitized = z;
        this.deepLinkId = uuid;
    }

    public static /* synthetic */ SaveLinkMAHResponse copy$default(SaveLinkMAHResponse saveLinkMAHResponse, String str, String str2, boolean z, UUID uuid, int i, Object obj) {
        if ((i & 1) != 0) {
            str = saveLinkMAHResponse.accountHubID;
        }
        if ((i & 2) != 0) {
            str2 = saveLinkMAHResponse.serviceProviderID;
        }
        if ((i & 4) != 0) {
            z = saveLinkMAHResponse.isCardDigitized;
        }
        if ((i & 8) != 0) {
            uuid = saveLinkMAHResponse.deepLinkId;
        }
        return saveLinkMAHResponse.copy(str, str2, z, uuid);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAccountHubID() {
        return this.accountHubID;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getServiceProviderID() {
        return this.serviceProviderID;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getIsCardDigitized() {
        return this.isCardDigitized;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final UUID getDeepLinkId() {
        return this.deepLinkId;
    }

    @NotNull
    public final SaveLinkMAHResponse copy(@JsonProperty("accountHubId") @NotNull String accountHubID, @JsonProperty("serviceProviderId") @NotNull String serviceProviderID, @JsonProperty("isCardDigitized") boolean isCardDigitized, @JsonProperty("deepLinkId") @NotNull UUID deepLinkId) {
        Intrinsics.checkNotNullParameter(accountHubID, "accountHubID");
        Intrinsics.checkNotNullParameter(serviceProviderID, "serviceProviderID");
        Intrinsics.checkNotNullParameter(deepLinkId, "deepLinkId");
        return new SaveLinkMAHResponse(accountHubID, serviceProviderID, isCardDigitized, deepLinkId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SaveLinkMAHResponse)) {
            return false;
        }
        SaveLinkMAHResponse saveLinkMAHResponse = (SaveLinkMAHResponse) other;
        return Intrinsics.areEqual(this.accountHubID, saveLinkMAHResponse.accountHubID) && Intrinsics.areEqual(this.serviceProviderID, saveLinkMAHResponse.serviceProviderID) && this.isCardDigitized == saveLinkMAHResponse.isCardDigitized && Intrinsics.areEqual(this.deepLinkId, saveLinkMAHResponse.deepLinkId);
    }

    @NotNull
    public final String getAccountHubID() {
        return this.accountHubID;
    }

    @NotNull
    public final UUID getDeepLinkId() {
        return this.deepLinkId;
    }

    @NotNull
    public final String getServiceProviderID() {
        return this.serviceProviderID;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [int] */
    /* JADX WARN: Type inference failed for: r2v4, types: [int] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v7 */
    public int hashCode() {
        String str = this.accountHubID;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.serviceProviderID;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        boolean z = this.isCardDigitized;
        ?? r2 = z;
        if (z) {
            r2 = 1;
        }
        int i = (iHashCode2 + r2) * 31;
        UUID uuid = this.deepLinkId;
        return i + (uuid != null ? uuid.hashCode() : 0);
    }

    public final boolean isCardDigitized() {
        return this.isCardDigitized;
    }

    public final void setAccountHubID(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.accountHubID = str;
    }

    public final void setCardDigitized(boolean z) {
        this.isCardDigitized = z;
    }

    public final void setDeepLinkId(@NotNull UUID uuid) {
        Intrinsics.checkNotNullParameter(uuid, "<set-?>");
        this.deepLinkId = uuid;
    }

    public final void setServiceProviderID(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.serviceProviderID = str;
    }

    @NotNull
    public String toString() {
        return "SaveLinkMAHResponse: accountHubId: [" + this.accountHubID + "], serviceProviderId: [" + this.serviceProviderID + "], isCardDigitized: [" + this.isCardDigitized + "], deepLinkId: [" + this.deepLinkId + "]";
    }
}
