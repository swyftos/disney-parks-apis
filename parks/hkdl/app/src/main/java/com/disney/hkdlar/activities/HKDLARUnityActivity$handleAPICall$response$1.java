package com.disney.hkdlar.activities;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.hkdlar.unity.interfaces.HKDLARHttpAPI;
import com.disney.hkdlcore.models.responses.BaseServiceResponse;
import com.disney.hkdlprofile.utils.HKDLProfileUtils;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Response;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\u0010\u0000\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lretrofit2/Response;", "Lcom/disney/hkdlcore/models/responses/BaseServiceResponse;", C4Constants.LogDomain.DEFAULT}, k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@DebugMetadata(c = "com.disney.hkdlar.activities.HKDLARUnityActivity$handleAPICall$response$1", f = "HKDLARUnityActivity.kt", i = {0, 0}, l = {479}, m = "invokeSuspend", n = {"a2sToken", "tokenWithBearer"}, s = {"L$0", "L$1"}, v = 1)
final class HKDLARUnityActivity$handleAPICall$response$1 extends SuspendLambda implements Function1<Continuation<? super Response<BaseServiceResponse<Object>>>, Object> {
    final /* synthetic */ String $url;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ HKDLARUnityActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    HKDLARUnityActivity$handleAPICall$response$1(HKDLARUnityActivity hKDLARUnityActivity, String str, Continuation<? super HKDLARUnityActivity$handleAPICall$response$1> continuation) {
        super(1, continuation);
        this.this$0 = hKDLARUnityActivity;
        this.$url = str;
    }

    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new HKDLARUnityActivity$handleAPICall$response$1(this.this$0, this.$url, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        String profileAccessToken = HKDLProfileUtils.getProfileAccessToken(this.this$0);
        String str = "Bearer " + profileAccessToken;
        HKDLARHttpAPI hkdlarHttpAPI = this.this$0.getHkdlarHttpAPI();
        String str2 = this.$url;
        Intrinsics.checkNotNull(str2);
        this.L$0 = SpillingKt.nullOutSpilledVariable(profileAccessToken);
        this.L$1 = SpillingKt.nullOutSpilledVariable(str);
        this.label = 1;
        Object request = hkdlarHttpAPI.getRequest(str, str2, this);
        return request == coroutine_suspended ? coroutine_suspended : request;
    }

    public final Object invoke(Continuation<? super Response<BaseServiceResponse<Object>>> continuation) {
        return create(continuation).invokeSuspend(Unit.INSTANCE);
    }
}
