package com.disney.wdpro.ma.detail.domain.repositories.details.domain;

import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.FacilityFacet;
import com.disney.wdpro.facility.model.Schedule;
import com.disney.wdpro.ma.detail.cms.dynamicdata.MADetailCMSLabelInfo;
import com.disney.wdpro.ma.detail.domain.common.MAEntitlementTemporalState;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ya0.o0;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\bS\b\u0086\b\u0018\u00002\u00020\u0001BÕ\u0002\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0018\u0010\u0005\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\b\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010 \u001a\u0004\u0018\u00010\u000f\u0012\u0006\u0010!\u001a\u00020\"\u0012\u000e\u0010#\u001a\n\u0012\u0004\u0012\u00020$\u0018\u00010\b\u0012\u0006\u0010%\u001a\u00020\"\u0012\u0006\u0010&\u001a\u00020\"\u0012\u000e\u0010'\u001a\n\u0012\u0004\u0012\u00020(\u0018\u00010\b\u0012\u001c\b\u0002\u0010)\u001a\u0016\u0012\u0004\u0012\u00020*\u0012\n\u0012\b\u0012\u0004\u0012\u00020(0\b\u0018\u00010\u0006\u0012\n\b\u0002\u0010+\u001a\u0004\u0018\u00010,\u0012\n\b\u0002\u0010-\u001a\u0004\u0018\u00010\"\u0012\n\b\u0002\u0010.\u001a\u0004\u0018\u00010/\u0012\n\b\u0002\u00100\u001a\u0004\u0018\u00010/¢\u0006\u0004\b1\u00102J\u000b\u0010`\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u001b\u0010b\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u0006HÆ\u0003J\u000b\u0010c\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010d\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u0010e\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u0010f\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u000f\u0010g\u001a\b\u0012\u0004\u0012\u00020\u00110\bHÆ\u0003J\u0010\u0010h\u001a\u0004\u0018\u00010\u0013HÆ\u0003¢\u0006\u0002\u0010BJ\u000b\u0010i\u001a\u0004\u0018\u00010\u0015HÆ\u0003J\u000b\u0010j\u001a\u0004\u0018\u00010\u0017HÆ\u0003J\u000b\u0010k\u001a\u0004\u0018\u00010\u0019HÆ\u0003J\u000b\u0010l\u001a\u0004\u0018\u00010\u001bHÆ\u0003J\u000b\u0010m\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u0010n\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u0010o\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u0010p\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u000b\u0010q\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\t\u0010r\u001a\u00020\"HÆ\u0003J\u0011\u0010s\u001a\n\u0012\u0004\u0012\u00020$\u0018\u00010\bHÆ\u0003J\t\u0010t\u001a\u00020\"HÆ\u0003J\t\u0010u\u001a\u00020\"HÆ\u0003J\u0011\u0010v\u001a\n\u0012\u0004\u0012\u00020(\u0018\u00010\bHÆ\u0003J\u001d\u0010w\u001a\u0016\u0012\u0004\u0012\u00020*\u0012\n\u0012\b\u0012\u0004\u0012\u00020(0\b\u0018\u00010\u0006HÆ\u0003J\u000b\u0010x\u001a\u0004\u0018\u00010,HÆ\u0003J\u0010\u0010y\u001a\u0004\u0018\u00010\"HÆ\u0003¢\u0006\u0002\u0010[J\u000b\u0010z\u001a\u0004\u0018\u00010/HÆ\u0003J\u000b\u0010{\u001a\u0004\u0018\u00010/HÆ\u0003J\u008a\u0003\u0010|\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u001a\b\u0002\u0010\u0005\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\b2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010!\u001a\u00020\"2\u0010\b\u0002\u0010#\u001a\n\u0012\u0004\u0012\u00020$\u0018\u00010\b2\b\b\u0002\u0010%\u001a\u00020\"2\b\b\u0002\u0010&\u001a\u00020\"2\u0010\b\u0002\u0010'\u001a\n\u0012\u0004\u0012\u00020(\u0018\u00010\b2\u001c\b\u0002\u0010)\u001a\u0016\u0012\u0004\u0012\u00020*\u0012\n\u0012\b\u0012\u0004\u0012\u00020(0\b\u0018\u00010\u00062\n\b\u0002\u0010+\u001a\u0004\u0018\u00010,2\n\b\u0002\u0010-\u001a\u0004\u0018\u00010\"2\n\b\u0002\u0010.\u001a\u0004\u0018\u00010/2\n\b\u0002\u00100\u001a\u0004\u0018\u00010/HÆ\u0001¢\u0006\u0002\u0010}J\u0013\u0010~\u001a\u00020\"2\b\u0010\u007f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\n\u0010\u0080\u0001\u001a\u00020\u0013HÖ\u0001J\n\u0010\u0081\u0001\u001a\u00020\u0007HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b3\u00104R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b5\u00104R#\u0010\u0005\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u0006¢\u0006\b\n\u0000\u001a\u0004\b6\u00107R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b8\u00109R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b:\u0010;R\u0013\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b<\u0010;R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b=\u0010>R\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\b¢\u0006\b\n\u0000\u001a\u0004\b?\u0010@R\u0015\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\n\n\u0002\u0010C\u001a\u0004\bA\u0010BR\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0015¢\u0006\b\n\u0000\u001a\u0004\bD\u0010ER\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0017¢\u0006\b\n\u0000\u001a\u0004\bF\u0010GR\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0019¢\u0006\b\n\u0000\u001a\u0004\bH\u0010IR\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u001b¢\u0006\b\n\u0000\u001a\u0004\bJ\u0010KR\u0013\u0010\u001c\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\bL\u0010;R\u0013\u0010\u001d\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\bM\u0010;R\u0013\u0010\u001e\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\bN\u0010;R\u0013\u0010\u001f\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\bO\u0010>R\u0013\u0010 \u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\bP\u0010>R\u0011\u0010!\u001a\u00020\"¢\u0006\b\n\u0000\u001a\u0004\bQ\u0010RR\u0019\u0010#\u001a\n\u0012\u0004\u0012\u00020$\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\bS\u0010@R\u0011\u0010%\u001a\u00020\"¢\u0006\b\n\u0000\u001a\u0004\bT\u0010RR\u0011\u0010&\u001a\u00020\"¢\u0006\b\n\u0000\u001a\u0004\bU\u0010RR\u0019\u0010'\u001a\n\u0012\u0004\u0012\u00020(\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\bV\u0010@R%\u0010)\u001a\u0016\u0012\u0004\u0012\u00020*\u0012\n\u0012\b\u0012\u0004\u0012\u00020(0\b\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\bW\u00107R\u0013\u0010+\u001a\u0004\u0018\u00010,¢\u0006\b\n\u0000\u001a\u0004\bX\u0010YR\u0015\u0010-\u001a\u0004\u0018\u00010\"¢\u0006\n\n\u0002\u0010\\\u001a\u0004\bZ\u0010[R\u0013\u0010.\u001a\u0004\u0018\u00010/¢\u0006\b\n\u0000\u001a\u0004\b]\u0010^R\u0013\u00100\u001a\u0004\u0018\u00010/¢\u0006\b\n\u0000\u001a\u0004\b_\u0010^¨\u0006\u0082\u0001"}, d2 = {"Lcom/disney/wdpro/ma/detail/domain/repositories/details/domain/EntitlementDetails;", "", "parkFacility", "Lcom/disney/wdpro/facility/model/Facility;", "experienceFacility", "facetsMap", "", "", "", "Lcom/disney/wdpro/facility/model/FacilityFacet;", "originalExperienceName", "startDateTime", "Ljava/time/LocalDateTime;", "endDateTime", "validOn", "Ljava/time/LocalDate;", "guests", "Lcom/disney/wdpro/ma/detail/domain/repositories/details/domain/EntitlementGuestDetails;", "usesAllowed", "", "type", "Lcom/disney/wdpro/ma/detail/domain/repositories/details/domain/EntitlementTypeModel;", "subType", "Lcom/disney/wdpro/ma/detail/domain/repositories/details/domain/EntitlementSubtypeModel;", "reason", "Lcom/disney/wdpro/ma/detail/domain/repositories/details/domain/EntitlementReasonModel;", "temporalState", "Lcom/disney/wdpro/ma/detail/domain/common/MAEntitlementTemporalState;", "showtime", "showStartTime", "showEndTime", "returnStartDate", "returnEndDate", "displayTimes", "", "includedParks", "Lcom/disney/wdpro/ma/detail/domain/repositories/details/domain/EntitlementParkModel;", "hasMultipleParks", "hasMultipleExperiences", "facilitySchedule", "Lcom/disney/wdpro/facility/model/Schedule;", "facilityScheduleByScheduleType", "Lcom/disney/wdpro/facility/model/Schedule$ScheduleType;", "dlrDestinationDetailsModel", "Lcom/disney/wdpro/ma/detail/domain/repositories/details/domain/DLRDestinationDetailsModel;", "experienceEndsBeforeParkClose", "showStartDateTime", "Ljava/util/Date;", "showEndDateTime", "<init>", "(Lcom/disney/wdpro/facility/model/Facility;Lcom/disney/wdpro/facility/model/Facility;Ljava/util/Map;Ljava/lang/String;Ljava/time/LocalDateTime;Ljava/time/LocalDateTime;Ljava/time/LocalDate;Ljava/util/List;Ljava/lang/Integer;Lcom/disney/wdpro/ma/detail/domain/repositories/details/domain/EntitlementTypeModel;Lcom/disney/wdpro/ma/detail/domain/repositories/details/domain/EntitlementSubtypeModel;Lcom/disney/wdpro/ma/detail/domain/repositories/details/domain/EntitlementReasonModel;Lcom/disney/wdpro/ma/detail/domain/common/MAEntitlementTemporalState;Ljava/time/LocalDateTime;Ljava/time/LocalDateTime;Ljava/time/LocalDateTime;Ljava/time/LocalDate;Ljava/time/LocalDate;ZLjava/util/List;ZZLjava/util/List;Ljava/util/Map;Lcom/disney/wdpro/ma/detail/domain/repositories/details/domain/DLRDestinationDetailsModel;Ljava/lang/Boolean;Ljava/util/Date;Ljava/util/Date;)V", "getParkFacility", "()Lcom/disney/wdpro/facility/model/Facility;", "getExperienceFacility", "getFacetsMap", "()Ljava/util/Map;", "getOriginalExperienceName", "()Ljava/lang/String;", "getStartDateTime", "()Ljava/time/LocalDateTime;", "getEndDateTime", "getValidOn", "()Ljava/time/LocalDate;", "getGuests", "()Ljava/util/List;", "getUsesAllowed", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getType", "()Lcom/disney/wdpro/ma/detail/domain/repositories/details/domain/EntitlementTypeModel;", "getSubType", "()Lcom/disney/wdpro/ma/detail/domain/repositories/details/domain/EntitlementSubtypeModel;", "getReason", "()Lcom/disney/wdpro/ma/detail/domain/repositories/details/domain/EntitlementReasonModel;", "getTemporalState", "()Lcom/disney/wdpro/ma/detail/domain/common/MAEntitlementTemporalState;", "getShowtime", "getShowStartTime", "getShowEndTime", "getReturnStartDate", "getReturnEndDate", "getDisplayTimes", "()Z", "getIncludedParks", "getHasMultipleParks", "getHasMultipleExperiences", "getFacilitySchedule", "getFacilityScheduleByScheduleType", "getDlrDestinationDetailsModel", "()Lcom/disney/wdpro/ma/detail/domain/repositories/details/domain/DLRDestinationDetailsModel;", "getExperienceEndsBeforeParkClose", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getShowStartDateTime", "()Ljava/util/Date;", "getShowEndDateTime", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "copy", "(Lcom/disney/wdpro/facility/model/Facility;Lcom/disney/wdpro/facility/model/Facility;Ljava/util/Map;Ljava/lang/String;Ljava/time/LocalDateTime;Ljava/time/LocalDateTime;Ljava/time/LocalDate;Ljava/util/List;Ljava/lang/Integer;Lcom/disney/wdpro/ma/detail/domain/repositories/details/domain/EntitlementTypeModel;Lcom/disney/wdpro/ma/detail/domain/repositories/details/domain/EntitlementSubtypeModel;Lcom/disney/wdpro/ma/detail/domain/repositories/details/domain/EntitlementReasonModel;Lcom/disney/wdpro/ma/detail/domain/common/MAEntitlementTemporalState;Ljava/time/LocalDateTime;Ljava/time/LocalDateTime;Ljava/time/LocalDateTime;Ljava/time/LocalDate;Ljava/time/LocalDate;ZLjava/util/List;ZZLjava/util/List;Ljava/util/Map;Lcom/disney/wdpro/ma/detail/domain/repositories/details/domain/DLRDestinationDetailsModel;Ljava/lang/Boolean;Ljava/util/Date;Ljava/util/Date;)Lcom/disney/wdpro/ma/detail/domain/repositories/details/domain/EntitlementDetails;", "equals", MADetailCMSLabelInfo.OTHER, "hashCode", "toString", "ma-detail-domain_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
public final /* data */ class EntitlementDetails {
    private final boolean displayTimes;

    @Nullable
    private final DLRDestinationDetailsModel dlrDestinationDetailsModel;

    @Nullable
    private final LocalDateTime endDateTime;

    @Nullable
    private final Boolean experienceEndsBeforeParkClose;

    @Nullable
    private final Facility experienceFacility;

    @NotNull
    private final Map<String, List<FacilityFacet>> facetsMap;

    @Nullable
    private final List<Schedule> facilitySchedule;

    @Nullable
    private final Map<Schedule.ScheduleType, List<Schedule>> facilityScheduleByScheduleType;

    @NotNull
    private final List<EntitlementGuestDetails> guests;
    private final boolean hasMultipleExperiences;
    private final boolean hasMultipleParks;

    @Nullable
    private final List<EntitlementParkModel> includedParks;

    @Nullable
    private final String originalExperienceName;

    @Nullable
    private final Facility parkFacility;

    @Nullable
    private final EntitlementReasonModel reason;

    @Nullable
    private final LocalDate returnEndDate;

    @Nullable
    private final LocalDate returnStartDate;

    @Nullable
    private final Date showEndDateTime;

    @Nullable
    private final LocalDateTime showEndTime;

    @Nullable
    private final Date showStartDateTime;

    @Nullable
    private final LocalDateTime showStartTime;

    @Nullable
    private final LocalDateTime showtime;

    @Nullable
    private final LocalDateTime startDateTime;

    @Nullable
    private final EntitlementSubtypeModel subType;

    @Nullable
    private final MAEntitlementTemporalState temporalState;

    @Nullable
    private final EntitlementTypeModel type;

    @Nullable
    private final Integer usesAllowed;

    @Nullable
    private final LocalDate validOn;

    /* JADX WARN: Multi-variable type inference failed */
    public EntitlementDetails(@Nullable Facility facility, @Nullable Facility facility2, @NotNull Map<String, ? extends List<FacilityFacet>> map, @Nullable String str, @Nullable LocalDateTime localDateTime, @Nullable LocalDateTime localDateTime2, @Nullable LocalDate localDate, @NotNull List<EntitlementGuestDetails> list, @Nullable Integer num, @Nullable EntitlementTypeModel entitlementTypeModel, @Nullable EntitlementSubtypeModel entitlementSubtypeModel, @Nullable EntitlementReasonModel entitlementReasonModel, @Nullable MAEntitlementTemporalState mAEntitlementTemporalState, @Nullable LocalDateTime localDateTime3, @Nullable LocalDateTime localDateTime4, @Nullable LocalDateTime localDateTime5, @Nullable LocalDate localDate2, @Nullable LocalDate localDate3, boolean z, @Nullable List<EntitlementParkModel> list2, boolean z2, boolean z3, @Nullable List<Schedule> list3, @Nullable Map<Schedule.ScheduleType, ? extends List<Schedule>> map2, @Nullable DLRDestinationDetailsModel dLRDestinationDetailsModel, @Nullable Boolean bool, @Nullable Date date, @Nullable Date date2) {
        Intrinsics.checkNotNullParameter(map, "facetsMap");
        Intrinsics.checkNotNullParameter(list, "guests");
        this.parkFacility = facility;
        this.experienceFacility = facility2;
        this.facetsMap = map;
        this.originalExperienceName = str;
        this.startDateTime = localDateTime;
        this.endDateTime = localDateTime2;
        this.validOn = localDate;
        this.guests = list;
        this.usesAllowed = num;
        this.type = entitlementTypeModel;
        this.subType = entitlementSubtypeModel;
        this.reason = entitlementReasonModel;
        this.temporalState = mAEntitlementTemporalState;
        this.showtime = localDateTime3;
        this.showStartTime = localDateTime4;
        this.showEndTime = localDateTime5;
        this.returnStartDate = localDate2;
        this.returnEndDate = localDate3;
        this.displayTimes = z;
        this.includedParks = list2;
        this.hasMultipleParks = z2;
        this.hasMultipleExperiences = z3;
        this.facilitySchedule = list3;
        this.facilityScheduleByScheduleType = map2;
        this.dlrDestinationDetailsModel = dLRDestinationDetailsModel;
        this.experienceEndsBeforeParkClose = bool;
        this.showStartDateTime = date;
        this.showEndDateTime = date2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ EntitlementDetails copy$default(EntitlementDetails entitlementDetails, Facility facility, Facility facility2, Map map, String str, LocalDateTime localDateTime, LocalDateTime localDateTime2, LocalDate localDate, List list, Integer num, EntitlementTypeModel entitlementTypeModel, EntitlementSubtypeModel entitlementSubtypeModel, EntitlementReasonModel entitlementReasonModel, MAEntitlementTemporalState mAEntitlementTemporalState, LocalDateTime localDateTime3, LocalDateTime localDateTime4, LocalDateTime localDateTime5, LocalDate localDate2, LocalDate localDate3, boolean z, List list2, boolean z2, boolean z3, List list3, Map map2, DLRDestinationDetailsModel dLRDestinationDetailsModel, Boolean bool, Date date, Date date2, int i, Object obj) {
        Date date3;
        Date date4;
        Facility facility3 = (i & 1) != 0 ? entitlementDetails.parkFacility : facility;
        Facility facility4 = (i & 2) != 0 ? entitlementDetails.experienceFacility : facility2;
        Map map3 = (i & 4) != 0 ? entitlementDetails.facetsMap : map;
        String str2 = (i & 8) != 0 ? entitlementDetails.originalExperienceName : str;
        LocalDateTime localDateTime6 = (i & 16) != 0 ? entitlementDetails.startDateTime : localDateTime;
        LocalDateTime localDateTime7 = (i & 32) != 0 ? entitlementDetails.endDateTime : localDateTime2;
        LocalDate localDate4 = (i & 64) != 0 ? entitlementDetails.validOn : localDate;
        List list4 = (i & 128) != 0 ? entitlementDetails.guests : list;
        Integer num2 = (i & 256) != 0 ? entitlementDetails.usesAllowed : num;
        EntitlementTypeModel entitlementTypeModel2 = (i & 512) != 0 ? entitlementDetails.type : entitlementTypeModel;
        EntitlementSubtypeModel entitlementSubtypeModel2 = (i & 1024) != 0 ? entitlementDetails.subType : entitlementSubtypeModel;
        EntitlementReasonModel entitlementReasonModel2 = (i & 2048) != 0 ? entitlementDetails.reason : entitlementReasonModel;
        MAEntitlementTemporalState mAEntitlementTemporalState2 = (i & 4096) != 0 ? entitlementDetails.temporalState : mAEntitlementTemporalState;
        LocalDateTime localDateTime8 = (i & 8192) != 0 ? entitlementDetails.showtime : localDateTime3;
        Facility facility5 = facility3;
        LocalDateTime localDateTime9 = (i & 16384) != 0 ? entitlementDetails.showStartTime : localDateTime4;
        LocalDateTime localDateTime10 = (i & 32768) != 0 ? entitlementDetails.showEndTime : localDateTime5;
        LocalDate localDate5 = (i & 65536) != 0 ? entitlementDetails.returnStartDate : localDate2;
        LocalDate localDate6 = (i & 131072) != 0 ? entitlementDetails.returnEndDate : localDate3;
        boolean z4 = (i & 262144) != 0 ? entitlementDetails.displayTimes : z;
        List list5 = (i & 524288) != 0 ? entitlementDetails.includedParks : list2;
        boolean z5 = (i & 1048576) != 0 ? entitlementDetails.hasMultipleParks : z2;
        boolean z6 = (i & 2097152) != 0 ? entitlementDetails.hasMultipleExperiences : z3;
        List list6 = (i & 4194304) != 0 ? entitlementDetails.facilitySchedule : list3;
        Map map4 = (i & 8388608) != 0 ? entitlementDetails.facilityScheduleByScheduleType : map2;
        DLRDestinationDetailsModel dLRDestinationDetailsModel2 = (i & 16777216) != 0 ? entitlementDetails.dlrDestinationDetailsModel : dLRDestinationDetailsModel;
        Boolean bool2 = (i & 33554432) != 0 ? entitlementDetails.experienceEndsBeforeParkClose : bool;
        Date date5 = (i & 67108864) != 0 ? entitlementDetails.showStartDateTime : date;
        if ((i & 134217728) != 0) {
            date4 = date5;
            date3 = entitlementDetails.showEndDateTime;
        } else {
            date3 = date2;
            date4 = date5;
        }
        return entitlementDetails.copy(facility5, facility4, map3, str2, localDateTime6, localDateTime7, localDate4, list4, num2, entitlementTypeModel2, entitlementSubtypeModel2, entitlementReasonModel2, mAEntitlementTemporalState2, localDateTime8, localDateTime9, localDateTime10, localDate5, localDate6, z4, list5, z5, z6, list6, map4, dLRDestinationDetailsModel2, bool2, date4, date3);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Facility getParkFacility() {
        return this.parkFacility;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final EntitlementTypeModel getType() {
        return this.type;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final EntitlementSubtypeModel getSubType() {
        return this.subType;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final EntitlementReasonModel getReason() {
        return this.reason;
    }

    @Nullable
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final MAEntitlementTemporalState getTemporalState() {
        return this.temporalState;
    }

    @Nullable
    /* JADX INFO: renamed from: component14, reason: from getter */
    public final LocalDateTime getShowtime() {
        return this.showtime;
    }

    @Nullable
    /* JADX INFO: renamed from: component15, reason: from getter */
    public final LocalDateTime getShowStartTime() {
        return this.showStartTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component16, reason: from getter */
    public final LocalDateTime getShowEndTime() {
        return this.showEndTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component17, reason: from getter */
    public final LocalDate getReturnStartDate() {
        return this.returnStartDate;
    }

    @Nullable
    /* JADX INFO: renamed from: component18, reason: from getter */
    public final LocalDate getReturnEndDate() {
        return this.returnEndDate;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final boolean getDisplayTimes() {
        return this.displayTimes;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Facility getExperienceFacility() {
        return this.experienceFacility;
    }

    @Nullable
    public final List<EntitlementParkModel> component20() {
        return this.includedParks;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final boolean getHasMultipleParks() {
        return this.hasMultipleParks;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final boolean getHasMultipleExperiences() {
        return this.hasMultipleExperiences;
    }

    @Nullable
    public final List<Schedule> component23() {
        return this.facilitySchedule;
    }

    @Nullable
    public final Map<Schedule.ScheduleType, List<Schedule>> component24() {
        return this.facilityScheduleByScheduleType;
    }

    @Nullable
    /* JADX INFO: renamed from: component25, reason: from getter */
    public final DLRDestinationDetailsModel getDlrDestinationDetailsModel() {
        return this.dlrDestinationDetailsModel;
    }

    @Nullable
    /* JADX INFO: renamed from: component26, reason: from getter */
    public final Boolean getExperienceEndsBeforeParkClose() {
        return this.experienceEndsBeforeParkClose;
    }

    @Nullable
    /* JADX INFO: renamed from: component27, reason: from getter */
    public final Date getShowStartDateTime() {
        return this.showStartDateTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component28, reason: from getter */
    public final Date getShowEndDateTime() {
        return this.showEndDateTime;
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

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final LocalDate getValidOn() {
        return this.validOn;
    }

    @NotNull
    public final List<EntitlementGuestDetails> component8() {
        return this.guests;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Integer getUsesAllowed() {
        return this.usesAllowed;
    }

    @NotNull
    public final EntitlementDetails copy(@Nullable Facility parkFacility, @Nullable Facility experienceFacility, @NotNull Map<String, ? extends List<FacilityFacet>> facetsMap, @Nullable String originalExperienceName, @Nullable LocalDateTime startDateTime, @Nullable LocalDateTime endDateTime, @Nullable LocalDate validOn, @NotNull List<EntitlementGuestDetails> guests, @Nullable Integer usesAllowed, @Nullable EntitlementTypeModel type, @Nullable EntitlementSubtypeModel subType, @Nullable EntitlementReasonModel reason, @Nullable MAEntitlementTemporalState temporalState, @Nullable LocalDateTime showtime, @Nullable LocalDateTime showStartTime, @Nullable LocalDateTime showEndTime, @Nullable LocalDate returnStartDate, @Nullable LocalDate returnEndDate, boolean displayTimes, @Nullable List<EntitlementParkModel> includedParks, boolean hasMultipleParks, boolean hasMultipleExperiences, @Nullable List<Schedule> facilitySchedule, @Nullable Map<Schedule.ScheduleType, ? extends List<Schedule>> facilityScheduleByScheduleType, @Nullable DLRDestinationDetailsModel dlrDestinationDetailsModel, @Nullable Boolean experienceEndsBeforeParkClose, @Nullable Date showStartDateTime, @Nullable Date showEndDateTime) {
        Intrinsics.checkNotNullParameter(facetsMap, "facetsMap");
        Intrinsics.checkNotNullParameter(guests, "guests");
        return new EntitlementDetails(parkFacility, experienceFacility, facetsMap, originalExperienceName, startDateTime, endDateTime, validOn, guests, usesAllowed, type, subType, reason, temporalState, showtime, showStartTime, showEndTime, returnStartDate, returnEndDate, displayTimes, includedParks, hasMultipleParks, hasMultipleExperiences, facilitySchedule, facilityScheduleByScheduleType, dlrDestinationDetailsModel, experienceEndsBeforeParkClose, showStartDateTime, showEndDateTime);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EntitlementDetails)) {
            return false;
        }
        EntitlementDetails entitlementDetails = (EntitlementDetails) other;
        return Intrinsics.areEqual(this.parkFacility, entitlementDetails.parkFacility) && Intrinsics.areEqual(this.experienceFacility, entitlementDetails.experienceFacility) && Intrinsics.areEqual(this.facetsMap, entitlementDetails.facetsMap) && Intrinsics.areEqual(this.originalExperienceName, entitlementDetails.originalExperienceName) && Intrinsics.areEqual(this.startDateTime, entitlementDetails.startDateTime) && Intrinsics.areEqual(this.endDateTime, entitlementDetails.endDateTime) && Intrinsics.areEqual(this.validOn, entitlementDetails.validOn) && Intrinsics.areEqual(this.guests, entitlementDetails.guests) && Intrinsics.areEqual(this.usesAllowed, entitlementDetails.usesAllowed) && this.type == entitlementDetails.type && this.subType == entitlementDetails.subType && this.reason == entitlementDetails.reason && Intrinsics.areEqual(this.temporalState, entitlementDetails.temporalState) && Intrinsics.areEqual(this.showtime, entitlementDetails.showtime) && Intrinsics.areEqual(this.showStartTime, entitlementDetails.showStartTime) && Intrinsics.areEqual(this.showEndTime, entitlementDetails.showEndTime) && Intrinsics.areEqual(this.returnStartDate, entitlementDetails.returnStartDate) && Intrinsics.areEqual(this.returnEndDate, entitlementDetails.returnEndDate) && this.displayTimes == entitlementDetails.displayTimes && Intrinsics.areEqual(this.includedParks, entitlementDetails.includedParks) && this.hasMultipleParks == entitlementDetails.hasMultipleParks && this.hasMultipleExperiences == entitlementDetails.hasMultipleExperiences && Intrinsics.areEqual(this.facilitySchedule, entitlementDetails.facilitySchedule) && Intrinsics.areEqual(this.facilityScheduleByScheduleType, entitlementDetails.facilityScheduleByScheduleType) && Intrinsics.areEqual(this.dlrDestinationDetailsModel, entitlementDetails.dlrDestinationDetailsModel) && Intrinsics.areEqual(this.experienceEndsBeforeParkClose, entitlementDetails.experienceEndsBeforeParkClose) && Intrinsics.areEqual(this.showStartDateTime, entitlementDetails.showStartDateTime) && Intrinsics.areEqual(this.showEndDateTime, entitlementDetails.showEndDateTime);
    }

    public final boolean getDisplayTimes() {
        return this.displayTimes;
    }

    @Nullable
    public final DLRDestinationDetailsModel getDlrDestinationDetailsModel() {
        return this.dlrDestinationDetailsModel;
    }

    @Nullable
    public final LocalDateTime getEndDateTime() {
        return this.endDateTime;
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
    public final Map<String, List<FacilityFacet>> getFacetsMap() {
        return this.facetsMap;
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
    public final List<EntitlementParkModel> getIncludedParks() {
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
    public final EntitlementReasonModel getReason() {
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
    public final LocalDateTime getShowtime() {
        return this.showtime;
    }

    @Nullable
    public final LocalDateTime getStartDateTime() {
        return this.startDateTime;
    }

    @Nullable
    public final EntitlementSubtypeModel getSubType() {
        return this.subType;
    }

    @Nullable
    public final MAEntitlementTemporalState getTemporalState() {
        return this.temporalState;
    }

    @Nullable
    public final EntitlementTypeModel getType() {
        return this.type;
    }

    @Nullable
    public final Integer getUsesAllowed() {
        return this.usesAllowed;
    }

    @Nullable
    public final LocalDate getValidOn() {
        return this.validOn;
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
        int iHashCode5 = (iHashCode4 + (localDateTime2 == null ? 0 : localDateTime2.hashCode())) * 31;
        LocalDate localDate = this.validOn;
        int iHashCode6 = (((iHashCode5 + (localDate == null ? 0 : localDate.hashCode())) * 31) + this.guests.hashCode()) * 31;
        Integer num = this.usesAllowed;
        int iHashCode7 = (iHashCode6 + (num == null ? 0 : num.hashCode())) * 31;
        EntitlementTypeModel entitlementTypeModel = this.type;
        int iHashCode8 = (iHashCode7 + (entitlementTypeModel == null ? 0 : entitlementTypeModel.hashCode())) * 31;
        EntitlementSubtypeModel entitlementSubtypeModel = this.subType;
        int iHashCode9 = (iHashCode8 + (entitlementSubtypeModel == null ? 0 : entitlementSubtypeModel.hashCode())) * 31;
        EntitlementReasonModel entitlementReasonModel = this.reason;
        int iHashCode10 = (iHashCode9 + (entitlementReasonModel == null ? 0 : entitlementReasonModel.hashCode())) * 31;
        MAEntitlementTemporalState mAEntitlementTemporalState = this.temporalState;
        int iHashCode11 = (iHashCode10 + (mAEntitlementTemporalState == null ? 0 : mAEntitlementTemporalState.hashCode())) * 31;
        LocalDateTime localDateTime3 = this.showtime;
        int iHashCode12 = (iHashCode11 + (localDateTime3 == null ? 0 : localDateTime3.hashCode())) * 31;
        LocalDateTime localDateTime4 = this.showStartTime;
        int iHashCode13 = (iHashCode12 + (localDateTime4 == null ? 0 : localDateTime4.hashCode())) * 31;
        LocalDateTime localDateTime5 = this.showEndTime;
        int iHashCode14 = (iHashCode13 + (localDateTime5 == null ? 0 : localDateTime5.hashCode())) * 31;
        LocalDate localDate2 = this.returnStartDate;
        int iHashCode15 = (iHashCode14 + (localDate2 == null ? 0 : localDate2.hashCode())) * 31;
        LocalDate localDate3 = this.returnEndDate;
        int iHashCode16 = (((iHashCode15 + (localDate3 == null ? 0 : localDate3.hashCode())) * 31) + Boolean.hashCode(this.displayTimes)) * 31;
        List<EntitlementParkModel> list = this.includedParks;
        int iHashCode17 = (((((iHashCode16 + (list == null ? 0 : list.hashCode())) * 31) + Boolean.hashCode(this.hasMultipleParks)) * 31) + Boolean.hashCode(this.hasMultipleExperiences)) * 31;
        List<Schedule> list2 = this.facilitySchedule;
        int iHashCode18 = (iHashCode17 + (list2 == null ? 0 : list2.hashCode())) * 31;
        Map<Schedule.ScheduleType, List<Schedule>> map = this.facilityScheduleByScheduleType;
        int iHashCode19 = (iHashCode18 + (map == null ? 0 : map.hashCode())) * 31;
        DLRDestinationDetailsModel dLRDestinationDetailsModel = this.dlrDestinationDetailsModel;
        int iHashCode20 = (iHashCode19 + (dLRDestinationDetailsModel == null ? 0 : dLRDestinationDetailsModel.hashCode())) * 31;
        Boolean bool = this.experienceEndsBeforeParkClose;
        int iHashCode21 = (iHashCode20 + (bool == null ? 0 : bool.hashCode())) * 31;
        Date date = this.showStartDateTime;
        int iHashCode22 = (iHashCode21 + (date == null ? 0 : date.hashCode())) * 31;
        Date date2 = this.showEndDateTime;
        return iHashCode22 + (date2 != null ? date2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "EntitlementDetails(parkFacility=" + this.parkFacility + ", experienceFacility=" + this.experienceFacility + ", facetsMap=" + this.facetsMap + ", originalExperienceName=" + this.originalExperienceName + ", startDateTime=" + this.startDateTime + ", endDateTime=" + this.endDateTime + ", validOn=" + this.validOn + ", guests=" + this.guests + ", usesAllowed=" + this.usesAllowed + ", type=" + this.type + ", subType=" + this.subType + ", reason=" + this.reason + ", temporalState=" + this.temporalState + ", showtime=" + this.showtime + ", showStartTime=" + this.showStartTime + ", showEndTime=" + this.showEndTime + ", returnStartDate=" + this.returnStartDate + ", returnEndDate=" + this.returnEndDate + ", displayTimes=" + this.displayTimes + ", includedParks=" + this.includedParks + ", hasMultipleParks=" + this.hasMultipleParks + ", hasMultipleExperiences=" + this.hasMultipleExperiences + ", facilitySchedule=" + this.facilitySchedule + ", facilityScheduleByScheduleType=" + this.facilityScheduleByScheduleType + ", dlrDestinationDetailsModel=" + this.dlrDestinationDetailsModel + ", experienceEndsBeforeParkClose=" + this.experienceEndsBeforeParkClose + ", showStartDateTime=" + this.showStartDateTime + ", showEndDateTime=" + this.showEndDateTime + ")";
    }

    public /* synthetic */ EntitlementDetails(Facility facility, Facility facility2, Map map, String str, LocalDateTime localDateTime, LocalDateTime localDateTime2, LocalDate localDate, List list, Integer num, EntitlementTypeModel entitlementTypeModel, EntitlementSubtypeModel entitlementSubtypeModel, EntitlementReasonModel entitlementReasonModel, MAEntitlementTemporalState mAEntitlementTemporalState, LocalDateTime localDateTime3, LocalDateTime localDateTime4, LocalDateTime localDateTime5, LocalDate localDate2, LocalDate localDate3, boolean z, List list2, boolean z2, boolean z3, List list3, Map map2, DLRDestinationDetailsModel dLRDestinationDetailsModel, Boolean bool, Date date, Date date2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(facility, facility2, map, str, localDateTime, localDateTime2, localDate, list, num, entitlementTypeModel, entitlementSubtypeModel, entitlementReasonModel, mAEntitlementTemporalState, localDateTime3, localDateTime4, localDateTime5, localDate2, localDate3, z, list2, z2, z3, list3, (i & 8388608) != 0 ? null : map2, (i & 16777216) != 0 ? null : dLRDestinationDetailsModel, (i & 33554432) != 0 ? null : bool, (i & 67108864) != 0 ? null : date, (i & 134217728) != 0 ? null : date2);
    }
}
