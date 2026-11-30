package com.disney.wdpro.eservices_ui.olci.data.datasource.remote.checkin;

import com.disney.wdpro.eservices_ui.commons.business.RoomDetailsApiClientImpl;
import com.disney.wdpro.eservices_ui.commons.domain.ProfileUserInfoManager;
import com.disney.wdpro.eservices_ui.commons.utils.Executor;
import com.disney.wdpro.eservices_ui.key.domain.BluetoothController;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.RoomCheckInDetails;
import com.disney.wdpro.eservices_ui.olci.data.dto.post.GuestCheckInDetails;
import com.disney.wdpro.eservices_ui.olci.data.service.RoomCheckInApiClient;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ0\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000b2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000eH\u0096@¢\u0006\u0004\b\u0011\u0010\u0012J0\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u000b2\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u0014H\u0096@¢\u0006\u0004\b\u0018\u0010\u0019R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/data/datasource/remote/checkin/RoomCheckInRemoteDataSourceImpl;", "Lcom/disney/wdpro/eservices_ui/olci/data/datasource/remote/checkin/RoomCheckInRemoteDataSource;", "roomCheckInApiClient", "Lcom/disney/wdpro/eservices_ui/olci/data/service/RoomCheckInApiClient;", "profileUserInfoManager", "Lcom/disney/wdpro/eservices_ui/commons/domain/ProfileUserInfoManager;", "executor", "Lcom/disney/wdpro/eservices_ui/commons/utils/Executor;", "<init>", "(Lcom/disney/wdpro/eservices_ui/olci/data/service/RoomCheckInApiClient;Lcom/disney/wdpro/eservices_ui/commons/domain/ProfileUserInfoManager;Lcom/disney/wdpro/eservices_ui/commons/utils/Executor;)V", "getCheckInData", "Lkotlin/Result;", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/RoomCheckInDetails;", RoomDetailsApiClientImpl.QUERY_PARAM_RESERVATION_NUMBER, "", "checkInSourceProcess", "localeAsString", "getCheckInData-BWLJW6A", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "postCheckInData", "", "guestCheckInDetails", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/post/GuestCheckInDetails;", "byPassCardAuth", "postCheckInData-BWLJW6A", "(Lcom/disney/wdpro/eservices_ui/olci/data/dto/post/GuestCheckInDetails;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class RoomCheckInRemoteDataSourceImpl implements RoomCheckInRemoteDataSource {
    public static final int $stable = 8;

    @NotNull
    private final Executor executor;

    @NotNull
    private final ProfileUserInfoManager profileUserInfoManager;

    @NotNull
    private final RoomCheckInApiClient roomCheckInApiClient;

    @Inject
    public RoomCheckInRemoteDataSourceImpl(@NotNull RoomCheckInApiClient roomCheckInApiClient, @NotNull ProfileUserInfoManager profileUserInfoManager, @NotNull Executor executor) {
        Intrinsics.checkNotNullParameter(roomCheckInApiClient, "roomCheckInApiClient");
        Intrinsics.checkNotNullParameter(profileUserInfoManager, "profileUserInfoManager");
        Intrinsics.checkNotNullParameter(executor, "executor");
        this.roomCheckInApiClient = roomCheckInApiClient;
        this.profileUserInfoManager = profileUserInfoManager;
        this.executor = executor;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.disney.wdpro.eservices_ui.olci.data.datasource.remote.checkin.RoomCheckInRemoteDataSource
    @Nullable
    /* JADX INFO: renamed from: getCheckInData-BWLJW6A */
    public Object mo151getCheckInDataBWLJW6A(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull Continuation<? super Result<? extends RoomCheckInDetails>> continuation) {
        RoomCheckInRemoteDataSourceImpl$getCheckInData$1 roomCheckInRemoteDataSourceImpl$getCheckInData$1;
        if (continuation instanceof RoomCheckInRemoteDataSourceImpl$getCheckInData$1) {
            roomCheckInRemoteDataSourceImpl$getCheckInData$1 = (RoomCheckInRemoteDataSourceImpl$getCheckInData$1) continuation;
            int i = roomCheckInRemoteDataSourceImpl$getCheckInData$1.label;
            if ((i & BluetoothController.ERROR) != 0) {
                roomCheckInRemoteDataSourceImpl$getCheckInData$1.label = i - BluetoothController.ERROR;
            } else {
                roomCheckInRemoteDataSourceImpl$getCheckInData$1 = new RoomCheckInRemoteDataSourceImpl$getCheckInData$1(this, continuation);
            }
        } else {
            roomCheckInRemoteDataSourceImpl$getCheckInData$1 = new RoomCheckInRemoteDataSourceImpl$getCheckInData$1(this, continuation);
        }
        Object objLaunchInNetWorkThread = roomCheckInRemoteDataSourceImpl$getCheckInData$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = roomCheckInRemoteDataSourceImpl$getCheckInData$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objLaunchInNetWorkThread);
            Executor executor = this.executor;
            RoomCheckInRemoteDataSourceImpl$getCheckInData$2 roomCheckInRemoteDataSourceImpl$getCheckInData$2 = new RoomCheckInRemoteDataSourceImpl$getCheckInData$2(str, this, str2, str3, null);
            roomCheckInRemoteDataSourceImpl$getCheckInData$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
            roomCheckInRemoteDataSourceImpl$getCheckInData$1.L$1 = SpillingKt.nullOutSpilledVariable(str2);
            roomCheckInRemoteDataSourceImpl$getCheckInData$1.L$2 = SpillingKt.nullOutSpilledVariable(str3);
            roomCheckInRemoteDataSourceImpl$getCheckInData$1.label = 1;
            objLaunchInNetWorkThread = executor.launchInNetWorkThread(roomCheckInRemoteDataSourceImpl$getCheckInData$2, roomCheckInRemoteDataSourceImpl$getCheckInData$1);
            if (objLaunchInNetWorkThread == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objLaunchInNetWorkThread);
        }
        return ((Result) objLaunchInNetWorkThread).unbox-impl();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.disney.wdpro.eservices_ui.olci.data.datasource.remote.checkin.RoomCheckInRemoteDataSource
    @Nullable
    /* JADX INFO: renamed from: postCheckInData-BWLJW6A */
    public Object mo152postCheckInDataBWLJW6A(@Nullable GuestCheckInDetails guestCheckInDetails, @NotNull String str, boolean z, @NotNull Continuation<? super Result<Boolean>> continuation) {
        RoomCheckInRemoteDataSourceImpl$postCheckInData$1 roomCheckInRemoteDataSourceImpl$postCheckInData$1;
        if (continuation instanceof RoomCheckInRemoteDataSourceImpl$postCheckInData$1) {
            roomCheckInRemoteDataSourceImpl$postCheckInData$1 = (RoomCheckInRemoteDataSourceImpl$postCheckInData$1) continuation;
            int i = roomCheckInRemoteDataSourceImpl$postCheckInData$1.label;
            if ((i & BluetoothController.ERROR) != 0) {
                roomCheckInRemoteDataSourceImpl$postCheckInData$1.label = i - BluetoothController.ERROR;
            } else {
                roomCheckInRemoteDataSourceImpl$postCheckInData$1 = new RoomCheckInRemoteDataSourceImpl$postCheckInData$1(this, continuation);
            }
        } else {
            roomCheckInRemoteDataSourceImpl$postCheckInData$1 = new RoomCheckInRemoteDataSourceImpl$postCheckInData$1(this, continuation);
        }
        Object objLaunchInNetWorkThread = roomCheckInRemoteDataSourceImpl$postCheckInData$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = roomCheckInRemoteDataSourceImpl$postCheckInData$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objLaunchInNetWorkThread);
            Executor executor = this.executor;
            RoomCheckInRemoteDataSourceImpl$postCheckInData$2 roomCheckInRemoteDataSourceImpl$postCheckInData$2 = new RoomCheckInRemoteDataSourceImpl$postCheckInData$2(this, guestCheckInDetails, str, z, null);
            roomCheckInRemoteDataSourceImpl$postCheckInData$1.L$0 = SpillingKt.nullOutSpilledVariable(guestCheckInDetails);
            roomCheckInRemoteDataSourceImpl$postCheckInData$1.L$1 = SpillingKt.nullOutSpilledVariable(str);
            roomCheckInRemoteDataSourceImpl$postCheckInData$1.Z$0 = z;
            roomCheckInRemoteDataSourceImpl$postCheckInData$1.label = 1;
            objLaunchInNetWorkThread = executor.launchInNetWorkThread(roomCheckInRemoteDataSourceImpl$postCheckInData$2, roomCheckInRemoteDataSourceImpl$postCheckInData$1);
            if (objLaunchInNetWorkThread == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objLaunchInNetWorkThread);
        }
        return ((Result) objLaunchInNetWorkThread).unbox-impl();
    }
}
