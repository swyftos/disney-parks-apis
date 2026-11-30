package com.go.disney.disneycruise.unity.api.onboard.avatar.remote;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: AvatarApiClient.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.go.disney.disneycruise.unity.api.onboard.avatar.remote.AvatarApiClient", f = "AvatarApiClient.kt", i = {0}, l = {120}, m = "getAvatarInventory-IoAF18A", n = {"this"}, s = {"L$0"})
final class AvatarApiClient$getAvatarInventory$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AvatarApiClient this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AvatarApiClient$getAvatarInventory$1(AvatarApiClient avatarApiClient, Continuation<? super AvatarApiClient$getAvatarInventory$1> continuation) {
        super(continuation);
        this.this$0 = avatarApiClient;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objM4723getAvatarInventoryIoAF18A = this.this$0.m4723getAvatarInventoryIoAF18A(this);
        return objM4723getAvatarInventoryIoAF18A == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM4723getAvatarInventoryIoAF18A : Result.m7410boximpl(objM4723getAvatarInventoryIoAF18A);
    }
}
