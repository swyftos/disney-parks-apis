package com.urbanairship.featureflag;

import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes5.dex */
final class FeatureFlagManager$remoteDataFeatureFlagInfo$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ FeatureFlagManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FeatureFlagManager$remoteDataFeatureFlagInfo$1(FeatureFlagManager featureFlagManager, Continuation continuation) {
        super(continuation);
        this.this$0 = featureFlagManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= IntCompanionObject.MIN_VALUE;
        Object objM31remoteDataFeatureFlagInfogIAlus = this.this$0.m31remoteDataFeatureFlagInfogIAlus(null, this);
        return objM31remoteDataFeatureFlagInfogIAlus == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM31remoteDataFeatureFlagInfogIAlus : Result.m215boximpl(objM31remoteDataFeatureFlagInfogIAlus);
    }
}
