package com.amazonaws.services.cognitoidentityprovider.model;

import java.io.Serializable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public class AdminGetDeviceResult implements Serializable {
    private DeviceType device;

    public DeviceType getDevice() {
        return this.device;
    }

    public void setDevice(DeviceType deviceType) {
        this.device = deviceType;
    }

    public AdminGetDeviceResult withDevice(DeviceType deviceType) {
        this.device = deviceType;
        return this;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("{");
        if (getDevice() != null) {
            sb.append("Device: " + getDevice());
        }
        sb.append("}");
        return sb.toString();
    }

    public int hashCode() {
        return 31 + (getDevice() == null ? 0 : getDevice().hashCode());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof AdminGetDeviceResult)) {
            return false;
        }
        AdminGetDeviceResult adminGetDeviceResult = (AdminGetDeviceResult) obj;
        if ((adminGetDeviceResult.getDevice() == null) ^ (getDevice() == null)) {
            return false;
        }
        return adminGetDeviceResult.getDevice() == null || adminGetDeviceResult.getDevice().equals(getDevice());
    }
}
