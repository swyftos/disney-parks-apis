package com.disney.id.android.streaminginterface;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.uxproxy.UXProxyConstants;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@DebugMetadata(c = "com.disney.id.android.streaminginterface.IdentityTokenProvider", f = "IdentityTokenProvider.kt", i = {0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1}, l = {749, 751}, m = "getTokenWithRefreshIfNeeded$IdentitySDK_release", n = {"eventKey", "authToken", "identityToken", UXProxyConstants.SemanticAction.REFRESH_TOKEN_KEY, "accessJwt", "resolvedSwid", "eventKey", "authToken", "identityToken", UXProxyConstants.SemanticAction.REFRESH_TOKEN_KEY, "accessJwt"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2", "L$3", "L$4"})
final class IdentityTokenProvider$getTokenWithRefreshIfNeeded$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ IdentityTokenProvider this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    IdentityTokenProvider$getTokenWithRefreshIfNeeded$1(IdentityTokenProvider identityTokenProvider, Continuation<? super IdentityTokenProvider$getTokenWithRefreshIfNeeded$1> continuation) {
        super(continuation);
        this.this$0 = identityTokenProvider;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.getTokenWithRefreshIfNeeded$IdentitySDK_release(null, this);
    }
}
