package com.allegion.accesshub.configuration;

import com.allegion.alsecurity.interfaces.IAlKeyManagement;
import com.allegion.alsecurity.interfaces.IAlSecureStorage;
import java.security.PrivateKey;
import java.util.HashMap;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(bv = {}, d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\"\u0010\u000e\u001a\u001e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0007j\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b`\t\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0011\u001a\u00020\b\u0012\u0006\u0010\u0012\u001a\u00020\u000b¢\u0006\u0004\b/\u00100J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\t\u0010\u0006\u001a\u00020\u0002HÆ\u0003J%\u0010\n\u001a\u001e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0007j\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b`\tHÆ\u0003J\t\u0010\f\u001a\u00020\u000bHÆ\u0003JW\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\r\u001a\u00020\u00022$\b\u0002\u0010\u000e\u001a\u001e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0007j\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b`\t2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\b2\b\b\u0002\u0010\u0012\u001a\u00020\u000bHÆ\u0001J\t\u0010\u0014\u001a\u00020\bHÖ\u0001J\t\u0010\u0016\u001a\u00020\u0015HÖ\u0001J\u0013\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003R$\u0010 \u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u00028\u0016@RX\u0096.¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001a\u0010\r\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b!\u0010\u001d\u001a\u0004\b\"\u0010\u001fR6\u0010\u000e\u001a\u001e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0007j\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b`\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u001a\u0010\u0012\u001a\u00020\u000b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u0014\u0010.\u001a\u00020+8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b,\u0010-¨\u00061"}, d2 = {"Lcom/allegion/accesshub/configuration/HubConfiguration;", "Lcom/allegion/accesshub/interfaces/HubConfiguration;", "Ljava/util/UUID;", "newDeviceID", "", "updateDeviceID", "component1", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "component2", "Lcom/allegion/alsecurity/interfaces/IAlSecureStorage;", "component5", "subscriptionKey", "pinSet", "Lcom/allegion/alsecurity/interfaces/IAlKeyManagement;", "keyManagement", "deviceKeyReference", "storage", "copy", "toString", "", "hashCode", "", "other", "", "equals", "<set-?>", "a", "Ljava/util/UUID;", "getDeviceID", "()Ljava/util/UUID;", "deviceID", "b", "getSubscriptionKey", "c", "Ljava/util/HashMap;", "getPinSet", "()Ljava/util/HashMap;", "f", "Lcom/allegion/alsecurity/interfaces/IAlSecureStorage;", "getStorage", "()Lcom/allegion/alsecurity/interfaces/IAlSecureStorage;", "Ljava/security/PrivateKey;", "getDeviceSigningKey", "()Ljava/security/PrivateKey;", "deviceSigningKey", "<init>", "(Ljava/util/UUID;Ljava/util/HashMap;Lcom/allegion/alsecurity/interfaces/IAlKeyManagement;Ljava/lang/String;Lcom/allegion/alsecurity/interfaces/IAlSecureStorage;)V", "AccessHub_prodRelease"}, k = 1, mv = {1, 4, 3})
public final /* data */ class HubConfiguration implements com.allegion.accesshub.interfaces.HubConfiguration {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private UUID deviceID;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final UUID subscriptionKey;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final HashMap<String, String> pinSet;

    /* JADX INFO: renamed from: d, reason: from toString */
    private final IAlKeyManagement keyManagement;

    /* JADX INFO: renamed from: e, reason: from toString */
    private final String deviceKeyReference;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    private final IAlSecureStorage storage;

    public HubConfiguration(@NotNull UUID uuid, @NotNull HashMap<String, String> map, @NotNull IAlKeyManagement iAlKeyManagement, @NotNull String str, @NotNull IAlSecureStorage iAlSecureStorage) {
        Intrinsics.checkNotNullParameter(uuid, "subscriptionKey");
        Intrinsics.checkNotNullParameter(map, "pinSet");
        Intrinsics.checkNotNullParameter(iAlKeyManagement, "keyManagement");
        Intrinsics.checkNotNullParameter(str, "deviceKeyReference");
        Intrinsics.checkNotNullParameter(iAlSecureStorage, "storage");
        this.subscriptionKey = uuid;
        this.pinSet = map;
        this.keyManagement = iAlKeyManagement;
        this.deviceKeyReference = str;
        this.storage = iAlSecureStorage;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ HubConfiguration copy$default(HubConfiguration hubConfiguration, UUID uuid, HashMap map, IAlKeyManagement iAlKeyManagement, String str, IAlSecureStorage iAlSecureStorage, int i, Object obj) {
        if ((i & 1) != 0) {
            uuid = hubConfiguration.getSubscriptionKey();
        }
        if ((i & 2) != 0) {
            map = hubConfiguration.getPinSet();
        }
        HashMap map2 = map;
        if ((i & 4) != 0) {
            iAlKeyManagement = hubConfiguration.keyManagement;
        }
        IAlKeyManagement iAlKeyManagement2 = iAlKeyManagement;
        if ((i & 8) != 0) {
            str = hubConfiguration.deviceKeyReference;
        }
        String str2 = str;
        if ((i & 16) != 0) {
            iAlSecureStorage = hubConfiguration.getStorage();
        }
        return hubConfiguration.copy(uuid, map2, iAlKeyManagement2, str2, iAlSecureStorage);
    }

    @NotNull
    public final UUID component1() {
        return getSubscriptionKey();
    }

    @NotNull
    public final HashMap<String, String> component2() {
        return getPinSet();
    }

    @NotNull
    public final IAlSecureStorage component5() {
        return getStorage();
    }

    @NotNull
    public final HubConfiguration copy(@NotNull UUID subscriptionKey, @NotNull HashMap<String, String> pinSet, @NotNull IAlKeyManagement keyManagement, @NotNull String deviceKeyReference, @NotNull IAlSecureStorage storage) {
        Intrinsics.checkNotNullParameter(subscriptionKey, "subscriptionKey");
        Intrinsics.checkNotNullParameter(pinSet, "pinSet");
        Intrinsics.checkNotNullParameter(keyManagement, "keyManagement");
        Intrinsics.checkNotNullParameter(deviceKeyReference, "deviceKeyReference");
        Intrinsics.checkNotNullParameter(storage, "storage");
        return new HubConfiguration(subscriptionKey, pinSet, keyManagement, deviceKeyReference, storage);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HubConfiguration)) {
            return false;
        }
        HubConfiguration hubConfiguration = (HubConfiguration) other;
        return Intrinsics.areEqual(getSubscriptionKey(), hubConfiguration.getSubscriptionKey()) && Intrinsics.areEqual(getPinSet(), hubConfiguration.getPinSet()) && Intrinsics.areEqual(this.keyManagement, hubConfiguration.keyManagement) && Intrinsics.areEqual(this.deviceKeyReference, hubConfiguration.deviceKeyReference) && Intrinsics.areEqual(getStorage(), hubConfiguration.getStorage());
    }

    @Override // com.allegion.accesshub.interfaces.HubConfiguration
    @NotNull
    public UUID getDeviceID() {
        UUID uuid = this.deviceID;
        if (uuid == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceID");
        }
        return uuid;
    }

    @Override // com.allegion.accesshub.interfaces.HubConfiguration
    @NotNull
    public PrivateKey getDeviceSigningKey() {
        PrivateKey privateKey = this.keyManagement.getKeyPair(this.deviceKeyReference).getPrivate();
        Intrinsics.checkNotNullExpressionValue(privateKey, "keyManagement.getKeyPair…viceKeyReference).private");
        return privateKey;
    }

    @Override // com.allegion.accesshub.interfaces.HubConfiguration
    @NotNull
    public HashMap<String, String> getPinSet() {
        return this.pinSet;
    }

    @Override // com.allegion.accesshub.interfaces.HubConfiguration
    @NotNull
    public IAlSecureStorage getStorage() {
        return this.storage;
    }

    @Override // com.allegion.accesshub.interfaces.HubConfiguration
    @NotNull
    public UUID getSubscriptionKey() {
        return this.subscriptionKey;
    }

    public int hashCode() {
        UUID subscriptionKey = getSubscriptionKey();
        int iHashCode = (subscriptionKey != null ? subscriptionKey.hashCode() : 0) * 31;
        HashMap<String, String> pinSet = getPinSet();
        int iHashCode2 = (iHashCode + (pinSet != null ? pinSet.hashCode() : 0)) * 31;
        IAlKeyManagement iAlKeyManagement = this.keyManagement;
        int iHashCode3 = (iHashCode2 + (iAlKeyManagement != null ? iAlKeyManagement.hashCode() : 0)) * 31;
        String str = this.deviceKeyReference;
        int iHashCode4 = (iHashCode3 + (str != null ? str.hashCode() : 0)) * 31;
        IAlSecureStorage storage = getStorage();
        return iHashCode4 + (storage != null ? storage.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "HubConfiguration(subscriptionKey=" + getSubscriptionKey() + ", pinSet=" + getPinSet() + ", keyManagement=" + this.keyManagement + ", deviceKeyReference=" + this.deviceKeyReference + ", storage=" + getStorage() + ")";
    }

    @Override // com.allegion.accesshub.interfaces.HubConfiguration
    public void updateDeviceID(@NotNull UUID newDeviceID) {
        Intrinsics.checkNotNullParameter(newDeviceID, "newDeviceID");
        this.deviceID = newDeviceID;
    }
}
