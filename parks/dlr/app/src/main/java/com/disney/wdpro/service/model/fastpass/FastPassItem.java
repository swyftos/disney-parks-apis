package com.disney.wdpro.service.model.fastpass;

import com.disney.wdpro.service.dto.FriendDTO;
import com.disney.wdpro.service.dto.ItineraryDTO;
import com.disney.wdpro.service.dto.ProfileDTO;
import com.disney.wdpro.service.model.itinerary.Asset;
import com.disney.wdpro.service.model.itinerary.Guest;
import com.disney.wdpro.service.model.itinerary.ItineraryFacilityItem;
import com.disney.wdpro.service.model.itinerary.ItineraryItemStatus;
import com.disney.wdpro.service.model.line_entitlement.LineEntitlementKind;
import com.disney.wdpro.service.utils.ItineraryItemUtils;
import com.google.common.collect.e0;
import com.google.common.collect.n1;
import com.google.common.collect.v0;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public class FastPassItem extends ItineraryFacilityItem {
    private boolean allDay;
    private List<Asset> assets;
    private boolean cancellable;
    private String displayEndDate;
    private String displayEndTime;
    private String displayStartDate;
    private String displayStartTime;
    private boolean experienceEndsBeforeParkClose;
    private int guestsWithRedemptionsRemaining;
    private final LineEntitlementKind kind;
    private boolean modifiable;
    private boolean multiDay;
    private boolean multipleExperiences;
    private boolean multipleLocations;
    private boolean multipleParks;
    private String operationalDay;
    private boolean overrideTimes;
    private boolean recommendation;
    private String reservationType;
    private Date showEndDateTime;
    private Date showStartDateTime;
    private String showStartTime;
    private String slot;
    private ItineraryItemStatus status;
    private FastPassSubtype subType;

    public static class Builder extends ItineraryFacilityItem.Builder {
        private boolean allDay;
        private List<Asset> assets;
        private boolean cancellable;
        private String displayEndDate;
        private String displayEndTime;
        private String displayStartDate;
        private String displayStartTime;
        private boolean experienceEndsBeforeParkClose;
        private int guestsWithRedemptionsRemaining;
        private LineEntitlementKind kind;
        private boolean modifiable;
        private boolean multiDay;
        private boolean multipleExperiences;
        private boolean multipleLocations;
        private boolean multipleParks;
        private String operationalDay;
        private boolean overrideTimes;
        private boolean recommendation;
        private String reservationType;
        private Date showEndDateTime;
        private Date showStartDateTime;
        private String showStartTime;
        private String slot;
        private ItineraryItemStatus status;
        private FastPassSubtype subType;

        public Builder() {
        }

        public Builder allDay(boolean z) {
            this.allDay = z;
            return this;
        }

        public Builder assets(List<Asset> list) {
            this.assets = list;
            return this;
        }

        public Builder cancellable(boolean z) {
            this.cancellable = z;
            return this;
        }

        public Builder displayEndDate(String str) {
            this.displayEndDate = str;
            return this;
        }

        public Builder displayEndTime(String str) {
            this.displayEndTime = str;
            return this;
        }

        public Builder displayStartDate(String str) {
            this.displayStartDate = str;
            return this;
        }

        public Builder displayStartTime(String str) {
            this.displayStartTime = str;
            return this;
        }

        public Builder experienceEndsBeforeParkClose(boolean z) {
            this.experienceEndsBeforeParkClose = z;
            return this;
        }

        public Builder guestsWithRedemptionsRemaining(int i) {
            this.guestsWithRedemptionsRemaining = i;
            return this;
        }

        public Builder kind(LineEntitlementKind lineEntitlementKind) {
            this.kind = lineEntitlementKind;
            return this;
        }

        public Builder modifiable(boolean z) {
            this.modifiable = z;
            return this;
        }

        public Builder multiDay(boolean z) {
            this.multiDay = z;
            return this;
        }

        public Builder multipleExperiences(boolean z) {
            this.multipleExperiences = z;
            return this;
        }

        public Builder multipleLocations(boolean z) {
            this.multipleLocations = z;
            return this;
        }

        public Builder multipleParks(boolean z) {
            this.multipleParks = z;
            return this;
        }

        public Builder operationalDay(String str) {
            this.operationalDay = str;
            return this;
        }

        public Builder overrideTimes(boolean z) {
            this.overrideTimes = z;
            return this;
        }

        public Builder recommendation(boolean z) {
            this.recommendation = z;
            return this;
        }

        public Builder reservationType(String str) {
            this.reservationType = str;
            return this;
        }

        public Builder showEndDateTime(Date date) {
            this.showEndDateTime = date;
            return this;
        }

        public Builder showStartDateTime(Date date) {
            this.showStartDateTime = date;
            return this;
        }

        public Builder showStartTime(String str) {
            this.showStartTime = str;
            return this;
        }

        public Builder slot(String str) {
            this.slot = str;
            return this;
        }

        public Builder status(ItineraryItemStatus itineraryItemStatus) {
            this.status = itineraryItemStatus;
            return this;
        }

        public Builder subType(FastPassSubtype fastPassSubtype) {
            this.subType = fastPassSubtype;
            return this;
        }

        public Builder(String str, String str2, String str3, String str4, ItineraryItemStatus itineraryItemStatus, FastPassSubtype fastPassSubtype) {
            super(str, str2, str3, str4);
            this.status = itineraryItemStatus;
            this.subType = fastPassSubtype;
        }

        @Override // com.disney.wdpro.service.model.itinerary.ItineraryFacilityItem.Builder, com.disney.wdpro.service.model.itinerary.ItineraryItem.ItineraryBuilder
        public FastPassItem build() {
            return new FastPassItem(this);
        }

        public Builder(ItineraryDTO.ItemDTO itemDTO, Map<String, ItineraryDTO.AssetDTO> map, Map<String, ProfileDTO> map2, Map<String, FriendDTO> map3) {
            super(itemDTO, map, map2, map3);
            if (itemDTO.getStatus().d()) {
                this.status = ItineraryItemStatus.findStatus((String) itemDTO.getStatus().c());
            }
            if (itemDTO.getSubType().d()) {
                this.subType = FastPassSubtype.findSubtype((String) itemDTO.getSubType().c());
            }
            this.guestsWithRedemptionsRemaining = e0.p(this.guests).k(ItineraryItemUtils.guestsWithRedemptionsRemainingPredicate()).t().size();
            this.allDay = itemDTO.isAllDay();
            this.multiDay = itemDTO.hasMultiDay();
            this.multipleParks = itemDTO.hasMultipleParks();
            this.multipleExperiences = itemDTO.hasMultipleExperiences();
            v0 v0VarI = n1.i();
            if (itemDTO.getAssets().d() && !((List) itemDTO.getAssets().c()).isEmpty()) {
                List list = (List) itemDTO.getAssets().c();
                this.assets = e0.p(list).k(ItineraryItemUtils.notNullOrEmptyFacilitiesPredicate()).y(ItineraryItemUtils.getAssetTransformation()).t();
                v0VarI = e0.p(list).k(ItineraryItemUtils.notNullOrEmptyFacilitiesPredicate()).y(ItineraryItemUtils.getFacilitiesTransformation()).t();
            }
            if (!v0VarI.isEmpty()) {
                v0 v0VarT = e0.p(v0VarI).k(ItineraryItemUtils.notNullOrEmptyLocationsPredicate(map)).y(ItineraryItemUtils.getLocationsTransformation(map)).t();
                if (!v0VarT.isEmpty() && v0VarT.size() > 1) {
                    this.multipleLocations = !e0.p(v0VarT).a(ItineraryItemUtils.sameLocationPredicate((String) v0VarT.get(0)));
                }
            }
            if (itemDTO.getReservationType().d()) {
                this.reservationType = (String) itemDTO.getReservationType().c();
            }
            this.overrideTimes = itemDTO.hasOverrideTimes();
            if (itemDTO.getDisplayStartDate().d()) {
                this.displayStartDate = (String) itemDTO.getDisplayStartDate().c();
            }
            if (itemDTO.getDisplayStartTime().d()) {
                this.displayStartTime = (String) itemDTO.getDisplayStartTime().c();
            }
            if (itemDTO.getDisplayEndDate().d()) {
                this.displayEndDate = (String) itemDTO.getDisplayEndDate().c();
            }
            if (itemDTO.getDisplayEndTime().d()) {
                this.displayEndTime = (String) itemDTO.getDisplayEndTime().c();
            }
            if (itemDTO.getShowStartTime().d()) {
                this.showStartTime = (String) itemDTO.getShowStartTime().c();
            }
            if (itemDTO.getOperationalDay().d()) {
                this.operationalDay = (String) itemDTO.getOperationalDay().c();
            }
            if (itemDTO.getSlot().d()) {
                this.slot = (String) itemDTO.getSlot().c();
            }
            if (itemDTO.getExperienceEndsBeforeParkClose().d()) {
                this.experienceEndsBeforeParkClose = ((Boolean) itemDTO.getExperienceEndsBeforeParkClose().c()).booleanValue();
            }
            if (itemDTO.getShowStartDateTime().d()) {
                this.showStartDateTime = (Date) itemDTO.getShowStartDateTime().c();
            }
            if (itemDTO.getShowEndDateTime().d()) {
                this.showEndDateTime = (Date) itemDTO.getShowEndDateTime().c();
            }
            this.modifiable = itemDTO.isModifiable();
            this.cancellable = itemDTO.isCancellable();
            this.recommendation = itemDTO.isRecommendation();
            this.kind = itemDTO.getKind().d() ? LineEntitlementKind.findKind((String) itemDTO.getKind().c()) : LineEntitlementKind.UNKNOWN;
        }
    }

    protected FastPassItem(Builder builder) {
        super(builder);
        this.status = builder.status;
        this.subType = builder.subType;
        this.allDay = builder.allDay;
        this.multipleExperiences = builder.multipleExperiences;
        this.multipleLocations = builder.multipleLocations;
        this.multiDay = builder.multiDay;
        this.multipleParks = builder.multipleParks;
        this.guestsWithRedemptionsRemaining = builder.guestsWithRedemptionsRemaining;
        this.reservationType = builder.reservationType;
        this.overrideTimes = builder.overrideTimes;
        this.displayStartDate = builder.displayStartDate;
        this.displayStartTime = builder.displayStartTime;
        this.displayEndDate = builder.displayEndDate;
        this.displayEndTime = builder.displayEndTime;
        this.showStartTime = builder.showStartTime;
        this.operationalDay = builder.operationalDay;
        this.slot = builder.slot;
        this.modifiable = builder.modifiable;
        this.cancellable = builder.cancellable;
        this.recommendation = builder.recommendation;
        this.assets = builder.assets;
        this.kind = builder.kind;
        this.experienceEndsBeforeParkClose = builder.experienceEndsBeforeParkClose;
        this.showStartDateTime = builder.showStartDateTime;
        this.showEndDateTime = builder.showEndDateTime;
    }

    @Override // com.disney.wdpro.service.model.itinerary.ItineraryFacilityItem, com.disney.wdpro.service.model.itinerary.ItineraryItem
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && getClass() == obj.getClass() && super.equals(obj) && this.status == ((FastPassItem) obj).status;
    }

    public List<Asset> getAssets() {
        return this.assets;
    }

    public String getDisplayEndDate() {
        return this.displayEndDate;
    }

    public String getDisplayEndTime() {
        return this.displayEndTime;
    }

    public String getDisplayStartDate() {
        return this.displayStartDate;
    }

    public String getDisplayStartTime() {
        return this.displayStartTime;
    }

    public boolean getExperienceEndsBeforeParkClose() {
        return this.experienceEndsBeforeParkClose;
    }

    public int getGuestsWithRedemptionsRemaining() {
        return this.guestsWithRedemptionsRemaining;
    }

    public LineEntitlementKind getKind() {
        return this.kind;
    }

    public String getOperationalDay() {
        return this.operationalDay;
    }

    public String getReservationType() {
        return this.reservationType;
    }

    public Date getShowEndDateTime() {
        return this.showEndDateTime;
    }

    public Date getShowStartDateTime() {
        return this.showStartDateTime;
    }

    public String getShowStartTime() {
        return this.showStartTime;
    }

    public String getSlot() {
        return this.slot;
    }

    public ItineraryItemStatus getStatus() {
        ItineraryItemStatus itineraryItemStatus = this.status;
        return itineraryItemStatus != null ? itineraryItemStatus : ItineraryItemStatus.UNKNOWN;
    }

    public FastPassSubtype getSubType() {
        FastPassSubtype fastPassSubtype = this.subType;
        return fastPassSubtype != null ? fastPassSubtype : FastPassSubtype.UNKNOWN;
    }

    public boolean hasMultiDay() {
        return this.multiDay;
    }

    public boolean hasMultipleExperiences() {
        return this.multipleExperiences;
    }

    public boolean hasMultipleLocations() {
        return this.multipleLocations;
    }

    public boolean hasMultipleParks() {
        return this.multipleParks;
    }

    public boolean hasOverrideTimes() {
        return this.overrideTimes;
    }

    @Override // com.disney.wdpro.service.model.itinerary.ItineraryFacilityItem, com.disney.wdpro.service.model.itinerary.ItineraryItem
    public int hashCode() {
        int iHashCode = super.hashCode() * 31;
        ItineraryItemStatus itineraryItemStatus = this.status;
        return iHashCode + (itineraryItemStatus != null ? itineraryItemStatus.hashCode() : 0);
    }

    public boolean isAllDay() {
        return this.allDay;
    }

    public boolean isCancellable() {
        return this.cancellable;
    }

    public boolean isModifiable() {
        return this.modifiable;
    }

    public boolean isRecommendation() {
        return this.recommendation;
    }

    public boolean isRedeemable() {
        List<Guest> list = this.guests;
        if (list == null) {
            return false;
        }
        Iterator<Guest> it = list.iterator();
        while (it.hasNext()) {
            if (it.next().isRedeemable()) {
                return true;
            }
        }
        return false;
    }

    public void setShowEndDateTime(Date date) {
        this.showEndDateTime = date;
    }

    public void setShowStartDateTime(Date date) {
        this.showStartDateTime = date;
    }
}
