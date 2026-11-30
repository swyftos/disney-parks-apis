package com.disney.id.android.network;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.bridge.BridgeResult;
import com.disney.id.android.core.logging.Stumper;
import com.disney.id.android.core.token.RefreshTokenErrorResponseVariant;
import com.disney.id.android.core.utilities.ServerTimeHolder;
import com.disney.id.android.error.InternalSDKError;
import com.google.gson.Gson;
import com.google.gson.stream.MalformedJsonException;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.ResponseBody;
import okio.r0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Converter;
import retrofit2.Response;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0001\u0018\u0000 3*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0003*\u00020\u00012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00050\u0004:\u00013B5\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00028\u00010\u0007\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u001b\u0010\u000f\u001a\u0004\u0018\u00018\u00012\b\u0010\u000e\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010JG\u0010\u0018\u001a\u0004\u0018\u00018\u0002\"\b\b\u0002\u0010\u0011*\u00020\u00012\u0006\u0010\u0013\u001a\u00020\u00122\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00020\u00142\u0014\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00028\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J!\u0010\u001a\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00050\u0004H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ!\u0010\u001d\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00050\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u001fH\u0016¢\u0006\u0004\b%\u0010!J\u000f\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b'\u0010(J\u000f\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b*\u0010+J)\u0010.\u001a\u00020\"2\u0018\u0010-\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00050,H\u0016¢\u0006\u0004\b.\u0010/R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u00100R \u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00028\u00010\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u00101R\u0016\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u00102¨\u00064"}, d2 = {"Lcom/disney/id/android/network/NetworkResponseCall;", C4Constants.LogDomain.DEFAULT, "S", "E", "Lretrofit2/Call;", "Lcom/disney/id/android/network/NetworkResponse;", "delegate", "Lretrofit2/Converter;", "Lokhttp3/ResponseBody;", "errorConverter", "Lcom/disney/id/android/core/utilities/ServerTimeHolder;", "serverTimeHolder", "<init>", "(Lretrofit2/Call;Lretrofit2/Converter;Lcom/disney/id/android/core/utilities/ServerTimeHolder;)V", "error", "parseErrorBody", "(Lokhttp3/ResponseBody;)Ljava/lang/Object;", "T", C4Constants.LogDomain.DEFAULT, "jsonString", "Ljava/lang/Class;", "type", "Lkotlin/Function1;", "codeExtractor", "decodeAndCheck", "(Ljava/lang/String;Ljava/lang/Class;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "clone", "()Lretrofit2/Call;", "Lretrofit2/Response;", "execute", "()Lretrofit2/Response;", C4Constants.LogDomain.DEFAULT, "isExecuted", "()Z", C4Constants.LogDomain.DEFAULT, "cancel", "()V", "isCanceled", "Lokhttp3/Request;", "request", "()Lokhttp3/Request;", "Lokio/r0;", BridgeResult.TIMEOUT, "()Lokio/r0;", "Lretrofit2/Callback;", "callback", "enqueue", "(Lretrofit2/Callback;)V", "Lretrofit2/Call;", "Lretrofit2/Converter;", "Lcom/disney/id/android/core/utilities/ServerTimeHolder;", "Companion", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@Instrumented
@SourceDebugExtension({"SMAP\nNetworkResponseCall.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NetworkResponseCall.kt\ncom/disney/id/android/network/NetworkResponseCall\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,175:1\n1#2:176\n*E\n"})
public final class NetworkResponseCall<S, E> implements Call<NetworkResponse<? extends S, ? extends E>> {

    @NotNull
    private static final String AGE_HEADER = "age";

    @NotNull
    private static final String DATE_HEADER = "date";

    @NotNull
    private static final String TAG = "NetworkResponseCall";

    @NotNull
    private final Call<S> delegate;

    @NotNull
    private final Converter<ResponseBody, E> errorConverter;

    @Nullable
    private final ServerTimeHolder serverTimeHolder;
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.disney.id.android.network.NetworkResponseCall$enqueue$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J$\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007H\u0016J\u001e\u0010\b\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00052\u0006\u0010\t\u001a\u00020\nH\u0016¨\u0006\u000b"}, d2 = {"com/disney/id/android/network/NetworkResponseCall$enqueue$1", "Lretrofit2/Callback;", "onResponse", C4Constants.LogDomain.DEFAULT, "call", "Lretrofit2/Call;", "response", "Lretrofit2/Response;", "onFailure", "t", C4Constants.LogDomain.DEFAULT, "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @SourceDebugExtension({"SMAP\nNetworkResponseCall.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NetworkResponseCall.kt\ncom/disney/id/android/network/NetworkResponseCall$enqueue$1\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,175:1\n463#2:176\n413#2:177\n478#2:182\n424#2:183\n1252#3,4:178\n1252#3,4:184\n*S KotlinDebug\n*F\n+ 1 NetworkResponseCall.kt\ncom/disney/id/android/network/NetworkResponseCall$enqueue$1\n*L\n58#1:176\n58#1:177\n60#1:182\n60#1:183\n58#1:178,4\n60#1:184,4\n*E\n"})
    public static final class AnonymousClass1 implements Callback<S> {
        final /* synthetic */ Callback<NetworkResponse<S, E>> $callback;
        final /* synthetic */ NetworkResponseCall<S, E> this$0;

        AnonymousClass1(NetworkResponseCall<S, E> networkResponseCall, Callback<NetworkResponse<S, E>> callback) {
            this.this$0 = networkResponseCall;
            this.$callback = callback;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Object onResponse$lambda$2(OrchestrationResponse orchestrationResponse) {
            Intrinsics.checkNotNullParameter(orchestrationResponse, "it");
            return orchestrationResponse.getErrors();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Object onResponse$lambda$6$lambda$4(RefreshTokenErrorResponseVariant refreshTokenErrorResponseVariant) {
            Intrinsics.checkNotNullParameter(refreshTokenErrorResponseVariant, "it");
            return refreshTokenErrorResponseVariant.getError();
        }

        public void onFailure(Call<S> call, Throwable t) {
            Intrinsics.checkNotNullParameter(call, "call");
            Intrinsics.checkNotNullParameter(t, "t");
            if (t instanceof MalformedJsonException) {
                this.$callback.onResponse(this.this$0, Response.success(new NetworkResponse.Failure(new InternalSDKError.Error(t), null, 2, null)));
            } else if (t instanceof IOException) {
                this.$callback.onResponse(this.this$0, Response.success(new NetworkResponse.Failure(InternalSDKError.NoConnectivity.INSTANCE, -1)));
            } else {
                this.$callback.onResponse(this.this$0, Response.success(new NetworkResponse.Failure(new InternalSDKError.Error(t), null, 2, null)));
            }
        }

        public void onResponse(Call<S> call, Response<S> response) {
            Object success;
            String string;
            NetworkResponse.Failure failure;
            Object errorBody;
            InternalSDKError unknown;
            Intrinsics.checkNotNullParameter(call, "call");
            Intrinsics.checkNotNullParameter(response, "response");
            int iCode = response.code();
            if (response.isSuccessful() || response.code() == 302) {
                Object objBody = response.body();
                Map multimap = response.headers().toMultimap();
                LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(multimap.size()));
                for (Map.Entry entry : multimap.entrySet()) {
                    Object key = entry.getKey();
                    String str = (String) CollectionsKt.firstOrNull((List) entry.getValue());
                    if (str == null) {
                        str = C4Constants.LogDomain.DEFAULT;
                    }
                    linkedHashMap.put(key, str);
                }
                LinkedHashMap linkedHashMap2 = new LinkedHashMap(MapsKt.mapCapacity(linkedHashMap.size()));
                for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                    String lowerCase = ((String) entry2.getKey()).toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    linkedHashMap2.put(lowerCase, entry2.getValue());
                }
                ServerTimeHolder serverTimeHolder = ((NetworkResponseCall) this.this$0).serverTimeHolder;
                if (serverTimeHolder != null) {
                    serverTimeHolder.recordServerTimeFromHeader((String) linkedHashMap2.get("date"), (String) linkedHashMap2.get(NetworkResponseCall.AGE_HEADER));
                }
                success = objBody != null ? new NetworkResponse.Success(objBody, Integer.valueOf(iCode), linkedHashMap2) : new NetworkResponse.Success(Unit.INSTANCE, Integer.valueOf(iCode), linkedHashMap2);
            } else {
                if (response.code() == 408 || response.code() == 429) {
                    Object errorBody2 = this.this$0.parseErrorBody(response.errorBody());
                    if (errorBody2 == null || (string = errorBody2.toString()) == null) {
                        string = "no error body";
                    }
                    failure = new NetworkResponse.Failure(new InternalSDKError.Server("Retryable HTTP status: " + iCode + ", " + string), Integer.valueOf(iCode));
                } else {
                    int iCode2 = response.code();
                    if (400 > iCode2 || iCode2 >= 500) {
                        int iCode3 = response.code();
                        if (500 > iCode3 || iCode3 >= 600) {
                            Stumper.Companion.e$default(Stumper.INSTANCE, NetworkResponseCall.TAG, "unknown HTTP response: " + iCode, null, null, 12, null);
                            success = new NetworkResponse.Failure(new InternalSDKError.Unknown("unhandled http status"), Integer.valueOf(iCode));
                        } else {
                            failure = new NetworkResponse.Failure(new InternalSDKError.Server(String.valueOf(this.this$0.parseErrorBody(response.errorBody()))), Integer.valueOf(iCode));
                        }
                    } else {
                        okhttp3.Response responseRaw = response.raw();
                        Intrinsics.checkNotNullExpressionValue(responseRaw, "raw(...)");
                        ResponseBody responseBodyErrorBody = response.errorBody();
                        String strString = responseBodyErrorBody != null ? responseBodyErrorBody.string() : null;
                        if (!StringsKt.endsWith$default(responseRaw.request().url().toString(), "/token", false, 2, (Object) null) || strString == null || ((errorBody = (OrchestrationResponse) this.this$0.decodeAndCheck(strString, OrchestrationResponse.class, new Function1() { // from class: com.disney.id.android.network.a
                            public final Object invoke(Object obj) {
                                return NetworkResponseCall.AnonymousClass1.onResponse$lambda$2((OrchestrationResponse) obj);
                            }
                        })) == null && (errorBody = (RefreshTokenErrorResponseVariant) this.this$0.decodeAndCheck(strString, RefreshTokenErrorResponseVariant.class, new Function1() { // from class: com.disney.id.android.network.b
                            public final Object invoke(Object obj) {
                                return NetworkResponseCall.AnonymousClass1.onResponse$lambda$6$lambda$4((RefreshTokenErrorResponseVariant) obj);
                            }
                        })) == null)) {
                            errorBody = null;
                        }
                        if (errorBody == null && strString != null) {
                            errorBody = this.this$0.parseErrorBody(ResponseBody.Companion.create(strString, MediaType.Companion.parse("application/json")));
                        }
                        if (errorBody != null) {
                            unknown = new InternalSDKError.Request(errorBody.toString(), errorBody);
                        } else {
                            String strHeader$default = okhttp3.Response.header$default(responseRaw, "Content-Type", (String) null, 2, (Object) null);
                            if (strHeader$default == null) {
                                strHeader$default = "none";
                            }
                            unknown = new InternalSDKError.Unknown("unable to decode error body; contenttype[" + strHeader$default + "],bodylength[" + (strString != null ? strString.length() : 0) + "]");
                        }
                        success = new NetworkResponse.Failure(unknown, Integer.valueOf(iCode));
                    }
                }
                success = failure;
            }
            this.$callback.onResponse(this.this$0, Response.success(success));
        }
    }

    public NetworkResponseCall(@NotNull Call<S> call, @NotNull Converter<ResponseBody, E> converter, @Nullable ServerTimeHolder serverTimeHolder) {
        Intrinsics.checkNotNullParameter(call, "delegate");
        Intrinsics.checkNotNullParameter(converter, "errorConverter");
        this.delegate = call;
        this.errorConverter = converter;
        this.serverTimeHolder = serverTimeHolder;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final <T> T decodeAndCheck(String jsonString, Class<T> type, Function1<? super T, ? extends Object> codeExtractor) {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            Object objFromJson = GsonInstrumentation.fromJson(new Gson(), jsonString, type);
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

    public void cancel() {
        this.delegate.cancel();
    }

    public void enqueue(@NotNull Callback<NetworkResponse<S, E>> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.delegate.enqueue(new AnonymousClass1(this, callback));
    }

    @NotNull
    public Response<NetworkResponse<S, E>> execute() throws InstantiationException {
        throw new InstantiationException("NetworkResponseCall does not support the execute method, SDK has not been initialized yet. No Instance");
    }

    public boolean isCanceled() {
        return this.delegate.isCanceled();
    }

    public boolean isExecuted() {
        return this.delegate.isExecuted();
    }

    @NotNull
    public Request request() {
        Request request = this.delegate.request();
        Intrinsics.checkNotNullExpressionValue(request, "request(...)");
        return request;
    }

    @NotNull
    public r0 timeout() {
        r0 r0VarTimeout = this.delegate.timeout();
        Intrinsics.checkNotNullExpressionValue(r0VarTimeout, "timeout(...)");
        return r0VarTimeout;
    }

    @NotNull
    public Call<NetworkResponse<S, E>> clone() {
        Call callClone = this.delegate.clone();
        Intrinsics.checkNotNullExpressionValue(callClone, "clone(...)");
        return new NetworkResponseCall(callClone, this.errorConverter, this.serverTimeHolder);
    }

    public /* synthetic */ NetworkResponseCall(Call call, Converter converter, ServerTimeHolder serverTimeHolder, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(call, converter, (i & 4) != 0 ? null : serverTimeHolder);
    }
}
