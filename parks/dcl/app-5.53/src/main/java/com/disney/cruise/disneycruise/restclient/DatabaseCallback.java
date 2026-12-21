package com.disney.cruise.disneycruise.restclient;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.Guest;
import kotlin.Metadata;

/* JADX INFO: compiled from: DatabaseCallback.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002J\u0015\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00028\u0000H&¢\u0006\u0002\u0010\u0006J\u0018\u0010\u0007\u001a\u00020\u00042\u000e\u0010\b\u001a\n\u0018\u00010\tj\u0004\u0018\u0001`\nH&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000bÀ\u0006\u0001"}, d2 = {"Lcom/disney/cruise/disneycruise/restclient/DatabaseCallback;", "T", "", "onSuccess", "", Guest.DATA, "(Ljava/lang/Object;)V", "onFailure", "e", "Ljava/lang/Exception;", "Lkotlin/Exception;", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public interface DatabaseCallback<T> {
    void onFailure(Exception e);

    void onSuccess(T data);
}
