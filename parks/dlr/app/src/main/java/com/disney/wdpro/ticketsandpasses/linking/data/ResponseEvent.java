package com.disney.wdpro.ticketsandpasses.linking.data;

import com.disney.wdpro.httpclient.f0;
import com.disney.wdpro.midichlorian.ExceptionAwareEvent;
import com.google.common.base.s;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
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

    public void setException(Throwable th) {
        s.t(th, "The exception cannot be null on a fail event.");
        this.success = false;
        this.throwable = th;
    }

    public void setResult(boolean z) {
        this.success = z;
    }

    public void setResult(f0<T> f0Var) {
        s.t(f0Var, "The response cannot be null on a success event.");
        this.payload = (T) f0Var.c();
        this.success = true;
    }

    public void setResult(f0<T> f0Var, boolean z) {
        s.t(f0Var, "The response cannot be null on a success event.");
        this.payload = (T) f0Var.c();
        this.success = z;
    }

    public void setResult(T t) {
        s.t(t, "The payload cannot be null on a success event.");
        this.payload = t;
        this.success = true;
    }
}
