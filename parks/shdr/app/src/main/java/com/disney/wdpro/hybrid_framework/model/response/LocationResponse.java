package com.disney.wdpro.hybrid_framework.model.response;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class LocationResponse {
    private LocationBean location;
    private String message;
    private int resultCode;

    public static class LocationBean {
        private double direction;
        private double latitude;
        private double longitude;

        public double getDirection() {
            return this.direction;
        }

        public double getLatitude() {
            return this.latitude;
        }

        public double getLongitude() {
            return this.longitude;
        }
    }

    public LocationBean getLocation() {
        return this.location;
    }

    public String getMessage() {
        return this.message;
    }

    public int getResultCode() {
        return this.resultCode;
    }
}
