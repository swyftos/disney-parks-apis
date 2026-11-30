package com.disney.wdpro.eservices_ui.olci.data.datasource.remote.payment;

import com.disney.wdpro.eservices_ui.commons.domain.ProfileUserInfoManager;
import com.disney.wdpro.eservices_ui.commons.utils.Executor;
import com.disney.wdpro.eservices_ui.key.domain.BluetoothController;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.PaymentSessionDetailsResponse;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.PaymentSessionRequest;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.PaymentSessionResponse;
import com.disney.wdpro.eservices_ui.olci.data.service.PaymentSessionApiClient;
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
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ \u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0096@¢\u0006\u0004\b\u000f\u0010\u0010J\u001e\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u000b2\u0006\u0010\u0013\u001a\u00020\u0014H\u0096@¢\u0006\u0004\b\u0015\u0010\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/data/datasource/remote/payment/PaymentSessionRemoteDataSourceImpl;", "Lcom/disney/wdpro/eservices_ui/olci/data/datasource/remote/payment/PaymentSessionRemoteDataSource;", "paymentSessionApiClient", "Lcom/disney/wdpro/eservices_ui/olci/data/service/PaymentSessionApiClient;", "profileUserInfoManager", "Lcom/disney/wdpro/eservices_ui/commons/domain/ProfileUserInfoManager;", "executor", "Lcom/disney/wdpro/eservices_ui/commons/utils/Executor;", "<init>", "(Lcom/disney/wdpro/eservices_ui/olci/data/service/PaymentSessionApiClient;Lcom/disney/wdpro/eservices_ui/commons/domain/ProfileUserInfoManager;Lcom/disney/wdpro/eservices_ui/commons/utils/Executor;)V", "establishPaymentSession", "Lkotlin/Result;", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/PaymentSessionResponse;", "request", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/PaymentSessionRequest;", "establishPaymentSession-gIAlu-s", "(Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/PaymentSessionRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "retrievePaymentSessionDetails", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/PaymentSessionDetailsResponse;", "sessionToken", "", "retrievePaymentSessionDetails-gIAlu-s", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PaymentSessionRemoteDataSourceImpl implements PaymentSessionRemoteDataSource {
    public static final int $stable = 8;

    @NotNull
    private final Executor executor;

    @NotNull
    private final PaymentSessionApiClient paymentSessionApiClient;

    @NotNull
    private final ProfileUserInfoManager profileUserInfoManager;

    @Inject
    public PaymentSessionRemoteDataSourceImpl(@NotNull PaymentSessionApiClient paymentSessionApiClient, @NotNull ProfileUserInfoManager profileUserInfoManager, @NotNull Executor executor) {
        Intrinsics.checkNotNullParameter(paymentSessionApiClient, "paymentSessionApiClient");
        Intrinsics.checkNotNullParameter(profileUserInfoManager, "profileUserInfoManager");
        Intrinsics.checkNotNullParameter(executor, "executor");
        this.paymentSessionApiClient = paymentSessionApiClient;
        this.profileUserInfoManager = profileUserInfoManager;
        this.executor = executor;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.disney.wdpro.eservices_ui.olci.data.datasource.remote.payment.PaymentSessionRemoteDataSource
    @Nullable
    /* JADX INFO: renamed from: establishPaymentSession-gIAlu-s */
    public Object mo157establishPaymentSessiongIAlus(@Nullable PaymentSessionRequest paymentSessionRequest, @NotNull Continuation<? super Result<? extends PaymentSessionResponse>> continuation) {
        PaymentSessionRemoteDataSourceImpl$establishPaymentSession$1 paymentSessionRemoteDataSourceImpl$establishPaymentSession$1;
        if (continuation instanceof PaymentSessionRemoteDataSourceImpl$establishPaymentSession$1) {
            paymentSessionRemoteDataSourceImpl$establishPaymentSession$1 = (PaymentSessionRemoteDataSourceImpl$establishPaymentSession$1) continuation;
            int i = paymentSessionRemoteDataSourceImpl$establishPaymentSession$1.label;
            if ((i & BluetoothController.ERROR) != 0) {
                paymentSessionRemoteDataSourceImpl$establishPaymentSession$1.label = i - BluetoothController.ERROR;
            } else {
                paymentSessionRemoteDataSourceImpl$establishPaymentSession$1 = new PaymentSessionRemoteDataSourceImpl$establishPaymentSession$1(this, continuation);
            }
        } else {
            paymentSessionRemoteDataSourceImpl$establishPaymentSession$1 = new PaymentSessionRemoteDataSourceImpl$establishPaymentSession$1(this, continuation);
        }
        Object objLaunchInNetWorkThread = paymentSessionRemoteDataSourceImpl$establishPaymentSession$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = paymentSessionRemoteDataSourceImpl$establishPaymentSession$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objLaunchInNetWorkThread);
            Executor executor = this.executor;
            PaymentSessionRemoteDataSourceImpl$establishPaymentSession$2 paymentSessionRemoteDataSourceImpl$establishPaymentSession$2 = new PaymentSessionRemoteDataSourceImpl$establishPaymentSession$2(this, paymentSessionRequest, null);
            paymentSessionRemoteDataSourceImpl$establishPaymentSession$1.L$0 = SpillingKt.nullOutSpilledVariable(paymentSessionRequest);
            paymentSessionRemoteDataSourceImpl$establishPaymentSession$1.label = 1;
            objLaunchInNetWorkThread = executor.launchInNetWorkThread(paymentSessionRemoteDataSourceImpl$establishPaymentSession$2, paymentSessionRemoteDataSourceImpl$establishPaymentSession$1);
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
    @Override // com.disney.wdpro.eservices_ui.olci.data.datasource.remote.payment.PaymentSessionRemoteDataSource
    @Nullable
    /* JADX INFO: renamed from: retrievePaymentSessionDetails-gIAlu-s */
    public Object mo158retrievePaymentSessionDetailsgIAlus(@NotNull String str, @NotNull Continuation<? super Result<? extends PaymentSessionDetailsResponse>> continuation) {
        PaymentSessionRemoteDataSourceImpl$retrievePaymentSessionDetails$1 paymentSessionRemoteDataSourceImpl$retrievePaymentSessionDetails$1;
        if (continuation instanceof PaymentSessionRemoteDataSourceImpl$retrievePaymentSessionDetails$1) {
            paymentSessionRemoteDataSourceImpl$retrievePaymentSessionDetails$1 = (PaymentSessionRemoteDataSourceImpl$retrievePaymentSessionDetails$1) continuation;
            int i = paymentSessionRemoteDataSourceImpl$retrievePaymentSessionDetails$1.label;
            if ((i & BluetoothController.ERROR) != 0) {
                paymentSessionRemoteDataSourceImpl$retrievePaymentSessionDetails$1.label = i - BluetoothController.ERROR;
            } else {
                paymentSessionRemoteDataSourceImpl$retrievePaymentSessionDetails$1 = new PaymentSessionRemoteDataSourceImpl$retrievePaymentSessionDetails$1(this, continuation);
            }
        } else {
            paymentSessionRemoteDataSourceImpl$retrievePaymentSessionDetails$1 = new PaymentSessionRemoteDataSourceImpl$retrievePaymentSessionDetails$1(this, continuation);
        }
        Object objLaunchInNetWorkThread = paymentSessionRemoteDataSourceImpl$retrievePaymentSessionDetails$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = paymentSessionRemoteDataSourceImpl$retrievePaymentSessionDetails$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objLaunchInNetWorkThread);
            Executor executor = this.executor;
            PaymentSessionRemoteDataSourceImpl$retrievePaymentSessionDetails$2 paymentSessionRemoteDataSourceImpl$retrievePaymentSessionDetails$2 = new PaymentSessionRemoteDataSourceImpl$retrievePaymentSessionDetails$2(this, str, null);
            paymentSessionRemoteDataSourceImpl$retrievePaymentSessionDetails$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
            paymentSessionRemoteDataSourceImpl$retrievePaymentSessionDetails$1.label = 1;
            objLaunchInNetWorkThread = executor.launchInNetWorkThread(paymentSessionRemoteDataSourceImpl$retrievePaymentSessionDetails$2, paymentSessionRemoteDataSourceImpl$retrievePaymentSessionDetails$1);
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
