package co.ujet.android.data.model;

import co.ujet.android.commons.libs.uson.SerializedName;
import com.twilio.voice.Constants;
import com.twilio.voice.PublisherMetadata;

/* JADX INFO: loaded from: classes2.dex */
public class Device {

    @SerializedName("id")
    private int deviceId;

    @SerializedName("device_token")
    private String deviceToken;

    @SerializedName(PublisherMetadata.DEVICE_TYPE)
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
        this.deviceType = Constants.PLATFORM_ANDROID;
    }

    public final void a(String str) {
        this.deviceToken = str;
    }
}
