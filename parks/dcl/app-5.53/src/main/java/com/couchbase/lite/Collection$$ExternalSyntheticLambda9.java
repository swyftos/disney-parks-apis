package com.couchbase.lite;

import com.couchbase.lite.internal.utils.Fn;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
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
