package com.disney.wdpro.eservices_ui.olci.data.repository;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.disney.wdpro.eservices_ui.olci.data.repository.ResortCheckInRepositoryImpl", f = "ResortCheckInRepositoryImpl.kt", i = {}, l = {43}, m = "fetchResortItemList-IoAF18A", n = {}, s = {}, v = 1)
final class ResortCheckInRepositoryImpl$fetchResortItemList$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ResortCheckInRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ResortCheckInRepositoryImpl$fetchResortItemList$1(ResortCheckInRepositoryImpl resortCheckInRepositoryImpl, Continuation<? super ResortCheckInRepositoryImpl$fetchResortItemList$1> continuation) {
        super(continuation);
        this.this$0 = resortCheckInRepositoryImpl;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objMo85fetchResortItemListIoAF18A = this.this$0.mo85fetchResortItemListIoAF18A(this);
        return objMo85fetchResortItemListIoAF18A == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo85fetchResortItemListIoAF18A : Result.box-impl(objMo85fetchResortItemListIoAF18A);
    }
}
