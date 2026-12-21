package com.allegion.accesssdk.models;

import com.allegion.accesssdk.utilities.UUIDUtility;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.io.Serializable;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0080\b\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u0019\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\n2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\b\u0010\u0014\u001a\u00020\u0015H\u0016R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007R\u0011\u0010\t\u001a\u00020\n8G¢\u0006\u0006\u001a\u0004\b\t\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/allegion/accesssdk/models/Account;", "Ljava/io/Serializable;", "deviceID", "Ljava/util/UUID;", "accountID", "(Ljava/util/UUID;Ljava/util/UUID;)V", "getAccountID", "()Ljava/util/UUID;", "getDeviceID", "isEmpty", "", "()Z", "component1", "component2", "copy", "equals", "other", "", "hashCode", "", "toString", "", "Companion", "AccessSdk_prodRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class Account implements Serializable {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final Account empty;

    @NotNull
    private final UUID accountID;

    @NotNull
    private final UUID deviceID;

    public static /* synthetic */ Account copy$default(Account account, UUID uuid, UUID uuid2, int i, Object obj) {
        if ((i & 1) != 0) {
            uuid = account.deviceID;
        }
        if ((i & 2) != 0) {
            uuid2 = account.accountID;
        }
        return account.copy(uuid, uuid2);
    }

    @NotNull
    public static final Account getEmpty() {
        return INSTANCE.getEmpty();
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
    public final Account copy(@JsonProperty("deviceID") @NotNull UUID deviceID, @JsonProperty("accountID") @NotNull UUID accountID) {
        Intrinsics.checkNotNullParameter(deviceID, "deviceID");
        Intrinsics.checkNotNullParameter(accountID, "accountID");
        return new Account(deviceID, accountID);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Account)) {
            return false;
        }
        Account account = (Account) other;
        return Intrinsics.areEqual(this.deviceID, account.deviceID) && Intrinsics.areEqual(this.accountID, account.accountID);
    }

    public int hashCode() {
        return (this.deviceID.hashCode() * 31) + this.accountID.hashCode();
    }

    public Account(@JsonProperty("deviceID") @NotNull UUID uuid, @JsonProperty("accountID") @NotNull UUID uuid2) {
        Intrinsics.checkNotNullParameter(uuid, "deviceID");
        Intrinsics.checkNotNullParameter(uuid2, "accountID");
        this.deviceID = uuid;
        this.accountID = uuid2;
    }

    @NotNull
    public final UUID getDeviceID() {
        return this.deviceID;
    }

    @NotNull
    public final UUID getAccountID() {
        return this.accountID;
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0005\u0010\u0002\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/allegion/accesssdk/models/Account$Companion;", "", "()V", "empty", "Lcom/allegion/accesssdk/models/Account;", "getEmpty$annotations", "getEmpty", "()Lcom/allegion/accesssdk/models/Account;", "AccessSdk_prodRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public static /* synthetic */ void getEmpty$annotations() {
        }

        private Companion() {
        }

        @NotNull
        public final Account getEmpty() {
            return Account.empty;
        }
    }

    static {
        UUIDUtility.Companion companion = UUIDUtility.INSTANCE;
        empty = new Account(companion.empty(), companion.empty());
    }

    @JsonIgnore
    public final boolean isEmpty() {
        UUID uuid = this.deviceID;
        UUIDUtility.Companion companion = UUIDUtility.INSTANCE;
        return Intrinsics.areEqual(uuid, companion.empty()) || Intrinsics.areEqual(this.accountID, companion.empty());
    }

    @NotNull
    public String toString() {
        return "Account: deviceID: " + this.deviceID + ", accountID: " + this.accountID;
    }
}
