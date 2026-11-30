package com.disney.wdpro.ma.detail.domain.repositories.details.mappers;

import com.disney.wdpro.facility.model.Avatar;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.FacilityFacet;
import com.disney.wdpro.ma.detail.domain.common.MAEntitlementTemporalState;
import com.disney.wdpro.ma.detail.domain.repositories.details.domain.EntitlementDetailModelsKt;
import com.disney.wdpro.ma.detail.domain.repositories.details.domain.EntitlementDetails;
import com.disney.wdpro.ma.detail.domain.repositories.details.domain.EntitlementGuestDetails;
import com.disney.wdpro.ma.detail.domain.repositories.details.domain.EntitlementParkModel;
import com.disney.wdpro.ma.detail.domain.repositories.details.domain.EntitlementReasonModel;
import com.disney.wdpro.ma.detail.domain.repositories.details.domain.EntitlementSubtypeModel;
import com.disney.wdpro.ma.detail.domain.repositories.details.domain.EntitlementTypeModel;
import com.disney.wdpro.ma.detail.services.models.Entitlement;
import com.disney.wdpro.ma.detail.services.models.EntitlementPark;
import com.disney.wdpro.ma.detail.services.models.GuestResponse;
import com.disney.wdpro.ma.detail.services.models.SingleEntitlementResponse;
import com.disney.wdpro.ma.support.core.extensions.StringExtensionsKt;
import com.disney.wdpro.ma.support.core.result.ResultKt;
import com.disney.wdpro.ma.support.time.DateTimeFormatterPatterns;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import ya0.o0;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0086\u0002J\u001c\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u000f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u000fH\u0002J \u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u000f2\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u000fH\u0002J\u0010\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\u0010\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fH\u0002J\u0010\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/disney/wdpro/ma/detail/domain/repositories/details/mappers/SingleEntitlementGuestsResponseToEntitlementDetailsMapper;", "", "entitlementGuestAvatarMapper", "Lcom/disney/wdpro/ma/detail/domain/repositories/details/mappers/EntitlementGuestAvatarMapper;", "entitlementFacilityHelper", "Lcom/disney/wdpro/ma/detail/domain/repositories/details/mappers/EntitlementFacilityHelper;", "<init>", "(Lcom/disney/wdpro/ma/detail/domain/repositories/details/mappers/EntitlementGuestAvatarMapper;Lcom/disney/wdpro/ma/detail/domain/repositories/details/mappers/EntitlementFacilityHelper;)V", "invoke", "Lcom/disney/wdpro/ma/detail/domain/repositories/details/domain/EntitlementDetails;", "entitlementsResponse", "Lcom/disney/wdpro/ma/detail/services/models/SingleEntitlementResponse;", "guestsResponse", "Lcom/disney/wdpro/ma/detail/services/models/GuestResponse;", "avatars", "", "Lcom/disney/wdpro/facility/model/Avatar;", "getSortedGuests", "Lcom/disney/wdpro/ma/detail/domain/repositories/details/domain/EntitlementGuestDetails;", "guests", "getEntitlementParkModel", "Lcom/disney/wdpro/ma/detail/domain/repositories/details/domain/EntitlementParkModel;", "includedParks", "Lcom/disney/wdpro/ma/detail/services/models/EntitlementPark;", "getEntitlementReasonModel", "Lcom/disney/wdpro/ma/detail/domain/repositories/details/domain/EntitlementReasonModel;", "reason", "Lcom/disney/wdpro/ma/detail/services/models/Entitlement$Reason;", "getEntitlementSubtypeModel", "Lcom/disney/wdpro/ma/detail/domain/repositories/details/domain/EntitlementSubtypeModel;", "subType", "Lcom/disney/wdpro/ma/detail/services/models/Entitlement$SubType;", "getEntitlementTypeModel", "Lcom/disney/wdpro/ma/detail/domain/repositories/details/domain/EntitlementTypeModel;", "type", "Lcom/disney/wdpro/ma/detail/services/models/Entitlement$EntitlementType;", "ma-detail-domain_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
@SourceDebugExtension({"SMAP\nSingleEntitlementGuestsResponseToEntitlementDetailsMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SingleEntitlementGuestsResponseToEntitlementDetailsMapper.kt\ncom/disney/wdpro/ma/detail/domain/repositories/details/mappers/SingleEntitlementGuestsResponseToEntitlementDetailsMapper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,178:1\n1#2:179\n1563#3:180\n1634#3,3:181\n*S KotlinDebug\n*F\n+ 1 SingleEntitlementGuestsResponseToEntitlementDetailsMapper.kt\ncom/disney/wdpro/ma/detail/domain/repositories/details/mappers/SingleEntitlementGuestsResponseToEntitlementDetailsMapper\n*L\n148#1:180\n148#1:181,3\n*E\n"})
public final class SingleEntitlementGuestsResponseToEntitlementDetailsMapper {

    @NotNull
    private final EntitlementFacilityHelper entitlementFacilityHelper;

    @NotNull
    private final EntitlementGuestAvatarMapper entitlementGuestAvatarMapper;

    @Metadata(k = 3, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;

        static {
            int[] iArr = new int[Entitlement.Reason.values().length];
            try {
                iArr[Entitlement.Reason.ACCESSIBILITY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Entitlement.Reason.ADVANCED_ACCESSIBILITY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Entitlement.Reason.NOT_FOUND.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[Entitlement.SubType.values().length];
            try {
                iArr2[Entitlement.SubType.NOI_COMP.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[Entitlement.SubType.NON_COMP.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[Entitlement.SubType.GENIE.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[Entitlement.SubType.ULTIMATE.ordinal()] = 4;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[Entitlement.SubType.NOT_FOUND.ordinal()] = 5;
            } catch (NoSuchFieldError unused8) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[Entitlement.EntitlementType.values().length];
            try {
                iArr3[Entitlement.EntitlementType.NON_STANDARD_INVENTORY.ordinal()] = 1;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr3[Entitlement.EntitlementType.NON_STANDARD_NON_INVENTORY.ordinal()] = 2;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr3[Entitlement.EntitlementType.STANDARD.ordinal()] = 3;
            } catch (NoSuchFieldError unused11) {
            }
            $EnumSwitchMapping$2 = iArr3;
        }
    }

    @Inject
    public SingleEntitlementGuestsResponseToEntitlementDetailsMapper(@NotNull EntitlementGuestAvatarMapper entitlementGuestAvatarMapper, @NotNull EntitlementFacilityHelper entitlementFacilityHelper) {
        Intrinsics.checkNotNullParameter(entitlementGuestAvatarMapper, "entitlementGuestAvatarMapper");
        Intrinsics.checkNotNullParameter(entitlementFacilityHelper, "entitlementFacilityHelper");
        this.entitlementGuestAvatarMapper = entitlementGuestAvatarMapper;
        this.entitlementFacilityHelper = entitlementFacilityHelper;
    }

    private final List<EntitlementParkModel> getEntitlementParkModel(List<EntitlementPark> includedParks) {
        if (includedParks == null) {
            return null;
        }
        List<EntitlementPark> list = includedParks;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (EntitlementPark entitlementPark : list) {
            arrayList.add(new EntitlementParkModel(entitlementPark.getId(), entitlementPark.getIncludedExperienceIds(), entitlementPark.getExcludedExperienceIds()));
        }
        return arrayList;
    }

    private final EntitlementReasonModel getEntitlementReasonModel(Entitlement.Reason reason) {
        int i = WhenMappings.$EnumSwitchMapping$0[reason.ordinal()];
        if (i == 1) {
            return EntitlementReasonModel.ACCESSIBILITY;
        }
        if (i != 2) {
            return i != 3 ? EntitlementReasonModel.NOT_FOUND : EntitlementReasonModel.NOT_FOUND;
        }
        return EntitlementReasonModel.ADVANCED_ACCESSIBILITY;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final EntitlementSubtypeModel getEntitlementSubtypeModel(Entitlement.SubType subType) throws NoWhenBranchMatchedException {
        int i = WhenMappings.$EnumSwitchMapping$1[subType.ordinal()];
        if (i == 1) {
            return EntitlementSubtypeModel.NOI_COMP;
        }
        if (i == 2) {
            return EntitlementSubtypeModel.NON_COMP;
        }
        if (i == 3) {
            return EntitlementSubtypeModel.GENIE;
        }
        if (i == 4) {
            return EntitlementSubtypeModel.ULTIMATE;
        }
        if (i == 5) {
            return EntitlementSubtypeModel.NOT_FOUND;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final EntitlementTypeModel getEntitlementTypeModel(Entitlement.EntitlementType type) throws NoWhenBranchMatchedException {
        int i = WhenMappings.$EnumSwitchMapping$2[type.ordinal()];
        if (i == 1) {
            return EntitlementTypeModel.NON_STANDARD_INVENTORY;
        }
        if (i == 2) {
            return EntitlementTypeModel.NON_STANDARD_NON_INVENTORY;
        }
        if (i == 3) {
            return EntitlementTypeModel.STANDARD;
        }
        throw new NoWhenBranchMatchedException();
    }

    private final List<EntitlementGuestDetails> getSortedGuests(List<EntitlementGuestDetails> guests) {
        final Comparator comparator = new Comparator() { // from class: com.disney.wdpro.ma.detail.domain.repositories.details.mappers.SingleEntitlementGuestsResponseToEntitlementDetailsMapper$getSortedGuests$$inlined$compareByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(((EntitlementGuestDetails) t2).getActive(), ((EntitlementGuestDetails) t).getActive());
            }
        };
        final Comparator comparator2 = new Comparator() { // from class: com.disney.wdpro.ma.detail.domain.repositories.details.mappers.SingleEntitlementGuestsResponseToEntitlementDetailsMapper$getSortedGuests$$inlined$thenBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                int iCompare = comparator.compare(t, t2);
                return iCompare != 0 ? iCompare : ComparisonsKt.compareValues(((EntitlementGuestDetails) t).getFirstName(), ((EntitlementGuestDetails) t2).getFirstName());
            }
        };
        return CollectionsKt.sortedWith(guests, new Comparator() { // from class: com.disney.wdpro.ma.detail.domain.repositories.details.mappers.SingleEntitlementGuestsResponseToEntitlementDetailsMapper$getSortedGuests$$inlined$thenBy$2
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                int iCompare = comparator2.compare(t, t2);
                return iCompare != 0 ? iCompare : ComparisonsKt.compareValues(((EntitlementGuestDetails) t).getLastName(), ((EntitlementGuestDetails) t2).getLastName());
            }
        });
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:100:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:101:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:104:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:105:0x01da  */
    /* JADX WARN: Code duplicated, block: B:108:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:109:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:112:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:113:0x020a  */
    /* JADX WARN: Code duplicated, block: B:116:0x0212  */
    /* JADX WARN: Code duplicated, block: B:118:0x0219  */
    /* JADX WARN: Code duplicated, block: B:121:0x021f  */
    /* JADX WARN: Code duplicated, block: B:122:0x0224  */
    /* JADX WARN: Code duplicated, block: B:76:0x0142  */
    /* JADX WARN: Code duplicated, block: B:77:0x0147  */
    /* JADX WARN: Code duplicated, block: B:80:0x0152  */
    /* JADX WARN: Code duplicated, block: B:81:0x0160  */
    /* JADX WARN: Code duplicated, block: B:84:0x016f  */
    /* JADX WARN: Code duplicated, block: B:85:0x0174  */
    /* JADX WARN: Code duplicated, block: B:88:0x017b  */
    /* JADX WARN: Code duplicated, block: B:89:0x0180  */
    /* JADX WARN: Code duplicated, block: B:92:0x0187  */
    /* JADX WARN: Code duplicated, block: B:93:0x018e  */
    /* JADX WARN: Code duplicated, block: B:96:0x0196  */
    /* JADX WARN: Code duplicated, block: B:97:0x01a8  */
    @NotNull
    public final EntitlementDetails invoke(@NotNull SingleEntitlementResponse entitlementsResponse, @NotNull GuestResponse guestsResponse, @NotNull List<? extends Avatar> avatars) throws Exception {
        LocalDateTime localDateTimeOrNull;
        LocalDateTime localDateTimeOrNull2;
        LocalDate localDateOrNull;
        LocalDate localDateOrNull2;
        MAEntitlementTemporalState allDay;
        MAEntitlementTemporalState singleDayStartTime;
        String id;
        String operationalDate;
        LocalDate localDateOrNull3;
        Entitlement.EntitlementType type;
        EntitlementTypeModel entitlementTypeModel;
        Entitlement.SubType subType;
        EntitlementSubtypeModel entitlementSubtypeModel;
        Entitlement.Reason reason;
        EntitlementReasonModel entitlementReasonModel;
        String showtime;
        LocalDateTime localDateTimeOrNull3;
        String showStartTime;
        LocalDateTime localDateTimeOrNull4;
        String showEndTime;
        LocalDateTime localDateTimeOrNull5;
        String returnStartDate;
        LocalDate localDateOrNull4;
        String returnEndDate;
        LocalDate localDateOrNull5;
        Boolean displayTimes;
        boolean zBooleanValue;
        String id2;
        Facility facilityExhaustiveSearchAttractionsAndEntertainmentForId;
        Intrinsics.checkNotNullParameter(entitlementsResponse, "entitlementsResponse");
        Intrinsics.checkNotNullParameter(guestsResponse, "guestsResponse");
        Intrinsics.checkNotNullParameter(avatars, "avatars");
        Entitlement entitlement = entitlementsResponse.getEntitlement();
        if (entitlement == null) {
            throw new Exception("Entitlement is Null");
        }
        List<EntitlementGuestDetails> entitlementGuestDetails = this.entitlementGuestAvatarMapper.getEntitlementGuestDetails(entitlement, guestsResponse.getGuests(), avatars);
        List<EntitlementGuestDetails> list = entitlementGuestDetails;
        if (list == null || list.isEmpty()) {
            throw new Exception("Guests is null or empty");
        }
        List<EntitlementParkModel> entitlementParkModel = getEntitlementParkModel(entitlement.getIncludedParks());
        String parkId = entitlement.getParkId();
        if (parkId == null) {
            parkId = entitlementParkModel != null ? EntitlementDetailModelsKt.getParkIdIfUniqueOrNull(entitlementParkModel) : null;
        }
        Facility parkFacility = (parkId == null || parkId.length() <= 0) ? null : this.entitlementFacilityHelper.getParkFacility(parkId);
        String experienceId = entitlement.getExperienceId();
        if (experienceId == null) {
            experienceId = EntitlementDetailModelsKt.getUniqueFacilityOrNull(entitlementParkModel);
        }
        Facility facilityExhaustiveSearchAttractionsAndEntertainmentForId2 = (experienceId == null || experienceId.length() <= 0) ? null : this.entitlementFacilityHelper.exhaustiveSearchAttractionsAndEntertainmentForId(experienceId);
        boolean zHasMultipleExperiences = EntitlementDetailModelsKt.hasMultipleExperiences(entitlementParkModel);
        boolean zHasMultipleParks = EntitlementDetailModelsKt.hasMultipleParks(entitlementParkModel);
        if (!EntitlementDetailModelsKt.hasAtleastOneExperience(entitlementParkModel) && facilityExhaustiveSearchAttractionsAndEntertainmentForId2 == null) {
            throw new Exception("Experience Facility is null and do not have atleast one experience");
        }
        String originalExperienceId = entitlement.getOriginalExperienceId();
        String name = (originalExperienceId == null || originalExperienceId.length() <= 0 || (facilityExhaustiveSearchAttractionsAndEntertainmentForId = this.entitlementFacilityHelper.exhaustiveSearchAttractionsAndEntertainmentForId(originalExperienceId)) == null) ? null : facilityExhaustiveSearchAttractionsAndEntertainmentForId.getName();
        String startDateTime = entitlement.getStartDateTime();
        if (startDateTime != null) {
            DateTimeFormatter serviceLongDateTimePattern = DateTimeFormatterPatterns.INSTANCE.getServiceLongDateTimePattern();
            Intrinsics.checkNotNullExpressionValue(serviceLongDateTimePattern, "<get-serviceLongDateTimePattern>(...)");
            localDateTimeOrNull = StringExtensionsKt.toLocalDateTimeOrNull(startDateTime, serviceLongDateTimePattern);
        } else {
            localDateTimeOrNull = null;
        }
        String endDateTime = entitlement.getEndDateTime();
        if (endDateTime != null) {
            DateTimeFormatter serviceLongDateTimePattern2 = DateTimeFormatterPatterns.INSTANCE.getServiceLongDateTimePattern();
            Intrinsics.checkNotNullExpressionValue(serviceLongDateTimePattern2, "<get-serviceLongDateTimePattern>(...)");
            localDateTimeOrNull2 = StringExtensionsKt.toLocalDateTimeOrNull(endDateTime, serviceLongDateTimePattern2);
        } else {
            localDateTimeOrNull2 = null;
        }
        String returnStartDate2 = entitlement.getReturnStartDate();
        if (returnStartDate2 != null) {
            DateTimeFormatter serviceYearDayMonthPattern = DateTimeFormatterPatterns.INSTANCE.getServiceYearDayMonthPattern();
            Intrinsics.checkNotNullExpressionValue(serviceYearDayMonthPattern, "<get-serviceYearDayMonthPattern>(...)");
            localDateOrNull = StringExtensionsKt.toLocalDateOrNull(returnStartDate2, serviceYearDayMonthPattern);
        } else {
            localDateOrNull = null;
        }
        String returnEndDate2 = entitlement.getReturnEndDate();
        if (returnEndDate2 != null) {
            DateTimeFormatter serviceYearDayMonthPattern2 = DateTimeFormatterPatterns.INSTANCE.getServiceYearDayMonthPattern();
            Intrinsics.checkNotNullExpressionValue(serviceYearDayMonthPattern2, "<get-serviceYearDayMonthPattern>(...)");
            localDateOrNull2 = StringExtensionsKt.toLocalDateOrNull(returnEndDate2, serviceYearDayMonthPattern2);
        } else {
            localDateOrNull2 = null;
        }
        if (localDateTimeOrNull != null && localDateOrNull2 != null) {
            singleDayStartTime = new MAEntitlementTemporalState.RangedStartTimeWithEndDate(localDateTimeOrNull, localDateOrNull2);
        } else {
            if (localDateTimeOrNull == null || localDateTimeOrNull2 == null) {
                if (localDateTimeOrNull != null && localDateOrNull2 == null) {
                    singleDayStartTime = new MAEntitlementTemporalState.SingleDayStartTime(localDateTimeOrNull);
                } else if (localDateOrNull == null || localDateOrNull2 == null) {
                    allDay = (localDateOrNull != null && localDateTimeOrNull == null && localDateOrNull2 == null) ? new MAEntitlementTemporalState.AllDay(localDateOrNull) : null;
                } else {
                    allDay = new MAEntitlementTemporalState.MultipleDates(localDateOrNull, localDateOrNull2);
                }
                EntitlementFacilityHelper entitlementFacilityHelper = this.entitlementFacilityHelper;
                if (facilityExhaustiveSearchAttractionsAndEntertainmentForId2 != null) {
                    id = facilityExhaustiveSearchAttractionsAndEntertainmentForId2.getId();
                } else {
                    id = null;
                }
                Map<String, List<FacilityFacet>> facetsMapById = entitlementFacilityHelper.getFacetsMapById(id);
                operationalDate = entitlement.getOperationalDate();
                if (operationalDate != null) {
                    DateTimeFormatter serviceYearDayMonthPattern3 = DateTimeFormatterPatterns.INSTANCE.getServiceYearDayMonthPattern();
                    Intrinsics.checkNotNullExpressionValue(serviceYearDayMonthPattern3, "<get-serviceYearDayMonthPattern>(...)");
                    localDateOrNull3 = StringExtensionsKt.toLocalDateOrNull(operationalDate, serviceYearDayMonthPattern3);
                } else {
                    localDateOrNull3 = null;
                }
                List<EntitlementGuestDetails> sortedGuests = getSortedGuests(entitlementGuestDetails);
                Integer usesAllowed = entitlement.getUsesAllowed();
                type = entitlement.getType();
                if (type != null) {
                    entitlementTypeModel = getEntitlementTypeModel(type);
                } else {
                    entitlementTypeModel = null;
                }
                subType = entitlement.getSubType();
                if (subType != null) {
                    entitlementSubtypeModel = getEntitlementSubtypeModel(subType);
                } else {
                    entitlementSubtypeModel = null;
                }
                reason = entitlement.getReason();
                if (reason != null) {
                    entitlementReasonModel = getEntitlementReasonModel(reason);
                } else {
                    entitlementReasonModel = null;
                }
                showtime = entitlement.getShowtime();
                if (showtime != null) {
                    DateTimeFormatter serviceLongDateTimePattern3 = DateTimeFormatterPatterns.INSTANCE.getServiceLongDateTimePattern();
                    Intrinsics.checkNotNullExpressionValue(serviceLongDateTimePattern3, "<get-serviceLongDateTimePattern>(...)");
                    localDateTimeOrNull3 = StringExtensionsKt.toLocalDateTimeOrNull(showtime, serviceLongDateTimePattern3);
                } else {
                    localDateTimeOrNull3 = null;
                }
                showStartTime = entitlement.getShowStartTime();
                if (showStartTime != null) {
                    DateTimeFormatter serviceLongDateTimePattern4 = DateTimeFormatterPatterns.INSTANCE.getServiceLongDateTimePattern();
                    Intrinsics.checkNotNullExpressionValue(serviceLongDateTimePattern4, "<get-serviceLongDateTimePattern>(...)");
                    localDateTimeOrNull4 = StringExtensionsKt.toLocalDateTimeOrNull(showStartTime, serviceLongDateTimePattern4);
                } else {
                    localDateTimeOrNull4 = null;
                }
                showEndTime = entitlement.getShowEndTime();
                if (showEndTime != null) {
                    DateTimeFormatter serviceLongDateTimePattern5 = DateTimeFormatterPatterns.INSTANCE.getServiceLongDateTimePattern();
                    Intrinsics.checkNotNullExpressionValue(serviceLongDateTimePattern5, "<get-serviceLongDateTimePattern>(...)");
                    localDateTimeOrNull5 = StringExtensionsKt.toLocalDateTimeOrNull(showEndTime, serviceLongDateTimePattern5);
                } else {
                    localDateTimeOrNull5 = null;
                }
                returnStartDate = entitlement.getReturnStartDate();
                if (returnStartDate != null) {
                    DateTimeFormatter serviceYearDayMonthPattern4 = DateTimeFormatterPatterns.INSTANCE.getServiceYearDayMonthPattern();
                    Intrinsics.checkNotNullExpressionValue(serviceYearDayMonthPattern4, "<get-serviceYearDayMonthPattern>(...)");
                    localDateOrNull4 = StringExtensionsKt.toLocalDateOrNull(returnStartDate, serviceYearDayMonthPattern4);
                } else {
                    localDateOrNull4 = null;
                }
                returnEndDate = entitlement.getReturnEndDate();
                if (returnEndDate != null) {
                    DateTimeFormatter serviceYearDayMonthPattern5 = DateTimeFormatterPatterns.INSTANCE.getServiceYearDayMonthPattern();
                    Intrinsics.checkNotNullExpressionValue(serviceYearDayMonthPattern5, "<get-serviceYearDayMonthPattern>(...)");
                    localDateOrNull5 = StringExtensionsKt.toLocalDateOrNull(returnEndDate, serviceYearDayMonthPattern5);
                } else {
                    localDateOrNull5 = null;
                }
                displayTimes = entitlement.getDisplayTimes();
                if (displayTimes != null) {
                    zBooleanValue = displayTimes.booleanValue();
                } else {
                    zBooleanValue = true;
                }
                boolean z = zBooleanValue;
                EntitlementFacilityHelper entitlementFacilityHelper2 = this.entitlementFacilityHelper;
                if (facilityExhaustiveSearchAttractionsAndEntertainmentForId2 != null) {
                    id2 = facilityExhaustiveSearchAttractionsAndEntertainmentForId2.getId();
                } else {
                    id2 = null;
                }
                return new EntitlementDetails(parkFacility, facilityExhaustiveSearchAttractionsAndEntertainmentForId2, facetsMapById, name, localDateTimeOrNull, localDateTimeOrNull2, localDateOrNull3, sortedGuests, usesAllowed, entitlementTypeModel, entitlementSubtypeModel, entitlementReasonModel, allDay, localDateTimeOrNull3, localDateTimeOrNull4, localDateTimeOrNull5, localDateOrNull4, localDateOrNull5, z, entitlementParkModel, zHasMultipleParks, zHasMultipleExperiences, (List) ResultKt.successOr(entitlementFacilityHelper2.getFacilityOperatingSchedule(id2), (Object) null), null, null, null, null, null, 260046848, null);
            }
            singleDayStartTime = new MAEntitlementTemporalState.MultipleDatesWithTimes(localDateTimeOrNull, localDateTimeOrNull2);
        }
        allDay = singleDayStartTime;
        EntitlementFacilityHelper entitlementFacilityHelper3 = this.entitlementFacilityHelper;
        if (facilityExhaustiveSearchAttractionsAndEntertainmentForId2 != null) {
            id = facilityExhaustiveSearchAttractionsAndEntertainmentForId2.getId();
        } else {
            id = null;
        }
        Map<String, List<FacilityFacet>> facetsMapById2 = entitlementFacilityHelper3.getFacetsMapById(id);
        operationalDate = entitlement.getOperationalDate();
        if (operationalDate != null) {
            DateTimeFormatter serviceYearDayMonthPattern6 = DateTimeFormatterPatterns.INSTANCE.getServiceYearDayMonthPattern();
            Intrinsics.checkNotNullExpressionValue(serviceYearDayMonthPattern6, "<get-serviceYearDayMonthPattern>(...)");
            localDateOrNull3 = StringExtensionsKt.toLocalDateOrNull(operationalDate, serviceYearDayMonthPattern6);
        } else {
            localDateOrNull3 = null;
        }
        List<EntitlementGuestDetails> sortedGuests2 = getSortedGuests(entitlementGuestDetails);
        Integer usesAllowed2 = entitlement.getUsesAllowed();
        type = entitlement.getType();
        if (type != null) {
            entitlementTypeModel = getEntitlementTypeModel(type);
        } else {
            entitlementTypeModel = null;
        }
        subType = entitlement.getSubType();
        if (subType != null) {
            entitlementSubtypeModel = getEntitlementSubtypeModel(subType);
        } else {
            entitlementSubtypeModel = null;
        }
        reason = entitlement.getReason();
        if (reason != null) {
            entitlementReasonModel = getEntitlementReasonModel(reason);
        } else {
            entitlementReasonModel = null;
        }
        showtime = entitlement.getShowtime();
        if (showtime != null) {
            DateTimeFormatter serviceLongDateTimePattern6 = DateTimeFormatterPatterns.INSTANCE.getServiceLongDateTimePattern();
            Intrinsics.checkNotNullExpressionValue(serviceLongDateTimePattern6, "<get-serviceLongDateTimePattern>(...)");
            localDateTimeOrNull3 = StringExtensionsKt.toLocalDateTimeOrNull(showtime, serviceLongDateTimePattern6);
        } else {
            localDateTimeOrNull3 = null;
        }
        showStartTime = entitlement.getShowStartTime();
        if (showStartTime != null) {
            DateTimeFormatter serviceLongDateTimePattern7 = DateTimeFormatterPatterns.INSTANCE.getServiceLongDateTimePattern();
            Intrinsics.checkNotNullExpressionValue(serviceLongDateTimePattern7, "<get-serviceLongDateTimePattern>(...)");
            localDateTimeOrNull4 = StringExtensionsKt.toLocalDateTimeOrNull(showStartTime, serviceLongDateTimePattern7);
        } else {
            localDateTimeOrNull4 = null;
        }
        showEndTime = entitlement.getShowEndTime();
        if (showEndTime != null) {
            DateTimeFormatter serviceLongDateTimePattern8 = DateTimeFormatterPatterns.INSTANCE.getServiceLongDateTimePattern();
            Intrinsics.checkNotNullExpressionValue(serviceLongDateTimePattern8, "<get-serviceLongDateTimePattern>(...)");
            localDateTimeOrNull5 = StringExtensionsKt.toLocalDateTimeOrNull(showEndTime, serviceLongDateTimePattern8);
        } else {
            localDateTimeOrNull5 = null;
        }
        returnStartDate = entitlement.getReturnStartDate();
        if (returnStartDate != null) {
            DateTimeFormatter serviceYearDayMonthPattern7 = DateTimeFormatterPatterns.INSTANCE.getServiceYearDayMonthPattern();
            Intrinsics.checkNotNullExpressionValue(serviceYearDayMonthPattern7, "<get-serviceYearDayMonthPattern>(...)");
            localDateOrNull4 = StringExtensionsKt.toLocalDateOrNull(returnStartDate, serviceYearDayMonthPattern7);
        } else {
            localDateOrNull4 = null;
        }
        returnEndDate = entitlement.getReturnEndDate();
        if (returnEndDate != null) {
            DateTimeFormatter serviceYearDayMonthPattern8 = DateTimeFormatterPatterns.INSTANCE.getServiceYearDayMonthPattern();
            Intrinsics.checkNotNullExpressionValue(serviceYearDayMonthPattern8, "<get-serviceYearDayMonthPattern>(...)");
            localDateOrNull5 = StringExtensionsKt.toLocalDateOrNull(returnEndDate, serviceYearDayMonthPattern8);
        } else {
            localDateOrNull5 = null;
        }
        displayTimes = entitlement.getDisplayTimes();
        if (displayTimes != null) {
            zBooleanValue = displayTimes.booleanValue();
        } else {
            zBooleanValue = true;
        }
        boolean z2 = zBooleanValue;
        EntitlementFacilityHelper entitlementFacilityHelper4 = this.entitlementFacilityHelper;
        if (facilityExhaustiveSearchAttractionsAndEntertainmentForId2 != null) {
            id2 = facilityExhaustiveSearchAttractionsAndEntertainmentForId2.getId();
        } else {
            id2 = null;
        }
        return new EntitlementDetails(parkFacility, facilityExhaustiveSearchAttractionsAndEntertainmentForId2, facetsMapById2, name, localDateTimeOrNull, localDateTimeOrNull2, localDateOrNull3, sortedGuests2, usesAllowed2, entitlementTypeModel, entitlementSubtypeModel, entitlementReasonModel, allDay, localDateTimeOrNull3, localDateTimeOrNull4, localDateTimeOrNull5, localDateOrNull4, localDateOrNull5, z2, entitlementParkModel, zHasMultipleParks, zHasMultipleExperiences, (List) ResultKt.successOr(entitlementFacilityHelper4.getFacilityOperatingSchedule(id2), (Object) null), null, null, null, null, null, 260046848, null);
    }
}
