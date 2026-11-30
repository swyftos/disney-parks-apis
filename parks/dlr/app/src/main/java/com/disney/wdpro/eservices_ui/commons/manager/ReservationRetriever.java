package com.disney.wdpro.eservices_ui.commons.manager;

import android.content.Context;
import com.disney.wdpro.eservices_ui.commons.R;
import com.disney.wdpro.eservices_ui.commons.business.RoomDetailsApiClientImpl;
import com.disney.wdpro.eservices_ui.commons.component.ResortConfiguration;
import com.disney.wdpro.eservices_ui.commons.domain.AccessManager;
import com.disney.wdpro.eservices_ui.commons.domain.Room;
import com.disney.wdpro.eservices_ui.commons.dto.RoomAttributes;
import com.disney.wdpro.eservices_ui.commons.dto.RoomDetails;
import com.disney.wdpro.eservices_ui.commons.localization.GlueTextUtilKt;
import com.disney.wdpro.eservices_ui.commons.manager.impl.ReservationManagerImpl;
import com.disney.wdpro.eservices_ui.commons.utils.CommonAccessibilityUtils;
import com.disney.wdpro.eservices_ui.commons.utils.DateTimeUtils;
import com.disney.wdpro.eservices_ui.commons.utils.GuestNotValidForResortException;
import com.disney.wdpro.eservices_ui.commons.utils.adapters.DisneyAccommodation;
import com.disney.wdpro.eservices_ui.commons.utils.adapters.DisneyResortItem;
import com.disney.wdpro.eservices_ui.commons.utils.adapters.DisneyResortItemKt;
import com.disney.wdpro.itinerary_cache.domain.interactor.ItineraryCacheApiClient;
import com.disney.wdpro.itinerary_cache.domain.interactor.params.ItineraryCacheParams;
import com.disney.wdpro.itinerary_cache.predicates.MyPlansPlansPredicate;
import com.disney.wdpro.service.business.ItineraryServiceCallSource;
import com.disney.wdpro.service.business.ItineraryType;
import com.disney.wdpro.service.model.commons.ItineraryResponse;
import com.disney.wdpro.service.model.itinerary.ItineraryItem;
import com.disney.wdpro.service.model.resort.ResortItem;
import com.google.common.collect.e0;
import com.google.common.collect.n1;
import com.google.common.collect.v0;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.w0;
import kotlinx.coroutines.z;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Singleton
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\b\u0017\u0018\u0000 Z2\u00020\u0001:\u0001ZB1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000e*\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0012¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u000e*\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0012¢\u0006\u0004\b\u0014\u0010\u0012J\u0019\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0012¢\u0006\u0004\b\u0018\u0010\u0019J-\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000e2\u000e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u001a2\u0006\u0010\u001d\u001a\u00020\u001cH\u0012¢\u0006\u0004\b\u001e\u0010\u001fJ#\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00130\u000e2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000f0\u001aH\u0012¢\u0006\u0004\b \u0010!J)\u0010&\u001a\u00020\u001c2\b\u0010#\u001a\u0004\u0018\u00010\"2\u000e\u0010%\u001a\n\u0012\u0004\u0012\u00020$\u0018\u00010\u000eH\u0012¢\u0006\u0004\b&\u0010'J\u0017\u0010)\u001a\u00020\u00172\u0006\u0010(\u001a\u00020\u0010H\u0012¢\u0006\u0004\b)\u0010*J#\u0010-\u001a\u00020\u00172\b\u0010+\u001a\u0004\u0018\u00010\u00102\b\u0010,\u001a\u0004\u0018\u00010\u0010H\u0012¢\u0006\u0004\b-\u0010.J\u0019\u0010/\u001a\u00020\u00172\b\u0010+\u001a\u0004\u0018\u00010\u0010H\u0012¢\u0006\u0004\b/\u0010*J!\u00100\u001a\u00020\u00172\u0006\u0010\u001d\u001a\u00020\u001c2\b\u0010+\u001a\u0004\u0018\u00010\u0010H\u0012¢\u0006\u0004\b0\u00101J%\u00104\u001a\u0004\u0018\u00010\u00102\b\u00103\u001a\u0004\u0018\u0001022\b\b\u0002\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b4\u00105J+\u00107\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u0010062\b\u00103\u001a\u0004\u0018\u0001022\b\b\u0002\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b7\u00108J!\u00109\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u0010062\b\u00103\u001a\u0004\u0018\u000102H\u0016¢\u0006\u0004\b9\u0010:J!\u0010<\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u0010062\b\u0010;\u001a\u0004\u0018\u000102H\u0016¢\u0006\u0004\b<\u0010:J\u000f\u0010>\u001a\u00020=H\u0016¢\u0006\u0004\b>\u0010?J\u001d\u0010@\u001a\b\u0012\u0004\u0012\u00020\u00100\u000e2\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b@\u0010AJ7\u0010E\u001a\b\u0012\u0004\u0012\u00020D0\u000e2\u0006\u0010C\u001a\u00020B2\b\u0010#\u001a\u0004\u0018\u00010\"2\u000e\u0010%\u001a\n\u0012\u0004\u0012\u00020$\u0018\u00010\u000eH\u0016¢\u0006\u0004\bE\u0010FJ\u0019\u0010G\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\bG\u0010HJ\u0019\u0010I\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\bI\u0010HJ\u0019\u0010J\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\bJ\u0010HJ\u001f\u0010K\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u0010062\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\bK\u0010LJ#\u0010M\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000e062\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\bM\u0010LJ\u000f\u0010N\u001a\u000202H\u0016¢\u0006\u0004\bN\u0010OR\u0014\u0010\u0003\u001a\u00020\u00028\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010PR\u0014\u0010\u0005\u001a\u00020\u00048\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010QR\u0014\u0010\u0007\u001a\u00020\u00068\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010RR\u0014\u0010\t\u001a\u00020\b8\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\t\u0010SR\u0014\u0010\u000b\u001a\u00020\n8\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010TR\u0016\u0010U\u001a\u00020\u00178\u0012@\u0012X\u0092\u000e¢\u0006\u0006\n\u0004\bU\u0010VR\u001a\u0010Y\u001a\b\u0012\u0004\u0012\u00020\u00130\u000e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bW\u0010X¨\u0006["}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/manager/ReservationRetriever;", "", "Lcom/disney/wdpro/eservices_ui/commons/component/ResortConfiguration;", "resortDinePlansConfiguration", "Lcom/disney/wdpro/eservices_ui/commons/manager/impl/ReservationManagerImpl;", "reservationManager", "Lcom/disney/wdpro/eservices_ui/commons/utils/DateTimeUtils;", "dateTimeUtils", "Lcom/disney/wdpro/eservices_ui/commons/domain/AccessManager;", "accessManager", "Lcom/disney/wdpro/itinerary_cache/domain/interactor/ItineraryCacheApiClient;", "itineraryCacheApiClient", "<init>", "(Lcom/disney/wdpro/eservices_ui/commons/component/ResortConfiguration;Lcom/disney/wdpro/eservices_ui/commons/manager/impl/ReservationManagerImpl;Lcom/disney/wdpro/eservices_ui/commons/utils/DateTimeUtils;Lcom/disney/wdpro/eservices_ui/commons/domain/AccessManager;Lcom/disney/wdpro/itinerary_cache/domain/interactor/ItineraryCacheApiClient;)V", "", "Lcom/disney/wdpro/service/model/itinerary/ItineraryItem;", "Lcom/disney/wdpro/eservices_ui/commons/utils/adapters/DisneyResortItem;", "transformItineraryItems", "(Ljava/util/List;)Ljava/util/List;", "Lcom/disney/wdpro/service/model/resort/ResortItem;", "transformItineraryItemsToResortItem", "Ljava/util/Date;", "endDateTime", "", "isOnGoingOrFutureReservation", "(Ljava/util/Date;)Z", "Lcom/google/common/collect/e0;", "itineraryItems", "", "feature", "getReservationListFromIterable", "(Lcom/google/common/collect/e0;I)Ljava/util/List;", "getReservationListResortFromIterable", "(Lcom/google/common/collect/e0;)Ljava/util/List;", "Lcom/disney/wdpro/eservices_ui/commons/dto/RoomDetails;", "roomDetails", "Lcom/disney/wdpro/eservices_ui/commons/utils/adapters/DisneyAccommodation;", "accommodations", "getRoomsCount", "(Lcom/disney/wdpro/eservices_ui/commons/dto/RoomDetails;Ljava/util/List;)I", "disneyResortItem", "filterByPastVisitStatus", "(Lcom/disney/wdpro/eservices_ui/commons/utils/adapters/DisneyResortItem;)Z", "resortItemAdapter", "earliestResortItemAdapter", "isResortItemEarlier", "(Lcom/disney/wdpro/eservices_ui/commons/utils/adapters/DisneyResortItem;Lcom/disney/wdpro/eservices_ui/commons/utils/adapters/DisneyResortItem;)Z", "doesResortItemHaveStartDate", "hasAccess", "(ILcom/disney/wdpro/eservices_ui/commons/utils/adapters/DisneyResortItem;)Z", "", RoomDetailsApiClientImpl.QUERY_PARAM_RESERVATION_NUMBER, "fetchResortItemFromItinerary", "(Ljava/lang/String;I)Lcom/disney/wdpro/eservices_ui/commons/utils/adapters/DisneyResortItem;", "Lkotlinx/coroutines/w0;", "fetchResortItemFromItineraryAsync", "(Ljava/lang/String;I)Lkotlinx/coroutines/w0;", "fetchResortItemFromStaticItineraryAsync", "(Ljava/lang/String;)Lkotlinx/coroutines/w0;", "facilityId", "fetchResortItemByFacilityId", "", "invalidateCache", "()V", "getReservationListInternal", "(I)Ljava/util/List;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/eservices_ui/commons/domain/Room;", "roomDetailsToRooms", "(Landroid/content/Context;Lcom/disney/wdpro/eservices_ui/commons/dto/RoomDetails;Ljava/util/List;)Ljava/util/List;", "getEarliestReservation", "(I)Lcom/disney/wdpro/eservices_ui/commons/utils/adapters/DisneyResortItem;", "getReservationsSorted", "getEarliestNonCheckoutReservation", "getEarliestReservationAsync", "(I)Lkotlinx/coroutines/w0;", "getReservationListAsync", "getDestinationForReservation", "()Ljava/lang/String;", "Lcom/disney/wdpro/eservices_ui/commons/component/ResortConfiguration;", "Lcom/disney/wdpro/eservices_ui/commons/manager/impl/ReservationManagerImpl;", "Lcom/disney/wdpro/eservices_ui/commons/utils/DateTimeUtils;", "Lcom/disney/wdpro/eservices_ui/commons/domain/AccessManager;", "Lcom/disney/wdpro/itinerary_cache/domain/interactor/ItineraryCacheApiClient;", "forceRefresh", "Z", "getReservationList", "()Ljava/util/List;", "reservationList", "Companion", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nReservationRetriever.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReservationRetriever.kt\ncom/disney/wdpro/eservices_ui/commons/manager/ReservationRetriever\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,397:1\n1617#2,9:398\n1869#2:407\n1870#2:409\n1626#2:410\n1563#2:411\n1634#2,3:412\n1869#2,2:415\n774#2:417\n865#2,2:418\n774#2:420\n865#2,2:421\n1#3:408\n*S KotlinDebug\n*F\n+ 1 ReservationRetriever.kt\ncom/disney/wdpro/eservices_ui/commons/manager/ReservationRetriever\n*L\n72#1:398,9\n72#1:407\n72#1:409\n72#1:410\n76#1:411\n76#1:412,3\n231#1:415,2\n302#1:417\n302#1:418,2\n326#1:420\n326#1:421,2\n72#1:408\n*E\n"})
public class ReservationRetriever {

    @NotNull
    private static final String RESERVATION_PAST_VISIT = "Past Visit";

    @NotNull
    private final AccessManager accessManager;

    @NotNull
    private final DateTimeUtils dateTimeUtils;
    private boolean forceRefresh;

    @NotNull
    private final ItineraryCacheApiClient itineraryCacheApiClient;

    @NotNull
    private final ReservationManagerImpl reservationManager;

    @NotNull
    private final ResortConfiguration resortDinePlansConfiguration;

    @Inject
    public ReservationRetriever(@NotNull ResortConfiguration resortConfiguration, @NotNull ReservationManagerImpl reservationManagerImpl, @NotNull DateTimeUtils dateTimeUtils, @NotNull AccessManager accessManager, @NotNull ItineraryCacheApiClient itineraryCacheApiClient) {
        Intrinsics.checkNotNullParameter(resortConfiguration, "resortDinePlansConfiguration");
        Intrinsics.checkNotNullParameter(reservationManagerImpl, "reservationManager");
        Intrinsics.checkNotNullParameter(dateTimeUtils, "dateTimeUtils");
        Intrinsics.checkNotNullParameter(accessManager, "accessManager");
        Intrinsics.checkNotNullParameter(itineraryCacheApiClient, "itineraryCacheApiClient");
        this.resortDinePlansConfiguration = resortConfiguration;
        this.reservationManager = reservationManagerImpl;
        this.dateTimeUtils = dateTimeUtils;
        this.accessManager = accessManager;
        this.itineraryCacheApiClient = itineraryCacheApiClient;
    }

    private boolean doesResortItemHaveStartDate(DisneyResortItem resortItemAdapter) {
        return (resortItemAdapter != null ? resortItemAdapter.getStartDateTime() : null) != null;
    }

    public static /* synthetic */ DisneyResortItem fetchResortItemFromItinerary$default(ReservationRetriever reservationRetriever, String str, int i, int i2, Object obj) throws IOException {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fetchResortItemFromItinerary");
        }
        if ((i2 & 2) != 0) {
            i = 2;
        }
        return reservationRetriever.fetchResortItemFromItinerary(str, i);
    }

    public static /* synthetic */ w0 fetchResortItemFromItineraryAsync$default(ReservationRetriever reservationRetriever, String str, int i, int i2, Object obj) throws IOException {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fetchResortItemFromItineraryAsync");
        }
        if ((i2 & 2) != 0) {
            i = 2;
        }
        return reservationRetriever.fetchResortItemFromItineraryAsync(str, i);
    }

    private boolean filterByPastVisitStatus(DisneyResortItem disneyResortItem) {
        String status;
        DisneyAccommodation disneyAccommodation;
        List<DisneyAccommodation> accommodations = disneyResortItem.getAccommodations();
        if (accommodations == null || (disneyAccommodation = (DisneyAccommodation) CollectionsKt.firstOrNull(accommodations)) == null || (status = disneyAccommodation.getStatus()) == null) {
            status = disneyResortItem.getStatus();
        }
        return !Intrinsics.areEqual(status, "Past Visit");
    }

    private List<DisneyResortItem> getReservationListFromIterable(e0<ItineraryItem> itineraryItems, int feature) throws IOException {
        e0 e0VarK;
        v0 v0VarT;
        List<DisneyResortItem> listTransformItineraryItems;
        ArrayList arrayListL = n1.l(new ItineraryType[]{ItineraryType.RESORT_ITINERARY_TYPE});
        Intrinsics.checkNotNullExpressionValue(arrayListL, "newArrayList(...)");
        return (itineraryItems == null || (e0VarK = itineraryItems.k(ItineraryItem.getFilterByItineraryTypes(arrayListL))) == null || (v0VarT = e0VarK.t()) == null || (listTransformItineraryItems = transformItineraryItems(v0VarT)) == null) ? CollectionsKt.emptyList() : listTransformItineraryItems;
    }

    private List<ResortItem> getReservationListResortFromIterable(e0<ItineraryItem> itineraryItems) throws IOException {
        ArrayList arrayListL = n1.l(new ItineraryType[]{ItineraryType.RESORT_ITINERARY_TYPE});
        Intrinsics.checkNotNullExpressionValue(arrayListL, "newArrayList(...)");
        v0 v0VarT = itineraryItems.k(ItineraryItem.getFilterByItineraryTypes(arrayListL)).t();
        Intrinsics.checkNotNullExpressionValue(v0VarT, "toList(...)");
        return transformItineraryItemsToResortItem(v0VarT);
    }

    private int getRoomsCount(RoomDetails roomDetails, List<? extends DisneyAccommodation> accommodations) {
        int size;
        List<RoomAttributes> roomAttributes;
        int size2 = 0;
        if (roomDetails == null || (roomAttributes = roomDetails.getRoomAttributes()) == null || roomAttributes.isEmpty()) {
            size = 0;
        } else {
            List<RoomAttributes> roomAttributes2 = roomDetails.getRoomAttributes();
            Intrinsics.checkNotNull(roomAttributes2);
            size = roomAttributes2.size();
        }
        List<? extends DisneyAccommodation> list = accommodations;
        if (list != null && !list.isEmpty()) {
            size2 = accommodations.size();
        }
        return size2 <= size ? size : size2;
    }

    private boolean hasAccess(int feature, DisneyResortItem resortItemAdapter) {
        if (feature != 0) {
            if (feature == 1) {
                return this.accessManager.currentUserHasOLCIAccess(resortItemAdapter != null ? resortItemAdapter.getResortItem() : null);
            }
            if (feature != 2) {
                return false;
            }
        }
        return true;
    }

    private boolean isOnGoingOrFutureReservation(Date endDateTime) {
        return this.dateTimeUtils.getDifferenceInDays(Calendar.getInstance().getTime(), endDateTime) >= 0;
    }

    private boolean isResortItemEarlier(DisneyResortItem resortItemAdapter, DisneyResortItem earliestResortItemAdapter) {
        Date startDateTime;
        if (!doesResortItemHaveStartDate(earliestResortItemAdapter) || !doesResortItemHaveStartDate(resortItemAdapter) || resortItemAdapter == null || (startDateTime = resortItemAdapter.getStartDateTime()) == null) {
            return false;
        }
        return startDateTime.before(earliestResortItemAdapter != null ? earliestResortItemAdapter.getStartDateTime() : null);
    }

    private List<DisneyResortItem> transformItineraryItems(List<? extends ItineraryItem> list) {
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            DisneyResortItem disneyResortItem = DisneyResortItemKt.toDisneyResortItem((ItineraryItem) it.next());
            if (disneyResortItem != null) {
                arrayList.add(disneyResortItem);
            }
        }
        return arrayList;
    }

    private List<ResortItem> transformItineraryItemsToResortItem(List<? extends ItineraryItem> list) {
        List<? extends ItineraryItem> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            ResortItem resortItem = (ItineraryItem) it.next();
            Intrinsics.checkNotNull(resortItem, "null cannot be cast to non-null type com.disney.wdpro.service.model.resort.ResortItem");
            arrayList.add(resortItem);
        }
        return arrayList;
    }

    @NotNull
    public w0<DisneyResortItem> fetchResortItemByFacilityId(@Nullable String facilityId) throws IOException, NullPointerException {
        Date startDateTime;
        DisneyResortItem disneyResortItem = null;
        for (DisneyResortItem disneyResortItem2 : getReservationListInternal(2)) {
            if (StringsKt.equals(disneyResortItem2.getFacilityId(), facilityId, true) && isOnGoingOrFutureReservation(disneyResortItem2.getEndDateTime()) && (disneyResortItem == null || ((startDateTime = disneyResortItem2.getStartDateTime()) != null && startDateTime.before(disneyResortItem.getStartDateTime())))) {
                disneyResortItem = disneyResortItem2;
            }
        }
        return z.a(disneyResortItem);
    }

    @Nullable
    public DisneyResortItem fetchResortItemFromItinerary(@Nullable String reservationNumber, int feature) throws IOException {
        Object obj = null;
        if (reservationNumber == null || reservationNumber.length() == 0) {
            return null;
        }
        for (Object obj2 : getReservationListInternal(feature)) {
            DisneyResortItem disneyResortItem = (DisneyResortItem) obj2;
            if (StringsKt.equals(disneyResortItem.getReservationNumber(), reservationNumber, true) || StringsKt.equals(disneyResortItem.getConfirmationNumber(), reservationNumber, true)) {
                obj = obj2;
                break;
            }
        }
        return (DisneyResortItem) obj;
    }

    @NotNull
    public w0<DisneyResortItem> fetchResortItemFromItineraryAsync(@Nullable String reservationNumber, int feature) throws IOException {
        Object obj = null;
        if (reservationNumber != null && reservationNumber.length() != 0) {
            for (Object obj2 : getReservationListInternal(feature)) {
                DisneyResortItem disneyResortItem = (DisneyResortItem) obj2;
                if (StringsKt.equals(disneyResortItem.getReservationNumber(), reservationNumber, true) || StringsKt.equals(disneyResortItem.getConfirmationNumber(), reservationNumber, true)) {
                    obj = obj2;
                    break;
                }
            }
            obj = (DisneyResortItem) obj;
        }
        return z.a(obj);
    }

    @NotNull
    public w0<DisneyResortItem> fetchResortItemFromStaticItineraryAsync(@Nullable String reservationNumber) throws IOException {
        Object obj = null;
        if (reservationNumber != null && reservationNumber.length() != 0) {
            for (Object obj2 : this.reservationManager.retrieveStaticReservation()) {
                if (StringsKt.equals(((DisneyResortItem) obj2).getReservationNumber(), reservationNumber, true)) {
                    obj = obj2;
                    break;
                }
            }
            obj = (DisneyResortItem) obj;
        }
        return z.a(obj);
    }

    @NotNull
    public String getDestinationForReservation() {
        return String.valueOf(this.resortDinePlansConfiguration.getDestinationCode());
    }

    @Nullable
    public DisneyResortItem getEarliestNonCheckoutReservation(int feature) throws IOException {
        String status;
        List<DisneyResortItem> reservationListInternal = getReservationListInternal(feature);
        ArrayList<DisneyResortItem> arrayList = new ArrayList();
        for (Object obj : reservationListInternal) {
            DisneyResortItem disneyResortItem = (DisneyResortItem) obj;
            List<DisneyAccommodation> accommodations = disneyResortItem.getAccommodations();
            if (accommodations == null || (status = ((DisneyAccommodation) CollectionsKt.first(accommodations)).getStatus()) == null) {
                status = disneyResortItem.getStatus();
            }
            if (!Intrinsics.areEqual(status, "Past Visit")) {
                arrayList.add(obj);
            }
        }
        DisneyResortItem disneyResortItem2 = null;
        for (DisneyResortItem disneyResortItem3 : arrayList) {
            if (disneyResortItem2 == null || isResortItemEarlier(disneyResortItem3, disneyResortItem2)) {
                if (hasAccess(feature, disneyResortItem3)) {
                    disneyResortItem2 = disneyResortItem3;
                }
            }
        }
        return disneyResortItem2;
    }

    @Nullable
    public DisneyResortItem getEarliestReservation(int feature) throws IOException {
        DisneyResortItem disneyResortItem = null;
        for (DisneyResortItem disneyResortItem2 : getReservationListInternal(feature)) {
            if (disneyResortItem == null || isResortItemEarlier(disneyResortItem2, disneyResortItem)) {
                if (hasAccess(feature, disneyResortItem2)) {
                    disneyResortItem = disneyResortItem2;
                }
            }
        }
        return disneyResortItem;
    }

    @NotNull
    public w0<DisneyResortItem> getEarliestReservationAsync(int feature) throws IOException {
        DisneyResortItem disneyResortItem = null;
        for (DisneyResortItem disneyResortItem2 : getReservationListInternal(feature)) {
            if (disneyResortItem == null || isResortItemEarlier(disneyResortItem2, disneyResortItem)) {
                if (hasAccess(feature, disneyResortItem2)) {
                    disneyResortItem = disneyResortItem2;
                }
            }
        }
        return z.a(disneyResortItem);
    }

    @NotNull
    public List<ResortItem> getReservationList() throws IOException {
        ItineraryResponse itineraryResponseRetrieveMyPlans = this.itineraryCacheApiClient.retrieveMyPlans(new ItineraryCacheParams.Builder().destinationCode(this.resortDinePlansConfiguration.getDestinationCode()).invalidateCache(this.forceRefresh).withServiceCallSource(ItineraryServiceCallSource.RESORT).withPlansRequestType(MyPlansPlansPredicate.Type.FULL_PLANS).build());
        Intrinsics.checkNotNullExpressionValue(itineraryResponseRetrieveMyPlans, "retrieveMyPlans(...)");
        e0<ItineraryItem> e0VarP = e0.p(itineraryResponseRetrieveMyPlans.getItineraryItems());
        Intrinsics.checkNotNullExpressionValue(e0VarP, "from(...)");
        this.forceRefresh = false;
        return getReservationListResortFromIterable(e0VarP);
    }

    @NotNull
    public w0<List<DisneyResortItem>> getReservationListAsync(int feature) throws IOException {
        return z.a(getReservationListInternal(feature));
    }

    @NotNull
    public List<DisneyResortItem> getReservationListInternal(int feature) throws IOException {
        ItineraryResponse itineraryResponseRetrieveMyPlans = this.itineraryCacheApiClient.retrieveMyPlans(new ItineraryCacheParams.Builder().destinationCode(this.resortDinePlansConfiguration.getDestinationCode()).invalidateCache(this.forceRefresh).withServiceCallSource(ItineraryServiceCallSource.RESORT).withPlansRequestType(MyPlansPlansPredicate.Type.FULL_PLANS).build());
        Intrinsics.checkNotNullExpressionValue(itineraryResponseRetrieveMyPlans, "retrieveMyPlans(...)");
        e0<ItineraryItem> e0VarP = e0.p(itineraryResponseRetrieveMyPlans.getItineraryItems());
        Intrinsics.checkNotNullExpressionValue(e0VarP, "from(...)");
        this.forceRefresh = false;
        return getReservationListFromIterable(e0VarP, feature);
    }

    @Nullable
    public DisneyResortItem getReservationsSorted(int feature) throws IOException {
        AccessManager accessManager = this.accessManager;
        List<DisneyResortItem> reservationListInternal = getReservationListInternal(feature);
        ArrayList arrayList = new ArrayList();
        for (Object obj : reservationListInternal) {
            DisneyResortItem disneyResortItem = (DisneyResortItem) obj;
            if (this.accessManager.isCurrentGuestPartOfDisneyReservation(disneyResortItem.getAccommodations()) && this.accessManager.isDisneyResort(disneyResortItem.getFacilityId())) {
                arrayList.add(obj);
            }
        }
        DisneyResortItem primaryReservationWithDisneyResortItem = accessManager.getPrimaryReservationWithDisneyResortItem(arrayList);
        if (primaryReservationWithDisneyResortItem != null) {
            return primaryReservationWithDisneyResortItem;
        }
        throw new GuestNotValidForResortException();
    }

    public void invalidateCache() {
        this.forceRefresh = true;
    }

    @NotNull
    public List<Room> roomDetailsToRooms(@NotNull Context context, @Nullable RoomDetails roomDetails, @Nullable List<? extends DisneyAccommodation> accommodations) {
        List<RoomAttributes> roomAttributes;
        Intrinsics.checkNotNullParameter(context, "context");
        ArrayList arrayList = new ArrayList();
        int roomsCount = getRoomsCount(roomDetails, accommodations);
        if (roomDetails != null && (roomAttributes = roomDetails.getRoomAttributes()) != null) {
            for (RoomAttributes roomAttributes2 : roomAttributes) {
                if (roomAttributes2 != null) {
                    Room.Builder builder = new Room.Builder();
                    builder.withRoomAttributes(roomAttributes2).checkedIn(true).withContentDescription(GlueTextUtilKt.asEServicesGlueTextFormatted(context.getString(R.string.multi_room_accessibility_room_ready), Integer.valueOf(arrayList.size() + 1), Integer.valueOf(roomsCount), CommonAccessibilityUtils.getReadableNumber(roomAttributes2.getNumber())));
                    arrayList.add(builder.build());
                }
            }
        }
        if (accommodations != null && arrayList.size() < accommodations.size()) {
            int size = arrayList.size();
            int size2 = accommodations.size();
            while (size < size2) {
                Room.Builder builder2 = new Room.Builder();
                size++;
                builder2.withContentDescription(GlueTextUtilKt.asEServicesGlueTextFormatted(context.getString(R.string.multi_room_accessibility_room_not_ready), Integer.valueOf(size), Integer.valueOf(roomsCount)));
                arrayList.add(builder2.build());
            }
        }
        return arrayList;
    }
}
