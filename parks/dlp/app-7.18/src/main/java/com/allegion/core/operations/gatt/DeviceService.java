package com.allegion.core.operations.gatt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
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
