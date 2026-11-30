package com.disney.wdpro.eservices_ui.resort.mvp.presenter;

import com.coroutines.MMEConstants;
import com.disney.wdpro.eservices_ui.commons.domain.AccessManager;
import com.disney.wdpro.eservices_ui.commons.domain.Room;
import com.disney.wdpro.eservices_ui.commons.dto.RoomAttributes;
import com.disney.wdpro.eservices_ui.commons.dto.RoomDetails;
import com.disney.wdpro.eservices_ui.commons.utils.DateTimeUtils;
import com.disney.wdpro.eservices_ui.resort.domain.BuildingFinderItem;
import com.disney.wdpro.eservices_ui.resort.mvp.model.ResortReservationModel;
import com.disney.wdpro.eservices_ui.resort.mvp.view.ResortRoomNumberView;
import com.disney.wdpro.eservices_ui.resort.ui.adapters.ResortRoomNumberAdapter;
import com.disney.wdpro.facility.model.BuildingLocation;
import com.disney.wdpro.service.model.resort.Accommodation;
import com.disney.wdpro.service.model.resort.ResortItem;
import com.google.common.collect.q1;
import gp.e;
import gp.v;
import gp.x;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000 S2\u00020\u0001:\u0001SB!\b\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ'\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J3\u0010\u001f\u001a\u00020\u00102\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0019\u0010#\u001a\u00020\u00172\b\u0010\"\u001a\u0004\u0018\u00010!H\u0002¢\u0006\u0004\b#\u0010$J\u0019\u0010%\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b%\u0010\u0019J\u001d\u0010(\u001a\u00020\u00172\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u001a0&H\u0002¢\u0006\u0004\b(\u0010)J\u0015\u0010*\u001a\b\u0012\u0004\u0012\u00020\u001a0&H\u0002¢\u0006\u0004\b*\u0010+J/\u00100\u001a\b\u0012\u0004\u0012\u00020\u001a0&2\b\u0010-\u001a\u0004\u0018\u00010,2\u000e\u0010/\u001a\n\u0012\u0004\u0012\u00020.\u0018\u00010&H\u0002¢\u0006\u0004\b0\u00101J\u001f\u00102\u001a\u00020\u00172\u000e\u0010/\u001a\n\u0012\u0004\u0012\u00020.\u0018\u00010&H\u0002¢\u0006\u0004\b2\u0010)J+\u00105\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001030&2\b\u00104\u001a\u0004\u0018\u0001032\b\u0010-\u001a\u0004\u0018\u00010,H\u0002¢\u0006\u0004\b5\u00106J)\u0010;\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010:092\u0010\u00108\u001a\f\u0012\u0006\u0012\u0004\u0018\u000107\u0018\u00010&H\u0002¢\u0006\u0004\b;\u0010<J1\u0010?\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001030&2\u000e\u0010>\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010=0&2\b\u00104\u001a\u0004\u0018\u000103H\u0002¢\u0006\u0004\b?\u0010@J\u000f\u0010A\u001a\u00020\u0010H\u0002¢\u0006\u0004\bA\u0010\u0014J\u0017\u0010B\u001a\u00020\u00102\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\bB\u0010CJ\u001f\u0010D\u001a\u00020\u00102\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\bD\u0010EJ\r\u0010F\u001a\u00020\u0010¢\u0006\u0004\bF\u0010\u0014J'\u0010I\u001a\u00020\u00102\b\u0010-\u001a\u0004\u0018\u00010,2\u000e\b\u0002\u0010H\u001a\b\u0012\u0004\u0012\u00020\u00100G¢\u0006\u0004\bI\u0010JJ\r\u0010K\u001a\u00020\u0010¢\u0006\u0004\bK\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010LR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010MR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010NR\u0018\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010OR\u0018\u0010\r\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010PR\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010QR\u001e\u0010'\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010R¨\u0006T"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/mvp/presenter/RoomNumberAdapterPresenter;", "", "Lcom/disney/wdpro/eservices_ui/commons/utils/DateTimeUtils;", "dateTimeUtils", "Loo/c;", "buildingRepository", "Lcom/disney/wdpro/eservices_ui/commons/domain/AccessManager;", "accessManager", "<init>", "(Lcom/disney/wdpro/eservices_ui/commons/utils/DateTimeUtils;Loo/c;Lcom/disney/wdpro/eservices_ui/commons/domain/AccessManager;)V", "Lcom/disney/wdpro/eservices_ui/resort/mvp/view/ResortRoomNumberView;", "view", "Lcom/disney/wdpro/eservices_ui/resort/mvp/model/ResortReservationModel;", MMEConstants.ML_MODEL, "Lcom/disney/wdpro/eservices_ui/resort/ui/adapters/ResortRoomNumberAdapter$FacilityRoomNumberViewHolder;", "holder", "", "setActionToHolder", "(Lcom/disney/wdpro/eservices_ui/resort/mvp/view/ResortRoomNumberView;Lcom/disney/wdpro/eservices_ui/resort/mvp/model/ResortReservationModel;Lcom/disney/wdpro/eservices_ui/resort/ui/adapters/ResortRoomNumberAdapter$FacilityRoomNumberViewHolder;)V", "showRoomNumberSection", "()V", "Lcom/disney/wdpro/service/model/resort/ResortItem;", "resortItem", "", "shouldShowRoomNumberCTA", "(Lcom/disney/wdpro/service/model/resort/ResortItem;)Z", "Lcom/disney/wdpro/eservices_ui/commons/domain/Room;", "room", "", "roomIndex", "totalRooms", "addRoomNumberSection", "(Lcom/disney/wdpro/eservices_ui/commons/domain/Room;Lcom/disney/wdpro/eservices_ui/resort/ui/adapters/ResortRoomNumberAdapter$FacilityRoomNumberViewHolder;II)V", "Ljava/util/Date;", "endDateTime", "isCheckOutDayOfReservation", "(Ljava/util/Date;)Z", "isOnGoingReservation", "", "rooms", "hasRoomWithNoLocationInfo", "(Ljava/util/List;)Z", "getRooms", "()Ljava/util/List;", "Lcom/disney/wdpro/eservices_ui/commons/dto/RoomDetails;", "roomDetails", "Lcom/disney/wdpro/service/model/resort/Accommodation;", "accommodations", "roomDetailsToRooms", "(Lcom/disney/wdpro/eservices_ui/commons/dto/RoomDetails;Ljava/util/List;)Ljava/util/List;", "isAnyAccommodationCheckedIn", "Lgp/x;", "finderItem", "getRoomLocations", "(Lgp/x;Lcom/disney/wdpro/eservices_ui/commons/dto/RoomDetails;)Ljava/util/List;", "Lcom/disney/wdpro/eservices_ui/commons/dto/RoomAttributes;", "roomAttributesList", "", "", "getBuildingNames", "(Ljava/util/List;)Ljava/util/Set;", "Lcom/disney/wdpro/facility/model/BuildingLocation;", "buildingLocations", "getBuildingFinderItems", "(Ljava/util/List;Lgp/x;)Ljava/util/List;", "showCheckBackLaterViewSection", "setView", "(Lcom/disney/wdpro/eservices_ui/resort/mvp/view/ResortRoomNumberView;)V", "setModelAndHolder", "(Lcom/disney/wdpro/eservices_ui/resort/mvp/model/ResortReservationModel;Lcom/disney/wdpro/eservices_ui/resort/ui/adapters/ResortRoomNumberAdapter$FacilityRoomNumberViewHolder;)V", "onShowRoomNumberCTAClicked", "Lkotlin/Function0;", "onComplete", "onUpdateRoomDetails", "(Lcom/disney/wdpro/eservices_ui/commons/dto/RoomDetails;Lkotlin/jvm/functions/Function0;)V", "hideLoader", "Lcom/disney/wdpro/eservices_ui/commons/utils/DateTimeUtils;", "Loo/c;", "Lcom/disney/wdpro/eservices_ui/commons/domain/AccessManager;", "Lcom/disney/wdpro/eservices_ui/resort/mvp/view/ResortRoomNumberView;", "Lcom/disney/wdpro/eservices_ui/resort/mvp/model/ResortReservationModel;", "Lcom/disney/wdpro/eservices_ui/resort/ui/adapters/ResortRoomNumberAdapter$FacilityRoomNumberViewHolder;", "Ljava/util/List;", "Companion", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRoomNumberAdapterPresenter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RoomNumberAdapterPresenter.kt\ncom/disney/wdpro/eservices_ui/resort/mvp/presenter/RoomNumberAdapterPresenter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,272:1\n1878#2,3:273\n1869#2,2:277\n1869#2,2:279\n1869#2,2:281\n1#3:276\n*S KotlinDebug\n*F\n+ 1 RoomNumberAdapterPresenter.kt\ncom/disney/wdpro/eservices_ui/resort/mvp/presenter/RoomNumberAdapterPresenter\n*L\n81#1:273,3\n164#1:277,2\n206#1:279,2\n217#1:281,2\n*E\n"})
public final class RoomNumberAdapterPresenter {

    @NotNull
    private static final String CHECKED_IN_STATUS = "Checked In";

    @NotNull
    private final AccessManager accessManager;

    @NotNull
    private final oo.c buildingRepository;

    @NotNull
    private final DateTimeUtils dateTimeUtils;

    @Nullable
    private ResortRoomNumberAdapter.FacilityRoomNumberViewHolder holder;

    @Nullable
    private ResortReservationModel model;

    @Nullable
    private List<? extends Room> rooms;

    @Nullable
    private ResortRoomNumberView view;

    @Inject
    public RoomNumberAdapterPresenter(@NotNull DateTimeUtils dateTimeUtils, @NotNull oo.c cVar, @NotNull AccessManager accessManager) {
        Intrinsics.checkNotNullParameter(dateTimeUtils, "dateTimeUtils");
        Intrinsics.checkNotNullParameter(cVar, "buildingRepository");
        Intrinsics.checkNotNullParameter(accessManager, "accessManager");
        this.dateTimeUtils = dateTimeUtils;
        this.buildingRepository = cVar;
        this.accessManager = accessManager;
    }

    private final void addRoomNumberSection(Room room, ResortRoomNumberAdapter.FacilityRoomNumberViewHolder holder, int roomIndex, int totalRooms) {
        boolean zIsOlciFlowCompleted;
        ResortItem reservation;
        ResortItem reservation2;
        ResortItem reservation3;
        String roomNumber = room != null ? room.getRoomNumber() : null;
        boolean z = false;
        boolean z2 = roomNumber == null || roomNumber.length() == 0;
        boolean z3 = room != null && room.isCheckedIn();
        ResortReservationModel resortReservationModel = this.model;
        if (resortReservationModel == null || (reservation2 = resortReservationModel.getReservation()) == null) {
            zIsOlciFlowCompleted = false;
        } else {
            ResortReservationModel resortReservationModel2 = this.model;
            zIsOlciFlowCompleted = reservation2.isOlciFlowCompleted((resortReservationModel2 == null || (reservation3 = resortReservationModel2.getReservation()) == null) ? null : reservation3.getOlciEligibility());
        }
        ResortReservationModel resortReservationModel3 = this.model;
        boolean zIsCheckOutDayOfReservation = isCheckOutDayOfReservation((resortReservationModel3 == null || (reservation = resortReservationModel3.getReservation()) == null) ? null : reservation.getEndDateTime());
        boolean zHasRoomWithNoLocationInfo = hasRoomWithNoLocationInfo(getRooms());
        ResortReservationModel resortReservationModel4 = this.model;
        boolean zIsOnGoingReservation = isOnGoingReservation(resortReservationModel4 != null ? resortReservationModel4.getReservation() : null);
        List<? extends Room> list = this.rooms;
        if (list != null) {
            z = list.size() > 1;
        }
        if (!z2 && z3 && zIsOnGoingReservation && zIsOlciFlowCompleted && (!zIsCheckOutDayOfReservation || !zHasRoomWithNoLocationInfo)) {
            if (z) {
                ResortRoomNumberView resortRoomNumberView = this.view;
                if (resortRoomNumberView != null) {
                    resortRoomNumberView.showMultiRoomNumberView(room != null ? room.getRoomNumber() : null, room != null ? room.getRoomLocation() : null, holder, roomIndex, totalRooms);
                    return;
                }
                return;
            }
            ResortRoomNumberView resortRoomNumberView2 = this.view;
            if (resortRoomNumberView2 != null) {
                resortRoomNumberView2.showSingleRoomNumberView(room != null ? room.getRoomNumber() : null, room != null ? room.getRoomLocation() : null, holder);
                return;
            }
            return;
        }
        if ((z2 || !z3) && zIsOlciFlowCompleted) {
            if (z) {
                ResortRoomNumberView resortRoomNumberView3 = this.view;
                if (resortRoomNumberView3 != null) {
                    resortRoomNumberView3.showCheckBackLaterView(holder, roomIndex, totalRooms);
                    return;
                }
                return;
            }
            ResortRoomNumberView resortRoomNumberView4 = this.view;
            if (resortRoomNumberView4 != null) {
                resortRoomNumberView4.showCheckBackLaterView(holder);
            }
        }
    }

    private final List<x> getBuildingFinderItems(List<? extends BuildingLocation> buildingLocations, x finderItem) {
        ArrayList arrayListI = q1.i();
        Intrinsics.checkNotNullExpressionValue(arrayListI, "newArrayList(...)");
        for (BuildingLocation buildingLocation : buildingLocations) {
            if (buildingLocation != null && finderItem != null) {
                arrayListI.add(new BuildingFinderItem(buildingLocation, finderItem, e.HOTELS));
            }
        }
        return arrayListI;
    }

    private final Set<String> getBuildingNames(List<? extends RoomAttributes> roomAttributesList) {
        String building;
        HashSet hashSet = new HashSet();
        if (roomAttributesList != null) {
            for (RoomAttributes roomAttributes : roomAttributesList) {
                if (roomAttributes != null && (building = roomAttributes.getBuilding()) != null && building.length() > 0) {
                    hashSet.add(roomAttributes.getBuilding());
                }
            }
        }
        return hashSet;
    }

    private final List<x> getRoomLocations(x finderItem, RoomDetails roomDetails) {
        if (finderItem == null || roomDetails == null || roomDetails.getRoomAttributes() == null) {
            return CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        Set<String> buildingNames = getBuildingNames(roomDetails.getRoomAttributes());
        if (buildingNames.isEmpty()) {
            return arrayList;
        }
        List<BuildingLocation> listB = this.buildingRepository.b(finderItem.getId(), buildingNames);
        Intrinsics.checkNotNull(listB);
        return getBuildingFinderItems(listB, finderItem);
    }

    private final List<Room> getRooms() {
        ResortReservationModel resortReservationModel = this.model;
        ResortItem reservation = resortReservationModel != null ? resortReservationModel.getReservation() : null;
        ResortReservationModel resortReservationModel2 = this.model;
        return roomDetailsToRooms(resortReservationModel2 != null ? resortReservationModel2.getRoomDetails() : null, reservation != null ? reservation.getAccommodations() : null);
    }

    private final boolean hasRoomWithNoLocationInfo(List<? extends Room> rooms) {
        Iterator<? extends Room> it = rooms.iterator();
        while (it.hasNext()) {
            String roomLocation = it.next().getRoomLocation();
            if (roomLocation == null || roomLocation.length() == 0) {
                return true;
            }
        }
        return false;
    }

    private final boolean isAnyAccommodationCheckedIn(List<? extends Accommodation> accommodations) {
        Object obj = null;
        if (accommodations != null) {
            for (Object obj2 : accommodations) {
                Accommodation accommodation = (Accommodation) obj2;
                if (accommodation.getStatus() != null && StringsKt.equals(CHECKED_IN_STATUS, accommodation.getStatus(), true)) {
                    obj = obj2;
                    break;
                }
            }
            obj = (Accommodation) obj;
        }
        return obj != null;
    }

    private final boolean isCheckOutDayOfReservation(Date endDateTime) {
        if (endDateTime == null) {
            return false;
        }
        DateTimeUtils dateTimeUtils = this.dateTimeUtils;
        Date time = Calendar.getInstance().getTime();
        Intrinsics.checkNotNullExpressionValue(time, "getTime(...)");
        return dateTimeUtils.isSameDay(time, endDateTime);
    }

    private final boolean isOnGoingReservation(ResortItem resortItem) {
        return resortItem != null && this.dateTimeUtils.isOnGoingReservation(resortItem.getStartDateTime(), resortItem.getEndDateTime());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void onUpdateRoomDetails$default(RoomNumberAdapterPresenter roomNumberAdapterPresenter, RoomDetails roomDetails, Function0 function0, int i, Object obj) {
        if ((i & 2) != 0) {
            function0 = new Function0() { // from class: com.disney.wdpro.eservices_ui.resort.mvp.presenter.d
                public final Object invoke() {
                    return Unit.INSTANCE;
                }
            };
        }
        roomNumberAdapterPresenter.onUpdateRoomDetails(roomDetails, function0);
    }

    private final List<Room> roomDetailsToRooms(RoomDetails roomDetails, List<? extends Accommodation> accommodations) {
        List<RoomAttributes> roomAttributes;
        ArrayList arrayList = new ArrayList();
        if (roomDetails != null && (roomAttributes = roomDetails.getRoomAttributes()) != null) {
            for (RoomAttributes roomAttributes2 : roomAttributes) {
                if (roomAttributes2 != null) {
                    Room.Builder builder = new Room.Builder();
                    builder.withRoomAttributes(roomAttributes2).checkedIn(true);
                    arrayList.add(builder.build());
                }
            }
        }
        if (accommodations != null && arrayList.size() < accommodations.size()) {
            int size = accommodations.size();
            for (int size2 = arrayList.size(); size2 < size; size2++) {
                arrayList.add(new Room.Builder().build());
            }
        }
        return arrayList;
    }

    private final void setActionToHolder(ResortRoomNumberView view, ResortReservationModel model, ResortRoomNumberAdapter.FacilityRoomNumberViewHolder holder) {
        if (shouldShowRoomNumberCTA(model.getReservation())) {
            view.showRoomNumberCTA(holder.getRoomNumberSectionParentLayout());
            view.setShouldSendAccessibilityEvent(Boolean.TRUE);
        } else {
            view.showCheckBackLaterView(holder);
            view.setShouldSendAccessibilityEvent(Boolean.FALSE);
        }
        if (model.getIsWaitingRoomServiceResponse()) {
            view.hideRoomNumberCTA();
            view.showLoading();
        }
    }

    private final boolean shouldShowRoomNumberCTA(ResortItem resortItem) {
        if (this.dateTimeUtils.isOnGoingReservation(resortItem != null ? resortItem.getStartDateTime() : null, resortItem != null ? resortItem.getEndDateTime() : null)) {
            return isAnyAccommodationCheckedIn(resortItem != null ? resortItem.getAccommodations() : null) && resortItem != null && resortItem.isOlciFlowCompleted(resortItem.getOlciEligibility()) && this.accessManager.isCurrentGuestPartOfReservation(resortItem.getAccommodations());
        }
        return false;
    }

    private final void showCheckBackLaterViewSection() {
        ResortRoomNumberView resortRoomNumberView;
        ResortReservationModel resortReservationModel = this.model;
        int numberOfRooms = resortReservationModel != null ? resortReservationModel.getNumberOfRooms() : 0;
        if (numberOfRooms <= 1) {
            ResortRoomNumberView resortRoomNumberView2 = this.view;
            if (resortRoomNumberView2 != null) {
                resortRoomNumberView2.showCheckBackLaterView(this.holder);
            }
        } else {
            ResortRoomNumberView resortRoomNumberView3 = this.view;
            if (resortRoomNumberView3 != null) {
                resortRoomNumberView3.showCheckBackLaterMultiRoomView(this.holder, numberOfRooms);
            }
        }
        ResortRoomNumberAdapter.FacilityRoomNumberViewHolder facilityRoomNumberViewHolder = this.holder;
        if (facilityRoomNumberViewHolder == null || (resortRoomNumberView = this.view) == null) {
            return;
        }
        resortRoomNumberView.animateRoomNumberView(facilityRoomNumberViewHolder.getRoomNumberSectionParentLayout());
    }

    private final void showRoomNumberSection() {
        List<Room> rooms = getRooms();
        this.rooms = rooms;
        if (rooms != null) {
            int i = 0;
            for (Object obj : rooms) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                Room room = (Room) obj;
                ResortRoomNumberAdapter.FacilityRoomNumberViewHolder facilityRoomNumberViewHolder = this.holder;
                List<? extends Room> list = this.rooms;
                Integer numValueOf = list != null ? Integer.valueOf(list.size()) : null;
                Intrinsics.checkNotNull(numValueOf);
                addRoomNumberSection(room, facilityRoomNumberViewHolder, i2, numValueOf.intValue());
                i = i2;
            }
        }
        ResortRoomNumberView resortRoomNumberView = this.view;
        if (resortRoomNumberView != null) {
            ResortRoomNumberAdapter.FacilityRoomNumberViewHolder facilityRoomNumberViewHolder2 = this.holder;
            if (resortRoomNumberView.isShowingMultipleRooms(facilityRoomNumberViewHolder2 != null ? facilityRoomNumberViewHolder2.getRoomNumberSectionParentLayout() : null)) {
                ResortRoomNumberAdapter.FacilityRoomNumberViewHolder facilityRoomNumberViewHolder3 = this.holder;
                resortRoomNumberView.animateLayoutHeightChange(facilityRoomNumberViewHolder3 != null ? facilityRoomNumberViewHolder3.getRoomNumberSectionParentLayout() : null);
            }
            ResortRoomNumberAdapter.FacilityRoomNumberViewHolder facilityRoomNumberViewHolder4 = this.holder;
            resortRoomNumberView.animateRoomNumberView(facilityRoomNumberViewHolder4 != null ? facilityRoomNumberViewHolder4.getRoomNumberSectionParentLayout() : null);
        }
    }

    public final void hideLoader() {
        ResortRoomNumberView resortRoomNumberView = this.view;
        if (resortRoomNumberView != null) {
            resortRoomNumberView.hideLoading(this.holder);
        }
    }

    public final void onShowRoomNumberCTAClicked() {
        ResortRoomNumberView resortRoomNumberView = this.view;
        if (resortRoomNumberView != null) {
            ResortReservationModel resortReservationModel = this.model;
            if (resortReservationModel != null) {
                resortReservationModel.setWaitingRoomServiceResponse(true);
            }
            resortRoomNumberView.hideRoomNumberCTA();
            resortRoomNumberView.showLoading();
            resortRoomNumberView.onSeeRoomNumberPressed();
        }
    }

    public final void onUpdateRoomDetails(@Nullable RoomDetails roomDetails, @NotNull Function0<Unit> onComplete) {
        ResortReservationModel resortReservationModel;
        List roomAttributes;
        ResortItem reservation;
        Intrinsics.checkNotNullParameter(onComplete, "onComplete");
        if (this.view != null && (resortReservationModel = this.model) != null && this.holder != null) {
            if (resortReservationModel != null) {
                resortReservationModel.setWaitingRoomServiceResponse(false);
            }
            hideLoader();
            if (roomDetails == null || (roomAttributes = roomDetails.getRoomAttributes()) == null || roomAttributes.isEmpty()) {
                showCheckBackLaterViewSection();
                return;
            }
            ArrayList arrayList = new ArrayList();
            ResortReservationModel resortReservationModel2 = this.model;
            ResortReservationModel resortReservationModelBuild = null;
            resortReservationModelBuild = null;
            arrayList.add(resortReservationModel2 != null ? resortReservationModel2.getFinderItem() : null);
            ResortReservationModel resortReservationModel3 = this.model;
            arrayList.addAll(getRoomLocations(resortReservationModel3 != null ? resortReservationModel3.getFinderItem() : null, roomDetails));
            ResortReservationModel resortReservationModel4 = this.model;
            if (resortReservationModel4 != null && (reservation = resortReservationModel4.getReservation()) != null) {
                ResortReservationModel.Builder builder = new ResortReservationModel.Builder(reservation, resortReservationModel4.getPartyMembers(), resortReservationModel4.getIsAdult());
                x finderItem = resortReservationModel4.getFinderItem();
                resortReservationModelBuild = builder.withFinderItem(finderItem instanceof v ? (v) finderItem : null).withResortAddress(resortReservationModel4.getResortAddress()).withRoomDetails(roomDetails).withBuildingLocations(CollectionsKt.toList(arrayList)).build();
            }
            this.model = resortReservationModelBuild;
            showRoomNumberSection();
        }
        onComplete.invoke();
    }

    public final void setModelAndHolder(@Nullable ResortReservationModel model, @NotNull ResortRoomNumberAdapter.FacilityRoomNumberViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        ResortRoomNumberView resortRoomNumberView = this.view;
        if (resortRoomNumberView == null || model == null) {
            return;
        }
        this.model = model;
        this.holder = holder;
        setActionToHolder(resortRoomNumberView, model, holder);
    }

    public final void setView(@Nullable ResortRoomNumberView view) {
        this.view = view;
    }
}
