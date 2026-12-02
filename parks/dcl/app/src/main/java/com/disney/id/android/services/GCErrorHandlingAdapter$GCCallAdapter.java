package com.disney.id.android.services;

import com.braze.Constants;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.logging.Logger;
import com.disney.id.android.utils.GsonUtils;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import java.lang.reflect.Type;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/* JADX INFO: compiled from: GCErrorHandlingAdapter.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0000\u0018\u0000 \u0015*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002:\u0001\u0015B'\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ+\u0010\u0010\u001a\u00020\u000f2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0012R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0013R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0014¨\u0006\u0016"}, d2 = {"com/disney/id/android/services/GCErrorHandlingAdapter$GCCallAdapter", "T", "Lcom/disney/id/android/services/GCErrorHandlingAdapter$GCCall;", "Lretrofit2/Call;", "call", "Ljava/util/concurrent/Executor;", "callbackExecutor", "Lcom/disney/id/android/logging/Logger;", "logger", "<init>", "(Lretrofit2/Call;Ljava/util/concurrent/Executor;Lcom/disney/id/android/logging/Logger;)V", "Lcom/google/gson/reflect/TypeToken;", "typeToken", "Lcom/disney/id/android/services/GCErrorHandlingAdapter$GCCallback;", "callback", "", "enqueue", "(Lcom/google/gson/reflect/TypeToken;Lcom/disney/id/android/services/GCErrorHandlingAdapter$GCCallback;)V", "Lretrofit2/Call;", "Ljava/util/concurrent/Executor;", "Lcom/disney/id/android/logging/Logger;", "Companion", "OneID_release"}, k = 1, mv = {1, 9, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class GCErrorHandlingAdapter$GCCallAdapter<T> implements GCErrorHandlingAdapter$GCCall<T> {
    private static final String TAG;
    private final Call<T> call;
    private final Executor callbackExecutor;
    private final Logger logger;

    public GCErrorHandlingAdapter$GCCallAdapter(Call<T> call, Executor executor, Logger logger) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(logger, "logger");
        this.call = call;
        this.callbackExecutor = executor;
        this.logger = logger;
    }

    static {
        String simpleName = GCErrorHandlingAdapter$GCCallAdapter.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        TAG = simpleName;
    }

    @Override // com.disney.id.android.services.GCErrorHandlingAdapter$GCCall
    public void enqueue(final TypeToken<T> typeToken, final GCErrorHandlingAdapter$GCCallback<T> callback) {
        Intrinsics.checkNotNullParameter(typeToken, "typeToken");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.call.enqueue(new Callback<T>() { // from class: com.disney.id.android.services.GCErrorHandlingAdapter$GCCallAdapter$enqueue$1
            @Override // retrofit2.Callback
            public void onResponse(Call<T> call, Response<T> response) {
                Intrinsics.checkNotNullParameter(call, "call");
                Intrinsics.checkNotNullParameter(response, "response");
                int iCode = response.code();
                if (200 <= iCode && iCode < 300) {
                    callback.onResponseSuccess(response, response);
                    return;
                }
                if (400 > iCode || iCode >= 500) {
                    Logger.DefaultImpls.e$default(((GCErrorHandlingAdapter$GCCallAdapter) this).logger, GCErrorHandlingAdapter$GCCallAdapter.TAG, "unknown HTTP response: " + response.code(), null, 4, null);
                    callback.onResponseFailure(response);
                    return;
                }
                Gson gsonCreateStandardGson$default = GsonUtils.Companion.createStandardGson$default(GsonUtils.INSTANCE, false, false, false, 7, null);
                ResponseBody responseBodyErrorBody = response.errorBody();
                String strString = responseBodyErrorBody != null ? responseBodyErrorBody.string() : null;
                Type type = typeToken.getType();
                Response<T> responseSuccess = Response.success(gsonCreateStandardGson$default == null ? gsonCreateStandardGson$default.fromJson(strString, type) : GsonInstrumentation.fromJson(gsonCreateStandardGson$default, strString, type));
                GCErrorHandlingAdapter$GCCallback<T> gCErrorHandlingAdapter$GCCallback = callback;
                Intrinsics.checkNotNull(responseSuccess);
                gCErrorHandlingAdapter$GCCallback.onResponseSuccess(responseSuccess, response);
            }

            @Override // retrofit2.Callback
            public void onFailure(Call<T> call, Throwable t) {
                Intrinsics.checkNotNullParameter(call, "call");
                Intrinsics.checkNotNullParameter(t, Constants.BRAZE_PUSH_TITLE_KEY);
                ((GCErrorHandlingAdapter$GCCallAdapter) this).logger.e(GCErrorHandlingAdapter$GCCallAdapter.TAG, "Unexpected failure on GC call", t);
                callback.onError(t);
            }
        });
    }
}
