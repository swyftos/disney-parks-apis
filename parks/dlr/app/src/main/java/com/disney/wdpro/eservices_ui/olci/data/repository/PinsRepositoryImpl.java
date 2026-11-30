package com.disney.wdpro.eservices_ui.olci.data.repository;

import com.disney.wdpro.eservices_ui.commons.domain.ProfileUserInfoManager;
import com.disney.wdpro.eservices_ui.key.domain.BluetoothController;
import com.disney.wdpro.eservices_ui.olci.data.datasource.local.checkin.CheckInLocalDataSource;
import com.disney.wdpro.eservices_ui.olci.data.datasource.local.content.CheckInStaticCopiesLocalDataSource;
import com.disney.wdpro.eservices_ui.olci.data.datasource.remote.guest.AvatarRemoteDataSource;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.Accommodation;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.AccountDetailGuest;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.ChargeAccountDetails;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.ExternalReference;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.PinsContent;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.RoomCheckInDetails;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.TravelPlanSegmentDetails;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.CheckInAllCopies;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.CheckInStaticCopies;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.PinsCopies;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.PinsDetailViewCopies;
import com.disney.wdpro.eservices_ui.olci.domain.Pin;
import com.disney.wdpro.eservices_ui.olci.domain.repository.PinsRepository;
import com.disney.wdpro.facility.dto.ParkReservationModuleDTO;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0018\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\rH\u0096@¢\u0006\u0004\b\u000f\u0010\u0010J\u0016\u0010\u0011\u001a\u00020\u00122\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014H\u0016J\b\u0010\u0016\u001a\u00020\u0017H\u0016J>\u0010\u0018\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0017\u0012\u0006\u0012\u0004\u0018\u00010\u0017\u0018\u00010\u00192\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001b0\u00142\u000e\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u0014H\u0082@¢\u0006\u0002\u0010\u001eJ\u000e\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001b0\u0014H\u0002J\u0012\u0010 \u001a\u0004\u0018\u00010\u00172\u0006\u0010!\u001a\u00020\u001bH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/data/repository/PinsRepositoryImpl;", "Lcom/disney/wdpro/eservices_ui/olci/domain/repository/PinsRepository;", "checkInLocalDataSource", "Lcom/disney/wdpro/eservices_ui/olci/data/datasource/local/checkin/CheckInLocalDataSource;", "checkInStaticCopiesLocalDataSource", "Lcom/disney/wdpro/eservices_ui/olci/data/datasource/local/content/CheckInStaticCopiesLocalDataSource;", "avatarRemoteDataSource", "Lcom/disney/wdpro/eservices_ui/olci/data/datasource/remote/guest/AvatarRemoteDataSource;", "profileUserInfoManager", "Lcom/disney/wdpro/eservices_ui/commons/domain/ProfileUserInfoManager;", "<init>", "(Lcom/disney/wdpro/eservices_ui/olci/data/datasource/local/checkin/CheckInLocalDataSource;Lcom/disney/wdpro/eservices_ui/olci/data/datasource/local/content/CheckInStaticCopiesLocalDataSource;Lcom/disney/wdpro/eservices_ui/olci/data/datasource/remote/guest/AvatarRemoteDataSource;Lcom/disney/wdpro/eservices_ui/commons/domain/ProfileUserInfoManager;)V", "fetchPinsContent", "Lkotlin/Result;", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/PinsContent;", "fetchPinsContent-IoAF18A", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onSavePins", "", "pins", "", "Lcom/disney/wdpro/eservices_ui/olci/domain/Pin;", "getLoggedUserId", "", "getGuestAvatars", "", ParkReservationModuleDTO.GUESTS_KEY, "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/AccountDetailGuest;", "accomodations", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/Accommodation;", "(Ljava/util/List;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getSortGuests", "getGuestReference", ParkReservationModuleDTO.GUEST_KEY, "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPinsRepositoryImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PinsRepositoryImpl.kt\ncom/disney/wdpro/eservices_ui/olci/data/repository/PinsRepositoryImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,78:1\n1869#2,2:79\n*S KotlinDebug\n*F\n+ 1 PinsRepositoryImpl.kt\ncom/disney/wdpro/eservices_ui/olci/data/repository/PinsRepositoryImpl\n*L\n60#1:79,2\n*E\n"})
public final class PinsRepositoryImpl implements PinsRepository {
    public static final int $stable = 8;

    @NotNull
    private final AvatarRemoteDataSource avatarRemoteDataSource;

    @NotNull
    private final CheckInLocalDataSource checkInLocalDataSource;

    @NotNull
    private final CheckInStaticCopiesLocalDataSource checkInStaticCopiesLocalDataSource;

    @NotNull
    private final ProfileUserInfoManager profileUserInfoManager;

    @Inject
    public PinsRepositoryImpl(@NotNull CheckInLocalDataSource checkInLocalDataSource, @NotNull CheckInStaticCopiesLocalDataSource checkInStaticCopiesLocalDataSource, @NotNull AvatarRemoteDataSource avatarRemoteDataSource, @NotNull ProfileUserInfoManager profileUserInfoManager) {
        Intrinsics.checkNotNullParameter(checkInLocalDataSource, "checkInLocalDataSource");
        Intrinsics.checkNotNullParameter(checkInStaticCopiesLocalDataSource, "checkInStaticCopiesLocalDataSource");
        Intrinsics.checkNotNullParameter(avatarRemoteDataSource, "avatarRemoteDataSource");
        Intrinsics.checkNotNullParameter(profileUserInfoManager, "profileUserInfoManager");
        this.checkInLocalDataSource = checkInLocalDataSource;
        this.checkInStaticCopiesLocalDataSource = checkInStaticCopiesLocalDataSource;
        this.avatarRemoteDataSource = avatarRemoteDataSource;
        this.profileUserInfoManager = profileUserInfoManager;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object getGuestAvatars(List<? extends AccountDetailGuest> list, List<? extends Accommodation> list2, Continuation<? super Map<String, String>> continuation) {
        return this.avatarRemoteDataSource.getGuestsAvatars(list, list2, continuation);
    }

    private final String getGuestReference(AccountDetailGuest guest) {
        ExternalReference externalReference = guest.getExternalReference();
        String referenceValue = externalReference != null ? externalReference.getReferenceValue() : null;
        ExternalReference externalReference2 = guest.getExternalReference();
        if (!StringsKt.equals(RoomCheckInDetails.SWID_REFERENCE_NAME, externalReference2 != null ? externalReference2.getReferenceName() : null, true)) {
            ExternalReference externalReference3 = guest.getExternalReference();
            if (!StringsKt.equals(RoomCheckInDetails.GUID_REFERENCE_NAME, externalReference3 != null ? externalReference3.getReferenceName() : null, true)) {
                return null;
            }
        }
        return referenceValue;
    }

    private final List<AccountDetailGuest> getSortGuests() {
        ChargeAccountDetails chargeAccountDetails;
        RoomCheckInDetails roomCheckInDetailsFetchRoomCheckInDetails = this.checkInLocalDataSource.fetchRoomCheckInDetails();
        List<AccountDetailGuest> guests = (roomCheckInDetailsFetchRoomCheckInDetails == null || (chargeAccountDetails = roomCheckInDetailsFetchRoomCheckInDetails.getChargeAccountDetails()) == null) ? null : chargeAccountDetails.getGuests();
        if (guests == null) {
            guests = CollectionsKt.emptyList();
        }
        String swid = this.profileUserInfoManager.getSwid();
        if (swid == null) {
            swid = "";
        }
        ArrayList arrayList = new ArrayList();
        for (AccountDetailGuest accountDetailGuest : guests) {
            if (swid.length() <= 0 || !Intrinsics.areEqual(swid, getGuestReference(accountDetailGuest))) {
                arrayList.add(accountDetailGuest);
            } else {
                arrayList.add(0, accountDetailGuest);
            }
        }
        return CollectionsKt.toList(arrayList);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.disney.wdpro.eservices_ui.olci.domain.repository.PinsRepository
    @Nullable
    /* JADX INFO: renamed from: fetchPinsContent-IoAF18A, reason: not valid java name */
    public Object mo180fetchPinsContentIoAF18A(@NotNull Continuation<? super Result<PinsContent>> continuation) {
        PinsRepositoryImpl$fetchPinsContent$1 pinsRepositoryImpl$fetchPinsContent$1;
        PinsDetailViewCopies pinsDetailViewCopies;
        List<AccountDetailGuest> list;
        TravelPlanSegmentDetails travelPlanSegmentDetails;
        CheckInAllCopies strings;
        PinsCopies pins;
        if (continuation instanceof PinsRepositoryImpl$fetchPinsContent$1) {
            pinsRepositoryImpl$fetchPinsContent$1 = (PinsRepositoryImpl$fetchPinsContent$1) continuation;
            int i = pinsRepositoryImpl$fetchPinsContent$1.label;
            if ((i & BluetoothController.ERROR) != 0) {
                pinsRepositoryImpl$fetchPinsContent$1.label = i - BluetoothController.ERROR;
            } else {
                pinsRepositoryImpl$fetchPinsContent$1 = new PinsRepositoryImpl$fetchPinsContent$1(this, continuation);
            }
        } else {
            pinsRepositoryImpl$fetchPinsContent$1 = new PinsRepositoryImpl$fetchPinsContent$1(this, continuation);
        }
        Object obj = pinsRepositoryImpl$fetchPinsContent$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = pinsRepositoryImpl$fetchPinsContent$1.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                CheckInStaticCopies checkInStaticCopies = this.checkInStaticCopiesLocalDataSource.getCheckInStaticCopies();
                List<Accommodation> accommodation = null;
                PinsDetailViewCopies detailView = (checkInStaticCopies == null || (strings = checkInStaticCopies.getStrings()) == null || (pins = strings.getPins()) == null) ? null : pins.getDetailView();
                List<AccountDetailGuest> sortGuests = getSortGuests();
                List<AccountDetailGuest> sortGuests2 = getSortGuests();
                RoomCheckInDetails roomCheckInDetailsFetchRoomCheckInDetails = this.checkInLocalDataSource.fetchRoomCheckInDetails();
                if (roomCheckInDetailsFetchRoomCheckInDetails != null && (travelPlanSegmentDetails = roomCheckInDetailsFetchRoomCheckInDetails.getTravelPlanSegmentDetails()) != null) {
                    accommodation = travelPlanSegmentDetails.getAccommodation();
                }
                pinsRepositoryImpl$fetchPinsContent$1.L$0 = detailView;
                pinsRepositoryImpl$fetchPinsContent$1.L$1 = sortGuests;
                pinsRepositoryImpl$fetchPinsContent$1.label = 1;
                Object guestAvatars = getGuestAvatars(sortGuests2, accommodation, pinsRepositoryImpl$fetchPinsContent$1);
                if (guestAvatars == coroutine_suspended) {
                    return coroutine_suspended;
                }
                pinsDetailViewCopies = detailView;
                obj = guestAvatars;
                list = sortGuests;
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                list = (List) pinsRepositoryImpl$fetchPinsContent$1.L$1;
                pinsDetailViewCopies = (PinsDetailViewCopies) pinsRepositoryImpl$fetchPinsContent$1.L$0;
                ResultKt.throwOnFailure(obj);
            }
            Map mapEmptyMap = (Map) obj;
            if (mapEmptyMap == null) {
                mapEmptyMap = MapsKt.emptyMap();
            }
            return Result.constructor-impl(new PinsContent(pinsDetailViewCopies, list, mapEmptyMap));
        } catch (Exception e) {
            Result.Companion companion = Result.Companion;
            return Result.constructor-impl(ResultKt.createFailure(e));
        }
    }

    @Override // com.disney.wdpro.eservices_ui.olci.domain.repository.PinsRepository
    @NotNull
    public String getLoggedUserId() {
        String swid = this.profileUserInfoManager.getSwid();
        return swid == null ? "" : swid;
    }

    @Override // com.disney.wdpro.eservices_ui.olci.domain.repository.PinsRepository
    public void onSavePins(@NotNull List<? extends Pin> pins) {
        Intrinsics.checkNotNullParameter(pins, "pins");
        this.checkInLocalDataSource.savePinGuestInfo(pins);
    }
}
