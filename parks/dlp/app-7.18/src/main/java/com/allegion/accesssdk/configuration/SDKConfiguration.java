package com.allegion.accesssdk.configuration;

import android.app.Application;
import com.allegion.accessblecredential.communication.IAlBLEConfig;
import com.allegion.accesshub.configuration.HubConfiguration;
import com.allegion.accesssdk.BuildConfig;
import com.allegion.accesssdk.R;
import com.allegion.accesssdk.exceptions.MobileAccessException;
import com.allegion.accesssdk.exceptions.MobileAccessExceptionType;
import com.allegion.accesssdk.interfaces.Subscriber;
import com.allegion.accesssdk.models.Account;
import com.allegion.accesssdk.models.MobileAccessConfiguration;
import com.allegion.accesssdk.utilities.StringHelper;
import com.allegion.alsecurity.AlKeyManagement;
import com.allegion.alsecurity.AlSecureStorage;
import com.allegion.alsecurity.enums.AlKeyType;
import com.allegion.alsecurity.exceptions.AlSecurityException;
import com.allegion.alsecurity.interfaces.IAlKeyManagement;
import com.allegion.logging.AlLog;
import java.security.PublicKey;
import java.security.interfaces.ECPublicKey;
import java.util.UUID;
import java.util.concurrent.TimeoutException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000 >2\u00020\u0001:\u0001>BA\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0002\u0010\fJ\u0013\u0010,\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0000¢\u0006\u0002\b-J\u0006\u0010.\u001a\u00020/J\r\u00100\u001a\u00020/H\u0000¢\u0006\u0002\b1J\u0013\u00102\u001a\b\u0012\u0004\u0012\u00020*0\u000eH\u0000¢\u0006\u0002\b3J\r\u00104\u001a\u00020/H\u0000¢\u0006\u0002\b5J\u0015\u00106\u001a\u0002072\u0006\u00108\u001a\u000209H\u0000¢\u0006\u0002\b:J\u0015\u0010;\u001a\u0002072\u0006\u0010<\u001a\u00020*H\u0000¢\u0006\u0002\b=R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\u00020\tX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0017\u001a\u00020\u0005X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001a\u0010\u001c\u001a\u00020\u0003X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u001a\u0010%\u001a\u00020\u0007X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\"\"\u0004\b'\u0010(R\u0017\u0010)\u001a\b\u0012\u0004\u0012\u00020*0\u000e¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u0011¨\u0006?"}, d2 = {"Lcom/allegion/accesssdk/configuration/SDKConfiguration;", "", "injectableHubConfiguration", "Lcom/allegion/accesshub/configuration/HubConfiguration;", "injectableBLEConfig", "Lcom/allegion/accessblecredential/communication/IAlBLEConfig;", "injectableKeyManagement", "Lcom/allegion/alsecurity/interfaces/IAlKeyManagement;", "injectableApplication", "Landroid/app/Application;", "injectableSecureStorage", "Lcom/allegion/alsecurity/AlSecureStorage;", "(Lcom/allegion/accesshub/configuration/HubConfiguration;Lcom/allegion/accessblecredential/communication/IAlBLEConfig;Lcom/allegion/alsecurity/interfaces/IAlKeyManagement;Landroid/app/Application;Lcom/allegion/alsecurity/AlSecureStorage;)V", "accountSubscriber", "Lcom/allegion/accesssdk/interfaces/Subscriber;", "Lcom/allegion/accesssdk/models/Account;", "getAccountSubscriber", "()Lcom/allegion/accesssdk/interfaces/Subscriber;", "application", "getApplication", "()Landroid/app/Application;", "setApplication", "(Landroid/app/Application;)V", "bleConfiguration", "getBleConfiguration", "()Lcom/allegion/accessblecredential/communication/IAlBLEConfig;", "setBleConfiguration", "(Lcom/allegion/accessblecredential/communication/IAlBLEConfig;)V", "hubConfiguration", "getHubConfiguration", "()Lcom/allegion/accesshub/configuration/HubConfiguration;", "setHubConfiguration", "(Lcom/allegion/accesshub/configuration/HubConfiguration;)V", "getInjectableKeyManagement", "()Lcom/allegion/alsecurity/interfaces/IAlKeyManagement;", "getInjectableSecureStorage", "()Lcom/allegion/alsecurity/AlSecureStorage;", "keyManagement", "getKeyManagement", "setKeyManagement", "(Lcom/allegion/alsecurity/interfaces/IAlKeyManagement;)V", "mobileAccessConfigSubscriber", "Lcom/allegion/accesssdk/models/MobileAccessConfiguration;", "getMobileAccessConfigSubscriber", "accountUpdateListener", "accountUpdateListener$AccessSdk_prodRelease", "exportEccDevicePublicKeyUncompressed", "", "generateAndExportNewECCDevicePublicKey", "generateAndExportNewECCDevicePublicKey$AccessSdk_prodRelease", "mobileAccessConfigurationUpdateListener", "mobileAccessConfigurationUpdateListener$AccessSdk_prodRelease", "pullAndExportKeyPair", "pullAndExportKeyPair$AccessSdk_prodRelease", "updateDeviceID", "", "updatedDeviceID", "Ljava/util/UUID;", "updateDeviceID$AccessSdk_prodRelease", "updateUserConfig", "userConfig", "updateUserConfig$AccessSdk_prodRelease", "Companion", "AccessSdk_prodRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class SDKConfiguration {

    @NotNull
    private static final String deviceKeyReference = "device";

    @NotNull
    private final Subscriber<Account> accountSubscriber;
    public Application application;
    public IAlBLEConfig bleConfiguration;
    public HubConfiguration hubConfiguration;

    @Nullable
    private final IAlKeyManagement injectableKeyManagement;

    @Nullable
    private final AlSecureStorage injectableSecureStorage;
    public IAlKeyManagement keyManagement;

    @NotNull
    private final Subscriber<MobileAccessConfiguration> mobileAccessConfigSubscriber;

    public SDKConfiguration() {
        this(null, null, null, null, null, 31, null);
    }

    public SDKConfiguration(@Nullable HubConfiguration hubConfiguration, @Nullable IAlBLEConfig iAlBLEConfig, @Nullable IAlKeyManagement iAlKeyManagement, @Nullable Application application, @Nullable AlSecureStorage alSecureStorage) {
        this.injectableKeyManagement = iAlKeyManagement;
        this.injectableSecureStorage = alSecureStorage;
        this.accountSubscriber = accountUpdateListener$AccessSdk_prodRelease();
        this.mobileAccessConfigSubscriber = mobileAccessConfigurationUpdateListener$AccessSdk_prodRelease();
        if (hubConfiguration != null) {
            setHubConfiguration(hubConfiguration);
        }
        if (iAlBLEConfig != null) {
            setBleConfiguration(iAlBLEConfig);
        }
        if (iAlKeyManagement != null) {
            setKeyManagement(iAlKeyManagement);
        }
        if (application != null) {
            setApplication(application);
        }
    }

    public /* synthetic */ SDKConfiguration(HubConfiguration hubConfiguration, IAlBLEConfig iAlBLEConfig, IAlKeyManagement iAlKeyManagement, Application application, AlSecureStorage alSecureStorage, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : hubConfiguration, (i & 2) != 0 ? null : iAlBLEConfig, (i & 4) != 0 ? null : iAlKeyManagement, (i & 8) != 0 ? null : application, (i & 16) != 0 ? null : alSecureStorage);
    }

    @Nullable
    public final IAlKeyManagement getInjectableKeyManagement() {
        return this.injectableKeyManagement;
    }

    @Nullable
    public final AlSecureStorage getInjectableSecureStorage() {
        return this.injectableSecureStorage;
    }

    @NotNull
    public final HubConfiguration getHubConfiguration() {
        HubConfiguration hubConfiguration = this.hubConfiguration;
        if (hubConfiguration != null) {
            return hubConfiguration;
        }
        Intrinsics.throwUninitializedPropertyAccessException("hubConfiguration");
        return null;
    }

    public final void setHubConfiguration(@NotNull HubConfiguration hubConfiguration) {
        Intrinsics.checkNotNullParameter(hubConfiguration, "<set-?>");
        this.hubConfiguration = hubConfiguration;
    }

    @NotNull
    public final IAlBLEConfig getBleConfiguration() {
        IAlBLEConfig iAlBLEConfig = this.bleConfiguration;
        if (iAlBLEConfig != null) {
            return iAlBLEConfig;
        }
        Intrinsics.throwUninitializedPropertyAccessException("bleConfiguration");
        return null;
    }

    public final void setBleConfiguration(@NotNull IAlBLEConfig iAlBLEConfig) {
        Intrinsics.checkNotNullParameter(iAlBLEConfig, "<set-?>");
        this.bleConfiguration = iAlBLEConfig;
    }

    @NotNull
    public final IAlKeyManagement getKeyManagement() {
        IAlKeyManagement iAlKeyManagement = this.keyManagement;
        if (iAlKeyManagement != null) {
            return iAlKeyManagement;
        }
        Intrinsics.throwUninitializedPropertyAccessException("keyManagement");
        return null;
    }

    public final void setKeyManagement(@NotNull IAlKeyManagement iAlKeyManagement) {
        Intrinsics.checkNotNullParameter(iAlKeyManagement, "<set-?>");
        this.keyManagement = iAlKeyManagement;
    }

    @NotNull
    public final Application getApplication() {
        Application application = this.application;
        if (application != null) {
            return application;
        }
        Intrinsics.throwUninitializedPropertyAccessException("application");
        return null;
    }

    public final void setApplication(@NotNull Application application) {
        Intrinsics.checkNotNullParameter(application, "<set-?>");
        this.application = application;
    }

    @NotNull
    public final Subscriber<Account> getAccountSubscriber() {
        return this.accountSubscriber;
    }

    @NotNull
    public final Subscriber<MobileAccessConfiguration> getMobileAccessConfigSubscriber() {
        return this.mobileAccessConfigSubscriber;
    }

    @NotNull
    public final byte[] exportEccDevicePublicKeyUncompressed() {
        if (this.keyManagement == null) {
            AlLog.e("An attempt to get an uncompressed public key was made beforekeyManagement was initialized in SDKConfiguration.", new Object[0]);
            NullPointerException nullPointerException = new NullPointerException();
            MobileAccessExceptionType mobileAccessExceptionType = MobileAccessExceptionType.SDK_NOT_INITIALIZED;
            StringHelper.Companion companion = StringHelper.INSTANCE;
            throw new MobileAccessException(nullPointerException, mobileAccessExceptionType, companion.getString(R.string.unable_to_export_public_keys_error_description), companion.getString(R.string.sdk_configuration_not_initialized_failure_reason), companion.getString(R.string.reinitialize_the_sdk_or_contact_support_recovery_suggestion), null, 32, null);
        }
        try {
            return pullAndExportKeyPair$AccessSdk_prodRelease();
        } catch (AlSecurityException e) {
            AlLog.e(e);
            return generateAndExportNewECCDevicePublicKey$AccessSdk_prodRelease();
        } catch (IllegalArgumentException e2) {
            AlLog.e(e2);
            return generateAndExportNewECCDevicePublicKey$AccessSdk_prodRelease();
        }
    }

    @NotNull
    public final byte[] generateAndExportNewECCDevicePublicKey$AccessSdk_prodRelease() throws MobileAccessException {
        for (int i = 0; i < 3; i++) {
            try {
                this.getKeyManagement().generateKey(AlKeyType.ECC_ECDSA_SPEC256R1, "device");
                return this.pullAndExportKeyPair$AccessSdk_prodRelease();
            } catch (AlSecurityException e) {
                AlLog.e(e);
            }
        }
        TimeoutException timeoutException = new TimeoutException();
        MobileAccessExceptionType mobileAccessExceptionType = MobileAccessExceptionType.OPERATION_FAILED;
        StringHelper.Companion companion = StringHelper.INSTANCE;
        throw new MobileAccessException(timeoutException, mobileAccessExceptionType, companion.getString(R.string.unable_to_export_public_keys_error_description), companion.getString(R.string.sdk_exceeded_export_retry_amount_failure_reason), companion.getString(R.string.reinitialize_the_sdk_or_contact_support_recovery_suggestion), null, 32, null);
    }

    @NotNull
    public final byte[] pullAndExportKeyPair$AccessSdk_prodRelease() {
        PublicKey publicKey = getKeyManagement().getKeyPair("device").getPublic();
        Intrinsics.checkNotNull(publicKey, "null cannot be cast to non-null type java.security.interfaces.ECPublicKey");
        return getKeyManagement().exportPublicKeyX963Uncompressed((ECPublicKey) publicKey);
    }

    public final void updateDeviceID$AccessSdk_prodRelease(@NotNull UUID updatedDeviceID) {
        Intrinsics.checkNotNullParameter(updatedDeviceID, "updatedDeviceID");
        try {
            AlLog.d("Now updating hubConfiguration deviceID of " + getHubConfiguration().getDeviceID() + " to " + updatedDeviceID, new Object[0]);
        } catch (Exception e) {
            AlLog.e("Could not check value of hubConfiguration deviceID due to caught exception of " + e, new Object[0]);
        }
        getHubConfiguration().updateDeviceID(updatedDeviceID);
        AlLog.d("hubConfiguration.deviceID is now " + getHubConfiguration().getDeviceID(), new Object[0]);
    }

    public final void updateUserConfig$AccessSdk_prodRelease(@NotNull MobileAccessConfiguration userConfig) {
        Intrinsics.checkNotNullParameter(userConfig, "userConfig");
        IAlKeyManagement alKeyManagement = this.injectableKeyManagement;
        if (alKeyManagement == null) {
            alKeyManagement = new AlKeyManagement(userConfig.getApplicationContext(), false, null, 4, null);
        }
        IAlKeyManagement iAlKeyManagement = alKeyManagement;
        AlSecureStorage alSecureStorage = this.injectableSecureStorage;
        if (alSecureStorage == null) {
            alSecureStorage = new AlSecureStorage(userConfig.getApplicationContext());
        }
        AlSecureStorage alSecureStorage2 = alSecureStorage;
        setKeyManagement(iAlKeyManagement);
        setHubConfiguration(new HubConfiguration(userConfig.getSubscriptionKey(), userConfig.getPinSet(), getKeyManagement(), "device", alSecureStorage2));
        setBleConfiguration(new ALBLEConfig(userConfig.getApplicationContext(), "device", iAlKeyManagement, alSecureStorage2, BuildConfig.SESSION_KEY_REFERENCE));
        setApplication(userConfig.getApplicationContext());
    }

    @NotNull
    public final Subscriber<Account> accountUpdateListener$AccessSdk_prodRelease() {
        return new Subscriber<Account>() { // from class: com.allegion.accesssdk.configuration.SDKConfiguration$accountUpdateListener$1
            @Override // com.allegion.accesssdk.interfaces.Subscriber
            public void receiveUpdate(@NotNull Account data) {
                Intrinsics.checkNotNullParameter(data, "data");
                this.this$0.updateDeviceID$AccessSdk_prodRelease(data.getDeviceID());
            }
        };
    }

    @NotNull
    public final Subscriber<MobileAccessConfiguration> mobileAccessConfigurationUpdateListener$AccessSdk_prodRelease() {
        return new Subscriber<MobileAccessConfiguration>() { // from class: com.allegion.accesssdk.configuration.SDKConfiguration$mobileAccessConfigurationUpdateListener$1
            @Override // com.allegion.accesssdk.interfaces.Subscriber
            public void receiveUpdate(@NotNull MobileAccessConfiguration data) {
                Intrinsics.checkNotNullParameter(data, "data");
                this.this$0.updateUserConfig$AccessSdk_prodRelease(data);
            }
        };
    }
}
