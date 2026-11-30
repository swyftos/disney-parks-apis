package com.disney.hkdlcore.data.datasource;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.hkdlcore.data.datasource.entity.CustomError;
import com.disney.hkdlcore.data.datasource.entity.GenericError;
import com.disney.hkdlcore.data.datasource.entity.HTTPMethod;
import com.disney.hkdlcore.data.datasource.entity.HttpResult;
import com.disney.hkdlcore.data.datasource.entity.NetworkDomain;
import com.disney.hkdlcore.data.model.PaymentMethod;
import com.disney.hkdlcore.data.model.PaymentProfileResponse;
import com.disney.hkdlcore.di.managers.NetworkManager;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.lang.reflect.Type;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\tH\u0086@¢\u0006\u0002\u0010\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/disney/hkdlcore/data/datasource/RemotePaymentProfileDataSource;", C4Constants.LogDomain.DEFAULT, "networkManager", "Lcom/disney/hkdlcore/di/managers/NetworkManager;", "<init>", "(Lcom/disney/hkdlcore/di/managers/NetworkManager;)V", "getPaymentProfileByPaymentProfileId", "Lcom/disney/hkdlcore/data/model/PaymentProfileResponse;", "paymentProfileId", C4Constants.LogDomain.DEFAULT, "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "hkdl-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@Instrumented
public final class RemotePaymentProfileDataSource {
    public static final int $stable = 8;
    private final NetworkManager networkManager;

    /* JADX INFO: renamed from: com.disney.hkdlcore.data.datasource.RemotePaymentProfileDataSource$getPaymentProfileByPaymentProfileId$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.hkdlcore.data.datasource.RemotePaymentProfileDataSource", f = "RemotePaymentProfileDataSource.kt", i = {0}, l = {22}, m = "getPaymentProfileByPaymentProfileId", n = {"paymentProfileId"}, s = {"L$0"}, v = 1)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RemotePaymentProfileDataSource.this.getPaymentProfileByPaymentProfileId(null, this);
        }
    }

    @Inject
    public RemotePaymentProfileDataSource(NetworkManager networkManager) {
        Intrinsics.checkNotNullParameter(networkManager, "networkManager");
        this.networkManager = networkManager;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    public final Object getPaymentProfileByPaymentProfileId(String str, Continuation<? super PaymentProfileResponse> continuation) throws NoWhenBranchMatchedException, CustomError {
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
        AnonymousClass1 anonymousClass2 = anonymousClass1;
        Object objRequestFile$default = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass2.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objRequestFile$default);
            HTTPMethod hTTPMethod = HTTPMethod.GET;
            anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(str);
            anonymousClass2.label = 1;
            objRequestFile$default = NetworkManager.requestFile$default(this.networkManager, NetworkDomain.WEBC_STORE, null, "/payment/profile/" + str + ".json", hTTPMethod, null, String.class, false, null, false, anonymousClass2, 210, null);
            if (objRequestFile$default == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objRequestFile$default);
        }
        HttpResult httpResult = (HttpResult) objRequestFile$default;
        if (!(httpResult instanceof HttpResult.Success)) {
            if (!(httpResult instanceof HttpResult.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            CustomError exception = ((HttpResult.Failure) httpResult).getException();
            if (exception != null) {
                throw exception;
            }
            throw new GenericError(null, null, null, null, 15, null);
        }
        try {
            Result.Companion companion = Result.Companion;
            String str2 = (String) ((HttpResult.Success) httpResult).getData();
            Type type = new TypeToken<List<? extends PaymentMethod>>() { // from class: com.disney.hkdlcore.data.datasource.RemotePaymentProfileDataSource$getPaymentProfileByPaymentProfileId$2$type$1
            }.getType();
            Gson gsonCreate = new GsonBuilder().create();
            Object objFromJson = gsonCreate == null ? gsonCreate.fromJson(str2, type) : GsonInstrumentation.fromJson(gsonCreate, str2, type);
            Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
            return new PaymentProfileResponse((List) objFromJson);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            if (Result.exceptionOrNull-impl(Result.constructor-impl(ResultKt.createFailure(th))) == null) {
                return null;
            }
            throw new GenericError(null, null, null, null, 15, null);
        }
    }
}
