package com.go.disney.disneycruise.onboard.data.acceptance;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.onboard.data.assemblyservice.AssemblyServiceApiClient;
import com.go.disney.disneycruise.onboard.model.AcceptanceResponse;
import com.go.disney.disneycruise.onboard.remote.DclApiCallback;
import com.go.disney.disneycruise.vo.Resource;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.ResponseBody;
import retrofit2.Response;

/* JADX INFO: compiled from: AcceptanceServiceManager.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\b0\u00072\u0006\u0010\t\u001a\u00020\nJ\u001c\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00010\b2\u0006\u0010\f\u001a\u00020\nH\u0086@¢\u0006\u0002\u0010\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/go/disney/disneycruise/onboard/data/acceptance/AcceptanceServiceManager;", "", "assemblyServiceApiClient", "Lcom/go/disney/disneycruise/onboard/data/assemblyservice/AssemblyServiceApiClient;", "<init>", "(Lcom/go/disney/disneycruise/onboard/data/assemblyservice/AssemblyServiceApiClient;)V", "getUserAcceptance", "Landroidx/lifecycle/LiveData;", "Lcom/go/disney/disneycruise/vo/Resource;", "acceptanceName", "", "setUserAcceptance", "acceptanceState", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "dcl-onboard-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class AcceptanceServiceManager {
    public static final String ACCEPTANCE_NAME_FOR_CHILD_PRIVACY = "CHILD_PERMISSIONS_PRIVACY_STATEMENT_NAVIGATOR";
    private final AssemblyServiceApiClient assemblyServiceApiClient;

    /* JADX INFO: renamed from: com.go.disney.disneycruise.onboard.data.acceptance.AcceptanceServiceManager$setUserAcceptance$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AcceptanceServiceManager.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.onboard.data.acceptance.AcceptanceServiceManager", f = "AcceptanceServiceManager.kt", i = {}, l = {DelegateType.MAGIC_BAND_PURCHASED}, m = "setUserAcceptance", n = {}, s = {})
    static final class C05951 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C05951(Continuation<? super C05951> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AcceptanceServiceManager.this.setUserAcceptance(null, this);
        }
    }

    @Inject
    public AcceptanceServiceManager(AssemblyServiceApiClient assemblyServiceApiClient) {
        Intrinsics.checkNotNullParameter(assemblyServiceApiClient, "assemblyServiceApiClient");
        this.assemblyServiceApiClient = assemblyServiceApiClient;
    }

    public final LiveData<Resource<Object>> getUserAcceptance(String acceptanceName) {
        Intrinsics.checkNotNullParameter(acceptanceName, "acceptanceName");
        final MutableLiveData mutableLiveData = new MutableLiveData();
        mutableLiveData.setValue(Resource.loading(null));
        this.assemblyServiceApiClient.getAcceptance(acceptanceName, new DclApiCallback<List<? extends AcceptanceResponse>>() { // from class: com.go.disney.disneycruise.onboard.data.acceptance.AcceptanceServiceManager.getUserAcceptance.1
            @Override // com.go.disney.disneycruise.onboard.remote.DclApiCallback
            public /* bridge */ /* synthetic */ void onResponseSuccess(List<? extends AcceptanceResponse> list, boolean z) {
                onResponseSuccess2((List<AcceptanceResponse>) list, z);
            }

            /* JADX INFO: renamed from: onResponseSuccess, reason: avoid collision after fix types in other method */
            public void onResponseSuccess2(List<AcceptanceResponse> acceptanceResponseList, boolean fromCache) {
                mutableLiveData.setValue(Resource.success(acceptanceResponseList));
            }

            @Override // com.go.disney.disneycruise.onboard.remote.DclApiCallback
            public void onResponseError(int errorCode, ResponseBody responseBody) {
                Intrinsics.checkNotNullParameter(responseBody, "responseBody");
                mutableLiveData.setValue(Resource.error(null, Integer.valueOf(errorCode)));
            }

            @Override // com.go.disney.disneycruise.onboard.remote.DclApiCallback
            public void onFailure(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                mutableLiveData.setValue(Resource.error(null, null));
            }
        });
        return mutableLiveData;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object setUserAcceptance(String str, Continuation<? super Resource<Object>> continuation) {
        C05951 c05951;
        Resource resourceError;
        if (continuation instanceof C05951) {
            c05951 = (C05951) continuation;
            int i = c05951.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c05951.label = i - Integer.MIN_VALUE;
            } else {
                c05951 = new C05951(continuation);
            }
        } else {
            c05951 = new C05951(continuation);
        }
        Object acceptance = c05951.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c05951.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(acceptance);
            AssemblyServiceApiClient assemblyServiceApiClient = this.assemblyServiceApiClient;
            c05951.label = 1;
            acceptance = assemblyServiceApiClient.setAcceptance(ACCEPTANCE_NAME_FOR_CHILD_PRIVACY, str, c05951);
            if (acceptance == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(acceptance);
        }
        Response response = (Response) acceptance;
        try {
            if (response.isSuccessful()) {
                resourceError = Resource.success(response.body());
            } else {
                resourceError = Resource.error(null, Boxing.boxInt(response.code()));
            }
            Intrinsics.checkNotNull(resourceError);
            return resourceError;
        } catch (Exception unused) {
            Resource resourceError2 = Resource.error(null, null);
            Intrinsics.checkNotNull(resourceError2);
            return resourceError2;
        }
    }
}
