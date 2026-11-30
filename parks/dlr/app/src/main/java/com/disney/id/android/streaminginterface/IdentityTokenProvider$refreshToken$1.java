package com.disney.id.android.streaminginterface;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.uxproxy.UXProxyConstants;
import com.disney.wdpro.apcommerce.util.RecyclerViewConstants;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@DebugMetadata(c = "com.disney.id.android.streaminginterface.IdentityTokenProvider", f = "IdentityTokenProvider.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2}, l = {RecyclerViewConstants.SAVINGS_DISCLAIMER_ITEM, 306, 352}, m = "refreshToken$IdentitySDK_release", n = {"eventKey", "authToken", "identityToken", "accessJwt", "eventKey", "authToken", "identityToken", "accessJwt", UXProxyConstants.SemanticAction.REFRESH_TOKEN_KEY, "eventKey", "authToken", "identityToken", "accessJwt", "tokenResult"}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4"})
final class IdentityTokenProvider$refreshToken$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ IdentityTokenProvider this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    IdentityTokenProvider$refreshToken$1(IdentityTokenProvider identityTokenProvider, Continuation<? super IdentityTokenProvider$refreshToken$1> continuation) {
        super(continuation);
        this.this$0 = identityTokenProvider;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.refreshToken$IdentitySDK_release(null, this);
    }
}
