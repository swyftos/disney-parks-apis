package com.disney.id.android.services;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import retrofit2.Response;

/* JADX INFO: compiled from: GCErrorHandlingAdapter.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0002\b\u0004\b`\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002J+\u0010\u0007\u001a\u00020\u00062\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H&¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\t\u001a\u00020\u00062\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0003H&¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000bH&¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"com/disney/id/android/services/GCErrorHandlingAdapter$GCCallback", "T", "", "Lretrofit2/Response;", "response", "unconvertedResponse", "", "onResponseSuccess", "(Lretrofit2/Response;Lretrofit2/Response;)V", "onResponseFailure", "(Lretrofit2/Response;)V", "", "throwable", "onError", "(Ljava/lang/Throwable;)V", "OneID_release"}, k = 1, mv = {1, 9, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public interface GCErrorHandlingAdapter$GCCallback<T> {
    void onError(Throwable throwable);

    void onResponseFailure(Response<?> response);

    void onResponseSuccess(Response<T> response, Response<T> unconvertedResponse);
}
