package com.disney.wdpro.wayfindingui.manager;

import com.disney.wdpro.midichlorian.ExceptionAwareEvent;
import com.google.common.base.s;

/* JADX INFO: loaded from: classes30.dex */
public abstract class a<T> implements ExceptionAwareEvent {
    private T payload;
    private boolean success;
    private Throwable throwable;

    public T a() {
        return this.payload;
    }

    public boolean b() {
        return this.success;
    }

    public void c(T t) {
        s.t(t, "The payload cannot be null on a success event.");
        this.payload = t;
        this.success = true;
    }

    public void d(boolean z) {
        this.success = z;
    }

    public void setException(Throwable th) {
        s.t(th, "The exception cannot be null on a fail event.");
        this.success = false;
        this.throwable = th;
    }
}
