package com.disney.id.android.uxproxy;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.apcommerce.util.RecyclerViewConstants;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@DebugMetadata(c = "com.disney.id.android.uxproxy.ProxyFlowControl", f = "ProxyFlowControl.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4}, l = {RecyclerViewConstants.FULL_PAYMENT_ITEM, 315, 358, 424, 474}, m = "internalNext$IdentitySDK_release", n = {"completedData", "selectedAction", "errors", "overrideReferrer", UXProxyConstants.Telemetry.REFERRER_KEY, "nextTelemetryEventKey", "flattenedDataBag", "currentDepth", "completedData", "selectedAction", "errors", "overrideReferrer", UXProxyConstants.Telemetry.REFERRER_KEY, "nextTelemetryEventKey", "flattenedDataBag", "dataForDSL", "securityChallenge", "recaptchaToken", "currentDepth", "completedData", "selectedAction", "errors", "overrideReferrer", UXProxyConstants.Telemetry.REFERRER_KEY, "nextTelemetryEventKey", "flattenedDataBag", "dataForDSL", "securityChallenge", "recaptchaToken", "dslResponse", "response", "it", "currentDepth", "$i$a$-let-ProxyFlowControl$internalNext$4", "completedData", "selectedAction", "errors", "overrideReferrer", UXProxyConstants.Telemetry.REFERRER_KEY, "nextTelemetryEventKey", "flattenedDataBag", "dataForDSL", "securityChallenge", "recaptchaToken", "dslResponse", "response", "nextScreenReferrer", "currentDepth", "isStackExempt", "isFormSubmitValidationError", "formSuccess", "completedData", "selectedAction", "errors", "overrideReferrer", UXProxyConstants.Telemetry.REFERRER_KEY, "nextTelemetryEventKey", "flattenedDataBag", "dataForDSL", "securityChallenge", "recaptchaToken", "dslResponse", "response", "nextScreenReferrer", "currentDepth", "isStackExempt", "isFormSubmitValidationError"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "I$0", "I$1", "I$2", "I$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "I$0", "I$1", "I$2"})
final class ProxyFlowControl$internalNext$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    int I$2;
    int I$3;
    Object L$0;
    Object L$1;
    Object L$10;
    Object L$11;
    Object L$12;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    Object L$9;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ProxyFlowControl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ProxyFlowControl$internalNext$1(ProxyFlowControl proxyFlowControl, Continuation<? super ProxyFlowControl$internalNext$1> continuation) {
        super(continuation);
        this.this$0 = proxyFlowControl;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.internalNext$IdentitySDK_release(null, null, null, null, this);
    }
}
