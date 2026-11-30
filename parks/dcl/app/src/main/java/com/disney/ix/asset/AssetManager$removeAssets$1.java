package com.disney.ix.asset;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: AssetManager.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.disney.ix.asset.AssetManager", f = "AssetManager.kt", i = {}, l = {59}, m = "removeAssets-IoAF18A", n = {}, s = {})
final class AssetManager$removeAssets$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AssetManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AssetManager$removeAssets$1(AssetManager assetManager, Continuation<? super AssetManager$removeAssets$1> continuation) {
        super(continuation);
        this.this$0 = assetManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objM3383removeAssetsIoAF18A = this.this$0.m3383removeAssetsIoAF18A(this);
        return objM3383removeAssetsIoAF18A == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM3383removeAssetsIoAF18A : Result.m7410boximpl(objM3383removeAssetsIoAF18A);
    }
}
