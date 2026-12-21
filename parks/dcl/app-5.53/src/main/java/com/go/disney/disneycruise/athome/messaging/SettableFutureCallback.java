package com.go.disney.disneycruise.athome.messaging;

import com.disney.messaging.mobile.android.lib.manager.Callback;
import com.disney.messaging.mobile.android.lib.model.errors.UmError;
import com.google.common.base.Preconditions;
import com.google.common.util.concurrent.SettableFuture;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class SettableFutureCallback<T> implements Callback<T> {
    protected final SettableFuture<T> future;

    public SettableFutureCallback() {
        this.future = SettableFuture.create();
    }

    public SettableFutureCallback(SettableFuture<T> future) {
        Preconditions.checkNotNull(future, "future must not be null");
        this.future = future;
    }

    public void onSuccess(T result) {
        this.future.set(result);
    }

    public void onFailure(UmError ex) {
        if (ex == null) {
            this.future.setException(new Exception("UmError not specified"));
        } else if (ex.getCause() == null) {
            this.future.setException(ex);
        } else {
            this.future.setException(ex.getCause());
        }
    }

    public SettableFuture<T> getFuture() {
        return this.future;
    }
}
