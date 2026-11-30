package com.disney.wdpro.ma.detail.ui.detail.nonstandard;

import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.FacilityFacet;
import com.disney.wdpro.facility.model.Schedule;
import com.disney.wdpro.ma.detail.cms.dynamicdata.MADetailCMSLabelInfo;
import com.disney.wdpro.ma.detail.domain.common.MAEntitlementTemporalState;
import com.disney.wdpro.ma.detail.domain.repositories.details.domain.EntitlementGuestDetails;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ya0.o0;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/MANonStandardDetailVariants;", "", "<init>", "()V", "DisabilityAccessService", "FDSVariant", "NonStandardInventoryVariant", "DefaultVariant", "Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/MANonStandardDetailVariants$DefaultVariant;", "Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/MANonStandardDetailVariants$DisabilityAccessService;", "Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/MANonStandardDetailVariants$FDSVariant;", "Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/MANonStandardDetailVariants$NonStandardInventoryVariant;", "ma-detail-ui_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
public abstract class MANonStandardDetailVariants {
    public /* synthetic */ MANonStandardDetailVariants(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private MANonStandardDetailVariants() {
    }

    @Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b*\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u009f\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0018\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\n\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016\u0012\u000e\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\n\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b\u001b\u0010\u001cJ\t\u00104\u001a\u00020\u0003HÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001b\u00107\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\bHÆ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000f\u0010:\u001a\b\u0012\u0004\u0012\u00020\u00100\nHÆ\u0003J\t\u0010;\u001a\u00020\u0012HÆ\u0003J\t\u0010<\u001a\u00020\u0012HÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\tHÆ\u0003J\u0010\u0010>\u001a\u0004\u0018\u00010\u0016HÆ\u0003¢\u0006\u0002\u0010/J\u0011\u0010?\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\nHÆ\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\u001aHÆ\u0003J¾\u0001\u0010A\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u001a\b\u0002\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\n2\b\b\u0002\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u00122\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0010\b\u0002\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\n2\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÆ\u0001¢\u0006\u0002\u0010BJ\u0013\u0010C\u001a\u00020\u00122\b\u0010D\u001a\u0004\u0018\u00010EHÖ\u0003J\t\u0010F\u001a\u00020\u0016HÖ\u0001J\t\u0010G\u001a\u00020\tHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b!\u0010 R#\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\b¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b&\u0010%R\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\n¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0011\u0010\u0013\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b+\u0010*R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0015\u0010\u0015\u001a\u0004\u0018\u00010\u0016¢\u0006\n\n\u0002\u00100\u001a\u0004\b.\u0010/R\u0019\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b1\u0010(R\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u001a¢\u0006\b\n\u0000\u001a\u0004\b2\u00103¨\u0006H"}, d2 = {"Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/MANonStandardDetailVariants$DefaultVariant;", "Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/MANonStandardDetailVariants;", "type", "Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/MANonStandardDetailVariants$NonStandardInventoryVariant$NonStandardType;", "experienceFacility", "Lcom/disney/wdpro/facility/model/Facility;", "parkFacility", "facilityFacets", "", "", "", "Lcom/disney/wdpro/facility/model/FacilityFacet;", "showStartTime", "Ljava/time/LocalDateTime;", "showEndTime", "guests", "Lcom/disney/wdpro/ma/detail/domain/repositories/details/domain/EntitlementGuestDetails;", "hasMultipleExperiences", "", "hasMultipleParks", "originalExperienceName", "usesAllowed", "", "facilitySchedule", "Lcom/disney/wdpro/facility/model/Schedule;", "dlrDestinationDetailsModel", "Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/DLRDestinationDetailsUIModel;", "<init>", "(Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/MANonStandardDetailVariants$NonStandardInventoryVariant$NonStandardType;Lcom/disney/wdpro/facility/model/Facility;Lcom/disney/wdpro/facility/model/Facility;Ljava/util/Map;Ljava/time/LocalDateTime;Ljava/time/LocalDateTime;Ljava/util/List;ZZLjava/lang/String;Ljava/lang/Integer;Ljava/util/List;Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/DLRDestinationDetailsUIModel;)V", "getType", "()Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/MANonStandardDetailVariants$NonStandardInventoryVariant$NonStandardType;", "getExperienceFacility", "()Lcom/disney/wdpro/facility/model/Facility;", "getParkFacility", "getFacilityFacets", "()Ljava/util/Map;", "getShowStartTime", "()Ljava/time/LocalDateTime;", "getShowEndTime", "getGuests", "()Ljava/util/List;", "getHasMultipleExperiences", "()Z", "getHasMultipleParks", "getOriginalExperienceName", "()Ljava/lang/String;", "getUsesAllowed", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getFacilitySchedule", "getDlrDestinationDetailsModel", "()Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/DLRDestinationDetailsUIModel;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "(Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/MANonStandardDetailVariants$NonStandardInventoryVariant$NonStandardType;Lcom/disney/wdpro/facility/model/Facility;Lcom/disney/wdpro/facility/model/Facility;Ljava/util/Map;Ljava/time/LocalDateTime;Ljava/time/LocalDateTime;Ljava/util/List;ZZLjava/lang/String;Ljava/lang/Integer;Ljava/util/List;Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/DLRDestinationDetailsUIModel;)Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/MANonStandardDetailVariants$DefaultVariant;", "equals", MADetailCMSLabelInfo.OTHER, "", "hashCode", "toString", "ma-detail-ui_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
    public static final /* data */ class DefaultVariant extends MANonStandardDetailVariants {

        @Nullable
        private final DLRDestinationDetailsUIModel dlrDestinationDetailsModel;

        @Nullable
        private final Facility experienceFacility;

        @NotNull
        private final Map<String, List<FacilityFacet>> facilityFacets;

        @Nullable
        private final List<Schedule> facilitySchedule;

        @NotNull
        private final List<EntitlementGuestDetails> guests;
        private final boolean hasMultipleExperiences;
        private final boolean hasMultipleParks;

        @Nullable
        private final String originalExperienceName;

        @Nullable
        private final Facility parkFacility;

        @Nullable
        private final LocalDateTime showEndTime;

        @Nullable
        private final LocalDateTime showStartTime;

        @NotNull
        private final NonStandardInventoryVariant.NonStandardType type;

        @Nullable
        private final Integer usesAllowed;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public DefaultVariant(@NotNull NonStandardInventoryVariant.NonStandardType nonStandardType, @Nullable Facility facility, @Nullable Facility facility2, @NotNull Map<String, ? extends List<FacilityFacet>> map, @Nullable LocalDateTime localDateTime, @Nullable LocalDateTime localDateTime2, @NotNull List<EntitlementGuestDetails> list, boolean z, boolean z2, @Nullable String str, @Nullable Integer num, @Nullable List<Schedule> list2, @Nullable DLRDestinationDetailsUIModel dLRDestinationDetailsUIModel) {
            super(null);
            Intrinsics.checkNotNullParameter(nonStandardType, "type");
            Intrinsics.checkNotNullParameter(map, "facilityFacets");
            Intrinsics.checkNotNullParameter(list, "guests");
            this.type = nonStandardType;
            this.experienceFacility = facility;
            this.parkFacility = facility2;
            this.facilityFacets = map;
            this.showStartTime = localDateTime;
            this.showEndTime = localDateTime2;
            this.guests = list;
            this.hasMultipleExperiences = z;
            this.hasMultipleParks = z2;
            this.originalExperienceName = str;
            this.usesAllowed = num;
            this.facilitySchedule = list2;
            this.dlrDestinationDetailsModel = dLRDestinationDetailsUIModel;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ DefaultVariant copy$default(DefaultVariant defaultVariant, NonStandardInventoryVariant.NonStandardType nonStandardType, Facility facility, Facility facility2, Map map, LocalDateTime localDateTime, LocalDateTime localDateTime2, List list, boolean z, boolean z2, String str, Integer num, List list2, DLRDestinationDetailsUIModel dLRDestinationDetailsUIModel, int i, Object obj) {
            if ((i & 1) != 0) {
                nonStandardType = defaultVariant.type;
            }
            return defaultVariant.copy(nonStandardType, (i & 2) != 0 ? defaultVariant.experienceFacility : facility, (i & 4) != 0 ? defaultVariant.parkFacility : facility2, (i & 8) != 0 ? defaultVariant.facilityFacets : map, (i & 16) != 0 ? defaultVariant.showStartTime : localDateTime, (i & 32) != 0 ? defaultVariant.showEndTime : localDateTime2, (i & 64) != 0 ? defaultVariant.guests : list, (i & 128) != 0 ? defaultVariant.hasMultipleExperiences : z, (i & 256) != 0 ? defaultVariant.hasMultipleParks : z2, (i & 512) != 0 ? defaultVariant.originalExperienceName : str, (i & 1024) != 0 ? defaultVariant.usesAllowed : num, (i & 2048) != 0 ? defaultVariant.facilitySchedule : list2, (i & 4096) != 0 ? defaultVariant.dlrDestinationDetailsModel : dLRDestinationDetailsUIModel);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final NonStandardInventoryVariant.NonStandardType getType() {
            return this.type;
        }

        @Nullable
        /* JADX INFO: renamed from: component10, reason: from getter */
        public final String getOriginalExperienceName() {
            return this.originalExperienceName;
        }

        @Nullable
        /* JADX INFO: renamed from: component11, reason: from getter */
        public final Integer getUsesAllowed() {
            return this.usesAllowed;
        }

        @Nullable
        public final List<Schedule> component12() {
            return this.facilitySchedule;
        }

        @Nullable
        /* JADX INFO: renamed from: component13, reason: from getter */
        public final DLRDestinationDetailsUIModel getDlrDestinationDetailsModel() {
            return this.dlrDestinationDetailsModel;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Facility getExperienceFacility() {
            return this.experienceFacility;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Facility getParkFacility() {
            return this.parkFacility;
        }

        @NotNull
        public final Map<String, List<FacilityFacet>> component4() {
            return this.facilityFacets;
        }

        @Nullable
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final LocalDateTime getShowStartTime() {
            return this.showStartTime;
        }

        @Nullable
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final LocalDateTime getShowEndTime() {
            return this.showEndTime;
        }

        @NotNull
        public final List<EntitlementGuestDetails> component7() {
            return this.guests;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final boolean getHasMultipleExperiences() {
            return this.hasMultipleExperiences;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final boolean getHasMultipleParks() {
            return this.hasMultipleParks;
        }

        @NotNull
        public final DefaultVariant copy(@NotNull NonStandardInventoryVariant.NonStandardType type, @Nullable Facility experienceFacility, @Nullable Facility parkFacility, @NotNull Map<String, ? extends List<FacilityFacet>> facilityFacets, @Nullable LocalDateTime showStartTime, @Nullable LocalDateTime showEndTime, @NotNull List<EntitlementGuestDetails> guests, boolean hasMultipleExperiences, boolean hasMultipleParks, @Nullable String originalExperienceName, @Nullable Integer usesAllowed, @Nullable List<Schedule> facilitySchedule, @Nullable DLRDestinationDetailsUIModel dlrDestinationDetailsModel) {
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(facilityFacets, "facilityFacets");
            Intrinsics.checkNotNullParameter(guests, "guests");
            return new DefaultVariant(type, experienceFacility, parkFacility, facilityFacets, showStartTime, showEndTime, guests, hasMultipleExperiences, hasMultipleParks, originalExperienceName, usesAllowed, facilitySchedule, dlrDestinationDetailsModel);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DefaultVariant)) {
                return false;
            }
            DefaultVariant defaultVariant = (DefaultVariant) other;
            return this.type == defaultVariant.type && Intrinsics.areEqual(this.experienceFacility, defaultVariant.experienceFacility) && Intrinsics.areEqual(this.parkFacility, defaultVariant.parkFacility) && Intrinsics.areEqual(this.facilityFacets, defaultVariant.facilityFacets) && Intrinsics.areEqual(this.showStartTime, defaultVariant.showStartTime) && Intrinsics.areEqual(this.showEndTime, defaultVariant.showEndTime) && Intrinsics.areEqual(this.guests, defaultVariant.guests) && this.hasMultipleExperiences == defaultVariant.hasMultipleExperiences && this.hasMultipleParks == defaultVariant.hasMultipleParks && Intrinsics.areEqual(this.originalExperienceName, defaultVariant.originalExperienceName) && Intrinsics.areEqual(this.usesAllowed, defaultVariant.usesAllowed) && Intrinsics.areEqual(this.facilitySchedule, defaultVariant.facilitySchedule) && Intrinsics.areEqual(this.dlrDestinationDetailsModel, defaultVariant.dlrDestinationDetailsModel);
        }

        @Nullable
        public final DLRDestinationDetailsUIModel getDlrDestinationDetailsModel() {
            return this.dlrDestinationDetailsModel;
        }

        @Nullable
        public final Facility getExperienceFacility() {
            return this.experienceFacility;
        }

        @NotNull
        public final Map<String, List<FacilityFacet>> getFacilityFacets() {
            return this.facilityFacets;
        }

        @Nullable
        public final List<Schedule> getFacilitySchedule() {
            return this.facilitySchedule;
        }

        @NotNull
        public final List<EntitlementGuestDetails> getGuests() {
            return this.guests;
        }

        public final boolean getHasMultipleExperiences() {
            return this.hasMultipleExperiences;
        }

        public final boolean getHasMultipleParks() {
            return this.hasMultipleParks;
        }

        @Nullable
        public final String getOriginalExperienceName() {
            return this.originalExperienceName;
        }

        @Nullable
        public final Facility getParkFacility() {
            return this.parkFacility;
        }

        @Nullable
        public final LocalDateTime getShowEndTime() {
            return this.showEndTime;
        }

        @Nullable
        public final LocalDateTime getShowStartTime() {
            return this.showStartTime;
        }

        @NotNull
        public final NonStandardInventoryVariant.NonStandardType getType() {
            return this.type;
        }

        @Nullable
        public final Integer getUsesAllowed() {
            return this.usesAllowed;
        }

        public int hashCode() {
            int iHashCode = this.type.hashCode() * 31;
            Facility facility = this.experienceFacility;
            int iHashCode2 = (iHashCode + (facility == null ? 0 : facility.hashCode())) * 31;
            Facility facility2 = this.parkFacility;
            int iHashCode3 = (((iHashCode2 + (facility2 == null ? 0 : facility2.hashCode())) * 31) + this.facilityFacets.hashCode()) * 31;
            LocalDateTime localDateTime = this.showStartTime;
            int iHashCode4 = (iHashCode3 + (localDateTime == null ? 0 : localDateTime.hashCode())) * 31;
            LocalDateTime localDateTime2 = this.showEndTime;
            int iHashCode5 = (((((((iHashCode4 + (localDateTime2 == null ? 0 : localDateTime2.hashCode())) * 31) + this.guests.hashCode()) * 31) + Boolean.hashCode(this.hasMultipleExperiences)) * 31) + Boolean.hashCode(this.hasMultipleParks)) * 31;
            String str = this.originalExperienceName;
            int iHashCode6 = (iHashCode5 + (str == null ? 0 : str.hashCode())) * 31;
            Integer num = this.usesAllowed;
            int iHashCode7 = (iHashCode6 + (num == null ? 0 : num.hashCode())) * 31;
            List<Schedule> list = this.facilitySchedule;
            int iHashCode8 = (iHashCode7 + (list == null ? 0 : list.hashCode())) * 31;
            DLRDestinationDetailsUIModel dLRDestinationDetailsUIModel = this.dlrDestinationDetailsModel;
            return iHashCode8 + (dLRDestinationDetailsUIModel != null ? dLRDestinationDetailsUIModel.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "DefaultVariant(type=" + this.type + ", experienceFacility=" + this.experienceFacility + ", parkFacility=" + this.parkFacility + ", facilityFacets=" + this.facilityFacets + ", showStartTime=" + this.showStartTime + ", showEndTime=" + this.showEndTime + ", guests=" + this.guests + ", hasMultipleExperiences=" + this.hasMultipleExperiences + ", hasMultipleParks=" + this.hasMultipleParks + ", originalExperienceName=" + this.originalExperienceName + ", usesAllowed=" + this.usesAllowed + ", facilitySchedule=" + this.facilitySchedule + ", dlrDestinationDetailsModel=" + this.dlrDestinationDetailsModel + ")";
        }

        public /* synthetic */ DefaultVariant(NonStandardInventoryVariant.NonStandardType nonStandardType, Facility facility, Facility facility2, Map map, LocalDateTime localDateTime, LocalDateTime localDateTime2, List list, boolean z, boolean z2, String str, Integer num, List list2, DLRDestinationDetailsUIModel dLRDestinationDetailsUIModel, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(nonStandardType, facility, facility2, map, localDateTime, localDateTime2, list, z, z2, str, num, list2, (i & 4096) != 0 ? null : dLRDestinationDetailsUIModel);
        }
    }

    @Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b)\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B¡\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0018\u0010\u0005\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\r\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\b\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016\u0012\u000e\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\b\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b\u001b\u0010\u001cJ\u000b\u00103\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u001b\u00105\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u0006HÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000f\u0010:\u001a\b\u0012\u0004\u0012\u00020\u00110\bHÆ\u0003J\t\u0010;\u001a\u00020\u0013HÆ\u0003J\t\u0010<\u001a\u00020\u0013HÆ\u0003J\u0010\u0010=\u001a\u0004\u0018\u00010\u0016HÆ\u0003¢\u0006\u0002\u0010.J\u0011\u0010>\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\bHÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\u001aHÆ\u0003JÀ\u0001\u0010@\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u001a\b\u0002\u0010\u0005\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\r2\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\b2\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00132\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0010\b\u0002\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\b2\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÆ\u0001¢\u0006\u0002\u0010AJ\u0013\u0010B\u001a\u00020\u00132\b\u0010C\u001a\u0004\u0018\u00010DHÖ\u0003J\t\u0010E\u001a\u00020\u0016HÖ\u0001J\t\u0010F\u001a\u00020\u0007HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001eR#\u0010\u0005\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u0006¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b&\u0010%R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b'\u0010%R\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\b¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0011\u0010\u0012\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0011\u0010\u0014\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b,\u0010+R\u0015\u0010\u0015\u001a\u0004\u0018\u00010\u0016¢\u0006\n\n\u0002\u0010/\u001a\u0004\b-\u0010.R\u0019\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b0\u0010)R\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u001a¢\u0006\b\n\u0000\u001a\u0004\b1\u00102¨\u0006G"}, d2 = {"Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/MANonStandardDetailVariants$FDSVariant;", "Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/MANonStandardDetailVariants;", "experienceFacility", "Lcom/disney/wdpro/facility/model/Facility;", "parkFacility", "facilityFacets", "", "", "", "Lcom/disney/wdpro/facility/model/FacilityFacet;", "temporalState", "Lcom/disney/wdpro/ma/detail/domain/common/MAEntitlementTemporalState;", "showTime", "Ljava/time/LocalDateTime;", "showStartTime", "showEndTime", "guests", "Lcom/disney/wdpro/ma/detail/domain/repositories/details/domain/EntitlementGuestDetails;", "hasMultipleExperiences", "", "hasMultipleParks", "usesAllowed", "", "facilitySchedule", "Lcom/disney/wdpro/facility/model/Schedule;", "dlrDestinationDetailsModel", "Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/DLRDestinationDetailsUIModel;", "<init>", "(Lcom/disney/wdpro/facility/model/Facility;Lcom/disney/wdpro/facility/model/Facility;Ljava/util/Map;Lcom/disney/wdpro/ma/detail/domain/common/MAEntitlementTemporalState;Ljava/time/LocalDateTime;Ljava/time/LocalDateTime;Ljava/time/LocalDateTime;Ljava/util/List;ZZLjava/lang/Integer;Ljava/util/List;Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/DLRDestinationDetailsUIModel;)V", "getExperienceFacility", "()Lcom/disney/wdpro/facility/model/Facility;", "getParkFacility", "getFacilityFacets", "()Ljava/util/Map;", "getTemporalState", "()Lcom/disney/wdpro/ma/detail/domain/common/MAEntitlementTemporalState;", "getShowTime", "()Ljava/time/LocalDateTime;", "getShowStartTime", "getShowEndTime", "getGuests", "()Ljava/util/List;", "getHasMultipleExperiences", "()Z", "getHasMultipleParks", "getUsesAllowed", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getFacilitySchedule", "getDlrDestinationDetailsModel", "()Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/DLRDestinationDetailsUIModel;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "(Lcom/disney/wdpro/facility/model/Facility;Lcom/disney/wdpro/facility/model/Facility;Ljava/util/Map;Lcom/disney/wdpro/ma/detail/domain/common/MAEntitlementTemporalState;Ljava/time/LocalDateTime;Ljava/time/LocalDateTime;Ljava/time/LocalDateTime;Ljava/util/List;ZZLjava/lang/Integer;Ljava/util/List;Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/DLRDestinationDetailsUIModel;)Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/MANonStandardDetailVariants$FDSVariant;", "equals", MADetailCMSLabelInfo.OTHER, "", "hashCode", "toString", "ma-detail-ui_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
    public static final /* data */ class FDSVariant extends MANonStandardDetailVariants {

        @Nullable
        private final DLRDestinationDetailsUIModel dlrDestinationDetailsModel;

        @Nullable
        private final Facility experienceFacility;

        @NotNull
        private final Map<String, List<FacilityFacet>> facilityFacets;

        @Nullable
        private final List<Schedule> facilitySchedule;

        @NotNull
        private final List<EntitlementGuestDetails> guests;
        private final boolean hasMultipleExperiences;
        private final boolean hasMultipleParks;

        @Nullable
        private final Facility parkFacility;

        @Nullable
        private final LocalDateTime showEndTime;

        @Nullable
        private final LocalDateTime showStartTime;

        @Nullable
        private final LocalDateTime showTime;

        @Nullable
        private final MAEntitlementTemporalState temporalState;

        @Nullable
        private final Integer usesAllowed;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public FDSVariant(@Nullable Facility facility, @Nullable Facility facility2, @NotNull Map<String, ? extends List<FacilityFacet>> map, @Nullable MAEntitlementTemporalState mAEntitlementTemporalState, @Nullable LocalDateTime localDateTime, @Nullable LocalDateTime localDateTime2, @Nullable LocalDateTime localDateTime3, @NotNull List<EntitlementGuestDetails> list, boolean z, boolean z2, @Nullable Integer num, @Nullable List<Schedule> list2, @Nullable DLRDestinationDetailsUIModel dLRDestinationDetailsUIModel) {
            super(null);
            Intrinsics.checkNotNullParameter(map, "facilityFacets");
            Intrinsics.checkNotNullParameter(list, "guests");
            this.experienceFacility = facility;
            this.parkFacility = facility2;
            this.facilityFacets = map;
            this.temporalState = mAEntitlementTemporalState;
            this.showTime = localDateTime;
            this.showStartTime = localDateTime2;
            this.showEndTime = localDateTime3;
            this.guests = list;
            this.hasMultipleExperiences = z;
            this.hasMultipleParks = z2;
            this.usesAllowed = num;
            this.facilitySchedule = list2;
            this.dlrDestinationDetailsModel = dLRDestinationDetailsUIModel;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ FDSVariant copy$default(FDSVariant fDSVariant, Facility facility, Facility facility2, Map map, MAEntitlementTemporalState mAEntitlementTemporalState, LocalDateTime localDateTime, LocalDateTime localDateTime2, LocalDateTime localDateTime3, List list, boolean z, boolean z2, Integer num, List list2, DLRDestinationDetailsUIModel dLRDestinationDetailsUIModel, int i, Object obj) {
            if ((i & 1) != 0) {
                facility = fDSVariant.experienceFacility;
            }
            return fDSVariant.copy(facility, (i & 2) != 0 ? fDSVariant.parkFacility : facility2, (i & 4) != 0 ? fDSVariant.facilityFacets : map, (i & 8) != 0 ? fDSVariant.temporalState : mAEntitlementTemporalState, (i & 16) != 0 ? fDSVariant.showTime : localDateTime, (i & 32) != 0 ? fDSVariant.showStartTime : localDateTime2, (i & 64) != 0 ? fDSVariant.showEndTime : localDateTime3, (i & 128) != 0 ? fDSVariant.guests : list, (i & 256) != 0 ? fDSVariant.hasMultipleExperiences : z, (i & 512) != 0 ? fDSVariant.hasMultipleParks : z2, (i & 1024) != 0 ? fDSVariant.usesAllowed : num, (i & 2048) != 0 ? fDSVariant.facilitySchedule : list2, (i & 4096) != 0 ? fDSVariant.dlrDestinationDetailsModel : dLRDestinationDetailsUIModel);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Facility getExperienceFacility() {
            return this.experienceFacility;
        }

        /* JADX INFO: renamed from: component10, reason: from getter */
        public final boolean getHasMultipleParks() {
            return this.hasMultipleParks;
        }

        @Nullable
        /* JADX INFO: renamed from: component11, reason: from getter */
        public final Integer getUsesAllowed() {
            return this.usesAllowed;
        }

        @Nullable
        public final List<Schedule> component12() {
            return this.facilitySchedule;
        }

        @Nullable
        /* JADX INFO: renamed from: component13, reason: from getter */
        public final DLRDestinationDetailsUIModel getDlrDestinationDetailsModel() {
            return this.dlrDestinationDetailsModel;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Facility getParkFacility() {
            return this.parkFacility;
        }

        @NotNull
        public final Map<String, List<FacilityFacet>> component3() {
            return this.facilityFacets;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final MAEntitlementTemporalState getTemporalState() {
            return this.temporalState;
        }

        @Nullable
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final LocalDateTime getShowTime() {
            return this.showTime;
        }

        @Nullable
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final LocalDateTime getShowStartTime() {
            return this.showStartTime;
        }

        @Nullable
        /* JADX INFO: renamed from: component7, reason: from getter */
        public final LocalDateTime getShowEndTime() {
            return this.showEndTime;
        }

        @NotNull
        public final List<EntitlementGuestDetails> component8() {
            return this.guests;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final boolean getHasMultipleExperiences() {
            return this.hasMultipleExperiences;
        }

        @NotNull
        public final FDSVariant copy(@Nullable Facility experienceFacility, @Nullable Facility parkFacility, @NotNull Map<String, ? extends List<FacilityFacet>> facilityFacets, @Nullable MAEntitlementTemporalState temporalState, @Nullable LocalDateTime showTime, @Nullable LocalDateTime showStartTime, @Nullable LocalDateTime showEndTime, @NotNull List<EntitlementGuestDetails> guests, boolean hasMultipleExperiences, boolean hasMultipleParks, @Nullable Integer usesAllowed, @Nullable List<Schedule> facilitySchedule, @Nullable DLRDestinationDetailsUIModel dlrDestinationDetailsModel) {
            Intrinsics.checkNotNullParameter(facilityFacets, "facilityFacets");
            Intrinsics.checkNotNullParameter(guests, "guests");
            return new FDSVariant(experienceFacility, parkFacility, facilityFacets, temporalState, showTime, showStartTime, showEndTime, guests, hasMultipleExperiences, hasMultipleParks, usesAllowed, facilitySchedule, dlrDestinationDetailsModel);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FDSVariant)) {
                return false;
            }
            FDSVariant fDSVariant = (FDSVariant) other;
            return Intrinsics.areEqual(this.experienceFacility, fDSVariant.experienceFacility) && Intrinsics.areEqual(this.parkFacility, fDSVariant.parkFacility) && Intrinsics.areEqual(this.facilityFacets, fDSVariant.facilityFacets) && Intrinsics.areEqual(this.temporalState, fDSVariant.temporalState) && Intrinsics.areEqual(this.showTime, fDSVariant.showTime) && Intrinsics.areEqual(this.showStartTime, fDSVariant.showStartTime) && Intrinsics.areEqual(this.showEndTime, fDSVariant.showEndTime) && Intrinsics.areEqual(this.guests, fDSVariant.guests) && this.hasMultipleExperiences == fDSVariant.hasMultipleExperiences && this.hasMultipleParks == fDSVariant.hasMultipleParks && Intrinsics.areEqual(this.usesAllowed, fDSVariant.usesAllowed) && Intrinsics.areEqual(this.facilitySchedule, fDSVariant.facilitySchedule) && Intrinsics.areEqual(this.dlrDestinationDetailsModel, fDSVariant.dlrDestinationDetailsModel);
        }

        @Nullable
        public final DLRDestinationDetailsUIModel getDlrDestinationDetailsModel() {
            return this.dlrDestinationDetailsModel;
        }

        @Nullable
        public final Facility getExperienceFacility() {
            return this.experienceFacility;
        }

        @NotNull
        public final Map<String, List<FacilityFacet>> getFacilityFacets() {
            return this.facilityFacets;
        }

        @Nullable
        public final List<Schedule> getFacilitySchedule() {
            return this.facilitySchedule;
        }

        @NotNull
        public final List<EntitlementGuestDetails> getGuests() {
            return this.guests;
        }

        public final boolean getHasMultipleExperiences() {
            return this.hasMultipleExperiences;
        }

        public final boolean getHasMultipleParks() {
            return this.hasMultipleParks;
        }

        @Nullable
        public final Facility getParkFacility() {
            return this.parkFacility;
        }

        @Nullable
        public final LocalDateTime getShowEndTime() {
            return this.showEndTime;
        }

        @Nullable
        public final LocalDateTime getShowStartTime() {
            return this.showStartTime;
        }

        @Nullable
        public final LocalDateTime getShowTime() {
            return this.showTime;
        }

        @Nullable
        public final MAEntitlementTemporalState getTemporalState() {
            return this.temporalState;
        }

        @Nullable
        public final Integer getUsesAllowed() {
            return this.usesAllowed;
        }

        public int hashCode() {
            Facility facility = this.experienceFacility;
            int iHashCode = (facility == null ? 0 : facility.hashCode()) * 31;
            Facility facility2 = this.parkFacility;
            int iHashCode2 = (((iHashCode + (facility2 == null ? 0 : facility2.hashCode())) * 31) + this.facilityFacets.hashCode()) * 31;
            MAEntitlementTemporalState mAEntitlementTemporalState = this.temporalState;
            int iHashCode3 = (iHashCode2 + (mAEntitlementTemporalState == null ? 0 : mAEntitlementTemporalState.hashCode())) * 31;
            LocalDateTime localDateTime = this.showTime;
            int iHashCode4 = (iHashCode3 + (localDateTime == null ? 0 : localDateTime.hashCode())) * 31;
            LocalDateTime localDateTime2 = this.showStartTime;
            int iHashCode5 = (iHashCode4 + (localDateTime2 == null ? 0 : localDateTime2.hashCode())) * 31;
            LocalDateTime localDateTime3 = this.showEndTime;
            int iHashCode6 = (((((((iHashCode5 + (localDateTime3 == null ? 0 : localDateTime3.hashCode())) * 31) + this.guests.hashCode()) * 31) + Boolean.hashCode(this.hasMultipleExperiences)) * 31) + Boolean.hashCode(this.hasMultipleParks)) * 31;
            Integer num = this.usesAllowed;
            int iHashCode7 = (iHashCode6 + (num == null ? 0 : num.hashCode())) * 31;
            List<Schedule> list = this.facilitySchedule;
            int iHashCode8 = (iHashCode7 + (list == null ? 0 : list.hashCode())) * 31;
            DLRDestinationDetailsUIModel dLRDestinationDetailsUIModel = this.dlrDestinationDetailsModel;
            return iHashCode8 + (dLRDestinationDetailsUIModel != null ? dLRDestinationDetailsUIModel.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "FDSVariant(experienceFacility=" + this.experienceFacility + ", parkFacility=" + this.parkFacility + ", facilityFacets=" + this.facilityFacets + ", temporalState=" + this.temporalState + ", showTime=" + this.showTime + ", showStartTime=" + this.showStartTime + ", showEndTime=" + this.showEndTime + ", guests=" + this.guests + ", hasMultipleExperiences=" + this.hasMultipleExperiences + ", hasMultipleParks=" + this.hasMultipleParks + ", usesAllowed=" + this.usesAllowed + ", facilitySchedule=" + this.facilitySchedule + ", dlrDestinationDetailsModel=" + this.dlrDestinationDetailsModel + ")";
        }

        public /* synthetic */ FDSVariant(Facility facility, Facility facility2, Map map, MAEntitlementTemporalState mAEntitlementTemporalState, LocalDateTime localDateTime, LocalDateTime localDateTime2, LocalDateTime localDateTime3, List list, boolean z, boolean z2, Integer num, List list2, DLRDestinationDetailsUIModel dLRDestinationDetailsUIModel, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(facility, facility2, map, mAEntitlementTemporalState, localDateTime, localDateTime2, localDateTime3, list, z, z2, num, list2, (i & 4096) != 0 ? null : dLRDestinationDetailsUIModel);
        }
    }

    @Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b/\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001:\u0001PB³\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0018\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u000f\u0012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\n\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019\u0012\u000e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\n\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001d¢\u0006\u0004\b\u001e\u0010\u001fJ\t\u0010:\u001a\u00020\u0003HÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001b\u0010=\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\bHÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u000b\u0010A\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u000f\u0010B\u001a\b\u0012\u0004\u0012\u00020\u00130\nHÆ\u0003J\t\u0010C\u001a\u00020\u0015HÆ\u0003J\t\u0010D\u001a\u00020\u0015HÆ\u0003J\u000b\u0010E\u001a\u0004\u0018\u00010\tHÆ\u0003J\u0010\u0010F\u001a\u0004\u0018\u00010\u0019HÆ\u0003¢\u0006\u0002\u00105J\u0011\u0010G\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\nHÆ\u0003J\u000b\u0010H\u001a\u0004\u0018\u00010\u001dHÆ\u0003JÖ\u0001\u0010I\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u001a\b\u0002\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u000f2\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\n2\b\b\u0002\u0010\u0014\u001a\u00020\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u00152\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00192\u0010\b\u0002\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\n2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001dHÆ\u0001¢\u0006\u0002\u0010JJ\u0013\u0010K\u001a\u00020\u00152\b\u0010L\u001a\u0004\u0018\u00010MHÖ\u0003J\t\u0010N\u001a\u00020\u0019HÖ\u0001J\t\u0010O\u001a\u00020\tHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b$\u0010#R#\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\b¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b+\u0010*R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b,\u0010*R\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\n¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.R\u0011\u0010\u0014\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\b/\u00100R\u0011\u0010\u0016\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\b1\u00100R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b2\u00103R\u0015\u0010\u0018\u001a\u0004\u0018\u00010\u0019¢\u0006\n\n\u0002\u00106\u001a\u0004\b4\u00105R\u0019\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b7\u0010.R\u0013\u0010\u001c\u001a\u0004\u0018\u00010\u001d¢\u0006\b\n\u0000\u001a\u0004\b8\u00109¨\u0006Q"}, d2 = {"Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/MANonStandardDetailVariants$NonStandardInventoryVariant;", "Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/MANonStandardDetailVariants;", "type", "Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/MANonStandardDetailVariants$NonStandardInventoryVariant$NonStandardType;", "experienceFacility", "Lcom/disney/wdpro/facility/model/Facility;", "parkFacility", "facilityFacets", "", "", "", "Lcom/disney/wdpro/facility/model/FacilityFacet;", "temporalState", "Lcom/disney/wdpro/ma/detail/domain/common/MAEntitlementTemporalState;", "showTime", "Ljava/time/LocalDateTime;", "showStartTime", "showEndTime", "guests", "Lcom/disney/wdpro/ma/detail/domain/repositories/details/domain/EntitlementGuestDetails;", "hasMultipleExperiences", "", "hasMultipleParks", "originalExperienceName", "usesAllowed", "", "facilitySchedule", "Lcom/disney/wdpro/facility/model/Schedule;", "dlrDestinationDetailsModel", "Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/DLRDestinationDetailsUIModel;", "<init>", "(Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/MANonStandardDetailVariants$NonStandardInventoryVariant$NonStandardType;Lcom/disney/wdpro/facility/model/Facility;Lcom/disney/wdpro/facility/model/Facility;Ljava/util/Map;Lcom/disney/wdpro/ma/detail/domain/common/MAEntitlementTemporalState;Ljava/time/LocalDateTime;Ljava/time/LocalDateTime;Ljava/time/LocalDateTime;Ljava/util/List;ZZLjava/lang/String;Ljava/lang/Integer;Ljava/util/List;Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/DLRDestinationDetailsUIModel;)V", "getType", "()Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/MANonStandardDetailVariants$NonStandardInventoryVariant$NonStandardType;", "getExperienceFacility", "()Lcom/disney/wdpro/facility/model/Facility;", "getParkFacility", "getFacilityFacets", "()Ljava/util/Map;", "getTemporalState", "()Lcom/disney/wdpro/ma/detail/domain/common/MAEntitlementTemporalState;", "getShowTime", "()Ljava/time/LocalDateTime;", "getShowStartTime", "getShowEndTime", "getGuests", "()Ljava/util/List;", "getHasMultipleExperiences", "()Z", "getHasMultipleParks", "getOriginalExperienceName", "()Ljava/lang/String;", "getUsesAllowed", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getFacilitySchedule", "getDlrDestinationDetailsModel", "()Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/DLRDestinationDetailsUIModel;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "copy", "(Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/MANonStandardDetailVariants$NonStandardInventoryVariant$NonStandardType;Lcom/disney/wdpro/facility/model/Facility;Lcom/disney/wdpro/facility/model/Facility;Ljava/util/Map;Lcom/disney/wdpro/ma/detail/domain/common/MAEntitlementTemporalState;Ljava/time/LocalDateTime;Ljava/time/LocalDateTime;Ljava/time/LocalDateTime;Ljava/util/List;ZZLjava/lang/String;Ljava/lang/Integer;Ljava/util/List;Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/DLRDestinationDetailsUIModel;)Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/MANonStandardDetailVariants$NonStandardInventoryVariant;", "equals", MADetailCMSLabelInfo.OTHER, "", "hashCode", "toString", "NonStandardType", "ma-detail-ui_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
    public static final /* data */ class NonStandardInventoryVariant extends MANonStandardDetailVariants {

        @Nullable
        private final DLRDestinationDetailsUIModel dlrDestinationDetailsModel;

        @Nullable
        private final Facility experienceFacility;

        @NotNull
        private final Map<String, List<FacilityFacet>> facilityFacets;

        @Nullable
        private final List<Schedule> facilitySchedule;

        @NotNull
        private final List<EntitlementGuestDetails> guests;
        private final boolean hasMultipleExperiences;
        private final boolean hasMultipleParks;

        @Nullable
        private final String originalExperienceName;

        @Nullable
        private final Facility parkFacility;

        @Nullable
        private final LocalDateTime showEndTime;

        @Nullable
        private final LocalDateTime showStartTime;

        @Nullable
        private final LocalDateTime showTime;

        @Nullable
        private final MAEntitlementTemporalState temporalState;

        @NotNull
        private final NonStandardType type;

        @Nullable
        private final Integer usesAllowed;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/MANonStandardDetailVariants$NonStandardInventoryVariant$NonStandardType;", "", "<init>", "(Ljava/lang/String;I)V", "ACCESSIBILITY", "ADVANCED_ACCESSIBILITY", "LOCATION_RETURN_TIME", "RIDER_SWITCH", "RESORT_HOTEL_BENEFIT", "OTHER", "ma-detail-ui_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
        public enum NonStandardType {
            ACCESSIBILITY,
            ADVANCED_ACCESSIBILITY,
            LOCATION_RETURN_TIME,
            RIDER_SWITCH,
            RESORT_HOTEL_BENEFIT,
            OTHER;

            private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

            @NotNull
            public static EnumEntries<NonStandardType> getEntries() {
                return $ENTRIES;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public NonStandardInventoryVariant(@NotNull NonStandardType nonStandardType, @Nullable Facility facility, @Nullable Facility facility2, @NotNull Map<String, ? extends List<FacilityFacet>> map, @Nullable MAEntitlementTemporalState mAEntitlementTemporalState, @Nullable LocalDateTime localDateTime, @Nullable LocalDateTime localDateTime2, @Nullable LocalDateTime localDateTime3, @NotNull List<EntitlementGuestDetails> list, boolean z, boolean z2, @Nullable String str, @Nullable Integer num, @Nullable List<Schedule> list2, @Nullable DLRDestinationDetailsUIModel dLRDestinationDetailsUIModel) {
            super(null);
            Intrinsics.checkNotNullParameter(nonStandardType, "type");
            Intrinsics.checkNotNullParameter(map, "facilityFacets");
            Intrinsics.checkNotNullParameter(list, "guests");
            this.type = nonStandardType;
            this.experienceFacility = facility;
            this.parkFacility = facility2;
            this.facilityFacets = map;
            this.temporalState = mAEntitlementTemporalState;
            this.showTime = localDateTime;
            this.showStartTime = localDateTime2;
            this.showEndTime = localDateTime3;
            this.guests = list;
            this.hasMultipleExperiences = z;
            this.hasMultipleParks = z2;
            this.originalExperienceName = str;
            this.usesAllowed = num;
            this.facilitySchedule = list2;
            this.dlrDestinationDetailsModel = dLRDestinationDetailsUIModel;
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final NonStandardType getType() {
            return this.type;
        }

        /* JADX INFO: renamed from: component10, reason: from getter */
        public final boolean getHasMultipleExperiences() {
            return this.hasMultipleExperiences;
        }

        /* JADX INFO: renamed from: component11, reason: from getter */
        public final boolean getHasMultipleParks() {
            return this.hasMultipleParks;
        }

        @Nullable
        /* JADX INFO: renamed from: component12, reason: from getter */
        public final String getOriginalExperienceName() {
            return this.originalExperienceName;
        }

        @Nullable
        /* JADX INFO: renamed from: component13, reason: from getter */
        public final Integer getUsesAllowed() {
            return this.usesAllowed;
        }

        @Nullable
        public final List<Schedule> component14() {
            return this.facilitySchedule;
        }

        @Nullable
        /* JADX INFO: renamed from: component15, reason: from getter */
        public final DLRDestinationDetailsUIModel getDlrDestinationDetailsModel() {
            return this.dlrDestinationDetailsModel;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Facility getExperienceFacility() {
            return this.experienceFacility;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Facility getParkFacility() {
            return this.parkFacility;
        }

        @NotNull
        public final Map<String, List<FacilityFacet>> component4() {
            return this.facilityFacets;
        }

        @Nullable
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final MAEntitlementTemporalState getTemporalState() {
            return this.temporalState;
        }

        @Nullable
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final LocalDateTime getShowTime() {
            return this.showTime;
        }

        @Nullable
        /* JADX INFO: renamed from: component7, reason: from getter */
        public final LocalDateTime getShowStartTime() {
            return this.showStartTime;
        }

        @Nullable
        /* JADX INFO: renamed from: component8, reason: from getter */
        public final LocalDateTime getShowEndTime() {
            return this.showEndTime;
        }

        @NotNull
        public final List<EntitlementGuestDetails> component9() {
            return this.guests;
        }

        @NotNull
        public final NonStandardInventoryVariant copy(@NotNull NonStandardType type, @Nullable Facility experienceFacility, @Nullable Facility parkFacility, @NotNull Map<String, ? extends List<FacilityFacet>> facilityFacets, @Nullable MAEntitlementTemporalState temporalState, @Nullable LocalDateTime showTime, @Nullable LocalDateTime showStartTime, @Nullable LocalDateTime showEndTime, @NotNull List<EntitlementGuestDetails> guests, boolean hasMultipleExperiences, boolean hasMultipleParks, @Nullable String originalExperienceName, @Nullable Integer usesAllowed, @Nullable List<Schedule> facilitySchedule, @Nullable DLRDestinationDetailsUIModel dlrDestinationDetailsModel) {
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(facilityFacets, "facilityFacets");
            Intrinsics.checkNotNullParameter(guests, "guests");
            return new NonStandardInventoryVariant(type, experienceFacility, parkFacility, facilityFacets, temporalState, showTime, showStartTime, showEndTime, guests, hasMultipleExperiences, hasMultipleParks, originalExperienceName, usesAllowed, facilitySchedule, dlrDestinationDetailsModel);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof NonStandardInventoryVariant)) {
                return false;
            }
            NonStandardInventoryVariant nonStandardInventoryVariant = (NonStandardInventoryVariant) other;
            return this.type == nonStandardInventoryVariant.type && Intrinsics.areEqual(this.experienceFacility, nonStandardInventoryVariant.experienceFacility) && Intrinsics.areEqual(this.parkFacility, nonStandardInventoryVariant.parkFacility) && Intrinsics.areEqual(this.facilityFacets, nonStandardInventoryVariant.facilityFacets) && Intrinsics.areEqual(this.temporalState, nonStandardInventoryVariant.temporalState) && Intrinsics.areEqual(this.showTime, nonStandardInventoryVariant.showTime) && Intrinsics.areEqual(this.showStartTime, nonStandardInventoryVariant.showStartTime) && Intrinsics.areEqual(this.showEndTime, nonStandardInventoryVariant.showEndTime) && Intrinsics.areEqual(this.guests, nonStandardInventoryVariant.guests) && this.hasMultipleExperiences == nonStandardInventoryVariant.hasMultipleExperiences && this.hasMultipleParks == nonStandardInventoryVariant.hasMultipleParks && Intrinsics.areEqual(this.originalExperienceName, nonStandardInventoryVariant.originalExperienceName) && Intrinsics.areEqual(this.usesAllowed, nonStandardInventoryVariant.usesAllowed) && Intrinsics.areEqual(this.facilitySchedule, nonStandardInventoryVariant.facilitySchedule) && Intrinsics.areEqual(this.dlrDestinationDetailsModel, nonStandardInventoryVariant.dlrDestinationDetailsModel);
        }

        @Nullable
        public final DLRDestinationDetailsUIModel getDlrDestinationDetailsModel() {
            return this.dlrDestinationDetailsModel;
        }

        @Nullable
        public final Facility getExperienceFacility() {
            return this.experienceFacility;
        }

        @NotNull
        public final Map<String, List<FacilityFacet>> getFacilityFacets() {
            return this.facilityFacets;
        }

        @Nullable
        public final List<Schedule> getFacilitySchedule() {
            return this.facilitySchedule;
        }

        @NotNull
        public final List<EntitlementGuestDetails> getGuests() {
            return this.guests;
        }

        public final boolean getHasMultipleExperiences() {
            return this.hasMultipleExperiences;
        }

        public final boolean getHasMultipleParks() {
            return this.hasMultipleParks;
        }

        @Nullable
        public final String getOriginalExperienceName() {
            return this.originalExperienceName;
        }

        @Nullable
        public final Facility getParkFacility() {
            return this.parkFacility;
        }

        @Nullable
        public final LocalDateTime getShowEndTime() {
            return this.showEndTime;
        }

        @Nullable
        public final LocalDateTime getShowStartTime() {
            return this.showStartTime;
        }

        @Nullable
        public final LocalDateTime getShowTime() {
            return this.showTime;
        }

        @Nullable
        public final MAEntitlementTemporalState getTemporalState() {
            return this.temporalState;
        }

        @NotNull
        public final NonStandardType getType() {
            return this.type;
        }

        @Nullable
        public final Integer getUsesAllowed() {
            return this.usesAllowed;
        }

        public int hashCode() {
            int iHashCode = this.type.hashCode() * 31;
            Facility facility = this.experienceFacility;
            int iHashCode2 = (iHashCode + (facility == null ? 0 : facility.hashCode())) * 31;
            Facility facility2 = this.parkFacility;
            int iHashCode3 = (((iHashCode2 + (facility2 == null ? 0 : facility2.hashCode())) * 31) + this.facilityFacets.hashCode()) * 31;
            MAEntitlementTemporalState mAEntitlementTemporalState = this.temporalState;
            int iHashCode4 = (iHashCode3 + (mAEntitlementTemporalState == null ? 0 : mAEntitlementTemporalState.hashCode())) * 31;
            LocalDateTime localDateTime = this.showTime;
            int iHashCode5 = (iHashCode4 + (localDateTime == null ? 0 : localDateTime.hashCode())) * 31;
            LocalDateTime localDateTime2 = this.showStartTime;
            int iHashCode6 = (iHashCode5 + (localDateTime2 == null ? 0 : localDateTime2.hashCode())) * 31;
            LocalDateTime localDateTime3 = this.showEndTime;
            int iHashCode7 = (((((((iHashCode6 + (localDateTime3 == null ? 0 : localDateTime3.hashCode())) * 31) + this.guests.hashCode()) * 31) + Boolean.hashCode(this.hasMultipleExperiences)) * 31) + Boolean.hashCode(this.hasMultipleParks)) * 31;
            String str = this.originalExperienceName;
            int iHashCode8 = (iHashCode7 + (str == null ? 0 : str.hashCode())) * 31;
            Integer num = this.usesAllowed;
            int iHashCode9 = (iHashCode8 + (num == null ? 0 : num.hashCode())) * 31;
            List<Schedule> list = this.facilitySchedule;
            int iHashCode10 = (iHashCode9 + (list == null ? 0 : list.hashCode())) * 31;
            DLRDestinationDetailsUIModel dLRDestinationDetailsUIModel = this.dlrDestinationDetailsModel;
            return iHashCode10 + (dLRDestinationDetailsUIModel != null ? dLRDestinationDetailsUIModel.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "NonStandardInventoryVariant(type=" + this.type + ", experienceFacility=" + this.experienceFacility + ", parkFacility=" + this.parkFacility + ", facilityFacets=" + this.facilityFacets + ", temporalState=" + this.temporalState + ", showTime=" + this.showTime + ", showStartTime=" + this.showStartTime + ", showEndTime=" + this.showEndTime + ", guests=" + this.guests + ", hasMultipleExperiences=" + this.hasMultipleExperiences + ", hasMultipleParks=" + this.hasMultipleParks + ", originalExperienceName=" + this.originalExperienceName + ", usesAllowed=" + this.usesAllowed + ", facilitySchedule=" + this.facilitySchedule + ", dlrDestinationDetailsModel=" + this.dlrDestinationDetailsModel + ")";
        }

        public /* synthetic */ NonStandardInventoryVariant(NonStandardType nonStandardType, Facility facility, Facility facility2, Map map, MAEntitlementTemporalState mAEntitlementTemporalState, LocalDateTime localDateTime, LocalDateTime localDateTime2, LocalDateTime localDateTime3, List list, boolean z, boolean z2, String str, Integer num, List list2, DLRDestinationDetailsUIModel dLRDestinationDetailsUIModel, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(nonStandardType, facility, facility2, map, mAEntitlementTemporalState, localDateTime, localDateTime2, localDateTime3, list, z, z2, str, num, list2, (i & 16384) != 0 ? null : dLRDestinationDetailsUIModel);
        }
    }

    @Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b5\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001Bã\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0018\u0010\u0005\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\r\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\b\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016\u0012\u000e\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\b\u0012\u001c\b\u0002\u0010\u0019\u001a\u0016\u0012\u0004\u0012\u00020\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\b\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001c\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001f\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u001f¢\u0006\u0004\b!\u0010\"J\u000b\u0010@\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010A\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u001b\u0010B\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u0006HÆ\u0003J\u000b\u0010C\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010D\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010E\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010F\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000f\u0010G\u001a\b\u0012\u0004\u0012\u00020\u00110\bHÆ\u0003J\t\u0010H\u001a\u00020\u0013HÆ\u0003J\t\u0010I\u001a\u00020\u0013HÆ\u0003J\u0010\u0010J\u001a\u0004\u0018\u00010\u0016HÆ\u0003¢\u0006\u0002\u00104J\u0011\u0010K\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\bHÆ\u0003J\u001d\u0010L\u001a\u0016\u0012\u0004\u0012\u00020\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\b\u0018\u00010\u0006HÆ\u0003J\u000b\u0010M\u001a\u0004\u0018\u00010\u001cHÆ\u0003J\u0010\u0010N\u001a\u0004\u0018\u00010\u0013HÆ\u0003¢\u0006\u0002\u0010;J\u000b\u0010O\u001a\u0004\u0018\u00010\u001fHÆ\u0003J\u000b\u0010P\u001a\u0004\u0018\u00010\u001fHÆ\u0003J\u0082\u0002\u0010Q\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u001a\b\u0002\u0010\u0005\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\r2\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\b2\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00132\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0010\b\u0002\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\b2\u001c\b\u0002\u0010\u0019\u001a\u0016\u0012\u0004\u0012\u00020\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\b\u0018\u00010\u00062\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u001fHÆ\u0001¢\u0006\u0002\u0010RJ\u0013\u0010S\u001a\u00020\u00132\b\u0010T\u001a\u0004\u0018\u00010UHÖ\u0003J\t\u0010V\u001a\u00020\u0016HÖ\u0001J\t\u0010W\u001a\u00020\u0007HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010$R#\u0010\u0005\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u0006¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b,\u0010+R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b-\u0010+R\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\b¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u0011\u0010\u0012\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b0\u00101R\u0011\u0010\u0014\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b2\u00101R\u0015\u0010\u0015\u001a\u0004\u0018\u00010\u0016¢\u0006\n\n\u0002\u00105\u001a\u0004\b3\u00104R\u0019\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b6\u0010/R%\u0010\u0019\u001a\u0016\u0012\u0004\u0012\u00020\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\b\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b7\u0010'R\u0013\u0010\u001b\u001a\u0004\u0018\u00010\u001c¢\u0006\b\n\u0000\u001a\u0004\b8\u00109R\u0015\u0010\u001d\u001a\u0004\u0018\u00010\u0013¢\u0006\n\n\u0002\u0010<\u001a\u0004\b:\u0010;R\u0013\u0010\u001e\u001a\u0004\u0018\u00010\u001f¢\u0006\b\n\u0000\u001a\u0004\b=\u0010>R\u0013\u0010 \u001a\u0004\u0018\u00010\u001f¢\u0006\b\n\u0000\u001a\u0004\b?\u0010>¨\u0006X"}, d2 = {"Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/MANonStandardDetailVariants$DisabilityAccessService;", "Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/MANonStandardDetailVariants;", "experienceFacility", "Lcom/disney/wdpro/facility/model/Facility;", "parkFacility", "facilityFacets", "", "", "", "Lcom/disney/wdpro/facility/model/FacilityFacet;", "temporalState", "Lcom/disney/wdpro/ma/detail/domain/common/MAEntitlementTemporalState;", "showTime", "Ljava/time/LocalDateTime;", "showStartTime", "showEndTime", "guests", "Lcom/disney/wdpro/ma/detail/domain/repositories/details/domain/EntitlementGuestDetails;", "hasMultipleExperiences", "", "hasMultipleParks", "usesAllowed", "", "facilitySchedule", "Lcom/disney/wdpro/facility/model/Schedule;", "facilityScheduleByScheduleType", "Lcom/disney/wdpro/facility/model/Schedule$ScheduleType;", "dlrDestinationDetailsModel", "Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/DLRDestinationDetailsUIModel;", "experienceEndsBeforeParkClose", "showStartDateTime", "Ljava/util/Date;", "showEndDateTime", "<init>", "(Lcom/disney/wdpro/facility/model/Facility;Lcom/disney/wdpro/facility/model/Facility;Ljava/util/Map;Lcom/disney/wdpro/ma/detail/domain/common/MAEntitlementTemporalState;Ljava/time/LocalDateTime;Ljava/time/LocalDateTime;Ljava/time/LocalDateTime;Ljava/util/List;ZZLjava/lang/Integer;Ljava/util/List;Ljava/util/Map;Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/DLRDestinationDetailsUIModel;Ljava/lang/Boolean;Ljava/util/Date;Ljava/util/Date;)V", "getExperienceFacility", "()Lcom/disney/wdpro/facility/model/Facility;", "getParkFacility", "getFacilityFacets", "()Ljava/util/Map;", "getTemporalState", "()Lcom/disney/wdpro/ma/detail/domain/common/MAEntitlementTemporalState;", "getShowTime", "()Ljava/time/LocalDateTime;", "getShowStartTime", "getShowEndTime", "getGuests", "()Ljava/util/List;", "getHasMultipleExperiences", "()Z", "getHasMultipleParks", "getUsesAllowed", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getFacilitySchedule", "getFacilityScheduleByScheduleType", "getDlrDestinationDetailsModel", "()Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/DLRDestinationDetailsUIModel;", "getExperienceEndsBeforeParkClose", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getShowStartDateTime", "()Ljava/util/Date;", "getShowEndDateTime", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "copy", "(Lcom/disney/wdpro/facility/model/Facility;Lcom/disney/wdpro/facility/model/Facility;Ljava/util/Map;Lcom/disney/wdpro/ma/detail/domain/common/MAEntitlementTemporalState;Ljava/time/LocalDateTime;Ljava/time/LocalDateTime;Ljava/time/LocalDateTime;Ljava/util/List;ZZLjava/lang/Integer;Ljava/util/List;Ljava/util/Map;Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/DLRDestinationDetailsUIModel;Ljava/lang/Boolean;Ljava/util/Date;Ljava/util/Date;)Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/MANonStandardDetailVariants$DisabilityAccessService;", "equals", MADetailCMSLabelInfo.OTHER, "", "hashCode", "toString", "ma-detail-ui_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
    public static final /* data */ class DisabilityAccessService extends MANonStandardDetailVariants {

        @Nullable
        private final DLRDestinationDetailsUIModel dlrDestinationDetailsModel;

        @Nullable
        private final Boolean experienceEndsBeforeParkClose;

        @Nullable
        private final Facility experienceFacility;

        @NotNull
        private final Map<String, List<FacilityFacet>> facilityFacets;

        @Nullable
        private final List<Schedule> facilitySchedule;

        @Nullable
        private final Map<Schedule.ScheduleType, List<Schedule>> facilityScheduleByScheduleType;

        @NotNull
        private final List<EntitlementGuestDetails> guests;
        private final boolean hasMultipleExperiences;
        private final boolean hasMultipleParks;

        @Nullable
        private final Facility parkFacility;

        @Nullable
        private final Date showEndDateTime;

        @Nullable
        private final LocalDateTime showEndTime;

        @Nullable
        private final Date showStartDateTime;

        @Nullable
        private final LocalDateTime showStartTime;

        @Nullable
        private final LocalDateTime showTime;

        @Nullable
        private final MAEntitlementTemporalState temporalState;

        @Nullable
        private final Integer usesAllowed;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public DisabilityAccessService(@Nullable Facility facility, @Nullable Facility facility2, @NotNull Map<String, ? extends List<FacilityFacet>> map, @Nullable MAEntitlementTemporalState mAEntitlementTemporalState, @Nullable LocalDateTime localDateTime, @Nullable LocalDateTime localDateTime2, @Nullable LocalDateTime localDateTime3, @NotNull List<EntitlementGuestDetails> list, boolean z, boolean z2, @Nullable Integer num, @Nullable List<Schedule> list2, @Nullable Map<Schedule.ScheduleType, ? extends List<Schedule>> map2, @Nullable DLRDestinationDetailsUIModel dLRDestinationDetailsUIModel, @Nullable Boolean bool, @Nullable Date date, @Nullable Date date2) {
            super(null);
            Intrinsics.checkNotNullParameter(map, "facilityFacets");
            Intrinsics.checkNotNullParameter(list, "guests");
            this.experienceFacility = facility;
            this.parkFacility = facility2;
            this.facilityFacets = map;
            this.temporalState = mAEntitlementTemporalState;
            this.showTime = localDateTime;
            this.showStartTime = localDateTime2;
            this.showEndTime = localDateTime3;
            this.guests = list;
            this.hasMultipleExperiences = z;
            this.hasMultipleParks = z2;
            this.usesAllowed = num;
            this.facilitySchedule = list2;
            this.facilityScheduleByScheduleType = map2;
            this.dlrDestinationDetailsModel = dLRDestinationDetailsUIModel;
            this.experienceEndsBeforeParkClose = bool;
            this.showStartDateTime = date;
            this.showEndDateTime = date2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ DisabilityAccessService copy$default(DisabilityAccessService disabilityAccessService, Facility facility, Facility facility2, Map map, MAEntitlementTemporalState mAEntitlementTemporalState, LocalDateTime localDateTime, LocalDateTime localDateTime2, LocalDateTime localDateTime3, List list, boolean z, boolean z2, Integer num, List list2, Map map2, DLRDestinationDetailsUIModel dLRDestinationDetailsUIModel, Boolean bool, Date date, Date date2, int i, Object obj) {
            Date date3;
            Date date4;
            Facility facility3 = (i & 1) != 0 ? disabilityAccessService.experienceFacility : facility;
            Facility facility4 = (i & 2) != 0 ? disabilityAccessService.parkFacility : facility2;
            Map map3 = (i & 4) != 0 ? disabilityAccessService.facilityFacets : map;
            MAEntitlementTemporalState mAEntitlementTemporalState2 = (i & 8) != 0 ? disabilityAccessService.temporalState : mAEntitlementTemporalState;
            LocalDateTime localDateTime4 = (i & 16) != 0 ? disabilityAccessService.showTime : localDateTime;
            LocalDateTime localDateTime5 = (i & 32) != 0 ? disabilityAccessService.showStartTime : localDateTime2;
            LocalDateTime localDateTime6 = (i & 64) != 0 ? disabilityAccessService.showEndTime : localDateTime3;
            List list3 = (i & 128) != 0 ? disabilityAccessService.guests : list;
            boolean z3 = (i & 256) != 0 ? disabilityAccessService.hasMultipleExperiences : z;
            boolean z4 = (i & 512) != 0 ? disabilityAccessService.hasMultipleParks : z2;
            Integer num2 = (i & 1024) != 0 ? disabilityAccessService.usesAllowed : num;
            List list4 = (i & 2048) != 0 ? disabilityAccessService.facilitySchedule : list2;
            Map map4 = (i & 4096) != 0 ? disabilityAccessService.facilityScheduleByScheduleType : map2;
            DLRDestinationDetailsUIModel dLRDestinationDetailsUIModel2 = (i & 8192) != 0 ? disabilityAccessService.dlrDestinationDetailsModel : dLRDestinationDetailsUIModel;
            Facility facility5 = facility3;
            Boolean bool2 = (i & 16384) != 0 ? disabilityAccessService.experienceEndsBeforeParkClose : bool;
            Date date5 = (i & 32768) != 0 ? disabilityAccessService.showStartDateTime : date;
            if ((i & 65536) != 0) {
                date4 = date5;
                date3 = disabilityAccessService.showEndDateTime;
            } else {
                date3 = date2;
                date4 = date5;
            }
            return disabilityAccessService.copy(facility5, facility4, map3, mAEntitlementTemporalState2, localDateTime4, localDateTime5, localDateTime6, list3, z3, z4, num2, list4, map4, dLRDestinationDetailsUIModel2, bool2, date4, date3);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Facility getExperienceFacility() {
            return this.experienceFacility;
        }

        /* JADX INFO: renamed from: component10, reason: from getter */
        public final boolean getHasMultipleParks() {
            return this.hasMultipleParks;
        }

        @Nullable
        /* JADX INFO: renamed from: component11, reason: from getter */
        public final Integer getUsesAllowed() {
            return this.usesAllowed;
        }

        @Nullable
        public final List<Schedule> component12() {
            return this.facilitySchedule;
        }

        @Nullable
        public final Map<Schedule.ScheduleType, List<Schedule>> component13() {
            return this.facilityScheduleByScheduleType;
        }

        @Nullable
        /* JADX INFO: renamed from: component14, reason: from getter */
        public final DLRDestinationDetailsUIModel getDlrDestinationDetailsModel() {
            return this.dlrDestinationDetailsModel;
        }

        @Nullable
        /* JADX INFO: renamed from: component15, reason: from getter */
        public final Boolean getExperienceEndsBeforeParkClose() {
            return this.experienceEndsBeforeParkClose;
        }

        @Nullable
        /* JADX INFO: renamed from: component16, reason: from getter */
        public final Date getShowStartDateTime() {
            return this.showStartDateTime;
        }

        @Nullable
        /* JADX INFO: renamed from: component17, reason: from getter */
        public final Date getShowEndDateTime() {
            return this.showEndDateTime;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Facility getParkFacility() {
            return this.parkFacility;
        }

        @NotNull
        public final Map<String, List<FacilityFacet>> component3() {
            return this.facilityFacets;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final MAEntitlementTemporalState getTemporalState() {
            return this.temporalState;
        }

        @Nullable
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final LocalDateTime getShowTime() {
            return this.showTime;
        }

        @Nullable
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final LocalDateTime getShowStartTime() {
            return this.showStartTime;
        }

        @Nullable
        /* JADX INFO: renamed from: component7, reason: from getter */
        public final LocalDateTime getShowEndTime() {
            return this.showEndTime;
        }

        @NotNull
        public final List<EntitlementGuestDetails> component8() {
            return this.guests;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final boolean getHasMultipleExperiences() {
            return this.hasMultipleExperiences;
        }

        @NotNull
        public final DisabilityAccessService copy(@Nullable Facility experienceFacility, @Nullable Facility parkFacility, @NotNull Map<String, ? extends List<FacilityFacet>> facilityFacets, @Nullable MAEntitlementTemporalState temporalState, @Nullable LocalDateTime showTime, @Nullable LocalDateTime showStartTime, @Nullable LocalDateTime showEndTime, @NotNull List<EntitlementGuestDetails> guests, boolean hasMultipleExperiences, boolean hasMultipleParks, @Nullable Integer usesAllowed, @Nullable List<Schedule> facilitySchedule, @Nullable Map<Schedule.ScheduleType, ? extends List<Schedule>> facilityScheduleByScheduleType, @Nullable DLRDestinationDetailsUIModel dlrDestinationDetailsModel, @Nullable Boolean experienceEndsBeforeParkClose, @Nullable Date showStartDateTime, @Nullable Date showEndDateTime) {
            Intrinsics.checkNotNullParameter(facilityFacets, "facilityFacets");
            Intrinsics.checkNotNullParameter(guests, "guests");
            return new DisabilityAccessService(experienceFacility, parkFacility, facilityFacets, temporalState, showTime, showStartTime, showEndTime, guests, hasMultipleExperiences, hasMultipleParks, usesAllowed, facilitySchedule, facilityScheduleByScheduleType, dlrDestinationDetailsModel, experienceEndsBeforeParkClose, showStartDateTime, showEndDateTime);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DisabilityAccessService)) {
                return false;
            }
            DisabilityAccessService disabilityAccessService = (DisabilityAccessService) other;
            return Intrinsics.areEqual(this.experienceFacility, disabilityAccessService.experienceFacility) && Intrinsics.areEqual(this.parkFacility, disabilityAccessService.parkFacility) && Intrinsics.areEqual(this.facilityFacets, disabilityAccessService.facilityFacets) && Intrinsics.areEqual(this.temporalState, disabilityAccessService.temporalState) && Intrinsics.areEqual(this.showTime, disabilityAccessService.showTime) && Intrinsics.areEqual(this.showStartTime, disabilityAccessService.showStartTime) && Intrinsics.areEqual(this.showEndTime, disabilityAccessService.showEndTime) && Intrinsics.areEqual(this.guests, disabilityAccessService.guests) && this.hasMultipleExperiences == disabilityAccessService.hasMultipleExperiences && this.hasMultipleParks == disabilityAccessService.hasMultipleParks && Intrinsics.areEqual(this.usesAllowed, disabilityAccessService.usesAllowed) && Intrinsics.areEqual(this.facilitySchedule, disabilityAccessService.facilitySchedule) && Intrinsics.areEqual(this.facilityScheduleByScheduleType, disabilityAccessService.facilityScheduleByScheduleType) && Intrinsics.areEqual(this.dlrDestinationDetailsModel, disabilityAccessService.dlrDestinationDetailsModel) && Intrinsics.areEqual(this.experienceEndsBeforeParkClose, disabilityAccessService.experienceEndsBeforeParkClose) && Intrinsics.areEqual(this.showStartDateTime, disabilityAccessService.showStartDateTime) && Intrinsics.areEqual(this.showEndDateTime, disabilityAccessService.showEndDateTime);
        }

        @Nullable
        public final DLRDestinationDetailsUIModel getDlrDestinationDetailsModel() {
            return this.dlrDestinationDetailsModel;
        }

        @Nullable
        public final Boolean getExperienceEndsBeforeParkClose() {
            return this.experienceEndsBeforeParkClose;
        }

        @Nullable
        public final Facility getExperienceFacility() {
            return this.experienceFacility;
        }

        @NotNull
        public final Map<String, List<FacilityFacet>> getFacilityFacets() {
            return this.facilityFacets;
        }

        @Nullable
        public final List<Schedule> getFacilitySchedule() {
            return this.facilitySchedule;
        }

        @Nullable
        public final Map<Schedule.ScheduleType, List<Schedule>> getFacilityScheduleByScheduleType() {
            return this.facilityScheduleByScheduleType;
        }

        @NotNull
        public final List<EntitlementGuestDetails> getGuests() {
            return this.guests;
        }

        public final boolean getHasMultipleExperiences() {
            return this.hasMultipleExperiences;
        }

        public final boolean getHasMultipleParks() {
            return this.hasMultipleParks;
        }

        @Nullable
        public final Facility getParkFacility() {
            return this.parkFacility;
        }

        @Nullable
        public final Date getShowEndDateTime() {
            return this.showEndDateTime;
        }

        @Nullable
        public final LocalDateTime getShowEndTime() {
            return this.showEndTime;
        }

        @Nullable
        public final Date getShowStartDateTime() {
            return this.showStartDateTime;
        }

        @Nullable
        public final LocalDateTime getShowStartTime() {
            return this.showStartTime;
        }

        @Nullable
        public final LocalDateTime getShowTime() {
            return this.showTime;
        }

        @Nullable
        public final MAEntitlementTemporalState getTemporalState() {
            return this.temporalState;
        }

        @Nullable
        public final Integer getUsesAllowed() {
            return this.usesAllowed;
        }

        public int hashCode() {
            Facility facility = this.experienceFacility;
            int iHashCode = (facility == null ? 0 : facility.hashCode()) * 31;
            Facility facility2 = this.parkFacility;
            int iHashCode2 = (((iHashCode + (facility2 == null ? 0 : facility2.hashCode())) * 31) + this.facilityFacets.hashCode()) * 31;
            MAEntitlementTemporalState mAEntitlementTemporalState = this.temporalState;
            int iHashCode3 = (iHashCode2 + (mAEntitlementTemporalState == null ? 0 : mAEntitlementTemporalState.hashCode())) * 31;
            LocalDateTime localDateTime = this.showTime;
            int iHashCode4 = (iHashCode3 + (localDateTime == null ? 0 : localDateTime.hashCode())) * 31;
            LocalDateTime localDateTime2 = this.showStartTime;
            int iHashCode5 = (iHashCode4 + (localDateTime2 == null ? 0 : localDateTime2.hashCode())) * 31;
            LocalDateTime localDateTime3 = this.showEndTime;
            int iHashCode6 = (((((((iHashCode5 + (localDateTime3 == null ? 0 : localDateTime3.hashCode())) * 31) + this.guests.hashCode()) * 31) + Boolean.hashCode(this.hasMultipleExperiences)) * 31) + Boolean.hashCode(this.hasMultipleParks)) * 31;
            Integer num = this.usesAllowed;
            int iHashCode7 = (iHashCode6 + (num == null ? 0 : num.hashCode())) * 31;
            List<Schedule> list = this.facilitySchedule;
            int iHashCode8 = (iHashCode7 + (list == null ? 0 : list.hashCode())) * 31;
            Map<Schedule.ScheduleType, List<Schedule>> map = this.facilityScheduleByScheduleType;
            int iHashCode9 = (iHashCode8 + (map == null ? 0 : map.hashCode())) * 31;
            DLRDestinationDetailsUIModel dLRDestinationDetailsUIModel = this.dlrDestinationDetailsModel;
            int iHashCode10 = (iHashCode9 + (dLRDestinationDetailsUIModel == null ? 0 : dLRDestinationDetailsUIModel.hashCode())) * 31;
            Boolean bool = this.experienceEndsBeforeParkClose;
            int iHashCode11 = (iHashCode10 + (bool == null ? 0 : bool.hashCode())) * 31;
            Date date = this.showStartDateTime;
            int iHashCode12 = (iHashCode11 + (date == null ? 0 : date.hashCode())) * 31;
            Date date2 = this.showEndDateTime;
            return iHashCode12 + (date2 != null ? date2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "DisabilityAccessService(experienceFacility=" + this.experienceFacility + ", parkFacility=" + this.parkFacility + ", facilityFacets=" + this.facilityFacets + ", temporalState=" + this.temporalState + ", showTime=" + this.showTime + ", showStartTime=" + this.showStartTime + ", showEndTime=" + this.showEndTime + ", guests=" + this.guests + ", hasMultipleExperiences=" + this.hasMultipleExperiences + ", hasMultipleParks=" + this.hasMultipleParks + ", usesAllowed=" + this.usesAllowed + ", facilitySchedule=" + this.facilitySchedule + ", facilityScheduleByScheduleType=" + this.facilityScheduleByScheduleType + ", dlrDestinationDetailsModel=" + this.dlrDestinationDetailsModel + ", experienceEndsBeforeParkClose=" + this.experienceEndsBeforeParkClose + ", showStartDateTime=" + this.showStartDateTime + ", showEndDateTime=" + this.showEndDateTime + ")";
        }

        public /* synthetic */ DisabilityAccessService(Facility facility, Facility facility2, Map map, MAEntitlementTemporalState mAEntitlementTemporalState, LocalDateTime localDateTime, LocalDateTime localDateTime2, LocalDateTime localDateTime3, List list, boolean z, boolean z2, Integer num, List list2, Map map2, DLRDestinationDetailsUIModel dLRDestinationDetailsUIModel, Boolean bool, Date date, Date date2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(facility, facility2, map, mAEntitlementTemporalState, localDateTime, localDateTime2, localDateTime3, list, z, z2, num, list2, (i & 4096) != 0 ? null : map2, (i & 8192) != 0 ? null : dLRDestinationDetailsUIModel, (i & 16384) != 0 ? null : bool, (32768 & i) != 0 ? null : date, (i & 65536) != 0 ? null : date2);
        }
    }
}
