package com.disney.messaging.mobile.android.lib.model.guest;

import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class Address {
    private Map<String, String> attributes;
    private Channel channel;

    public void setChannel(Channel channel) {
        this.channel = channel;
    }

    public Map<String, String> getAttributes() {
        return this.attributes;
    }

    public void setAttributes(Map<String, String> map) {
        this.attributes = map;
    }

    public String getDeviceId() {
        return this.attributes.get("deviceId");
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            Address address = (Address) obj;
            if (this.channel != address.channel) {
                return false;
            }
            Map<String, String> map = this.attributes;
            if (map != null) {
                return map.equals(address.attributes);
            }
            if (address.attributes == null) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        Channel channel = this.channel;
        int iHashCode = (channel != null ? channel.hashCode() : 0) * 31;
        Map<String, String> map = this.attributes;
        return iHashCode + (map != null ? map.hashCode() : 0);
    }
}
