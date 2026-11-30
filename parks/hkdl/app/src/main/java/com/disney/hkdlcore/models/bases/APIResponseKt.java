package com.disney.hkdlcore.models.bases;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.hkdlcore.constants.NetworkConstant;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import kotlinx.coroutines.w0;
import okhttp3.ResponseBody;
import okio.BufferedSource;
import retrofit2.Response;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000>\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u001a`\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\n0\t\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00030\u00022\"\u0010\b\u001a\u001e\b\u0001\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0002H\u0086@¢\u0006\u0004\b\u000b\u0010\f\u001a@\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\n\"\u0004\b\u0000\u0010\u00002\"\u0010\b\u001a\u001e\b\u0001\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0002H\u0086@¢\u0006\u0004\b\r\u0010\u000e\u001a@\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\n\"\u0004\b\u0000\u0010\u00002\"\u0010\b\u001a\u001e\b\u0001\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0002H\u0086@¢\u0006\u0004\b\u000f\u0010\u000e\u001a@\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010\"\u0004\b\u0000\u0010\u00002\"\u0010\b\u001a\u001e\b\u0001\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0002H\u0086@¢\u0006\u0004\b\u0011\u0010\u000e\u001a\u001f\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"T", "Lkotlinx/coroutines/p0;", "Lkotlin/Function1;", C4Constants.LogDomain.DEFAULT, "onSuccess", "Lkotlin/coroutines/Continuation;", "Lretrofit2/Response;", C4Constants.LogDomain.DEFAULT, "block", "Lkotlinx/coroutines/w0;", "Lcom/disney/hkdlcore/models/bases/APIResponse;", "asyncSafeAPICall", "(Lkotlinx/coroutines/p0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "safeAPICall", "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "callApi", "Lcom/disney/hkdlcore/models/bases/S3APIResponse;", "callApiForS3", C4Constants.LogDomain.DEFAULT, "errorMessage", C4Constants.LogDomain.DEFAULT, "httpCode", "getParsedErrorWithHttpCode", "(Ljava/lang/String;I)Ljava/lang/String;", "hkdl-core-lib_release"}, k = 2, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@Instrumented
@SourceDebugExtension({"SMAP\nAPIResponse.kt\nKotlin\n*S Kotlin\n*F\n+ 1 APIResponse.kt\ncom/disney/hkdlcore/models/bases/APIResponseKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,112:1\n1#2:113\n*E\n"})
public final class APIResponseKt {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.disney.hkdlcore.models.bases.APIResponseKt$asyncSafeAPICall$3, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "Lkotlinx/coroutines/p0;", "Lcom/disney/hkdlcore/models/bases/APIResponse;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/hkdlcore/models/bases/APIResponse;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.hkdlcore.models.bases.APIResponseKt$asyncSafeAPICall$3", f = "APIResponse.kt", i = {}, l = {38}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass3<T> extends SuspendLambda implements Function2<p0, Continuation<? super APIResponse<? extends T>>, Object> {
        final /* synthetic */ Function1<Continuation<? super Response<T>>, Object> $block;
        final /* synthetic */ Function1<T, Unit> $onSuccess;
        int label;

        /* JADX INFO: renamed from: com.disney.hkdlcore.models.bases.APIResponseKt$asyncSafeAPICall$3$1, reason: invalid class name */
        @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002H\n"}, d2 = {"<anonymous>", "Lretrofit2/Response;", "T"}, k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
        @DebugMetadata(c = "com.disney.hkdlcore.models.bases.APIResponseKt$asyncSafeAPICall$3$1", f = "APIResponse.kt", i = {}, l = {38}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class AnonymousClass1 extends SuspendLambda implements Function1<Continuation<? super Response<T>>, Object> {
            final /* synthetic */ Function1<Continuation<? super Response<T>>, Object> $block;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(Function1<? super Continuation<? super Response<T>>, ? extends Object> function1, Continuation<? super AnonymousClass1> continuation) {
                super(1, continuation);
                this.$block = function1;
            }

            public final Continuation<Unit> create(Continuation<?> continuation) {
                return new AnonymousClass1(this.$block, continuation);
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
                Function1<Continuation<? super Response<T>>, Object> function1 = this.$block;
                this.label = 1;
                Object objInvoke = function1.invoke(this);
                return objInvoke == coroutine_suspended ? coroutine_suspended : objInvoke;
            }

            public final Object invoke(Continuation<? super Response<T>> continuation) {
                return create(continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass3(Function1<? super Continuation<? super Response<T>>, ? extends Object> function1, Function1<? super T, Unit> function2, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$block = function1;
            this.$onSuccess = function2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(this.$block, this.$onSuccess, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$block, null);
                this.label = 1;
                obj = APIResponseKt.safeAPICall(anonymousClass1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            Function1<T, Unit> function1 = this.$onSuccess;
            APIResponse aPIResponse = (APIResponse) obj;
            if (aPIResponse instanceof APIResponse.Success) {
                function1.invoke(((APIResponse.Success) aPIResponse).getData());
            }
            return obj;
        }

        public final Object invoke(p0 p0Var, Continuation<? super APIResponse<? extends T>> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.hkdlcore.models.bases.APIResponseKt$callApi$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.hkdlcore.models.bases.APIResponseKt", f = "APIResponse.kt", i = {0}, l = {57}, m = "callApi", n = {"block"}, s = {"L$0"}, v = 1)
    static final class AnonymousClass1<T> extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return APIResponseKt.callApi(null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.hkdlcore.models.bases.APIResponseKt$callApiForS3$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.hkdlcore.models.bases.APIResponseKt", f = "APIResponse.kt", i = {0}, l = {80}, m = "callApiForS3", n = {"block"}, s = {"L$0"}, v = 1)
    static final class C03311<T> extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C03311(Continuation<? super C03311> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return APIResponseKt.callApiForS3(null, this);
        }
    }

    public static final <T> Object asyncSafeAPICall(p0 p0Var, Function1<? super T, Unit> function1, Function1<? super Continuation<? super Response<T>>, ? extends Object> function2, Continuation<? super w0<? extends APIResponse<? extends T>>> continuation) {
        return i.b(p0Var, (CoroutineContext) null, (r0) null, new AnonymousClass3(function2, function1, null), 3, (Object) null);
    }

    public static /* synthetic */ Object asyncSafeAPICall$default(p0 p0Var, Function1 function1, Function1 function2, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            function1 = new Function1() { // from class: com.disney.hkdlcore.models.bases.a
                public final Object invoke(Object obj2) {
                    return APIResponseKt.asyncSafeAPICall$lambda$0(obj2);
                }
            };
        }
        return asyncSafeAPICall(p0Var, function1, function2, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit asyncSafeAPICall$lambda$0(Object obj) {
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final <T> Object callApi(Function1<? super Continuation<? super Response<T>>, ? extends Object> function1, Continuation<? super APIResponse<? extends T>> continuation) {
        AnonymousClass1 anonymousClass1;
        BufferedSource bufferedSourceSource;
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
        Object objInvoke = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objInvoke);
                anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(function1);
                anonymousClass1.label = 1;
                objInvoke = function1.invoke(anonymousClass1);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objInvoke);
            }
            Response response = (Response) objInvoke;
            if (!response.isSuccessful()) {
                ResponseBody responseBodyErrorBody = response.errorBody();
                return new APIResponse.Error(new Error(getParsedErrorWithHttpCode((responseBodyErrorBody == null || (bufferedSourceSource = responseBodyErrorBody.source()) == null) ? "Unknown Error" : new String(bufferedSourceSource.N(), Charsets.UTF_8), response.code())));
            }
            Object objBody = response.body();
            Intrinsics.checkNotNull(objBody);
            return new APIResponse.Success(objBody);
        } catch (Throwable th) {
            return new APIResponse.Error(th);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final <T> Object callApiForS3(Function1<? super Continuation<? super Response<T>>, ? extends Object> function1, Continuation<? super S3APIResponse<? extends T>> continuation) {
        C03311 c03311;
        BufferedSource bufferedSourceSource;
        if (continuation instanceof C03311) {
            c03311 = (C03311) continuation;
            int i = c03311.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c03311.label = i - Integer.MIN_VALUE;
            } else {
                c03311 = new C03311(continuation);
            }
        } else {
            c03311 = new C03311(continuation);
        }
        Object objInvoke = c03311.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c03311.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objInvoke);
                c03311.L$0 = SpillingKt.nullOutSpilledVariable(function1);
                c03311.label = 1;
                objInvoke = function1.invoke(c03311);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objInvoke);
            }
            Response response = (Response) objInvoke;
            if (response.isSuccessful()) {
                Object objBody = response.body();
                Intrinsics.checkNotNull(objBody);
                return new S3APIResponse.Success(objBody, response.headers().get(NetworkConstant.HEADER_LAST_MODIFIED));
            }
            if (response.code() == 304) {
                return new S3APIResponse.NotModified();
            }
            ResponseBody responseBodyErrorBody = response.errorBody();
            return new S3APIResponse.Error(new Error(getParsedErrorWithHttpCode((responseBodyErrorBody == null || (bufferedSourceSource = responseBodyErrorBody.source()) == null) ? "Unknown Error" : new String(bufferedSourceSource.N(), Charsets.UTF_8), response.code())));
        } catch (Throwable th) {
            return new S3APIResponse.Error(th);
        }
    }

    private static final String getParsedErrorWithHttpCode(String str, int i) {
        try {
            UDSErrorResponse uDSErrorResponse = (UDSErrorResponse) GsonInstrumentation.fromJson(new Gson(), str, UDSErrorResponse.class);
            uDSErrorResponse.setHttpCode(Integer.valueOf(i));
            String json = GsonInstrumentation.toJson(new Gson(), uDSErrorResponse);
            Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
            return json;
        } catch (Exception e) {
            e.getLocalizedMessage();
            return C4Constants.LogDomain.DEFAULT;
        }
    }

    public static final <T> Object safeAPICall(Function1<? super Continuation<? super Response<T>>, ? extends Object> function1, Continuation<? super APIResponse<? extends T>> continuation) {
        return callApi(function1, continuation);
    }
}
