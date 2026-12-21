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

    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objM1691updateAvatarDnagIAlus = this.this$0.m1691updateAvatarDnagIAlus(null, this);
        return objM1691updateAvatarDnagIAlus == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM1691updateAvatarDnagIAlus : Result.box-impl(objM1691updateAvatarDnagIAlus);
    }
}
