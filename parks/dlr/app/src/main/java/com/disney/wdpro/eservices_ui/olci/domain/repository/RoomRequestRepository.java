package com.disney.wdpro.eservices_ui.olci.domain.repository;

import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.AccommodationProfile;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003H&¢\u0006\u0004\b\u0005\u0010\u0006J&\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\f\u001a\u00020\rH&J\u0016\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0006\u0012\u0004\u0018\u00010\n0\u000fH&¨\u0006\u0011À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/domain/repository/RoomRequestRepository;", "", "fetchRoomRequestContent", "Lkotlin/Result;", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/RoomRequestContent;", "fetchRoomRequestContent-d1pmJ48", "()Ljava/lang/Object;", "saveRoomRequests", "", "firstSelection", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/AccommodationProfile;", "secondSelection", "topr", "", "getGuestRoomRequestSelections", "", "", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface RoomRequestRepository {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ void saveRoomRequests$default(RoomRequestRepository roomRequestRepository, AccommodationProfile accommodationProfile, AccommodationProfile accommodationProfile2, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: saveRoomRequests");
        }
        if ((i & 4) != 0) {
            z = false;
        }
        roomRequestRepository.saveRoomRequests(accommodationProfile, accommodationProfile2, z);
    }

    @NotNull
    /* JADX INFO: renamed from: fetchRoomRequestContent-d1pmJ48 */
    Object mo186fetchRoomRequestContentd1pmJ48();

    @NotNull
    Map<String, AccommodationProfile> getGuestRoomRequestSelections();

    void saveRoomRequests(@Nullable AccommodationProfile firstSelection, @Nullable AccommodationProfile secondSelection, boolean topr);
}
