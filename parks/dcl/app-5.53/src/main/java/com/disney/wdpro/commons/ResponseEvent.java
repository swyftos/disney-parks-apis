package com.disney.wdpro.commons;

import com.disney.wdpro.httpclient.Response;
import com.disney.wdpro.midichlorian.ExceptionAwareEvent;
import com.google.common.base.Preconditions;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public abstract class ResponseEvent<T> implements ExceptionAwareEvent {
    private T payload;
    private boolean success;
    private Throwable throwable;

    public void setResult(boolean z) {
        this.success = z;
    }

    public void setResult(Response<T> response) {
        Preconditions.checkNotNull(response, "The response cannot be null on a success event.");
        this.payload = (T) response.getPayload();
        this.success = true;
    }

    public void setResult(T t) {
        Preconditions.checkNotNull(t, "The payload cannot be null on a success event.");
        this.payload = t;
        this.success = true;
    }

    public void setException(Throwable th) {
        Preconditions.checkNotNull(th, "The exception cannot be null on a fail event.");
        this.success = false;
        this.throwable = th;
    }

    public boolean isSuccess() {
        return this.success;
    }

    public T getPayload() {
        return this.payload;
    }

    public Throwable getThrowable() {
        return this.throwable;
    }
}
