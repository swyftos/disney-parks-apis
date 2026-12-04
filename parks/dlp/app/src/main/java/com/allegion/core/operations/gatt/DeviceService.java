package com.allegion.core.operations.gatt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
public class DeviceService {
    private DeviceCharacteristic[] characteristic;
    private String name;
    private String uuid;

    public String getName() {
        return this.name;
    }

    public String getUuid() {
        return this.uuid;
    }

    public DeviceCharacteristic[] getCharacteristic() {
        return this.characteristic;
    }
}
