package com.oneid;

import com.oneid.common.EventId;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes4.dex */
/* synthetic */ class OneidModule$launchProfileDelegate$1 extends FunctionReferenceImpl implements Function5 {
    OneidModule$launchProfileDelegate$1(Object obj) {
        super(5, obj, OneidModule.class, "internalGetSessionData", "internalGetSessionData(ZZLcom/oneid/common/EventId;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", 0);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        invoke(((Boolean) obj).booleanValue(), ((Boolean) obj2).booleanValue(), (EventId) obj3, (Function1) obj4, (Function1) obj5);
        return Unit.INSTANCE;
    }

    public final void invoke(boolean z, boolean z2, EventId eventId, Function1 function1, Function1 function2) {
        Intrinsics.checkNotNullParameter(eventId, "p2");
        ((OneidModule) ((CallableReference) this).receiver).internalGetSessionData(z, z2, eventId, function1, function2);
    }
}
