package com.disney.wdpro.eservices_ui.olci.domain.usecase;

import com.disney.wdpro.eservices_ui.commons.domain.ProfileUserInfoManager;
import com.disney.wdpro.eservices_ui.key.domain.BluetoothController;
import com.disney.wdpro.eservices_ui.olci.data.datasource.local.checkin.CheckInLocalDataSource;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.AccommodationProfile;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.GuestAddress;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.PetInfo;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.RoomCheckInDetails;
import com.disney.wdpro.eservices_ui.olci.data.dto.post.GuestCheckInDetails;
import com.disney.wdpro.eservices_ui.olci.domain.CheckInData;
import com.disney.wdpro.eservices_ui.olci.domain.Pin;
import com.disney.wdpro.eservices_ui.olci.domain.repository.CheckInRepository;
import com.disney.wdpro.eservices_ui.olci.utils.OlciNewRelicUtils;
import com.disney.wdpro.service.model.Address;
import com.disney.wdpro.service.model.ProfileEnvironment;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ&\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0010H\u0086B¢\u0006\u0004\b\u0014\u0010\u0015J\b\u0010\u0016\u001a\u00020\u0017H\u0002J\n\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0002J\n\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/domain/usecase/CommitCheckInDataUseCase;", "", "checkInRepository", "Lcom/disney/wdpro/eservices_ui/olci/domain/repository/CheckInRepository;", "profileUserInfoManager", "Lcom/disney/wdpro/eservices_ui/commons/domain/ProfileUserInfoManager;", "checkInLocalDataSource", "Lcom/disney/wdpro/eservices_ui/olci/data/datasource/local/checkin/CheckInLocalDataSource;", "environment", "Lcom/disney/wdpro/service/model/ProfileEnvironment;", "builder", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/post/GuestCheckInDetails$Builder;", "<init>", "(Lcom/disney/wdpro/eservices_ui/olci/domain/repository/CheckInRepository;Lcom/disney/wdpro/eservices_ui/commons/domain/ProfileUserInfoManager;Lcom/disney/wdpro/eservices_ui/olci/data/datasource/local/checkin/CheckInLocalDataSource;Lcom/disney/wdpro/service/model/ProfileEnvironment;Lcom/disney/wdpro/eservices_ui/olci/data/dto/post/GuestCheckInDetails$Builder;)V", "invoke", "Lkotlin/Result;", "", OlciNewRelicUtils.CHECK_IN_SOURCE, "", "byPassCardAuth", "invoke-0E7RQCE", "(Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getGuestCheckInDetails", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/post/GuestCheckInDetails;", "getCheckInData", "Lcom/disney/wdpro/eservices_ui/olci/domain/CheckInData;", "getAddress", "Lcom/disney/wdpro/service/model/Address;", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCommitCheckInDataUseCase.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CommitCheckInDataUseCase.kt\ncom/disney/wdpro/eservices_ui/olci/domain/usecase/CommitCheckInDataUseCase\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,91:1\n1#2:92\n*E\n"})
public final class CommitCheckInDataUseCase {
    public static final int $stable = 8;

    @NotNull
    private final GuestCheckInDetails.Builder builder;

    @NotNull
    private final CheckInLocalDataSource checkInLocalDataSource;

    @NotNull
    private final CheckInRepository checkInRepository;

    @NotNull
    private final ProfileEnvironment environment;

    @NotNull
    private final ProfileUserInfoManager profileUserInfoManager;

    @Inject
    public CommitCheckInDataUseCase(@NotNull CheckInRepository checkInRepository, @NotNull ProfileUserInfoManager profileUserInfoManager, @NotNull CheckInLocalDataSource checkInLocalDataSource, @NotNull ProfileEnvironment profileEnvironment, @NotNull GuestCheckInDetails.Builder builder) {
        Intrinsics.checkNotNullParameter(checkInRepository, "checkInRepository");
        Intrinsics.checkNotNullParameter(profileUserInfoManager, "profileUserInfoManager");
        Intrinsics.checkNotNullParameter(checkInLocalDataSource, "checkInLocalDataSource");
        Intrinsics.checkNotNullParameter(profileEnvironment, "environment");
        Intrinsics.checkNotNullParameter(builder, "builder");
        this.checkInRepository = checkInRepository;
        this.profileUserInfoManager = profileUserInfoManager;
        this.checkInLocalDataSource = checkInLocalDataSource;
        this.environment = profileEnvironment;
        this.builder = builder;
    }

    private final Address getAddress() {
        CheckInData checkInDataFetchCheckInData = this.checkInLocalDataSource.fetchCheckInData();
        Address address = checkInDataFetchCheckInData != null ? checkInDataFetchCheckInData.getAddress() : null;
        RoomCheckInDetails roomCheckInDetailsFetchRoomCheckInDetails = this.checkInLocalDataSource.fetchRoomCheckInDetails();
        GuestAddress guestAddress = roomCheckInDetailsFetchRoomCheckInDetails != null ? roomCheckInDetailsFetchRoomCheckInDetails.getGuestAddress() : null;
        RoomCheckInDetails roomCheckInDetailsFetchRoomCheckInDetails2 = this.checkInLocalDataSource.fetchRoomCheckInDetails();
        GuestAddress mdxAccountAddress = roomCheckInDetailsFetchRoomCheckInDetails2 != null ? roomCheckInDetailsFetchRoomCheckInDetails2.getMdxAccountAddress() : null;
        if (address != null) {
            return address;
        }
        if (guestAddress != null) {
            return guestAddress.toAddress();
        }
        if (mdxAccountAddress != null) {
            return mdxAccountAddress.toAddress();
        }
        return null;
    }

    private final CheckInData getCheckInData() {
        AccommodationProfile accommodationProfile;
        PetInfo petInfo;
        CheckInData checkInDataFetchCheckInData = this.checkInLocalDataSource.fetchCheckInData();
        RoomCheckInDetails roomCheckInDetailsFetchRoomCheckInDetails = this.checkInLocalDataSource.fetchRoomCheckInDetails();
        Address address = getAddress();
        String emailNotification = checkInDataFetchCheckInData != null ? checkInDataFetchCheckInData.getEmailNotification() : null;
        String mobileNotification = checkInDataFetchCheckInData != null ? checkInDataFetchCheckInData.getMobileNotification() : null;
        List<Pin> pins = checkInDataFetchCheckInData != null ? checkInDataFetchCheckInData.getPins() : null;
        if (pins == null) {
            pins = CollectionsKt.emptyList();
        }
        List<Pin> list = pins;
        AccommodationProfile firstRequest = checkInDataFetchCheckInData != null ? checkInDataFetchCheckInData.getFirstRequest() : null;
        AccommodationProfile secondRequest = checkInDataFetchCheckInData != null ? checkInDataFetchCheckInData.getSecondRequest() : null;
        AccommodationProfile roomReadyOverLocation = checkInDataFetchCheckInData != null ? checkInDataFetchCheckInData.getRoomReadyOverLocation() : null;
        if (roomReadyOverLocation == null) {
            roomReadyOverLocation = null;
        }
        if (roomReadyOverLocation != null) {
            accommodationProfile = roomReadyOverLocation;
        } else if (roomCheckInDetailsFetchRoomCheckInDetails != null) {
            roomReadyOverLocation = roomCheckInDetailsFetchRoomCheckInDetails.getRoomReadyOverLocation();
            accommodationProfile = roomReadyOverLocation;
        } else {
            accommodationProfile = null;
        }
        PetInfo petInfo2 = checkInDataFetchCheckInData != null ? checkInDataFetchCheckInData.getPetInfo() : null;
        if (petInfo2 == null) {
            petInfo2 = null;
        }
        if (petInfo2 == null) {
            petInfo = roomCheckInDetailsFetchRoomCheckInDetails != null ? roomCheckInDetailsFetchRoomCheckInDetails.getPetInfo() : null;
        } else {
            petInfo = petInfo2;
        }
        return new CheckInData(firstRequest, secondRequest, accommodationProfile, emailNotification, mobileNotification, list, address, petInfo);
    }

    private final GuestCheckInDetails getGuestCheckInDetails() {
        CheckInData checkInData = getCheckInData();
        RoomCheckInDetails roomCheckInDetailsFetchRoomCheckInDetails = this.checkInLocalDataSource.fetchRoomCheckInDetails();
        GuestCheckInDetails.Builder builderWithEnvironment = this.builder.withAddress(checkInData != null ? checkInData.getAddress() : null).withCard(this.checkInLocalDataSource.getCard()).withCheckInData(checkInData).withEnvironment(this.environment);
        String selectedArrivalTimeKey = this.checkInLocalDataSource.getSelectedArrivalTimeKey();
        if (selectedArrivalTimeKey == null) {
            selectedArrivalTimeKey = "";
        }
        return builderWithEnvironment.withArrivalTime(selectedArrivalTimeKey).withRoomCheckInDetails(roomCheckInDetailsFetchRoomCheckInDetails).withSWID(this.profileUserInfoManager.getSwid()).withMagicBandsOptedOut(false).withServiceYourWayOptIn(null).build();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    /* JADX INFO: renamed from: invoke-0E7RQCE, reason: not valid java name */
    public final Object m239invoke0E7RQCE(@NotNull String str, boolean z, @NotNull Continuation<? super Result<Boolean>> continuation) {
        CommitCheckInDataUseCase$invoke$1 commitCheckInDataUseCase$invoke$1;
        if (continuation instanceof CommitCheckInDataUseCase$invoke$1) {
            commitCheckInDataUseCase$invoke$1 = (CommitCheckInDataUseCase$invoke$1) continuation;
            int i = commitCheckInDataUseCase$invoke$1.label;
            if ((i & BluetoothController.ERROR) != 0) {
                commitCheckInDataUseCase$invoke$1.label = i - BluetoothController.ERROR;
            } else {
                commitCheckInDataUseCase$invoke$1 = new CommitCheckInDataUseCase$invoke$1(this, continuation);
            }
        } else {
            commitCheckInDataUseCase$invoke$1 = new CommitCheckInDataUseCase$invoke$1(this, continuation);
        }
        Object obj = commitCheckInDataUseCase$invoke$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = commitCheckInDataUseCase$invoke$1.label;
        if (i2 != 0) {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return ((Result) obj).unbox-impl();
        }
        ResultKt.throwOnFailure(obj);
        CheckInRepository checkInRepository = this.checkInRepository;
        GuestCheckInDetails guestCheckInDetails = getGuestCheckInDetails();
        commitCheckInDataUseCase$invoke$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
        commitCheckInDataUseCase$invoke$1.Z$0 = z;
        commitCheckInDataUseCase$invoke$1.label = 1;
        Object objMo171saveCheckInDataBWLJW6A = checkInRepository.mo171saveCheckInDataBWLJW6A(guestCheckInDetails, str, z, commitCheckInDataUseCase$invoke$1);
        return objMo171saveCheckInDataBWLJW6A == coroutine_suspended ? coroutine_suspended : objMo171saveCheckInDataBWLJW6A;
    }
}
