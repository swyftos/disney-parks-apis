package com.disney.wdpro.my_plans_ui.model;

import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.itinerary_cache.couchbase.CardConfig;
import com.disney.wdpro.my_plans_ui.util.RecyclerViewConstants;
import com.disney.wdpro.service.model.itinerary.ItineraryItem;
import com.disney.wdpro.service.model.itinerary.Link;
import com.google.common.base.o;
import java.io.Serializable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Date;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public class UIItineraryItem implements g, Serializable {
    private static final long serialVersionUID = 1;
    private String avatarURL;
    protected int cardType;
    private transient String diningAsset;
    private Date endDate;
    private Facility facility;
    private String facilityId;
    private int guestNumber;
    private String id;
    private ItineraryItem itineraryItem;
    private String land;
    private Map<String, Link> links;
    protected String name;
    private String park;
    private int partySize;
    private Date startDate;
    private String type;

    public static abstract class Builder<T extends Builder<T>> {
        private String avatarURL;
        private CardConfig cardConfig;
        private int cardType;
        private transient String diningAsset;
        private Date endDate;
        private Facility facility;
        private String facilityId;
        private int guestNumber;
        private String id;
        private ItineraryItem itineraryItem;
        private String land;
        private Map<String, Link> links;
        private String name;
        private String park;
        private int partySize;
        private Date startDate;
        private String type;

        public T avatarURL(String str) {
            this.avatarURL = str;
            return (T) self();
        }

        public UIItineraryItem build() {
            return new UIItineraryItem(this);
        }

        public T cardConfig(CardConfig cardConfig) {
            this.cardConfig = cardConfig;
            return (T) self();
        }

        public T cardType(int i) {
            this.cardType = i;
            return (T) self();
        }

        public T diningAsset(String str) {
            this.diningAsset = str;
            return (T) self();
        }

        public T endDate(Date date) {
            this.endDate = date;
            return (T) self();
        }

        public T facility(Facility facility) {
            this.facility = facility;
            return (T) self();
        }

        public T facilityId(String str) {
            this.facilityId = str;
            return (T) self();
        }

        public T guestNumber(int i) {
            this.guestNumber = i;
            return (T) self();
        }

        public T id(String str) {
            this.id = str;
            return (T) self();
        }

        public T itineraryItem(ItineraryItem itineraryItem) {
            this.itineraryItem = itineraryItem;
            return (T) self();
        }

        public T land(String str) {
            this.land = str;
            return (T) self();
        }

        public T links(Map<String, Link> map) {
            this.links = map;
            return (T) self();
        }

        public T name(String str) {
            this.name = str;
            return (T) self();
        }

        public T park(String str) {
            this.park = str;
            return (T) self();
        }

        public T partySize(int i) {
            this.partySize = i;
            return (T) self();
        }

        protected abstract T self();

        public T startDate(Date date) {
            this.startDate = date;
            return (T) self();
        }

        public T type(String str) {
            this.type = str;
            return (T) self();
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface CardType {
        public static final int DASHBOARD = 1;
        public static final int MY_PLANS = 0;
    }

    public enum ItineraryCardType {
        FASTPASS_DLR_STD,
        FASTPASS_DLR_NON_STD
    }

    public UIItineraryItem() {
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UIItineraryItem)) {
            return false;
        }
        UIItineraryItem uIItineraryItem = (UIItineraryItem) obj;
        return o.a(getClass(), uIItineraryItem.getClass()) && o.a(this.facilityId, uIItineraryItem.facilityId) && o.a(this.name, uIItineraryItem.name) && o.a(this.type, uIItineraryItem.type) && o.a(this.startDate, uIItineraryItem.startDate) && o.a(this.endDate, uIItineraryItem.endDate) && o.a(this.avatarURL, uIItineraryItem.avatarURL) && o.a(this.park, uIItineraryItem.park) && o.a(Integer.valueOf(this.guestNumber), Integer.valueOf(uIItineraryItem.guestNumber)) && o.a(this.land, uIItineraryItem.land);
    }

    public String getAvatarURL() {
        return this.avatarURL;
    }

    public int getCardType() {
        return this.cardType;
    }

    public int getCommitmentLevel() {
        return 20;
    }

    public String getDiningAsset() {
        return this.diningAsset;
    }

    public Date getEndDate() {
        return this.endDate;
    }

    public String getEntitlementId() {
        ItineraryItem itineraryItem = this.itineraryItem;
        if (itineraryItem == null || itineraryItem.getId() == null) {
            return null;
        }
        return getItineraryItem().getId().split(";")[0];
    }

    public Facility getFacility() {
        return this.facility;
    }

    public String getFacilityId() {
        return this.facilityId;
    }

    public String getFacilityName() {
        Facility facility = this.facility;
        if (facility == null) {
            return null;
        }
        return facility.getName();
    }

    public int getGuestNumber() {
        return this.guestNumber;
    }

    public String getHeroAnimationUrl() {
        Facility facility = this.facility;
        if (facility == null) {
            return null;
        }
        return facility.getDashboardHeroAnimationUrl();
    }

    public String getId() {
        return this.id;
    }

    public ItineraryItem getItineraryItem() {
        return this.itineraryItem;
    }

    public String getLand() {
        return this.land;
    }

    public Map<String, Link> getLinks() {
        return this.links;
    }

    public String getName() {
        return this.name;
    }

    public String getPark() {
        return this.park;
    }

    public int getPartySize() {
        return this.partySize;
    }

    public int getPriorityLevel() {
        return 20;
    }

    public String getSquareAnimationUrl() {
        Facility facility = this.facility;
        if (facility == null) {
            return null;
        }
        return facility.getDashboardSquareAnimationUrl();
    }

    public Date getStartDate() {
        return this.startDate;
    }

    public String getType() {
        return this.type;
    }

    public int getViewType() {
        return RecyclerViewConstants.ITINERARY_VIEW_TYPE;
    }

    public int hashCode() {
        return o.b(new Object[]{this.name, this.type, this.startDate, this.endDate, this.avatarURL, this.park, this.land, Integer.valueOf(this.guestNumber), this.facilityId});
    }

    public void setAvatarURL(String str) {
        this.avatarURL = str;
    }

    public void setCardType(int i) {
        this.cardType = i;
    }

    public void setDiningAsset(String str) {
        this.diningAsset = str;
    }

    public void setEndDate(Date date) {
        this.endDate = date;
    }

    public void setFacility(Facility facility) {
        this.facility = facility;
    }

    public void setFacilityId(String str) {
        this.facilityId = str;
    }

    public void setGuestNumber(int i) {
        this.guestNumber = i;
    }

    public void setId(String str) {
        this.id = str;
    }

    public void setItineraryItem(ItineraryItem itineraryItem) {
        this.itineraryItem = itineraryItem;
    }

    public void setLand(String str) {
        this.land = str;
    }

    public void setLinks(Map<String, Link> map) {
        this.links = map;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setPark(String str) {
        this.park = str;
    }

    public void setPartySize(int i) {
        this.partySize = i;
    }

    public void setStartDate(Date date) {
        this.startDate = date;
    }

    public void setType(String str) {
        this.type = str;
    }

    public UIItineraryItem(Builder builder) {
        this.type = builder.type;
        this.cardType = builder.cardType;
        this.id = builder.id;
        this.facilityId = builder.facilityId;
        this.avatarURL = builder.avatarURL;
        this.name = builder.name;
        this.park = builder.park;
        this.land = builder.land;
        this.startDate = builder.startDate;
        this.endDate = builder.endDate;
        this.guestNumber = builder.guestNumber;
        this.partySize = builder.partySize;
        this.links = builder.links;
        this.itineraryItem = builder.itineraryItem;
        this.facility = builder.facility;
        this.diningAsset = builder.diningAsset;
    }
}
