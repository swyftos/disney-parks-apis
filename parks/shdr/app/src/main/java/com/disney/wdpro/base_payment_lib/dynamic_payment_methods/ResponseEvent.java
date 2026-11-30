package com.disney.wdpro.base_payment_lib.dynamic_payment_methods;

import com.disney.wdpro.httpclient.Response;
import com.disney.wdpro.midichlorian.ExceptionAwareEvent;
import com.google.common.base.Preconditions;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public abstract class ResponseEvent<T> implements ExceptionAwareEvent {
    private T payload;
    private boolean success;
    private Throwable throwable;

    public T getPayload() {
        return this.payload;
    }

    public Throwable getThrowable() {
        return this.throwable;
    }

    public boolean isSuccess() {
        return this.success;
    }

    @Override // com.disney.wdpro.midichlorian.ExceptionAwareEvent
    public void setException(Throwable th) {
        Preconditions.checkNotNull(th, "The exception cannot be null on a fail event.");
        this.success = false;
        this.throwable = th;
    }

    public void setResult(Response response) {
        Preconditions.checkNotNull(response, "The response cannot be null on a success event.");
        this.payload = (T) response.getPayload();
        this.success = true;
    }

    public void setResult(T t) {
        Preconditions.checkNotNull(t, "The payload cannot be null on a success event.");
        this.payload = t;
        this.success = true;
    }

    public void setResult(boolean z) {
        this.success = z;
    }
}
