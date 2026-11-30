package com.disney.wdpro.facility.dto;

import com.disney.myaulanimobile_goo.OreFirebaseMessagingService;
import com.disney.wdpro.facility.model.Address;
import com.google.common.base.Predicate;
import com.google.common.collect.Iterables;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import java.util.Collections;
import java.util.EnumSet;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class FacilityDTO {
    private Address address;
    private List<AncestorDTO> ancestors;
    private List<BuildingsDTO> buildings;
    private String cacheId;
    private DeepLinksDTO deepLinks;
    private List<DescriptionDTO> descriptions;
    private boolean disneyOwned;
    private String duration;
    private String endDate;
    private List<FacetDTO> facets;
    private boolean fastPass;
    private boolean fastPassPlus;
    private String hybridDetailUrl;
    private String id;
    private List<MealPeriodDTO> mealPeriods;
    private List<MediaDTO> medias;
    private String name;
    private String phone;
    private List<PolicyDTO> policies;
    private List<PriceDTO> prices;
    private List<ProductDTO> products;
    private List<LocationDTO> relatedLocations;
    private String shortName;
    private String sponsorName;
    private String startDate;
    private String subType;
    private DataFacilityType type;
    private List<ViewAreaDTO> viewingAreas;
    private String webLink;

    public enum DataFacilityType {
        ENTERTAINMENT("Entertainment"),
        RESTAURANT("restaurant"),
        DINING_EVENT("Dining-Event"),
        SHOP("MerchandiseFacility"),
        ATTRACTION("Attraction"),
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
        DESTINATION(OreFirebaseMessagingService.DESTINATION),
        BUS_STOP("bus-stop");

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

        public String getType() {
            return this.type;
        }

        public static DataFacilityType get(String str) {
            return LOOKUP.get(str);
        }
    }

    public String getName() {
        return this.name;
    }

    public String getShortName() {
        return this.shortName;
    }

    public String getId() {
        return this.id;
    }

    public DataFacilityType getType() {
        return this.type;
    }

    public String getPhone() {
        return this.phone;
    }

    public String getWebLink() {
        return this.webLink;
    }

    public Address getAddress() {
        return this.address;
    }

    public boolean hasFastPass() {
        return this.fastPass;
    }

    public boolean hasFastPassPlus() {
        return this.fastPassPlus;
    }

    public boolean hasDisneyOwned() {
        return this.disneyOwned;
    }

    public String getSponsorName() {
        return this.sponsorName;
    }

    public String getCacheId() {
        return this.cacheId;
    }

    public List<MediaDTO> getMedias() {
        return this.medias;
    }

    public List<LocationDTO> getRelatedLocations() {
        return this.relatedLocations;
    }

    public List<FacetDTO> getFacets() {
        return this.facets;
    }

    public List<DescriptionDTO> getDescriptions() {
        return this.descriptions;
    }

    public List<AncestorDTO> getAncestors() {
        return this.ancestors;
    }

    public List<MealPeriodDTO> getMealPeriods() {
        return this.mealPeriods;
    }

    public List<ProductDTO> getProducts() {
        return this.products;
    }

    public List<PriceDTO> getPrices() {
        return this.prices;
    }

    public String getSubType() {
        return this.subType;
    }

    public List<ViewAreaDTO> getViewingAreas() {
        return this.viewingAreas;
    }

    public List<PolicyDTO> getPolicies() {
        return this.policies;
    }

    public String getDuration() {
        return this.duration;
    }

    public String getStartDate() {
        return this.startDate;
    }

    public String getEndDate() {
        return this.endDate;
    }

    public List<BuildingsDTO> getBuildings() {
        return this.buildings;
    }

    public DeepLinksDTO getDeepLinks() {
        return this.deepLinks;
    }

    public String getHybridDetailUrl() {
        String str = this.hybridDetailUrl;
        if (str == null || str.isEmpty()) {
            return null;
        }
        return this.hybridDetailUrl;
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

    public List<LocationDTO> getLocationByType(final String str) {
        List<LocationDTO> list = this.relatedLocations;
        if (list != null && str != null) {
            return Lists.newArrayList(Iterables.filter(list, new Predicate<LocationDTO>() { // from class: com.disney.wdpro.facility.dto.FacilityDTO.1
                public boolean apply(LocationDTO locationDTO) {
                    return str.equals(locationDTO.getType());
                }
            }));
        }
        return Collections.emptyList();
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
}
