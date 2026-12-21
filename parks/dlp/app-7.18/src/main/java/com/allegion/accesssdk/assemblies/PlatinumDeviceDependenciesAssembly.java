package com.allegion.accesssdk.assemblies;

import android.bluetooth.BluetoothDevice;
import android.content.Context;
import com.allegion.accessblecredential.ble.CredentialBLEDevice;
import com.allegion.accessblecredential.ble.CredentialBLEPeripheral;
import com.allegion.accessblecredential.communication.AlPlatinumMediator;
import com.allegion.accessblecredential.enums.AlProtocolVersion;
import com.allegion.accessblecredential.listeners.IOnPeripheralInteractionListener;
import com.allegion.accesssdk.BuildConfig;
import com.allegion.accesssdk.R;
import com.allegion.accesssdk.actions.BLEManagerFactory;
import com.allegion.accesssdk.configuration.SDKConfiguration;
import com.allegion.accesssdk.exceptions.MobileAccessException;
import com.allegion.accesssdk.exceptions.MobileAccessExceptionType;
import com.allegion.accesssdk.interfaces.InitializableNoTourPayloadManagement;
import com.allegion.accesssdk.utilities.StringHelper;
import com.allegion.logging.AlLog;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u000e\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bR\u001a\u0010\t\u001a\u00020\nX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u001e\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0012@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u001c"}, d2 = {"Lcom/allegion/accesssdk/assemblies/PlatinumDeviceDependenciesAssembly;", "Lcom/allegion/accesssdk/assemblies/ManagerDependenciesAssembly;", "managerFactory", "Lcom/allegion/accesssdk/actions/BLEManagerFactory;", BuildConfig.DEVICE_KEY_REFERENCE, "Lcom/allegion/accessblecredential/ble/CredentialBLEDevice;", "sdkConfiguration", "Lcom/allegion/accesssdk/configuration/SDKConfiguration;", "(Lcom/allegion/accesssdk/actions/BLEManagerFactory;Lcom/allegion/accessblecredential/ble/CredentialBLEDevice;Lcom/allegion/accesssdk/configuration/SDKConfiguration;)V", "credentialBLEPeripheral", "Lcom/allegion/accessblecredential/ble/CredentialBLEPeripheral;", "getCredentialBLEPeripheral", "()Lcom/allegion/accessblecredential/ble/CredentialBLEPeripheral;", "setCredentialBLEPeripheral", "(Lcom/allegion/accessblecredential/ble/CredentialBLEPeripheral;)V", "getDevice", "()Lcom/allegion/accessblecredential/ble/CredentialBLEDevice;", "<set-?>", "Lcom/allegion/accesssdk/interfaces/InitializableNoTourPayloadManagement;", "initializablePayloadManager", "getInitializablePayloadManager", "()Lcom/allegion/accesssdk/interfaces/InitializableNoTourPayloadManagement;", "getSdkConfiguration", "()Lcom/allegion/accesssdk/configuration/SDKConfiguration;", "getPlatinumMediator", "Lcom/allegion/accessblecredential/communication/AlPlatinumMediator;", "listener", "Lcom/allegion/accessblecredential/listeners/IOnPeripheralInteractionListener;", "AccessSdk_prodRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class PlatinumDeviceDependenciesAssembly extends ManagerDependenciesAssembly {
    public CredentialBLEPeripheral credentialBLEPeripheral;

    @NotNull
    private final CredentialBLEDevice device;

    @NotNull
    private InitializableNoTourPayloadManagement initializablePayloadManager;

    @NotNull
    private final SDKConfiguration sdkConfiguration;

    @NotNull
    public final CredentialBLEDevice getDevice() {
        return this.device;
    }

    @NotNull
    public final SDKConfiguration getSdkConfiguration() {
        return this.sdkConfiguration;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlatinumDeviceDependenciesAssembly(@NotNull BLEManagerFactory bLEManagerFactory, @NotNull CredentialBLEDevice credentialBLEDevice, @NotNull SDKConfiguration sDKConfiguration) {
        Unit unit;
        super(bLEManagerFactory);
        Intrinsics.checkNotNullParameter(bLEManagerFactory, "managerFactory");
        Intrinsics.checkNotNullParameter(credentialBLEDevice, BuildConfig.DEVICE_KEY_REFERENCE);
        Intrinsics.checkNotNullParameter(sDKConfiguration, "sdkConfiguration");
        this.device = credentialBLEDevice;
        this.sdkConfiguration = sDKConfiguration;
        this.initializablePayloadManager = bLEManagerFactory.getSingletonManagerFactory().getInitializableNoTourPayloadManager();
        BluetoothDevice bluetoothDevice = credentialBLEDevice.getBluetoothDevice();
        if (bluetoothDevice != null) {
            String serialNumber = credentialBLEDevice.getSerialNumber();
            Intrinsics.checkNotNullExpressionValue(serialNumber, "getSerialNumber(...)");
            AlProtocolVersion deviceProtocolVersion = credentialBLEDevice.getDeviceProtocolVersion();
            Context applicationContext = sDKConfiguration.getApplication().getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            setCredentialBLEPeripheral(new CredentialBLEPeripheral(bluetoothDevice, serialNumber, deviceProtocolVersion, applicationContext));
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit != null) {
            return;
        }
        AlLog.e("An attempt was made to initialize a PlatinumDevice without a Bluetooth device in the provided CredentialBLEDevice", new Object[0]);
        Exception exc = new Exception();
        MobileAccessExceptionType mobileAccessExceptionType = MobileAccessExceptionType.OPERATION_FAILED;
        StringHelper.Companion companion = StringHelper.INSTANCE;
        throw new MobileAccessException(exc, mobileAccessExceptionType, companion.getString(R.string.unable_to_initialize_object_error_description), companion.getString(R.string.no_bluetooth_device_provided_failure_reason), companion.getString(R.string.default_recovery_suggestion), null, 32, null);
    }

    @NotNull
    public final InitializableNoTourPayloadManagement getInitializablePayloadManager() {
        return this.initializablePayloadManager;
    }

    @NotNull
    public final CredentialBLEPeripheral getCredentialBLEPeripheral() {
        CredentialBLEPeripheral credentialBLEPeripheral = this.credentialBLEPeripheral;
        if (credentialBLEPeripheral != null) {
            return credentialBLEPeripheral;
        }
        Intrinsics.throwUninitializedPropertyAccessException("credentialBLEPeripheral");
        return null;
    }

    public final void setCredentialBLEPeripheral(@NotNull CredentialBLEPeripheral credentialBLEPeripheral) {
        Intrinsics.checkNotNullParameter(credentialBLEPeripheral, "<set-?>");
        this.credentialBLEPeripheral = credentialBLEPeripheral;
    }

    @NotNull
    public final AlPlatinumMediator getPlatinumMediator(@NotNull IOnPeripheralInteractionListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        return new AlPlatinumMediator(getCredentialBLEPeripheral(), this.sdkConfiguration.getBleConfiguration(), listener);
    }
}
