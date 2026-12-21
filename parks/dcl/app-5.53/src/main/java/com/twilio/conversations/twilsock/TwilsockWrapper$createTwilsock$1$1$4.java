package com.twilio.conversations.twilsock;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TwilsockWrapper.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
/* synthetic */ class TwilsockWrapper$createTwilsock$1$1$4 extends FunctionReferenceImpl implements Function2<String, String, Unit> {
    TwilsockWrapper$createTwilsock$1$1$4(Object obj) {
        super(2, obj, TwilsockWrapper.class, "notifyTargetedMessageReceived", "notifyTargetedMessageReceived(Ljava/lang/String;Ljava/lang/String;)V", 0);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((String) obj, (String) obj2);
        return Unit.INSTANCE;
    }

    public final void invoke(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "p0");
        Intrinsics.checkNotNullParameter(str2, "p1");
        ((TwilsockWrapper) ((CallableReference) this).receiver).notifyTargetedMessageReceived(str, str2);
    }
}
