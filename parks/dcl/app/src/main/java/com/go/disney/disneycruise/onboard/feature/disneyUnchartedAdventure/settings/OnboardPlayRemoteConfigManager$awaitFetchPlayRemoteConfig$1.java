package com.go.disney.disneycruise.onboard.feature.disneyUnchartedAdventure.settings;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: OnboardPlayRemoteConfigManager.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.go.disney.disneycruise.onboard.feature.disneyUnchartedAdventure.settings.OnboardPlayRemoteConfigManager", f = "OnboardPlayRemoteConfigManager.kt", i = {0}, l = {51}, m = "awaitFetchPlayRemoteConfig-IoAF18A", n = {"this"}, s = {"L$0"})
final class OnboardPlayRemoteConfigManager$awaitFetchPlayRemoteConfig$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ OnboardPlayRemoteConfigManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    OnboardPlayRemoteConfigManager$awaitFetchPlayRemoteConfig$1(OnboardPlayRemoteConfigManager onboardPlayRemoteConfigManager, Continuation<? super OnboardPlayRemoteConfigManager$awaitFetchPlayRemoteConfig$1> continuation) {
        super(continuation);
        this.this$0 = onboardPlayRemoteConfigManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objM4630awaitFetchPlayRemoteConfigIoAF18A = this.this$0.m4630awaitFetchPlayRemoteConfigIoAF18A(this);
        return objM4630awaitFetchPlayRemoteConfigIoAF18A == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM4630awaitFetchPlayRemoteConfigIoAF18A : Result.m7410boximpl(objM4630awaitFetchPlayRemoteConfigIoAF18A);
    }
}
