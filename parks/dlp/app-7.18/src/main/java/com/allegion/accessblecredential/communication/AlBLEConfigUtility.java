package com.allegion.accessblecredential.communication;

import com.allegion.accessblecredential.exception.AlBleComponentException;
import com.allegion.accessblecredential.utility.AlDeviceStorage;
import com.allegion.alsecurity.enums.AlKeyType;
import com.allegion.alsecurity.exceptions.AlSecurityException;
import com.allegion.alsecurity.interfaces.IAlKeyManagement;
import com.allegion.logging.AlLog;
import java.security.KeyPair;
import java.security.interfaces.ECPublicKey;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015J\u000e\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\b\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\f\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0010\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u000b¨\u0006\u0019"}, d2 = {"Lcom/allegion/accessblecredential/communication/AlBLEConfigUtility;", "", "()V", "EXCEPTION_BLE_CONFIG_NULL", "", "EXCEPTION_KEY_MANAGER_NULL", "config", "Lcom/allegion/accessblecredential/communication/IAlBLEConfig;", "deviceKey", "Ljava/security/KeyPair;", "getDeviceKey", "()Ljava/security/KeyPair;", "deviceStorage", "Lcom/allegion/accessblecredential/utility/AlDeviceStorage;", "getDeviceStorage", "()Lcom/allegion/accessblecredential/utility/AlDeviceStorage;", "sessionKey", "getSessionKey", "exportEccPublicKey", "", "eccPublicKey", "Ljava/security/interfaces/ECPublicKey;", "setConfig", "", "bleConfig", "AccessBleCredential_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class AlBLEConfigUtility {

    @NotNull
    private static final String EXCEPTION_BLE_CONFIG_NULL = "BLE config cannot be null";

    @NotNull
    private static final String EXCEPTION_KEY_MANAGER_NULL = "Key manager not set";

    @NotNull
    public static final AlBLEConfigUtility INSTANCE = new AlBLEConfigUtility();

    @Nullable
    private static IAlBLEConfig config;

    private AlBLEConfigUtility() {
    }

    @NotNull
    public final byte[] exportEccPublicKey(@NotNull ECPublicKey eccPublicKey) throws AlBleComponentException {
        Intrinsics.checkNotNullParameter(eccPublicKey, "eccPublicKey");
        IAlBLEConfig iAlBLEConfig = config;
        Intrinsics.checkNotNull(iAlBLEConfig);
        try {
            return iAlBLEConfig.getKeyManager().exportPublicKeyX963Uncompressed(eccPublicKey);
        } catch (AlSecurityException e) {
            String message = e.getMessage();
            Intrinsics.checkNotNull(message);
            throw new AlBleComponentException(message, e);
        }
    }

    @NotNull
    public final KeyPair getDeviceKey() throws AlBleComponentException {
        IAlBLEConfig iAlBLEConfig = config;
        Intrinsics.checkNotNull(iAlBLEConfig);
        IAlKeyManagement keyManager = iAlBLEConfig.getKeyManager();
        try {
            IAlBLEConfig iAlBLEConfig2 = config;
            Intrinsics.checkNotNull(iAlBLEConfig2);
            return keyManager.getKeyPair(iAlBLEConfig2.getDeviceKeyReference());
        } catch (AlSecurityException e) {
            String message = e.getMessage();
            Intrinsics.checkNotNull(message);
            AlLog.e("Unable to get key pair: %s", message);
            try {
                AlLog.i(e);
                AlKeyType alKeyType = AlKeyType.ECC_ECDSA_SPEC256R1;
                IAlBLEConfig iAlBLEConfig3 = config;
                Intrinsics.checkNotNull(iAlBLEConfig3);
                keyManager.generateKey(alKeyType, iAlBLEConfig3.getDeviceKeyReference());
                IAlBLEConfig iAlBLEConfig4 = config;
                Intrinsics.checkNotNull(iAlBLEConfig4);
                return keyManager.getKeyPair(iAlBLEConfig4.getDeviceKeyReference());
            } catch (AlSecurityException e2) {
                throw new AlBleComponentException("Unable to get device key", e2);
            }
        }
    }

    @NotNull
    public final AlDeviceStorage getDeviceStorage() {
        IAlBLEConfig iAlBLEConfig = config;
        Intrinsics.checkNotNull(iAlBLEConfig);
        return new AlDeviceStorage(iAlBLEConfig.getSecureStorage());
    }

    @NotNull
    public final KeyPair getSessionKey() throws AlBleComponentException {
        IAlBLEConfig iAlBLEConfig = config;
        Intrinsics.checkNotNull(iAlBLEConfig);
        IAlKeyManagement keyManager = iAlBLEConfig.getKeyManager();
        try {
            AlKeyType alKeyType = AlKeyType.ECC_ECDH_SPEC256R1;
            IAlBLEConfig iAlBLEConfig2 = config;
            Intrinsics.checkNotNull(iAlBLEConfig2);
            keyManager.generateKey(alKeyType, iAlBLEConfig2.getSessionKeyReference());
            IAlBLEConfig iAlBLEConfig3 = config;
            Intrinsics.checkNotNull(iAlBLEConfig3);
            return keyManager.getKeyPair(iAlBLEConfig3.getSessionKeyReference());
        } catch (AlSecurityException e) {
            throw new AlBleComponentException("Unable to get session key", e);
        }
    }

    public final void setConfig(@NotNull IAlBLEConfig bleConfig) {
        Intrinsics.checkNotNullParameter(bleConfig, "bleConfig");
        Objects.requireNonNull(bleConfig, EXCEPTION_BLE_CONFIG_NULL);
        Objects.requireNonNull(bleConfig.getKeyManager(), EXCEPTION_KEY_MANAGER_NULL);
        config = bleConfig;
    }
}
