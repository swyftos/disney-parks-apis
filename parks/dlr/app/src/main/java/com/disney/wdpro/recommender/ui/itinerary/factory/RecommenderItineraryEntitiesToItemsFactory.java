package com.disney.wdpro.recommender.ui.itinerary.factory;

import android.content.Context;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.eservices_ui.commons.domain.ResortCardManager;
import com.disney.wdpro.eservices_ui.commons.ui.model.ResortCardViewModel;
import com.disney.wdpro.itinerary_cache.couchbase.MyPlansDashboardRepository;
import com.disney.wdpro.itinerary_cache.couchbase.MyPlansRepository;
import com.disney.wdpro.itinerary_cache.model.contract.DashboardContract;
import com.disney.wdpro.recommender.core.di.genie_day.GenieDayOrderInfoRepository;
import com.disney.wdpro.recommender.core.di.genie_day.PamPartyOrderInfo;
import com.disney.wdpro.recommender.core.utils.RecommenderItineraryUtils;
import com.disney.wdpro.recommender.services.RecommenderServiceConstants;
import com.disney.wdpro.recommender.services.model.DateTimeRange;
import com.disney.wdpro.recommender.services.model.ItineraryQueuePosition;
import com.disney.wdpro.recommender.services.model.Note;
import com.disney.wdpro.recommender.services.model.ParkPassTicketCount;
import com.disney.wdpro.recommender.services.model.Queue;
import com.disney.wdpro.recommender.services.model.QueueBoardingGroupType;
import com.disney.wdpro.recommender.services.model.Resort;
import com.disney.wdpro.recommender.services.utils.IDateTimeUtils;
import com.disney.wdpro.recommender.ui.itinerary.ItinerarySummaryParkAdapter;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import com.disney.wdpro.service.business.DestinationCode;
import com.disney.wdpro.service.model.dining.DiningItem;
import com.disney.wdpro.service.model.fastpass.FastPassItem;
import com.disney.wdpro.service.model.fastpass.FastPassSubtype;
import com.disney.wdpro.service.model.fastpass.ReservationType;
import com.disney.wdpro.service.model.itinerary.Guest;
import com.disney.wdpro.service.model.itinerary.ItineraryFacilityItem;
import com.disney.wdpro.service.model.itinerary.ItineraryItem;
import com.disney.wdpro.service.model.line_entitlement.FDSItem;
import com.disney.wdpro.service.model.line_entitlement.LineEntitlementItem;
import com.disney.wdpro.service.model.line_entitlement.LineEntitlementKind;
import com.disney.wdpro.service.model.non_bookable.NonBookableItem;
import com.disney.wdpro.service.model.non_bookable.PersonalScheduleItem;
import com.disney.wdpro.service.model.non_dine_reservable_experience.NDREItem;
import com.disney.wdpro.service.model.resort.Accommodation;
import com.disney.wdpro.service.model.resort.OlciEligibility;
import com.disney.wdpro.service.model.resort.ResortItem;
import com.disney.wdpro.service.model.resort_dlr.AccommodationStatus;
import com.disney.wdpro.service.model.resort_dlr.DlrAccommodation;
import com.disney.wdpro.service.model.resort_dlr.DlrOlciEligibility;
import com.disney.wdpro.service.model.resort_dlr.DlrResortItem;
import com.disney.wdpro.service.model.resort_dlr.OlciEligibilityStatus;
import com.disney.wdpro.service.model.virtual_queue.BoardingGroupType;
import com.disney.wdpro.service.model.virtual_queue.VirtualQueueItem;
import com.disney.wdpro.service.model.virtual_queue.VirtualQueueStatus;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u0000 )2\u00020\u0001:\u0001)BI\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J+\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00140\u00192\b\b\u0002\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001f\u0010 R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010!R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\"R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010#R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010$R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010%R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010&R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010'R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010(¨\u0006*"}, d2 = {"Lcom/disney/wdpro/recommender/ui/itinerary/factory/RecommenderItineraryEntitiesToItemsFactory;", "", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/service/business/DestinationCode;", "destinationCode", "Lcom/disney/wdpro/eservices_ui/commons/domain/ResortCardManager;", "resortCardManager", "Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansDashboardRepository;", "myPlansDashboardRepository", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/recommender/services/utils/IDateTimeUtils;", "dateTimeUtils", "Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansRepository;", "myPlansRepository", "Lcom/disney/wdpro/recommender/core/di/genie_day/GenieDayOrderInfoRepository;", "orderInfoRepository", "<init>", "(Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/service/business/DestinationCode;Lcom/disney/wdpro/eservices_ui/commons/domain/ResortCardManager;Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansDashboardRepository;Landroid/content/Context;Lcom/disney/wdpro/recommender/services/utils/IDateTimeUtils;Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansRepository;Lcom/disney/wdpro/recommender/core/di/genie_day/GenieDayOrderInfoRepository;)V", "Lcom/disney/wdpro/service/model/itinerary/ItineraryItem;", "itineraryEntity", "", "createGenieDayOrderInfo", "(Lcom/disney/wdpro/service/model/itinerary/ItineraryItem;)V", "", "itineraryEntities", "", "hasFuturePlans", "", "Lcom/disney/wdpro/recommender/services/model/ItineraryItem;", "transformItineraryEntitiesToItems", "(Ljava/util/List;Z)Ljava/util/List;", "Lcom/disney/wdpro/commons/x;", "Lcom/disney/wdpro/service/business/DestinationCode;", "Lcom/disney/wdpro/eservices_ui/commons/domain/ResortCardManager;", "Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansDashboardRepository;", "Landroid/content/Context;", "Lcom/disney/wdpro/recommender/services/utils/IDateTimeUtils;", "Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansRepository;", "Lcom/disney/wdpro/recommender/core/di/genie_day/GenieDayOrderInfoRepository;", "Companion", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRecommenderItineraryEntitiesToItemsFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecommenderItineraryEntitiesToItemsFactory.kt\ncom/disney/wdpro/recommender/ui/itinerary/factory/RecommenderItineraryEntitiesToItemsFactory\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 4 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 5 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,441:1\n774#2:442\n865#2,2:443\n1869#2:445\n1761#2,3:446\n1563#2:449\n1634#2,3:450\n1563#2:455\n1634#2,3:456\n1870#2:461\n3301#2,10:462\n1869#2,2:472\n3301#2,10:474\n1869#2,2:484\n827#2:486\n855#2,2:487\n1491#2:489\n1516#2,3:490\n1519#2,3:500\n37#3,2:453\n37#3,2:459\n382#4,7:493\n126#5:503\n153#5,3:504\n*S KotlinDebug\n*F\n+ 1 RecommenderItineraryEntitiesToItemsFactory.kt\ncom/disney/wdpro/recommender/ui/itinerary/factory/RecommenderItineraryEntitiesToItemsFactory\n*L\n67#1:442\n67#1:443,2\n68#1:445\n240#1:446,3\n283#1:449\n283#1:450,3\n343#1:455\n343#1:456,3\n68#1:461\n374#1:462,10\n380#1:472,2\n396#1:474,10\n399#1:484,2\n418#1:486\n418#1:487,2\n419#1:489\n419#1:490,3\n419#1:500,3\n283#1:453,2\n343#1:459,2\n419#1:493,7\n421#1:503\n421#1:504,3\n*E\n"})
public final class RecommenderItineraryEntitiesToItemsFactory {

    @NotNull
    private static final String OLCI_ELIGIBLE = "OLCI_ELIGIBLE";

    @NotNull
    private final Context context;

    @NotNull
    private final IDateTimeUtils dateTimeUtils;

    @NotNull
    private final DestinationCode destinationCode;

    @NotNull
    private final MyPlansDashboardRepository myPlansDashboardRepository;

    @NotNull
    private final MyPlansRepository myPlansRepository;

    @NotNull
    private final GenieDayOrderInfoRepository orderInfoRepository;

    @NotNull
    private final ResortCardManager resortCardManager;

    @NotNull
    private final x time;
    public static final int $stable = 8;

    @Inject
    public RecommenderItineraryEntitiesToItemsFactory(@NotNull x xVar, @NotNull DestinationCode destinationCode, @NotNull ResortCardManager resortCardManager, @NotNull MyPlansDashboardRepository myPlansDashboardRepository, @NotNull Context context, @NotNull IDateTimeUtils iDateTimeUtils, @NotNull MyPlansRepository myPlansRepository, @NotNull GenieDayOrderInfoRepository genieDayOrderInfoRepository) {
        Intrinsics.checkNotNullParameter(xVar, "time");
        Intrinsics.checkNotNullParameter(destinationCode, "destinationCode");
        Intrinsics.checkNotNullParameter(resortCardManager, "resortCardManager");
        Intrinsics.checkNotNullParameter(myPlansDashboardRepository, "myPlansDashboardRepository");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(iDateTimeUtils, "dateTimeUtils");
        Intrinsics.checkNotNullParameter(myPlansRepository, "myPlansRepository");
        Intrinsics.checkNotNullParameter(genieDayOrderInfoRepository, "orderInfoRepository");
        this.time = xVar;
        this.destinationCode = destinationCode;
        this.resortCardManager = resortCardManager;
        this.myPlansDashboardRepository = myPlansDashboardRepository;
        this.context = context;
        this.dateTimeUtils = iDateTimeUtils;
        this.myPlansRepository = myPlansRepository;
        this.orderInfoRepository = genieDayOrderInfoRepository;
    }

    private final void createGenieDayOrderInfo(ItineraryItem itineraryEntity) {
        ArrayList arrayList = new ArrayList();
        List guests = itineraryEntity.getGuests();
        Intrinsics.checkNotNullExpressionValue(guests, "getGuests(...)");
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : guests) {
            Guest guest = (Guest) obj;
            if (guest.getOrderId() != null && guest.getItemId() != null && guest.isModifiable()) {
                arrayList2.add(obj);
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj2 : arrayList2) {
            Guest guest2 = (Guest) obj2;
            Pair pair = new Pair(guest2.getOrderId(), guest2.getItemId());
            Object arrayList3 = linkedHashMap.get(pair);
            if (arrayList3 == null) {
                arrayList3 = new ArrayList();
                linkedHashMap.put(pair, arrayList3);
            }
            ((List) arrayList3).add(obj2);
        }
        ArrayList arrayList4 = new ArrayList(linkedHashMap.size());
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            Pair pair2 = (Pair) entry.getKey();
            arrayList4.add(Boolean.valueOf(arrayList.add(new PamPartyOrderInfo((String) pair2.getFirst(), (String) pair2.getSecond(), (List) entry.getValue()))));
        }
        GenieDayOrderInfoRepository genieDayOrderInfoRepository = this.orderInfoRepository;
        String id = itineraryEntity.getId();
        Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
        genieDayOrderInfoRepository.addGenieDayOrderInfo(id, arrayList);
    }

    public static /* synthetic */ List transformItineraryEntitiesToItems$default(RecommenderItineraryEntitiesToItemsFactory recommenderItineraryEntitiesToItemsFactory, List list, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return recommenderItineraryEntitiesToItemsFactory.transformItineraryEntitiesToItems(list, z);
    }

    /* JADX WARN: Code duplicated, block: B:157:0x03e7  */
    /* JADX WARN: Code duplicated, block: B:159:0x03f6  */
    /* JADX WARN: Code duplicated, block: B:162:0x0402  */
    /* JADX WARN: Code duplicated, block: B:165:0x040c  */
    /* JADX WARN: Code duplicated, block: B:199:0x04dd  */
    /* JADX WARN: Code duplicated, block: B:251:0x05d7  */
    /* JADX WARN: Code duplicated, block: B:297:0x079b  */
    /* JADX WARN: Code duplicated, block: B:299:0x07a1  */
    /* JADX WARN: Code duplicated, block: B:302:0x07b6 A[LOOP:2: B:300:0x07b0->B:302:0x07b6, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:305:0x07d1  */
    /* JADX WARN: Code duplicated, block: B:306:0x07d5  */
    /* JADX WARN: Code duplicated, block: B:373:0x03ff A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:374:0x0418 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:375:? A[LOOP:3: B:163:0x0406->B:375:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:0x0165  */
    /* JADX WARN: Code duplicated, block: B:65:0x016c  */
    /* JADX WARN: Code duplicated, block: B:66:0x0174  */
    /* JADX WARN: Code duplicated, block: B:69:0x0192  */
    /* JADX WARN: Code duplicated, block: B:72:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:74:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:75:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:77:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:78:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:80:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:81:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:83:0x0206  */
    /* JADX WARN: Code duplicated, block: B:85:0x0231  */
    /* JADX WARN: Code duplicated, block: B:87:0x023d  */
    /* JADX WARN: Code duplicated, block: B:88:0x0264  */
    /* JADX WARN: Code duplicated, block: B:90:0x0270  */
    /* JADX WARN: Code duplicated, block: B:93:0x0276  */
    /* JADX WARN: Code duplicated, block: B:95:0x0282  */
    /* JADX WARN: Code duplicated, block: B:96:0x0287  */
    @NotNull
    public final List<com.disney.wdpro.recommender.services.model.ItineraryItem> transformItineraryEntitiesToItems(@NotNull List<? extends ItineraryItem> itineraryEntities, boolean hasFuturePlans) {
        Integer dlCount;
        Integer dcaCount;
        String facilityId;
        String str;
        com.disney.wdpro.recommender.services.model.ItineraryItem.ItemSubType itemSubType;
        DateTimeRange dateTimeRange;
        com.disney.wdpro.recommender.services.model.ItineraryItem.ItemType itemType;
        DateTimeRange dateTimeRange2;
        boolean z;
        boolean z2;
        DateTimeRange dateTimeRange3;
        ParkPassTicketCount parkPassTicketCount;
        String str2;
        com.disney.wdpro.recommender.services.model.ItineraryItem.ParkPassSlot parkPassSlot;
        int i;
        String[] strArr;
        com.disney.wdpro.recommender.services.model.ItineraryItem.ItemType itemType2;
        DateTimeRange dateTimeRange4;
        com.disney.wdpro.recommender.services.model.ItineraryItem.ItemSubType itemSubType2;
        String[] strArr2;
        String str3;
        Resort resort;
        ItineraryQueuePosition itineraryQueuePosition;
        Note note;
        Boolean bool;
        DateTimeRange dateTimeRange5;
        String str4;
        int i2;
        String[] strArr3;
        String str5;
        String status;
        Boolean bool2;
        String str6;
        String id;
        String status2;
        List list;
        String strValueOf;
        AccommodationStatus status3;
        Boolean bool3;
        String str7;
        String id2;
        OlciEligibilityStatus status4;
        String status5;
        Boolean boolValueOf;
        com.disney.wdpro.recommender.services.model.ItineraryItem.ItemType itemType3;
        com.disney.wdpro.recommender.services.model.ItineraryItem.ItemSubType itemSubType3;
        List list2;
        Iterator it;
        boolean z3;
        com.disney.wdpro.recommender.services.model.ItineraryItem.ItemType itemType4;
        String facilityName;
        DateTimeRange dateTimeRange6;
        int i3;
        String[] strArr4;
        List guests;
        ArrayList arrayList;
        Iterator it2;
        String str8;
        String slot;
        com.disney.wdpro.recommender.services.model.ItineraryItem.ParkPassSlot parkPassSlotDetermineSlotForParkPass;
        DateTimeRange dateTimeRange7;
        DateTimeRange dateTimeRange8;
        ReservationType reservationTypeFindReservationType;
        DateTimeRange dateTimeRange9;
        ParkPassTicketCount parkPassTicketCount2;
        DateTimeRange dateTimeRange10;
        DateTimeRange dateTimeRange11;
        ParkPassTicketCount parkPassTicketCount3;
        String displayStartTime;
        String displayEndTime;
        int i4 = 0;
        Intrinsics.checkNotNullParameter(itineraryEntities, "itineraryEntities");
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        for (Object obj : itineraryEntities) {
            if (((ItineraryItem) obj).getId() != null) {
                arrayList3.add(obj);
            }
        }
        Iterator it3 = arrayList3.iterator();
        while (it3.hasNext()) {
            FastPassItem fastPassItem = (ItineraryItem) it3.next();
            Date startDateTime = fastPassItem.getStartDateTime();
            if (startDateTime == null) {
                it3 = it3;
                i3 = i4;
                arrayList2 = arrayList2;
            } else {
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat(RecommenderServiceConstants.ITINERARY_DATE_FORMAT, Locale.getDefault());
                SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat(RecommenderServiceConstants.TIME_DISPLAY_FORMAT, Locale.getDefault());
                simpleDateFormat.setTimeZone(this.time.F());
                simpleDateFormat2.setTimeZone(this.time.F());
                RecommenderItineraryUtils.Companion companion = RecommenderItineraryUtils.Companion;
                Date dateDetermineEndDate = companion.determineEndDate(startDateTime, fastPassItem.getEndDateTime(), this.time);
                String str9 = simpleDateFormat.format(startDateTime);
                String str10 = simpleDateFormat.format(dateDetermineEndDate);
                String strConvertTimeHHmmssToHHmmaa = simpleDateFormat2.format(startDateTime);
                String strConvertTimeHHmmssToHHmmaa2 = simpleDateFormat2.format(dateDetermineEndDate);
                String id3 = fastPassItem.getId();
                String strSubstringBefore$default = id3 != null ? StringsKt.substringBefore$default(id3, ScanAndGoConstantsKt.SEMI_COLON_CHARACTER, (String) null, 2, (Object) null) : null;
                if (strSubstringBefore$default == null) {
                    strSubstringBefore$default = "";
                }
                ItineraryFacilityItem itineraryFacilityItem = fastPassItem instanceof ItineraryFacilityItem ? (ItineraryFacilityItem) fastPassItem : null;
                if (itineraryFacilityItem != null) {
                    facilityId = itineraryFacilityItem.getFacilityId();
                    Unit unit = Unit.INSTANCE;
                } else {
                    facilityId = null;
                }
                FastPassItem fastPassItem2 = fastPassItem instanceof FastPassItem ? fastPassItem : null;
                String str11 = "80007944;entityType=theme-park";
                String reservationNumber = strSubstringBefore$default;
                if (fastPassItem2 != null) {
                    String parkPassDeeplink = this.myPlansRepository.getParkPassDeeplink();
                    FastPassItem fastPassItem3 = fastPassItem;
                    if (fastPassItem3.getDisplayStartTime() == null || (((displayStartTime = fastPassItem3.getDisplayStartTime()) != null && displayStartTime.length() == 0) || fastPassItem3.getDisplayEndTime() == null || ((displayEndTime = fastPassItem3.getDisplayEndTime()) != null && displayEndTime.length() == 0))) {
                        str8 = parkPassDeeplink;
                        str = "";
                    } else {
                        str8 = parkPassDeeplink;
                        str = "";
                        if (fastPassItem3.getKind() == LineEntitlementKind.PARK_PASS) {
                            IDateTimeUtils iDateTimeUtils = this.dateTimeUtils;
                            String displayStartTime2 = fastPassItem3.getDisplayStartTime();
                            Intrinsics.checkNotNullExpressionValue(displayStartTime2, "getDisplayStartTime(...)");
                            strConvertTimeHHmmssToHHmmaa = iDateTimeUtils.convertTimeHHmmssToHHmmaa(displayStartTime2);
                            IDateTimeUtils iDateTimeUtils2 = this.dateTimeUtils;
                            String displayEndTime2 = fastPassItem3.getDisplayEndTime();
                            Intrinsics.checkNotNullExpressionValue(displayEndTime2, "getDisplayEndTime(...)");
                            strConvertTimeHHmmssToHHmmaa2 = iDateTimeUtils2.convertTimeHHmmssToHHmmaa(displayEndTime2);
                        }
                        slot = fastPassItem2.getSlot();
                        if (slot != null || StringsKt.isBlank(slot)) {
                            parkPassSlotDetermineSlotForParkPass = null;
                        } else {
                            String slot2 = fastPassItem2.getSlot();
                            Intrinsics.checkNotNullExpressionValue(slot2, "getSlot(...)");
                            parkPassSlotDetermineSlotForParkPass = companion.determineSlotForParkPass(slot2);
                        }
                        if (fastPassItem2.isAllDay()) {
                            dateTimeRange8 = new DateTimeRange(str9, str10, strConvertTimeHHmmssToHHmmaa, strConvertTimeHHmmssToHHmmaa2);
                            dateTimeRange7 = null;
                        } else {
                            dateTimeRange7 = new DateTimeRange(str9, str10, strConvertTimeHHmmssToHHmmaa, strConvertTimeHHmmssToHHmmaa2);
                            dateTimeRange8 = null;
                        }
                        boolean zHasMultipleParks = fastPassItem2.hasMultipleParks();
                        boolean zHasMultipleExperiences = fastPassItem2.hasMultipleExperiences();
                        com.disney.wdpro.recommender.services.model.ItineraryItem.ParkPassSlot parkPassSlot2 = parkPassSlotDetermineSlotForParkPass;
                        reservationTypeFindReservationType = ReservationType.findReservationType(fastPassItem2.getReservationType());
                        dateTimeRange9 = dateTimeRange7;
                        if (reservationTypeFindReservationType == ReservationType.ANIMAL_KINGDOM_PARK) {
                            dateTimeRange8 = new DateTimeRange(str9, str10, strConvertTimeHHmmssToHHmmaa, strConvertTimeHHmmssToHHmmaa2);
                            DateTimeRange dateTimeRange12 = new DateTimeRange(str9, str10, strConvertTimeHHmmssToHHmmaa, strConvertTimeHHmmssToHHmmaa2);
                            dateTimeRange11 = new DateTimeRange(str9, str10, strConvertTimeHHmmssToHHmmaa, strConvertTimeHHmmssToHHmmaa2);
                            itemType = com.disney.wdpro.recommender.services.model.ItineraryItem.ItemType.PP;
                            dateTimeRange9 = dateTimeRange12;
                            facilityId = "80007823;entityType=theme-park";
                        } else if (reservationTypeFindReservationType == ReservationType.EPCOT_PARK) {
                            dateTimeRange8 = new DateTimeRange(str9, str10, strConvertTimeHHmmssToHHmmaa, strConvertTimeHHmmssToHHmmaa2);
                            DateTimeRange dateTimeRange13 = new DateTimeRange(str9, str10, strConvertTimeHHmmssToHHmmaa, strConvertTimeHHmmssToHHmmaa2);
                            dateTimeRange11 = new DateTimeRange(str9, str10, strConvertTimeHHmmssToHHmmaa, strConvertTimeHHmmssToHHmmaa2);
                            itemType = com.disney.wdpro.recommender.services.model.ItineraryItem.ItemType.PP;
                            dateTimeRange9 = dateTimeRange13;
                            facilityId = "80007838;entityType=theme-park";
                        } else if (reservationTypeFindReservationType == ReservationType.HOLLYWOOD_STUDIOS_PARK) {
                            dateTimeRange8 = new DateTimeRange(str9, str10, strConvertTimeHHmmssToHHmmaa, strConvertTimeHHmmssToHHmmaa2);
                            DateTimeRange dateTimeRange14 = new DateTimeRange(str9, str10, strConvertTimeHHmmssToHHmmaa, strConvertTimeHHmmssToHHmmaa2);
                            dateTimeRange11 = new DateTimeRange(str9, str10, strConvertTimeHHmmssToHHmmaa, strConvertTimeHHmmssToHHmmaa2);
                            itemType = com.disney.wdpro.recommender.services.model.ItineraryItem.ItemType.PP;
                            dateTimeRange9 = dateTimeRange14;
                            facilityId = "80007998;entityType=theme-park";
                        } else {
                            if (reservationTypeFindReservationType == ReservationType.MAGIC_KINGDOM_PARK) {
                                dateTimeRange8 = new DateTimeRange(str9, str10, strConvertTimeHHmmssToHHmmaa, strConvertTimeHHmmssToHHmmaa2);
                                DateTimeRange dateTimeRange15 = new DateTimeRange(str9, str10, strConvertTimeHHmmssToHHmmaa, strConvertTimeHHmmssToHHmmaa2);
                                dateTimeRange11 = new DateTimeRange(str9, str10, strConvertTimeHHmmssToHHmmaa, strConvertTimeHHmmssToHHmmaa2);
                                itemType = com.disney.wdpro.recommender.services.model.ItineraryItem.ItemType.PP;
                                dateTimeRange9 = dateTimeRange15;
                                facilityId = "80007944;entityType=theme-park";
                            } else {
                                if (Intrinsics.areEqual(fastPassItem2.getReservationType(), "DISNEYLAND_PARK")) {
                                    dateTimeRange8 = new DateTimeRange(str9, str10, strConvertTimeHHmmssToHHmmaa, strConvertTimeHHmmssToHHmmaa2);
                                    dateTimeRange10 = new DateTimeRange(str9, str10, strConvertTimeHHmmssToHHmmaa, strConvertTimeHHmmssToHHmmaa2);
                                    dateTimeRange11 = new DateTimeRange(str9, str10, strConvertTimeHHmmssToHHmmaa, strConvertTimeHHmmssToHHmmaa2);
                                    itemType = com.disney.wdpro.recommender.services.model.ItineraryItem.ItemType.PP;
                                    parkPassTicketCount3 = new ParkPassTicketCount(Integer.valueOf(fastPassItem2.getGuests().size()), 0);
                                    facilityId = "330339;entityType=theme-park";
                                } else if (Intrinsics.areEqual(fastPassItem2.getReservationType(), "CALIFORNIA_ADVENTURE_PARK")) {
                                    dateTimeRange8 = new DateTimeRange(str9, str10, strConvertTimeHHmmssToHHmmaa, strConvertTimeHHmmssToHHmmaa2);
                                    dateTimeRange10 = new DateTimeRange(str9, str10, strConvertTimeHHmmssToHHmmaa, strConvertTimeHHmmssToHHmmaa2);
                                    dateTimeRange11 = new DateTimeRange(str9, str10, strConvertTimeHHmmssToHHmmaa, strConvertTimeHHmmssToHHmmaa2);
                                    com.disney.wdpro.recommender.services.model.ItineraryItem.ItemType itemType5 = com.disney.wdpro.recommender.services.model.ItineraryItem.ItemType.PP;
                                    parkPassTicketCount3 = new ParkPassTicketCount(0, Integer.valueOf(fastPassItem2.getGuests().size()));
                                    facilityId = "336894;entityType=theme-park";
                                    itemType = itemType5;
                                } else {
                                    if (fastPassItem2.getSubType().equals(FastPassSubtype.NON_STANDARD)) {
                                        itemType = com.disney.wdpro.recommender.services.model.ItineraryItem.ItemType.NON_STANDARD;
                                        itemSubType = null;
                                    } else {
                                        if (fastPassItem2.getSubType().equals(FastPassSubtype.DAS)) {
                                            itemType = com.disney.wdpro.recommender.services.model.ItineraryItem.ItemType.NON_STANDARD;
                                            itemSubType = com.disney.wdpro.recommender.services.model.ItineraryItem.ItemSubType.DAS;
                                        } else {
                                            itemSubType = null;
                                            dateTimeRange = null;
                                            itemType = null;
                                        }
                                        parkPassTicketCount2 = null;
                                    }
                                    dateTimeRange = null;
                                    parkPassTicketCount2 = null;
                                }
                                parkPassTicketCount2 = parkPassTicketCount3;
                                dateTimeRange9 = dateTimeRange10;
                                dateTimeRange = dateTimeRange11;
                                itemSubType = null;
                            }
                            Unit unit2 = Unit.INSTANCE;
                            parkPassTicketCount = parkPassTicketCount2;
                            str2 = str8;
                            parkPassSlot = parkPassSlot2;
                            dateTimeRange2 = dateTimeRange8;
                            dateTimeRange3 = dateTimeRange9;
                            z2 = zHasMultipleExperiences;
                            z = zHasMultipleParks;
                        }
                        parkPassTicketCount2 = null;
                        dateTimeRange = dateTimeRange11;
                        itemSubType = null;
                        Unit unit3 = Unit.INSTANCE;
                        parkPassTicketCount = parkPassTicketCount2;
                        str2 = str8;
                        parkPassSlot = parkPassSlot2;
                        dateTimeRange2 = dateTimeRange8;
                        dateTimeRange3 = dateTimeRange9;
                        z2 = zHasMultipleExperiences;
                        z = zHasMultipleParks;
                    }
                    if (fastPassItem3.getKind() == LineEntitlementKind.PARK_PASS && this.destinationCode == DestinationCode.DLR) {
                        strConvertTimeHHmmssToHHmmaa = str;
                        strConvertTimeHHmmssToHHmmaa2 = strConvertTimeHHmmssToHHmmaa;
                    }
                    slot = fastPassItem2.getSlot();
                    if (slot != null) {
                        parkPassSlotDetermineSlotForParkPass = null;
                    } else {
                        parkPassSlotDetermineSlotForParkPass = null;
                    }
                    if (fastPassItem2.isAllDay()) {
                        dateTimeRange8 = new DateTimeRange(str9, str10, strConvertTimeHHmmssToHHmmaa, strConvertTimeHHmmssToHHmmaa2);
                        dateTimeRange7 = null;
                    } else {
                        dateTimeRange7 = new DateTimeRange(str9, str10, strConvertTimeHHmmssToHHmmaa, strConvertTimeHHmmssToHHmmaa2);
                        dateTimeRange8 = null;
                    }
                    boolean zHasMultipleParks2 = fastPassItem2.hasMultipleParks();
                    boolean zHasMultipleExperiences2 = fastPassItem2.hasMultipleExperiences();
                    com.disney.wdpro.recommender.services.model.ItineraryItem.ParkPassSlot parkPassSlot3 = parkPassSlotDetermineSlotForParkPass;
                    reservationTypeFindReservationType = ReservationType.findReservationType(fastPassItem2.getReservationType());
                    dateTimeRange9 = dateTimeRange7;
                    if (reservationTypeFindReservationType == ReservationType.ANIMAL_KINGDOM_PARK) {
                        dateTimeRange8 = new DateTimeRange(str9, str10, strConvertTimeHHmmssToHHmmaa, strConvertTimeHHmmssToHHmmaa2);
                        DateTimeRange dateTimeRange16 = new DateTimeRange(str9, str10, strConvertTimeHHmmssToHHmmaa, strConvertTimeHHmmssToHHmmaa2);
                        dateTimeRange11 = new DateTimeRange(str9, str10, strConvertTimeHHmmssToHHmmaa, strConvertTimeHHmmssToHHmmaa2);
                        itemType = com.disney.wdpro.recommender.services.model.ItineraryItem.ItemType.PP;
                        dateTimeRange9 = dateTimeRange16;
                        facilityId = "80007823;entityType=theme-park";
                    } else if (reservationTypeFindReservationType == ReservationType.EPCOT_PARK) {
                        dateTimeRange8 = new DateTimeRange(str9, str10, strConvertTimeHHmmssToHHmmaa, strConvertTimeHHmmssToHHmmaa2);
                        DateTimeRange dateTimeRange17 = new DateTimeRange(str9, str10, strConvertTimeHHmmssToHHmmaa, strConvertTimeHHmmssToHHmmaa2);
                        dateTimeRange11 = new DateTimeRange(str9, str10, strConvertTimeHHmmssToHHmmaa, strConvertTimeHHmmssToHHmmaa2);
                        itemType = com.disney.wdpro.recommender.services.model.ItineraryItem.ItemType.PP;
                        dateTimeRange9 = dateTimeRange17;
                        facilityId = "80007838;entityType=theme-park";
                    } else if (reservationTypeFindReservationType == ReservationType.HOLLYWOOD_STUDIOS_PARK) {
                        dateTimeRange8 = new DateTimeRange(str9, str10, strConvertTimeHHmmssToHHmmaa, strConvertTimeHHmmssToHHmmaa2);
                        DateTimeRange dateTimeRange18 = new DateTimeRange(str9, str10, strConvertTimeHHmmssToHHmmaa, strConvertTimeHHmmssToHHmmaa2);
                        dateTimeRange11 = new DateTimeRange(str9, str10, strConvertTimeHHmmssToHHmmaa, strConvertTimeHHmmssToHHmmaa2);
                        itemType = com.disney.wdpro.recommender.services.model.ItineraryItem.ItemType.PP;
                        dateTimeRange9 = dateTimeRange18;
                        facilityId = "80007998;entityType=theme-park";
                    } else {
                        if (reservationTypeFindReservationType == ReservationType.MAGIC_KINGDOM_PARK) {
                            dateTimeRange8 = new DateTimeRange(str9, str10, strConvertTimeHHmmssToHHmmaa, strConvertTimeHHmmssToHHmmaa2);
                            DateTimeRange dateTimeRange19 = new DateTimeRange(str9, str10, strConvertTimeHHmmssToHHmmaa, strConvertTimeHHmmssToHHmmaa2);
                            dateTimeRange11 = new DateTimeRange(str9, str10, strConvertTimeHHmmssToHHmmaa, strConvertTimeHHmmssToHHmmaa2);
                            itemType = com.disney.wdpro.recommender.services.model.ItineraryItem.ItemType.PP;
                            dateTimeRange9 = dateTimeRange19;
                            facilityId = "80007944;entityType=theme-park";
                        } else {
                            if (Intrinsics.areEqual(fastPassItem2.getReservationType(), "DISNEYLAND_PARK")) {
                                dateTimeRange8 = new DateTimeRange(str9, str10, strConvertTimeHHmmssToHHmmaa, strConvertTimeHHmmssToHHmmaa2);
                                dateTimeRange10 = new DateTimeRange(str9, str10, strConvertTimeHHmmssToHHmmaa, strConvertTimeHHmmssToHHmmaa2);
                                dateTimeRange11 = new DateTimeRange(str9, str10, strConvertTimeHHmmssToHHmmaa, strConvertTimeHHmmssToHHmmaa2);
                                itemType = com.disney.wdpro.recommender.services.model.ItineraryItem.ItemType.PP;
                                parkPassTicketCount3 = new ParkPassTicketCount(Integer.valueOf(fastPassItem2.getGuests().size()), 0);
                                facilityId = "330339;entityType=theme-park";
                            } else if (Intrinsics.areEqual(fastPassItem2.getReservationType(), "CALIFORNIA_ADVENTURE_PARK")) {
                                dateTimeRange8 = new DateTimeRange(str9, str10, strConvertTimeHHmmssToHHmmaa, strConvertTimeHHmmssToHHmmaa2);
                                dateTimeRange10 = new DateTimeRange(str9, str10, strConvertTimeHHmmssToHHmmaa, strConvertTimeHHmmssToHHmmaa2);
                                dateTimeRange11 = new DateTimeRange(str9, str10, strConvertTimeHHmmssToHHmmaa, strConvertTimeHHmmssToHHmmaa2);
                                com.disney.wdpro.recommender.services.model.ItineraryItem.ItemType itemType6 = com.disney.wdpro.recommender.services.model.ItineraryItem.ItemType.PP;
                                parkPassTicketCount3 = new ParkPassTicketCount(0, Integer.valueOf(fastPassItem2.getGuests().size()));
                                facilityId = "336894;entityType=theme-park";
                                itemType = itemType6;
                            } else {
                                if (fastPassItem2.getSubType().equals(FastPassSubtype.NON_STANDARD)) {
                                    itemType = com.disney.wdpro.recommender.services.model.ItineraryItem.ItemType.NON_STANDARD;
                                    itemSubType = null;
                                } else {
                                    if (fastPassItem2.getSubType().equals(FastPassSubtype.DAS)) {
                                        itemType = com.disney.wdpro.recommender.services.model.ItineraryItem.ItemType.NON_STANDARD;
                                        itemSubType = com.disney.wdpro.recommender.services.model.ItineraryItem.ItemSubType.DAS;
                                    } else {
                                        itemSubType = null;
                                        dateTimeRange = null;
                                        itemType = null;
                                    }
                                    parkPassTicketCount2 = null;
                                }
                                dateTimeRange = null;
                                parkPassTicketCount2 = null;
                            }
                            parkPassTicketCount2 = parkPassTicketCount3;
                            dateTimeRange9 = dateTimeRange10;
                            dateTimeRange = dateTimeRange11;
                            itemSubType = null;
                        }
                        Unit unit4 = Unit.INSTANCE;
                        parkPassTicketCount = parkPassTicketCount2;
                        str2 = str8;
                        parkPassSlot = parkPassSlot3;
                        dateTimeRange2 = dateTimeRange8;
                        dateTimeRange3 = dateTimeRange9;
                        z2 = zHasMultipleExperiences2;
                        z = zHasMultipleParks2;
                    }
                    parkPassTicketCount2 = null;
                    dateTimeRange = dateTimeRange11;
                    itemSubType = null;
                    Unit unit5 = Unit.INSTANCE;
                    parkPassTicketCount = parkPassTicketCount2;
                    str2 = str8;
                    parkPassSlot = parkPassSlot3;
                    dateTimeRange2 = dateTimeRange8;
                    dateTimeRange3 = dateTimeRange9;
                    z2 = zHasMultipleExperiences2;
                    z = zHasMultipleParks2;
                } else {
                    str = "";
                    itemSubType = null;
                    dateTimeRange = null;
                    itemType = null;
                    dateTimeRange2 = null;
                    z = false;
                    z2 = false;
                    dateTimeRange3 = null;
                    parkPassTicketCount = null;
                    str2 = null;
                    parkPassSlot = null;
                }
                if (fastPassItem instanceof NDREItem) {
                    itemType4 = com.disney.wdpro.recommender.services.model.ItineraryItem.ItemType.EEC;
                    facilityName = ((NDREItem) fastPassItem).getFacilityName();
                    dateTimeRange6 = new DateTimeRange(str9, str10, strConvertTimeHHmmssToHHmmaa, strConvertTimeHHmmssToHHmmaa2);
                } else {
                    if (fastPassItem instanceof DiningItem) {
                        itemType4 = com.disney.wdpro.recommender.services.model.ItineraryItem.ItemType.TSR;
                        facilityName = ((DiningItem) fastPassItem).getFacilityName();
                        dateTimeRange6 = new DateTimeRange(str9, str10, strConvertTimeHHmmssToHHmmaa, strConvertTimeHHmmssToHHmmaa2);
                    } else {
                        if (fastPassItem instanceof NonBookableItem) {
                            com.disney.wdpro.recommender.services.model.ItineraryItem.ItemType itemType7 = com.disney.wdpro.recommender.services.model.ItineraryItem.ItemType.NBI;
                            itemSubType2 = itemSubType;
                            dateTimeRange5 = new DateTimeRange(str9, str10, strConvertTimeHHmmssToHHmmaa, strConvertTimeHHmmssToHHmmaa2);
                            itemType2 = itemType7;
                            dateTimeRange4 = dateTimeRange3;
                            i = 10;
                        } else {
                            boolean z4 = fastPassItem instanceof LineEntitlementItem;
                            if (z4) {
                                DateTimeRange dateTimeRange20 = new DateTimeRange(str9, str10, strConvertTimeHHmmssToHHmmaa, strConvertTimeHHmmssToHHmmaa2);
                                LineEntitlementItem lineEntitlementItem = z4 ? (LineEntitlementItem) fastPassItem : null;
                                if (lineEntitlementItem != null) {
                                    if (lineEntitlementItem.getKind() == LineEntitlementKind.STANDARD) {
                                        itemType = com.disney.wdpro.recommender.services.model.ItineraryItem.ItemType.EA;
                                    } else if (lineEntitlementItem.getKind() == LineEntitlementKind.FLEX) {
                                        itemType = com.disney.wdpro.recommender.services.model.ItineraryItem.ItemType.FLEX_EA;
                                    } else {
                                        if (lineEntitlementItem.getKind() == LineEntitlementKind.DAS) {
                                            itemType3 = com.disney.wdpro.recommender.services.model.ItineraryItem.ItemType.NON_STANDARD;
                                            itemSubType3 = com.disney.wdpro.recommender.services.model.ItineraryItem.ItemSubType.DAS;
                                        } else {
                                            if (lineEntitlementItem.getKind() == LineEntitlementKind.FDS) {
                                                itemType3 = com.disney.wdpro.recommender.services.model.ItineraryItem.ItemType.NON_STANDARD;
                                                itemSubType3 = com.disney.wdpro.recommender.services.model.ItineraryItem.ItemSubType.FDS;
                                            } else if (lineEntitlementItem.getKind() == LineEntitlementKind.PARK_PASS) {
                                                itemType = com.disney.wdpro.recommender.services.model.ItineraryItem.ItemType.PP;
                                                ReservationType reservationTypeFindReservationType2 = ReservationType.findReservationType(lineEntitlementItem.getReservationType());
                                                if (reservationTypeFindReservationType2 == ReservationType.ANIMAL_KINGDOM_PARK) {
                                                    DateTimeRange dateTimeRange21 = new DateTimeRange(str9, str10, strConvertTimeHHmmssToHHmmaa, strConvertTimeHHmmssToHHmmaa2);
                                                    dateTimeRange20 = new DateTimeRange(str9, str10, strConvertTimeHHmmssToHHmmaa, strConvertTimeHHmmssToHHmmaa2);
                                                    dateTimeRange2 = dateTimeRange21;
                                                    dateTimeRange = new DateTimeRange(str9, str10, strConvertTimeHHmmssToHHmmaa, strConvertTimeHHmmssToHHmmaa2);
                                                    str11 = "80007823;entityType=theme-park";
                                                } else if (reservationTypeFindReservationType2 == ReservationType.EPCOT_PARK) {
                                                    DateTimeRange dateTimeRange22 = new DateTimeRange(str9, str10, strConvertTimeHHmmssToHHmmaa, strConvertTimeHHmmssToHHmmaa2);
                                                    dateTimeRange20 = new DateTimeRange(str9, str10, strConvertTimeHHmmssToHHmmaa, strConvertTimeHHmmssToHHmmaa2);
                                                    dateTimeRange2 = dateTimeRange22;
                                                    dateTimeRange = new DateTimeRange(str9, str10, strConvertTimeHHmmssToHHmmaa, strConvertTimeHHmmssToHHmmaa2);
                                                    str11 = "80007838;entityType=theme-park";
                                                } else if (reservationTypeFindReservationType2 == ReservationType.HOLLYWOOD_STUDIOS_PARK) {
                                                    DateTimeRange dateTimeRange23 = new DateTimeRange(str9, str10, strConvertTimeHHmmssToHHmmaa, strConvertTimeHHmmssToHHmmaa2);
                                                    dateTimeRange20 = new DateTimeRange(str9, str10, strConvertTimeHHmmssToHHmmaa, strConvertTimeHHmmssToHHmmaa2);
                                                    dateTimeRange2 = dateTimeRange23;
                                                    dateTimeRange = new DateTimeRange(str9, str10, strConvertTimeHHmmssToHHmmaa, strConvertTimeHHmmssToHHmmaa2);
                                                    str11 = "80007998;entityType=theme-park";
                                                } else if (reservationTypeFindReservationType2 == ReservationType.MAGIC_KINGDOM_PARK) {
                                                    DateTimeRange dateTimeRange24 = new DateTimeRange(str9, str10, strConvertTimeHHmmssToHHmmaa, strConvertTimeHHmmssToHHmmaa2);
                                                    dateTimeRange20 = new DateTimeRange(str9, str10, strConvertTimeHHmmssToHHmmaa, strConvertTimeHHmmssToHHmmaa2);
                                                    dateTimeRange2 = dateTimeRange24;
                                                    dateTimeRange = new DateTimeRange(str9, str10, strConvertTimeHHmmssToHHmmaa, strConvertTimeHHmmssToHHmmaa2);
                                                }
                                            } else {
                                                itemType = com.disney.wdpro.recommender.services.model.ItineraryItem.ItemType.NON_STANDARD;
                                            }
                                            if (itemType != com.disney.wdpro.recommender.services.model.ItineraryItem.ItemType.EA || itemType == com.disney.wdpro.recommender.services.model.ItineraryItem.ItemType.FLEX_EA || itemType == com.disney.wdpro.recommender.services.model.ItineraryItem.ItemType.NON_STANDARD) {
                                                List guests2 = lineEntitlementItem.getGuests();
                                                Intrinsics.checkNotNullExpressionValue(guests2, "getGuests(...)");
                                                list2 = guests2;
                                                if (!(list2 instanceof Collection) && list2.isEmpty()) {
                                                    z3 = false;
                                                    break;
                                                }
                                                it = list2.iterator();
                                                while (true) {
                                                    if (!it.hasNext()) {
                                                        z3 = false;
                                                        break;
                                                    }
                                                    if (((Guest) it.next()).isRedeemable()) {
                                                        z3 = true;
                                                        break;
                                                    }
                                                }
                                                boolValueOf = Boolean.valueOf(z3);
                                            } else {
                                                boolValueOf = null;
                                            }
                                            Unit unit6 = Unit.INSTANCE;
                                            facilityId = str11;
                                        }
                                        com.disney.wdpro.recommender.services.model.ItineraryItem.ItemSubType itemSubType4 = itemSubType3;
                                        itemType = itemType3;
                                        itemSubType = itemSubType4;
                                    }
                                    str11 = facilityId;
                                    if (itemType != com.disney.wdpro.recommender.services.model.ItineraryItem.ItemType.EA) {
                                        List guests3 = lineEntitlementItem.getGuests();
                                        Intrinsics.checkNotNullExpressionValue(guests3, "getGuests(...)");
                                        list2 = guests3;
                                        if (!(list2 instanceof Collection)) {
                                            it = list2.iterator();
                                            while (true) {
                                                if (!it.hasNext()) {
                                                    z3 = false;
                                                    break;
                                                }
                                                if (((Guest) it.next()).isRedeemable()) {
                                                    z3 = true;
                                                    break;
                                                }
                                            }
                                        } else {
                                            it = list2.iterator();
                                            while (true) {
                                                if (!it.hasNext()) {
                                                    z3 = false;
                                                    break;
                                                }
                                                if (((Guest) it.next()).isRedeemable()) {
                                                    z3 = true;
                                                    break;
                                                }
                                            }
                                        }
                                        boolValueOf = Boolean.valueOf(z3);
                                    } else {
                                        List guests4 = lineEntitlementItem.getGuests();
                                        Intrinsics.checkNotNullExpressionValue(guests4, "getGuests(...)");
                                        list2 = guests4;
                                        if (!(list2 instanceof Collection)) {
                                            it = list2.iterator();
                                            while (true) {
                                                if (!it.hasNext()) {
                                                    z3 = false;
                                                    break;
                                                }
                                                if (((Guest) it.next()).isRedeemable()) {
                                                    z3 = true;
                                                    break;
                                                }
                                            }
                                        } else {
                                            it = list2.iterator();
                                            while (true) {
                                                if (!it.hasNext()) {
                                                    z3 = false;
                                                    break;
                                                }
                                                if (((Guest) it.next()).isRedeemable()) {
                                                    z3 = true;
                                                    break;
                                                }
                                            }
                                        }
                                        boolValueOf = Boolean.valueOf(z3);
                                    }
                                    Unit unit7 = Unit.INSTANCE;
                                    facilityId = str11;
                                } else {
                                    boolValueOf = null;
                                }
                                itemSubType2 = itemSubType;
                                dateTimeRange5 = dateTimeRange;
                                arrayList2 = arrayList2;
                                itemType2 = itemType;
                                bool = boolValueOf;
                                facilityId = facilityId;
                                reservationNumber = reservationNumber;
                                dateTimeRange2 = dateTimeRange2;
                                dateTimeRange4 = dateTimeRange20;
                                i = 10;
                                strArr2 = null;
                                strArr = null;
                                str3 = null;
                                resort = null;
                                itineraryQueuePosition = null;
                                note = null;
                            } else if (fastPassItem instanceof PersonalScheduleItem) {
                                com.disney.wdpro.recommender.services.model.ItineraryItem.ItemType itemType8 = com.disney.wdpro.recommender.services.model.ItineraryItem.ItemType.PERSONAL_SCHEDULE;
                                DateTimeRange dateTimeRange25 = new DateTimeRange(str9, str10, strConvertTimeHHmmssToHHmmaa, strConvertTimeHHmmssToHHmmaa2);
                                PersonalScheduleItem personalScheduleItem = (PersonalScheduleItem) fastPassItem;
                                String facilityName2 = personalScheduleItem.getFacilityName();
                                if (facilityName2 == null) {
                                    facilityName2 = str;
                                }
                                itemSubType2 = itemSubType;
                                dateTimeRange5 = dateTimeRange;
                                arrayList2 = arrayList2;
                                itemType2 = itemType8;
                                dateTimeRange4 = dateTimeRange25;
                                note = new Note(facilityName2, personalScheduleItem.getEntitlementName(), personalScheduleItem.getDescription());
                                facilityId = facilityId;
                                reservationNumber = reservationNumber;
                                dateTimeRange2 = dateTimeRange2;
                                i = 10;
                                strArr2 = null;
                                strArr = null;
                                str3 = null;
                                resort = null;
                                itineraryQueuePosition = null;
                                bool = null;
                            } else if (fastPassItem instanceof DlrResortItem) {
                                DlrResortItem dlrResortItem = (DlrResortItem) fastPassItem;
                                DashboardContract dashboardContractBuild = new DashboardContract.Builder(dlrResortItem, this.myPlansDashboardRepository, this.time, this.context).build();
                                com.disney.wdpro.recommender.services.model.ItineraryItem.ItemType itemType9 = com.disney.wdpro.recommender.services.model.ItineraryItem.ItemType.RESORT;
                                DateTimeRange dateTimeRange26 = new DateTimeRange(str9, str10, strConvertTimeHHmmssToHHmmaa, strConvertTimeHHmmssToHHmmaa2);
                                List accommodations = dlrResortItem.getAccommodations();
                                DlrAccommodation dlrAccommodation = accommodations != null ? (DlrAccommodation) CollectionsKt.firstOrNull(accommodations) : null;
                                if (dlrAccommodation != null) {
                                    try {
                                        status3 = dlrAccommodation.getStatus();
                                    } catch (Exception unused) {
                                        strValueOf = null;
                                    }
                                } else {
                                    status3 = null;
                                }
                                strValueOf = String.valueOf(status3);
                                if (this.destinationCode != DestinationCode.DLR) {
                                    bool3 = null;
                                } else if ((dlrAccommodation != null ? dlrAccommodation.getStatus() : null) == AccommodationStatus.OLCO_ELIGIBLE) {
                                    bool3 = Boolean.TRUE;
                                } else {
                                    bool3 = null;
                                }
                                String reservationNumber2 = dlrResortItem.getReservationNumber();
                                String confirmationNumber = dlrResortItem.getConfirmationNumber();
                                DlrOlciEligibility olciEligibility = dlrResortItem.getOlciEligibility();
                                if (olciEligibility == null || (status4 = olciEligibility.getStatus()) == null || (status5 = status4.getStatus()) == null) {
                                    str7 = null;
                                } else {
                                    String upperCase = status5.toUpperCase(Locale.ROOT);
                                    Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                                    str7 = upperCase;
                                }
                                Resort resort2 = new Resort(strValueOf, confirmationNumber, reservationNumber2, null, str7, bool3, null, null, null, dashboardContractBuild, dlrAccommodation != null ? dlrAccommodation.getCode() : null, 456, null);
                                String facilityId2 = dlrAccommodation != null ? dlrAccommodation.getFacilityId() : null;
                                itemSubType2 = itemSubType;
                                itemType2 = itemType9;
                                arrayList2 = arrayList2;
                                reservationNumber = (dlrAccommodation == null || (id2 = dlrAccommodation.getId()) == null) ? dlrResortItem.getReservationNumber() : id2;
                                dateTimeRange4 = dateTimeRange26;
                                dateTimeRange5 = dateTimeRange4;
                                dateTimeRange2 = dateTimeRange5;
                                facilityId = facilityId2;
                                resort = resort2;
                                i = 10;
                                strArr2 = null;
                                strArr = null;
                                str3 = null;
                                itineraryQueuePosition = null;
                                note = null;
                                bool = null;
                            } else if (fastPassItem instanceof ResortItem) {
                                ResortItem resortItem = (ResortItem) fastPassItem;
                                ResortCardViewModel resortCardViewModel = this.resortCardManager.getResortCardViewModel(resortItem);
                                com.disney.wdpro.recommender.services.model.ItineraryItem.ItemType itemType10 = com.disney.wdpro.recommender.services.model.ItineraryItem.ItemType.RESORT;
                                DateTimeRange dateTimeRange27 = new DateTimeRange(str9, str10, strConvertTimeHHmmssToHHmmaa, strConvertTimeHHmmssToHHmmaa2);
                                List accommodations2 = resortItem.getAccommodations();
                                Accommodation accommodation = accommodations2 != null ? (Accommodation) CollectionsKt.firstOrNull(accommodations2) : null;
                                if (accommodation == null || (list = accommodation.guests) == null) {
                                    i2 = 10;
                                    strArr3 = null;
                                } else {
                                    List list3 = list;
                                    i2 = 10;
                                    ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
                                    Iterator it4 = list3.iterator();
                                    while (it4.hasNext()) {
                                        arrayList4.add(((Guest) it4.next()).getXid());
                                    }
                                    strArr3 = (String[]) arrayList4.toArray(new String[0]);
                                }
                                if (accommodation != null) {
                                    try {
                                        status = accommodation.getStatus();
                                    } catch (Exception unused2) {
                                        str5 = null;
                                    }
                                } else {
                                    status = null;
                                }
                                str5 = status;
                                if (this.destinationCode != DestinationCode.DLR) {
                                    bool2 = null;
                                } else if (Intrinsics.areEqual(accommodation != null ? accommodation.getStatus() : null, OLCI_ELIGIBLE)) {
                                    bool2 = Boolean.TRUE;
                                } else {
                                    bool2 = null;
                                }
                                String reservationNumber3 = resortItem.getReservationNumber();
                                String confirmationNumber2 = resortItem.getConfirmationNumber();
                                String travelPlanId = resortItem.getTravelPlanId();
                                OlciEligibility olciEligibility2 = resortItem.getOlciEligibility();
                                if (olciEligibility2 == null || (status2 = olciEligibility2.getStatus()) == null) {
                                    str6 = null;
                                } else {
                                    String upperCase2 = status2.toUpperCase(Locale.ROOT);
                                    Intrinsics.checkNotNullExpressionValue(upperCase2, "toUpperCase(...)");
                                    str6 = upperCase2;
                                }
                                Resort resort3 = new Resort(str5, confirmationNumber2, reservationNumber3, travelPlanId, str6, bool2, null, null, resortCardViewModel, null, null, 1728, null);
                                String facilityId3 = accommodation != null ? accommodation.getFacilityId() : null;
                                itemSubType2 = itemSubType;
                                itemType2 = itemType10;
                                arrayList2 = arrayList2;
                                reservationNumber = (accommodation == null || (id = accommodation.getId()) == null) ? resortItem.getReservationNumber() : id;
                                dateTimeRange4 = dateTimeRange27;
                                dateTimeRange5 = dateTimeRange4;
                                dateTimeRange2 = dateTimeRange5;
                                facilityId = facilityId3;
                                i = i2;
                                resort = resort3;
                                strArr = null;
                                str3 = null;
                                itineraryQueuePosition = null;
                                note = null;
                                bool = null;
                                strArr2 = strArr3;
                            } else if (fastPassItem instanceof FDSItem) {
                                com.disney.wdpro.recommender.services.model.ItineraryItem.ItemType itemType11 = com.disney.wdpro.recommender.services.model.ItineraryItem.ItemType.NON_STANDARD;
                                itemSubType2 = com.disney.wdpro.recommender.services.model.ItineraryItem.ItemSubType.FDS;
                                dateTimeRange5 = dateTimeRange;
                                itemType2 = itemType11;
                                dateTimeRange4 = new DateTimeRange(str9, str10, strConvertTimeHHmmssToHHmmaa, strConvertTimeHHmmssToHHmmaa2);
                                i = 10;
                            } else if (fastPassItem instanceof VirtualQueueItem) {
                                VirtualQueueItem virtualQueueItem = (VirtualQueueItem) fastPassItem;
                                com.disney.wdpro.recommender.services.model.ItineraryItem.ItemType itemType12 = com.disney.wdpro.recommender.services.model.ItineraryItem.ItemType.VQ;
                                String facilityId4 = virtualQueueItem.getFacilityId();
                                Queue queue = new Queue(null, virtualQueueItem.getFacilityName(), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 131069, null);
                                String expectedSummoningTime = virtualQueueItem.getExpectedSummoningTime();
                                if (expectedSummoningTime != null) {
                                    String str12 = new SimpleDateFormat(RecommenderServiceConstants.TIME_DISPLAY_FORMAT, Locale.getDefault()).format(new SimpleDateFormat("HH:mm", Locale.getDefault()).parse(expectedSummoningTime));
                                    Unit unit8 = Unit.INSTANCE;
                                    str4 = str12;
                                } else {
                                    str4 = null;
                                }
                                strArr = null;
                                com.disney.wdpro.recommender.services.model.ItineraryItem.ItemSubType itemSubType5 = itemSubType;
                                arrayList2 = arrayList2;
                                DateTimeRange dateTimeRange28 = dateTimeRange;
                                i = 10;
                                ItineraryQueuePosition itineraryQueuePosition2 = new ItineraryQueuePosition(queue, null, Boolean.valueOf(virtualQueueItem.getStatus() == VirtualQueueStatus.RELEASED), str4, Integer.valueOf(virtualQueueItem.getLineWaitTime()), null, 0, virtualQueueItem.getBoardingGroup().getName(), Integer.valueOf(virtualQueueItem.getBoardingGroup().getId()), Boolean.valueOf(virtualQueueItem.getStatus() == VirtualQueueStatus.SUMMONED), null, virtualQueueItem.getBoardingGroup().getType() == BoardingGroupType.PRIMARY ? QueueBoardingGroupType.PRIMARY : QueueBoardingGroupType.BACKUP, null, Boolean.valueOf(virtualQueueItem.getStatus() == VirtualQueueStatus.EXPIRED), null, null, 54306, null);
                                Unit unit9 = Unit.INSTANCE;
                                itineraryQueuePosition = itineraryQueuePosition2;
                                dateTimeRange2 = dateTimeRange2;
                                itemType2 = itemType12;
                                dateTimeRange4 = dateTimeRange3;
                                itemSubType2 = itemSubType5;
                                strArr2 = null;
                                str3 = null;
                                resort = null;
                                note = null;
                                bool = null;
                                fastPassItem = fastPassItem;
                                dateTimeRange5 = dateTimeRange28;
                                reservationNumber = reservationNumber;
                                facilityId = facilityId4;
                            } else {
                                com.disney.wdpro.recommender.services.model.ItineraryItem.ItemSubType itemSubType6 = itemSubType;
                                DateTimeRange dateTimeRange29 = dateTimeRange;
                                arrayList2 = arrayList2;
                                i = 10;
                                strArr = null;
                                itemType2 = itemType;
                                reservationNumber = reservationNumber;
                                dateTimeRange2 = dateTimeRange2;
                                dateTimeRange4 = dateTimeRange3;
                                itemSubType2 = itemSubType6;
                                strArr2 = null;
                                str3 = null;
                                resort = null;
                                itineraryQueuePosition = null;
                                note = null;
                                bool = null;
                                dateTimeRange5 = dateTimeRange29;
                                facilityId = facilityId;
                            }
                        }
                        strArr2 = null;
                        strArr = null;
                        str3 = null;
                        resort = null;
                        itineraryQueuePosition = null;
                        note = null;
                        bool = null;
                    }
                    if (strArr2 == null) {
                        guests = fastPassItem.getGuests();
                        if (guests != null) {
                            List list4 = guests;
                            arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list4, i));
                            it2 = list4.iterator();
                            while (it2.hasNext()) {
                                arrayList.add(((Guest) it2.next()).getXid());
                            }
                            i3 = 0;
                            strArr2 = (String[]) arrayList.toArray(new String[0]);
                        } else {
                            i3 = 0;
                            strArr4 = strArr;
                        }
                        createGenieDayOrderInfo(fastPassItem);
                        String id4 = fastPassItem.getId();
                        Intrinsics.checkNotNullExpressionValue(id4, "getId(...)");
                        arrayList2.add(new com.disney.wdpro.recommender.services.model.ItineraryItem(id4, true, reservationNumber, facilityId, str3, null, itemType2, itemSubType2, Boolean.valueOf(z), Boolean.valueOf(z2), dateTimeRange4, dateTimeRange5, dateTimeRange2, strArr4, resort, null, itineraryQueuePosition, null, null, null, null, null, null, null, note, null, null, null, null, null, null, parkPassTicketCount, null, null, null, null, null, null, bool, null, str2, parkPassSlot, null, 2130608160, 1215, null));
                    } else {
                        i3 = 0;
                    }
                    strArr4 = strArr2;
                    createGenieDayOrderInfo(fastPassItem);
                    String id5 = fastPassItem.getId();
                    Intrinsics.checkNotNullExpressionValue(id5, "getId(...)");
                    arrayList2.add(new com.disney.wdpro.recommender.services.model.ItineraryItem(id5, true, reservationNumber, facilityId, str3, null, itemType2, itemSubType2, Boolean.valueOf(z), Boolean.valueOf(z2), dateTimeRange4, dateTimeRange5, dateTimeRange2, strArr4, resort, null, itineraryQueuePosition, null, null, null, null, null, null, null, note, null, null, null, null, null, null, parkPassTicketCount, null, null, null, null, null, null, bool, null, str2, parkPassSlot, null, 2130608160, 1215, null));
                }
                itemSubType2 = itemSubType;
                dateTimeRange5 = dateTimeRange;
                arrayList2 = arrayList2;
                itemType2 = itemType4;
                str3 = facilityName;
                dateTimeRange4 = dateTimeRange6;
                facilityId = facilityId;
                reservationNumber = reservationNumber;
                dateTimeRange2 = dateTimeRange2;
                i = 10;
                strArr2 = null;
                strArr = null;
                resort = null;
                itineraryQueuePosition = null;
                note = null;
                bool = null;
                if (strArr2 == null) {
                    guests = fastPassItem.getGuests();
                    if (guests != null) {
                        List list5 = guests;
                        arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list5, i));
                        it2 = list5.iterator();
                        while (it2.hasNext()) {
                            arrayList.add(((Guest) it2.next()).getXid());
                        }
                        i3 = 0;
                        strArr2 = (String[]) arrayList.toArray(new String[0]);
                    } else {
                        i3 = 0;
                        strArr4 = strArr;
                    }
                    createGenieDayOrderInfo(fastPassItem);
                    String id6 = fastPassItem.getId();
                    Intrinsics.checkNotNullExpressionValue(id6, "getId(...)");
                    arrayList2.add(new com.disney.wdpro.recommender.services.model.ItineraryItem(id6, true, reservationNumber, facilityId, str3, null, itemType2, itemSubType2, Boolean.valueOf(z), Boolean.valueOf(z2), dateTimeRange4, dateTimeRange5, dateTimeRange2, strArr4, resort, null, itineraryQueuePosition, null, null, null, null, null, null, null, note, null, null, null, null, null, null, parkPassTicketCount, null, null, null, null, null, null, bool, null, str2, parkPassSlot, null, 2130608160, 1215, null));
                } else {
                    i3 = 0;
                }
                strArr4 = strArr2;
                createGenieDayOrderInfo(fastPassItem);
                String id7 = fastPassItem.getId();
                Intrinsics.checkNotNullExpressionValue(id7, "getId(...)");
                arrayList2.add(new com.disney.wdpro.recommender.services.model.ItineraryItem(id7, true, reservationNumber, facilityId, str3, null, itemType2, itemSubType2, Boolean.valueOf(z), Boolean.valueOf(z2), dateTimeRange4, dateTimeRange5, dateTimeRange2, strArr4, resort, null, itineraryQueuePosition, null, null, null, null, null, null, null, note, null, null, null, null, null, null, parkPassTicketCount, null, null, null, null, null, null, bool, null, str2, parkPassSlot, null, 2130608160, 1215, null));
            }
            arrayList2 = arrayList2;
            i4 = i3;
            it3 = it3;
        }
        int i5 = i4;
        ArrayList arrayList5 = arrayList2;
        DestinationCode destinationCode = this.destinationCode;
        if (destinationCode == DestinationCode.DLR && hasFuturePlans) {
            ArrayList arrayList6 = new ArrayList();
            ArrayList arrayList7 = new ArrayList();
            for (Object obj2 : arrayList5) {
                if (((com.disney.wdpro.recommender.services.model.ItineraryItem) obj2).getItemType() == com.disney.wdpro.recommender.services.model.ItineraryItem.ItemType.PP) {
                    arrayList6.add(obj2);
                } else {
                    arrayList7.add(obj2);
                }
            }
            Pair pair = new Pair(arrayList6, arrayList7);
            List<com.disney.wdpro.recommender.services.model.ItineraryItem> list6 = (List) pair.component1();
            List list7 = (List) pair.component2();
            if (!list6.isEmpty()) {
                int iIntValue = i5;
                int iIntValue2 = iIntValue;
                for (com.disney.wdpro.recommender.services.model.ItineraryItem itineraryItem : list6) {
                    if (Intrinsics.areEqual(itineraryItem.getExperienceId(), "330339;entityType=theme-park")) {
                        ParkPassTicketCount parkPassTicketCount4 = itineraryItem.getParkPassTicketCount();
                        iIntValue = (parkPassTicketCount4 == null || (dlCount = parkPassTicketCount4.getDlCount()) == null) ? i5 : dlCount.intValue();
                    } else if (Intrinsics.areEqual(itineraryItem.getExperienceId(), "336894;entityType=theme-park")) {
                        ParkPassTicketCount parkPassTicketCount5 = itineraryItem.getParkPassTicketCount();
                        iIntValue2 = (parkPassTicketCount5 == null || (dcaCount = parkPassTicketCount5.getDcaCount()) == null) ? i5 : dcaCount.intValue();
                    }
                }
                com.disney.wdpro.recommender.services.model.ItineraryItem itineraryItem2 = (com.disney.wdpro.recommender.services.model.ItineraryItem) CollectionsKt.first(list6);
                com.disney.wdpro.recommender.services.model.ItineraryItem itineraryItemCopy = itineraryItem2.copy((Integer.MAX_VALUE & 1) != 0 ? itineraryItem2.id : null, (Integer.MAX_VALUE & 2) != 0 ? itineraryItem2.isExistingPlanItem : false, (Integer.MAX_VALUE & 4) != 0 ? itineraryItem2.sourceId : null, (Integer.MAX_VALUE & 8) != 0 ? itineraryItem2.experienceId : null, (Integer.MAX_VALUE & 16) != 0 ? itineraryItem2.experienceName : null, (Integer.MAX_VALUE & 32) != 0 ? itineraryItem2.isFamilyAndFriendsPlan : null, (Integer.MAX_VALUE & 64) != 0 ? itineraryItem2.itemType : null, (Integer.MAX_VALUE & 128) != 0 ? itineraryItem2.itemSubType : null, (Integer.MAX_VALUE & 256) != 0 ? itineraryItem2.multipleParks : null, (Integer.MAX_VALUE & 512) != 0 ? itineraryItem2.multipleExperiences : null, (Integer.MAX_VALUE & ItinerarySummaryParkAdapter.ITINERARY_SUMMARY_PARK_VIEW_TYPE) != 0 ? itineraryItem2.arrivalTimeRange : null, (Integer.MAX_VALUE & 2048) != 0 ? itineraryItem2.experienceTimeRange : null, (Integer.MAX_VALUE & 4096) != 0 ? itineraryItem2.validDateRange : null, (Integer.MAX_VALUE & 8192) != 0 ? itineraryItem2.guestIds : null, (Integer.MAX_VALUE & 16384) != 0 ? itineraryItem2.resort : null, (Integer.MAX_VALUE & 32768) != 0 ? itineraryItem2.conflict : null, (Integer.MAX_VALUE & 65536) != 0 ? itineraryItem2.vqPosition : null, (Integer.MAX_VALUE & 131072) != 0 ? itineraryItem2.waitTime : null, (Integer.MAX_VALUE & 262144) != 0 ? itineraryItem2.forecastedWaitTime : null, (Integer.MAX_VALUE & 524288) != 0 ? itineraryItem2.upsell : null, (Integer.MAX_VALUE & 1048576) != 0 ? itineraryItem2.nextAvailEA : null, (Integer.MAX_VALUE & 2097152) != 0 ? itineraryItem2.queue : null, (Integer.MAX_VALUE & 4194304) != 0 ? itineraryItem2.multipleQueuesOpen : null, (Integer.MAX_VALUE & 8388608) != 0 ? itineraryItem2.multipleQueuesUpcoming : null, (Integer.MAX_VALUE & 16777216) != 0 ? itineraryItem2.noteDetails : null, (Integer.MAX_VALUE & 33554432) != 0 ? itineraryItem2.dineWalkUp : null, (Integer.MAX_VALUE & 67108864) != 0 ? itineraryItem2.mobileOrder : null, (Integer.MAX_VALUE & 134217728) != 0 ? itineraryItem2.isCheckInEnabled : null, (Integer.MAX_VALUE & 268435456) != 0 ? itineraryItem2.hasCheckedIn : null, (Integer.MAX_VALUE & 536870912) != 0 ? itineraryItem2.whyThis : null, (Integer.MAX_VALUE & 1073741824) != 0 ? itineraryItem2.startingAtPrice : null, (Integer.MAX_VALUE & Integer.MIN_VALUE) != 0 ? itineraryItem2.parkPassTicketCount : new ParkPassTicketCount(Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2)), (2047 & 1) != 0 ? itineraryItem2.partyMix : null, (2047 & 2) != 0 ? itineraryItem2.isBookable : null, (2047 & 4) != 0 ? itineraryItem2.hasAvailability : null, (2047 & 8) != 0 ? itineraryItem2.urlFriendlyId : null, (2047 & 16) != 0 ? itineraryItem2.score : null, (2047 & 32) != 0 ? itineraryItem2.isSwappable : null, (2047 & 64) != 0 ? itineraryItem2.canRedeem : null, (2047 & 128) != 0 ? itineraryItem2.canModify : null, (2047 & 256) != 0 ? itineraryItem2.link : null, (2047 & 512) != 0 ? itineraryItem2.slot : null, (2047 & ItinerarySummaryParkAdapter.ITINERARY_SUMMARY_PARK_VIEW_TYPE) != 0 ? itineraryItem2.parks : null);
                arrayList5.clear();
                arrayList5.add(itineraryItemCopy);
                arrayList5.addAll(list7);
            }
        } else if (destinationCode == DestinationCode.WDW) {
            ArrayList arrayList8 = new ArrayList();
            ArrayList arrayList9 = new ArrayList();
            for (Object obj3 : arrayList5) {
                if (((com.disney.wdpro.recommender.services.model.ItineraryItem) obj3).getItemType() == com.disney.wdpro.recommender.services.model.ItineraryItem.ItemType.PP) {
                    arrayList8.add(obj3);
                } else {
                    arrayList9.add(obj3);
                }
            }
            Pair pair2 = new Pair(arrayList8, arrayList9);
            List<com.disney.wdpro.recommender.services.model.ItineraryItem> list8 = (List) pair2.component1();
            List list9 = (List) pair2.component2();
            ArrayList arrayList10 = new ArrayList();
            if (!list8.isEmpty()) {
                for (com.disney.wdpro.recommender.services.model.ItineraryItem itineraryItem3 : list8) {
                    if (!arrayList10.contains(itineraryItem3.getExperienceId())) {
                        arrayList10.add(itineraryItem3.getExperienceId());
                    }
                }
                com.disney.wdpro.recommender.services.model.ItineraryItem itineraryItem4 = (com.disney.wdpro.recommender.services.model.ItineraryItem) CollectionsKt.first(list8);
                com.disney.wdpro.recommender.services.model.ItineraryItem itineraryItemCopy2 = itineraryItem4.copy((Integer.MAX_VALUE & 1) != 0 ? itineraryItem4.id : null, (Integer.MAX_VALUE & 2) != 0 ? itineraryItem4.isExistingPlanItem : false, (Integer.MAX_VALUE & 4) != 0 ? itineraryItem4.sourceId : null, (Integer.MAX_VALUE & 8) != 0 ? itineraryItem4.experienceId : null, (Integer.MAX_VALUE & 16) != 0 ? itineraryItem4.experienceName : null, (Integer.MAX_VALUE & 32) != 0 ? itineraryItem4.isFamilyAndFriendsPlan : null, (Integer.MAX_VALUE & 64) != 0 ? itineraryItem4.itemType : null, (Integer.MAX_VALUE & 128) != 0 ? itineraryItem4.itemSubType : null, (Integer.MAX_VALUE & 256) != 0 ? itineraryItem4.multipleParks : null, (Integer.MAX_VALUE & 512) != 0 ? itineraryItem4.multipleExperiences : null, (Integer.MAX_VALUE & ItinerarySummaryParkAdapter.ITINERARY_SUMMARY_PARK_VIEW_TYPE) != 0 ? itineraryItem4.arrivalTimeRange : null, (Integer.MAX_VALUE & 2048) != 0 ? itineraryItem4.experienceTimeRange : null, (Integer.MAX_VALUE & 4096) != 0 ? itineraryItem4.validDateRange : null, (Integer.MAX_VALUE & 8192) != 0 ? itineraryItem4.guestIds : null, (Integer.MAX_VALUE & 16384) != 0 ? itineraryItem4.resort : null, (Integer.MAX_VALUE & 32768) != 0 ? itineraryItem4.conflict : null, (Integer.MAX_VALUE & 65536) != 0 ? itineraryItem4.vqPosition : null, (Integer.MAX_VALUE & 131072) != 0 ? itineraryItem4.waitTime : null, (Integer.MAX_VALUE & 262144) != 0 ? itineraryItem4.forecastedWaitTime : null, (Integer.MAX_VALUE & 524288) != 0 ? itineraryItem4.upsell : null, (Integer.MAX_VALUE & 1048576) != 0 ? itineraryItem4.nextAvailEA : null, (Integer.MAX_VALUE & 2097152) != 0 ? itineraryItem4.queue : null, (Integer.MAX_VALUE & 4194304) != 0 ? itineraryItem4.multipleQueuesOpen : null, (Integer.MAX_VALUE & 8388608) != 0 ? itineraryItem4.multipleQueuesUpcoming : null, (Integer.MAX_VALUE & 16777216) != 0 ? itineraryItem4.noteDetails : null, (Integer.MAX_VALUE & 33554432) != 0 ? itineraryItem4.dineWalkUp : null, (Integer.MAX_VALUE & 67108864) != 0 ? itineraryItem4.mobileOrder : null, (Integer.MAX_VALUE & 134217728) != 0 ? itineraryItem4.isCheckInEnabled : null, (Integer.MAX_VALUE & 268435456) != 0 ? itineraryItem4.hasCheckedIn : null, (Integer.MAX_VALUE & 536870912) != 0 ? itineraryItem4.whyThis : null, (Integer.MAX_VALUE & 1073741824) != 0 ? itineraryItem4.startingAtPrice : null, (Integer.MAX_VALUE & Integer.MIN_VALUE) != 0 ? itineraryItem4.parkPassTicketCount : null, (2047 & 1) != 0 ? itineraryItem4.partyMix : null, (2047 & 2) != 0 ? itineraryItem4.isBookable : null, (2047 & 4) != 0 ? itineraryItem4.hasAvailability : null, (2047 & 8) != 0 ? itineraryItem4.urlFriendlyId : null, (2047 & 16) != 0 ? itineraryItem4.score : null, (2047 & 32) != 0 ? itineraryItem4.isSwappable : null, (2047 & 64) != 0 ? itineraryItem4.canRedeem : null, (2047 & 128) != 0 ? itineraryItem4.canModify : null, (2047 & 256) != 0 ? itineraryItem4.link : null, (2047 & 512) != 0 ? itineraryItem4.slot : null, (2047 & ItinerarySummaryParkAdapter.ITINERARY_SUMMARY_PARK_VIEW_TYPE) != 0 ? itineraryItem4.parks : arrayList10);
                arrayList5.clear();
                arrayList5.add(itineraryItemCopy2);
                arrayList5.addAll(list9);
            }
        }
        return arrayList5;
    }
}
