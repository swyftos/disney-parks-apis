package com.oneid;

import com.facebook.react.bridge.WritableMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes4.dex */
/* synthetic */ class OneidModule$launchIdentityFlowDelegate$1 extends FunctionReferenceImpl implements Function2 {
    OneidModule$launchIdentityFlowDelegate$1(Object obj) {
        super(2, obj, OneidModule.class, "sendEvent", "sendEvent(Ljava/lang/String;Lcom/facebook/react/bridge/WritableMap;)V", 0);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((String) obj, (WritableMap) obj2);
        return Unit.INSTANCE;
    }

    public final void invoke(String str, WritableMap writableMap) {
        Intrinsics.checkNotNullParameter(str, "p0");
        Intrinsics.checkNotNullParameter(writableMap, "p1");
        ((OneidModule) ((CallableReference) this).receiver).sendEvent(str, writableMap);
    }
}
