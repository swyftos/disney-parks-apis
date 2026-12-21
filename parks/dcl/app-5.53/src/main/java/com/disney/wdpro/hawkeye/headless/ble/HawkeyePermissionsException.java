package com.disney.wdpro.hawkeye.headless.ble;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: HawkeyePermissionExceptions.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00060\u0001j\u0002`\u0002:\u0003\u0007\b\tB\u0011\b\u0004\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006\u0082\u0001\u0003\n\u000b\f¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/ble/HawkeyePermissionsException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "", "message", "<init>", "(Ljava/lang/String;)V", "HawkeyeBluetoothNotEnabledException", "HawkeyeLocationNotEnabledException", "HawkeyeMissingPermissionsException", "Lcom/disney/wdpro/hawkeye/headless/ble/HawkeyePermissionsException$HawkeyeBluetoothNotEnabledException;", "Lcom/disney/wdpro/hawkeye/headless/ble/HawkeyePermissionsException$HawkeyeLocationNotEnabledException;", "Lcom/disney/wdpro/hawkeye/headless/ble/HawkeyePermissionsException$HawkeyeMissingPermissionsException;", "hawkeye-headless-ble_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public abstract class HawkeyePermissionsException extends Exception {
    public /* synthetic */ HawkeyePermissionsException(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    /* JADX INFO: compiled from: HawkeyePermissionExceptions.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/ble/HawkeyePermissionsException$HawkeyeMissingPermissionsException;", "Lcom/disney/wdpro/hawkeye/headless/ble/HawkeyePermissionsException;", "()V", "hawkeye-headless-ble_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class HawkeyeMissingPermissionsException extends HawkeyePermissionsException {
        public static final HawkeyeMissingPermissionsException INSTANCE = new HawkeyeMissingPermissionsException();

        private HawkeyeMissingPermissionsException() {
            super("Required Permissions not granted", null);
        }
    }

    private HawkeyePermissionsException(String str) {
        super(str);
    }

    /* JADX INFO: compiled from: HawkeyePermissionExceptions.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/ble/HawkeyePermissionsException$HawkeyeBluetoothNotEnabledException;", "Lcom/disney/wdpro/hawkeye/headless/ble/HawkeyePermissionsException;", "()V", "hawkeye-headless-ble_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class HawkeyeBluetoothNotEnabledException extends HawkeyePermissionsException {
        public static final HawkeyeBluetoothNotEnabledException INSTANCE = new HawkeyeBluetoothNotEnabledException();

        private HawkeyeBluetoothNotEnabledException() {
            super("Bluetooth not enabled", null);
        }
    }

    /* JADX INFO: compiled from: HawkeyePermissionExceptions.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/ble/HawkeyePermissionsException$HawkeyeLocationNotEnabledException;", "Lcom/disney/wdpro/hawkeye/headless/ble/HawkeyePermissionsException;", "()V", "hawkeye-headless-ble_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class HawkeyeLocationNotEnabledException extends HawkeyePermissionsException {
        public static final HawkeyeLocationNotEnabledException INSTANCE = new HawkeyeLocationNotEnabledException();

        private HawkeyeLocationNotEnabledException() {
            super("Location not enabled", null);
        }
    }
}
