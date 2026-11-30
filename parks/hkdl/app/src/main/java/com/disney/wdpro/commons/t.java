package com.disney.wdpro.commons;

import com.disney.wdpro.httpclient.f0;
import com.disney.wdpro.midichlorian.ExceptionAwareEvent;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public abstract class t<T> implements ExceptionAwareEvent {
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
        com.google.common.base.p.t(th, "The exception cannot be null on a fail event.");
        this.success = false;
        this.throwable = th;
    }

    public void setResult(boolean z) {
        this.success = z;
    }

    public void setResult(f0<T> f0Var) {
        com.google.common.base.p.t(f0Var, "The response cannot be null on a success event.");
        this.payload = f0Var.c();
        this.success = true;
    }

    public void setResult(T t) {
        com.google.common.base.p.t(t, "The payload cannot be null on a success event.");
        this.payload = t;
        this.success = true;
    }
}
