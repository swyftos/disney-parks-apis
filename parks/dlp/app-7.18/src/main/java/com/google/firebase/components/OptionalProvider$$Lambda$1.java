package com.google.firebase.components;

import com.google.firebase.inject.Deferred;
import com.google.firebase.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes4.dex */
final /* synthetic */ class OptionalProvider$$Lambda$1 implements Deferred.DeferredHandler {
    private final Deferred.DeferredHandler arg$1;
    private final Deferred.DeferredHandler arg$2;

    private OptionalProvider$$Lambda$1(Deferred.DeferredHandler deferredHandler, Deferred.DeferredHandler deferredHandler2) {
        this.arg$1 = deferredHandler;
        this.arg$2 = deferredHandler2;
    }

    public static Deferred.DeferredHandler lambdaFactory$(Deferred.DeferredHandler deferredHandler, Deferred.DeferredHandler deferredHandler2) {
        return new OptionalProvider$$Lambda$1(deferredHandler, deferredHandler2);
    }

    @Override // com.google.firebase.inject.Deferred.DeferredHandler
    public void handle(Provider provider) {
        OptionalProvider.lambda$whenAvailable$2(this.arg$1, this.arg$2, provider);
    }
}
