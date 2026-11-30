package com.disney.wdpro.ticketcommerce.mvp.models;

import com.disney.wdpro.ticketsandpasses.service.model.lexvas.sales.products.ThemeParkInformation;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes28.dex */
public class ThemeParkData implements Serializable {
    private String facilityId;
    private Map<String, String> imageURLMap;
    private String name;
    private String sortOrder;
    private String startingFromPrice;

    public ThemeParkData(String str, String str2, String str3, Map<String, String> map, String str4) {
        this.name = str;
        this.facilityId = str2;
        this.startingFromPrice = str3;
        this.imageURLMap = map;
        this.sortOrder = str4;
    }

    public static ArrayList<ThemeParkData> buildThemeParkData(List<ThemeParkInformation> list) {
        ArrayList<ThemeParkData> arrayList = new ArrayList<>();
        if (!com.disney.wdpro.commons.utils.d.a(list)) {
            for (ThemeParkInformation themeParkInformation : list) {
                arrayList.add(new ThemeParkData(themeParkInformation.getName(), themeParkInformation.getFacilityId(), themeParkInformation.getStartingFromPrice(), themeParkInformation.getImageURLs(), themeParkInformation.sortOrder()));
            }
        }
        return arrayList;
    }

    public String getFacilityId() {
        return this.facilityId;
    }

    public Map<String, String> getImageURLMap() {
        return this.imageURLMap;
    }

    public String getName() {
        return this.name;
    }

    public String getSortOrder() {
        return this.sortOrder;
    }

    public String getStartingFromPrice() {
        return this.startingFromPrice;
    }
}
