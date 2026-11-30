package com.disney.wdpro.ma.detail.domain.repositories.details.mappers.itinerary;

import com.disney.wdpro.commons.n;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.FacilityFacet;
import com.disney.wdpro.itinerary_cache.model.contract.LineEntitlementDetailContract;
import com.disney.wdpro.ma.detail.domain.common.MAEntitlementTemporalState;
import com.disney.wdpro.ma.detail.domain.common.MAEntitlementTemporalStateKt;
import com.disney.wdpro.ma.detail.domain.repositories.details.domain.DLRDestinationDetailsModel;
import com.disney.wdpro.ma.detail.domain.repositories.details.domain.EntitlementDetails;
import com.disney.wdpro.ma.detail.domain.repositories.details.domain.EntitlementGuestDetails;
import com.disney.wdpro.ma.detail.domain.repositories.details.domain.EntitlementParkModel;
import com.disney.wdpro.ma.detail.domain.repositories.details.domain.EntitlementReasonModel;
import com.disney.wdpro.ma.detail.domain.repositories.details.domain.EntitlementSubtypeModel;
import com.disney.wdpro.ma.detail.domain.repositories.details.domain.EntitlementTypeModel;
import com.disney.wdpro.ma.detail.domain.repositories.details.mappers.DlrGuestToEntitlementGuestDetailsMapper;
import com.disney.wdpro.ma.detail.domain.repositories.details.mappers.EntitlementFacilityHelper;
import com.disney.wdpro.ma.detail.domain.repositories.details.mappers.WdwGuestToEntitlementGuestDetailsMapper;
import com.disney.wdpro.ma.support.core.result.ResultKt;
import com.disney.wdpro.service.business.DestinationCode;
import com.disney.wdpro.service.model.itinerary.Asset;
import com.disney.wdpro.service.model.itinerary.Guest;
import com.disney.wdpro.service.model.line_entitlement.LineEntitlementKind;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import ya0.o0;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ+\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u000e2\u0006\u0010\r\u001a\u00020\f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0018\u0010\u0015\u001a\u00020\u00142\u0006\u0010\r\u001a\u00020\fH\u0086\u0002¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0017R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0018R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0019R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/ma/detail/domain/repositories/details/mappers/itinerary/LineEntitlementToEntitlementDetailsMapper;", "", "Lcom/disney/wdpro/ma/detail/domain/repositories/details/mappers/EntitlementFacilityHelper;", "entitlementFacilityHelper", "Lcom/disney/wdpro/commons/n;", "parkAppConfiguration", "Lcom/disney/wdpro/ma/detail/domain/repositories/details/mappers/WdwGuestToEntitlementGuestDetailsMapper;", "wdwGuestMapper", "Lcom/disney/wdpro/ma/detail/domain/repositories/details/mappers/DlrGuestToEntitlementGuestDetailsMapper;", "dlrGuestMapper", "<init>", "(Lcom/disney/wdpro/ma/detail/domain/repositories/details/mappers/EntitlementFacilityHelper;Lcom/disney/wdpro/commons/n;Lcom/disney/wdpro/ma/detail/domain/repositories/details/mappers/WdwGuestToEntitlementGuestDetailsMapper;Lcom/disney/wdpro/ma/detail/domain/repositories/details/mappers/DlrGuestToEntitlementGuestDetailsMapper;)V", "Lcom/disney/wdpro/itinerary_cache/model/contract/LineEntitlementDetailContract;", "entitlementDetailContract", "", "Lcom/disney/wdpro/service/model/itinerary/Guest;", "guests", "Lcom/disney/wdpro/ma/detail/domain/repositories/details/domain/EntitlementGuestDetails;", "getEntitlementGuestDetails", "(Lcom/disney/wdpro/itinerary_cache/model/contract/LineEntitlementDetailContract;Ljava/util/List;)Ljava/util/List;", "Lcom/disney/wdpro/ma/detail/domain/repositories/details/domain/EntitlementDetails;", "invoke", "(Lcom/disney/wdpro/itinerary_cache/model/contract/LineEntitlementDetailContract;)Lcom/disney/wdpro/ma/detail/domain/repositories/details/domain/EntitlementDetails;", "Lcom/disney/wdpro/ma/detail/domain/repositories/details/mappers/EntitlementFacilityHelper;", "Lcom/disney/wdpro/commons/n;", "Lcom/disney/wdpro/ma/detail/domain/repositories/details/mappers/WdwGuestToEntitlementGuestDetailsMapper;", "Lcom/disney/wdpro/ma/detail/domain/repositories/details/mappers/DlrGuestToEntitlementGuestDetailsMapper;", "ma-detail-domain_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
@SourceDebugExtension({"SMAP\nLineEntitlementToEntitlementDetailsMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LineEntitlementToEntitlementDetailsMapper.kt\ncom/disney/wdpro/ma/detail/domain/repositories/details/mappers/itinerary/LineEntitlementToEntitlementDetailsMapper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 5 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,150:1\n295#2,2:151\n774#2:153\n865#2,2:154\n1617#2,9:156\n1869#2:165\n1870#2:167\n1626#2:168\n1491#2:169\n1516#2,3:170\n1519#2,3:180\n774#2:193\n865#2,2:194\n1617#2,9:196\n1869#2:205\n1870#2:207\n1626#2:208\n774#2:209\n865#2,2:210\n1617#2,9:212\n1869#2:221\n1870#2:223\n1626#2:224\n1761#2,3:228\n1563#2:231\n1634#2,3:232\n1#3:166\n1#3:206\n1#3:222\n1#3:225\n382#4,7:173\n136#5,9:183\n216#5:192\n217#5:226\n145#5:227\n*S KotlinDebug\n*F\n+ 1 LineEntitlementToEntitlementDetailsMapper.kt\ncom/disney/wdpro/ma/detail/domain/repositories/details/mappers/itinerary/LineEntitlementToEntitlementDetailsMapper\n*L\n52#1:151,2\n58#1:153\n58#1:154,2\n59#1:156,9\n59#1:165\n59#1:167\n59#1:168\n64#1:169\n64#1:170,3\n64#1:180,3\n68#1:193\n68#1:194,2\n68#1:196,9\n68#1:205\n68#1:207\n68#1:208\n69#1:209\n69#1:210,2\n69#1:212,9\n69#1:221\n69#1:223\n69#1:224\n102#1:228,3\n113#1:231\n113#1:232,3\n59#1:166\n68#1:206\n69#1:222\n66#1:225\n64#1:173,7\n66#1:183,9\n66#1:192\n66#1:226\n66#1:227\n*E\n"})
public final class LineEntitlementToEntitlementDetailsMapper {

    @NotNull
    private final DlrGuestToEntitlementGuestDetailsMapper dlrGuestMapper;

    @NotNull
    private final EntitlementFacilityHelper entitlementFacilityHelper;

    @NotNull
    private final n parkAppConfiguration;

    @NotNull
    private final WdwGuestToEntitlementGuestDetailsMapper wdwGuestMapper;

    @Metadata(k = 3, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[LineEntitlementKind.values().length];
            try {
                iArr[LineEntitlementKind.DAS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LineEntitlementKind.FDS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[LineEntitlementKind.LRT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[LineEntitlementKind.RDS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[LineEntitlementKind.RHB.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Inject
    public LineEntitlementToEntitlementDetailsMapper(@NotNull EntitlementFacilityHelper entitlementFacilityHelper, @NotNull n nVar, @NotNull WdwGuestToEntitlementGuestDetailsMapper wdwGuestToEntitlementGuestDetailsMapper, @NotNull DlrGuestToEntitlementGuestDetailsMapper dlrGuestToEntitlementGuestDetailsMapper) {
        Intrinsics.checkNotNullParameter(entitlementFacilityHelper, "entitlementFacilityHelper");
        Intrinsics.checkNotNullParameter(nVar, "parkAppConfiguration");
        Intrinsics.checkNotNullParameter(wdwGuestToEntitlementGuestDetailsMapper, "wdwGuestMapper");
        Intrinsics.checkNotNullParameter(dlrGuestToEntitlementGuestDetailsMapper, "dlrGuestMapper");
        this.entitlementFacilityHelper = entitlementFacilityHelper;
        this.parkAppConfiguration = nVar;
        this.wdwGuestMapper = wdwGuestToEntitlementGuestDetailsMapper;
        this.dlrGuestMapper = dlrGuestToEntitlementGuestDetailsMapper;
    }

    private final List<EntitlementGuestDetails> getEntitlementGuestDetails(LineEntitlementDetailContract entitlementDetailContract, List<? extends Guest> guests) {
        return Intrinsics.areEqual(this.parkAppConfiguration.h(), DestinationCode.WDW.getDestinationCode()) ? this.wdwGuestMapper.invoke(entitlementDetailContract) : this.dlrGuestMapper.invoke(entitlementDetailContract, guests);
    }

    /* JADX WARN: Code duplicated, block: B:158:0x02f1 A[EDGE_INSN: B:158:0x02f1->B:159:0x02f2 BREAK  A[LOOP:9: B:153:0x02de->B:241:?]] */
    /* JADX WARN: Code duplicated, block: B:28:0x0061  */
    @NotNull
    public final EntitlementDetails invoke(@NotNull LineEntitlementDetailContract entitlementDetailContract) {
        String content;
        ArrayList arrayList;
        EntitlementReasonModel entitlementReasonModel;
        Integer num;
        EntitlementParkModel entitlementParkModel;
        String ancestorThemeParkId;
        Facility facilityExhaustiveSearchAttractionsAndEntertainmentForId;
        Object next;
        Intrinsics.checkNotNullParameter(entitlementDetailContract, "entitlementDetailContract");
        String facilityId = entitlementDetailContract.getFacilityId();
        Facility facilityExhaustiveSearchAttractionsAndEntertainmentForId2 = (facilityId == null || facilityId.length() <= 0) ? null : this.entitlementFacilityHelper.exhaustiveSearchAttractionsAndEntertainmentForId(facilityId);
        String ancestorThemeParkId2 = facilityExhaustiveSearchAttractionsAndEntertainmentForId2 != null ? facilityExhaustiveSearchAttractionsAndEntertainmentForId2.getAncestorThemeParkId() : null;
        Facility parkFacility = (ancestorThemeParkId2 == null || ancestorThemeParkId2.length() <= 0) ? null : this.entitlementFacilityHelper.getParkFacility(ancestorThemeParkId2);
        List assets = entitlementDetailContract.getAssets();
        if (assets != null) {
            Iterator it = assets.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!((Asset) next).isOriginal());
            Asset asset = (Asset) next;
            if (asset != null) {
                content = asset.getContent();
            } else {
                content = null;
            }
        } else {
            content = null;
        }
        String name = (content == null || content.length() <= 0 || (facilityExhaustiveSearchAttractionsAndEntertainmentForId = this.entitlementFacilityHelper.exhaustiveSearchAttractionsAndEntertainmentForId(content)) == null) ? null : facilityExhaustiveSearchAttractionsAndEntertainmentForId.getName();
        List assets2 = entitlementDetailContract.getAssets();
        if (assets2 != null) {
            ArrayList<Asset> arrayList2 = new ArrayList();
            for (Object obj : assets2) {
                Asset asset2 = (Asset) obj;
                if (!asset2.isOriginal() && asset2.getContent() != null) {
                    arrayList2.add(obj);
                }
            }
            ArrayList arrayList3 = new ArrayList();
            for (Asset asset3 : arrayList2) {
                EntitlementFacilityHelper entitlementFacilityHelper = this.entitlementFacilityHelper;
                String content2 = asset3.getContent();
                Intrinsics.checkNotNullExpressionValue(content2, "getContent(...)");
                Facility facilityExhaustiveSearchAttractionsAndEntertainmentForId3 = entitlementFacilityHelper.exhaustiveSearchAttractionsAndEntertainmentForId(content2);
                Triple triple = (facilityExhaustiveSearchAttractionsAndEntertainmentForId3 == null || (ancestorThemeParkId = facilityExhaustiveSearchAttractionsAndEntertainmentForId3.getAncestorThemeParkId()) == null) ? null : new Triple(ancestorThemeParkId, asset3.getContent(), Boolean.valueOf(asset3.isExcluded()));
                if (triple != null) {
                    arrayList3.add(triple);
                }
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Object obj2 : arrayList3) {
                String str = (String) ((Triple) obj2).getFirst();
                Object arrayList4 = linkedHashMap.get(str);
                if (arrayList4 == null) {
                    arrayList4 = new ArrayList();
                    linkedHashMap.put(str, arrayList4);
                }
                ((List) arrayList4).add(obj2);
            }
            ArrayList arrayList5 = new ArrayList();
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                String str2 = (String) CollectionsKt.firstOrNull(StringsKt.split$default((CharSequence) entry.getKey(), new String[]{";"}, false, 0, 6, (Object) null));
                if (str2 == null) {
                    entitlementParkModel = null;
                } else {
                    Iterable iterable = (Iterable) entry.getValue();
                    ArrayList arrayList6 = new ArrayList();
                    for (Object obj3 : iterable) {
                        if (!((Boolean) ((Triple) obj3).getThird()).booleanValue()) {
                            arrayList6.add(obj3);
                        }
                    }
                    ArrayList arrayList7 = new ArrayList();
                    Iterator it2 = arrayList6.iterator();
                    while (it2.hasNext()) {
                        Object second = ((Triple) it2.next()).getSecond();
                        Intrinsics.checkNotNullExpressionValue(second, "<get-second>(...)");
                        String str3 = (String) CollectionsKt.firstOrNull(StringsKt.split$default((CharSequence) second, new String[]{";"}, false, 0, 6, (Object) null));
                        if (str3 != null) {
                            arrayList7.add(str3);
                        }
                    }
                    Iterable iterable2 = (Iterable) entry.getValue();
                    ArrayList arrayList8 = new ArrayList();
                    for (Object obj4 : iterable2) {
                        if (((Boolean) ((Triple) obj4).getThird()).booleanValue()) {
                            arrayList8.add(obj4);
                        }
                    }
                    ArrayList arrayList9 = new ArrayList();
                    Iterator it3 = arrayList8.iterator();
                    while (it3.hasNext()) {
                        Object second2 = ((Triple) it3.next()).getSecond();
                        Intrinsics.checkNotNullExpressionValue(second2, "<get-second>(...)");
                        String str4 = (String) CollectionsKt.firstOrNull(StringsKt.split$default((CharSequence) second2, new String[]{";"}, false, 0, 6, (Object) null));
                        if (str4 != null) {
                            arrayList9.add(str4);
                        }
                    }
                    entitlementParkModel = new EntitlementParkModel(str2, arrayList7, arrayList9);
                }
                if (entitlementParkModel != null) {
                    arrayList5.add(entitlementParkModel);
                }
            }
            arrayList = arrayList5;
        } else {
            arrayList = null;
        }
        LineEntitlementKind kind = entitlementDetailContract.getKind();
        int i = kind == null ? -1 : WhenMappings.$EnumSwitchMapping$0[kind.ordinal()];
        boolean z = true;
        if (i == 1) {
            entitlementReasonModel = EntitlementReasonModel.ACCESSIBILITY;
        } else if (i == 2) {
            entitlementReasonModel = EntitlementReasonModel.ADVANCED_ACCESSIBILITY;
        } else if (i == 3) {
            entitlementReasonModel = EntitlementReasonModel.LOCATION_RETURN_TIME;
        } else if (i != 4) {
            entitlementReasonModel = i != 5 ? EntitlementReasonModel.NOT_FOUND : EntitlementReasonModel.RESORT_HOTEL_BENEFIT;
        } else {
            entitlementReasonModel = EntitlementReasonModel.RIDER_SWITCH;
        }
        EntitlementReasonModel entitlementReasonModel2 = entitlementReasonModel;
        String displayStartDate = entitlementDetailContract.getDisplayStartDate();
        LocalDate localDate = displayStartDate != null ? MAEntitlementTemporalStateKt.toLocalDate(displayStartDate) : null;
        String displayEndDate = entitlementDetailContract.getDisplayEndDate();
        LocalDate localDate2 = displayEndDate != null ? MAEntitlementTemporalStateKt.toLocalDate(displayEndDate) : null;
        String displayStartTime = entitlementDetailContract.getDisplayStartTime();
        LocalTime localTime = displayStartTime != null ? MAEntitlementTemporalStateKt.toLocalTime(displayStartTime) : null;
        String displayEndTime = entitlementDetailContract.getDisplayEndTime();
        LocalTime localTime2 = displayEndTime != null ? MAEntitlementTemporalStateKt.toLocalTime(displayEndTime) : null;
        LocalDateTime localDateTimeOf = (localDate == null || localTime == null) ? null : LocalDateTime.of(localDate, localTime);
        LocalDateTime localDateTimeOf2 = (localDate2 == null || localTime2 == null) ? null : LocalDateTime.of(localDate2, localTime2);
        MAEntitlementTemporalState entitlementTemporalState$ma_detail_domain_release = MAEntitlementTemporalState.INSTANCE.getEntitlementTemporalState$ma_detail_domain_release(entitlementDetailContract.getDisplayStartDate(), entitlementDetailContract.getDisplayStartTime(), entitlementDetailContract.getDisplayEndDate(), entitlementDetailContract.getDisplayEndTime());
        List guests = entitlementDetailContract.getGuests();
        if (guests == null) {
            z = false;
            break;
        }
        List list = guests;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it4 = list.iterator();
            do {
                if (!it4.hasNext()) {
                    z = false;
                    break;
                }
            } while (!((Guest) it4.next()).isRedeemable());
        } else {
            z = false;
            break;
        }
        Map<String, List<FacilityFacet>> facetsMapById = this.entitlementFacilityHelper.getFacetsMapById(facilityExhaustiveSearchAttractionsAndEntertainmentForId2 != null ? facilityExhaustiveSearchAttractionsAndEntertainmentForId2.getId() : null);
        List<? extends Guest> guests2 = entitlementDetailContract.getGuests();
        if (guests2 == null) {
            guests2 = CollectionsKt.emptyList();
        }
        List<EntitlementGuestDetails> entitlementGuestDetails = getEntitlementGuestDetails(entitlementDetailContract, guests2);
        List guests3 = entitlementDetailContract.getGuests();
        if (guests3 != null) {
            List list2 = guests3;
            ArrayList arrayList10 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            Iterator it5 = list2.iterator();
            while (it5.hasNext()) {
                arrayList10.add(Integer.valueOf(((Guest) it5.next()).getRedemptionsAllowed()));
            }
            num = (Integer) CollectionsKt.maxOrNull(arrayList10);
        } else {
            num = null;
        }
        EntitlementTypeModel entitlementTypeModel = EntitlementTypeModel.NON_STANDARD_NON_INVENTORY;
        EntitlementSubtypeModel entitlementSubtypeModel = EntitlementSubtypeModel.NOT_FOUND;
        Boolean overrideTimes = entitlementDetailContract.getOverrideTimes();
        boolean zBooleanValue = overrideTimes != null ? overrideTimes.booleanValue() : false;
        Boolean multipleParks = entitlementDetailContract.getMultipleParks();
        boolean zBooleanValue2 = multipleParks != null ? multipleParks.booleanValue() : false;
        Boolean multipleExperiences = entitlementDetailContract.getMultipleExperiences();
        return new EntitlementDetails(parkFacility, facilityExhaustiveSearchAttractionsAndEntertainmentForId2, facetsMapById, name, localDateTimeOf, localDateTimeOf2, null, entitlementGuestDetails, num, entitlementTypeModel, entitlementSubtypeModel, entitlementReasonModel2, entitlementTemporalState$ma_detail_domain_release, null, null, null, localDate, localDate2, zBooleanValue, arrayList, zBooleanValue2, multipleExperiences != null ? multipleExperiences.booleanValue() : false, (List) ResultKt.successOr(this.entitlementFacilityHelper.getFacilityOperatingSchedule(facilityExhaustiveSearchAttractionsAndEntertainmentForId2 != null ? facilityExhaustiveSearchAttractionsAndEntertainmentForId2.getId() : null), (Object) null), (Map) ResultKt.successOr(this.entitlementFacilityHelper.getGroupedFacilitySchedule(facilityExhaustiveSearchAttractionsAndEntertainmentForId2 != null ? facilityExhaustiveSearchAttractionsAndEntertainmentForId2.getId() : null), (Object) null), new DLRDestinationDetailsModel(z), entitlementDetailContract.getExperienceEndsBeforeParkClose(), entitlementDetailContract.getShowStartDateTime(), entitlementDetailContract.getShowEndDateTime());
    }
}
