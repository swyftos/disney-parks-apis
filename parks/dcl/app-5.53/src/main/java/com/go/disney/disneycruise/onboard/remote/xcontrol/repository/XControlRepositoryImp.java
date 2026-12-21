package com.go.disney.disneycruise.onboard.remote.xcontrol.repository;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.network.NetworkConnectionHelper;
import com.go.disney.disneycruise.onboard.remote.xcontrol.XControlRegisterApiClient;
import com.go.disney.disneycruise.onboard.remote.xcontrol.models.XControlRegisterDeviceRequest;
import com.go.disney.disneycruise.onboard.remote.xcontrol.models.XControlRegisterDeviceResponse;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Response;

/* JADX INFO: compiled from: XControlRepositoryImp.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\b\u001a\u00020\tH\u0096@¢\u0006\u0002\u0010\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/go/disney/disneycruise/onboard/remote/xcontrol/repository/XControlRepositoryImp;", "Lcom/go/disney/disneycruise/onboard/remote/xcontrol/repository/XControlRepository;", "apiService", "Lcom/go/disney/disneycruise/onboard/remote/xcontrol/XControlRegisterApiClient;", "networkConnectionHelper", "Lcom/go/disney/disneycruise/network/NetworkConnectionHelper;", "<init>", "(Lcom/go/disney/disneycruise/onboard/remote/xcontrol/XControlRegisterApiClient;Lcom/go/disney/disneycruise/network/NetworkConnectionHelper;)V", "registerDevice", "Lcom/go/disney/disneycruise/onboard/remote/xcontrol/models/XControlRegisterDeviceResponse;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "dcl-onboard-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class XControlRepositoryImp implements XControlRepository {
    private final XControlRegisterApiClient apiService;
    private final NetworkConnectionHelper networkConnectionHelper;

    /* JADX INFO: renamed from: com.go.disney.disneycruise.onboard.remote.xcontrol.repository.XControlRepositoryImp$registerDevice$1, reason: invalid class name */
    /* JADX INFO: compiled from: XControlRepositoryImp.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.onboard.remote.xcontrol.repository.XControlRepositoryImp", f = "XControlRepositoryImp.kt", i = {}, l = {18}, m = "registerDevice", n = {}, s = {})
    static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return XControlRepositoryImp.this.registerDevice(this);
        }
    }

    public XControlRepositoryImp(XControlRegisterApiClient xControlRegisterApiClient, NetworkConnectionHelper networkConnectionHelper) {
        Intrinsics.checkNotNullParameter(xControlRegisterApiClient, "apiService");
        Intrinsics.checkNotNullParameter(networkConnectionHelper, "networkConnectionHelper");
        this.apiService = xControlRegisterApiClient;
        this.networkConnectionHelper = networkConnectionHelper;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.go.disney.disneycruise.onboard.remote.xcontrol.repository.XControlRepository
    public Object registerDevice(Continuation<? super XControlRegisterDeviceResponse> continuation) {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object objRegisterDevice = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        boolean z = true;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objRegisterDevice);
                XControlRegisterDeviceRequest xControlRegisterDeviceRequest = new XControlRegisterDeviceRequest(this.networkConnectionHelper.getLocalIpAddress());
                XControlRegisterApiClient xControlRegisterApiClient = this.apiService;
                anonymousClass1.label = 1;
                objRegisterDevice = xControlRegisterApiClient.registerDevice(xControlRegisterDeviceRequest, anonymousClass1);
                if (objRegisterDevice == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objRegisterDevice);
            }
            Response response = (Response) objRegisterDevice;
            if (response.isSuccessful()) {
                XControlRegisterDeviceResponse xControlRegisterDeviceResponse = (XControlRegisterDeviceResponse) response.body();
                if (xControlRegisterDeviceResponse == null || !xControlRegisterDeviceResponse.getSuccess()) {
                    z = false;
                }
                return new XControlRegisterDeviceResponse(z, response.code());
            }
            return new XControlRegisterDeviceResponse(false, response.code());
        } catch (Exception e) {
            e.printStackTrace();
            return new XControlRegisterDeviceResponse(false, 0, 2, null);
        }
    }
}
