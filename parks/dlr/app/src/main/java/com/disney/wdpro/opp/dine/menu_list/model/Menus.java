package com.disney.wdpro.opp.dine.menu_list.model;

import com.google.common.base.p;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public class Menus implements Serializable {
    private String facilityId;
    private String facilityName;
    private List<Menu> menus = new ArrayList();
    private p<String> ancestorLocationParkResort = p.a();
    private p<String> ancestorLocationLandArea = p.a();
    private p<Media> media = p.a();

    public String getAncestorLocationLandArea() {
        return this.ancestorLocationLandArea.d() ? (String) this.ancestorLocationLandArea.c() : "";
    }

    public String getAncestorLocationParkResort() {
        return this.ancestorLocationParkResort.d() ? (String) this.ancestorLocationParkResort.c() : "";
    }

    public String getFacilityId() {
        return this.facilityId;
    }

    public String getFacilityName() {
        return this.facilityName;
    }

    public Media getMedia() {
        return (Media) this.media.c();
    }

    public List<Menu> getMenus() {
        return this.menus;
    }
}
