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
@DebugMetadata(c = "com.go.disney.disneycruise.unity.api.onboard.avatar.remote.AvatarApiClient", f = "AvatarApiClient.kt", i = {}, l = {116}, m = "updateAvatarDna-gIAlu-s", n = {}, s = {})
final class AvatarApiClient$updateAvatarDna$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AvatarApiClient this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AvatarApiClient$updateAvatarDna$1(AvatarApiClient avatarApiClient, Continuation<? super AvatarApiClient$updateAvatarDna$1> continuation) {
        super(continuation);
        this.this$0 = avatarApiClient;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objM4727updateAvatarDnagIAlus = this.this$0.m4727updateAvatarDnagIAlus(null, this);
        return objM4727updateAvatarDnagIAlus == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM4727updateAvatarDnagIAlus : Result.m7410boximpl(objM4727updateAvatarDnagIAlus);
    }
}
