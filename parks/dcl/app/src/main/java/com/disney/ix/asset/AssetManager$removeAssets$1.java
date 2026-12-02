package com.disney.ix.asset;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: AssetManager.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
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

    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objM992removeAssetsIoAF18A = this.this$0.m992removeAssetsIoAF18A(this);
        return objM992removeAssetsIoAF18A == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM992removeAssetsIoAF18A : Result.m1363boximpl(objM992removeAssetsIoAF18A);
    }
}
