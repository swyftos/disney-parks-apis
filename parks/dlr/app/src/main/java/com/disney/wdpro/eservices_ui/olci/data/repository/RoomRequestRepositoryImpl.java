package com.disney.wdpro.eservices_ui.olci.data.repository;

import com.disney.wdpro.eservices_ui.olci.data.datasource.local.checkin.CheckInLocalDataSource;
import com.disney.wdpro.eservices_ui.olci.data.datasource.local.checkin.CheckInLocalDataSourceImplKt;
import com.disney.wdpro.eservices_ui.olci.data.datasource.local.content.CheckInStaticCopiesLocalDataSource;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.Accommodation;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.AccommodationProfile;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.RoomCheckInDetails;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.RoomRequestContent;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.TravelPlanSegmentDetails;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.CheckInAllCopies;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.CheckInStaticCopies;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.ErrorScreen;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.RoomRequestCopies;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.RoomRequestDetailView;
import com.disney.wdpro.eservices_ui.olci.domain.CheckInData;
import com.disney.wdpro.eservices_ui.olci.domain.repository.RoomRequestRepository;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0016\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0016\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0015H\u0016J$\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\n2\b\u0010\u001a\u001a\u0004\u0018\u00010\n2\u0006\u0010\u001b\u001a\u00020\u001cH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/data/repository/RoomRequestRepositoryImpl;", "Lcom/disney/wdpro/eservices_ui/olci/domain/repository/RoomRequestRepository;", "checkInLocalDataSource", "Lcom/disney/wdpro/eservices_ui/olci/data/datasource/local/checkin/CheckInLocalDataSource;", "checkInStaticCopiesLocalDataSource", "Lcom/disney/wdpro/eservices_ui/olci/data/datasource/local/content/CheckInStaticCopiesLocalDataSource;", "<init>", "(Lcom/disney/wdpro/eservices_ui/olci/data/datasource/local/checkin/CheckInLocalDataSource;Lcom/disney/wdpro/eservices_ui/olci/data/datasource/local/content/CheckInStaticCopiesLocalDataSource;)V", "accomodationsProfileList", "", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/AccommodationProfile;", "getAccomodationsProfileList", "()Ljava/util/List;", "setAccomodationsProfileList", "(Ljava/util/List;)V", "fetchRoomRequestContent", "Lkotlin/Result;", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/RoomRequestContent;", "fetchRoomRequestContent-d1pmJ48", "()Ljava/lang/Object;", "getGuestRoomRequestSelections", "", "", "saveRoomRequests", "", "firstSelection", "secondSelection", "topr", "", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class RoomRequestRepositoryImpl implements RoomRequestRepository {
    public static final int $stable = 8;

    @Nullable
    private List<? extends AccommodationProfile> accomodationsProfileList;

    @NotNull
    private final CheckInLocalDataSource checkInLocalDataSource;

    @NotNull
    private final CheckInStaticCopiesLocalDataSource checkInStaticCopiesLocalDataSource;

    @Inject
    public RoomRequestRepositoryImpl(@NotNull CheckInLocalDataSource checkInLocalDataSource, @NotNull CheckInStaticCopiesLocalDataSource checkInStaticCopiesLocalDataSource) {
        Intrinsics.checkNotNullParameter(checkInLocalDataSource, "checkInLocalDataSource");
        Intrinsics.checkNotNullParameter(checkInStaticCopiesLocalDataSource, "checkInStaticCopiesLocalDataSource");
        this.checkInLocalDataSource = checkInLocalDataSource;
        this.checkInStaticCopiesLocalDataSource = checkInStaticCopiesLocalDataSource;
    }

    @Override // com.disney.wdpro.eservices_ui.olci.domain.repository.RoomRequestRepository
    @NotNull
    /* JADX INFO: renamed from: fetchRoomRequestContent-d1pmJ48, reason: not valid java name */
    public Object mo186fetchRoomRequestContentd1pmJ48() {
        TravelPlanSegmentDetails travelPlanSegmentDetails;
        List<Accommodation> accommodation;
        Accommodation accommodation2;
        CheckInAllCopies strings;
        CheckInAllCopies strings2;
        RoomRequestCopies roomRequest;
        try {
            CheckInStaticCopies checkInStaticCopies = this.checkInStaticCopiesLocalDataSource.getCheckInStaticCopies();
            List<AccommodationProfile> profilesInfos = null;
            RoomRequestDetailView detailView = (checkInStaticCopies == null || (strings2 = checkInStaticCopies.getStrings()) == null || (roomRequest = strings2.getRoomRequest()) == null) ? null : roomRequest.getDetailView();
            CheckInStaticCopies checkInStaticCopies2 = this.checkInStaticCopiesLocalDataSource.getCheckInStaticCopies();
            ErrorScreen errorScreen = (checkInStaticCopies2 == null || (strings = checkInStaticCopies2.getStrings()) == null) ? null : strings.getErrorScreen();
            RoomCheckInDetails roomCheckInDetailsFetchRoomCheckInDetails = this.checkInLocalDataSource.fetchRoomCheckInDetails();
            if (roomCheckInDetailsFetchRoomCheckInDetails != null && (travelPlanSegmentDetails = roomCheckInDetailsFetchRoomCheckInDetails.getTravelPlanSegmentDetails()) != null && (accommodation = travelPlanSegmentDetails.getAccommodation()) != null && (accommodation2 = (Accommodation) CollectionsKt.firstOrNull(accommodation)) != null) {
                profilesInfos = accommodation2.getProfilesInfos();
            }
            this.accomodationsProfileList = profilesInfos;
            return Result.constructor-impl(new RoomRequestContent(detailView, errorScreen, profilesInfos));
        } catch (Exception e) {
            Result.Companion companion = Result.Companion;
            return Result.constructor-impl(ResultKt.createFailure(e));
        }
    }

    @Nullable
    public final List<AccommodationProfile> getAccomodationsProfileList() {
        return this.accomodationsProfileList;
    }

    @Override // com.disney.wdpro.eservices_ui.olci.domain.repository.RoomRequestRepository
    @NotNull
    public Map<String, AccommodationProfile> getGuestRoomRequestSelections() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        CheckInData checkInDataFetchCheckInData = this.checkInLocalDataSource.fetchCheckInData();
        linkedHashMap.put(CheckInLocalDataSourceImplKt.FIRST_SELECTION, checkInDataFetchCheckInData != null ? checkInDataFetchCheckInData.getFirstRequest() : null);
        CheckInData checkInDataFetchCheckInData2 = this.checkInLocalDataSource.fetchCheckInData();
        linkedHashMap.put(CheckInLocalDataSourceImplKt.SECOND_SELECTION, checkInDataFetchCheckInData2 != null ? checkInDataFetchCheckInData2.getSecondRequest() : null);
        CheckInData checkInDataFetchCheckInData3 = this.checkInLocalDataSource.fetchCheckInData();
        linkedHashMap.put("TOPRR", checkInDataFetchCheckInData3 != null ? checkInDataFetchCheckInData3.getRoomReadyOverLocation() : null);
        return linkedHashMap;
    }

    @Override // com.disney.wdpro.eservices_ui.olci.domain.repository.RoomRequestRepository
    public void saveRoomRequests(@Nullable AccommodationProfile firstSelection, @Nullable AccommodationProfile secondSelection, boolean topr) {
        TravelPlanSegmentDetails travelPlanSegmentDetails;
        List<Accommodation> accommodation;
        Accommodation accommodation2;
        List<AccommodationProfile> profiles;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        RoomCheckInDetails roomCheckInDetailsFetchRoomCheckInDetails = this.checkInLocalDataSource.fetchRoomCheckInDetails();
        AccommodationProfile accommodationProfile = (roomCheckInDetailsFetchRoomCheckInDetails == null || (travelPlanSegmentDetails = roomCheckInDetailsFetchRoomCheckInDetails.getTravelPlanSegmentDetails()) == null || (accommodation = travelPlanSegmentDetails.getAccommodation()) == null || (accommodation2 = (Accommodation) CollectionsKt.firstOrNull(accommodation)) == null || (profiles = accommodation2.getProfiles()) == null) ? null : (AccommodationProfile) CollectionsKt.firstOrNull(profiles);
        linkedHashMap.put(CheckInLocalDataSourceImplKt.FIRST_SELECTION, firstSelection);
        linkedHashMap.put(CheckInLocalDataSourceImplKt.SECOND_SELECTION, secondSelection);
        if (accommodationProfile != null) {
            accommodationProfile.setSelected(topr);
            linkedHashMap.put("TOPRR", accommodationProfile);
        }
        this.checkInLocalDataSource.saveRoomRequest(MapsKt.toMap(linkedHashMap));
    }

    public final void setAccomodationsProfileList(@Nullable List<? extends AccommodationProfile> list) {
        this.accomodationsProfileList = list;
    }
}
