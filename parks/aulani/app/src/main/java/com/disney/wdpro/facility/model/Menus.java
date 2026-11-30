package com.disney.wdpro.facility.model;

import com.google.common.base.Optional;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class Menus implements Serializable {
    private String facilityId;
    private String facilityName;
    private List<Menu> menus = new ArrayList();
    private Optional<String> ancestorLocationParkResort = Optional.absent();
    private Optional<String> ancestorLocationLandArea = Optional.absent();
    private Optional<Media> media = Optional.absent();

    public List<Menu> getMenus() {
        return this.menus;
    }

    public String getFacilityId() {
        return this.facilityId;
    }

    public String getFacilityName() {
        return this.facilityName;
    }

    public String getAncestorLocationParkResort() {
        return this.ancestorLocationParkResort.isPresent() ? (String) this.ancestorLocationParkResort.get() : "";
    }

    public String getAncestorLocationLandArea() {
        return this.ancestorLocationLandArea.isPresent() ? (String) this.ancestorLocationLandArea.get() : "";
    }

    public Media getMedia() {
        return (Media) this.media.get();
    }
}
