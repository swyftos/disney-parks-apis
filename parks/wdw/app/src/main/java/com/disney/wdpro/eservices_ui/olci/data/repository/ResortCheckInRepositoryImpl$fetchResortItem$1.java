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
@DebugMetadata(c = "com.disney.wdpro.eservices_ui.olci.data.repository.ResortCheckInRepositoryImpl", f = "ResortCheckInRepositoryImpl.kt", i = {0}, l = {28}, m = "fetchResortItem-gIAlu-s", n = {"reservationNumber"}, s = {"L$0"}, v = 1)
final class ResortCheckInRepositoryImpl$fetchResortItem$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ResortCheckInRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ResortCheckInRepositoryImpl$fetchResortItem$1(ResortCheckInRepositoryImpl resortCheckInRepositoryImpl, Continuation<? super ResortCheckInRepositoryImpl$fetchResortItem$1> continuation) {
        super(continuation);
        this.this$0 = resortCheckInRepositoryImpl;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objMo84fetchResortItemgIAlus = this.this$0.mo84fetchResortItemgIAlus(null, this);
        return objMo84fetchResortItemgIAlus == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo84fetchResortItemgIAlus : Result.box-impl(objMo84fetchResortItemgIAlus);
    }
}
