package com.disney.wdpro.ma.detail.domain.repositories.redeem;

import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.itinerary_cache.model.contract.LineEntitlementDetailContract;
import com.disney.wdpro.ma.detail.domain.common.DlrGuestNameFormatter;
import com.disney.wdpro.ma.detail.domain.common.MAEntitlementTemporalState;
import com.disney.wdpro.ma.detail.domain.common.MAEntitlementTemporalStateKt;
import com.disney.wdpro.ma.detail.domain.repositories.content.PassDetailsContentAccessor;
import com.disney.wdpro.ma.detail.domain.repositories.details.domain.EntitlementGuestDetails;
import com.disney.wdpro.ma.detail.domain.repositories.details.mappers.DlrGuestToEntitlementGuestDetailsMapper;
import com.disney.wdpro.ma.detail.services.models.Entitlement;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.time.DateTimeFormatterPatterns;
import com.disney.wdpro.service.model.fastpass.FastPassSubtype;
import com.disney.wdpro.service.model.itinerary.Guest;
import com.disney.wdpro.service.model.line_entitlement.LineEntitlementKind;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ya0.o0;
import yn.l;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\f\u0018\u00002\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001B)\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJI\u0010\u0016\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0012\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u0015\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0018\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001bR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001cR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001dR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u001e¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/ma/detail/domain/repositories/redeem/MAItineraryRedemptionMapper;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/itinerary_cache/model/contract/LineEntitlementDetailContract;", "Lcom/disney/wdpro/ma/detail/domain/repositories/redeem/MARedemptionInfo;", "Lyn/l;", "facilityRepository", "Lcom/disney/wdpro/ma/detail/domain/common/DlrGuestNameFormatter;", "guestNameFormatter", "Lcom/disney/wdpro/ma/detail/domain/repositories/details/mappers/DlrGuestToEntitlementGuestDetailsMapper;", "dlrGuestToEntitlementGuestDetailsMapper", "Lcom/disney/wdpro/ma/detail/domain/repositories/content/PassDetailsContentAccessor;", "contentAccessor", "<init>", "(Lyn/l;Lcom/disney/wdpro/ma/detail/domain/common/DlrGuestNameFormatter;Lcom/disney/wdpro/ma/detail/domain/repositories/details/mappers/DlrGuestToEntitlementGuestDetailsMapper;Lcom/disney/wdpro/ma/detail/domain/repositories/content/PassDetailsContentAccessor;)V", "", "startDate", "startTime", "endDate", "endTime", "", "isDAS", "experienceEndsBeforeParkClose", "getArrivalDisplayText", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/Boolean;)Ljava/lang/String;", "input", "map", "(Lcom/disney/wdpro/itinerary_cache/model/contract/LineEntitlementDetailContract;)Lcom/disney/wdpro/ma/detail/domain/repositories/redeem/MARedemptionInfo;", "Lyn/l;", "Lcom/disney/wdpro/ma/detail/domain/common/DlrGuestNameFormatter;", "Lcom/disney/wdpro/ma/detail/domain/repositories/details/mappers/DlrGuestToEntitlementGuestDetailsMapper;", "Lcom/disney/wdpro/ma/detail/domain/repositories/content/PassDetailsContentAccessor;", "ma-detail-domain_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
@SourceDebugExtension({"SMAP\nMARedemptionRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MARedemptionRepository.kt\ncom/disney/wdpro/ma/detail/domain/repositories/redeem/MAItineraryRedemptionMapper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,216:1\n1761#2,3:217\n1563#2:220\n1634#2,2:221\n1761#2,3:223\n1636#2:226\n*S KotlinDebug\n*F\n+ 1 MARedemptionRepository.kt\ncom/disney/wdpro/ma/detail/domain/repositories/redeem/MAItineraryRedemptionMapper\n*L\n102#1:217,3\n104#1:220\n104#1:221,2\n117#1:223,3\n104#1:226\n*E\n"})
public final class MAItineraryRedemptionMapper implements ModelMapper<LineEntitlementDetailContract, MARedemptionInfo> {

    @NotNull
    private final PassDetailsContentAccessor contentAccessor;

    @NotNull
    private final DlrGuestToEntitlementGuestDetailsMapper dlrGuestToEntitlementGuestDetailsMapper;

    @NotNull
    private final l facilityRepository;

    @NotNull
    private final DlrGuestNameFormatter guestNameFormatter;

    @Metadata(k = 3, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[LineEntitlementKind.values().length];
            try {
                iArr[LineEntitlementKind.STANDARD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LineEntitlementKind.DAS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[LineEntitlementKind.FDS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[LineEntitlementKind.LRT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[LineEntitlementKind.RDS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[LineEntitlementKind.FLEX.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[LineEntitlementKind.RHB.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Inject
    public MAItineraryRedemptionMapper(@NotNull l lVar, @NotNull DlrGuestNameFormatter dlrGuestNameFormatter, @NotNull DlrGuestToEntitlementGuestDetailsMapper dlrGuestToEntitlementGuestDetailsMapper, @NotNull PassDetailsContentAccessor passDetailsContentAccessor) {
        Intrinsics.checkNotNullParameter(lVar, "facilityRepository");
        Intrinsics.checkNotNullParameter(dlrGuestNameFormatter, "guestNameFormatter");
        Intrinsics.checkNotNullParameter(dlrGuestToEntitlementGuestDetailsMapper, "dlrGuestToEntitlementGuestDetailsMapper");
        Intrinsics.checkNotNullParameter(passDetailsContentAccessor, "contentAccessor");
        this.facilityRepository = lVar;
        this.guestNameFormatter = dlrGuestNameFormatter;
        this.dlrGuestToEntitlementGuestDetailsMapper = dlrGuestToEntitlementGuestDetailsMapper;
        this.contentAccessor = passDetailsContentAccessor;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final String getArrivalDisplayText(String startDate, String startTime, String endDate, String endTime, boolean isDAS, Boolean experienceEndsBeforeParkClose) throws NoWhenBranchMatchedException {
        DateTimeFormatter dateTimeFormatterOfPattern = DateTimeFormatter.ofPattern("MMM d");
        DateTimeFormatter dateTimeFormatterOfPattern2 = DateTimeFormatter.ofPattern("MMM d, yyyy");
        MAEntitlementTemporalState entitlementTemporalState$ma_detail_domain_release = MAEntitlementTemporalState.INSTANCE.getEntitlementTemporalState$ma_detail_domain_release(startDate, startTime, endDate, endTime);
        if (entitlementTemporalState$ma_detail_domain_release instanceof MAEntitlementTemporalState.RangedStartTimeWithEndDate) {
            MAEntitlementTemporalState.RangedStartTimeWithEndDate rangedStartTimeWithEndDate = (MAEntitlementTemporalState.RangedStartTimeWithEndDate) entitlementTemporalState$ma_detail_domain_release;
            return rangedStartTimeWithEndDate.getStartDateTime().format(dateTimeFormatterOfPattern2) + " - " + rangedStartTimeWithEndDate.getEndDate().format(dateTimeFormatterOfPattern2);
        }
        if (entitlementTemporalState$ma_detail_domain_release instanceof MAEntitlementTemporalState.MultipleDatesWithTimes) {
            MAEntitlementTemporalState.MultipleDatesWithTimes multipleDatesWithTimes = (MAEntitlementTemporalState.MultipleDatesWithTimes) entitlementTemporalState$ma_detail_domain_release;
            return multipleDatesWithTimes.getStartDateTime().format(dateTimeFormatterOfPattern2) + " - " + multipleDatesWithTimes.getEndDateTime().format(dateTimeFormatterOfPattern2);
        }
        if (entitlementTemporalState$ma_detail_domain_release instanceof MAEntitlementTemporalState.MultipleDates) {
            MAEntitlementTemporalState.MultipleDates multipleDates = (MAEntitlementTemporalState.MultipleDates) entitlementTemporalState$ma_detail_domain_release;
            return multipleDates.getStartDate().format(dateTimeFormatterOfPattern2) + " - " + multipleDates.getEndDate().format(dateTimeFormatterOfPattern2);
        }
        if (entitlementTemporalState$ma_detail_domain_release instanceof MAEntitlementTemporalState.AllDay) {
            String str = ((MAEntitlementTemporalState.AllDay) entitlementTemporalState$ma_detail_domain_release).getDate().format(dateTimeFormatterOfPattern);
            Intrinsics.checkNotNull(str);
            return str;
        }
        if (entitlementTemporalState$ma_detail_domain_release instanceof MAEntitlementTemporalState.SingleDayStartTime) {
            String str2 = ((MAEntitlementTemporalState.SingleDayStartTime) entitlementTemporalState$ma_detail_domain_release).getStartDateTime().format(DateTimeFormatterPatterns.INSTANCE.getHourMinsAMPMPattern());
            Intrinsics.checkNotNull(str2);
            return str2;
        }
        if (!(entitlementTemporalState$ma_detail_domain_release instanceof MAEntitlementTemporalState.SingleDayTimeRange)) {
            if (!(entitlementTemporalState$ma_detail_domain_release instanceof MAEntitlementTemporalState.SingleDayStartTimeWithSameDayEndDate)) {
                if (Intrinsics.areEqual(entitlementTemporalState$ma_detail_domain_release, MAEntitlementTemporalState.UnknownTemporal.INSTANCE)) {
                    return "";
                }
                throw new NoWhenBranchMatchedException();
            }
            LocalDateTime startDateTime = ((MAEntitlementTemporalState.SingleDayStartTimeWithSameDayEndDate) entitlementTemporalState$ma_detail_domain_release).getStartDateTime();
            if (isDAS) {
                dateTimeFormatterOfPattern = DateTimeFormatterPatterns.INSTANCE.getHourMinsAMPMPattern();
            }
            String str3 = startDateTime.format(dateTimeFormatterOfPattern);
            Intrinsics.checkNotNull(str3);
            return str3;
        }
        if (!isDAS) {
            MAEntitlementTemporalState.SingleDayTimeRange singleDayTimeRange = (MAEntitlementTemporalState.SingleDayTimeRange) entitlementTemporalState$ma_detail_domain_release;
            LocalDateTime startDateTime2 = singleDayTimeRange.getStartDateTime();
            DateTimeFormatterPatterns dateTimeFormatterPatterns = DateTimeFormatterPatterns.INSTANCE;
            return startDateTime2.format(dateTimeFormatterPatterns.getHourMinsAMPMPattern()) + " - " + singleDayTimeRange.getEndDateTime().format(dateTimeFormatterPatterns.getHourMinsAMPMPattern());
        }
        if (!Intrinsics.areEqual(experienceEndsBeforeParkClose, Boolean.TRUE)) {
            return String.valueOf(((MAEntitlementTemporalState.SingleDayTimeRange) entitlementTemporalState$ma_detail_domain_release).getStartDateTime().format(DateTimeFormatterPatterns.INSTANCE.getHourMinsAMPMPattern()));
        }
        MAEntitlementTemporalState.SingleDayTimeRange singleDayTimeRange2 = (MAEntitlementTemporalState.SingleDayTimeRange) entitlementTemporalState$ma_detail_domain_release;
        LocalDateTime startDateTime3 = singleDayTimeRange2.getStartDateTime();
        DateTimeFormatterPatterns dateTimeFormatterPatterns2 = DateTimeFormatterPatterns.INSTANCE;
        return startDateTime3.format(dateTimeFormatterPatterns2.getHourMinsAMPMPattern()) + " - " + singleDayTimeRange2.getEndDateTime().format(dateTimeFormatterPatterns2.getHourMinsAMPMPattern());
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0077 A[EDGE_INSN: B:32:0x0077->B:33:0x0078 BREAK  A[LOOP:0: B:27:0x0063->B:117:?]] */
    @Nullable
    public MARedemptionInfo map(@NotNull LineEntitlementDetailContract input) {
        String facilityName;
        String detailImageUrl;
        boolean z;
        ArrayList arrayList;
        RedemptionEntitlementType redemptionEntitlementType;
        Facility.FacilityDataType type;
        String type2;
        String id;
        List listSplit$default;
        String str;
        Intrinsics.checkNotNullParameter(input, "input");
        String facilityId = input.getFacilityId();
        if (facilityId == null) {
            return null;
        }
        Facility facilityFindWithId = this.facilityRepository.findWithId(facilityId);
        Boolean multipleExperiences = input.getMultipleExperiences();
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(multipleExperiences, bool)) {
            facilityName = this.contentAccessor.getMultipleExperiencesText();
        } else {
            facilityName = input.getFacilityName();
            if (facilityName == null) {
                facilityName = "";
            }
        }
        String str2 = (Intrinsics.areEqual(input.getMultipleExperiences(), bool) || facilityFindWithId == null || (detailImageUrl = facilityFindWithId.getDetailImageUrl()) == null) ? "" : detailImageUrl;
        List guests = input.getGuests();
        if (guests == null) {
            z = false;
            break;
        }
        List list = guests;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z = false;
                    break;
                }
                if (((Guest) it.next()).isRedeemable()) {
                    z = true;
                    break;
                }
            }
        } else {
            z = false;
            break;
        }
        List<? extends Guest> guests2 = input.getGuests();
        if (guests2 != null) {
            List<EntitlementGuestDetails> listInvoke = this.dlrGuestToEntitlementGuestDetailsMapper.invoke(input, guests2);
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listInvoke, 10));
            for (EntitlementGuestDetails entitlementGuestDetails : listInvoke) {
                String guestId = entitlementGuestDetails.getGuestId();
                String fullName = this.guestNameFormatter.formatFullName(entitlementGuestDetails.getFirstName(), entitlementGuestDetails.getLastName(), entitlementGuestDetails.getActive(), entitlementGuestDetails.isRegistered() && input.getKind() == LineEntitlementKind.DAS, entitlementGuestDetails.getMepSerialNumber(), entitlementGuestDetails.getGuestId());
                List guests3 = input.getGuests();
                if (guests3 != null) {
                    List list2 = guests3;
                    if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                        Iterator it2 = list2.iterator();
                        while (it2.hasNext()) {
                            if (Entitlement.GuestType.INSTANCE.from(((Guest) it2.next()).getGuestType()) == Entitlement.GuestType.RESORT_GUEST) {
                                guestId = "RESORT-GUEST-ID:" + guestId;
                                break;
                            }
                        }
                    }
                }
                arrayList2.add(new MARedemptionGuest(guestId, new TextWithAccessibility(fullName, (String) null, 2, (DefaultConstructorMarker) null), z, entitlementGuestDetails.isRegistered()));
            }
            arrayList = arrayList2;
        } else {
            arrayList = null;
        }
        LineEntitlementKind kind = input.getKind();
        switch (kind == null ? -1 : WhenMappings.$EnumSwitchMapping$0[kind.ordinal()]) {
            case 1:
                redemptionEntitlementType = RedemptionEntitlementType.INDIVIDUAL;
                break;
            case 2:
                redemptionEntitlementType = RedemptionEntitlementType.DAS;
                break;
            case 3:
                redemptionEntitlementType = RedemptionEntitlementType.FDS;
                break;
            case 4:
                redemptionEntitlementType = RedemptionEntitlementType.LRT;
                break;
            case 5:
                redemptionEntitlementType = RedemptionEntitlementType.RDS;
                break;
            case 6:
                redemptionEntitlementType = RedemptionEntitlementType.FLEX;
                break;
            case 7:
                redemptionEntitlementType = RedemptionEntitlementType.RHB;
                break;
            default:
                redemptionEntitlementType = RedemptionEntitlementType.OTHER;
                break;
        }
        RedemptionEntitlementType redemptionEntitlementType2 = redemptionEntitlementType;
        if (arrayList == null || arrayList.isEmpty()) {
            throw new IllegalStateException("No guest info found for redemption from cache.");
        }
        TextWithAccessibility textWithAccessibility = new TextWithAccessibility(facilityName, (String) null, 2, (DefaultConstructorMarker) null);
        String location = input.getLocation();
        String str3 = location == null ? "" : location;
        String str4 = (facilityFindWithId == null || (id = facilityFindWithId.getId()) == null || (listSplit$default = StringsKt.split$default(id, new String[]{";"}, false, 0, 6, (Object) null)) == null || (str = (String) CollectionsKt.firstOrNull(listSplit$default)) == null) ? "" : str;
        String str5 = (facilityFindWithId == null || (type = facilityFindWithId.getType()) == null || (type2 = type.getType()) == null) ? "" : type2;
        String displayStartTime = input.getDisplayStartTime();
        LocalTime localTime = displayStartTime != null ? MAEntitlementTemporalStateKt.toLocalTime(displayStartTime) : null;
        String displayEndTime = input.getDisplayEndTime();
        return new MARedemptionInfo(redemptionEntitlementType2, textWithAccessibility, str3, str4, str5, localTime, displayEndTime != null ? MAEntitlementTemporalStateKt.toLocalTime(displayEndTime) : null, str2, getArrivalDisplayText(input.getDisplayStartDate(), input.getDisplayStartTime(), input.getDisplayEndDate(), input.getDisplayEndTime(), input.getSubType() == FastPassSubtype.DAS, input.getExperienceEndsBeforeParkClose()), arrayList);
    }
}
