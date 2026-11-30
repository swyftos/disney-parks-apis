package com.disney.wdpro.service.model.line_entitlement;

import com.disney.wdpro.service.business.ItineraryType;
import com.disney.wdpro.service.dto.FriendDTO;
import com.disney.wdpro.service.dto.ItineraryDTO;
import com.disney.wdpro.service.dto.ProfileDTO;
import com.disney.wdpro.service.model.itinerary.Asset;
import com.disney.wdpro.service.model.itinerary.Guest;
import com.disney.wdpro.service.model.itinerary.ItineraryFacilityItem;
import com.disney.wdpro.service.model.itinerary.ItineraryItemStatus;
import com.disney.wdpro.service.utils.ItineraryItemUtils;
import com.google.common.base.k;
import com.google.common.base.t;
import com.google.common.collect.e0;
import com.google.common.collect.n1;
import com.google.common.collect.v0;
import java.util.Date;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public class LineEntitlementItem extends ItineraryFacilityItem {
    private static final long serialVersionUID = 2959434527666468243L;
    protected boolean allDay;
    protected List<Asset> assets;
    protected boolean cancellable;
    protected String displayEndDate;
    protected String displayEndTime;
    protected String displayStartDate;
    protected String displayStartTime;
    protected boolean experienceEndsBeforeParkClose;
    protected int guestsWithRedemptionsRemaining;
    protected LineEntitlementKind kind;
    protected boolean modifiable;
    protected boolean multiDay;
    protected boolean multipleExperiences;
    protected boolean multipleLocations;
    protected boolean multipleParks;
    protected String operationalDay;
    protected boolean overrideTimes;
    protected boolean recommendation;
    protected String reservationType;
    private Date showEndDateTime;
    private Date showStartDateTime;
    protected String showStartTime;
    protected String slot;
    protected ItineraryItemStatus status;

    protected LineEntitlementItem(Builder builder) {
        super(builder);
        String str = this.type;
        ItineraryType itineraryType = ItineraryType.LINE_ENTITLEMENT_ITINERARY_TYPE;
        if (!str.equals(itineraryType.getItemType())) {
            this.type = itineraryType.getItemType();
        }
        this.kind = builder.kind;
        this.status = builder.status;
        this.allDay = builder.allDay;
        this.multipleExperiences = builder.multipleExperiences;
        this.multipleLocations = builder.multipleLocations;
        this.multiDay = builder.multiDay;
        this.multipleParks = builder.multipleParks;
        this.guestsWithRedemptionsRemaining = builder.guestsWithRedemptionsRemaining;
        this.reservationType = builder.reservationType;
        this.overrideTimes = builder.overrideTimes;
        this.assets = builder.assets;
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
        this.experienceEndsBeforeParkClose = builder.experienceEndsBeforeParkClose;
        this.showStartDateTime = builder.showStartDateTime;
        this.showEndDateTime = builder.showEndDateTime;
    }

    @Override // com.disney.wdpro.service.model.itinerary.ItineraryFacilityItem, com.disney.wdpro.service.model.itinerary.ItineraryItem
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && getClass() == obj.getClass() && super.equals(obj) && this.status == ((LineEntitlementItem) obj).status;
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
        return this.status;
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

    public void setShowEndDateTime(Date date) {
        this.showEndDateTime = date;
    }

    public void setShowStartDateTime(Date date) {
        this.showStartDateTime = date;
    }

    public static class Builder extends ItineraryFacilityItem.Builder {
        protected boolean allDay;
        protected List<Asset> assets;
        protected boolean cancellable;
        protected String displayEndDate;
        protected String displayEndTime;
        protected String displayStartDate;
        protected String displayStartTime;
        protected boolean experienceEndsBeforeParkClose;
        protected int guestsWithRedemptionsRemaining;
        protected LineEntitlementKind kind;
        protected boolean modifiable;
        protected boolean multiDay;
        protected boolean multipleExperiences;
        protected boolean multipleLocations;
        protected boolean multipleParks;
        protected String operationalDay;
        protected boolean overrideTimes;
        protected boolean recommendation;
        protected String reservationType;
        private Date showEndDateTime;
        private Date showStartDateTime;
        protected String showStartTime;
        protected String slot;
        protected ItineraryItemStatus status;

        public Builder(String str, String str2, String str3, String str4, LineEntitlementKind lineEntitlementKind, ItineraryItemStatus itineraryItemStatus) {
            super(str, str2, str3, str4);
            this.kind = lineEntitlementKind;
            this.status = itineraryItemStatus;
        }

        public static /* synthetic */ boolean a(Guest guest) {
            return guest.isParticipant() && guest.getRedemptionsRemaining() > 0;
        }

        public static /* synthetic */ boolean b(ItineraryDTO.ItemAssetDTO itemAssetDTO) {
            return (itemAssetDTO.getContent() == null || itemAssetDTO.getContent().isEmpty()) ? false : true;
        }

        public static /* synthetic */ boolean c(Map map, String str) {
            return (map.get(str) == null || !((ItineraryDTO.AssetDTO) map.get(str)).getLocation().d() || ((String) ((ItineraryDTO.AssetDTO) map.get(str)).getLocation().c()).isEmpty()) ? false : true;
        }

        public static /* synthetic */ String e(Map map, String str) {
            if (map.get(str) == null || !((ItineraryDTO.AssetDTO) map.get(str)).getLocation().d()) {
                return null;
            }
            return (String) ((ItineraryDTO.AssetDTO) map.get(str)).getLocation().c();
        }

        private static k<ItineraryDTO.ItemAssetDTO, String> getFacilitiesTransformation() {
            return new k() { // from class: com.disney.wdpro.service.model.line_entitlement.f
                public final Object apply(Object obj) {
                    return ((ItineraryDTO.ItemAssetDTO) obj).getContent();
                }
            };
        }

        private static t<Guest> getGuestsWithRedemptionsRemaining() {
            return new t() { // from class: com.disney.wdpro.service.model.line_entitlement.e
                public final boolean apply(Object obj) {
                    return LineEntitlementItem.Builder.a((Guest) obj);
                }
            };
        }

        private static k<String, String> getLocationsTransformation(final Map<String, ItineraryDTO.AssetDTO> map) {
            return new k() { // from class: com.disney.wdpro.service.model.line_entitlement.c
                public final Object apply(Object obj) {
                    return LineEntitlementItem.Builder.e(map, (String) obj);
                }
            };
        }

        private static t<ItineraryDTO.ItemAssetDTO> getNotNullOrEmptyFacilities() {
            return new t() { // from class: com.disney.wdpro.service.model.line_entitlement.b
                public final boolean apply(Object obj) {
                    return LineEntitlementItem.Builder.b((ItineraryDTO.ItemAssetDTO) obj);
                }
            };
        }

        private static t<String> getNotNullOrEmptyLocations(final Map<String, ItineraryDTO.AssetDTO> map) {
            return new t() { // from class: com.disney.wdpro.service.model.line_entitlement.a
                public final boolean apply(Object obj) {
                    return LineEntitlementItem.Builder.c(map, (String) obj);
                }
            };
        }

        private static t<String> getPredicateSameLocation(final String str) {
            return new t() { // from class: com.disney.wdpro.service.model.line_entitlement.d
                public final boolean apply(Object obj) {
                    return ((String) obj).equals(str);
                }
            };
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
            this.kind = this.kind;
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

        @Override // com.disney.wdpro.service.model.itinerary.ItineraryFacilityItem.Builder, com.disney.wdpro.service.model.itinerary.ItineraryItem.ItineraryBuilder
        public LineEntitlementItem build() {
            return new LineEntitlementItem(this);
        }

        public Builder(ItineraryDTO.ItemDTO itemDTO, Map<String, ItineraryDTO.AssetDTO> map, Map<String, ProfileDTO> map2, Map<String, FriendDTO> map3) {
            super(itemDTO, map, map2, map3);
            if (itemDTO.getKind().d()) {
                this.kind = LineEntitlementKind.findKind((String) itemDTO.getKind().c());
            }
            if (itemDTO.getStatus().d()) {
                this.status = ItineraryItemStatus.findStatus((String) itemDTO.getStatus().c());
            }
            this.guestsWithRedemptionsRemaining = e0.p(this.guests).k(getGuestsWithRedemptionsRemaining()).t().size();
            this.allDay = itemDTO.isAllDay();
            this.multiDay = itemDTO.hasMultiDay();
            this.multipleParks = itemDTO.hasMultipleParks();
            v0 v0VarI = n1.i();
            if (itemDTO.getAssets().d() && !((List) itemDTO.getAssets().c()).isEmpty()) {
                List list = (List) itemDTO.getAssets().c();
                this.assets = e0.p(list).k(ItineraryItemUtils.notNullOrEmptyFacilitiesPredicate()).y(ItineraryItemUtils.getAssetTransformation()).t();
                v0VarI = e0.p(list).k(getNotNullOrEmptyFacilities()).y(getFacilitiesTransformation()).t();
            }
            if (!v0VarI.isEmpty() && v0VarI.size() > 1) {
                this.multipleExperiences = !e0.p(v0VarI).a(getPredicateSameLocation((String) v0VarI.get(0)));
            }
            if (!v0VarI.isEmpty()) {
                v0 v0VarT = e0.p(v0VarI).k(getNotNullOrEmptyLocations(map)).y(getLocationsTransformation(map)).t();
                if (!v0VarT.isEmpty() && v0VarT.size() > 1) {
                    this.multipleLocations = !e0.p(v0VarT).a(getPredicateSameLocation((String) v0VarT.get(0)));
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
        }
    }
}
