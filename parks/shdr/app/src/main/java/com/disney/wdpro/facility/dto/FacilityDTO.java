package com.disney.wdpro.facility.dto;

import com.disney.wdpro.facility.model.ExtraInsModel;
import com.disney.wdpro.facility.model.MapIcons;
import com.disney.wdpro.facility.model.RelatedProducts;
import com.disney.wdpro.facilityui.util.FacilityConstantsKt;
import com.google.common.base.Predicate;
import com.google.common.collect.Iterables;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import java.util.Collections;
import java.util.EnumSet;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class FacilityDTO {
    private List<AncestorDTO> ancestors;
    private List<BuildingsDTO> buildings;
    private String cacheId;
    private List<DescriptionDTO> descriptions;
    private List<FacetDTO> detailFacets;
    private boolean disneyOwned;
    private String displayIn;
    private String duration;
    private String endDate;
    private ExtraInsModel extraIns;
    private List<FacetDTO> facets;
    private boolean fastPass;
    private boolean fastPassPlus;
    private boolean hideOperationHours;
    private MapIcons icons;
    private String id;
    private List<FacetDTO> listFacets;
    private List<MediaDTO> medias;
    private boolean multiLocation;
    private String multiLocationLabel;
    private String name;
    private String phone;
    private List<PolicyDTO> policies;
    private List<PriceDTO> prices;
    private List<LocationDTO> relatedLocations;
    private List<RelatedMediasDTO> relatedMedias;
    private RelatedProducts relatedProducts;
    private String sponsorName;
    private String startDate;
    private String subType;
    private DataFacilityType type;
    private String webLink;

    public enum DataFacilityType {
        ENTERTAINMENT("Entertainment"),
        RESTAURANT("restaurant"),
        SHOP("MerchandiseFacility"),
        ATTRACTION(FacilityConstantsKt.ATTRACTION),
        EVENT("Event"),
        GUEST_SERVICE("guest-service"),
        TOUR("tour"),
        SPA("Spa"),
        RECREATION("Recreation"),
        RECREATION_ACTIVITY("recreation-activity"),
        RESORT_AREA("resort-area"),
        THEME_PARK("theme-park"),
        WATER_PARK("water-park"),
        ENTERTAINMENT_VENUE("Entertainment-Venue"),
        RESORT("resort"),
        LAND("land"),
        DESTINATION("destination"),
        FOOD("food");

        private static final Map<String, DataFacilityType> LOOKUP = Maps.newHashMap();
        private String type;

        static {
            for (DataFacilityType dataFacilityType : EnumSet.allOf(DataFacilityType.class)) {
                LOOKUP.put(dataFacilityType.getType(), dataFacilityType);
            }
        }

        DataFacilityType(String str) {
            this.type = str;
        }

        public static DataFacilityType get(String str) {
            return LOOKUP.get(str);
        }

        public String getType() {
            return this.type;
        }
    }

    public String getAncestor(DataFacilityType dataFacilityType) {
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

    public List<BuildingsDTO> getBuildings() {
        return this.buildings;
    }

    public String getCacheId() {
        return this.cacheId;
    }

    public String getDescription(DescriptionDTO.DescriptionType descriptionType) {
        List<DescriptionDTO> list = this.descriptions;
        if (list == null) {
            return null;
        }
        for (DescriptionDTO descriptionDTO : list) {
            if (descriptionType.getType().equals(descriptionDTO.getType())) {
                return descriptionDTO.getText();
            }
        }
        return null;
    }

    public List<DescriptionDTO> getDescriptions() {
        return this.descriptions;
    }

    public List<FacetDTO> getDetailFacets() {
        return this.detailFacets;
    }

    public String getDisplayIn() {
        String str = this.displayIn;
        return (str == null || str.length() <= 0 || !this.displayIn.contains("Hot")) ? "Finder" : "Hot";
    }

    public String getDuration() {
        return this.duration;
    }

    public String getEndDate() {
        return this.endDate;
    }

    public List<FacetDTO> getFacets() {
        return this.facets;
    }

    public String getFacilityCloseAction() {
        ExtraInsModel extraInsModel = this.extraIns;
        return (extraInsModel == null || extraInsModel.getFacilityCloseAction() == null || this.extraIns.getFacilityCloseAction().getFacilityRule() == null) ? "" : this.extraIns.getFacilityCloseAction().getFacilityRule();
    }

    public String getFeaturedDishesUrl() {
        ExtraInsModel extraInsModel = this.extraIns;
        return (extraInsModel == null || extraInsModel.getFeaturedDishesUrl() == null || this.extraIns.getFeaturedDishesUrl().getFacilityRule() == null) ? "" : this.extraIns.getFeaturedDishesUrl().getFacilityRule();
    }

    public MapIcons getIcons() {
        return this.icons;
    }

    public String getId() {
        return this.id;
    }

    public String getImageUrl(MediaDTO.MediaType mediaType) {
        List<MediaDTO> list = this.medias;
        if (list == null) {
            return null;
        }
        for (MediaDTO mediaDTO : list) {
            if (mediaType.getType().equals(mediaDTO.getType())) {
                return mediaDTO.getUrl();
            }
        }
        return null;
    }

    public List<FacetDTO> getListFacets() {
        return this.listFacets;
    }

    public List<LocationDTO> getLocationByType(final String str) {
        List<LocationDTO> list = this.relatedLocations;
        return (list == null || str == null) ? Collections.EMPTY_LIST : Lists.newArrayList(Iterables.filter(list, new Predicate<LocationDTO>() { // from class: com.disney.wdpro.facility.dto.FacilityDTO.1
            @Override // com.google.common.base.Predicate
            public boolean apply(LocationDTO locationDTO) {
                return str.equals(locationDTO.getType());
            }
        }));
    }

    public String getMapDisableIcon() {
        MapIcons mapIcons = this.icons;
        return mapIcons != null ? mapIcons.getMapDisableIcon() : "";
    }

    public String getMapIcon() {
        MapIcons mapIcons = this.icons;
        return mapIcons != null ? mapIcons.getMapIcon() : "";
    }

    public List<MediaDTO> getMedias() {
        return this.medias;
    }

    public String getMultiLocationLabel() {
        return this.multiLocationLabel;
    }

    public String getName() {
        return this.name;
    }

    public String getPhone() {
        return this.phone;
    }

    public List<PolicyDTO> getPolicies() {
        return this.policies;
    }

    public List<PriceDTO> getPrices() {
        return this.prices;
    }

    public LocationDTO.Coordinate getPrimaryLocation(LocationDTO.CoordinateKey coordinateKey) {
        List<LocationDTO> list = this.relatedLocations;
        if (list == null) {
            return null;
        }
        for (LocationDTO locationDTO : list) {
            if ("primaryLocation".equals(locationDTO.getType())) {
                return locationDTO.getCoordinateForKey(coordinateKey);
            }
        }
        return null;
    }

    public List<LocationDTO> getRelatedLocations() {
        return this.relatedLocations;
    }

    public List<RelatedMediasDTO> getRelatedMedias() {
        return this.relatedMedias;
    }

    public RelatedProducts getRelatedProducts() {
        return this.relatedProducts;
    }

    public List<ExtraInsModel.ReserveEntriesBean> getReserveEntries() {
        ExtraInsModel extraInsModel = this.extraIns;
        if (extraInsModel == null || extraInsModel.getReserveEntries() == null || this.extraIns.getReserveEntries() == null) {
            return null;
        }
        return this.extraIns.getReserveEntries();
    }

    public String getSponsorName() {
        return this.sponsorName;
    }

    public String getStartDate() {
        return this.startDate;
    }

    public String getSubType() {
        return this.subType;
    }

    public DataFacilityType getType() {
        return this.type;
    }

    public String getWebLink() {
        return this.webLink;
    }

    public boolean hasDisneyOwned() {
        return this.disneyOwned;
    }

    public boolean hasFastPass() {
        return this.fastPass;
    }

    public boolean hasFastPassPlus() {
        return this.fastPassPlus;
    }

    public boolean hasHideOperationHours() {
        return this.hideOperationHours;
    }

    public boolean hasMultiLocation() {
        return this.multiLocation;
    }
}
