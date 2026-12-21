package com.twilio.twilsock.client;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Twilsock.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
/* synthetic */ class TwilsockImpl$createInitRequest$1 extends FunctionReferenceImpl implements Function1<TwilsockRequest, Unit> {
    TwilsockImpl$createInitRequest$1(Object obj) {
        super(1, obj, TwilsockImpl.class, "onRequestFinished", "onRequestFinished(Lcom/twilio/twilsock/client/TwilsockRequest;)V", 0);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((TwilsockRequest) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(TwilsockRequest twilsockRequest) {
        Intrinsics.checkNotNullParameter(twilsockRequest, "p0");
        ((TwilsockImpl) ((CallableReference) this).receiver).onRequestFinished(twilsockRequest);
    }
}
