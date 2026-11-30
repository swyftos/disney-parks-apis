package com.disney.wdpro.facility.dto;

import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class ViewAreaDTO {
    private List<ViewAreaLocationDTO> coordinates;
    private String id;
    private String name;
    private String type;

    public static final class ViewAreaLocationDTO {
        private double latitude;
        private double longitude;

        public double getLatitude() {
            return this.latitude;
        }

        public double getLongitude() {
            return this.longitude;
        }
    }

    public String getId() {
        return this.id;
    }

    public double getLatitude() {
        List<ViewAreaLocationDTO> list = this.coordinates;
        if (list == null || list.isEmpty()) {
            return 0.0d;
        }
        return this.coordinates.get(0).getLatitude();
    }

    public double getLongitude() {
        List<ViewAreaLocationDTO> list = this.coordinates;
        if (list == null || list.isEmpty()) {
            return 0.0d;
        }
        return this.coordinates.get(0).getLongitude();
    }

    public String getName() {
        return this.name;
    }

    public String getType() {
        return this.type;
    }
}
