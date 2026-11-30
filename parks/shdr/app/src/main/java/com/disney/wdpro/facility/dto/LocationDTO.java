package com.disney.wdpro.facility.dto;

import com.google.common.collect.Maps;
import java.util.EnumSet;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class LocationDTO {
    private List<AncestorDTO> ancestors;
    private List<Coordinate> coordinates;
    private FinderPOIImage finderPoiHero;
    private FinderPOIImage finderPoiSquare;
    private String id;
    private String name;
    private String type;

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

        public static CoordinateKey get(String str) {
            return LOOKUP.get(str);
        }

        public String getName() {
            return this.name;
        }
    }

    public static class FinderPOIImage {
        private String type;
        private String url;

        public String getType() {
            return this.type;
        }

        public String getUrl() {
            return this.url;
        }

        public void setType(String str) {
            this.type = str;
        }

        public void setUrl(String str) {
            this.url = str;
        }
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

    public List<AncestorDTO> getAncestors() {
        return this.ancestors;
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

    public List<Coordinate> getCoordinates() {
        return this.coordinates;
    }

    public FinderPOIImage getFinderPoiHero() {
        return this.finderPoiHero;
    }

    public FinderPOIImage getFinderPoiSquare() {
        return this.finderPoiSquare;
    }

    public String getId() {
        return this.id;
    }

    public String getName() {
        return this.name;
    }

    public String getType() {
        return this.type;
    }

    public void setFinderPoiHero(FinderPOIImage finderPOIImage) {
        this.finderPoiHero = finderPOIImage;
    }

    public void setFinderPoiSquare(FinderPOIImage finderPOIImage) {
        this.finderPoiSquare = finderPOIImage;
    }
}
