package com.disney.wdpro.eservices_ui.olci.data.datasource.remote.profile;

import com.disney.wdpro.eservices_ui.commons.utils.Executor;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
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

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0096@¢\u0006\u0004\b\r\u0010\u000eR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/data/datasource/remote/profile/ProfileRemoteDataSourceImpl;", "Lcom/disney/wdpro/eservices_ui/olci/data/datasource/remote/profile/ProfileRemoteDataSource;", "userApiClient", "Lcom/disney/wdpro/service/business/UserApiClient;", "authenticatorManager", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "executor", "Lcom/disney/wdpro/eservices_ui/commons/utils/Executor;", "<init>", "(Lcom/disney/wdpro/service/business/UserApiClient;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lcom/disney/wdpro/eservices_ui/commons/utils/Executor;)V", "fetchProfile", "Lkotlin/Result;", "Lcom/disney/wdpro/service/model/Profile;", "fetchProfile-IoAF18A", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ProfileRemoteDataSourceImpl implements ProfileRemoteDataSource {
    public static final int $stable = 8;

    @NotNull
    private final AuthenticationManager authenticatorManager;

    @NotNull
    private final Executor executor;

    @NotNull
    private final UserApiClient userApiClient;

    @Inject
    public ProfileRemoteDataSourceImpl(@NotNull UserApiClient userApiClient, @NotNull AuthenticationManager authenticationManager, @NotNull Executor executor) {
        Intrinsics.checkNotNullParameter(userApiClient, "userApiClient");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticatorManager");
        Intrinsics.checkNotNullParameter(executor, "executor");
        this.userApiClient = userApiClient;
        this.authenticatorManager = authenticationManager;
        this.executor = executor;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.disney.wdpro.eservices_ui.olci.data.datasource.remote.profile.ProfileRemoteDataSource
    @Nullable
    /* JADX INFO: renamed from: fetchProfile-IoAF18A */
    public Object mo62fetchProfileIoAF18A(@NotNull Continuation<? super Result<Profile>> continuation) {
        ProfileRemoteDataSourceImpl$fetchProfile$1 profileRemoteDataSourceImpl$fetchProfile$1;
        if (continuation instanceof ProfileRemoteDataSourceImpl$fetchProfile$1) {
            profileRemoteDataSourceImpl$fetchProfile$1 = (ProfileRemoteDataSourceImpl$fetchProfile$1) continuation;
            int i = profileRemoteDataSourceImpl$fetchProfile$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                profileRemoteDataSourceImpl$fetchProfile$1.label = i - Integer.MIN_VALUE;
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
