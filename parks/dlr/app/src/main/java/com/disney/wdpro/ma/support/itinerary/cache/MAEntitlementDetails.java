package com.disney.wdpro.ma.support.itinerary.cache;

import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.FacilityFacet;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes17.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b:\b\u0086\b\u0018\u00002\u00020\u0001BÑ\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0018\u0010\u0005\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\b\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u0012\u0006\u0010\u001b\u001a\u00020\u001c\u0012\u000e\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\b\u0012\u0006\u0010\u001f\u001a\u00020\u001c\u0012\u0006\u0010 \u001a\u00020\u001c\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\"¢\u0006\u0004\b#\u0010$J\u000b\u0010D\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010E\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u001b\u0010F\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u0006HÆ\u0003J\u000b\u0010G\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010H\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u0010I\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000f\u0010J\u001a\b\u0012\u0004\u0012\u00020\u000f0\bHÆ\u0003J\u0010\u0010K\u001a\u0004\u0018\u00010\u0011HÆ\u0003¢\u0006\u0002\u00102J\u000b\u0010L\u001a\u0004\u0018\u00010\u0013HÆ\u0003J\u000b\u0010M\u001a\u0004\u0018\u00010\u0015HÆ\u0003J\u000b\u0010N\u001a\u0004\u0018\u00010\u0017HÆ\u0003J\u000b\u0010O\u001a\u0004\u0018\u00010\u0019HÆ\u0003J\u000b\u0010P\u001a\u0004\u0018\u00010\u0019HÆ\u0003J\t\u0010Q\u001a\u00020\u001cHÆ\u0003J\u0011\u0010R\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\bHÆ\u0003J\t\u0010S\u001a\u00020\u001cHÆ\u0003J\t\u0010T\u001a\u00020\u001cHÆ\u0003J\u000b\u0010U\u001a\u0004\u0018\u00010\"HÆ\u0003Jú\u0001\u0010V\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u001a\b\u0002\u0010\u0005\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\b2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00192\b\b\u0002\u0010\u001b\u001a\u00020\u001c2\u0010\b\u0002\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\b2\b\b\u0002\u0010\u001f\u001a\u00020\u001c2\b\b\u0002\u0010 \u001a\u00020\u001c2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\"HÆ\u0001¢\u0006\u0002\u0010WJ\u0013\u0010X\u001a\u00020\u001c2\b\u0010Y\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010Z\u001a\u00020\u0011HÖ\u0001J\t\u0010[\u001a\u00020\u0007HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010&R#\u0010\u0005\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u0006¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0013\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b.\u0010-R\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\b¢\u0006\b\n\u0000\u001a\u0004\b/\u00100R\u0015\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\n\n\u0002\u00103\u001a\u0004\b1\u00102R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\b\n\u0000\u001a\u0004\b4\u00105R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0015¢\u0006\b\n\u0000\u001a\u0004\b6\u00107R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0017¢\u0006\b\n\u0000\u001a\u0004\b8\u00109R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0019¢\u0006\b\n\u0000\u001a\u0004\b:\u0010;R\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u0019¢\u0006\b\n\u0000\u001a\u0004\b<\u0010;R\u0011\u0010\u001b\u001a\u00020\u001c¢\u0006\b\n\u0000\u001a\u0004\b=\u0010>R\u0019\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b?\u00100R\u0011\u0010\u001f\u001a\u00020\u001c¢\u0006\b\n\u0000\u001a\u0004\b@\u0010>R\u0011\u0010 \u001a\u00020\u001c¢\u0006\b\n\u0000\u001a\u0004\bA\u0010>R\u0013\u0010!\u001a\u0004\u0018\u00010\"¢\u0006\b\n\u0000\u001a\u0004\bB\u0010C¨\u0006\\"}, d2 = {"Lcom/disney/wdpro/ma/support/itinerary/cache/MAEntitlementDetails;", "", "parkFacility", "Lcom/disney/wdpro/facility/model/Facility;", "experienceFacility", "facetsMap", "", "", "", "Lcom/disney/wdpro/facility/model/FacilityFacet;", "originalExperienceName", "startDateTime", "Ljava/time/LocalDateTime;", "endDateTime", "guests", "Lcom/disney/wdpro/ma/support/itinerary/cache/MAEntitlementGuestDetails;", "usesAllowed", "", "type", "Lcom/disney/wdpro/ma/support/itinerary/cache/MAEntitlementTypeModel;", "reason", "Lcom/disney/wdpro/ma/support/itinerary/cache/MAEntitlementReasonModel;", "temporalState", "Lcom/disney/wdpro/ma/support/itinerary/cache/MAEntitlementTemporalState;", "returnStartDate", "Ljava/time/LocalDate;", "returnEndDate", "displayTimes", "", "includedParks", "Lcom/disney/wdpro/ma/support/itinerary/cache/MAEntitlementParkModel;", "hasMultipleParks", "hasMultipleExperiences", "dlrDestinationDetailsModel", "Lcom/disney/wdpro/ma/support/itinerary/cache/MADLRDestinationDetailsModel;", "<init>", "(Lcom/disney/wdpro/facility/model/Facility;Lcom/disney/wdpro/facility/model/Facility;Ljava/util/Map;Ljava/lang/String;Ljava/time/LocalDateTime;Ljava/time/LocalDateTime;Ljava/util/List;Ljava/lang/Integer;Lcom/disney/wdpro/ma/support/itinerary/cache/MAEntitlementTypeModel;Lcom/disney/wdpro/ma/support/itinerary/cache/MAEntitlementReasonModel;Lcom/disney/wdpro/ma/support/itinerary/cache/MAEntitlementTemporalState;Ljava/time/LocalDate;Ljava/time/LocalDate;ZLjava/util/List;ZZLcom/disney/wdpro/ma/support/itinerary/cache/MADLRDestinationDetailsModel;)V", "getParkFacility", "()Lcom/disney/wdpro/facility/model/Facility;", "getExperienceFacility", "getFacetsMap", "()Ljava/util/Map;", "getOriginalExperienceName", "()Ljava/lang/String;", "getStartDateTime", "()Ljava/time/LocalDateTime;", "getEndDateTime", "getGuests", "()Ljava/util/List;", "getUsesAllowed", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getType", "()Lcom/disney/wdpro/ma/support/itinerary/cache/MAEntitlementTypeModel;", "getReason", "()Lcom/disney/wdpro/ma/support/itinerary/cache/MAEntitlementReasonModel;", "getTemporalState", "()Lcom/disney/wdpro/ma/support/itinerary/cache/MAEntitlementTemporalState;", "getReturnStartDate", "()Ljava/time/LocalDate;", "getReturnEndDate", "getDisplayTimes", "()Z", "getIncludedParks", "getHasMultipleParks", "getHasMultipleExperiences", "getDlrDestinationDetailsModel", "()Lcom/disney/wdpro/ma/support/itinerary/cache/MADLRDestinationDetailsModel;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "copy", "(Lcom/disney/wdpro/facility/model/Facility;Lcom/disney/wdpro/facility/model/Facility;Ljava/util/Map;Ljava/lang/String;Ljava/time/LocalDateTime;Ljava/time/LocalDateTime;Ljava/util/List;Ljava/lang/Integer;Lcom/disney/wdpro/ma/support/itinerary/cache/MAEntitlementTypeModel;Lcom/disney/wdpro/ma/support/itinerary/cache/MAEntitlementReasonModel;Lcom/disney/wdpro/ma/support/itinerary/cache/MAEntitlementTemporalState;Ljava/time/LocalDate;Ljava/time/LocalDate;ZLjava/util/List;ZZLcom/disney/wdpro/ma/support/itinerary/cache/MADLRDestinationDetailsModel;)Lcom/disney/wdpro/ma/support/itinerary/cache/MAEntitlementDetails;", "equals", "other", "hashCode", "toString", "ma-itinerary_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MAEntitlementDetails {
    private final boolean displayTimes;

    @Nullable
    private final MADLRDestinationDetailsModel dlrDestinationDetailsModel;

    @Nullable
    private final LocalDateTime endDateTime;

    @Nullable
    private final Facility experienceFacility;

    @NotNull
    private final Map<String, List<FacilityFacet>> facetsMap;

    @NotNull
    private final List<MAEntitlementGuestDetails> guests;
    private final boolean hasMultipleExperiences;
    private final boolean hasMultipleParks;

    @Nullable
    private final List<MAEntitlementParkModel> includedParks;

    @Nullable
    private final String originalExperienceName;

    @Nullable
    private final Facility parkFacility;

    @Nullable
    private final MAEntitlementReasonModel reason;

    @Nullable
    private final LocalDate returnEndDate;

    @Nullable
    private final LocalDate returnStartDate;

    @Nullable
    private final LocalDateTime startDateTime;

    @Nullable
    private final MAEntitlementTemporalState temporalState;

    @Nullable
    private final MAEntitlementTypeModel type;

    @Nullable
    private final Integer usesAllowed;

    /* JADX WARN: Multi-variable type inference failed */
    public MAEntitlementDetails(@Nullable Facility facility, @Nullable Facility facility2, @NotNull Map<String, ? extends List<FacilityFacet>> map, @Nullable String str, @Nullable LocalDateTime localDateTime, @Nullable LocalDateTime localDateTime2, @NotNull List<MAEntitlementGuestDetails> list, @Nullable Integer num, @Nullable MAEntitlementTypeModel mAEntitlementTypeModel, @Nullable MAEntitlementReasonModel mAEntitlementReasonModel, @Nullable MAEntitlementTemporalState mAEntitlementTemporalState, @Nullable LocalDate localDate, @Nullable LocalDate localDate2, boolean z, @Nullable List<MAEntitlementParkModel> list2, boolean z2, boolean z3, @Nullable MADLRDestinationDetailsModel mADLRDestinationDetailsModel) {
        Intrinsics.checkNotNullParameter(map, "facetsMap");
        Intrinsics.checkNotNullParameter(list, "guests");
        this.parkFacility = facility;
        this.experienceFacility = facility2;
        this.facetsMap = map;
        this.originalExperienceName = str;
        this.startDateTime = localDateTime;
        this.endDateTime = localDateTime2;
        this.guests = list;
        this.usesAllowed = num;
        this.type = mAEntitlementTypeModel;
        this.reason = mAEntitlementReasonModel;
        this.temporalState = mAEntitlementTemporalState;
        this.returnStartDate = localDate;
        this.returnEndDate = localDate2;
        this.displayTimes = z;
        this.includedParks = list2;
        this.hasMultipleParks = z2;
        this.hasMultipleExperiences = z3;
        this.dlrDestinationDetailsModel = mADLRDestinationDetailsModel;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MAEntitlementDetails copy$default(MAEntitlementDetails mAEntitlementDetails, Facility facility, Facility facility2, Map map, String str, LocalDateTime localDateTime, LocalDateTime localDateTime2, List list, Integer num, MAEntitlementTypeModel mAEntitlementTypeModel, MAEntitlementReasonModel mAEntitlementReasonModel, MAEntitlementTemporalState mAEntitlementTemporalState, LocalDate localDate, LocalDate localDate2, boolean z, List list2, boolean z2, boolean z3, MADLRDestinationDetailsModel mADLRDestinationDetailsModel, int i, Object obj) {
        MADLRDestinationDetailsModel mADLRDestinationDetailsModel2;
        boolean z4;
        Facility facility3 = (i & 1) != 0 ? mAEntitlementDetails.parkFacility : facility;
        Facility facility4 = (i & 2) != 0 ? mAEntitlementDetails.experienceFacility : facility2;
        Map map2 = (i & 4) != 0 ? mAEntitlementDetails.facetsMap : map;
        String str2 = (i & 8) != 0 ? mAEntitlementDetails.originalExperienceName : str;
        LocalDateTime localDateTime3 = (i & 16) != 0 ? mAEntitlementDetails.startDateTime : localDateTime;
        LocalDateTime localDateTime4 = (i & 32) != 0 ? mAEntitlementDetails.endDateTime : localDateTime2;
        List list3 = (i & 64) != 0 ? mAEntitlementDetails.guests : list;
        Integer num2 = (i & 128) != 0 ? mAEntitlementDetails.usesAllowed : num;
        MAEntitlementTypeModel mAEntitlementTypeModel2 = (i & 256) != 0 ? mAEntitlementDetails.type : mAEntitlementTypeModel;
        MAEntitlementReasonModel mAEntitlementReasonModel2 = (i & 512) != 0 ? mAEntitlementDetails.reason : mAEntitlementReasonModel;
        MAEntitlementTemporalState mAEntitlementTemporalState2 = (i & 1024) != 0 ? mAEntitlementDetails.temporalState : mAEntitlementTemporalState;
        LocalDate localDate3 = (i & 2048) != 0 ? mAEntitlementDetails.returnStartDate : localDate;
        LocalDate localDate4 = (i & 4096) != 0 ? mAEntitlementDetails.returnEndDate : localDate2;
        boolean z5 = (i & 8192) != 0 ? mAEntitlementDetails.displayTimes : z;
        Facility facility5 = facility3;
        List list4 = (i & 16384) != 0 ? mAEntitlementDetails.includedParks : list2;
        boolean z6 = (i & 32768) != 0 ? mAEntitlementDetails.hasMultipleParks : z2;
        boolean z7 = (i & 65536) != 0 ? mAEntitlementDetails.hasMultipleExperiences : z3;
        if ((i & 131072) != 0) {
            z4 = z7;
            mADLRDestinationDetailsModel2 = mAEntitlementDetails.dlrDestinationDetailsModel;
        } else {
            mADLRDestinationDetailsModel2 = mADLRDestinationDetailsModel;
            z4 = z7;
        }
        return mAEntitlementDetails.copy(facility5, facility4, map2, str2, localDateTime3, localDateTime4, list3, num2, mAEntitlementTypeModel2, mAEntitlementReasonModel2, mAEntitlementTemporalState2, localDate3, localDate4, z5, list4, z6, z4, mADLRDestinationDetailsModel2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Facility getParkFacility() {
        return this.parkFacility;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final MAEntitlementReasonModel getReason() {
        return this.reason;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final MAEntitlementTemporalState getTemporalState() {
        return this.temporalState;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final LocalDate getReturnStartDate() {
        return this.returnStartDate;
    }

    @Nullable
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final LocalDate getReturnEndDate() {
        return this.returnEndDate;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final boolean getDisplayTimes() {
        return this.displayTimes;
    }

    @Nullable
    public final List<MAEntitlementParkModel> component15() {
        return this.includedParks;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final boolean getHasMultipleParks() {
        return this.hasMultipleParks;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final boolean getHasMultipleExperiences() {
        return this.hasMultipleExperiences;
    }

    @Nullable
    /* JADX INFO: renamed from: component18, reason: from getter */
    public final MADLRDestinationDetailsModel getDlrDestinationDetailsModel() {
        return this.dlrDestinationDetailsModel;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Facility getExperienceFacility() {
        return this.experienceFacility;
    }

    @NotNull
    public final Map<String, List<FacilityFacet>> component3() {
        return this.facetsMap;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getOriginalExperienceName() {
        return this.originalExperienceName;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final LocalDateTime getStartDateTime() {
        return this.startDateTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final LocalDateTime getEndDateTime() {
        return this.endDateTime;
    }

    @NotNull
    public final List<MAEntitlementGuestDetails> component7() {
        return this.guests;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Integer getUsesAllowed() {
        return this.usesAllowed;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final MAEntitlementTypeModel getType() {
        return this.type;
    }

    @NotNull
    public final MAEntitlementDetails copy(@Nullable Facility parkFacility, @Nullable Facility experienceFacility, @NotNull Map<String, ? extends List<FacilityFacet>> facetsMap, @Nullable String originalExperienceName, @Nullable LocalDateTime startDateTime, @Nullable LocalDateTime endDateTime, @NotNull List<MAEntitlementGuestDetails> guests, @Nullable Integer usesAllowed, @Nullable MAEntitlementTypeModel type, @Nullable MAEntitlementReasonModel reason, @Nullable MAEntitlementTemporalState temporalState, @Nullable LocalDate returnStartDate, @Nullable LocalDate returnEndDate, boolean displayTimes, @Nullable List<MAEntitlementParkModel> includedParks, boolean hasMultipleParks, boolean hasMultipleExperiences, @Nullable MADLRDestinationDetailsModel dlrDestinationDetailsModel) {
        Intrinsics.checkNotNullParameter(facetsMap, "facetsMap");
        Intrinsics.checkNotNullParameter(guests, "guests");
        return new MAEntitlementDetails(parkFacility, experienceFacility, facetsMap, originalExperienceName, startDateTime, endDateTime, guests, usesAllowed, type, reason, temporalState, returnStartDate, returnEndDate, displayTimes, includedParks, hasMultipleParks, hasMultipleExperiences, dlrDestinationDetailsModel);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MAEntitlementDetails)) {
            return false;
        }
        MAEntitlementDetails mAEntitlementDetails = (MAEntitlementDetails) other;
        return Intrinsics.areEqual(this.parkFacility, mAEntitlementDetails.parkFacility) && Intrinsics.areEqual(this.experienceFacility, mAEntitlementDetails.experienceFacility) && Intrinsics.areEqual(this.facetsMap, mAEntitlementDetails.facetsMap) && Intrinsics.areEqual(this.originalExperienceName, mAEntitlementDetails.originalExperienceName) && Intrinsics.areEqual(this.startDateTime, mAEntitlementDetails.startDateTime) && Intrinsics.areEqual(this.endDateTime, mAEntitlementDetails.endDateTime) && Intrinsics.areEqual(this.guests, mAEntitlementDetails.guests) && Intrinsics.areEqual(this.usesAllowed, mAEntitlementDetails.usesAllowed) && this.type == mAEntitlementDetails.type && this.reason == mAEntitlementDetails.reason && Intrinsics.areEqual(this.temporalState, mAEntitlementDetails.temporalState) && Intrinsics.areEqual(this.returnStartDate, mAEntitlementDetails.returnStartDate) && Intrinsics.areEqual(this.returnEndDate, mAEntitlementDetails.returnEndDate) && this.displayTimes == mAEntitlementDetails.displayTimes && Intrinsics.areEqual(this.includedParks, mAEntitlementDetails.includedParks) && this.hasMultipleParks == mAEntitlementDetails.hasMultipleParks && this.hasMultipleExperiences == mAEntitlementDetails.hasMultipleExperiences && Intrinsics.areEqual(this.dlrDestinationDetailsModel, mAEntitlementDetails.dlrDestinationDetailsModel);
    }

    public final boolean getDisplayTimes() {
        return this.displayTimes;
    }

    @Nullable
    public final MADLRDestinationDetailsModel getDlrDestinationDetailsModel() {
        return this.dlrDestinationDetailsModel;
    }

    @Nullable
    public final LocalDateTime getEndDateTime() {
        return this.endDateTime;
    }

    @Nullable
    public final Facility getExperienceFacility() {
        return this.experienceFacility;
    }

    @NotNull
    public final Map<String, List<FacilityFacet>> getFacetsMap() {
        return this.facetsMap;
    }

    @NotNull
    public final List<MAEntitlementGuestDetails> getGuests() {
        return this.guests;
    }

    public final boolean getHasMultipleExperiences() {
        return this.hasMultipleExperiences;
    }

    public final boolean getHasMultipleParks() {
        return this.hasMultipleParks;
    }

    @Nullable
    public final List<MAEntitlementParkModel> getIncludedParks() {
        return this.includedParks;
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
    public final MAEntitlementReasonModel getReason() {
        return this.reason;
    }

    @Nullable
    public final LocalDate getReturnEndDate() {
        return this.returnEndDate;
    }

    @Nullable
    public final LocalDate getReturnStartDate() {
        return this.returnStartDate;
    }

    @Nullable
    public final LocalDateTime getStartDateTime() {
        return this.startDateTime;
    }

    @Nullable
    public final MAEntitlementTemporalState getTemporalState() {
        return this.temporalState;
    }

    @Nullable
    public final MAEntitlementTypeModel getType() {
        return this.type;
    }

    @Nullable
    public final Integer getUsesAllowed() {
        return this.usesAllowed;
    }

    public int hashCode() {
        Facility facility = this.parkFacility;
        int iHashCode = (facility == null ? 0 : facility.hashCode()) * 31;
        Facility facility2 = this.experienceFacility;
        int iHashCode2 = (((iHashCode + (facility2 == null ? 0 : facility2.hashCode())) * 31) + this.facetsMap.hashCode()) * 31;
        String str = this.originalExperienceName;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        LocalDateTime localDateTime = this.startDateTime;
        int iHashCode4 = (iHashCode3 + (localDateTime == null ? 0 : localDateTime.hashCode())) * 31;
        LocalDateTime localDateTime2 = this.endDateTime;
        int iHashCode5 = (((iHashCode4 + (localDateTime2 == null ? 0 : localDateTime2.hashCode())) * 31) + this.guests.hashCode()) * 31;
        Integer num = this.usesAllowed;
        int iHashCode6 = (iHashCode5 + (num == null ? 0 : num.hashCode())) * 31;
        MAEntitlementTypeModel mAEntitlementTypeModel = this.type;
        int iHashCode7 = (iHashCode6 + (mAEntitlementTypeModel == null ? 0 : mAEntitlementTypeModel.hashCode())) * 31;
        MAEntitlementReasonModel mAEntitlementReasonModel = this.reason;
        int iHashCode8 = (iHashCode7 + (mAEntitlementReasonModel == null ? 0 : mAEntitlementReasonModel.hashCode())) * 31;
        MAEntitlementTemporalState mAEntitlementTemporalState = this.temporalState;
        int iHashCode9 = (iHashCode8 + (mAEntitlementTemporalState == null ? 0 : mAEntitlementTemporalState.hashCode())) * 31;
        LocalDate localDate = this.returnStartDate;
        int iHashCode10 = (iHashCode9 + (localDate == null ? 0 : localDate.hashCode())) * 31;
        LocalDate localDate2 = this.returnEndDate;
        int iHashCode11 = (((iHashCode10 + (localDate2 == null ? 0 : localDate2.hashCode())) * 31) + Boolean.hashCode(this.displayTimes)) * 31;
        List<MAEntitlementParkModel> list = this.includedParks;
        int iHashCode12 = (((((iHashCode11 + (list == null ? 0 : list.hashCode())) * 31) + Boolean.hashCode(this.hasMultipleParks)) * 31) + Boolean.hashCode(this.hasMultipleExperiences)) * 31;
        MADLRDestinationDetailsModel mADLRDestinationDetailsModel = this.dlrDestinationDetailsModel;
        return iHashCode12 + (mADLRDestinationDetailsModel != null ? mADLRDestinationDetailsModel.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "MAEntitlementDetails(parkFacility=" + this.parkFacility + ", experienceFacility=" + this.experienceFacility + ", facetsMap=" + this.facetsMap + ", originalExperienceName=" + this.originalExperienceName + ", startDateTime=" + this.startDateTime + ", endDateTime=" + this.endDateTime + ", guests=" + this.guests + ", usesAllowed=" + this.usesAllowed + ", type=" + this.type + ", reason=" + this.reason + ", temporalState=" + this.temporalState + ", returnStartDate=" + this.returnStartDate + ", returnEndDate=" + this.returnEndDate + ", displayTimes=" + this.displayTimes + ", includedParks=" + this.includedParks + ", hasMultipleParks=" + this.hasMultipleParks + ", hasMultipleExperiences=" + this.hasMultipleExperiences + ", dlrDestinationDetailsModel=" + this.dlrDestinationDetailsModel + ")";
    }

    public /* synthetic */ MAEntitlementDetails(Facility facility, Facility facility2, Map map, String str, LocalDateTime localDateTime, LocalDateTime localDateTime2, List list, Integer num, MAEntitlementTypeModel mAEntitlementTypeModel, MAEntitlementReasonModel mAEntitlementReasonModel, MAEntitlementTemporalState mAEntitlementTemporalState, LocalDate localDate, LocalDate localDate2, boolean z, List list2, boolean z2, boolean z3, MADLRDestinationDetailsModel mADLRDestinationDetailsModel, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(facility, facility2, map, str, localDateTime, localDateTime2, list, num, mAEntitlementTypeModel, mAEntitlementReasonModel, mAEntitlementTemporalState, localDate, localDate2, z, list2, z2, z3, (i & 131072) != 0 ? null : mADLRDestinationDetailsModel);
    }
}
