package com.disney.wdpro.facility.dto;

import com.google.common.collect.Maps;
import java.util.EnumSet;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class LocationDTO {
    private List<AncestorDTO> ancestors;
    private List<Coordinate> coordinates;
    private String id;
    private String name;
    private String type;

    public enum CoordinateKey {
        GUEST_ENTRANCE("Guest Entrance"),
        NORTH_EAST_BOUND("North East Bounds"),
        SOUTH_WEST_BOUND("South West Bounds");

        private static final Map<String, CoordinateKey> LOOKUP = Maps.newHashMap();
        private String name;

        static {
            for (CoordinateKey coordinateKey : EnumSet.allOf(CoordinateKey.class)) {
                LOOKUP.put(coordinateKey.getName(), coordinateKey);
            }
        }

        CoordinateKey(String str) {
            this.name = str;
        }

        public String getName() {
            return this.name;
        }

        public static CoordinateKey get(String str) {
            return LOOKUP.get(str);
        }
    }

    public String getName() {
        return this.name;
    }

    public String getId() {
        return this.id;
    }

    public String getType() {
        return this.type;
    }

    public List<Coordinate> getCoordinates() {
        return this.coordinates;
    }

    public List<AncestorDTO> getAncestors() {
        return this.ancestors;
    }

    public String getAncestor(FacilityDTO.DataFacilityType dataFacilityType) {
        List<AncestorDTO> list;
        if (dataFacilityType == null || (list = this.ancestors) == null) {
            return null;
        }
        for (AncestorDTO ancestorDTO : list) {
            if (dataFacilityType.equals(ancestorDTO.getType())) {
                return ancestorDTO.getId();
            }
        }
        return null;
    }

    public static class Coordinate {
        private double latitude;
        private double longitude;
        private String type;

        public double getLatitude() {
            return this.latitude;
        }

        public double getLongitude() {
            return this.longitude;
        }

        public String getType() {
            return this.type;
        }
    }

    public Coordinate getCoordinateForKey(CoordinateKey coordinateKey) {
        List<Coordinate> list = this.coordinates;
        if (list == null) {
            return null;
        }
        for (Coordinate coordinate : list) {
            if (coordinateKey.getName().equals(coordinate.type)) {
                return coordinate;
            }
        }
        return null;
    }
}
