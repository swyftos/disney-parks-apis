package com.disney.id.android.services;

import com.couchbase.lite.internal.core.C4Constants;
import com.google.gson.reflect.TypeToken;
import kotlin.Metadata;

/* JADX INFO: compiled from: GCErrorHandlingAdapter.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b`\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002J+\u0010\b\u001a\u00020\u00072\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00032\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H&¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"com/disney/id/android/services/GCErrorHandlingAdapter$GCCall", "T", "", "Lcom/google/gson/reflect/TypeToken;", "typeToken", "Lcom/disney/id/android/services/GCErrorHandlingAdapter$GCCallback;", "callback", "", "enqueue", "(Lcom/google/gson/reflect/TypeToken;Lcom/disney/id/android/services/GCErrorHandlingAdapter$GCCallback;)V", "OneID_release"}, k = 1, mv = {1, 9, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public interface GCErrorHandlingAdapter$GCCall<T> {
    void enqueue(TypeToken<T> typeToken, GCErrorHandlingAdapter$GCCallback<T> callback);
}
