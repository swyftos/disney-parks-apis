package com.couchbase.lite;

import com.couchbase.lite.internal.utils.Fn;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final /* synthetic */ class m0 implements Fn.Consumer {
    public final /* synthetic */ Collection a;

    public /* synthetic */ m0(Collection collection) {
        this.a = collection;
    }

    @Override // com.couchbase.lite.internal.utils.Fn.Consumer
    public final void accept(Object obj) {
        this.a.scheduleImmediateOnPostExecutor((Runnable) obj);
    }
}
