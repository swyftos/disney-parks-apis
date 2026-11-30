package com.disney.wdpro.eservices_ui.olci.data.datasource.remote.content;

import com.disney.wdpro.eservices_ui.commons.utils.Executor;
import com.disney.wdpro.eservices_ui.key.domain.BluetoothController;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.CheckInStaticContent;
import com.disney.wdpro.eservices_ui.olci.data.service.CheckInStaticContentApiClient;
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
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0007\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J \u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0096@¢\u0006\u0004\b\r\u0010\u000eR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/data/datasource/remote/content/StaticContentRemoteDataSourceImpl;", "Lcom/disney/wdpro/eservices_ui/olci/data/datasource/remote/content/StaticContentRemoteDataSource;", "checkInStaticContentApiClient", "Lcom/disney/wdpro/eservices_ui/olci/data/service/CheckInStaticContentApiClient;", "executor", "Lcom/disney/wdpro/eservices_ui/commons/utils/Executor;", "<init>", "(Lcom/disney/wdpro/eservices_ui/olci/data/service/CheckInStaticContentApiClient;Lcom/disney/wdpro/eservices_ui/commons/utils/Executor;)V", "fetchCheckInStaticContent", "Lkotlin/Result;", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/CheckInStaticContent;", "facilityId", "", "fetchCheckInStaticContent-gIAlu-s", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class StaticContentRemoteDataSourceImpl implements StaticContentRemoteDataSource {
    private static final int OK_STATUS = 200;

    @NotNull
    private final CheckInStaticContentApiClient checkInStaticContentApiClient;

    @NotNull
    private final Executor executor;
    public static final int $stable = 8;

    @Inject
    public StaticContentRemoteDataSourceImpl(@NotNull CheckInStaticContentApiClient checkInStaticContentApiClient, @NotNull Executor executor) {
        Intrinsics.checkNotNullParameter(checkInStaticContentApiClient, "checkInStaticContentApiClient");
        Intrinsics.checkNotNullParameter(executor, "executor");
        this.checkInStaticContentApiClient = checkInStaticContentApiClient;
        this.executor = executor;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.disney.wdpro.eservices_ui.olci.data.datasource.remote.content.StaticContentRemoteDataSource
    @Nullable
    /* JADX INFO: renamed from: fetchCheckInStaticContent-gIAlu-s */
    public Object mo154fetchCheckInStaticContentgIAlus(@Nullable String str, @NotNull Continuation<? super Result<? extends CheckInStaticContent>> continuation) {
        StaticContentRemoteDataSourceImpl$fetchCheckInStaticContent$1 staticContentRemoteDataSourceImpl$fetchCheckInStaticContent$1;
        if (continuation instanceof StaticContentRemoteDataSourceImpl$fetchCheckInStaticContent$1) {
            staticContentRemoteDataSourceImpl$fetchCheckInStaticContent$1 = (StaticContentRemoteDataSourceImpl$fetchCheckInStaticContent$1) continuation;
            int i = staticContentRemoteDataSourceImpl$fetchCheckInStaticContent$1.label;
            if ((i & BluetoothController.ERROR) != 0) {
                staticContentRemoteDataSourceImpl$fetchCheckInStaticContent$1.label = i - BluetoothController.ERROR;
            } else {
                staticContentRemoteDataSourceImpl$fetchCheckInStaticContent$1 = new StaticContentRemoteDataSourceImpl$fetchCheckInStaticContent$1(this, continuation);
            }
        } else {
            staticContentRemoteDataSourceImpl$fetchCheckInStaticContent$1 = new StaticContentRemoteDataSourceImpl$fetchCheckInStaticContent$1(this, continuation);
        }
        Object objLaunchInNetWorkThread = staticContentRemoteDataSourceImpl$fetchCheckInStaticContent$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = staticContentRemoteDataSourceImpl$fetchCheckInStaticContent$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objLaunchInNetWorkThread);
            Executor executor = this.executor;
            StaticContentRemoteDataSourceImpl$fetchCheckInStaticContent$2 staticContentRemoteDataSourceImpl$fetchCheckInStaticContent$2 = new StaticContentRemoteDataSourceImpl$fetchCheckInStaticContent$2(str, this, null);
            staticContentRemoteDataSourceImpl$fetchCheckInStaticContent$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
            staticContentRemoteDataSourceImpl$fetchCheckInStaticContent$1.label = 1;
            objLaunchInNetWorkThread = executor.launchInNetWorkThread(staticContentRemoteDataSourceImpl$fetchCheckInStaticContent$2, staticContentRemoteDataSourceImpl$fetchCheckInStaticContent$1);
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
