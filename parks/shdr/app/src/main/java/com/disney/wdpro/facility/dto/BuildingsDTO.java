package com.disney.wdpro.facility.dto;

import com.disney.wdpro.tangram.util.TangramUtils;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class BuildingsDTO {
    private List<LocationDTO.Coordinate> coordinates;
    private String id;
    private String name;

    public List<LocationDTO.Coordinate> getCoordinates() {
        return this.coordinates;
    }

    public String getId() {
        return this.id;
    }

    public double getLatitude() {
        List<LocationDTO.Coordinate> list = this.coordinates;
        return (list == null || list.isEmpty()) ? TangramUtils.DEFAULT_ZERO_MARGIN : this.coordinates.get(0).getLatitude();
    }

    public double getLongitude() {
        List<LocationDTO.Coordinate> list = this.coordinates;
        return (list == null || list.isEmpty()) ? TangramUtils.DEFAULT_ZERO_MARGIN : this.coordinates.get(0).getLongitude();
    }

    public String getName() {
        return this.name;
    }
}
