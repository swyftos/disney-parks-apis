package com.disney.wdpro.eservices_ui.commons.dto;

import com.disney.wdpro.eservices_ui.commons.data.dto.ResortConfigurationModel;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes36.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0017\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bR\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/dto/BluetoothStrings;", "", ResortConfigurationModel.DEVICE_NOT_SUPPORT_BLE_HEADLINE_KEY, "", ResortConfigurationModel.BLUETOOTH_OFF_HEADLINE_KEY, ResortConfigurationModel.BLUETOOTH_OFF_BUTTON_KEY, DigitalKeyStrings.BLUETOOTH_ON_HEADLINE_KEY, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getDeviceNotSupportBLEHeadline", "()Ljava/lang/String;", "getBluetoothOffHeadline", "getBluetoothOffButton", "getBluetoothOnHeadline", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class BluetoothStrings {

    @Nullable
    private final String bluetoothOffButton;

    @Nullable
    private final String bluetoothOffHeadline;

    @Nullable
    private final String bluetoothOnHeadline;

    @Nullable
    private final String deviceNotSupportBLEHeadline;

    public BluetoothStrings(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
        this.deviceNotSupportBLEHeadline = str;
        this.bluetoothOffHeadline = str2;
        this.bluetoothOffButton = str3;
        this.bluetoothOnHeadline = str4;
    }

    @Nullable
    public String getBluetoothOffButton() {
        return this.bluetoothOffButton;
    }

    @Nullable
    public String getBluetoothOffHeadline() {
        return this.bluetoothOffHeadline;
    }

    @Nullable
    public String getBluetoothOnHeadline() {
        return this.bluetoothOnHeadline;
    }

    @Nullable
    public String getDeviceNotSupportBLEHeadline() {
        return this.deviceNotSupportBLEHeadline;
    }
}
