package com.disney.wdpro.commons.livedata;

import androidx.lifecycle.LiveData;
import com.disney.wdpro.commons.ResponseEvent;
import com.google.common.util.concurrent.FutureCallback;
import com.google.common.util.concurrent.Futures;
import com.google.common.util.concurrent.JdkFutureAdapters;
import com.google.common.util.concurrent.MoreExecutors;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class LiveDataFuture<T> extends LiveData<ResponseEvent<T>> {
    public LiveDataFuture(Future<T> future) {
        Futures.addCallback(JdkFutureAdapters.listenInPoolThread(future), new FutureCallback<T>() { // from class: com.disney.wdpro.commons.livedata.LiveDataFuture.1
            public void onSuccess(T t) {
                ResponseEvent<T> responseEvent = new ResponseEvent<T>() { // from class: com.disney.wdpro.commons.livedata.LiveDataFuture.1.1
                };
                responseEvent.setResult(t);
                LiveDataFuture.this.postValue(responseEvent);
            }

            public void onFailure(Throwable th) {
                ResponseEvent<T> responseEvent = new ResponseEvent<T>() { // from class: com.disney.wdpro.commons.livedata.LiveDataFuture.1.2
                };
                responseEvent.setException(th);
                LiveDataFuture.this.postValue(responseEvent);
            }
        }, MoreExecutors.directExecutor());
    }
}
