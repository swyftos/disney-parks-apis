package com.twilio.conversations.twilsock;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TwilsockWrapper.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
/* synthetic */ class TwilsockWrapper$createTwilsock$1$1$4 extends FunctionReferenceImpl implements Function2<String, String, Unit> {
    TwilsockWrapper$createTwilsock$1$1$4(Object obj) {
        super(2, obj, TwilsockWrapper.class, "notifyTargetedMessageReceived", "notifyTargetedMessageReceived(Ljava/lang/String;Ljava/lang/String;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(String str, String str2) {
        invoke2(str, str2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(String p0, String p1) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        ((TwilsockWrapper) this.receiver).notifyTargetedMessageReceived(p0, p1);
    }
}
