package com.google.android.datatransport.cct;

import com.google.android.datatransport.runtime.retries.Function;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes3.dex */
final /* synthetic */ class CctTransportBackend$$Lambda$1 implements Function {
    private final CctTransportBackend arg$1;

    private CctTransportBackend$$Lambda$1(CctTransportBackend cctTransportBackend) {
        this.arg$1 = cctTransportBackend;
    }

    public static Function lambdaFactory$(CctTransportBackend cctTransportBackend) {
        return new CctTransportBackend$$Lambda$1(cctTransportBackend);
    }

    @Override // com.google.android.datatransport.runtime.retries.Function
    public Object apply(Object obj) {
        return this.arg$1.doSend((CctTransportBackend.HttpRequest) obj);
    }
}
