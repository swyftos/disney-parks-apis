package com.disney.wdpro.itinerary_cache.model.entity;

import com.disney.wdpro.itinerary_cache.security.SecurityIntegerWrapper;
import com.disney.wdpro.itinerary_cache.security.SecurityStringWrapper;
import com.disney.wdpro.service.model.fastpass.FastPassSubtype;
import com.disney.wdpro.service.model.itinerary.Asset;
import com.disney.wdpro.service.model.itinerary.ItineraryItemStatus;
import com.disney.wdpro.service.model.line_entitlement.LineEntitlementKind;
import java.util.Date;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public class FastPassItemEntity {
    private boolean allDay;
    private List<Asset> assets;
    private boolean cancellable;
    private String displayEndDate;
    private String displayEndTime;
    private String displayStartDate;
    private String displayStartTime;
    private boolean experienceEndsBeforeParkClose;
    private SecurityIntegerWrapper guestsWithRedemptionsRemaining;
    private final SecurityStringWrapper itineraryId;
    private LineEntitlementKind kind;
    private boolean modifiable;
    private boolean multiDay;
    private boolean multipleExperiences;
    private boolean multipleLocations;
    private boolean multipleParks;
    private String operationalDay;
    private boolean overrideTimes;
    private String productName;
    private boolean recommendation;
    private String reservationType;
    private Date showEndDateTime;
    private Date showStartDateTime;
    private String showStartTime;
    private String slot;
    private ItineraryItemStatus status;
    private FastPassSubtype subType;

    public FastPassItemEntity(SecurityStringWrapper securityStringWrapper) {
        this.itineraryId = securityStringWrapper;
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

    public SecurityIntegerWrapper getGuestsWithRedemptionsRemaining() {
        return this.guestsWithRedemptionsRemaining;
    }

    public SecurityStringWrapper getItineraryId() {
        return this.itineraryId;
    }

    public LineEntitlementKind getKind() {
        return this.kind;
    }

    public String getOperationalDay() {
        return this.operationalDay;
    }

    public String getProductName() {
        return this.productName;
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

    public FastPassSubtype getSubType() {
        return this.subType;
    }

    public boolean hasMultipleParks() {
        return this.multipleParks;
    }

    public boolean hasOverrideTimes() {
        return this.overrideTimes;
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

    public boolean isMultiDay() {
        return this.multiDay;
    }

    public boolean isMultipleExperiences() {
        return this.multipleExperiences;
    }

    public boolean isMultipleLocations() {
        return this.multipleLocations;
    }

    public boolean isRecommendation() {
        return this.recommendation;
    }

    public void setAllDay(boolean z) {
        this.allDay = z;
    }

    public void setAssets(List<Asset> list) {
        this.assets = list;
    }

    public void setCancellable(boolean z) {
        this.cancellable = z;
    }

    public void setDisplayEndDate(String str) {
        this.displayEndDate = str;
    }

    public void setDisplayEndTime(String str) {
        this.displayEndTime = str;
    }

    public void setDisplayStartDate(String str) {
        this.displayStartDate = str;
    }

    public void setDisplayStartTime(String str) {
        this.displayStartTime = str;
    }

    public void setExperienceEndsBeforeParkClose(boolean z) {
        this.experienceEndsBeforeParkClose = z;
    }

    public void setGuestsWithRedemptionsRemaining(SecurityIntegerWrapper securityIntegerWrapper) {
        this.guestsWithRedemptionsRemaining = securityIntegerWrapper;
    }

    public void setKind(LineEntitlementKind lineEntitlementKind) {
        this.kind = lineEntitlementKind;
    }

    public void setModifiable(boolean z) {
        this.modifiable = z;
    }

    public void setMultiDay(boolean z) {
        this.multiDay = z;
    }

    public void setMultipleExperiences(boolean z) {
        this.multipleExperiences = z;
    }

    public void setMultipleLocations(boolean z) {
        this.multipleLocations = z;
    }

    public void setMultipleParks(boolean z) {
        this.multipleParks = z;
    }

    public void setOperationalDay(String str) {
        this.operationalDay = str;
    }

    public void setOverrideTimes(boolean z) {
        this.overrideTimes = z;
    }

    public void setProductName(String str) {
        this.productName = str;
    }

    public void setRecommendation(boolean z) {
        this.recommendation = z;
    }

    public void setReservationType(String str) {
        this.reservationType = str;
    }

    public void setShowEndDateTime(Date date) {
        this.showEndDateTime = date;
    }

    public void setShowStartDateTime(Date date) {
        this.showStartDateTime = date;
    }

    public void setShowStartTime(String str) {
        this.showStartTime = str;
    }

    public void setSlot(String str) {
        this.slot = str;
    }

    public void setStatus(ItineraryItemStatus itineraryItemStatus) {
        this.status = itineraryItemStatus;
    }

    public void setSubType(FastPassSubtype fastPassSubtype) {
        this.subType = fastPassSubtype;
    }
}
