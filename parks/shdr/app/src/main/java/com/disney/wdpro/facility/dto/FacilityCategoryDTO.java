package com.disney.wdpro.facility.dto;

import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class FacilityCategoryDTO {
    private String disabledImage;
    private List<String> displayIn;
    private boolean enable;
    private List<FacilitiesIdDTO> facilities;
    private String icon;
    private String image;
    private String key;
    private String mapSelectedImage;
    private String mapUnselectImage;
    private String name;
    private int order;

    public String getDisabledImage() {
        return this.disabledImage;
    }

    public List<String> getDisplayIn() {
        return this.displayIn;
    }

    public boolean getEnable() {
        return this.enable;
    }

    public List<FacilitiesIdDTO> getFacilitiesIds() {
        return this.facilities;
    }

    public String getIcon() {
        return this.icon;
    }

    public String getImage() {
        return this.image;
    }

    public String getKey() {
        return this.key;
    }

    public String getMapSelectedImage() {
        return this.mapSelectedImage;
    }

    public String getMapUnselectImage() {
        return this.mapUnselectImage;
    }

    public String getName() {
        return this.name;
    }

    public int getOrder() {
        return this.order;
    }

    public void setDisabledImage(String str) {
        this.disabledImage = str;
    }

    public void setEnable(boolean z) {
        this.enable = z;
    }

    public void setIcon(String str) {
        this.icon = str;
    }

    public void setImage(String str) {
        this.image = str;
    }

    public void setKey(String str) {
        this.key = str;
    }

    public void setMapSelectedImage(String str) {
        this.mapSelectedImage = str;
    }

    public void setMapUnselectImage(String str) {
        this.mapUnselectImage = str;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setOrder(int i) {
        this.order = i;
    }
}
