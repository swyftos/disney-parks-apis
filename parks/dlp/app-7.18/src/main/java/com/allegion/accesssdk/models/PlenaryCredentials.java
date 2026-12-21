package com.allegion.accesssdk.models;

import com.allegion.accesssdk.utilities.AnalyticsConstants;
import java.io.Serializable;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0080\b\u0018\u0000 %2\u00020\u0001:\u0001%B\u0017\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006B%\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0002\u0010\rJ\t\u0010\u0018\u001a\u00020\bHÆ\u0003J\t\u0010\u0019\u001a\u00020\bHÆ\u0003J\t\u0010\u001a\u001a\u00020\bHÆ\u0003J\t\u0010\u001b\u001a\u00020\fHÆ\u0003J1\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\fHÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\u0006\u0010#\u001a\u00020\u001eJ\b\u0010$\u001a\u00020\fH\u0016R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\n\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u001a\u0010\u0014\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u000f\"\u0004\b\u0016\u0010\u0017¨\u0006&"}, d2 = {"Lcom/allegion/accesssdk/models/PlenaryCredentials;", "Ljava/io/Serializable;", AnalyticsConstants.ACCOUNT_CATEGORY, "Lcom/allegion/accesssdk/models/Account;", "connectedAccount", "Lcom/allegion/accesssdk/models/ConnectedAccount;", "(Lcom/allegion/accesssdk/models/Account;Lcom/allegion/accesssdk/models/ConnectedAccount;)V", "deviceID", "Ljava/util/UUID;", "accountID", "connectedAccountID", "accessToken", "", "(Ljava/util/UUID;Ljava/util/UUID;Ljava/util/UUID;Ljava/lang/String;)V", "getAccessToken", "()Ljava/lang/String;", "getAccountID", "()Ljava/util/UUID;", "getConnectedAccountID", "getDeviceID", "maskedAccessToken", "getMaskedAccessToken", "setMaskedAccessToken", "(Ljava/lang/String;)V", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "isEmpty", "toString", "Companion", "AccessSdk_prodRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class PlenaryCredentials implements Serializable {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String emptyUUIDString = "00000000-0000-0000-0000-000000000000";

    @NotNull
    private final String accessToken;

    @NotNull
    private final UUID accountID;

    @NotNull
    private final UUID connectedAccountID;

    @NotNull
    private final UUID deviceID;

    @NotNull
    private String maskedAccessToken;

    public static /* synthetic */ PlenaryCredentials copy$default(PlenaryCredentials plenaryCredentials, UUID uuid, UUID uuid2, UUID uuid3, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            uuid = plenaryCredentials.deviceID;
        }
        if ((i & 2) != 0) {
            uuid2 = plenaryCredentials.accountID;
        }
        if ((i & 4) != 0) {
            uuid3 = plenaryCredentials.connectedAccountID;
        }
        if ((i & 8) != 0) {
            str = plenaryCredentials.accessToken;
        }
        return plenaryCredentials.copy(uuid, uuid2, uuid3, str);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final UUID getDeviceID() {
        return this.deviceID;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final UUID getAccountID() {
        return this.accountID;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final UUID getConnectedAccountID() {
        return this.connectedAccountID;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getAccessToken() {
        return this.accessToken;
    }

    @NotNull
    public final PlenaryCredentials copy(@NotNull UUID deviceID, @NotNull UUID accountID, @NotNull UUID connectedAccountID, @NotNull String accessToken) {
        Intrinsics.checkNotNullParameter(deviceID, "deviceID");
        Intrinsics.checkNotNullParameter(accountID, "accountID");
        Intrinsics.checkNotNullParameter(connectedAccountID, "connectedAccountID");
        Intrinsics.checkNotNullParameter(accessToken, "accessToken");
        return new PlenaryCredentials(deviceID, accountID, connectedAccountID, accessToken);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlenaryCredentials)) {
            return false;
        }
        PlenaryCredentials plenaryCredentials = (PlenaryCredentials) other;
        return Intrinsics.areEqual(this.deviceID, plenaryCredentials.deviceID) && Intrinsics.areEqual(this.accountID, plenaryCredentials.accountID) && Intrinsics.areEqual(this.connectedAccountID, plenaryCredentials.connectedAccountID) && Intrinsics.areEqual(this.accessToken, plenaryCredentials.accessToken);
    }

    public int hashCode() {
        return (((((this.deviceID.hashCode() * 31) + this.accountID.hashCode()) * 31) + this.connectedAccountID.hashCode()) * 31) + this.accessToken.hashCode();
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0005\u001a\u00020\u0006R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/allegion/accesssdk/models/PlenaryCredentials$Companion;", "", "()V", "emptyUUIDString", "", "empty", "Lcom/allegion/accesssdk/models/PlenaryCredentials;", "AccessSdk_prodRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @NotNull
        public final PlenaryCredentials empty() {
            UUID uuidFromString = UUID.fromString(PlenaryCredentials.emptyUUIDString);
            Intrinsics.checkNotNullExpressionValue(uuidFromString, "fromString(...)");
            UUID uuidFromString2 = UUID.fromString(PlenaryCredentials.emptyUUIDString);
            Intrinsics.checkNotNullExpressionValue(uuidFromString2, "fromString(...)");
            UUID uuidFromString3 = UUID.fromString(PlenaryCredentials.emptyUUIDString);
            Intrinsics.checkNotNullExpressionValue(uuidFromString3, "fromString(...)");
            return new PlenaryCredentials(uuidFromString, uuidFromString2, uuidFromString3, "");
        }
    }

    public PlenaryCredentials(@NotNull UUID uuid, @NotNull UUID uuid2, @NotNull UUID uuid3, @NotNull String str) {
        Intrinsics.checkNotNullParameter(uuid, "deviceID");
        Intrinsics.checkNotNullParameter(uuid2, "accountID");
        Intrinsics.checkNotNullParameter(uuid3, "connectedAccountID");
        Intrinsics.checkNotNullParameter(str, "accessToken");
        this.deviceID = uuid;
        this.accountID = uuid2;
        this.connectedAccountID = uuid3;
        this.accessToken = str;
        this.maskedAccessToken = "repeating: X, count: " + str.length();
    }

    @NotNull
    public final String getAccessToken() {
        return this.accessToken;
    }

    @NotNull
    public final UUID getAccountID() {
        return this.accountID;
    }

    @NotNull
    public final UUID getConnectedAccountID() {
        return this.connectedAccountID;
    }

    @NotNull
    public final UUID getDeviceID() {
        return this.deviceID;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PlenaryCredentials(@NotNull Account account, @NotNull ConnectedAccount connectedAccount) {
        this(account.getDeviceID(), account.getAccountID(), connectedAccount.getID(), connectedAccount.getAccessToken());
        Intrinsics.checkNotNullParameter(account, AnalyticsConstants.ACCOUNT_CATEGORY);
        Intrinsics.checkNotNullParameter(connectedAccount, "connectedAccount");
    }

    public final boolean isEmpty() {
        return Intrinsics.areEqual(this.deviceID, UUID.fromString(emptyUUIDString)) && Intrinsics.areEqual(this.accountID, UUID.fromString(emptyUUIDString)) && Intrinsics.areEqual(this.connectedAccountID, UUID.fromString(emptyUUIDString)) && this.accessToken.length() == 0;
    }

    @NotNull
    public final String getMaskedAccessToken() {
        return this.maskedAccessToken;
    }

    public final void setMaskedAccessToken(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.maskedAccessToken = str;
    }

    @NotNull
    public String toString() {
        return "PlenaryCredentials: deviceId:[" + this.deviceID + "] accountId:[" + this.accountID + "] connectedAccountId:[" + this.connectedAccountID + "] accessToken:[" + this.maskedAccessToken + "]";
    }
}
