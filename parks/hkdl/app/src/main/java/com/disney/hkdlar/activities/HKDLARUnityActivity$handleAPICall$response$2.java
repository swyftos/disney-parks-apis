package com.disney.hkdlar.activities;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.hkdlar.unity.interfaces.HKDLARHttpAPI;
import com.disney.hkdlcore.models.responses.BaseServiceResponse;
import com.disney.hkdlprofile.utils.HKDLProfileUtils;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.reflect.TypeToken;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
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
@DebugMetadata(c = "com.disney.hkdlar.activities.HKDLARUnityActivity$handleAPICall$response$2", f = "HKDLARUnityActivity.kt", i = {0, 0, 1, 1, 1, 1}, l = {513, 523}, m = "invokeSuspend", n = {"a2sToken", "tokenWithBearer", "a2sToken", "tokenWithBearer", "genericType", "collectiblePostData"}, s = {"L$0", "L$1", "L$0", "L$1", "L$2", "L$3"}, v = 1)
@Instrumented
final class HKDLARUnityActivity$handleAPICall$response$2 extends SuspendLambda implements Function1<Continuation<? super Response<BaseServiceResponse<Object>>>, Object> {
    final /* synthetic */ JsonElement $params;
    final /* synthetic */ String $url;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    final /* synthetic */ HKDLARUnityActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    HKDLARUnityActivity$handleAPICall$response$2(HKDLARUnityActivity hKDLARUnityActivity, JsonElement jsonElement, String str, Continuation<? super HKDLARUnityActivity$handleAPICall$response$2> continuation) {
        super(1, continuation);
        this.this$0 = hKDLARUnityActivity;
        this.$params = jsonElement;
        this.$url = str;
    }

    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new HKDLARUnityActivity$handleAPICall$response$2(this.this$0, this.$params, this.$url, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0099, code lost:
    
        if (r9 == r0) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x011a, code lost:
    
        if (r9 == r0) goto L27;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
                return (Response) obj;
            }
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return (Response) obj;
        }
        ResultKt.throwOnFailure(obj);
        String profileAccessToken = HKDLProfileUtils.getProfileAccessToken(this.this$0);
        String str = "Bearer " + profileAccessToken;
        if (this.$params.isJsonArray()) {
            HKDLARHttpAPI hkdlarHttpAPI = this.this$0.getHkdlarHttpAPI();
            String str2 = this.$url;
            Intrinsics.checkNotNull(str2);
            Gson gson = this.this$0.gson;
            JsonElement jsonElement = this.$params;
            Class<?> cls = new ArrayList().getClass();
            Object objFromJson = gson == null ? gson.fromJson(jsonElement, cls) : GsonInstrumentation.fromJson(gson, jsonElement, cls);
            Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
            this.L$0 = SpillingKt.nullOutSpilledVariable(profileAccessToken);
            this.L$1 = SpillingKt.nullOutSpilledVariable(str);
            this.label = 1;
            obj = hkdlarHttpAPI.postArrayRequest(str, str2, (List) objFromJson, this);
        } else {
            LogInstrumentation.d(HKDLARUnityActivity.TAG, "handleAPICall:-Params: " + this.$params);
            Type type = new TypeToken<Map<String, ? extends Object>>() { // from class: com.disney.hkdlar.activities.HKDLARUnityActivity$handleAPICall$response$2$genericType$1
            }.getType();
            Gson gson2 = this.this$0.gson;
            String asString = this.$params.getAsString();
            Map map = (Map) (gson2 == null ? gson2.fromJson(asString, type) : GsonInstrumentation.fromJson(gson2, asString, type));
            LogInstrumentation.d(HKDLARUnityActivity.TAG, "handleAPICall:-finalData: " + map);
            HKDLARHttpAPI hkdlarHttpAPI2 = this.this$0.getHkdlarHttpAPI();
            String str3 = this.$url;
            Intrinsics.checkNotNull(str3);
            Intrinsics.checkNotNull(map);
            this.L$0 = SpillingKt.nullOutSpilledVariable(profileAccessToken);
            this.L$1 = SpillingKt.nullOutSpilledVariable(str);
            this.L$2 = SpillingKt.nullOutSpilledVariable(type);
            this.L$3 = SpillingKt.nullOutSpilledVariable(map);
            this.label = 2;
            obj = hkdlarHttpAPI2.postGenericRequest(str, str3, map, this);
        }
        return coroutine_suspended;
    }

    public final Object invoke(Continuation<? super Response<BaseServiceResponse<Object>>> continuation) {
        return create(continuation).invokeSuspend(Unit.INSTANCE);
    }
}
