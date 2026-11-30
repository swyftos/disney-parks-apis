package com.couchbase.lite.internal.core;

import com.couchbase.lite.internal.utils.Fn;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final /* synthetic */ class h2 implements Fn.ConsumerThrows {
    public final /* synthetic */ C4IndexUpdater.NativeImpl a;

    @Override // com.couchbase.lite.internal.utils.Fn.ConsumerThrows
    public final void accept(Object obj) {
        this.a.nClose(((Long) obj).longValue());
    }
}
