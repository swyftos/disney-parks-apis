package com.disney.wdpro.opp.dine.review;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class PlaceOrderArguments {
    private final String deviceId;
    private final String deviceMake;
    private final String osVersion;

    public static class Builder {
        private String deviceId;
        private String deviceMake;
        private String osVersion;

        public PlaceOrderArguments build() {
            return new PlaceOrderArguments(this);
        }

        public Builder setDeviceId(String str) {
            this.deviceId = str;
            return this;
        }

        public Builder setDeviceMake(String str) {
            this.deviceMake = str;
            return this;
        }

        public Builder setOsVersion(String str) {
            this.osVersion = str;
            return this;
        }
    }

    public String getDeviceId() {
        return this.deviceId;
    }

    public String getDeviceMake() {
        return this.deviceMake;
    }

    public String getOsVersion() {
        return this.osVersion;
    }

    private PlaceOrderArguments(Builder builder) {
        this.deviceId = builder.deviceId;
        this.osVersion = builder.osVersion;
        this.deviceMake = builder.deviceMake;
    }
}
