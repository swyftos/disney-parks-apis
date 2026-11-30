package com.disney.id.android.uxproxy;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@DebugMetadata(c = "com.disney.id.android.uxproxy.ProxyFlowControl", f = "ProxyFlowControl.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, l = {197}, m = "initializeWithFirstScreen$IdentitySDK_release", n = {"response", "it", "screenType", UXProxyConstants.Telemetry.REFERRER_KEY, "firstScreenBag", "keys", "$i$a$-let-ProxyFlowControl$initializeWithFirstScreen$2", "isStackExempt", "pushSucceeded", "canGoBackValue", "$i$a$-let-ProxyFlowControl$initializeWithFirstScreen$2$2"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "I$0", "I$1", "Z$0", "I$2", "I$3"})
final class ProxyFlowControl$initializeWithFirstScreen$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    int I$2;
    int I$3;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    boolean Z$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ProxyFlowControl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ProxyFlowControl$initializeWithFirstScreen$1(ProxyFlowControl proxyFlowControl, Continuation<? super ProxyFlowControl$initializeWithFirstScreen$1> continuation) {
        super(continuation);
        this.this$0 = proxyFlowControl;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.initializeWithFirstScreen$IdentitySDK_release(null, this);
    }
}
