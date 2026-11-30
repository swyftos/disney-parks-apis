package com.disney.wdpro.ma.support.itinerary.cache.mapper;

import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.itinerary_cache.model.contract.LineEntitlementDetailContract;
import com.disney.wdpro.ma.support.facility.FacilityRepositoryExtensionsKt;
import com.disney.wdpro.ma.support.itinerary.cache.MADLRDestinationDetailsModel;
import com.disney.wdpro.ma.support.itinerary.cache.MAEntitlementDetails;
import com.disney.wdpro.ma.support.itinerary.cache.MAEntitlementGuestDetails;
import com.disney.wdpro.ma.support.itinerary.cache.MAEntitlementParkModel;
import com.disney.wdpro.ma.support.itinerary.cache.MAEntitlementReasonModel;
import com.disney.wdpro.ma.support.itinerary.cache.MAEntitlementTemporalState;
import com.disney.wdpro.ma.support.itinerary.cache.MAEntitlementTemporalStateKt;
import com.disney.wdpro.ma.support.itinerary.cache.MAEntitlementTypeModel;
import com.disney.wdpro.ma.support.itinerary.cache.model.MAAbbreviatedEntitlementInfo;
import com.disney.wdpro.ma.support.itinerary.cache.provider.MAEntitlementGuestDetailsProvider;
import com.disney.wdpro.service.business.ItineraryType;
import com.disney.wdpro.service.model.fastpass.FastPassSubtype;
import com.disney.wdpro.service.model.itinerary.Asset;
import com.disney.wdpro.service.model.itinerary.Guest;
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
import yn.l;

/* JADX INFO: loaded from: dlr-dex\classes17.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0086\u0002¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\rR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/ma/support/itinerary/cache/mapper/MALineEntitlementToEntitlementDetailsMapper;", "", "Lyn/l;", "facilityRepository", "Lcom/disney/wdpro/ma/support/itinerary/cache/provider/MAEntitlementGuestDetailsProvider;", "provider", "<init>", "(Lyn/l;Lcom/disney/wdpro/ma/support/itinerary/cache/provider/MAEntitlementGuestDetailsProvider;)V", "Lcom/disney/wdpro/itinerary_cache/model/contract/LineEntitlementDetailContract;", "entitlementDetailContract", "Lcom/disney/wdpro/ma/support/itinerary/cache/MAEntitlementDetails;", "invoke", "(Lcom/disney/wdpro/itinerary_cache/model/contract/LineEntitlementDetailContract;)Lcom/disney/wdpro/ma/support/itinerary/cache/MAEntitlementDetails;", "Lyn/l;", "Lcom/disney/wdpro/ma/support/itinerary/cache/provider/MAEntitlementGuestDetailsProvider;", "ma-itinerary_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMALineEntitlementToEntitlementDetailsMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MALineEntitlementToEntitlementDetailsMapper.kt\ncom/disney/wdpro/ma/support/itinerary/cache/mapper/MALineEntitlementToEntitlementDetailsMapper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 5 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,125:1\n295#2,2:126\n774#2:128\n865#2,2:129\n1617#2,9:131\n1869#2:140\n1870#2:142\n1626#2:143\n1491#2:144\n1516#2,3:145\n1519#2,3:155\n774#2:168\n865#2,2:169\n1617#2,9:171\n1869#2:180\n1870#2:182\n1626#2:183\n774#2:184\n865#2,2:185\n1617#2,9:187\n1869#2:196\n1870#2:198\n1626#2:199\n1761#2,3:203\n1563#2:206\n1634#2,3:207\n1#3:141\n1#3:181\n1#3:197\n1#3:200\n382#4,7:148\n136#5,9:158\n216#5:167\n217#5:201\n145#5:202\n*S KotlinDebug\n*F\n+ 1 MALineEntitlementToEntitlementDetailsMapper.kt\ncom/disney/wdpro/ma/support/itinerary/cache/mapper/MALineEntitlementToEntitlementDetailsMapper\n*L\n45#1:126,2\n51#1:128\n51#1:129,2\n52#1:131,9\n52#1:140\n52#1:142\n52#1:143\n57#1:144\n57#1:145,3\n57#1:155,3\n61#1:168\n61#1:169,2\n61#1:171,9\n61#1:180\n61#1:182\n61#1:183\n62#1:184\n62#1:185,2\n62#1:187,9\n62#1:196\n62#1:198\n62#1:199\n92#1:203,3\n111#1:206\n111#1:207,3\n52#1:141\n61#1:181\n62#1:197\n59#1:200\n57#1:148,7\n59#1:158,9\n59#1:167\n59#1:201\n59#1:202\n*E\n"})
public final class MALineEntitlementToEntitlementDetailsMapper {

    @NotNull
    private final l facilityRepository;

    @NotNull
    private final MAEntitlementGuestDetailsProvider provider;

    @Inject
    public MALineEntitlementToEntitlementDetailsMapper(@NotNull l lVar, @NotNull MAEntitlementGuestDetailsProvider mAEntitlementGuestDetailsProvider) {
        Intrinsics.checkNotNullParameter(lVar, "facilityRepository");
        Intrinsics.checkNotNullParameter(mAEntitlementGuestDetailsProvider, "provider");
        this.facilityRepository = lVar;
        this.provider = mAEntitlementGuestDetailsProvider;
    }

    /* JADX WARN: Code duplicated, block: B:145:0x02e2 A[EDGE_INSN: B:145:0x02e2->B:146:0x02e3 BREAK  A[LOOP:9: B:140:0x02ce->B:228:?]] */
    /* JADX WARN: Code duplicated, block: B:28:0x0061  */
    @NotNull
    public final MAEntitlementDetails invoke(@NotNull LineEntitlementDetailContract entitlementDetailContract) {
        String content;
        ArrayList arrayList;
        boolean z;
        Integer num;
        MAEntitlementParkModel mAEntitlementParkModel;
        String ancestorThemeParkId;
        Facility facilityExhaustiveSearchAttractionsAndEntertainmentForId;
        Object next;
        Intrinsics.checkNotNullParameter(entitlementDetailContract, "entitlementDetailContract");
        String facilityId = entitlementDetailContract.getFacilityId();
        Facility facilityExhaustiveSearchAttractionsAndEntertainmentForId2 = (facilityId == null || facilityId.length() <= 0) ? null : FacilityRepositoryExtensionsKt.exhaustiveSearchAttractionsAndEntertainmentForId(this.facilityRepository, facilityId);
        String ancestorThemeParkId2 = facilityExhaustiveSearchAttractionsAndEntertainmentForId2 != null ? facilityExhaustiveSearchAttractionsAndEntertainmentForId2.getAncestorThemeParkId() : null;
        Facility parkFacility = (ancestorThemeParkId2 == null || ancestorThemeParkId2.length() <= 0) ? null : FacilityRepositoryExtensionsKt.getParkFacility(this.facilityRepository, ancestorThemeParkId2);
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
        String name = (content == null || content.length() <= 0 || (facilityExhaustiveSearchAttractionsAndEntertainmentForId = FacilityRepositoryExtensionsKt.exhaustiveSearchAttractionsAndEntertainmentForId(this.facilityRepository, content)) == null) ? null : facilityExhaustiveSearchAttractionsAndEntertainmentForId.getName();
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
                l lVar = this.facilityRepository;
                String content2 = asset3.getContent();
                Intrinsics.checkNotNullExpressionValue(content2, "getContent(...)");
                Facility facilityExhaustiveSearchAttractionsAndEntertainmentForId3 = FacilityRepositoryExtensionsKt.exhaustiveSearchAttractionsAndEntertainmentForId(lVar, content2);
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
                    mAEntitlementParkModel = null;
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
                    mAEntitlementParkModel = new MAEntitlementParkModel(str2, arrayList7, arrayList9);
                }
                if (mAEntitlementParkModel != null) {
                    arrayList5.add(mAEntitlementParkModel);
                }
            }
            arrayList = arrayList5;
        } else {
            arrayList = null;
        }
        MAEntitlementReasonModel mAEntitlementReasonModel = entitlementDetailContract.getSubType() == FastPassSubtype.DAS ? MAEntitlementReasonModel.ACCESSIBILITY : Intrinsics.areEqual(entitlementDetailContract.getType(), ItineraryType.FDS_TYPE.getItemType()) ? MAEntitlementReasonModel.ADVANCED_ACCESSIBILITY : MAEntitlementReasonModel.NOT_FOUND;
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
        MAEntitlementTemporalState entitlementTemporalState$ma_itinerary_release = MAEntitlementTemporalState.INSTANCE.getEntitlementTemporalState$ma_itinerary_release(entitlementDetailContract.getDisplayStartDate(), entitlementDetailContract.getDisplayStartTime(), entitlementDetailContract.getDisplayEndDate(), entitlementDetailContract.getDisplayEndTime());
        List guests = entitlementDetailContract.getGuests();
        if (guests == null) {
            z = false;
            break;
        }
        List list = guests;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it4 = list.iterator();
            while (true) {
                if (!it4.hasNext()) {
                    z = false;
                    break;
                }
                if (((Guest) it4.next()).isRedeemable()) {
                    z = true;
                    break;
                }
            }
        } else {
            z = false;
            break;
        }
        String loggedInGuestId = entitlementDetailContract.getLoggedInGuestId();
        String ownerId = entitlementDetailContract.getOwnerId();
        Boolean modifiable = entitlementDetailContract.getModifiable();
        boolean zBooleanValue = modifiable != null ? modifiable.booleanValue() : false;
        Boolean cancellable = entitlementDetailContract.getCancellable();
        MAAbbreviatedEntitlementInfo mAAbbreviatedEntitlementInfo = new MAAbbreviatedEntitlementInfo(loggedInGuestId, ownerId, zBooleanValue, cancellable != null ? cancellable.booleanValue() : false);
        Map facetsMapById = FacilityRepositoryExtensionsKt.getFacetsMapById(this.facilityRepository, facilityExhaustiveSearchAttractionsAndEntertainmentForId2 != null ? facilityExhaustiveSearchAttractionsAndEntertainmentForId2.getId() : null);
        MAEntitlementGuestDetailsProvider mAEntitlementGuestDetailsProvider = this.provider;
        List<? extends Guest> guests2 = entitlementDetailContract.getGuests();
        if (guests2 == null) {
            guests2 = CollectionsKt.emptyList();
        }
        List<MAEntitlementGuestDetails> entitlementGuestDetails = mAEntitlementGuestDetailsProvider.getEntitlementGuestDetails(mAAbbreviatedEntitlementInfo, guests2);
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
        MAEntitlementTypeModel mAEntitlementTypeModel = MAEntitlementTypeModel.NON_STANDARD_NON_INVENTORY;
        Boolean overrideTimes = entitlementDetailContract.getOverrideTimes();
        boolean zBooleanValue2 = overrideTimes != null ? overrideTimes.booleanValue() : false;
        Boolean multipleParks = entitlementDetailContract.getMultipleParks();
        boolean zBooleanValue3 = multipleParks != null ? multipleParks.booleanValue() : false;
        Boolean multipleExperiences = entitlementDetailContract.getMultipleExperiences();
        return new MAEntitlementDetails(parkFacility, facilityExhaustiveSearchAttractionsAndEntertainmentForId2, facetsMapById, name, localDateTimeOf, localDateTimeOf2, entitlementGuestDetails, num, mAEntitlementTypeModel, mAEntitlementReasonModel, entitlementTemporalState$ma_itinerary_release, localDate, localDate2, zBooleanValue2, arrayList, zBooleanValue3, multipleExperiences != null ? multipleExperiences.booleanValue() : false, new MADLRDestinationDetailsModel(z));
    }
}
