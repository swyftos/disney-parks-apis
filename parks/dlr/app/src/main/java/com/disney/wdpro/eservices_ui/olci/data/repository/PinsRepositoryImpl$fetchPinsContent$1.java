package com.disney.wdpro.eservices_ui.olci.data.repository;

import com.disney.wdpro.eservices_ui.key.domain.BluetoothController;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.disney.wdpro.eservices_ui.olci.data.repository.PinsRepositoryImpl", f = "PinsRepositoryImpl.kt", i = {}, l = {30}, m = "fetchPinsContent-IoAF18A", n = {}, s = {}, v = 1)
final class PinsRepositoryImpl$fetchPinsContent$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ PinsRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PinsRepositoryImpl$fetchPinsContent$1(PinsRepositoryImpl pinsRepositoryImpl, Continuation<? super PinsRepositoryImpl$fetchPinsContent$1> continuation) {
        super(continuation);
        this.this$0 = pinsRepositoryImpl;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= BluetoothController.ERROR;
        Object objMo180fetchPinsContentIoAF18A = this.this$0.mo180fetchPinsContentIoAF18A(this);
        return objMo180fetchPinsContentIoAF18A == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo180fetchPinsContentIoAF18A : Result.box-impl(objMo180fetchPinsContentIoAF18A);
    }
}
