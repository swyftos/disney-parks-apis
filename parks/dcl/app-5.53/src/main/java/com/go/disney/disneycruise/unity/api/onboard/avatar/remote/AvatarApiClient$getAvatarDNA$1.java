package com.go.disney.disneycruise.unity.api.onboard.avatar.remote;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: AvatarApiClient.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@DebugMetadata(c = "com.go.disney.disneycruise.unity.api.onboard.avatar.remote.AvatarApiClient", f = "AvatarApiClient.kt", i = {}, l = {112}, m = "getAvatarDNA-IoAF18A", n = {}, s = {})
final class AvatarApiClient$getAvatarDNA$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AvatarApiClient this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AvatarApiClient$getAvatarDNA$1(AvatarApiClient avatarApiClient, Continuation<? super AvatarApiClient$getAvatarDNA$1> continuation) {
        super(continuation);
        this.this$0 = avatarApiClient;
    }

    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objM1686getAvatarDNAIoAF18A = this.this$0.m1686getAvatarDNAIoAF18A(this);
        return objM1686getAvatarDNAIoAF18A == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM1686getAvatarDNAIoAF18A : Result.box-impl(objM1686getAvatarDNAIoAF18A);
    }
}
