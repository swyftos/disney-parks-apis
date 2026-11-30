package com.couchbase.lite;

import com.couchbase.lite.internal.utils.Fn;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class Collection$$ExternalSyntheticLambda9 implements Fn.Consumer {
    public final /* synthetic */ Collection f$0;

    public /* synthetic */ Collection$$ExternalSyntheticLambda9(Collection collection) {
        this.f$0 = collection;
    }

    @Override // com.couchbase.lite.internal.utils.Fn.Consumer
    public final void accept(Object obj) {
        this.f$0.scheduleImmediateOnPostExecutor((Runnable) obj);
    }
}
