package co.ujet.android.clean.entity.deflectedevent;

import co.ujet.android.commons.libs.uson.SerializedName;

/* JADX INFO: loaded from: classes2.dex */
public class DeflectedEventRequest {

    @SerializedName("events")
    private DeflectedEventData[] deflectedEventData;

    public DeflectedEventRequest(int i) {
        this.deflectedEventData = new DeflectedEventData[i];
    }

    public static DeflectedEventRequest a(DeflectedEventData... deflectedEventDataArr) {
        DeflectedEventRequest deflectedEventRequest = new DeflectedEventRequest(deflectedEventDataArr.length);
        int length = deflectedEventDataArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            deflectedEventRequest.deflectedEventData[i2] = deflectedEventDataArr[i];
            i++;
            i2++;
        }
        return deflectedEventRequest;
    }
}
