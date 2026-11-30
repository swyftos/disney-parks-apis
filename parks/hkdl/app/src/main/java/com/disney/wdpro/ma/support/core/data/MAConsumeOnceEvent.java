package com.disney.wdpro.ma.support.core.data;

import com.coroutines.InMobileRootLogCallback;
import com.coroutines.MMEConstants;
import kotlin.Metadata;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00028\u0000¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\n\u001a\u0004\u0018\u00018\u0000¢\u0006\u0002\u0010\u000bR\u0010\u0010\u0006\u001a\u00028\u0000X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/ma/support/core/data/MAConsumeOnceEvent;", "T", MMEConstants.EMPTY, "payload", "<init>", "(Ljava/lang/Object;)V", "_payload", "Ljava/lang/Object;", "wasHandled", MMEConstants.EMPTY, "getPayloadIfNotHandled", "()Ljava/lang/Object;", "ma-core_release"}, k = 1, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442}, xi = 48)
public final class MAConsumeOnceEvent<T> {
    private final T _payload;
    private volatile boolean wasHandled;

    public MAConsumeOnceEvent(T t) {
        this._payload = t;
    }

    public final T getPayloadIfNotHandled() {
        T t;
        synchronized (this) {
            if (this.wasHandled) {
                t = null;
            } else {
                this.wasHandled = true;
                t = this._payload;
            }
        }
        return t;
    }
}
