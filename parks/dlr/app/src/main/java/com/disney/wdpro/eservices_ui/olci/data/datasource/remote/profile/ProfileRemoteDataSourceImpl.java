package com.disney.wdpro.eservices_ui.olci.data.datasource.remote.profile;

import com.disney.wdpro.eservices_ui.commons.utils.Executor;
import com.disney.wdpro.eservices_ui.key.domain.BluetoothController;
import com.disney.wdpro.httpclient.authentication.f;
import com.disney.wdpro.service.business.UserApiClient;
import com.disney.wdpro.service.model.Profile;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0096@¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0010R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/data/datasource/remote/profile/ProfileRemoteDataSourceImpl;", "Lcom/disney/wdpro/eservices_ui/olci/data/datasource/remote/profile/ProfileRemoteDataSource;", "Lcom/disney/wdpro/service/business/UserApiClient;", "userApiClient", "Lcom/disney/wdpro/httpclient/authentication/f;", "authenticatorManager", "Lcom/disney/wdpro/eservices_ui/commons/utils/Executor;", "executor", "<init>", "(Lcom/disney/wdpro/service/business/UserApiClient;Lcom/disney/wdpro/httpclient/authentication/f;Lcom/disney/wdpro/eservices_ui/commons/utils/Executor;)V", "Lkotlin/Result;", "Lcom/disney/wdpro/service/model/Profile;", "fetchProfile-IoAF18A", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchProfile", "Lcom/disney/wdpro/service/business/UserApiClient;", "Lcom/disney/wdpro/httpclient/authentication/f;", "Lcom/disney/wdpro/eservices_ui/commons/utils/Executor;", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ProfileRemoteDataSourceImpl implements ProfileRemoteDataSource {
    public static final int $stable = 8;

    @NotNull
    private final f authenticatorManager;

    @NotNull
    private final Executor executor;

    @NotNull
    private final UserApiClient userApiClient;

    @Inject
    public ProfileRemoteDataSourceImpl(@NotNull UserApiClient userApiClient, @NotNull f fVar, @NotNull Executor executor) {
        Intrinsics.checkNotNullParameter(userApiClient, "userApiClient");
        Intrinsics.checkNotNullParameter(fVar, "authenticatorManager");
        Intrinsics.checkNotNullParameter(executor, "executor");
        this.userApiClient = userApiClient;
        this.authenticatorManager = fVar;
        this.executor = executor;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.disney.wdpro.eservices_ui.olci.data.datasource.remote.profile.ProfileRemoteDataSource
    @Nullable
    /* JADX INFO: renamed from: fetchProfile-IoAF18A */
    public Object mo160fetchProfileIoAF18A(@NotNull Continuation<? super Result<Profile>> continuation) {
        ProfileRemoteDataSourceImpl$fetchProfile$1 profileRemoteDataSourceImpl$fetchProfile$1;
        if (continuation instanceof ProfileRemoteDataSourceImpl$fetchProfile$1) {
            profileRemoteDataSourceImpl$fetchProfile$1 = (ProfileRemoteDataSourceImpl$fetchProfile$1) continuation;
            int i = profileRemoteDataSourceImpl$fetchProfile$1.label;
            if ((i & BluetoothController.ERROR) != 0) {
                profileRemoteDataSourceImpl$fetchProfile$1.label = i - BluetoothController.ERROR;
            } else {
                profileRemoteDataSourceImpl$fetchProfile$1 = new ProfileRemoteDataSourceImpl$fetchProfile$1(this, continuation);
            }
        } else {
            profileRemoteDataSourceImpl$fetchProfile$1 = new ProfileRemoteDataSourceImpl$fetchProfile$1(this, continuation);
        }
        Object objLaunchInNetWorkThread = profileRemoteDataSourceImpl$fetchProfile$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = profileRemoteDataSourceImpl$fetchProfile$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objLaunchInNetWorkThread);
            Executor executor = this.executor;
            ProfileRemoteDataSourceImpl$fetchProfile$2 profileRemoteDataSourceImpl$fetchProfile$2 = new ProfileRemoteDataSourceImpl$fetchProfile$2(this, null);
            profileRemoteDataSourceImpl$fetchProfile$1.label = 1;
            objLaunchInNetWorkThread = executor.launchInNetWorkThread(profileRemoteDataSourceImpl$fetchProfile$2, profileRemoteDataSourceImpl$fetchProfile$1);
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
