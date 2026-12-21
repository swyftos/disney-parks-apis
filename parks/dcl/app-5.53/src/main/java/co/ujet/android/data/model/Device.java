package co.ujet.android.data.model;

import co.ujet.android.commons.libs.uson.SerializedName;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public class Device {

    @SerializedName("id")
    private int deviceId;

    @SerializedName("device_token")
    private String deviceToken;

    @SerializedName("device_type")
    private String deviceType;

    @SerializedName("phone_number")
    private String phoneNumber;

    public Device() {
    }

    public final int a() {
        return this.deviceId;
    }

    public Device(String str) {
        this.deviceToken = str;
        this.deviceType = "android";
    }

    public final void a(String str) {
        this.deviceToken = str;
    }
}
