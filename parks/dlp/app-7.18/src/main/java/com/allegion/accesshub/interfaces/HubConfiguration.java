package com.allegion.accesshub.interfaces;

import com.allegion.alsecurity.interfaces.IAlSecureStorage;
import java.security.PrivateKey;
import java.util.HashMap;
import java.util.UUID;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0003H&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR.\u0010\n\u001a\u001e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u000bj\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f`\rX¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0012\u0010\u0010\u001a\u00020\u0011X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0012\u0010\u0014\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0005¨\u0006\u0019"}, d2 = {"Lcom/allegion/accesshub/interfaces/HubConfiguration;", "", "deviceID", "Ljava/util/UUID;", "getDeviceID", "()Ljava/util/UUID;", "deviceSigningKey", "Ljava/security/PrivateKey;", "getDeviceSigningKey", "()Ljava/security/PrivateKey;", "pinSet", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "getPinSet", "()Ljava/util/HashMap;", "storage", "Lcom/allegion/alsecurity/interfaces/IAlSecureStorage;", "getStorage", "()Lcom/allegion/alsecurity/interfaces/IAlSecureStorage;", "subscriptionKey", "getSubscriptionKey", "updateDeviceID", "", "newDeviceID", "AccessHub_prodRelease"}, k = 1, mv = {1, 4, 3})
public interface HubConfiguration {
    @NotNull
    UUID getDeviceID();

    @NotNull
    PrivateKey getDeviceSigningKey();

    @NotNull
    HashMap<String, String> getPinSet();

    @NotNull
    IAlSecureStorage getStorage();

    @NotNull
    UUID getSubscriptionKey();

    void updateDeviceID(@NotNull UUID newDeviceID);
}
