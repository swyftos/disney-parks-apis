package com.disney.id.android.network;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.analytics.internal.AnalyticsConstants;
import com.disney.id.android.core.logging.Stumper;
import com.disney.id.android.core.token.RefreshTokenErrorResponseVariant;
import com.disney.id.android.error.InternalSDKError;
import com.google.gson.Gson;
import com.google.gson.stream.MalformedJsonException;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.ResponseBody;
import okio.Timeout;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Converter;
import retrofit2.Response;

/* JADX INFO: compiled from: NetworkResponseCall.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u0000 '*\b\b\u0000\u0010\u0001*\u00020\u0002*\b\b\u0001\u0010\u0003*\u00020\u00022\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00030\u00050\u0004:\u0001'B)\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00028\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00050\u0004H\u0016J\u001a\u0010\r\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00050\u000eH\u0016J\b\u0010\u000f\u001a\u00020\u0010H\u0016J\b\u0010\u0011\u001a\u00020\u0012H\u0016J\b\u0010\u0013\u001a\u00020\u0010H\u0016J\b\u0010\u0014\u001a\u00020\u0015H\u0016J\b\u0010\u0016\u001a\u00020\u0017H\u0016J\"\u0010\u0018\u001a\u00020\u00122\u0018\u0010\u0019\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00050\u001aH\u0016J\u0019\u0010\u001b\u001a\u0004\u0018\u00018\u00012\b\u0010\u001c\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0002\u0010\u001dJE\u0010\u001e\u001a\u0004\u0018\u0001H\u001f\"\b\b\u0002\u0010\u001f*\u00020\u00022\u0006\u0010 \u001a\u00020!2\f\u0010\"\u001a\b\u0012\u0004\u0012\u0002H\u001f0#2\u0014\u0010$\u001a\u0010\u0012\u0004\u0012\u0002H\u001f\u0012\u0006\u0012\u0004\u0018\u00010\u00020%H\u0002¢\u0006\u0002\u0010&R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00028\u00010\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006("}, d2 = {"Lcom/disney/id/android/network/NetworkResponseCall;", "S", "", "E", "Lretrofit2/Call;", "Lcom/disney/id/android/network/NetworkResponse;", "delegate", "errorConverter", "Lretrofit2/Converter;", "Lokhttp3/ResponseBody;", "<init>", "(Lretrofit2/Call;Lretrofit2/Converter;)V", "clone", "execute", "Lretrofit2/Response;", "isExecuted", "", "cancel", "", "isCanceled", "request", "Lokhttp3/Request;", "timeout", "Lokio/Timeout;", "enqueue", "callback", "Lretrofit2/Callback;", "parseErrorBody", "error", "(Lokhttp3/ResponseBody;)Ljava/lang/Object;", "decodeAndCheck", "T", "jsonString", "", "type", "Ljava/lang/Class;", "codeExtractor", "Lkotlin/Function1;", "(Ljava/lang/String;Ljava/lang/Class;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "Companion", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class NetworkResponseCall<S, E> implements Call<NetworkResponse<? extends S, ? extends E>> {
    private static final String TAG = "NetworkResponseCall";
    private final Call<S> delegate;
    private final Converter<ResponseBody, E> errorConverter;
    public static final int $stable = 8;

    public NetworkResponseCall(Call<S> call, Converter<ResponseBody, E> converter) {
        Intrinsics.checkNotNullParameter(call, "delegate");
        Intrinsics.checkNotNullParameter(converter, "errorConverter");
        this.delegate = call;
        this.errorConverter = converter;
    }

    public Call<NetworkResponse<S, E>> clone() {
        Call callClone = this.delegate.clone();
        Intrinsics.checkNotNullExpressionValue(callClone, "clone(...)");
        return new NetworkResponseCall(callClone, this.errorConverter);
    }

    public Response<NetworkResponse<S, E>> execute() throws InstantiationException {
        throw new InstantiationException("NetworkResponseCall does not support the execute method, SDK has not been initialized yet. No Instance");
    }

    public boolean isExecuted() {
        return this.delegate.isExecuted();
    }

    public void cancel() {
        this.delegate.cancel();
    }

    public boolean isCanceled() {
        return this.delegate.isCanceled();
    }

    public Request request() {
        Request request = this.delegate.request();
        Intrinsics.checkNotNullExpressionValue(request, "request(...)");
        return request;
    }

    public Timeout timeout() {
        Timeout timeout = this.delegate.timeout();
        Intrinsics.checkNotNullExpressionValue(timeout, "timeout(...)");
        return timeout;
    }

    /* JADX INFO: renamed from: com.disney.id.android.network.NetworkResponseCall$enqueue$1, reason: invalid class name */
    /* JADX INFO: compiled from: NetworkResponseCall.kt */
    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J$\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007H\u0016J\u001e\u0010\b\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00052\u0006\u0010\t\u001a\u00020\nH\u0016¨\u0006\u000b"}, d2 = {"com/disney/id/android/network/NetworkResponseCall$enqueue$1", "Lretrofit2/Callback;", "onResponse", "", "call", "Lretrofit2/Call;", "response", "Lretrofit2/Response;", "onFailure", AnalyticsConstants.ANALYTICS_REQUEST_FORMATTED_TIMESTAMP_KEY, "", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final class AnonymousClass1 implements Callback<S> {
        final /* synthetic */ Callback<NetworkResponse<S, E>> $callback;
        final /* synthetic */ NetworkResponseCall<S, E> this$0;

        AnonymousClass1(NetworkResponseCall<S, E> networkResponseCall, Callback<NetworkResponse<S, E>> callback) {
            this.this$0 = networkResponseCall;
            this.$callback = callback;
        }

        public void onResponse(Call<S> call, Response<S> response) {
            NetworkResponse.Failure failure;
            InternalSDKError.Unknown unknown;
            Object obj;
            Intrinsics.checkNotNullParameter(call, "call");
            Intrinsics.checkNotNullParameter(response, "response");
            int iCode = response.code();
            if (response.isSuccessful()) {
                Object objBody = response.body();
                if (objBody != null) {
                    failure = new NetworkResponse.Success(objBody, Integer.valueOf(iCode));
                } else {
                    failure = new NetworkResponse.Failure(new InternalSDKError.Unknown("Response is successful but the body is null"), Integer.valueOf(iCode));
                }
            } else {
                int iCode2 = response.code();
                if (400 <= iCode2 && iCode2 < 500) {
                    okhttp3.Response responseRaw = response.raw();
                    Intrinsics.checkNotNullExpressionValue(responseRaw, "raw(...)");
                    ResponseBody responseBodyErrorBody = response.errorBody();
                    Object errorBody = null;
                    String strString = responseBodyErrorBody != null ? responseBodyErrorBody.string() : null;
                    if (StringsKt.endsWith$default(responseRaw.request().url().toString(), "/token", false, 2, (Object) null) && strString != null && ((obj = (OrchestrationResponse) this.this$0.decodeAndCheck(strString, OrchestrationResponse.class, new Function1() { // from class: com.disney.id.android.network.NetworkResponseCall$enqueue$1$$ExternalSyntheticLambda0
                        public final Object invoke(Object obj2) {
                            return NetworkResponseCall.AnonymousClass1.onResponse$lambda$0((OrchestrationResponse) obj2);
                        }
                    })) != null || (obj = (RefreshTokenErrorResponseVariant) this.this$0.decodeAndCheck(strString, RefreshTokenErrorResponseVariant.class, new Function1() { // from class: com.disney.id.android.network.NetworkResponseCall$enqueue$1$$ExternalSyntheticLambda1
                        public final Object invoke(Object obj2) {
                            return NetworkResponseCall.AnonymousClass1.onResponse$lambda$4$lambda$2((RefreshTokenErrorResponseVariant) obj2);
                        }
                    })) != null)) {
                        errorBody = obj;
                    }
                    if (errorBody == null && strString != null) {
                        errorBody = this.this$0.parseErrorBody(ResponseBody.Companion.create(strString, MediaType.Companion.parse("application/json")));
                    }
                    if (errorBody != null) {
                        unknown = new InternalSDKError.Request(errorBody.toString(), errorBody);
                    } else {
                        unknown = new InternalSDKError.Unknown("Response 4xx encountered; unable to decode error body");
                    }
                    failure = new NetworkResponse.Failure(unknown, Integer.valueOf(iCode));
                } else {
                    int iCode3 = response.code();
                    if (500 <= iCode3 && iCode3 < 600) {
                        failure = new NetworkResponse.Failure(new InternalSDKError.Server(String.valueOf(this.this$0.parseErrorBody(response.errorBody()))), Integer.valueOf(iCode));
                    } else {
                        Stumper.Companion.e$default(Stumper.INSTANCE, NetworkResponseCall.TAG, "unknown HTTP response: " + iCode, null, null, 12, null);
                        failure = new NetworkResponse.Failure(new InternalSDKError.Unknown(String.valueOf(response.body())), Integer.valueOf(iCode));
                    }
                }
            }
            this.$callback.onResponse(this.this$0, Response.success(failure));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Object onResponse$lambda$0(OrchestrationResponse orchestrationResponse) {
            Intrinsics.checkNotNullParameter(orchestrationResponse, "it");
            return orchestrationResponse.getErrors();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Object onResponse$lambda$4$lambda$2(RefreshTokenErrorResponseVariant refreshTokenErrorResponseVariant) {
            Intrinsics.checkNotNullParameter(refreshTokenErrorResponseVariant, "it");
            return refreshTokenErrorResponseVariant.getError();
        }

        public void onFailure(Call<S> call, Throwable t) {
            Intrinsics.checkNotNullParameter(call, "call");
            Intrinsics.checkNotNullParameter(t, AnalyticsConstants.ANALYTICS_REQUEST_FORMATTED_TIMESTAMP_KEY);
            if (t instanceof MalformedJsonException) {
                this.$callback.onResponse(this.this$0, Response.success(new NetworkResponse.Failure(new InternalSDKError.Error(t), null, 2, null)));
            } else if (t instanceof IOException) {
                this.$callback.onResponse(this.this$0, Response.success(new NetworkResponse.Failure(InternalSDKError.NoConnectivity.INSTANCE, -1)));
            } else {
                this.$callback.onResponse(this.this$0, Response.success(new NetworkResponse.Failure(new InternalSDKError.Unknown(String.valueOf(t.getMessage())), null, 2, null)));
            }
        }
    }

    public void enqueue(Callback<NetworkResponse<S, E>> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.delegate.enqueue(new AnonymousClass1(this, callback));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final E parseErrorBody(ResponseBody error) {
        if (error == null || error.contentLength() == 0) {
            return null;
        }
        try {
            return (E) this.errorConverter.convert(error);
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final <T> T decodeAndCheck(String jsonString, Class<T> type, Function1<? super T, ? extends Object> codeExtractor) {
        Object obj;
        Object objFromJson;
        try {
            Result.Companion companion = Result.Companion;
            NetworkResponseCall<S, E> networkResponseCall = this;
            Gson gson = new Gson();
            if (gson instanceof Gson) {
                objFromJson = GsonInstrumentation.fromJson(gson, jsonString, type);
            } else {
                objFromJson = gson.fromJson(jsonString, type);
            }
            Intrinsics.checkNotNull(objFromJson);
            if (codeExtractor.invoke(objFromJson) == null) {
                objFromJson = null;
            }
            obj = Result.constructor-impl(objFromJson);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.exceptionOrNull-impl(obj) == null) {
            return (T) obj;
        }
        return null;
    }
}
